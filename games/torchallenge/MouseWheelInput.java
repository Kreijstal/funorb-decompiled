/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class MouseWheelInput {
    static String field_b;
    static int field_a;

    final static int pollNoticeOverlayActions(boolean param0) {
        int var1_int = 0;
        RuntimeException var1 = null;
        int var2 = 0;
        int var3 = 0;
        long var4 = 0L;
        int var6 = 0;
        int var7 = 0;
        int stackIn_24_0 = 0;
        RuntimeException decompiledCaughtException = null;
        var7 = TorChallenge.field_F ? 1 : 0;
        try {
          var1_int = 0;
          var2 = param0 ? 1 : 0;
          while (DequeWidgetContainer.pollKeyboardEvent((byte) 118)) {
            DebouncedFieldValidator.field_c.handleVerticalNavigation(15275);
            if (DebouncedFieldValidator.field_c.isActivationRequested((byte) 40)) {
              var1_int = 1;
            }
            if (ModalDialog.field_J != 13) {
              continue;
            }
            var2 = 1;
          }
          DebouncedFieldValidator.field_c.updatePointerSelection((byte) 124, IntrusiveNodeHashTable.findNoticeOptionAtPoint(MarkedSliderRenderer.field_d, ConfirmedEmailAvailabilityValidator.field_u, -37), IntrusiveNodeHashTable.findNoticeOptionAtPoint(AgeValidator.field_m, GameOverlayController.field_a, -39));
          if (DebouncedFieldValidator.field_c.isActivationRequested((byte) 92)) {
            var1_int = 1;
          }
          var3 = 0;
          if (var1_int != 0 &&
            0 <= DebouncedFieldValidator.field_c.field_j) {
            var3 = ProgressDialog.field_db[DebouncedFieldValidator.field_c.field_j];
            if (var3 == 2 ||
              var3 == 5) {
              CrossfadingMidiPcmStream.closeNoticeOverlay((byte) -103);
            }
          } else {
            if (var2 != 0 &&
              RandomAccessCacheFile.field_c != 2) {
              CrossfadingMidiPcmStream.closeNoticeOverlay((byte) -105);
            }
          }
          if (var3 == 0 &&
            RandomAccessCacheFile.field_c == 2) {
            var4 = -IterableNodeHashTable.field_e + ClientTimingAndPlayback.correctedCurrentTimeMillis(256);
            var6 = (int)((-var4 + 10999L) / 1000L);
            if (var6 <= 0) {
              WidgetStyleLayer.openGameOverlayMenu(-1, 5, true);
              var3 = 2;
            }
          }
          stackIn_24_0 = var3;
          return stackIn_24_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var1), "og.E(" + param0 + ')');
        }
    }

    abstract void detach(byte param0, java.awt.Component param1);

    abstract void attach(java.awt.Component param0, byte param1);

    final static int reverseLowBits(int param0, byte param1, int param2) {
        int var3_int = 0;
        RuntimeException var3 = null;
        int var4 = 0;
        int var5 = 0;
        int stackIn_5_0 = 0;
        RuntimeException decompiledCaughtException = null;
        var5 = TorChallenge.field_F ? 1 : 0;
        try {
          var3_int = 0;
          while (param2 > 0) {
            var3_int = var3_int << 1 | 1 & param0;
            param0 = param0 >>> 1;
            param2--;
          }
          var4 = 75 % ((-57 - param1) / 42);
          stackIn_5_0 = var3_int;
          return stackIn_5_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var3), "og.F(" + param0 + ',' + param1 + ',' + param2 + ')');
        }
    }

    final static EmailAvailabilityResult createEmailAvailabilityResult(String param0, boolean param1) {
        RuntimeException var2 = null;
        EmailAvailabilityResult stackIn_2_0 = null;
        EmailAvailabilityResult stackIn_4_0 = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1) {
            stackIn_4_0 = new EmailAvailabilityResult(param0);
            return stackIn_4_0;
          }
          stackIn_2_0 = (EmailAvailabilityResult) null;
          return stackIn_2_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_7_0 = var2;
          stackIn_7_1 = new StringBuilder().append("og.D(");
          if (param0 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',').append(param1).append(')').toString());
        }
    }

    abstract int pollRotation(byte param0);

    public static void clearNoticeTextReference(int param0) {
        field_b = null;
        if (param0 > -102) {
          MouseWheelInput.reverseLowBits(-26, (byte) 90, -68);
        }
    }

    final static void drawScrollingBackgroundClouds(int param0, int param1, int param2) {
        int var24 = 0;
        int var25 = 0;
        int var26 = 0;
        RuntimeException decompiledCaughtException = null;
        int var3_int = 0;
        RuntimeException var3 = null;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        int var14 = 0;
        int var15 = 0;
        int var16 = 0;
        int var17 = 0;
        int var18 = 0;
        int var19 = 0;
        int var20 = 0;
        int var21 = 0;
        int var22 = 0;
        int var23 = 0;
        int var27 = 0;
        var27 = TorChallenge.field_F ? 1 : 0;
        try {
          var3_int = 1024;
          var4 = 512;
          var5 = param0;
          var5 = var5 % var3_int;
          var5 = -var5 + var3_int;
          var6 = param1;
          var6 = var6 % var4;
          var7 = 0;
          var8 = 0;
          var9 = 0;
          var10 = 0;
          var11 = 0;
          var12 = 0;
          var17 = ResourceArchive.field_h[0].fullWidth;
          var18 = ResourceArchive.field_h[0].fullHeight;
          var20 = 0;
          var21 = 480;
          var22 = 32;
          if (param2 != -15516) {
            MouseWheelInput.reverseLowBits(-113, (byte) -23, -27);
          }
          var23 = 608;
          for (var24 = 0; 4 > var24; var24++) {
            if (var24 == 0) {
              var9 = var5;
              var12 = var4;
              var8 = -var6;
              var7 = -var5;
              var11 = var6;
              var10 = var3_int;
            } else {
              if (1 != var24) {
                if (var24 == 2) {
                  var8 = var4 - var6;
                  var9 = 0;
                  var11 = 0;
                  var7 = -var5 + var3_int;
                  var12 = var6;
                  var10 = var5;
                } else {
                  if (var24 == 3) {
                    var8 = -var6;
                    var9 = 0;
                    var12 = var4;
                    var11 = var6;
                    var10 = var5;
                    var7 = -var5 + var3_int;
                  }
                }
              } else {
                var12 = var6;
                var8 = -var6 + var4;
                var7 = -var5;
                var9 = var5;
                var10 = var3_int;
                var11 = 0;
              }
            }
            for (var25 = 0; var25 < IntrusiveNode.field_e; var25++) {
              if (RankingAndTowerRenderState.field_e[var25] != null) {
                for (var26 = 0; RankingAndTowerRenderState.field_e[var25].length > var26; var26++) {
                  var15 = RankingAndTowerRenderState.field_e[var25][var26][1];
                  var13 = RankingAndTowerRenderState.field_e[var25][var26][0];
                  var16 = var18 + var15;
                  var14 = var17 + var13;
                  if (var16 >= var11 &&
                    var15 < var12 &&
                    var9 <= var14 &&
                    var13 < var10) {
                    var16 = var16 + var8;
                    var14 = var14 + var7;
                    var15 = var15 + var8;
                    var13 = var13 + var7;
                    if (var16 >= var20 &&
                      var21 > var15 && (var13 < var22 ||
                      var23 <= var14)) {
                      var19 = RankingAndTowerRenderState.field_e[var25][var26][2];
                      ResourceArchive.field_h[var19].drawTransparent(var13, var15);
                    }
                  }
                }
              }
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var3), "og.G(" + param0 + ',' + param1 + ',' + param2 + ')');
        }
    }

    static {
        field_b = "Fullscreen";
    }
}
