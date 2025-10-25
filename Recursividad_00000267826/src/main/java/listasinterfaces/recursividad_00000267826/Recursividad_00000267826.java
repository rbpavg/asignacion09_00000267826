package listasinterfaces.recursividad_00000267826;

import java.io.File;
import java.util.Stack;

/**
 *
 * @author 00000267826
 */
public class Recursividad_00000267826 {

    public static void main(String[] args) {
        // System.out.println(fibonacci(10));
        int[] numeros = {4,2,7,1};
        System.out.println("Suma iterativa: " + sumaIterativa(numeros));
        System.out.println("Suma recursiva: " + sumaRecursiva(numeros, numeros.length));
        
        System.out.println("");
        
        int[] lista = {2,4,2,8,2,3};
        System.out.println("Conteo iterativo: " + contarIterativo(lista, 2));
        System.out.println("Conteo recursivo: " + contarRecursivo(lista, 2, 0));
        
        System.out.println("");
        
        // Tal vez no corra con esa ruta, hahah.
//        File raiz = new File("C:\\Users");
//        listarIterativo(raiz);
//        System.out.println("");
//        listarRecursivo(raiz, "");
        
        System.out.println("");
        
        String texto = "Hola";
        System.out.println("Original: " + texto);
        System.out.println("Iterativa: " + invertirIterativo(texto));
        System.out.println("Recursiva: " + invertirRecursivo(texto));
        
        System.out.println("");
        
        String cadena = "12321";
        System.out.println("Iterativo, es palindromo: " + esPalindromoIterativo(cadena));
        System.out.println("Recursivo, es palindromo: " + esPalindromoRecursivo(cadena));
    }
    
    // EJEMPLO //
    public static int fibonacci(int n) {
        // CASO BASE
        if (n == 0) return 0;
        if (n == 1) return 1;
        // CASO RECURSIVO
        return fibonacci(n - 1) + fibonacci(n - 2);
    }
    
    // EJERCICIO 1 //
    public static int sumaIterativa(int[] arr){
        int suma = 0;
        for (int i = 0; i < arr.length; i++){
            suma +=arr[i];
        }
        return suma;
    }
    
    public static int sumaRecursiva(int[] arr, int n) {
        // CASO BASE
        if (n <= 0) return 0;
        // CASO RECURSIVO
        return arr[n - 1] + sumaRecursiva(arr, n - 1);
    }
    
    // EJERCICIO 2 // 
    public static int contarIterativo(int[] arr, int x) {
        int contador = 0;
        for(int i = 0; i<arr.length; i++){
            if (arr[i] == x){
                contador++;
            }
        }
        return contador;
    }
    
    public static int contarRecursivo(int[] arr, int x, int indice) {
        // CASO BASE
        if (indice >= arr.length)return 0;
        // CASO RECURSIVO
        return (arr[indice] == x ? 1 : 0) + contarRecursivo(arr, x, indice +1);
    }
    
    // EJERCICIO 3 //
    public static void listarIterativo(File raiz) {
        Stack<File> stack = new Stack<>();
        Stack<String> indentStack = new Stack<>();
        stack.push(raiz);
        indentStack.push("");
        
        while (!stack.isEmpty()) {
            File current = stack.pop();
            String indent = indentStack.pop();
            System.out.println(indent+current.getName());
            
            if (current.isDirectory()) {
                File[] archivos = current.listFiles();
                if (archivos != null) {
                    for (int i = archivos.length -1; i >= 0; i--) {
                        stack.push(archivos[i]);
                        indentStack.push(indent + " ");
                    }
                }
            }
        }
    }
    
    public static void listarRecursivo(File carpeta, String indent) {
        // CASO BASE
        if (!carpeta.exists()) {
            System.out.println("La carpeta no existe");
            return;
        }
        // CASO RECURSIVO
        if (carpeta.isFile()) {
            System.out.println(indent + carpeta.getName());
        } else if (carpeta.isDirectory()) {
            System.out.println(indent + carpeta.getName());
            File[] elementos = carpeta.listFiles();
            if (elementos != null) {
                for (File elemento : elementos) {
                    listarRecursivo(elemento, indent + " ");
                }
            }
        }
    }
     
    // EJERCICIO 4 // 
    public static String invertirIterativo(String cadena) {
        String invertida = "";
        for (int i = cadena.length() -1; i>= 0;i--) {
            invertida += cadena.charAt(i);
        }
        return invertida;
    }
    
    public static String invertirRecursivo(String cadena){
        // CASO BASE
        if (cadena.length() <= 1){
            return cadena;
        }
        // CASO RECURSIVO
        return cadena.charAt(cadena.length() - 1) + invertirRecursivo(cadena.substring(0, cadena.length() - 1));
    }
    
    // EJERCICIO 5 //
    public static boolean esPalindromoIterativo(String s) {
        int i = 0;
        int j = s.length() - 1;

        while (i < j) {
            if (s.charAt(i) != s.charAt(j)) {
                return false;
            }
            i++;
            j--;
        }
        return true;
    }
    
    public static boolean esPalindromoRecursivo(String s) {
        // CASO BASE
        if (s.length() <= 1) return true;

        // CASO BASE
        if (s.length() == 2) return s.charAt(0) == s.charAt(1);

        // CASO RECURSIVO
        if (s.charAt(0) == s.charAt(s.length() - 1)) {return esPalindromoRecursivo(s.substring(1, s.length() - 1));} 
        else {return false;}
    }
}
