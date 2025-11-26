package ma.emsi.dhissiayman.tp4.Calculatrice;


import static org.junit.jupiter.api.Assertions.assertEquals;

import ma.emsi.dhissiayman.tp4.addition.Additioneur;
import ma.emsi.dhissiayman.tp4.addition.Calculatrice;
import ma.emsi.dhissiayman.tp4.addition.IAddition;
import org.junit.jupiter.api.Test;

class CalculatriceRealTest {

    @Test
    void testCalcSommeAvecObjetReel() {
        // Ici on utilise l'implémentation réelle
        IAddition additionReelle = new Additioneur();

        Calculatrice calc = new Calculatrice(additionReelle);

        int resultat = calc.calcSomme(10, 20);

        assertEquals(30, resultat);
    }
}
