import java.io.IOException;

public class Main {
    public static void main(String[] args) throws IOException {
        String fileName = "statement.csv";
        final BankTransactionAnalyzer bankTransactionAnalyzer = new BankTransactionAnalyzer();
        final BankStatementParser parser = new BankStatementCSVParser();

        bankTransactionAnalyzer.analyze(fileName, parser);
    }
}
