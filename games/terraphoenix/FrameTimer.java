/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

abstract class FrameTimer {
    static Sprite field_e;
    static IntrusiveDeque field_d;
    static IntrusiveDeque field_g;
    static String field_b;
    static TooltipTheme field_c;
    static BinaryBitmapFont field_f;
    static TextValidationResult field_a;

    abstract void resetTiming(int param0);

    final int waitAndCountTicks(long param0, int param1) {
        if (param1 >= -45) {
          field_a = (TextValidationResult) null;
        }
        long var4 = this.getDelayMillis(120);
        if (var4 > 0L) {
          BattleProjectile.sleepMillis((byte) -93, var4);
        }
        return this.advanceTicks(0, param0);
    }

    abstract long getDelayMillis(int param0);

    abstract int advanceTicks(int param0, long param1);

    public static void clearFrameClockStatics(int param0) {
        field_d = null;
        field_c = null;
        field_f = null;
        if (param0 != 0) {
          FrameTimer.tryReadGameConnectionBytes(83, 26);
        }
        field_e = null;
        field_b = null;
        field_g = null;
        field_a = null;
    }

    final static boolean tryReadGameConnectionBytes(int param0, int param1) {
        try {
          int var2_int = 0;
          Throwable decompiledCaughtException = null;
          IOException var2 = null;
          if (param0 > -97) {
            field_b = (String) null;
          }
          if (LevelEditor.field_j.position >= param1) {
            return true;
          }
          if (null == AccountConnectionState.field_e) {
            return false;
          }
          try {
            var2_int = AccountConnectionState.field_e.available(0);
            if (var2_int > 0) {
              if (param1 - LevelEditor.field_j.position < var2_int) {
                var2_int = param1 - LevelEditor.field_j.position;
              }
              AccountConnectionState.field_e.readFully(LevelEditor.field_j.payload, var2_int, LevelEditor.field_j.position, (byte) 114);
              ContactLookupAndConnectionTiming.field_c = BrowserCookieSupport.correctedCurrentTimeMillis(1000);
              LevelEditor.field_j.position = LevelEditor.field_j.position + var2_int;
              if (param1 > LevelEditor.field_j.position) {
                return false;
              }
              LevelEditor.field_j.position = 0;
              return true;
            }
            if (0 > var2_int) {
              WidgetContainer.closeAccountConnection(-17464);
            } else {
              if (30000L >= IterableNodeHashTable.getGameConnectionElapsedMillis(1)) {
                return false;
              }
              WidgetContainer.closeAccountConnection(-17464);
            }
          } catch (java.io.IOException decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var2 = (IOException) (Object) decompiledCaughtException;
            WidgetContainer.closeAccountConnection(-17464);
          }
          return false;
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final static void renderStartupLogoGlow(boolean param0) {
        Sprite var2 = null;
        int var3 = 0;
        int var4 = Terraphoenix.field_V;
        Sprite var1 = new Sprite(540, 140);
        IntrusiveNodeHashTable.pushSpriteRenderTarget(1, var1);
        RasterViewport.syncViewportToRasterClip();
        SoftwareRasterizer.clearRaster();
        if (!param0) {
          return;
        }
        try {
          LoginMethodPreference.field_f = 0;
          DebouncedFieldValidator.drawStartupLogoMeshes(-2766);
          var2 = var1.copy();
          for (var3 = 0; var3 < 15; var3++) {
            var2.drawSilhouette(-2, -2, 16777215);
            SoftwareRasterizer.blurRectangle(4, 4, 0, 0, 540, 140);
          }
          StartupLogoAndShieldArtwork.field_a.bindAsRenderTarget();
          var1.drawHalfSize(0, 0);
          MessageKeys.popRasterState(!param0 ? true : false);
        } catch (RuntimeException runtimeException) {
          throw WeightedObjectCache.wrapException((Throwable) ((Object) runtimeException), "vc.M(" + param0 + ')');
        }
    }

    static {
        field_d = new IntrusiveDeque();
        field_b = "L-TAW";
        field_g = new IntrusiveDeque();
    }
}
