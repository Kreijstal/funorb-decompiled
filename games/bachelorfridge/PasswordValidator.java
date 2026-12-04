/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class PasswordValidator extends TextFieldValidator {
    static boolean field_g;
    private TextInputWidget field_j;
    static String field_h;
    private TextInputWidget field_k;
    static UiComponent[] field_i;

    final InputValidationResult getValidationStatus(String param0, boolean param1) {
        String var3 = null;
        RuntimeException var3_ref = null;
        String var4 = null;
        InputValidationResult stackIn_3_0 = null;
        InputValidationResult stackIn_6_0 = null;
        InputValidationResult stackIn_10_0 = null;
        InputValidationResult stackIn_13_0 = null;
        InputValidationResult stackIn_15_0 = null;
        RuntimeException stackIn_18_0 = null;
        StringBuilder stackIn_18_1 = null;
        String stackIn_19_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var3 = this.field_j.text.toLowerCase();
          var4 = param0.toLowerCase();
          if (0 == var4.length()) {
            stackIn_3_0 = FoodShopPanel.field_f;
            return stackIn_3_0;
          }
          if (!BoardEdgeTile.isAllowedPasswordText(var4, 20133, var3)) {
            stackIn_6_0 = FoodShopPanel.field_f;
            return stackIn_6_0;
          }
          if (this.containsEmailComponent(true, param0)) {
            stackIn_10_0 = FoodShopPanel.field_f;
            return stackIn_10_0;
          }
          if (!param1) {
            stackIn_15_0 = PasswordMaskedTextRenderer.field_u;
            return stackIn_15_0;
          }
          stackIn_13_0 = (InputValidationResult) null;
          return stackIn_13_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_18_0 = var3_ref;
          stackIn_18_1 = new StringBuilder().append("wg.C(");
          if (param0 == null) {
            stackIn_19_2 = "null";
          } else {
            stackIn_19_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_18_0), ((StringBuilder) (Object) stackIn_18_1).append(stackIn_19_2).append(',').append(param1).append(')').toString());
        }
    }

    final static void requestLobbyLoginScreen(boolean param0) {
        if (!ChatPasswordWarningState.field_c) {
          throw new IllegalStateException();
        }
        if (param0) {
          return;
        }
        ChangeHealthAndStatusEffect.field_i = true;
        OneAnimation.showLoginDialog(true, 19626);
        DirectionalCreatureParticleBurst.field_j = 0;
    }

    public static void releaseStatics(int param0) {
        field_h = null;
        if (param0 != 22753) {
          field_i = (UiComponent[]) null;
          field_i = null;
          return;
        }
        field_i = null;
    }

    final String getValidationMessage(byte param0, String param1) {
        RuntimeException var3 = null;
        String var4 = null;
        String var5 = null;
        int var6 = 0;
        String var7 = null;
        String stackIn_6_0 = null;
        String stackIn_10_0 = null;
        String stackIn_13_0 = null;
        String stackIn_16_0 = null;
        String stackIn_21_0 = null;
        String stackIn_25_0 = null;
        String stackIn_29_0 = null;
        String stackIn_31_0 = null;
        RuntimeException stackIn_34_0 = null;
        StringBuilder stackIn_34_1 = null;
        String stackIn_35_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var7 = this.field_j.text.toLowerCase();
          var4 = param1.toLowerCase();
          if (var4.length() == 0) {
            return null;
          }
          var5 = var4;
          if (InsanoSauceSpecial.hasInvalidPasswordLength(15, var5)) {
            stackIn_6_0 = AirstrikeAnimation.field_E;
            return stackIn_6_0;
          }
          if (ClientModeAndKeyboardState.containsNonAlphanumericCharacters(var5, (byte) 63)) {
            stackIn_10_0 = DateInputWidget.field_D;
            return stackIn_10_0;
          }
          var6 = 24 / ((param0 + 8) / 45);
          if (StartFloodEffect.hasUniformCharacters(-124, var5)) {
            stackIn_13_0 = HorizontalGradientOperator.field_k;
            return stackIn_13_0;
          }
          if (this.containsEmailComponent(true, param1)) {
            stackIn_16_0 = PasswordEmailWarningState.field_b;
            return stackIn_16_0;
          }
          if (0 >= var7.length()) {
            stackIn_31_0 = FlySpecial.field_q;
            return stackIn_31_0;
          }
          if (PasswordSubstringAndLoginState.containsTextOrReverse(-62, var7, var5)) {
            stackIn_21_0 = BuffVendorEvent.field_s;
            return stackIn_21_0;
          }
          if (VerticalScrollbar.containsNameVariant(var5, var7, true)) {
            stackIn_25_0 = LinkWidgetRenderer.field_a;
            return stackIn_25_0;
          }
          if (!StartupArchiveState.containsTextOrItsReverseIgnoringUnderscores(var7, var5, false)) {
            return AirstrikeAnimation.field_E;
          }
          stackIn_29_0 = BuffVendorEvent.field_s;
          return stackIn_29_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_34_0 = var3;
          stackIn_34_1 = new StringBuilder().append("wg.D(").append(param0).append(',');
          if (param1 == null) {
            stackIn_35_2 = "null";
          } else {
            stackIn_35_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_34_0), ((StringBuilder) (Object) stackIn_34_1).append(stackIn_35_2).append(')').toString());
        }
    }

    private final boolean containsEmailComponent(boolean param0, String param1) {
        String var3 = null;
        RuntimeException var3_ref = null;
        String var4 = null;
        int var5 = 0;
        String var6 = null;
        String var7 = null;
        RuntimeException stackIn_17_0 = null;
        StringBuilder stackIn_17_1 = null;
        String stackIn_18_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (!param0) {
            PasswordValidator.requestLobbyLoginScreen(true);
          }
          var3 = this.field_k.text.toLowerCase();
          var4 = param1.toLowerCase();
          if (var3.length() > 0) {
            if (var4.length() <= 0) {
              return false;
            }
            var5 = var3.lastIndexOf("@");
            if (var5 >= 0 &&
              -1 + var3.length() > var5) {
              var6 = var3.substring(0, var5);
              var7 = var3.substring(var5 + 1);
              if (0 <= var4.indexOf(var6)) {
                return true;
              }
              if (0 <= var4.indexOf(var7)) {
                return true;
              }
            }
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_17_0 = var3_ref;
          stackIn_17_1 = new StringBuilder().append("wg.B(").append(param0).append(',');
          if (param1 == null) {
            stackIn_18_2 = "null";
          } else {
            stackIn_18_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_17_0), ((StringBuilder) (Object) stackIn_17_1).append(stackIn_18_2).append(')').toString());
        }
    }

    final static int lookupCreatureCatalogColumn19(int param0, byte param1) {
        String var2 = null;
        String var2Lifetime1;
        if (param1 != 83) {
          PasswordValidator.closeDismissedPanelOverlay(false, -62);
          var2 = TextInputWidget.field_E[param0][19];
          var2 = var2.trim();
          if (var2.equals("")) {
            return -1;
          }
          return ((IntegerValueNode) (QuickChatParameterIndex.field_b.get(true, (long)var2.hashCode()))).field_h;
        }
        var2Lifetime1 = TextInputWidget.field_E[param0][19];
        var2Lifetime1 = var2Lifetime1.trim();
        if (var2Lifetime1.equals("")) {
          return -1;
        }
        return ((IntegerValueNode) (QuickChatParameterIndex.field_b.get(true, (long)var2Lifetime1.hashCode()))).field_h;
    }

    PasswordValidator(TextInputWidget param0, TextInputWidget param1, TextInputWidget param2) {
        super(param0);
        try {
          this.field_k = param2;
          this.field_j = param1;
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "wg.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    final static void closeDismissedPanelOverlay(boolean param0, int param1) {
        if (param1 > -21) {
          return;
        }
        if (MeshFaceNormal.field_c != null) {
          if (!MeshFaceNormal.field_c.updateAndPollPanelDismissal(param0, (byte) -113)) {
            return;
          }
          MeshFaceNormal.field_c = null;
        }
    }

    static {
        field_h = "This is your shopping list. You can click this to be taken to groceout.com, where you can spend your ill-gotten gains on more food!";
        field_g = false;
    }
}
