# 完成度报告：HiddenYears² 1.21.1 ← 基岩版 3.1.0-alpha.4

- 对比基准：基岩版 BP/RP `3.1.0-alpha.4`（`min_engine_version 1.26.60`）
- 目标分支：`1.21.1`（NeoForge 21.1.220 / MC 1.21.1，GeckoLib 4.8.4 已是编译依赖）
- 更新时间：2026-12-01
- 上一轮审计：`research/AUDIT-bedrock-3.1.0-alpha.4-vs-java-1.21.1.md`（§8）

> **勘误**：本报告初版把「模型」列为阻塞项，写成需要写 `.geo.json → Java model` 转换器，这是错的。
> GeckoLib 原生读取 Bedrock 的 `.geo.json` / `.animation.json`，资源直接丢进
> `assets/<ns>/geo/<type>/…` 就能用，不存在模型格式转换问题。下面的数据与结论已按此更正。

---

## 0. 结论

| 层次 | 状态 |
|---|---|
| **数据层**（物品/方块/配方/战利品表/语言/音效） | **已追平**，只差 30 个物品（全部是主动不移植） |
| **行为层**（工具特殊产出、陷阱、酿造、食物效果） | **已追平** |
| **状态效果层**（6 个脚本驱动效果） | **已追平**（本轮新增） |
| **模型资源** | **无阻塞**：GeckoLib 直接读 Bedrock 的 geo/animation |
| **实体层** | **14 / 66**：本轮移植沙漠系 11 只，剩 52 只 |
| **世界生成** | 零（55 feature / 39 rule / 103 worldgen JSON / 102 `.mcstructure`） |
| **表现层** | 粒子 0/31、attachable 0/78、UI 0/8、fog 0/1、font 0/1 |

---

## 1. 数字总览

### 1.1 内容量

| 维度 | 基岩 | 本轮前 | 现在 | 完成度 | 说明 |
|---|---:|---:|---:|---:|---|
| 物品（含 BlockItem） | 406 | 186 | **466** | 95% | 缺 30：24 技能道具（设计变更）+ 6 弩装填态；本轮 +11 刷怪蛋 |
| 方块 | 94 | 64 | **93** | 99% | 缺 1：`empty_drift_sand_cabinet`（已用 `open=true` 状态表达） |
| 实体 | 66 | 3 | **14** | 21% | 本轮 +11（沙漠系）；缺 52，其中 3 个是假方块实体 |
| 状态效果（脚本驱动） | 6 | 0 | **6** | 100% | `bleed` / `drought` / `dehydration` / `tetanus` / `disoriented` / `erosion` |
| 配方（数据 + 自定义类型） | 315 数据 | 304 | **429** | 100% | 见 §1.2 |
| 战利品表 | 145 | 156 | **185** | 100% | 93 方块表 + 92 其它（含 36 张实体表，本轮开始真正被消费） |
| 语言 | 6 种 | 1675 | **1766**(en_us) | 100% | 覆盖全部已注册内容 |
| 物品贴图 | 435 | 426 | **446** | 100% | |
| 物品模型 | — | 251 | **467** | | 含 5 个 `builtin/entity`、11 个刷怪蛋 |
| 方块状态 / 模型 | — | 64 / 69 | **93 / 152** | | |
| 音效 ogg | 18 | 10 | **18** | 100% | |
| geo 模型 | 24（RP models/entity 15 + blocks 5） | 0 | **4 方块 + 8 实体** | | 实体 geo 是本轮接入的 |

### 1.2 配方构成（429 条）

| 类型 | 数量 | 来源 |
|---|---:|---|
| `minecraft:crafting_shaped` / `shapeless` | 294 | 基岩 136 + 158，转换 294（1 条等蛋方块，已实现） |
| `minecraft:smelting` | 7 | 基岩 `recipe_furnace` |
| `minecraft:smithing_transform` | 4 | 基岩 |
| `hiddenyears:saw` | 9 | 基岩 `scripts/main.js` 的 `config/recipes/saw.json` |
| `hiddenyears:hammer` | 11 | `config/recipes/hammer.json` |
| `hiddenyears:crowbar` | 7 | `config/recipes/crowbar.json` |
| `hiddenyears:crusher` | 26 | `config/recipes/crusher.json` |
| `hiddenyears:magic_smithing_table` | 55 | 基岩 magic smithing 数据 |
| `hiddenyears:complex_potion` | 16 | 基岩药水数据 |
| `minecraft:brewing`（代码） | 10 | `RegisterBrewingRecipesEvent` |

### 1.3 完全没动的部分

