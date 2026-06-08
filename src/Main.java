import model.Direccion;
import model.GuiaTuristico;
import model.Persona;

public class Main {
    public static void main(String[] args) {
        // Objeto 1: Persona
        Persona cliente1 = new Persona("18.456.789-K", "Javiera Soto", 28);
        
        // Objeto 2: Guía con dirección
        Direccion dir1 = new Direccion("Av. Vicente Pérez", 550, "Llanquihue");
        GuiaTuristico guia1 = new GuiaTuristico("15.222.333-4", "Pedro Carvajal", 35, "Rutas Lacustres", dir1);
        
        // Objeto 3: Otro guía
        Direccion dir2 = new Direccion("Camino Frutillar", 1200, "Frutillar");
        GuiaTuristico guia2 = new GuiaTuristico("17.888.999-0", "Camila Rojas", 31, "Gastronomía Local", dir2);

        // Mostrar por consola
        System.out.println("===== SISTEMA LLANQUIHUE TOUR =====");
        System.out.println(cliente1.toString());
        System.out.println(guia1.toString());
        System.out.println(guia2.toString());
    }
}