/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package onitama.modele;

/**
 *
 * @author adrie
 */
public class Plateau {
    private Pion [][] cases;
    public int TAILLE = 5;
    
    public Plateau()
        {this.cases=new Pion[TAILLE][TAILLE];}
    
    public void initialiser()
        {this.cases= new Pion [][]{
    {new Pion("rouge", "disciple"), new Pion("rouge", "disciple"), new Pion("rouge", "maitre"), new Pion("rouge", "disciple"), new Pion("rouge", "disciple")},
    {null,null ,null ,null , null},
    {null,null , null,null ,null },
    {null,null ,null ,null ,null },
    {new Pion("bleu", "disciple"), new Pion("bleu", "disciple"), new Pion("bleu", "maitre"), new Pion("bleu", "disciple"), new Pion("bleu", "disciple")}
};
        }
    
    
    
    public boolean estDansPlateau(int l,int c)
        {return 0<=l && l<=4 && 0<=c && c<=4; }
    
    
    public Pion getPion(int l , int c)
        {return this.cases[l][c];}
    
    public void placer(int l, int c , Pion pion)
        {this.cases[l][c]=pion;}
    
   public Pion deplacer(int l, int c, int ld, int cd) {
    Pion pionCapture = this.cases[ld][cd];

    placer(ld, cd, this.cases[l][c]);
    placer(l, c, null);

    return pionCapture;
    
}
    
  public boolean estTempleAdverse(String couleur, int l, int c) {
    boolean templeBleu = l == 4 && c == 2;  // C5
    boolean templeRouge = l == 0 && c == 2; // C1

    return ("rouge".equals(couleur) && templeBleu)
        || ("bleu".equals(couleur) && templeRouge);
}
  
  
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
}
    

