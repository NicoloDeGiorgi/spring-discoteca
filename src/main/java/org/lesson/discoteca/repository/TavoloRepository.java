package org.lesson.discoteca.repository;


import java.util.List;

import org.lesson.discoteca.model.Tavolo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TavoloRepository extends JpaRepository <Tavolo, Integer> {

	List<Tavolo> findBynumeroTavolo(Integer numeroTavolo);



}
