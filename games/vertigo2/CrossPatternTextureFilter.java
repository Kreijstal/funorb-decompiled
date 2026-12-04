/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class CrossPatternTextureFilter extends TextureOperator {
    static String field_A;
    static boolean field_z;
    static String field_E;
    private int field_C;
    static UiPanel field_D;
    static PixelCacheSlot field_F;
    static QuickChatParameterType field_B;
    static String field_y;

    final static void configureClientNoticeFonts(int param0, BitmapFont param1, BitmapFont param2, byte param3) {
        try {
          NineSliceRenderer.field_c = param0;
          SpriteLookupAndChatRateLimit.field_c = param2;
          MenuProjectionAndPointerState.field_b = param1;
          if (param3 >= -56) {
            field_A = (String) null;
          }
          ChatMessage.setMenuTextAnchor(SoftwareRasterizer.field_j / 2, SoftwareRasterizer.field_e / 2, 55);
          ViewportSizingController.setSceneViewportBounds(param1.field_M + param1.field_t, (byte) 92, param2.field_M + param2.field_t, param1.field_t, param2.field_t);
        } catch (RuntimeException runtimeException) {
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) runtimeException), "nb.K(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + (param2 != null ? "{...}" : "null") + ',' + param3 + ')');
        }
    }

    final int[] getMonochromeRow(int param0, int param1) {
        int var5 = 0;
        int stackIn_12_0 = 0;
        int stackIn_19_0 = 0;
        int stackIn_27_0 = 0;
        int stackIn_35_0 = 0;
        int[] var3;
        int var4;
        int var6;
        int var7;
        int var8;
        ChatMessage var9;
        int[] var10;
        int[] var11;
        int[] var12;
        int[] var10Lifetime1;
        var8 = Vertigo2.field_L ? 1 : 0;
        if (param1 < 91) {
          var9 = (ChatMessage) null;
          CrossPatternTextureFilter.formatChatMessagePrefix((ChatMessage) null, 86);
        }
        var12 = this.field_x.getMonochromeRow(param0, (byte) -72);
        var11 = var12;
        var10 = var11;
        var3 = var10;
        if (this.field_x.field_i) {
          var4 = HorizontalGradientTextureFilter.field_y[param0];
          for (var5 = 0; var5 < StripedProgressWidget.field_M; var5++) {
            var6 = DialogMessagePane.field_O[var5];
            if (var6 > this.field_C &&
              var6 < -this.field_C + 4096 &&
              2048 - this.field_C < var4 &&
              2048 + this.field_C > var4) {
              var7 = -var6 + 2048;
              if (var7 < 0) {
                var10 = var3;
                stackIn_12_0 = -var7;
              } else {
                stackIn_12_0 = var7;
              }
              var10 = var3;
              var7 = stackIn_12_0;
              var7 = var7 << 12;
              var7 = var7 / (-this.field_C + 2048);
              var10[var5] = 4096 - var7;
            } else if (var6 > -this.field_C + 2048 &&
              var6 < 2048 + this.field_C) {
              var7 = -2048 + var4;
              if (var7 >= 0) {
                stackIn_19_0 = var7;
              } else {
                stackIn_19_0 = -var7;
              }
              var7 = stackIn_19_0;
              var7 = var7 - this.field_C;
              var7 = var7 << 12;
              var10[var5] = var7 / (-this.field_C + 2048);
            } else if (var4 >= this.field_C &&
              var4 <= -this.field_C + 4096) {
              if (this.field_C <= var6 &&
                -this.field_C + 4096 >= var6) {
                var12[var5] = 0;
              } else {
                var7 = 2048 - var4;
                if (var7 < 0) {
                  stackIn_35_0 = -var7;
                } else {
                  stackIn_35_0 = var7;
                }
                var7 = stackIn_35_0;
                var7 = var7 << 12;
                var7 = var7 / (2048 - this.field_C);
                var10[var5] = -var7 + 4096;
              }
            } else {
              var7 = -2048 + var6;
              if (var7 >= 0) {
                stackIn_27_0 = var7;
              } else {
                stackIn_27_0 = -var7;
              }
              var7 = stackIn_27_0;
              var7 = var7 - this.field_C;
              var7 = var7 << 12;
              var10[var5] = var7 / (-this.field_C + 2048);
            }
          }
        }
        var10Lifetime1 = var3;
        return var10Lifetime1;
    }

    final static ChatMessage decodeIncomingChatMessage(boolean param0, byte param1) {
        boolean stackIn_5_0 = false;
        int stackIn_11_0 = 0;
        int[] stackIn_24_0 = null;
        Throwable decompiledCaughtException = null;
        BitPacketBuffer var2 = null;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        Exception var6 = null;
        int var7 = 0;
        BitPacketBuffer var8 = null;
        QuickChatPhraseDefinition var9 = null;
        var7 = Vertigo2.field_L ? 1 : 0;
        if (param1 <= 32) {
          field_A = (String) null;
        }
        var8 = SoundCache.field_f;
        var2 = var8;
        var3 = var8.readUnsignedByte(-11);
        LobbyAndRasterUtilities.field_c = 127 & var3;
        stackIn_5_0 = (0 != (var3 & 128));
        AbuseReportDialog.field_Ib = stackIn_5_0;
        MusicPatchPcmStream.field_u = var8.readUnsignedByte(-11);
        FrameTimer.field_a = var8.readLong(-31016);
        if (LobbyAndRasterUtilities.field_c == 2) {
          ToggleButton.field_J = var8.readUnsignedShort((byte) -11);
          TextureFilterFactory.field_a = var8.readUnsignedMedium(0);
        } else {
          ToggleButton.field_J = 0;
          TextureFilterFactory.field_a = 0;
        }
        stackIn_11_0 = (var8.readUnsignedByte(-11) != 1) ? 0 : 1;
        var4 = stackIn_11_0;
        ResizableModalDialog.field_U = var8.readString(128);
        if (var4 == 0) {
          PixelCacheSlot.field_p = ResizableModalDialog.field_U;
        } else {
          PixelCacheSlot.field_p = var8.readString(128);
        }
        if (LobbyAndRasterUtilities.field_c == 1) {
          ConnectionPhase.field_b = var8.readUnsignedShort((byte) -11);
          MultiplayerStatusMessages.field_a = var8.readString(128);
        } else {
          if (LobbyAndRasterUtilities.field_c == 4) {
            ConnectionPhase.field_b = var8.readUnsignedShort((byte) -11);
            MultiplayerStatusMessages.field_a = var8.readString(128);
          } else {
            ConnectionPhase.field_b = 0;
            MultiplayerStatusMessages.field_a = null;
          }
        }
        if (!param0) {
          ConnectionPhase.field_a = QuickChatAndRotationSupport.readHuffmanCompressedText((byte) -123, 80, var8);
          ModalDialogHost.field_P = null;
        } else {
          var5 = var8.readUnsignedShort((byte) -11);
          try {
            var9 = KeyboardAndQuickChatResources.field_k.getQuickChatPhrase(1, var5);
            ConnectionPhase.field_a = var9.formatPhraseTemplate(33);
            if (PixelCacheSlot.field_p.equals(ValidationStatusWidget.field_V)) {
              stackIn_24_0 = null;
            } else {
              stackIn_24_0 = var9.field_w;
            }
            ModalDialogHost.field_P = stackIn_24_0;
          } catch (java.lang.Exception decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var6 = (Exception) (Object) decompiledCaughtException;
            HuffmanCodec.reportClientError((Throwable) ((Object) var6), "CC1", 0);
            ModalDialogHost.field_P = null;
            ConnectionPhase.field_a = null;
          }
        }
        return new ChatMessage(param0);
    }

    final static void refreshChatConversationMode(int param0) {
        if (param0 != -14829) {
          CrossPatternTextureFilter.createMouseWheelInput(-116);
        }
        QuickChatAndRotationSupport.showQuickChatMenu(-20, ValidationStatusIcon.field_H);
    }

    final static MouseWheelInput createMouseWheelInput(int param0) {
        try {
          Throwable var1 = null;
          MouseWheelInput stackIn_3_0 = null;
          Throwable decompiledCaughtException = null;
          try {
            if (param0 != 0) {
              CrossPatternTextureFilter.clearClientDialogResources(127);
            }
            stackIn_3_0 = (MouseWheelInput) (Class.forName("MouseWheelHandler").newInstance());
            return stackIn_3_0;
          } catch (java.lang.Throwable decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var1 = decompiledCaughtException;
            return null;
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final static String formatChatMessagePrefix(ChatMessage param0, int param1) {
        String stackIn_9_0 = null;
        String stackIn_34_0 = null;
        Object stackIn_37_0 = null;
        StringBuilder stackIn_37_1 = null;
        String stackIn_38_2 = null;
        RuntimeException decompiledCaughtException = null;
        Object var2 = null;
        String var3 = null;
        int var4 = 0;
        String var5 = null;
        var4 = Vertigo2.field_L ? 1 : 0;
        try {
          var2 = null;
          if (param0.field_l != null) {
            var5 = param0.field_l;
            var2 = var5;
            var2 = var5;
            var2 = var5;
            if (1 == param0.field_h) {
              var2 = "<img=0>" + var5;
            }
            if (2 == param0.field_h) {
              var2 = "<img=1>" + (String) (var2);
            }
          }
          var3 = "";
          if (param1 <= 6) {
            stackIn_9_0 = (String) null;
            return stackIn_9_0;
          }
          if (param0.field_s != 2) {
            if (param0.field_s == 0 &&
              IndexedSpriteState.field_i) {
              var3 = "[" + SpriteState.field_A + "] ";
            }
            if (param0.field_s == 1) {
              var3 = "[" + Vertigo2.substituteIndexedPlaceholders(new String[]{param0.field_k}, VerticalScrollbar.field_Rb, -117) + "] ";
            }
            if (param0.field_s == 4 &&
              LoginCredentialRequest.field_a != null) {
              var3 = "[" + LoginCredentialRequest.field_a + "] ";
            }
            if (param0.field_s == 3) {
              var3 = "[#" + param0.field_k + "] ";
            }
            if (!param0.field_n) {
              var3 = var3 + (String) (var2) + ": ";
            }
          } else {
            if (!param0.field_n) {
              if (param0.field_o == 0 &&
                param0.field_m == 0) {
                var3 = Vertigo2.substituteIndexedPlaceholders(new String[]{(String) (var2)}, BoxBlurTextureFilter.field_B, 70);
              } else {
                var3 = Vertigo2.substituteIndexedPlaceholders(new String[]{(String) (var2)}, DateInputWidget.field_L, -118);
              }
            }
          }
          stackIn_34_0 = var3;
          return stackIn_34_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_37_0 = var2;
          stackIn_37_1 = new StringBuilder().append("nb.E(");
          if (param0 == null) {
            stackIn_38_2 = "null";
          } else {
            stackIn_38_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) (stackIn_37_0), ((StringBuilder) (Object) stackIn_37_1).append(stackIn_38_2).append(',').append(param1).append(')').toString());
        }
    }

    final void decodeTextureParameter(byte param0, int param1, PacketBuffer param2) {
        int var4_int = 0;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var4 = null;
        try {
          var4_int = param1;
          if (0 == var4_int) {
            this.field_C = param2.readUnsignedShort((byte) -11);
          }
          if (param0 != 110) {
            field_A = (String) null;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_7_0 = var4;
          stackIn_7_1 = new StringBuilder().append("nb.C(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(')').toString());
        }
    }

    final static void resendPendingConnectionRequests(int param0, int param1) {
        IntrusiveNode var2 = null;
        int var3 = 0;
        PendingConnectionRequest var4 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2_ref = null;
        var3 = Vertigo2.field_L ? 1 : 0;
        try {
          var4 = (PendingConnectionRequest) (ShapeDrawingTextureFilter.field_B.beginBackward((byte) 100));
          while (var4 != null) {
            LobbyConnectionState.writePendingConnectionRequest(param0, var4, (byte) 81);
            var4 = (PendingConnectionRequest) (ShapeDrawingTextureFilter.field_B.nextBackward(45));
          }
          var2 = ArithmeticCombineTextureFilter.field_C.beginBackward((byte) 100);
          while (var2 != null) {
            NineSliceFrame.sendEmptyClientRequest(param0, 98);
            var2 = ArithmeticCombineTextureFilter.field_C.nextBackward(36);
          }
          if (param1 != -2) {
            CrossPatternTextureFilter.decodeIncomingChatMessage(false, (byte) 93);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) var2_ref), "nb.J(" + param0 + ',' + param1 + ')');
        }
    }

    final static void drawInBoundsRectangleBorder(int param0, int param1, int param2, byte param3, int param4, int param5, int param6) {
        int var7_int = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var13 = 0;
        int[] var17 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var7 = null;
        int var11Lifetime1;
        int var11Lifetime2;
        var13 = Vertigo2.field_L ? 1 : 0;
        try {
          var7_int = param4 + param0;
          if (param3 != -92) {
            return;
          }
          var8 = param5 - param4;
          for (var11 = param0; var7_int > var11; var11++) {
            RasterSpanAndClientResources.fillRasterSpan(-101, param6, HighscoreSummaryRow.field_e[var11], param1, param2);
          }
          var9 = param4 + param6;
          var10 = -param4 + param1;
          for (var11Lifetime1 = param5; var8 < var11Lifetime1; var11Lifetime1--) {
            RasterSpanAndClientResources.fillRasterSpan(-81, param6, HighscoreSummaryRow.field_e[var11Lifetime1], param1, param2);
          }
          for (var11Lifetime2 = var7_int; var8 >= var11Lifetime2; var11Lifetime2++) {
            var17 = HighscoreSummaryRow.field_e[var11Lifetime2];
            RasterSpanAndClientResources.fillRasterSpan(-106, param6, var17, var9, param2);
            RasterSpanAndClientResources.fillRasterSpan(-128, var10, var17, param1, param2);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7 = decompiledCaughtException;
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) var7), "nb.B(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ',' + param6 + ')');
        }
    }

    public CrossPatternTextureFilter() {
        super(0, true);
        this.field_C = 585;
    }

    public static void clearClientDialogResources(int param0) {
        field_F = null;
        field_y = null;
        field_D = null;
        field_A = null;
        field_E = null;
        field_B = null;
        if (param0 != 0) {
          BitmapFont var2 = (BitmapFont) null;
          CrossPatternTextureFilter.configureClientNoticeFonts(102, (BitmapFont) null, (BitmapFont) null, (byte) 77);
        }
    }

    static {
        field_E = "Select mode";
        field_z = true;
        field_F = new PixelCacheSlot(0, 0);
        field_B = new QuickChatParameterType(15, 0, 1, 0);
    }
}
