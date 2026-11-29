/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LoginHandshakeStage {
    static int[] field_a;
    static String field_b;

    final boolean isAtOrPastLoginReply(int param0) {
        boolean stackIn_8_0 = false;
        if (param0 != 48) {
          field_b = (String) null;
        }
        stackIn_8_0 = (this == PendingReflectionCheck.field_o) || (AccountNameAvailabilityValidator.field_m == this) || (this == LoginPanel.field_O);
        return stackIn_8_0;
    }

    final static void showLoginPanel(boolean param0, boolean param1, int param2) {
        String var4 = (String) null;
        IterableNodeHashTable.openLoginDialog(param1, -1, (String) null, param0);
        if (param2 != 4) {
          LoginHandshakeStage.showLoginPanel(false, true, -6);
        }
    }

    final static boolean canParseIntInRadix(int param0, boolean param1, int param2, CharSequence param3) {
        int var8 = 0;
        int stackIn_44_0 = 0;
        RuntimeException stackIn_47_0 = null;
        StringBuilder stackIn_47_1 = null;
        String stackIn_48_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var4_int = 0;
        RuntimeException var4 = null;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        var11 = stellarshard.field_B;
        try {
          if (param2 >= 2 &&
            param2 <= 36) {
            var4_int = 0;
            var5 = 0;
            var6 = 0;
            var7 = param3.length();
            for (var8 = 0; var8 < var7; var8++) {
              boolean decompiledFrameRemainder0 = true;
              var9 = param3.charAt(var8);
              if ((var8 == 0) &&
                (var9 == 45)) {
                var4_int = 1;
                decompiledFrameRemainder0 = false;
              }
              if ((decompiledFrameRemainder0) && (var8 != 0 || (var9 != 43 ||
                !param1))) {
                if (48 <= var9 &&
                  var9 <= 57) {
                  var9 -= 48;
                } else if (65 <= var9 &&
                  var9 <= 90) {
                  var9 -= 55;
                } else {
                  if (97 > var9) {
                    return false;
                  }
                  if (var9 > 122) {
                    return false;
                  }
                  var9 -= 87;
                }
                if (param2 <= var9) {
                  return false;
                }
                if (var4_int != 0) {
                  var9 = -var9;
                }
                var10 = param2 * var6 + var9;
                if (var10 / param2 != var6) {
                  return false;
                }
                var5 = 1;
                var6 = var10;
              }
            }
            if (param0 != -123) {
              field_a = (int[]) null;
            }
            stackIn_44_0 = var5;
            return stackIn_44_0 != 0;
          }
          throw new IllegalArgumentException("" + param2);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_47_0 = var4;
          stackIn_47_1 = new StringBuilder().append("th.D(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_48_2 = "null";
          } else {
            stackIn_48_2 = "{...}";
          }
          throw SavedRasterState.wrapClientException((Throwable) ((Object) stackIn_47_0), ((StringBuilder) (Object) stackIn_47_1).append(stackIn_48_2).append(')').toString());
        }
    }

    final static void configureOverlayFonts(BitmapFont param0, BitmapFont param1, int param2, int param3) {
        try {
          LoginInterfaceSupport.field_c = param1;
          AccountRegistrationPanel.field_E = param0;
          if (param3 >= -99) {
            CharSequence var5 = (CharSequence) null;
            LoginHandshakeStage.canParseIntInRadix(-70, false, 43, (CharSequence) null);
          }
          IntrusiveNode.field_d = param2;
          ArchiveRequest.setOverlayAnchor(SoftwareRasterizer.field_i / 2, SoftwareRasterizer.field_b / 2, -116);
          GameEntity.setOverlayFontMetrics(param0.field_x, -29770, param1.field_r + param1.field_x, param1.field_x, param0.field_r + param0.field_x);
        } catch (RuntimeException runtimeException) {
          throw SavedRasterState.wrapClientException((Throwable) ((Object) runtimeException), "th.B(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + param3 + ')');
        }
    }

    public final String toString() {
        throw new IllegalStateException();
    }

    public static void clearStaticReferences(int param0) {
        field_a = null;
        field_b = null;
        if (param0 > -22) {
          field_a = (int[]) null;
        }
    }

    final static void writeAchievementUnlockPacket(int param0, AchievementUnlockRequest param1, int param2) {
        CipheredBitPacketBuffer var5 = null;
        int var4 = 0;
        try {
          var5 = StandardContentDialog.field_fb;
          var5.writeCipheredByte(param0, 950);
          var5.position = var5.position + 1;
          var4 = var5.position;
          var5.writeByte(false, param2);
          var5.writeByte(false, param1.field_l);
          var5.writeSignedSmart((byte) 67, param1.field_p);
          var5.writeInt(0, param1.field_m);
          var5.writeInt(0, param1.field_s);
          var5.writeInt(0, param1.field_o);
          var5.writeInt(0, param1.field_n);
          var5.appendCrc32(var4, (byte) -3);
          var5.backpatchByteLength(-var4 + var5.position, (byte) 80);
        } catch (RuntimeException runtimeException) {
          throw SavedRasterState.wrapClientException((Throwable) ((Object) runtimeException), "th.G(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ')');
        }
    }

    final static void buildStartupLogoGlowSprite(byte param0) {
        Sprite var1 = null;
        Sprite var3 = null;
        int var4 = 0;
        int var5 = stellarshard.field_B;
        try {
          var1 = new Sprite(540, 140);
          AchievementRecorder.pushSpriteRasterTarget(var1, 1);
          TriangleRasterizer.useRasterClip();
          int var2 = 104 / ((param0 + 41) / 39);
          SoftwareRasterizer.clearRaster();
          StartupUiState.field_d = 0;
          TextHotspotBounds.drawStartupLogoMeshes(4);
          var3 = var1.copy();
          for (var4 = 0; var4 < 15; var4++) {
            var3.drawSilhouette(-2, -2, 16777215);
            SoftwareRasterizer.blurRectangle(4, 4, 0, 0, 540, 140);
          }
          RichTextLayout.field_s.bindAsRenderTarget();
          var1.drawHalfSize(0, 0);
          DefaultTextWidgetRenderer.restoreSavedRasterState((byte) -58);
        } catch (RuntimeException runtimeException) {
          throw SavedRasterState.wrapClientException((Throwable) ((Object) runtimeException), "th.C(" + param0 + ')');
        }
    }

    static {
        field_b = "Password: ";
        field_a = new int[]{1, 4, 0, 1, 2, 3};
    }
}
