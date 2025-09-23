package com.Ercilla;

public record PersonaRegistro() {
    public String toString (){
        //Pepito comentó la linea de código que se puede eliminar
        //System.out.println("Esta insrucción es inservible");
        System.out.println("Esta instruccion es inservible");
        return "%s %s" .formatted(nombre, apellidos);
    }
}