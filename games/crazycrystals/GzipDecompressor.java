/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class GzipDecompressor {
    private java.util.zip.Inflater field_c;
    static FieldValidationState field_b;
    static int field_a;
    static String field_d;

    final void decompress(byte[] param0, PacketBuffer param1, int param2) {
        try {
          if (param1.payload[param1.position] != 31 ||
            -117 != param1.payload[1 + param1.position]) {
            throw new RuntimeException("");
          }
          if (null == this.field_c) {
            this.field_c = new java.util.zip.Inflater(true);
          }
          try {
            this.field_c.setInput(param1.payload, 10 + param1.position, -param1.position - 18 + param1.payload.length);
            this.field_c.inflate(param0);
          } catch (Exception exception) {
            this.field_c.reset();
            throw new RuntimeException("");
          }
          if (param2 != -19515) {
            return;
          }
          try {
            this.field_c.reset();
          } catch (RuntimeException runtimeException) {
            throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "ih.B(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ')');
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

    final static void showAccountRegistrationForm(byte param0) {
        PlayerExplosionAnimation.field_i = new AccountRegistrationPanel();
        MouseWheelInput.field_d.replaceContent((UiWidget) (PlayerExplosionAnimation.field_i), (byte) -50);
        if (param0 != 63) {
          field_d = (String) null;
        }
    }

    private GzipDecompressor(int param0, int param1, int param2) {
    }

    public static void clearStaticReferences(int param0) {
        if (param0 <= 39) {
          GzipDecompressor.showAccountRegistrationForm((byte) -111);
          field_b = null;
          field_d = null;
          return;
        }
        field_b = null;
        field_d = null;
    }

    final static void drawTileHelpHeading(byte param0, int param1, String param2, int param3) {
        RuntimeException var4 = null;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 > 96) {
            KeyTile.field_n.bindAsRenderTarget();
            SoftwareRasterizer.clearRaster();
            FriendlyFirePenalty.field_l.drawString(param2, 0, 20, 16760896, -1);
            MusicPatch.field_o.setAsRasterTarget(param0 ^ -6963);
            KeyTile.field_n.drawDownscaledAreaBlended(538, param3 - 20, 24576 / param1, 25);
          } else {
            FriendlyFirePenalty.field_l.drawString(param2, 538, param3, 16760896, -1);
          }
          if (param0 == -20) {
            return;
          }
          field_b = (FieldValidationState) null;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_8_0 = var4;
          stackIn_8_1 = new StringBuilder().append("ih.D(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param3).append(')').toString());
        }
    }

    static {
        field_b = new FieldValidationState();
        field_d = "Orb points: ";
        field_a = 50;
    }
}
