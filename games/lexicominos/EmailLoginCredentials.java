/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

final class EmailLoginCredentials extends LoginCredentials {
    private String field_g;
    static String field_e;
    static String field_f;
    private String field_d;
    static int field_c;

    public static void clearEmailLoginSupportStrings(boolean param0) {
        field_e = null;
        field_f = null;
        if (!param0) {
          IntrusiveDeque var2 = (IntrusiveDeque) null;
          EmailLoginCredentials.sortIntegerNodeValues((byte) 42, (IntrusiveDeque) null);
        }
    }

    final static boolean pollIncomingBytes(int param0, int param1) {
        try {
          if (!(param0 > IntroAnimationDecoder.field_a.position)) {
            return true;
          }
          if (null == DelegatingCanvas.field_b) {
            return false;
          }
          int var2_int = DelegatingCanvas.field_b.availableBytes(param1 - 16791);
          if (param1 != 10343) {
            return false;
          }
          if (var2_int > 0) {
            if (param0 - IntroAnimationDecoder.field_a.position < var2_int) {
              var2_int = param0 - IntroAnimationDecoder.field_a.position;
            }
            DelegatingCanvas.field_b.readFully(IntroAnimationDecoder.field_a.payload, (byte) -109, var2_int, IntroAnimationDecoder.field_a.position);
            IntrusiveDequeCursor.field_e = ClientTimingSupport.correctedCurrentTimeMillis(0);
            IntroAnimationDecoder.field_a.position = IntroAnimationDecoder.field_a.position + var2_int;
            if (param0 > IntroAnimationDecoder.field_a.position) {
              return false;
            }
            IntroAnimationDecoder.field_a.position = 0;
            return true;
          }
          try {
            if (false) throw (IOException) null;
            if (var2_int >= 0 &&
              ClientSocketTiming.getMillisSinceInboundActivity(-91) <= 30000L) {
              return false;
            }
            ProxyAuthenticationRequiredException.closeBufferedSocketWithIntGuard(-120);
          } catch (IOException iOException) {
            ProxyAuthenticationRequiredException.closeBufferedSocketWithIntGuard(-86);
          }
          return false;
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final static String getLoggedInDisplayName(int param0) {
        if (param0 != -1) {
          return (String) null;
        }
        if (null == SliderWidgetPainter.field_c) {
          return "";
        }
        return SliderWidgetPainter.field_c;
    }

    final LoginCredentialKind getCredentialKind(byte param0) {
        if (param0 != 45) {
          return (LoginCredentialKind) null;
        }
        return LabeledWidgetContainer.field_M;
    }

    final static int getAccountAgeYears(boolean param0) {
        if (!param0) {
          field_c = -69;
          return PendingControlRequest.field_l;
        }
        return PendingControlRequest.field_l;
    }

    final static void sortIntegerNodeValues(byte param0, IntrusiveDeque param1) {
        int incrementValue$4 = 0;
        int incrementValue$3 = 0;
        int[] var2 = null;
        int var3 = 0;
        IntegerDequeNode var4 = null;
        int var5 = 0;
        int[] var6 = null;
        RuntimeException stackIn_12_0 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2_ref = null;
        IntegerDequeNode var4Lifetime1;
        int var3Lifetime1;
        var5 = Lexicominos.field_L ? 1 : 0;
        try {
          var6 = new int[param1.size(2)];
          var2 = var6;
          var3 = 0;
          if (param0 > -88) {
            EmailLoginCredentials.clearEmailLoginSupportStrings(false);
          }
          var4 = (IntegerDequeNode) (param1.beginForward(true));
          while (var4 != null) {
            incrementValue$4 = var3;
            var3++;
            var6[incrementValue$4] = var4.field_h;
            var4 = (IntegerDequeNode) (param1.nextForward(2));
          }
          var3Lifetime1 = 0;
          AwtRasterBuffer.shellSortIntegers(var2, -23588);
          var4Lifetime1 = (IntegerDequeNode) (param1.beginForward(true));
          while (var4Lifetime1 != null) {
            incrementValue$3 = var3Lifetime1;
            var3Lifetime1++;
            var4Lifetime1.field_h = var2[incrementValue$3];
            var4Lifetime1 = (IntegerDequeNode) (param1.nextForward(2));
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          stackIn_12_0 = var2_ref;
          stackIn_12_1 = new StringBuilder().append("a.A(").append(param0).append(',');
          if (param1 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) stackIn_12_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(')').toString());
        }
    }

    EmailLoginCredentials(String param0, String param1) {
        try {
          this.field_d = param0;
          this.field_g = param1;
        } catch (RuntimeException runtimeException) {
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) runtimeException), "a.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final void writeCredentials(PacketBuffer param0, int param1) {
        try {
          param0.writePrefixedString((byte) -38, this.field_d);
          param0.writeBase38String(0, this.field_g);
          if (param1 != 7895) {
            field_f = (String) null;
          }
        } catch (RuntimeException runtimeException) {
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) runtimeException), "a.G(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    static {
        field_e = "Back";
        field_f = "Just play";
    }
}
