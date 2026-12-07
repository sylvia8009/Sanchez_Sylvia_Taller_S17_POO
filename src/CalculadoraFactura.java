public class CalculadoraFactura {
    public double calcularSubtotalConDescuento(Factura factura, PoliticaDescuento politica) {
        double montoBase = factura.getMontoBase();
        double descuento = politica.calcularDescuento(montoBase);
        return montoBase - descuento;
    }

    public double calcularIva(double subtotal) {
        return subtotal * 0.15;
    }

    public double calcularTotal(Factura factura, PoliticaDescuento politica) {
        double subtotal = calcularSubtotalConDescuento(factura, politica);
        double iva = calcularIva(subtotal);
        return subtotal + iva;
    }
}
