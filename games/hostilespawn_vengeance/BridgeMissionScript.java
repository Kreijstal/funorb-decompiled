/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class BridgeMissionScript extends MissionScript {
    static RgbSprite field_j;
    private GridPoint[] field_h;
    private GridPoint field_k;
    private MissionTextPrompt field_d;
    static int[][] field_o;
    private WorldEntity[] field_e;
    private GridPoint field_l;
    private GridPoint field_m;
    private GridPoint field_f;
    private boolean field_g;
    static StartupResourceLoadTracker field_i;
    private MissionTextPrompt field_p;
    static IndexedSprite[] field_n;

    final String getMissionBriefingText(boolean param0) {
        if (param0) {
          this.getMissionBriefingText(false);
        }
        if (9 == StatefulWidgetRenderer.field_t) {
          return AccountNameAndMenuSupport.field_a;
        }
        return MusicPatchPcmStream.field_m;
    }

    final static void drawContextualGameplayPrompts(int param0) {
        int stackIn_42_0;
        int stackIn_42_1;
        int stackIn_42_2;
        int stackIn_42_3;
        int stackIn_43_4 = 0;
        int stackIn_45_0;
        int stackIn_45_1;
        int stackIn_45_2;
        int stackIn_45_3;
        int stackIn_46_4 = 0;
        int stackIn_48_0;
        int stackIn_48_1;
        int stackIn_48_2;
        int stackIn_48_3;
        int stackIn_49_4 = 0;
        int stackIn_51_0;
        int stackIn_51_1;
        int stackIn_51_2;
        int stackIn_51_3;
        int stackIn_52_4 = 0;
        int stackIn_54_0;
        int stackIn_54_1;
        int stackIn_54_2;
        int stackIn_54_3;
        int stackIn_55_4 = 0;
        int stackIn_57_0;
        int stackIn_57_1;
        int stackIn_57_2;
        int stackIn_57_3;
        int stackIn_58_4 = 0;
        int stackIn_60_0;
        int stackIn_60_1;
        int stackIn_60_2;
        int stackIn_60_3;
        int stackIn_61_4 = 0;
        int stackIn_63_0;
        int stackIn_63_1;
        int stackIn_63_2;
        int stackIn_63_3;
        int stackIn_64_4 = 0;
        int stackIn_66_0;
        int stackIn_66_1;
        int stackIn_66_2;
        int stackIn_66_3;
        int stackIn_67_4 = 0;
        int stackIn_69_0;
        int stackIn_69_1;
        int stackIn_69_2;
        int stackIn_69_3;
        int stackIn_70_4 = 0;
        int stackIn_72_0;
        int stackIn_72_1;
        int stackIn_72_2;
        int stackIn_72_3;
        int stackIn_73_4 = 0;
        int stackIn_75_0;
        int stackIn_75_1;
        int stackIn_75_2;
        int stackIn_75_3;
        int stackIn_76_4 = 0;
        int stackIn_78_0;
        int stackIn_78_1;
        int stackIn_78_2;
        int stackIn_78_3;
        int stackIn_79_4 = 0;
        int stackIn_81_0;
        int stackIn_81_1;
        int stackIn_81_2;
        int stackIn_81_3;
        int stackIn_82_4 = 0;
        int stackIn_84_0;
        int stackIn_84_1;
        int stackIn_84_2;
        int stackIn_84_3;
        int stackIn_85_4 = 0;
        int stackIn_87_0;
        int stackIn_87_1;
        int stackIn_87_2;
        int stackIn_87_3;
        int stackIn_88_4;
        int stackIn_99_0;
        int stackIn_99_1;
        int stackIn_99_2;
        int stackIn_99_3;
        int stackIn_99_4;
        int stackIn_100_5 = 0;
        int stackIn_102_0;
        int stackIn_102_1;
        int stackIn_102_2;
        int stackIn_102_3;
        int stackIn_102_4;
        int stackIn_103_5 = 0;
        int stackIn_105_0;
        int stackIn_105_1;
        int stackIn_105_2;
        int stackIn_105_3;
        int stackIn_105_4;
        int stackIn_106_5;
        RuntimeException decompiledCaughtException = null;
        int var1_int = 0;
        RuntimeException var1 = null;
        int var2 = 0;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        MissionTextPrompt[] var7 = null;
        MissionTextPrompt var8 = null;
        MissionTextPrompt[] var9 = null;
        MissionTextPrompt var10 = null;
        GridPoint var11 = null;
        GridPoint var12 = null;
        GridPoint var13 = null;
        MissionTextPrompt var10Lifetime1;
        MissionTextPrompt var10Lifetime2;
        int var1_intLifetime1;
        int var2Lifetime1;
        int var3Lifetime1;
        int var4Lifetime1;
        int var5Lifetime1;
        int var5Lifetime2;
        int var1_intLifetime2;
        int var2Lifetime1Lifetime1;
        int var2Lifetime1Lifetime2;
        var6 = HostileSpawn.field_I ? 1 : 0;
        try {
          if (MissionSelectionAndResourceAccess.field_c == 9 &&
            AccountNameNormalizationSupport.field_b &&
            AccountTextAndPasswordRules.field_e.length > 0) {
            var7 = AccountTextAndPasswordRules.field_e;
            for (var2 = 0; var7.length > var2; var2++) {
              var8 = var7[var2];
              var10 = var8;
              var10Lifetime2 = var8;
              var8.drawActivePromptOrMarkOffscreen(-116);
            }
          }
          if (MissionSelectionAndResourceAccess.field_c == 0 &&
            FieldValidationStatus.field_c == 0 &&
            0 <= ModalDialog.field_L) {
            if (WeightedObjectCache.field_i != ClientLookupTables.field_d) {
              var9 = AccountTextAndPasswordRules.field_e;
              for (var2Lifetime1 = 0; var9.length > var2Lifetime1; var2Lifetime1++) {
                var10Lifetime1 = var9[var2Lifetime1];
                var10Lifetime1.drawIfCurrentPrompt(32669);
              }
            }
            if (ModalDialog.field_L == 0 &&
              TextHotspotBounds.field_m[0].field_j.field_e <= 43 &&
              58 >= TextHotspotBounds.field_m[0].field_j.field_g) {
              ModalDialog.field_L = 1;
              var11 = new GridPoint(42, 52);
              TextHotspotBounds.field_m[ProxySocketFactory.field_j] = new WorldEntity(var11, 6, MissionSelectionAndResourceAccess.field_c);
              AccountSessionSnapshot.field_a.field_c[var11.getClampedTileIndex(-4)] = 3;
              ProxySocketFactory.field_j = ProxySocketFactory.field_j + 1;
            }
            if (ModalDialog.field_L == 0 &&
              TextHotspotBounds.field_m[0].field_j.field_e >= 48 &&
              TextHotspotBounds.field_m[0].field_j.field_g <= 56) {
              ModalDialog.field_L = 2;
              var12 = new GridPoint(42, 52);
              TextHotspotBounds.field_m[ProxySocketFactory.field_j] = new WorldEntity(var12, 6, MissionSelectionAndResourceAccess.field_c);
              AccountSessionSnapshot.field_a.field_c[var12.getClampedTileIndex(-4)] = 3;
              ProxySocketFactory.field_j = ProxySocketFactory.field_j + 1;
            }
            if (ModalDialog.field_L == 0) {
              var1_int = -PendingByteArrayRead.field_p.field_e + 888;
              var2Lifetime1Lifetime1 = -PendingByteArrayRead.field_p.field_g + 800 - 32 + 452;
              var3 = 320;
              var1_int -= 64;
              var4 = 102;
              SoftwareRasterizer.setClip(-16 + (var3 / 2 + var1_int), 39 + (var4 + var2Lifetime1Lifetime1), var3 / 2 + (var1_int + 16), 42 + var2Lifetime1Lifetime1 + var4);
              stackIn_42_0 = var1_int + (var3 / 2 - 3);
              stackIn_42_1 = 39 + (var2Lifetime1Lifetime1 + var4);
              stackIn_42_2 = 32;
              stackIn_42_3 = 65280;
              if (LoginCredentials.field_c < 256) {
                stackIn_43_4 = LoginCredentials.field_c;
              } else {
                stackIn_43_4 = 512 - LoginCredentials.field_c;
              }
              SoftwareRasterizer.fillCircleAlpha(stackIn_42_0, stackIn_42_1, stackIn_42_2, stackIn_42_3, stackIn_43_4 >> 4);
              stackIn_45_0 = 2 + (var1_int + var3 / 2);
              stackIn_45_1 = var2Lifetime1Lifetime1 + var4 + 39;
              stackIn_45_2 = 32;
              stackIn_45_3 = 16711680;
              if (LoginCredentials.field_c >= 256) {
                stackIn_46_4 = -LoginCredentials.field_c + 512;
              } else {
                stackIn_46_4 = LoginCredentials.field_c;
              }
              SoftwareRasterizer.fillCircleAlpha(stackIn_45_0, stackIn_45_1, stackIn_45_2, stackIn_45_3, stackIn_46_4 >> 4);
              stackIn_48_0 = var1_int + var3 / 2 - 3;
              stackIn_48_1 = 39 + var2Lifetime1Lifetime1 + var4;
              stackIn_48_2 = 24;
              stackIn_48_3 = 65280;
              if (256 > LoginCredentials.field_c) {
                stackIn_49_4 = LoginCredentials.field_c;
              } else {
                stackIn_49_4 = 512 - LoginCredentials.field_c;
              }
              SoftwareRasterizer.fillCircleAlpha(stackIn_48_0, stackIn_48_1, stackIn_48_2, stackIn_48_3, stackIn_49_4 >> 4);
              stackIn_51_0 = 2 + (var1_int + var3 / 2);
              stackIn_51_1 = var4 + (var2Lifetime1Lifetime1 + 39);
              stackIn_51_2 = 24;
              stackIn_51_3 = 16711680;
              if (LoginCredentials.field_c >= 256) {
                stackIn_52_4 = -LoginCredentials.field_c + 512;
              } else {
                stackIn_52_4 = LoginCredentials.field_c;
              }
              SoftwareRasterizer.fillCircleAlpha(stackIn_51_0, stackIn_51_1, stackIn_51_2, stackIn_51_3, stackIn_52_4 >> 4);
              stackIn_54_0 = -3 + (var1_int + var3 / 2);
              stackIn_54_1 = 39 + var2Lifetime1Lifetime1 + var4;
              stackIn_54_2 = 16;
              stackIn_54_3 = 65280;
              if (LoginCredentials.field_c >= 256) {
                stackIn_55_4 = -LoginCredentials.field_c + 512;
              } else {
                stackIn_55_4 = LoginCredentials.field_c;
              }
              SoftwareRasterizer.fillCircleAlpha(stackIn_54_0, stackIn_54_1, stackIn_54_2, stackIn_54_3, stackIn_55_4 >> 4);
              stackIn_57_0 = 2 + var1_int + var3 / 2;
              stackIn_57_1 = 39 + (var2Lifetime1Lifetime1 + var4);
              stackIn_57_2 = 16;
              stackIn_57_3 = 16711680;
              if (LoginCredentials.field_c < 256) {
                stackIn_58_4 = LoginCredentials.field_c;
              } else {
                stackIn_58_4 = 512 - LoginCredentials.field_c;
              }
              SoftwareRasterizer.fillCircleAlpha(stackIn_57_0, stackIn_57_1, stackIn_57_2, stackIn_57_3, stackIn_58_4 >> 4);
              SoftwareRasterizer.setClip(0, 42 + (var4 + var2Lifetime1Lifetime1), 640, 480);
              stackIn_60_0 = -3 + (var3 / 2 + var1_int);
              stackIn_60_1 = 39 + var4 + var2Lifetime1Lifetime1;
              stackIn_60_2 = 32;
              stackIn_60_3 = 65280;
              if (LoginCredentials.field_c >= 256) {
                stackIn_61_4 = -LoginCredentials.field_c + 512;
              } else {
                stackIn_61_4 = LoginCredentials.field_c;
              }
              SoftwareRasterizer.fillCircleAlpha(stackIn_60_0, stackIn_60_1, stackIn_60_2, stackIn_60_3, stackIn_61_4 >> 4);
              stackIn_63_0 = var3 / 2 + (var1_int + 2);
              stackIn_63_1 = var2Lifetime1Lifetime1 + (var4 + 39);
              stackIn_63_2 = 32;
              stackIn_63_3 = 16711680;
              if (LoginCredentials.field_c >= 256) {
                stackIn_64_4 = -LoginCredentials.field_c + 512;
              } else {
                stackIn_64_4 = LoginCredentials.field_c;
              }
              SoftwareRasterizer.fillCircleAlpha(stackIn_63_0, stackIn_63_1, stackIn_63_2, stackIn_63_3, stackIn_64_4 >> 4);
              stackIn_66_0 = var1_int + var3 / 2 - 3;
              stackIn_66_1 = var2Lifetime1Lifetime1 + var4 + 39;
              stackIn_66_2 = 24;
              stackIn_66_3 = 65280;
              if (256 <= LoginCredentials.field_c) {
                stackIn_67_4 = -LoginCredentials.field_c + 512;
              } else {
                stackIn_67_4 = LoginCredentials.field_c;
              }
              SoftwareRasterizer.fillCircleAlpha(stackIn_66_0, stackIn_66_1, stackIn_66_2, stackIn_66_3, stackIn_67_4 >> 4);
              stackIn_69_0 = 2 + var1_int + var3 / 2;
              stackIn_69_1 = 39 + (var2Lifetime1Lifetime1 + var4);
              stackIn_69_2 = 24;
              stackIn_69_3 = 16711680;
              if (LoginCredentials.field_c < 256) {
                stackIn_70_4 = LoginCredentials.field_c;
              } else {
                stackIn_70_4 = 512 - LoginCredentials.field_c;
              }
              SoftwareRasterizer.fillCircleAlpha(stackIn_69_0, stackIn_69_1, stackIn_69_2, stackIn_69_3, stackIn_70_4 >> 4);
              stackIn_72_0 = var1_int + (var3 / 2 - 3);
              stackIn_72_1 = var4 + (var2Lifetime1Lifetime1 + 39);
              stackIn_72_2 = 16;
              stackIn_72_3 = 65280;
              if (LoginCredentials.field_c < 256) {
                stackIn_73_4 = LoginCredentials.field_c;
              } else {
                stackIn_73_4 = 512 - LoginCredentials.field_c;
              }
              SoftwareRasterizer.fillCircleAlpha(stackIn_72_0, stackIn_72_1, stackIn_72_2, stackIn_72_3, stackIn_73_4 >> 4);
              stackIn_75_0 = 2 + (var3 / 2 + var1_int);
              stackIn_75_1 = var4 + (var2Lifetime1Lifetime1 + 39);
              stackIn_75_2 = 16;
              stackIn_75_3 = 16711680;
              if (LoginCredentials.field_c >= 256) {
                stackIn_76_4 = -LoginCredentials.field_c + 512;
              } else {
                stackIn_76_4 = LoginCredentials.field_c;
              }
              SoftwareRasterizer.fillCircleAlpha(stackIn_75_0, stackIn_75_1, stackIn_75_2, stackIn_75_3, stackIn_76_4 >> 4);
              SoftwareRasterizer.setClip(0, var2Lifetime1Lifetime1 + var4 + 38, 640, 480);
              stackIn_78_0 = -3 + (var1_int + var3 / 2);
              stackIn_78_1 = var4 + var2Lifetime1Lifetime1 + 39;
              stackIn_78_2 = 4;
              stackIn_78_3 = 65280;
              if (256 > LoginCredentials.field_c) {
                stackIn_79_4 = LoginCredentials.field_c;
              } else {
                stackIn_79_4 = -LoginCredentials.field_c + 512;
              }
              SoftwareRasterizer.fillCircleAlpha(stackIn_78_0, stackIn_78_1, stackIn_78_2, stackIn_78_3, stackIn_79_4 >> 1);
              stackIn_81_0 = 2 + var1_int + var3 / 2;
              stackIn_81_1 = 39 + (var2Lifetime1Lifetime1 + var4);
              stackIn_81_2 = 4;
              stackIn_81_3 = 16711680;
              if (LoginCredentials.field_c >= 256) {
                stackIn_82_4 = -LoginCredentials.field_c + 512;
              } else {
                stackIn_82_4 = LoginCredentials.field_c;
              }
              SoftwareRasterizer.fillCircleAlpha(stackIn_81_0, stackIn_81_1, stackIn_81_2, stackIn_81_3, stackIn_82_4 >> 1);
              stackIn_84_0 = -3 + (var1_int + var3 / 2);
              stackIn_84_1 = var2Lifetime1Lifetime1 + var4 + 39;
              stackIn_84_2 = 2;
              stackIn_84_3 = 16777215;
              if (LoginCredentials.field_c >= 256) {
                stackIn_85_4 = 512 - LoginCredentials.field_c;
              } else {
                stackIn_85_4 = LoginCredentials.field_c;
              }
              SoftwareRasterizer.fillCircleAlpha(stackIn_84_0, stackIn_84_1, stackIn_84_2, stackIn_84_3, stackIn_85_4 >> 1);
              stackIn_87_0 = 2 + var3 / 2 + var1_int;
              stackIn_87_1 = 39 + (var4 + var2Lifetime1Lifetime1);
              stackIn_87_2 = 2;
              stackIn_87_3 = 16777215;
              if (LoginCredentials.field_c < 256) {
                stackIn_88_4 = LoginCredentials.field_c;
              } else {
                stackIn_88_4 = 512 - LoginCredentials.field_c;
              }
              SoftwareRasterizer.fillCircleAlpha(stackIn_87_0, stackIn_87_1, stackIn_87_2, stackIn_87_3, stackIn_88_4 >> 1);
              SoftwareRasterizer.resetClip();
            }
            if (ModalDialog.field_L == 1 ||
              ModalDialog.field_L == 2) {
              var13 = new GridPoint(42, 52);
              if (AccountSessionSnapshot.field_a.field_c[var13.getClampedTileIndex(-4)] != 3) {
                ModalDialog.field_L = 3;
              }
            }
            if (1 == ModalDialog.field_L) {
              var1_intLifetime2 = -32 + (-PendingByteArrayRead.field_p.field_e + 576 + 321);
              var2Lifetime1Lifetime2 = 425 - PendingByteArrayRead.field_p.field_g + 710;
              var3Lifetime1 = 256;
              var4Lifetime1 = 70;
              var5 = 14;
              stackIn_99_0 = -var5 + (var3Lifetime1 / 2 + var1_intLifetime2 + 3);
              stackIn_99_1 = var2Lifetime1Lifetime2 + (var4Lifetime1 - (-55 + var5));
              stackIn_99_2 = var5 << 1;
              stackIn_99_3 = var5 << 1;
              stackIn_99_4 = 16711680;
              if (LoginCredentials.field_c < 256) {
                stackIn_100_5 = LoginCredentials.field_c;
              } else {
                stackIn_100_5 = 512 - LoginCredentials.field_c;
              }
              SoftwareRasterizer.fillRectangleAlpha(stackIn_99_0, stackIn_99_1, stackIn_99_2, stackIn_99_3, stackIn_99_4, stackIn_100_5 >> 1);
              var5Lifetime1 = 15;
              stackIn_102_0 = -var5Lifetime1 + 3 + var1_intLifetime2 + var3Lifetime1 / 2;
              stackIn_102_1 = 55 + var4Lifetime1 + (var2Lifetime1Lifetime2 - var5Lifetime1);
              stackIn_102_2 = var5Lifetime1 << 1;
              stackIn_102_3 = var5Lifetime1 << 1;
              stackIn_102_4 = 16711680;
              if (LoginCredentials.field_c < 256) {
                stackIn_103_5 = LoginCredentials.field_c;
              } else {
                stackIn_103_5 = -LoginCredentials.field_c + 512;
              }
              SoftwareRasterizer.fillRectangleAlpha(stackIn_102_0, stackIn_102_1, stackIn_102_2, stackIn_102_3, stackIn_102_4, stackIn_103_5 >> 2);
              var5Lifetime2 = 16;
              stackIn_105_0 = 3 + (var3Lifetime1 / 2 + (var1_intLifetime2 - var5Lifetime2));
              stackIn_105_1 = 55 + (var4Lifetime1 + var2Lifetime1Lifetime2) - var5Lifetime2;
              stackIn_105_2 = var5Lifetime2 << 1;
              stackIn_105_3 = var5Lifetime2 << 1;
              stackIn_105_4 = 16711680;
              if (256 > LoginCredentials.field_c) {
                stackIn_106_5 = LoginCredentials.field_c;
              } else {
                stackIn_106_5 = 512 - LoginCredentials.field_c;
              }
              SoftwareRasterizer.fillRectangleAlpha(stackIn_105_0, stackIn_105_1, stackIn_105_2, stackIn_105_3, stackIn_105_4, stackIn_106_5 >> 3);
            }
            if (ModalDialog.field_L == 3 &&
              TextHotspotBounds.field_m[0].field_j.field_e <= 42 &&
              TextHotspotBounds.field_m[0].field_j.field_g <= 49) {
              ModalDialog.field_L = 4;
            }
            if (ModalDialog.field_L == 4 &&
              TextHotspotBounds.field_m[0].field_j.field_e <= 42 &&
              TextHotspotBounds.field_m[0].field_j.field_g <= 49) {
              ModalDialog.field_L = 5;
            }
            if (ModalDialog.field_L == 5 &&
              50 <= TextHotspotBounds.field_m[0].field_j.field_e) {
              ModalDialog.field_L = 10;
            }
            if (ModalDialog.field_L == 10 &&
              TextHotspotBounds.field_m[0].field_j.field_e == 63 &&
              TextHotspotBounds.field_m[0].field_j.field_g <= 30) {
              ModalDialog.field_L = 11;
            }
            if (ModalDialog.field_L == 10 &&
              TextHotspotBounds.field_m[0].field_j.field_e == 77 &&
              TextHotspotBounds.field_m[0].field_j.field_g >= 43) {
              ModalDialog.field_L = 12;
            }
            if (ModalDialog.field_L >= 10 &&
              12 >= ModalDialog.field_L &&
              TextHotspotBounds.field_m[0].field_j.field_e >= 82 &&
              TextHotspotBounds.field_m[0].field_j.field_g >= 30) {
              ModalDialog.field_L = 13;
            }
            if (DebouncedFieldValidator.field_a &&
              ClientLookupTables.field_d != WeightedObjectCache.field_i) {
              ModalDialog.field_L = 14;
            }
            if (ModalDialog.field_L == 13 &&
              StatefulWidgetRenderer.field_t == 0) {
              ModalDialog.field_L = 14;
            }
          } else if (MissionSelectionAndResourceAccess.field_c == 1 &&
            FieldValidationStatus.field_c == 0) {
            if (!TriangleRasterizer.field_a &&
              TextHotspotBounds.field_m[0].field_j.field_e < 35) {
              AccountTextAndPasswordRules.field_e[0].drawIfVisible((byte) -74);
            }
            if (TriangleRasterizer.field_a &&
              ClientLookupTables.field_d != WeightedObjectCache.field_i) {
              AccountTextAndPasswordRules.field_e[1].drawIfVisible((byte) -50);
            }
          } else {
            if (MissionSelectionAndResourceAccess.field_c == 3 &&
              FieldValidationStatus.field_c == 0 &&
              ReflectionCheckRequest.field_u < 1500) {
              AccountTextAndPasswordRules.field_e[0].field_a = 1;
              AccountTextAndPasswordRules.field_e[0].drawIfVisible((byte) -71);
            }
          }
          if (ActiveMissionAndAudioState.field_g != null) {
            ActiveMissionAndAudioState.field_g.drawMissionPrompts((byte) 115);
          }
          var1_intLifetime1 = -98 / ((param0 + 81) / 35);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) var1), "dd.B(" + param0 + ')');
        }
    }

    final static FrameTimer createNanoFrameTimer(boolean param0) {
        if (param0) {
          field_i = (StartupResourceLoadTracker) null;
        }
        return (FrameTimer) ((Object) new NanoFrameTimer());
    }

    final void onMissionEnded(int param0) {
        int var3 = 0;
        int var4 = HostileSpawn.field_I ? 1 : 0;
        if (param0 != 0) {
          this.field_d = (MissionTextPrompt) null;
        }
        int var2 = 1;
        for (var3 = 1; 8 > var3; var3++) {
          if (!VolumeRampingMidiPcmStream.field_Q[var3]) {
            var2 = 0;
            break;
          }
        }
        if (var2 != 0) {
          LinkTextWidgetRenderer.unlockAchievement(230, (byte) -111, 25);
        }
    }

    final void drawMissionPrompts(byte param0) {
        int var2 = -99 / ((-48 - param0) / 38);
        if (this.field_d.field_l > 0 &&
          !this.field_d.drawIfVisible((byte) -87)) {
          this.field_d.field_l = -1;
        }
        if (this.field_p.field_l > 0 &&
          !this.field_p.drawIfVisible((byte) -65)) {
          this.field_p.field_l = -1;
        }
    }

    public static void clearSharedMenuResources(boolean param0) {
        field_i = null;
        field_o = (int[][]) null;
        if (!param0) {
          BridgeMissionScript.drawContextualGameplayPrompts(73);
        }
        field_j = null;
        field_n = null;
    }

    final void initializeMission(int param0) {
        int incrementValue$0 = 0;
        int[] var2;
        int var3;
        int var4;
        int var5;
        int[] var6;
        int[] var7;
        int[] var8;
        int var3Lifetime1;
        int var4Lifetime1;
        var5 = HostileSpawn.field_I ? 1 : 0;
        var8 = AccountSessionSnapshot.field_a.field_v;
        var7 = var8;
        var6 = var7;
        var2 = var6;
        this.field_l = new GridPoint(var8[0], var8[1]);
        this.field_f = new GridPoint(var8[2], var8[3]);
        this.field_m = new GridPoint(var8[4], var8[5]);
        for (var3 = 0; this.field_h.length > var3; var3++) {
          this.field_h[var3] = new GridPoint(var6[10 + 2 * var3], var6[1 + (10 + 2 * var3)]);
        }
        this.field_d = new MissionTextPrompt(StandardContentDialog.field_kb, 0, 24 * this.field_m.field_g - 168, 200);
        this.field_d.field_l = 0;
        this.field_p = new MissionTextPrompt(PacketBuffer.field_o, 0, 0, 200);
        this.field_p.field_l = 0;
        var3Lifetime1 = param0;
        for (var4 = 0; ProxySocketFactory.field_j > var4; var4++) {
          if (TextHotspotBounds.field_m[var4].field_i == 22 ||
            TextHotspotBounds.field_m[var4].field_i == 5) {
            incrementValue$0 = var3Lifetime1;
            var3Lifetime1++;
            this.field_e[incrementValue$0] = TextHotspotBounds.field_m[var4];
          }
        }
        this.field_k = new GridPoint();
        for (var4Lifetime1 = 0; var4Lifetime1 < AccountValidationError.field_a; var4Lifetime1++) {
          if (DestructibleTileSupport.field_b[var4Lifetime1].field_i == 0 &&
            DestructibleTileSupport.field_b[var4Lifetime1].field_h == 4) {
            this.field_k.copyCoordinatesFrom((byte) 46, DestructibleTileSupport.field_b[var4Lifetime1].field_j);
          }
        }
        CrossfadingMidiPcmStream.selectObjectiveWaypoint(9, param0 ^ 1);
        LabeledWidgetContainer.field_E.copyCoordinatesFrom((byte) 46, this.field_l);
        if (AccountNameNormalizationSupport.field_b) {
          TextHotspotBounds.field_m[0].field_j.copyCoordinatesFrom((byte) 46, this.field_l);
          VolumeRampingMidiPcmStream.field_Q[1] = true;
          VolumeRampingMidiPcmStream.field_U[0] = 1;
          VolumeRampingMidiPcmStream.field_ib[0] = 420;
        }
    }

    final void updateMission(int param0) {
        int var4_int = 0;
        int var5 = 0;
        int var3;
        WorldEntity[] var4;
        WorldEntity var6;
        int var7;
        GridPoint var8;
        int var3Lifetime1;
        int var3Lifetime2;
        var7 = HostileSpawn.field_I ? 1 : 0;
        var8 = TextHotspotBounds.field_m[0].field_j;
        if (this.field_d.field_l == 0) {
          var3 = SocketArchiveNetworkClient.manhattanDistance(var8, (byte) -77, this.field_m);
          if (var3 <= 4) {
            this.field_d.field_l = this.field_m.field_e * 24 + 24;
          }
        }
        if (this.field_p.field_l == 0) {
          for (var4_int = 0; var4_int < this.field_h.length; var4_int++) {
            var3Lifetime1 = SocketArchiveNetworkClient.manhattanDistance(var8, (byte) -102, this.field_h[var4_int]);
            if (var3Lifetime1 < 2) {
              if (var4_int >= 4) {
                this.field_p.field_l = -200 + 24 * (-2 + this.field_h[var4_int].field_e);
              } else {
                this.field_p.field_l = (this.field_h[var4_int].field_e + 2) * 24;
              }
              if ((1 & var4_int) == 0) {
                this.field_p.field_d = this.field_h[var4_int].field_g * 24;
              } else {
                this.field_p.field_d = -24 + this.field_h[var4_int].field_g * 24;
              }
            }
          }
        }
        if (9 == StatefulWidgetRenderer.field_t &&
          !this.field_g) {
          var3Lifetime2 = SocketArchiveNetworkClient.manhattanDistance(var8, (byte) -117, this.field_l);
          if (var3Lifetime2 < 2) {
            this.field_g = true;
            LoginCredentials.startScriptedPlayerSequence((double)(this.field_l.field_e + 1), 0, (double)this.field_l.field_g + 1.5, true, 128);
          }
        } else {
          if (StatefulWidgetRenderer.field_t == 9 &&
            this.field_g &&
            ClientLookupTables.field_d != WeightedObjectCache.field_i) {
            LinkTextWidgetRenderer.unlockAchievement(236, (byte) 103, 19);
            CrossfadingMidiPcmStream.selectObjectiveWaypoint(0, 1);
            LabeledWidgetContainer.field_E.copyCoordinatesFrom((byte) 46, this.field_f);
            this.field_d.field_l = -1;
            this.field_p.field_l = -1;
            var4 = this.field_e;
            for (var5 = 0; var5 < var4.length; var5++) {
              var6 = var4[var5];
              var6.field_I = 0;
            }
          }
        }
        if (9 == StatefulWidgetRenderer.field_t) {
          this.field_e[1].field_I = this.field_e[1].field_x;
          this.field_e[7].field_I = this.field_e[7].field_x;
          this.field_e[8].field_I = this.field_e[8].field_x;
        }
        boolean decompiledFrameRemainder0 = true;
        if (~StatefulWidgetRenderer.field_t == param0) {
          if (LabeledWidgetContainer.field_E.field_g - 1 > var8.field_g) {
            if ((((ReflectionCheckRequest.field_u & 15) == 0)) &&
              (!(this.field_g))) {
              this.placeAmmoPickupIfAbsent(this.field_k, param0 + 0);
            }
            decompiledFrameRemainder0 = false;
          }
          else {
            if (1 + LabeledWidgetContainer.field_E.field_g < var8.field_g) {
              if ((((ReflectionCheckRequest.field_u & 15) == 0)) &&
                (!(this.field_g))) {
                this.placeAmmoPickupIfAbsent(this.field_k, param0 + 0);
              }
              decompiledFrameRemainder0 = false;
            }
            else {
              if (var8.field_e != 1 + LabeledWidgetContainer.field_E.field_e) {
                if ((((ReflectionCheckRequest.field_u & 15) == 0)) &&
                  (!(this.field_g))) {
                  this.placeAmmoPickupIfAbsent(this.field_k, param0 + 0);
                }
                decompiledFrameRemainder0 = false;
              }
              else {
                AccountNameAndAchievementSupport.awardMissionAchievement(false, 2);
              }
            }
          }
        }
        if ((decompiledFrameRemainder0) && ((ReflectionCheckRequest.field_u & 15) == 0 &&
          !this.field_g)) {
          this.placeAmmoPickupIfAbsent(this.field_k, param0 + 0);
        }

    }

    public BridgeMissionScript() {
        this.field_h = new GridPoint[6];
        this.field_e = new WorldEntity[10];
    }

    static {
        field_o = new int[][]{new int[]{0, 29, 3, 33, 2, 14, 11}, new int[]{5}, new int[]{24, 15, 5}, new int[]{}, new int[]{5, 15}, new int[]{1, 22, 12, 13, 7}, new int[]{5, 15}, new int[]{6}, new int[]{24, 7}, new int[]{15, 16}, new int[]{15, 16}, new int[]{25}, new int[]{25}, new int[]{15, 16}, new int[]{15, 16}, new int[]{15, 16}, new int[]{30, 31, 5}, new int[]{12, 13, 4, 5}};
    }
}
