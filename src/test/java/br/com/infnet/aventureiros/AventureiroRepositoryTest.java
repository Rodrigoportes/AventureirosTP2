package br.com.infnet.aventureiros;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import br.com.infnet.aventureiros.entity.*;
import br.com.infnet.aventureiros.repository.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
class AventureiroRepositoryTest {

    @Autowired private AventureiroRepository aventureiroRepository;
    @Autowired private OrganizacaoRepository orgRepository;
    @Autowired private UsuarioRepository userRepository;
    @Autowired private MissaoRepository missaoRepository;

    @BeforeEach
    void setup() {
        // 1. Pegamos a organização que já existe no Docker (Legado)
        Organizacao org = orgRepository.findById(1L).orElseThrow();
        Usuario user = userRepository.findById(1L).orElseThrow();

        // 2. Criamos um aventureiro de teste
        Aventureiro heroi = new Aventureiro();
        heroi.setNome("Arthur Pendragon");
        heroi.setClasse("Guerreiro");
        heroi.setNivel(10);
        heroi.setAtivo(true);
        heroi.setOrganizacao(org);
        heroi.setUsuarioCriador(user);
        aventureiroRepository.save(heroi);

        // 3. Criamos uma missão e uma participação para gerar o Ranking
        Missao m = new Missao();
        m.setTitulo("Derrotar o Dragão");
        m.setStatus("Concluída");
        m.setNivelPerigo("Alto");
        m.setOrganizacao(org);
        missaoRepository.save(m);

        ParticipacaoMissao p = new ParticipacaoMissao();
        p.setMissao(m);
        p.setAventureiro(heroi);
        p.setPapel("Tanque");
        p.setRecompensaOuro(500.0);
        p.setDestaque(true);
        // Em relacionamentos bidirecionais, lembre de adicionar na lista do pai se necessário
        heroi.getParticipacoes().add(p);

        missaoRepository.save(m); // Salva a cascata
    }

    @Test
    void deveListarAventureirosComFiltro() {
        Page<Aventureiro> result = aventureiroRepository
                .findByAtivoAndClasseAndNivelGreaterThanEqual(true, "Guerreiro", 5, PageRequest.of(0, 10));

        assertFalse(result.isEmpty());
        assertEquals("Arthur Pendragon", result.getContent().get(0).getNome());
    }

    @Test
    void deveGerarRankingDeRecompensas() {
        List<Object[]> ranking = aventureiroRepository.findRankingAventureiros();

        assertFalse(ranking.isEmpty());
        // O primeiro item do ranking deve ser nosso herói com 500 de ouro
        assertEquals("Arthur Pendragon", ranking.get(0)[0]);
        assertEquals(500.0, ranking.get(0)[2]);
    }
}