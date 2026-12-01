# 基岩版 → Java 1.21.1 移植对照审计

- 审计日期：2026-11-30
- 基岩版输入：`C:\Users\tanks\Downloads\3.1.0-alpha.4-26.60.mcaddon`
  - `HiddenYears(BP).mcpack`：1,203,254 B（行为包）
  - `HiddenYears(RP).mcpack`：7,008,164 B（资源包）
  - manifest：`min_engine_version 1.26.60`，`version 3.1.0-alpha.4`，脚本模块 `scripts/main.js`（`@minecraft/server 2.11.0` / `server-ui 2.3.0`）
- Java 侧输入：分支 `1.21.1` @ `dd3602f`（NeoForge 21.1.220，`mod_version 3.0.0`）
- 目的：区分「**还没做**」与「**做错了**」，为后续排期提供清单。

> 后续：本轮（2026-12-01）的补齐进度与剩余缺口见 `research/COMPLETION-1.21.1-vs-bedrock-3.1.0-alpha.4.md`。

---

## 0. 结论摘要

| 类别 | 基岩版 | Java 已实现 | 未完成 | 纯写错 |
|---|---:|---:|---:|---:|
| 实体 EntityType | 65 | 3（另 2 个以方块实体实现） | 59 | — |
| 方块 | 94 | 63 | 30 | 1（id 拼写） |
| 物品（不含方块物品） | 391 | 171 | 220 | 10（id 拼写） |
| 原版类型配方（合成/熔炉/酿造/锻造） | 315 | 0 | 315 | — |
| 自定义配方（crowbar/saw/crusher/hammer/smithing/potion） | 0（用脚本实现） | 124 | 36 条 `addtional` 型语义未实现 | 34 处坏引用 + 36 条 `output` 非 id（§4.7） |
| 战利品表 | 145 | 0 | 145 | — |
| 世界生成（feature/feature_rule/structure/pool/set/processor） | 55/39/28/42/23/10 | 0 | 全部 | — |
| 村民交易 | 18 文件 | 0 | 全部 | — |
| 对话 | 2 | 0 | 2 | — |
| 粒子 / attachable | 30 / 63 | 0 / 0 | 全部 | — |
| UI 定义 | 8 | 1 个未完成的 Hub 界面 | 基本为 0 | — |
| 语言 | 6 种（en/ja/lzh/ru/zh_CN/zh_TW，各 ~2200 键） | 2 种（en_us/zh_cn，各 ~1657 键） | 4 种语言 + 缺口键 | — |

> ⚠ 本节的计数是 2026-11-30 的初版快照，已经过期；**最新实测数字见 §8.2**（物品 185 / 方块 65 / 缺失 207 / 30 / 62）。

**一句话**：Java 侧目前只完成了「矿石方块 + 材料/工具物品 + 3 个实体 + 自定义配方」这一层骨架；内容主体（59 个实体、220 个物品、315 条原版配方、145 张战利品表、全部世界生成与结构、交易/对话/UI/粒子）尚未移植，另外 §4 列出 20 条实现错误（其中配方数据坏引用 70 处，见 §4.7）。

**Java 侧现在实际能跑的部分**（已实测：`gradlew build` 通过、`runServer` 起服成功、1414 条配方加载、KingRuby 可召唤且 800 血）：
- 65 个方块 + 217 个物品注册、创造模式标签页
- 6 类自定义配方（124 条）加载与查询
- 3 个实体：`king_of_ruby`（GeckoLib 动画 + 3 个技能 goal + 自定义血条）、`ruby_guardian`（属性未注册，召之即崩，见 §4.8）、`daylight_arrow`
- 凋灵血条换皮（`WitherBossMixin`）
- 职业系统骨架：`HYJobType` / `HYJob` / 技能与天赋模板、`/hiddenyears job|job_level|coin` 命令、铜币物品
- 数据组件药剂 `complex_potion` + 魔法酿造台方块实体

---

## 1. 审计口径

1. Bedrock 侧按目录分类读取 `identifier` 字段（正则 `"identifier"\s*:\s*"..."`），并**区分**：
   - `items/**`（不含 `items/block_items/**`）= 真物品 → 391 个
   - `items/block_items/**` = 方块物品 → 15 个
   - `blocks/**` = 方块 → 94 个（`hiddenyears:` 命名空间；`geometry.*` 是被正则误捕获的几何体名，已剔除）
   - `entities/**` = 实体 → 65 个（另 1 个 `minecraft:zombie_horse` 是原版覆盖）
2. Java 侧扫描 `register/` 下的 `DeferredRegister#register("id", ...)`，按文件归入 物品/方块/实体。
3. 两侧均去掉 `hiddenyears:` 前缀后比对；Bedrock 的 `item.hiddenyears:xxx` 与 Java 的 `item.hiddenyears.xxx` 属两套本地化格式，不参与 id 比对。
4. 「未完成」= 基岩有、Java 无；「写错」= Java 已有对应实现，但与基岩 id / 自身资源 / 自身配方互相矛盾（有对照证据）。

---

## 2. 总览与逐类对照

### 2.1 实体（65 → 3 + 2 方块实体）

| 基岩实体（按目录） | 数量 | Java 状态 |
|---|---:|---|
| `boss/` king_of_ruby, mutas_wrath, pharaohs_ghost | 3 | 仅 king_of_ruby |
| `block_entity/` crusher, magic_brewing_stand, magic_smithing_table | 3 | crusher / magic_brewing_stand 已改为 Java 方块实体；magic_smithing_table 只有普通方块 + 配方类型，无交互界面 |
| `desert/` drift_sand_* ×4, mummy, rabbit_killer, sandcaust_* ×4, scorpion | 11 | 无 |
| `entities/` trial_skeleton, trial_zombie | 2 | 无 |
| `lunamutatio/` ×8 | 8 | 无（Java 只有职业系统，没有对应 NPC） |
| `projectile/` ×12 | 12 | 仅 daylight_arrow |
| `ruby/` ferocious_ruby_guardian, ruby_griffin, ruby_guardian, ruby_skeleton, ruby_zombie | 5 | 仅 ruby_guardian |
| `sprite/` ferocious_sprite, magic_sprite, sprite | 3 | 无 |
| `throwable_items/` thrown_* ×14 | 14 | 无 |
| `traders/` gemstone_trader, hidden_trader, old_wizard, sand_trader | 4 | 无 |

> 注意：基岩版的 `crusher` / `magic_brewing_stand` / `magic_smithing_table` 是**伪装成实体的方块实体**，Java 用 BlockEntity 实现是正确做法，不算缺失；缺的是 `magic_smithing_table` 的交互层。

### 2.2 方块（94 → 63）

- 已覆盖 63 个（含 `ancient_*`、`compact_*`、`loose_*`、`sandstone_*`、`metal_blocks`、`frames`、`desert_casket_*`、`ruby_ore`/`silver_ore`/`steel_ore` 等）
- 缺失 30 个：见附录 C
- 与基岩不一致的方块属性：**全部 63 个方块都只用了 `BlockBehaviour.Properties.of()`**（`register/block/HYBlock.java`、`HYOreBlock.java`），完全没有设置：
  - `minecraft:destructible_by_mining`（基岩 `ruby_ore` = 15 秒、按镐等级 7.5/3.75/0.9/0.75/0.6/0.5/1.25 倍）
  - `minecraft:destructible_by_explosion`（基岩 `explosion_resistance: 2.5`）
  - `minecraft:loot`（掉落表）
  - `hiddenyears:experienced_block` / `hiddenyears:ore_type`（挖矿经验与矿石类型，脚本组件）
  - 声音、可燃性、光照、`requiresCorrectToolForDrops`
  
  → 表现为：所有方块徒手瞬破、无掉落、无经验、无工具限制。

