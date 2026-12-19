package com.streamify.music.catalog;

import com.streamify.music.models.Song;
import com.streamify.music.utils.SongPrinter;

public class CatalogDemo {
    static void main() {
        Song song = new Song("Alive", 200);
        song.printSummary();
        SongPrinter.printGenre(song);

    }
}
