/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

abstract class ModalDialog extends DequeWidgetContainer {
    boolean field_G;
    static int field_H;
    static RgbSprite field_I;
    static String field_F;
    static AudioOutput field_J;
    private ModalDialogHost field_L;
    private int field_K;

    final void setCenteredSize(int param0, byte param1, int param2) {
        this.setBounds(-param2 + HighscoreTableRequest.field_m >> 1, param2, -param0 + AccountRegistrationPanel.field_Q >> 1, param0, 80);
        if (param1 > -126) {
          field_J = (AudioOutput) null;
        }
    }

    boolean advanceDialogAnimation(int param0) {
        int var2;
        int var3;
        int var4;
        boolean stackIn_9_0 = false;
        var2 = -3 / ((param0 - 38) / 49);
        var3 = this.getTargetAlpha((byte) -48);
        var4 = -this.field_K + var3;
        if (var4 > 0) {
          this.field_K = this.field_K + (var4 + 8 - 1) / 8;
        }
        if (var4 < 0) {
          this.field_K = this.field_K + (-15 + var4) / 16;
        }
        stackIn_9_0 = (this.field_K == 0) && (var3 == 0) && (!this.field_G);
        return stackIn_9_0;
    }

    ModalDialog(ModalDialogHost param0, int param1, int param2) {
        super(-param1 + HighscoreTableRequest.field_m >> 1, -param2 + AccountRegistrationPanel.field_Q >> 1, param1, param2, (ComponentLayout) null);
        try {
          this.field_L = param0;
          this.field_G = false;
          this.field_K = 0;
        } catch (RuntimeException runtimeException) {
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) runtimeException), "db.<init>(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ')');
        }
    }

    final void drawWidget(int param0, int param1, boolean param2, int param3) {
        if (this.field_K == 0) {
          return;
        }
        if (this.field_K >= 256) {
          if (param3 != 0) {
            return;
          }
          this.drawDialogBackground(param0 + this.field_z, param1 + this.field_y, 17344);
          super.drawWidget(param0, param1, true, param3);
          return;
        }
        if (null == FadingTooltip.field_y ||
          !(this.field_u <= FadingTooltip.field_y.field_w) ||
          !(FadingTooltip.field_y.field_t >= this.field_j)) {
          FadingTooltip.field_y = new RgbSprite(this.field_u, this.field_j);
        }
        TextFieldValidator.pushSpriteRasterTarget(FadingTooltip.field_y, 45);
        SoftwareRasterizer.clearRaster();
        this.drawDialogBackground(0, 0, 17344);
        super.drawWidget(-param0 - this.field_z, -param1 - this.field_y, param2, param3);
        AwardListRequest.restoreSavedRasterState(-62);
        FadingTooltip.field_y.drawWithOpacity(this.field_y + param1, this.field_z + param0, this.field_K);
    }

    boolean snapDialogAnimation(int param0) {
        boolean stackIn_6_0 = false;
        this.field_K = this.getTargetAlpha((byte) -122);
        if (param0 <= 70) {
          this.field_L = (ModalDialogHost) null;
        }
        stackIn_6_0 = (this.field_K == 0) && (!this.field_G);
        return stackIn_6_0;
    }

    abstract void drawDialogBackground(int param0, int param1, int param2);

    private final int getTargetAlpha(byte param0) {
        if (param0 >= -41) {
          return -17;
        }
        return !this.field_G ? 0 : this.field_L.getTopOpenDialog(-87) == this ? 256 : 0;
    }

    final static String substituteIndexedPlaceholders(String param0, String[] param1, boolean param2) {
        StringBuilder discarded$0 = null;
        StringBuilder discarded$1 = null;
        StringBuilder discarded$2 = null;
        int stackIn_6_0 = 0;
        String stackIn_29_0 = null;
        RuntimeException stackIn_32_0 = null;
        StringBuilder stackIn_32_1 = null;
        String stackIn_33_2 = null;
        StringBuilder stackIn_35_1 = null;
        String stackIn_36_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var3_int = 0;
        RuntimeException var3 = null;
        int var4 = 0;
        int var5 = 0;
        int var6_int = 0;
        StringBuilder var6 = null;
        String var7_ref_String = null;
        int var7 = 0;
        int var8 = 0;
        String var9 = null;
        int var10 = 0;
        int var11 = 0;
        int var5Lifetime1;
        int var8Lifetime1;
        var11 = fleas.field_A ? 1 : 0;
        try {
          var3_int = param0.length();
          var4 = var3_int;
          var5 = 0;
          while (true) {
            var6_int = param0.indexOf("<%", var5);
            if (var6_int >= 0) {
              stackIn_6_0 = 2 + var6_int;
              for (var5 = stackIn_6_0; var3_int > var5; var5++) {
                if (ProxyAuthenticationRequiredException.isAsciiDigit((byte) -108, param0.charAt(var5))) {
                  continue;
                }
                break;
              }
              var7_ref_String = param0.substring(var6_int + 2, var5);
              if (!ClientErrorFormatting.isDecimalInteger(12969, (CharSequence) ((Object) var7_ref_String))) {
                continue;
              }
              if (var5 >= var3_int) {
                continue;
              }
              if (62 != param0.charAt(var5)) {
                continue;
              }
              var5++;
              var8 = MenuSelectionInput.parseDecimalInt((CharSequence) ((Object) var7_ref_String), -9816);
              var4 = var4 + (param1[var8].length() + (var6_int - var5));
              continue;
            }
            break;
          }
          var6 = new StringBuilder(var4);
          var7 = 0;
          var5Lifetime1 = 0;
          while (true) {
            var8Lifetime1 = param0.indexOf("<%", var5Lifetime1);
            if (var8Lifetime1 < 0) {
              if (!param2) {
                field_J = (AudioOutput) null;
              }
              discarded$0 = var6.append(param0.substring(var7));
              stackIn_29_0 = var6.toString();
              return stackIn_29_0;
            }
            for (var5Lifetime1 = var8Lifetime1 + 2; var5Lifetime1 < var3_int; var5Lifetime1++) {
              if (ProxyAuthenticationRequiredException.isAsciiDigit((byte) -71, param0.charAt(var5Lifetime1))) {
                continue;
              }
              break;
            }
            var9 = param0.substring(var8Lifetime1 + 2, var5Lifetime1);
            if (!ClientErrorFormatting.isDecimalInteger(12969, (CharSequence) ((Object) var9))) {
              continue;
            }
            if (var5Lifetime1 >= var3_int) {
              continue;
            }
            if (62 != param0.charAt(var5Lifetime1)) {
              continue;
            }
            var5Lifetime1++;
            var10 = MenuSelectionInput.parseDecimalInt((CharSequence) ((Object) var9), -9816);
            discarded$1 = var6.append(param0.substring(var7, var8Lifetime1));
            var7 = var5Lifetime1;
            discarded$2 = var6.append(param1[var10]);
          }
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_32_0 = var3;
          stackIn_32_1 = new StringBuilder().append("db.QA(");
          if (param0 == null) {
            stackIn_33_2 = "null";
          } else {
            stackIn_33_2 = "{...}";
          }
          stackIn_35_1 = ((StringBuilder) (Object) stackIn_32_1).append(stackIn_33_2).append(',');
          if (param1 == null) {
            stackIn_36_2 = "null";
          } else {
            stackIn_36_2 = "{...}";
          }
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) stackIn_32_0), ((StringBuilder) (Object) stackIn_35_1).append(stackIn_36_2).append(',').append(param2).append(')').toString());
        }
    }

    final UiComponent getFocusedChild(int param0) {
        if (param0 != -257) {
          String[] var3 = (String[]) null;
          ModalDialog.substituteIndexedPlaceholders((String) null, (String[]) null, false);
        }
        UiComponent var2 = super.getFocusedChild(param0 + 0);
        if (var2 != null) {
          return var2;
        }
        return (UiComponent) (this);
    }

    final static int nextBoundedRandomInt(byte param0, Random param1, int param2) {
        int var3_int = 0;
        RuntimeException var3 = null;
        int var4 = 0;
        int var5 = 0;
        int stackIn_6_0 = 0;
        int stackIn_11_0 = 0;
        RuntimeException stackIn_14_0 = null;
        StringBuilder stackIn_14_1 = null;
        String stackIn_15_2 = null;
        RuntimeException decompiledCaughtException = null;
        var5 = fleas.field_A ? 1 : 0;
        try {
          if (param2 <= 0) {
            throw new IllegalArgumentException();
          }
          if (StartupScreenState.hasAtMostOneSetBit(param2, (byte) -124)) {
            stackIn_6_0 = (int)(((long)param1.nextInt() & 4294967295L) * (long)param2 >> 32);
            return stackIn_6_0;
          }
          var3_int = -2147483648 - (int)(4294967296L % (long)param2);
          if (param0 != -115) {
            field_F = (String) null;
          }
          do {
            var4 = param1.nextInt();
          } while (var4 >= var3_int);
          stackIn_11_0 = Bzip2State.floorModPositiveDivisor(param2, true, var4);
          return stackIn_11_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_14_0 = var3;
          stackIn_14_1 = new StringBuilder().append("db.RA(").append(param0).append(',');
          if (param1 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) stackIn_14_0), ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(',').append(param2).append(')').toString());
        }
    }

    public static void releaseDeclaredStaticReferences(int param0) {
        field_F = null;
        field_J = null;
        if (param0 != 0) {
          field_I = (RgbSprite) null;
        }
        field_I = null;
    }

    static {
        field_H = 0;
        field_F = "Warning: if you quit, you will lose any game you are in the middle of!";
    }
}