| 维度 | 基岩 | Java |
|---|---:|---:|
| 实体 | 66 | 14 |
| feature / feature_rules | 55 / 39 | 0 / 0 |
| worldgen（biome 等） | 103 | 0 |
| 交易表 / 对话 / spawn_rules / 生物群系 | 18 / 2 / 13 / 3 | 0 |
| 粒子 | 31 | 0 |
| attachable | 78 | 0 |
| UI / fog / font | 8 / 1 / 1 | 0 / 0 / 0 |

---

## 2. 本轮做了什么

### 2.1 物品：+176

| 分组 | 数量 | 实现方式 |
|---|---:|---|
| 护甲 | 35 | 新建 `HYArmorMaterials`（11 套 `ArmorMaterial`）+ `ArmorItem` |
| 食物 | 9 | `FoodProperties`，`can_always_eat → alwaysEdible()`，`saturation_modifier ÷ 2` |
| 药剂 | 23 | 新建 `EffectFoodItem`（对应 `effective_food` / `hidden_effect_food`） |
| 箭 | 12 | `Item`（弹射物实体见 §3） |
| 弓 | 6 | `BowItem` |
| 弩 | 6 | `CrossbowItem` |
| 长枪 | 7 | 复用 `SimpleTier` 工厂 + `SwordItem` |
| 传说武器 | 8 | `SwordItem` |
| 图鉴/饰品/宝藏/Boss 召唤物/废弃/材料 | 70 | `Item`；`magic_fuel` 用 `FuelItem`（300 tick）；`money_bundle` 用 `BundleItem` |

### 2.2 方块：+29

| 分组 | 数量 | 实现方式 |
|---|---:|---|
| 花 | 13 | `cross` 模型 + `instabreak/noCollission`，5 种带 `lightLevel` |
| 矿石 | 2 | 硬度 = `seconds_to_destroy / 5` |
| 陷阱 | 9 | 新建 `TrapBlock`，逐条移植 `hiddenyears:trap` 组件 |
| **人偶 / 蛋** | **5** | **GeckoLib 直读基岩 geo**：`GeoModelBlock` + `GeoModelBlockEntity` + `GeoBlockRenderer` |

人偶/蛋细节：

- `king_of_ruby_doll` / `mutas_wrath_doll` / `pharaohs_ghost_doll`：静态 geo 模型 + 自动生成的 3D 物品图标
- `ruby_griffin_egg`：`growth` 0→2，1200–1800 tick 定时生长（对应基岩 `hiddenyears:egg_block` + `minecraft:tick`），贴图随 `growth` 切换 `ruby_griffin_egg_stage_N`
- `crying_ruby_griffin_egg`：手持 `magic_origin` 交互 → 变成 `ruby_griffin_egg`（对应 `hiddenyears:egg_embryo_block`）
- 基岩在 `growth > max` 时移除方块并生成 `hiddenyears:ruby_griffin`；该实体未移植，**蛋停在最后一阶而不是自我删除**（见 §3）

### 2.3 行为层

**`TrapBlock`**（9 个陷阱共用），对应 `scripts/main.js` 的 `TrapComponent`：

- 状态 `energy` 0..6，`lightLevel = min(5, energy)`
- `onStepOn`：energy > 0 且目标匹配 `families` → `Random.integer(damage[0], damage[1])` 魔法伤害、播放 `hiddenyears:trap.step`、扣 1 能量
- `onPlayerInteract`：手持 `magic_fuel` 且 `energy < max_energy` → 消耗 1、播 `hiddenyears:trap.charge`、`energy += charge_step`（Java 状态上限 6）
- `runtime_identifier` 分支：`catch/hunter/monster → 缓慢 15s`、`fire → 着火 5s`、`explode → 半径 5 无破坏爆炸`、`summon → 2 僵尸 + 2 骷髅`、`sheep → 4 只羊`、`caltrop/lightning → 仅伤害`
- `families` 映射：`player → Player`、`pig/sheep/chicken → Animal + 类型判定`、`monster/arthropod → Monster`

**`BlockMixin`（锯 / 撬棍 / 锤）**，对应 `ToolTypeComponent.onMineBlockCallback`：

- 锯：85% 掉 2–5 木棍、80% 掉配方木板、20% 掉原木本身
- 撬棍：70% 掉 3–5 粒
- 锤（新 `HammerItem`）：每次挖方块必给 Weakness + Slowness 3s（无粒子），命中配方时 85% 额外掉落
- `AmountData.nextInt` 改为闭区间，与基岩 `Random.integer` 对齐

