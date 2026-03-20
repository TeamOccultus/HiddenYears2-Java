package net.team_occultus.hiddenyears.bedrock_serializer;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.PackType;
import net.minecraft.server.packs.resources.ResourceManager;
import net.team_occultus.hiddenyears.HiddenYears;
import net.team_occultus.hiddenyears.resource.ClassLoaderResourceManager;

import java.io.IOException;

public class BedrockSerializer {
    public static  ResourceManager manager;
    public static void initBedrock(){
        try {
            manager = new ClassLoaderResourceManager(BedrockSerializer.class.getClassLoader(), HiddenYears.MODID, PackType.SERVER_DATA);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
    private static final Gson gson = new Gson();
    public static JsonObject getJson(ResourceLocation location){
        try{
            return gson.fromJson(BedrockSerializer.manager.getResource(location).get().openAsReader(), JsonObject.class);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
