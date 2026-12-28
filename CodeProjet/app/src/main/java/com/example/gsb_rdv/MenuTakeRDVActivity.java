package com.example.gsb_rdv;

import android.database.Cursor;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.CalendarView;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MenuTakeRDVActivity extends AppCompatActivity {
    Spinner comboPro;
    Spinner comboH;
    CalendarView calendarRDV;
    TextView messageRDV;
    ArrayList<String> pros = new ArrayList<String>();
    ArrayList<Integer> idPros = new ArrayList<Integer>();

    DB db;

    int idProSelect;
    int idHeureSelect;
    String curDate = "";
    String[] heures = {"08:00", "09:00", "10:00", "11:00", "12:00", "13:00",
            "14:00", "15:00", "16:00", "17:00", "18:00"};




    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_menu_take_rdv);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });



        // INITIALISATION
        db = new DB(this);
        comboPro = (Spinner) findViewById(R.id.comboPro);
        comboH = (Spinner) findViewById(R.id.comboH);
        calendarRDV = (CalendarView) findViewById(R.id.calendarRDV);
        messageRDV = (TextView) findViewById(R.id.textViewMessageRDV);

        // Mettre les pros et leur id dans des liste
        Cursor listPros = db.getAllPros();
        while (listPros.moveToNext()) {
            idPros.add(listPros.getInt(0));
            // 1 = nom / 2 = prenom / 3 = type
            pros.add(listPros.getString(1) + " " + listPros.getString(2) + " " + listPros.getString(3));
        }



        // Lier les listes aux spinners
        ArrayAdapter<String> adapterPros = new ArrayAdapter<String>(this, android.R.layout.simple_spinner_item, pros);
        comboPro.setAdapter(adapterPros);
        ArrayAdapter<String> adapterHeures = new ArrayAdapter<String>(this, android.R.layout.simple_spinner_item, heures);
        comboH.setAdapter(adapterHeures);



        // select dans la combo deroulante
        comboPro.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                idProSelect = position;
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
            }
        });
        comboH.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                idHeureSelect = position;
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
            }
        });

        // calendar
        calendarRDV.setOnDateChangeListener(new CalendarView.OnDateChangeListener() {
            @Override
            public void onSelectedDayChange(CalendarView view, int year, int month, int dayOfMonth) {
                curDate = String.valueOf(dayOfMonth) + "/" + String.valueOf(month+1);
            }
        });
    }

    /**
     * Récupère le pro, la date et l'heure
     * pour créer un nouveau rdv et l'ajouter en BD
     */
    public void clicButtonSaveRDV(View view){

        if (pros.isEmpty()) {
            messageRDV.setText("Ajoutez d'abord un professionnel");

        } else if (curDate.equals("")) {
            messageRDV.setText("Choisissez une date");

        } else {
            Rdv r = new Rdv(0, curDate, heures[idHeureSelect], idPros.get(idProSelect));
            long id = db.dbAjouterRdv(r);

            messageRDV.setText("RDV enregistré le " + r.getDate() + " à " + r.getHeure());
        }
    }
}
