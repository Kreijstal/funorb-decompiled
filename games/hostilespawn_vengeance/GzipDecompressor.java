/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class GzipDecompressor {
    private java.util.zip.Inflater field_g;
    static String field_i;
    static String field_e;
    static QuickChatParameterType field_a;
    static int field_b;
    static int[] field_f;
    static String field_h;
    static String field_d;
    static boolean[] field_c;

    public static void clearStaticReferences(int param0) {
        field_h = null;
        field_a = null;
        if (param0 == 9992) {
          field_f = null;
          field_e = null;
          field_c = null;
          field_i = null;
          field_d = null;
          return;
        }
        field_b = 71;
        field_f = null;
        field_e = null;
        field_c = null;
        field_i = null;
        field_d = null;
    }

    final void decompress(int param0, byte[] param1, PacketBuffer param2) {
        try {
          try {
            if (param2.field_n[param2.field_i] != 31 ||
              -117 != param2.field_n[param2.field_i + 1]) {
              throw new RuntimeException("");
            }
            if (param0 < 82) {
              GzipDecompressor.releaseStartupProgressGraphics(62);
            }
            if (null == this.field_g) {
              this.field_g = new java.util.zip.Inflater(true);
            }
            try {
              this.field_g.setInput(param2.field_n, 10 + param2.field_i, param2.field_n.length + (-param2.field_i - 10 - 8));
              this.field_g.inflate(param1);
            } catch (Exception exception) {
              this.field_g.reset();
              throw new RuntimeException("");
            }
            this.field_g.reset();
          } catch (RuntimeException runtimeException) {
            throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) runtimeException), "fh.A(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + (param2 != null ? "{...}" : "null") + ')');
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    public GzipDecompressor() {
        this(-1, 1000000, 1000000);
    }

    private GzipDecompressor(int param0, int param1, int param2) {
    }

    final static void releaseStartupProgressGraphics(int param0) {
        MissionMusicFader.field_y = null;
        NineSliceFrame.field_d = null;
        if (param0 != 1) {
          field_c = (boolean[]) null;
        }
    }

    static {
        field_i = "Loading music";
        field_e = "Fullscreen";
        field_a = new QuickChatParameterType(12, 0, 1, 0);
        field_f = new int[]{20, 0, 18, 4, 5, 7, 10, 22};
        field_h = "OK";
        field_c = new boolean[2];
        field_d = "Mission ";
    }
}
