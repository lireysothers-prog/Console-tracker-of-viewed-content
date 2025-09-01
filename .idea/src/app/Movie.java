package app;

public class Movie extends MediaItem {
private int durationMinutes;

    @Override
    public String getType() {
        return "Movie";
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public void setDurationMinutes(int durationMinutes) {
        this.durationMinutes = durationMinutes;
    }
    }
