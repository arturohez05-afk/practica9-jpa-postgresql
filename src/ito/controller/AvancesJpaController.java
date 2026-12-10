/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ito.controller;

import ito.controller.exceptions.NonexistentEntityException;
import ito.pojos.Avances;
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
public class AvancesJpaController implements Serializable {

    public AvancesJpaController(EntityManagerFactory emf) {
        this.emf = emf;
    }
    private EntityManagerFactory emf = null;

    public EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    public void create(Avances avances) {
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            Proyectos idProyecto = avances.getIdProyecto();
            if (idProyecto != null) {
                idProyecto = em.getReference(idProyecto.getClass(), idProyecto.getIdProyecto());
                avances.setIdProyecto(idProyecto);
            }
            em.persist(avances);
            if (idProyecto != null) {
                idProyecto.getAvancesCollection().add(avances);
                idProyecto = em.merge(idProyecto);
            }
            em.getTransaction().commit();
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public void edit(Avances avances) throws NonexistentEntityException, Exception {
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            Avances persistentAvances = em.find(Avances.class, avances.getIdAvance());
            Proyectos idProyectoOld = persistentAvances.getIdProyecto();
            Proyectos idProyectoNew = avances.getIdProyecto();
            if (idProyectoNew != null) {
                idProyectoNew = em.getReference(idProyectoNew.getClass(), idProyectoNew.getIdProyecto());
                avances.setIdProyecto(idProyectoNew);
            }
            avances = em.merge(avances);
            if (idProyectoOld != null && !idProyectoOld.equals(idProyectoNew)) {
                idProyectoOld.getAvancesCollection().remove(avances);
                idProyectoOld = em.merge(idProyectoOld);
            }
            if (idProyectoNew != null && !idProyectoNew.equals(idProyectoOld)) {
                idProyectoNew.getAvancesCollection().add(avances);
                idProyectoNew = em.merge(idProyectoNew);
            }
            em.getTransaction().commit();
        } catch (Exception ex) {
            String msg = ex.getLocalizedMessage();
            if (msg == null || msg.length() == 0) {
                Integer id = avances.getIdAvance();
                if (findAvances(id) == null) {
                    throw new NonexistentEntityException("The avances with id " + id + " no longer exists.");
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
            Avances avances;
            try {
                avances = em.getReference(Avances.class, id);
                avances.getIdAvance();
            } catch (EntityNotFoundException enfe) {
                throw new NonexistentEntityException("The avances with id " + id + " no longer exists.", enfe);
            }
            Proyectos idProyecto = avances.getIdProyecto();
            if (idProyecto != null) {
                idProyecto.getAvancesCollection().remove(avances);
                idProyecto = em.merge(idProyecto);
            }
            em.remove(avances);
            em.getTransaction().commit();
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public List<Avances> findAvancesEntities() {
        return findAvancesEntities(true, -1, -1);
    }

    public List<Avances> findAvancesEntities(int maxResults, int firstResult) {
        return findAvancesEntities(false, maxResults, firstResult);
    }

    private List<Avances> findAvancesEntities(boolean all, int maxResults, int firstResult) {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            cq.select(cq.from(Avances.class));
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

    public Avances findAvances(Integer id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(Avances.class, id);
        } finally {
            em.close();
        }
    }

    public int getAvancesCount() {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            Root<Avances> rt = cq.from(Avances.class);
            cq.select(em.getCriteriaBuilder().count(rt));
            Query q = em.createQuery(cq);
            return ((Long) q.getSingleResult()).intValue();
        } finally {
            em.close();
        }
    }
    
}
