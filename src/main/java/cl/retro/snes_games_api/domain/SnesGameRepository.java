package cl.retro.snes_games_api.domain;

import java.util.List;
import java.util.Optional;

public interface SnesGameRepository {
    List<SnesGame> findAll();
    Optional<SnesGame> findById(Long id);
    SnesGame save(SnesGame game);
}