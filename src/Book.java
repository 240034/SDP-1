class Book {
    private String title;
    private String author;
    private int pages;
    private boolean hardcover;

    private Book (Builder builder) {
        this.title = builder.title;
        this.author = builder.author;
        this.pages = builder.pages;
        this.hardcover = builder.hardcover;
    }

    static class Builder {
        private String title;
        private String author;
        private int pages;
        private boolean hardcover;

        public Builder setTitle(String title) {
            this.title = title;
            return this;
        }

        public Builder setAuthor(String author) {
            this.author = author;
            return this;
        }

        public Builder setPages(int pages) {
            this.pages = pages;
            return this;
        }

        public Builder setHardcover(boolean hardcover) {
            this.hardcover = hardcover;
            return this;
        }

        public Book build() {
            return new Book(this);
        }
    }

    @Override
    public String toString() {
        return "Book [title=" + title +
                ", author=" + author +
                ", pages=" + pages +
                ", hardcover=" + hardcover + "]";
    }
}