/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import entidades.SuperHeroe;
import interfaces.ISuperHeroeDAO;
import jakarta.persistence.EntityManager;
import java.util.ArrayList;
import java.util.List;
import util.JPAUtil;

/**
 *
 * @author LABORATORIOS
 */
public class SuperHeroeDAO implements ISuperHeroeDAO{

    @Override
    public void insertar(SuperHeroe e) {
        EntityManager em = JPAUtil.getEntityManger();
        
        try {
            em.getTransaction().begin();
            em.persist(e);
            em.getTransaction().commit();
            
            
        } catch (Exception ex) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            
            throw ex;
            
        }finally{
            em.close();
        }
        
    }

    @Override
    public void actualizar(SuperHeroe e) {
        EntityManager em = JPAUtil.getEntityManger();
        try {
            em.getTransaction().begin();
            em.merge(e);
            em.getTransaction().commit();
        } catch (Exception ex) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            
            throw ex;
        } finally {
            em.close();
            
        }
    }

    @Override
    public void eliminar(Long id) {
        EntityManager em = JPAUtil.getEntityManger();
        
        try {
            em.getTransaction().begin();
            SuperHeroe heroeEliminar = em.find(SuperHeroe.class, id);
            
            if (heroeEliminar != null) {
                em.remove(heroeEliminar);
            }
            
            em.getTransaction().commit();
            
            
            
        } catch (Exception ex) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            
            throw ex;
        } finally {
            em.close();
        }
    }

    @Override
    public SuperHeroe buscarPorId(Long id) {
        EntityManager em = JPAUtil.getEntityManger();
        
        try {
            SuperHeroe superHeroeEncontrado = em.find(SuperHeroe.class, id);
            
            return superHeroeEncontrado;
        }finally {
            em.close();
        }
    }

    @Override
    public List<SuperHeroe> listar() {
        EntityManager em = JPAUtil.getEntityManger();
        List<SuperHeroe> listaHeroes = new ArrayList<>();
        
        try {
            listaHeroes = em.createQuery("SELECT s FROM SuperHeroe s",SuperHeroe.class).getResultList();
            return listaHeroes;
        }finally {
            em.close();
        }
    }
    
}
