package ru.ezhak.data_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.ezhak.data_service.entity.Movie;

public interface MovieRepository extends JpaRepository<Movie, Long> {
}
