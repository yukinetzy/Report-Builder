import java.time.LocalDate;

public class ReportDirector {
    public Report createShortReport(Report.Builder builder) {
        return builder
                .setTitle("Short Report")
                .setAuthor("System")
                .setContent("This is a short report with a summary only.")
                .setFooter("Page 1")
                .setPage(1)
                .build();
    }

    public Report createFullReport(Report.Builder builder) {
        return builder
                .setTitle("Full Report")
                .setAuthor("Admin")
                .setContent("This is a detailed report with all sections included.")
                .setFooter("Confidential")
                .setDate(LocalDate.now())
                .setFormat("DOCX")
                .setPage(22)
                .build();
    }
}
