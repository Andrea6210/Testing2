import java.time.OffsetDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.time.format.FormatStyle;
import java.time.ZonedDateTime;


public class Main {

    public static void main(String[] args) {

        ZonedDateTime data1 = OffsetDateTime.parse("2002-03-01T13:00:00Z")
                .atZoneSimilarLocal(ZoneId.of("Europe/Rome"));

        System.out.println("Data1: " + data1);
        stampaFormatoFull(data1);
        stampaFormatoShort(data1);
        stampaFormatoMedium(data1);
    }


    public static String stampaFormatoFull(ZonedDateTime data1) {
        String dataStringFull = data1.format(DateTimeFormatter.ofLocalizedDateTime(FormatStyle.FULL));
        System.out.println("FULL: " + dataStringFull);
        return dataStringFull;
    }

    public static String stampaFormatoShort(ZonedDateTime data1) {
        String dataStringShort = data1.format(DateTimeFormatter.ofLocalizedDateTime(FormatStyle.SHORT));
        System.out.println("SHORT: " + dataStringShort);
        return dataStringShort;
    }


    public static String stampaFormatoMedium(ZonedDateTime data1) {
        String dataStringMedium = data1.format(DateTimeFormatter.ofLocalizedDateTime(FormatStyle.MEDIUM));
        System.out.println("MEDIUM: " + dataStringMedium);
        return dataStringMedium;
    }
}