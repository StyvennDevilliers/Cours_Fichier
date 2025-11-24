package fr.btsciel;

import java.io.IOException;
import java.nio.file.*;
import java.util.ArrayList;

public class Ihm {
    public static void main(String[] args) {
        ArrayList<Path> fichier = new ArrayList <Path>();
        ArrayList<Path> dossier = new ArrayList <Path>();
        Path monChemin = Paths.get("c:/temp");
        DirectoryStream<Path> stream = null;
        
        try {
            stream = Files.newDirectoryStream(monChemin);
        } catch (IOException e) {
            System.err.println("Erreur lors de la lecture du chemin ! " + e.getMessage());
        }
        
        for (Path p :stream) {
            if (p.toFile().isDirectory()){
                dossier.add(p);
            }else{
                fichier.add(p);
            }
        }
        
        for (Path p : fichier){
            try {
                System.out.println("-F " + p + " " + Files.size(p));
            } catch (IOException e) {
                System.err.println(e.getMessage());
            }
        }
        for (Path p : dossier){
            try {
                System.out.println("-D " + p + " " + Files.size(p));
            } catch (IOException e) {
                System.err.println(e.getMessage());
            }
        }

        try {
            Creation.creation();
        } catch (IOException e) {
            System.err.println(e.getMessage());
        }
    }
}
