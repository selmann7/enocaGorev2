import java.util.ArrayList;

public abstract class material {
    private int id;
    private String name;
    private ArrayList<Integer> scores;
    private int release_year;
    private category category;
    private int price;
    private String type;

    public material(int id, String name, ArrayList<Integer> scores, int release_year,
                    int price, category category, String type) {
        this.id = id;
        this.name = name;
        this.scores = scores;
        this.release_year = release_year;
        this.price = price;
        this.category = category;
        this.type = type;
    }

    public void addScore(int score) {
        scores.add(score);
    }

    public double getAvgScore() {
        if (scores.isEmpty()) return 0.0;

        int total = 0;
        for (int score : scores) {
            total += score;
        }
        return (double) total / scores.size();
    }

    public abstract void showDetail();

    public int getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public ArrayList<Integer> getScores() {
        return scores;
    }
    public int getRelease_year() {
        return release_year;
    }
    public category getCategory() {
        return category;
    }
    public int getPrice() {
        return price;
    }
    public String getType() {
        return type;
    }
}

