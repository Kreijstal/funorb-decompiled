/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class PcmOutputWorker implements Runnable {
    static int field_g;
    static String field_a;
    static char[] field_e;
    PlatformTaskDispatcher field_b;
    volatile AudioOutput[] field_c;
    volatile boolean field_d;
    volatile boolean field_f;

    final static void configureClientNoticeAndChoices(BitmapFont param0, Sprite[] param1, int param2, int param3, int param4, Sprite[] param5, int param6, int param7, int param8, boolean param9, int param10, int param11, int param12, int param13, int param14, BitmapFont param15) {
        try {
          ClientNoticeAndMenuTransitions.configureClientNoticeTheme(param12, VineParticle.field_h, UnderlinedLinkPainter.field_e, param2, DiscreteSliderWidget.field_D, SocialContactEntry.field_cb, param10, PuzzlePiece.field_s, param7, param15, param4, param13, param0, param14, AccountNameAvailabilityValidator.field_u, param2 ^ -386, param3, param11, param6, new NineSliceFrame(param1), new NineSliceFrame(param5));
          SingleChildWidgetContainer.configureClientNotice(-97, param9, param8);
        } catch (RuntimeException runtimeException) {
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) runtimeException), "ff.F(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + param3 + ',' + param4 + ',' + (param5 != null ? "{...}" : "null") + ',' + param6 + ',' + param7 + ',' + param8 + ',' + param9 + ',' + param10 + ',' + param11 + ',' + param12 + ',' + param13 + ',' + param14 + ',' + (param15 != null ? "{...}" : "null") + ')');
        }
    }

    public static void clearStaticReferences(byte param0) {
        if (param0 != -7) {
          return;
        }
        field_e = null;
        field_a = null;
    }

    final static void updateBackgroundFish(int param0, int param1) {
        int var3 = 0;
        float[] dupTemp$0 = null;
        float[] dupTemp$1 = null;
        int dupTemp$2 = 0;
        float[] dupTemp$3 = null;
        float[] dupTemp$4 = null;
        float[] dupTemp$5 = null;
        float[] dupTemp$6 = null;
        float[] dupTemp$7 = null;
        float[] dupTemp$8 = null;
        float[] dupTemp$9 = null;
        float[] dupTemp$10 = null;
        float[] dupTemp$11 = null;
        float[] dupTemp$12 = null;
        float[] dupTemp$13 = null;
        float[] dupTemp$14 = null;
        float[] dupTemp$15 = null;
        float[] dupTemp$16 = null;
        float[] dupTemp$17 = null;
        int stackIn_7_0 = 0;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var4 = 0;
        float var5 = 0.0f;
        float var6 = 0.0f;
        float var7 = 0.0f;
        float var8 = 0.0f;
        int var9 = 0;
        BitmapFont var10 = null;
        var9 = MonkeyPuzzle2.field_F ? 1 : 0;
        try {
          MenuArtworkAndPointerTiming.field_c = MenuArtworkAndPointerTiming.field_c + 1;
          if (FrameTimer.field_a < (480 - param0) / 10 &&
            20 > FrameTimer.field_a) {
            ProgressDialog.field_O[FrameTimer.field_a] = ClientClockAndRandomSupport.nextBoundedRandomInt((byte) -110, 3);
            AccountNameAvailabilityValidator.field_r[FrameTimer.field_a] = 0;
            BitmapFontAndProjectileSupport.field_d[FrameTimer.field_a][0] = (float)(ClientClockAndRandomSupport.nextBoundedRandomInt((byte) 60, 3) - 1);
            BitmapFontAndProjectileSupport.field_d[FrameTimer.field_a][1] = -0.5f;
            BoundedRandomAccessFile.field_f[FrameTimer.field_a][0] = (float)(ClientClockAndRandomSupport.nextBoundedRandomInt((byte) -88, 480) + 80);
            BoundedRandomAccessFile.field_f[FrameTimer.field_a][1] = 490.0f;
            FrameTimer.field_a = FrameTimer.field_a + 1;
          }
          stackIn_7_0 = ((MenuArtworkAndPointerTiming.field_c & 7) != 0) ? 0 : 1;
          var2_int = stackIn_7_0;
          if (param1 != -6961) {
            var10 = (BitmapFont) null;
            PcmOutputWorker.configureClientNoticeAndChoices((BitmapFont) null, (Sprite[]) null, 32, 126, -22, (Sprite[]) null, 21, -43, -22, true, -125, -11, 113, 78, 111, (BitmapFont) null);
          }
          for (var3 = 0; var3 < FrameTimer.field_a; var3++) {
            if (var2_int != 0) {
              AccountNameAvailabilityValidator.field_r[var3] = AccountNameAvailabilityValidator.field_r[var3] + 1;
              if (AccountNameAvailabilityValidator.field_r[var3] == 4) {
                AccountNameAvailabilityValidator.field_r[var3] = 0;
              }
            }
            dupTemp$0 = BoundedRandomAccessFile.field_f[var3];
            dupTemp$0[0] = dupTemp$0[0] + BitmapFontAndProjectileSupport.field_d[var3][0];
            dupTemp$1 = BoundedRandomAccessFile.field_f[var3];
            dupTemp$1[1] = dupTemp$1[1] + BitmapFontAndProjectileSupport.field_d[var3][1];
            if (BoundedRandomAccessFile.field_f[var3][1] < (float)(5 + param0)) {
              BoundedRandomAccessFile.field_f[var3][1] = (float)(5 + param0);
            }
            dupTemp$2 = DiskCacheWorker.field_k[var3];
            DiskCacheWorker.field_k[var3] = dupTemp$2 + 1;
            if (dupTemp$2 >= 40) {
              if (Math.random() > 0.8) {
                dupTemp$3 = BitmapFontAndProjectileSupport.field_d[var3];
                dupTemp$3[0] = (float)((double)dupTemp$3[0] + (Math.random() - 0.5) * 0.5);
              }
              var4 = var3 + 1;
              if (var4 < FrameTimer.field_a) {
                var5 = BoundedRandomAccessFile.field_f[var3][0] - BoundedRandomAccessFile.field_f[var4][0];
                var6 = -BoundedRandomAccessFile.field_f[var4][1] + BoundedRandomAccessFile.field_f[var3][1];
                var7 = var5 * var5 + var6 * var6;
                if (!(var7 < 400.0f)) {
                  if (!(var7 > 3600.0f)) {
                    BitmapFontAndProjectileSupport.field_d[var3][0] = (BitmapFontAndProjectileSupport.field_d[var3][0] + 0.5f * BitmapFontAndProjectileSupport.field_d[var4][0]) * 0.75f;
                    BitmapFontAndProjectileSupport.field_d[var3][1] = (BitmapFontAndProjectileSupport.field_d[var4][1] * 0.5f + BitmapFontAndProjectileSupport.field_d[var3][1]) * 0.75f;
                  } else {
                    var8 = 1.0f / (float)Math.sqrt((double)(var6 * var6 + var5 * var5));
                    dupTemp$4 = BitmapFontAndProjectileSupport.field_d[var3];
                    dupTemp$4[0] = dupTemp$4[0] + var5 * var8;
                    dupTemp$5 = BitmapFontAndProjectileSupport.field_d[var3];
                    dupTemp$5[1] = dupTemp$5[1] + var8 * var6;
                    var8 = 1.0f / (float)Math.sqrt((double)(BitmapFontAndProjectileSupport.field_d[var3][0] * BitmapFontAndProjectileSupport.field_d[var3][0] + BitmapFontAndProjectileSupport.field_d[var3][1] * BitmapFontAndProjectileSupport.field_d[var3][1]));
                    dupTemp$6 = BitmapFontAndProjectileSupport.field_d[var3];
                    dupTemp$6[0] = dupTemp$6[0] * var8;
                    dupTemp$7 = BitmapFontAndProjectileSupport.field_d[var3];
                    dupTemp$7[1] = dupTemp$7[1] * var8;
                  }
                } else {
                  var8 = 1.0f / (-(float)Math.sqrt((double)(var5 * var5 + var6 * var6)) + 20.0f);
                  dupTemp$8 = BitmapFontAndProjectileSupport.field_d[var3];
                  dupTemp$8[0] = dupTemp$8[0] + var8 * var5;
                  dupTemp$9 = BitmapFontAndProjectileSupport.field_d[var3];
                  dupTemp$9[1] = dupTemp$9[1] + var6 * var8;
                  var8 = 1.0f / (float)Math.sqrt((double)(BitmapFontAndProjectileSupport.field_d[var3][0] * BitmapFontAndProjectileSupport.field_d[var3][0] + BitmapFontAndProjectileSupport.field_d[var3][1] * BitmapFontAndProjectileSupport.field_d[var3][1]));
                  dupTemp$10 = BitmapFontAndProjectileSupport.field_d[var3];
                  dupTemp$10[0] = dupTemp$10[0] * var8;
                  dupTemp$11 = BitmapFontAndProjectileSupport.field_d[var3];
                  dupTemp$11[1] = dupTemp$11[1] * var8;
                }
              }
              if (90.0f > BoundedRandomAccessFile.field_f[var3][0] &&
                0.0f > BitmapFontAndProjectileSupport.field_d[var3][0] ||
                BoundedRandomAccessFile.field_f[var3][0] > 550.0f &&
                BitmapFontAndProjectileSupport.field_d[var3][0] > 0.0f) {
                dupTemp$12 = BitmapFontAndProjectileSupport.field_d[var3];
                dupTemp$12[0] = (float)((double)dupTemp$12[0] * (Math.random() + -1.0));
                dupTemp$13 = BitmapFontAndProjectileSupport.field_d[var3];
                dupTemp$13[1] = (float)((double)dupTemp$13[1] + (-0.5 + Math.random()));
                DiskCacheWorker.field_k[var3] = 0;
              }
              if ((float)(param0 + 20) > BoundedRandomAccessFile.field_f[var3][1] &&
                0.0f > BitmapFontAndProjectileSupport.field_d[var3][1]) {
                dupTemp$14 = BitmapFontAndProjectileSupport.field_d[var3];
                dupTemp$14[1] = (float)((double)dupTemp$14[1] * (-1.0 + Math.random()));
                dupTemp$15 = BitmapFontAndProjectileSupport.field_d[var3];
                dupTemp$15[0] = (float)((double)dupTemp$15[0] + (Math.random() - 0.5));
                DiskCacheWorker.field_k[var3] = 0;
              } else {
                if (490.0f < BoundedRandomAccessFile.field_f[var3][1] &&
                  BitmapFontAndProjectileSupport.field_d[var3][1] > 0.0f) {
                  dupTemp$16 = BitmapFontAndProjectileSupport.field_d[var3];
                  dupTemp$16[1] = (float)((double)dupTemp$16[1] * (Math.random() + -1.0));
                  dupTemp$17 = BitmapFontAndProjectileSupport.field_d[var3];
                  dupTemp$17[0] = (float)((double)dupTemp$17[0] + (Math.random() - 0.5));
                  DiskCacheWorker.field_k[var3] = 0;
                }
              }
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) var2), "ff.E(" + param0 + ',' + param1 + ')');
        }
    }

    final static int pollAccountMenuActions(boolean param0, int param1, NetworkGameClient param2) {
        RuntimeException var3 = null;
        int stackIn_3_0 = 0;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 != -32323) {
            field_a = (String) null;
          }
          stackIn_3_0 = param2.pollAccountUiActions(param0, 4);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_6_0 = var3;
          stackIn_6_1 = new StringBuilder().append("ff.G(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    final static void configureNoticeTextMetrics(boolean param0, BitmapFont param1, BitmapFont param2, int param3) {
        if (param0) {
          return;
        }
        try {
          ImageProducerRasterBuffer.field_o = param2;
          ClientNoticeTextResources.field_a = param1;
          ArchiveLoadStage.field_h = param3;
          NoticeLayoutAndBrowserLinks.setNoticeCenter((byte) 56, SoftwareRasterizer.field_g / 2, SoftwareRasterizer.field_h / 2);
          PendingIntegerRecordWrite.setMenuTextLayoutMetrics(param2.field_D + param2.field_j, param1.field_j, param2.field_j, 8192, param1.field_j + param1.field_D);
        } catch (RuntimeException runtimeException) {
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) runtimeException), "ff.C(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + (param2 != null ? "{...}" : "null") + ',' + param3 + ')');
        }
    }

    final static void showLoginDialogWithCredentials(boolean param0, int param1, String param2, String param3) {
        try {
          IndexedSpriteState.field_b = param3;
          RadixParsingAndLoginState.field_d = param2;
          AccountDialogAndFishSupport.showAccountDialog(ProgressMarkerRequest.field_k, 12345, param0);
          if (param1 > -69) {
            field_a = (String) null;
          }
        } catch (RuntimeException runtimeException) {
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) runtimeException), "ff.D(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ',' + (param3 != null ? "{...}" : "null") + ')');
        }
    }

    public final void run() {
        int var1_int = 0;
        AudioOutput var2 = null;
        int var4 = MonkeyPuzzle2.field_F ? 1 : 0;
        this.field_d = true;
        try {
          while (!this.field_f) {
            for (var1_int = 0; 2 > var1_int; var1_int++) {
              var2 = this.field_c[var1_int];
              if (var2 == null) {
              } else {
                var2.serviceOutput();
              }
            }
            CheckboxWidget.sleepMillis(10L, false);
            CheckboxWidget.postAwtWakeupEvent((Object) null, (byte) -101, this.field_b);
          }
        } catch (Exception exception) {
          String var5 = (String) null;
          GameMenuPage.reportClientError((String) null, (byte) 66, (Throwable) ((Object) exception));
        } finally {
          this.field_d = false;
        }
    }

    final static void resetArchiveFailureState(int param0) {
        TrackerMusicModule.field_n.field_b = 0;
        if (param0 < 33) {
          PcmOutputWorker.updateBackgroundFish(-116, 109);
        }
        TrackerMusicModule.field_n.field_a = 0;
    }

    PcmOutputWorker() {
        this.field_c = new AudioOutput[2];
        this.field_f = false;
        this.field_d = false;
    }

    static {
        field_a = "Speed Bonus: <%0> pts";
        field_g = 0;
        field_e = new char[]{(char)91, (char)93, (char)35};
    }
}
