/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ito.controller;

import ito.controller.exceptions.IllegalOrphanException;
import ito.controller.exceptions.NonexistentEntityException;
import ito.pojos.Investigadores;
import java.io.Serializable;
import javax.persistence.Query;
import javax.persistence.EntityNotFoundException;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Root;
import ito.pojos.Proyectos;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;

/**
 *
 * @author artur
 */
public class InvestigadoresJpaController implements Serializable {

    public InvestigadoresJpaController(EntityManagerFactory emf) {
        this.emf = emf;
    }
    private EntityManagerFactory emf = null;

    public EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    public void create(Investigadores investigadores) {
        if (investigadores.getProyectosCollection() == null) {
            investigadores.setProyectosCollection(new ArrayList<Proyectos>());
        }
        if (investigadores.getProyectosCollection1() == null) {
            investigadores.setProyectosCollection1(new ArrayList<Proyectos>());
        }
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            Collection<Proyectos> attachedProyectosCollection = new ArrayList<Proyectos>();
            for (Proyectos proyectosCollectionProyectosToAttach : investigadores.getProyectosCollection()) {
                proyectosCollectionProyectosToAttach = em.getReference(proyectosCollectionProyectosToAttach.getClass(), proyectosCollectionProyectosToAttach.getIdProyecto());
                attachedProyectosCollection.add(proyectosCollectionProyectosToAttach);
            }
            investigadores.setProyectosCollection(attachedProyectosCollection);
            Collection<Proyectos> attachedProyectosCollection1 = new ArrayList<Proyectos>();
            for (Proyectos proyectosCollection1ProyectosToAttach : investigadores.getProyectosCollection1()) {
                proyectosCollection1ProyectosToAttach = em.getReference(proyectosCollection1ProyectosToAttach.getClass(), proyectosCollection1ProyectosToAttach.getIdProyecto());
                attachedProyectosCollection1.add(proyectosCollection1ProyectosToAttach);
            }
            investigadores.setProyectosCollection1(attachedProyectosCollection1);
            em.persist(investigadores);
            for (Proyectos proyectosCollectionProyectos : investigadores.getProyectosCollection()) {
                proyectosCollectionProyectos.getInvestigadoresCollection().add(investigadores);
                proyectosCollectionProyectos = em.merge(proyectosCollectionProyectos);
            }
            for (Proyectos proyectosCollection1Proyectos : investigadores.getProyectosCollection1()) {
                Investigadores oldIdDirectorOfProyectosCollection1Proyectos = proyectosCollection1Proyectos.getIdDirector();
                proyectosCollection1Proyectos.setIdDirector(investigadores);
                proyectosCollection1Proyectos = em.merge(proyectosCollection1Proyectos);
                if (oldIdDirectorOfProyectosCollection1Proyectos != null) {
                    oldIdDirectorOfProyectosCollection1Proyectos.getProyectosCollection1().remove(proyectosCollection1Proyectos);
                    oldIdDirectorOfProyectosCollection1Proyectos = em.merge(oldIdDirectorOfProyectosCollection1Proyectos);
                }
            }
            em.getTransaction().commit();
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public void edit(Investigadores investigadores) throws IllegalOrphanException, NonexistentEntityException, Exception {
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            Investigadores persistentInvestigadores = em.find(Investigadores.class, investigadores.getIdInvestigador());
            Collection<Proyectos> proyectosCollectionOld = persistentInvestigadores.getProyectosCollection();
            Collection<Proyectos> proyectosCollectionNew = investigadores.getProyectosCollection();
            Collection<Proyectos> proyectosCollection1Old = persistentInvestigadores.getProyectosCollection1();
            Collection<Proyectos> proyectosCollection1New = investigadores.getProyectosCollection1();
            List<String> illegalOrphanMessages = null;
            for (Proyectos proyectosCollection1OldProyectos : proyectosCollection1Old) {
                if (!proyectosCollection1New.contains(proyectosCollection1OldProyectos)) {
                    if (illegalOrphanMessages == null) {
                        illegalOrphanMessages = new ArrayList<String>();
                    }
                    illegalOrphanMessages.add("You must retain Proyectos " + proyectosCollection1OldProyectos + " since its idDirector field is not nullable.");
                }
            }
            if (illegalOrphanMessages != null) {
                throw new IllegalOrphanException(illegalOrphanMessages);
            }
            Collection<Proyectos> attachedProyectosCollectionNew = new ArrayList<Proyectos>();
            for (Proyectos proyectosCollectionNewProyectosToAttach : proyectosCollectionNew) {
                proyectosCollectionNewProyectosToAttach = em.getReference(proyectosCollectionNewProyectosToAttach.getClass(), proyectosCollectionNewProyectosToAttach.getIdProyecto());
                attachedProyectosCollectionNew.add(proyectosCollectionNewProyectosToAttach);
            }
            proyectosCollectionNew = attachedProyectosCollectionNew;
            investigadores.setProyectosCollection(proyectosCollectionNew);
            Collection<Proyectos> attachedProyectosCollection1New = new ArrayList<Proyectos>();
            for (Proyectos proyectosCollection1NewProyectosToAttach : proyectosCollection1New) {
                proyectosCollection1NewProyectosToAttach = em.getReference(proyectosCollection1NewProyectosToAttach.getClass(), proyectosCollection1NewProyectosToAttach.getIdProyecto());
                attachedProyectosCollection1New.add(proyectosCollection1NewProyectosToAttach);
            }
            proyectosCollection1New = attachedProyectosCollection1New;
            investigadores.setProyectosCollection1(proyectosCollection1New);
            investigadores = em.merge(investigadores);
            for (Proyectos proyectosCollectionOldProyectos : proyectosCollectionOld) {
                if (!proyectosCollectionNew.contains(proyectosCollectionOldProyectos)) {
                    proyectosCollectionOldProyectos.getInvestigadoresCollection().remove(investigadores);
                    proyectosCollectionOldProyectos = em.merge(proyectosCollectionOldProyectos);
                }
            }
            for (Proyectos proyectosCollectionNewProyectos : proyectosCollectionNew) {
                if (!proyectosCollectionOld.contains(proyectosCollectionNewProyectos)) {
                    proyectosCollectionNewProyectos.getInvestigadoresCollection().add(investigadores);
                    proyectosCollectionNewProyectos = em.merge(proyectosCollectionNewProyectos);
                }
            }
            for (Proyectos proyectosCollection1NewProyectos : proyectosCollection1New) {
                if (!proyectosCollection1Old.contains(proyectosCollection1NewProyectos)) {
                    Investigadores oldIdDirectorOfProyectosCollection1NewProyectos = proyectosCollection1NewProyectos.getIdDirector();
                    proyectosCollection1NewProyectos.setIdDirector(investigadores);
                    proyectosCollection1NewProyectos = em.merge(proyectosCollection1NewProyectos);
                    if (oldIdDirectorOfProyectosCollection1NewProyectos != null && !oldIdDirectorOfProyectosCollection1NewProyectos.equals(investigadores)) {
                        oldIdDirectorOfProyectosCollection1NewProyectos.getProyectosCollection1().remove(proyectosCollection1NewProyectos);
                        oldIdDirectorOfProyectosCollection1NewProyectos = em.merge(oldIdDirectorOfProyectosCollection1NewProyectos);
                    }
                }
            }
            em.getTransaction().commit();
        } catch (Exception ex) {
            String msg = ex.getLocalizedMessage();
            if (msg == null || msg.length() == 0) {
                Integer id = investigadores.getIdInvestigador();
                if (findInvestigadores(id) == null) {
                    throw new NonexistentEntityException("The investigadores with id " + id + " no longer exists.");
                }
            }
            throw ex;
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public void destroy(Integer id) throws IllegalOrphanException, NonexistentEntityException {
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            Investigadores investigadores;
            try {
                investigadores = em.getReference(Investigadores.class, id);
                investigadores.getIdInvestigador();
            } catch (EntityNotFoundException enfe) {
                throw new NonexistentEntityException("The investigadores with id " + id + " no longer exists.", enfe);
            }
            List<String> illegalOrphanMessages = null;
            Collection<Proyectos> proyectosCollection1OrphanCheck = investigadores.getProyectosCollection1();
            for (Proyectos proyectosCollection1OrphanCheckProyectos : proyectosCollection1OrphanCheck) {
                if (illegalOrphanMessages == null) {
                    illegalOrphanMessages = new ArrayList<String>();
                }
                illegalOrphanMessages.add("This Investigadores (" + investigadores + ") cannot be destroyed since the Proyectos " + proyectosCollection1OrphanCheckProyectos + " in its proyectosCollection1 field has a non-nullable idDirector field.");
            }
            if (illegalOrphanMessages != null) {
                throw new IllegalOrphanException(illegalOrphanMessages);
            }
            Collection<Proyectos> proyectosCollection = investigadores.getProyectosCollection();
            for (Proyectos proyectosCollectionProyectos : proyectosCollection) {
                proyectosCollectionProyectos.getInvestigadoresCollection().remove(investigadores);
                proyectosCollectionProyectos = em.merge(proyectosCollectionProyectos);
            }
            em.remove(investigadores);
            em.getTransaction().commit();
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public List<Investigadores> findInvestigadoresEntities() {
        return findInvestigadoresEntities(true, -1, -1);
    }

    public List<Investigadores> findInvestigadoresEntities(int maxResults, int firstResult) {
        return findInvestigadoresEntities(false, maxResults, firstResult);
    }

    private List<Investigadores> findInvestigadoresEntities(boolean all, int maxResults, int firstResult) {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            cq.select(cq.from(Investigadores.class));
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

    public Investigadores findInvestigadores(Integer id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(Investigadores.class, id);
        } finally {
            em.close();
        }
    }

    public int getInvestigadoresCount() {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            Root<Investigadores> rt = cq.from(Investigadores.class);
            cq.select(em.getCriteriaBuilder().count(rt));
            Query q = em.createQuery(cq);
            return ((Long) q.getSingleResult()).intValue();
        } finally {
            em.close();
        }
    }
    
}
