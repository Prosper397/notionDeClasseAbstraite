/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author prosper
 */

// Étant donné qu'on ne va pas instancier notre classe "Oeuvre", faisons d'elle une 
// classe abstraite.

// Une classe abstraite peut contenir des attributs, des méthodes et des signatures de méthodes.
public abstract class Oeuvre {
    // Attributs de la classe abstraite
    protected String titre;
    protected String auteur;
    protected double prix;
    
    // Le constructeur de la classe abstraite
    public Oeuvre(String titre, String auteur, double prix){
        this.titre = titre;
        this.auteur = auteur;
        this.prix = prix;
    }
    
    // 1e classe abstraite doit tjrs contenir 1e méthode abstraite
    
    // Signature de méthode 
    public abstract void Afficher();
    
    // Corps de la méthode Afficher
    public  void afficherDetails(){
    System.out.println("Titre :"+titre);
    System.out.println("Auteur:"+auteur);
    System.out.println("Prix:"+prix);
    }
}


// 1e méthode abstraite ne peut pas avoir de body