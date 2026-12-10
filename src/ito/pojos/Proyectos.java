package ito.pojos;

import java.io.Serializable;
import java.util.Collection;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToMany;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.OneToMany;
import javax.persistence.Table;

@Entity
@Table(name = "proyectos")
@NamedQueries({
    @NamedQuery(name = "Proyectos.findAll", query = "SELECT p FROM Proyectos p"),
    @NamedQuery(name = "Proyectos.findByIdProyecto", query = "SELECT p FROM Proyectos p WHERE p.idProyecto = :idProyecto"),
    @NamedQuery(name = "Proyectos.findByNombre", query = "SELECT p FROM Proyectos p WHERE p.nombre = :nombre"),
    @NamedQuery(name = "Proyectos.findByEstado", query = "SELECT p FROM Proyectos p WHERE p.estado = :estado")})
public class Proyectos implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id_proyecto")
    private Integer idProyecto;
    @Basic(optional = false)
    @Column(name = "nombre")
    private String nombre;
    @Column(name = "estado")
    private String estado;
    @ManyToMany(mappedBy = "proyectosCollection")
    private Collection<Investigadores> investigadoresCollection;
    @OneToMany(mappedBy = "idProyecto")
    private Collection<Financiamientos> financiamientosCollection;
    @JoinColumn(name = "id_director", referencedColumnName = "id_investigador")
    @ManyToOne(optional = false)
    private Investigadores idDirector;
    @OneToMany(mappedBy = "idProyecto")
    private Collection<Avances> avancesCollection;

    public Proyectos() {
    }

    public Proyectos(Integer idProyecto) {
        this.idProyecto = idProyecto;
    }

    public Proyectos(Integer idProyecto, String nombre) {
        this.idProyecto = idProyecto;
        this.nombre = nombre;
    }

    public Integer getIdProyecto() {
        return idProyecto;
    }

    public void setIdProyecto(Integer idProyecto) {
        this.idProyecto = idProyecto;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public Collection<Investigadores> getInvestigadoresCollection() {
        return investigadoresCollection;
    }

    public void setInvestigadoresCollection(Collection<Investigadores> investigadoresCollection) {
        this.investigadoresCollection = investigadoresCollection;
    }

    public Collection<Financiamientos> getFinanciamientosCollection() {
        return financiamientosCollection;
    }

    public void setFinanciamientosCollection(Collection<Financiamientos> financiamientosCollection) {
        this.financiamientosCollection = financiamientosCollection;
    }

    public Investigadores getIdDirector() {
        return idDirector;
    }

    public void setIdDirector(Investigadores idDirector) {
        this.idDirector = idDirector;
    }

    public Collection<Avances> getAvancesCollection() {
        return avancesCollection;
    }

    public void setAvancesCollection(Collection<Avances> avancesCollection) {
        this.avancesCollection = avancesCollection;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idProyecto != null ? idProyecto.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        if (!(object instanceof Proyectos)) {
            return false;
        }
        Proyectos other = (Proyectos) object;
        if ((this.idProyecto == null && other.idProyecto != null) || (this.idProyecto != null && !this.idProyecto.equals(other.idProyecto))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "ito.pojos.Proyectos[ idProyecto=" + idProyecto + " ]";
    }
}