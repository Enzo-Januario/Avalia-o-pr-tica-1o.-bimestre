class TransporteAereo implements Transporte {
    // Exemplo: tarifa baseada no peso da carga (R$ 5.00 por kg)
    @Override
    public double calcularTarifa(double peso, double distanciaIgnorada) {
        return peso * 5.0;
    }
}