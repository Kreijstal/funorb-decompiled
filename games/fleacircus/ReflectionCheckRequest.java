/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ReflectionCheckRequest extends IntrusiveNode {
    int[] field_o;
    int field_k;
    static PcmSample field_l;
    static AwardListRequest field_x;
    int field_v;
    PlatformTask[] field_s;
    int[] field_r;
    static IntrusiveDeque field_t;
    static PlatformTaskDispatcher field_q;
    int[] field_p;
    static PlatformTaskDispatcher field_i;
    static RgbSprite field_j;
    static int[] field_u;
    byte[][][] field_w;
    PlatformTask[] field_n;
    static String field_m;

    final static void initializeLevelSimulation(byte param0) {
        int var2 = 0;
        int var3 = 0;
        int var6 = 0;
        int var7 = 0;
        RuntimeException decompiledCaughtException = null;
        int var1_int = 0;
        RuntimeException var1 = null;
        int var4 = 0;
        int var5 = 0;
        int var8 = 0;
        var8 = fleas.field_A ? 1 : 0;
        try {
          MenuSelectionInput.field_f = 0;
          var1_int = 61 % ((param0 + 43) / 47);
          DiskArchiveRequest.field_z = 0;
          ArchiveContainerDecoder.field_f = 0;
          RecentAwardUnlock.field_i = 0;
          DualLinkNode.field_o = 0;
          PasswordValidator.field_q = 0;
          FramedCheckboxPainter.field_f = 0;
          RadialSelectorWidget.field_L = 1;
          MenuSelectionInput.field_g = 0;
          ModalDialog.field_H = 0;
          GouraudSpanRenderer.field_d = 4;
          IntrusiveDequeCursor.field_c = 0;
          LevelPreviewSupport.field_a = 0;
          for (var2 = 0; var2 < 40; var2++) {
            for (var3 = 0; var3 < 21; var3++) {
              var4 = IntHashTable.field_c[var2][var3];
              if (var4 == 15) {
                IntHashTable.field_c[var2][var3 + 2] = (char)7;
              }
              if (1 == var4) {
                SpriteToggleButton.field_s = 8 + 16 * var2;
                ConfirmedEmailAvailabilityValidator.field_o = 16 + var3 * 16;
              }
              if (8 == var4) {
                Bzip2State.registerAnimatedLevelTile(var3, 125, 9, var2, 8);
                FadingTooltip.field_s[-1 + LevelPreviewSupport.field_a] = 1;
              }
              if (13 == var4 ||
                var4 == 27) {
                Bzip2State.registerAnimatedLevelTile(var3, 124, 27, var2, 13);
              }
              if (var4 == 12 ||
                var4 == 32) {
                Bzip2State.registerAnimatedLevelTile(var3, 127, 32, var2, 12);
              }
              if (var4 == 14 ||
                var4 == 28) {
                Bzip2State.registerAnimatedLevelTile(var3, 126, 28, var2, 14);
                SpriteToggleButton.field_u[ArchiveContainerDecoder.field_f] = var2;
                RankingRatioNumeratorColumn.field_a[ArchiveContainerDecoder.field_f] = var3;
                LinkTextPainter.field_i[ArchiveContainerDecoder.field_f] = 0;
                ArchiveContainerDecoder.field_f = ArchiveContainerDecoder.field_f + 1;
              }
              if (16 == var4 ||
                var4 == 29) {
                if (FramedCheckboxPainter.field_f != 0) {
                  DisplayMode.field_b = var3;
                  TrigonometricLookupTables.field_d = var2;
                  FramedCheckboxPainter.field_f = 2;
                } else {
                  FramedCheckboxPainter.field_f = 1;
                  IsaacRandom.field_b = var2;
                  CheckboxPainter.field_m = var3;
                }
                Bzip2State.registerAnimatedLevelTile(var3, 127, 29, var2, 16);
              }
              if (var4 == 17 ||
                var4 == 31) {
                Bzip2State.registerAnimatedLevelTile(var3, 126, 31, var2, 17);
              }
              var5 = IntHashTable.field_c[var2][var3];
              for (var6 = 0; var6 < 4; var6++) {
                for (var7 = 0; var7 < 4; var7++) {
                  if (var5 != 0) {
                    if (var5 != 1) {
                      if (3 != var5) {
                        if (var5 != 4) {
                          if (var5 != 8) {
                            if (18 == var5) {
                              IntrusiveNode.field_e[var6 + var2 * 4][var7 + var3 * 4] = -1;
                            } else {
                              if (var5 == 11) {
                                if (3 == var7) {
                                  IntrusiveNode.field_e[var6 + 4 * var2][var7 + var3 * 4] = 1;
                                } else {
                                  IntrusiveNode.field_e[4 * var2 + var6][var3 * 4 + var7] = 0;
                                }
                              } else {
                                IntrusiveNode.field_e[var6 + var2 * 4][var3 * 4 + var7] = 2;
                              }
                            }
                          } else {
                            IntrusiveNode.field_e[var2 * 4 + var6][var7 + 4 * var3] = -1;
                          }
                        } else {
                          if (var7 == var6) {
                            IntrusiveNode.field_e[4 * var2 + var6][4 * var3 + var7] = 1;
                          } else {
                            IntrusiveNode.field_e[var6 + 4 * var2][4 * var3 + var7] = 0;
                          }
                        }
                      } else {
                        if (var6 == -var7 + 3) {
                          IntrusiveNode.field_e[var6 + var2 * 4][4 * var3 + var7] = 1;
                        } else {
                          IntrusiveNode.field_e[var6 + 4 * var2][4 * var3 + var7] = 0;
                        }
                      }
                    } else {
                      IntrusiveNode.field_e[var6 + 4 * var2][var3 * 4 + var7] = 1;
                    }
                  } else {
                    IntrusiveNode.field_e[4 * var2 + var6][var7 + 4 * var3] = 0;
                  }
                }
              }
            }
          }
          DialogMessagePane.recalculateFanAirflowBounds((byte) 31);
          DialControlPainter.field_h = 6;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) var1), "fg.B(" + param0 + ')');
        }
    }

    public static void clearDeclaredStaticReferences(int param0) {
        field_u = null;
        field_t = null;
        if (param0 != -5) {
          field_i = (PlatformTaskDispatcher) null;
        }
        field_m = null;
        field_l = null;
        field_i = null;
        field_q = null;
        field_j = null;
        field_x = null;
    }

    ReflectionCheckRequest() {
    }

    static {
        field_u = new int[150];
        field_t = new IntrusiveDeque();
        field_m = null;
    }
}
