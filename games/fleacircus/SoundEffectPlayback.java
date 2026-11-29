/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class SoundEffectPlayback extends IntrusiveNode {
    RawPcmStream field_m;
    static RgbSprite[] field_k;
    int field_j;
    static String field_i;
    static int field_l;
    IntrusiveNode field_n;

    final static EmailValidationError validateEmailAddress(int param0, String param1) {
        int var2_int = 0;
        RuntimeException var2 = null;
        String var3 = null;
        String var4 = null;
        EmailValidationError var5 = null;
        EmailValidationError stackIn_4_0 = null;
        EmailValidationError stackIn_9_0 = null;
        EmailValidationError stackIn_12_0 = null;
        EmailValidationError stackIn_14_0 = null;
        RuntimeException stackIn_17_0 = null;
        StringBuilder stackIn_17_1 = null;
        String stackIn_18_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 != null &&
            param1.length() != 0) {
            if (param0 > -69) {
              field_l = -22;
            }
            var2_int = param1.indexOf('@');
            if (var2_int == -1) {
              stackIn_9_0 = AlphaWidgetContainer.field_H;
              return stackIn_9_0;
            }
            var3 = param1.substring(0, var2_int);
            var4 = param1.substring(1 + var2_int);
            var5 = ProxySocketConnector.validateEmailLocalPart(var3, (byte) 113);
            if (var5 == null) {
              stackIn_14_0 = GrowableIntArray.validateEmailDomain(var4, 31592);
              return stackIn_14_0;
            }
            stackIn_12_0 = var5;
            return stackIn_12_0;
          }
          stackIn_4_0 = AlphaWidgetContainer.field_G;
          return stackIn_4_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_17_0 = var2;
          stackIn_17_1 = new StringBuilder().append("pd.C(").append(param0).append(',');
          if (param1 == null) {
            stackIn_18_2 = "null";
          } else {
            stackIn_18_2 = "{...}";
          }
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) stackIn_17_0), ((StringBuilder) (Object) stackIn_17_1).append(stackIn_18_2).append(')').toString());
        }
    }

    public static void clearStaticReferences(byte param0) {
        field_k = null;
        if (param0 != -89) {
          SoundEffectPlayback.clearStaticReferences((byte) 62);
          field_i = null;
          return;
        }
        field_i = null;
    }

    final static void drawDialogOverlay(boolean param0, boolean param1, int param2) {
        if (param1) {
          SoftwareRasterizer.fillRectangleAlpha(0, 0, SoftwareRasterizer.field_d, SoftwareRasterizer.field_k, 0, 192);
          RecentAwardUnlock.drawDialogLayers(param2, param1);
          return;
        }
        SoftwareRasterizer.clearRaster();
        RecentAwardUnlock.drawDialogLayers(param2, param1);
    }

    final static CoverageBitmapFont buildDecodedAlphaBitmapFont(byte[] param0, boolean param1) {
        CoverageBitmapFont var2 = null;
        RuntimeException var2_ref = null;
        CoverageBitmapFont stackIn_6_0 = null;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 == null) {
            return null;
          }
          if (!param1) {
            field_i = (String) null;
          }
          var2 = new CoverageBitmapFont(param0, BeveledMenuButton.field_I, PlayerDisplayNameState.field_b, NameSuggestionsPanel.field_H, EmailValidationError.field_a, MouseInputHandler.field_d, ArchiveLoadProgress.field_d);
          EditableTextField.clearDecodedSpriteSheetBuffers(-28210);
          stackIn_6_0 = var2;
          return stackIn_6_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          stackIn_9_0 = var2_ref;
          stackIn_9_1 = new StringBuilder().append("pd.D(");
          if (param0 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param1).append(')').toString());
        }
    }

    SoundEffectPlayback(RawPcmStream param0, IntrusiveNode param1) {
        try {
          this.field_m = param0;
          this.field_j = param0.getTargetVolume();
          this.field_n = param1;
          this.field_m.setVolume(this.field_j * ByteArrayPoolSupport.field_d + 128 >> 8);
        } catch (RuntimeException runtimeException) {
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) runtimeException), "pd.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_i = "Level score: <%0>";
    }
}
