public class PlanHosting {
    private String nombreDominio;
    private int capacidadMaximaGB;
    private double espacioOcupadoGB;

    public PlanHosting(String nombreDominio, int capacidadMaximaGB, double espacioOcupadoGB) {
        this.nombreDominio = nombreDominio;
        setCapacidadMaximaGB(capacidadMaximaGB);
        setEspacioOcupadoGB(espacioOcupadoGB);
    }

    public void setCapacidadMaximaGB(int capacidadMaximaGB) {
        if (capacidadMaximaGB <= 0) {
            throw new IllegalArgumentException("La capacidad máxima debe ser mayor a 0 GB.");
        }
        if (espacioOcupadoGB > capacidadMaximaGB) {
            throw new IllegalArgumentException("La capacidad máxima no puede ser menor al espacio ya ocupado.");
        }
        this.capacidadMaximaGB = capacidadMaximaGB;
    }

    public void setEspacioOcupadoGB(double espacioOcupadoGB) {
        if (espacioOcupadoGB < 0) {
            throw new IllegalArgumentException("El espacio ocupado no puede ser negativo.");
        }
        if (capacidadMaximaGB > 0 && espacioOcupadoGB > capacidadMaximaGB) {
            throw new IllegalArgumentException("El espacio ocupado inicial excede la capacidad máxima.");
        }
        this.espacioOcupadoGB = espacioOcupadoGB;
    }

    public void subirArchivos(double pesoGB) {
        if (pesoGB <= 0) {
            System.out.println("Alerta: el peso del archivo debe ser mayor a 0 GB.");
            return;
        }
        if (espacioOcupadoGB + pesoGB > capacidadMaximaGB) {
            double disponible = capacidadMaximaGB - espacioOcupadoGB;
            System.out.println("Alerta en " + nombreDominio + ": no se puede subir " + pesoGB
                    + " GB. Espacio disponible: " + disponible + " GB de " + capacidadMaximaGB + " GB.");
            return;
        }
        espacioOcupadoGB += pesoGB;
        System.out.println("Subida exitosa en " + nombreDominio + ": +" + pesoGB
                + " GB (" + espacioOcupadoGB + " / " + capacidadMaximaGB + " GB ocupados).");
    }

    public String getNombreDominio() {
        return nombreDominio;
    }

    public int getCapacidadMaximaGB() {
        return capacidadMaximaGB;
    }

    public double getEspacioOcupadoGB() {
        return espacioOcupadoGB;
    }
}