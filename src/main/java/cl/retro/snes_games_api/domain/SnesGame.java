package cl.retro.snes_games_api.domain;

public record SnesGame(
        Long id,
        String title,
        int releaseYear,
        String genre,
        int stock
) {
    public boolean isAvailable() {
        return stock > 0;
    }

    public SnesGame reserveOne() {
        if (!isAvailable()) {
            throw new OutOfStockException(id);
        }
        return new SnesGame(id, title, releaseYear, genre, stock - 1);
    }
}