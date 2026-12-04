/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class IconLabelTooltip extends DungeonTooltip {
    static String[] field_e;
    static RgbSprite field_f;
    static long[] field_g;
    private StatusEffectIndicator field_d;

    public static void clearSpriteLoadingStatics(boolean param0) {
        field_f = null;
        field_e = null;
        field_g = null;
        if (!param0) {
          ResourceArchive var2 = (ResourceArchive) null;
          IconLabelTooltip.loadFirstOpaqueSpriteById(18, (ResourceArchive) null, -123, (byte) -39);
        }
    }

    private final RgbSprite renderIconLabelTooltip(byte param0) {
        RgbSprite var5 = null;
        int var2 = 0;
        int var3 = 0;
        int var2Lifetime1;
        int var3Lifetime1;
        if (param0 < 18) {
          this.field_d = (StatusEffectIndicator) null;
        } else {
          NormalMappedRenderTargetStack.saveRenderTarget();
          var2 = 4 + this.field_d.field_c.field_y + ChatMessage.field_b.stringWidth(this.field_d.field_b);
          var3 = ChatMessage.field_b.field_H + ChatMessage.field_b.field_E;
          if (this.field_d.field_c.field_v > var3) {
            var3 = this.field_d.field_c.field_v;
          }
          var5 = new RgbSprite(var2, var3);
          var5.bindAsRenderTarget();
          this.field_d.field_c.drawGrayModulated(0, ChatMessage.field_b.field_H - this.field_d.field_c.field_v >> 1, this.field_d.field_a);
          ChatMessage.field_b.drawString(InteractiveWidget.field_H.substituteNamedPlaceholders(this.field_d.field_b, (byte) -48), 4 + this.field_d.field_c.field_y, ChatMessage.field_b.field_H, this.field_d.field_a, -1);
          NormalMappedRenderTargetStack.restoreRenderTarget();
          return var5;
        }
        NormalMappedRenderTargetStack.saveRenderTarget();
        var2Lifetime1 = 4 + this.field_d.field_c.field_y + ChatMessage.field_b.stringWidth(this.field_d.field_b);
        var3Lifetime1 = ChatMessage.field_b.field_H + ChatMessage.field_b.field_E;
        if (this.field_d.field_c.field_v > var3Lifetime1) {
          var3Lifetime1 = this.field_d.field_c.field_v;
        }
        RgbSprite var6 = new RgbSprite(var2Lifetime1, var3Lifetime1);
        var6.bindAsRenderTarget();
        this.field_d.field_c.drawGrayModulated(0, ChatMessage.field_b.field_H - this.field_d.field_c.field_v >> 1, this.field_d.field_a);
        ChatMessage.field_b.drawString(InteractiveWidget.field_H.substituteNamedPlaceholders(this.field_d.field_b, (byte) -48), 4 + this.field_d.field_c.field_y, ChatMessage.field_b.field_H, this.field_d.field_a, -1);
        NormalMappedRenderTargetStack.restoreRenderTarget();
        return var6;
    }

    final static RgbSprite loadFirstOpaqueSpriteById(int param0, ResourceArchive param1, int param2, byte param3) {
        RuntimeException var4 = null;
        RgbSprite stackIn_2_0 = null;
        Object stackIn_5_0 = null;
        RgbSprite stackIn_7_0 = null;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param3 != 41) {
            stackIn_2_0 = (RgbSprite) null;
            return stackIn_2_0;
          }
          if (MusicPatch.decodeSpriteSheetFromArchive(param1, 1, param2, param0)) {
            stackIn_7_0 = IsaacRandom.buildFirstDecodedOpaqueSprite((byte) 86);
            return stackIn_7_0;
          }
          stackIn_5_0 = null;
          return (RgbSprite) (stackIn_5_0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_10_0 = var4;
          stackIn_10_1 = new StringBuilder().append("jf.C(").append(param0).append(',');
          if (param1 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    final void showTooltipInDisplay(int param0, AnimatedTooltipDisplay param1) {
        RgbSprite var3 = null;
        try {
          var3 = this.renderIconLabelTooltip((byte) 44);
          param1.showTooltipSprite(var3, param0, false, -5, param1.field_y - var3.field_v >> 1);
        } catch (RuntimeException runtimeException) {
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) runtimeException), "jf.A(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final RgbSprite renderTooltipSprite(byte param0) {
        int var2 = -24 / ((-58 - param0) / 35);
        return this.renderIconLabelTooltip((byte) 25);
    }

    IconLabelTooltip(StatusEffectIndicator param0) {
        try {
          this.field_d = param0;
        } catch (RuntimeException runtimeException) {
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) runtimeException), "jf.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_e = new String[]{"Immortality", "Deaths are treated as incapacitation."};
        field_g = new long[32];
    }
}
