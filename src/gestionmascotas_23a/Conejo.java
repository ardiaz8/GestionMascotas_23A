package gestionmascotas_23a;

public class Conejo extends Mascota {
    
    // Constructores

    public Conejo() {
    }

    public Conejo(String nombre) {
        super(nombre);
    }

    @Override
    public String emitirSonido() throws NoSoundException {
        //return "¿Qué hay de nuevo, viejo?";
        throw new NoSoundException();
    }
    
}
