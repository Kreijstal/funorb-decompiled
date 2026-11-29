/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

final class CheckboxWidget extends InteractiveWidget {
    static Sprite[] field_T;
    static boolean field_Q;
    static volatile long field_R;
    static int field_S;
    static QuickChatFieldType field_P;
    static int field_O;

    CheckboxWidget(String param0, WidgetEventListener param1, boolean param2) {
        this(param0, param1);
        try {
          this.field_D = param2 ? true : false;
        } catch (RuntimeException runtimeException) {
          throw LocalizedClientText.wrapException((Throwable) ((Object) runtimeException), "hc.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ')');
        }
    }

    final static void playPositionalSoundEffect(int param0, int param1, int param2, int param3, int param4, int param5, int param6, int param7) {
        PcmSample var8 = TextHotspotBounds.field_i[param3][param5][param2];
        int var9 = ContactEntry.getDistanceAttenuatedVolume(param3, param7, param6, param2, 125, param1, param5, param4);
        if (param0 < 20) {
          CheckboxWidget.readHighscoreResponse((byte) -55);
        }
        if (var9 <= 0) {
          return;
        }
        if (var8 == null) {
          return;
        }
        ClientTimingAndPlayback.playSoundEffectAtRate(-120, var8, var9);
    }

    final static void writeClientRandomSeed(PacketBuffer param0, byte param1) {
        try {
          int var4 = 0;
          byte[] var2 = null;
          int var3_int = 0;
          Exception var3 = null;
          int var5 = 0;
          byte[] var6 = null;
          RuntimeException stackIn_20_0 = null;
          StringBuilder stackIn_20_1 = null;
          String stackIn_21_2 = null;
          Throwable decompiledCaughtException = null;
          RuntimeException var2_ref = null;
          var5 = TorChallenge.field_F ? 1 : 0;
          try {
            if (param1 != -13) {
              field_S = 50;
            }
            var6 = new byte[24];
            var2 = var6;
            if (null != GameConnectionState.field_d) {
              try {
                GameConnectionState.field_d.seek(0L, 0);
                GameConnectionState.field_d.readFully((byte) -128, var6);
                for (var3_int = 0; var3_int < 24; var3_int++) {
                  if (var2[var3_int] == 0) {
                    continue;
                  }
                  break;
                }
                if (24 <= var3_int) {
                  throw new IOException();
                }
              } catch (java.lang.Exception decompiledCaughtParameter0) {
                decompiledCaughtException = decompiledCaughtParameter0;
                var3 = (Exception) (Object) decompiledCaughtException;
                for (var4 = 0; 24 > var4; var4++) {
                  var2[var4] = (byte)-1;
                }
              }
              param0.writeBytes(24, 0, var2, -16384);
            } else {
              param0.writeBytes(24, 0, var2, -16384);
            }
            return;
          } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            var2_ref = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_20_0 = var2_ref;
            stackIn_20_1 = new StringBuilder().append("hc.AA(");
            if (param0 == null) {
              stackIn_21_2 = "null";
            } else {
              stackIn_21_2 = "{...}";
            }
            throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_20_0), ((StringBuilder) (Object) stackIn_20_1).append(stackIn_21_2).append(',').append(param1).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final static void configureMembershipPricingLayout(int param0, int param1, int param2, int param3, int param4, int param5, int param6, int param7, Sprite param8) {
        ImageProducerRasterBuffer.field_u = param5;
        RosterEntryAndVolumeSupport.field_d = param8;
        MenuSelectionInput.field_f = param3;
        GameProgressAndPlayerNameSupport.field_b = param6;
        if (param1 < 86) {
          return;
        }
        try {
          ModalDialogHost.field_J = param0;
          IterableNodeHashTable.field_f = param4;
          RosterEntryAndVolumeSupport.field_k = param7;
          PasswordValidator.field_t = param2;
        } catch (RuntimeException runtimeException) {
          throw LocalizedClientText.wrapException((Throwable) ((Object) runtimeException), "hc.EA(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ',' + param6 + ',' + param7 + ',' + (param8 != null ? "{...}" : "null") + ')');
        }
    }

    final static void readHighscoreResponse(byte param0) {
        int var8_int = 0;
        String[][] dupTemp$0 = null;
        long[][] dupTemp$1 = null;
        int[][] dupTemp$2 = null;
        int var19 = 0;
        int incrementValue$3 = 0;
        int incrementValue$4 = 0;
        int incrementValue$5 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        int var2 = 0;
        int var3 = 0;
        long var4 = 0L;
        HighscoreQuery var4_ref_ae = null;
        int var5 = 0;
        HighscoreSubmission var6 = null;
        int var6_int = 0;
        int var7 = 0;
        String[][] var8 = null;
        String[][] var9 = null;
        long[][] var10 = null;
        int[][] var11 = null;
        int var12 = 0;
        int var13 = 0;
        int var14 = 0;
        int var15 = 0;
        int var16 = 0;
        int var17 = 0;
        int var18 = 0;
        int var20 = 0;
        String var21 = null;
        long var22 = 0L;
        int var24 = 0;
        int var25 = 0;
        int var26 = 0;
        IsaacPacketBuffer var28 = null;
        int var3Lifetime1;
        int var25Lifetime1;
        int var25Lifetime2;
        var26 = TorChallenge.field_F ? 1 : 0;
        try {
          var28 = ClientTimingAndPacketState.field_b;
          var2 = var28.readUnsignedByte(-105);
          if (param0 != -117) {
            CheckboxWidget.shouldDrawStartupScreen((byte) -46);
          }
          if (var2 == 0) {
            var3 = var28.readUnsignedShort(false);
            var4_ref_ae = (HighscoreQuery) (LevelResultSubmission.field_t.first((byte) -110));
            while (var4_ref_ae != null) {
              if (var4_ref_ae.field_o != var3) {
                var4_ref_ae = (HighscoreQuery) (LevelResultSubmission.field_t.next(-270));
                continue;
              }
              break;
            }
            if (var4_ref_ae == null) {
              GameSocketAndScoreSupport.closeGameSocket(-127);
              return;
            }
            var5 = var28.readUnsignedByte(-127);
            if (var5 != 0) {
              var6_int = var4_ref_ae.field_r;
              MarkedSliderRenderer.field_b[0].field_e = false;
              var7 = var4_ref_ae.field_q;
              MarkedSliderRenderer.field_b[0].field_g = LevelDecoder.field_a;
              MarkedSliderRenderer.field_b[0].field_a = null;
              for (var8_int = 1; var5 > var8_int; var8_int++) {
                MarkedSliderRenderer.field_b[var8_int].field_g = var28.readString(false);
                MarkedSliderRenderer.field_b[var8_int].field_e = false;
                if (var28.readUnsignedByte(-121) == 1) {
                  MarkedSliderRenderer.field_b[var8_int].field_a = var28.readString(false);
                } else {
                  MarkedSliderRenderer.field_b[var8_int].field_a = null;
                }
              }
              dupTemp$0 = new String[3][var6_int];
              var4_ref_ae.field_i = dupTemp$0;
              var8 = dupTemp$0;
              var9 = new String[3][var6_int];
              dupTemp$1 = new long[3][var6_int];
              var4_ref_ae.field_t = dupTemp$1;
              var10 = dupTemp$1;
              dupTemp$2 = new int[3][var7 * var6_int];
              var4_ref_ae.field_l = dupTemp$2;
              var11 = dupTemp$2;
              var12 = 0;
              var13 = 0;
              var14 = 0;
              var15 = 0;
              var16 = 0;
              var17 = 0;
              var18 = var28.readUnsignedByte(param0 + 25);
              if (0 < var18) {
                for (var19 = 0; var19 < var18; var19++) {
                  var20 = var28.readUnsignedByte(-85);
                  var21 = MarkedSliderRenderer.field_b[var20].field_g;
                  var22 = var28.readLong(-120);
                  var24 = var28.position;
                  if (var19 < var6_int) {
                    var8[0][var12] = var21;
                    var9[0][var12] = MarkedSliderRenderer.field_b[var20].field_a;
                    var10[0][var12] = var22;
                    var12++;
                    for (var25 = 0; var7 > var25; var25++) {
                      incrementValue$3 = var15;
                      var15++;
                      var11[0][incrementValue$3] = var28.readInt(51);
                    }
                  }
                  if (var21 != null &&
                    IndexedSpriteState.matchesLocalDisplayName(var21, 26691)) {
                    var8[1][var13] = LevelDecoder.field_a;
                    var9[1][var13] = null;
                    var10[1][var13] = var22;
                    var13++;
                    var28.position = var24;
                    for (var25Lifetime1 = 0; var25Lifetime1 < var7; var25Lifetime1++) {
                      incrementValue$4 = var16;
                      var16++;
                      var11[1][incrementValue$4] = var28.readInt(46);
                    }
                  }
                  if (var6_int > var14 &&
                    !MarkedSliderRenderer.field_b[var20].field_e) {
                    MarkedSliderRenderer.field_b[var20].field_e = true;
                    var8[2][var14] = var21;
                    var9[2][var14] = MarkedSliderRenderer.field_b[var20].field_a;
                    var10[2][var14] = var22;
                    var14++;
                    var28.position = var24;
                    for (var25Lifetime2 = 0; var7 > var25Lifetime2; var25Lifetime2++) {
                      incrementValue$5 = var17;
                      var17++;
                      var11[2][incrementValue$5] = var28.readInt(param0 + 158);
                    }
                  }
                }
              }
            }
            var4_ref_ae.field_n = true;
            var4_ref_ae.unlink(true);
            return;
          }
          if (var2 == 1) {
            var3Lifetime1 = var28.readUnsignedShort(false);
            var4 = var28.readLong(param0 ^ 95);
            var6 = (HighscoreSubmission) (NoticeAndArchiveSupport.field_g.first((byte) 1));
            while (var6 != null) {
              if (var6.field_l != var3Lifetime1) {
                var6 = (HighscoreSubmission) (NoticeAndArchiveSupport.field_g.next(-270));
                continue;
              }
              break;
            }
            if (var6 == null) {
              GameSocketAndScoreSupport.closeGameSocket(-99);
              return;
            }
            var6.field_x = var4;
            var6.unlink(true);
            return;
          }
          WhirlpoolHasher.reportClientError("HS1: " + PacketDiagnostics.formatIncomingPacketDiagnostics(param0 - 13182), (Throwable) null, (byte) -92);
          GameSocketAndScoreSupport.closeGameSocket(-89);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var1), "hc.BA(" + param0 + ')');
        }
    }

    private CheckboxWidget(String param0, WidgetEventListener param1) {
        this(param0, ArchiveProvider.field_e.field_f, param1);
        try {
          this.field_q = ArchiveProvider.field_e.field_l;
        } catch (RuntimeException runtimeException) {
          throw LocalizedClientText.wrapException((Throwable) ((Object) runtimeException), "hc.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    public static void clearDeclaredStaticReferences(int param0) {
        field_T = null;
        field_P = null;
        if (param0 > -23) {
          field_P = (QuickChatFieldType) null;
        }
    }

    final static boolean shouldDrawStartupScreen(byte param0) {
        int var1;
        boolean stackIn_7_0 = false;
        boolean decompiledFrameRemainder0 = true;
        var1 = -73 % ((param0 + 52) / 54);
        if (NameSuggestionsPanel.field_K >= 20 &&
          GuestPlayConfirmationForm.isMainUiReady((byte) -108) && (!(0 < DraggableWidgetContainer.field_H) ||
          LevelDecoder.isLoginReadinessCheckSatisfied((byte) -119))) {
          stackIn_7_0 = false;
          decompiledFrameRemainder0 = false;
        }
        else {
          stackIn_7_0 = true;
        }
        return stackIn_7_0;
    }

    private CheckboxWidget(String param0, WidgetRenderer param1, WidgetEventListener param2) {
        super(param0, param1, param2);
        try {
          this.field_q = ArchiveProvider.field_e.field_l;
        } catch (RuntimeException runtimeException) {
          throw LocalizedClientText.wrapException((Throwable) ((Object) runtimeException), "hc.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    final void activateFromInput(int param0, int param1, int param2, int param3) {
        this.field_D = !this.field_D ? true : false;
        super.activateFromInput(param0, param1 ^ 0, param2, param3);
        if (param1 != -13461) {
          field_Q = true;
        }
    }

    static {
        field_Q = false;
        field_R = 0L;
        field_P = new QuickChatFieldType(7, 0, 1, 1);
    }
}
