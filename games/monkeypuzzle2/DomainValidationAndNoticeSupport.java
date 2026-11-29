/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class DomainValidationAndNoticeSupport {
    static IndexedSprite[] field_a;
    static FrameTimer field_c;
    static int field_b;

    final static EmailValidationError validateEmailDomain(String param0, byte param1) {
        int var5 = 0;
        int var2_int = 0;
        RuntimeException var2 = null;
        String[] var3 = null;
        String[] var4 = null;
        String var6 = null;
        EmailValidationError var7 = null;
        int var8 = 0;
        EmailValidationError stackIn_4_0 = null;
        EmailValidationError stackIn_8_0 = null;
        EmailValidationError stackIn_11_0 = null;
        EmailValidationError stackIn_19_0 = null;
        EmailValidationError stackIn_22_0 = null;
        RuntimeException stackIn_25_0 = null;
        StringBuilder stackIn_25_1 = null;
        String stackIn_26_2 = null;
        RuntimeException decompiledCaughtException = null;
        var8 = MonkeyPuzzle2.field_F ? 1 : 0;
        try {
          var2_int = param0.length();
          if (var2_int == 0) {
            stackIn_4_0 = DiskArchiveRequest.field_s;
            return stackIn_4_0;
          }
          if (255 < var2_int) {
            stackIn_8_0 = RadixParsingAndLoginState.field_f;
            return stackIn_8_0;
          }
          var3 = SceneDistortionAndSpriteSupport.splitOnCharacter(126, '.', param0);
          if (var3.length < 2) {
            stackIn_11_0 = DiskArchiveRequest.field_s;
            return stackIn_11_0;
          }
          if (param1 >= -61) {
            field_b = -50;
          }
          var4 = var3;
          for (var5 = 0; var5 < var4.length; var5++) {
            var6 = var4[var5];
            var7 = ArchiveRetryAndInputState.validateEmailDomainLabel(var6, (byte) 55);
            if (var7 != null) {
              stackIn_19_0 = var7;
              return stackIn_19_0;
            }
          }
          stackIn_22_0 = NetworkGameClient.rejectNumericEmailDomainSuffix(var3[-1 + var3.length], 5000);
          return stackIn_22_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_25_0 = var2;
          stackIn_25_1 = new StringBuilder().append("ne.E(");
          if (param0 == null) {
            stackIn_26_2 = "null";
          } else {
            stackIn_26_2 = "{...}";
          }
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) stackIn_25_0), ((StringBuilder) (Object) stackIn_25_1).append(stackIn_26_2).append(',').append(param1).append(')').toString());
        }
    }

    final static void drawClientNoticeRows(byte param0) {
        int var3 = 0;
        int stackIn_19_0 = 0;
        int stackIn_22_0 = 0;
        String stackIn_27_0 = null;
        String stackIn_33_0 = null;
        int stackIn_39_0 = 0;
        String stackIn_39_1 = null;
        boolean stackIn_40_2 = false;
        NineSliceFrame stackIn_44_0 = null;
        RuntimeException decompiledCaughtException = null;
        int var1_int = 0;
        RuntimeException var1 = null;
        int var2 = 0;
        long var3_long = 0L;
        int var4 = 0;
        int var5 = 0;
        String var6 = null;
        int var7 = 0;
        int var8 = 0;
        NineSliceFrame var9 = null;
        int var10 = 0;
        int var7Lifetime1;
        int var8Lifetime1;
        var10 = MonkeyPuzzle2.field_F ? 1 : 0;
        try {
          var1_int = ArchiveRequest.field_k;
          var2 = 0;
          if (SoundCache.field_b == 2) {
            var3_long = -ArchiveRequest.field_n + ClientClockAndRandomSupport.correctedCurrentTimeMillis(0);
            var2 = (int)((-var3_long + 10999L) / 1000L);
            if (var2 < 0) {
              var2 = 0;
            }
          }
          if (param0 != -107) {
            DomainValidationAndNoticeSupport.getStartupLogoDelayMillis(-67);
          }
          for (var3 = 0; BoundedRandomAccessFile.field_k.length > var3; var3++) {
            var4 = ArchiveIndexAndRegistrationSupport.field_a[var3];
            if (0 > var4) {
              var5 = UnderlinedLinkPainter.field_e;
            } else {
              if (ModelMesh.field_f.field_a != var4) {
                var5 = DiscreteSliderWidget.field_D;
              } else {
                var5 = PuzzlePiece.field_s;
              }
            }
            var6 = BoundedRandomAccessFile.field_k[var3];
            if (SoundCache.field_b == 2 &&
              var2 == 1) {
              if (DiskCacheWorker.field_c.length <= CheckboxPainter.field_b.length) {
                stackIn_19_0 = CheckboxPainter.field_b.length;
              } else {
                stackIn_19_0 = DiskCacheWorker.field_c.length;
              }
              var7 = stackIn_19_0;
              if (DistortionFalloffTables.field_a.length <= SoundCache.field_e.length) {
                stackIn_22_0 = SoundCache.field_e.length;
              } else {
                stackIn_22_0 = DistortionFalloffTables.field_a.length;
              }
              var8 = stackIn_22_0;
              if (var3 >= 6 &&
                6 + var7 > var3) {
                if (CheckboxPainter.field_b.length - 6 + (var3 - var7) < 0) {
                  stackIn_27_0 = "";
                } else {
                  stackIn_27_0 = CheckboxPainter.field_b[-var7 + (-6 + var3 + CheckboxPainter.field_b.length)];
                }
                var6 = stackIn_27_0;
              }
              if (var7 + 7 <= var3 &&
                7 + (var7 + var8) > var3) {
                if (SoundCache.field_e.length > -var7 - 7 + var3) {
                  stackIn_33_0 = SoundCache.field_e[-var7 + (var3 - 7)];
                } else {
                  stackIn_33_0 = "";
                }
                var6 = stackIn_33_0;
              }
            }
            if (-2 == var4) {
              var6 = Integer.toString(var2);
            }
            stackIn_39_0 = 47;
            stackIn_39_1 = var6;
            stackIn_40_2 = !(0 > var4);
            var7Lifetime1 = AccountNameAvailabilityValidator.measureSelectedFontTextWidthWithIntGuard(stackIn_39_0, stackIn_39_1, stackIn_40_2);
            var8Lifetime1 = -(var7Lifetime1 >> 1) + EmailQueryAndPieceConnectionSupport.field_b;
            if (var4 >= 0) {
              if (var4 == ModelMesh.field_f.field_a) {
                stackIn_44_0 = BeveledTextWidget.field_u;
              } else {
                stackIn_44_0 = HighscoreTableRequest.field_j;
              }
              var9 = stackIn_44_0;
              var1_int = var1_int + SoundCache.field_a;
              if (var9 != null) {
                var9.drawFrame(var7Lifetime1 + (BoundedRandomAccessFile.field_h << 1), var8Lifetime1 - BoundedRandomAccessFile.field_h, false, var1_int, GamePacketBuffer.field_n + (RasterStateSupport.field_b << 1));
              }
              var1_int = var1_int + RasterStateSupport.field_b;
            }
            if (var4 >= 0) {
              ImageProducerRasterBuffer.field_o.drawString(var6, var8Lifetime1, SpriteDecodeAndCanvasSupport.field_a + var1_int, var5, -1);
              var1_int = var1_int + (GamePacketBuffer.field_n + RasterStateSupport.field_b + SoundCache.field_a);
            } else {
              ClientNoticeTextResources.field_a.drawString(var6, var8Lifetime1, ResizableModalDialog.field_M + var1_int, var5, -1);
              var1_int = var1_int + WhirlpoolHasher.field_a;
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) var1), "ne.C(" + param0 + ')');
        }
    }

    public static void resetStaticState(byte param0) {
        field_c = null;
        if (param0 != -17) {
          field_b = -18;
        }
        field_a = null;
    }

    final static int getStartupLogoDelayMillis(int param0) {
        if (param0 != -1) {
          DomainValidationAndNoticeSupport.resetStaticState((byte) 95);
        }
        return GameConnectionPhase.field_a;
    }

    final static void resetClientDialogState(boolean param0) {
        if (null != VineParticle.field_j) {
          VineParticle.field_j.snapAndPruneDialogs(true);
        }
        if (!param0) {
          DomainValidationAndNoticeSupport.drawClientNoticeRows((byte) -120);
        }
        if (null != PendingGameProgressWrite.field_f) {
          PendingGameProgressWrite.field_f.freezeNormalProgressAnimation(true);
        }
        MenuAndReconnectSupport.resetTooltipState(81);
    }

    static {
        field_b = 0;
    }
}
