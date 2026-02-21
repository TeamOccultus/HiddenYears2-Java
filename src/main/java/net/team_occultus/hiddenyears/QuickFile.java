package net.team_occultus.hiddenyears;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import java.io.*;

public class QuickFile {
    public static final String path = "C:\\Users\\zhangjiafa\\Desktop\\hiddenyears2\\config\\recipes\\saw.json";
    public static final String makePath = "D:\\HiddenYears\\src\\main\\resources\\data\\hiddenyears\\recipe\\saw\\";

    public static void main(String[] args)throws IOException {
        recipeCustom();
    }
    public static void recipeCustom()throws IOException{
        BufferedReader reader = new BufferedReader(new FileReader(path));
        String content;
        StringBuilder builder = new StringBuilder();
        while((content= reader.readLine())!=null){
            builder.append(content).append('\n');
        }
        String type = "saw";
        String houZh = "json";
        var parser = JsonParser.parseString(builder.toString()).getAsJsonArray();
        int i=0;
        for(JsonElement element:parser){
            String p =makePath+type+i+'.'+houZh;
            File file = new File(p);
            file.createNewFile();
            PrintStream s = new PrintStream(file);
            JsonObject jsonObject= element.getAsJsonObject();
            jsonObject.addProperty("type",HiddenYears.MODID.concat(":").concat(type));
            s.println(jsonObject);
            ++i;
        }
    }
    public static void vRecipe()throws IOException{
        BufferedReader reader = new BufferedReader(new FileReader(path));
        String content;
        StringBuilder builder = new StringBuilder();
        while((content= reader.readLine())!=null){
            builder.append(content).append('\n');
        }
    }
}
