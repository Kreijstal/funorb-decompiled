/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class hh {
    static Calendar field_c;
    static CrossfadingMidiPcmStream field_b;
    static IndexedSprite[] field_a;

    public static void a(boolean param0) {
        if (param0) {
          field_b = null;
          field_c = null;
          field_a = null;
          return;
        }
        hh.a(72);
        field_b = null;
        field_c = null;
        field_a = null;
    }

    final static void a(int param0) {
        IntrusiveNode.a(false);
        if (null != AppletCanvasState.field_e) {
          IntrusiveNode.a((byte) -6, AppletCanvasState.field_e);
        }
        if (param0 != 1) {
          field_c = (Calendar) null;
          fm.a(0);
          ContactEntry.e((byte) -82);
          StrongCacheEntry.closeArchiveAndCacheServices((byte) 60);
          if (VolumeSlider.isGameSocketLoggedIn((byte) 127)) {
            OutgoingPacketState.field_b.writeCipheredByte(8, 1);
            SingleChildWidgetContainer.b((byte) 41, 0);
            BufferedRandomAccessFile.c(-28354);
            return;
          }
          BufferedRandomAccessFile.c(-28354);
          return;
        }
        fm.a(0);
        ContactEntry.e((byte) -82);
        StrongCacheEntry.closeArchiveAndCacheServices((byte) 60);
        if (!VolumeSlider.isGameSocketLoggedIn((byte) 127)) {
          BufferedRandomAccessFile.c(-28354);
          return;
        }
        OutgoingPacketState.field_b.writeCipheredByte(8, 1);
        SingleChildWidgetContainer.b((byte) 41, 0);
        BufferedRandomAccessFile.c(-28354);
    }

    static {
        field_c = Calendar.getInstance(TimeZone.getTimeZone("GMT"));
    }
}
