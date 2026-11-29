/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ValidationStatusIcon extends ButtonWidget {
    static float[] field_C;
    static String field_F;
    private int field_D;
    static float[] field_H;
    static int field_I;
    static AudioOutput field_B;
    static Sprite[] field_E;
    static String field_L;
    static String field_K;
    private FieldValidator field_J;

    final void drawWidget(int param0, int param1, int param2, int param3) {
        int var5;
        int var6;
        FieldValidationState var8;
        int var9;
        int var10;
        int var11;
        Sprite var12;
        Sprite var13;
        Sprite var14;
        var11 = MonkeyPuzzle2.field_F ? 1 : 0;
        super.drawWidget(param0, param1, param2, param3);
        if (param1 != 0) {
          return;
        }
        regionExit1: {
          var5 = param3 + this.field_r + (this.field_l >> 1);
          var6 = (this.field_p >> 1) + this.field_e + param2;
          var8 = this.field_J.getValidationStatus(false);
          if (var8 != AchievementNoticeAndErrorSupport.field_d &&
            AccountIdCredentials.field_g != var8) {
            if (IsaacRandom.field_h == var8) {
              var14 = ActiveSoundEffect.field_i[2];
              var14.drawAdditive(-(var14.field_k >> 1) + var5, var6 - (var14.field_j >> 1), 256);
            } else {
              if (var8 == TextFieldValidator.field_i) {
                var13 = ActiveSoundEffect.field_i[1];
                var13.drawAdditive(var5 - (var13.field_k >> 1), -(var13.field_j >> 1) + var6, 256);
                break regionExit1;
              }
            }
            break regionExit1;
          }
          var12 = ActiveSoundEffect.field_i[0];
          var9 = var12.field_m << 1;
          var10 = var12.field_n << 1;
          if (null != CheckboxPainter.field_e &&
            CheckboxPainter.field_e.field_k >= var9 &&
            CheckboxPainter.field_e.field_j >= var10) {
            SliderPainter.pushSpriteRasterTarget(param0 ^ -8495, CheckboxPainter.field_e);
            SoftwareRasterizer.clearRaster();
          } else {
            CheckboxPainter.field_e = new Sprite(var9, var10);
            SliderPainter.pushSpriteRasterTarget(-8497, CheckboxPainter.field_e);
          }
          var12.drawRotatedAboutBilinear(112, 144, var12.field_m << 4, var12.field_n << 4, -this.field_D << 10, 4096);
          RasterRestoreAndSpriteSupport.popRasterState(653);
          CheckboxPainter.field_e.drawAdditive(-var12.field_m + var5, -var12.field_n + var6, 256);
        }
    }

    final String getTooltipText(byte param0) {
        if (this.field_g) {
          return this.field_J.getValidationMessage((byte) 82);
        }
        if (param0 == 54) {
          return null;
        }
        ValidationStatusIcon.clearDeclaredStaticReferences(-25);
        return null;
    }

    final static boolean pollIncomingGamePacket(int[] param0, byte param1) {
        int var5_int = 0;
        int var6 = 0;
        RuntimeException stackIn_40_0 = null;
        StringBuilder stackIn_40_1 = null;
        String stackIn_41_2 = null;
        RuntimeException decompiledCaughtException = null;
        long var2_long = 0L;
        RuntimeException var2 = null;
        DelayedIncomingPacket var4_ref_nh = null;
        int var4 = 0;
        DelayedIncomingPacket var5 = null;
        int var7 = 0;
        var7 = MonkeyPuzzle2.field_F ? 1 : 0;
        try {
          if (QuickChatPhraseArchive.field_b != TooltipAndWidgetTheme.field_h) {
            return false;
          }
          var2_long = ClientClockAndRandomSupport.correctedCurrentTimeMillis(0);
          if (PcmOutputWorker.field_g != 0 &&
            RichTextLayout.field_f < 0) {
            var4_ref_nh = (DelayedIncomingPacket) (GameSocketAndFontSupport.field_a.beginBackward((byte) -117));
            if (var4_ref_nh != null &&
              var2_long > var4_ref_nh.field_e) {
              var4_ref_nh.unlink(-19822);
              TextAccountCredentials.field_f = var4_ref_nh.field_h.length;
              MonkeyPuzzle2.field_D.position = 0;
              for (var5_int = 0; var5_int < TextAccountCredentials.field_f; var5_int++) {
                MonkeyPuzzle2.field_D.payload[var5_int] = var4_ref_nh.field_h[var5_int];
              }
              PendingIntegerArrayRead.field_f = PuzzlePieceConnection.field_e;
              PuzzlePieceConnection.field_e = ActiveSoundEffect.field_l;
              ActiveSoundEffect.field_l = RadixParsingAndLoginState.field_a;
              RadixParsingAndLoginState.field_a = var4_ref_nh.field_g;
              return true;
            }
          }
          if (param1 <= 120) {
            return true;
          }
          while (true) {
            if (RichTextLayout.field_f < 0) {
              MonkeyPuzzle2.field_D.position = 0;
              if (!MonkeyPuzzleGame.pollIncomingBytes(1, true)) {
                return false;
              }
              RichTextLayout.field_f = MonkeyPuzzle2.field_D.readCipheredByte(-118);
              MonkeyPuzzle2.field_D.position = 0;
              TextAccountCredentials.field_f = param0[RichTextLayout.field_f];
            }
            if (!VineDistanceConstraint.pollVariableLengthPacket(true)) {
              return false;
            }
            if (PcmOutputWorker.field_g == 0) {
              PendingIntegerArrayRead.field_f = PuzzlePieceConnection.field_e;
              PuzzlePieceConnection.field_e = ActiveSoundEffect.field_l;
              ActiveSoundEffect.field_l = RadixParsingAndLoginState.field_a;
              RadixParsingAndLoginState.field_a = RichTextLayout.field_f;
              RichTextLayout.field_f = -1;
              return true;
            }
            var4 = PcmOutputWorker.field_g;
            if (TextAccountCredentials.field_l != 0.0) {
              var4 = (int)((double)var4 + QuickChatPhraseDefinition.field_l.nextGaussian() * TextAccountCredentials.field_l);
              if (var4 < 0) {
                var4 = 0;
              }
            }
            var5 = new DelayedIncomingPacket(var2_long + (long)var4, RichTextLayout.field_f, new byte[TextAccountCredentials.field_f]);
            for (var6 = 0; TextAccountCredentials.field_f > var6; var6++) {
              var5.field_h[var6] = MonkeyPuzzle2.field_D.payload[var6];
            }
            GameSocketAndFontSupport.field_a.addFirst(-8212, var5);
            RichTextLayout.field_f = -1;
          }
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_40_0 = var2;
          stackIn_40_1 = new StringBuilder().append("vh.D(");
          if (param0 == null) {
            stackIn_41_2 = "null";
          } else {
            stackIn_41_2 = "{...}";
          }
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) stackIn_40_0), ((StringBuilder) (Object) stackIn_40_1).append(stackIn_41_2).append(',').append(param1).append(')').toString());
        }
    }

    final static void detachCanvasInputListeners(java.awt.Canvas param0, byte param1) {
        int var2_int = 0;
        RuntimeException stackIn_5_0 = null;
        StringBuilder stackIn_5_1 = null;
        String stackIn_6_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        try {
          var2_int = -111 / ((-67 - param1) / 48);
          SecondaryNodeDeque.detachKeyboardListeners((java.awt.Component) ((Object) param0), (byte) -124);
          ClientRasterAndVectorSupport.detachMouseListeners(-117, (java.awt.Component) ((Object) param0));
          if (null != DisplayNameSelectionPanel.field_A) {
            DisplayNameSelectionPanel.field_A.detach(0, (java.awt.Component) ((Object) param0));
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_5_0 = var2;
          stackIn_5_1 = new StringBuilder().append("vh.A(");
          if (param0 == null) {
            stackIn_6_2 = "null";
          } else {
            stackIn_6_2 = "{...}";
          }
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) stackIn_5_0), ((StringBuilder) (Object) stackIn_5_1).append(stackIn_6_2).append(',').append(param1).append(')').toString());
        }
    }

    final static void showLoginForm(String param0, String param1, byte param2) {
        try {
          int var3_int = -14 % ((16 - param2) / 63);
          if (ShortValueWriteRequest.field_f != null) {
            ShortValueWriteRequest.field_f.closeDialog((byte) -75);
          }
          NoticeAndStartupArtwork.field_e = new LoginPanel(param0, param1, false, true, true);
          StripedProgressWidget.field_C.replaceContent((byte) 67, NoticeAndStartupArtwork.field_e);
        } catch (RuntimeException runtimeException) {
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) runtimeException), "vh.G(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ')');
        }
    }

    final void updatePointer(UiWidget param0, int param1, int param2, byte param3) {
        try {
          this.field_D = this.field_D + 1;
          if (param3 >= -13) {
            int[] var6 = (int[]) null;
            ValidationStatusIcon.pollIncomingGamePacket((int[]) null, (byte) -48);
          }
          super.updatePointer(param0, param1, param2, (byte) -44);
        } catch (RuntimeException runtimeException) {
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) runtimeException), "vh.E(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + param3 + ')');
        }
    }

    final static boolean hasOpenAccountOverlay(byte param0) {
        boolean stackIn_6_0 = false;
        if (param0 >= -23) {
          field_C = (float[]) null;
        }
        stackIn_6_0 = (DiskArchiveRequest.field_o != null) && (null != DiskArchiveRequest.field_o.getTopOpenDialog(-50));
        return stackIn_6_0;
    }

    final boolean takeFocus(UiWidget param0, boolean param1) {
        RuntimeException var3 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (!param1) {
            return false;
          }
          field_I = -126;
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_6_0 = var3;
          stackIn_6_1 = new StringBuilder().append("vh.AA(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param1).append(')').toString());
        }
    }

    public static void clearDeclaredStaticReferences(int param0) {
        field_B = null;
        field_H = null;
        field_F = null;
        field_E = null;
        field_C = null;
        field_K = null;
        if (param0 != -9473) {
          ValidationStatusIcon.clearDeclaredStaticReferences(-33);
        }
        field_L = null;
    }

    ValidationStatusIcon(FieldValidator param0) {
        try {
          this.field_J = param0;
        } catch (RuntimeException runtimeException) {
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) runtimeException), "vh.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        int var0 = 0;
        field_F = "Fullscreen";
        field_C = new float[65536];
        field_H = new float[65536];
        for (var0 = 0; var0 < 65536; var0++) {
          field_C[var0] = (float)Math.sin(3.141592653589793 * (double)var0 / 32768.0);
          field_H[var0] = (float)Math.cos((double)var0 * 3.141592653589793 / 32768.0);
        }
        field_E = new Sprite[5];
        field_L = "Quit to website";
        field_K = "You need to choose a name before you can log in. This is the name that will be displayed to other players.";
    }
}
