/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class StartupCanvasAndEntityShadows {
    static int field_a;
    static String field_c;
    static String field_b;
    static String field_d;

    final static void drawStartupProgressToCanvas(java.awt.Canvas param0, boolean param1) {
        try {
          if (RememberedLoginMethod.field_c == 11) {
            StartupCanvasAndEntityShadows.clearDeclaredStaticReferences(95);
          }
          PasswordTextWidgetRenderer.showLoadingProgressDialog(HighscorePlayerNameEntry.field_c, LogoMeshDecoder.field_d, LoginCredentialKind.field_f, (byte) 125);
          if (param1) {
            field_c = (String) null;
          }
          DualLinkDeque.drawRasterToCanvas(0, param0, (byte) 90, 0);
        } catch (RuntimeException runtimeException) {
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) runtimeException), "ad.C(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final static void drawEntityShadows(byte param0) {
        int var4 = 0;
        WorldEntity var5 = null;
        int var6 = 0;
        RgbSprite stackIn_12_0 = null;
        RuntimeException decompiledCaughtException = null;
        RgbSprite var1 = null;
        RuntimeException var1_ref = null;
        int var2 = 0;
        int var3 = 0;
        var6 = HostileSpawn.field_I ? 1 : 0;
        try {
          for (var4 = 0; var4 < HuffmanDecoder.field_e; var4++) {
            var5 = GameMenuController.field_n[var4];
            if (var5.field_i != 4 &&
              24 != var5.field_i) {
              if (var5.field_b) {
                stackIn_12_0 = var5.getCurrentSprite(-28);
              } else {
                stackIn_12_0 = null;
              }
              var1 = stackIn_12_0;
              if (var1 != null) {
                var2 = var5.getScreenX((byte) 109);
                var3 = var5.getScreenY(-102);
                if (var2 >= -96 &&
                  -96 <= var3 &&
                  var2 <= 736 &&
                  576 >= var3) {
                  if (var5.field_i != 3) {
                    var3 -= 12;
                    var2 -= 12;
                  }
                  SpriteSheetAndRadialShading.applyRadialShading(var2 << 4, var3 << 4, 384, 128, EntityTypeAndRenderSupport.field_c);
                }
              }
            }
          }
          if (param0 != -118) {
            StartupCanvasAndEntityShadows.clearStaticReferences(-64);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1_ref = decompiledCaughtException;
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) var1_ref), "ad.D(" + param0 + ')');
        }
    }

    public static void clearStaticReferences(int param0) {
        field_b = null;
        field_d = null;
        if (param0 != -24221) {
          field_c = (String) null;
        }
        field_c = null;
    }

    private final static void clearDeclaredStaticReferences(int param0) {
        if (param0 != 95) {
          field_d = (String) null;
        }
    }

    static {
        field_c = null;
        field_d = "CONSOLE";
    }
}
