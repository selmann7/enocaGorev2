import java.util.ArrayList;

public class book extends material {
    private person writer;
    private int numberOfPages;

    public book(int id, String name, ArrayList<Integer> scores, int release_year,
                int price, category category, String type, person writer, int numberOfPages) {
        super(id, name, scores, release_year, price, category, type);
        this.writer = writer;
        this.numberOfPages = numberOfPages;
    }

    public void setWriter(person newWriter) {
        this.writer = newWriter;
    }

    public person getWriter() {
        return writer;
    }
    public int getNumberOfPages() {
        return numberOfPages;
    }


    @Override
    public void showDetail() {
        System.out.println("=== KİTAP DETAYI ===");
        System.out.println("ID: " + getId());
        System.out.println("İsim: " + getName());
        System.out.println("Yazar: " + writer);
        System.out.println("Sayfa Sayısı: " + numberOfPages);
        System.out.println("Yayın Yılı: " + getRelease_year());
        System.out.println("Kategori: " + getCategory());
        System.out.println("Fiyat: " + getPrice() + " TL");
        System.out.println("Ortalama Puan: " + String.format("%.2f", getAvgScore()));
        System.out.println("==================\n");
    }
}