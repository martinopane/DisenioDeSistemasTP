package logica.Fuentes;

import jakarta.persistence.*;


// Placeholder basado en el uso en HechoController
@Entity
@Table(name = "fuente") // Asumo el nombre de la tabla
public class Fuente {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(name = "tipo_fuente")
    private TipoFuente tipoFuente;

    public void setTipoFuente(TipoFuente tipo) { this.tipoFuente = tipo; }
    public Long getId() { return id; }
}