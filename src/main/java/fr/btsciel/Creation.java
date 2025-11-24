package fr.btsciel;

import java.io.IOException;
import java.nio.file.*;
import java.nio.file.attribute.*;
import java.util.ArrayList;

public class Creation {
    public static void creation() throws IOException {
        ArrayList<String> sousDossiers = new ArrayList<>();
        sousDossiers.add("bts1");
        sousDossiers.add("bts2");
        ArrayList<String> fichiers = new ArrayList<>();
        fichiers.add("prog.txt");
        fichiers.add("long.txt");
        fichiers.add("notes.txt");
        Path chemin = Paths.get("c:/temp/bts");

        try {
            for (String dossier : sousDossiers) {
                Path path = chemin.resolve(dossier); // resolve() transforme un String en Path
                for (String fichier : fichiers) {
                    Files.deleteIfExists(path.resolve(fichier));  // delete les fichiers dans les dossiers
                }
                Files.deleteIfExists(path); // delete les dossiers
            }
            Files.deleteIfExists(chemin);
        } catch (IOException e) {
            System.err.println(e.getMessage() + " Impossible a detruire.");
        }

        try {
            for (String dossier : sousDossiers) {
                Path path = chemin.resolve(dossier);  // resolve() transforme un String en Path
                Files.createDirectories(path);  // creer le dossier

                for (String fichier : fichiers) {
                    Files.createFile(path.resolve(fichier));  // creer les fichiers dans le dossier
                }
            }
        } catch (IOException e) {
            System.err.println(e.getMessage() + " Impossible a creer.");
        }


    }
}
