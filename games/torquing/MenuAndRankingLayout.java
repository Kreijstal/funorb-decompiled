/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MenuAndRankingLayout {
    static String field_a;
    static String field_b;
    static IndexedSprite[] field_c;
    static String field_d;

    final static void ensureRankingScratchCapacity(int param0, int param1, int param2) {
        if (null == SecondaryNodeHashTable.field_a ||
          !(param2 <= SecondaryNodeHashTable.field_a.length)) {
          SecondaryNodeHashTable.field_a = new int[2 * param2];
        }
        if (AccountNameAvailabilityValidator.field_o == null ||
          !(param2 <= AccountNameAvailabilityValidator.field_o.length)) {
          AccountNameAvailabilityValidator.field_o = new int[2 * param2];
        }
        if (null == NormalMapTextureOperation.field_y ||
          !(param2 <= NormalMapTextureOperation.field_y.length)) {
          NormalMapTextureOperation.field_y = new int[param2 * 2];
        }
        if (param1 != 3328) {
          field_b = (String) null;
        }
        if (MenuScreenState.field_d == null ||
          !(MenuScreenState.field_d.length >= param2)) {
          MenuScreenState.field_d = new int[param2 * 2];
        }
        if (null == NameSuggestionsPanel.field_F ||
          !(NameSuggestionsPanel.field_F.length >= param2)) {
          NameSuggestionsPanel.field_F = new int[param2 * 2];
        }
        if (ClientPresentationSupport.field_a == null ||
          !(param2 <= ClientPresentationSupport.field_a.length)) {
          ClientPresentationSupport.field_a = new int[param2 * 2];
        }
        if (AppletHostSupport.field_g == null ||
          !(param2 + param0 <= AppletHostSupport.field_g.length)) {
          AppletHostSupport.field_g = new int[2 * (param2 + param0)];
        }
        if (null == TileTextureOperation.field_s ||
          !(param2 <= TileTextureOperation.field_s.length)) {
          TileTextureOperation.field_s = new boolean[2 * param2];
        }
        SecondaryNodeDeque.field_d = 2147483647;
        ShapeRasterState.field_g = -2147483648;
        ClientException.field_c = 2147483647;
        ActiveSampleStreamNode.field_l = -2147483648;
        PlayerBall.field_o = 0;
    }

    public static void clearStaticReferences(byte param0) {
        field_c = null;
        int var1 = 96 % ((param0 + 53) / 34);
        field_b = null;
        field_d = null;
        field_a = null;
    }

    final static boolean isValidDisplayName(CharSequence param0, byte param1, boolean param2) {
        int var3_int = 0;
        RuntimeException var3 = null;
        int var4 = 0;
        CharSequence var5 = null;
        RuntimeException stackIn_15_0 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        RuntimeException decompiledCaughtException = null;
        var4 = Torquing.field_u;
        try {
          if (!ProgressMessageDialog.hasValidDisplayNameStructure(param0, param2, (byte) 67)) {
            return false;
          }
          var3_int = 0;
          if (param1 < 97) {
            var5 = (CharSequence) null;
            MenuAndRankingLayout.isValidDisplayName((CharSequence) null, (byte) 7, true);
          }
          while (true) {
            if (var3_int >= param0.length()) {
              return true;
            }
            if (DiskCacheWorker.isAllowedDisplayNameCharacter(47, param0.charAt(var3_int))) {
              var3_int++;
              continue;
            }
            break;
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_15_0 = var3;
          stackIn_15_1 = new StringBuilder().append("jn.A(");
          if (param0 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) stackIn_15_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(',').append(param1).append(',').append(param2).append(')').toString());
        }
    }

    final static void drawMenuOverlayOptions(byte param0) {
        int var3 = 0;
        int stackIn_18_0 = 0;
        String stackIn_24_0 = null;
        int stackIn_28_0 = 0;
        String stackIn_33_0 = null;
        NineSliceSprite stackIn_43_0 = null;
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
        NineSliceSprite var9 = null;
        int var10 = 0;
        int var7Lifetime1;
        int var8Lifetime1;
        var10 = Torquing.field_u;
        try {
          var1_int = ClippedEllipseRasterizer.field_d;
          var2 = 0;
          if (param0 <= 51) {
            return;
          }
          if (TileTextureOperation.field_x == 2) {
            var3_long = ClientClock.correctedCurrentTimeMillis(-1) - DialogHostState.field_c;
            var2 = (int)((10999L - var3_long) / 1000L);
            if (var2 < 0) {
              var2 = 0;
            }
          }
          for (var3 = 0; var3 < NormalMapTextureOperation.field_z.length; var3++) {
            var4 = ProgressMessageDialog.field_Z[var3];
            if (var4 < 0) {
              var5 = TooltipPanel.field_c;
            } else {
              if (var4 != DottedFocusRenderer.field_g.field_g) {
                var5 = LevelFileLoadState.field_c;
              } else {
                var5 = TriangleContactSupport.field_l;
              }
            }
            var6 = NormalMapTextureOperation.field_z[var3];
            if (TileTextureOperation.field_x == 2 &&
              var2 == 1) {
              if (CubicCurveRasterizer.field_b.length > ArchiveIndex.field_k.length) {
                stackIn_18_0 = CubicCurveRasterizer.field_b.length;
              } else {
                stackIn_18_0 = ArchiveIndex.field_k.length;
              }
              var7 = stackIn_18_0;
              if (var3 >= 6 &&
                var3 < var7 + 6) {
                if (-var7 + (ArchiveIndex.field_k.length + (var3 - 6)) < 0) {
                  stackIn_24_0 = "";
                } else {
                  stackIn_24_0 = ArchiveIndex.field_k[-var7 + (-6 + var3 + ArchiveIndex.field_k.length)];
                }
                var6 = stackIn_24_0;
              }
              if (ArchiveSource.field_a.length <= AccountDialogResources.field_c.length) {
                stackIn_28_0 = AccountDialogResources.field_c.length;
              } else {
                stackIn_28_0 = ArchiveSource.field_a.length;
              }
              var8 = stackIn_28_0;
              if (var3 >= 7 + var7 &&
                var7 + (7 + var8) > var3) {
                if (-7 + (var3 - var7) >= AccountDialogResources.field_c.length) {
                  stackIn_33_0 = "";
                } else {
                  stackIn_33_0 = AccountDialogResources.field_c[var3 + (-7 - var7)];
                }
                var6 = stackIn_33_0;
              }
            }
            if (var4 == -2) {
              var6 = Integer.toString(var2);
            }
            var7Lifetime1 = MenuScreen.measureMenuText(!(0 > var4), -112, var6);
            var8Lifetime1 = CrossedWaveMaskTextureOperation.field_A - (var7Lifetime1 >> 1);
            if (var4 >= 0) {
              if (DottedFocusRenderer.field_g.field_g != var4) {
                stackIn_43_0 = LoginRequestBuilder.field_b;
              } else {
                stackIn_43_0 = ToneCurveTextureOperation.field_x;
              }
              var9 = stackIn_43_0;
              var1_int = var1_int + WidgetContainer.field_z;
              if (var9 != null) {
                var9.draw(-AccountFlowState.field_b + var8Lifetime1, (ModalDialogHost.field_D << 1) + TextLineMetrics.field_d, (AccountFlowState.field_b << 1) + var7Lifetime1, (byte) 119, var1_int);
              }
              var1_int = var1_int + ModalDialogHost.field_D;
            }
            if (0 <= var4) {
              ProgressDialog.field_Q.drawString(var6, var8Lifetime1, var1_int + LevelRun.field_p, var5, -1);
              var1_int = var1_int + (WidgetContainer.field_z + (ModalDialogHost.field_D + TextLineMetrics.field_d));
            } else {
              ArchiveSourceManager.field_e.drawString(var6, var8Lifetime1, var1_int + EmailValidationError.field_f, var5, -1);
              var1_int = var1_int + EmailValidationError.field_e;
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) var1), "jn.C(" + param0 + ')');
        }
    }

    static {
        field_a = "This password contains your Player Name, and would be easy to guess";
        field_b = "Return to game";
        field_d = "Unpacking models";
    }
}
