/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ChangeCreatureStatOrHealthEffect extends EventEffect {
    static IndexedSprite[] field_i;
    static Sprite field_l;
    static UiComponent field_k;
    private int field_j;

    final static String decodeArchiveTextBytes(byte[] param0, boolean param1) {
        RuntimeException var2 = null;
        String stackIn_4_0 = null;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1) {
            ChangeCreatureStatOrHealthEffect.createMouseWheelInput(82);
          }
          stackIn_4_0 = RandomBrickOperator.decodeCp1252String(0, param0, (byte) 104, param0.length);
          return stackIn_4_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_8_0 = var2;
          stackIn_8_1 = new StringBuilder().append("qq.D(");
          if (param0 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param1).append(')').toString());
        }
    }

    final void write(PacketBuffer param0, byte param1) {
        RuntimeException runtimeException = null;
        int var3_int = 0;
        RuntimeException stackIn_5_0 = null;
        StringBuilder stackIn_5_1 = null;
        String stackIn_6_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          FlirtAnimation.writePackedCreatureReference(this.target, 119, param0);
          var3_int = -74 / ((34 - param1) / 58);
          param0.writeByte(this.field_j, 0);
          param0.writeShort(this.field_f, -127);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_5_0 = runtimeException;
          stackIn_5_1 = new StringBuilder().append("qq.A(");
          if (param0 == null) {
            stackIn_6_2 = "null";
          } else {
            stackIn_6_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_5_0), ((StringBuilder) (Object) stackIn_5_1).append(stackIn_6_2).append(',').append(param1).append(')').toString());
        }
    }

    final static void drawRisingEffectParticles(IntrusiveDeque param0, int param1, int param2, int param3) {
        RuntimeException stackIn_16_0 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        RuntimeException decompiledCaughtException = null;
        DirectionalBattleParticle var4 = null;
        RuntimeException var4_ref = null;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        var7 = BachelorFridge.field_y;
        try {
          var4 = (DirectionalBattleParticle) (param0.beginForward((byte) 90));
          param1 += 32;
          var5 = 0;
          if (param3 != -3227) {
            return;
          }
          while (var4 != null) {
            var6 = (var4.field_h * 326565 + var4.field_i * 8357 & 630) + (var4.field_o >> 1);
            if (var7 != 0) {
              return;
            }
            if (256 < var6) {
              var6 = 256;
            }
            TutorialLesson.field_b[1 + (var5 & 1)].drawWithOpacity(param1 + (var4.field_i >> 4) - 32, -32 + (-(var4.field_h >> 5) + (param2 + (var4.field_q >> 4)) - 2), var4.field_o << 3);
            var5++;
            var4 = (DirectionalBattleParticle) (param0.nextForward(param3 ^ -3227));
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4_ref = decompiledCaughtException;
          stackIn_16_0 = var4_ref;
          stackIn_16_1 = new StringBuilder().append("qq.E(");
          if (param0 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_16_0), ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    final static EmailValidationError validateEmailAddress(int param0, String param1) {
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        String var4 = null;
        String var5 = null;
        EmailValidationError var6 = null;
        EmailValidationError stackIn_5_0 = null;
        EmailValidationError stackIn_10_0 = null;
        EmailValidationError stackIn_13_0 = null;
        EmailValidationError stackIn_15_0 = null;
        RuntimeException stackIn_19_0 = null;
        StringBuilder stackIn_19_1 = null;
        String stackIn_20_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (null != param1 &&
            param1.length() != 0) {
            var3 = 46 / ((param0 + 32) / 45);
            var2_int = param1.indexOf('@');
            if (var2_int == -1) {
              stackIn_10_0 = BacteriumTimedPoseAnimation.field_j;
              return stackIn_10_0;
            }
            var4 = param1.substring(0, var2_int);
            var5 = param1.substring(1 + var2_int);
            var6 = FridgeFoodIconWidget.validateEmailLocalPart(var4, -15679);
            if (var6 == null) {
              stackIn_15_0 = MaskBlendOperator.validateEmailDomain((byte) 117, var5);
              return stackIn_15_0;
            }
            stackIn_13_0 = var6;
            return stackIn_13_0;
          }
          stackIn_5_0 = FlyCaptureAnimation.field_n;
          return stackIn_5_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_19_0 = var2;
          stackIn_19_1 = new StringBuilder().append("qq.L(").append(param0).append(',');
          if (param1 == null) {
            stackIn_20_2 = "null";
          } else {
            stackIn_20_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_19_0), ((StringBuilder) (Object) stackIn_19_1).append(stackIn_20_2).append(')').toString());
        }
    }

    final static void configureLobbyChatAppearance(UiComponent param0, UiComponent param1, VerticalScrollbar param2, UiComponent param3, BitmapFont param4, UiComponent param5, UiComponent param6, UiComponent param7, UiComponent param8, int param9, UiComponent param10, boolean param11) {
        String stackIn_27_0 = null;
        int stackIn_31_0 = 0;
        RuntimeException stackIn_41_0 = null;
        StringBuilder stackIn_41_1 = null;
        String stackIn_42_2 = null;
        StringBuilder stackIn_45_1 = null;
        String stackIn_46_2 = null;
        StringBuilder stackIn_49_1 = null;
        String stackIn_50_2 = null;
        StringBuilder stackIn_53_1 = null;
        String stackIn_54_2 = null;
        StringBuilder stackIn_57_1 = null;
        String stackIn_58_2 = null;
        StringBuilder stackIn_61_1 = null;
        String stackIn_62_2 = null;
        StringBuilder stackIn_65_1 = null;
        String stackIn_66_2 = null;
        StringBuilder stackIn_69_1 = null;
        String stackIn_70_2 = null;
        StringBuilder stackIn_73_1 = null;
        String stackIn_74_2 = null;
        StringBuilder stackIn_77_1 = null;
        String stackIn_78_2 = null;
        RuntimeException decompiledCaughtException = null;
        Sprite var12 = null;
        RuntimeException var12_ref = null;
        int[] var13 = null;
        int[] var14 = null;
        int[] var15 = null;
        Sprite[] var16 = null;
        UiComponent var17 = null;
        int var18 = 0;
        String var19 = null;
        int var20 = 0;
        var20 = BachelorFridge.field_y;
        try {
          BacteriumTimedPoseAnimation.field_l = param8;
          HazmatEvent.field_u[4] = 16711935;
          HazmatEvent.field_u[0] = 16764000;
          HazmatEvent.field_u[3] = 16736511;
          HazmatEvent.field_u[2] = 9474303;
          PerlinNoiseOperator.field_r = param4;
          ResizableModalDialog.field_O = param11;
          HazmatEvent.field_u[1] = 6356832;
          DetonateTimedTileChange.field_q[2] = 16736352;
          DetonateTimedTileChange.field_q[0] = 16764000;
          HazmatEvent.field_u[4] = 16711935;
          DetonateTimedTileChange.field_q[3] = 16736511;
          DetonateTimedTileChange.field_q[1] = 6356832;
          SlowAllAnimation.field_w = 8421504;
          var12 = new Sprite(4, 4);
          var13 = var12.field_v;
          var14 = var12.field_v;
          var12.field_v[15] = 7368816;
          var15 = var12.field_v;
          var13[2] = 7368816;
          var14[5] = 7368816;
          var15[8] = 7368816;
          var16 = new Sprite[9];
          var16[4] = var12;
          SoundCache.field_a = new UiComponent(0L, param10);
          DefaultWidgetRenderer.field_d = new UiComponent(0L, param7);
          if (param9 != -30803) {
            field_k = (UiComponent) null;
          }
          SoundCache.field_a.addChildComponent(-1, DefaultWidgetRenderer.field_d);
          var17 = new UiComponent(0L, (UiComponent) null);
          var17.children = new IntrusiveDeque();
          AccountRequestState.field_b = new VerticalScrollPane(0L, var17, param5, param2);
          DefaultWidgetRenderer.field_d.addChildComponent(-1, AccountRequestState.field_b);
          ResetAnimation.field_w = new UiComponent(0L, param3);
          DefaultWidgetRenderer.field_d.addChildComponent(-1, ResetAnimation.field_w);
          HailAnimation.field_A = new UiComponent(0L, param6);
          HailAnimation.field_A.field_jb = PerlinNoiseOperator.field_r;
          ResetAnimation.field_w.addChildComponent(-1, HailAnimation.field_A);
          ResetAnimation.field_w.markChildComponentsDirty((byte) 116);
          DisableSpecial.field_r = new UiComponent(0L, (UiComponent) null);
          DisableSpecial.field_r.field_eb = var16;
          ResetAnimation.field_w.addChildComponent(-1, DisableSpecial.field_r);
          FridgeTutorialAndAssetState.field_l = new UiComponent[5];
          ArenaIntroductionTutorialLesson.field_m = new UiComponent[5];
          TimedCreaturePoseAnimation.field_o = new UiComponent[5];
          PasswordValidator.field_i = new UiComponent[5];
          var18 = 0;
          boolean decompiledNaturalLoopExit0 = false;
          while (!(decompiledNaturalLoopExit0 = (var18 >= 5))) {
            stackIn_31_0 = var18;
            if (var20 == 0) {
              boolean decompiledFrameRemainder0 = true;
              if (stackIn_31_0 != 0) {
                if (var18 == 1 &&
                  ResizableModalDialog.field_O) {
                  var19 = WidgetWrapper.field_B;
                } else {
                  decompiledFrameRemainder0 = (var18 == 2);
                  if (decompiledFrameRemainder0) {
                    var19 = CurvePoint.field_d;
                  }
                }
              } else {
                if (!ResizableModalDialog.field_O) {
                  stackIn_27_0 = LobbyGameRosterEntry.field_Vb;
                } else {
                  stackIn_27_0 = FlyEvent.field_r;
                }
                var19 = stackIn_27_0;
              }
              if (decompiledFrameRemainder0) {
                FridgeTutorialAndAssetState.field_l[var18] = new UiComponent(0L, param0);
                TimedCreaturePoseAnimation.field_o[var18] = new UiComponent(0L, BacteriumTimedPoseAnimation.field_l, var19);
                PasswordValidator.field_i[var18] = new UiComponent(0L, (UiComponent) null);
                PasswordValidator.field_i[var18].field_Y = 1;
                ArenaIntroductionTutorialLesson.field_m[var18] = new UiComponent(0L, BacteriumTimedPoseAnimation.field_l);
                ArenaIntroductionTutorialLesson.field_m[var18].field_Y = 1;
                FridgeTutorialAndAssetState.field_l[var18].addChildComponent(param9 + 30802, TimedCreaturePoseAnimation.field_o[var18]);
                FridgeTutorialAndAssetState.field_l[var18].addChildComponent(-1, PasswordValidator.field_i[var18]);
                FridgeTutorialAndAssetState.field_l[var18].addChildComponent(-1, ArenaIntroductionTutorialLesson.field_m[var18]);
                FridgeTutorialAndAssetState.field_l[var18].markChildComponentsDirty((byte) 126);
                SoundCache.field_a.addChildComponent(param9 ^ 30802, FridgeTutorialAndAssetState.field_l[var18]);
                ArchiveIndex.field_k = ArchiveIndex.field_k + 1;
              }
              var18++;
              continue;
            }
            break;
          }
          if (decompiledNaturalLoopExit0) {
            FullscreenFocusCanvas.field_a = new UiComponent(0L, param1);
            FullscreenFocusCanvas.field_a.field_Z = ReportAbuseLabelAndAssets.field_b;
            SoundCache.field_a.addChildComponent(-1, FullscreenFocusCanvas.field_a);
            stackIn_31_0 = BattleParticle.isLobbyConnectionReady(0) ? 1 : 0;
          }
          if (stackIn_31_0 != 0 &&
            !AlphaWidgetContainer.field_I) {
            return;
          }
          BirthMonthSelector.field_d = new BirthDateChatEnableForm(0, 0, 0, 0);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var12_ref = decompiledCaughtException;
          stackIn_41_0 = var12_ref;
          stackIn_41_1 = new StringBuilder().append("qq.B(");
          if (param0 == null) {
            stackIn_42_2 = "null";
          } else {
            stackIn_42_2 = "{...}";
          }
          stackIn_45_1 = ((StringBuilder) (Object) stackIn_41_1).append(stackIn_42_2).append(',');
          if (param1 == null) {
            stackIn_46_2 = "null";
          } else {
            stackIn_46_2 = "{...}";
          }
          stackIn_49_1 = ((StringBuilder) (Object) stackIn_45_1).append(stackIn_46_2).append(',');
          if (param2 == null) {
            stackIn_50_2 = "null";
          } else {
            stackIn_50_2 = "{...}";
          }
          stackIn_53_1 = ((StringBuilder) (Object) stackIn_49_1).append(stackIn_50_2).append(',');
          if (param3 == null) {
            stackIn_54_2 = "null";
          } else {
            stackIn_54_2 = "{...}";
          }
          stackIn_57_1 = ((StringBuilder) (Object) stackIn_53_1).append(stackIn_54_2).append(',');
          if (param4 == null) {
            stackIn_58_2 = "null";
          } else {
            stackIn_58_2 = "{...}";
          }
          stackIn_61_1 = ((StringBuilder) (Object) stackIn_57_1).append(stackIn_58_2).append(',');
          if (param5 == null) {
            stackIn_62_2 = "null";
          } else {
            stackIn_62_2 = "{...}";
          }
          stackIn_65_1 = ((StringBuilder) (Object) stackIn_61_1).append(stackIn_62_2).append(',');
          if (param6 == null) {
            stackIn_66_2 = "null";
          } else {
            stackIn_66_2 = "{...}";
          }
          stackIn_69_1 = ((StringBuilder) (Object) stackIn_65_1).append(stackIn_66_2).append(',');
          if (param7 == null) {
            stackIn_70_2 = "null";
          } else {
            stackIn_70_2 = "{...}";
          }
          stackIn_73_1 = ((StringBuilder) (Object) stackIn_69_1).append(stackIn_70_2).append(',');
          if (param8 == null) {
            stackIn_74_2 = "null";
          } else {
            stackIn_74_2 = "{...}";
          }
          stackIn_77_1 = ((StringBuilder) (Object) stackIn_73_1).append(stackIn_74_2).append(',').append(param9).append(',');
          if (param10 == null) {
            stackIn_78_2 = "null";
          } else {
            stackIn_78_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_41_0), ((StringBuilder) (Object) stackIn_77_1).append(stackIn_78_2).append(',').append(param11).append(')').toString());
        }
    }

    final static void registerFoodDefinition(boolean param0, String param1, String param2, int param3, int param4, int param5, int param6, int param7) {
        RuntimeException runtimeException = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          FoodDefinitionTableState.field_h[param5] = new CreatureTableEntry(param5, param2, param1, param4, ProceduralTextureMetadata.field_e[param3], param6, param0);
          if (param7 != 29052) {
            ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes((byte[]) null, false);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_6_0 = runtimeException;
          stackIn_6_1 = new StringBuilder().append("qq.G(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          stackIn_10_1 = ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',');
          if (param2 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(',').append(param6).append(',').append(param7).append(')').toString());
        }
    }

    final void apply(BattleCreature param0, BattleState param1, int param2) {
        RuntimeException runtimeException = null;
        BattleCreature var4 = null;
        RuntimeException stackIn_16_0 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        StringBuilder stackIn_20_1 = null;
        String stackIn_21_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          boolean decompiledFrameRemainder0 = true;
          var4 = this.target.resolveCreature(71, param1);
          if (-1 != this.field_j) {
            var4.field_k[this.field_j] = var4.field_k[this.field_j] - this.field_f;
            decompiledFrameRemainder0 = (BachelorFridge.field_y != 0);
          }
          if ((decompiledFrameRemainder0) &&
            (var4.applyDamageAndRecordSource(this.field_f, param0, (byte) 2))) {
            return;
          }
          if (param2 != 12) {
            this.write((PacketBuffer) null, (byte) -4);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_16_0 = runtimeException;
          stackIn_16_1 = new StringBuilder().append("qq.C(");
          if (param0 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          stackIn_20_1 = ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(',');
          if (param1 == null) {
            stackIn_21_2 = "null";
          } else {
            stackIn_21_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_16_0), ((StringBuilder) (Object) stackIn_20_1).append(stackIn_21_2).append(',').append(param2).append(')').toString());
        }
    }

    final static MouseWheelInput createMouseWheelInput(int param0) {
        try {
          Throwable var1 = null;
          RuntimeException var1_ref = null;
          MouseWheelInput stackIn_4_0 = null;
          Object stackIn_6_0 = null;
          Throwable decompiledCaughtException = null;
          try {
            try {
              if (param0 != -5368) {
                field_l = (Sprite) null;
              }
              stackIn_4_0 = (MouseWheelInput) (Class.forName("MouseWheelHandler").newInstance());
              return stackIn_4_0;
            } catch (java.lang.Throwable decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var1 = decompiledCaughtException;
              stackIn_6_0 = null;
              return (MouseWheelInput) (stackIn_6_0);
            }
          } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            var1_ref = (RuntimeException) (Object) decompiledCaughtException;
            throw VerticalGradientOperator.wrapException((Throwable) ((Object) var1_ref), "qq.K(" + param0 + ')');
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    public static void clearCreatureChangeEffectSharedAssets(int param0) {
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        try {
          if (param0 != 5) {
            ChangeCreatureStatOrHealthEffect.validateEmailAddress(-19, (String) null);
          }
          field_l = null;
          field_i = null;
          field_k = null;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) var1), "qq.F(" + param0 + ')');
        }
    }

    ChangeCreatureStatOrHealthEffect(CreatureRef param0, int param1, int param2) {
        RuntimeException runtimeException = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          this.target = param0;
          this.field_j = param1;
          this.field_f = param2;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_6_0 = runtimeException;
          stackIn_6_1 = new StringBuilder().append("qq.<init>(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param1).append(',').append(param2).append(')').toString());
        }
    }

    static {
    }
}
