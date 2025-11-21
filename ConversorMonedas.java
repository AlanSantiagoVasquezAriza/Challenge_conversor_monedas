import java.util.Scanner;
import java.util.HashMap;
import java.util.Map;

public class ConversorMonedas {
    
    // Tasas de cambio base (respecto a USD)
    private static final Map<String, Double> tasasCambio = new HashMap<>();
    
    static {
        // Inicializar tasas de cambio (valores aproximados)
        tasasCambio.put("USD", 1.0);      // Dólar estadounidense
        tasasCambio.put("EUR", 0.92);     // Euro
        tasasCambio.put("GBP", 0.79);     // Libra esterlina
        tasasCambio.put("JPY", 149.50);   // Yen japonés
        tasasCambio.put("MXN", 17.20);    // Peso mexicano
        tasasCambio.put("CAD", 1.35);     // Dólar canadiense
        tasasCambio.put("AUD", 1.52);     // Dólar australiano
        tasasCambio.put("CNY", 7.25);     // Yuan chino
        tasasCambio.put("INR", 83.15);    // Rupia india
        tasasCambio.put("BRL", 4.95);     // Real brasileño
    }
    
    private static Scanner scanner = new Scanner(System.in);
    
    public static void main(String[] args) {
        System.out.println("=== CONVERSOR DE MONEDAS ===");
        System.out.println();
        
        boolean continuar = true;
        
        while (continuar) {
            // Mostrar monedas disponibles
            mostrarMonedasDisponibles();
            
            // Seleccionar moneda origen
            String monedaOrigen = seleccionarMoneda("origen");
            if (monedaOrigen == null) {
                System.out.println("Operación cancelada.");
                break;
            }
            
            // Seleccionar moneda destino
            String monedaDestino = seleccionarMoneda("destino");
            if (monedaDestino == null) {
                System.out.println("Operación cancelada.");
                break;
            }
            
            // Validar que sean diferentes
            if (monedaOrigen.equals(monedaDestino)) {
                System.out.println("Las monedas origen y destino no pueden ser iguales.");
                System.out.println();
                continue;
            }
            
            // Solicitar cantidad
            double cantidad = solicitarCantidad();
            
            // Realizar conversión
            double resultado = convertir(monedaOrigen, monedaDestino, cantidad);
            
            // Mostrar resultado
            mostrarResultado(monedaOrigen, monedaDestino, cantidad, resultado);
            
            // Preguntar si desea continuar
            continuar = preguntarContinuar();
        }
        
        System.out.println("¡Gracias por usar el conversor de monedas!");
        scanner.close();
    }
    
    private static void mostrarMonedasDisponibles() {
        System.out.println("Monedas disponibles:");
        int index = 1;
        for (String moneda : tasasCambio.keySet()) {
            System.out.println(index + ". " + obtenerNombreMoneda(moneda) + " (" + moneda + ")");
            index++;
        }
        System.out.println();
    }
    
    private static String seleccionarMoneda(String tipo) {
        System.out.print("Seleccione la moneda " + tipo + " (código de 3 letras, ej: USD, EUR, MXN): ");
        String codigo = scanner.nextLine().trim().toUpperCase();
        
        if (tasasCambio.containsKey(codigo)) {
            System.out.println("Moneda seleccionada: " + obtenerNombreMoneda(codigo) + " (" + codigo + ")");
            System.out.println();
            return codigo;
        } else {
            System.out.println("Código de moneda no válido. Intente nuevamente.");
            System.out.println();
            return null;
        }
    }
    
    private static double solicitarCantidad() {
        while (true) {
            System.out.print("Ingrese la cantidad a convertir: ");
            String entrada = scanner.nextLine().trim();
            
            try {
                double cantidad = Double.parseDouble(entrada);
                if (cantidad < 0) {
                    System.out.println("Por favor, ingrese un valor positivo.");
                    continue;
                }
                return cantidad;
            } catch (NumberFormatException e) {
                System.out.println("Por favor, ingrese un número válido.");
            }
        }
    }
    
    private static double convertir(String monedaOrigen, String monedaDestino, double cantidad) {
        // Convertir primero a USD (moneda base)
        double cantidadEnUSD = cantidad / tasasCambio.get(monedaOrigen);
        
        // Convertir de USD a la moneda destino
        double resultado = cantidadEnUSD * tasasCambio.get(monedaDestino);
        
        return resultado;
    }
    
    private static void mostrarResultado(String monedaOrigen, String monedaDestino, 
                                         double cantidad, double resultado) {
        System.out.println();
        System.out.println("=== RESULTADO DE LA CONVERSIÓN ===");
        System.out.printf("%.2f %s = %.2f %s%n", 
                         cantidad, monedaOrigen, resultado, monedaDestino);
        System.out.println();
    }
    
    private static boolean preguntarContinuar() {
        while (true) {
            System.out.print("¿Desea realizar otra conversión? (S/N): ");
            String respuesta = scanner.nextLine().trim().toUpperCase();
            
            if (respuesta.equals("S") || respuesta.equals("SI") || respuesta.equals("Y") || respuesta.equals("YES")) {
                System.out.println();
                return true;
            } else if (respuesta.equals("N") || respuesta.equals("NO")) {
                return false;
            } else {
                System.out.println("Por favor, responda con S (Sí) o N (No).");
            }
        }
    }
    
    private static String obtenerNombreMoneda(String codigo) {
        Map<String, String> nombres = new HashMap<>();
        nombres.put("USD", "Dólar Estadounidense");
        nombres.put("EUR", "Euro");
        nombres.put("GBP", "Libra Esterlina");
        nombres.put("JPY", "Yen Japonés");
        nombres.put("MXN", "Peso Mexicano");
        nombres.put("CAD", "Dólar Canadiense");
        nombres.put("AUD", "Dólar Australiano");
        nombres.put("CNY", "Yuan Chino");
        nombres.put("INR", "Rupia India");
        nombres.put("BRL", "Real Brasileño");
        
        return nombres.getOrDefault(codigo, codigo);
    }
}

