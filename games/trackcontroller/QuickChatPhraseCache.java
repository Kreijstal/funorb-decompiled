/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class QuickChatPhraseCache {
    private Archive field_g;
    private WeightedObjectCache field_d;
    static java.awt.Canvas field_f;
    private Archive field_b;
    static Calendar field_e;
    static int[] field_c;
    static String field_a;

    final static void drawDialogOverlay(boolean param0, int param1, boolean param2) {
        if (param1 != 0) {
          QuickChatPhraseCache.drawDialogOverlay(false, -67, false);
          if (param0) {
            SoftwareRasterizer.fillRectangleAlpha(0, 0, SoftwareRasterizer.stride, SoftwareRasterizer.field_k, 0, 192);
            DiskArchiveRequest.drawAllDialogLayers(param0, -94);
            return;
          }
          SoftwareRasterizer.clearRaster();
          DiskArchiveRequest.drawAllDialogLayers(param0, -94);
          return;
        }
        if (param0) {
          SoftwareRasterizer.fillRectangleAlpha(0, 0, SoftwareRasterizer.stride, SoftwareRasterizer.field_k, 0, 192);
          DiskArchiveRequest.drawAllDialogLayers(param0, -94);
          return;
        }
        SoftwareRasterizer.clearRaster();
        DiskArchiveRequest.drawAllDialogLayers(param0, -94);
    }

    public static void clearStaticReferences(int param0) {
        field_a = null;
        field_e = null;
        if (param0 == 49) {
          field_f = null;
          field_c = null;
          return;
        }
        field_e = (Calendar) null;
        field_f = null;
        field_c = null;
    }

    final QuickChatPhraseDefinition getQuickChatPhrase(int param0, int param1) {
        QuickChatPhraseDefinition var3;
        byte[] var4;
        QuickChatPhraseDefinition var5;
        var3 = (QuickChatPhraseDefinition) (this.field_d.get((long)param1, (byte) 102));
        if (var3 != null) {
          return var3;
        }
        if (param1 < 32768) {
          var4 = this.field_g.getFile(1, param1, (byte) -23);
        } else {
          var4 = this.field_b.getFile(1, param1 & 32767, (byte) -67);
        }
        var5 = new QuickChatPhraseDefinition();
        if (param0 < 91) {
          field_c = (int[]) null;
        }
        if (var4 != null) {
          var5.decode(false, new PacketBuffer(var4));
        }
        if (param1 >= 32768) {
          var5.markLinkedPhrasesAsExtended(32768);
        }
        this.field_d.put(-60, var5, (long)param1);
        return var5;
    }

    private QuickChatPhraseCache() throws Throwable {
        throw new Error();
    }

    static {
        field_c = new int[]{45, 46, 47, 48, 49};
        field_e = Calendar.getInstance(TimeZone.getTimeZone("GMT"));
        field_a = "There's more than one space large enough for this exhibit, but only one place it can go. Think carefully.";
    }
}