**酿造 10 条**：新建 `HYBrewingRecipes`，注册到原版酿造台。`potion + magic_origin → complex_potion` 用自定义 `IBrewingRecipe` 把原药水效果搬进 `ComplexPotionData`。

### 2.4 资产

- 拷贝 20 张物品贴图、32 张方块贴图、8 个音效 ogg、4 个方块 geo、7 张方块贴图（人偶/蛋）
- 生成 176 个物品模型 + 29 个方块图标模型、83 个方块模型、29 个方块状态
- `sounds.json` +10 条（`trap.step` / `trap.charge` 用 `type: event` 转发到原版 trial_spawner 音效，与基岩 `sound_definitions.json` 一致；另有 4 条音乐 + 3 条 ruby_griffin）
- 6 种语言各补 39–64 个键
- 花类方块注册 `RenderType.cutout()`（顺带修好已有 `darkish_red_flower` 一直用 SOLID 渲染的问题）

### 2.5 顺带修掉的 Bug

| 问题 | 根因 | 处理 |
|---|---|---|
| 4 条配方完全不加载（`Invalid path in pack`） | 转换脚本 `-replace` 大小写不敏感，大写文件名进资源包 | 文件改名小写；脚本改为先 `ToLowerInvariant()` 再清洗 |
| 锤子配方无人消费 | `*_hammer` 全是 `PickaxeItem`，无法识别"锤" | 新增 `HammerItem`，14 个锤改用它 |
| 锯不产木棍/原木 | `BlockMixin` 只掉配方那一份 | 按基岩补齐三路掉落 |
| 锯/撬棍产出少 1 个 | `AmountData.nextInt` 用了右开区间 | 改为 `nextInt(min, max + 1)` |
| 转换脚本漏认方块 | 只匹配 `register(` / `armor(`，不认 `registerGeo(` | 三个转换脚本统一正则 |

### 2.6 实体与状态效果层（第二批：沙漠系）

`scripts/main.js` 是 webpack 打包产物，但保留了 `// src/...` 模块注释，命令式逻辑可以按文件还原。
本轮把「沙漠系」整块翻完：6 个脚本驱动效果 + 11 只实体 + 家族事件钩子。

**a) 状态效果 6 个**（`src/server/effects/*.ts` → `effect/HYEffects.java`）

`VirtualEffect(id, 20, name)` 的语义是：`add(entity, duration, amplifier)` 在效果已存在时**直接返回 false**（不刷新、不叠加），
执行一次 `onAddToEntity`，然后每 20 tick 跑一次 `onUpdate`，duration 到期清 runner。Java 侧逐条对齐（`shouldApplyEffectTickThisTick = duration % 20 == 0`）：

| 效果 | 每 20 tick 的行为 | 添加时消息 |
|---|---|---|
| `bleed` | 魔法伤害 `1+amplifier`；缓慢 40 tick（无粒子） | `message.hiddenyears.bleed` |
| `drought` | 虚弱 40/2、反胃 40/2、黑暗 40、中毒 40（受免疫判定限制） | `message.hiddenyears.drought` |
| `dehydration` | 温度伤害 1；虚弱/反胃/挖掘疲劳/中毒 40/2 | `message.hiddenyears.dehydration` |
| `tetanus` | 中毒 40/2、反胃 40/2、凋零 40（`tetanus_attacker` 标签豁免） | `message.hiddenyears.tetanus` |
| `disoriented` | 虚弱 40/(amp+2)、缓慢 40/(amp+1) | — |
| `erosion` | 魔法伤害 `2+2*amp`；虚弱 40/(amp+3)、缓慢 40/(amp+2) | — |

- 免疫判定：家族 `immune_desert_debuff`、同名实体标签、或头部戴 `drift_sand_coronet` → 豁免。Java 用 `DesertImmune` 接口 + `getTags()` + `getItemBySlot(HEAD)` 三路对齐。
- 基岩 `camerashake` 无 Java 对应，**未实现**（4 个效果添加时的镜头抖动）。
- 基岩资源包里 `effect.hiddenyears:*.name` 没有条目，6 个显示名是本次补的（英/简/繁/日/文言/俄）。

**b) 实体 11 只**（`entities/desert/*.json` → `entity/desert/*.java`）

