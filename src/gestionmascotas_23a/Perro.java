package gestionmascotas_23a;

public class Perro extends Mascota {
    
    // Constructores
    public Perro() {
    }

    public Perro(String nombre) {    
        super(nombre);
    }

    @Override
    public String emitirSonido() throws NoSoundException {
        return "Guau";
    }
    
}
