package model;

public class Table {
    private int longueur;
    private int largeur;
    private String etat;
    private String couleur;

    private int getSurface() {
        return longueur * largeur;
    }

    public void setLongueur(int longueur) {
        this.longueur = longueur;
    }

    public void setLargeur(int largeur) {
        this.largeur = largeur;
    }

    public void setEtat(String etat) {
        this.etat = etat;
    }

    public void setCouleur(String couleur) {
        this.couleur = couleur;
    }

    public int getLongueur() {
        return longueur;
    }

    public int getLargeur() {
        return largeur;
    }

    public String getEtat() {
        return etat;
    }

    public String getCouleur() {
        return couleur;
    }
}
