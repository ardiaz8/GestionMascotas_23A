package gestionmascotas_23a;

public class NoSoundException extends Exception {

    public NoSoundException() {
        this("The pet does not make a sound");
    }

    public NoSoundException(String message) {
        super(message);
    }
    
    
    
}
