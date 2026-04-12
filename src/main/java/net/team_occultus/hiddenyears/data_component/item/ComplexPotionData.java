package net.team_occultus.hiddenyears.data_component.item;

import com.mojang.datafixers.util.Pair;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.DynamicOps;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.effect.MobEffectInstance;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class ComplexPotionData {
    public final List<MobEffectInstance> effects;
    public ComplexPotionData(){
        this.effects=new ArrayList<>();
    }
    public ComplexPotionData(List<MobEffectInstance> effects){
        this.effects=new ArrayList<>(effects);
    }
    @Override
    public boolean equals(Object object){
        if(object!=null){
            ComplexPotionData data = (ComplexPotionData) object;
            return this.effects.equals(data.effects);
        }else{
            return false;
        }
    }
    @Override
    public int hashCode(){
        return Objects.hash(this.effects);
    }
    private static final Codec<List<MobEffectInstance>> LIST_CODEC_MOB = MobEffectInstance.CODEC.listOf();
    public static final Codec<ComplexPotionData> CODEC = new Codec<>() {
        @Override
        public <T> DataResult<Pair<ComplexPotionData, T>> decode(DynamicOps<T> ops, T input) {
            DataResult<T> in = ops.get(input,"effects");
            if(in.isSuccess()){
                Pair<List<MobEffectInstance>,T> data= LIST_CODEC_MOB.decode(ops,in.getOrThrow()).getOrThrow();
                return DataResult.success(new Pair<>(new ComplexPotionData(data.getFirst()),data.getSecond()));
            }else{
                return DataResult.error(()->"not a map");
            }
        }

        @Override
        public <T> DataResult<T> encode(ComplexPotionData input, DynamicOps<T> ops, T prefix) {

            ops.set(LIST_CODEC_MOB.encodeStart(ops,input.effects).getOrThrow(),"effects",prefix);
            return DataResult.success(prefix);
        }
    };
    public static final StreamCodec<RegistryFriendlyByteBuf,ComplexPotionData>STREAM_CODEC=new StreamCodec<>() {
        @Override
        public ComplexPotionData decode(RegistryFriendlyByteBuf buf) {
            List<MobEffectInstance> instances = new ArrayList<>();
            int size= buf.readInt();
            for(int i=0;i<size;++i){
                instances.add(MobEffectInstance.STREAM_CODEC.decode(buf));
            }
            return new ComplexPotionData(instances);
        }

        @Override
        public void encode(RegistryFriendlyByteBuf buf, ComplexPotionData data) {
            buf.writeInt(data.effects.size());
            for(int i=0;i<data.effects.size();++i){
                MobEffectInstance.STREAM_CODEC.encode(buf,data.effects.get(i));
            }
        }
    };
}
