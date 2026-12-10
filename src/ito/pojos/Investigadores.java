package ito.pojos;

import java.io.Serializable;
import java.util.Collection;
import javax.persistence.Basic;
import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.JoinTable;
import javax.persistence.ManyToMany;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.OneToMany;
import javax.persistence.Table;

@Entity
@Table(name = "investigadores")
@NamedQueries({
    @NamedQuery(name = "Investigadores.findAll", query = "SELECT i FROM Investigadores i"),
    @NamedQuery(name = "Investigadores.findByIdInvestigador", query = "SELECT i FROM Investigadores i WHERE i.idInvestigador = :idInvestigador"),
    @NamedQuery(name = "Investigadores.findByNombre", query = "SELECT i FROM Investigadores i WHERE i.nombre = :nombre"),
    @NamedQuery(name = "Investigadores.findByApellidos", query = "SELECT i FROM Investigadores i WHERE i.apellidos = :apellidos")})
public class Investigadores implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id_investigador")
    private Integer idInvestigador;
    @Basic(optional = false)
    @Column(name = "nombre")
    private String nombre;
    @Basic(optional = false)
    @Column(name = "apellidos")
    private String apellidos;
    @Basic(optional = false)
    @Column(name = "cedula_profesional")
    private String cedulaProfesional;
    @Basic(optional = false)
    @Column(name = "grado_estudio")
    private String gradoEstudio;
    @Basic(optional = false)
    @Column(name = "area_estudio")
    private String areaEstudio;
    @Basic(optional = false)
    @Column(name = "linea_investigacion")
    private String lineaInvestigacion;
    @Basic(optional = false)
    @Column(name = "rfc")
    private String rfc;
    @Column(name = "telefono")
    private String telefono;
    @Column(name = "direccion")
    private String direccion;
    @JoinTable(name = "proyecto_auxiliares", joinColumns = {
        @JoinColumn(name = "id_investigador", referencedColumnName = "id_investigador")}, inverseJoinColumns = {
        @JoinColumn(name = "id_proyecto", referencedColumnName = "id_proyecto")})
    @ManyToMany
    private Collection<Proyectos> proyectosCollection;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "idDirector")
    private Collection<Proyectos> proyectosCollection1;

    public Investigadores() {
    }

    public Investigadores(Integer idInvestigador) {
        this.idInvestigador = idInvestigador;
    }

    public Investigadores(Integer idInvestigador, String nombre, String apellidos, String cedulaProfesional, String gradoEstudio, String areaEstudio, String lineaInvestigacion, String rfc) {
        this.idInvestigador = idInvestigador;
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.cedulaProfesional = cedulaProfesional;
        this.gradoEstudio = gradoEstudio;
        this.areaEstudio = areaEstudio;
        this.lineaInvestigacion = lineaInvestigacion;
        this.rfc = rfc;
    }

    public Integer getIdInvestigador() {
        return idInvestigador;
    }

    public void setIdInvestigador(Integer idInvestigador) {
        this.idInvestigador = idInvestigador;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public String getCedulaProfesional() {
        return cedulaProfesional;
    }

    public void setCedulaProfesional(String cedulaProfesional) {
        this.cedulaProfesional = cedulaProfesional;
    }

    public String getGradoEstudio() {
        return gradoEstudio;
    }

    public void setGradoEstudio(String gradoEstudio) {
        this.gradoEstudio = gradoEstudio;
    }

    public String getAreaEstudio() {
        return areaEstudio;
    }

    public void setAreaEstudio(String areaEstudio) {
        this.areaEstudio = areaEstudio;
    }

    public String getLineaInvestigacion() {
        return lineaInvestigacion;
    }

    public void setLineaInvestigacion(String lineaInvestigacion) {
        this.lineaInvestigacion = lineaInvestigacion;
    }

    public String getRfc() {
        return rfc;
    }

    public void setRfc(String rfc) {
        this.rfc = rfc;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public Collection<Proyectos> getProyectosCollection() {
        return proyectosCollection;
    }

    public void setProyectosCollection(Collection<Proyectos> proyectosCollection) {
        this.proyectosCollection = proyectosCollection;
    }

    public Collection<Proyectos> getProyectosCollection1() {
        return proyectosCollection1;
    }

    public void setProyectosCollection1(Collection<Proyectos> proyectosCollection1) {
        this.proyectosCollection1 = proyectosCollection1;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idInvestigador != null ? idInvestigador.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        if (!(object instanceof Investigadores)) {
            return false;
        }
        Investigadores other = (Investigadores) object;
        if ((this.idInvestigador == null && other.idInvestigador != null) || (this.idInvestigador != null && !this.idInvestigador.equals(other.idInvestigador))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "ito.pojos.Investigadores[ idInvestigador=" + idInvestigador + " ]";
    }
}