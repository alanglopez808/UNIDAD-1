public class TomoManga {
    private String tituloObra;
    private int numeroVolumen;
    private double precioCompra;
    private boolean leido;

    public TomoManga(String tituloObra, int numeroVolumen, double precioCompra) {
        this.tituloObra = tituloObra;
        setNumeroVolumen(numeroVolumen);
        setPrecioCompra(precioCompra);
        this.leido = false;
    }

    public void setNumeroVolumen(int numeroVolumen) {
        if (numeroVolumen < 1) {
            throw new IllegalArgumentException("El número de volumen debe ser mayor o igual a 1.");
        }
        this.numeroVolumen = numeroVolumen;
    }

    public void setPrecioCompra(double precioCompra) {
        if (precioCompra < 0) {
            throw new IllegalArgumentException("El precio de compra no puede ser negativo.");
        }
        this.precioCompra = precioCompra;
    }

    public void marcarComoLeido() {
        this.leido = true;
    }

    public void estadoLectura() {
        if (leido) {
            System.out.println("\"" + tituloObra + "\" (Vol. " + numeroVolumen + ") - Estado: Finalizado");
        } else {
            System.out.println("\"" + tituloObra + "\" (Vol. " + numeroVolumen + ") - Estado: Pendiente");
        }
    }

    public String getTituloObra() {
        return tituloObra;
    }

    public int getNumeroVolumen() {
        return numeroVolumen;
    }

    public double getPrecioCompra() {
        return precioCompra;
    }

    public boolean isLeido() {
        return leido;
    }
}