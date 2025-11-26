package ma.emsi.dhissiayman.tp4.Calculatrice;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;   // ⭐ import correct pour mock(), when(), verify(), times()

import java.util.Arrays;
import java.util.List;

import ma.emsi.dhissiayman.tp4.model.Cercle;
import ma.emsi.dhissiayman.tp4.model.IForme;
import ma.emsi.dhissiayman.tp4.model.Rectangle;

import org.junit.jupiter.api.Test;

class CalculatriceAireTest {

    @Test
    void testAire() {
        List<IForme> formes = Arrays.asList(
                new Cercle(2.0),      // aire = 12.56
                new Rectangle(2, 4)   // aire = 8
        );

        assertEquals(20.56, CalculatriceAire.aire(formes), 0.01);
    }

    @Test
    void testAireAvecCarreMock() {

        // Création d’un objet mock (un "faux" IForme)
        IForme carre = mock(IForme.class);

        // Simulation du comportement : aire() doit retourner 4
        when(carre.aire()).thenReturn(4.0);

        // Liste contenant des objets réels + un mock
        List<IForme> formes = Arrays.asList(
                new Cercle(2.0),
                new Rectangle(2, 4),
                carre
        );

        double resultat = CalculatriceAire.aire(formes);

        assertEquals(24.56, resultat, 0.01); // 12.56 + 8 + 4

        // Vérifier que la méthode aire() a été appelée UNE fois sur le mock
        verify(carre, times(1)).aire();
    }
}
