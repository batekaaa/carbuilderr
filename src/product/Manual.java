package product;

public class Manual {
    private final String content;

    public Manual(String content) {
        this.content = content;
    }

    @Override
    public String toString() {
        return "Manual:\n" + content;
    }
}

