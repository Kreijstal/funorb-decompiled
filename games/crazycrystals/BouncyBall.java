/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

final class BouncyBall extends PositionedTileEntity implements Cloneable {
    static boolean field_y;
    static String field_t;
    static int field_C;
    private int field_u;
    static String field_A;
    private boolean field_v;
    private transient boolean field_D;
    static BitmapFont field_F;
    int field_x;
    static int field_w;
    int field_G;
    static int[] field_E;
    static int field_B;
    static int[] field_z;

    final OffsetEntityTile beginEntityMove(PuzzleTile[][] param0, int param1, boolean param2, int param3, int param4, int param5) {
        OffsetEntityTile stackIn_14_0 = null;
        RuntimeException stackIn_17_0 = null;
        StringBuilder stackIn_17_1 = null;
        String stackIn_18_2 = null;
        RuntimeException decompiledCaughtException = null;
        OffsetEntityTile var7 = null;
        RuntimeException var7_ref = null;
        PuzzleTile var8 = null;
        int var9 = 0;
        OffsetEntityTile var10 = null;
        var9 = CrazyCrystals.field_B;
        try {
          var10 = super.beginEntityMove(param0, param1, param2, param3, param4, param5);
          var7 = var10;
          var8 = param0[param1 + param3][param4 + param5];
          while (true) {
            if (!(var8 instanceof MirrorTile)) {
              if (var8 instanceof TileOverlay) {
                var8 = ((TileOverlay) (var8)).field_l;
                continue;
              }
              break;
            }
            GameLoginHandshake.field_c.accumulateSpatialSound(128, (param5 + param4) * 12, (param3 + param1) * 12, 60, (byte) -111);
            ((MirrorTile) (var8)).field_p = this;
            var10.field_p = false;
            BallClearingBonus.field_j = BallClearingBonus.field_j - 5;
            LoginMethodToken.field_g = LoginMethodToken.field_g - 5;
            break;
          }
          var8 = param0[param1][param4];
          boolean decompiledNaturalLoopExit0 = false;
          while (!(decompiledNaturalLoopExit0 = (var8 instanceof MirrorTile))) {
            if (var8 instanceof TileOverlay) {
              var8 = ((TileOverlay) (var8)).field_l;
              continue;
            }
            break;
          }
          if (decompiledNaturalLoopExit0) {
            HighscoreCategoryMenu.field_n.accumulateSpatialSound(256, 12 * param4, 12 * param1, 60, (byte) -111);
            this.field_D = false;
            ((MirrorTile) (var8)).field_p = null;
            BallClearingBonus.field_j = BallClearingBonus.field_j + 1;
            LoginMethodToken.field_g = LoginMethodToken.field_g + 1;
            ((MirrorTile) (var8)).field_o = this;
            WeightedLruCache.field_a = WeightedLruCache.field_a + 20;
            SessionMenuAndScoreState.field_j = SessionMenuAndScoreState.field_j + 20;
            LevelProgressUpdate.field_h = LevelProgressUpdate.field_h + 40;
            SaveResultsAndMembershipSupport.field_a = SaveResultsAndMembershipSupport.field_a + 40;
          }
          stackIn_14_0 = var7;
          return stackIn_14_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7_ref = decompiledCaughtException;
          stackIn_17_0 = var7_ref;
          stackIn_17_1 = new StringBuilder().append("gh.R(");
          if (param0 == null) {
            stackIn_18_2 = "null";
          } else {
            stackIn_18_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_17_0), ((StringBuilder) (Object) stackIn_17_1).append(stackIn_18_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(')').toString());
        }
    }

    final static AccountFormValue getCurrentAccountNameValue(int param0) {
        if (param0 != 26500) {
          field_F = (BitmapFont) null;
        }
        return new AccountFormValue(BallRevealStep.getLoginIdentifierForAccountFlow(61), SecondaryIntrusiveDeque.isAccountNameValidationPending((byte) -102));
    }

    private final void drawBallRotationMarks(int param0, boolean param1, int param2, int param3, int param4, int param5) {
        if (this.field_G != 0) {
          this.drawBallAxialRotationMarks(param1, param3, 23179, param5, param2, -1, 0.0, param0);
          this.drawBallAxialRotationMarks(param1, param3, 23179, param5, param2, 1, 1.5707963267948966, param0);
        }
        if (0 != this.field_x) {
          this.drawBallDiagonalRotationMarks(param1, param2, param3, -1, param0, param5, (byte) -105, 0.0);
          this.drawBallDiagonalRotationMarks(param1, param2, param3, 1, param0, param5, (byte) -105, 1.5707963267948966);
        }
        int var7 = 100 / ((param4 + 50) / 33);
    }