### 2.3 物品（391 → 171，缺 220）

缺失分布：

| 主题 | 数量 | 说明 |
|---|---:|---|
| 护甲（8 套 ×4 + hare_boots/soldiers_helmet/speed_boots） | 35 | Java 无任何护甲 |
| 技能道具 `*_skill_1/2`（12 职业） | 24 | Java 改用按键（`HYKeyMappings`）触发，属设计变更，但道具本身缺失 |
| 图鉴 `article_1..26` | 25 | 无 |
| 药剂 `medicine_1..14` | 14 | 只有 `complex_potion` 一种 |
| 药锅 `desert_herbpot*` | 8 | 无 |
| 弓/弩（含 `_loaded`） | 18 | 无（只有 `HYWeaponItems.DAY_LIGHT_ARROW` 一个物品） |
| 箭（物品形态） | 12 | 无 |
| 长矛 `*_spear` | 7 | 无 |
| 唱片 | 4 | Java 另有 record_pharaohs/plains/ruby，基岩是 7 张 |
| 其余（饰品/披风/法杖/雕像/书/钥匙/食物/材料） | 73 | 见附录 A |

Java 独有（基岩无对应）：`sand_spider_eye`、`steel_*` ×9 → 均为 id 写错，见 §4.1、§4.2。

### 2.4 配方

- 基岩 315 条：`recipe_shaped` 136、`recipe_shapeless` 158、`recipe_brewing_container` 10、`recipe_furnace` 7、`recipe_smithing_transform` 4。
- Java 124 条，全部是自定义类型：`complex_potion` 16、`crowbar` 7、`crusher` 26、`hammer` 11、`magic_smithing_table` 55、`saw` 9。
- **两套配方没有交集**：基岩的 315 条原版配方在 Java 里一条都没有 → 所有工具、护甲、食物、唱片、药水材料目前都**无法合成**；Java 的 124 条自定义配方在基岩版里也不存在（基岩用 `main.js` 的 `itemComponentRegistry`/`blockComponentRegistry` 实现同类逻辑）。

### 2.5 战利品表（145 → 0）

| 目录 | 数量 | 覆盖内容 |
|---|---:|---|
| `blocks/` | 53 | 矿石、金属块、框架、箱子类方块、4 种桶 |
| `chests/` | 41 | 结构宝箱（古城区、沙漠神殿、神宫、回声实验室……） |
| `entities/` | 36 | 各怪物掉落与装备表 |
| `dolls/` | 3 | 玩偶方块 |
| `gameplay/` | 11 | 钓鱼/交易/奖励 |
| `equipments/` | 1 | 装备表 |

Java 侧 `data/hiddenyears/` 只有 `recipe/` 与 `tags/`，**没有 `loot_table/`** → 所有方块破坏无掉落、所有实体死亡无掉落（`CrusherBlock`/`MagicBrewingStandBlock` 里手写的 `playerWillDestroy` 掉落是唯一例外）。

### 2.6 世界生成（0 实现）

| 基岩目录 | 数量 |
|---|---:|
| `features/`（矿脉、花、樱花树、可疑沙、远古残骸） | 55 |
| `feature_rules/` | 39 |
| `worldgen/structures/` | 28（`ancient_trial_room`、`crimson_church`、`desert_dungeon`、`ruby_trial_chambers`、`the_tower` 系列、`luminous_palace`……） |
| `worldgen/template_pools/` | 42 |
| `worldgen/structure_sets/` | 23 |
| `worldgen/processors/` | 10 |
| `structures/*.mcstructure` | 102 |

Java 侧无 `data/hiddenyears/worldgen`、无结构文件 → 矿石不生成、所有结构不存在。

### 2.7 交易 / 对话 / 脚本 / UI

| 项 | 基岩 | Java |
|---|---|---|
| 村民交易 | `trading/economy_trades/` 18 个（4 个自定义商人 + 原版村民经济表） | 无 |
| NPC 对话 | `dialogue/lunamutatio_suffering.json`、`test.json` | 无（`lunamutatio_*` 实体也未移植） |
| 脚本 | `scripts/main.js` 555 KB / 18,391 行，13 个 `blockComponentRegistry` + 42 个 `itemComponentRegistry` 自定义组件 | `job_system/`（职业/天赋/技能 4 职业）+ `CoinItem` 货币，约为脚本的一小部分 |
| UI | `ui/` 8 个定义（`boss.json`、`hud_screen.json`、`article.json`、`toast.json`、`server_form.json`、`article_collection.json`、`ui_common.json`、`_ui_defs.json`） | 无。原 `main/` 包 5 个 GUI 类（`HYMainHubScreen`/`HYMainHubTab`/`HYTabButton`/`HYTabManager`/`HYMainPage`）从未能运行（`tabs` 未填充 → 按 Backspace 打开即 NPE），连同 `MAIN_MENU_KEY`、`textures/screen/` 5 张无引用贴图已一并删除 |

### 2.8 表现层与本地化

| 资源 | 基岩 | Java |
|---|---:|---:|
| textures | 675 | 601 |
| models（基岩 geometry / Java geo） | 40 | 15 |
| animations | 13 | 8 |
| animation_controllers | 12 | 用 GeckoLib 控制器替代 |
| render_controllers | 7 | 用 GeckoLib 替代 |
| particles | 30 | 0 |
| attachables | 63 | 0（Java 无 3D 装备渲染） |
| 音效 ogg | 17 | 10 |
| 音效事件（sounds.json / sound_definitions.json） | 2 个定义文件（含 entity_sounds、music_definitions） | 13 事件 |
| 语言 | 6 种 | 2 种 |

音效缺口（基岩有、Java 无）：`ruby_griffin_death`、`ruby_griffin_hit_1`、`ruby_griffin_say_1/2`、`gloom_of_the_woods`、`sand_breath`、`silent_snow`、`hymn_of_the_exiled`（后 4 个正是基岩 4 张额外唱片对应的曲目）。Java 另有 `desert_song`、`common_battle` 两条基岩版没有的曲目。

---

## 3. 未完成清单（按工作量排序）

1. **战利品表 145 张**（含 53 张方块表）——不补则方块无掉落，生存不可玩。
2. **原版配方 315 条**（合成 294 / 熔炉 7 / 酿造 10 / 锻造 4）——不补则所有装备不可获得。
2b. **36 条 `addtional` 型魔法锻造配方**（`magic_smithing_table19~54`）——基岩版由 `main.js` 给 base 物品加 lore/属性，Java 目前无对应实现，需先定方案（改数据 or 补配方执行逻辑）。
3. **世界生成**：28 结构 + 102 `.mcstructure` + 55 矿脉/植被 feature + 39 feature_rule + 42 template_pool + 23 structure_set + 10 processor。
4. **实体 59 个**：desert 11、lunamutatio 8、projectile 11、ruby 4、sprite 3、traders 4、throwable 14、boss 2、trial 2。
5. **物品 220 个**：护甲 35、技能道具 24、图鉴 25、药剂 14、弓弩 18、箭 12、长矛 7、药锅 8、饰品/披风/法器/唱片/书籍 73。
6. **方块 30 个**：花 13、陷阱 9、玩偶 3、格里芬蛋 2、魔法燃料矿 2、空沙柜 1。
7. **方块属性**：63 个方块补硬度/抗爆/掉落/工具要求/经验。
8. **交易 18 + 对话 2 + UI 8 + 粒子 30 + attachable 63**。
9. **本地化**：ja_JP / lzh / ru_RU / zh_TW 4 种语言尚缺；基岩每种语言约 2200 键，Java 现有 `en_us`/`zh_cn` 各 1657 键（其中部分为 Java 自有条目，如命令/UI 文本）。

