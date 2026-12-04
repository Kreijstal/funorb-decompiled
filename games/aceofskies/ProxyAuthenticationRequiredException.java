/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

final class ProxyAuthenticationRequiredException extends IOException {
    ProxyAuthenticationRequiredException(String param0) {
        super(param0);
    }

    final static void drawLoginOverlayBackdrop(boolean param0, byte param1) {
        MaskedPasswordFieldPainter.drawAccountOverlayBackdrop(param0, true, param1 - 7358);
        if (param1 != -37) {
          ProxyAuthenticationRequiredException.drawLoginOverlayBackdrop(false, (byte) -113);
        }
    }

    final static String validateNameLengthAndSeparators(CharSequence param0, boolean param1, byte param2) {
        String stackIn_39_2 = null;
        int var8 = AceOfSkies.obfuscationControl ? 1 : 0;
        try {
          if (param0 == null) {
            String stackIn_4_0 = PlayerNameLengthWarningState.field_c;
            return stackIn_4_0;
          }
          int var3_int = param0.length();
          if (var3_int >= 1 &&
            var3_int <= 12) {
            String var4 = RendererContextState.normalizePlayerName(param2 + 104, param0);
            if (var4 != null &&
              var4.length() >= 1) {
              if (!GraphicsMemoryHeap.isAccountNameSeparator((byte) 117, var4.charAt(0)) &&
                !GraphicsMemoryHeap.isAccountNameSeparator((byte) 117, var4.charAt(-1 + var4.length()))) {
                int var5 = 0;
                for (int var6 = 0; param0.length() > var6; var6++) {
                  int var7 = param0.charAt(var6);
                  if (!GraphicsMemoryHeap.isAccountNameSeparator((byte) 117, (char) var7)) {
                    var5 = 0;
                  } else {
                    var5++;
                  }
                  if (var5 >= 2 &&
                    !param1) {
                    String stackIn_28_0 = DialogMessagePane.field_u;
                    return stackIn_28_0;
                  }
                }
                if (param2 != 21) {
                  CharSequence var9 = (CharSequence) null;
                  ProxyAuthenticationRequiredException.validateNameLengthAndSeparators((CharSequence) null, true, (byte) -120);
                }
                if (var5 <= 0) {
                  return null;
                }
                String stackIn_35_0 = TextureComponentLayout.field_a;
                return stackIn_35_0;
              }
              String stackIn_19_0 = TextureComponentLayout.field_a;
              return stackIn_19_0;
            }
            String stackIn_14_0 = PlayerNameLengthWarningState.field_c;
            return stackIn_14_0;
          }
          String stackIn_9_0 = PlayerNameLengthWarningState.field_c;
          return stackIn_9_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var3 = decompiledCaughtException;
          RuntimeException stackIn_38_0 = var3;
          StringBuilder stackIn_38_1 = new StringBuilder().append("ls.A(");
          if (param0 == null) {
            stackIn_39_2 = "null";
          } else {
            stackIn_39_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_38_0), ((StringBuilder) (Object) stackIn_38_1).append(stackIn_39_2).append(',').append(param1).append(',').append(param2).append(')').toString());
        }
    }

    static {
    }
}
