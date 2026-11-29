/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ValidationStatusIcon extends InteractiveWidget {
    static Archive field_Q;
    static int field_O;
    private FieldValidator field_J;
    static DialogPhaseAndAppletAudioState field_I;
    private int field_N;
    static String field_L;
    static AccountReplyAndRasterState[] field_K;
    static long field_P;
    static String field_M;

    final void updatePointer(int param0, int param1, int param2, UiWidget param3) {
        try {
          this.field_N = this.field_N + 1;
          super.updatePointer(param0, param1, param2, param3);
        } catch (RuntimeException runtimeException) {
          throw MusicPatch.wrapClientException((Throwable) ((Object) runtimeException), "kc.JA(" + param0 + ',' + param1 + ',' + param2 + ',' + (param3 != null ? "{...}" : "null") + ')');
        }
    }

    final boolean takeFocus(int param0, UiWidget param1) {
        RuntimeException var3 = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 == -1463) {
            return false;
          }
          return true;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_7_0 = var3;
          stackIn_7_1 = new StringBuilder().append("kc.MA(").append(param0).append(',');
          if (param1 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw MusicPatch.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(')').toString());
        }
    }

    public static void clearStaticReferences(byte param0) {
        field_K = null;
        field_Q = null;
        int var1 = -101 % ((param0 - 35) / 57);
        field_I = null;
        field_L = null;
        field_M = null;
    }

    final void drawWidget(int param0, int param1, int param2, int param3) {
        Sprite var15 = null;
        Sprite var16 = null;
        Sprite var13 = null;
        Sprite var12 = null;
        int var9 = 0;
        int var10 = 0;
        int var11 = SolKnight.field_L ? 1 : 0;
        int var9Lifetime1;
        int var10Lifetime1;
        super.drawWidget(param0, param1, param2, 0);
        if (param1 != param3) {
          return;
        }
        int var5 = this.field_m + param2 + (this.field_t >> 1);
        int var6 = (this.field_x >> 1) + param0 + this.field_j;
        AccountFeedbackAndFrameHistory var8 = this.field_J.getValidationStatus(param3 ^ -9362);
        if (MusicPatchNode.field_E == var8) {
          var15 = PacketBuffer.field_k[0];
          var9 = var15.field_q << 1;
          var10 = var15.field_r << 1;
          if (null == ValidationStatusWidget.field_Y) {
            ValidationStatusWidget.field_Y = new Sprite(var9, var10);
            AgeValidator.pushRasterTargetForSprite(-116, ValidationStatusWidget.field_Y);
            var15.drawRotatedAbout(112, 144, var15.field_q << 4, var15.field_r << 4, -this.field_N << 10, 4096);
            MidiPcmStream.popRasterState(param3 + 4096);
            ValidationStatusWidget.field_Y.drawAdditive(-var15.field_q + var5, -var15.field_r + var6, 256);
            return;
          }
          if (var9 > ValidationStatusWidget.field_Y.field_p) {
            ValidationStatusWidget.field_Y = new Sprite(var9, var10);
            AgeValidator.pushRasterTargetForSprite(-116, ValidationStatusWidget.field_Y);
            var15.drawRotatedAbout(112, 144, var15.field_q << 4, var15.field_r << 4, -this.field_N << 10, 4096);
            MidiPcmStream.popRasterState(param3 + 4096);
            ValidationStatusWidget.field_Y.drawAdditive(-var15.field_q + var5, -var15.field_r + var6, 256);
            return;
          }
          if (ValidationStatusWidget.field_Y.field_t >= var10) {
            AgeValidator.pushRasterTargetForSprite(-97, ValidationStatusWidget.field_Y);
            SoftwareRasterizer.clearRaster();
            var15.drawRotatedAbout(112, 144, var15.field_q << 4, var15.field_r << 4, -this.field_N << 10, 4096);
            MidiPcmStream.popRasterState(param3 + 4096);
            ValidationStatusWidget.field_Y.drawAdditive(-var15.field_q + var5, -var15.field_r + var6, 256);
            return;
          }
          ValidationStatusWidget.field_Y = new Sprite(var9, var10);
          AgeValidator.pushRasterTargetForSprite(-116, ValidationStatusWidget.field_Y);
          var15.drawRotatedAbout(112, 144, var15.field_q << 4, var15.field_r << 4, -this.field_N << 10, 4096);
          MidiPcmStream.popRasterState(param3 + 4096);
          ValidationStatusWidget.field_Y.drawAdditive(-var15.field_q + var5, -var15.field_r + var6, 256);
          return;
        }
        if (SpriteState.field_u == var8) {
          var16 = PacketBuffer.field_k[0];
          var9Lifetime1 = var16.field_q << 1;
          var10Lifetime1 = var16.field_r << 1;
          if (null == ValidationStatusWidget.field_Y) {
            ValidationStatusWidget.field_Y = new Sprite(var9Lifetime1, var10Lifetime1);
            AgeValidator.pushRasterTargetForSprite(-116, ValidationStatusWidget.field_Y);
            var16.drawRotatedAbout(112, 144, var16.field_q << 4, var16.field_r << 4, -this.field_N << 10, 4096);
            MidiPcmStream.popRasterState(param3 + 4096);
            ValidationStatusWidget.field_Y.drawAdditive(-var16.field_q + var5, -var16.field_r + var6, 256);
            return;
          }
          if (var9Lifetime1 > ValidationStatusWidget.field_Y.field_p) {
            ValidationStatusWidget.field_Y = new Sprite(var9Lifetime1, var10Lifetime1);
            AgeValidator.pushRasterTargetForSprite(-116, ValidationStatusWidget.field_Y);
            var16.drawRotatedAbout(112, 144, var16.field_q << 4, var16.field_r << 4, -this.field_N << 10, 4096);
            MidiPcmStream.popRasterState(param3 + 4096);
            ValidationStatusWidget.field_Y.drawAdditive(-var16.field_q + var5, -var16.field_r + var6, 256);
            return;
          }
          if (ValidationStatusWidget.field_Y.field_t >= var10Lifetime1) {
            AgeValidator.pushRasterTargetForSprite(-97, ValidationStatusWidget.field_Y);
            SoftwareRasterizer.clearRaster();
            var16.drawRotatedAbout(112, 144, var16.field_q << 4, var16.field_r << 4, -this.field_N << 10, 4096);
            MidiPcmStream.popRasterState(param3 + 4096);
            ValidationStatusWidget.field_Y.drawAdditive(-var16.field_q + var5, -var16.field_r + var6, 256);
            return;
          }
          ValidationStatusWidget.field_Y = new Sprite(var9Lifetime1, var10Lifetime1);
          AgeValidator.pushRasterTargetForSprite(-116, ValidationStatusWidget.field_Y);
          var16.drawRotatedAbout(112, 144, var16.field_q << 4, var16.field_r << 4, -this.field_N << 10, 4096);
          MidiPcmStream.popRasterState(param3 + 4096);
          ValidationStatusWidget.field_Y.drawAdditive(-var16.field_q + var5, -var16.field_r + var6, 256);
          return;
        }
        if (var8 == NameValidationAndGameOverResources.field_f) {
          var13 = PacketBuffer.field_k[2];
          var13.drawAdditive(var5 - (var13.field_p >> 1), -(var13.field_t >> 1) + var6, 256);
          return;
        }
        if (var8 == IndexedSpriteState.field_g) {
          var12 = PacketBuffer.field_k[1];
          var12.drawAdditive(-(var12.field_p >> 1) + var5, -(var12.field_t >> 1) + var6, 256);
          return;
        }
    }

    final String getTooltipText(byte param0) {
        if (this.field_v) {
          return this.field_J.getValidationMessage(-96);
        }
        if (param0 > 14) {
          return null;
        }
        field_M = (String) null;
        return null;
    }

    ValidationStatusIcon(FieldValidator param0) {
        try {
          this.field_J = param0;
        } catch (RuntimeException runtimeException) {
          throw MusicPatch.wrapClientException((Throwable) ((Object) runtimeException), "kc.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_I = new DialogPhaseAndAppletAudioState();
        field_L = "Please try again in a few minutes.";
        field_M = "Combo Power";
    }
}
