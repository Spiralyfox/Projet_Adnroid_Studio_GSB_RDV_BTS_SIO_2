package com.example.gsb_rdv;

public class Rdv {
    private int idRdv;
    private String date;
    private String heure;
    private int idPro;


    public Rdv(int idRdv, String date, String heure, int idPro) {
        this.idRdv = idRdv;
        this.date = date;
        this.heure = heure;
        this.idPro = idPro;
    }

    // les get
    public int getIdRdv(){
        return this.idRdv;
    }

    public String getDate(){
        return this.date;
    }

    public String getHeure(){
        return this.heure;
    }

    public int getIdPro(){
        return this.idPro;
    }

    // les set
    public void setIdRdv(int a){
        this.idRdv = a;
    }
    public void setDate(String a){
        this.date = a;
    }

    public void setHeure(String a){
        this.heure = a;
    }

    public void setIdPro(int a){
        this.idPro = a;
    }

}
