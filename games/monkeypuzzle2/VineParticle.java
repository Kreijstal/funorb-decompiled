/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class VineParticle extends IntrusiveNode {
    float[] field_f;
    float[] field_e;
    float[] field_i;
    static IntrusiveDeque field_k;
    static int field_h;
    static Sprite field_g;
    static ModalDialogHost field_j;

    final static void buildTutorialHintSprites(int param0) {
        int var2 = 0;
        RuntimeException decompiledCaughtException = null;
        int var1_int = 0;
        RuntimeException var1 = null;
        int var3 = 0;
        int var4 = 0;
        float[] var5 = null;
        var4 = MonkeyPuzzle2.field_F ? 1 : 0;
        try {
          var1_int = RichTextLayout.field_r.field_C + RichTextLayout.field_r.field_D;
          for (var2 = 0; 5 > var2; var2++) {
            ConfirmedEmailAvailabilityValidator.field_o[var2] = false;
            PlayerStatsRequest.field_e[var2] = 272;
            AgeValidator.field_o[var2] = 30 + (var1_int + (BoundedRandomAccessFile.field_e.field_D + BoundedRandomAccessFile.field_e.field_C) * BoundedRandomAccessFile.field_e.lineCount(AgeValidator.field_n[var2], -57 + PlayerStatsRequest.field_e[var2]));
            if (AgeValidator.field_o[var2] < 137) {
              AgeValidator.field_o[var2] = 137;
            }
            ImageProducerRasterBuffer.field_k[var2] = -(PlayerStatsRequest.field_e[var2] / 2) + 320;
            DiskArchiveRequest.field_v[var2] = 240 - AgeValidator.field_o[var2] / 2;
            ValidationStatusIcon.field_E[var2] = new Sprite(PlayerStatsRequest.field_e[var2], AgeValidator.field_o[var2]);
            ValidationStatusIcon.field_E[var2].bindAsRenderTarget();
            GuestPlayConfirmationForm.drawNineSliceFrame(0, PlayerStatsRequest.field_e[var2], (byte) -128, NodeHashTableIterator.field_e, 0, AgeValidator.field_o[var2]);
            BoundedRandomAccessFile.field_e.drawParagraph(AgeValidator.field_n[var2], 57, 15, PlayerStatsRequest.field_e[var2] - 72, AgeValidator.field_o[var2] - 30, 1, -1, 0, 0, BoundedRandomAccessFile.field_e.field_C + BoundedRandomAccessFile.field_e.field_D);
            RichTextLayout.field_r.drawString(GuestPlayConfirmationForm.field_A, 57, AgeValidator.field_o[var2] - 15, 1, 6579300);
            var3 = var2;
            if (0 != var3) {
              if (3 != var3) {
                if (var3 == 4) {
                  LoginPanel.field_K[1].drawDownscaledAreaAveraged(15, 15, 32, 32);
                  LoginPanel.field_K[2].drawDownscaledAreaAveraged(15, 47, 32, 32);
                  LoginPanel.field_K[3].drawDownscaledAreaAveraged(15, 79, 32, 32);
                } else {
                  if (var3 == 1) {
                    StatefulStyledWidget.field_t[1].draw(15, 15);
                    StatefulStyledWidget.field_t[2].draw(15, 47);
                    TutorialAndRasterBlendSupport.field_b.draw(15, 79);
                  } else {
                    if (var3 == 2) {
                      SoftwareRasterizer.setClip(15, 15, 42, 106);
                      NodeHashTableIterator.field_h.draw(15, 15);
                      GamePacketBuffer.field_m[4][0].draw(15, 47);
                      StatefulStyledWidget.field_t[4].draw(15, 79);
                    }
                  }
                }
              } else {
                LoginPanel.field_K[0].drawDownscaledAreaAveraged(15, 15, 32, 32);
                LoginPanel.field_K[0].drawDownscaledAreaAveraged(15, 47, 32, 32);
                LoginPanel.field_K[0].drawDownscaledAreaAveraged(15, 79, 32, 32);
              }
            } else {
              DelayedIncomingPacket.field_f[0][0][0].draw(15, 15);
              StatefulStyledWidget.field_t[0].draw(15, 47);
              StatefulStyledWidget.field_t[0].draw(15, 79);
            }
          }
          ClientRasterAndVectorSupport.field_a.setAsRasterTarget((byte) 118);
          if (param0 >= -78) {
            var5 = (float[]) null;
            VineParticle.squaredVectorLength((float[]) null, (byte) -105);
          }
          DequeCursor.field_b = -1;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) var1), "wg.A(" + param0 + ')');
        }
    }

    final static boolean decodeSpriteSheetFromArchive(int param0, int param1, ResourceArchive param2, int param3) {
        byte[] var4 = null;
        RuntimeException var4_ref = null;
        byte[] var5 = null;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param3 != -3) {
            field_g = (Sprite) null;
          }
          var5 = param2.getFile(255, param1, param0);
          var4 = var5;
          if (var5 == null) {
            return false;
          }
          IsaacRandom.decodeIndexedSpriteSheet(var5, -83);
          return true;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4_ref = decompiledCaughtException;
          stackIn_9_0 = var4_ref;
          stackIn_9_1 = new StringBuilder().append("wg.I(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param3).append(')').toString());
        }
    }

    final static float squaredVectorLength(float[] param0, byte param1) {
        RuntimeException var2 = null;
        CharSequence var3 = null;
        float stackIn_3_0 = 0.0f;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 <= 113) {
            var3 = (CharSequence) null;
            VineParticle.getDisplayNameValidationError(false, (CharSequence) null, 26);
          }
          stackIn_3_0 = param0[1] * param0[1] + param0[0] * param0[0];
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_6_0 = var2;
          stackIn_6_1 = new StringBuilder().append("wg.F(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param1).append(')').toString());
        }
    }

    final static void writeBrowserCookie(String param0, java.applet.Applet param1, String param2, int param3, long param4) {
        try {
          RuntimeException stackIn_11_0 = null;
          StringBuilder stackIn_11_1 = null;
          String stackIn_12_2 = null;
          StringBuilder stackIn_14_1 = null;
          String stackIn_15_2 = null;
          StringBuilder stackIn_17_1 = null;
          String stackIn_18_2 = null;
          Throwable decompiledCaughtException = null;
          Throwable var6 = null;
          RuntimeException var6_ref = null;
          String var7 = null;
          ResourceArchive var8 = null;
          String var9 = null;
          String var10 = null;
          String var7Lifetime1;
          String var7Lifetime2;
          String var7Lifetime3;
          String var7Lifetime4;
          try {
            try {
              var9 = param1.getParameter("cookiehost");
              var7 = var9;
              var7Lifetime1 = var9;
              var10 = param0 + "=" + param2 + "; version=1; path=/; domain=" + var9;
              var7Lifetime2 = var10;
              var7Lifetime3 = var10;
              if (param4 >= 0L) {
                var7Lifetime4 = var10 + "; Expires=" + ProgressMessageDialog.formatCookieExpiryDate((byte) 126, 1000L * param4 + ClientClockAndRandomSupport.correctedCurrentTimeMillis(0)) + "; Max-Age=" + param4;
              } else {
                var7Lifetime4 = var10 + "; Discard;";
              }
              JavaScriptBridge.evaluate(true, param1, "document.cookie=\"" + var7Lifetime4 + "\"");
            } catch (java.lang.Throwable decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var6 = decompiledCaughtException;
            }
            if (param3 != -26372) {
              var8 = (ResourceArchive) null;
              VineParticle.decodeSpriteSheetFromArchive(-106, -61, (ResourceArchive) null, -79);
            }
            return;
          } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            var6_ref = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_11_0 = var6_ref;
            stackIn_11_1 = new StringBuilder().append("wg.D(");
            if (param0 == null) {
              stackIn_12_2 = "null";
            } else {
              stackIn_12_2 = "{...}";
            }
            stackIn_14_1 = ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(',');
            if (param1 == null) {
              stackIn_15_2 = "null";
            } else {
              stackIn_15_2 = "{...}";
            }
            stackIn_17_1 = ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(',');
            if (param2 == null) {
              stackIn_18_2 = "null";
            } else {
              stackIn_18_2 = "{...}";
            }
            throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) stackIn_11_0), ((StringBuilder) (Object) stackIn_17_1).append(stackIn_18_2).append(',').append(param3).append(',').append(param4).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final static void showAccountCreationOptions(int param0) {
        StripedProgressWidget.field_C.replaceContent((byte) 73, new GuestPlayConfirmationForm());
        if (param0 != -1) {
          float[] var2 = (float[]) null;
          VineParticle.squaredVectorLength((float[]) null, (byte) -21);
        }
    }

    final void integratePosition(int param0) {
        float var2 = this.field_e[0];
        float var3 = this.field_e[1];
        TextFieldValidator.addVectorInPlace(this.field_e, -110, ClientNoticeAndLevelHeaderSupport.addVectors(BytePayloadReadRequest.scaleVector(this.field_f, 0.00009999999747378752f, (byte) 40), (byte) -2, ClientRasterAndVectorSupport.subtractVectors(this.field_i, 117, this.field_e)));
        this.field_i[0] = var2;
        this.field_i[1] = var3;
        if (param0 >= -81) {
          field_h = 28;
        }
    }

    final static String getDisplayNameValidationError(boolean param0, CharSequence param1, int param2) {
        int var4 = 0;
        String var3 = null;
        RuntimeException var3_ref = null;
        int var5 = 0;
        String stackIn_3_0 = null;
        String stackIn_9_0 = null;
        String stackIn_14_0 = null;
        RuntimeException stackIn_18_0 = null;
        StringBuilder stackIn_18_1 = null;
        String stackIn_19_2 = null;
        RuntimeException decompiledCaughtException = null;
        var5 = MonkeyPuzzle2.field_F ? 1 : 0;
        try {
          var3 = ContentTransitionDialog.getAccountNameStructureError((byte) -123, param0, param1);
          if (var3 != null) {
            stackIn_3_0 = var3;
            return stackIn_3_0;
          }
          for (var4 = 0; param1.length() > var4; var4++) {
            if (!MenuAndReconnectSupport.isDisplayNameCharacterAllowed((byte) 110, param1.charAt(var4))) {
              stackIn_9_0 = ArchiveSocketRequestState.field_b;
              return stackIn_9_0;
            }
          }
          if (param2 == 17212) {
            return null;
          }
          stackIn_14_0 = (String) null;
          return stackIn_14_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_18_0 = var3_ref;
          stackIn_18_1 = new StringBuilder().append("wg.H(").append(param0).append(',');
          if (param1 == null) {
            stackIn_19_2 = "null";
          } else {
            stackIn_19_2 = "{...}";
          }
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) stackIn_18_0), ((StringBuilder) (Object) stackIn_18_1).append(stackIn_19_2).append(',').append(param2).append(')').toString());
        }
    }

    final static int countCharacterOccurrences(boolean param0, CharSequence param1, char param2) {
        int var5 = 0;
        int var3_int = 0;
        RuntimeException var3 = null;
        int var4 = 0;
        int var6 = 0;
        int stackIn_3_0 = 0;
        int stackIn_10_0 = 0;
        RuntimeException stackIn_13_0 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        var6 = MonkeyPuzzle2.field_F ? 1 : 0;
        try {
          var3_int = 0;
          var4 = param1.length();
          if (param0) {
            stackIn_3_0 = 16;
            return stackIn_3_0;
          }
          for (var5 = 0; var5 < var4; var5++) {
            if (param2 == param1.charAt(var5)) {
              var3_int++;
            }
          }
          stackIn_10_0 = var3_int;
          return stackIn_10_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_13_0 = var3;
          stackIn_13_1 = new StringBuilder().append("wg.B(").append(param0).append(',');
          if (param1 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) stackIn_13_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',').append(param2).append(')').toString());
        }
    }

    public static void clearStaticReferences(boolean param0) {
        if (param0) {
          return;
        }
        field_k = null;
        field_g = null;
        field_j = null;
    }

    VineParticle(float param0, float param1) {
        this.field_e = new float[2];
        this.field_f = new float[2];
        this.field_i = new float[2];
        this.field_i[0] = param0;
        this.field_e[0] = param0;
        this.field_i[1] = param1;
        this.field_e[1] = param1;
    }

    static {
        field_k = new IntrusiveDeque();
    }
}
