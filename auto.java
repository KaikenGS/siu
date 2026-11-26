
public class Auto extends Vehiculo {

    private int cantidadPuertas;
    private int velocidadMaxima;

    public Auto(String marca, String modelo, int anio,
                int cantidadPuertas, int velocidadMaxima) {

        super(marca, modelo, anio);

        this.cantidadPuertas = cantidadPuertas;
        this.velocidadMaxima = velocidadMaxima;
    }

    public void imprimirInformacion() {

        System.out.println("Información del coche:");
        System.out.println("Número de puertas: " + cantidadPuertas);
        System.out.println("Velocidad máxima: " + velocidadMaxima + " km/h");
    }
}
