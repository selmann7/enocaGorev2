public class category {
    private int id;
    private String categoryCode;
    private String categoryName;

    public category(int id, String categoryCode, String categoryName) {
        this.id = id;
        this.categoryCode = categoryCode;
        this.categoryName = categoryName;
    }

    public int getId() {
        return id;
    }
    public String getCategoryCode() {
        return categoryCode;
    }
    public String getCategoryName() {
        return categoryName;
    }

    @Override
    public String toString() {
        return categoryName;
    }
}

