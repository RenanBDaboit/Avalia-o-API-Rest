package br.com.avaliacao.api_telemetria.repository;

import br.com.avaliacao.api_telemetria.entity.Motor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Interface que representa a tabela motores do banco de dados, serve para ser possível
 * modificar e receber os dados dos motores vindos do banco
 */

@Repository
public interface MotorRepository extends JpaRepository<Motor, Integer>{
    Optional<Motor> findByCodigoAtivo(String codigoAtivo);

    boolean existsByCodigoAtivo(String codigoAtivo);

    boolean existsByCodigoAtivoAndIdNot(String codigoAtivo, Integer id);
}
