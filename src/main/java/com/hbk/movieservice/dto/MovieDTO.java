package com.hbk.movieservice.dto;

import com.hbk.corefw.dto.CoreActiveDTO;

import java.util.Calendar;

public class MovieDTO extends CoreActiveDTO {
    private String name;
    private String info;
    private Calendar releaseDate;
//    private List<MovieTheatreShowDTO> movieTheatreShows;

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

//    public List<MovieTheatreShowDTO> getMovieTheatreShows() {
//        return movieTheatreShows;
//    }
//
//    public void setMovieTheatreShows(List<MovieTheatreShowDTO> movieTheatreShows) {
//        this.movieTheatreShows = movieTheatreShows;
//    }
}
