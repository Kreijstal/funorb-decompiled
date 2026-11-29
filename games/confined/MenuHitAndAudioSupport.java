/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MenuHitAndAudioSupport {
    static FieldValidationStatus field_b;
    static int field_a;

    final static int findMenuActionAtPointer(int param0, int param1, int param2) {
        int var3_int = 0;
        RuntimeException var3 = null;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int stackIn_7_0 = 0;
        int stackIn_12_0 = 0;
        RuntimeException decompiledCaughtException = null;
        var8 = Confined.field_J ? 1 : 0;
        try {
          var3_int = param0;
          var4 = HudAndOverlayLayoutResources.field_c;
          while (var3_int < ByteArrayPoolSupport.field_c.length) {
            var5 = LabeledWidgetContainer.field_T[var3_int];
            if (var5 < 0) {
              var4 = var4 + ChargeCannonProjectile.field_bb;
            } else {
              var6 = PowerUpPickup.measureMenuTextWidth(param0 ^ -3, ByteArrayPoolSupport.field_c[var3_int], true);
              var4 = var4 + IndexedSpriteLoader.field_b;
              var7 = StandardContentDialog.field_vb - (var6 >> 1);
              if (TextAndHitTestSupport.isPointInsideRectangle(param1, var4, (GameEffectAndFrameSupport.field_g << 1) + var6, param2, true, -GameEffectAndFrameSupport.field_g + var7, (SocketConnector.field_d << 1) + BasicMine.field_Z)) {
                stackIn_7_0 = var5;
                return stackIn_7_0;
              }
              var4 = var4 + (IndexedSpriteLoader.field_b + (SocketConnector.field_d << 1) + BasicMine.field_Z);
            }
            var3_int++;
          }
          stackIn_12_0 = -1;
          return stackIn_12_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) var3), "ab.B(" + param0 + ',' + param1 + ',' + param2 + ')');
        }
    }

    final static void clearMeshDepthBuckets(byte param0) {
        int[] var1 = null;
        int var2 = 0;
        int var3 = 0;
        int var4 = 0;
        int[] var5 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1_ref = null;
        var4 = Confined.field_J ? 1 : 0;
        try {
          var5 = DequeCursor.field_e;
          var1 = var5;
          if (param0 < 98) {
            MenuHitAndAudioSupport.resetStaticState((byte) -5);
          }
          var2 = 0;
          var3 = var5.length;
          while (var3 > var2) {
            var5[var2++] = 0;
            var5[var2++] = 0;
            var5[var2++] = 0;
            var5[var2++] = 0;
            var5[var2++] = 0;
            var5[var2++] = 0;
            var5[var2++] = 0;
            var5[var2++] = 0;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1_ref = decompiledCaughtException;
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) var1_ref), "ab.A(" + param0 + ')');
        }
    }

    final static void playMenuSelectionSample(int param0) {
        GameAudioAndConnectionNotice.field_a.playSample(GameCanvas.field_d, 100, CheckboxWidget.field_S * 48 >> 7);
        if (param0 != 2026) {
          field_b = (FieldValidationStatus) null;
        }
    }

    public static void resetStaticState(byte param0) {
        field_b = null;
        if (param0 > -26) {
          field_a = -36;
        }
    }

    static {
        field_a = 0;
        field_b = new FieldValidationStatus();
    }
}
