/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LoginDialogState {
    static int[] field_g;
    static LoginPanel field_d;
    static String field_a;
    static int field_e;
    static int[] field_f;
    static ClientWidgetTheme field_c;
    static int field_b;
    static String field_i;
    static int field_h;

    final static void drawNoticeMenuWithCountdown(int param0) {
        int var3 = 0;
        int stackIn_19_0 = 0;
        String stackIn_24_0 = null;
        int stackIn_28_0 = 0;
        String stackIn_34_0 = null;
        String stackIn_40_0 = null;
        boolean stackIn_41_1 = false;
        NineSliceFrame stackIn_45_0 = null;
        RuntimeException decompiledCaughtException = null;
        int var1_int = 0;
        RuntimeException var1 = null;
        int var2 = 0;
        long var3_long = 0L;
        int var4 = 0;
        int var5 = 0;
        String var6 = null;
        int var7 = 0;
        int var8 = 0;
        NineSliceFrame var9 = null;
        int var10 = 0;
        String var11 = null;
        int var7Lifetime1;
        int var8Lifetime1;
        var10 = Vertigo2.field_L ? 1 : 0;
        try {
          var1_int = PendingIntegerArrayRequest.field_t;
          var2 = 0;
          if (TextFieldValidator.field_j == 2) {
            var3_long = SpriteArchiveAndClientClock.correctedCurrentTimeMillis(95) - ValidationStatusWidget.field_cb;
            var2 = (int)((-var3_long + 10999L) / 1000L);
            if (var2 < 0) {
              var2 = 0;
            }
          }
          if (param0 != -14732) {
            var11 = (String) null;
            LoginDialogState.openHttpUrlOnWindows((String) null, true);
          }
          for (var3 = 0; ColorImageRowEntry.field_q.length > var3; var3++) {
            var4 = BezierTexturePrimitive.field_s[var3];
            if (var4 >= 0) {
              if (var4 == QuickChatParameterType.field_d.selectedIndex) {
                var5 = SecondaryNodeDeque.field_a;
              } else {
                var5 = ImageProducerRasterBuffer.field_m;
              }
            } else {
              var5 = ViewportAndTextDrawing.field_b;
            }
            var6 = ColorImageRowEntry.field_q[var3];
            if (TextFieldValidator.field_j == 2 &&
              var2 == 1) {
              if (SpriteTextureMeshRenderer.field_e.length > TickMarkSliderStyle.field_g.length) {
                stackIn_19_0 = SpriteTextureMeshRenderer.field_e.length;
              } else {
                stackIn_19_0 = TickMarkSliderStyle.field_g.length;
              }
              var7 = stackIn_19_0;
              if (var3 >= 6 &&
                var3 < 6 + var7) {
                if (-6 + var3 + (TickMarkSliderStyle.field_g.length - var7) >= 0) {
                  stackIn_24_0 = TickMarkSliderStyle.field_g[TickMarkSliderStyle.field_g.length + (-6 + var3 - var7)];
                } else {
                  stackIn_24_0 = "";
                }
                var6 = stackIn_24_0;
              }
              if (BirthDateValidationStatus.field_b.length > LevelSelectionList.field_z.length) {
                stackIn_28_0 = BirthDateValidationStatus.field_b.length;
              } else {
                stackIn_28_0 = LevelSelectionList.field_z.length;
              }
              var8 = stackIn_28_0;
              if (var7 + 7 <= var3 &&
                var8 + (7 + var7) > var3) {
                if (var3 + (-7 - var7) < LevelSelectionList.field_z.length) {
                  stackIn_34_0 = LevelSelectionList.field_z[-7 + var3 - var7];
                } else {
                  stackIn_34_0 = "";
                }
                var6 = stackIn_34_0;
              }
            }
            if (var4 == -2) {
              var6 = Integer.toString(var2);
            }
            stackIn_40_0 = var6;
            stackIn_41_1 = !(0 > var4);
            var7Lifetime1 = StartupLogoLightingResources.measureSelectedFontTextWidth(stackIn_40_0, stackIn_41_1, false);
            var8Lifetime1 = CanvasInputAndViewportState.field_c - (var7Lifetime1 >> 1);
            if (0 <= var4) {
              if (var4 == QuickChatParameterType.field_d.selectedIndex) {
                stackIn_45_0 = StatefulWidgetRenderer.field_v;
              } else {
                stackIn_45_0 = MusicPatchEnvelope.field_i;
              }
              var9 = stackIn_45_0;
              var1_int = var1_int + MusicPatch.field_z;
              if (var9 != null) {
                var9.drawFrame(GameShell.field_z + (WeightedCacheEntry.field_z << 1), var8Lifetime1 - MusicPatchEnvelope.field_l, var1_int, var7Lifetime1 + (MusicPatchEnvelope.field_l << 1), -114);
              }
              var1_int = var1_int + WeightedCacheEntry.field_z;
            }
            if (0 <= var4) {
              MenuProjectionAndPointerState.field_b.drawString(var6, var8Lifetime1, var1_int + GrowableIntArray.field_g, var5, -1);
              var1_int = var1_int + (GameShell.field_z + MusicPatch.field_z + WeightedCacheEntry.field_z);
            } else {
              SpriteLookupAndChatRateLimit.field_c.drawString(var6, var8Lifetime1, MaskBlendTextureFilter.field_y + var1_int, var5, -1);
              var1_int = var1_int + BezierTexturePrimitive.field_k;
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) var1), "eb.B(" + param0 + ')');
        }
    }

    public static void clearStaticReferences(byte param0) {
        field_f = null;
        field_i = null;
        field_a = null;
        field_g = null;
        field_c = null;
        if (param0 != 15) {
          LoginDialogState.clearStaticReferences((byte) -51);
        }
        field_d = null;
    }

    final static boolean openHttpUrlOnWindows(String param0, boolean param1) {
        String var2 = null;
        Exception var2_ref = null;
        RuntimeException var2_ref2 = null;
        int var3 = 0;
        int var4 = 0;
        RuntimeException stackIn_24_0 = null;
        StringBuilder stackIn_24_1 = null;
        String stackIn_25_2 = null;
        Throwable decompiledCaughtException = null;
        var4 = Vertigo2.field_L ? 1 : 0;
        try {
          try {
            if (!PlatformTaskDispatcher.field_v.startsWith("win")) {
              return false;
            }
            if (!param0.startsWith("http://") &&
              !param0.startsWith("https://")) {
              return false;
            }
            var2 = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789?&=,.%+-_#:/*";
            if (!param1) {
              return false;
            }
            var3 = 0;
            while (true) {
              if (var3 >= param0.length()) {
                Runtime.getRuntime().exec("cmd /c start \"j\" \"" + param0 + "\"");
                return true;
              }
              if (var2.indexOf((int) param0.charAt(var3)) != -1) {
                var3++;
                continue;
              }
              break;
            }
            return false;
          } catch (java.lang.Exception decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var2_ref = (Exception) (Object) decompiledCaughtException;
            return false;
          }
        } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
          decompiledCaughtException = decompiledCaughtParameter1;
          var2_ref2 = (RuntimeException) (Object) decompiledCaughtException;
          stackIn_24_0 = var2_ref2;
          stackIn_24_1 = new StringBuilder().append("eb.E(");
          if (param0 == null) {
            stackIn_25_2 = "null";
          } else {
            stackIn_25_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_24_0), ((StringBuilder) (Object) stackIn_24_1).append(stackIn_25_2).append(',').append(param1).append(')').toString());
        }
    }

    final static String getCurrentLoginIdentifier(int param0) {
        if (ContactNamePrompt.field_Hb == LoginFlowResources.field_b) {
          return AccountRegistrationPanel.field_S;
        }
        if (!DisplayMode.field_c.isValidationComplete((byte) -108)) {
          return DisplayMode.field_c.getValidationText((byte) 121);
        }
        if (ArrayWidgetContainer.field_F == LoginFlowResources.field_b) {
          return DisplayMode.field_c.getValidationText((byte) 119);
        }
        if (param0 != -1) {
          field_h = -125;
        }
        return ArchiveIndex.field_u;
    }

    final static String getResultSavingPromptPrefix(boolean param0, boolean param1, int param2, boolean param3) {
        int var4 = 0;
        if (param2 != 6337) {
          return (String) null;
        }
        if (param1) {
          var4 += 4;
        }
        if (param3) {
          var4 += 2;
        }
        if (param0) {
          var4++;
        }
        return GrayscaleAverageTextureFilter.field_y[var4];
    }

    static {
        field_g = new int[1024];
        field_f = new int[12];
        field_i = "Your ignore list is full. Max of 100 hit.";
    }
}
