import java.util.ArrayList;

public class movie extends material {
    private ArrayList<person> actors;
    private person director;

    public movie(int id, String name, ArrayList<Integer> scores, int release_year,
                 int price, category category, String type, ArrayList<person> actors, person director) {
        super(id, name, scores, release_year, price, category, type);
        this.actors = actors;
        this.director = director;
    }

    public void addActor(person actor) {
        actors.add(actor);
    }

    public ArrayList<person> getActors() {
        return actors;
    }
    public person getDirector() {
        return director;
    }



    @Override
    public void showDetail() {
        System.out.println("=== FİLM DETAYI ===");
        System.out.println("ID: " + getId());
        System.out.println("İsim: " + getName());
        System.out.println("Yönetmen: " + director);
        System.out.print("Oyuncular: ");
        for (int i = 0; i < actors.size(); i++) {
            System.out.print(actors.get(i));
            if (i < actors.size() - 1) System.out.print(", ");
        }
        System.out.println();
        System.out.println("Yayın Yılı: " + getRelease_year());
        System.out.println("Kategori: " + getCategory());
        System.out.println("Fiyat: " + getPrice() + " TL");
        System.out.println("Ortalama Puan: " + String.format("%.2f", getAvgScore()));
        System.out.println("==================\n");
    }
}