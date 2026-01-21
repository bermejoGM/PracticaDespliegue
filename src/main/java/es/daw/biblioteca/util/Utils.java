package es.daw.biblioteca.util;

import es.daw.biblioteca.model.Autor;

import java.util.List;

public class Utils {
    // [ID->NOMBRE] Hacer funcion que obtenga el nombre a traves de un id
    public static String obtenerNombreAutor(List<Autor> autores, Integer id){
        return autores.stream()
                .filter(autor -> autor.getId().equals(id))
                .findFirst()
                .map(Autor::getName)
                .orElse("Desconocido");
    }
}