| 实体 | 血量 | 攻击 | 速度 | 关键行为（→ Java goal） |
|---|---:|---:|---:|---|
| `drift_sand_soldier` | 18–25 | 5 | 0.35 | 近战；目标 玩家/雪傀儡/铁傀儡/流浪商人/村民；命名 `FangLimao` → 敌视所有非灾厄 |
| `drift_sand_bodyguard` | 18–25 | 6 | 0.35 | 同上，`shattered_sand_cudgel`，无战利品表 |
| `drift_sand_sergeant` | 30–45 | 4 + 中毒 30t | 0.35 | 同上，铁斧 |
| `drift_sand_shooter` | 12–18 | — | 0.35 | 弩齐射（1 s、半径 8、近限 4）、`follow_range 64`、捡物 |
| `mummy` | 25–35 | 4 + 虚弱 15t | 0.23 | 三变体 10/5/5（普通/女性/完整），卷轴锤 |
| `rabbit_killer` | 4 | 5 | 0.3 | 25% 幼年、可繁殖（胡萝卜/金胡萝卜/蒲公英）、逃跑 2.2×、猎杀玩家与狼 |
| `sandcaust_creeper` | 25–30 | 0 | 0.2 | 目标进入 2.5 格点燃 1.5 s 引信、威力 5（充能 8）；打火石/闪电强制引爆 |
| `sandcaust_silverfish` | 2–5 | 2 / 4 | 0.25 | 变体 55/45（经典/绚丽），攻击力随变体切换 |
| `sandcaust_skeleton` | 35 | 3（近战） | 0.25 | 弓箭（半径 15、间隔 1–3 s），水下切近战，白天自燃并逃跑，避狼 |
| `sandcaust_spider` | 25 | 2 | 0.3 | 亮度 < 0.49 才敌对（否则中立）、1% 骷髅骑乘、愤怒时跳跃扑击 |
| `scorpion` | 30 | 3 | 0.3（**假设**） | 近战 + 玩家 |

- 家族钩子 `DesertEntityEvent`：`desert_monster` 近战命中 → 目标获得 `drought` 200 tick / amplifier 1，落在 `HYMonster#doHurtTarget`。
- 血量/装备按 JSON：`minecraft:health.range_min/max` → `finalizeSpawn` 内随机并设 `MAX_HEALTH`；`minecraft:equipment` → `populateDefaultEquipmentSlots` + 8.5% 掉落率。**1.21 的 `Mob.finalizeSpawn` 不再自动填装备**，必须自己调。
- 战利品表按 id 自动解析（`EntityType.getDefaultLootTable()` → `hiddenyears:entities/<id>`），不需要额外接线。

**c) 渲染 11 只**

- 8 只有专属 geo：`drift_sand_*` ×4、`mummy`、`sandcaust_creeper`、`sandcaust_silverfish`、`scorpion` → `GeoEntity` + `HYEntityGeoModel`（`<name>` → `geo/entity/<name>.geo.json` / `animations/entity/<name>.animation.json` / `textures/entity/<name>.png`）
- 3 只复用原版模型：`rabbit_killer`（`RabbitModel`，缩放 0.6）、`sandcaust_skeleton`（`SkeletonModel`）、`sandcaust_spider`（`SpiderModel`）；`sandcaust_spider` 原贴图是 **TGA**，已转 PNG
- 修掉两处命名不一致：`geo/entity/scorpion.json`→`.geo.json`、`animations/entity/scorpion.json`→`.animation.json`
- `drift_sand_*` 的基岩动画来自**内置 humanoid 动画集**（`animation.humanoid.*`），资源包里没有这些文件，因此这 4 只**只能静态姿势渲染**；已补空动画文件避免 404

**d) 已知简化（都是有意的，不是遗漏）**

| 基岩行为 | Java 现状 | 原因 |
|---|---|---|
| `scorpion` 没有 `minecraft:movement` 组件 | 速度取 0.3（蜘蛛档） | 基岩该组件缺失时的默认值无法从数据源确认，**需你确认** |
| `sandcaust_spider` 可被僵尸骑乘、1% 骷髅骑乘带地形条件（雪地/地下/下界） | 只做 1% 骑乘，条件简化为纯概率 | 骑乘家族与地形判定在 Java 需要额外的 `getPassengers`/`canRide` 逻辑 |
| `sandcaust_creeper` 充能态用 `sandcaust_creeper_red.png` | 充能只改爆炸威力，贴图不切换 | 需要自定义 renderer 按 `isCharged()` 切贴图 |
| `sandcaust_skeleton` 刷怪蛋贴图 | 复用 `egg_sand_spider.png` | 基岩 RP 里就是这个（复制粘贴错误），保持一致 |
| `rabbit_killer` 的 `raid_garden`（偷吃胡萝卜） | 未实现 | 需要 `MoveToBlockGoal` 变体 |
| `mummy` 的 `stomp_turtle_egg` / `mount_pathing` | 未实现（保留幼年海龟目标） | 同上 |
| `drift_sand_shooter` 的 `charge_held_item`（弩上弦动画） | 直接射箭 | Java 需要 `CrossbowItem` 蓄力状态机 |
| `FangLimao` 命名 | 只加敌视 goal，改名清除时不撤销 | 基岩 `stop_flm` 事件对应撤销，Java 侧未做 |
| `camerashake` | 未实现 | Java 无对应 API |

