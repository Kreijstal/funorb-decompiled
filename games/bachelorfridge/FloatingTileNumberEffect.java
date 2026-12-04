/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class FloatingTileNumberEffect extends TileEffect {
    static int field_f;
    private FloatingNotice field_g;
    static ResourceArchive field_h;

    final void drawTileEffectOverlay(int param0, boolean param1, int param2) {
        if (!param1) {
          this.field_g = (FloatingNotice) null;
        }
    }

    final boolean advanceTileEffect(int param0) {
        if (param0 <= 21) {
          return true;
        }
        return this.field_g.advanceAndCheckFinished(false);
    }

    final static void notifyBrowserResize(int param0, byte param1) {
        try {
          Throwable decompiledCaughtException = null;
          Throwable var2 = null;
          if (param1 != -2) {
            field_f = -112;
          }
          try {
            JavaScriptBridge.callWithArguments(CreatureFeedingTutorialLesson.getActiveClientApplet(param1 - 31766), "resizing", new Object[]{new Integer(param0)}, (byte) 73);
          } catch (java.lang.Throwable decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var2 = decompiledCaughtException;
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    FloatingTileNumberEffect(BattleScreen param0, int param1, int param2, int param3) {
        super(param0, param1, param2);
        try {
          this.field_g = new FloatingNotice(ActorAnimation.field_u, Integer.toString(param3), 16736256, 20, 30, 50);
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "fga.<init>(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + param3 + ')');
        }
    }

    final void drawTileEffectUnderlay(int param0, int param1, int param2) {
        if (param1 == 0) {
          this.field_g.drawAt(32 + param0, param2 + 64, false);
          return;
        }
        this.drawTileEffectUnderlay(112, -105, -15);
        this.field_g.drawAt(32 + param0, param2 + 64, false);
    }

    public static void clearBootstrapWidgetReference(boolean param0) {
        if (param0) {
          FloatingTileNumberEffect.notifyBrowserResize(126, (byte) -89);
          field_h = null;
          return;
        }
        field_h = null;
    }

    static {
    }
}
