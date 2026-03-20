package net.team_occultus.hiddenyears.resource;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.PackResources;
import net.minecraft.server.packs.PackType;
import net.minecraft.server.packs.resources.Resource;
import net.minecraft.server.packs.resources.ResourceManager;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.*;
import java.util.function.Predicate;
import java.util.stream.Stream;

public class ClassLoaderResourceManager implements ResourceManager {
    private final String namespace;
    private final ClassLoader loader;
    private final Map<ResourceLocation,Resource> resources;
    private final PackType type;
    private final PackResources source;
    public ClassLoaderResourceManager(ClassLoader loader, String namespace, PackType type,PackResources source)throws IOException{
        this.loader =loader;
        this.namespace= namespace;
        this.type=type;
        this.source=source;
        this.resources= findResources(type==PackType.SERVER_DATA?"data/":"assets/");
    }
    public ClassLoaderResourceManager(ClassLoader loader, String namespace, PackType type)throws IOException{
        this(loader,namespace,type,null);
    }
    private Map<ResourceLocation,Resource> findResources(String path)throws IOException {
        Map<ResourceLocation,Resource> resources = new HashMap<>();
        for (Iterator<URL> it = loader.getResources(this.namespace).asIterator(); it.hasNext(); ) {
            URL url =it.next();
            File file;
            try {
                file = new File(url.toURI());
            } catch (URISyntaxException e) {
                throw new RuntimeException(e);
            }
            if(file.isFile()){
                InputStream inputStream = url.openStream();
                resources.put(new ResourceLocation(this.namespace, path.concat(url.getFile())),
                        new Resource(this.source, () -> inputStream));
            } else if (file.isDirectory()) {
                Map<ResourceLocation,Resource> resources2= findResources(path.concat(file.getName()).concat("/"));
                this.resources.putAll(resources2);
            }
        }
        return resources;
    }
    public void close()throws IOException{
        for(Resource resource:resources.values()){
            resource.open().close();
        }
    }

    public PackType getType() {
        return type;
    }

    @Override
    public Set<String> getNamespaces() {
        return Set.of(this.namespace);
    }

    @Override
    public List<Resource> getResourceStack(ResourceLocation location) {
        return List.of(this.resources.get(location));
    }

    @Override
    public Map<ResourceLocation, Resource> listResources(String p_215563_, Predicate<ResourceLocation> p_215564_) {
        return this.resources;
    }

    @Override
    public Map<ResourceLocation, List<Resource>> listResourceStacks(String p_215565_, Predicate<ResourceLocation> p_215566_) {
        throw new RuntimeException("Don't have use");
    }

    @Override
    public Stream<PackResources> listPacks() {
        return Stream.of(this.source);
    }

    @Override
    public Optional<Resource> getResource(ResourceLocation location) {
        return Optional.of(this.resources.get(location));
    }
}