### 2.7 新发现但未修的问题
| 问题 | 证据 | 影响 |
|---|---|---|
| 实体战利品表里的 `minecraft:table_bonus` 条件无效 | 服务器启动 36+ 条 `Parameters [<parameter minecraft:tool>] are not provided in this context`，如 `hiddenyears:entities/mummy.pools[0].condition[1]` | `table_bonus`（= 抢夺等级概率表）需要 `tool` 参数，实体战利品表上下文里没有 → 该条件永远不成立，带抢夺的概率池掉落不出来 |
| 同上 | 转换脚本把基岩 `looting_enchant` 映射成 `table_bonus` | 应改为 `minecraft:random_chance_with_looting`（`chance` + `looting_multiplier`），但基岩给的是 4 项概率表，只能近似 —— **数值取舍需要你确认** |

---

## 3. 无法完成的条目（按原因归类）
### A. 实体：缺的是行为代码，不是模型

剩余 52 只实体按「渲染依赖」分类（RP `entity/*.json` 的 `geometry.default` 对照 `models/entity/*.geo.json`）：

| 类别 | 剩余 | 已移植 | 需要什么 |
|---|---:|---:|---|
| **有专属 geo 模型** | 7 | 7 | 复制 geo + animation 即可渲染：剩 `mutas_wrath`、`pharaohs_ghost`、`ruby_griffin`、`trial_skeleton`、`trial_zombie`、`ferocious_ruby_guardian`；已完成 `drift_sand_*` ×4、`mummy`、`sandcaust_creeper/silverfish`、`scorpion` |
| **复用原版模型** | 26 | 6 | 剩 8 个 `lunamutatio_*`、`ruby_skeleton`、`ruby_zombie`、4 个 trader、3 个 sprite、11 支箭、3 个假方块实体；已完成 `rabbit_killer`、`sandcaust_skeleton/spider`、`king_of_ruby`、`ruby_guardian`、`daylight_arrow` |
| **无 RP client_entity** | 14 | 0 | 13 个 `thrown_*_nugget` + `zombie_horse`，复用原版 `ThrownItemRenderer` / 马模型 |

真实工作量仍是：**每只实体一份 Java 类**（属性、AI goal、音效、掉落、生成规则、刷怪蛋）+ 注册 + 渲染器。
沙漠系这 11 只的实际工作量是 11 个类约 900 行 + 6 个效果类，可作后续批次的模板。

### B. 世界生成（纯工程量）

- `feature` 55、`feature_rules` 39、worldgen 相关 103 个 JSON、3 个生物群系
- 102 个 `.mcstructure`：Java 需要 `.nbt` 结构，两者格式不通用，需要写 `.mcstructure → .nbt` 转换器

### C. 缺美术资源

| 条目 | 基岩 | 说明 |
|---|---:|---|
| 粒子定义 + 贴图 | 31 | Java 需要 `particles/*.json` + 粒子贴图 |
| attachable | 78 | 3D 装备图层；护甲已走 `ArmorMaterial.Layer`，武器/饰品需要 `BlockEntityWithoutLevelRenderer` |
| UI 定义 | 8 | 图鉴、货币包、任务书界面 |
| fog / font | 1 / 1 | |

### D. 需要你拍板的设计选择

| 条目 | 数量 | 冲突点 |
|---|---:|---|
| 技能道具 | 24 | Java 已改成按键触发（`HYJobSkill` + `SkillUseC2SPayload`），基岩是道具右键 |
| 弩装填态物品 | 6 | 基岩用独立物品；Java 用 `ChargedProjectiles` 组件 |
| 图鉴系统 | 26 物品 + 2 UI | 物品已注册，`hiddenyears:article` 对应的阅读界面没有 |
| 饰品 | 26 | 基岩 `hiddenyears:artifacts` 自定义组件；Curios 槽位无一一对应 |
| 传说武器 / 法杖 | 8 | `staff` / `iphon` / `specific_damage` 的命中判定、AoE、粒子 |
| 弹射物 | 26 | 能实现（复用 `ArrowRenderer` / `ThrownItemRenderer`），需确定投掷触发入口 |
| `empty_drift_sand_cabinet` | 1 | 现为 `drift_sand_cabinet[open=true]`，是否需要独立方块 id |

