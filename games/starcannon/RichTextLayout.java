/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class RichTextLayout extends TextLayout {
    private int field_r;
    private int field_i;
    private String field_s;
    private int field_v;
    static int field_u;
    static String field_t;
    static String[] field_n;
    private int field_q;
    private boolean field_k;
    static ResourceArchive field_l;
    private BitmapFont field_h;
    private int field_j;
    static BitPacketBuffer field_p;
    static int[] field_o;
    static int field_m;

    private final TextLineMetrics initializeSingleLineMetrics(String param0, int param1, BitmapFont param2, int param3) {
        TextLineMetrics var5 = null;
        RuntimeException var5_ref = null;
        TextLineMetrics var6 = null;
        TextLineMetrics stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var6 = new TextLineMetrics(-param2.field_p + param1, param2.field_q + param1, param0.length());
          var5 = var6;
          this.field_d = new TextLineMetrics[]{var6};
          if (param3 < 99) {
            field_t = (String) null;
          }
          stackIn_3_0 = var5;
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5_ref = decompiledCaughtException;
          stackIn_6_0 = var5_ref;
          stackIn_6_1 = new StringBuilder().append("se.J(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          stackIn_9_1 = ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param3).append(')').toString());
        }
    }

    public static void clearDeclaredStaticReferences(byte param0) {
        field_l = null;
        field_p = null;
        field_t = null;
        if (param0 != -2) {
          RichTextLayout.clearDeclaredStaticReferences((byte) 85);
          field_o = null;
          field_n = null;
          return;
        }
        field_o = null;
        field_n = null;
    }

    final static void writeLoginPacket(boolean param0, LoginCredentials param1, int param2, int param3, boolean param4) {
        RuntimeException stackIn_23_0 = null;
        StringBuilder stackIn_23_1 = null;
        String stackIn_24_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var5_int = 0;
        RuntimeException var5 = null;
        int var6 = 0;
        String var7 = null;
        try {
          MenuScreen.field_b[param2] = AgeValidator.field_l.nextInt();
          MenuScreen.field_b[1] = AgeValidator.field_l.nextInt();
          PcmOutputWorker.field_g.position = 0;
          MenuScreen.field_b[3] = (int)WeightedCacheEntry.field_o;
          MenuScreen.field_b[2] = (int)(WeightedCacheEntry.field_o >> 32);
          PcmOutputWorker.field_g.writeInt((byte) -113, MenuScreen.field_b[0]);
          PcmOutputWorker.field_g.writeInt((byte) -71, MenuScreen.field_b[1]);
          PcmOutputWorker.field_g.writeInt((byte) -109, MenuScreen.field_b[2]);
          PcmOutputWorker.field_g.writeInt((byte) -107, MenuScreen.field_b[3]);
          GraphicsAndResumeMenuLabels.writeClientRandomSeed(PcmOutputWorker.field_g, (byte) -111);
          PcmOutputWorker.field_g.writeShort(param3, param2 - 306);
          param1.writeCredentials((byte) 69, PcmOutputWorker.field_g);
          PlayfieldEffect.field_b.position = 0;
          if (!param0) {
            PlayfieldEffect.field_b.writeByte(16, -110);
          } else {
            PlayfieldEffect.field_b.writeByte(18, -108);
          }
          PlayfieldEffect.field_b.position = PlayfieldEffect.field_b.position + 2;
          var5_int = PlayfieldEffect.field_b.position;
          PlayfieldEffect.field_b.writeInt((byte) -123, PowerupAndPendingRequests.field_b);
          PlayfieldEffect.field_b.writeLong(true, CheckBoxWidget.field_B);
          var6 = 0;
          if (QuickChatHelpAndProjection.field_i) {
            var6 = var6 | 1;
          }
          if (LoadingTextAndDialogState.field_e) {
            var6 = var6 | 4;
          }
          if (param4) {
            var6 = var6 | 8;
          }
          if (RegistrationAndArchiveErrorText.field_c != null) {
            var6 = var6 | 16;
          }
          PlayfieldEffect.field_b.writeByte(var6, param2 - 93);
          var7 = UiWidget.readSavedAppletSettings(DelayedPacketAndLoginHelpers.getActiveApplet(125), 61);
          if (var7 == null) {
            var7 = "";
          }
          PlayfieldEffect.field_b.writeString(false, var7);
          if (null != RegistrationAndArchiveErrorText.field_c) {
            PlayfieldEffect.field_b.writePrefixedString(false, RegistrationAndArchiveErrorText.field_c);
          }
          DialogFrameAndLogoTiming.writeEncryptedPayload(PcmOutputWorker.field_g, PlayfieldEffect.field_b, DelayedPcmStream.field_j, AsyncUrlDownload.field_e, 0);
          PlayfieldEffect.field_b.backpatchShortLength((byte) 88, -var5_int + PlayfieldEffect.field_b.position);
          WhirlpoolHasher.flushPendingGamePackets(-1, (byte) 95);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_23_0 = var5;
          stackIn_23_1 = new StringBuilder().append("se.N(").append(param0).append(',');
          if (param1 == null) {
            stackIn_24_2 = "null";
          } else {
            stackIn_24_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_23_0), ((StringBuilder) (Object) stackIn_23_1).append(stackIn_24_2).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(')').toString());
        }
    }

    final static boolean isOnlineLoginStageDisconnected(byte param0) {
        if (param0 != -91) {
          field_n = (String[]) null;
          if (LoginScreenState.field_a < 10) {
            return false;
          }
          if (NodeHashTableWithCursor.field_c) {
            return false;
          }
          return !DialogFrameAndLogoTiming.isGameSessionConnected((byte) 57) ? true : false;
        }
        if (LoginScreenState.field_a < 10) {
          return false;
        }
        if (NodeHashTableWithCursor.field_c) {
          return false;
        }
        return !DialogFrameAndLogoTiming.isGameSessionConnected((byte) 57) ? true : false;
    }

    final void layoutWrappedText(byte param0, BitmapFont param1, int param2, int param3, int param4, int param5, int param6, String param7) {
        TextLineMetrics stackIn_37_0;
        TextLineMetrics stackIn_37_1;
        int stackIn_37_2;
        int stackIn_37_3;
        TextLineMetrics stackIn_38_0 = null;
        TextLineMetrics stackIn_38_1 = null;
        int stackIn_38_4 = 0;
        TextLineMetrics stackIn_42_0;
        BitmapFont stackIn_42_1;
        int stackIn_42_2;
        String stackIn_42_3;
        int stackIn_43_4;
        RuntimeException stackIn_48_0 = null;
        StringBuilder stackIn_48_1 = null;
        String stackIn_49_2 = null;
        StringBuilder stackIn_51_1 = null;
        String stackIn_52_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var9 = null;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        String var13 = null;
        TextLineMetrics var14 = null;
        int var15 = 0;
        BitmapFont var16 = null;
        String[] var17 = null;
        String[] var18 = null;
        int var12Lifetime1;
        var15 = StarCannon.field_A;
        try {
          if (param6 == 0) {
            param6 = param1.field_x;
          }
          if (param7 == null) {
            this.field_d = null;
            return;
          }
          if (this.field_h == param1 &&
            !this.field_k &&
            ~this.field_v == ~param2 &&
            ~param5 == ~this.field_q &&
            ~this.field_r == ~param6 &&
            this.field_i == param4 &&
            ~this.field_j == ~param3 &&
            null != this.field_s &&
            this.field_s.equals(param7)) {
            return;
          }
          this.field_s = param7;
          this.field_i = param4;
          this.field_q = param5;
          this.field_v = param2;
          this.field_h = param1;
          if (param0 < 5) {
            var16 = (BitmapFont) null;
            this.layoutSingleLineLeftAligned(16, -33, (byte) 44, (String) null, (BitmapFont) null);
          }
          this.field_j = param3;
          this.field_r = param6;
          this.field_k = false;
          var17 = new String[param1.lineCount(param7, param3) + 1];
          var18 = var17;
          var10 = Math.max(1, param1.wrapText(param7, new int[]{param3}, var18));
          if (this.field_q == 3 &&
            1 == var10) {
            this.field_q = 1;
          }
          this.field_d = new TextLineMetrics[var10];
          if (this.field_q != 0) {
            if (this.field_q == 1) {
              var11 = (this.field_i - var10 * this.field_r >> 1) + param1.field_p;
            } else {
              if (this.field_q != 2) {
                var12 = (this.field_i - this.field_r * var10) / (1 + var10);
                if (var12 < 0) {
                  var12 = 0;
                }
                this.field_r = this.field_r + var12;
                var11 = param1.field_p + var12;
              } else {
                var11 = -(this.field_r * var10) - param1.field_q + this.field_i;
              }
            }
          } else {
            var11 = param1.field_p;
          }
          for (var12Lifetime1 = 0; var10 > var12Lifetime1; var12Lifetime1++) {
            var13 = var17[var12Lifetime1];
            stackIn_37_0 = null;
            stackIn_37_1 = null;
            stackIn_37_2 = var11 - param1.field_p;
            stackIn_37_3 = var11 + param1.field_q;
            if (var13 == null) {
              stackIn_38_0 = null;
              stackIn_38_1 = null;
              stackIn_38_4 = 0;
            } else {
              stackIn_38_0 = null;
              stackIn_38_1 = null;
              stackIn_38_4 = var13.length();
            }
            var14 = new TextLineMetrics(stackIn_37_2, stackIn_37_3, stackIn_38_4);
            var14.field_d[0] = 0;
            if (var13 != null) {
              var14.field_d[var13.length()] = param1.stringWidth(var13);
              stackIn_42_0 = var14;
              stackIn_42_1 = (BitmapFont) (param1);
              stackIn_42_2 = 3853;
              stackIn_42_3 = var13;
              if (param2 == 3) {
                stackIn_43_4 = this.computeJustificationStep((byte) 85, param3, param1.stringWidth(var13), var13);
              } else {
                stackIn_43_4 = 0;
              }
              MeshVertexData.populateTextCharacterOffsets(stackIn_42_0, stackIn_42_1, stackIn_42_2, stackIn_42_3, stackIn_43_4);
            }
            this.field_d[var12Lifetime1] = var14;
            var11 = var11 + param6;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var9 = decompiledCaughtException;
          stackIn_48_0 = var9;
          stackIn_48_1 = new StringBuilder().append("se.L(").append(param0).append(',');
          if (param1 == null) {
            stackIn_49_2 = "null";
          } else {
            stackIn_49_2 = "{...}";
          }
          stackIn_51_1 = ((StringBuilder) (Object) stackIn_48_1).append(stackIn_49_2).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(',').append(param6).append(',');
          if (param7 == null) {
            stackIn_52_2 = "null";
          } else {
            stackIn_52_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_48_0), ((StringBuilder) (Object) stackIn_51_1).append(stackIn_52_2).append(')').toString());
        }
    }

    final static boolean isLeaderboardLoginMode(byte param0) {
        int var1 = 62 % ((param0 - 86) / 37);
        return ModalDialogHost.field_x;
    }

    final void layoutSingleLineRightAligned(String param0, int param1, byte param2, int param3, BitmapFont param4) {
        TextLineMetrics var8 = null;
        TextLineMetrics var9 = null;
        if (param2 <= 126) {
          this.field_i = -18;
        }
        if (param0 == null) {
          this.field_d = null;
          return;
        }
        if (this.field_h == param4 &&
          this.field_k &&
          this.field_v == 2 &&
          this.field_s != null &&
          this.field_s.equals(param0)) {
          return;
        }
        try {
          this.field_h = param4;
          this.field_k = true;
          this.field_v = 2;
          this.field_s = param0;
          var8 = this.initializeSingleLineMetrics(param0, param3, param4, 119);
          var9 = var8;
          var9.field_d[0] = param1 - param4.stringWidth(param0);
          var9.field_d[param0.length()] = param1;
          MeshVertexData.populateTextCharacterOffsets(var9, param4, 3853, param0, 0);
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "se.R(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + param3 + ',' + (param4 != null ? "{...}" : "null") + ')');
        }
    }

    final void layoutSingleLineCentered(BitmapFont param0, String param1, int param2, int param3, int param4) {
        TextLineMetrics var8 = null;
        int var7 = 0;
        if (param1 == null) {
          this.field_d = null;
          return;
        }
        if (param0 == this.field_h &&
          this.field_k &&
          this.field_v == 1 &&
          null != this.field_s &&
          this.field_s.equals(param1)) {
          return;
        }
        try {
          this.field_k = true;
          this.field_v = 1;
          this.field_h = param0;
          var8 = this.initializeSingleLineMetrics(param1, param4, param0, param2 ^ 466572270);
          var7 = param0.stringWidth(param1);
          var8.field_d[0] = -(var7 >> 1) + param3;
          var8.field_d[param1.length()] = param3 + (var7 >> 1);
          if (param2 != 466572161) {
            field_u = 97;
          }
          MeshVertexData.populateTextCharacterOffsets(var8, param0, 3853, param1, 0);
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "se.P(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + param3 + ',' + param4 + ')');
        }
    }

    final void layoutSingleLineLeftAligned(int param0, int param1, byte param2, String param3, BitmapFont param4) {
        TextLineMetrics var7 = null;
        TextLineMetrics var8 = null;
        if (param2 <= 9) {
          return;
        }
        if (param3 == null) {
          this.field_d = null;
          return;
        }
        if (this.field_h == param4 &&
          this.field_k &&
          this.field_v == 0 &&
          this.field_s != null &&
          this.field_s.equals(param3)) {
          return;
        }
        try {
          this.field_s = param3;
          this.field_k = true;
          this.field_v = 0;
          this.field_h = param4;
          var7 = this.initializeSingleLineMetrics(param3, param0, param4, 123);
          var8 = var7;
          var7.field_d[0] = param1;
          var8.field_d[param3.length()] = param4.stringWidth(param3) + param1;
          MeshVertexData.populateTextCharacterOffsets(var8, param4, 3853, param3, 0);
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "se.S(" + param0 + ',' + param1 + ',' + param2 + ',' + (param3 != null ? "{...}" : "null") + ',' + (param4 != null ? "{...}" : "null") + ')');
        }
    }

    final static void configureFullscreenAndInput(boolean param0, int param1) {
        int var2;
        int var2Lifetime1;
        int var2Lifetime2;
        if (0 >= AccountMenuAndOfferState.field_d) {
          if (MouseInput.isOfflineMode(param1 ^ 421)) {
            var2 = 0;
            if (param1 != 480) {
              field_t = (String) null;
            }
            if (NameSuggestionsPanel.field_B == null &&
              LevelFourAndEmailValidation.field_b) {
              AccountServiceResult.showSessionMenu((byte) 61, var2, param0);
              return;
            }
            return;
          }
          var2Lifetime2 = 1;
          if (param1 != 480) {
            field_t = (String) null;
          }
          if (NameSuggestionsPanel.field_B == null &&
            LevelFourAndEmailValidation.field_b) {
            AccountServiceResult.showSessionMenu((byte) 61, var2Lifetime2, param0);
            return;
          }
          return;
        }
        if (null == NameSuggestionsPanel.field_B) {
          MenuSelectionInput.field_a = PendingHighscoreSubmission.createFullscreenCanvas(0, LogoMeshAndSoftwareDrawing.field_e, 0, true, 640, 480);
        } else {
          MenuSelectionInput.field_a = NameSuggestionsPanel.field_B.enterFullscreen(2);
          FullscreenNoticeType.notifyBrowserOfResize(2, (byte) 31);
        }
        if (MenuSelectionInput.field_a == null) {
          var2Lifetime1 = 3;
          if (param1 == 480) {
            if (NameSuggestionsPanel.field_B == null &&
              LevelFourAndEmailValidation.field_b) {
              AccountServiceResult.showSessionMenu((byte) 61, var2Lifetime1, param0);
              return;
            }
            return;
          }
          field_t = (String) null;
        } else {
          var2Lifetime1 = 2;
          CanvasAndAudioSetup.attachCanvasInputListeners(true, MenuSelectionInput.field_a);
          if (param1 != 480) {
            field_t = (String) null;
          }
        }
        if (NameSuggestionsPanel.field_B != null) {
          return;
        }
        if (!LevelFourAndEmailValidation.field_b) {
          return;
        }
        AccountServiceResult.showSessionMenu((byte) 61, var2Lifetime1, param0);
    }

    public RichTextLayout() {
    }

    static {
        field_t = "Members' Benefits";
        field_u = 256;
    }
}
