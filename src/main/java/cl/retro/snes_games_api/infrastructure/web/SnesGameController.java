package cl.retro.snes_games_api.infrastructure.web;

import cl.retro.snes_games_api.application.GetSnesGamesUseCase;
import cl.retro.snes_games_api.domain.SnesGame;
import cl.retro.snes_games_api.domain.SnesGameRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/snes-games")
public class SnesGameController {

    private final GetSnesGamesUseCase getSnesGamesUseCase;
    private final SnesGameRepository repository;

    public SnesGameController(GetSnesGamesUseCase getSnesGamesUseCase,
                              SnesGameRepository repository) {
        this.getSnesGamesUseCase = getSnesGamesUseCase;
        this.repository = repository;
    }

    @GetMapping
    public List<SnesGame> listAll() {
        return getSnesGamesUseCase.execute();
    }

    @GetMapping("/{id}")
    public ResponseEntity<SnesGame> findById(@PathVariable Long id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }
}