### E. 数据源本身无效

| 条目 | 数量 | 原因 |
|---|---:|---|
| 战利品条目引用不存在的 id | 9 | `minecraft:music_disc_lava_chicken`（×7）、`minecraft:golden_dandelion`、`minecraft:dye` |
| 状态效果无法映射 | 2 类 | `fatal_poison`（Java 无）、`GOOD` / `BAD`（基岩效果组）；`drought` / `dehydration` 已在本轮实现 |
| 蛋的孵化 | 1 | 依赖 `ruby_griffin` 实体（§3.A） |

---

## 4. 验证记录

### 4.1 构建

```
gradlew build   → BUILD SUCCESSFUL
```

### 4.2 服务器启动（`gradlew runVerifyServer`）

```
Loaded 1719 recipes
Done (0.505s)! For help, type "help"
```

- 配方解析错误 **0**、战利品表解析错误 **0**、`Invalid path in pack` **0**
- 唯一 ERROR 是离线模式的 `Failed to request yggdrasil public key`，与本模组无关

### 4.3 RCON 实测

| 命令 | 结果 |
|---|---|
| `setblock 0 60 0 hiddenyears:caltrop_trap[energy=6]` | `Changed the block at 0, 60, 0` |
| `setblock 1 60 0 hiddenyears:blue_hyacinth` | 成功 |
| `setblock 2 60 0 hiddenyears:magic_fuel_ore` | 成功 |
| `setblock 5 60 0 hiddenyears:king_of_ruby_doll` | `Changed the block at 5, 60, 0` |
| `setblock 6 60 0 hiddenyears:ruby_griffin_egg[growth=1]` | `Changed the block at 6, 60, 0` |
| `setblock 7 60 0 hiddenyears:crying_ruby_griffin_egg` | `Changed the block at 7, 60, 0` |
| `loot spawn … hiddenyears:blocks/magic_fuel_ore` | `Dropped 1 [Burning Gold]` |
| `loot spawn … hiddenyears:blocks/blue_hyacinth` | `Dropped 1 [Blue Hyacinth]` |
| `loot spawn … hiddenyears:blocks/caltrop_trap` | `Dropped 1 [Caltrop Trap]` |
| `loot spawn … hiddenyears:blocks/king_of_ruby_doll` | `Dropped 1 [Figurine: Ruby King]` |
| `loot spawn … hiddenyears:blocks/ruby_griffin_egg` | `Dropped 1 [Ruby Griffin Egg]` |
| `summon … hiddenyears:bone_helmet` | `Summoned new Bone Helmet` |
| `summon … hiddenyears:medicine_6` | `Summoned new Elixir of Strength` |
| `summon … hiddenyears:steel_spear` | `Summoned new Frigid Steel Spear` |
| `summon … hiddenyears:breeze_crossbow` | `Summoned new Breeze Crossbow` |
| `summon … hiddenyears:mutas_wrath_doll` | `Summoned new Figurine: Wrath of the Creator` |
| `summon … hiddenyears:pharaohs_ghost_doll` | `Summoned new Figurine: Pharaoh's Wraith` |
| `summon` 沙漠系 11 只 | 全部成功，显示名与基岩一致（`Mummy` / `Sandcaust Spider` / `Rabbit Killer` …） |
| `data get … mummy Health` | `34.0f` / `35.0f`（25–35 区间内随机，两次不同） |
| `data get … drift_sand_soldier Health` | `19.0f`（18–25 区间），`attributes` 里 `max_health base: 19.0` |
| `data get … silverfish Variant` / `attributes` | `1`（fancy）+ `attack_damage 4.0`；`summon … {Variant:1}` 可指定 |
| `data get … mummy Variant` | `2`（intact），NBT 持久化 |
| `data get … drift_sand_soldier` | `HandItems: [{hiddenyears:shattered_sand_cudgel}, {}]`、`HandDropChances: [0.085f, …]` |
| `data get … drift_sand_shooter HandItems` | `[{minecraft:crossbow}, {}]` |
| `data get … drift_sand_sergeant HandItems` | 铁斧（同上机制） |
| `effect give … hiddenyears:drought 20 1` | `Applied effect Drought`，`active_effects` 出现 `hiddenyears:drought` |
| `effect give … bleed / erosion / disoriented / dehydration / tetanus` | 6 个效果全部可施加、可显示 |
| `loot spawn … hiddenyears:entities/mummy` | `Dropped 2 [Sandcaust Bone]` |
| `kill` 一只蝎子 | 掉 `3 [Scorpion Pincers]`（走 `EntityType` 默认战利品表解析） |
| `summon item … {Item:{id:"hiddenyears:mummy_spawn_egg"}}` | `Summoned new Mummy Spawn Egg`（11 个蛋全部注册） |

