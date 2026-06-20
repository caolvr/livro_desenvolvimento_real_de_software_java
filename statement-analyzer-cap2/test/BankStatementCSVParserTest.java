import org.junit.Assert;
import org.junit.Test;

import java.time.LocalDate;

public class BankStatementCSVParserTest {
    private final BankStatementParser parser = new BankStatementCSVParser();

    @Test
    public void shouldParseOneCorrectLine() throws Exception {
        final String line = "30-01-2017,-50,Tesco";
        final BankTransaction result = parser.parseFrom(line);
        final BankTransaction expected = new BankTransaction(LocalDate.of(2017,1,30), -50, "Tesco");

        Assert.assertEquals(expected.date(), result.date());
        Assert.assertEquals(expected.amount(), result.amount(), 0.0001);
        Assert.assertEquals(expected.description(), result.description());
    }
}
