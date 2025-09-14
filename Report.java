import java.time.LocalDate;

public class Report {
    private final String title;
    private final String author;
    private final String content;
    private final String footer;
    private final LocalDate date;
    private final String format;
    private final int page;




    private Report(Builder builder) {
        this.title = builder.title;
        this.author = builder.author;
        this.content = builder.content;
        this.footer = builder.footer;
        this.date = builder.date;
        this.format = builder.format;
        this.page = builder.page;

    }


    @Override
    public String toString() {
        return "=== " + title + " ===\n" +
                "Author: " + author + "\n" +
                "Date: " + date + "\n" +
                "Format; " + format +"\n" +
                "Pages: " + page + "\n" +
                content + "\n" +
                "---" + footer + "---\n";
    }
    public static class Builder {
        private String title;
        private String author;
        private String content;
        private String footer;
        private LocalDate date = LocalDate.now();
        private String format = "PDF";
        private int page = 1;



        public Builder setTitle(String title) {
            this.title = title;
            return this;
        }


        public Builder setAuthor(String author) {
            this.author = author;
            return this;
        }


        public Builder setContent(String content) {
            this.content = content;
            return this;
        }


        public Builder setFooter(String footer) {
            this.footer = footer;
            return this;
        }

        public Builder setDate(LocalDate date) {
            this.date = date;
            return this;
        }

        public Builder setFormat(String format){
            this.format = format;
            return this;
        }

        public Builder setPage(int page) {
            this.page = page;
            return this;
        }



        public Report build() {
            return new Report(this);
        }
    }
}