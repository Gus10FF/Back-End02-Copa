package com.copa.mundo.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import com.copa.mundo.entities.Times;

public interface TimesRepository extends JpaRepository<Times, Long> {

}
