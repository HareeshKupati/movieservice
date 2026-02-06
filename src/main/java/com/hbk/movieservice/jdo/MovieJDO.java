package com.hbk.movieservice.jdo;

import com.hbk.corefw.jdo.CoreActiveJDO;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

import java.util.Calendar;

@Entity
@Table(name = "movie")
public class MovieJDO extends CoreActiveJDO {
    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String info;

    @Column(name = "release_date", nullable = false)
    private Calendar releaseDate;

//    @OneToMany(mappedBy = "movie")
//    private List<MovieTheatreShowJDO> movieTheatreShows;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getInfo() {
        return info;
    }

    public void setInfo(String info) {
        this.info = info;
    }

    public Calendar getReleaseDate() {
        return releaseDate;
    }

    public void setReleaseDate(Calendar releaseDate) {
        this.releaseDate = releaseDate;
    }

//    public List<MovieTheatreShowJDO> getMovieTheatreShows() {
//        return movieTheatreShows;
//    }
//
//    public void setMovieTheatreShows(List<MovieTheatreShowJDO> movieTheatreShows) {
//        this.movieTheatreShows = movieTheatreShows;
//    }
}
