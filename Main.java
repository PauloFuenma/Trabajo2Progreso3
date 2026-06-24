package interfaces;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String nombre;
        int opc;
        List<IAnimal> listado = new ArrayList<IAnimal>();

        do {
            menu();
            System.out.println("Ingrese una opccion");
            opc = Integer.parseInt(sc.nextLine());

            switch (opc) {
                case 1: {
                    System.out.println("Ingrese nombre del perro");
                    nombre = sc.nextLine();
                    listado.add(new Perro(nombre));
                } break;

                case 2: {
                    System.out.println("Ingrese nombre del gato");
                    nombre = sc.nextLine();
                    listado.add(new Gato(nombre));
                } break;

                case 3: {
                    if (listado.isEmpty()){
                        System.out.println("No hay animales ingresados");
                    } else {
                        for (IAnimal animal : listado){
                            if (animal instanceof Animal){
                                Animal Panimal = (Animal) animal;
                                System.out.println("Nombre" + Panimal.getNombre());
                                System.out.println("Tipo" + Panimal.tipoAnimal());
                                System.out.println("Comunicaccion" + Panimal.comunicarse());
                            }
                        }
                    }
                } break;

                case 4: {
                    for (IAnimal animal : listado) {
                        if (animal instanceof Perro) {
                            Animal a = (Animal) animal;
                            System.out.println(a.tipoAnimal() + "Con nombre" + a.getNombre() + ":" + a.comunicarse());
                        }
                    }
                } break;

                case 5: {
                    for (IAnimal animal : listado) {
                        if (animal instanceof Gato) {
                            Animal a = (Animal) animal;
                            System.out.println(a.tipoAnimal() + "Con nombre" + a.getNombre() + ":" + a.comunicarse());
                        }
                    }
                } break;

                case 6: {
                    System.out.println("Saliendo del programa");
                } break;
            }

        } while (opc != 6);
    }

    public static void menu(){
        System.out.println("1 ingrese perro");
        System.out.println("2 ingrese gato");
        System.out.println("3 Mostrar lista");
        System.out.println("4 Mostrar Perros");
        System.out.println("5 Mostrar Gato");
        System.out.println("6 Salir");
    }
}