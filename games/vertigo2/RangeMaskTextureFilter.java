/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

final class RangeMaskTextureFilter extends TextureOperator {
    private int field_G;
    private int field_z;
    static QuickChatParameterType field_H;
    static int field_y;
    static long field_F;
    static int field_B;
    static String[] field_I;
    static String field_J;
    static String field_D;

    final static void configureClientNetwork(long param0, int param1, int param2, PlatformTaskDispatcher param3, int param4, int param5, int param6, int param7, boolean param8, int param9, boolean param10, String param11, int param12, int param13) {
        try {
          RuntimeException stackIn_16_0 = null;
          StringBuilder stackIn_16_1 = null;
          String stackIn_17_2 = null;
          StringBuilder stackIn_19_1 = null;
          String stackIn_20_2 = null;
          Throwable decompiledCaughtException = null;
          IOException var15 = null;
          RuntimeException var15_ref = null;
          try {
            SoundCache.field_f = new BitPacketBuffer(param12);
            LobbyRoom.field_Wb = new BitPacketBuffer(param2);
            ArchiveSourceManager.field_g = param3;
            DisplayMode.field_d = param6;
            EllipseTexturePrimitive.field_i = param8;
            IrregularBrickTextureFilter.field_G = param10;
            if (param13 != 6) {
              RangeMaskTextureFilter.getAccountNoticeHeight(true);
            }
            CrossPatternTextureFilter.field_y = param11;
            IntrusiveDeque.field_e = param4;
            MeshMaterialDecoder.field_c = param1;
            LevelSelectionList.field_C = param9;
            DisplayNameSelectionPanel.field_P = param5;
            FlipTextureFilter.field_B = param7;
            ArchiveIndex.field_d = param0;
            if (null != ArchiveSourceManager.field_g.field_k) {
              try {
                PlayerContextMenuResources.field_d = new BufferedRandomAccessFile(ArchiveSourceManager.field_g.field_k, 64, 0);
              } catch (java.io.IOException decompiledCaughtParameter0) {
                decompiledCaughtException = decompiledCaughtParameter0;
                var15 = (IOException) (Object) decompiledCaughtException;
                throw new RuntimeException(var15.toString());
              }
            }
            return;
          } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            var15_ref = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_16_0 = var15_ref;
            stackIn_16_1 = new StringBuilder().append("f.E(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
            if (param3 == null) {
              stackIn_17_2 = "null";
            } else {
              stackIn_17_2 = "{...}";
            }
            stackIn_19_1 = ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(',').append(param4).append(',').append(param5).append(',').append(param6).append(',').append(param7).append(',').append(param8).append(',').append(param9).append(',').append(param10).append(',');
            if (param11 == null) {
              stackIn_20_2 = "null";
            } else {
              stackIn_20_2 = "{...}";
            }
            throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_16_0), ((StringBuilder) (Object) stackIn_19_1).append(stackIn_20_2).append(',').append(param12).append(',').append(param13).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    public RangeMaskTextureFilter() {
        super(1, true);
        this.field_z = 0;
        this.field_G = 4096;
    }

    public static void clearStaticReferences(byte param0) {
        int var1 = 14 % ((param0 - 5) / 51);
        field_D = null;
        field_J = null;
        field_I = null;
        field_H = null;
    }

    final static void updateChatComposerPanel(int param0, int param1, int param2, int param3, int param4, String param5, int param6, boolean param7) {
        RuntimeException stackIn_18_0 = null;
        StringBuilder stackIn_18_1 = null;
        String stackIn_19_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var8 = null;
        try {
          if (param2 <= 107) {
            field_F = -27L;
          }
          if (DisplacementTextureFilter.field_C.field_tb != 0 &&
            !MusicPatchNode.field_r) {
            if (AudioAndDisplayState.field_b) {
              FaceNormal.resetChatToPublicChannel((byte) -10);
            } else {
              MouseWheelInput.field_a = true;
            }
          }
          if (MouseWheelInput.field_a) {
            LobbyLayoutAndPacketState.layoutChatComposerPanel(param1, param4, param6, param4, 20, param0, param5, 126, param3);
            SpriteArchiveAndClientClock.field_c.layoutWidgetInRaster(0, param7);
            if (param7) {
              if (0 != ColorImageRowCache.field_a.field_tb) {
                MouseWheelInput.field_a = false;
              }
              if (ConfirmedEmailAvailabilityValidator.field_s.field_tb != 0) {
                SpriteState.resetChatTextInput(0);
                MouseWheelInput.field_a = false;
                return;
              }
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var8 = decompiledCaughtException;
          stackIn_18_0 = var8;
          stackIn_18_1 = new StringBuilder().append("f.I(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',');
          if (param5 == null) {
            stackIn_19_2 = "null";
          } else {
            stackIn_19_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_18_0), ((StringBuilder) (Object) stackIn_18_1).append(stackIn_19_2).append(',').append(param6).append(',').append(param7).append(')').toString());
        }
    }

    final static int getAccountNoticeHeight(boolean param0) {
        if (param0) {
          RangeMaskTextureFilter.pollServiceProbeConnection(-57);
          return MedalTimeAndNameStatus.field_d;
        }
        return MedalTimeAndNameStatus.field_d;
    }

    final static int pollServiceProbeConnection(int param0) {
        try {
          int stackIn_14_0 = 0;
          int stackIn_26_0 = 0;
          int stackIn_30_0 = 0;
          int stackIn_35_0 = 0;
          Throwable decompiledCaughtException = null;
          int var1_int = 0;
          IOException var1 = null;
          PacketBuffer var2 = null;
          if (4 <= CheckboxSpriteStyle.field_e.field_m) {
            if (CheckboxSpriteStyle.field_e.field_j == -1) {
              return 3;
            }
            if (CheckboxSpriteStyle.field_e.field_j == -2) {
              return 4;
            }
            return 1;
          }
          try {
            if (param0 == MusicPatch.field_t) {
              IntHashTable.field_f = RotationQuaternion.field_f.requestSocket(param0 - 108, MatchingFieldValidator.field_l, IrregularBrickTextureFilter.field_H);
              MusicPatch.field_t = MusicPatch.field_t + 1;
            }
            if (1 == MusicPatch.field_t) {
              if (IntHashTable.field_f.status == 2) {
                stackIn_14_0 = EllipseTexturePrimitive.finishServiceProbeConnection((byte) 11, -1);
                return stackIn_14_0;
              }
              if (IntHashTable.field_f.status == 1) {
                MusicPatch.field_t = MusicPatch.field_t + 1;
              }
            }
            if (MusicPatch.field_t == 2) {
              HashNoiseTextureFilter.field_y = new BufferedSocket((java.net.Socket) (IntHashTable.field_f.result), RotationQuaternion.field_f);
              var2 = new PacketBuffer(13);
              TickMarkSliderStyle.writeServiceProbeHeader(var2, ScrollableWidgetPane.field_Kb, FullscreenFocusCanvas.field_a, 124, MouseWheelInput.field_h);
              var2.writeByte(15, param0 - 85);
              var2.writeInt(MatchingFieldValidator.field_q, 0);
              HashNoiseTextureFilter.field_y.enqueueWrite(0, 13, 127, var2.payload);
              MusicPatch.field_t = MusicPatch.field_t + 1;
              IntHashTable.field_e = 30000L + SpriteArchiveAndClientClock.correctedCurrentTimeMillis(param0 + 60);
            }
            if (MusicPatch.field_t == 3) {
              if (HashNoiseTextureFilter.field_y.availableBytes(15166) > 0) {
                var1_int = HashNoiseTextureFilter.field_y.readByteOrEof((byte) -113);
                if (0 != var1_int) {
                  stackIn_30_0 = EllipseTexturePrimitive.finishServiceProbeConnection((byte) 11, var1_int);
                  return stackIn_30_0;
                }
                MusicPatch.field_t = MusicPatch.field_t + 1;
              } else {
                if (IntHashTable.field_e < SpriteArchiveAndClientClock.correctedCurrentTimeMillis(param0 + 75)) {
                  stackIn_26_0 = EllipseTexturePrimitive.finishServiceProbeConnection((byte) 11, -2);
                  return stackIn_26_0;
                }
              }
            }
            if (MusicPatch.field_t != 4) {
              return -1;
            }
            CheckboxSpriteStyle.field_e.attachSocket(HashNoiseTextureFilter.field_y, QuickChatAndAccountResources.field_f, -128);
            IntHashTable.field_f = null;
            HashNoiseTextureFilter.field_y = null;
            MusicPatch.field_t = 0;
            stackIn_35_0 = 0;
            return stackIn_35_0;
          } catch (java.io.IOException decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var1 = (IOException) (Object) decompiledCaughtException;
            return EllipseTexturePrimitive.finishServiceProbeConnection((byte) 11, -3);
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final static void fillRectangleBorderSpans(int param0, int param1, int param2, int param3, byte param4, int param5) {
        int incrementValue$0 = 0;
        int incrementValue$1 = 0;
        int var6_int = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var6 = null;
        int[] var7 = null;
        int var8 = 0;
        var8 = Vertigo2.field_L ? 1 : 0;
        try {
          incrementValue$0 = param3;
          param3++;
          RasterSpanAndClientResources.fillRasterSpan(-118, param1, HighscoreSummaryRow.field_e[incrementValue$0], param0, param2);
          incrementValue$1 = param5;
          param5--;
          RasterSpanAndClientResources.fillRasterSpan(param4 - 84, param1, HighscoreSummaryRow.field_e[incrementValue$1], param0, param2);
          if (param4 != -8) {
            return;
          }
          for (var6_int = param3; var6_int <= param5; var6_int++) {
            var7 = HighscoreSummaryRow.field_e[var6_int];
            var7[param0] = param2;
            var7[param1] = param2;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) var6), "f.H(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ')');
        }
    }

    final static void updateFullscreenInputNotice(byte param0) {
        int var2 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        var2 = Vertigo2.field_L ? 1 : 0;
        try {
          if (!NodeHashTableIterator.hasFullscreenDialogInput((byte) -105)) {
            if (null != CellularNoiseTextureFilter.field_L &&
              CellularNoiseTextureFilter.field_L.field_e) {
              FullscreenAndNameEntrySupport.leaveAlternateDisplayFrame((byte) 127);
              JaggrabClient.field_d.showDialog(new FullscreenStatusDialog(JaggrabClient.field_d, ModalDialogHost.field_I), 0);
            }
            return;
          }
          if (param0 != -6) {
            field_I = (String[]) null;
          }
          JaggrabClient.field_d.processPointerInput(DraggableWidgetContainer.field_I, true, (byte) 115, NameSuggestionsPanel.field_N);
          JaggrabClient.field_d.advanceDialogs(0);
          while (NodeHashTableIterator.pollKeyEvent(false)) {
            JaggrabClient.field_d.processKeyInput(-122, DebouncedFieldValidator.field_f, TextureOperator.field_r);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) var1), "f.A(" + param0 + ')');
        }
    }

    final void decodeTextureParameter(byte param0, int param1, PacketBuffer param2) {
        int var4_int = 0;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var4 = null;
        PacketBuffer var5 = null;
        try {
          var4_int = param1;
          if (var4_int == 0) {
            this.field_z = param2.readUnsignedShort((byte) -11);
          } else {
            if (var4_int == 1) {
              this.field_G = param2.readUnsignedShort((byte) -11);
            }
          }
          if (param0 != 110) {
            var5 = (PacketBuffer) null;
            this.decodeTextureParameter((byte) -51, 30, (PacketBuffer) null);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_10_0 = var4;
          stackIn_10_1 = new StringBuilder().append("f.C(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(')').toString());
        }
    }

    final int[] getMonochromeRow(int param0, int param1) {
        int[] stackIn_11_0 = null;
        int stackIn_11_1 = 0;
        int stackIn_13_2 = 0;
        int[] stackIn_22_0 = null;
        int stackIn_22_1 = 0;
        int stackIn_24_2 = 0;
        int[] var3;
        int[] var4;
        int var5;
        int var6;
        int var7;
        int[] var8;
        int[] var9;
        int[] var11;
        int var5Lifetime1;
        int var6Lifetime1;
        int[] var3Lifetime1;
        int[] var8Lifetime1;
        int[] var9Lifetime1;
        var7 = Vertigo2.field_L ? 1 : 0;
        if (param1 > 91) {
          var8 = this.field_x.getMonochromeRow(param0, (byte) -46);
          var3 = var8;
          if (!this.field_x.field_i) {
            return var8;
          }
          var11 = this.getInputMonochromeRow(0, -1, param0);
          for (var5 = 0; StripedProgressWidget.field_M > var5; var5++) {
            var6 = var11[var5];
            stackIn_22_0 = var8;
            stackIn_22_1 = var5;
            if (this.field_z <= var6 &&
              this.field_G >= var6) {
              stackIn_24_2 = 4096;
            } else {
              stackIn_24_2 = 0;
            }
            stackIn_22_0[stackIn_22_1] = stackIn_24_2;
          }
          return var8;
        }
        field_B = -52;
        var8Lifetime1 = this.field_x.getMonochromeRow(param0, (byte) -46);
        var3Lifetime1 = var8Lifetime1;
        if (!this.field_x.field_i) {
          return var8Lifetime1;
        }
        var9 = this.getInputMonochromeRow(0, -1, param0);
        var4 = var9;
        for (var5Lifetime1 = 0; StripedProgressWidget.field_M > var5Lifetime1; var5Lifetime1++) {
          var9Lifetime1 = var4;
          var6Lifetime1 = var9Lifetime1[var5Lifetime1];
          stackIn_11_0 = var8Lifetime1;
          stackIn_11_1 = var5Lifetime1;
          if (this.field_z <= var6Lifetime1 &&
            this.field_G >= var6Lifetime1) {
            stackIn_13_2 = 4096;
          } else {
            stackIn_13_2 = 0;
          }
          stackIn_11_0[stackIn_11_1] = stackIn_13_2;
        }
        return var8Lifetime1;
    }

    static {
        field_H = new QuickChatParameterType(6, 0, 4, 2);
        field_I = new String[]{"Waiting for text", "Warte auf Text", "En attente du texte", "Aguardando textos", "Op tekst wachten", "Esperando a texto"};
        field_D = "Rating";
        field_J = "Remove <%0> from ignore list";
    }
}
