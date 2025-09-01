package gestionmascotas_23a;

public class GestionMascotas_23A {

    public static void main(String[] args) {
        // No se puede crear un objeto de una clase abstracta.
        //Mascota m = new Mascota();
        //m.emitirSonido();
        
        // Desplegar el número inicial de mascotas
        System.out.println("Número inicial de mascotas: " 
                + Mascota.getNumMascotas());
        
        Gato g1 = new Gato();
        
        System.out.println("Nombre de g1: " + g1.getNombre());
        
        // Establecer nombre para g1
        g1.setNombre("Demóstenes");
        
        System.out.println("Nuevo nombre de g1: " + g1.getNombre());
        
        try {
            System.out.println("Sónido de g1: " + g1.emitirSonido());
        } catch(NoSoundException e) {
            System.out.println("Error el emitir sonido.");
        }
        
        
        Gato g2 = new Gato("Benito");
        
        System.out.println(g1.toString());
        System.out.println();
        System.out.println(g2.toString());
        
        Perro p1 = new Perro();
        
        p1.setNombre("Firulais");
        
        // Al escribir la referencia de un objeto en un contexto donde se
        // espera recibir un objeto String (p. ej. como argumento del método
        // println), se invoca automáticamente el método to String() del
        // objeto
        System.out.println(p1); // println(p1.toString())
        
        Perro p2 = new Perro("Solovino");
        
        System.out.println(p2.toString());
        
        Conejo c1 = new Conejo();
        c1.setNombre("Hop");
        
        System.out.println(c1);
        
        Conejo c2 = new Conejo("Bugs");
        
        System.out.println(c2);
        
        //c2.nombre = "Otro nombre";
        
        // Es posible asignar un OBJETO de una subclase a 
        // una VARIABLE de una superclase.
        
        Mascota m1 = new Gato("Espanto");
        Mascota m2 = new Perro("Nerón");
        Mascota m3 = new Conejo("Copito");
        
        System.out.println();
        System.out.println(m1);
        System.out.println(m2);
        System.out.println(m3);
        System.out.println();
        // Desplegar el número final de mascotas
        System.out.println("Número final de mascotas: " 
                + Mascota.getNumMascotas());
        
        System.out.println();
        
        desplegarInfo(g1);
        desplegarInfo(g2);
        desplegarInfo(p1);
        desplegarInfo(p2);
        desplegarInfo(c1);
        desplegarInfo(c2);
        desplegarInfo(m1);
        desplegarInfo(m2);
        desplegarInfo(m3);
        
    } // Fin de main
    
    /**
     * Método polimórfico para desplegar información de las mascotas.
     */    
    private static void desplegarInfo(Mascota m){
        String sonido = "";
        try {
            sonido = m.emitirSonido();
        } catch(NoSoundException e) {
            sonido = "Ninguno";
        }
        
            
        System.out.printf("Tipo de mascota: %s\n" +
                          "Nombre: %s\n" +
                          "Sonido emitido: %s\n\n",
                          m.getClass().getSimpleName(),
                          m.getNombre(),
                          sonido
                );
    }
    
} // Fin de clase
