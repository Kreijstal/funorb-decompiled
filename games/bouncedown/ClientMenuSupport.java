/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ClientMenuSupport {
    static RgbSprite field_e;
    static long field_b;
    static int field_c;
    static String field_f;
    static String field_a;
    static long[] field_d;

    public static void clearSharedClientReferences(int param0) {
        field_d = null;
        if (param0 != 3) {
          ChatMessage var2 = (ChatMessage) null;
          ClientMenuSupport.appendChatMessageWithCategoryLimit(-34, (ChatMessage) null);
        }
        field_e = null;
        field_f = null;
        field_a = null;
    }

    final static void openLoginDialogWithOptions(boolean param0, boolean param1, int param2) {
        int var3 = -30 % ((-40 - param2) / 41);
        String var4 = (String) null;
        ClientStartupResources.openLoginDialog(4, (String) null, param1, param0);
    }

    final static void appendChatMessageWithCategoryLimit(int param0, ChatMessage param1) {
        int dupTemp$3 = 0;
        int dupTemp$0 = 0;
        int incrementValue$2 = 0;
        int fieldTemp$1 = 0;
        RuntimeException stackIn_22_0 = null;
        StringBuilder stackIn_22_1 = null;
        String stackIn_23_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var2_intLifetime1;
        int var2_intLifetime2;
        int var3Lifetime1;
        var5 = Bounce.field_N;
        try {
          for (var2_int = 0; 3 > var2_int; var2_int++) {
            AwtRasterBuffer.field_i[var2_int] = 0;
          }
          for (var2_intLifetime1 = 0; var2_intLifetime1 < NineSliceSprite.field_c; var2_intLifetime1++) {
            if (param1.field_h == ProgressMessageDialog.field_cb[var2_intLifetime1].field_h) {
              dupTemp$3 = ProgressMessageDialog.field_cb[var2_intLifetime1].getVisibilityLevel((byte) 78);
              AwtRasterBuffer.field_i[dupTemp$3] = AwtRasterBuffer.field_i[dupTemp$3] + 1;
            }
          }
          var3 = 98 / ((param0 - 45) / 34);
          dupTemp$0 = param1.getVisibilityLevel((byte) -94);
          AwtRasterBuffer.field_i[dupTemp$0] = AwtRasterBuffer.field_i[dupTemp$0] + 1;
          var2_intLifetime2 = 0;
          var6 = 0;
          var3Lifetime1 = var6;
          while (var6 < NineSliceSprite.field_c) {
            boolean decompiledFrameRemainder0 = true;
            if (param1.field_h == ProgressMessageDialog.field_cb[var6].field_h) {
              var4 = ProgressMessageDialog.field_cb[var6].getVisibilityLevel((byte) 113);
              if (AwtRasterBuffer.field_i[var4] > ResizableModalDialog.field_G) {
                AwtRasterBuffer.field_i[var4] = AwtRasterBuffer.field_i[var4] - 1;
                decompiledFrameRemainder0 = false;
              }
            }
            if (decompiledFrameRemainder0) {
              incrementValue$2 = var2_intLifetime2;
              var2_intLifetime2++;
              ProgressMessageDialog.field_cb[incrementValue$2] = ProgressMessageDialog.field_cb[var6];
            }
            var6++;
          }
          NineSliceSprite.field_c = var2_intLifetime2;
          fieldTemp$1 = NineSliceSprite.field_c;
          NineSliceSprite.field_c = NineSliceSprite.field_c + 1;
          ProgressMessageDialog.field_cb[fieldTemp$1] = param1;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_22_0 = var2;
          stackIn_22_1 = new StringBuilder().append("l.C(").append(param0).append(',');
          if (param1 == null) {
            stackIn_23_2 = "null";
          } else {
            stackIn_23_2 = "{...}";
          }
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) stackIn_22_0), ((StringBuilder) (Object) stackIn_22_1).append(stackIn_23_2).append(')').toString());
        }
    }

    final static void setMenuCenter(int param0, byte param1, int param2) {
        if (param1 < 126) {
          field_d = (long[]) null;
        }
        LoginMenuResources.field_h = param2;
        LoginHandshakeStage.field_a = param0;
    }

    final static void attachCanvasInputListeners(int param0, java.awt.Canvas param1) {
        java.awt.Canvas var3 = null;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        try {
          RegistrationAgreementPane.attachKeyboardListeners((java.awt.Component) ((Object) param1), (byte) -105);
          SocialListEntry.attachMouseListeners((java.awt.Component) ((Object) param1), (byte) -42);
          if (null != AgeValidator.field_k) {
            AgeValidator.field_k.attach((java.awt.Component) ((Object) param1), false);
          }
          if (param0 != 0) {
            var3 = (java.awt.Canvas) null;
            ClientMenuSupport.attachCanvasInputListeners(-60, (java.awt.Canvas) null);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_8_0 = var2;
          stackIn_8_1 = new StringBuilder().append("l.B(").append(param0).append(',');
          if (param1 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(')').toString());
        }
    }

    static {
        field_c = -132108;
        field_a = "Confirm Email:";
        field_f = "Return to game";
        field_d = new long[32];
    }
}
