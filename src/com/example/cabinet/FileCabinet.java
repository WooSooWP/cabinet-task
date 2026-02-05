package com.example.cabinet;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class FileCabinet implements Cabinet {

    private final List<Folder> folders;

    public FileCabinet(List<Folder> folders) {
        this.folders = folders == null ? Collections.emptyList() : new ArrayList<>(folders);
    }

    @Override
    public Optional<Folder> findFolderByName(String name) {
        if (name == null) return Optional.empty();
        return flatten().filter(f -> name.equals(f.getName())).findFirst();
    }

    @Override
    public List<Folder> findFoldersBySize(String size) {
        if (size == null) return Collections.emptyList();
        return flatten().filter(f -> size.equals(f.getSize())).collect(Collectors.toList());
    }

    @Override
    public int count() {
        return (int) flatten().count();
    }

    private Stream<Folder> flatten() {
        return folders.stream().flatMap(this::flattenOne);
    }

    private Stream<Folder> flattenOne(Folder folder) {
        if (folder == null) return Stream.empty();

        Stream<Folder> self = Stream.of(folder);

        if (folder instanceof MultiFolder) {
            MultiFolder multi = (MultiFolder) folder;
            List<Folder> children = multi.getFolders();
            Stream<Folder> descendants = (children == null ? Stream.<Folder>empty() : children.stream())
                    .flatMap(this::flattenOne);
            return Stream.concat(self, descendants);
        }
        return self;
    }
}
