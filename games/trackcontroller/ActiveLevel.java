/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ActiveLevel extends LevelGrid {
    private Sprite field_ab;
    private int field_W;
    private int field_U;
    static int field_V;
    private int field_Y;
    private int field_r;
    private int field_cb;
    private int phase;
    private int field_C;
    private MenuSelectionState field_A;
    private int field_X;
    private int field_x;
    private int field_R;
    int score;
    private String field_L;
    private boolean field_F;
    private IntrusiveDeque movingBlocks;
    private int playerColumn;
    static int[] field_H;
    private int field_q;
    private int field_T;
    private int field_s;
    private int field_G;
    private LevelData level;
    private int field_E;
    private int field_t;
    private int field_p;
    static int field_P;
    private int field_v;
    private long field_w;
    private int field_bb;
    private String field_y;
    private int playerRow;
    static int[] field_B;
    private IntrusiveDeque field_M;
    private int field_N;
    private boolean field_z;
    private boolean field_K;
    private LevelView field_u;

    private final void unlockAchievement(int param0, int param1, int param2) {
        if (param2 != -5383) {
          return;
        }
        int var4 = 1 << param1;
        if ((PendingAchievementQuery.field_l & var4) != 0) {
          return;
        }
        PendingAchievementQuery.field_l = PendingAchievementQuery.field_l | var4;
        IntHashTable.field_e = IntHashTable.field_e | var4;
        this.field_s = this.field_s | var4;
        PlayerNameAndScoreState.field_d.addLast((byte) -123, new PendingAchievementSubmission(param1, param0, this.field_R, this.field_bb, this.field_cb, this.field_E));
    }

    private final void advanceMovingBlock(IntrusiveDeque param0, int param1, IntrusiveDeque param2, MovingBlock param3) {
        int stackIn_9_0 = 0;
        int stackIn_12_1 = 0;
        RuntimeException stackIn_19_0 = null;
        StringBuilder stackIn_19_1 = null;
        String stackIn_20_2 = null;
        StringBuilder stackIn_22_1 = null;
        String stackIn_23_2 = null;
        StringBuilder stackIn_25_1 = null;
        String stackIn_26_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var5 = null;
        int var6 = 0;
        var6 = TrackController.field_F ? 1 : 0;
        try {
          if (!param3.advance(param1 - 3045)) {
            param3.unlink(-68);
            this.tileFlags[param3.row][param3.column] = RandomAccessCacheFile.bitwiseAnd(this.tileFlags[param3.row][param3.column], ~this.getOutgoingMovementFlag(16384, param3.columnStep, param3.rowStep));
            param3.completeStep(param1 ^ 3098);
            this.tileFlags[param3.row][param3.column] = param3.tileValue;
            if (param3.tileValue == 38) {
              this.playerRow = param3.row;
              this.playerColumn = param3.column;
              stackIn_9_0 = (this.playerRow != this.field_G) ? 0 : 1;
              if (this.field_x != this.playerColumn) {
                stackIn_12_1 = 0;
              } else {
                stackIn_12_1 = 1;
              }
              if ((stackIn_9_0 ^ stackIn_12_1) == 0) {
                this.field_G = -1;
                this.field_x = -1;
              }
            } else {
              if (this.floorKind[param3.row][param3.column] == 1) {
                param2.addLast((byte) -118, param3);
              } else {
                param0.addLast((byte) -123, param3);
              }
            }
          }
          if (param1 != 3098) {
            this.field_C = 32;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_19_0 = var5;
          stackIn_19_1 = new StringBuilder().append("ri.BA(");
          if (param0 == null) {
            stackIn_20_2 = "null";
          } else {
            stackIn_20_2 = "{...}";
          }
          stackIn_22_1 = ((StringBuilder) (Object) stackIn_19_1).append(stackIn_20_2).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_23_2 = "null";
          } else {
            stackIn_23_2 = "{...}";
          }
          stackIn_25_1 = ((StringBuilder) (Object) stackIn_22_1).append(stackIn_23_2).append(',');
          if (param3 == null) {
            stackIn_26_2 = "null";
          } else {
            stackIn_26_2 = "{...}";
          }
          throw LevelGrid.toClientException((Throwable) ((Object) stackIn_19_0), ((StringBuilder) (Object) stackIn_25_1).append(stackIn_26_2).append(')').toString());
        }
    }

    private final int getLayoutTrackValue(byte param0, int param1) {
        int stackIn_7_0 = 0;
        if (param0 <= 105) {
          this.field_L = (String) null;
        }
        if (param1 != 38 &&
          (32640 & param1) == 0) {
          stackIn_7_0 = -65 & param1;
        } else {
          stackIn_7_0 = 0;
        }
        return stackIn_7_0;
    }

    private final int getLayoutTrackValueAt(int[][] param0, int param1, int param2, int param3) {
        RuntimeException var5 = null;
        int stackIn_6_0 = 0;
        int stackIn_10_0 = 0;
        RuntimeException stackIn_13_0 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param3 >= 0 &&
            param0.length > param3 &&
            0 <= param1) {
            if (param0[param3].length <= param1) {
              return 0;
            }
            if (param2 != 21278) {
              field_B = (int[]) null;
            }
            stackIn_10_0 = this.getLayoutTrackValue((byte) 110, param0[param3][param1]);
            return stackIn_10_0;
          }
          stackIn_6_0 = 0;
          return stackIn_6_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_13_0 = var5;
          stackIn_13_1 = new StringBuilder().append("ri.HA(");
          if (param0 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw LevelGrid.toClientException((Throwable) ((Object) stackIn_13_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    private final void setPhase(int param0, int param1) {
        int var8 = 0;
        int var3;
        int var4;
        int var5;
        int var6;
        int var7;
        PendingProgressSubmission var7_ref_dh;
        int var9;
        int var6Lifetime1;
        var9 = TrackController.field_F ? 1 : 0;
        if (param0 != 247) {
          return;
        }
        var3 = BufferedSocket.field_c[this.field_bb & 7][this.field_E & 7];
        this.field_R = this.field_R - var3 * this.field_E;
        this.field_cb = this.field_cb + var3;
        this.field_bb = this.field_bb + var3;
        if (param1 == this.phase) {
          return;
        }
        this.field_v = this.tickCount;
        this.phase = param1;
        var7 = this.phase;
        if (var7 == 2) {
          RotarySelectionButton.playMidiScore(false, Model.field_P[2], param0 ^ 503);
          IndexedSoundEffects.playIndexedSoundEffectWithIntGuard(-68, 3);
          var4 = this.field_X >> 1;
          var5 = this.level.field_v + var4;
          this.field_R = this.field_R + var5;
          this.score = this.score + var5;
          this.field_y = PendingProgressSubmission.substituteIndexedPlaceholders((byte) -127, new String[]{Integer.toString(this.level.field_v), Integer.toString(var4), Integer.toString(var5)}, QuickChatPhraseDefinition.field_o);
          this.field_Y = 156;
          var6 = DisplayNameSelectionPanel.font.stringWidth(this.field_y) + 4;
          if (this.field_Y < var6) {
            this.field_Y = var6 + var6 % 26;
            this.field_Y = this.field_Y - this.field_Y % 26;
          }
          if (!this.field_F) {
            this.field_p = 0;
          } else {
            this.field_L = RandomAccessCacheFile.field_e + (var5 << 1);
            this.score = this.score + var5;
            this.field_R = this.field_R + var5;
            this.field_p = this.field_p + 1;
            var6Lifetime1 = 4 + DisplayNameSelectionPanel.font.stringWidth(this.field_L);
            if (this.field_Y < var6Lifetime1) {
              this.field_Y = var6Lifetime1 % 26 + var6Lifetime1;
              this.field_Y = this.field_Y - this.field_Y % 26;
            }
          }
          if (PasswordValidator.isResourceSelectionEnabled(0, true)) {
            this.field_W = this.field_W + 1;
          }
          this.field_t = -this.field_Y;
          if (this.level.levelIndex == LevelCatalog.levels.length) {
            this.showScoreSubmissionDialog(63);
          }
          if (Math.abs(this.score) > this.field_T) {
            AccountRegistrationPanel.startIndexedSoundEffectLoop(-1, 10, 23636);
          }
          this.field_A.resetSelection(-1, this.field_A.field_a, (byte) 100);
          if (ArchiveIndex.field_i + 1 == this.level.levelIndex) {
            ArchiveIndex.field_i = this.level.levelIndex;
            var7_ref_dh = new PendingProgressSubmission(0, -1 + this.level.levelIndex, this.field_R, this.field_bb, this.field_cb, this.field_E);
            if (!ProgressMessageDialog.isGuestSession(param0 - 205)) {
              CrossMarkCheckboxRenderer.enqueueAndWriteProgressSubmission(var7_ref_dh, 5, -124);
            } else {
              MenuSelectionState.field_h.addLast((byte) -97, var7_ref_dh);
            }
          }
          if (ArchiveIndex.field_i != 5) {
            if (10 != ArchiveIndex.field_i) {
              if (ArchiveIndex.field_i != 20) {
                if (ArchiveIndex.field_i == 30) {
                  this.unlockAchievement(252, 3, -5383);
                }
              } else {
                this.unlockAchievement(253, 2, param0 - 5630);
              }
            } else {
              this.unlockAchievement(254, 1, param0 ^ -5618);
            }
          } else {
            this.unlockAchievement(255, 0, param0 ^ -5618);
          }
          if (this.field_p != 5) {
            if (10 == this.field_p) {
              this.unlockAchievement(250, 5, param0 - 5630);
            } else {
              if (this.field_p == 20) {
                this.unlockAchievement(249, 6, -5383);
              } else {
                if (30 == this.field_p) {
                  this.unlockAchievement(248, 7, -5383);
                }
              }
            }
          } else {
            this.unlockAchievement(251, 4, param0 - 5630);
          }
          if (this.score < 100000) {
            if (50000 > this.score) {
              if (this.score < 25000) {
                if (this.score >= 10000) {
                  this.unlockAchievement(247, 8, -5383);
                }
              } else {
                this.unlockAchievement(246, 9, -5383);
              }
            } else {
              this.unlockAchievement(245, 10, param0 - 5630);
            }
          } else {
            this.unlockAchievement(244, 11, -5383);
          }
          if (PasswordValidator.isResourceSelectionEnabled(0, true) &&
            20 == this.field_W) {
            this.unlockAchievement(243, 12, param0 - 5630);
          }
          for (var7 = 0; var7 < 16; var7++) {
            for (var8 = 0; var8 < 16; var8++) {
              this.tileFlags[var7][var8] = RandomAccessCacheFile.bitwiseAnd(this.tileFlags[var7][var8], -32641);
            }
          }
          this.field_u = new LevelView(this.floorKind, this.tileFlags, this.targetLayout, 16, 48, true);
          this.field_u.tickCount = this.tickCount;
          return;
        }
        return;
    }

    private final int getIncomingMovementFlag(int param0, byte param1, int param2) {
        int var4;
        if (param1 >= -29) {
          ActiveLevel.finishAccountRequest(-34);
        }
        var4 = param0 + param2 * 2;
        if (var4 == -1) {
          return 128;
        }
        if (var4 == 1) {
          return 1024;
        }
        if (var4 == -2) {
          return 512;
        }
        if (var4 == 2) {
          return 256;
        }
        throw new IllegalStateException();
    }

    public static void resetStaticState(int param0) {
        field_B = null;
        field_H = null;
        if (param0 > -27) {
          field_V = -43;
        }
    }

    ActiveLevel() {
        super(true, 16, 48);
        this.field_W = 0;
        this.field_U = -1;
        this.field_r = -1;
        this.field_cb = 4194336;
        this.field_x = -1;
        this.field_E = -17;
        this.field_R = 0;
        this.field_t = -1000;
        this.field_G = -1;
        this.field_p = 0;
        this.field_F = true;
        this.field_bb = 16777219;
        this.field_A = new MenuSelectionState(1);
        this.field_z = false;
        this.field_bb = GrowableIntArray.field_b.levelIndex;
        this.field_R = -692867528;
        this.field_cb = 640022790;
        this.field_E = 0;
        this.loadLevel(GrowableIntArray.field_b, 42);
    }

    private final void tickLevelCompletion(int param0, boolean param1) {
        int discarded$0 = 0;
        int var3;
        int var4;
        int var5;
        int var6;
        int var4Lifetime1;
        var6 = TrackController.field_F ? 1 : 0;
        if (this.field_u != null) {
          this.field_u.tick(true, 105);
        }
        var3 = this.field_a + 130;
        if (this.field_t < var3) {
          this.field_t = this.field_t + 3;
          if (var3 < this.field_t) {
            this.field_t = var3;
          }
        }
        if (param0 != 150) {
          discarded$0 = this.getOutgoingMovementFlag(-96, 54, 106);
        }
        if (this.field_q > 0) {
          var4 = 20;
          if (this.field_q < var4) {
            var4 = this.field_q;
          }
          var5 = this.field_q % 20;
          if (var5 != 0) {
            var4 = var5;
          }
          this.field_T = this.field_T + (var4 >> 1);
          this.field_q = this.field_q - var4;
          if (this.field_F) {
            this.field_T = this.field_T + (var4 >> 1);
          }
        } else {
          if (this.field_X > 0) {
            var4 = 20;
            if (var4 > this.field_X) {
              var4 = this.field_X;
            }
            var5 = this.field_X % 20;
            if (var5 != 0) {
              var4 = var5;
            }
            this.field_X = this.field_X - var4;
            this.field_T = this.field_T + (var4 >> 1);
            if (this.field_F) {
              this.field_T = this.field_T + (var4 >> 1);
            }
          }
        }
        if (0 == this.field_X) {
          ModalDialog.stopIndexedSoundEffect(10, 0);
        }
        if (param1) {
          var4Lifetime1 = 0;
          while (MidiInstrumentPatch.pollKeyboardEvent(127)) {
            this.field_A.updateSelectionFromUpDownKeys((byte) -107);
            if (!this.field_A.isSelectionActivated(false)) {
              continue;
            }
            var4Lifetime1 = 1;
          }
          this.field_A.updateSelectionFromPointer(26 + this.field_C, this.field_t, 26, false, 156 + this.field_t);
          if (this.field_A.isSelectionActivated(false)) {
            var4Lifetime1 = 1;
          }
          if (var4Lifetime1 != 0) {
            this.field_T = Math.abs(this.score);
            ModalDialog.stopIndexedSoundEffect(10, 0);
            EmailLoginCredentials.field_g = -2;
          }
        }
    }

    private final void drawLevelCompletionAchievements(int param0) {
        int var2;
        int var3;
        int var4;
        int var5;
        int var6;
        int var7;
        int var8;
        int var9;
        int var10;
        int var11;
        int var12;
        int var13;
        int var14;
        int var7Lifetime1;
        int var8Lifetime1;
        int var8Lifetime2;
        int var12Lifetime1;
        var14 = TrackController.field_F ? 1 : 0;
        var2 = -this.field_v + this.tickCount;
        var3 = 69;
        if (param0 >= -93) {
          return;
        }
        var4 = 92;
        var5 = 150;
        var6 = (480 - var5) * (var2 - var4) * (var2 - var4) / ((var3 - var4) * (-var4 + var3)) + var5;
        if (var4 < var2 &&
          var6 > 194) {
          var6 = 194;
        }
        if (var2 > var3 << 1) {
          var6 = 194;
        }
        if (var2 > var4) {
          if (null == ProgressMessageDialog.field_fb) {
            ProgressMessageDialog.field_fb = new int[DirectByteStorage.field_f.length()];
          }
          var7 = var2;
          for (var8 = 0; var8 < ProgressMessageDialog.field_fb.length; var8++) {
            ProgressMessageDialog.field_fb[var8] = (int)(Math.sin((double)(-250 + var7) / 5.0) * 5.0);
            var7--;
          }
          var8Lifetime2 = DisplayNameSelectionPanel.font.stringWidth(DirectByteStorage.field_f);
          DisplayNameSelectionPanel.font.setColours(8, -1);
          DisplayNameSelectionPanel.font.drawTextRunWithOffsets(DirectByteStorage.field_f, 466 + (-var8Lifetime2 + AccountNameValidationResult.field_b[0].field_s >> 1), -20 + var6, (int[]) null, ProgressMessageDialog.field_fb);
        }
        if (0 != this.field_s) {
          AccountNameValidationResult.field_b[1].drawTransparent(466, var6);
          NineSliceFramePainter.drawNineSliceFrame(NameSuggestionsPanel.field_L, 457, 124, var6 + 71, 176, 4);
          var7Lifetime1 = this.field_s;
          var8Lifetime1 = EmailLoginCredentials.countSetBits(var7Lifetime1, -1);
          var9 = (-var3 + var2) / 300;
          var10 = var9 - 1;
          if (0 > var9) {
            var9 = 0;
          }
          if (var9 >= var8Lifetime1) {
            var9 = var8Lifetime1 - 1;
            var10 = -1;
          }
          var11 = -1;
          for (var12 = 0; var12 < DelayedInboundPacket.field_k.length; var12++) {
            if ((1 << var12 & var7Lifetime1) != 0) {
              if (var10 == 0) {
                var11 = var12;
              }
              if (var9 == 0) {
                AchievementIconResources.field_b[var12].drawQuarterSize(467, 26 + var6 + 71 + 10);
                DisplayNameSelectionPanel.font.drawParagraph(DelayedInboundPacket.field_k[var12], 499, var6 + 71 + 36, 124, 1000, 4, -1, 0, 0, 25);
              }
              var9--;
              var10--;
            }
          }
          if (var11 != -1) {
            var12Lifetime1 = (var2 - var3) % 300;
            var13 = var6 + (var12Lifetime1 * var12Lifetime1 >> 2);
            NineSliceFramePainter.drawNineSliceFrame(NameSuggestionsPanel.field_L, 457, 124, 71 + var13, 176, 4);
            AchievementIconResources.field_b[var11].drawQuarterSize(467, 26 + (81 + var13));
            DisplayNameSelectionPanel.font.drawParagraph(DelayedInboundPacket.field_k[var11], 499, 10 + (var13 + 71) + 26, 124, 1000, 4, -1, 0, 0, 25);
          }
          AccountNameValidationResult.field_b[2].drawTransparent(466, var6);
          return;
        }
        AccountNameValidationResult.field_b[0].drawTransparent(466, var6);
        return;
    }

    private final boolean matchesTargetLayout(int param0) {
        int var12 = 0;
        int var2;
        int var3;
        int var4;
        int var5;
        int var6;
        int var7;
        int var8;
        int var9;
        int var10;
        int var11;
        int var13;
        int var8Lifetime1;
        int var9Lifetime1;
        var13 = TrackController.field_F ? 1 : 0;
        if (LevelGrid.field_j >= 2 &&
          MatchingFieldValidator.keyDown[12]) {
          return true;
        }
        if (param0 < 79) {
          this.field_v = 41;
        }
        if (this.movingBlocks.size(true) > 1) {
          return false;
        }
        if (this.movingBlocks.size(true) == 1 &&
          ((MovingBlock) (this.movingBlocks.first(2))).tileValue != 38) {
          return false;
        }
        if (this.hashTrackLayout(this.tileFlags, (byte) -66) != this.field_w) {
          return false;
        }
        var2 = this.findFirstTrackRow(this.targetLayout, 0);
        var3 = this.findFirstTrackColumn(this.targetLayout, (byte) -76);
        var4 = -var2 + this.findFirstTrackRow(this.tileFlags, 0);
        var5 = -var3 + this.findFirstTrackColumn(this.tileFlags, (byte) -69);
        var6 = this.targetLayout.length;
        var7 = this.targetLayout[0].length;
        for (var8 = var2; var6 > var8; var8++) {
          for (var9 = var3; var7 > var9; var9++) {
            if (~this.targetLayout[var8][var9] != ~this.getLayoutTrackValueAt(this.tileFlags, var5 + var9, 21278, var4 + var8)) {
              return false;
            }
          }
        }
        var8Lifetime1 = var4 + var2;
        var9Lifetime1 = 0;
        var10 = this.tileFlags[0].length;
        var11 = this.tileFlags.length - 1;
        scanLoop1: while (true) {
          if (var11 >= 0) {
            for (var12 = 0; var10 > var12; var12++) {
              if (this.getLayoutTrackValue((byte) 121, this.tileFlags[var11][var12]) != 0) {
                break scanLoop1;
              }
            }
            var11--;
            var9Lifetime1++;
            continue;
          }
          break;
        }
        if (var8Lifetime1 <= var9Lifetime1) {
          this.field_C = -26 + (-(13 * var9Lifetime1) + 416) + this.field_f;
        } else {
          this.field_C = 13 * var8Lifetime1 + this.field_f - 26;
        }
        if (this.field_F) {
          this.field_C = this.field_C + 13;
        }
        return true;
    }

    final void exitActiveLevel(int param0, int param1) {
        int var4;
        var4 = TrackController.field_F ? 1 : 0;
        ModalDialog.stopIndexedSoundEffect(10, 0);
        RotarySelectionButton.playMidiScore((param0 == 0), Model.field_P[param0], 256);
        if (param1 <= 110) {
          this.setPhase(27, 2);
        }
        if (!ProgressMessageDialog.isGuestSession(24)) {
          this.showScoreSubmissionDialog(18);
          if (IntHashTable.field_e != 0) {
            EmailLoginCredentials.field_g = 16;
          } else {
            if (0 != this.score) {
              EmailLoginCredentials.field_g = 11;
            } else {
              EmailLoginCredentials.field_g = 1;
            }
          }
        } else {
          if ((this.score | IntHashTable.field_e) == 0) {
            EmailLoginCredentials.field_g = 0;
          } else {
            EmailLoginCredentials.field_g = 15;
          }
        }
    }

    final void tick(boolean param0, int param1) {
        boolean discarded$0 = false;
        int fieldTemp$1 = 0;
        int fieldTemp$2 = 0;
        int stackIn_20_0 = 0;
        int stackIn_43_1 = 0;
        int stackIn_43_2 = 0;
        Object stackIn_44_0;
        int stackIn_44_3;
        int stackIn_50_0 = 0;
        int stackIn_53_1 = 0;
        int stackIn_62_0 = 0;
        int stackIn_65_1 = 0;
        int stackIn_84_0 = 0;
        int stackIn_89_0 = 0;
        int stackIn_121_0 = 0;
        int stackIn_132_1 = 0;
        int stackIn_172_0 = 0;
        int stackIn_191_0 = 0;
        int stackIn_191_1 = 0;
        int stackIn_204_1 = 0;
        int stackIn_204_2 = 0;
        Object stackIn_205_0;
        int stackIn_205_3;
        int stackIn_206_0 = 0;
        int stackIn_206_1 = 0;
        boolean stackIn_235_0 = false;
        int var3;
        int var4_int;
        IntrusiveDeque var4;
        IntrusiveDeque var5;
        int var6;
        int var7_int;
        MovingBlock var7;
        PackedTrackCellDirection var7_ref;
        int var8;
        int var9;
        int var10;
        int var11;
        int var12;
        int var13;
        int var14_int;
        MovingBlock var14;
        MovingBlock var15;
        int var16;
        Object var17;
        MovingBlock var18;
        int var3Lifetime1;
        int var6Lifetime1;
        int var7_intLifetime1;
        int var8Lifetime1;
        int var9Lifetime1;
        int var10Lifetime1;
        int var11Lifetime1;
        int var12Lifetime1;
        int var13Lifetime1;
        int var4_intLifetime1;
        int var9Lifetime2;
        int var9Lifetime3;
        int var10Lifetime2;
        int var10Lifetime3;
        int var10Lifetime4;
        MovingBlock var7Lifetime1;
        int stackIn_191_0Lifetime1;
        int stackIn_191_0Lifetime2;
        int stackIn_191_1Lifetime1;
        int stackIn_191_1Lifetime2;
        int stackIn_206_0Lifetime1;
        int stackIn_206_1Lifetime1;
        boolean stackIn_235_0Lifetime1;
        var17 = null;
        var16 = TrackController.field_F ? 1 : 0;
        super.tick(param0, 107);
        if (param0) {
          this.updateBoardHoverTarget((byte) -4);
        }
        if (param1 < 72) {
          discarded$0 = this.canMovePlayer(true, -46, 126);
        }
        if (param0 &&
          GameScreen.mouseMoved) {
          this.field_A.field_a = true;
        }
        if (param0 &&
          InboundPacketAndTextSupport.clickButton == 1 &&
          this.phase != 2) {
          fieldTemp$1 = this.field_E;
          fieldTemp$2 = this.field_E + 1;
          this.field_E = this.field_E + 1;
          this.field_bb = this.field_bb ^ (fieldTemp$1 ^ fieldTemp$2);
          this.field_R = this.field_R - this.field_cb;
          var3 = ContentTransitionDialog.clickX - 467;
          var4_int = ArchiveSourceManager.clickY - 138;
          if (0 <= var3 &&
            26 + GameServiceMode.field_b.field_G > var4_int &&
            var3 < 156 &&
            var4_int >= 0) {
            IndexedSoundEffects.playIndexedSoundEffectWithIntGuard(-68, 5);
            stackIn_20_0 = (!ProgressMessageDialog.isGuestSession(29)) ? 12 : 13;
            EmailLoginCredentials.field_g = stackIn_20_0;
            return;
          }
          var4_intLifetime1 = ArchiveSourceManager.clickY - 178;
          if (var3 >= 0 &&
            26 + GameServiceMode.field_b.field_G > var4_intLifetime1 &&
            156 > var3 &&
            var4_intLifetime1 >= 0) {
            IndexedSoundEffects.playIndexedSoundEffectWithIntGuard(-68, 5);
            EmailLoginCredentials.field_g = -2;
            return;
          }
        }
        if (1 == SpriteState.field_p &&
          1 == this.phase) {
          IndexedSoundEffects.playIndexedSoundEffectWithIntGuard(-68, 5);
          EmailLoginCredentials.field_g = -2;
          return;
        }
        if (2 == this.phase) {
          this.tickLevelCompletion(150, param0);
          return;
        }
        var3Lifetime1 = -3 + this.field_E;
        this.field_bb = this.field_bb ^ (this.field_E ^ var3Lifetime1);
        if (0 < this.field_X) {
          this.field_X = this.field_X - 1;
        }
        this.field_R = this.field_R + this.field_cb * 3;
        this.field_E = var3Lifetime1;
        var4 = new IntrusiveDeque();
        var5 = new IntrusiveDeque();
        var18 = (MovingBlock) (this.movingBlocks.first(2));
        while (var18 != null) {
          this.advanceMovingBlock(var5, 3098, var4, var18);
          var18 = (MovingBlock) (this.movingBlocks.next(10));
        }
        if (this.field_b != 0) {
          this.field_b = this.field_b + 1;
        }
        if (this.field_N != this.field_l) {
          var6 = -this.field_l + this.field_N;
          var7_int = -16 + LevelCatalog.positiveModulo(2, 32, 16 + var6);
          stackIn_43_1 = 2;
          stackIn_43_2 = 32;
          if (var7_int <= 0) {
            stackIn_44_0 = this;
            stackIn_44_3 = this.field_l - 1;
          } else {
            stackIn_44_0 = this;
            stackIn_44_3 = this.field_l + 1;
          }
          this.field_l = LevelCatalog.positiveModulo(stackIn_43_1, stackIn_43_2, stackIn_44_3);
        }
        var6Lifetime1 = 0;
        if (this.playerColumn != -2) {
          this.field_K = false;
          this.field_r = -1;
          this.field_U = -1;
          stackIn_50_0 = (!MatchingFieldValidator.keyDown[98]) ? 0 : -1;
          stackIn_53_1 = (MatchingFieldValidator.keyDown[99]) ? 1 : 0;
          var7_intLifetime1 = stackIn_50_0 + stackIn_53_1;
          if (MatchingFieldValidator.keyDown[98] ||
            MatchingFieldValidator.keyDown[99] ||
            MatchingFieldValidator.keyDown[96] ||
            MatchingFieldValidator.keyDown[97]) {
            this.field_A.field_a = false;
          }
          stackIn_62_0 = (MatchingFieldValidator.keyDown[96]) ? -1 : 0;
          stackIn_65_1 = (MatchingFieldValidator.keyDown[97]) ? 1 : 0;
          var8 = stackIn_62_0 + stackIn_65_1;
          if (SecondaryNodeDeque.mouseButton != 0) {
            var9 = (MouseXAndInputSupport.mouseX - 16) / 26;
            var10 = (MouseYAndWeekdayNames.mouseY - 48) / 26;
            if (var10 >= 0 &&
              var9 >= 0 &&
              16 > var10 &&
              16 > var9 && (~var10 == ~this.playerRow ||
              ~this.playerColumn == ~var9) && 38 != this.tileFlags[var10][var9]) {
              this.field_x = var9;
              this.field_G = var10;
            }
          }
          if (this.field_G > -1) {
            if (this.playerRow < this.field_G) {
              stackIn_84_0 = 1;
            } else {
              stackIn_84_0 = (this.playerRow <= this.field_G) ? 0 : -1;
            }
            var9Lifetime2 = stackIn_84_0;
            if (this.playerColumn >= this.field_x) {
              stackIn_89_0 = (this.field_x >= this.playerColumn) ? 0 : -1;
            } else {
              stackIn_89_0 = 1;
            }
            var10Lifetime2 = stackIn_89_0;
            if (var7_intLifetime1 * var9Lifetime2 < 0 ||
              0 > var10Lifetime2 * var8 ||
              0 != var7_intLifetime1 * var10Lifetime2 ||
              var9Lifetime2 * var8 != 0) {
              var9Lifetime2 = 0;
              this.field_x = -1;
              var10Lifetime2 = 0;
              this.field_G = -1;
            }
            if (var8 == 0) {
              var8 = var10Lifetime2;
            }
            if (var7_intLifetime1 == 0) {
              var7_intLifetime1 = var9Lifetime2;
            }
          }
          if (this.field_x != -1) {
            if (this.playerColumn < this.field_x) {
              this.field_ab = SocketArchiveRequestConnection.avatarSprites[16][0];
            } else {
              if (this.field_x >= this.playerColumn) {
                if (this.field_G <= this.playerRow) {
                  this.field_ab = SocketArchiveRequestConnection.avatarSprites[24][0];
                } else {
                  this.field_ab = SocketArchiveRequestConnection.avatarSprites[8][0];
                }
              } else {
                this.field_ab = SocketArchiveRequestConnection.avatarSprites[0][0];
              }
            }
          } else {
            this.field_ab = null;
          }
          var9Lifetime3 = this.floorKind[this.playerRow][this.playerColumn];
          if (0 == var7_intLifetime1 &&
            (var9Lifetime3 == 6 ||
            var9Lifetime3 == 5) ||
            var8 == 0 &&
            (var9Lifetime3 == 4 ||
            var9Lifetime3 == 3)) {
            var6Lifetime1 = 1;
          }
          boolean decompiledFrameRemainder0 = true;
          stackIn_121_0 = var6Lifetime1;
          if ((4 != var9Lifetime3 ||
            var8 != 1) && (var9Lifetime3 != 3 ||
            -1 != var8) && (var9Lifetime3 != 5 ||
            var7_intLifetime1 != -1) && (var9Lifetime3 != 6 ||
            1 != var7_intLifetime1)) {
            stackIn_132_1 = 0;
            decompiledFrameRemainder0 = false;
          }
          else {
            stackIn_132_1 = 1;
          }
          var6Lifetime1 = stackIn_121_0 | stackIn_132_1;
          if (var6Lifetime1 != 0) {
            if (var9Lifetime3 != 4 &&
              var9Lifetime3 != 3) {
              var7_intLifetime1 = 0;
            } else {
              var8 = 0;
            }
          }
          if (0 == this.field_b) {
            this.field_b = 1;
          }
          if (var7_intLifetime1 != 0 &&
            var8 == 0) {
            this.field_N = (2 - var7_intLifetime1) * 32 / 4;
          } else {
            if (var8 != 0) {
              this.field_N = 32 * (1 + var8) / 4;
            } else {
              if (var6Lifetime1 == 0) {
                this.field_b = 0;
              } else {
                var10Lifetime3 = var9Lifetime3;
                if (var10Lifetime3 == 4) {
                  this.field_N = 16;
                } else {
                  if (3 != var10Lifetime3) {
                    if (var10Lifetime3 != 6) {
                      if (var10Lifetime3 != 5) {
                        throw new IllegalStateException();
                      }
                      this.field_N = 24;
                    } else {
                      this.field_N = 8;
                    }
                  } else {
                    this.field_N = 0;
                  }
                }
              }
            }
          }
          if (this.canMovePlayer(false, var8, var7_intLifetime1)) {
            var10Lifetime4 = this.playerRow + var7_intLifetime1;
            var11 = var8 + this.playerColumn;
            var12 = this.tileFlags[var10Lifetime4][var11] & 32640;
            if (this.tileFlags[var10Lifetime4][var11] != 0 &&
              var12 == 0) {
              IndexedSoundEffects.playIndexedSoundEffectWithIntGuard(-68, 6);
              if (this.getLayoutTrackValueAt(this.tileFlags, var11, 21278, var10Lifetime4 - 1) == 0 &&
                0 == this.getLayoutTrackValueAt(this.tileFlags, var11, 21278, var10Lifetime4 + 1) &&
                this.getLayoutTrackValueAt(this.tileFlags, var11 - 1, 21278, var10Lifetime4) == 0 &&
                this.getLayoutTrackValueAt(this.tileFlags, var11 + 1, 21278, var10Lifetime4) == 0) {
                stackIn_172_0 = 0;
              } else {
                stackIn_172_0 = 1;
              }
              var13 = stackIn_172_0;
              if (var13 != 0) {
                var14_int = 1;
                var15 = (MovingBlock) (var4.first(2));
                while (true) {
                  if (var15 != null) {
                    stackIn_191_0 = var10Lifetime4;
                    stackIn_191_1 = var15.row;
                    if (stackIn_191_0 == stackIn_191_1 &&
                      ~var11 == ~var15.column) {
                      var14_int = 0;
                    }
                    var15 = (MovingBlock) (var4.next(10));
                    continue;
                  }
                  var15 = (MovingBlock) (var5.first(2));
                  while (var15 != null) {
                    stackIn_191_0Lifetime1 = var15.row;
                    stackIn_191_1Lifetime1 = var10Lifetime4;
                    if (stackIn_191_0Lifetime1 == stackIn_191_1Lifetime1 &&
                      var15.column == var11) {
                      var14_int = 0;
                    }
                    var15 = (MovingBlock) (var5.next(10));
                  }
                  if (var14_int == 0) {
                    break;
                  }
                  stackIn_191_0Lifetime2 = 0;
                  stackIn_191_1Lifetime2 = 11;
                  AccountRegistrationPanel.startIndexedSoundEffectLoop(stackIn_191_0Lifetime2, stackIn_191_1Lifetime2, 23636);
                  break;
                }
              }
              this.startMovingBlock(var8, var10Lifetime4, 1, var7_intLifetime1, var11, (byte) 103);
              if (this.field_G != -1) {
                this.field_r = var8 + this.field_x;
                this.field_U = var7_intLifetime1 + this.field_G;
              }
              this.field_K = true;
              var14 = (MovingBlock) (var4.first(2));
              while (var14 != null) {
                stackIn_206_0 = var14.row;
                stackIn_206_1 = var10Lifetime4;
                if (stackIn_206_0 == stackIn_206_1 &&
                  ~var11 == ~var14.column) {
                  var14.unlink(-78);
                }
                var14 = (MovingBlock) (var4.next(10));
              }
            }
            stackIn_204_1 = var8;
            stackIn_204_2 = this.playerRow;
            if (this.tileFlags[var10Lifetime4][var11] != 0) {
              stackIn_205_0 = this;
              stackIn_205_3 = 1;
            } else {
              stackIn_205_0 = this;
              stackIn_205_3 = 2;
            }
            this.startMovingBlock(stackIn_204_1, stackIn_204_2, stackIn_205_3, var7_intLifetime1, this.playerColumn, (byte) -121);
            this.field_z = true;
            stackIn_206_0Lifetime1 = -68;
            stackIn_206_1Lifetime1 = 8;
            IndexedSoundEffects.playIndexedSoundEffectWithIntGuard(stackIn_206_0Lifetime1, stackIn_206_1Lifetime1);
          } else {
            if (SecondaryNodeDeque.mouseButton == 0) {
              this.field_x = -1;
              this.field_G = -1;
            }
          }
        }
        var7 = (MovingBlock) (var4.first(2));
        while (var7 != null) {
          stackIn_235_0 = this.canMoveBlockIntoCell(var7.columnStep, var7.rowStep, 99, var7.columnStep + var7.column, var7.rowStep + var7.row);
          if (stackIn_235_0) {
            this.movingBlocks.addLast((byte) -125, var7);
            this.markMovingBlockCells((byte) -91, var7);
            IndexedSoundEffects.playIndexedSoundEffectWithIntGuard(-68, 9);
          } else {
            var5.addLast((byte) -113, var7);
          }
          var7 = (MovingBlock) (var4.next(10));
        }
        var7_ref = (PackedTrackCellDirection) (this.field_M.first(2));
        while (var7_ref != null) {
          var8Lifetime1 = var7_ref.field_l >> 24 & 255;
          var9Lifetime1 = (var7_ref.field_l & 16760288) >> 16;
          if (this.tileFlags[var8Lifetime1][var9Lifetime1] != 0 &&
            (32640 & this.tileFlags[var8Lifetime1][var9Lifetime1]) == 0) {
            var10Lifetime1 = (byte)(var7_ref.field_l >> 8);
            var11Lifetime1 = (byte)var7_ref.field_l;
            var12Lifetime1 = var8Lifetime1 + var10Lifetime1;
            var13Lifetime1 = var9Lifetime1 + var11Lifetime1;
            if (this.canMoveBlockIntoCell(var11Lifetime1, var10Lifetime1, 86, var13Lifetime1, var12Lifetime1) && (this.tileFlags[var8Lifetime1][var9Lifetime1] != 38 ||
              var6Lifetime1 == 0)) {
              this.startMovingBlock(var11Lifetime1, var8Lifetime1, 1, var10Lifetime1, var9Lifetime1, (byte) -90);
            }
          }
          var7_ref = (PackedTrackCellDirection) (this.field_M.next(10));
        }
        var7Lifetime1 = (MovingBlock) (var5.first(2));
        scanLoop1: while (true) {
          if (var7Lifetime1 != null) {
            if (0 == (32640 & this.tileFlags[var7Lifetime1.row][var7Lifetime1.column]) && (this.getLayoutTrackValueAt(this.tileFlags, var7Lifetime1.column, 21278, var7Lifetime1.row - 1) != 0 ||
              this.getLayoutTrackValueAt(this.tileFlags, var7Lifetime1.column, 21278, 1 + var7Lifetime1.row) != 0 ||
              0 != this.getLayoutTrackValueAt(this.tileFlags, var7Lifetime1.column - 1, 21278, var7Lifetime1.row) ||
              this.getLayoutTrackValueAt(this.tileFlags, 1 + var7Lifetime1.column, 21278, var7Lifetime1.row) != 0)) {
              AccountRegistrationPanel.startIndexedSoundEffectLoop(0, 7, 23636);
              break scanLoop1;
            }
            var7Lifetime1 = (MovingBlock) (var5.next(10));
            continue;
          }
          break;
        }
        stackIn_235_0Lifetime1 = this.matchesTargetLayout(102);
        if (stackIn_235_0Lifetime1) {
          this.setPhase(247, 2);
        }
        return;
    }

    private final void drawTutorialHints(boolean param0, int param1) {
        Object var3;
        int var4;
        MovingBlock var5;
        int var6;
        Object var3Lifetime1;
        var6 = TrackController.field_F ? 1 : 0;
        if (this.level.levelIndex != 1 &&
          this.level.levelIndex != 3) {
          return;
        }
        if (this.phase != 1) {
          return;
        }
        if (this.level.levelIndex == 3) {
          boolean decompiledFrameRemainder0 = true;
          if (this.playerRow == -2) {
            var3 = (MovingBlock) (this.movingBlocks.first(2));
            while (var3 != null) {
              if (38 == ((MovingBlock) (var3)).tileValue) {
                if (((MovingBlock) (var3)).column != 12) {
                  return;
                }
                if (((MovingBlock) (var3)).columnStep != 0) {
                  return;
                }
              }
              var3 = (MovingBlock) (this.movingBlocks.next(10));
            }
          } else {
            if ((this.playerRow <= 11) &&
              (decompiledFrameRemainder0 = (this.playerColumn != 12))) {
              return;
            }
            if (decompiledFrameRemainder0) {
              return;
            }
          }
          NineSliceFramePainter.drawNineSliceFrame(NameSuggestionsPanel.field_L, 58, 98, 376, 332, 4);
          DisplayNameSelectionPanel.font.drawParagraph(QuickChatPhraseCache.field_a, 73, -DisplayNameSelectionPanel.font.field_G + 386 + DisplayNameSelectionPanel.font.field_G, 302, 1000, 5, -1, 0, 0, 26);
          return;
        }
        var3Lifetime1 = null;
        var4 = 0;
        var5 = (MovingBlock) (this.movingBlocks.first(2));
        if (param1 != -28786) {
          this.field_ab = (Sprite) null;
        }
        while (var5 != null) {
          if (var5.tileValue == 13 &&
            var5.row == 11 &&
            7 == var5.column) {
            var4 = 1;
          }
          var5 = (MovingBlock) (this.movingBlocks.next(10));
        }
        if (this.tileFlags[11][8] != 13 &&
          13 != this.tileFlags[9][8] &&
          13 != this.tileFlags[7][8] &&
          this.tileFlags[11][7] != 13 &&
          this.tileFlags[4][7] != 13 &&
          var4 == 0) {
          if (!this.field_z) {
            if (!param0) {
              var3Lifetime1 = AsyncUrlDownload.field_b;
            }
          } else if (this.tileFlags[9][9] == 0) {
            if (param0 &&
              this.tickCount % 30 < 15) {
              TrackTileSprites.tileSprites[50].drawTransparent(182 + this.field_a, this.field_f + 234);
            }
            if (!param0) {
              var3Lifetime1 = TextLineMetrics.field_a;
            }
          } else if (0 == this.tileFlags[7][9]) {
            if (param0 &&
              15 > this.tickCount % 30) {
              TrackTileSprites.tileSprites[50].drawTransparent(this.field_a + 182, 182 + this.field_f);
            }
            if (!param0) {
              var3Lifetime1 = OverlayAndSoundEffectState.field_b;
            }
          } else if ((this.tileFlags[5][8] == 0 ||
            this.tileFlags[4][8] == 0) && !param0) {
            var3Lifetime1 = ArchiveLoadingProgress.field_g;
          }
        } else {
          if (!param0) {
            var3Lifetime1 = DelayedInboundPacket.field_n;
          }
        }
        if (var3Lifetime1 != null) {
          NineSliceFramePainter.drawNineSliceFrame(NameSuggestionsPanel.field_L, 110, 98, 376, 228, 4);
          DisplayNameSelectionPanel.font.drawParagraph((String) (var3Lifetime1), 125, -DisplayNameSelectionPanel.font.field_G + (DisplayNameSelectionPanel.font.field_G + 386), 198, 1000, 5, -1, 0, 0, 26);
        }
        if (this.level.levelIndex == 1 &&
          !param0) {
          if (TextHotspotBounds.field_i) {
            return;
          }
          NineSliceFramePainter.drawNineSliceFrame(NameSuggestionsPanel.field_L, 58, 72, 64, 332, 4);
          DisplayNameSelectionPanel.font.drawParagraph(InboundPacketAndTextSupport.field_d, 73, -DisplayNameSelectionPanel.font.field_G + 74 + DisplayNameSelectionPanel.font.field_G, 302, 1000, 5, -1, 0, 0, 26);
        }
        return;
    }

    private final boolean canMoveBlockIntoCell(int param0, int param1, int param2, int param3, int param4) {
        boolean stackIn_16_0 = false;
        if (param4 >= 0 &&
          param4 < 16 &&
          param3 >= 0 &&
          param3 < 16 &&
          this.floorKind[param4][param3] != 2) {
          if (0 == param1 &&
            0 == param0) {
            return false;
          }
          if (param2 < 79) {
            return true;
          }
          stackIn_16_0 = (0 == this.tileFlags[param4][param3]) || ((this.tileFlags[param4][param3] & 32640) == this.getOutgoingMovementFlag(16384, param0, param1));
          return stackIn_16_0;
        }
        return false;
    }

    final boolean isLevelComplete(int param0) {
        if (param0 > -120) {
          return true;
        }
        return 2 == this.phase ? true : false;
    }

    final void loadLevel(LevelData param0, int param1) {
        if (null == BufferedSocket.field_c) {
          BufferedSocket.field_c = new int[][]{new int[]{3, 2, 1, 4, 1, 2, 1, 0}, new int[]{1, 2, 3, 4, 1, 2, 0, 0}, new int[]{5, 4, 1, 4, 1, 0, 1, 0}, new int[]{1, 4, 3, 4, 0, 0, 0, 0}, new int[]{2, 2, 1, -4, 1, 2, 1, 0}, new int[]{1, 2, -4, -4, 2, 2, 0, 0}, new int[]{1, -4, -3, -4, -2, -2, 1, 0}, new int[]{-6, -2, -1, -4, -1, -2, -1, 0}};
        }
        this.field_F = param0 != this.level ? true : false;
        this.level = param0;
        super.loadLevel(param0, 107);
        this.playerRow = param0.findPlayerStartRow(-8299);
        this.playerColumn = param0.findPlayerStartColumn((byte) 107);
        this.field_w = this.hashTrackLayout(this.targetLayout, (byte) -66);
        this.tickCount = 0;
        this.setPhase(247, 1);
        this.field_x = -1;
        if (param1 < 36) {
          return;
        }
        try {
          this.field_r = -1;
          this.field_X = param0.field_r * 50;
          this.field_U = -1;
          this.field_s = 0;
          this.field_q = param0.field_v << 1;
          this.field_G = -1;
          this.movingBlocks = new IntrusiveDeque();
          this.field_M = this.collectConveyorDirections(123);
          this.field_u = null;
          this.field_t = -1000;
          ModalDialogHost.resetHoverAndTooltipTimers(-27145);
          SavedRasterState.field_p = true;
          this.field_A.field_e = 0;
          this.field_z = false;
          RotarySelectionButton.playMidiScore(true, Model.field_P[1], 256);
        } catch (RuntimeException runtimeException) {
          throw LevelGrid.toClientException((Throwable) ((Object) runtimeException), "ri.I(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    private final int findFirstTrackColumn(int[][] param0, byte param1) {
        int var5 = 0;
        int var6 = 0;
        int var3_int = 0;
        RuntimeException var3 = null;
        int var4 = 0;
        int var7 = 0;
        int stackIn_8_0 = 0;
        int stackIn_13_0 = 0;
        RuntimeException stackIn_17_0 = null;
        StringBuilder stackIn_17_1 = null;
        String stackIn_18_2 = null;
        RuntimeException decompiledCaughtException = null;
        var7 = TrackController.field_F ? 1 : 0;
        try {
          var3_int = param0.length;
          var4 = param0[0].length;
          for (var5 = 0; var4 > var5; var5++) {
            for (var6 = 0; var3_int > var6; var6++) {
              if (this.getLayoutTrackValue((byte) 115, param0[var6][var5]) != 0) {
                stackIn_8_0 = var5;
                return stackIn_8_0;
              }
            }
          }
          if (param1 < -67) {
            throw new IllegalStateException();
          }
          stackIn_13_0 = -68;
          return stackIn_13_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_17_0 = var3;
          stackIn_17_1 = new StringBuilder().append("ri.Q(");
          if (param0 == null) {
            stackIn_18_2 = "null";
          } else {
            stackIn_18_2 = "{...}";
          }
          throw LevelGrid.toClientException((Throwable) ((Object) stackIn_17_0), ((StringBuilder) (Object) stackIn_17_1).append(stackIn_18_2).append(',').append(param1).append(')').toString());
        }
    }

    final void drawLevelScorePanel(boolean param0) {
        NineSliceFramePainter.drawNineSliceFrame(NameSuggestionsPanel.field_L, 457, 124, 10, 176, 4);
        DisplayNameSelectionPanel.font.drawString(AccountServiceResult.field_d, 471, 40, 5, -1);
        DisplayNameSelectionPanel.font.drawRightAligned(Integer.toString(this.field_T), 622, 40, 5, -1);
        DisplayNameSelectionPanel.font.drawString(GameServiceMode.field_e, 471, 66, 5, -1);
        DisplayNameSelectionPanel.font.drawRightAligned(Integer.toString(this.field_q >> 1), 622, 66, 5, -1);
        DisplayNameSelectionPanel.font.drawString(WeightedObjectCache.field_c, 471, 92, 5, -1);
        DisplayNameSelectionPanel.font.drawRightAligned(Integer.toString(this.field_X >> 1), 622, 92, 5, -1);
        if (param0) {
          return;
        }
        DisplayNameSelectionPanel.font.drawString(LevelView.field_r + this.level.levelIndex + TrackAnimationParticle.field_k, 471, 118, 5, -1);
        DisplayNameSelectionPanel.font.drawRightAligned(this.level.name, 622, 118, 5, -1);
    }

    private final IntrusiveDeque collectConveyorDirections(int param0) {
        int discarded$1 = 0;
        int var3 = 0;
        int var4 = 0;
        IntrusiveDeque var2;
        int var5;
        int var6;
        int var7;
        int var8;
        var8 = TrackController.field_F ? 1 : 0;
        if (param0 < 102) {
          discarded$1 = this.getLayoutTrackValueAt((int[][]) null, -88, -65, 122);
        }
        var2 = new IntrusiveDeque();
        for (var3 = 0; var3 < 16; var3++) {
          for (var4 = 0; var4 < 16; var4++) {
            var5 = 0;
            var6 = 0;
            var7 = this.floorKind[var3][var4];
            if (var7 != 4) {
              if (var7 == 3) {
                var6 = 1;
              } else {
                if (6 != var7) {
                  if (var7 == 5) {
                    var5 = 1;
                  }
                } else {
                  var5 = -1;
                }
              }
            } else {
              var6 = -1;
            }
            if (0 != var5 ||
              0 != var6) {
              var2.addLast((byte) -98, new PackedTrackCellDirection(var3 << 24 | var4 << 16 | var5 << 8 & 65280 | 255 & var6));
            }
          }
        }
        return var2;
    }

    final static boolean passesPasswordRestrictions(byte param0, String param1, String param2) {
        RuntimeException var3 = null;
        RuntimeException stackIn_30_0 = null;
        StringBuilder stackIn_30_1 = null;
        String stackIn_31_2 = null;
        StringBuilder stackIn_33_1 = null;
        String stackIn_34_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (DiskCacheWorker.containsNonAsciiAlphanumeric(param1, (byte) 89)) {
            return false;
          }
          if (GameServiceMode.hasUniformCharacters(param1, false)) {
            return false;
          }
          if (PasswordLengthRules.hasInvalidPasswordLength(param1, -23797)) {
            return false;
          }
          if (param2.length() == 0) {
            return true;
          }
          if (param0 != 56) {
            ActiveLevel.resetStaticState(106);
          }
          if (MouseInputHandler.excludesTextAndItsReverse(param2, param1, (byte) 96)) {
            return false;
          }
          if (ButtonWidget.containsTextOrReverseAfterRemovingUnderscores(19438, param2, param1)) {
            return false;
          }
          if (!PasswordValidator.containsNameOrReverseWithoutUnderscores(param1, param2, (byte) 100)) {
            return true;
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_30_0 = var3;
          stackIn_30_1 = new StringBuilder().append("ri.OA(").append(param0).append(',');
          if (param1 == null) {
            stackIn_31_2 = "null";
          } else {
            stackIn_31_2 = "{...}";
          }
          stackIn_33_1 = ((StringBuilder) (Object) stackIn_30_1).append(stackIn_31_2).append(',');
          if (param2 == null) {
            stackIn_34_2 = "null";
          } else {
            stackIn_34_2 = "{...}";
          }
          throw LevelGrid.toClientException((Throwable) ((Object) stackIn_30_0), ((StringBuilder) (Object) stackIn_33_1).append(stackIn_34_2).append(')').toString());
        }
    }

    final void drawActiveLevel(int param0) {
        boolean stackIn_7_1 = false;
        int stackIn_44_0 = 0;
        int stackIn_46_1 = 0;
        int var2_int;
        MovingBlock var2;
        String var2_ref;
        int var3;
        int var4;
        int var5;
        int var6;
        int var7;
        int var3Lifetime1;
        int var3Lifetime2;
        var7 = TrackController.field_F ? 1 : 0;
        NineSliceFramePainter.drawNineSliceFrame(MidiVoice.field_m, 6, 436, 38, 436, 4);
        UiWidget.field_z[0].drawTransparent(41, 1);
        if (null == this.field_u) {
          this.drawTutorialHints(true, param0 - 53447);
          stackIn_7_1 = !(this.field_z);
          super.drawGrid(stackIn_7_1, 0, true);
          IndexedSpriteState.field_d.drawTransparent(0, 0);
          var2_int = MouseXAndInputSupport.mouseX - 467;
          var3 = MouseYAndWeekdayNames.mouseY - 138;
          if (var2_int >= 0) {
            if (26 + GameServiceMode.field_b.field_G > var3) {
              if (var2_int < 156) {
                if (var3 >= 0) {
                  UiWidget.field_t.drawTransparent(0, 0);
                } else {
                  FrameTimingAndBoardControlState.field_a.drawTransparent(0, 0);
                }
              } else {
                FrameTimingAndBoardControlState.field_a.drawTransparent(0, 0);
              }
            } else {
              FrameTimingAndBoardControlState.field_a.drawTransparent(0, 0);
            }
          } else {
            FrameTimingAndBoardControlState.field_a.drawTransparent(0, 0);
          }
          var3 = MouseYAndWeekdayNames.mouseY - 178;
          if (var2_int >= 0) {
            if (var3 < GameServiceMode.field_b.field_G + 26) {
              if (var2_int < 156) {
                if (var3 >= 0) {
                  ModalDialogHost.field_K.drawTransparent(0, 0);
                } else {
                  WhirlpoolDigest.field_o.drawTransparent(0, 0);
                }
              } else {
                WhirlpoolDigest.field_o.drawTransparent(0, 0);
              }
            } else {
              if (var3 >= 0) {
                WhirlpoolDigest.field_o.drawTransparent(0, 0);
              }
            }
          } else {
            WhirlpoolDigest.field_o.drawTransparent(0, 0);
          }
        } else {
          this.field_u.drawAnimatedLevelView(true);
          this.drawLevelCompletionAchievements(-111);
          var2_int = Math.min(255, -this.field_v + this.tickCount << 2);
          this.drawTrackGoalPanel(467, (byte) -121, (this.tickCount - this.field_v << 2) + 229);
          var3 = 255 - var2_int;
          IndexedSpriteState.field_d.drawTransparent(0, -this.field_v + this.tickCount << 2);
          if (var3 > 0) {
            FrameTimingAndBoardControlState.field_a.drawTransparentWithOpacity(0, 0, var3);
            WhirlpoolDigest.field_o.drawTransparentWithOpacity(0, 0, var3);
          }
        }
        this.drawLevelScorePanel(false);
        if (param0 != 24661) {
          ActiveLevel.resetStaticState(11);
        }
        var2 = (MovingBlock) (this.movingBlocks.first(2));
        while (var2 != null) {
          var3Lifetime1 = var2.columnStep * var2.progress + 26 * var2.column + 16;
          var4 = var2.rowStep * var2.progress + (var2.row * 26 + 48);
          if (var2.tileValue == 38) {
            var5 = this.field_b / 3 % 4;
            stackIn_44_0 = this.field_l;
            if (!this.field_K &&
              !PasswordValidator.isResourceSelectionEnabled(0, true)) {
              stackIn_46_1 = 0;
            } else {
              stackIn_46_1 = 32;
            }
            var6 = stackIn_44_0 + stackIn_46_1;
            SocketArchiveRequestConnection.avatarSprites[var6][var5].drawTransparent(var3Lifetime1, var4);
          } else {
            TrackTileSprites.tileSprites[-65 & var2.tileValue].drawTransparent(var3Lifetime1, var4);
            if ((var2.tileValue & 64) != 0) {
              IntrusiveDequeCursor.drawTrackTile(var3Lifetime1, var2.tileValue, (byte) 91, var4);
            }
          }
          var2 = (MovingBlock) (this.movingBlocks.next(10));
        }
        if (this.phase == 1 &&
          this.field_G != -1) {
          this.field_ab.drawTransparentWithOpacity(16 + this.field_x * 26, this.field_G * 26 + 48, 127);
          if (this.field_U != -1) {
            TrackTileSprites.tileSprites[51].drawTransparentWithOpacity(16 + this.field_r * 26, 48 + this.field_U * 26, 127);
          }
        }
        var2_ref = ButtonWidget.field_E;
        if (this.level == LevelCatalog.levels[LevelCatalog.levels.length - 1]) {
          var2_ref = TrackController.field_C;
        }
        var3Lifetime2 = 0;
        if (this.field_A.field_e == 0) {
          var3Lifetime2 = 1;
        }
        if (!this.field_F) {
          NineSliceFramePainter.drawNineSliceFrame(NameSuggestionsPanel.field_L, -(-156 + this.field_Y >> 1) - 10 + this.field_t, 72, this.field_C - 10, 20 + this.field_Y, param0 - 24657);
          NineSliceFramePainter.drawNineSliceFrame(DualLinkNode.field_l, this.field_t, 26, 26 + this.field_C, 156, 4);
          DisplayNameSelectionPanel.font.drawCentred(this.field_y, 78 + this.field_t, this.field_C + DisplayNameSelectionPanel.font.field_G, 5, -1);
          DisplayNameSelectionPanel.font.drawCentred(var2_ref, 78 + this.field_t, DisplayNameSelectionPanel.font.field_G + this.field_C + 24, var3Lifetime2, -1);
        } else {
          NineSliceFramePainter.drawNineSliceFrame(NameSuggestionsPanel.field_L, -(this.field_Y - 156 >> 1) + (this.field_t - 10), 98, -26 + (-10 + this.field_C), 20 + this.field_Y, 4);
          NineSliceFramePainter.drawNineSliceFrame(DualLinkNode.field_l, this.field_t, 26, 26 + this.field_C, 156, param0 - 24657);
          DisplayNameSelectionPanel.font.drawCentred(this.field_y, 78 + this.field_t, this.field_C + DisplayNameSelectionPanel.font.field_G - 26, 5, -1);
          DisplayNameSelectionPanel.font.drawCentred(this.field_L, this.field_t + 78, DisplayNameSelectionPanel.font.field_G + this.field_C, 5, -1);
          DisplayNameSelectionPanel.font.drawCentred(var2_ref, 78 + this.field_t, this.field_C + (26 + (DisplayNameSelectionPanel.font.field_G - 2)), var3Lifetime2, -1);
        }
        this.drawTutorialHints(false, -28786);
        if (CommonInterfaceAssets.field_b != -1) {
          ModalDialogHost.drawHoverTooltip(-21173, LeaderboardPlayerName.field_c[CommonInterfaceAssets.field_b]);
        }
    }

    final void restartOrAdvanceLevel(int param0) {
        int discarded$0 = 0;
        int var3 = TrackController.field_F ? 1 : 0;
        if (1 == this.phase) {
          ArchiveSourceManager.stopMidiTrack(117);
          this.loadLevel(this.level, param0 ^ 97);
        } else {
          if (this.phase != 2) {
          } else {
            this.field_T = Math.abs(this.score);
            ModalDialog.stopIndexedSoundEffect(10, 0);
            this.field_R = this.field_R + this.field_E;
            this.field_cb = this.field_cb - 1;
            if (this.level.levelIndex >= LevelCatalog.levels.length) {
              this.exitActiveLevel(0, 114);
              EmailLoginCredentials.field_g = 14;
            } else {
              this.loadLevel(LevelCatalog.levels[this.level.levelIndex], param0 ^ 120);
            }
          }
        }
        if (param0 != 0) {
          discarded$0 = this.getLayoutTrackValue((byte) 32, 84);
        }
    }

    private final void startMovingBlock(int param0, int param1, int param2, int param3, int param4, byte param5) {
        int var7 = 32 % ((-43 - param5) / 41);
        if (this.tileFlags[param1][param4] == 38) {
          this.playerRow = -2;
          this.playerColumn = -2;
        }
        MovingBlock var8 = new MovingBlock(this.tileFlags[param1][param4], param1, param4, param3, param0, param2);
        this.movingBlocks.addLast((byte) -122, var8);
        this.markMovingBlockCells((byte) -32, var8);
    }

    private final int findFirstTrackRow(int[][] param0, int param1) {
        int var3_int = 0;
        RuntimeException var3 = null;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int stackIn_7_0 = 0;
        RuntimeException stackIn_13_0 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        var7 = TrackController.field_F ? 1 : 0;
        try {
          var3_int = param0.length;
          var4 = param0[param1].length;
          var5 = 0;
          scanLoop1: while (true) {
            if (var5 >= var3_int) {
              throw new IllegalStateException();
            }
            var6 = 0;
            while (true) {
              if (var6 >= var4) {
                var5++;
                continue scanLoop1;
              }
              if (this.getLayoutTrackValue((byte) 119, param0[var5][var6]) == 0) {
                var6++;
                continue;
              }
              break;
            }
            break;
          }
          stackIn_7_0 = var5;
          return stackIn_7_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_13_0 = var3;
          stackIn_13_1 = new StringBuilder().append("ri.AA(");
          if (param0 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw LevelGrid.toClientException((Throwable) ((Object) stackIn_13_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',').append(param1).append(')').toString());
        }
    }

    private final long hashTrackLayout(int[][] param0, byte param1) {
        long stackIn_23_0 = 0L;
        long stackIn_25_0 = 0L;
        RuntimeException stackIn_28_0 = null;
        StringBuilder stackIn_28_1 = null;
        String stackIn_29_2 = null;
        RuntimeException decompiledCaughtException = null;
        long var3_long = 0L;
        RuntimeException var3 = null;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var7Lifetime1;
        int var8Lifetime1;
        int var9Lifetime1;
        int var10Lifetime1;
        var11 = TrackController.field_F ? 1 : 0;
        try {
          var3_long = 0L;
          var5 = param0.length;
          var6 = param0[0].length;
          for (var7 = -1; var7 < var5; var7++) {
            for (var8 = 0; var6 > var8; var8++) {
              var9 = this.getLayoutTrackValueAt(param0, var8, 21278, var7);
              var10 = this.getLayoutTrackValueAt(param0, var8, 21278, var7 + 1);
              if (var9 != 0 ||
                var10 != 0) {
                var3_long = -(long)var10 + 37L * var3_long + (long)var9;
              }
            }
          }
          for (var7Lifetime1 = -1; var7Lifetime1 < var6; var7Lifetime1++) {
            for (var8Lifetime1 = 0; var5 > var8Lifetime1; var8Lifetime1++) {
              var9Lifetime1 = this.getLayoutTrackValueAt(param0, var7Lifetime1, 21278, var8Lifetime1);
              var10Lifetime1 = this.getLayoutTrackValueAt(param0, 1 + var7Lifetime1, 21278, var8Lifetime1);
              if (var9Lifetime1 != 0 ||
                var10Lifetime1 != 0) {
                var3_long = var3_long * 37L + (long)var9Lifetime1 - (long)var10Lifetime1;
              }
            }
          }
          if (param1 == -66) {
            stackIn_25_0 = var3_long;
            return stackIn_25_0;
          }
          stackIn_23_0 = 75L;
          return stackIn_23_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_28_0 = var3;
          stackIn_28_1 = new StringBuilder().append("ri.FA(");
          if (param0 == null) {
            stackIn_29_2 = "null";
          } else {
            stackIn_29_2 = "{...}";
          }
          throw LevelGrid.toClientException((Throwable) ((Object) stackIn_28_0), ((StringBuilder) (Object) stackIn_28_1).append(stackIn_29_2).append(',').append(param1).append(')').toString());
        }
    }

    private final boolean canMovePlayer(boolean param0, int param1, int param2) {
        int discarded$1 = 0;
        int var4;
        int var5;
        int var6;
        int stackIn_3_0 = 0;
        int stackIn_6_1 = 0;
        stackIn_3_0 = (param1 != 0) ? 0 : 1;
        stackIn_6_1 = (param2 != 0) ? 0 : 1;
        if ((stackIn_3_0 ^ stackIn_6_1) == 0) {
          return false;
        }
        var4 = this.playerRow + param2;
        var5 = param1 + this.playerColumn;
        if (0 <= var5 &&
          var5 < 16 &&
          var4 >= 0 &&
          16 > var4) {
          if (param0) {
            discarded$1 = this.findFirstTrackRow((int[][]) null, -72);
          }
          if (this.floorKind[var4][var5] == 2) {
            return false;
          }
          var6 = 32640 & this.tileFlags[var4][var5];
          if (var6 != 0 &&
            this.getOutgoingMovementFlag(16384, param1, param2) != var6) {
            return false;
          }
          if (this.tileFlags[var4][var5] != 0 &&
            var6 == 0 &&
            !this.canMoveBlockIntoCell(param1, param2, 103, param1 + var5, param2 + var4)) {
            AccountRegistrationPanel.startIndexedSoundEffectLoop(0, 12, 23636);
            return false;
          }
          return true;
        }
        return false;
    }

    private final void markMovingBlockCells(byte param0, MovingBlock param1) {
        try {
          this.tileFlags[param1.row][param1.column] = RandomAccessCacheFile.bitwiseAnd(SingleChildWidgetContainer.bitwiseOr(this.tileFlags[param1.row][param1.column], this.getOutgoingMovementFlag(16384, param1.columnStep, param1.rowStep)), 32640);
          if (param0 > 0) {
            this.field_r = -66;
          }
          this.tileFlags[param1.rowStep + param1.row][param1.columnStep + param1.column] = RandomAccessCacheFile.bitwiseAnd(32640, SingleChildWidgetContainer.bitwiseOr(this.tileFlags[param1.row + param1.rowStep][param1.column + param1.columnStep], this.getIncomingMovementFlag(param1.rowStep, (byte) -86, param1.columnStep)));
        } catch (RuntimeException runtimeException) {
          throw LevelGrid.toClientException((Throwable) ((Object) runtimeException), "ri.U(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final void showScoreSubmissionDialog(int param0) {
        if (param0 <= 11) {
          this.exitActiveLevel(100, 98);
        }
        if (this.score <= 0) {
          return;
        }
        if (!ProgressMessageDialog.isGuestSession(51) &&
          ProgressDialog.field_bb == null) {
          SpriteState.field_w = null;
          ProgressDialog.field_bb = DiskCacheWorker.queueScoreSubmission(this.field_cb, 3, 65525, 10, true, this.field_R, this.field_bb, new int[]{this.score}, this.field_E);
          return;
        }
    }

    private final int getOutgoingMovementFlag(int param0, int param1, int param2) {
        int var4;
        if (param0 != 16384) {
          return 10;
        }
        var4 = 2 * param1 + param2;
        if (var4 == -1) {
          return 16384;
        }
        if (1 == var4) {
          return 2048;
        }
        if (var4 == -2) {
          return 4096;
        }
        if (2 == var4) {
          return 8192;
        }
        throw new IllegalStateException();
    }

    private final void updateBoardHoverTarget(byte param0) {
        int var6 = 0;
        int var2;
        int var3;
        int var4_int;
        MovingBlock var4;
        int var5;
        int var7;
        int var8;
        int var3Lifetime1;
        var8 = TrackController.field_F ? 1 : 0;
        if (GameScreen.mouseMoved) {
          SavedRasterState.field_p = false;
        }
        CommonInterfaceAssets.field_b = -1;
        var2 = this.field_f;
        var3 = 0;
        var4_int = 48 % ((-64 - param0) / 42);
        while (this.floorKind.length > var3) {
          var5 = this.field_a;
          for (var6 = 0; this.floorKind[0].length > var6; var6++) {
            if (NanoFrameTimer.containsPointInRectangle(var5, MouseYAndWeekdayNames.mouseY, 10, 26, var2, MouseXAndInputSupport.mouseX, 26)) {
              if (this.floorKind[var3][var6] != 1) {
                if (this.floorKind[var3][var6] != 2) {
                  if (this.floorKind[var3][var6] >= 3 &&
                    this.floorKind[var3][var6] <= 6) {
                    CommonInterfaceAssets.field_b = 2;
                  } else {
                    var7 = -65 & this.tileFlags[var3][var6];
                    if (var7 >= 7 &&
                      var7 < 38) {
                      CommonInterfaceAssets.field_b = 3;
                    } else {
                      if (var7 == 38) {
                        CommonInterfaceAssets.field_b = 4;
                      }
                    }
                  }
                } else {
                  CommonInterfaceAssets.field_b = 1;
                }
              } else {
                CommonInterfaceAssets.field_b = 0;
              }
            }
            var5 += 26;
          }
          var2 += 26;
          var3++;
        }
        if (this.field_u == null) {
          if (NanoFrameTimer.containsPointInRectangle(467, MouseYAndWeekdayNames.mouseY, 10, 156, 229, MouseXAndInputSupport.mouseX, 208)) {
            CommonInterfaceAssets.field_b = 5;
          } else {
            if (!NanoFrameTimer.containsPointInRectangle(FrameTimingAndBoardControlState.field_a.field_r, MouseYAndWeekdayNames.mouseY, 10, FrameTimingAndBoardControlState.field_a.field_t, FrameTimingAndBoardControlState.field_a.field_o, MouseXAndInputSupport.mouseX, FrameTimingAndBoardControlState.field_a.field_q)) {
              if (NanoFrameTimer.containsPointInRectangle(WhirlpoolDigest.field_o.field_r, MouseYAndWeekdayNames.mouseY, 10, WhirlpoolDigest.field_o.field_t, WhirlpoolDigest.field_o.field_o, MouseXAndInputSupport.mouseX, WhirlpoolDigest.field_o.field_q)) {
                CommonInterfaceAssets.field_b = 7;
              }
            } else {
              CommonInterfaceAssets.field_b = 6;
            }
          }
          if (this.level.levelIndex != 1) {
            if (3 == this.level.levelIndex &&
              NanoFrameTimer.containsPointInRectangle(68, MouseYAndWeekdayNames.mouseY, 10, 312, 386, MouseXAndInputSupport.mouseX, 78)) {
              var3Lifetime1 = 1;
              if (this.playerRow == -2) {
                var4 = (MovingBlock) (this.movingBlocks.first(2));
                while (var4 != null) {
                  if (var4.tileValue == 38 && (var4.column != 12 ||
                    var4.columnStep != 0)) {
                    var3Lifetime1 = 0;
                  }
                  var4 = (MovingBlock) (this.movingBlocks.next(10));
                }
              } else if (this.playerRow > 11 ||
                this.playerColumn != 12) {
                var3Lifetime1 = 0;
              }
              if (var3Lifetime1 != 0) {
                CommonInterfaceAssets.field_b = 11;
              }
            }
          } else {
            if (!NanoFrameTimer.containsPointInRectangle(68, MouseYAndWeekdayNames.mouseY, 10, 312, 74, MouseXAndInputSupport.mouseX, 52)) {
              if (NanoFrameTimer.containsPointInRectangle(120, MouseYAndWeekdayNames.mouseY, 10, 208, 386, MouseXAndInputSupport.mouseX, 78)) {
                CommonInterfaceAssets.field_b = 11;
              }
            } else {
              CommonInterfaceAssets.field_b = 11;
            }
          }
        }
        if (!NanoFrameTimer.containsPointInRectangle(467, MouseYAndWeekdayNames.mouseY, 10, 156, 20, MouseXAndInputSupport.mouseX, 26)) {
          if (!NanoFrameTimer.containsPointInRectangle(467, MouseYAndWeekdayNames.mouseY, 10, 156, 46, MouseXAndInputSupport.mouseX, 26)) {
            if (NanoFrameTimer.containsPointInRectangle(467, MouseYAndWeekdayNames.mouseY, 10, 156, 72, MouseXAndInputSupport.mouseX, 26)) {
              CommonInterfaceAssets.field_b = 9;
            }
          } else {
            CommonInterfaceAssets.field_b = 12;
          }
        } else {
          CommonInterfaceAssets.field_b = 8;
        }
        if (NanoFrameTimer.containsPointInRectangle(467, MouseYAndWeekdayNames.mouseY, 10, 156, 98, MouseXAndInputSupport.mouseX, 26)) {
          CommonInterfaceAssets.field_b = 10;
        }
        if (SavedRasterState.field_p ||
          TextHotspotBounds.field_i) {
          CommonInterfaceAssets.field_b = -1;
        }
        ProxySocketConnector.updateHoverTooltipTarget(CommonInterfaceAssets.field_b, (byte) 20);
    }

    final static void finishAccountRequest(int param0) {
        int var1;
        int var2;
        var2 = TrackController.field_F ? 1 : 0;
        if (param0 > -21) {
          field_P = -65;
        }
        AsyncRequest.field_r = null;
        RotarySelectorRenderer.field_k = false;
        if (!SavedRasterState.field_o) {
          var1 = IndexedSoundEffects.field_d;
          if (var1 > 0) {
            if (var1 == 1) {
              AsyncRequest.field_r = QuickChatPhraseDefinition.field_x;
            } else {
              AsyncRequest.field_r = PendingProgressSubmission.substituteIndexedPlaceholders((byte) -75, new String[]{Integer.toString(var1)}, PacketBuffer.field_l);
            }
            AsyncRequest.field_r = TextHotspotBounds.concatenateText(116, new CharSequence[]{(CharSequence) ((Object) AsyncRequest.field_r), (CharSequence) ((Object) "<br>"), (CharSequence) ((Object) MouseInputHandler.field_e)});
          }
          GamePacketAndLoginState.field_a.closeDialog(20252);
          CanvasInputAndProgressSupport.showProgressNotice(-635);
        } else {
          GamePacketAndLoginState.field_a.showConnectionFailure(44);
        }
    }

    static {
        field_H = new int[]{40, 41, 42, 43, 44};
        field_P = 0;
        field_B = new int[8192];
        field_V = 0;
    }
}
