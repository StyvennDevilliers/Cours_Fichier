package fr.btsciel;

import java.io.IOException;
import java.nio.file.*;

public class Creation {
    public static void creation() {
        Path chemin = Paths.get("c:/temp/bts");
        Path chemin2 = Paths.get("c:/temp/bts/bts1");
        Path chemin3 = Paths.get("c:/temp/bts/bts2");
        DirectoryStream<Path> stream = null;

        try {
            Files.deleteIfExists(Paths.get("c:/temp/bts/bts1/prog.txt"));
            Files.deleteIfExists(Paths.get("c:/temp/bts/bts1/reseau.txt"));
            Files.deleteIfExists(Paths.get("c:/temp/bts/bts2/progdure.txt"));
            Files.deleteIfExists(Paths.get("c:/temp/bts/bts2/reseauchiant.txt"));
            Files.deleteIfExists(Paths.get("c:/temp/bts/bts2/c#long.txt"));
            Files.deleteIfExists(chemin2);
            Files.deleteIfExists(chemin3);
            Files.deleteIfExists(chemin);

        } catch (IOException e) {
            System.err.println(e.getMessage() + " Impossible a detruire.");
        }

        try {
            Files.createDirectory(chemin);
            Files.createDirectory(chemin2);
            Files.createDirectory(chemin3);
            Files.createFile(Paths.get("c:/temp/bts/bts1/prog.txt"));
            Files.createFile(Paths.get("c:/temp/bts/bts1/reseau.txt"));
            Files.createFile(Paths.get("c:/temp/bts/bts2/progdure.txt"));
            Files.createFile(Paths.get("c:/temp/bts/bts2/reseauchiant.txt"));
            Files.createFile(Paths.get("c:/temp/bts/bts2/c#long.txt"));

        } catch (IOException e) {
            System.err.println(e.getMessage() + " Impossible a creer.");
        }

        try {
            stream = Files.newDirectoryStream(chemin);
        } catch (IOException e) {
            System.err.println("Erreur lors de la lecture du chemin ! " + e.getMessage());
        }

        for(Path p : stream) {
            System.out.println(p);
        }
        try {
            stream = Files.newDirectoryStream(chemin2);
        } catch (IOException e) {
            System.err.println("Erreur lors de la lecture du chemin ! " + e.getMessage());
        }

        for(Path p : stream) {
            System.out.println(p);
        }
        try {
            stream = Files.newDirectoryStream(chemin3);
        } catch (IOException e) {
            System.err.println("Erreur lors de la lecture du chemin ! " + e.getMessage());
        }

        for(Path p : stream) {
            System.out.println(p);
        }
    }
}
