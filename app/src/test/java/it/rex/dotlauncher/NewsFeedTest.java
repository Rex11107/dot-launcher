package it.rex.dotlauncher;

import static org.junit.Assert.assertArrayEquals;
import static org.junit.Assert.assertEquals;

import java.util.ArrayList;
import java.util.List;
import org.junit.Test;

/** Le fonti delle notizie (elenco scritto a mano) e le date dei feed. */
public class NewsFeedTest {

    @Test
    public void leFontiSiLeggonoUnaPerRiga() {
        List<String[]> s = NewsFeed.sources("Il Post|https://www.ilpost.it/feed/\n\nsenza barra\nAltro | https://a.it/rss \nvuota|");
        assertEquals(2, s.size());
        assertArrayEquals(new String[]{"Il Post", "https://www.ilpost.it/feed/"}, s.get(0));
        assertArrayEquals(new String[]{"Altro", "https://a.it/rss"}, s.get(1));
    }

    @Test
    public void andataERitornoDelleFonti() {
        List<String[]> s = new ArrayList<>();
        s.add(new String[]{"Nome|con barra", "https://x.it/feed"});
        String text = NewsFeed.join(s);
        assertEquals("Nome con barra|https://x.it/feed", text);
        assertArrayEquals(new String[]{"Nome con barra", "https://x.it/feed"}, NewsFeed.sources(text).get(0));
    }

    @Test
    public void dateRss() {
        long expected = 1749544200000L; // 10 giugno 2025, 08:30 UTC
        assertEquals(expected, NewsFeed.parseDate("Tue, 10 Jun 2025 08:30:00 +0000"));
        assertEquals(expected, NewsFeed.parseDate("Tue, 10 Jun 2025 10:30:00 +0200"));
        assertEquals(expected, NewsFeed.parseDate("Tue, 10 Jun 2025 08:30:00 GMT"));
    }

    @Test
    public void dateIso() {
        long expected = 1749544200000L;
        assertEquals(expected, NewsFeed.parseDate("2025-06-10T08:30:00Z"));
        assertEquals(expected, NewsFeed.parseDate("2025-06-10T10:30:00+02:00"));
    }

    @Test
    public void dataNonValidaDaZero() {
        assertEquals(0, NewsFeed.parseDate("ieri sera"));
        assertEquals(0, NewsFeed.parseDate(""));
    }
}
