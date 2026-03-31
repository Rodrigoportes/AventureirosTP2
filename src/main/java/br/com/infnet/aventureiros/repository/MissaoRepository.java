package br.com.infnet.aventureiros.repository;

import br.com.infnet.aventureiros.entity.Missao;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MissaoRepository extends JpaRepository<Missao, Long> {

    @Query("SELECT m.titulo, m.status, m.nivelPerigo, COUNT(p), SUM(p.recompensaOuro) " +
            "FROM Missao m LEFT JOIN m.participantes p " +
            "GROUP BY m.id, m.titulo, m.status, m.nivelPerigo")
    List<Object[]> findMissaoMetrics();
}