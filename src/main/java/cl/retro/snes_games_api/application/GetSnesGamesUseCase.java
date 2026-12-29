package cl.retro.snes_games_api.application;

import cl.retro.snes_games_api.domain.SnesGame;
import cl.retro.snes_games_api.domain.SnesGameRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GetSnesGamesUseCase {

    private final SnesGameRepository repository;

    public GetSnesGamesUseCase(SnesGameRepository repository) {
        this.repository = repository;
    }

    public List<SnesGame> execute() {
        return repository.findAll();
    }
}