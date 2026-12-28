package com.example.gsb_rdv;

import android.database.Cursor;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.RadioButton;
import android.widget.Spinner;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MenuShowProActivity extends AppCompatActivity {
    Spinner comboVille;
    Spinner comboCP;
    ArrayList<String> villes = new ArrayList<String>();
    ArrayList<String> codepostals = new ArrayList<String>();
    DB db;
    RadioButton radioVille;
    RadioButton radioCP;
    ListView listePro;
    int idVille;
    int idCP;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_menu_show_pro);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // INITIALISATION
        db = new DB(this);
        comboVille = (Spinner) findViewById(R.id.comboVille);
        comboCP = (Spinner) findViewById(R.id.comboCodePostal);

        // Mettre les villes et codes postals de la BD dans listVilles et listCP
        Cursor listVilles = db.getAllVilles();
        Cursor listCP = db.getAllCodePostals();

        // Mettre les villes et CP dans leurs listes
        while (listVilles.moveToNext()) {
            villes.add(listVilles.getString(0));
        }
        while (listCP.moveToNext()) {
            codepostals.add(listCP.getString(0));
        }

        // Lier les listes aux spinners
        ArrayAdapter<String> adapterVilles = new ArrayAdapter<String>(this, android.R.layout.simple_spinner_item, villes);
        comboVille.setAdapter(adapterVilles);
        ArrayAdapter<String> adapterCP = new ArrayAdapter<String>(this, android.R.layout.simple_spinner_item, codepostals);
        comboCP.setAdapter(adapterCP);

        // Les radio button
        radioVille = (RadioButton) findViewById(R.id.radioVille);
        radioCP = (RadioButton) findViewById(R.id.radioCodePostal);

        // La listview
        listePro = (ListView) findViewById(R.id.listePro);

        // Cours liste deroulante avec selection
        comboVille.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                idVille = position;
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
            }
        });
        comboCP.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                idCP = position;
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
            }
        });

    }

    /**
     * Selon le bouton radio séléctionné, ça va voir dans la combobox ce qui
     * est sélectionné pour afficher la bonne liste
     */
    public void clicButtonSearchPro(View view){
        // Prendre ce qui est choisi dans la bonne combo
        String recherche = "";
        if (radioVille.isChecked()) {
            recherche = villes.get(idVille);
        } else if (radioCP.isChecked()) {
            recherche = codepostals.get(idCP);
        }

        // Mettre les pro dans une liste
        ArrayList<String> pros = new ArrayList<String>();
        Cursor listPros = db.searchPros(recherche);
        while (listPros.moveToNext()) {
            pros.add(listPros.getString(1) + " " + listPros.getString(2) + " " + listPros.getString(3));
        }

        // Liste pros to Listview
        ArrayAdapter<String> adapterPros = new ArrayAdapter<String>(this, android.R.layout.simple_list_item_1, pros);
        listePro.setAdapter(adapterPros);
    }

}
