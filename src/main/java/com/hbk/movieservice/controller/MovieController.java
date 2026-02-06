package com.hbk.movieservice.controller;

import com.hbk.corefw.controller.SimpleCrudController;
import com.hbk.movieservice.dto.MovieDTO;
import com.hbk.movieservice.jdo.MovieJDO;
import com.hbk.movieservice.repository.MovieRepository;
import com.hbk.movieservice.service.MovieService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/movies")
public class MovieController extends SimpleCrudController<MovieDTO, MovieJDO, Long, MovieRepository, MovieService> {

}
