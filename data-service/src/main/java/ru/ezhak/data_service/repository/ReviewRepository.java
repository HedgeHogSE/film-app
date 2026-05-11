package ru.ezhak.data_service.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import ru.ezhak.data_service.dto.MovieReviewCountReport;
import ru.ezhak.data_service.dto.MovieWithoutReviewReport;
import ru.ezhak.data_service.dto.ReviewView;
import ru.ezhak.data_service.dto.TopRatedMovieReport;
import ru.ezhak.data_service.entity.Review;

public interface ReviewRepository extends JpaRepository<Review, Long> {

    @Query("""
            select new ru.ezhak.data_service.dto.ReviewView(
                r.id, m.id, m.title, m.genre, r.rating, r.comment
            )
            from Review r
            join r.movie m
            where lower(m.title) like lower(concat('%', :title, '%'))
            order by r.id desc
            """)
    List<ReviewView> searchByMovieTitle(String title);

    @Query("""
            select new ru.ezhak.data_service.dto.TopRatedMovieReport(
                m.id, m.title, avg(r.rating), count(r.id)
            )
            from Review r
            join r.movie m
            group by m.id, m.title
            order by avg(r.rating) desc, count(r.id) desc
            """)
    List<TopRatedMovieReport> findTopRatedMovies(org.springframework.data.domain.Pageable pageable);

    @Query("""
            select new ru.ezhak.data_service.dto.MovieReviewCountReport(
                m.id, m.title, count(r.id)
            )
            from Movie m
            left join m.reviews r
            group by m.id, m.title
            order by count(r.id) desc, m.title asc
            """)
    List<MovieReviewCountReport> countReviewsByMovie();

    @Query("""
            select new ru.ezhak.data_service.dto.MovieWithoutReviewReport(
                m.id, m.title, m.genre
            )
            from Movie m
            left join m.reviews r
            where r.id is null
            order by m.title asc
            """)
    List<MovieWithoutReviewReport> findMoviesWithoutReviews();
}
