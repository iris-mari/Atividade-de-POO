public class CarroEletrico extends Carro implements Eletrico {

    private int nivelBateria;

    public CarroEletrico() {
        this.nivelBateria = 100;
    }
    
@Override
    public void carregarBateria() {
        nivelBateria = 100;
    }

    public int getNivelBateria() {
        return nivelBateria;
    }

    public void setNivelBateria(int nivelBateria) {
        this.nivelBateria = nivelBateria;
    }
}