    final PuzzleTile removeEntityFromTile(PuzzleTile[][] param0, int param1, PuzzleTile param2, int param3, int param4) {
        int var7 = 0;
        PuzzleTile stackIn_15_0 = null;
        PuzzleTile stackIn_23_0 = null;
        RuntimeException stackIn_26_0 = null;
        StringBuilder stackIn_26_1 = null;
        String stackIn_27_2 = null;
        StringBuilder stackIn_29_1 = null;
        String stackIn_30_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var6_int = 0;
        PuzzleTile var6 = null;
        RuntimeException var6_ref = null;
        int var8 = 0;
        var8 = CrazyCrystals.field_B;
        try {
          if (null == ModalDialog.field_D) {
            BoundedRandomAccessFile.field_e = BoundedRandomAccessFile.field_e - 1;
            if (param2 != null) {
              var6_int = param2.getAttributedPlayerMask(false);
              for (var7 = 0; var7 < 3; var7++) {
                if ((1 << var7 & var6_int) != 0) {
                  PlayerResultState.field_a[var7].appendResultFlag(false, (byte) -128);
                  WeightedLruCache.field_a = WeightedLruCache.field_a - 1;
                  SessionMenuAndScoreState.field_j = SessionMenuAndScoreState.field_j - 1;
                  SaveResultsAndMembershipSupport.field_a = SaveResultsAndMembershipSupport.field_a - 2;
                  LevelProgressUpdate.field_h = LevelProgressUpdate.field_h - 1;
                  LoginMethodToken.field_g = LoginMethodToken.field_g - 5;
                  BallClearingBonus.field_j = BallClearingBonus.field_j - 5;
                  LevelProgressUpdate.field_h = LevelProgressUpdate.field_h + 6;
                  SaveResultsAndMembershipSupport.field_a = SaveResultsAndMembershipSupport.field_a + 6;
                  WeightedLruCache.field_a = WeightedLruCache.field_a + 3;
                  SessionMenuAndScoreState.field_j = SessionMenuAndScoreState.field_j + 3;
                  LoginMethodToken.field_g = LoginMethodToken.field_g + ScrollArrowButton.field_j;
                  ArchiveNetworkClient.field_l = ArchiveNetworkClient.field_l + 1;
                  if (BoundedRandomAccessFile.field_e == 0) {
                    ProxyAuthenticationRequiredException.field_d = ProxyAuthenticationRequiredException.field_d | 1 << var7;
                  }
                  LoginMethodToken.field_g = LoginMethodToken.field_g + 50;
                  BallClearingBonus.field_j = BallClearingBonus.field_j + 75;
                }
              }
            }
          }
          if (param3 != 11460) {
            stackIn_15_0 = (PuzzleTile) null;
            return stackIn_15_0;
          }
          this.onLeavingTileSupport(param4, param1, -663, param0);
          var6 = param0[param1 + this.field_s][this.field_o + param4];
          boolean decompiledNaturalLoopExit0 = false;
          while (!(decompiledNaturalLoopExit0 = (var6 instanceof MirrorTile))) {
            if (var6 instanceof TileOverlay) {
              var6 = ((TileOverlay) (var6)).field_l;
              continue;
            }
            break;
          }
          if (decompiledNaturalLoopExit0) {
            ((MirrorTile) (var6)).field_p = null;
            LevelProgressUpdate.field_h = LevelProgressUpdate.field_h + 40;
            SaveResultsAndMembershipSupport.field_a = SaveResultsAndMembershipSupport.field_a + 40;
            WeightedLruCache.field_a = WeightedLruCache.field_a + 20;
            SessionMenuAndScoreState.field_j = SessionMenuAndScoreState.field_j + 20;
          }
          stackIn_23_0 = this.field_l;
          return stackIn_23_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6_ref = decompiledCaughtException;
          stackIn_26_0 = var6_ref;
          stackIn_26_1 = new StringBuilder().append("gh.VA(");
          if (param0 == null) {
            stackIn_27_2 = "null";
          } else {
            stackIn_27_2 = "{...}";
          }
          stackIn_29_1 = ((StringBuilder) (Object) stackIn_26_1).append(stackIn_27_2).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_30_2 = "null";
          } else {
            stackIn_30_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_26_0), ((StringBuilder) (Object) stackIn_29_1).append(stackIn_30_2).append(',').append(param3).append(',').append(param4).append(')').toString());
        }
    }

    final void initializeOverlayPosition(int param0, PuzzleTile[][] param1, int param2, int param3) {
        try {
          if (param0 != -35) {
            TileInspectionEntry var6 = (TileInspectionEntry) null;
            this.showTileTooltip(49, (TileInspectionEntry) null);
          }
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "gh.KC(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + param3 + ')');
        }
    }

    final void updateRestingEntity(int param0, int param1, PuzzleTile[][] param2, int param3) {
        RuntimeException stackIn_31_0 = null;
        StringBuilder stackIn_31_1 = null;
        String stackIn_32_2 = null;
        RuntimeException decompiledCaughtException = null;
        PuzzleTile var5 = null;
        RuntimeException var5_ref = null;
        MirrorTile var6_ref_ro = null;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        TileInspectionEntry var11 = null;
        int var7Lifetime1;
        var10 = CrazyCrystals.field_B;
        try {
          this.field_v = false;
          var5 = this.field_l;
          while (true) {
            if (var5 instanceof MirrorTile) {
              var6_ref_ro = (MirrorTile) (var5);
              var7 = 0;
              while (true) {
                if (4 <= var7) {
                  return;
                }
                if (1 == var6_ref_ro.field_m) {
                  var8 = this.field_x;
                  var6_ref_ro.field_m = 0;
                  var9 = this.field_G;
                } else {
                  var6_ref_ro.field_m = 1;
                  var9 = -this.field_G;
                  var8 = -this.field_x;
                }
                this.field_G = var8;
                this.field_x = var9;
                if (!param2[this.field_x + param1][this.field_G + param3].canEntityMoveIntoTile(16736352, param2, true, this.field_x, param1, param3, (PositionedTileEntity) (this), this.field_G)) {
                  this.copyTileAttribution((byte) 73, param2[param1 + this.field_x][param3 + this.field_G]);
                  this.field_x = -this.field_x;
                  this.field_G = -this.field_G;
                  var7++;
                  continue;
                }
                break;
              }
              var6_ref_ro.copyTileAttribution((byte) 127, (PuzzleTile) (this));
              this.field_v = true;
              this.beginEntityMove(param2, param1, false, this.field_x, param3, this.field_G);
              LoginMethodToken.field_g = LoginMethodToken.field_g + ArchiveNetworkClient.field_l;
              ScrollArrowButton.field_j = ScrollArrowButton.field_j + 1;
              return;
            }
            if (var5 instanceof TileOverlay) {
              var5 = ((TileOverlay) (var5)).field_l;
              continue;
            }
            break;
          }
          var6 = 0;
          if (param0 != 1) {
            var11 = (TileInspectionEntry) null;
            this.showTileTooltip(-1, (TileInspectionEntry) null);
          }
          var7Lifetime1 = 0;
          while (true) {
            if (var7Lifetime1 >= 2) {
              return;
            }
            if (!param2[param1 + this.field_x][param3 + this.field_G].canEntityMoveIntoTile(16736352, param2, true, this.field_x, param1, param3, (PositionedTileEntity) (this), this.field_G)) {
              this.copyTileAttribution((byte) 62, param2[this.field_x + param1][this.field_G + param3]);
              this.field_x = -this.field_x;
              var6 = 1;
              this.field_G = -this.field_G;
              var7Lifetime1++;
              continue;
            }
            break;
          }
          if (var6 != 0) {
            EditableTextField.field_B.accumulateSpatialSound(64, param3 * 12, 12 * param1, 60, (byte) -111);
          }
          LoginMethodToken.field_g = LoginMethodToken.field_g + ArchiveNetworkClient.field_l;
          ScrollArrowButton.field_j = ScrollArrowButton.field_j + 1;
          this.field_v = true;
          this.beginEntityMove(param2, param1, false, this.field_x, param3, this.field_G);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5_ref = decompiledCaughtException;
          stackIn_31_0 = var5_ref;
          stackIn_31_1 = new StringBuilder().append("gh.LA(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_32_2 = "null";
          } else {
            stackIn_32_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_31_0), ((StringBuilder) (Object) stackIn_31_1).append(stackIn_32_2).append(',').append(param3).append(')').toString());
        }
    }

    final static void queueAchievementNotices(int param0) {
        int var3 = 0;
        RuntimeException decompiledCaughtException = null;
        int var1_int = 0;
        RuntimeException var1 = null;
        Object var2 = null;
        RgbSprite var4 = null;
        String var5 = null;
        String var6 = null;
        TileInspectionEntry var7 = null;
        int var8 = 0;
        TileInspectionEntry var9 = null;
        var8 = CrazyCrystals.field_B;
        try {
          if (QueuedKeyboardEvents.field_c == 0) {
            return;
          }
          var1_int = SpriteAndCanvasSupport.countSetBits(QueuedKeyboardEvents.field_c, (byte) -120);
          if (param0 != -10935) {
            return;
          }
          if (DebouncedFieldValidator.field_a != null &&
            DebouncedFieldValidator.field_a.field_l != null) {
            var9 = DebouncedFieldValidator.field_a;
            var2 = var9;
            var1_int++;
            if (300 > var9.field_f) {
              var9.field_f = 300;
            }
            while (null != ((TileInspectionEntry) (var2)).field_n) {
              var2 = ((TileInspectionEntry) (var2)).field_n;
              var1_int++;
            }
            if (var1_int > 3) {
              var2 = null;
            }
          } else {
            var2 = null;
          }
          for (var3 = 0; var3 < 17; var3++) {
            if ((QueuedKeyboardEvents.field_c & 1 << var3) != 0) {
              var4 = KeyboardInputHandler.field_b[var3];
              var5 = MouseWheelInput.field_e[var3];
              var6 = AgeValidator.substituteIndexedPlaceholders(new String[]{LevelMenuRow.field_o[var3]}, CheckboxIconRenderer.field_a, 3);
              var7 = new TileInspectionEntry(var4, var5, var6);
              if (var2 != null) {
                if (((TileInspectionEntry) (var2)).field_i) {
                  var7.field_i = true;
                }
                ((TileInspectionEntry) (var2)).field_n = var7;
              } else {
                DebouncedFieldValidator.field_a = var7;
              }
              var2 = var7;
            }
          }
          QueuedKeyboardEvents.field_c = 0;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) var1), "gh.FC(" + param0 + ')');
        }
    }

    BouncyBall(PuzzleTile param0, int param1, int param2) {
        super(param0);
        this.field_D = true;
        try {
          this.field_G = param1;
          this.field_x = param2;
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "gh.<init>(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ')');
        }
    }

    final int getEntitySupportFlags(boolean param0, int param1) {
        if (param1 != 0) {
          this.getEntitySupportFlags(true, 46);
        }
        return 12;
    }

    private final RgbSprite getBallSprite(byte param0) {
        if (this.field_G < 0) {
          return SecondaryIntrusiveHashTable.field_d;
        }
        if (this.field_G > 0) {
          return ProgressMessageDialog.field_eb;
        }
        if (this.field_x < 0) {
          return GameConnectionStage.field_a;
        }
        if (param0 != 79) {
          return (RgbSprite) null;
        }
        return SocketConnector.field_b;
    }

    final TileInspectionEntry showTileTooltip(int param0, TileInspectionEntry param1) {
        RuntimeException var3 = null;
        TileInspectionEntry stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != 23525) {
            BouncyBall.queueAchievementNotices(58);
          }
          stackIn_3_0 = PacketBuffer.getOrCreateTileHelpPanel(MembershipBenefitsMenu.field_e, param1, new BouncyBall(new FloorTile(-1), 0, 0), (byte) -83, CheckboxRenderer.field_f);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_6_0 = var3;
          stackIn_6_1 = new StringBuilder().append("gh.V(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    final PuzzleTile finishEntityMove(OffsetEntityTile param0, PuzzleTile[][] param1, int param2, int param3, int param4, int param5, int param6) {
        RuntimeException var8 = null;
        PuzzleTile stackIn_2_0 = null;
        PuzzleTile stackIn_4_0 = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          this.field_u = (38 + (this.field_u + 12 * (this.field_G + this.field_x))) % 38;
          this.field_D = param0.field_p;
          if (param4 == 17512) {
            stackIn_4_0 = super.finishEntityMove(param0, param1, param2, param3, 17512, param5, param6);
            return stackIn_4_0;
          }
          stackIn_2_0 = (PuzzleTile) null;
          return stackIn_2_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var8 = decompiledCaughtException;
          stackIn_7_0 = var8;
          stackIn_7_1 = new StringBuilder().append("gh.I(");
          if (param0 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          stackIn_10_1 = ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',');
          if (param1 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(',').append(param6).append(')').toString());
        }
    }

    final static java.net.URL buildAppletNavigationUrl(java.applet.Applet param0, java.net.URL param1, byte param2) {
        Object var3 = null;
        Object var4 = null;
        java.net.URL stackIn_11_0 = null;
        Object stackIn_14_0 = null;
        StringBuilder stackIn_14_1 = null;
        String stackIn_15_2 = null;
        StringBuilder stackIn_17_1 = null;
        String stackIn_18_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var3 = null;
          var4 = null;
          if (null != LoadingScreenState.field_f &&
            !LoadingScreenState.field_f.equals(param0.getParameter("settings"))) {
            var3 = LoadingScreenState.field_f;
            var4 = var3;
            var4 = var3;
          }
          if (param2 != 67) {
            field_y = true;
          }
          if (MeshMaterial.field_c != null &&
            !MeshMaterial.field_c.equals(param0.getParameter("session"))) {
            var4 = MeshMaterial.field_c;
          }
          stackIn_11_0 = RichTextWidget.rewriteAppletUrlContext(-1, (String) (var4), true, (String) (var3), param1);
          return stackIn_11_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_14_0 = var3;
          stackIn_14_1 = new StringBuilder().append("gh.DA(");
          if (param0 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          stackIn_17_1 = ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(',');
          if (param1 == null) {
            stackIn_18_2 = "null";
          } else {
            stackIn_18_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) (stackIn_14_0), ((StringBuilder) (Object) stackIn_17_1).append(stackIn_18_2).append(',').append(param2).append(')').toString());
        }
    }

    final void drawPositionedEntity(boolean param0, int param1, int param2, int param3, int param4, int param5) {
        if (param5 != 4261) {
          this.passesWebUpdatesToUnderlyingTile(3);
        }
        if (this.field_v) {
          this.drawBallRotationMarks(param3, false, param2, param4, -5, param1);
        }
        if (param2 == 24 &&
          param3 == 24) {
          ScoreTransferStep.field_e.draw(param1, param4 - param3);
          if (param0) {
            this.getBallSprite((byte) 79).draw(param1, param4 - param3);
          }
        } else {
          ScoreTransferStep.field_e.drawScaled(param1, param4 - param3, 2 * param2, param3 * 3);
          if (param0) {
            this.getBallSprite((byte) 79).drawScaled(param1, param4 - param3, 2 * param2, 3 * param3);
          }
        }
        if (this.field_v) {
          this.drawBallRotationMarks(param3, true, param2, param4, 2, param1);
        }
    }

    final static void queueMusicTrack(String param0, int param1, int param2, int param3) {
        RuntimeException stackIn_13_0 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        Throwable decompiledCaughtException = null;
        Object var4 = null;
        RuntimeException var4_ref = null;
        try {
          SpiderRevealStep.field_q = param0;
          if (param1 != 12) {
            field_B = -26;
          }
          AccountCreationAndBoardSupport.field_d = param3;
          var4 = ClientServicesAndAudioState.field_c;
          synchronized (var4) {
            PlayerTileEntity.field_x.resetMidiPlayback(62);
            ClientServicesAndAudioState.field_c.flushAndMarkDrainCheck();
          }
          SingleChildWidgetContainer.field_x = null;
          if (param0 != null) {
            PlayerTileEntity.field_x.setMasterVolume(-20562, param3 * param2 >> 6);
            SingleChildWidgetContainer.field_x = param0;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4_ref = (RuntimeException) (Object) decompiledCaughtException;
          stackIn_13_0 = var4_ref;
          stackIn_13_1 = new StringBuilder().append("gh.KA(");
          if (param0 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_13_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    public static void clearDeclaredStaticReferences(int param0) {
        field_z = null;
        field_E = null;
        field_F = null;
        field_t = null;
        if (param0 != 0) {
          field_F = (BitmapFont) null;
        }
        field_A = null;
    }

    final static int measureSmallFontTextWidth(String param0, int param1) {
        int var2_int = 0;
        RuntimeException var2 = null;
        int stackIn_1_0 = 0;
        RuntimeException stackIn_4_0 = null;
        StringBuilder stackIn_4_1 = null;
        String stackIn_5_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var2_int = -122 % ((param1 + 54) / 35);
          stackIn_1_0 = LevelMenuRow.field_q.lineCount(param0, 148);
          return stackIn_1_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_4_0 = var2;
          stackIn_4_1 = new StringBuilder().append("gh.K(");
          if (param0 == null) {
            stackIn_5_2 = "null";
          } else {
            stackIn_5_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_4_0), ((StringBuilder) (Object) stackIn_4_1).append(stackIn_5_2).append(',').append(param1).append(')').toString());
        }
    }

    private final void drawBallAxialRotationMarks(boolean param0, int param1, int param2, int param3, int param4, int param5, double param6, int param7) {
        boolean stackIn_4_0 = false;
        int stackIn_5_1 = 0;
        int stackIn_11_0 = 0;
        int stackIn_14_1 = 0;
        int var10;
        int var11;
        double var12;
        int var14;
        double var15;
        int var17;
        int var18;
        if (param2 != 23179) {
          return;
        }
        var10 = param4 + param3 << 4;
        var11 = (param1 << 4) + (param7 << 3);
        var12 = 0.16534698176788384 * (double)(this.field_u + this.field_G * this.field_m) + param6;
        var14 = param5;
        var15 = Math.cos(var12);
        var17 = (int)(13.856406460551018 * ((double)param4 * Math.sin(var12)));
        var18 = (int)(6.928203230275509 * (var15 * (double)param7));
        stackIn_4_0 = param0;
        stackIn_5_1 = (!(0.0 < 4.0 * (double)var14 - var15 * 13.856406460551018)) ? 0 : 1;
        if ((stackIn_4_0 ? 1 : 0) == stackIn_5_1) {
          SoftwareRasterizer.addRadialGlow(var10 - var17, var18 + (var11 + param5 * (int)((double)param7 * 8.0)), param4 << 1, 15, SpiderRevealStep.field_j);
        }
        stackIn_11_0 = (var15 * 13.856406460551018 + 4.0 * (double)var14 > 0.0) ? 0 : 1;
        stackIn_14_1 = (param0) ? 0 : 1;
        if (stackIn_11_0 == stackIn_14_1) {
          SoftwareRasterizer.addRadialGlow(var10 + var17, var11 - var18 + (int)((double)param7 * 8.0) * param5, param4 << 1, 15, SpiderRevealStep.field_j);
        }
        return;
    }

    final void readOverlayTileData(int param0, DataInputStream param1, int param2, byte param3, int param4) throws IOException {
        int var6_int = 0;
        try {
          if (param3 >= -69) {
            field_F = (BitmapFont) null;
          }
          var6_int = param1.readUnsignedByte();
          this.field_G = DelayedIncomingPacket.field_h[var6_int];
          this.field_x = ProgressDialog.field_S[var6_int];
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "gh.JC(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + param3 + ',' + param4 + ')');
        }
    }

    final void drawTileForeground(int param0, int param1, int param2, boolean param3, int param4, int param5) {
        int var7 = 18 % ((74 - param0) / 41);
        if (this.field_D) {
          super.drawTileForeground(120, param1, param2, param3, param4, param5);
        }
    }

    final boolean passesWebUpdatesToUnderlyingTile(int param0) {
        if (param0 != 0) {
          PuzzleTile var3 = (PuzzleTile) null;
          this.removeEntityFromTile((PuzzleTile[][]) null, -81, (PuzzleTile) null, 72, -60);
          return false;
        }
        return false;
    }

    final void initializeOverlayForBoard(boolean param0, boolean param1) {
        if (!param0) {
          BouncyBall.clearDeclaredStaticReferences(-98);
        }
        if (param1) {
          return;
        }
        BoundedRandomAccessFile.field_e = BoundedRandomAccessFile.field_e + 1;
    }

    final void onLeavingTileSupport(int param0, int param1, int param2, PuzzleTile[][] param3) {
        PuzzleTile var5 = null;
        int var6 = 0;
        RuntimeException stackIn_12_0 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var5_ref = null;
        var6 = CrazyCrystals.field_B;
        try {
          var5 = param3[param1][param0];
          while (true) {
            if (!(var5 instanceof MirrorTile)) {
              if (var5 instanceof TileOverlay) {
                var5 = ((TileOverlay) (var5)).field_l;
                continue;
              }
              break;
            }
            ((MirrorTile) (var5)).field_o = null;
            this.field_D = true;
            break;
          }
          if (param2 != -663) {
            this.updateRestingEntity(99, -94, (PuzzleTile[][]) null, -15);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5_ref = decompiledCaughtException;
          stackIn_12_0 = var5_ref;
          stackIn_12_1 = new StringBuilder().append("gh.BB(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_12_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(')').toString());
        }
    }

    final PuzzleTile resolveEntityTileHazard(int param0, int param1, PuzzleTile[][] param2, int param3) {
        PuzzleTile var5 = null;
        HoleTile var6 = null;
        int var7 = 0;
        PuzzleTile stackIn_5_0 = null;
        RuntimeException stackIn_15_0 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var5_ref = null;
        var7 = CrazyCrystals.field_B;
        try {
          var5 = this.field_l;
          boolean decompiledNaturalLoopExit0 = false;
          while (!(decompiledNaturalLoopExit0 = (var5 instanceof HoleTile))) {
            if (var5 instanceof TileOverlay) {
              var5 = ((TileOverlay) (var5)).field_l;
              continue;
            }
            break;
          }
          if (decompiledNaturalLoopExit0) {
            var6 = (HoleTile) (var5);
            if (null == var6.field_j) {
              RememberedLoginMethod.field_a.accumulateSpatialSound(256, param1 * 12, param0 * 12, 0, (byte) -111);
              var6.field_j = (PositionedTileEntity) (this);
              this.field_v = false;
              stackIn_5_0 = this.removeEntityFromTile(param2, param0, (PuzzleTile) (this), 11460, param1);
              return stackIn_5_0;
            }
          }
          if (param3 < 120) {
            this.field_v = true;
          }
          return (PuzzleTile) (this);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5_ref = decompiledCaughtException;
          stackIn_15_0 = var5_ref;
          stackIn_15_1 = new StringBuilder().append("gh.OA(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_15_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(',').append(param3).append(')').toString());
        }
    }

    private final void drawBallDiagonalRotationMarks(boolean param0, int param1, int param2, int param3, int param4, int param5, byte param6, double param7) {
        int stackIn_5_0 = 0;
        int stackIn_8_1 = 0;
        int stackIn_13_0 = 0;
        int stackIn_16_1 = 0;
        int var10;
        int var11;
        double var12;
        double var14;
        double var16;
        int var18;
        int var19;
        var10 = param1 + param5 << 4;
        var11 = (param4 << 3) + (param2 << 4);
        if (param6 != -105) {
          BouncyBall.clearDeclaredStaticReferences(107);
        }
        var12 = param7 + 0.16534698176788384 * (double)(this.field_m * this.field_x + this.field_u);
        var14 = Math.sin(var12);
        var16 = Math.cos(var12);
        var18 = (int)(11.313708498984761 * (double)param1);
        var19 = (int)(5.656854249492381 * (var16 * (double)param4) + 11.313708498984761 * ((double)param1 * var14));
        stackIn_5_0 = (!(0.0 < -(var16 * 11.313708498984761) + 5.656854249492381 * var14)) ? 0 : 1;
        stackIn_8_1 = (param0) ? 0 : 1;
        if (stackIn_5_0 != stackIn_8_1) {
          SoftwareRasterizer.addRadialGlow(param3 * var18 + var10, var11 - var19, param1 << 1, 15, SpiderRevealStep.field_j);
        }
        stackIn_13_0 = (!(5.656854249492381 * var14 - 11.313708498984761 * var16 < 0.0)) ? 0 : 1;
        stackIn_16_1 = (param0) ? 0 : 1;
        if (stackIn_13_0 != stackIn_16_1) {
          SoftwareRasterizer.addRadialGlow(var10 + param3 * var18, var11 + var19, param1 << 1, 15, SpiderRevealStep.field_j);
        }
    }

    final static void releaseBoardSoundPlayers(int param0) {
        int var1_int = 0;
        int var2 = CrazyCrystals.field_B;
        CampaignKeyRequest.field_i[0].applySpatialMix((byte) -123);
        CampaignKeyRequest.field_i[0] = null;
        CampaignKeyRequest.field_i[1].applySpatialMix((byte) -65);
        CampaignKeyRequest.field_i[1] = null;
        EditableTextField.field_B.applySpatialMix((byte) -127);
        EditableTextField.field_B = null;
        RememberedLoginMethod.field_a.applySpatialMix((byte) -113);
        RememberedLoginMethod.field_a = null;
        TeleportTile.field_n.applySpatialMix((byte) -84);
        TeleportTile.field_n = null;
        IntrusiveDequeIterator.field_f.applySpatialMix((byte) -74);
        IntrusiveDequeIterator.field_f = null;
        for (var1_int = 0; var1_int < 4; var1_int++) {
          ScoreTransferStep.field_h[var1_int].applySpatialMix((byte) -112);
          ScoreTransferStep.field_h[var1_int] = null;
        }
        if (param0 < 126) {
          return;
        }
        try {
          AccountServiceResult.field_e.applySpatialMix((byte) -93);
          AccountServiceResult.field_e = null;
          StartupProgressState.field_e.applySpatialMix((byte) -87);
          StartupProgressState.field_e = null;
          AwtRasterBuffer.field_a.applySpatialMix((byte) -82);
          AwtRasterBuffer.field_a = null;
          ClientExceptionSupport.field_d.applySpatialMix((byte) -87);
          ClientExceptionSupport.field_d = null;
          ClientErrorReporter.field_b.applySpatialMix((byte) -91);
          ClientErrorReporter.field_b = null;
          SoundCache.field_h.applySpatialMix((byte) -91);
          SoundCache.field_h = null;
          WidgetStateStyle.field_b.applySpatialMix((byte) -87);
          WidgetStateStyle.field_b = null;
          WhirlpoolLookupTables.field_g.applySpatialMix((byte) -118);
          WhirlpoolLookupTables.field_g = null;
          BallClearingBonus.field_h.applySpatialMix((byte) -75);
          BallClearingBonus.field_h = null;
          FullscreenFocusCanvas.field_c.applySpatialMix((byte) -17);
          FullscreenFocusCanvas.field_c = null;
          ReflectionCheckAndCameraState.field_e.applySpatialMix((byte) -64);
          ReflectionCheckAndCameraState.field_e = null;
          GameLoginHandshake.field_c.applySpatialMix((byte) -30);
          GameLoginHandshake.field_c = null;
          HighscoreCategoryMenu.field_n.applySpatialMix((byte) -32);
          HighscoreCategoryMenu.field_n = null;
          MouseInputHandler.field_d.applySpatialMix((byte) -14);
          MouseInputHandler.field_d = null;
          MembershipBenefitsMenu.field_g.applySpatialMix((byte) -75);
          MembershipBenefitsMenu.field_g = null;
          ScoreModifier.field_f.applySpatialMix((byte) -29);
          ScoreModifier.field_f = null;
          DraggableWidgetContainer.field_E.applySpatialMix((byte) -42);
          DraggableWidgetContainer.field_E = null;
          LaserHubTile.field_q.applySpatialMix((byte) -68);
          LaserHubTile.field_q = null;
          StandardContentDialog.field_db.applySpatialMix((byte) -86);
          LoginPanel.field_N.applySpatialMix((byte) -16);
          SaveResultsAndMembershipSupport.field_c.applySpatialMix((byte) -84);
          QuickChatAndSoundState.field_a.applySpatialMix((byte) -94);
          KeyCountStep.releaseBoardSoundPlayers(false);
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "gh.GC(" + param0 + ')');
        }
    }

    final static void showDisplayNameSelection(byte param0) {
        if (null != SectorCacheStore.field_a) {
          SectorCacheStore.field_a.closeDialog((byte) -45);
        }
        TileScoreTallyStep.field_d = new DisplayNameSelectionPanel();
        MouseWheelInput.field_d.replaceContent((UiWidget) (TileScoreTallyStep.field_d), (byte) -50);
        if (param0 != -10) {
          field_F = (BitmapFont) null;
        }
    }

    static {
        field_t = "You have <%0> unread messages!";
        field_E = new int[16384];
    }
}
