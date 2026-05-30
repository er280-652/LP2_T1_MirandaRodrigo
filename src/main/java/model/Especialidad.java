package model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "tbl_especialidad")
@Getter
@Setter
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class Especialidad {
	
	@Id
	@Column(name="id_especialidad")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@EqualsAndHashCode.Include
	private Integer idEspecialidad;

	@Column(name="titulo")
	private String titulo;
}
