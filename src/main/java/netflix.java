import java.util.ArrayList;

public class netflix {
    private ArrayList<material> materials;
    private user credential;
    private boolean isLogin;

    public netflix(ArrayList<material> materials) {
        this.materials = materials;
        this.isLogin = false;
    }

    public void login(user user) {
        if (user.getUserName().equals("testUser") && user.getPassword().equals("123456")) {
            this.isLogin = true;
            this.credential = user;
            System.out.println(" Giriş başarılı " + user.getFirstName());
        } else {
            System.out.println("Kullanıcı adı veya şifre hatalı");
        }
    }

    public void addMovie(movie m1) {
        if (isLogin) {
            materials.add(m1);
            System.out.println("Film eklendi: " + m1.getName());
        } else {
            System.out.println("Lütfen önce giriş yapın");
        }
    }

    public void addBook(book b1) {
        if (isLogin) {
            materials.add(b1);
            System.out.println("Kitap eklendi: " + b1.getName());
        } else {
            System.out.println("Lütfen önce giriş yapın");
        }
    }

    public void addMaterial(material m2) {
        if (isLogin) {
            materials.add(m2);
            System.out.println("Material eklendi: " + m2.getName());
        } else {
            System.out.println("Lütfen önce giriş yapın");
        }
    }

    public void showBestMaterial() {
        if (materials.isEmpty()) {
            System.out.println("Henüz material yok");
            return;
        }

        material best = materials.get(0);
        for (material m : materials) {
            if (m.getAvgScore() > best.getAvgScore()) {
                best = m;
            }
        }

        System.out.println("EN YÜKSEK PUANLI MATERYAL:");
        best.showDetail();
    }

    public void showWorstMovie() {
        movie worst = null;

        for (material m : materials) {
            if (m instanceof movie) {
                if (worst == null || m.getAvgScore() < worst.getAvgScore()) {
                    worst = (movie) m;
                }
            }
        }

        if (worst != null) {
            System.out.println("EN DÜŞÜK PUANLI FİLM:");
            worst.showDetail();
        } else {
            System.out.println("Henüz film yok");
        }
    }

    public void showMostExpensiveMaterialByCategory(int categoryId) {
        material mostExpensive = null;

        for (material m : materials) {
            if (m.getCategory().getId() == categoryId) {
                if (mostExpensive == null || m.getPrice() > mostExpensive.getPrice()) {
                    mostExpensive = m;
                }
            }
        }

        if (mostExpensive != null) {
            System.out.println("KATEGORİDEKİ EN PAHALI MATERYAL (Kategori ID: " + categoryId + "):");
            mostExpensive.showDetail();
        } else {
            System.out.println("Bu kategoride materyal bulunamadı");
        }
    }

    public void showMoviesByActor(int personId) {
        System.out.println("AKTÖRÜN OYNADIĞI FİLMLER (Person ID: " + personId + "):");
        boolean found = false;

        for (material m : materials) {
            if (m instanceof movie) {
                movie movie = (movie) m;
                for (person actor : movie.getActors()) {
                    if (actor.getId() == personId) {
                        movie.showDetail();
                        found = true;
                        break;
                    }
                }
            }
        }

        if (!found) {
            System.out.println("Bu aktörün oynadığı film bulunamadı");
        }

    }
}