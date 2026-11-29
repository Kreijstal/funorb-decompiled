/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class GzipDecompressor {
    private java.util.zip.Inflater field_b;
    static MenuSelectionState field_f;
    static int field_c;
    static String field_a;
    static String field_e;
    static int field_d;

    private GzipDecompressor(int param0, int param1, int param2) {
    }

    public static void clearStaticReferences(int param0) {
        if (param0 == -25590) {
          field_e = null;
          field_f = null;
          field_a = null;
          return;
        }
        field_f = (MenuSelectionState) null;
        field_e = null;
        field_f = null;
        field_a = null;
    }

    final void decompress(byte param0, byte[] param1, PacketBuffer param2) {
        try {
          if (param2.payload[param2.position] != 31 ||
            param2.payload[param2.position + 1] != -117) {
            throw new RuntimeException("");
          }
          if (this.field_b == null) {
            this.field_b = new java.util.zip.Inflater(true);
          }
          try {
            this.field_b.setInput(param2.payload, 10 + param2.position, -10 - (param2.position + (8 - param2.payload.length)));
            this.field_b.inflate(param1);
          } catch (Exception exception) {
            this.field_b.reset();
            throw new RuntimeException("");
          }
          if (param0 < 4) {
            return;
          }
          try {
            this.field_b.reset();
          } catch (RuntimeException runtimeException) {
            throw LevelGrid.toClientException((Throwable) ((Object) runtimeException), "vi.B(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + (param2 != null ? "{...}" : "null") + ')');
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

    static {
        field_f = new MenuSelectionState(1);
        field_e = "Invalid password.";
    }
}
