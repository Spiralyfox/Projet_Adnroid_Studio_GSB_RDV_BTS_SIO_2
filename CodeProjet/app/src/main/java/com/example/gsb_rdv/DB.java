package com.example.gsb_rdv;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import com.example.gsb_rdv.Professionnel;

public class DB extends SQLiteOpenHelper {

    public static final String DATABASE_NAME = "planning.db";

    public static final String TABLE_PRO = "professionnel";
    public static final String COL_PRO_ID = "id_pro";
    public static final String COL_PRO_NOM = "nom";
    public static final String COL_PRO_PRENOM = "prenom";
    public static final String COL_PRO_TYPE = "type";
    public static final String COL_PRO_MAIL = "mail";
    public static final String COL_PRO_VILLE = "ville";
    public static final String COL_PRO_CP = "code_postal";
    public static final String COL_PRO_TEL = "tel";

    public static final String TABLE_RDV = "rdv";
    public static final String COL_RDV_ID = "id_rdv";
    public static final String COL_RDV_DATE = "date";
    public static final String COL_RDV_HEURE = "heure";
    public static final String COL_RDV_ID_PRO = "id_pro";


    public DB (Context context) {
        super(context, DATABASE_NAME, null, 1);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(CREATE_TABLE_PRO());
        db.execSQL(CREATE_TABLE_RDV());
    }


    private String CREATE_TABLE_PRO() {
        return "CREATE TABLE " + TABLE_PRO + " ("
                + COL_PRO_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                + COL_PRO_NOM + " TEXT NOT NULL, "
                + COL_PRO_PRENOM + " TEXT, "
                + COL_PRO_TYPE + " TEXT, "
                + COL_PRO_MAIL + " TEXT, "
                + COL_PRO_VILLE + " TEXT, "
                + COL_PRO_CP + " TEXT, "
                + COL_PRO_TEL + " TEXT"
                + ");";
    }

    private String CREATE_TABLE_RDV() {
        return "CREATE TABLE " + TABLE_RDV + " ("
                + COL_RDV_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                + COL_RDV_DATE + " TEXT, "
                + COL_RDV_HEURE + " TEXT, "
                + COL_RDV_ID_PRO + " INTEGER, "
                + "FOREIGN KEY (" + COL_RDV_ID_PRO + ") REFERENCES "
                + TABLE_PRO + "(" + COL_PRO_ID + ")"
                + ");";
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_RDV);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_PRO);
        onCreate(db);
    }


    // AJOUT EN BD

    /**
     * Enregistre un professionnel dans la base et retourne son id
     * @param p le professionnel
     * @return l'id du professionnel en bd
     */
    // A tester en test unitaire
    public long dbAjouterPro(Professionnel p) {
        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues contentValues = new ContentValues();
        contentValues.put(COL_PRO_NOM, p.getNom());
        contentValues.put(COL_PRO_PRENOM, p.getPrenom());
        contentValues.put(COL_PRO_TYPE, p.getType());
        contentValues.put(COL_PRO_MAIL, p.getMail());
        contentValues.put(COL_PRO_VILLE, p.getVille());
        contentValues.put(COL_PRO_CP, p.getCodePostal());
        contentValues.put(COL_PRO_TEL, p.getTel());

        long id = db.insert(TABLE_PRO, null, contentValues);
        p.setIdPro((int) id);

        db.close();
        // Pour le message de succès
        return id;
    }

    /**
     * Enregistre un rdv dans la base et lui retourne son id
     * @param r le rdv
     * @return l'id du rdv en base de donnée
     */
    // A tester en test unitaire
    public long dbAjouterRdv(Rdv r) {
        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues contentValues = new ContentValues();
        contentValues.put(COL_RDV_DATE, r.getDate());
        contentValues.put(COL_RDV_HEURE, r.getHeure());
        contentValues.put(COL_RDV_ID_PRO, r.getIdPro());

        long id = db.insert(TABLE_RDV, null, contentValues);
        r.setIdRdv((int) id);

        db.close();
        // Pour le message de succès
        return id;
    }

    // PRO

    /**
     * Récupère tous les professionnels de la bd
     * @return renvoi tout les professionnels
     */
    public Cursor getAllPros() {
        SQLiteDatabase db = this.getReadableDatabase();

        Cursor result = db.rawQuery("select * from " + TABLE_PRO, null);
        return result;
    }

    /**
     * Recherche les villes présentes dans la table des pro
     * @return Toute les villes
     */
    public Cursor getAllVilles() {
        SQLiteDatabase db = this.getReadableDatabase();

        Cursor result = db.rawQuery("select " +
                COL_PRO_VILLE + " from " +
                TABLE_PRO + " group by " +
                COL_PRO_VILLE, null);

        return result;
    }

    /**
     * Recherche les codes postals présent dans la table des pro
     * @return Tout les code postals
     */
    public Cursor getAllCodePostals() {
        SQLiteDatabase db = this.getReadableDatabase();

        Cursor result = db.rawQuery("select " +
                COL_PRO_CP + " from " +
                TABLE_PRO + " group by " +
                COL_PRO_CP, null);

        return result;
    }

    /**
     * Recherche les professionnels dont la ville ou le code postal correspond.
     * @param recherche la ville ou le code postal cherché
     * @return Tout les pro de la recherche par code postal ou ville
     */
    public Cursor searchPros(String recherche) {
        SQLiteDatabase db = this.getReadableDatabase();

        Cursor result = db.rawQuery("select * from " +
                TABLE_PRO + " where " +
                COL_PRO_VILLE + "= '" + recherche + "' or " +
                COL_PRO_CP + "= '" + recherche + "'", null);

        return result;
    }


    /**
     * Récupère le nom, le prénom et le métier d'un pro
     * besoin pour lister les rdv
     * @param id l'id du professionnel
     * @return le professionnel en texte
     */
    public String getOnePro(int id) {
        SQLiteDatabase db = this.getReadableDatabase();

        Cursor result = db.rawQuery("select * from " +
                TABLE_PRO + " where " +
                COL_PRO_ID + "= " + id, null);

        result.moveToFirst();
        // 1 = nom / 2 = prenom / 3 = type
        return result.getString(1) + " " + result.getString(2) + " " + result.getString(3);
    }

    // RDV

    /**
     * Récupère les rvdv d'une journée -> planning du jour
     * @param date la date de la journée
     * @return les rdv de cette date
     */
    public Cursor getRdvByDate(String date) {
        SQLiteDatabase db = this.getReadableDatabase();

        Cursor result = db.rawQuery("select * from " +
                TABLE_RDV + " where " +
                COL_RDV_DATE + "= '" + date + "'" + " order by " +
                COL_RDV_HEURE + " asc", null);

        return result;
    }



}
