package cl.retro.snes_games_api.domain;

public record SnesGame(
        Long id,
        String title,
        int releaseYear,
        String genre
) {
}