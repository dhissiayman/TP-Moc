package ma.emsi.dhissiayman.tp4.Calculatrice;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

import ma.emsi.dhissiayman.tp4.addition.Calculatrice;
import ma.emsi.dhissiayman.tp4.addition.IAddition;
import org.junit.jupiter.api.Test;

class CalculatriceMockTest {

    @Test
    void testCalcSommeAvecMock() {
        // On crée un mock de l'interface IAddition
        IAddition additionMock = mock(IAddition.class);

        // On définit le comportement attendu : add(10, 20) -> 30
        when(additionMock.add(10, 20)).thenReturn(30);

        // On injecte ce mock dans la Calculatrice
        Calculatrice calc = new Calculatrice(additionMock);

        // On teste la méthode calcSomme
        int resultat = calc.calcSomme(10, 20);

        assertEquals(30, resultat);

        // On vérifie que la méthode add a bien été appelée une fois
        verify(additionMock, times(1)).add(10, 20);
    }
}
