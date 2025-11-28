package relojdigital12v1;

/**
 * Proyecto version 2 de RelojDisplay
 * Lizbeth Rodriguez Avelar
 */
public class RelojDigital12V1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) 
    {
        ClockDisplay12V1 reloj = new ClockDisplay12V1(11, 58, false);

        System.out.println("Hora inicial: " + reloj.getTime());

        reloj.timeTick();
        System.out.println("Despues de 1 minuto: " + reloj.getTime());

        reloj.timeTick();
        System.out.println("Despues de 2 minutos: " + reloj.getTime());

        reloj.timeTick();
        System.out.println("Despues de 3 minutos: " + reloj.getTime());
    }
    
}
