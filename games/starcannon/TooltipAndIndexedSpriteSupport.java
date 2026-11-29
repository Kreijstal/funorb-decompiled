/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class TooltipAndIndexedSpriteSupport {
    static int[] field_a;
    static int field_c;
    static String field_b;

    final static void updateTooltipState(byte param0, String param1) {
        int stackIn_19_0 = 0;
        RuntimeException stackIn_41_0 = null;
        StringBuilder stackIn_41_1 = null;
        String stackIn_42_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        try {
          if (param0 >= -103) {
            field_c = 3;
          }
          if (PowerupDescriptionsAndTypes.field_e == -1 &&
            FullscreenCountdownAndTooltipState.field_n == -1) {
            PowerupDescriptionsAndTypes.field_e = AgeAndAchievementMenuResources.field_d;
            FullscreenCountdownAndTooltipState.field_n = PowerupGuideAndOverlaySupport.field_c;
          }
          boolean decompiledFrameRemainder0 = true;
          AgeValidator.field_m = AgeValidator.field_m + 1;
          if (param1 == null) {
            decompiledFrameRemainder0 = (AccountSessionAndAchievementIconState.field_c == null);
          } else {
            decompiledFrameRemainder0 = !(param1.equals(AccountSessionAndAchievementIconState.field_c));
          }
          if (decompiledFrameRemainder0) {
            if (!RotarySelectorRenderer.field_h) {
              if (AgeValidator.field_m >= ProxyAuthenticationRequiredException.field_a) {
                stackIn_19_0 = (ProxyAuthenticationRequiredException.field_a + NanoFrameTimer.field_l > AgeValidator.field_m) ? 1 : 0;
              } else {
                stackIn_19_0 = 0;
              }
            } else {
              stackIn_19_0 = 0;
            }
            boolean decompiledFrameRemainder1 = true;
            var2_int = stackIn_19_0;
            if (param1 != null) {
              if (RotarySelectorRenderer.field_h) {
                AgeValidator.field_m = ProxyAuthenticationRequiredException.field_a;
                decompiledFrameRemainder1 = false;
              }
              else {
                if (var2_int != 0) {
                  AgeValidator.field_m = ProxyAuthenticationRequiredException.field_a;
                  decompiledFrameRemainder1 = false;
                }
              }
            }
            if (decompiledFrameRemainder1) {
              AgeValidator.field_m = 0;
            }
            ArchiveProvider.field_c = PowerupDescriptionsAndTypes.field_e;
            Windows1252AndPowerupState.field_a = FullscreenCountdownAndTooltipState.field_n;
            if (param1 == null) {
              if (var2_int != 0) {
                RotarySelectorRenderer.field_h = true;
              }
            } else {
              RotarySelectorRenderer.field_h = false;
            }
          }
          AccountSessionAndAchievementIconState.field_c = param1;
          if (!RotarySelectorRenderer.field_h &&
            ProxyAuthenticationRequiredException.field_a > AgeValidator.field_m &&
            SectorCacheStore.field_d) {
            Windows1252AndPowerupState.field_a = FullscreenCountdownAndTooltipState.field_n;
            ArchiveProvider.field_c = PowerupDescriptionsAndTypes.field_e;
            AgeValidator.field_m = 0;
          }
          PowerupDescriptionsAndTypes.field_e = -1;
          if (RotarySelectorRenderer.field_h &&
            BufferedSocket.field_c == AgeValidator.field_m) {
            RotarySelectorRenderer.field_h = false;
            AgeValidator.field_m = 0;
          }
          FullscreenCountdownAndTooltipState.field_n = -1;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_41_0 = var2;
          stackIn_41_1 = new StringBuilder().append("qi.B(").append(param0).append(',');
          if (param1 == null) {
            stackIn_42_2 = "null";
          } else {
            stackIn_42_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_41_0), ((StringBuilder) (Object) stackIn_41_1).append(stackIn_42_2).append(')').toString());
        }
    }

    final static IndexedSprite buildFirstDecodedIndexedSprite(int param0) {
        IndexedSprite var1 = new IndexedSprite(BufferedRandomAccessFile.field_m, SpriteButtonRenderer.field_w, DialogFrameAndLogoTiming.field_d[0], ModalDialog.field_H[0], AsyncUrlDownload.field_d[0], CheckBoxWidget.field_C[0], FullscreenAndMenuSpriteState.field_c[0], ArchiveDataAndUnreadMessageState.field_g);
        UsernameAndConfirmationResources.clearSpriteDecodeBuffers((byte) 64);
        if (param0 == 14609) {
          return var1;
        }
        return (IndexedSprite) null;
    }

    public static void clearStaticReferences(int param0) {
        field_b = null;
        field_a = null;
        if (param0 != 0) {
          field_b = (String) null;
        }
    }

    static {
        field_a = new int[8];
        field_c = 0;
    }
}