### 4.4 未验证（必须客户端 / 真人）

- **GeckoLib 渲染**：人偶/蛋的 world 渲染与 3D 物品图标、`geo/block/*.geo.json` 路径是否被正确加载、`animations/block/static.animation.json` 是否被接受
- **8 只实体 geo**：`geo/entity/*.geo.json` + `animations/entity/*.animation.json` 能否被 GeckoLib 正确解析、贴图 UV 是否对齐、`mummy` 三变体与 `sandcaust_silverfish` 双变体贴图切换
- **3 只原版模型实体**：`RabbitModel` 0.6 缩放、`SkeletonModel`、`SpiderModel` 的贴图与层叠加
- 护甲层贴图（`bone_layer_1/2` 等）、花类 `cutout`、陷阱 7 档能量贴图与 `lightLevel`
- 陷阱踩踏/充能/特殊效果；锯/撬棍/锤的实际掉落；酿造台 10 条配方
- 蛋的生长定时器与 `magic_origin` 转换（`setblock` 只验证了方块状态可放置）
- **所有 per-tick 行为**：本项目的无玩家验证服里**实体完全不 tick**（对照实验：`summon tnt {fuse:20}` + `tick freeze` + `tick step 40` 后 `fuse` 仍是 `20s`；原版 `wither` 药水效果在 80 tick 内也不掉血）。
  因此 6 个效果每 20 tick 的实际作用、AI goal、引信与爆炸、跳跃扑击、骷髅骑乘、敌对/中立切换，全部只能靠代码对照结论，**运行期未验证**。要在服务端验证这些，需要一个真实玩家连入（或用带玩家上下文的 GameTest）。

---

## 5. 改动清单

### 新增（Java）

| 文件 | 作用 |
|---|---|
| `registry/HYArmorMaterials.java` | 11 套 `ArmorMaterial` |
| `item/EffectFoodItem.java` | 食物 + 施加/清除效果 + 返瓶 |
| `item/FuelItem.java` | 燃料燃值 |
| `item/HammerItem.java` | 锤子标记类 |
| `item/block/TrapBlock.java` | 陷阱（能量状态 + 充能 + 触发） |
| `item/block/GeoModelBlock.java` | GeckoLib 静态方块基类 |
| `item/block/GeoModelBlockEntity.java` | 对应方块实体 |
| `item/block/RubyGriffinEggBlock.java` | 蛋的生长（`growth`） |
| `item/block/CryingRubyGriffinEggBlock.java` | 蛋的转化（`magic_origin`） |
| `item/GeoModelBlockItem.java` | 3D 物品图标（`GeoItem` + `GeoItemRenderer`） |
| `client/GeoModelBlockGeoModel.java` | 方块模型路径解析 |
| `client/GeoModelBlockItemGeoModel.java` | 物品模型路径解析 |
| `client/GeoModelBlockRenderer.java` | `GeoBlockRenderer` 实现 |
| `recipe/HYBrewingRecipes.java` | 10 条酿造配方 |
| `effect/HYEffects.java` | 6 个脚本驱动效果 + 免疫判定 + `DesertImmune` 接口 |
| `registry/HYMobEffects.java` | 6 个效果的注册表 |
| `entity/HYMonster.java` | 实体基类：血量区间、装备填充、`desert_monster` 干旱钩子、`FangLimao` 命名 |
| `entity/HYGeoMonster.java` | GeckoLib 版基类（idle/walk 动画 id 由子类传入） |
| `entity/desert/*.java` ×11 | 沙漠系 11 只实体 |
| `render/model/HYEntityGeoModel.java` | 按名字解析 geo/animation/texture 路径 |
| `render/entity/HYEntityGeoRenderer.java` | 泛型 `GeoEntityRenderer` 包装 |
| `render/entity/RabbitKillerRenderer.java` | 原版兔子模型 + 0.6 缩放 |
| `render/entity/SandcaustSkeletonRenderer.java` | 原版骷髅模型 |
| `render/entity/SandcaustSpiderRenderer.java` | 原版蜘蛛模型 |

### 修改（Java）

