package net.team_occultus.hiddenyears.bedrock_serializer;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.PackResources;
import net.minecraft.server.packs.resources.Resource;
import net.minecraft.server.packs.resources.ResourceManager;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.function.Predicate;
import java.util.stream.Stream;

public class ClassResourceManager implements ResourceManager {
    private final String namespace;
    private final ClassLoader loader;
    private final Map<ResourceLocation,Resource> resources;
    public ClassResourceManager(ClassLoader loader,String namespace){
        this.loader =loader;
        this.namespace= namespace;
        for(){

        }
    }
    private static Map<ResourceLocation,Resource> findResources(String path){
        Resource resource= new Resource(PackResources.METADATA_EXTENSION,"12");
    }
    @Override
    public Set<String> getNamespaces() {
        return Set.of(this.namespace);
    }

    @Override
    public List<Resource> getResourceStack(ResourceLocation location) {
        return List.of();
    }

    @Override
    public Map<ResourceLocation, Resource> listResources(String p_215563_, Predicate<ResourceLocation> p_215564_) {
        return Map.of();
    }

    @Override
    public Map<ResourceLocation, List<Resource>> listResourceStacks(String p_215565_, Predicate<ResourceLocation> p_215566_) {
        return Map.of();
    }

    @Override
    public Stream<PackResources> listPacks() {
        return Stream.empty();
    }

    @Override
    public Optional<Resource> getResource(ResourceLocation p_215592_) {
        return Optional.empty();
    }
}
