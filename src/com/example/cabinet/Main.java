package com.example.cabinet;

import java.util.List;

public class Main {

    public static void main(String[] args) {
        Folder f1 = new SimpleFolder("docs", "SMALL");
        Folder f2 = new SimpleFolder("photos", "LARGE");

        MultiFolder root = new CompositeFolder("root", "MEDIUM", List.of(f1, f2));

        FileCabinet cabinet = new FileCabinet(List.of(root));

        System.out.println("Count: " + cabinet.count());
        System.out.println("Find docs: " + cabinet.findFolderByName("docs"));
        System.out.println("Large folders: " + cabinet.findFoldersBySize("LARGE"));
    }
}
