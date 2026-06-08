package model;

public class GuiaTuristico extends Persona { // HERENCIA de Persona
    private String especialidad;
    private Direccion direccion; // COMPOSICIÓN: tiene una Direccion

    public GuiaTuristico(String rut, String nombre, int edad, String especialidad, Direccion direccion) {
        super(rut, nombre, edad); // Llama al constructor de Persona
        this.especialidad = especialidad;
        this.direccion = direccion;
    }

    public String getEspecialidad() { return especialidad; }
    public void setEspecialidad(String especialidad) { this.especialidad = especialidad; }
    public Direccion getDireccion() { return direccion; }
    public void setDireccion(Direccion direccion) { this.direccion = direccion; }

    @Override
    public String toString() {
        return "Guía: " + super.toString() + ", Especialidad: " + especialidad + ", Dirección: " + direccion.toString();
    }
}