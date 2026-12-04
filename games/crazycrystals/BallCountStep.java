/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;
import java.util.*;

final class BallCountStep extends BallTallyStep {
    private int field_h;
    private int field_k;
    static PcmSample field_i;
    static boolean field_j;

    public static void releaseDeclaredStaticReferences(int param0) {
        field_i = null;
        int var1 = -52 / ((param0 + 61) / 60);
    }

    final ScoreTallyStep nextTallyStep(byte param0) {
        if (param0 >= -127) {
          this.field_h = 65;
        }
        return (ScoreTallyStep) ((Object) new KeyCountStep());
    }

    final PuzzleTile createTallyDisplayTile(boolean param0, int param1, int param2, int param3, AnimatedScoreTallyPhase param4) {
        RuntimeException var6 = null;
        PuzzleTile stackIn_2_0 = null;
        int stackIn_6_0 = 0;
        PuzzleTile stackIn_7_0 = null;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          this.field_k = this.field_k + param3;
          if (param0) {
            stackIn_2_0 = (PuzzleTile) null;
            return stackIn_2_0;
          }
          this.field_h = this.field_h + 1;
          stackIn_6_0 = (!PlayerResultState.field_a[LaserBeamTile.field_n[param1]].getResultFlag((byte) 107, param2)) ? 25 : 50;
          RegistrationAgreementPane.addTallyScoreAndFloatingLabel(stackIn_6_0, (byte) 107, param1, param4);
          stackIn_7_0 = IsaacRandom.field_g;
          return stackIn_7_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_10_0 = var6;
          stackIn_10_1 = new StringBuilder().append("uk.H(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(')').toString());
        }
    }

