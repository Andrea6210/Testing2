import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

import java.time.OffsetDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.Locale;


class MainTest {

    private static ZonedDateTime dataTest;
    @BeforeAll
    static void setUp() {

        Locale.setDefault(Locale.ITALIAN);


        dataTest = OffsetDateTime.parse("2002-03-01T13:00:00Z")
                .atZoneSimilarLocal(ZoneId.of("Europe/Rome"));

    }

    @Test
    void stampaFormatoFull() {
        String voluta="venerdì 1 marzo 2002 13:00:00 Ora standard dell’Europa centrale";
        String attuale = Main.stampaFormatoFull(dataTest);
        assertEquals(voluta,attuale);
    }

    @Test
    void stampaFormatoShort() {
        String voluta = "01/03/02, 13:00";
        String attuale = Main.stampaFormatoShort(dataTest);
        assertEquals(voluta,attuale);
    }

    @Test
    void stampaFormatoMedium() {
        String voluta = "1 mar 2002, 13:00:00";
        String attuale = Main.stampaFormatoMedium(dataTest);
        assertEquals(voluta,attuale);
    }
}