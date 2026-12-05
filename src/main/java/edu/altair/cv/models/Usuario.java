package edu.altair.cv.models;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "usuarios", schema = "cv_altair", uniqueConstraints = {
        @UniqueConstraint(name = "uk_usuarios_dniUsuario", columnNames = "dniUsuario")})
public class Usuario
{
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(name = "nombre", length = 100)
	private String nombre;
	
	@Column(name = "apellidos", length = 150)
	private String apellidos;
	
	@Column(name = "dniUsuario", length = 9)
	private String dni;
	
	@Column(name = "telefono", length = 15)
	private String telefono;
	
	@Column(name = "email",  nullable = false, length = 100)
	private String email;
	
	@Column(name = "contrasenia",  nullable = false)
	private String contrasenia;
	
    
//    @Column(name = "cargo", length = 100)
//    private String cargo;
//    
//    @Column(name = "descripcionPerfilProfesional", length = 255)
//    private String descripcion;
}
