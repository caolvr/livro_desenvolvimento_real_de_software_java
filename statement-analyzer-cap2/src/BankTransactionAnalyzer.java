import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Month;
import java.util.List;

public class BankTransactionAnalyzer {
    private static final String RESOURCES = "";

    public void analyze(String fileName, BankStatementParser bankStatementParser) throws IOException {
        final Path path = Path.of(RESOURCES + fileName);
        final List<String> lines = Files.readAllLines(path);
        List<BankTransaction> transactions = bankStatementParser.parseLinesFrom(lines);
        final BankStatementProcessor bankStatementProcessor = new BankStatementProcessor(transactions);
        collectSummary(bankStatementProcessor);
    }

    private static void collectSummary(final BankStatementProcessor bankStatementProcessor) {
        System.out.println("The total for all transactions is: " + bankStatementProcessor.calculateTotalAmount());
        System.out.println("The total for transactions in January is: " + bankStatementProcessor.calculateTotalInMonth(Month.JANUARY));
    }
}