/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class BlastDebrisModel extends LevelRenderable {
    private int field_k;
    private int field_l;
    private int[] field_m;
    static String[] field_i;
    static String field_n;
    private int field_g;
    static int field_j;
    static String field_p;
    private ModelAnimationPlayer field_f;
    private int field_h;
    static Archive field_o;

    final void drawRenderable(boolean param0, int[] param1, boolean param2, boolean param3) {
        if (param0) {
          return;
        }
        try {
          this.drawWithFaceAlpha(-30, param1, param2, (byte[]) null, param3);
        } catch (RuntimeException runtimeException) {
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) runtimeException), "hi.K(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + param3 + ')');
        }
    }

    final static void drawClippedCubicCurve(int param0, int param1, int param2, int param3, int param4, int param5, int param6, int param7, int param8, int param9) {
        int var10 = 0;
        int var10Lifetime1;
        int var10Lifetime2;
        int var10Lifetime3;
        int var10Lifetime4;
        int var10Lifetime5;
        int var10Lifetime6;
        int var10Lifetime7;
        int var10Lifetime8;
        int var10Lifetime9;
        int var10Lifetime10;
        int var10Lifetime11;
        int var10Lifetime12;
        int var10Lifetime13;
        int var10Lifetime14;
        int var10Lifetime15;
        int var10Lifetime16;
        if (param7 < CanvasInputAndMusicPatchSupport.field_e) {
          ValidationStatusIcon.drawCubicBezierCurve(param2, param7, (byte) 67, param0, param8, param6, param5, param4, param9, param3);
          var10 = 14 / ((param1 - 11) / 40);
          return;
        }
        if (param7 > BitAndTextureDimensions.field_a) {
          ValidationStatusIcon.drawCubicBezierCurve(param2, param7, (byte) 67, param0, param8, param6, param5, param4, param9, param3);
          var10Lifetime1 = 14 / ((param1 - 11) / 40);
          return;
        }
        if (param8 < CanvasInputAndMusicPatchSupport.field_e) {
          ValidationStatusIcon.drawCubicBezierCurve(param2, param7, (byte) 67, param0, param8, param6, param5, param4, param9, param3);
          var10Lifetime2 = 14 / ((param1 - 11) / 40);
          return;
        }
        if (BitAndTextureDimensions.field_a < param8) {
          ValidationStatusIcon.drawCubicBezierCurve(param2, param7, (byte) 67, param0, param8, param6, param5, param4, param9, param3);
          var10Lifetime3 = 14 / ((param1 - 11) / 40);
          return;
        }
        if (CanvasInputAndMusicPatchSupport.field_e > param2) {
          ValidationStatusIcon.drawCubicBezierCurve(param2, param7, (byte) 67, param0, param8, param6, param5, param4, param9, param3);
          var10Lifetime4 = 14 / ((param1 - 11) / 40);
          return;
        }
        if (BitAndTextureDimensions.field_a < param2) {
          ValidationStatusIcon.drawCubicBezierCurve(param2, param7, (byte) 67, param0, param8, param6, param5, param4, param9, param3);
          var10Lifetime5 = 14 / ((param1 - 11) / 40);
          return;
        }
        if (param3 < CanvasInputAndMusicPatchSupport.field_e) {
          ValidationStatusIcon.drawCubicBezierCurve(param2, param7, (byte) 67, param0, param8, param6, param5, param4, param9, param3);
          var10Lifetime6 = 14 / ((param1 - 11) / 40);
          return;
        }
        if (param3 > BitAndTextureDimensions.field_a) {
          ValidationStatusIcon.drawCubicBezierCurve(param2, param7, (byte) 67, param0, param8, param6, param5, param4, param9, param3);
          var10Lifetime7 = 14 / ((param1 - 11) / 40);
          return;
        }
        if (param6 < LobbyStyleAndMessageResources.field_e) {
          ValidationStatusIcon.drawCubicBezierCurve(param2, param7, (byte) 67, param0, param8, param6, param5, param4, param9, param3);
          var10Lifetime8 = 14 / ((param1 - 11) / 40);
          return;
        }
        if (WidgetContainer.field_D < param6) {
          ValidationStatusIcon.drawCubicBezierCurve(param2, param7, (byte) 67, param0, param8, param6, param5, param4, param9, param3);
          var10Lifetime9 = 14 / ((param1 - 11) / 40);
          return;
        }
        if (param5 < LobbyStyleAndMessageResources.field_e) {
          ValidationStatusIcon.drawCubicBezierCurve(param2, param7, (byte) 67, param0, param8, param6, param5, param4, param9, param3);
          var10Lifetime10 = 14 / ((param1 - 11) / 40);
          return;
        }
        if (WidgetContainer.field_D < param5) {
          ValidationStatusIcon.drawCubicBezierCurve(param2, param7, (byte) 67, param0, param8, param6, param5, param4, param9, param3);
          var10Lifetime11 = 14 / ((param1 - 11) / 40);
          return;
        }
        if (param0 < LobbyStyleAndMessageResources.field_e) {
          ValidationStatusIcon.drawCubicBezierCurve(param2, param7, (byte) 67, param0, param8, param6, param5, param4, param9, param3);
          var10Lifetime12 = 14 / ((param1 - 11) / 40);
          return;
        }
        if (param0 > WidgetContainer.field_D) {
          ValidationStatusIcon.drawCubicBezierCurve(param2, param7, (byte) 67, param0, param8, param6, param5, param4, param9, param3);
          var10Lifetime13 = 14 / ((param1 - 11) / 40);
          return;
        }
        if (param4 < LobbyStyleAndMessageResources.field_e) {
          ValidationStatusIcon.drawCubicBezierCurve(param2, param7, (byte) 67, param0, param8, param6, param5, param4, param9, param3);
          var10Lifetime14 = 14 / ((param1 - 11) / 40);
          return;
        }
        if (param4 <= WidgetContainer.field_D) {
          ByteArrayPoolSupport.drawUnclippedCubicBezier(param2, param8, param0, param4, param6, param5, param3, (byte) 96, param7, param9);
          var10Lifetime15 = 14 / ((param1 - 11) / 40);
          return;
        }
        ValidationStatusIcon.drawCubicBezierCurve(param2, param7, (byte) 67, param0, param8, param6, param5, param4, param9, param3);
        var10Lifetime16 = 14 / ((param1 - 11) / 40);
    }

    final static void preloadLogoVorbisAudio(Archive param0, int param1) {
        VorbisSample var2 = null;
        VorbisSample.decodeSetup(param0.getFileByName("headers.packvorbis", "", 0));
        if (param1 <= 2) {
          return;
        }
        try {
          var2 = VorbisSample.loadByName(param0, "jagex logo2.packvorbis", "");
          var2.decodeAllToPcm();
        } catch (RuntimeException runtimeException) {
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) runtimeException), "hi.C(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final void setDebrisModelAndPosition(int param0, int param1, int param2, int param3, int param4, ModelAnimationPlayer param5) {
        try {
          this.field_l = param0;
          this.field_f = param5;
          if (param4 >= -68) {
            byte[] var8 = (byte[]) null;
            this.drawWithFaceAlpha(-85, (int[]) null, false, (byte[]) null, true);
          }
          this.field_g = param2;
          this.field_k = param3;
          this.field_h = param1;
        } catch (RuntimeException runtimeException) {
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) runtimeException), "hi.H(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ',' + (param5 != null ? "{...}" : "null") + ')');
        }
    }

    final static boolean isValidPlayerName(byte param0, CharSequence param1) {
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        RuntimeException stackIn_14_0 = null;
        StringBuilder stackIn_14_1 = null;
        String stackIn_15_2 = null;
        RuntimeException decompiledCaughtException = null;
        var4 = Vertigo2.field_L ? 1 : 0;
        try {
          if (!ColorGradientTextureFilter.isValidAccountName(param1, 0, true)) {
            return false;
          }
          var2_int = 0;
          while (true) {
            if (param1.length() <= var2_int) {
              var3 = 84 % ((param0 - 68) / 44);
              return true;
            }
            if (FullscreenAndNameEntrySupport.isAllowedPlayerNameCharacter((byte) 64, param1.charAt(var2_int))) {
              var2_int++;
              continue;
            }
            break;
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_14_0 = var2;
          stackIn_14_1 = new StringBuilder().append("hi.G(").append(param0).append(',');
          if (param1 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_14_0), ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(')').toString());
        }
    }

    final static UiPanel getIgnoreListContent(int param0) {
        int var1 = -25 / ((param0 + 54) / 34);
        return RadialSelectorWidget.field_O.field_Mb;
    }

    public static void resetStaticState(byte param0) {
        field_p = null;
        if (param0 <= -47) {
          field_n = null;
          field_i = null;
          field_o = null;
          return;
        }
        field_j = -98;
        field_n = null;
        field_i = null;
        field_o = null;
    }

    final static boolean isReconnectLoginActive(byte param0) {
        if (param0 != 6) {
          return false;
        }
        return ArchiveNetworkClient.field_e;
    }

    final void checkDebrisTickGuard(byte param0) {
        int var2 = 28 % ((param0 - 14) / 58);
    }

    final int getRenderHeight(int param0) {
        if (param0 != 5) {
          ModelAnimationPlayer var3 = (ModelAnimationPlayer) null;
          this.setDebrisModelAndPosition(-119, -50, -88, -70, 76, (ModelAnimationPlayer) null);
          return 0;
        }
        return 0;
    }

    final int getRenderDepthKey(byte param0, int param1, int param2, int param3) {
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        if (param0 <= -84) {
          var5 = this.field_l + 64 - param2;
          var6 = this.field_k + 64 - param1;
          var7 = this.field_h - (-23 + param3);
          return 70000 + (var5 * var5 + var6 * var6 + var7 * var7);
        }
        return -71;
    }

    BlastDebrisModel() {
        this.field_m = new int[12];
        this.field_g = -1;
    }

    final void drawWithFaceAlpha(int param0, int[] param1, boolean param2, byte[] param3, boolean param4) {
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int stackIn_4_0 = 0;
        RuntimeException stackIn_17_0 = null;
        StringBuilder stackIn_17_1 = null;
        String stackIn_18_2 = null;
        StringBuilder stackIn_20_1 = null;
        String stackIn_21_2 = null;
        RuntimeException decompiledCaughtException = null;
        Model var6 = null;
        RuntimeException var6_ref = null;
        SoftwareModelMesh var10 = null;
        var9 = Vertigo2.field_L ? 1 : 0;
        try {
          if (param4) {
            stackIn_4_0 = RichTextWidget.field_L;
          } else {
            stackIn_4_0 = EllipseTexturePrimitive.field_n;
          }
          var7 = stackIn_4_0;
          var8 = this.field_g;
          if (var8 != 0) {
            if (var8 != 1) {
              var6 = StartupProgressTracker.field_a[var7];
            } else {
              var6 = JaggrabClient.field_f[var7];
            }
          } else {
            var6 = PlayerState.field_q[var7];
          }
          LobbyInitializationAndMath.buildEulerRotationTransform(this.field_l, this.field_k, 0, 0, this.field_m, (byte) -103, this.field_h);
          var10 = (SoftwareModelMesh) (this.field_f.createAnimatedModelCopy(false, false, false, var6.createModelMesh(110, 1560, 10, -10, -5)));
          if (param0 != -30) {
            return;
          }
          var10.drawTransformed(param1, this.field_m);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6_ref = decompiledCaughtException;
          stackIn_17_0 = var6_ref;
          stackIn_17_1 = new StringBuilder().append("hi.L(").append(param0).append(',');
          if (param1 == null) {
            stackIn_18_2 = "null";
          } else {
            stackIn_18_2 = "{...}";
          }
          stackIn_20_1 = ((StringBuilder) (Object) stackIn_17_1).append(stackIn_18_2).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_21_2 = "null";
          } else {
            stackIn_21_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_17_0), ((StringBuilder) (Object) stackIn_20_1).append(stackIn_21_2).append(',').append(param4).append(')').toString());
        }
    }

    static {
        field_i = new String[]{"Purple Paint", "Paintology", "Where No Painter Has Gone Before", "This is Hardly Logical", "A Paint Odyssey", "All Play and No Work", "Steep Purple", "Space Paintin'", "One Final Thing", "Without a Hitch", "Partners in Paint", "The World is Not a Brush", "Undercoater"};
        field_n = "As you are under 13, we won't save your email address on our systems. Your email address will still be used to log in, but you won't recieve any emails from Jagex. For more information, please check the relevant parts of our <%0><hotspot=0>Terms and Conditions</hotspot><%1> and <%0><hotspot=1>Privacy Policy</hotspot><%1>.";
        field_p = "Cancel unrated rematch";
        field_j = 9;
    }
}
