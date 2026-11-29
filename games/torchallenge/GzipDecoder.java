/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class GzipDecoder {
    static int field_d;
    static String field_g;
    private java.util.zip.Inflater field_e;
    static int[] field_c;
    static Sprite[] field_a;
    static int[][] field_f;
    static Sprite field_b;

    final static void openServerList(java.applet.Applet param0, int param1) {
        try {
          java.net.URL var2 = null;
          int var3 = 0;
          RuntimeException stackIn_6_0 = null;
          StringBuilder stackIn_6_1 = null;
          String stackIn_7_2 = null;
          Throwable decompiledCaughtException = null;
          Exception var2_ref = null;
          RuntimeException var2_ref2 = null;
          try {
            try {
              var2 = new java.net.URL(param0.getCodeBase(), "toserverlist.ws");
              param0.getAppletContext().showDocument(CheckboxRenderer.applySessionOverridesToUrl(var2, -1, param0), "_top");
              var3 = -101 % ((40 - param1) / 46);
            } catch (java.lang.Exception decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var2_ref = (Exception) (Object) decompiledCaughtException;
              var2_ref.printStackTrace();
            }
            return;
          } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            var2_ref2 = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_6_0 = var2_ref2;
            stackIn_6_1 = new StringBuilder().append("hd.A(");
            if (param0 == null) {
              stackIn_7_2 = "null";
            } else {
              stackIn_7_2 = "{...}";
            }
            throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param1).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final static void postEventQueueWakeup(int param0, PlatformTaskDispatcher param1, Object param2) {
        int var3_int = 0;
        RuntimeException stackIn_16_0 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        StringBuilder stackIn_19_1 = null;
        String stackIn_20_2 = null;
        Throwable decompiledCaughtException = null;
        Exception var3 = null;
        RuntimeException var3_ref = null;
        int var4 = 0;
        var4 = TorChallenge.field_F ? 1 : 0;
        try {
          if (null == param1.field_p) {
            return;
          }
          for (var3_int = 0; var3_int < 50; var3_int++) {
            if (param1.field_p.peekEvent() != null) {
              LoadingDialogAndSpriteEffects.sleepMillis(40, 1L);
              continue;
            }
            break;
          }
          if (param0 <= 69) {
            return;
          }
          try {
            if (param2 != null) {
              param1.field_p.postEvent((java.awt.AWTEvent) ((Object) new java.awt.event.ActionEvent(param2, 1001, "dummy")));
            }
          } catch (java.lang.Exception decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var3 = (Exception) (Object) decompiledCaughtException;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
          decompiledCaughtException = decompiledCaughtParameter1;
          var3_ref = (RuntimeException) (Object) decompiledCaughtException;
          stackIn_16_0 = var3_ref;
          stackIn_16_1 = new StringBuilder().append("hd.F(").append(param0).append(',');
          if (param1 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          stackIn_19_1 = ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(',');
          if (param2 == null) {
            stackIn_20_2 = "null";
          } else {
            stackIn_20_2 = "{...}";
          }
          throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_16_0), ((StringBuilder) (Object) stackIn_19_1).append(stackIn_20_2).append(')').toString());
        }
    }

    public static void clearStaticReferences(byte param0) {
        field_c = null;
        field_g = null;
        field_a = null;
        if (param0 != 102) {
          field_g = (String) null;
        }
        field_f = (int[][]) null;
        field_b = null;
    }

    private GzipDecoder(int param0, int param1, int param2) {
    }

    final static void drawNineSlice(Sprite[] param0, int param1, int param2, byte param3, int param4, int param5) {
        int var22 = 0;
        int stackIn_10_0 = 0;
        int stackIn_13_0 = 0;
        int stackIn_16_0 = 0;
        int stackIn_19_0 = 0;
        RuntimeException stackIn_72_0 = null;
        StringBuilder stackIn_72_1 = null;
        String stackIn_73_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var6_int = 0;
        RuntimeException var6 = null;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        int var14 = 0;
        int var15 = 0;
        int var16 = 0;
        int var17 = 0;
        int var18 = 0;
        int var19 = 0;
        int var20 = 0;
        int var21 = 0;
        int var23 = 0;
        int var21Lifetime1;
        int var21Lifetime2;
        int var21Lifetime3;
        int var21Lifetime4;
        var23 = TorChallenge.field_F ? 1 : 0;
        try {
          if (param0 == null) {
            return;
          }
          var6_int = -44 / ((0 - param3) / 54);
          if (param2 > 0 &&
            param1 > 0) {
            if (param0[3] == null) {
              stackIn_10_0 = 0;
            } else {
              stackIn_10_0 = param0[3].fullWidth;
            }
            var7 = stackIn_10_0;
            if (param0[5] == null) {
              stackIn_13_0 = 0;
            } else {
              stackIn_13_0 = param0[5].fullWidth;
            }
            var8 = stackIn_13_0;
            if (param0[1] == null) {
              stackIn_16_0 = 0;
            } else {
              stackIn_16_0 = param0[1].fullHeight;
            }
            var9 = stackIn_16_0;
            if (null == param0[7]) {
              stackIn_19_0 = 0;
            } else {
              stackIn_19_0 = param0[7].fullHeight;
            }
            var10 = stackIn_19_0;
            var11 = param5 + param2;
            var12 = param4 + param1;
            var13 = var7 + param5;
            var14 = var11 - var8;
            var15 = param4 + var9;
            var16 = -var10 + var12;
            var17 = var13;
            var18 = var14;
            if (var17 > var18) {
              var18 = param5 + var7 * param2 / (var8 + var7);
              var17 = param5 + var7 * param2 / (var8 + var7);
            }
            var19 = var15;
            var20 = var16;
            SoftwareRasterizer.saveClip(LoginMethodPreference.field_a);
            if (var19 > var20) {
              var20 = param4 + param1 * var9 / (var9 + var10);
              var19 = param4 + param1 * var9 / (var9 + var10);
            }
            if (param0[0] != null) {
              SoftwareRasterizer.intersectClip(param5, param4, var17, var19);
              param0[0].drawTransparent(param5, param4);
              SoftwareRasterizer.restoreClip(LoginMethodPreference.field_a);
            }
            if (param0[2] != null) {
              SoftwareRasterizer.intersectClip(var18, param4, var11, var19);
              param0[2].drawTransparent(var14, param4);
              SoftwareRasterizer.restoreClip(LoginMethodPreference.field_a);
            }
            if (null != param0[6]) {
              SoftwareRasterizer.intersectClip(param5, var20, var17, var12);
              param0[6].drawTransparent(param5, var16);
              SoftwareRasterizer.restoreClip(LoginMethodPreference.field_a);
            }
            if (param0[8] != null) {
              SoftwareRasterizer.intersectClip(var18, var20, var11, var12);
              param0[8].drawTransparent(var14, var16);
              SoftwareRasterizer.restoreClip(LoginMethodPreference.field_a);
            }
            if (null != param0[1] &&
              0 != param0[1].fullWidth) {
              SoftwareRasterizer.intersectClip(var17, param4, var18, var19);
              for (var21 = var13; var14 > var21; var21 = var21 + param0[1].fullWidth) {
                param0[1].drawTransparent(var21, param4);
              }
              SoftwareRasterizer.restoreClip(LoginMethodPreference.field_a);
            }
            if (param0[7] != null &&
              param0[7].fullWidth != 0) {
              SoftwareRasterizer.intersectClip(var17, var20, var18, var12);
              for (var21Lifetime1 = var13; var14 > var21Lifetime1; var21Lifetime1 = var21Lifetime1 + param0[7].fullWidth) {
                param0[7].drawTransparent(var21Lifetime1, var16);
              }
              SoftwareRasterizer.restoreClip(LoginMethodPreference.field_a);
            }
            if (param0[3] != null &&
              param0[3].fullHeight != 0) {
              SoftwareRasterizer.intersectClip(param5, var19, var17, var20);
              for (var21Lifetime2 = var15; var21Lifetime2 < var16; var21Lifetime2 = var21Lifetime2 + param0[3].fullHeight) {
                param0[3].drawTransparent(param5, var21Lifetime2);
              }
              SoftwareRasterizer.restoreClip(LoginMethodPreference.field_a);
            }
            if (null != param0[5] &&
              0 != param0[5].fullHeight) {
              SoftwareRasterizer.intersectClip(var18, var19, var11, var20);
              for (var21Lifetime3 = var15; var21Lifetime3 < var16; var21Lifetime3 = var21Lifetime3 + param0[5].fullHeight) {
                param0[5].drawTransparent(var14, var21Lifetime3);
              }
              SoftwareRasterizer.restoreClip(LoginMethodPreference.field_a);
            }
            if (null != param0[4] &&
              0 != param0[4].fullWidth) {
              if (0 == param0[4].fullHeight) {
                return;
              }
              SoftwareRasterizer.intersectClip(var17, var19, var18, var20);
              for (var21Lifetime4 = var15; var21Lifetime4 < var16; var21Lifetime4 = var21Lifetime4 + param0[4].fullHeight) {
                for (var22 = var13; var14 > var22; var22 = var22 + param0[4].fullWidth) {
                  param0[4].drawTransparent(var22, var21Lifetime4);
                }
              }
              SoftwareRasterizer.restoreClip(LoginMethodPreference.field_a);
            }
            return;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_72_0 = var6;
          stackIn_72_1 = new StringBuilder().append("hd.D(");
          if (param0 == null) {
            stackIn_73_2 = "null";
          } else {
            stackIn_73_2 = "{...}";
          }
          throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_72_0), ((StringBuilder) (Object) stackIn_72_1).append(stackIn_73_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(')').toString());
        }
    }

    final void decompress(byte[] param0, byte param1, PacketBuffer param2) {
        try {
          try {
            if (31 != param2.payload[param2.position] ||
              -117 != param2.payload[param2.position + 1]) {
              throw new RuntimeException("");
            }
            if (param1 != -117) {
              field_f = (int[][]) null;
            }
            if (null == this.field_e) {
              this.field_e = new java.util.zip.Inflater(true);
            }
            try {
              this.field_e.setInput(param2.payload, param2.position + 10, param2.payload.length + (-8 - param2.position) - 10);
              this.field_e.inflate(param0);
            } catch (Exception exception) {
              this.field_e.reset();
              throw new RuntimeException("");
            }
            this.field_e.reset();
          } catch (RuntimeException runtimeException) {
            throw LocalizedClientText.wrapException((Throwable) ((Object) runtimeException), "hd.G(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ')');
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    public GzipDecoder() {
        this(-1, 1000000, 1000000);
    }

    final static boolean getRegistrationFormOption(byte param0) {
        int var1 = 73 % ((16 - param0) / 48);
        return LevelSelectionAndSoundState.field_d;
    }

    final static void initializeArchiveServices(int param0, String param1, int param2, int param3, int param4, int param5, int param6, int param7, PlatformTaskDispatcher param8) {
        ContactAndAchievementSupport.field_t = param8;
        ArchiveNetworkClient.field_r = param6;
        AchievementAndSoundSupport.field_e = param3;
        RosterEntryAndVolumeSupport.field_j = param5;
        MusicPatchPcmStream.field_m = param2;
        CheckboxRenderer.field_o = param1;
        MouseInputHandler.field_d = param7;
        BufferedSocket.field_d = param4;
        ArchiveAndInterfaceSupport.field_d = (ArchiveNetworkClient) ((Object) new SocketArchiveNetworkClient());
        if (param0 != 7) {
          return;
        }
        try {
          AppletAndFullscreenState.field_a = new DiskCacheWorker(param8);
          NoticeAndArchiveSupport.field_i = new ArchiveSourceManager(ArchiveAndInterfaceSupport.field_d, AppletAndFullscreenState.field_a);
        } catch (RuntimeException runtimeException) {
          throw LocalizedClientText.wrapException((Throwable) ((Object) runtimeException), "hd.E(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ',' + param6 + ',' + param7 + ',' + (param8 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_c = new int[3];
        field_g = "Unfortunately there was a focus problem while setting fullscreen mode. You could try disabling any multiple monitor drivers or window enhancements, if you have any enabled, or try a different resolution.";
        field_f = new int[][]{new int[]{300}, new int[]{400, 400, 400, 400, 400, 400}, new int[]{250}, new int[]{250}, new int[]{250}, new int[]{300}};
    }
}
