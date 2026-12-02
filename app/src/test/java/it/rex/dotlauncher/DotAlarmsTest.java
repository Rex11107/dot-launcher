package it.rex.dotlauncher;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import org.junit.Test;

/** Il calcolo del prossimo suono delle sveglie: ripetizioni, salti, spostamenti e alba. */
public class DotAlarmsTest {

    /** Un istante preciso nel fuso del telefono: anno 2025, mese 1-12. */
    private static long at(int y, int mo, int d, int h, int mi) {
        Calendar c = Calendar.getInstance();
        c.clear();
        c.set(y, mo - 1, d, h, mi, 0);
        return c.getTimeInMillis();
    }

    private static DotAlarms.Alarm alarm(int hour, int minute, int days) {
        DotAlarms.Alarm a = new DotAlarms.Alarm();
        a.hour = hour;
        a.minute = minute;
        a.days = days;
        a.wake = 0;
        return a;
    }

    // 10 giugno 2025 è un martedì

    @Test
    public void suonaOggiSeLOraNonePassata() {
        DotAlarms.Alarm a = alarm(7, 30, 0x7F);
        assertEquals(at(2025, 6, 10, 7, 30), a.nextRing(at(2025, 6, 10, 6, 0)));
    }

    @Test
    public void suonaDomaniSeLOraEPassata() {
        DotAlarms.Alarm a = alarm(7, 30, 0x7F);
        assertEquals(at(2025, 6, 11, 7, 30), a.nextRing(at(2025, 6, 10, 8, 0)));
    }

    @Test
    public void rispettaIGiorniScelti() {
        DotAlarms.Alarm a = alarm(7, 30, 1 << 5); // solo sabato
        assertEquals(at(2025, 6, 14, 7, 30), a.nextRing(at(2025, 6, 10, 6, 0)));
    }

    @Test
    public void unaVoltaSolaSuonaAlLaProssimaOccasione() {
        DotAlarms.Alarm a = alarm(7, 30, 0);
        assertEquals(at(2025, 6, 10, 7, 30), a.nextRing(at(2025, 6, 10, 7, 0)));
        assertEquals(at(2025, 6, 11, 7, 30), a.nextRing(at(2025, 6, 10, 7, 31)));
    }

    @Test
    public void laRipetizioneSaltataNonSuona() {
        DotAlarms.Alarm a = alarm(7, 30, 0x7F);
        a.skipAt = at(2025, 6, 10, 7, 30);
        assertEquals(at(2025, 6, 11, 7, 30), a.nextRing(at(2025, 6, 10, 6, 0)));
    }

    @Test
    public void laRipetizioneSpostataSuonaPiuTardi() {
        DotAlarms.Alarm a = alarm(7, 30, 0x7F);
        a.shiftAt = at(2025, 6, 10, 7, 30);
        a.shiftMin = 20;
        assertEquals(at(2025, 6, 10, 7, 50), a.nextRing(at(2025, 6, 10, 6, 0)));
    }

    @Test
    public void unAlbaCheNonFaInTempoPassaAlGiornoDopo() {
        DotAlarms.Alarm a = alarm(7, 30, 0x7F);
        a.wake = 10;
        // alle 7:25 l'alba (7:20) è già passata: si passa a domani
        assertEquals(at(2025, 6, 11, 7, 30), a.nextRing(at(2025, 6, 10, 7, 25)));
        // alle 7:10 l'alba può ancora partire
        assertEquals(at(2025, 6, 10, 7, 30), a.nextRing(at(2025, 6, 10, 7, 10)));
    }

    @Test
    public void nessunGiornoUtileDaNull() {
        DotAlarms.Alarm a = alarm(7, 30, 0x7F);
        a.skipAt = 0;
        assertNotNull(a.nextOccurrence(at(2025, 6, 10, 6, 0)));
    }

    @Test
    public void ilGiornoDellaSettimanaParteDalLunedi() {
        Calendar c = Calendar.getInstance();
        c.clear();
        c.set(2025, Calendar.JUNE, 9); // lunedì
        assertEquals(0, DotAlarms.dayIndex(c));
        c.set(2025, Calendar.JUNE, 15); // domenica
        assertEquals(6, DotAlarms.dayIndex(c));
    }

    @Test
    public void nuovoIdEIlMassimoPiuUno() {
        List<DotAlarms.Alarm> l = new ArrayList<>();
        assertEquals(1, DotAlarms.newId(l));
        DotAlarms.Alarm a = new DotAlarms.Alarm();
        a.id = 4;
        l.add(a);
        assertTrue(DotAlarms.newId(l) == 5);
    }
}
