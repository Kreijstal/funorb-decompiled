/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

abstract class DebouncedFieldValidator implements FieldValidator {
    static double field_a;
    static int field_c;
    static boolean field_b;
    private long field_d;

    abstract String evaluateValidationMessage(int param0);

    final static void c(int param0) {
        ModalDialogHost.j(-23687);
        if (param0 >= -107) {
          return;
        }
        TextFieldValidator.field_f = true;
        DirectByteArrayStore.field_e = true;
        DialogAndTextResources.field_c.closeAllDialogs(117);
        CommonUiResources.showAccountProgressDialog(ni.field_e, false, 16777215);
    }

    public final sg getValidationStatus(boolean param0) {
        if (this.hasMissingInput((byte) -31)) {
          return NodeHashTableIterator.field_e;
        }
        if (!param0) {
          this.field_d = 73L;
          if (!(id.correctedCurrentTimeMillis(43) >= this.field_d + 350L)) {
            return MarkerSliderRenderer.field_b;
          }
          return this.evaluateValidationStatus(14);
        }
        if (!(id.correctedCurrentTimeMillis(43) >= this.field_d + 350L)) {
          return MarkerSliderRenderer.field_b;
        }
        return this.evaluateValidationStatus(14);
    }

    final static void a(Throwable param0, byte param1, String param2) {
        try {
          PlatformTaskDispatcher stackIn_11_0;
          java.net.URL stackIn_11_1;
          java.net.URL stackIn_11_2;
          java.net.URL stackIn_11_3;
          StringBuilder stackIn_11_4;
          java.net.URL stackIn_12_1;
          java.net.URL stackIn_12_2;
          String stackIn_12_5;
          Throwable decompiledCaughtException = null;
          String var3 = null;
          Exception var3_ref = null;
          int var4 = 0;
          PlatformTask var5 = null;
          DataInputStream var6 = null;
          int var7 = 0;
          String var8 = null;
          String var9 = null;
          String var10 = null;
          String var11 = null;
          var7 = Main.field_T;
          try {
            var3 = "";
            if (param0 != null) {
              var3 = PlayerStatsRequest.formatCompactExceptionTrace(param0, (byte) -3);
            }
            if (param2 != null) {
              if (param0 != null) {
                var3 = var3 + " | ";
              }
              var3 = var3 + param2;
            }
            AlphaWidgetContainer.a(var3, (byte) 120);
            var4 = 71 % ((param1 + 20) / 48);
            var8 = sb.replaceAllOccurrences(var3, ":", "%3a", 96);
            var9 = sb.replaceAllOccurrences(var8, "@", "%40", 118);
            var10 = sb.replaceAllOccurrences(var9, "&", "%26", 109);
            var11 = sb.replaceAllOccurrences(var10, "#", "%23", 90);
            if (BufferedRandomAccessFile.field_o == null) {
              return;
            }
            stackIn_11_0 = Main.field_W;
            stackIn_11_1 = null;
            stackIn_11_2 = null;
            stackIn_11_3 = BufferedRandomAccessFile.field_o.getCodeBase();
            stackIn_11_4 = new StringBuilder().append("clienterror.ws?c=").append(CommonUiResources.field_d).append("&u=");
            if (TextHotspotBounds.field_o == null) {
              stackIn_12_1 = null;
              stackIn_12_2 = null;
              stackIn_12_5 = "" + kb.field_f;
            } else {
              stackIn_12_1 = null;
              stackIn_12_2 = null;
              stackIn_12_5 = TextHotspotBounds.field_o;
            }
            var5 = ((PlatformTaskDispatcher) (Object) stackIn_11_0).requestUrlStream(new java.net.URL(stackIn_11_3, ((StringBuilder) (Object) stackIn_11_4).append(stackIn_12_5).append("&v1=").append(PlatformTaskDispatcher.field_v).append("&v2=").append(PlatformTaskDispatcher.field_w).append("&e=").append(var11).toString()), true);
            while (var5.status == 0) {
              BoundedRandomAccessFile.sleepMillis((byte) -97, 1L);
            }
            if (1 == var5.status) {
              var6 = (DataInputStream) (var5.result);
              var6.read();
              var6.close();
            }
          } catch (java.lang.Exception decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var3_ref = (Exception) (Object) decompiledCaughtException;
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    public final void recordInputChange(int param0) {
        if (param0 >= -96) {
          DebouncedFieldValidator.c(58);
          this.field_d = id.correctedCurrentTimeMillis(111);
          return;
        }
        this.field_d = id.correctedCurrentTimeMillis(111);
    }

    abstract sg evaluateValidationStatus(int param0);

    public final String getValidationMessage(int param0) {
        if (this.hasMissingInput((byte) -60)) {
          return null;
        }
        if (param0 != 26766) {
          this.field_d = 5L;
          if (id.correctedCurrentTimeMillis(46) >= (350L + this.field_d)) {
            return this.evaluateValidationMessage(-5777);
          }
          return null;
        }
        if (id.correctedCurrentTimeMillis(46) >= (350L + this.field_d)) {
          return this.evaluateValidationMessage(-5777);
        }
        return null;
    }

    static {
        field_a = 0.0;
        field_b = false;
        field_c = 0;
    }
}
