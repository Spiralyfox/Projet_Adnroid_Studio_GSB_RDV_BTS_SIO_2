package com.example.gsb_rdv;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class MenuAddProActivity extends AppCompatActivity {
    EditText nomInput;
    EditText prenomInput;
    EditText metierInput;
    EditText villeInput;
    EditText codepostalInput;
    EditText mailInput;
    EditText telInput;

    DB db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_menu_add_pro);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });


        // Lien avec l'interface
        nomInput = (EditText) findViewById(R.id.txtBoxNom);
        prenomInput = (EditText) findViewById(R.id.txtBoxPrenom);
        metierInput = (EditText) findViewById(R.id.txtBoxMetier);
        villeInput = (EditText) findViewById(R.id.txtBoxVille);
        codepostalInput = (EditText) findViewById(R.id.txtBoxCodePostal);
        mailInput = (EditText) findViewById(R.id.txtBoxMail);
        telInput = (EditText) findViewById(R.id.txtBoxTel);
    }

    /**
     * Méthode qui récupère les champs dans AddProActivity
     * pour créer un nouveau pro et l'ajouter en BD
     */
    public void clicButtonSavePro(View view){
        String nom = nomInput.getText().toString();
        String prenom = prenomInput.getText().toString();
        String metier = metierInput.getText().toString();
        String ville = villeInput.getText().toString();
        String codepostal = codepostalInput.getText().toString();
        String mail = mailInput.getText().toString();
        String tel = telInput.getText().toString();

        Professionnel p = new Professionnel(0, nom, prenom, metier, ville, codepostal, mail, tel);

        db = new DB(this);
        db.dbAjouterPro(p);

    }

}
