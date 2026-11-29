/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class AccountNameAvailabilityValidator extends TextFieldValidator {
    static volatile boolean field_j;
    static String field_o;
    static int[] field_n;
    static ResourceArchive field_k;
    private String checkedName;
    private boolean nameAvailable;

    public static void clearDeclaredStaticReferences(int param0) {
        if (param0 > 117) {
          field_n = null;
          field_o = null;
          field_k = null;
          return;
        }
        AccountNameAvailabilityValidator.clearDeclaredStaticReferences(106);
        field_n = null;
        field_o = null;
        field_k = null;
    }

    final String getValidationMessage(int param0, String param1) {
        String var3 = null;
        RuntimeException var3_ref = null;
        AccountServiceResult var4 = null;
        CharSequence var5 = null;
        String stackIn_4_0 = null;
        Object stackIn_10_0 = null;
        String stackIn_14_0 = null;
        String stackIn_16_0 = null;
        RuntimeException stackIn_19_0 = null;
        StringBuilder stackIn_19_1 = null;
        String stackIn_20_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != -1) {
            this.invalidateCheckedName(7);
          }
          var5 = (CharSequence) ((Object) param1);
          var3 = ModalDialogHost.getDisplayNameCandidateError(true, var5);
          if (var3 != null) {
            stackIn_4_0 = var3;
            return stackIn_4_0;
          }
          if (!param1.equals(this.checkedName)) {
            var4 = DraggableWidgetContainer.pollAccountNameCheck(42, param1);
            if (var4 == null) {
              return null;
            }
            if (var4.message != null) {
              stackIn_10_0 = null;
              return (String) (stackIn_10_0);
            }
            this.nameAvailable = var4.success;
            this.checkedName = param1;
          }
          if (this.nameAvailable) {
            stackIn_16_0 = WeightedLruCache.field_e;
            return stackIn_16_0;
          }
          stackIn_14_0 = AppletSessionCookieWriter.field_e;
          return stackIn_14_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_19_0 = var3_ref;
          stackIn_19_1 = new StringBuilder().append("li.F(").append(param0).append(',');
          if (param1 == null) {
            stackIn_20_2 = "null";
          } else {
            stackIn_20_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) stackIn_19_0), ((StringBuilder) (Object) stackIn_19_1).append(stackIn_20_2).append(')').toString());
        }
    }

    final static SocketConnector createProxySocketConnector(boolean param0, String param1, int param2) {
        ProxySocketConnector var3 = null;
        RuntimeException var3_ref = null;
        SocketConnector stackIn_2_0 = null;
        ProxySocketConnector stackIn_4_0 = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var3 = new ProxySocketConnector();
          if (param0) {
            stackIn_2_0 = (SocketConnector) null;
            return stackIn_2_0;
          }
          ((SocketConnector) ((Object) var3)).field_a = param1;
          ((SocketConnector) ((Object) var3)).field_e = param2;
          stackIn_4_0 = var3;
          return (SocketConnector) ((Object) stackIn_4_0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_7_0 = var3_ref;
          stackIn_7_1 = new StringBuilder().append("li.D(").append(param0).append(',');
          if (param1 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',').append(param2).append(')').toString());
        }
    }

    AccountNameAvailabilityValidator(EditableTextField param0) {
        super(param0);
        this.nameAvailable = false;
    }

    final InputValidationIssue getValidationStatus(int param0, String param1) {
        AccountServiceResult var3 = null;
        RuntimeException var3_ref = null;
        CharSequence var4 = null;
        InputValidationIssue stackIn_3_0 = null;
        InputValidationIssue stackIn_11_0 = null;
        InputValidationIssue stackIn_16_0 = null;
        RuntimeException stackIn_19_0 = null;
        StringBuilder stackIn_19_1 = null;
        String stackIn_20_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var4 = (CharSequence) ((Object) param1);
          if (!DisplayNameSelectionPanel.isValidDisplayNameCandidate(var4, (byte) -114)) {
            stackIn_3_0 = SocketConnector.field_d;
            return stackIn_3_0;
          }
          if (param0 != 95) {
            field_k = (ResourceArchive) null;
          }
          if (!param1.equals(this.checkedName)) {
            var3 = DraggableWidgetContainer.pollAccountNameCheck(param0 - 53, param1);
            if (var3 != null &&
              var3.message == null) {
              this.nameAvailable = var3.success;
              this.checkedName = param1;
            } else {
              stackIn_11_0 = SingleChildWidgetContainer.field_u;
              return stackIn_11_0;
            }
          }
          if (this.nameAvailable) {
            stackIn_16_0 = ClientConnectionState.field_b;
          } else {
            stackIn_16_0 = SocketConnector.field_d;
          }
          return stackIn_16_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_19_0 = var3_ref;
          stackIn_19_1 = new StringBuilder().append("li.B(").append(param0).append(',');
          if (param1 == null) {
            stackIn_20_2 = "null";
          } else {
            stackIn_20_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) stackIn_19_0), ((StringBuilder) (Object) stackIn_19_1).append(stackIn_20_2).append(')').toString());
        }
    }

    final static int nextIntBelowBound(int param0, Random param1, boolean param2) {
        int var3_int = 0;
        RuntimeException var3 = null;
        int var4 = 0;
        int var5 = 0;
        int stackIn_6_0 = 0;
        int stackIn_11_0 = 0;
        int stackIn_13_0 = 0;
        RuntimeException stackIn_16_0 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        RuntimeException decompiledCaughtException = null;
        var5 = Transmogrify.field_A ? 1 : 0;
        try {
          if (param0 <= 0) {
            throw new IllegalArgumentException();
          }
          if (DelayedPcmStream.hasAtMostOneSetBit((byte) -106, param0)) {
            stackIn_6_0 = (int)((long)param0 * ((long)param1.nextInt() & 4294967295L) >> 32);
            return stackIn_6_0;
          }
          var3_int = -(int)(4294967296L % (long)param0) + -2147483648;
          do {
            var4 = param1.nextInt();
          } while (var3_int <= var4);
          if (!param2) {
            stackIn_13_0 = SoundPlaybackAndDrawingState.positiveRemainder(param0, (byte) -70, var4);
            return stackIn_13_0;
          }
          stackIn_11_0 = -58;
          return stackIn_11_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_16_0 = var3;
          stackIn_16_1 = new StringBuilder().append("li.H(").append(param0).append(',');
          if (param1 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) stackIn_16_0), ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(',').append(param2).append(')').toString());
        }
    }

    final void invalidateCheckedName(int param0) {
        int var2 = 73 / ((param0 - 9) / 61);
        this.checkedName = null;
    }

    static {
        field_n = new int[]{0, 0, 1, 2, 4, 8, 15, 24, 36, 50, 50, 50, 50};
        field_j = false;
        field_o = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
    }
}
