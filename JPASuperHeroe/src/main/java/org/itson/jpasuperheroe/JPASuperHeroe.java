/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package org.itson.jpasuperheroe;

import dao.SuperHeroeDAO;
import entidades.IdentidadSecreta;
import entidades.SuperHeroe;
import entidades.Universo;
import interfaces.ISuperHeroeDAO;

/**
 *
 * @author LABORATORIOS
 */
public class JPASuperHeroe {

    public static void main(String[] args) {
        ISuperHeroeDAO dao = new SuperHeroeDAO();
        
        //Insertar
        SuperHeroe spiderman = new SuperHeroe(
                "Spiderman", 
                Universo.MARVEL, 
                new IdentidadSecreta("Peter Parker", "New York", "Fotografo"), 
                "Un gran poder conlleva una gran responsabilidad");
        
        SuperHeroe batman = new SuperHeroe(
                "Batman", 
                Universo.DC, 
                new IdentidadSecreta("Bruce Wayne", "Gotham", "Empresario"), 
                "Soy la venganza");
        
        SuperHeroe goku = new SuperHeroe(
                "Goku", 
                Universo.INDEPENDIENTE, 
                new IdentidadSecreta("Kakarotto", "Planeta Tierra", "Guerrero"), 
                "¡Kamehameha!");
        
        dao.insertar(spiderman);
        dao.insertar(batman);
        dao.insertar(goku);
        
        //Listar todos los superheroes
        System.out.println("Lista de heroes");
        dao.listar().forEach(h -> 
                System.out.println(h.getId()+" - "+h.getNombre()+" (" +h.getIdentidadSecreta().getCiudad() + ")")
        );
        
        //Modificar
        SuperHeroe batmanBD = dao.buscarPorId(batman.getId());
        batmanBD.getIdentidadSecreta().setCiudad("Ciudad Gotica");
        dao.actualizar(batmanBD);
        
        //Listar todos los superheroes
        System.out.println("Lista de heroes despues de modificar a batman");
        dao.listar().forEach(h -> 
                System.out.println(h.getId()+" - "+h.getNombre()+" (" +h.getIdentidadSecreta().getCiudad() + ")")
        );
        
        //Eliminar
        dao.eliminar(spiderman.getId());
        
        System.out.println("Lista de heroes despues de eliminar a spiderman");
        dao.listar().forEach(h -> 
                System.out.println(h.getId()+" - "+h.getNombre()+" (" +h.getIdentidadSecreta().getCiudad() + ")")
        );
        
        
    }
}
