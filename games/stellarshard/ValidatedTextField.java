/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class ValidatedTextField extends EditableTextField implements FieldValidatorProvider {
    static Random field_P;
    static Sprite field_T;
    static String field_V;
    private FieldValidator field_X;
    static int[] field_S;
    static int field_U;
    private int field_O;
    static IntrusiveDeque field_W;
    static long[] field_Q;
    static Sprite field_R;

    final void notifyTextChanged(int param0) {
        super.notifyTextChanged(param0);
        if (null != this.field_X) {
          this.field_X.recordInputChange(-95);
        }
    }

    public final FieldValidator getFieldValidator(byte param0) {
        if (param0 < 19) {
          field_W = (IntrusiveDeque) null;
        }
        return this.field_X;
    }

    final String getTooltipText(int param0) {
        if (!this.field_q) {
          return null;
        }
        if (null == this.field_x) {
          return null;
        }
        if (param0 != 3690) {
          return (String) null;
        }
        StripedProgressWidget.setTooltipAnchor((byte) 98, StartupUiState.field_e - this.field_O + this.field_p, KeyHandler.field_a);
        return this.field_x;
    }

    final void setFieldValidator(byte param0, FieldValidator param1) {
        try {
          if (param0 != -2) {
            this.field_O = 50;
          }
          this.field_X = param1;
        } catch (RuntimeException runtimeException) {
          throw SavedRasterState.wrapClientException((Throwable) ((Object) runtimeException), "pl.C(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    ValidatedTextField(String param0, WidgetEventListener param1, int param2) {
        super(param0, param1, param2);
    }

    final static void applyPackedSocialSettings(byte param0, int param1) {
        if (param0 != 105) {
          ValidatedTextField.findFreeGameEntitySlot((byte) -67);
        }
        TextFieldValidator.field_h = (param1 & 54) >> 4;
        if (!(TextFieldValidator.field_h <= 2)) {
          TextFieldValidator.field_h = 2;
        }
        PacketBuffer.field_p = (12 & param1) >> 2;
        ClientProtocolSupport.field_a = 3 & param1;
        if (2 < PacketBuffer.field_p) {
          PacketBuffer.field_p = 2;
        }
        if (2 < ClientProtocolSupport.field_a) {
          ClientProtocolSupport.field_a = 2;
        }
    }

    public static void clearStaticReferences(int param0) {
        field_S = null;
        field_V = null;
        if (param0 != 0) {
          field_S = (int[]) null;
        }
        field_Q = null;
        field_T = null;
        field_R = null;
        field_W = null;
        field_P = null;
    }

    final void updatePointer(int param0, boolean param1, int param2, UiWidget param3) {
        try {
          super.updatePointer(param0, param1, param2, param3);
          this.field_O = -this.field_w + StartupUiState.field_e - param2;
        } catch (RuntimeException runtimeException) {
          throw SavedRasterState.wrapClientException((Throwable) ((Object) runtimeException), "pl.N(" + param0 + ',' + param1 + ',' + param2 + ',' + (param3 != null ? "{...}" : "null") + ')');
        }
    }

    final static int findFreeGameEntitySlot(byte param0) {
        int var1_int = 0;
        RuntimeException var1 = null;
        int var2 = 0;
        int stackIn_6_0 = 0;
        int stackIn_9_0 = 0;
        RuntimeException decompiledCaughtException = null;
        var2 = stellarshard.field_B;
        try {
          var1_int = 0;
          if (param0 != 63) {
            field_T = (Sprite) null;
          }
          while (true) {
            if (var1_int >= 1000) {
              stackIn_9_0 = -1;
              return stackIn_9_0;
            }
            if (null != DisplayMode.entities[var1_int]) {
              var1_int++;
              continue;
            }
            break;
          }
          stackIn_6_0 = var1_int;
          return stackIn_6_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw SavedRasterState.wrapClientException((Throwable) ((Object) var1), "pl.A(" + param0 + ')');
        }
    }

    static {
        field_V = "Your ships shields lose 20% of their charge each hit.<br>Their current strength is shown at the base of the screen.<br>Collect shield powerups to recharge your defences.";
        field_P = new Random();
        field_S = new int[8192];
        field_U = 0;
        field_W = new IntrusiveDeque();
        field_Q = new long[1000];
    }
}
