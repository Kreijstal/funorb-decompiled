/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class RasterBuffer {
    static String field_b;
    int field_f;
    java.awt.Image field_a;
    int[] field_d;
    static boolean field_c;
    int field_e;

    final void setAsRasterTarget(int param0) {
        if (param0 == -40) {
          SoftwareRasterizer.setRasterBuffer(this.field_d, this.field_e, this.field_f);
          return;
        }
        this.field_e = -67;
        SoftwareRasterizer.setRasterBuffer(this.field_d, this.field_e, this.field_f);
    }

    final static HighscoreTable requestHighscoreTable(int param0, int param1, int param2, int param3, byte param4) {
        HighscoreTable var5;
        int var6;
        int var7;
        HighscoreTable var8;
        HighscoreTable var5Lifetime1;
        var7 = OrbDefence.field_D ? 1 : 0;
        var5 = (HighscoreTable) (BufferedSocket.field_b.beginForward((byte) -106));
        while (var5 != null) {
          if (var5.field_o == param2) {
            return var5;
          }
          var5 = (HighscoreTable) (BufferedSocket.field_b.nextForward(853));
        }
        var8 = new HighscoreTable();
        var5Lifetime1 = var8;
        var8.field_o = param2;
        var6 = 102 / ((41 - param4) / 45);
        var5Lifetime1.field_m = param3;
        var5Lifetime1.field_n = param0;
        BufferedSocket.field_b.addLast(-92, var5Lifetime1);
        BitPacketBuffer.writeLeaderboardRequest(var5Lifetime1, param1, -38);
        return var5Lifetime1;
    }

    final static void notifyAppletResize(int param0, int param1) {
        try {
          Throwable decompiledCaughtException = null;
          Throwable var2 = null;
          try {
            if (param0 != 17489) {
              return;
            }
            JavaScriptBridge.callWithArguments(true, "resizing", new Object[]{new Integer(param1)}, AsyncUrlDownload.getActiveApplet((byte) -120));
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

    abstract void drawImage(int param0, int param1, java.awt.Graphics param2, boolean param3);

    public static void resetStaticState(byte param0) {
        field_b = null;
        if (param0 > -26) {
          field_c = true;
        }
    }

    final static void loadStartupLogoMeshesAndMaterials(ResourceArchive param0, int param1) {
        int var3 = 0;
        int var4 = 0;
        StartupMesh var5 = null;
        int[] var6 = null;
        int var7 = 0;
        BitPacketBuffer var8 = null;
        int var9 = 0;
        BitPacketBuffer var10 = null;
        RuntimeException stackIn_12_0 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        int var4Lifetime1;
        var7 = OrbDefence.field_D ? 1 : 0;
        try {
          var8 = new BitPacketBuffer(param0.getFileByName("", 1, "logo.fo3d"));
          var10 = var8;
          var3 = var10.readUnsignedByte((byte) 90);
          var10.beginBitAccess(9471);
          TilePathMinHeap.field_c = MidiNoteMask.readPackedMeshMaterials(12, var10);
          if (param1 != -237) {
            RasterBuffer.resetStaticState((byte) -39);
          }
          StartupMeshAndSettingsSupport.field_a = new StartupMesh[var3];
          StartupMeshesAndDisplayCapabilities.field_a = new int[var3][];
          for (var4 = 0; var3 > var4; var4++) {
            StartupMeshAndSettingsSupport.field_a[var4] = DefenceRun.readPackedAppletSettings(var8, 16);
          }
          var10.endBitAccess(param1 ^ -236);
          var9 = 0;
          var4Lifetime1 = var9;
          while (var3 > var9) {
            var5 = StartupMeshAndSettingsSupport.field_a[var9];
            var5.scaleVertices(3940, 6, 6, 6, 1);
            var5.computeMeshBoundsIfNeeded(2);
            var6 = new int[]{var5.field_d + var5.field_P >> 1, var5.field_J + var5.field_F >> 1, var5.field_v + var5.field_z >> 1};
            StartupMeshesAndDisplayCapabilities.field_a[var9] = var6;
            var5.translateVertices((byte) 7, -var6[1], -var6[2], -var6[0]);
            var9++;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_12_0 = var2;
          stackIn_12_1 = new StringBuilder().append("fh.I(");
          if (param0 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) stackIn_12_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',').append(param1).append(')').toString());
        }
    }

    abstract void initialize(int param0, int param1, int param2, java.awt.Component param3);

    final static void drawBenefitsButtonFrame(byte param0, int param1, boolean param2, int param3) {
        int var4 = 0;
        WidgetTheme.field_n.draw(param3, param1);
        if (param0 != 8) {
          ResourceArchive var5 = (ResourceArchive) null;
          RasterBuffer.loadStartupLogoMeshesAndMaterials((ResourceArchive) null, 88);
        }
        if (param2) {
          var4 = 2 * (GzipDecompressor.field_c % WidgetTheme.field_n.field_o);
          if (WidgetTheme.field_n.field_o <= var4) {
            var4 = -var4 + WidgetTheme.field_n.field_o + WidgetTheme.field_n.field_o;
          }
          if (10 > var4) {
            var4 = 10;
            LookupResponseEntry.drawClippedSpriteGlow(0, var4, 0, 80, param0 ^ -9, param3, 30, param1, WidgetTheme.field_n);
            return;
          }
          if (-40 + WidgetTheme.field_n.field_o < var4) {
            var4 = -40 + WidgetTheme.field_n.field_o;
            LookupResponseEntry.drawClippedSpriteGlow(0, var4, 0, 80, param0 ^ -9, param3, 30, param1, WidgetTheme.field_n);
            return;
          }
          LookupResponseEntry.drawClippedSpriteGlow(0, var4, 0, 80, param0 ^ -9, param3, 30, param1, WidgetTheme.field_n);
          return;
        }
    }

    final static RgbSprite[] loadBitmapSpriteFramesById(ResourceArchive param0, int param1, byte param2, int param3) {
        RuntimeException var4 = null;
        ResourceArchive var5 = null;
        Object stackIn_4_0 = null;
        RgbSprite[] stackIn_6_0 = null;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param2 > -74) {
            var5 = (ResourceArchive) null;
            RasterBuffer.loadBitmapSpriteFramesById((ResourceArchive) null, -76, (byte) -18, -119);
          }
          if (LoginPanel.decodeSpriteSheetFromArchive(-128, param3, param0, param1)) {
            stackIn_6_0 = SharedInterfaceResources.buildDecodedBitmapSprites(-127);
            return stackIn_6_0;
          }
          stackIn_4_0 = null;
          return (RgbSprite[]) (stackIn_4_0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_9_0 = var4;
          stackIn_9_1 = new StringBuilder().append("fh.G(");
          if (param0 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    static {
        field_b = "You are not currently logged in to the<nbsp>game.";
        field_c = true;
    }

    /* Full JVM integer arguments; original narrow signature preserved. */
    final static void drawBenefitsButtonFrameWithIntGuard(int param0, int param1, boolean param2, int param3) {
        int var4 = 0;
        WidgetTheme.field_n.draw(param3, param1);
        if (param0 != 8) {
          ResourceArchive var5 = (ResourceArchive) null;
          RasterBuffer.loadStartupLogoMeshesAndMaterials((ResourceArchive) null, 88);
        }
        if (param2) {
          var4 = 2 * (GzipDecompressor.field_c % WidgetTheme.field_n.field_o);
          if (WidgetTheme.field_n.field_o <= var4) {
            var4 = -var4 + WidgetTheme.field_n.field_o + WidgetTheme.field_n.field_o;
          }
          if (10 > var4) {
            var4 = 10;
            LookupResponseEntry.drawClippedSpriteGlow(0, var4, 0, 80, param0 ^ -9, param3, 30, param1, WidgetTheme.field_n);
            return;
          }
          if (-40 + WidgetTheme.field_n.field_o < var4) {
            var4 = -40 + WidgetTheme.field_n.field_o;
            LookupResponseEntry.drawClippedSpriteGlow(0, var4, 0, 80, param0 ^ -9, param3, 30, param1, WidgetTheme.field_n);
            return;
          }
          LookupResponseEntry.drawClippedSpriteGlow(0, var4, 0, 80, param0 ^ -9, param3, 30, param1, WidgetTheme.field_n);
          return;
        }
    }
}
