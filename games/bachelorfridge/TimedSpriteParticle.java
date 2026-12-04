/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class TimedSpriteParticle extends BattleParticle {
    int field_s;
    int field_r;

    final static void resetFrameTimingAndHistory(int param0) {
        int var1_int = 0;
        int var2 = BachelorFridge.field_y;
        int var1_intLifetime1;
        try {
          FreezerAssetLoader.field_m.resetTiming(false);
          for (var1_int = 0; var1_int < 32; var1_int++) {
            SectorCacheStore.field_d[var1_int] = 0L;
          }
          if (param0 != 32) {
            TimedSpriteParticle.getIgnorePanelContent((byte) 3);
          }
          for (var1_intLifetime1 = 0; var1_intLifetime1 < 32; var1_intLifetime1++) {
            BananarangAnimation.field_C[var1_intLifetime1] = 0L;
          }
          DiskCacheWorker.field_f = 0;
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "mia.I(" + param0 + ')');
        }
    }

    TimedSpriteParticle(int param0, int param1, int param2, int param3, int param4) {
        super(param0, param1, param2);
        this.field_r = param3;
        this.field_l = -8;
        this.field_m = 0;
        this.field_s = param4;
    }

    final static UiComponent getIgnorePanelContent(byte param0) {
        if (param0 != -104) {
          TimedSpriteParticle.resetFrameTimingAndHistory(-95);
        }
        return InterfaceSpriteBounds.getIgnoreListContentWidget((byte) 20);
    }

    static {
    }
}
