package com.example.gsb_rdv;

import android.database.Cursor;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.CalendarView;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MenuCalendarActivity extends AppCompatActivity {
    CalendarView calendarShowRDV;
    ListView listRDV;
    DB db;
    String curDate;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_menu_calendar);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // INITIALISATION
        db = new DB(this);
        calendarShowRDV = (CalendarView) findViewById(R.id.calendarShowRDV);
        listRDV = (ListView) findViewById(R.id.listRDV);

        // calendar
        calendarShowRDV.setOnDateChangeListener(new CalendarView.OnDateChangeListener() {
            @Override
            public void onSelectedDayChange(CalendarView view, int year, int month, int dayOfMonth) {
                curDate = String.valueOf(dayOfMonth) + "/" + String.valueOf(month+1);
                majListe();
            }
        });
    }

    /**
     * Met à jour la liste avec les rdv de la date input calendarShowRDV
     */
    public void majListe(){

        // Mettre les rdv dans une liste
        ArrayList<String> rdvs = new ArrayList<String>();

        Cursor listRdvs = db.getRdvByDate(curDate);
        while (listRdvs.moveToNext()) {

            // 1 = date / 2 = heure / 3 = id pro
            rdvs.add(listRdvs.getString(1) + " " + listRdvs.getString(2) + " " + db.getOnePro(listRdvs.getInt(3)));
        }

        // Lier la liste et listRDV
        ArrayAdapter<String> adapterRdvs = new ArrayAdapter<String>(this, android.R.layout.simple_list_item_1, rdvs);
        listRDV.setAdapter(adapterRdvs);
    }
}
