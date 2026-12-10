/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ito.controller;

import ito.controller.exceptions.NonexistentEntityException;
import java.io.Serializable;
import javax.persistence.Query;
import javax.persistence.EntityNotFoundException;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Root;
import ito.pojos.Investigadores;
import java.util.ArrayList;
import java.util.Collection;
import ito.pojos.Financiamientos;
import ito.pojos.Avances;
import ito.pojos.Proyectos;
import java.util.List;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;

/**
 *
 * @author artur
 */
public class ProyectosJpaController implements Serializable {

    public ProyectosJpaController(EntityManagerFactory emf) {
        this.emf = emf;
    }
    private EntityManagerFactory emf = null;

    public EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    public void create(Proyectos proyectos) {
        if (proyectos.getInvestigadoresCollection() == null) {
            proyectos.setInvestigadoresCollection(new ArrayList<Investigadores>());
        }
        if (proyectos.getFinanciamientosCollection() == null) {
            proyectos.setFinanciamientosCollection(new ArrayList<Financiamientos>());
        }
        if (proyectos.getAvancesCollection() == null) {
            proyectos.setAvancesCollection(new ArrayList<Avances>());
        }
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            Investigadores idDirector = proyectos.getIdDirector();
            if (idDirector != null) {
                idDirector = em.getReference(idDirector.getClass(), idDirector.getIdInvestigador());
                proyectos.setIdDirector(idDirector);
            }
            Collection<Investigadores> attachedInvestigadoresCollection = new ArrayList<Investigadores>();
            for (Investigadores investigadoresCollectionInvestigadoresToAttach : proyectos.getInvestigadoresCollection()) {
                investigadoresCollectionInvestigadoresToAttach = em.getReference(investigadoresCollectionInvestigadoresToAttach.getClass(), investigadoresCollectionInvestigadoresToAttach.getIdInvestigador());
                attachedInvestigadoresCollection.add(investigadoresCollectionInvestigadoresToAttach);
            }
            proyectos.setInvestigadoresCollection(attachedInvestigadoresCollection);
            Collection<Financiamientos> attachedFinanciamientosCollection = new ArrayList<Financiamientos>();
            for (Financiamientos financiamientosCollectionFinanciamientosToAttach : proyectos.getFinanciamientosCollection()) {
                financiamientosCollectionFinanciamientosToAttach = em.getReference(financiamientosCollectionFinanciamientosToAttach.getClass(), financiamientosCollectionFinanciamientosToAttach.getIdFinanciamiento());
                attachedFinanciamientosCollection.add(financiamientosCollectionFinanciamientosToAttach);
            }
            proyectos.setFinanciamientosCollection(attachedFinanciamientosCollection);
            Collection<Avances> attachedAvancesCollection = new ArrayList<Avances>();
            for (Avances avancesCollectionAvancesToAttach : proyectos.getAvancesCollection()) {
                avancesCollectionAvancesToAttach = em.getReference(avancesCollectionAvancesToAttach.getClass(), avancesCollectionAvancesToAttach.getIdAvance());
                attachedAvancesCollection.add(avancesCollectionAvancesToAttach);
            }
            proyectos.setAvancesCollection(attachedAvancesCollection);
            em.persist(proyectos);
            if (idDirector != null) {
                idDirector.getProyectosCollection().add(proyectos);
                idDirector = em.merge(idDirector);
            }
            for (Investigadores investigadoresCollectionInvestigadores : proyectos.getInvestigadoresCollection()) {
                investigadoresCollectionInvestigadores.getProyectosCollection().add(proyectos);
                investigadoresCollectionInvestigadores = em.merge(investigadoresCollectionInvestigadores);
            }
            for (Financiamientos financiamientosCollectionFinanciamientos : proyectos.getFinanciamientosCollection()) {
                Proyectos oldIdProyectoOfFinanciamientosCollectionFinanciamientos = financiamientosCollectionFinanciamientos.getIdProyecto();
                financiamientosCollectionFinanciamientos.setIdProyecto(proyectos);
                financiamientosCollectionFinanciamientos = em.merge(financiamientosCollectionFinanciamientos);
                if (oldIdProyectoOfFinanciamientosCollectionFinanciamientos != null) {
                    oldIdProyectoOfFinanciamientosCollectionFinanciamientos.getFinanciamientosCollection().remove(financiamientosCollectionFinanciamientos);
                    oldIdProyectoOfFinanciamientosCollectionFinanciamientos = em.merge(oldIdProyectoOfFinanciamientosCollectionFinanciamientos);
                }
            }
            for (Avances avancesCollectionAvances : proyectos.getAvancesCollection()) {
                Proyectos oldIdProyectoOfAvancesCollectionAvances = avancesCollectionAvances.getIdProyecto();
                avancesCollectionAvances.setIdProyecto(proyectos);
                avancesCollectionAvances = em.merge(avancesCollectionAvances);
                if (oldIdProyectoOfAvancesCollectionAvances != null) {
                    oldIdProyectoOfAvancesCollectionAvances.getAvancesCollection().remove(avancesCollectionAvances);
                    oldIdProyectoOfAvancesCollectionAvances = em.merge(oldIdProyectoOfAvancesCollectionAvances);
                }
            }
            em.getTransaction().commit();
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public void edit(Proyectos proyectos) throws NonexistentEntityException, Exception {
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            Proyectos persistentProyectos = em.find(Proyectos.class, proyectos.getIdProyecto());
            Investigadores idDirectorOld = persistentProyectos.getIdDirector();
            Investigadores idDirectorNew = proyectos.getIdDirector();
            Collection<Investigadores> investigadoresCollectionOld = persistentProyectos.getInvestigadoresCollection();
            Collection<Investigadores> investigadoresCollectionNew = proyectos.getInvestigadoresCollection();
            Collection<Financiamientos> financiamientosCollectionOld = persistentProyectos.getFinanciamientosCollection();
            Collection<Financiamientos> financiamientosCollectionNew = proyectos.getFinanciamientosCollection();
            Collection<Avances> avancesCollectionOld = persistentProyectos.getAvancesCollection();
            Collection<Avances> avancesCollectionNew = proyectos.getAvancesCollection();
            if (idDirectorNew != null) {
                idDirectorNew = em.getReference(idDirectorNew.getClass(), idDirectorNew.getIdInvestigador());
                proyectos.setIdDirector(idDirectorNew);
            }
            Collection<Investigadores> attachedInvestigadoresCollectionNew = new ArrayList<Investigadores>();
            for (Investigadores investigadoresCollectionNewInvestigadoresToAttach : investigadoresCollectionNew) {
                investigadoresCollectionNewInvestigadoresToAttach = em.getReference(investigadoresCollectionNewInvestigadoresToAttach.getClass(), investigadoresCollectionNewInvestigadoresToAttach.getIdInvestigador());
                attachedInvestigadoresCollectionNew.add(investigadoresCollectionNewInvestigadoresToAttach);
            }
            investigadoresCollectionNew = attachedInvestigadoresCollectionNew;
            proyectos.setInvestigadoresCollection(investigadoresCollectionNew);
            Collection<Financiamientos> attachedFinanciamientosCollectionNew = new ArrayList<Financiamientos>();
            for (Financiamientos financiamientosCollectionNewFinanciamientosToAttach : financiamientosCollectionNew) {
                financiamientosCollectionNewFinanciamientosToAttach = em.getReference(financiamientosCollectionNewFinanciamientosToAttach.getClass(), financiamientosCollectionNewFinanciamientosToAttach.getIdFinanciamiento());
                attachedFinanciamientosCollectionNew.add(financiamientosCollectionNewFinanciamientosToAttach);
            }
            financiamientosCollectionNew = attachedFinanciamientosCollectionNew;
            proyectos.setFinanciamientosCollection(financiamientosCollectionNew);
            Collection<Avances> attachedAvancesCollectionNew = new ArrayList<Avances>();
            for (Avances avancesCollectionNewAvancesToAttach : avancesCollectionNew) {
                avancesCollectionNewAvancesToAttach = em.getReference(avancesCollectionNewAvancesToAttach.getClass(), avancesCollectionNewAvancesToAttach.getIdAvance());
                attachedAvancesCollectionNew.add(avancesCollectionNewAvancesToAttach);
            }
            avancesCollectionNew = attachedAvancesCollectionNew;
            proyectos.setAvancesCollection(avancesCollectionNew);
            proyectos = em.merge(proyectos);
            if (idDirectorOld != null && !idDirectorOld.equals(idDirectorNew)) {
                idDirectorOld.getProyectosCollection().remove(proyectos);
                idDirectorOld = em.merge(idDirectorOld);
            }
            if (idDirectorNew != null && !idDirectorNew.equals(idDirectorOld)) {
                idDirectorNew.getProyectosCollection().add(proyectos);
                idDirectorNew = em.merge(idDirectorNew);
            }
            for (Investigadores investigadoresCollectionOldInvestigadores : investigadoresCollectionOld) {
                if (!investigadoresCollectionNew.contains(investigadoresCollectionOldInvestigadores)) {
                    investigadoresCollectionOldInvestigadores.getProyectosCollection().remove(proyectos);
                    investigadoresCollectionOldInvestigadores = em.merge(investigadoresCollectionOldInvestigadores);
                }
            }
            for (Investigadores investigadoresCollectionNewInvestigadores : investigadoresCollectionNew) {
                if (!investigadoresCollectionOld.contains(investigadoresCollectionNewInvestigadores)) {
                    investigadoresCollectionNewInvestigadores.getProyectosCollection().add(proyectos);
                    investigadoresCollectionNewInvestigadores = em.merge(investigadoresCollectionNewInvestigadores);
                }
            }
            for (Financiamientos financiamientosCollectionOldFinanciamientos : financiamientosCollectionOld) {
                if (!financiamientosCollectionNew.contains(financiamientosCollectionOldFinanciamientos)) {
                    financiamientosCollectionOldFinanciamientos.setIdProyecto(null);
                    financiamientosCollectionOldFinanciamientos = em.merge(financiamientosCollectionOldFinanciamientos);
                }
            }
            for (Financiamientos financiamientosCollectionNewFinanciamientos : financiamientosCollectionNew) {
                if (!financiamientosCollectionOld.contains(financiamientosCollectionNewFinanciamientos)) {
                    Proyectos oldIdProyectoOfFinanciamientosCollectionNewFinanciamientos = financiamientosCollectionNewFinanciamientos.getIdProyecto();
                    financiamientosCollectionNewFinanciamientos.setIdProyecto(proyectos);
                    financiamientosCollectionNewFinanciamientos = em.merge(financiamientosCollectionNewFinanciamientos);
                    if (oldIdProyectoOfFinanciamientosCollectionNewFinanciamientos != null && !oldIdProyectoOfFinanciamientosCollectionNewFinanciamientos.equals(proyectos)) {
                        oldIdProyectoOfFinanciamientosCollectionNewFinanciamientos.getFinanciamientosCollection().remove(financiamientosCollectionNewFinanciamientos);
                        oldIdProyectoOfFinanciamientosCollectionNewFinanciamientos = em.merge(oldIdProyectoOfFinanciamientosCollectionNewFinanciamientos);
                    }
                }
            }
            for (Avances avancesCollectionOldAvances : avancesCollectionOld) {
                if (!avancesCollectionNew.contains(avancesCollectionOldAvances)) {
                    avancesCollectionOldAvances.setIdProyecto(null);
                    avancesCollectionOldAvances = em.merge(avancesCollectionOldAvances);
                }
            }
            for (Avances avancesCollectionNewAvances : avancesCollectionNew) {
                if (!avancesCollectionOld.contains(avancesCollectionNewAvances)) {
                    Proyectos oldIdProyectoOfAvancesCollectionNewAvances = avancesCollectionNewAvances.getIdProyecto();
                    avancesCollectionNewAvances.setIdProyecto(proyectos);
                    avancesCollectionNewAvances = em.merge(avancesCollectionNewAvances);
                    if (oldIdProyectoOfAvancesCollectionNewAvances != null && !oldIdProyectoOfAvancesCollectionNewAvances.equals(proyectos)) {
                        oldIdProyectoOfAvancesCollectionNewAvances.getAvancesCollection().remove(avancesCollectionNewAvances);
                        oldIdProyectoOfAvancesCollectionNewAvances = em.merge(oldIdProyectoOfAvancesCollectionNewAvances);
                    }
                }
            }
            em.getTransaction().commit();
        } catch (Exception ex) {
            String msg = ex.getLocalizedMessage();
            if (msg == null || msg.length() == 0) {
                Integer id = proyectos.getIdProyecto();
                if (findProyectos(id) == null) {
                    throw new NonexistentEntityException("The proyectos with id " + id + " no longer exists.");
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
            Proyectos proyectos;
            try {
                proyectos = em.getReference(Proyectos.class, id);
                proyectos.getIdProyecto();
            } catch (EntityNotFoundException enfe) {
                throw new NonexistentEntityException("The proyectos with id " + id + " no longer exists.", enfe);
            }
            Investigadores idDirector = proyectos.getIdDirector();
            if (idDirector != null) {
                idDirector.getProyectosCollection().remove(proyectos);
                idDirector = em.merge(idDirector);
            }
            Collection<Investigadores> investigadoresCollection = proyectos.getInvestigadoresCollection();
            for (Investigadores investigadoresCollectionInvestigadores : investigadoresCollection) {
                investigadoresCollectionInvestigadores.getProyectosCollection().remove(proyectos);
                investigadoresCollectionInvestigadores = em.merge(investigadoresCollectionInvestigadores);
            }
            Collection<Financiamientos> financiamientosCollection = proyectos.getFinanciamientosCollection();
            for (Financiamientos financiamientosCollectionFinanciamientos : financiamientosCollection) {
                financiamientosCollectionFinanciamientos.setIdProyecto(null);
                financiamientosCollectionFinanciamientos = em.merge(financiamientosCollectionFinanciamientos);
            }
            Collection<Avances> avancesCollection = proyectos.getAvancesCollection();
            for (Avances avancesCollectionAvances : avancesCollection) {
                avancesCollectionAvances.setIdProyecto(null);
                avancesCollectionAvances = em.merge(avancesCollectionAvances);
            }
            em.remove(proyectos);
            em.getTransaction().commit();
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public List<Proyectos> findProyectosEntities() {
        return findProyectosEntities(true, -1, -1);
    }

    public List<Proyectos> findProyectosEntities(int maxResults, int firstResult) {
        return findProyectosEntities(false, maxResults, firstResult);
    }

    private List<Proyectos> findProyectosEntities(boolean all, int maxResults, int firstResult) {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            cq.select(cq.from(Proyectos.class));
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

    public Proyectos findProyectos(Integer id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(Proyectos.class, id);
        } finally {
            em.close();
        }
    }

    public int getProyectosCount() {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            Root<Proyectos> rt = cq.from(Proyectos.class);
            cq.select(em.getCriteriaBuilder().count(rt));
            Query q = em.createQuery(cq);
            return ((Long) q.getSingleResult()).intValue();
        } finally {
            em.close();
        }
    }
    
}
