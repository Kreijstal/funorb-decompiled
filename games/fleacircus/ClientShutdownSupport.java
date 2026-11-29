/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class ClientShutdownSupport {
    static Calendar field_c;
    static CrossfadingMidiPcmStream field_b;
    static IndexedSprite[] field_a;

    public static void clearShutdownSupportReferences(boolean param0) {
        if (param0) {
          field_b = null;
          field_c = null;
          field_a = null;
          return;
        }
        ClientShutdownSupport.shutdownClientServices(72);
        field_b = null;
        field_c = null;
        field_a = null;
    }

    final static void shutdownClientServices(int param0) {
        IntrusiveNode.exitFullscreenMode(false);
        if (null != AppletCanvasState.field_e) {
          IntrusiveNode.detachCanvasInputListeners((byte) -6, AppletCanvasState.field_e);
        }
        if (param0 != 1) {
          field_c = (Calendar) null;
          AsciiTextSupport.clearInputHandlerReference(0);
          ContactEntry.detachSharedMouseHandler((byte) -82);
          StrongCacheEntry.closeArchiveAndCacheServices((byte) 60);
          if (VolumeSlider.isGameSocketLoggedIn((byte) 127)) {
            OutgoingPacketState.field_b.writeCipheredByte(8, 1);
            SingleChildWidgetContainer.flushOutgoingGamePackets((byte) 41, 0);
            BufferedRandomAccessFile.closeGameSocket(-28354);
            return;
          }
          BufferedRandomAccessFile.closeGameSocket(-28354);
          return;
        }
        AsciiTextSupport.clearInputHandlerReference(0);
        ContactEntry.detachSharedMouseHandler((byte) -82);
        StrongCacheEntry.closeArchiveAndCacheServices((byte) 60);
        if (!VolumeSlider.isGameSocketLoggedIn((byte) 127)) {
          BufferedRandomAccessFile.closeGameSocket(-28354);
          return;
        }
        OutgoingPacketState.field_b.writeCipheredByte(8, 1);
        SingleChildWidgetContainer.flushOutgoingGamePackets((byte) 41, 0);
        BufferedRandomAccessFile.closeGameSocket(-28354);
    }

    static {
        field_c = Calendar.getInstance(TimeZone.getTimeZone("GMT"));
    }
}
