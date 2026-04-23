package org.lesson.discoteca.repository;

import java.util.List;

import org.lesson.discoteca.model.Evento;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EventoRepository extends JpaRepository <Evento, Integer> {

	List<Evento> findBynomeEvento(String nomeEvento);

}
