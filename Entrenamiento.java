public class Entrenamiento {
    // Atributos
    private String fecha;
    private double distancia; // en km
    private int tiempo; // en minutos

    // Constructor principal
    public Entrenamiento(String fecha, double distancia, int tiempo) {
        this.fecha = fecha;
        this.distancia = distancia;
        this.tiempo = tiempo;
    }

    // Sobrecarga de Constructor - solo recibe la fecha
    public Entrenamiento(String fecha) {
        this.fecha = fecha;
        this.distancia = 0.0;
        this.tiempo = 0;
    }

    // Métodos getters y setters
    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public double getDistancia() {
        return distancia;
    }

    public void setDistancia(double distancia) {
        this.distancia = distancia;
    }

    public int getTiempo() {
        return tiempo;
    }

    public void setTiempo(int tiempo) {
        this.tiempo = tiempo;
    }

    // Método con retorno - calcula el ritmo de trote (min/km)
    public double calcularRitmo() {
        if (distancia > 0) {
            return tiempo / distancia;
        }
        return 0.0;
    }

    // Método con retorno y parámetros - calcula ritmo proyectado para una distancia dada
    public double calcularRitmoProyectado(double distanciaObjetivo) {
        if (distanciaObjetivo > 0) {
            return tiempo / distanciaObjetivo;
        }
        return 0.0;
    }

    // Método para imprimir resumen del entrenamiento
    public void imprimirResumen() {
        System.out.println("=== Resumen del Entrenamiento ===");
        System.out.println("Fecha: " + fecha);
        System.out.println("Distancia: " + distancia + " km");
        System.out.println("Tiempo: " + tiempo + " minutos");
        System.out.println("Ritmo: " + String.format("%.2f", calcularRitmo()) + " min/km");
        System.out.println("=================================");
    }

    // Sobrecarga de método - imprime resumen con estado del clima
    public void imprimirResumen(String clima) {
        System.out.println("=== Resumen del Entrenamiento ===");
        System.out.println("Fecha: " + fecha);
        System.out.println("Distancia: " + distancia + " km");
        System.out.println("Tiempo: " + tiempo + " minutos");
        System.out.println("Ritmo: " + String.format("%.2f", calcularRitmo()) + " min/km");
        System.out.println("Clima: " + clima);
        System.out.println("=================================");
    }
}
