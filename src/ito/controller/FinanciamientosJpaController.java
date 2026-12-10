/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ito.controller;

import ito.controller.exceptions.NonexistentEntityException;
import ito.pojos.Financiamientos;
import java.io.Serializable;
import javax.persistence.Query;
import javax.persistence.EntityNotFoundException;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Root;
import ito.pojos.Proyectos;
import java.util.List;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;

/**
 *
 * @author artur
 */
public class FinanciamientosJpaController implements Serializable {

    public FinanciamientosJpaController(EntityManagerFactory emf) {
        this.emf = emf;
    }
    private EntityManagerFactory emf = null;

    public EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    public void create(Financiamientos financiamientos) {
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            Proyectos idProyecto = financiamientos.getIdProyecto();
            if (idProyecto != null) {
                idProyecto = em.getReference(idProyecto.getClass(), idProyecto.getIdProyecto());
                financiamientos.setIdProyecto(idProyecto);
            }
            em.persist(financiamientos);
            if (idProyecto != null) {
                idProyecto.getFinanciamientosCollection().add(financiamientos);
                idProyecto = em.merge(idProyecto);
            }
            em.getTransaction().commit();
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public void edit(Financiamientos financiamientos) throws NonexistentEntityException, Exception {
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            Financiamientos persistentFinanciamientos = em.find(Financiamientos.class, financiamientos.getIdFinanciamiento());
            Proyectos idProyectoOld = persistentFinanciamientos.getIdProyecto();
            Proyectos idProyectoNew = financiamientos.getIdProyecto();
            if (idProyectoNew != null) {
                idProyectoNew = em.getReference(idProyectoNew.getClass(), idProyectoNew.getIdProyecto());
                financiamientos.setIdProyecto(idProyectoNew);
            }
            financiamientos = em.merge(financiamientos);
            if (idProyectoOld != null && !idProyectoOld.equals(idProyectoNew)) {
                idProyectoOld.getFinanciamientosCollection().remove(financiamientos);
                idProyectoOld = em.merge(idProyectoOld);
            }
            if (idProyectoNew != null && !idProyectoNew.equals(idProyectoOld)) {
                idProyectoNew.getFinanciamientosCollection().add(financiamientos);
                idProyectoNew = em.merge(idProyectoNew);
            }
            em.getTransaction().commit();
        } catch (Exception ex) {
            String msg = ex.getLocalizedMessage();
            if (msg == null || msg.length() == 0) {
                Integer id = financiamientos.getIdFinanciamiento();
                if (findFinanciamientos(id) == null) {
                    throw new NonexistentEntityException("The financiamientos with id " + id + " no longer exists.");
                }
            }
            throw ex;
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public void destroy(Integer id) throws NonexistentEntityException {
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            Financiamientos financiamientos;
            try {
                financiamientos = em.getReference(Financiamientos.class, id);
                financiamientos.getIdFinanciamiento();
            } catch (EntityNotFoundException enfe) {
                throw new NonexistentEntityException("The financiamientos with id " + id + " no longer exists.", enfe);
            }
            Proyectos idProyecto = financiamientos.getIdProyecto();
            if (idProyecto != null) {
                idProyecto.getFinanciamientosCollection().remove(financiamientos);
                idProyecto = em.merge(idProyecto);
            }
            em.remove(financiamientos);
            em.getTransaction().commit();
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public List<Financiamientos> findFinanciamientosEntities() {
        return findFinanciamientosEntities(true, -1, -1);
    }

    public List<Financiamientos> findFinanciamientosEntities(int maxResults, int firstResult) {
        return findFinanciamientosEntities(false, maxResults, firstResult);
    }

    private List<Financiamientos> findFinanciamientosEntities(boolean all, int maxResults, int firstResult) {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            cq.select(cq.from(Financiamientos.class));
            Query q = em.createQuery(cq);
            if (!all) {
                q.setMaxResults(maxResults);
                q.setFirstResult(firstResult);
            }
            return q.getResultList();
        } finally {
            em.close();
        }
    }

    public Financiamientos findFinanciamientos(Integer id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(Financiamientos.class, id);
        } finally {
            em.close();
        }
    }

    public int getFinanciamientosCount() {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            Root<Financiamientos> rt = cq.from(Financiamientos.class);
            cq.select(em.getCriteriaBuilder().count(rt));
            Query q = em.createQuery(cq);
            return ((Long) q.getSingleResult()).intValue();
        } finally {
            em.close();
        }
    }
    
}
