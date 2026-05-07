package ni.edu.uam.docentes.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "carreras")
@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor

public class Carreras {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name =  "descripcion_carrera",nullable = false,length = 100)
    private String id;
    @Column(name =  "descripcion_carrera",nullable = false,length = 100)
    private String nombre ;
    @Column(name =  "descripcion_carrera",nullable = false,length = 250)
    private String descripcion;


}
