package fr.btsciel;


import clavier.In;

import java.io.IOException;
import java.nio.file.*;
import java.nio.file.attribute.BasicFileAttributes;

public class Creation {
    public static void creation() throws IOException {
        Path chemin = Paths.get("c:/temp/bts");

        try {
            Files.walkFileTree(chemin, new SimpleFileVisitor<Path>() {
                public FileVisitResult visitFile(Path file, BasicFileAttributes attrs) throws IOException {
                    Files.delete(file); // Supprime chaque fichier
                    return FileVisitResult.CONTINUE;
                }

                public FileVisitResult postVisitDirectory(Path dir, IOException exc) throws IOException {
                    Files.delete(dir); // Supprime le dossier après ses fichiers
                    return FileVisitResult.CONTINUE;
                }

            });
        } catch (IOException e) {
            System.err.println(e.getMessage() + " Impossible a detruire.");
        }
        try {
            Files.createDirectories(chemin);
            System.out.println("Dossier recréé : " + chemin);
        } catch (IOException e) {
            System.err.println(e.getMessage() + " - Impossible à créer.");
            return;
        }
        ajouterContenu(chemin);
    }

    public static void ajouterContenu(Path chemin) throws IOException {
        String nomSousDossier;
        String nomFichier;
        String choix;
        do {
            System.out.println("Que voulez-vous ajouter dans " + chemin.getFileName() + " ? (fichier/dossier/stop)");
             choix = In.readString().trim().toLowerCase();
            switch (choix) {
                case "fichier":
                    System.out.print("Nom du fichier : ");
                    nomFichier = In.readString().trim();
                    Path sousFichier = chemin.resolve(nomFichier);
                    if (!Files.exists(sousFichier)) {
                        Files.createFile(sousFichier);
                        System.out.println("Fichier cree : " + nomFichier);
                    }else {
                        System.out.println("Le fichier existe deja.");
                    }
                    break;

                case "dossier":
                    System.out.print("Nom du sous-dossier : ");
                    nomSousDossier = In.readString().trim();
                    Path sousDossier = chemin.resolve(nomSousDossier);
                    if (!Files.exists(sousDossier)) {
                        Files.createDirectory(sousDossier);
                        System.out.println("Sous-dossier cree : " + nomSousDossier);

                    }else {
                        System.out.println("Le dossier existe deja.");
                    }
                    ajouterContenu(sousDossier); // récursivité
                    break;

                case "stop":
                    System.out.println("Fin pour " + chemin.getFileName());
                    break;

                default:
                    System.out.println("Choix invalide. Essayez encore.");
            }
        } while (!choix.equals("stop"));
    }
}

