/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ClientPresentationSupport {
    static int[] field_a;

    final static void drawWrappedPointerTooltip(boolean param0, BitmapFont param1, int param2, String param3, int param4, int param5) {
        int var11 = 0;
        RuntimeException stackIn_23_0 = null;
        StringBuilder stackIn_23_1 = null;
        String stackIn_24_2 = null;
        StringBuilder stackIn_26_1 = null;
        String stackIn_27_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var6_int = 0;
        RuntimeException var6 = null;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var12 = 0;
        int var13 = 0;
        MeshGeometry var14 = null;
        int var8Lifetime1;
        int var9Lifetime1;
        var13 = Torquing.field_u;
        try {
          var6_int = param1.stringWidth(param3);
          var7 = param1.field_t + param1.field_x;
          if (param0) {
            var14 = (MeshGeometry) null;
            ClientPresentationSupport.appendHiddenMeshFace((MeshGeometry) null, 115);
          }
          var8 = 1;
          if (param4 < var6_int) {
            var9 = var6_int / param4;
            if (TooltipPanel.field_q == null) {
              TooltipPanel.field_q = new String[16];
            }
            var10 = param4 + (var6_int % param4 + var9 - 1) / var9 * 2;
            var8Lifetime1 = param1.wrapText(param3, new int[]{var10}, TooltipPanel.field_q);
            var7 = var7 * var8Lifetime1;
            var6_int = 0;
            for (var11 = 0; var11 < var8Lifetime1; var11++) {
              var12 = param1.stringWidth(TooltipPanel.field_q[var11]);
              if (var12 > var6_int) {
                var6_int = var12;
              }
            }
          }
          var9Lifetime1 = SpriteSampleTextureOperation.field_w;
          if (SoftwareRasterizer.field_j < 6 + var9Lifetime1 + var6_int) {
            var9Lifetime1 = SoftwareRasterizer.field_j - var6_int - 6;
          }
          var10 = 32 - param1.field_s + RandomAccessCacheFile.field_h;
          if (var7 + var10 + 6 > SoftwareRasterizer.field_d) {
            var10 = RandomAccessCacheFile.field_h + (-var7 - 6);
          }
          SoftwareRasterizer.drawRectangleOutline(var9Lifetime1, var10, 6 + var6_int, 6 + var7, param2);
          SoftwareRasterizer.fillRectangle(var9Lifetime1 + 1, 1 + var10, var6_int + 4, var7 + 4, param5);
          param1.drawParagraph(param3, 3 + var9Lifetime1, 3 + var10, var6_int, var7, param2, -1, 0, 0, param1.field_x + param1.field_t);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_23_0 = var6;
          stackIn_23_1 = new StringBuilder().append("ji.A(").append(param0).append(',');
          if (param1 == null) {
            stackIn_24_2 = "null";
          } else {
            stackIn_24_2 = "{...}";
          }
          stackIn_26_1 = ((StringBuilder) (Object) stackIn_23_1).append(stackIn_24_2).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_27_2 = "null";
          } else {
            stackIn_27_2 = "{...}";
          }
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) stackIn_23_0), ((StringBuilder) (Object) stackIn_26_1).append(stackIn_27_2).append(',').append(param4).append(',').append(param5).append(')').toString());
        }
    }

    final static LoginMethod[] getLoginFormOptions(int param0) {
        if (param0 != 21169) {
          ClientPresentationSupport.fillClippedBorderedRectangle(62, 89, 53, 27, -116, 49, 64, -111);
        }
        return new LoginMethod[]{RangeRemapTextureOperation.field_u, IntArrayReadRequest.field_l, StartupLogoRenderer.field_c};
    }

    final static void appendHiddenMeshFace(MeshGeometry param0, int param1) {
        int var2_int = 0;
        int[] var28 = null;
        int[] var18 = null;
        int[] var3_ref_int__ = null;
        int[] var29 = null;
        int[] var19 = null;
        int[] var11 = null;
        int[] var4 = null;
        int[] var30 = null;
        int[] var20 = null;
        int[] var12 = null;
        int[] var5 = null;
        int var3 = 0;
        int[] var31 = null;
        int[] var21 = null;
        int[] var13 = null;
        int[] var32 = null;
        int[] var22 = null;
        int[] var14 = null;
        int[] var33 = null;
        int[] var23 = null;
        int[] var6 = null;
        short[] var37 = null;
        short[] var27 = null;
        short[] var7 = null;
        byte[] var34 = null;
        byte[] var24 = null;
        byte[] var15 = null;
        byte[] var35 = null;
        byte[] var25 = null;
        byte[] var16 = null;
        int var9 = 0;
        short[] var36 = null;
        short[] var26 = null;
        short[] var17 = null;
        short[] var8_array = null;
        byte[] var8 = null;
        int var10 = Torquing.field_u;
        int[] var4Lifetime1;
        int[] var5Lifetime1;
        byte[] var8Lifetime1;
        int var2_intLifetime1;
        try {
          var2_int = param0.field_f + 1;
          var28 = new int[var2_int];
          var18 = var28;
          var3_ref_int__ = var18;
          var29 = new int[var2_int];
          var19 = var29;
          var11 = var19;
          var4 = var11;
          var30 = new int[var2_int];
          var20 = var30;
          var12 = var20;
          var5 = var12;
          ArrayBlockSupport.copyIntRange(param0.field_M, 0, var28, 0, param0.field_f);
          ArrayBlockSupport.copyIntRange(param0.field_B, 0, var29, 0, param0.field_f);
          ArrayBlockSupport.copyIntRange(param0.field_E, 0, var30, 0, param0.field_f);
          param0.field_B = var11;
          param0.field_E = var12;
          param0.field_f = param0.field_f + 1;
          param0.field_M = var3_ref_int__;
          var2_intLifetime1 = param0.faceCount;
          var3 = var2_intLifetime1 + 1;
          var31 = new int[var3];
          var21 = var31;
          var13 = var21;
          var4Lifetime1 = var13;
          var32 = new int[var3];
          var22 = var32;
          var14 = var22;
          var5Lifetime1 = var14;
          var33 = new int[var3];
          var23 = var33;
          var6 = var23;
          ArrayBlockSupport.copyIntRange(param0.faceVertexA, 0, var31, 0, var2_intLifetime1);
          var37 = new short[var3];
          var27 = var37;
          var7 = var27;
          ArrayBlockSupport.copyIntRange(param0.faceVertexB, 0, var32, 0, var2_intLifetime1);
          ArrayBlockSupport.copyIntRange(param0.faceVertexC, 0, var33, 0, var2_intLifetime1);
          if (null != param0.field_j) {
            var34 = new byte[var3];
            var24 = var34;
            var15 = var24;
            var8 = var15;
            ArrayBlockSupport.copyByteRange(param0.field_j, 0, var34, 0, var2_intLifetime1);
            param0.field_j = var15;
          }
          if (param0.field_D != null) {
            var35 = new byte[var3];
            var25 = var35;
            var16 = var25;
            var8Lifetime1 = var16;
            ArrayBlockSupport.copyByteRange(param0.field_D, 0, var35, 0, var2_intLifetime1);
            param0.field_D = var16;
          }
          if (param0.field_A == null) {
            var8_array = new short[var3];
            for (var9 = 0; var3 - 1 > var9; var9++) {
              var8_array[var9] = (short)-1;
            }
            param0.field_A = var8_array;
          } else {
            var36 = new short[var3];
            var26 = var36;
            var17 = var26;
            ArrayBlockSupport.copy(param0.field_A, 0, var36, 0, var2_intLifetime1);
            param0.field_A = var17;
          }
          ArrayBlockSupport.copy(param0.field_m, 0, var37, 0, var2_intLifetime1);
          param0.faceVertexC = var6;
          param0.faceVertexA = var4Lifetime1;
          param0.field_m = var7;
          param0.faceVertexB = var5Lifetime1;
          var6[param0.faceCount] = param0.field_f + param1;
          var5Lifetime1[param0.faceCount] = param0.field_f + param1;
          var4Lifetime1[param0.faceCount] = param0.field_f + param1;
          param0.field_A[param0.faceCount] = (short)-32768;
          param0.faceCount = param0.faceCount + 1;
        } catch (RuntimeException runtimeException) {
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) runtimeException), "ji.E(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    public static void clearStaticReferences(int param0) {
        field_a = null;
        int var1 = 24 / ((param0 + 45) / 42);
    }

    final static void drawStartupProgressFrame(byte param0, java.awt.Canvas param1) {
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        try {
          if (11 == CachedTextureProvider.field_i) {
            ChatFilterCounts.onReconnectFrame((byte) 105);
          }
          SocketJs5Transport.updateLoadingProgressDialog(DraggableWidgetContainer.field_E, (byte) -98, MenuScreen.field_g, OutlinedBitmapFontFactory.field_b);
          ChecksummedPayloadRequest.drawRasterToCanvas(param1, 0, 0, 122);
          if (param0 != -99) {
            field_a = (int[]) null;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_7_0 = var2;
          stackIn_7_1 = new StringBuilder().append("ji.D(").append(param0).append(',');
          if (param1 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(')').toString());
        }
    }

    final static void fillClippedBorderedRectangle(int param0, int param1, int param2, int param3, int param4, int param5, int param6, int param7) {
        int var17 = 0;
        int var8_int = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        int var14 = 0;
        int var15 = 0;
        int var16 = 0;
        int var19 = 0;
        int[] var23 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var8 = null;
        int var16Lifetime1;
        int var16Lifetime2;
        var19 = Torquing.field_u;
        try {
          var12 = ModalDialogHost.clampInt(LevelCompletionUpdate.field_p, Bzip2State.field_q, param6, 103);
          var13 = ModalDialogHost.clampInt(LevelCompletionUpdate.field_p, Bzip2State.field_q, param3, 81);
          var14 = ModalDialogHost.clampInt(VoronoiTextureOperation.field_z, RasterBuffer.field_e, param0, 73);
          var15 = ModalDialogHost.clampInt(VoronoiTextureOperation.field_z, RasterBuffer.field_e, param2, 113);
          var8_int = ModalDialogHost.clampInt(LevelCompletionUpdate.field_p, Bzip2State.field_q, param6 + param7, 103);
          var9 = ModalDialogHost.clampInt(LevelCompletionUpdate.field_p, Bzip2State.field_q, param3 - param7, 111);
          for (var16 = var12; var8_int > var16; var16++) {
            IndexedSpriteLayer.fillShapeSpan(var14, (byte) -111, param1, ShapeRasterState.field_a[var16], var15);
          }
          for (var16Lifetime1 = var13; var9 < var16Lifetime1; var16Lifetime1--) {
            IndexedSpriteLayer.fillShapeSpan(var14, (byte) -108, param1, ShapeRasterState.field_a[var16Lifetime1], var15);
          }
          var10 = ModalDialogHost.clampInt(VoronoiTextureOperation.field_z, RasterBuffer.field_e, param0 + param7, 126);
          var11 = ModalDialogHost.clampInt(VoronoiTextureOperation.field_z, RasterBuffer.field_e, -param7 + param2, 76);
          var16Lifetime2 = -88 / ((39 - param5) / 39);
          for (var17 = var8_int; var17 <= var9; var17++) {
            var23 = ShapeRasterState.field_a[var17];
            IndexedSpriteLayer.fillShapeSpan(var14, (byte) -98, param1, var23, var10);
            IndexedSpriteLayer.fillShapeSpan(var10, (byte) 56, param4, var23, var11);
            IndexedSpriteLayer.fillShapeSpan(var11, (byte) 66, param1, var23, var15);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var8 = decompiledCaughtException;
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) var8), "ji.F(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ',' + param6 + ',' + param7 + ')');
        }
    }

    final static AccountServiceResult pollAccountCreationResult(boolean param0) {
        if (RankingRequestQueue.field_a == MonochromeRowCache.field_h) {
          throw new IllegalStateException();
        }
        if (param0) {
          return (AccountServiceResult) null;
        }
        if (HighscoreRetrySupport.field_c != RankingRequestQueue.field_a) {
          return null;
        }
        RankingRequestQueue.field_a = MonochromeRowCache.field_h;
        return FullscreenOverlayInput.field_b;
    }

    static {
    }
}
