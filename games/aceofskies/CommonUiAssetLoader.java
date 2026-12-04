/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class CommonUiAssetLoader {
    static volatile int field_a;
    static String field_c;
    static int field_b;

    public static void clearUiAssetLoaderCaption(int param0) {
        field_c = null;
        if (param0 != 18567) {
          OpenGlRenderer var2 = (OpenGlRenderer) null;
          CommonUiAssetLoader.compileOpenGlShader((String) null, 109, true, (OpenGlRenderer) null);
        }
    }

    final static void drawHorizontalSpriteStrip(int param0, int param1, int param2, int param3, int param4, Sprite[] param5) {
        String stackIn_13_2 = null;
        int var12 = AceOfSkies.obfuscationControl ? 1 : 0;
        try {
          if (param5 != null &&
            param4 > 0) {
            int var6_int = param5[0].fullWidth;
            int var7 = param5[2].fullWidth;
            int var8 = param5[1].fullWidth;
            param5[0].drawTintedGray(param1, param3, param2);
            param5[2].drawTintedGray(param4 + (param1 - var7), param3, param2);
            SoftwareRasterizer.saveClip(VertexAttributeFormat.field_a);
            SoftwareRasterizer.intersectClip(var6_int + param1, param3, param4 + (param1 - var7), param5[1].fullHeight + param3);
            int var9 = param1 + var6_int;
            int var10 = -var7 + (param1 + param4);
            for (param1 = var9; param1 < var10; param1 = param1 + var8) {
              param5[1].drawTintedGray(param1, param3, param2);
            }
            int var11 = -92 / ((param0 + 40) / 54);
            SoftwareRasterizer.restoreClip(VertexAttributeFormat.field_a);
            return;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var6 = decompiledCaughtException;
          RuntimeException stackIn_12_0 = var6;
          StringBuilder stackIn_12_1 = new StringBuilder().append("kg.F(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',');
          if (param5 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_12_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(')').toString());
        }
    }

    final static void loadCommonInterfaceAssets(int param0, ResourceArchive param1, ResourceArchive param2, ResourceArchive param3) {
        int var13 = AceOfSkies.obfuscationControl ? 1 : 0;
        try {
          ArchiveProvider.field_c = MouseWheelInput.loadRgbSpriteFramesByName((byte) 3, param1, "commonui", "frame_top");
          HighscoreQuery.field_k = MouseWheelInput.loadRgbSpriteFramesByName((byte) 3, param1, "commonui", "frame_bottom");
          TaggedUiOptionAndLogoState.field_b = OpenGlAnimatedDepthTextureEffect.loadFirstSpriteByName(param1, "jagex_logo_grey", "commonui", 1);
          HardwareAnimatedVolumeEffect.field_i = MouseWheelInput.loadRgbSpriteFramesByName((byte) 3, param1, "commonui", "button");
          LoginIdentifierKind.field_c = OpenGlAffineTransform.loadSpriteGroupByName("validation", "commonui", 1, param1);
          CommonUiArchiveAndFontState.field_c = (BitmapFont) ((Object) OpenGlTextureCombineMode.loadBitmapFontByName(param3, -119, param1, "arezzo12", "commonui"));
          DialogFontAndRenderState.field_b = (BitmapFont) ((Object) OpenGlTextureCombineMode.loadBitmapFontByName(param3, -104, param1, "arezzo14", "commonui"));
          AccountDialogInputState.field_c = (BitmapFont) ((Object) OpenGlTextureCombineMode.loadBitmapFontByName(param3, param0 ^ -112, param1, "arezzo14bold", "commonui"));
          Sprite var17 = new Sprite(param2.getFileByName("button.gif", (byte) -71, ""), (java.awt.Component) ((Object) OpenGlFoamWaterReflectionEffect.field_f));
          LoginIdentifierInput.loadNamedIndexedSprite(param1, "commonui", "dropdown", param0 - 116);
          IndexedSprite[] var5 = LoginCaptionsAndSpriteLoader.loadIndexedSpriteFramesByName(param1, "commonui", (byte) -86, "screen_options");
          MenuInputState.field_i = new IndexedSprite[param0];
          DiskCacheWorker.field_e = new IndexedSprite[4];
          FramedTextFieldPainter.field_o = new IndexedSprite[4];
          IndexedSprite[][] var6 = new IndexedSprite[][]{FramedTextFieldPainter.field_o, DiskCacheWorker.field_e, MenuInputState.field_i};
          int[][] var19 = new int[4][];
          int[][] var16 = var19;
          int[][] var7 = var16;
          var7[0] = var5[0].palette;
          for (int var8 = 1; var8 < var19.length; var8++) {
            var7[var8] = (int[]) ((Object) var19[0].clone());
          }
          int var8Lifetime1 = var5[0].indices[0];
          var19[2][var8Lifetime1] = 16777215;
          var19[1][var8Lifetime1] = 2394342;
          var19[3][var8Lifetime1] = 4767999;
          for (int var9 = 0; var9 < 3; var9++) {
            IndexedSprite[] var14 = var6[var9];
            IndexedSprite[] var10 = var14;
            for (int var11_int = 0; var11_int < var14.length; var11_int++) {
              var14[var11_int] = ClientException.copyIndexedSpriteWithPalette(15810, var5[var9], var19[var11_int]);
            }
          }
          int var9Lifetime1 = var17.height;
          FixedCapacityNodeCache.pushSoftwareRasterState((byte) -92);
          var17.makeRasterTarget();
          SoftwareRasterizer.grayscaleRectangle(0, 0, SoftwareRasterizer.stride, SoftwareRasterizer.framebufferHeight);
          Sprite var15 = new Sprite(var9Lifetime1, var9Lifetime1);
          Sprite var18 = var15;
          var18.makeRasterTarget();
          var17.drawOpaque(0, 0);
          Sprite var11 = new Sprite(var9Lifetime1, var9Lifetime1);
          var11.makeRasterTarget();
          var17.drawOpaque(var9Lifetime1 - var17.width, 0);
          Sprite var12 = new Sprite(-(var9Lifetime1 * 2) + var17.width, var9Lifetime1);
          var12.makeRasterTarget();
          var17.drawOpaque(-var9Lifetime1, 0);
          FramedTextFieldPainter.popSoftwareRasterState(param0 + 2761);
          HardwareAnimatedVolumeEffect.field_i = new Sprite[]{var15, var12, var11};
        } catch (RuntimeException runtimeException) {
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "kg.D(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + (param2 != null ? "{...}" : "null") + ',' + (param3 != null ? "{...}" : "null") + ')');
        }
    }

    final static void updateStartupLogoPieceTransform(int param0, int param1) {
        int var6 = AceOfSkies.obfuscationControl ? 1 : 0;
        int var2 = param0;
        int var3 = SoftwareRendererThreadContext.field_c;
        if (!(var3 >= 5)) {
          var2 = var3 * (var3 * 8192) / 1100;
        } else if (var3 < 105) {
          var2 = (-40960 + var3 * 16384) / 220;
        } else if (var3 < 120) {
          var3 = -var3 + 120;
          var2 = 8192 - var3 * var3 * 8192 / 3300;
        }
        int var4 = 1;
        int var5 = 0;
        if (param1 == 3) {
          var4 = -1;
        }
        if (param1 == 1) {
          var5 = 1;
        }
        if (param1 == 4) {
          var4 = 1;
          var5 = 1;
        }
        if (5 == param1) {
          var4 = -1;
          var5 = 1;
        }
        if (param1 == 6) {
          var4 = 1;
          var5 = -1;
        }
        if (7 == param1 ||
          param1 == 8) {
          var5 = -1;
          var4 = -1;
        }
        if (param1 == 11) {
          var4 = -1;
        }
        if (param1 == 12) {
          var4 = -1;
          var5 = -1;
        }
        if (param1 == 13) {
          var5 = -1;
          var4 = 1;
        }
        if (14 == param1) {
          var5 = 1;
          var4 = -1;
        }
        if (param1 == 15) {
          var5 = 1;
          var4 = 1;
        }
        PacketBuffer.field_k = FixedPointOrientationSupport.buildFixedPointRotationTransform(var5 * var2, -19, var4 * var2);
    }

    final static OpenGlRendererShader compileOpenGlShader(String param0, int param1, boolean param2, OpenGlRenderer param3) {
        String stackIn_18_2 = null;
        String stackIn_21_2 = null;
        try {
          if (!param2) {
            field_a = 32;
          }
          long var4_long = jaggl.OpenGL.glCreateShaderObjectARB(param1);
          jaggl.OpenGL.glShaderSourceARB(var4_long, param0);
          jaggl.OpenGL.glCompileShaderARB(var4_long);
          jaggl.OpenGL.glGetObjectParameterivARB(var4_long, 35713, OpenGlRenderer.field_m, 0);
          if (0 == OpenGlRenderer.field_m[0]) {
            if (0 == OpenGlRenderer.field_m[0]) {
              System.out.println("Shader compile failed:");
            }
            jaggl.OpenGL.glGetObjectParameterivARB(var4_long, 35716, OpenGlRenderer.field_m, 1);
            if (OpenGlRenderer.field_m[1] > 1) {
              byte[] var10 = new byte[OpenGlRenderer.field_m[1]];
              jaggl.OpenGL.glGetInfoLogARB(var4_long, OpenGlRenderer.field_m[1], OpenGlRenderer.field_m, 0, var10, 0);
              System.out.println(new String(var10));
            }
            if (OpenGlRenderer.field_m[0] == 0) {
              jaggl.OpenGL.glDeleteObjectARB(var4_long);
              Object stackIn_12_0 = null;
              return (OpenGlRendererShader) (stackIn_12_0);
            }
          }
          OpenGlRendererShader stackIn_14_0 = new OpenGlRendererShader(param3, var4_long, param1);
          return stackIn_14_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var4 = decompiledCaughtException;
          RuntimeException stackIn_17_0 = var4;
          StringBuilder stackIn_17_1 = new StringBuilder().append("kg.C(");
          if (param0 == null) {
            stackIn_18_2 = "null";
          } else {
            stackIn_18_2 = "{...}";
          }
          StringBuilder stackIn_20_1 = ((StringBuilder) (Object) stackIn_17_1).append(stackIn_18_2).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_21_2 = "null";
          } else {
            stackIn_21_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_17_0), ((StringBuilder) (Object) stackIn_20_1).append(stackIn_21_2).append(')').toString());
        }
    }

    final static ContactListEntry findIgnoredContactByName(String param0, byte param1) {
        String stackIn_24_2 = null;
        int var5 = AceOfSkies.obfuscationControl ? 1 : 0;
        try {
          if (null == RasterBuffer.field_a) {
            return null;
          }
          if (param0 == null) {
            return null;
          }
          if (param0.length() == 0) {
            return null;
          }
          CharSequence var6 = (CharSequence) ((Object) param0);
          String var2 = RendererContextState.normalizePlayerName(param1 ^ 64, var6);
          if (var2 == null) {
            return null;
          }
          ContactListEntry var3 = (ContactListEntry) (RasterBuffer.field_a.firstWithKey(124, (long)var2.hashCode()));
          if (param1 != 61) {
            ContactListEntry stackIn_13_0 = (ContactListEntry) null;
            return stackIn_13_0;
          }
          while (true) {
            if (var3 == null) {
              return null;
            }
            CharSequence var7 = (CharSequence) ((Object) var3.field_I);
            String var4 = RendererContextState.normalizePlayerName(param1 + 63, var7);
            if (!var4.equals(var2)) {
              var3 = (ContactListEntry) (RasterBuffer.field_a.nextWithLookupKey(false));
              continue;
            }
            break;
          }
          ContactListEntry stackIn_18_0 = var3;
          return stackIn_18_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var2_ref = decompiledCaughtException;
          RuntimeException stackIn_23_0 = var2_ref;
          StringBuilder stackIn_23_1 = new StringBuilder().append("kg.B(");
          if (param0 == null) {
            stackIn_24_2 = "null";
          } else {
            stackIn_24_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_23_0), ((StringBuilder) (Object) stackIn_23_1).append(stackIn_24_2).append(',').append(param1).append(')').toString());
        }
    }

    static {
        field_a = 0;
        field_c = "GAME PAUSED";
        field_b = -1;
    }
}
