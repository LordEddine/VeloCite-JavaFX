package modele;

public class VeloElectrique extends Velo {
    private int autonomieKm;

    public VeloElectrique(int numero, double tarifHoraire, int autonomieKm) {
        super(numero, "électrique", tarifHoraire);
        this.autonomieKm = autonomieKm;
    }

    public int getAutonomieKm() {
        return autonomieKm;
    }

    @Override
    public double prix(int heures) {
        return super.prix(heures) + 2.00;
    }
}
