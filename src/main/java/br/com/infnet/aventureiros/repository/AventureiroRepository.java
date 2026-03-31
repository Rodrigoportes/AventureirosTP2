package br.com.infnet.aventureiros.repository;

import br.com.infnet.aventureiros.entity.Aventureiro;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AventureiroRepository extends JpaRepository<Aventureiro, Long> {

    // Listagem com filtros
    Page<Aventureiro> findByAtivoAndClasseAndNivelGreaterThanEqual(
            Boolean ativo, String classe, Integer nivelMinimo, Pageable pageable);

    // Busca textual
    Page<Aventureiro> findByNomeContainingIgnoreCase(String nome, Pageable pageable);

    // Ranking de Participação
    @Query("SELECT a.nome, COUNT(p), SUM(p.recompensaOuro), COUNT(CASE WHEN p.destaque = true THEN 1 END) " +
            "FROM Aventureiro a JOIN a.participacoes p " +
            "GROUP BY a.nome ORDER BY SUM(p.recompensaOuro) DESC")
    List<Object[]> findRankingAventureiros();
}