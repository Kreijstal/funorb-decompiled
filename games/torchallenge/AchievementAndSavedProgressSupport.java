/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AchievementAndSavedProgressSupport implements WidgetRenderer {
    static Sprite field_a;
    static int field_c;
    static byte[] field_d;
    static int[][] field_f;
    static int field_e;
    static AccountRequestState field_b;

    final static boolean isGameSocketLoggedIn(int param0) {
        boolean stackIn_6_0 = false;
        if (param0 != 4) {
          return true;
        }
        stackIn_6_0 = (MenuFontResources.field_a != null) && (InterfaceAndGamePacketState.field_d == AccountAndRankingSupport.field_c);
        return stackIn_6_0;
    }

    final static void updateTooltipTransition(byte param0, boolean param1, int param2, String param3, String param4, boolean param5) {
        int var7 = 0;
        RuntimeException stackIn_21_0 = null;
        StringBuilder stackIn_21_1 = null;
        String stackIn_22_2 = null;
        StringBuilder stackIn_24_1 = null;
        String stackIn_25_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var6 = null;
        var7 = TorChallenge.field_F ? 1 : 0;
        try {
          if (param0 != -73) {
            field_c = -14;
          }
          boolean decompiledFrameRemainder0 = true;
          if (param1 && (param4 != null ||
            param3 != null)) {
            if (param4 != param3 &&
              param3 != null) {
              param2--;
              if (!(param2 > 0)) {
                param3 = param4;
              }
              decompiledFrameRemainder0 = false;
            }
            else {
              if (30 > param2) {
                param2++;
              }
              param3 = param4;
            }
          }
          if (!param5) {
            ViewportSizingController.field_c = param2;
            AgeValidator.field_q = param3;
            MatchingFieldValidator.field_v = param4;
          } else {
            GameProgressAndPlayerNameSupport.field_c = param3;
            InteractiveWidget.field_I = param2;
            FieldValidationStatus.field_d = param4;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_21_0 = var6;
          stackIn_21_1 = new StringBuilder().append("hf.B(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_22_2 = "null";
          } else {
            stackIn_22_2 = "{...}";
          }
          stackIn_24_1 = ((StringBuilder) (Object) stackIn_21_1).append(stackIn_22_2).append(',');
          if (param4 == null) {
            stackIn_25_2 = "null";
          } else {
            stackIn_25_2 = "{...}";
          }
          throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_21_0), ((StringBuilder) (Object) stackIn_24_1).append(stackIn_25_2).append(',').append(param5).append(')').toString());
        }
    }

    final static void unlockAchievement(int param0, int param1, int param2) {
        if (param1 < 11) {
          return;
        }
        int var3 = 1 << param2;
        if (0 != (var3 & CollectedSealAndAchievementState.field_c)) {
          return;
        }
        LoginAndClientSupport.field_d = LoginAndClientSupport.field_d ^ 4;
        HighscoreQuery.field_z = HighscoreQuery.field_z ^ 4;
        CollectedSealAndAchievementState.field_c = CollectedSealAndAchievementState.field_c | var3;
        SavedGameUpdate.field_l = SavedGameUpdate.field_l | var3;
        NetworkArchiveRequest.field_D.addLast(new AchievementPopupEntry(param2), -83);
        if (!PasswordValidator.field_p) {
          RankingAndTowerRenderState.field_g.addLast(new AchievementSubmission(param2, param0, DiskArchiveRequest.field_z, GameProgressAndPlayerNameSupport.field_a, GameProgressAndPlayerNameSupport.field_f, BenefitsAndTileCollisionState.field_j), -53);
        }
    }

    final static byte[] readPackedByteArray(int param0, byte[] param1, int param2, IsaacPacketBuffer param3) {
        int var4_int = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        Object stackIn_3_0 = null;
        byte[] stackIn_16_0 = null;
        RuntimeException stackIn_19_0 = null;
        StringBuilder stackIn_19_1 = null;
        String stackIn_20_2 = null;
        StringBuilder stackIn_22_1 = null;
        String stackIn_23_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var4 = null;
        var8 = TorChallenge.field_F ? 1 : 0;
        try {
          var4_int = param3.readBits(param2, 119);
          if (~var4_int == param0) {
            stackIn_3_0 = null;
            return (byte[]) (stackIn_3_0);
          }
          if (param1 == null ||
            param1.length != var4_int) {
            param1 = new byte[var4_int];
          }
          var5 = param3.readBits(3, param0 + 5);
          var6 = (byte)param3.readBits(8, 100);
          if (0 < var5) {
            for (var7 = 0; var7 < var4_int; var7++) {
              param1[var7] = (byte)(param3.readBits(var5, 119) + var6);
            }
          } else {
            for (var7 = 0; var7 < var4_int; var7++) {
              param1[var7] = (byte)var6;
            }
          }
          stackIn_16_0 = (byte[]) (param1);
          return stackIn_16_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_19_0 = var4;
          stackIn_19_1 = new StringBuilder().append("hf.C(").append(param0).append(',');
          if (param1 == null) {
            stackIn_20_2 = "null";
          } else {
            stackIn_20_2 = "{...}";
          }
          stackIn_22_1 = ((StringBuilder) (Object) stackIn_19_1).append(stackIn_20_2).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_23_2 = "null";
          } else {
            stackIn_23_2 = "{...}";
          }
          throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_19_0), ((StringBuilder) (Object) stackIn_22_1).append(stackIn_23_2).append(')').toString());
        }
    }

    public static void clearStaticReferences(int param0) {
        field_d = null;
        field_a = null;
        field_b = null;
        if (param0 != 19199) {
          return;
        }
        field_f = (int[][]) null;
    }

    final static void showOfflineTransitionProgress(byte param0) {
        SpriteAndPanelRenderSupport.showProgressDialog((byte) 15);
        if (param0 >= -105) {
          return;
        }
        TextFieldFrameRenderer.setPendingAccountDialogAction(true, 4);
    }

    public final void paintWidget(UiComponent param0, int param1, int param2, byte param3, boolean param4) {
        RuntimeException stackIn_11_0 = null;
        StringBuilder stackIn_11_1 = null;
        String stackIn_12_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var6_int = 0;
        RuntimeException var6 = null;
        int var7 = 0;
        Sprite var8 = null;
        try {
          var6_int = param0.field_m + param2;
          if (param3 != 97) {
            field_c = -88;
          }
          var7 = param1 + param0.field_i;
          ResizableModalDialog.drawGradientTextFieldFrame(var6_int, 12105912, param0.field_p, var7, param0.field_l);
          var8 = BenefitsAndTileCollisionState.field_f[1];
          if (param0 instanceof InteractiveWidget &&
            ((InteractiveWidget) (param0)).field_D) {
            var8.drawAdditiveWithIntensity(var6_int + 1 + (param0.field_p - var8.fullWidth >> 1), (-var8.fullHeight + param0.field_l >> 1) + (var7 + 1), 256);
          }
          if (param0.isFocused(param3 - 11)) {
            IndexedSpriteState.drawClippedDottedRectangle((byte) -115, var6_int + 2, param0.field_l - 4, param0.field_p - 4, 2 + var7);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_11_0 = var6;
          stackIn_11_1 = new StringBuilder().append("hf.A(");
          if (param0 == null) {
            stackIn_12_2 = "null";
          } else {
            stackIn_12_2 = "{...}";
          }
          throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_11_0), ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(')').toString());
        }
    }

    static {
        field_c = 0;
        field_f = new int[][]{new int[]{222, 147}, new int[]{198, 144}, new int[]{235, 151}};
        field_b = new AccountRequestState();
    }

    /* Full JVM integer arguments; original narrow signature preserved. */
    final static void updateTooltipTransitionWithIntGuard(int param0, boolean param1, int param2, String param3, String param4, boolean param5) {
        int var7 = 0;
        RuntimeException stackIn_21_0 = null;
        StringBuilder stackIn_21_1 = null;
        String stackIn_22_2 = null;
        StringBuilder stackIn_24_1 = null;
        String stackIn_25_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var6 = null;
        var7 = TorChallenge.field_F ? 1 : 0;
        try {
          if (param0 != -73) {
            field_c = -14;
          }
          boolean decompiledFrameRemainder0 = true;
          if (param1 && (param4 != null ||
            param3 != null)) {
            if (param4 != param3 &&
              param3 != null) {
              param2--;
              if (!(param2 > 0)) {
                param3 = param4;
              }
              decompiledFrameRemainder0 = false;
            }
            else {
              if (30 > param2) {
                param2++;
              }
              param3 = param4;
            }
          }
          if (!param5) {
            ViewportSizingController.field_c = param2;
            AgeValidator.field_q = param3;
            MatchingFieldValidator.field_v = param4;
          } else {
            GameProgressAndPlayerNameSupport.field_c = param3;
            InteractiveWidget.field_I = param2;
            FieldValidationStatus.field_d = param4;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_21_0 = var6;
          stackIn_21_1 = new StringBuilder().append("hf.B(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_22_2 = "null";
          } else {
            stackIn_22_2 = "{...}";
          }
          stackIn_24_1 = ((StringBuilder) (Object) stackIn_21_1).append(stackIn_22_2).append(',');
          if (param4 == null) {
            stackIn_25_2 = "null";
          } else {
            stackIn_25_2 = "{...}";
          }
          throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_21_0), ((StringBuilder) (Object) stackIn_24_1).append(stackIn_25_2).append(',').append(param5).append(')').toString());
        }
    }
}
