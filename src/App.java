public class App {
    public static void main(String[] args) throws Exception {
        try {
            System.out.println("""
                    Este programa calcula la media de los números positivos introducidos.
                    Para parar, introduzca un número negativo.
                        """);
            System.out.println("Vaya introduciendo números:");
            double numActual;
            int numCantidad = 0;
            double total = 0;
            while ((numActual = Double.parseDouble(System.console().readLine())) >= 0) {
                total += numActual;
                numCantidad += 1;
            }
            total = total / numCantidad;
            System.out.printf("La media de los números positivos introducidos es %.2f", total);
        } catch (NullPointerException e) {
            System.out.println("No se ha introducido un valor");
        } catch (NumberFormatException e) {
            System.out.println("Valor inválido");
        } catch (Exception e) {
            System.out.println("Ha ocurrido un error inesperado");
        }
    }
}
