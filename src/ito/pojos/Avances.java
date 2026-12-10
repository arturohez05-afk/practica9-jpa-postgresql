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
@Table(name = "avances")
@NamedQueries({
    @NamedQuery(name = "Avances.findAll", query = "SELECT a FROM Avances a"),
    @NamedQuery(name = "Avances.findByIdAvance", query = "SELECT a FROM Avances a WHERE a.idAvance = :idAvance"),
    @NamedQuery(name = "Avances.findByFechaEntrega", query = "SELECT a FROM Avances a WHERE a.fechaEntrega = :fechaEntrega"),
    @NamedQuery(name = "Avances.findByObservaciones", query = "SELECT a FROM Avances a WHERE a.observaciones = :observaciones"),
    @NamedQuery(name = "Avances.findByPorcentaje", query = "SELECT a FROM Avances a WHERE a.porcentaje = :porcentaje")})
public class Avances implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id_avance")
    private Integer idAvance;
    @Basic(optional = false)
    @Column(name = "fecha_entrega")
    @Temporal(TemporalType.DATE)
    private Date fechaEntrega;
    @Column(name = "observaciones")
    private String observaciones;
    @Basic(optional = false)
    @Column(name = "porcentaje")
    private BigDecimal porcentaje;
    @JoinColumn(name = "id_proyecto", referencedColumnName = "id_proyecto")
    @ManyToOne
    private Proyectos idProyecto;

    public Avances() {
    }

    public Avances(Integer idAvance) {
        this.idAvance = idAvance;
    }

    public Avances(Integer idAvance, Date fechaEntrega, BigDecimal porcentaje) {
        this.idAvance = idAvance;
        this.fechaEntrega = fechaEntrega;
        this.porcentaje = porcentaje;
    }

    public Integer getIdAvance() {
        return idAvance;
    }

    public void setIdAvance(Integer idAvance) {
        this.idAvance = idAvance;
    }

    public Date getFechaEntrega() {
        return fechaEntrega;
    }

    public void setFechaEntrega(Date fechaEntrega) {
        this.fechaEntrega = fechaEntrega;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    public BigDecimal getPorcentaje() {
        return porcentaje;
    }

    public void setPorcentaje(BigDecimal porcentaje) {
        this.porcentaje = porcentaje;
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
        hash += (idAvance != null ? idAvance.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        if (!(object instanceof Avances)) {
            return false;
        }
        Avances other = (Avances) object;
        if ((this.idAvance == null && other.idAvance != null) || (this.idAvance != null && !this.idAvance.equals(other.idAvance))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "ito.pojos.Avances[ idAvance=" + idAvance + " ]";
    }
}