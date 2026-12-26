import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class ReportCardGenerator {
    public static void main(String[] args) {
        String input = args.length > 0 ? args[0] : "marks.txt";
        try {
            List<String> report = new ArrayList<>();
            report.add("===== REPORT CARD =====");
            int lineNumber = 0;
            for (String line : Files.readAllLines(Path.of(input))) {
                lineNumber++;
                if (!line.isBlank()) {
                    report.add(process(line, lineNumber));
                }
            }
            Files.write(Path.of("report.txt"), report);
            report.forEach(System.out::println);
            System.out.println("\nReport saved to report.txt");
        } catch (NoSuchFileException e) {
            System.out.println("File not found: " + input);
        } catch (IOException e) {
            System.out.println("File error: " + e.getMessage());
        }
    }

    static String process(String line, int lineNumber) {
        String[] parts = line.split(",");
        String skipped = "Line " + lineNumber + " skipped: ";
        if (parts.length != 4 || parts[0].isBlank()) {
            return skipped + "expected a name and 3 marks";
        }
        int total = 0;
        for (int i = 1; i < parts.length; i++) {
            try {
                int mark = Integer.parseInt(parts[i].trim());
                if (mark < 0 || mark > 100) {
                    return skipped + "mark out of range (" + mark + ")";
                }
                total += mark;
            } catch (NumberFormatException e) {
                return skipped + "invalid mark (" + parts[i].trim() + ")";
            }
        }
        double percentage = total / 3.0;
        return String.format("%-8s %6.2f%%  Grade %s", parts[0].trim(), percentage, grade(percentage));
    }

    static String grade(double p) {
        if (p >= 90) return "A+";
        if (p >= 75) return "A";
        if (p >= 60) return "B";
        if (p >= 40) return "C";
        return "F";
    }
}
