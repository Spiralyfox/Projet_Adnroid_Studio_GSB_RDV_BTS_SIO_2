package com.example.gsb_rdv;

public class Professionnel {
    private int idPro;
    private String nom;
    private String prenom;
    private String type;
    private String mail;
    private String ville;
    private String codePostal;
    private String tel;

    public Professionnel(int idPro, String nom, String prenom, String type, String ville, String codePostal, String mail, String tel) {
        this.idPro = idPro;
        this.nom = nom;
        this.prenom = prenom;
        this.type = type;
        this.mail = mail;
        this.ville = ville;
        this.codePostal = codePostal;
        this.tel = tel;
    }

    // les get
    public int getIdPro(){
        return this.idPro;
    }

    public String getNom(){
        return this.nom;
    }

    public String getPrenom(){
        return this.prenom;
    }

    public String getType(){
        return this.type;
    }

    public String getMail(){
        return this.mail;
    }

    public String getVille(){
        return this.ville;
    }

    public String getCodePostal(){
        return this.codePostal;
    }

    public String getTel(){
        return this.tel;
    }

    // les set
    public void setIdPro(int a){
        this.idPro = a;
    }
    public void setNom(String a){
        this.nom = a;
    }

    public void setPrenom(String a){
        this.prenom = a;
    }

    public void setType(String a){
        this.type = a;
    }

    public void setMail(String a){
        this.mail = a;
    }
    public void setVille(String a){
        this.ville = a;
    }

    public void setCodePostal(String a){
        this.codePostal = a;
    }

    public void setTel(String a){
        this.tel = a;
    }



}
