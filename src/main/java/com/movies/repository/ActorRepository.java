package com.movies.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.movies.model.Actor;

@Repository
public interface ActorRepository extends JpaRepository<Actor, Long> {
    // Meetod näitlejate otsimiseks nime osa järgi (tõstutundetu)
    List<Actor> findByNameContainingIgnoreCase(String name);
}