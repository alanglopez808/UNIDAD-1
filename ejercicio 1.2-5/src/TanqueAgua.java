public class TanqueAgua {
    private double capacidadMaximaLitros;
    private double nivelActualLitros;

    public TanqueAgua(double capacidadMaximaLitros, double nivelActualLitros) {
        if (capacidadMaximaLitros <= 0) {
            throw new IllegalArgumentException("La capacidad máxima debe ser mayor a 0 litros.");
        }
        if (nivelActualLitros < 0) {
            throw new IllegalArgumentException("El nivel actual no puede ser negativo.");
        }
        this.capacidadMaximaLitros = capacidadMaximaLitros;
        this.nivelActualLitros = Math.min(nivelActualLitros, capacidadMaximaLitros);
    }

    public void llenar(double litros) {
        if (litros <= 0) {
            System.out.println("La cantidad de litros a cargar debe ser mayor a 0.");
            return;
        }
        if (nivelActualLitros >= capacidadMaximaLitros) {
            System.out.println("El tanque ya está lleno (" + nivelActualLitros + " L). No se puede cargar más agua.");
            return;
        }
        double espacioDisponible = capacidadMaximaLitros - nivelActualLitros;
        if (litros > espacioDisponible) {
            nivelActualLitros = capacidadMaximaLitros;
            System.out.println("Llenado limitado al máximo: se cargaron " + espacioDisponible
                    + " L para evitar desborde. Nivel actual: " + nivelActualLitros + " L.");
        } else {
            nivelActualLitros += litros;
            System.out.println("Carga realizada (+" + litros + " L). Nivel actual: " + nivelActualLitros + " L.");
        }
    }

    public void consumir(double litros) {
        if (litros <= 0) {
            System.out.println("La cantidad a consumir debe ser mayor a 0 litros.");
            return;
        }
        if (litros > nivelActualLitros) {
            System.out.println("Agua insuficiente para consumir " + litros
                    + " L. Disponible: " + nivelActualLitros + " L.");
            return;
        }
        nivelActualLitros -= litros;
        System.out.println("Consumo registrado (-" + litros + " L). Nivel actual: " + nivelActualLitros + " L.");
    }

    public double obtenerPorcentajeLlenado() {
        return (nivelActualLitros / capacidadMaximaLitros) * 100.0;
    }

    public double getCapacidadMaximaLitros() {
        return capacidadMaximaLitros;
    }

    public double getNivelActualLitros() {
        return nivelActualLitros;
    }
}