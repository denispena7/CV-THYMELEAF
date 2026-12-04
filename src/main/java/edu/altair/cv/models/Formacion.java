package edu.altair.cv.models;

import java.time.LocalDate;

import org.hibernate.annotations.Audited.Table;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.ForeignKey;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "usuarios", schema = "cv_altair")
public class Formacion
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idFormacion", nullable = false)
    private Long idFormacion;
    
    @Column(name = "nombreCentro", nullable = false, length = 100)
    private String nombreCentro;
    
    @Column(name = "ciudad", nullable = false, length = 45)
    private String ciudad;
    
    @Column(name = "titulacion", nullable = false, length = 100)
    private String titulacion;
    
	@Column(name = "fechaInicio", nullable = false)
	private LocalDate fechaInicio;
	
	@Column(name = "fechaFin")
	private LocalDate fechaFin;
    
    @Column(name = "estaEnCurso")
    private boolean estaEnCurso;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idUsuario", foreignKey = @ForeignKey(name = "fk_formaciones_usuario"))
    private Usuario usuario;
}
