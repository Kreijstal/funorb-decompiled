/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

abstract class ResultScene {
    static PlatformTaskDispatcher field_a;

    final static boolean pollLoginConnection(byte param0, boolean param1) {
        try {
          boolean decompiledRegionSelector0 = false;
          Throwable decompiledCaughtException = null;
          try {
            if (PlayerAnimationSprites.field_b == null) {
              PlayerAnimationSprites.field_b = ClientServicesAndAudioState.field_b.requestDirectSocket(LevelLostExitPhase.field_j, false, ContactSortAndLevelState.field_a);
            }
            if (PlayerAnimationSprites.field_b.status == 0) {
              return false;
            }
            if (param0 != -19) {
              field_a = (PlatformTaskDispatcher) null;
            }
            long dupTemp$1 = ClientClockSupport.correctedCurrentTimeMillis((byte) -29);
            QuickChatPhrase.field_p = dupTemp$1;
            MidiPcmStream.field_y = dupTemp$1;
            if (PlayerAnimationSprites.field_b.status == 1) {
              try {
                FieldValidationState.field_c = new BufferedSocket((java.net.Socket) (PlayerAnimationSprites.field_b.result), ClientServicesAndAudioState.field_b);
                HighScoreNameEntry.field_f.position = 0;
                CipherPacketBuffer var2 = ConfirmedEmailAvailabilityValidator.field_n;
                var2.position = 0;
                int stackIn_14_0 = (!param1) ? -1 : -2;
                CheckboxRenderer.field_m = stackIn_14_0;
                PositionedTileEntity.field_n = stackIn_14_0;
                Bzip2State.field_u = stackIn_14_0;
                ScoreTallyRevealPhase.field_k = HighScoreAndQuickChatSupport.field_a;
                EmailFormatValidator.writeConnectionHandshakeHeader(SpriteGeometry.field_r, GuestAccountMenu.field_f, 12, (PacketBuffer) ((Object) HighScoreNameEntry.field_f), ProgressDialog.field_T);
                HighScoreTableRequest.flushGameConnectionOutput(-1, (byte) -48);
                decompiledRegionSelector0 = false;
              } catch (java.io.IOException decompiledCaughtParameter0) {
                decompiledCaughtException = decompiledCaughtParameter0;
                IOException iOException = (IOException) (Object) decompiledCaughtException;
                ScoreTallyRevealPhase.field_k = HighScoreNameEntry.field_c;
                decompiledRegionSelector0 = !(CrazyCrystals.field_B == 0);
              }
              if (decompiledRegionSelector0) {
                ScoreTallyRevealPhase.field_k = HighScoreNameEntry.field_c;
              }
            } else {
              ScoreTallyRevealPhase.field_k = HighScoreNameEntry.field_c;
            }
            PlayerAnimationSprites.field_b = null;
            return true;
          } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            RuntimeException var2_ref = (RuntimeException) (Object) decompiledCaughtException;
            throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) var2_ref), "te.D(" + param0 + ',' + param1 + ')');
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    abstract void drawResultScene(int param0);

    abstract ResultScene updateResultScene(byte param0);

    ResultScene() {
        try {
          SecondCrystalTallyStep.setBoardMusicTrack(0, (String) null, (byte) 120);
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "te.<init>()");
        }
    }

    void disposeResultScene(int param0) {
        try {
          if (param0 != -1) {
            field_a = (PlatformTaskDispatcher) null;
          }
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "te.B(" + param0 + ')');
        }
    }

    final static void layoutJustifiedTextOffsets(TextLineMetrics param0, int param1, String param2, byte param3, BitmapFont param4) {
        String stackIn_30_2 = null;
        String stackIn_34_2 = null;
        String stackIn_38_2 = null;
        int var9 = CrazyCrystals.field_B;
        try {
          int var5_int = 0;
          int var6 = -1;
          if (param3 != -95) {
            ResultScene.clearPlatformServicesReference((byte) -90);
          }
          int var7 = 1;
          while (var7 < param2.length()) {
            int var8 = param2.charAt(var7);
            if (var9 != 0) {
              return;
            }
            if (var8 == 60) {
              var6 = (var5_int >> 8) - (-param0.field_e[0] - param4.stringWidth(param2.substring(0, var7)));
            }
            if (-1 != var6) {
              param0.field_e[var7] = var6;
            } else {
              if (var8 == 32) {
                var5_int = var5_int + param1;
              }
              param0.field_e[var7] = (var5_int >> 8) - (-param0.field_e[0] - param4.stringWidth(param2.substring(0, var7 + 1))) - param4.charWidth((char) var8);
            }
            if (var8 == 62) {
              var6 = -1;
            }
            var7++;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException var5 = decompiledCaughtParameter0;
          RuntimeException stackIn_29_0 = var5;
          StringBuilder stackIn_29_1 = new StringBuilder().append("te.F(");
          if (param0 == null) {
            stackIn_30_2 = "null";
          } else {
            stackIn_30_2 = "{...}";
          }
          StringBuilder stackIn_33_1 = ((StringBuilder) (Object) stackIn_29_1).append(stackIn_30_2).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_34_2 = "null";
          } else {
            stackIn_34_2 = "{...}";
          }
          StringBuilder stackIn_37_1 = ((StringBuilder) (Object) stackIn_33_1).append(stackIn_34_2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_38_2 = "null";
          } else {
            stackIn_38_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_29_0), ((StringBuilder) (Object) stackIn_37_1).append(stackIn_38_2).append(')').toString());
        }
    }

    public static void clearPlatformServicesReference(byte param0) {
        try {
          int var1_int = 127 % ((param0 - 26) / 59);
          field_a = null;
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "te.A(" + param0 + ')');
        }
    }

    static {
    }
}
