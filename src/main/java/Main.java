import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        person yazar1 = new person(1, "Orhan", "Pamuk", 71);
        person yazar2 = new person(2, "Sabahattin", "Ali", 47);
        person yazar3 = new person(3, "Elif", "Şafak", 52);

        person aktor1 = new person(4, "Leonardo", "DiCaprio", 49);
        person aktor2 = new person(5, "Tom", "Hanks", 67);
        person aktor3 = new person(6, "Meryl", "Streep", 74);
        person aktor4 = new person(7, "Brad", "Pitt", 60);

        person yonetmen1 = new person(8, "Christopher", "Nolan", 53);
        person yonetmen2 = new person(9, "Quentin", "Tarantino", 60);
        person yonetmen3 = new person(10, "Steven", "Spielberg", 77);

        System.out.println("Person nesneleri oluşturuldu");


        category kategori1 = new category(1, "ACT", "Aksiyon");
        category kategori2 = new category(2, "DRM", "Dram");
        category kategori3 = new category(3, "SF", "Bilim Kurgu");
        category kategori4 = new category(4, "ROM", "Roman");


        System.out.println("Category nesneleri oluşturuldu");

        ArrayList<person> inceptionActors = new ArrayList<>();
        inceptionActors.add(aktor1);
        inceptionActors.add(aktor4);

        movie film1 = new movie(
                1,
                "Inception",
                new ArrayList<>(),
                2010,
                150,
                kategori3,
                "movie",
                inceptionActors,
                yonetmen1
        );
        film1.addScore(9);
        film1.addScore(10);
        film1.addScore(8);
        film1.addScore(9);


        ArrayList<person> pulpActors = new ArrayList<>();
        pulpActors.add(aktor2);
        pulpActors.add(aktor4);

        movie film2 = new movie(
                2,
                "Pulp Fiction",
                new ArrayList<>(),
                1994,
                120,
                kategori1,
                "movie",
                pulpActors,
                yonetmen2
        );
        film2.addScore(10);
        film2.addScore(9);
        film2.addScore(10);


        ArrayList<person> schindlerActors = new ArrayList<>();
        schindlerActors.add(aktor3);

        movie film3 = new movie(
                3,
                "Schindler's List",
                new ArrayList<>(),
                1993,
                100,
                kategori2,
                "movie",
                schindlerActors,
                yonetmen3
        );
        film3.addScore(10);
        film3.addScore(10);
        film3.addScore(9);
        film3.addScore(10);


        ArrayList<person> darkKnightActors = new ArrayList<>();
        darkKnightActors.add(aktor1);

        movie film4 = new movie(
                4,
                "The Dark Knight",
                new ArrayList<>(),
                2008,
                130,
                kategori1,
                "movie",
                darkKnightActors,
                yonetmen1
        );
        film4.addScore(10);
        film4.addScore(10);
        film4.addScore(10);

        System.out.println("Movie nesneleri oluşturuldu ve puanlar eklendi");

        book kitap1 = new book(
                5,
                "Kar",
                new ArrayList<>(),
                2002,
                45,
                kategori4,
                "book",
                yazar1,
                426
        );
        kitap1.addScore(8);
        kitap1.addScore(9);
        kitap1.addScore(7);

        book kitap2 = new book(
                6,
                "Kürk Mantolu Madonna",
                new ArrayList<>(),
                1943,
                35,
                kategori4,
                "book",
                yazar2,
                160
        );
        kitap2.addScore(9);
        kitap2.addScore(10);
        kitap2.addScore(9);

        book kitap3 = new book(
                7,
                "Aşk",
                new ArrayList<>(),
                2009,
                80,
                kategori4,
                "book",
                yazar3,
                484
        );
        kitap3.addScore(7);
        kitap3.addScore(8);
        kitap3.addScore(7);
        kitap3.addScore(8);

        System.out.println("Book nesneleri oluşturuldu ve puanlar eklendi");


        user user1 = new user(11, "Selman", "aaaa", "testUser", "123456");
        System.out.println("User nesnesi oluşturuldu");


        netflix netflix = new netflix(new ArrayList<>());
        System.out.println("Netflix nesnesi oluşturuldu");

        netflix.login(user1);
        System.out.println();


        netflix.addMovie(film1);
        netflix.addMovie(film2);
        netflix.addMovie(film3);
        netflix.addMovie(film4);
        netflix.addBook(kitap1);
        netflix.addBook(kitap2);
        netflix.addBook(kitap3);
        System.out.println();



        // N1 En yüksek ortalama skorl
        netflix.showBestMaterial();

        // N2 En düşük ortalama skorlu film
        netflix.showWorstMovie();

        // N3: Belirli kategorideki en pahalı materyal 
        netflix.showMostExpensiveMaterialByCategory(4);

        // N4: Bir aktörün oynadığı tüm filmler
        netflix.showMoviesByActor(4);
    }
}