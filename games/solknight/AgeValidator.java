/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AgeValidator extends TextFieldValidator {
    static int[] field_l;
    static int field_n;
    static int field_o;
    static boolean field_m;
    static String field_j;
    static String field_k;

    final AccountFeedbackAndFrameHistory getValidationStatus(String param0, byte param1) {
        int var3_int = 0;
        RuntimeException var3 = null;
        String var4 = null;
        CharSequence var5 = null;
        CharSequence var6 = null;
        AccountFeedbackAndFrameHistory stackIn_3_0 = null;
        AccountFeedbackAndFrameHistory stackIn_8_0 = null;
        AccountFeedbackAndFrameHistory stackIn_12_0 = null;
        RuntimeException stackIn_15_0 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var5 = (CharSequence) ((Object) param0);
          if (!DualLinkNode.isDecimalInteger(30418, var5)) {
            stackIn_3_0 = NameValidationAndGameOverResources.field_f;
            return stackIn_3_0;
          }
          var6 = (CharSequence) ((Object) param0);
          var3_int = UsernameLoginCredentials.parseSignedDecimalInt(var6, 6054);
          if (0 < var3_int &&
            var3_int <= 130) {
            if (param1 >= -109) {
              var4 = (String) null;
              this.getValidationStatus((String) null, (byte) 83);
            }
            stackIn_12_0 = IndexedSpriteState.field_g;
            return stackIn_12_0;
          }
          stackIn_8_0 = NameValidationAndGameOverResources.field_f;
          return stackIn_8_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_15_0 = var3;
          stackIn_15_1 = new StringBuilder().append("cl.J(");
          if (param0 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          throw MusicPatch.wrapClientException((Throwable) ((Object) stackIn_15_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(',').append(param1).append(')').toString());
        }
    }

    public static void clearAgeValidationSupportReferences(byte param0) {
        if (param0 <= -96) {
          field_j = null;
          field_k = null;
          field_l = null;
          return;
        }
        Sprite var2 = (Sprite) null;
        AgeValidator.pushRasterTargetForSprite(16, (Sprite) null);
        field_j = null;
        field_k = null;
        field_l = null;
    }

    AgeValidator(EditableTextField param0) {
        super(param0);
    }

    final String getValidationMessage(String param0, boolean param1) {
        RuntimeException var3 = null;
        String stackIn_3_0 = null;
        String stackIn_7_0 = null;
        RuntimeException stackIn_11_0 = null;
        StringBuilder stackIn_11_1 = null;
        String stackIn_12_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (this.getValidationStatus(param0, (byte) -116) == NameValidationAndGameOverResources.field_f) {
            stackIn_3_0 = GameKeyHandler.field_e;
            return stackIn_3_0;
          }
          if (!param1) {
            return null;
          }
          stackIn_7_0 = (String) null;
          return stackIn_7_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_11_0 = var3;
          stackIn_11_1 = new StringBuilder().append("cl.K(");
          if (param0 == null) {
            stackIn_12_2 = "null";
          } else {
            stackIn_12_2 = "{...}";
          }
          throw MusicPatch.wrapClientException((Throwable) ((Object) stackIn_11_0), ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(',').append(param1).append(')').toString());
        }
    }

    final static LoginRetryAndKeyboardState[] listClientParameterTypes(byte param0) {
        if (param0 == -30) {
          return new LoginRetryAndKeyboardState[]{ArchiveRequest.field_p, LoginPanel.field_I, SolKnight.field_D};
        }
        return (LoginRetryAndKeyboardState[]) null;
    }

    final static void pushRasterTargetForSprite(int param0, Sprite param1) {
        try {
          ByteArrayPoolSupport.pushRasterState((byte) 91);
          if (param0 > -91) {
            AgeValidator.clearAgeValidationSupportReferences((byte) 101);
          }
          SoftwareRasterizer.setRasterBuffer(param1.field_v, param1.field_q, param1.field_r);
        } catch (RuntimeException runtimeException) {
          throw MusicPatch.wrapClientException((Throwable) ((Object) runtimeException), "cl.M(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_j = "Error connecting to server. Please try using a different server.";
        field_k = "Reload game";
    }
}
