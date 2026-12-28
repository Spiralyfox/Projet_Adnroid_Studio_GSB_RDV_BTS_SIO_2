package com.example.gsb_rdv;

import android.content.Context;
import android.database.Cursor;

import androidx.test.platform.app.InstrumentationRegistry;
import androidx.test.ext.junit.runners.AndroidJUnit4;

import org.junit.Test;
import org.junit.runner.RunWith;

import static org.junit.Assert.*;

/**
 * Tests unitaires de la classe DB
 */
@RunWith(AndroidJUnit4.class)
public class ExampleInstrumentedTest {

    /**
     * Test ajout professionnel
     * il doit y avoir un pro de plus en bd
     */
    @Test
    public void testAjouterPro() {
        Context appContext = InstrumentationRegistry.getInstrumentation().getTargetContext();
        DB db = new DB(appContext);

        Cursor c = db.getAllPros();
        int nb = c.getCount();

        Professionnel p = new Professionnel(0, "Neptune", "meow", "Chat",
                "Frouzins", "31270", "Neptune.meow@gmail.com", "01234");
        db.dbAjouterPro(p);

        Cursor c2 = db.getAllPros();
        int nb2 = c2.getCount();

        assertEquals(nb + 1, nb2);
    }

    /**
     * Test ajout rdv
     * il doit y avoir un rdv de plus à cette date
     */
    @Test
    public void testAjouterRdv() {
        Context appContext = InstrumentationRegistry.getInstrumentation().getTargetContext();
        DB db = new DB(appContext);

        Professionnel p = new Professionnel(0, "Neptune2", "meow", "Chat",
                "Frouzins", "31270", "Neptune2meow@gmail.com", "01234");
        db.dbAjouterPro(p);

        Cursor c = db.getRdvByDate("25/12");
        int nb = c.getCount();

        Rdv r = new Rdv(0, "25/12", "09:00", p.getIdPro());
        db.dbAjouterRdv(r);

        Cursor c2 = db.getRdvByDate("25/12");
        int nb2 = c2.getCount();

        assertEquals(nb + 1, nb2);
    }
}