    final static void loadCampaignsAndPlayerProgress(int param0) {
        try {
          int var2 = 0;
          Throwable decompiledCaughtException = null;
          int[] var1 = null;
          IOException var1_ref = null;
          int var1_int = 0;
          RuntimeException var1_ref2 = null;
          int var3 = 0;
          int var4 = 0;
          int[] var5 = null;
          int[] var6 = null;
          int[] var7 = null;
          int var1_intLifetime1;
          var4 = CrazyCrystals.field_B;
          try {
            try {
              if (param0 != -9762) {
                BallCountStep.releaseDeclaredStaticReferences(-48);
              }
              if (null == ModalDialogHost.field_z[0]) {
                ModalDialogHost.field_z[0] = WeightedLruCache.readCampaignLevels(0, (InputStream) ((Object) new ByteArrayInputStream(BombClearingBonus.field_k.getFileByName(7693, "tutorial.ccl", ""))), ServiceAcknowledgment.field_g);
                SecondaryIntrusiveHashTable.resetFrameTimingHistory(125);
              }
              if (DelayedIncomingPacket.field_l > 0) {
                if (null == ModalDialogHost.field_z[2]) {
                  if (KeyTallyStep.field_f == null) {
                    KeyTallyStep.field_f = ServicePayloadRequest.queueCampaignKeyRequest(param0 + 9762, 0, 2, 5);
                  }
                  var7 = KeyTallyStep.field_f.field_j;
                  var6 = var7;
                  var5 = var6;
                  var1 = var5;
                  if (var1 == null) {
                    return;
                  }
                  ModalDialogHost.field_z[1] = WeightedLruCache.readCampaignLevels(PlayerAndAccountResultSupport.bitwiseXor(param0, -9762), (InputStream) ((Object) new ByteArrayInputStream(LoginCredentials.field_g.getFileByNameWithKeys(false, var7, "puzzle1p.ccl", ""))), MirrorTile.field_r);
                  ModalDialogHost.field_z[2] = WeightedLruCache.readCampaignLevels(0, (InputStream) ((Object) new ByteArrayInputStream(LoginCredentials.field_g.getFileByNameWithKeys(false, var7, "puzzle2p.ccl", ""))), GameCanvas.field_e);
                  ModalDialogHost.field_z[3] = WeightedLruCache.readCampaignLevels(param0 + 9762, (InputStream) ((Object) new ByteArrayInputStream(LoginCredentials.field_g.getFileByNameWithKeys(false, var7, "puzzle3p.ccl", ""))), ArchiveIndex.field_c);
                  ModalDialogHost.field_z[4] = WeightedLruCache.readCampaignLevels(0, (InputStream) ((Object) new ByteArrayInputStream(LoginCredentials.field_g.getFileByNameWithKeys(false, var7, "arcade1p.ccl", ""))), FloatingScoreLabel.field_k);
                  KeyTallyStep.field_f = null;
                  LoginCredentials.field_g = null;
                  SecondaryIntrusiveHashTable.resetFrameTimingHistory(105);
                }
              } else {
                if (ModalDialogHost.field_z[1] == null) {
                  ModalDialogHost.field_z[1] = WeightedLruCache.readCampaignLevels(0, (InputStream) ((Object) new ByteArrayInputStream(BombClearingBonus.field_k.getFileByName(7693, "puzzle1p.ccl", ""))), MirrorTile.field_r);
                  SecondaryIntrusiveHashTable.resetFrameTimingHistory(param0 ^ -9800);
                }
              }
              BombClearingBonus.field_k = null;
            } catch (java.io.IOException decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var1_ref = (IOException) (Object) decompiledCaughtException;
              throw new RuntimeException(var1_ref.getMessage());
            }
            if (!CampaignProgressLoadState.field_b &&
              !CampaignAndOfflineSupport.isOfflinePlayActive(-39)) {
              if (null == InteractiveWidget.field_u) {
                InteractiveWidget.field_u = new CampaignProgressRequest[5];
                for (var1_int = 0; var1_int < 5; var1_int++) {
                  InteractiveWidget.field_u[var1_int] = PositionedTileEntity.queueCampaignProgressRequest(var1_int, 1, (byte) 65, 5);
                }
              }
              var1_intLifetime1 = 1;
              for (var2 = 0; var2 < 5; var2++) {
                if (InteractiveWidget.field_u[var2] != null &&
                  InteractiveWidget.field_u[var2].field_h) {
                  if (InteractiveWidget.field_u[var2].field_g[0] > FrameTimer.field_b[var2]) {
                    var3 = InteractiveWidget.field_u[var2].field_g[0] - FrameTimer.field_b[var2];
                    MusicPatchPcmStream.field_n = MusicPatchPcmStream.field_n - var3;
                    LabeledWidgetContainer.field_F = LabeledWidgetContainer.field_F - 2 * var3;
                    AdvanceLevelAfterTallyPhase.field_f = AdvanceLevelAfterTallyPhase.field_f - var3 * 2;
                    FrameTimer.field_b[var2] = InteractiveWidget.field_u[var2].field_g[0];
                  }
                  InteractiveWidget.field_u[var2] = null;
                }
                if (InteractiveWidget.field_u[var2] != null) {
                  var1_intLifetime1 = 0;
                }
              }
              if (var1_intLifetime1 != 0) {
                CampaignProgressLoadState.field_b = true;
                InteractiveWidget.field_u = null;
              }
            }
            if (!BouncyBall.field_y) {
              if (CampaignAndOfflineSupport.isOfflinePlayActive(-63)) {
                return;
              }
              if (null == NetworkGameClient.field_p) {
                NetworkGameClient.field_p = BufferedRandomAccessFile.queueProfileDataRequest((byte) 121, 4);
              }
              if (NetworkGameClient.field_p.field_k) {
                StyledWidgetRenderer.field_s = NetworkGameClient.field_p.field_f;
                InteractiveWidget.field_y = InteractiveWidget.field_y & ~StyledWidgetRenderer.field_s;
                BouncyBall.field_y = true;
                StyledWidgetRenderer.field_s = StyledWidgetRenderer.field_s + InteractiveWidget.field_y;
                NetworkGameClient.field_p = null;
                return;
              }
            }
            return;
          } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            var1_ref2 = (RuntimeException) (Object) decompiledCaughtException;
            throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) var1_ref2), "uk.J(" + param0 + ')');
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    BallCountStep() {
        this.field_h = 0;
        this.field_k = 0;
    }

    final void playQueuedTallySounds(byte param0) {
        int var2 = -37 % ((param0 - 29) / 42);
        TextLayout.field_d.playSampleWithPan(HighScoreAndQuickChatSupport.field_d, 100, 48 * (KeyTile.field_m * this.field_h), this.field_k / this.field_h);
        this.field_h = 0;
        this.field_k = 0;
    }

    final void applyRemainingTallyPoints(boolean param0, int param1, int param2, int param3) {
        int var6 = CrazyCrystals.field_B;
        param2 = param2 + param3;
        if (!param0) {
          field_j = false;
        }
        while (param2 > param3) {
          KeyTallyStep.field_g[param1] = KeyTallyStep.field_g[param1] + (PlayerResultState.field_a[LaserBeamTile.field_n[param1]].getResultFlag((byte) 92, param3) ? 50 : 25);
          param3++;
        }
    }

    final static EmailValidationError validateEmailTopLevelDomain(byte param0, String param1) {
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        Object stackIn_9_0 = null;
        EmailValidationError stackIn_12_0 = null;
        RuntimeException stackIn_15_0 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        RuntimeException decompiledCaughtException = null;
        var5 = CrazyCrystals.field_B;
        try {
          var2_int = param1.length();
          if (param0 < 43) {
            BallCountStep.loadCampaignsAndPlayerProgress(38);
          }
          var3 = 0;
          while (true) {
            if (var3 >= var2_int) {
              stackIn_12_0 = OffsetEntityTile.field_m;
              return stackIn_12_0;
            }
            var4 = param1.charAt(var3);
            if (var4 < 48) {
              return null;
            }
            if (var4 <= 57) {
              var3++;
              continue;
            }
            break;
          }
          stackIn_9_0 = null;
          return (EmailValidationError) (stackIn_9_0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_15_0 = var2;
          stackIn_15_1 = new StringBuilder().append("uk.E(").append(param0).append(',');
          if (param1 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_15_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(')').toString());
        }
    }

    static {
        field_j = false;
    }
}
