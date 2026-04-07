
public class BateriaCelular {

    private int nivel;

    public BateriaCelular() {
    }

    public BateriaCelular(int nivel) {
        this.nivel = nivel;
    }

    public int getNivel() {
        return nivel;
    }

    public void setNivel(int nivel) {
        if (nivel >= 0 && nivel <= 100) {
            this.nivel = nivel;
        } else {
            System.out.println("Nivel invalido:");
        }
    }
    
    public void carregar(int carregar){
        setNivel(getNivel() + carregar);
    }
    
    public void usar (int usar){
        setNivel(getNivel() - usar);
    }
    
    public void status() {
        if (nivel <= 20) {
            System.out.println("Bateria fraca");
        } else if (nivel <= 70) {
            System.out.println("Bateria média");
        } else {
            System.out.println("Bateria alta");
        }
    }
}
