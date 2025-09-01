package gestionmascotas_23a;

public class Gato extends Mascota {

    // Los constructores no se heredan de la superclase. Sin embargo,
    // se pueden crear constructores en la subclase que invoquen a los
    // constructores de la superclase.
    
    // Todo constructor debe tener como primera instrucción una llamada
    // implícita o explícita a otro constructor, ya sea de la superclase
    // o de la misma clase.
    
    
    // Constructores
    public Gato() {
        // Si no agrega explícitamente una llamada a un constructor, el
        // compilador agrega automáticamente una llamada al constructor por
        // omisión de la superclase.
        // super();
    }

    public Gato(String nombre) {
        // super(...) es una llamada a un constructor de la superclase
        //System.out.println("");
        super(nombre);
    }

    /**
     * La anotación @Override sirve para garantizar que se está sobrescribiendo
     * un método, y no que se está agregando un método nuevo.
     * La sobrescritura consiste en proveer una implementación diferente de
     * un método heredado de la superclase. El encabezado de un método
     * sobrescrito debe ser igual que el del método que sobrescribe.
     */
    
    @Override
    public String emitirSonido() throws NoSoundException {
        //this.nombre = "";
        return "Miau";
    }
    
}
