class TransporteMaritimo implements Transporte {
    // Exemplo: tarifa baseada em volume (R$ 3.00 por m³)
    @Override
    public double calcularTarifa(double volume, double distanciaIgnorada) {
        return volume * 3.0;
    }
}