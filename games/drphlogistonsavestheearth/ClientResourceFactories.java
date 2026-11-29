/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ClientResourceFactories {
    static IndexedSprite[] field_d;
    static AsyncUrlDownload field_e;
    static RgbSprite field_b;
    static IndexedSprite field_c;
    static IndexedSprite[] field_a;
    static int[] field_g;
    static int field_f;

    final static ResourceArchive createGameArchive(int param0, int param1) {
        if (param0 != 3) {
          return (ResourceArchive) null;
        }
        return AwtRasterBuffer.openCachedResourceArchive(true, param1, false, false, true, 1);
    }

    final static AwtRasterBuffer createComponentRasterBuffer(byte param0, int param1, java.awt.Component param2, int param3) {
        try {
          Class var4 = null;
          Throwable var4_ref = null;
          RuntimeException var4_ref2 = null;
          AwtRasterBuffer var5 = null;
          ImageProducerRasterBuffer var5_ref = null;
          int var6 = 0;
          AwtRasterBuffer stackIn_1_0 = null;
          ImageProducerRasterBuffer stackIn_3_0 = null;
          RuntimeException stackIn_6_0 = null;
          StringBuilder stackIn_6_1 = null;
          String stackIn_7_2 = null;
          Throwable decompiledCaughtException = null;
          try {
            try {
              var6 = -16 / ((param0 - 42) / 58);
              var4 = Class.forName("BufferedImageRasterBuffer");
              var5 = (AwtRasterBuffer) (var4.newInstance());
              var5.initialize(param1, param3, (byte) -49, param2);
              stackIn_1_0 = var5;
              return stackIn_1_0;
            } catch (java.lang.Throwable decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var4_ref = decompiledCaughtException;
              var5_ref = new ImageProducerRasterBuffer();
              ((AwtRasterBuffer) ((Object) var5_ref)).initialize(param1, param3, (byte) -35, param2);
              stackIn_3_0 = var5_ref;
              return (AwtRasterBuffer) ((Object) stackIn_3_0);
            }
          } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            var4_ref2 = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_6_0 = var4_ref2;
            stackIn_6_1 = new StringBuilder().append("al.F(").append(param0).append(',').append(param1).append(',');
            if (param2 == null) {
              stackIn_7_2 = "null";
            } else {
              stackIn_7_2 = "{...}";
            }
            throw TextButtonPainter.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param3).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    public static void clearStaticReferences(boolean param0) {
        field_d = null;
        if (param0) {
          field_e = (AsyncUrlDownload) null;
        }
        field_a = null;
        field_g = null;
        field_e = null;
        field_c = null;
        field_b = null;
    }

    final static void refreshStoryMenuOptions(byte param0) {
        int var1 = 2 != LevelProjectile.field_b ? 24 : 23;
        GameMenuLayout.field_j[3] = new int[]{6, var1};
        int var2 = ClientFrameQueues.field_a[3].field_e.field_f;
        ClientFrameQueues.field_a[3] = new GameMenuPage(3);
        if (param0 >= -24) {
          field_f = 16;
        }
        ClientFrameQueues.field_a[3].field_e.field_f = var2;
    }

    final static String formatInboundPacketDiagnostic(int param0) {
        int var2 = 0;
        String var1;
        int var3;
        int var4;
        int var5;
        String var6;
        String var7;
        String var8;
        var5 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        var6 = "(" + DefaultTextWidgetRenderer.field_q + " " + BranchingArcEffect.field_l + " " + RasterStateSnapshot.field_h + ") " + StartupProgressPainter.field_b;
        var1 = var6;
        if (param0 > -43) {
          field_d = (IndexedSprite[]) null;
        }
        if (LevelProjectile.field_C > 0) {
          var1 = var6 + ":";
          for (var2 = 0; var2 < LevelProjectile.field_C; var2++) {
            var7 = var1 + ' ';
            var3 = LabeledWidgetContainer.field_N.payload[var2] & 255;
            var4 = var3 >> 4;
            if (var4 < 10) {
              var4 += 48;
            } else {
              var4 += 55;
            }
            var3 = var3 & 15;
            var8 = var7 + (char)var4;
            if (var3 >= 10) {
              var3 += 55;
            } else {
              var3 += 48;
            }
            var1 = var8 + (char)var3;
          }
        }
        return var1;
    }

    final static void openSupportPage(java.applet.Applet param0, int param1) {
        try {
          java.net.URL var2 = null;
          RuntimeException stackIn_8_0 = null;
          StringBuilder stackIn_8_1 = null;
          String stackIn_9_2 = null;
          Throwable decompiledCaughtException = null;
          Exception var2_ref = null;
          RuntimeException var2_ref2 = null;
          try {
            if (param1 < 56) {
              return;
            }
            try {
              var2 = new java.net.URL(param0.getCodeBase(), "tosupport.ws");
              param0.getAppletContext().showDocument(CommonInterfaceResources.applyAppletContextToNavigationUrl(var2, param0, 4767999), "_top");
            } catch (java.lang.Exception decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var2_ref = (Exception) (Object) decompiledCaughtException;
              var2_ref.printStackTrace();
            }
            return;
          } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            var2_ref2 = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_8_0 = var2_ref2;
            stackIn_8_1 = new StringBuilder().append("al.C(");
            if (param0 == null) {
              stackIn_9_2 = "null";
            } else {
              stackIn_9_2 = "{...}";
            }
            throw TextButtonPainter.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param1).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    static {
        field_a = new IndexedSprite[4];
        field_g = new int[20];
    }
}
