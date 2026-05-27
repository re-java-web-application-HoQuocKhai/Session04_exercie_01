package com.re.exercise_01;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/v1") // Thêm RequestMapping cấp controller
public class MovieController {

    static class Movie {
        private String movieId;
        private String title;
        private String genre;
        private double rating;

        public Movie(String movieId, String title, String genre, double rating) {
            this.movieId = movieId;
            this.title = title;
            this.genre = genre;
            this.rating = rating;
        }

        // BẮT BUỘC phải có các Getters để Spring Boot (Jackson) có thể đọc dữ liệu và chuyển sang JSON
        public String getMovieId() { return movieId; }
        public String getTitle() { return title; }
        public String getGenre() { return genre; }
        public double getRating() { return rating; }
    }

    @GetMapping("/movies") // Kết hợp với /api/v1 ở trên, ta có endpoint: /api/v1/movies
    public List<Movie> getMovies() { // Sửa kiểu trả về thành List<Movie>
        List<Movie> movies = new ArrayList<>();
        movies.add(new Movie("M001", "Inception", "Sci-Fi", 8.8));
        movies.add(new Movie("M002", "Parasite", "Drama", 8.6));

        return movies; // Trả về trực tiếp đối tượng List
    }
}