---

## 4. 纯写错清单（有对照证据）

> 以下每一条都能用「基岩 id / Java 自身其它资源」互相印证，属于实现错误而非未完成。

### 4.1 `sand_spider_eye` → 应为 `sandcaust_spider_eye`
- Java：`register/item/HYMaterialItems.java:58` 注册 `sand_spider_eye`
- 基岩：`items/materials/sand_herb/sand_spider_eye.json` 的 identifier 是 `hiddenyears:sandcaust_spider_eye`；实体 `sandcaust_spider` 也同族
- Java 自身：`lang/en_us.json` 里存在 `item.hiddenyears.sandcaust_spider_eye`，没有 `sand_spider_eye`
- 影响：物品名显示 raw key，且与将来 `sandcaust_*` 系列不一致

### 4.2 `steel_*` ×9 → 应为 `frigid_steel_*`
- Java：`register/item/HYToolItems.java:75-84` 注册 `steel_axe / steel_dagger / steel_hammer / steel_hoe / steel_pickaxe / steel_saw / steel_shovel / steel_sledgehammer / steel_sword`
- 基岩：对应物品 id 全部是 `frigid_steel_*`（材质 `frigid_steel_ingot` 也是这个前缀）
- Java 自身：`lang` 里是 `item.hiddenyears.frigid_steel_*`；`magic_smithing_table1~9.json` 的输出也是 `hiddenyears:frigid_steel_*` → 9 条锻造配方因此产出空气
- 影响：9 件工具无翻译 + 9 条配方失效；连带 `textures/item/steel_*.png`、`models/item/steel_*.json` 命名也要跟着改

### 4.3 `refined_rock` → 应为 `refined_rock_block`
- Java：`register/block/HYBlock.java:84` 注册 `refined_rock`（方块与物品）
- 基岩：`hiddenyears:refined_rock_block`（`blocks/metal_blocks/refined_rock_block.json`，战利品表同名）
- Java 自身：`assets/.../blockstates/refined_rock_block.json`、`models/item/refined_rock_block`、`lang: block.hiddenyears.refined_rock_block` 全部按 `_block` 命名
- 影响：方块无 blockstate（模型缺失）+ 无翻译

### 4.4 `ruby_bricks` 是 Java 独有
- Java：`register/block/HYBlock.java:54` 注册 `ruby_bricks`（方块 + 物品）
- 基岩：`blocks/` 下无 `ruby_bricks`，只有 `ruby_stone_bricks`（Java 也有）
- 同时 Java 缺 `blockstates/ruby_bricks.json` 与对应 lang
- 结论：要么删除，要么补齐资源；按基岩版口径属多余项

### 4.5 多余的 `blockstates/sandstone_copper.ore.json`
- 正确的 `sandstone_copper_ore.json` 本来就在；带点的这个是重复文件，且内部 `model` 还写错成 `block/sandstone_ccopper_ore`
- 影响：无用文件（不会造成缺模型），已删除

### 4.6 缺少 `blockstates/ruby_bricks.json`
- 见 4.4，注册了方块但没有状态文件

### 4.7 配方数据错误（共 70 处，集中在 `magic_smithing_table`）

`data/hiddenyears/recipe/` 里共有 **34 处引用了不存在的 id**、**36 条 `output` 根本不是物品 id**：

**(a) 18 处 `minecraft:originite_*`（应为 `hiddenyears:`）** — `magic_smithing_table37~54` 的 `base` 字段：

```
minecraft:originite_sword / axe / dagger / hammer / hoe / pickaxe / saw / shovel / sledgehammer
```

**(b) 10 处 `minecraft:netherite_*`（应为 `hiddenyears:`）** — `magic_smithing_table23~36` 的 `base`：

```
minecraft:netherite_dagger / hammer / saw / shovel / sledgehammer
```

（`netherite_sword/pickaxe/axe/hoe` 是原版物品，这些写法是对的；只有 5 个自定义工具名写错了命名空间）

**(c) 2 处 `hiddenyears:erosion_hoe`（不存在）** — `magic_smithing_table28.json`、`46.json` 的 `addition`，应为 `hiddenyears:erosion_totem`。

**(d) 4 处把原版物品写成 `hiddenyears:`**：

| 位置 | 现状 | 正确值 |
|---|---|---|
| `hammer/hammer0.json` | `hiddenyears:cobblestone` | `minecraft:cobblestone` |
| `complex_potion/complex_potion13.json` | `hiddenyears:slime_ball` | `minecraft:slime_ball` |
| `complex_potion/complex_potion14.json` | `hiddenyears:web` | `minecraft:cobweb` |
| `complex_potion/complex_potion15.json` | `hiddenyears:breeze_rod` | `minecraft:breeze_rod` |

**(e) 36 条 `output` 不是物品 id** — `magic_smithing_table19~54.json`：

```json
"base": "minecraft:netherite_sword",
"addition": "hiddenyears:sparkling_copper_ingot",
"output": "sparkling_copper",            // ← 没有命名空间，也不是任何注册 id
"model_type": "addtional"
```

`sparkling_copper` / `erosion` 是基岩版脚本里的「镀层标记」（`main.js` 给 base 物品加 lore/属性），Java 的 `MagicSmithingTableRecipeSerializer` 却把 `output` 当物品 id 解析 → 36 条配方全部产出空气。**这一类属于「Java 侧语义未实现」，不是单纯拼写错误**，需要先确定 addtional 型配方的移植方案（改数据还是补实现）。

**(f) 9 条 `output: hiddenyears:frigid_steel_*` 是对的** — 错的是代码 id（见 §4.2）。

> 补充：这些 id 都走 `BuiltInRegistries.ITEM.get(...)` / `ItemStack` 构造，取不到时返回 `minecraft:air`，**不会报错**，只在运行时静默失效。

### 4.8 `ruby_guardian` 属性在服务端不注册（已实测崩溃）

- `register/entity/HYRubyEntityTypes.java:15` 写了 `@EventBusSubscriber(..., value = Dist.CLIENT)`
- NeoForge 1.21 的 `AutomaticEventSubscriber` 会用 `Dist` 过滤整个类（`loader-4.0.45` 源码 `AutomaticEventSubscriber.java:52`），因此专用服务器上 `registerAtt` 永不执行
- 实测：`summon hiddenyears:ruby_guardian` →
  `NullPointerException: Cannot invoke "AttributeSupplier.getValue(Holder)" because "this.supplier" is null at RubyGuardian.<init>(RubyGuardian.java:19)`
- 修法：删掉 `value = Dist.CLIENT`（该类与客户端无关）

### 4.9 `/hiddenyears job_level up_gradle`
- `register/HYCommands.java:98` 字面量拼写错误，游戏内 `help hiddenyears` 直接显示 `up_gradle`
- 应为 `upgrade`（注意会破坏已有命令补全/脚本里的引用）

