package binarytreeproject;

import java.util.Scanner;

public class BinaryTreeProject {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BinaryTree tree = new BinaryTree();
        int option, value;

        do {
            System.out.println("\n--- MENU ARBOL BINARIO ---");
            System.out.println("1. Insertar nodo");
            System.out.println("2. Recorrido Inorden");
            System.out.println("3. Recorrido Preorden");
            System.out.println("4. Recorrido Postorden");
            System.out.println("5. Buscar un valor");
            System.out.println("6. Salir");
            System.out.print("Seleccione una opcion: ");
            option = sc.nextInt();

            switch(option) {
                case 1:
                    System.out.print("Ingrese un valor: ");
                    value = sc.nextInt();
                    tree.insert(value);
                    System.out.println("Nodo insertado!");
                    break;
                case 2:
                    System.out.println("Recorrido Inorden:");
                    tree.inorder(tree.root);
                    System.out.println();
                    break;
                case 3:
                    System.out.println("Recorrido Preorden:");
                    tree.preorder(tree.root);
                    System.out.println();
                    break;
                case 4:
                    System.out.println("Recorrido Postorden:");
                    tree.postorder(tree.root);
                    System.out.println();
                    break;
                case 5:
                    System.out.print("Ingrese el valor a buscar: ");
                    value = sc.nextInt();
                    boolean found = tree.search(tree.root, value);
                    if(found)
                        System.out.println("El valor SI se encuentra en el arbol.");
                    else
                        System.out.println("El valor NO se encuentra en el arbol.");
                    break;
                case 6:
                    System.out.println("Saliendo...");
                    break;
                default:
                    System.out.println("Opcion invalida!");
            }
        } while(option != 6);

        sc.close();
    }
}
