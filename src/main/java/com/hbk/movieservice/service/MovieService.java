package com.hbk.movieservice.service;

import com.hbk.corefw.dto.Error;
import com.hbk.corefw.service.CoreService;
import com.hbk.movieservice.dto.MovieDTO;
import com.hbk.movieservice.jdo.MovieJDO;
import com.hbk.movieservice.repository.MovieRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MovieService extends CoreService<MovieDTO, MovieJDO,Long, MovieRepository> {

    @Override
    public void mapToDTO(MovieJDO jdo, MovieDTO dto) {

    }

    @Override
    public void mapToJDO(MovieDTO dto, MovieJDO jdo) {

    }

    @Override
    public List<Error> validateDTO(MovieDTO dto) {
        return List.of();
    }
}