### 4.10 `CrusherBlock.codec()` 造出 `CrafterBlock`
- `block/CrusherBlock.java:33-35`：`simpleCodec(CrafterBlock::new)`
- 应为 `simpleCodec(CrusherBlock::new)`（需要给构造器加 `Properties` 参数）
- 影响：任何经由 codec 反序列化 crusher 的路径都会得到错误的方块类型

### 4.11 `ArcherSkill1` 强转成 `PastorTalent`
- `job_system/job/basic/archer/ArcherSkill1.java:23`：`(PastorTalent) talent1`
- 弓手的天赋是 `ArcherTalent`，一使用技能 1 就 ClassCastException
- 应为 `ArcherTalent`（或把冷却重置逻辑移到天赋自身）

### 4.12 `PastorSkill1` 计数不归零
- `job_system/job/basic/pastor/PastorSkill1.java:19-22` 的 `useSkill` 只重置计时器，没有把 `tick` 归零
- 第一次 24 tick 后停止；第二次开始 `tick` 从 24 继续，`tick==24` 永不成立 → 无限射箭
- 修法：`useSkill` 里 `tick = 0`

### 4.13 Boss 血条填充段取错信息
- `mixin/boss_event/BossHealthOverlayMixin.java:43`：`MixinTextureInfo info2 = renderer.getEmptyInfo$HY();`
- 应为 `getFilledInfo$HY()`，否则 `setSizeUV(..., FILLED)`、`setOffestXY(..., FILLED)` 全部无效（KingRuby、凋灵的血条都会用空条的 UV/尺寸）

### 4.14 `ComplexPotionData.equals` 无类型检查
- `data_component/item/ComplexPotionData.java:23-30`：直接 `(ComplexPotionData) object`
- 与其它组件值比较时抛 ClassCastException；应加 `instanceof`

### 4.15 魔法锻造配方缺省 lore 是字面量 `"addition"`
- `recipe/magic_smithing_table/MagicSmithingTableRecipeSerializer.java:30`：`String lore = "addition";`
- 应为 `""`；否则 55 条没有 `lore` 的配方都会带一段文本 "addition"

### 4.16 `AbstractContainerScreenMixin` 放进了通用 mixin 列表
- `hiddenyears.mixins.json:17` 位于 `"mixins"`，而目标是客户端类
- 服务端日志：`@Mixin target net.minecraft.client.gui.screens.inventory.AbstractContainerScreen was not found`
- 应移到 `"client"`（与 `screen.ScreenMixin` 一致）

### 4.17 资源目录 `assets/hiddenyears/alases/`
- 内容是一份 sprite source 定义（`ui/`、`screen/` 两个 directory source），目录名应为 `atlases`（1.21 的 GUI sprite atlas）
- 当前拼写导致该定义不会被加载

### 4.18 实体数值与基岩版不一致（待确认是否刻意）

| 实体 | Java | 基岩版 |
|---|---|---|
| king_of_ruby | 攻击 5.0、移速 0.6、血量 800、经验 500 | 攻击 8–12、移速 0.32、血量 800、经验 500 |
| ruby_guardian | 血量 20、攻击 5、移速 0.35、**未设 xpReward** | 血量 20、攻击 5、移速 0.35、经验 15 |

> 血量对得上说明是按基岩版抄的，攻击/移速差异更像调整过；`xpReward` 缺失是明确的遗漏。

### 4.19 唱片只做了 3 张，且缺名称
- Java：`record_pharaohs` / `record_plains` / `record_ruby`（`HYTreasureItems`），三个都**没有** `item.hiddenyears.record_*` 名称键（只有 `.desc`）
- 基岩版 7 张：上述 3 张 + `record_gloom_of_the_woods`、`record_mutas`、`record_sand_breath`、`record_silent_snow`

### 4.20 语言键缺口（非命名问题）
- `block.hiddenyears.desert_casket_a/b/b2/c`、`block.hiddenyears.actived_*` ×4、`block.hiddenyears.empty_lightning_treasure`、`item.hiddenyears.ruby_bricks`、`item.hiddenyears.record_*` ×3
- 基岩版对应 `en_US.lang` 里也没有 casket/actived 的条目（属双方都缺），优先级低

---

## 5. 建议修复顺序

**P0（会崩 / 静默失效，改动都很小）**
1. §4.8 `HYRubyEntityTypes` 的 `Dist.CLIENT`
2. §4.10 `CrusherBlock.codec()`
3. §4.11 / §4.12 两个技能
4. §4.13 血条 filled 信息
5. §4.14 `equals`
6. §4.16 mixin 列表归属

**P1（数据一致性，影响可玩性但不崩）**
7. §4.1–§4.6 五个 id / 文件名错误 + §4.7(a)~(d) 的 34 处坏引用
8. §4.15 lore 默认值、§4.9 命令拼写、§4.17 目录名
9. §4.18 的 `xpReward`、§4.19 唱片

**P2（内容补齐，按 §3 顺序）**
10. 战利品表 → 原版配方 → 方块属性 → 世界生成 → 实体 → 物品 → 交易/对话/UI/粒子/attachable → 语言

---

## 6. 复现方式

```powershell
# 解包
$dst="$env:TEMP\hy-bedrock"; Expand-Archive -Path "3.1.0-alpha.4-26.60.mcaddon" -DestinationPath $dst
# 展开 BP/RP
# (见审计过程；BP=HiddenYears(BP) RP=HiddenYears(RP))

# Java 侧注册清单
Select-String -Path (Get-ChildItem -Recurse -Filter *.java src).FullName `
  -Pattern '\.register\("([a-z0-9_.]+)"' -AllMatches

