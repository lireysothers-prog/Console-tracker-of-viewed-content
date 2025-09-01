package app;

public class Serials extends MediaItem {
    private int seasonsWatched;
    private int totalSeasons;
    private int episodesWatched;

    @Override
    public String getType() {
        return "Serial";
    }

    public int getSeasonsWatched() {
        return seasonsWatched;
    }

    public void setSeasonsWatched(int seasonsWatched) {
        this.seasonsWatched = seasonsWatched;
    }

    public int getTotalSeasons() {
        return totalSeasons;
    }

    public void setTotalSeasons(int totalSeasons) {
        this.totalSeasons = totalSeasons;
    }

    public int getEpisodesWatched() {
        return episodesWatched;
    }

    public void setEpisodesWatched(int episodesWatched) {
        this.episodesWatched = episodesWatched;
    }
}
