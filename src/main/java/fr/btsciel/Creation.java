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
                    Files.deleteIfExists(file); // Supprime chaque fichier
                    return FileVisitResult.CONTINUE;
                }

                public FileVisitResult postVisitDirectory(Path dir, IOException exc) throws IOException {
                    Files.deleteIfExists(dir); // Supprime le dossier après ses fichiers
                    return FileVisitResult.CONTINUE;
                }

            });
        } catch (IOException e) {
            System.err.println(e.getMessage() + " Impossible a detruire.");
        }
    }

    public static void ajouterContenu(Path chemin) throws IOException {
        String nomDossier;
        String nomSousDossier;
        String nomFichier;
        String again;
        do {
            System.out.println("Que voulez-vous ajouter dans " + chemin.getFileName() + " ? (fichier/dossier/stop)");
            String choix = In.readString().trim().toLowerCase();
            switch (choix) {
                case "fichier":
                    System.out.print("Nom du fichier : ");
                    nomFichier = In.readString().trim().toLowerCase();
                    if (!nomFichier.isEmpty()) {
                        Files.createFile(chemin.resolve(nomFichier));
                        System.out.println("Fichier créé : " + nomFichier);
                    }
                    break;

                case "dossier":
                    System.out.print("Nom du sous-dossier : ");
                    nomSousDossier = In.readString().trim().toLowerCase();
                    if (!nomSousDossier.isEmpty()) {
                        Path sousChemin = chemin.resolve(nomSousDossier);
                        Files.createDirectories(sousChemin);
                        System.out.println("Sous-dossier créé : " + nomSousDossier);
                        ajouterContenu(sousChemin, in); // récursivité
                    }
                    break;

                case "stop":
                    System.out.println("Fin pour " + chemin.getFileName());
                    break;

                default:
                    System.out.println("Choix invalide. Essayez encore.");
            }
        } while (true);
    }
}

