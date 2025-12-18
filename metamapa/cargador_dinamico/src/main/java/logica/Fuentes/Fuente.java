package logica.Fuentes;

import jakarta.persistence.*;



@Entity
@Table(name = "fuente")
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