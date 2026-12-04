/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MostCrystalsBonus extends ScoreModifier {
    static int field_i;
    static String field_h;
    static int field_g;

    final int countPlayerApplications(int param0, byte param1) {
        int var4 = 0;
        int var5 = 0;
        int var6 = CrazyCrystals.field_B;
        if (this.field_c <= 1) {
          return 0;
        }
        if (this.field_b > 0) {
          int var3 = 105 / ((55 - param1) / 50);
          var4 = 0;
          for (var5 = 0; 2 > var5; var5++) {
            var4 = var4 + PlayerResultState.field_a[param0].field_e[var5];
          }
          return var4 != this.field_b ? 0 : 1;
        }
        return 0;
    }

    final static void updateTooltipState(byte param0, String param1) {
        int stackIn_20_0 = 0;
        RuntimeException stackIn_46_0 = null;
        StringBuilder stackIn_46_1 = null;
        String stackIn_47_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        var3 = CrazyCrystals.field_B;
        try {
          if (param0 != -47) {
            field_g = -56;
          }
          if (RasterStateSnapshot.field_i == -1 &&
            ContactListEntry.field_gb == -1) {
            ContactListEntry.field_gb = IsaacRandom.field_h;
            RasterStateSnapshot.field_i = ScoreModifierCountStep.field_i;
          }
          boolean decompiledFrameRemainder0 = true;
          ScoreModifierRevealStep.field_o = ScoreModifierRevealStep.field_o + 1;
          if (param1 != null) {
            decompiledFrameRemainder0 = !(param1.equals(StartupUiState.field_f));
          } else {
            decompiledFrameRemainder0 = (StartupUiState.field_f == null);
          }
          if (decompiledFrameRemainder0) {
            if (!StripedProgressWidget.field_F) {
              if (ScoreModifierRevealStep.field_o >= GzipDecompressor.field_a) {
                stackIn_20_0 = (ScoreModifierRevealStep.field_o < GzipDecompressor.field_a + AccountRequestState.field_a) ? 1 : 0;
              } else {
                stackIn_20_0 = 0;
              }
            } else {
              stackIn_20_0 = 0;
            }
            var2_int = stackIn_20_0;
            if (param1 == null) {
              ScoreModifierRevealStep.field_o = 0;
            } else {
              if (StripedProgressWidget.field_F) {
                ScoreModifierRevealStep.field_o = GzipDecompressor.field_a;
              } else {
                if (var2_int != 0) {
                  ScoreModifierRevealStep.field_o = GzipDecompressor.field_a;
                } else {
                  ScoreModifierRevealStep.field_o = 0;
                }
              }
            }
            if (param1 != null) {
              StripedProgressWidget.field_F = false;
            } else {
              if (var2_int != 0) {
                StripedProgressWidget.field_F = true;
              }
            }
            RichTextWidget.field_G = ContactListEntry.field_gb;
            DiskCacheWorker.field_b = RasterStateSnapshot.field_i;
          }
          StartupUiState.field_f = param1;
          if (!StripedProgressWidget.field_F &&
            ScoreModifierRevealStep.field_o < GzipDecompressor.field_a &&
            DualLinkNode.field_h) {
            RichTextWidget.field_G = ContactListEntry.field_gb;
            DiskCacheWorker.field_b = RasterStateSnapshot.field_i;
            ScoreModifierRevealStep.field_o = 0;
          }
          RasterStateSnapshot.field_i = -1;
          if (StripedProgressWidget.field_F &&
            ScoreModifierRevealStep.field_o == AccountCreationAndBoardSupport.field_e) {
            ScoreModifierRevealStep.field_o = 0;
            StripedProgressWidget.field_F = false;
          }
          ContactListEntry.field_gb = -1;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_46_0 = var2;
          stackIn_46_1 = new StringBuilder().append("ia.B(").append(param0).append(',');
          if (param1 == null) {
            stackIn_47_2 = "null";
          } else {
            stackIn_47_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_46_0), ((StringBuilder) (Object) stackIn_46_1).append(stackIn_47_2).append(')').toString());
        }
    }

    final static void setMusicVolume(int param0, int param1) {
        if (0 > param1) {
          param1 = 0;
          if (param0 == -658435066) {
            PlayerTileEntity.field_x.setMasterVolume(-20562, param1 * AccountCreationAndBoardSupport.field_d >> 6);
            StrongCacheEntry.field_r = param1;
            return;
          }
          return;
        }
        if (param1 > 64) {
          param1 = 64;
        }
        if (param0 == -658435066) {
          PlayerTileEntity.field_x.setMasterVolume(-20562, param1 * AccountCreationAndBoardSupport.field_d >> 6);
          StrongCacheEntry.field_r = param1;
          return;
        }
    }

    MostCrystalsBonus(String param0, int param1, int param2, int param3) {
        super(param0, param1, param2, param3);
    }

    public static void clearStaticReferences(boolean param0) {
        field_h = null;
        if (!param0) {
          String var2 = (String) null;
          MostCrystalsBonus.updateTooltipState((byte) -77, (String) null);
        }
    }

    static {
        field_h = "Try again";
    }
}
