/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

final class ConfirmedEmailAvailabilityValidator extends TextFieldValidator {
    private MatchingFieldValidator field_j;
    static IndexedSprite field_h;
    private String field_g;
    static int field_k;
    private boolean field_i;

    ConfirmedEmailAvailabilityValidator(TextInputWidget param0, TextInputWidget param1) {
        super(param0);
        this.field_g = "";
        this.field_i = false;
        try {
          this.field_j = new MatchingFieldValidator(param0, param1);
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "hna.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    public static void releaseStatics(int param0) {
        if (param0 <= 28) {
          ConfirmedEmailAvailabilityValidator.flushOutgoingAccountPackets(-7, 97);
          field_h = null;
          return;
        }
        field_h = null;
    }

    final InputValidationResult getValidationStatus(String param0, boolean param1) {
        AccountNameValidation var3 = null;
        RuntimeException var3_ref = null;
        String var4 = null;
        InputValidationResult stackIn_3_0 = null;
        InputValidationResult stackIn_10_0 = null;
        InputValidationResult stackIn_15_0 = null;
        RuntimeException stackIn_18_0 = null;
        StringBuilder stackIn_18_1 = null;
        String stackIn_19_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (this.field_j.getValidationStatus(param0, param1) == FoodShopPanel.field_f) {
            stackIn_3_0 = FoodShopPanel.field_f;
            return stackIn_3_0;
          }
          if (param1) {
            var4 = (String) null;
            this.getValidationStatus((String) null, false);
          }
          if (!param0.equals(this.field_g)) {
            var3 = HazmatAnimation.getOrRefreshAccountNameValidation(-26869, param0);
            if (!var3.hasValidationResponse(false)) {
              stackIn_10_0 = IntegerValueNode.field_f;
              return stackIn_10_0;
            }
            this.field_g = param0;
            this.field_i = var3.isAccountNameAvailable(-7750);
          }
          if (!this.field_i) {
            stackIn_15_0 = FoodShopPanel.field_f;
          } else {
            stackIn_15_0 = PasswordMaskedTextRenderer.field_u;
          }
          return stackIn_15_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_18_0 = var3_ref;
          stackIn_18_1 = new StringBuilder().append("hna.C(");
          if (param0 == null) {
            stackIn_19_2 = "null";
          } else {
            stackIn_19_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_18_0), ((StringBuilder) (Object) stackIn_18_1).append(stackIn_19_2).append(',').append(param1).append(')').toString());
        }
    }

    final String getValidationMessage(byte param0, String param1) {
        int var3_int = 0;
        RuntimeException var3 = null;
        String stackIn_3_0 = null;
        String stackIn_6_0 = null;
        String stackIn_8_0 = null;
        RuntimeException stackIn_11_0 = null;
        StringBuilder stackIn_11_1 = null;
        String stackIn_12_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var3_int = -92 / ((param0 + 8) / 45);
          if (this.field_j.getValidationStatus(param1, false) == FoodShopPanel.field_f) {
            stackIn_3_0 = this.field_j.getValidationMessage((byte) 66, param1);
            return stackIn_3_0;
          }
          if (this.getValidationStatus(param1, false) != FoodShopPanel.field_f) {
            stackIn_8_0 = Bzip2State.field_j;
            return stackIn_8_0;
          }
          stackIn_6_0 = CranberrySpecial.field_p;
          return stackIn_6_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_11_0 = var3;
          stackIn_11_1 = new StringBuilder().append("hna.D(").append(param0).append(',');
          if (param1 == null) {
            stackIn_12_2 = "null";
          } else {
            stackIn_12_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_11_0), ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(')').toString());
        }
    }

    final static void flushOutgoingAccountPackets(int param0, int param1) {
        try {
          IOException iOException = null;
          Throwable decompiledCaughtException = null;
          if (param1 < 61) {
            field_h = (IndexedSprite) null;
          }
          if (GameSocketState.field_b != null && (param0 < 0 ||
            ColorRowCache.field_a == Crc32Table.field_a)) {
            if (0 == StandardContentDialog.field_fb.position &&
              MonotonicClientClock.correctedCurrentTimeMillis((byte) 73) > (TimedAreaAttackAnimation.field_v + 10000L)) {
              StandardContentDialog.field_fb.writeCipheredByte(param0, (byte) 99);
            }
            if (StandardContentDialog.field_fb.position > 0) {
              try {
                GameSocketState.field_b.enqueueWrite(0, StandardContentDialog.field_fb.payload, false, StandardContentDialog.field_fb.position);
                TimedAreaAttackAnimation.field_v = MonotonicClientClock.correctedCurrentTimeMillis((byte) 73);
              } catch (java.io.IOException decompiledCaughtParameter0) {
                decompiledCaughtException = decompiledCaughtParameter0;
                iOException = (IOException) (Object) decompiledCaughtException;
                GameStartedAndIgnoreListState.closeAccountTransport((byte) -118);
              }
              StandardContentDialog.field_fb.position = 0;
            }
            return;
          }
          StandardContentDialog.field_fb.position = 0;
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    static {
    }
}
