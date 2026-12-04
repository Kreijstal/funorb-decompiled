/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

final class MatchingFieldValidator extends TextFieldValidator {
    private EditableTextField field_j;
    static int field_i;

    final FieldValidationState getValidationStatus(String param0, byte param1) {
        FieldValidator var3 = null;
        RuntimeException var3_ref = null;
        FieldValidationState stackIn_8_0 = null;
        FieldValidationState stackIn_12_0 = null;
        RuntimeException stackIn_15_0 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 != -122) {
            MatchingFieldValidator.getCommonUiLoadProgress((byte) 2);
          }
          if (this.field_j instanceof FieldValidatorProvider) {
            var3 = ((FieldValidatorProvider) ((Object) this.field_j)).getFieldValidator(-117);
            if (var3 != null &&
              var3.getValidationStatus((byte) 45) != GzipDecompressor.field_b) {
              stackIn_8_0 = AccountDialogActions.field_c;
              return stackIn_8_0;
            }
          }
          if (!param0.equals(this.field_j.field_o)) {
            stackIn_12_0 = AccountDialogActions.field_c;
          } else {
            stackIn_12_0 = GzipDecompressor.field_b;
          }
          return stackIn_12_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_15_0 = var3_ref;
          stackIn_15_1 = new StringBuilder().append("oo.G(");
          if (param0 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_15_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(',').append(param1).append(')').toString());
        }
    }

    final String getValidationMessage(String param0, int param1) {
        FieldValidator var3 = null;
        int var3_int = 0;
        RuntimeException var3_ref = null;
        String stackIn_7_0 = null;
        String stackIn_9_0 = null;
        String stackIn_13_0 = null;
        RuntimeException stackIn_17_0 = null;
        StringBuilder stackIn_17_1 = null;
        String stackIn_18_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (this.field_j instanceof FieldValidatorProvider) {
            var3 = ((FieldValidatorProvider) ((Object) this.field_j)).getFieldValidator(-81);
            if (var3 != null) {
              if (var3.getValidationStatus((byte) 45) == GzipDecompressor.field_b &&
                !param0.equals(this.field_j.field_o)) {
                stackIn_7_0 = FontAndLevelProgressSupport.field_a;
                return stackIn_7_0;
              }
              stackIn_9_0 = var3.getValidationMessage(-16774);
              return stackIn_9_0;
            }
          }
          var3_int = -53 % ((param1 - 41) / 49);
          if (param0.equals(this.field_j.field_o)) {
            return null;
          }
          stackIn_13_0 = FontAndLevelProgressSupport.field_a;
          return stackIn_13_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_17_0 = var3_ref;
          stackIn_17_1 = new StringBuilder().append("oo.H(");
          if (param0 == null) {
            stackIn_18_2 = "null";
          } else {
            stackIn_18_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_17_0), ((StringBuilder) (Object) stackIn_17_1).append(stackIn_18_2).append(',').append(param1).append(')').toString());
        }
    }

    MatchingFieldValidator(EditableTextField param0, EditableTextField param1) {
        super(param0);
        try {
          this.field_j = param1;
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "oo.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final static boolean isReconnectLoginActive(boolean param0) {
        if (param0) {
          MatchingFieldValidator.getCommonUiLoadProgress((byte) 86);
          return NameCheckAndPixelEffects.field_d;
        }
        return NameCheckAndPixelEffects.field_d;
    }

    final static String formatCompactExceptionTrace(byte param0, Throwable param1) throws IOException {
        String var9 = null;
        int var10 = 0;
        int var11 = 0;
        String var17 = null;
        String var18 = null;
        String var19 = null;
        String var20 = null;
        int var13 = 0;
        ClientContextException var15 = null;
        String var2 = null;
        String var12 = null;
        int var14 = CrazyCrystals.field_B;
        String var2Lifetime1;
        String var2Lifetime2;
        String var12Lifetime1;
        String var12Lifetime2;
        String var12Lifetime3;
        String var12Lifetime4;
        String var12Lifetime5;
        String var12Lifetime6;
        String var12Lifetime5Lifetime1;
        String var12Lifetime5Lifetime2;
        if (param1 instanceof ClientContextException) {
          var15 = (ClientContextException) ((Object) param1);
          var2 = var15.field_a + " | ";
          param1 = var15.field_c;
        } else {
          var2 = "";
          var12 = var2;
          var2 = var12;
          var12Lifetime6 = var2;
        }
        int var4 = -43 % ((26 - param0) / 34);
        StringWriter var16 = new StringWriter();
        PrintWriter var5 = new PrintWriter((Writer) ((Object) var16));
        param1.printStackTrace(var5);
        var5.close();
        String var6 = var16.toString();
        var12Lifetime1 = var6;
        var2Lifetime1 = var12Lifetime1;
        var12Lifetime2 = var6;
        BufferedReader var7 = new BufferedReader((Reader) ((Object) new StringReader(var6)));
        String var8 = var7.readLine();
        var12Lifetime3 = var8;
        var2Lifetime2 = var12Lifetime3;
        var12Lifetime4 = var8;
        while (true) {
          var9 = var7.readLine();
          var12Lifetime5 = var9;
          var2Lifetime2 = var12Lifetime5;
          var12Lifetime5Lifetime1 = var9;
          if (var9 == null) {
            break;
          }
          var10 = var9.indexOf('(');
          var11 = var9.indexOf(')', var10 + 1);
          if (var10 != -1) {
            var12Lifetime5Lifetime2 = var9.substring(0, var10);
          } else {
            var12Lifetime5Lifetime2 = var9;
            var2Lifetime2 = var12Lifetime5Lifetime2;
            var2Lifetime2 = var12Lifetime5Lifetime2;
          }
          var17 = var12Lifetime5Lifetime2.trim();
          var2Lifetime2 = var17;
          var2Lifetime2 = var17;
          var18 = var17.substring(1 + var17.lastIndexOf(' '));
          var2Lifetime2 = var18;
          var2Lifetime2 = var18;
          var19 = var18.substring(1 + var18.lastIndexOf('\t'));
          var2Lifetime2 = var19;
          var2Lifetime2 = var19;
          var20 = var2Lifetime2 + var19;
          var2Lifetime2 = var20;
          var2Lifetime2 = var20;
          var2Lifetime2 = var20;
          if (var10 != -1 &&
            var11 != -1) {
            var13 = var9.indexOf(".java:", var10);
            if (var13 >= 0) {
              var2Lifetime2 = var20 + var9.substring(5 + var13, var11);
            }
          }
          var2Lifetime2 = var2Lifetime2 + ' ';
        }
        var2Lifetime2 = var2Lifetime2 + "| " + var8;
        return var2Lifetime2;
    }

    final static int getCommonUiLoadProgress(byte param0) {
        if (2 > FirstCrystalCountStep.field_j) {
          return 0;
        }
        if (SecondCrystalRevealStep.field_g == 0) {
          if (!MembershipBenefitsMenu.field_k.ensureIndexLoaded((byte) 102)) {
            return 20;
          }
          if (!MembershipBenefitsMenu.field_k.tryLoadGroupByName(-20402, "commonui")) {
            return 40;
          }
          if (!TextLinkRenderer.field_c.ensureIndexLoaded((byte) 102)) {
            return 50;
          }
          if (!TextLinkRenderer.field_c.tryLoadGroupByName(-20402, "commonui")) {
            return 60;
          }
          if (!FullscreenFocusCanvas.field_a.ensureIndexLoaded((byte) 102)) {
            return 70;
          }
          if (!FullscreenFocusCanvas.field_a.tryLoadAllGroups(false)) {
            return 80;
          }
        } else {
          if (SecondaryNodeDeque.field_e != null) {
            if (!SecondaryNodeDeque.field_e.ensureIndexLoaded((byte) 102)) {
              return 14;
            }
            if (!SecondaryNodeDeque.field_e.hasGroupName("", -46)) {
              return 29;
            }
            if (!SecondaryNodeDeque.field_e.tryLoadGroupByName(-20402, "")) {
              return 29;
            }
          }
          if (!MembershipBenefitsMenu.field_k.ensureIndexLoaded((byte) 102)) {
            return 43;
          }
          if (!MembershipBenefitsMenu.field_k.tryLoadGroupByName(-20402, "commonui")) {
            return 57;
          }
          if (!TextLinkRenderer.field_c.ensureIndexLoaded((byte) 102)) {
            return 71;
          }
          if (!TextLinkRenderer.field_c.tryLoadGroupByName(-20402, "commonui")) {
            return 80;
          }
          if (!FullscreenFocusCanvas.field_a.ensureIndexLoaded((byte) 102)) {
            return 82;
          }
          if (!FullscreenFocusCanvas.field_a.tryLoadAllGroups(false)) {
            return 86;
          }
        }
        if (param0 <= -6) {
          return 100;
        }
        MatchingFieldValidator.getCommonUiLoadProgress((byte) 119);
        return 100;
    }

    static {
        field_i = 39;
    }
}
