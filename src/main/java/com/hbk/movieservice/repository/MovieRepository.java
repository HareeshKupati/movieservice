package com.hbk.movieservice.repository;

import com.hbk.corefw.repository.CoreRepository;
import com.hbk.movieservice.jdo.MovieJDO;
import org.springframework.stereotype.Repository;

@Repository
public interface MovieRepository extends CoreRepository<MovieJDO, Long> {
}
