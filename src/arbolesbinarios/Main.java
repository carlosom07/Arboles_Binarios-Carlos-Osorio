/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package arbolesbinarios;

/**
 *
 * @author carlo
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        ArbolBinario arbol = new ArbolBinario();

        arbol.insertar(21);
        arbol.insertar(15);
        arbol.insertar(27);
        arbol.insertar(7);
        arbol.insertar(19);
        arbol.insertar(23);
        arbol.insertar(35);

        System.out.println("RECORRIDOS DEL ARBOL BINARIO");
        System.out.println("----------------------------");

        System.out.print("PreOrden: ");
        arbol.mostrarArbolPreOrden(arbol.raiz);
        System.out.println();

        System.out.print("EnOrden: ");
        arbol.mostrarArbolEnOrden(arbol.raiz);
        System.out.println();

        System.out.print("PostOrden: ");
        arbol.mostrarArbolPostOrden(arbol.raiz);
        System.out.println();
        
      
    }
    
}