# 构建与起服验证
.\gradlew build
.\gradlew runServer      # 需要 run/eula.txt
```

---

## 7. 本轮修复记录（2026-11-30）

**已修（工作区改动，未提交）**

| 审计项 | 改动 |
|---|---|
| §4.1 | `sand_spider_eye` → `sandcaust_spider_eye`（含 `models/item/` 文件名） |
| §4.2 | 9 件 `steel_*` → `frigid_steel_*`（注册 id + 模型 + 贴图 + 模型内贴图路径） |
| §4.3 | 方块 id `refined_rock` → `refined_rock_block`（方块 + 方块物品） |
| §4.5 | 删除多余的 `blockstates/sandstone_copper.ore.json` |
| §4.7(a)(b) | 26 处 `minecraft:originite_*` / `minecraft:netherite_{dagger,hammer,saw,sledgehammer}` → `hiddenyears:` |
| §4.7(c) | `hiddenyears:erosion_hoe` → `hiddenyears:erosion_totem`（28、46） |
| §4.7(d) | 4 处原版物品写回 `minecraft:`：`cobblestone`、`slime_ball`、`web`→`cobweb`、`breeze_rod` |
| §4.8 | `HYRubyEntityTypes` 去掉 `value = Dist.CLIENT`（顺带删无用 import） |
| §4.9 | 命令 `up_gradle` → `upgrade` |
| §4.10 | `CrusherBlock.codec()` 改 `simpleCodec(CrusherBlock::new)`，构造器改为接收 `Properties` |
| §4.11 | 删除 `ArcherSkill1` 里对 `PastorTalent` 的强转及因此失效的 `tick`/`use` 逻辑 |
| §4.12 | `PastorSkill1.useSkill` 重置 `tick` |
| §4.13 | 血条填充段改用 `getFilledInfo$HY()` |
| §4.14 | `ComplexPotionData.equals` 改 `instanceof` 模式匹配 |
| §4.15 | 缺省 lore `"addition"` → `""` |
| §4.16 | `AbstractContainerScreenMixin` 从 `mixins` 移入 `client` |
| §4.17 | 资源目录 `alases/` → `atlases/` |
| 附加 | 材质贴图 `steel_{dust,ingot,nugget}.png` → `frigid_steel_*`（模型早已引用 frigid 名，只有文件名没跟着改） |
| 附加 | `models/block/simple_flower.json` 的贴图从 `block/simple_flower`（不存在）改为 `block/darkish_red_flower`（该模型目前只有 `darkish_red_flower` 使用） |

**验证结果**
- `gradlew build` 通过（55 个文件改动，+84/−96）
- `gradlew runServer` 起服正常；`AbstractContainerScreen was not found` 的 WARN 已消失
- RCON 实测：
  - `summon hiddenyears:ruby_guardian` → 成功，`Health 20.0f`（修复前必崩 NPE）
  - `summon hiddenyears:king_of_ruby` → `Health 800.0f`（无回归）
  - `setblock ... hiddenyears:refined_rock_block` → 成功
  - `summon minecraft:item {Item:{id:"hiddenyears:frigid_steel_axe"}}` → 成功
  - `summon minecraft:item {Item:{id:"hiddenyears:sandcaust_spider_eye"}}` → 成功
  - `help hiddenyears` → `job_level (get|upgrade|set)`
- 配方复扫：`hiddenyears:` 引用 73 个、未注册 0；`minecraft:` 下已无 mod 物品残留

**本轮新发现（验证时顺带扫出来的）**
- 全量扫描模型→贴图引用后，仍有 2 个物品贴图缺失：`item/aaru_dream.png`、`item/enchanted_amethyst_shard.png`（物品已注册、模型存在，但没有美术资源）——属未完成，未修。
- 其余 24 个「疑似缺贴图」是扫描时把 `"parent"` 误判成贴图导致的假阳性；`block/steel_block.png` 实际存在。

**未修（需你确认）**
1. §4.4 `ruby_bricks`：基岩版没有该方块 —— 删掉，还是补 blockstate / lang / 配方？
2. §4.7(e) 36 条 `addtional` 配方的 `output` 非物品 id：需先定移植语义（改数据 vs 补实现）
3. §4.18 数值：KingRuby 攻击 5 / 移速 0.6（基岩 8–12 / 0.32）、RubyGuardian `xpReward 15`
4. §4.19 唱片：缺 4 张物品 + 已有 3 张的名称键；`.desc` 键目前没有代码消费（tooltip 未实现）
5. §4.20 `desert_casket_*` / `actived_*` / `empty_lightning_treasure` 的语言键（基岩版同样缺失，需自拟名称）

**未验证（需客户端）**：Boss 血条填充段、`ArcherSkill1` / `PastorSkill1` 实际行为、`atlases/gui.json` 是否被 1.21.1 正确加载。

---

## 附录 A：Java 缺失的物品（220）

```
adventurer_note, amnesty_pastor_skill_1, amnesty_pastor_skill_2, arcane_wizard_skill_1, arcane_wizard_skill_2, archer_skill_1
archer_skill_2, article_1, article_10, article_11, article_12, article_13
article_14, article_15, article_16, article_17, article_18, article_19
article_20, article_21, article_22, article_23, article_24, article_25
article_26, article_3, article_4, article_5, article_6, article_7
article_8, article_9, assassin_skill_1, assassin_skill_2, berserker_skill_1, berserker_skill_2
bone_boots, bone_chestplate, bone_helmet, bone_leggings, bone_spear, breeze_arrow
breeze_crossbow, breeze_crossbow_loaded, cherry, conjure_wizard_skill_1, conjure_wizard_skill_2, contract_dust
contract_gem, cooling_herbtea, copper_badge, crimson_eyes, crucifix_runes, crystal_boots
crystal_chestplate, crystal_enhanced_arrow, crystal_enhanced_bow, crystal_helmet, crystal_leggings, crystal_spear
cursed_ring, daylight_bow, desert_heart, desert_herbpot, desert_herbpot_conduit, desert_herbpot_drought
desert_herbpot_rain, desert_herbpot_resistance, desert_herbpot_saturation, desert_herbpot_scorpion, desert_herbpot_strength, diamond_badge
diamond_enhanced_arrow, diamond_enhanced_bow, drift_sand_coronet, echo_dust, enchanted_explode_arrow, enchanted_ruby_apple
enchanted_sandcaust_apple, encyclopedia, end_arrow, end_crossbow, end_crossbow_loaded, engulf_glove
explode_arrow, explode_crossbow, explode_crossbow_loaded, farmers_hat, fighters_glove, fire_arrow
fire_cape, fire_crossbow, fire_crossbow_loaded, frigid_steel_axe, frigid_steel_boots, frigid_steel_chestplate
frigid_steel_dagger, frigid_steel_hammer, frigid_steel_helmet, frigid_steel_hoe, frigid_steel_leggings, frigid_steel_pickaxe
frigid_steel_saw, frigid_steel_shovel, frigid_steel_sledgehammer, frigid_steel_sword, gluttonous_runes, golden_badge
hare_boots, herders_hat, hidden_story, home_compass, imprisoned_wing, invisible_cape
iron_enhanced_arrow, iron_enhanced_bow, isis_crown, key_to_babel, key_to_luminous_land, legacy_staff
lightning_arrow, lightning_crossbow, lightning_crossbow_loaded, magic_archer_skill_1, magic_archer_skill_2, magic_cherry
magic_compass, magic_feather_cape, magic_fuel, mask_of_the_sea, medicine_1, medicine_10
medicine_11, medicine_12, medicine_13, medicine_14, medicine_2, medicine_3
medicine_4, medicine_5, medicine_6, medicine_7, medicine_8, medicine_9
miners_glove, money_bundle, mutas_staff, netherite_enhanced_arrow, netherite_enhanced_bow, originite_boots
originite_chestplate, originite_enhanced_arrow, originite_enhanced_bow, originite_helmet, originite_leggings, originite_spear
orison_pastor_skill_1, orison_pastor_skill_2, past_statue, pastor_skill_1, pastor_skill_2, radiant_touch
rebirth_statue, record_gloom_of_the_woods, record_mutas, record_sand_breath, record_silent_snow, refined_rock_boots
refined_rock_chestplate, refined_rock_helmet, refined_rock_leggings, refined_rock_spear, ruby_apple, ruby_boots
ruby_chestplate, ruby_crown, ruby_heart, ruby_helmet, ruby_iphon, ruby_leggings
ruby_ring, ruby_runes, ruby_skull, sacred_sword, sand_fish, sand_meat
sand_runes, sandcaust_apple, sandcaust_spider_eye, scorched_meat, shattered_sand_cudgel, shattered_sand_staff
silver_boots, silver_chestplate, silver_helmet, silver_leggings, silver_spear, soldiers_helmet
sparkling_gold_boots, sparkling_gold_chestplate, sparkling_gold_helmet, sparkling_gold_leggings, sparkling_gold_spear, sparkling_mask
speed_boots, steel_arrow, steel_crossbow, steel_crossbow_loaded, steel_spear, suffering_sword
swordman_skill_1, swordman_skill_2, task_book, thorns_cape, trophy_bundle, warrior_skill_1
warrior_skill_2, waystone_clock, wizard_skill_1, wizard_skill_2
```

> 其中 `frigid_steel_*` 9 件工具、`sandcaust_spider_eye` 是**代码 id 写错**导致的「假缺失」，见 §4.1/§4.2。

## 附录 B：Java 缺失的实体（59）

| 分组 | 实体 |
|---|---|
| boss | `mutas_wrath`, `pharaohs_ghost` |
| desert | `drift_sand_bodyguard`, `drift_sand_sergeant`, `drift_sand_shooter`, `drift_sand_soldier`, `mummy`, `rabbit_killer`, `sandcaust_creeper`, `sandcaust_silverfish`, `sandcaust_skeleton`, `sandcaust_spider`, `scorpion` |
| trial | `trial_skeleton`, `trial_zombie` |
| lunamutatio | `lunamutatio_archer`, `lunamutatio_pastor`, `lunamutatio_skeleton`, `lunamutatio_suffering`, `lunamutatio_traveler`, `lunamutatio_warrior`, `lunamutatio_wizard`, `lunamutatio_zombie` |
| projectile | `breeze_arrow`, `crystal_enhanced_arrow`, `diamond_enhanced_arrow`, `enchanted_explode_arrow`, `explode_arrow`, `fire_arrow`, `iron_enhanced_arrow`, `lightning_arrow`, `netherite_enhanced_arrow`, `originite_enhanced_arrow`, `steel_arrow` |
| ruby | `ferocious_ruby_guardian`, `ruby_griffin`, `ruby_skeleton`, `ruby_zombie` |
| sprite | `ferocious_sprite`, `magic_sprite`, `sprite` |
| throwable | `thrown_coal_nugget`, `thrown_crystal_nugget`, `thrown_diamond_nugget`, `thrown_emerald_nugget`, `thrown_frigid_steel_nugget`, `thrown_netherite_nugget`, `thrown_originite_nugget`, `thrown_quartz_nugget`, `thrown_redstone_nugget`, `thrown_refined_rock_nugget`, `thrown_silver_nugget`, `thrown_sparkling_copper_nugget`, `thrown_sparkling_gold_nugget`, `thrown_stone_nugget` |
| traders | `gemstone_trader`, `hidden_trader`, `old_wizard`, `sand_trader` |

## 附录 C：Java 缺失的方块（30 + 1 处改名）

| 分组 | 方块 |
|---|---|
| 花/植物（13） | `blue_hyacinth`, `blue_hydrangea`, `camellia`, `daylight_rose`, `endless_summer`, `flower_of_lunamutatio`, `iris`, `pink_hydrangea`, `purple_hyacinth`, `snow_lily_of_the_valley`, `thistle`, `white_hyacinth`, `white_hydrangea` |
| 陷阱（9） | `caltrop_trap`, `catch_trap`, `explode_trap`, `fire_trap`, `hunter_trap`, `lightning_trap`, `monster_trap`, `sheep_trap`, `summon_trap` |
| 玩偶（3） | `king_of_ruby_doll`, `mutas_wrath_doll`, `pharaohs_ghost_doll` |
| 格里芬蛋（2） | `ruby_griffin_egg`, `crying_ruby_griffin_egg` |
| 矿石（2） | `magic_fuel_ore`, `deepslate_magic_fuel_ore` |
| 其它（1） | `empty_drift_sand_cabinet` |
| 改名（1） | 基岩 `refined_rock_block` ↔ Java 写成 `refined_rock`（见 §4.3） |
---

## 8. 2026-12-01 复核（基岩 3.1.0-alpha.4 ↔ 当前 1.21.1 工作区）

> **本节数字为最新实测，§0–§3 的历史数字以本节为准。**

### 8.1 口径

- 基岩：`%TEMP%\hy-bedrock\{HiddenYears(BP),HiddenYears(RP)}`，manifest `3.1.0-alpha.4` / `min_engine_version 1.26.60`（与 §1 同一份包）
- Java：当前工作区（`gradlew build` 通过，`runVerifyServer` 起服成功）
- id 提取：基岩按 `"identifier"\s*:\s*"hiddenyears:..."` 正则，`items/block_items/**` 单独计入方块物品；Java 按 `HYItems` / `HYBlocks` / `HYEntities` 里的 `register("id")`
- 贴图/模型一致性：解析每个 `models/**/*.json` 的 `textures` 值，按 `namespace:path → assets/<ns>/textures/<path>.png` 判定存在性

### 8.2 现状对比

| 类别 | 基岩 | Java 现在 | 缺口 |
|---|---:|---:|---|
| 物品（不含方块物品） | 391 | 185 | 207（Java 多 1：`magic_fire`） |
| 方块 | 94 | 65 | 30（Java 多 1：`ruby_bricks`） |
| 实体 | 65 | 3 | 62（含 3 个基岩「假方块实体」，实际缺 59） |
| 方块实体 | — | 2（crusher / magic_brewing_stand） | magic_smithing_table 无交互层 |
| 原版类型配方 | 315（shaped 136 / shapeless 158 / brewing_container 10 / furnace 7 / smithing_transform 4） | 0 | 315 |
| 自定义配方 | —（脚本实现） | 124 | 其中 66 条无人消费 |
| 战利品表 | 145（blocks 53 / chests 41 / entities 36 / gameplay 11 / dolls 3 / equipments 1） | 0 | 145 |
| 世界生成 | feature 55 / rule 39 / structure 28 / pool 42 / structure_set 23 / processor 10 | 0 | 全部，另有 102 个 `.mcstructure` |
| 交易 / 对话 / spawn_rules / 群系 | 18 / 2 / 13 / 3 | 0 | 全部 |
| 粒子 / attachable / UI / fog / font | 30 / 63 / 8 / 1 / 1 | 0 | 全部 |
| 音效 ogg | 16 | 10 | 6 |
| 声音事件 | ~45（`sound_definitions` + `sounds.json`） | 13 | 其余 |
| 语言 | 6 种（en_US 2287 键） | 2 种（en_us 1668 / zh_cn 1704） | 4 种语言 |
| 贴图 | 675 | 601 | 74 |
| 模型 | 40（RP entity/attachable 定义） | geo 12 / 资源模型 321 | — |
| 动画 | 13 | 8 | — |
| 创造标签页 | — | 4（block / item / food / equipment） | — |
| 标签 | — | 1（`item/crowbars`） | — |

### 8.3 相对 §0 / §2 的增量（上次审计之后补齐的）

**物品 171 → 185（+14）**：`frigid_steel_{axe,dagger,hammer,hoe,pickaxe,saw,shovel,sledgehammer,sword}`（§4.2 的 id 修正）、`sandcaust_spider_eye`（§4.1）、`record_{gloom_of_the_woods,sand_breath,silent_snow}`、`magic_fire`（新增占位物品，基岩无对应）。

**§4 的 17 条实现错误全部修完**（§7 已记录，本轮抽检仍然成立）。

**仍然未达成**：
- §4.18 实体数值（KingRuby 攻击 5 / 移速 0.6，基岩 8–12 / 0.32；RubyGuardian 无 `xpReward`，基岩 15）——数值属平衡，待定
- §4.19 `record_mutas` 仍缺（7 张唱片只做了 6 张）
- §4.20 `actived_*` ×4、`empty_lightning_treasure`、`ruby_bricks` 仍无语言键

### 8.4 缺失明细

**物品 207 个（按基岩目录）**

| 目录 | 数 | 内容 |
|---|---:|---|
| weapons | 45 | 12 种箭 + 弓/弩（含 `_loaded`）+ 7 种长矛 + 法杖/剑/大锤/电话 |
| armors | 35 | 8 套护甲 ×4 + `ruby_crown` / `isis_crown` / `drift_sand_coronet` |
| articles | 26 | 图鉴 `article_1..26` |
| artifacts | 26 | 饰品 / 披风 / 符石 / 手套 / 面具 |
| jobs | 24 | `*_skill_1/2` × 12 职业（Java 改为按键触发，道具本身缺失） |
| medicines | 23 | `medicine_1..14` + `desert_herbpot*` ×8 + `cooling_herbtea` |
| foods | 9 | 苹果 / 鱼 / 肉 / 樱桃系列 |
| treasures | 7 | `home_compass`、`magic_compass`、`ruby_heart`、`ruby_skull`、两把钥匙、`record_mutas` |
| boss_spawner | 4 | `crimson_eyes`、`desert_heart`、`past_statue`、`rebirth_statue` |
| deprecated | 4 | `adventurer_note`、`encyclopedia`、`task_book`、`trophy_bundle` |
| 单件 | 4 | `echo_dust`、`magic_fuel`、`money_bundle`、`waystone_clock` |

> 其中 **130 个在仓库里已经有 `textures/item/*.png`**（有美术没代码）。

**方块 30 个**：花 13（`blue_hyacinth`、`blue_hydrangea`、`camellia`、`daylight_rose`、`endless_summer`、`flower_of_lunamutatio`、`iris`、`pink_hydrangea`、`purple_hyacinth`、`snow_lily_of_the_valley`、`thistle`、`white_hyacinth`、`white_hydrangea`）、陷阱 9（`caltrop`/`catch`/`explode`/`fire`/`hunter`/`lightning`/`monster`/`sheep`/`summon_trap`）、玩偶 3、格里芬蛋 2（`ruby_griffin_egg` / `crying_ruby_griffin_egg`）、魔法燃料矿 2、`empty_drift_sand_cabinet`。**这 30 个没有一个有贴图。**

**实体 62 个**：boss 2、desert 11、lunamutatio 8、projectile 11、ruby 4、sprite 3、trader 4、throwable 14、trial 2、假方块实体 3（其中 2 个已用 BlockEntity 实现，只差 magic_smithing_table 的交互层）。

### 8.5 本轮新发现（尚未修）

1. **12 个方块模型的 `particle` 贴图少 `block/` 前缀**——原版写法见 `assets/minecraft/models/block/lever_on.json`：`"particle": "block/cobblestone"`。这些写成 `"hiddenyears:crusher_top"`，会解析到 `textures/crusher_top.png`（不存在）→ 破坏方块时的碎屑粒子丢贴图。涉及：`crusher`、`alchemy_table`、`magic_brewing_stand`、`ancient_trial_stone`、`ancient_trial_stone_active`、`ancient_trial_stone_done`、`rebirth_frame`、`actived_rebirth_frame`、`ruby_altar`、`actived_ruby_altar`、`lightning_treasure`、`empty_lightning_treasure`
2. **`ruby_bricks` 三无**：无 blockstate、无 item model、无 lang，且基岩没有这个方块
3. **3 个孤儿物品模型**：`daylight_crossbar`、`empty_drift_sand_cabinet`、`sandstone_ruby_ore`（后者 parent 指向不存在的 `block/sandstone_ruby_ore`）
4. **2 个物品缺贴图**：`aaru_dream`、`enchanted_amethyst_shard`
5. **6 个方块缺语言键**：`actived_{lightning_grave,rebirth_frame,ruby_altar,sand_grave}`、`empty_lightning_treasure`、`ruby_bricks`
6. **`sandcaust_spider_eye` 模型仍引用旧贴图名** `item/sand_spider_eye.png`
7. **三条工具配方的实际行为与基岩版不一致**（`main.js` 9416–9470 与 10620–10655）：
   - 基岩：`saw` 破坏原木时同时生成**木棍 + 木板**，并让原木本身照常掉落；`hammer` 有 **85% 概率**额外产出矿石产物，并给玩家 **3 秒 Weakness + Slowness**；`crowbar` 额外产出粒。
   - Java `BlockMixin.playerWillDestroy` 只做了「按配方额外产出一份」，缺木棍/自身掉落，缺 hammer 分支（**`hammer` 的 11 条配方完全没有消费者**），也没有 debuff。
   - `magic_smithing_table` 的 55 条配方同样没有交互层：注册的是裸 `Block`，没有 GUI/Menu；其中 36 条 `additional` 型连 `output` 都没有（`ItemStack.EMPTY`）。
8. ~~`saw` 只覆盖 9 条，缺 mangrove/bamboo~~ —— **本条此前判断有误，撤回**：基岩 `saw_default` 本身就是 9 条，第 9 条是 `pale_oak_log`（1.21.1 没有该方块，Java 用 `cherry_log` 顶替）。当前已与基岩一致。
9. **65 个方块全部只用 `BlockBehaviour.Properties.of()`**：无硬度、抗爆、工具要求、声音、光照 → 徒手瞬破、无掉落
10. **数值**：见 §4.18

### 8.6 排期

| 优先级 | 内容 |
|---|---|
| P0 | 战利品表 145 → 原版配方 315 → 方块属性 65 |
| P1 | 8.5 的 10 条小问题 |
| P2 | 方块 30 → 实体 59 → 物品 207 |
| P3 | 世界生成 / 交易 / 对话 / UI / 粒子 / attachable |
| P4 | 语言 4 种、音效缺口 |
### 8.7 本轮改动记录（2026-12-01）

#### 8.7.1 8.5 的十条小问题

| 编号 | 处理 |
|---|---|
| 1 | 12 个方块模型的 `"particle"` 补上 `block/` 前缀 |
| 2 | 基岩 `blocks/construction/ruby_bricks.json` 其实是 `ruby_stone_bricks` 的**重复文件**（`identifier` 相同），基岩没有独立的 `ruby_bricks` → 删除 Java 的 `ruby_bricks` 注册（方块 + 方块物品） |
| 3 | 删除孤儿模型 `daylight_crossbar.json`（基岩叫 `daylight_crossbow`）与 `sandstone_ruby_ore.json`（无方块、parent 也不存在）；`empty_drift_sand_cabinet.json` 保留（基岩有此方块，待注册） |
| 4 | `aaru_dream` 改指 `item/desert_heart`（基岩 `minecraft:icon` 就是 `hiddenyears:desert_heart`）；`enchanted_amethyst_shard` 改指原版 `minecraft:item/amethyst_shard`（基岩 icon = `amethyst_shard`） |
| 5 | 补 `actived_{lightning_grave,rebirth_frame,ruby_altar,sand_grave}`、`empty_lightning_treasure` 的语言键（中英 + 4 语言） |
| 6 | 贴图改名 `sand_spider_eye.png` → `sandcaust_spider_eye.png`，模型同步 |
| 7 | **未修**（属功能移植，见 8.5-7 的准确描述）：saw 缺木棍/自身掉落、hammer 无消费者、magic_smithing_table 无 GUI |
| 8 | **撤回**（原判断有误） |
| 9 | 已修，见 8.7.2 |
| 10 | `RubyGuardian.xpReward = 15` 已补；KingRuby 攻击/移速仍待定（属平衡） |

附带：补齐 `record_mutas`（物品 + 贴图 + 模型 + 语言）。

#### 8.7.2 方块属性（对应 8.5-9 / §2.2）

- 64 个方块全部从 `Properties.of()` 改为带属性
- **硬度映射**：`hardness = minecraft:destructible_by_mining.seconds_to_destroy / 5`。依据：基岩 `loose_coal_ore` = 15 → 3.0，与 `Blocks.COAL_ORE` 的 `strength(3.0F, 3.0F)` 一致；`deepslate_*` = 22.5 → 4.5，与原版深板岩矿 4.5 一致
- **抗爆**：直接取 `minecraft:destructible_by_explosion.explosion_resistance`（`extracts_ore` = 1000、`deepslate_extracts_ore` = 1200）
- **声音**：`stone/metal/grass/deepslate/iron(→METAL)/cloth(→WOOL)/turtle_egg(→METAL，与原版 `Blocks.TURTLE_EGG` 一致)/amethyst_block(→AMETHYST)/ancient_debris/bamboo_wood/suspicious_sand`
- **工具要求**：基岩 `minecraft:is_pickaxe_item_destructible` → Java `requiresCorrectToolForDrops()` + 生成 `data/minecraft/tags/block/mineable/pickaxe.json`（53 个）；`stone_tier_destructible` → `needs_stone_tool.json`（4 个 `desert_casket_*`）；`iron_tier_destructible` → `needs_iron_tool.json`（10 个）
- 硬度为 0 的花草改为 `.instabreak().noCollission()`（与基岩 `collision_box:false` 一致）

#### 8.7.3 战利品表（对应审计 §2.5）

- 生成 156 张：`blocks/` 64（按各基岩方块的 `minecraft:loot` 指向转换，无指向的掉落自身）、`chests/` 41、`entities/` 36、`dolls/` 3、`gameplay/` 11、`equipments/` 1
- 转换规则：Bedrock → 1.21.1 的 `type`/`function`/`condition` 命名空间化；`looting_enchant` → `minecraft:enchanted_count_increase`（补 `enchantment: minecraft:looting`）；`random_chance_with_looting` → `minecraft:table_bonus`（按 looting 等级展开 chances）；`match_tool.enchantments` 转成 Java 的 `predicate.enchantments`
- 因 Java 侧物品尚未实现而**丢弃**的条目：73 个引用（`sand_meat`、`sand_fish`、`sandcaust_apple`、`article_14`、`ruby_boots` 等）。等物品补齐后重跑转换脚本即可
- 丢弃的 Bedrock 专有构造：函数 `set_data`(12)、`enchant_random_gear`(1)、`specific_enchants`(1)；条件 `is_baby`(7)、`passenger_of_entity`(7)、`killed_by_entity`(9)
- 修正 3 个 Bedrock 专有物品 id：`appleEnchanted` → `enchanted_golden_apple`、`copper_nugget` → `hiddenyears:copper_nugget`；丢弃 `music_disc_lava_chicken`、`dye`、`golden_dandelion`

#### 8.7.4 语言（对应审计 §2.8 / §3-9）

- 从基岩 `texts/{ja_JP,lzh,ru_RU,zh_TW}.lang` 转换出 `ja_jp.json`（1647 键）、`lzh.json`（1641）、`ru_ru.json`（1641）、`zh_tw.json`（1647），覆盖 `en_us` 1675 键的 97–98%
- 键名映射：`hiddenyears:x` → `hiddenyears.x`、`tile.*` → `block.*`、`item.x.desc` → `item.hiddenyears.x.desc`、`hiddenyears:itemGroup.name.x` → `hiddenyears.itemGroup.x`、去掉 `block/item/entity.*.name` 的 `.name` 后缀；其余键（`tutorial`、`howtoplay`、`story` 等 Java 不使用的）在转换时丢弃
- 剩余 3% 是 Java 独有键（职业/货币命令、按键、创造标签页），基岩版没有对应条目，回退英文
- `pack.mcmeta` 增加 `language` 段，声明 6 种语言（格式来自 1.21.1 的 `LanguageMetadataSection` / `LanguageInfo` 源码）

#### 8.7.5 顺带修的 Bug

- **`ComplexPotionRecipe` 的 16 条 `complex_potion` 配方此前全部解析失败**（`Not a JSON object: "minecraft:water_breathing"`）：数据是扁平的 `effect`(字符串)/`duration`/`amplifier`，而 codec 用的是 `MobEffectInstance.CODEC`（嵌套对象）。已把 codec 改成读取三个扁平字段

#### 8.7.6 验证

- `gradlew build` 通过
- `gradlew runVerifyServer` 起服：**配方解析错误 0、战利品表解析错误 0**，`Loaded 1617 recipes`（1414 + 新增 203）
- RCON 实测 `loot spawn`：
  - `hiddenyears:blocks/loose_coal_ore` → `Dropped 3 [Coal Nugget]`
  - `hiddenyears:blocks/ruby_ore` → `Dropped 1 [Ruby]`
  - `hiddenyears:blocks/crusher` → `Dropped 1 [Crusher]`
  - `hiddenyears:chests/desert_pyramid` → `Dropped 7 items`
  - `hiddenyears:entities/scorpion` → `Dropped 3 [Scorpion Pincers]`
  - `hiddenyears:blocks/darkish_red_flower` → `Dropped 1 [Darkish Red Flower]`

#### 8.7.7 更新后的数字

| 项 | 8.2 时 | 现在 |
|---|---:|---:|
| Java 物品 | 185 | 186（+`record_mutas`） |
| Java 方块 | 65 | 64（−`ruby_bricks`） |
| 战利品表 | 0 | 156 |
| 原版类型配方 | 0 | 203（另有 112 条被未实现物品/酿造流程挡住） |
| 语言 | 2 | 6 |
| 方块属性 | 全裸 | 64 个全覆盖 |
#### 8.7.8 原版类型配方（对应审计 §2.4 / §3-2）

- 基岩 315 条 → **移植 203 条**：`crafting_shaped` 与 `crafting_shapeless` 共 193 条（`data/hiddenyears/recipe/crafting/`）、`smelting` 6 条（`recipe/smelting/`）、`smithing_transform` 4 条（`recipe/smithing/`）
- **丢弃 112 条**，分两类：
  - **102 条**引用了 Java 尚未实现的物品（`magic_fuel`×7、`medicine_*`×9、`desert_herbpot*`、`*_spear`、`*_crossbow`、`*_arrow`、护甲等）。等对应物品补齐后重跑转换脚本即可
  - **10 条** `recipe_brewing_container`：Java 的酿造表不是数据驱动的，要用 `RegisterBrewingRecipesEvent` 写代码。其中 9 条依赖 `desert_herbpot*`（物品未实现），1 条（`potion + magic_origin → complex_potion`）与 Java 现有的 `MagicBrewingStandBlock` 流程重叠，需先定语义
- 转换中处理掉的差异：
  - 无命名空间的 id 补 `minecraft:`（`"item":"stick"` → `minecraft:stick`）
  - 不平整的 pattern 右侧补空格到等宽（基岩允许 `["XXX"," #"," #"]`，Java 要求等宽）
  - 遗留 id：`minecraft:planks/log/wool` → 对应 `#minecraft:*` 标签；`minecraft:dye`+data 15 → `minecraft:bone_meal`；`minecraft:bed` → `#minecraft:beds`；`minecraft:copper_nugget` → `hiddenyears:copper_nugget`
  - `recipe_furnace` 的 `tags` 里含 smoker/campfire，Java 只生成了 `minecraft:smelting`（烟熏/营火版未生成）；经验/时间固定 0.1 / 200（基岩数据里没有）
  - 文件名取 identifier 的 path 段并清洗非法字符（`hr:netherite_to_gold`、`minecraft:copper_nugget_from_dust` 这类外部命名空间会导致 Windows 上出现 ADS 文件）
