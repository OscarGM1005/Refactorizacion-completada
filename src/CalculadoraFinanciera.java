public class CalculadoraFinanciera {
    // Variable sin uso (Detectar con Sonar)
    private int temp_val = 0;
    public double calcular(double p, int t, double d) {
        double r = 0;
        // Lógica de Impuestos: 1 (21%), 2 (10%), 3 (4%)
        if (t == 1) {
            r = p * 1.21;
        } else if (t == 2) {
            r = p * 1.10;
        } else if (t == 3) {
            r = p * 1.04;
        }
        // Lógica de Descuento: Si el precio con IVA supera 500, se aplica d
        if (r > 500) {
            r = r - d;
        }
        System.out.println("LOG: Operación realizada");
        return r;
    }
}