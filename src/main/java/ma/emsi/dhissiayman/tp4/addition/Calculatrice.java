package ma.emsi.dhissiayman.tp4.addition;

public class Calculatrice {

    private final IAddition additionService;

    public Calculatrice(IAddition additionService) {
        this.additionService = additionService;
    }

    public int calcSomme(int a, int b) {
        return additionService.add(a, b);
    }
}
