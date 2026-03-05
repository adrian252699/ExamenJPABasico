/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package interfaces;

import entidades.SuperHeroe;
import java.util.List;

/**
 *
 * @author LABORATORIOS
 */
public interface ISuperHeroeDAO {
    void insertar(SuperHeroe e);
    void actualizar(SuperHeroe e);
    void eliminar(Long id);
    SuperHeroe buscarPorId(Long id);
    List<SuperHeroe> listar();
}
