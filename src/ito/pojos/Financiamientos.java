package ito.pojos;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

@Entity
@Table(name = "financiamientos")
@NamedQueries({
    @NamedQuery(name = "Financiamientos.findAll", query = "SELECT f FROM Financiamientos f"),
    @NamedQuery(name = "Financiamientos.findByIdFinanciamiento", query = "SELECT f FROM Financiamientos f WHERE f.idFinanciamiento = :idFinanciamiento"),
    @NamedQuery(name = "Financiamientos.findByFuente", query = "SELECT f FROM Financiamientos f WHERE f.fuente = :fuente"),
    @NamedQuery(name = "Financiamientos.findByMonto", query = "SELECT f FROM Financiamientos f WHERE f.monto = :monto"),
    @NamedQuery(name = "Financiamientos.findByFechaAsignacion", query = "SELECT f FROM Financiamientos f WHERE f.fechaAsignacion = :fechaAsignacion")})
public class Financiamientos implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id_financiamiento")
    private Integer idFinanciamiento;
    @Basic(optional = false)
    @Column(name = "fuente")
    private String fuente;
    @Basic(optional = false)
    @Column(name = "monto")
    private BigDecimal monto;
    @Basic(optional = false)
    @Column(name = "fecha_asignacion")
    @Temporal(TemporalType.DATE)
    private Date fechaAsignacion;
    @JoinColumn(name = "id_proyecto", referencedColumnName = "id_proyecto")
    @ManyToOne
    private Proyectos idProyecto;

    public Financiamientos() {
    }

    public Financiamientos(Integer idFinanciamiento) {
        this.idFinanciamiento = idFinanciamiento;
    }

    public Financiamientos(Integer idFinanciamiento, String fuente, BigDecimal monto, Date fechaAsignacion) {
        this.idFinanciamiento = idFinanciamiento;
        this.fuente = fuente;
        this.monto = monto;
        this.fechaAsignacion = fechaAsignacion;
    }

    public Integer getIdFinanciamiento() {
        return idFinanciamiento;
    }

    public void setIdFinanciamiento(Integer idFinanciamiento) {
        this.idFinanciamiento = idFinanciamiento;
    }

    public String getFuente() {
        return fuente;
    }

    public void setFuente(String fuente) {
        this.fuente = fuente;
    }

    public BigDecimal getMonto() {
        return monto;
    }

    public void setMonto(BigDecimal monto) {
        this.monto = monto;
    }

    public Date getFechaAsignacion() {
        return fechaAsignacion;
    }

    public void setFechaAsignacion(Date fechaAsignacion) {
        this.fechaAsignacion = fechaAsignacion;
    }

    public Proyectos getIdProyecto() {
        return idProyecto;
    }

    public void setIdProyecto(Proyectos idProyecto) {
        this.idProyecto = idProyecto;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idFinanciamiento != null ? idFinanciamiento.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        if (!(object instanceof Financiamientos)) {
            return false;
        }
        Financiamientos other = (Financiamientos) object;
        if ((this.idFinanciamiento == null && other.idFinanciamiento != null) || (this.idFinanciamiento != null && !this.idFinanciamiento.equals(other.idFinanciamiento))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "ito.pojos.Financiamientos[ idFinanciamiento=" + idFinanciamiento + " ]";
    }
}