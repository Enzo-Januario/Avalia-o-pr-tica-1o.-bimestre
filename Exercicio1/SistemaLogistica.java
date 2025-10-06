public class SistemaLogistica {
    public static void main(String[] args) {
        // Criando transportes através da Factory
        Transporte terrestre = TransporteFactory.criarTransporte("terrestre");
        Transporte aereo = TransporteFactory.criarTransporte("aereo");
        Transporte maritimo = TransporteFactory.criarTransporte("maritimo");

        // Cálculos genéricos
        System.out.println("Tarifa terrestre (100 km): R$ " + terrestre.calcularTarifa(100, 0));
        System.out.println("Tarifa aérea (50 kg): R$ " + aereo.calcularTarifa(50, 0));
        System.out.println("Tarifa marítima (30 m³): R$ " + maritimo.calcularTarifa(30, 0));
    }
}