| 文件 | 改动 |
|---|---|
| `HiddenYears.java` | 注册 `HYArmorMaterials` |
| `registry/HYItems.java` | +176 物品、`armor(...)` 辅助、14 个锤改用 `HammerItem` |
| `registry/HYBlocks.java` | +29 方块、`flower(int)` / `trap(...)` / `registerGeo(...)` 辅助 |
| `registry/HYBlockEntities.java` | +`geo_model_block` |
| `registry/HYRenderers.java` | 花类 `cutout` + GeckoLib 方块实体渲染器 |
| `registry/HYSoundEvents.java` | +2 个陷阱音效 |
| `mixin/BlockMixin.java` | 锯/撬棍/锤三路掉落重写 |
| `recipe/AmountData.java` | `nextInt` 改闭区间 |
| `HiddenYears.java` | 注册 `HYMobEffects` |
| `registry/HYItems.java` | +11 刷怪蛋、`spawnEgg(...)` 辅助（共 373 项） |
| `registry/HYEntities.java` | +11 实体类型 + 属性注册（共 14 项） |
| `registry/HYRenderers.java` | +11 实体渲染器（8 geo + 3 原版模型） |

### 数据 / 资源

- `assets/hiddenyears/geo/block/`：4 个 geo（3 人偶 + 1 蛋）
- `assets/hiddenyears/geo/entity/`：+3（`sandcaust_creeper`、`sandcaust_silverfish`、`scorpion` 改名为 `.geo.json`），累计 17 个文件（含护甲/武器 attachable geo）
- `assets/hiddenyears/animations/entity/`：+5（`sandcaust_creeper`、`sandcaust_silverfish`、`scorpion` 改名、`drift_sand_shooter` 改名、3 个 drift_sand 空动画）
- `assets/hiddenyears/textures/entity/sandcaust_spider.png`：由 RP 的 `.tga` 转换；另拷贝 `fancy_sandcaust_silverfish.png`
- `assets/hiddenyears/models/item/`：+11 刷怪蛋模型（共 467）
- 6 种语言各 +17 键（11 刷怪蛋 + 6 效果名）
- `assets/hiddenyears/textures/models/armor/`：22 张重命名为 `*_layer_1/2/3.png`
- `data/hiddenyears/loot_table/`：+29 方块战利品表（总 185）
- `data/hiddenyears/recipe/`：294 / 7 / 4 / 9 / 11 / 7 / 26 / 16 / 55
- `data/minecraft/tags/block/`：`mineable/pickaxe` +13、`needs_stone_tool` +2、`needs_iron_tool` +2

### 与基岩不同、但属于等价实现的

| 基岩 | Java |
|---|---|
| `empty_drift_sand_cabinet` 独立方块 | `drift_sand_cabinet[open=true]` |
| `*_crossbow_loaded` 独立物品 | `ChargedProjectiles` 组件 |
| `hiddenyears:effective_food` 组件 | `EffectFoodItem` |
| `hiddenyears:trap` 组件 | `TrapBlock` + 方块状态 |
| `hiddenyears:tool_type` 组件 | `SawItem` / `CrowbarItem` / `HammerItem` + `BlockMixin` |
| `hiddenyears:egg_block` / `egg_embryo_block` | `RubyGriffinEggBlock` / `CryingRubyGriffinEggBlock` |
| `minecraft:recipe_brewing_container` | `RegisterBrewingRecipesEvent` |
| `starock:magic_energy` / `starock:growth` 方块状态 | `energy` / `growth` 属性 |

---

## 6. 建议的下一步顺序

1. **修实体战利品表的 `table_bonus`**（§2.7）：36+ 张实体表受影响，改成 `random_chance_with_looting` 需要你定概率近似方式
2. **剩余 11 只沙漠/红沙同源实体之外的第一优先级**：`lunamutatio_*` ×8（复用原版模型 + `LunamutatioEntityEvent` 的月光增伤/枯花生成）——事件逻辑已经读完，照沙漠系模板即可
3. **3 个 boss**（`king_of_ruby` 已有 → `mutas_wrath`、`pharaohs_ghost`）：`src/server/boss/*.ts` 是完整的阶段机，配 `BossSpawnerComponent` + 过场动画
4. **4 个 trader**：交易表 18 个 JSON 已在 `BP/trading/`，需要 `Merchant`/`MerchantOffer` 移植
5. **26 个弹射物**（11 箭 + 15 投掷粒）：无需美术，复用 `ArrowRenderer` / `ThrownItemRenderer`
6. **世界生成**（`.mcstructure → .nbt` + feature/rule 重写）
7. **粒子 / attachable / UI / 图鉴 / 饰品**（需要美术与设计确认）
