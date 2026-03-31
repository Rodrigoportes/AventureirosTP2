package br.com.infnet.aventureiros.entity;

import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.io.Serializable;

@Data
@Embeddable
@NoArgsConstructor
@AllArgsConstructor
public class ParticipacaoMissaoId implements Serializable {
    private Long missaoId;
    private Long aventureiroId;
}