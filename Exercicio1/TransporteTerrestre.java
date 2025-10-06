class TransporteTerrestre implements Transporte {
    // Exemplo: tarifa baseada em distância (R$ 2.00 por km)
    @Override
    public double calcularTarifa(double distancia, double pesoIgnorado) {
        return distancia * 2.0;
    }
}