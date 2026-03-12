package net.team_occultus.hiddenyears.bedrock_serializer.entity;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.team_occultus.hiddenyears.bedrock_serializer.BedrockSerializer;

import java.io.IOException;

public class BedrockJsonMobEntity<T extends Mob> {
    private final JsonObject jsonObject;
    private final Class<T> entity;
    private final String formatVersion;
    private int sizeW,sizeH;
    protected BedrockJsonMobEntity(JsonObject jsonObject,Class<T> entity){
        this.jsonObject=jsonObject;
        this.entity=entity;
        this.formatVersion = jsonObject.get("format_version").getAsString();
    }
    private static final Gson gson = new Gson();
    public BedrockJsonMobEntity(ResourceLocation location,Class<T> entity) throws IOException {
        this(getJson(location),entity);
    }
    private static JsonObject getJson(ResourceLocation location){
        try{
            return gson.fromJson(BedrockSerializer.manager.getResource(location).get().openAsReader(), JsonObject.class);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
    public String getFormatVersion(){
        return this.formatVersion;
    }
    public EntityType.Builder<T> builder(EntityType.Builder<T> builder){
        return builder;
    }
}
