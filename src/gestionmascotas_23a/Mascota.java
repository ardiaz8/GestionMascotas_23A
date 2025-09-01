package gestionmascotas_23a;

/**
 * Si una clase contiene al menos un método abstracto, entonces es forzoso
 * que la clase se declare también como abstracta. Sin embargo, es posible
 * tener clases abstractas que no contengan métodos abstractos.
 * No es posible instanciar (crear un objeto de) una clase abstracta.
 */

public abstract class Mascota /* extends Object */ {
    // Campos
    private String nombre;
    // Campo estático para contar el número de objetos de tipo Mascota creados.
    // Solamente existe una instancia de este campo, independientemente del
    // número de mascotas creadas.
    private static int numMascotas = 0;
    
    // Constructores

    public Mascota() {
        //this.nombre = "Sin nombre";
        // Llamada al constructor de esta misma clase que recibe un objeto
        // de tipo String con el nombre de la mascota
        this("Sin nombre");
    }

    public Mascota(String nombre) {
        this.nombre = nombre;
        // Incrementar en una unidad el número de mascotas creadas
        numMascotas++;
    }
    
    // Métodos de acceso

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    
    /**
     * Método de acceso de lectura para el campo estático numMascotas.
     * No se quiere tener un método de escritura, porque el campo numMascotas
     * debe actualizarse solamente por código, y no por el usuario de la clase.
     */
    public static int getNumMascotas() {
        return numMascotas;
    }

    /**
     * Método para el sonido emitido por la mascota. En una implementación
     * de una aplicación comercial, este método reproduciría un archivo de
     * audio con el sonido emitido por la mascota. Sin embargo, por simplicidad
     * en esta implementación simplemente se regresará un objeto de tipo String
     * que representa el sonido emitido por la mascota.
     * Cuando no es posible implementar un método en una superclase, el método
     * se declara como abstracto, lo que significa que no tiene ninguna
     * implementación, ya que las subclases serán las encargadas de implementar
     * este método. Los métodos abstractos no tienen cuerpo y terminan en
     * punto y coma.
     */
    public abstract String emitirSonido() throws NoSoundException;
    
    /**
     * Sobrescritura del método toString() heredado de Object para dar 
     * información útil sobre la mascota.
     */
    @Override
    public String toString() {
        // Construir cadena con información útil de la mascota utilizando
        // el método estático format de la clase String, el cual se comporta
        // como el método printf, pero en lugar de desplegar en pantalla 
        // la cadena, el método format regresa dicha cadena.
        String s = "";
        String sonido = "";
        try {
            sonido = "hace " + this.emitirSonido();
        } catch(NoSoundException e) {
            sonido = "no hace ningún sonido";
        }
        
        s = String.format(
                "La mascota es un %s que se llama %s y que %s", 
                this.getClass().getSimpleName().toLowerCase(), // Tipo de mascota (p. ej. Gato)
                this.getNombre(), // Nombre de la mascota
                sonido // Sonido emitido por la mascota
                );
        
        return s;
    }
    
    
} // Fin de clase Mascota
