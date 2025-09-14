public class Main {
    public static void main(String[] args) {
        ReportDirector director = new ReportDirector();

        Report shortReport = director.createShortReport(new Report.Builder());
        System.out.println(shortReport);

        Report fullReport = director.createFullReport(new Report.Builder());
        System.out.println(fullReport);

        Report customReport = new Report.Builder()
                .setTitle("Custom Report")
                .setAuthor("Sultan")
                .setContent("This report was built step by step using the Builder pattern.")
                .setFooter("End of Report")
                .setFormat("HTML")
                .setPage(55)
                .build();

        System.out.println(customReport);
    }
}
