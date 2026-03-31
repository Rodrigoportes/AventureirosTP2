package br.com.infnet.aventureiros.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.OffsetDateTime;

@Data
@Entity
@Table(name = "participacoes_missao", schema = "aventura")
public class ParticipacaoMissao {

    @EmbeddedId
    private ParticipacaoMissaoId id = new ParticipacaoMissaoId();


    @ManyToOne
    @MapsId("missaoId")
    @JoinColumn(name = "missao_id")
    private Missao missao;

    @ManyToOne
    @MapsId("aventureiroId")
    @JoinColumn(name = "aventureiro_id")
    private Aventureiro aventureiro;

    @Column(name = "papel_missao", nullable = false)
    private String papel; // Ex: Tanque, Curandeiro, Dano

    @Column(name = "recompensa_ouro")
    private Double recompensaOuro = 0.0;

    @Column(nullable = false)
    private Boolean destaque = false;

    @Column(name = "data_registro", updatable = false)
    private OffsetDateTime dataRegistro = OffsetDateTime.now();
}