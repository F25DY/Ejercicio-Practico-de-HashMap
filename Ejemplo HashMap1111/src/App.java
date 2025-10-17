import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

import com.futco.Menus;
import com.futco.Productos;

public class App {
    public static void main(String[] args) throws Exception {
        
        System.out.println("--------Bienvenido---------");

        HashMap<String, Double> productosMap = new HashMap<>();

        Scanner sc = new Scanner(System.in);

        while(true){
            Menus menu = new Menus();
            menu.Menu1();
            int opcion;
            System.out.println("Selecciona una opcion: ");
            opcion= sc.nextInt();

            switch (opcion) {
                case 1:
                    sc.nextLine(); // Limpiar el buffer
                    System.out.println("Ingresa nombre y precio del producto separado por un espacio: ");
                    String entrada= sc.nextLine();
                    String[] partes = entrada.split(" ");
                    String nombre= partes [0];
                    double precio= Double.parseDouble(partes[1]);

                    Productos producto= new Productos(nombre, precio);
                    productosMap.put(producto.getNombre(),producto.getPrecio());
                    System.out.println("Producto agregado");
                    
                    break;
                
                case 2:
                    System.out.println("Lista de precios: ");
                    for (Map.Entry<String, Double> e : productosMap.entrySet()){
                        System.out.println("Producto: "+ e.getKey() + ": "+ e.getValue()+ "K");
                    }
                    break;
                case 3:
                    sc.nextLine(); // Limpiar el buffer
                    System.out.println("Ingresa el nombre del producto a actualizar: ");
                    String entrada1= sc.nextLine();
                    if (productosMap.containsKey(entrada1)){
                        
                        System.out.println("Ingresa el nuevo precio: ");
                        double nuevoPrecio= sc.nextDouble();
                        productosMap.put(entrada1, nuevoPrecio);
                        System.out.println("Producto actualizado");
                    }else{
                        System.out.println("Producto inexistente");
                        System.out.println("Desea agregarlo) 1. si 2.no");
                        int respuesta= sc.nextInt();
                        if (respuesta==1){
                            
                            System.out.println("Ingresa el nuevo precio: ");
                            double nuevoPrecio= sc.nextDouble();
                            productosMap.put(entrada1, nuevoPrecio);
                            System.out.println("Producto creado");
                        }else{
                            System.out.println("Operacion cancelada");
                        }   
                    }
                    break;
                case 4:
                sc.nextLine(); // Limpiar el buffer
                System.out.println("Ingresa el nombre del producto a eliminar: ");
                String entrada2= sc.nextLine();
                if (productosMap.containsKey(entrada2)){
                    productosMap.remove(entrada2);
                    System.out.println("Producto eliminado");
                }else{
                    System.out.println("Producto inexistente");
                }
                    break; 
                case 5:
                    System.out.println("Saliendo...");
                    System.exit(0);
                    break;
                }
            
            }
        }
    }




    
