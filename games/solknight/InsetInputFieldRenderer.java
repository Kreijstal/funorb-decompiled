/*
 * Decompiled by CFR-JS 0.4.0.
 */
class InsetInputFieldRenderer extends DefaultTextWidgetRenderer {
    static int field_q;
    static byte[][] field_s;
    static String field_r;
    static int field_p;

    InsetInputFieldRenderer(BitmapFont param0, int param1) {
        super(param0, 4, 2, 2, 2, param1, -1, 0, 1, param0.field_F, -1, 2147483647, false);
    }

    public final void paintWidget(byte param0, int param1, boolean param2, int param3, UiWidget param4) {
        try {
          if (param0 < 113) {
            UiWidget var7 = (UiWidget) null;
            this.paintWidget((byte) 62, -71, true, -109, (UiWidget) null);
          }
          if (param2) {
            AchievementArchiveAndSessionState.drawInsetGradientBorder(true, param4.field_x, param4.field_t, param4.field_j + param1, param3 + param4.field_m);
          }
          super.paintWidget((byte) 117, param1, param2, param3, param4);
        } catch (RuntimeException runtimeException) {
          throw MusicPatch.wrapClientException((Throwable) ((Object) runtimeException), "uf.T(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + (param4 != null ? "{...}" : "null") + ')');
        }
    }

    InsetInputFieldRenderer(int param0) {
        this(NameSuggestionsPanel.field_G, param0);
    }

    final static void drawHalfBlendedTriangle(int param0, int param1, int param2, int param3, int param4, int param5, int param6, int param7) {
        int var9;
        var9 = SolKnight.field_L ? 1 : 0;
        if (param6 >= param7) {
          if (param0 > param6) {
            ValidatedTextField.fillHalfBlendedTriangleRows(param7, param0, param5, param2, param1, param3, 48, SoftwareRasterizer.field_f, param6);
          } else {
            if (param7 >= param0) {
              ValidatedTextField.fillHalfBlendedTriangleRows(param0, param6, param3, param2, param5, param1, 95, SoftwareRasterizer.field_f, param7);
            } else {
              ValidatedTextField.fillHalfBlendedTriangleRows(param7, param6, param1, param2, param5, param3, 75, SoftwareRasterizer.field_f, param0);
            }
          }
        } else {
          if (param0 > param7) {
            ValidatedTextField.fillHalfBlendedTriangleRows(param6, param0, param3, param2, param1, param5, 98, SoftwareRasterizer.field_f, param7);
          } else {
            if (param0 > param6) {
              ValidatedTextField.fillHalfBlendedTriangleRows(param6, param7, param1, param2, param3, param5, 38, SoftwareRasterizer.field_f, param0);
            } else {
              ValidatedTextField.fillHalfBlendedTriangleRows(param0, param7, param5, param2, param3, param1, 73, SoftwareRasterizer.field_f, param6);
            }
          }
        }
        if (param4 <= -48) {
          return;
        }
        field_r = (String) null;
    }

    final static QuickChatParameterType findQuickChatParameterTypeById(int param0, byte param1) {
        QuickChatParameterType[] var2;
        int var3;
        int var4;
        QuickChatParameterType[] var5;
        int var3Lifetime1;
        var4 = SolKnight.field_L ? 1 : 0;
        var5 = GameKeyHandler.getQuickChatParameterTypes(-89);
        var2 = var5;
        if (param1 == -121) {
          for (var3 = 0; var5.length > var3; var3++) {
            if (param0 == var5[var3].field_a) {
              return var5[var3];
            }
          }
          return null;
        }
        field_p = 7;
        for (var3Lifetime1 = 0; var5.length > var3Lifetime1; var3Lifetime1++) {
          if (param0 == var5[var3Lifetime1].field_a) {
            return var5[var3Lifetime1];
          }
        }
        return null;
    }

    final static void changeMusicTrack(boolean param0, int param1, int param2, MusicTrack param3) {
        int var4_int = 0;
        RuntimeException var4 = null;
        Object var5 = null;
        Throwable var6 = null;
        RuntimeException stackIn_19_0 = null;
        StringBuilder stackIn_19_1 = null;
        String stackIn_20_2 = null;
        Throwable decompiledCaughtException = null;
        try {
          var4_int = -123 / ((90 - param1) / 33);
          if (null != AccountAndGameInputState.field_a) {
            MenuSelectionAndLevelParameters.transitionToMusicTrack(param2, (byte) 101, param3, 1048576, param0);
          }
          if (null == NameSuggestionsPanel.field_I) {
            return;
          }
          var5 = RichTextWidget.field_P;
          synchronized (var5) {
            NameSuggestionsPanel.field_I.setChannelGain(param2, -1, -129);
            if (param3 == FullscreenCanvasState.field_j) {
              return;
            }
            NameSuggestionsPanel.field_I.stopPlayback((byte) 97);
            RichTextWidget.field_P.flushAndMarkDrainCheck();
            FullscreenCanvasState.field_j = param3;
            if (null != FullscreenCanvasState.field_j) {
              NameSuggestionsPanel.field_I.startMidiTrack(param0, FullscreenCanvasState.field_j, true);
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = (RuntimeException) (Object) decompiledCaughtException;
          stackIn_19_0 = var4;
          stackIn_19_1 = new StringBuilder().append("uf.HA(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_20_2 = "null";
          } else {
            stackIn_20_2 = "{...}";
          }
          throw MusicPatch.wrapClientException((Throwable) ((Object) stackIn_19_0), ((StringBuilder) (Object) stackIn_19_1).append(stackIn_20_2).append(')').toString());
        }
    }

    public static void clearDeclaredStaticReferences(int param0) {
        field_s = (byte[][]) null;
        if (param0 != 22645) {
          field_r = (String) null;
          field_r = null;
          return;
        }
        field_r = null;
    }

    final static void drawRasterToCanvas(byte param0, int param1, int param2, java.awt.Canvas param3) {
        java.awt.Graphics var4 = null;
        RuntimeException var4_ref = null;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        Throwable decompiledCaughtException = null;
        Exception var4_ref2 = null;
        try {
          try {
            var4 = param3.getGraphics();
            Bzip2State.field_e.drawImage(param2, 0, param1, var4);
            var4.dispose();
          } catch (java.lang.Exception decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var4_ref2 = (Exception) (Object) decompiledCaughtException;
            param3.repaint();
          }
          if (param0 == 99) {
            return;
          }
          field_r = (String) null;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
          decompiledCaughtException = decompiledCaughtParameter1;
          var4_ref = (RuntimeException) (Object) decompiledCaughtException;
          stackIn_8_0 = var4_ref;
          stackIn_8_1 = new StringBuilder().append("uf.FA(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw MusicPatch.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(')').toString());
        }
    }

    final static void loadCachedRandomSeed(int param0) {
        try {
          Exception var1 = null;
          Throwable decompiledCaughtException = null;
          if (null != InteractiveWidget.field_D) {
            try {
              InteractiveWidget.field_D.seek(0L, (byte) 45);
              InteractiveWidget.field_D.write(AlphaWidgetContainer.field_N.payload, -20291, 24, AlphaWidgetContainer.field_N.position);
            } catch (java.lang.Exception decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var1 = (Exception) (Object) decompiledCaughtException;
              if (param0 == 31911) {
                AlphaWidgetContainer.field_N.position = AlphaWidgetContainer.field_N.position + 24;
                return;
              }
              field_q = -95;
              AlphaWidgetContainer.field_N.position = AlphaWidgetContainer.field_N.position + 24;
              return;
            }
          }
          if (param0 != 31911) {
            field_q = -95;
          }
          AlphaWidgetContainer.field_N.position = AlphaWidgetContainer.field_N.position + 24;
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final static void drawAccountDialogLayers(boolean param0, boolean param1) {
        if (param0) {
          return;
        }
        AccountControlsAndOrbCoinResources.field_b.drawAllLayers(19550, 0, 0);
    }

    static {
        field_p = -1;
    }
}
