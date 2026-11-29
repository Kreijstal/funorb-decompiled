/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AnimatedStoryPanel {
    private boolean field_c;
    private int field_d;
    static String field_m;
    private RgbSprite field_f;
    static int[] field_j;
    private int field_g;
    static int field_i;
    private String[][] field_n;
    private int field_h;
    private int field_e;
    private int[][] field_k;
    private int field_a;
    private int[][] field_b;
    static boolean field_l;

    private final void advanceStoryStage(int param0) {
        int var2;
        var2 = 1 + this.field_h;
        if (param0 != 170) {
          return;
        }
        if (15 == var2) {
          var2 = 0;
          if (Confined.field_J &&
            var2 == 104) {
            var2 = 100;
          }
        } else {
          if (var2 == 104) {
            var2 = 100;
          }
        }
        this.setStoryStage(-127, var2);
    }

    private final void setStoryStage(int param0, int param1) {
        int var4;
        int var5;
        String[] var6;
        String[] var7;
        String[] var8;
        String[] var9;
        String[] var10;
        String[] var11;
        String[] var12;
        String[] var13;
        String[] var14;
        String var15;
        String[] var16;
        String var17;
        String[] var18;
        String[] var19;
        String[] var20;
        String[] var21;
        String[] var22;
        String[] var23;
        String[] var24;
        var5 = Confined.field_J ? 1 : 0;
        this.field_h = param1;
        if (param0 >= -125) {
          AnimatedStoryPanel.clearStaticReferences((byte) -52);
        }
        boolean decompiledFrameRemainder0 = true;
        if (param1 != 0) {
          if (1 != param1) {
            if (2 != param1) {
              if (param1 == 3) {
                var6 = SkeletalAnimationRig.splitOnCharacter(0, '#', SoundCache.field_h);
                this.layoutTimedTextColumn(240, var6[4], 632, var6[5], ". . . " + var6[3], 0, -116);
                this.layoutTimedTextColumn(0, var6[1], 8, var6[2] + " . . .", var6[0], 1, -83);
                this.configureStoryIllustration(396, 550, new RgbSprite(64, 64), 0, 278);
                decompiledFrameRemainder0 = (var5 != 0);
              }
              if (decompiledFrameRemainder0) {
                if (param1 == 4) {
                  var7 = SkeletalAnimationRig.splitOnCharacter(0, '#', DampedProjectile.field_W);
                  this.layoutPairedStoryTextColumns(0, var7[2], var7[4], 4, (String) null, 0, var7[0] + " . . . ", 0, var7[3] + " . . . . . . . . . ", true, var7[1], 80, 50, 320, 0);
                  this.configureStoryIllustration(376, 600, new RgbSprite(104, 104), 0, 536);
                  decompiledFrameRemainder0 = (var5 != 0);
                }
                if (decompiledFrameRemainder0) {
                  if (param1 != 5) {
                    if (param1 == 6) {
                      var8 = SkeletalAnimationRig.splitOnCharacter(0, '#', DefaultTextWidgetRenderer.field_t);
                      this.layoutTimedTextColumn(20, PlayerShip.field_Ib, 176, (String) null, (String) null, 0, -82);
                      this.layoutTimedTextColumn(50, var8[1], 256, var8[2], var8[0], 1, -100);
                      this.configureStoryIllustration(396, 700, new RgbSprite(64, 64), 0, 184);
                      decompiledFrameRemainder0 = (var5 != 0);
                    }
                    if (decompiledFrameRemainder0) {
                      if (param1 == 7) {
                        var9 = SkeletalAnimationRig.splitOnCharacter(0, '#', StartupAndHudText.field_b);
                        this.layoutTimedTextColumn(20, var9[1], 284, var9[2], var9[0], 0, -110);
                        this.layoutTimedTextColumn(220, var9[4], 356, var9[5], var9[3], 1, -124);
                        this.configureStoryIllustration(384, 500, new RgbSprite(24, 88), 0, 292);
                        decompiledFrameRemainder0 = (var5 != 0);
                      }
                      if (decompiledFrameRemainder0) {
                        if (param1 != 8) {
                          if (param1 == 9) {
                            var10 = SkeletalAnimationRig.splitOnCharacter(0, '#', ArchiveNameHashAndStartupState.field_h);
                            this.layoutTimedTextColumn(20, EmailLoginCredentials.field_i, 162, (String) null, (String) null, 0, -90);
                            this.layoutTimedTextColumn(65, var10[1], 242, var10[2], var10[0], 1, -91);
                            this.configureStoryIllustration(396, 550, this.field_f, 0, 170);
                            decompiledFrameRemainder0 = (var5 != 0);
                          }
                          if (decompiledFrameRemainder0) {
                            if (param1 == 10) {
                              var11 = SkeletalAnimationRig.splitOnCharacter(0, '#', DialWidgetRenderer.field_e);
                              this.layoutTimedTextColumn(20, var11[1], 300, var11[2], var11[0], 0, -90);
                              this.layoutTimedTextColumn(160, var11[4], 340, var11[5], var11[3], 1, -94);
                              this.configureStoryIllustration(384, 500, new RgbSprite(24, 88), 0, 308);
                              decompiledFrameRemainder0 = (var5 != 0);
                            }
                            if (decompiledFrameRemainder0) {
                              if (param1 == 11) {
                                var12 = SkeletalAnimationRig.splitOnCharacter(0, '#', RememberedLoginMethod.field_b);
                                this.layoutTimedTextColumn(60, var12[1], 416, var12[2], var12[0], 0, -113);
                                this.layoutTimedTextColumn(20, BrowserRedirectPacketReader.field_a, 496, (String) null, (String) null, 1, -111);
                                this.configureStoryIllustration(396, 500, new RgbSprite(64, 64), 0, 424);
                                decompiledFrameRemainder0 = (var5 != 0);
                              }
                              if (decompiledFrameRemainder0) {
                                if (param1 == 12) {
                                  var13 = SkeletalAnimationRig.splitOnCharacter(0, '#', TextLayout.field_e);
                                  this.layoutTimedTextColumn(20, var13[1], 122, (String) null, var13[0], 0, -127);
                                  this.layoutTimedTextColumn(80, var13[3], 202, var13[4], var13[2], 1, -100);
                                  this.configureStoryIllustration(396, 1050, this.field_f, 0, 130);
                                  decompiledFrameRemainder0 = (var5 != 0);
                                }
                                if (decompiledFrameRemainder0) {
                                  if (param1 != 13) {
                                    if (param1 == 14) {
                                      var14 = SkeletalAnimationRig.splitOnCharacter(0, '#', AwtRasterBuffer.field_i);
                                      this.layoutPairedStoryTextColumns(25, var14[0], (String) null, 4, var14[1], 0, (String) null, 0, (String) null, false, (String) null, 0, 0, 320, 0);
                                      this.configureStoryIllustration(0, 1500, (RgbSprite) null, 0, 0);
                                      decompiledFrameRemainder0 = (var5 != 0);
                                    }
                                    if (decompiledFrameRemainder0) {
                                      if (param1 == 100) {
                                        var15 = IntrusiveNode.field_b;
                                        this.layoutTimedTextColumn(0, (String) null, 0, (String) null, (String) null, 0, -90);
                                        this.layoutTimedTextColumn(0, var15, -TunnelCamera.field_I.stringWidth(var15) + 640 >> 1, (String) null, (String) null, 1, -112);
                                        this.configureStoryIllustration(0, 1000, (RgbSprite) null, 0, 0);
                                        decompiledFrameRemainder0 = (var5 != 0);
                                      }
                                      if (decompiledFrameRemainder0) {
                                        if (101 != param1) {
                                          if (param1 == 102) {
                                            var16 = SkeletalAnimationRig.splitOnCharacter(0, '#', ModalDialog.field_S);
                                            this.layoutStoryTextAroundCenter(var16[2], 0, 320, 0, var16[0], var16[1]);
                                            this.configureStoryIllustration(0, 700, (RgbSprite) null, 0, 0);
                                            decompiledFrameRemainder0 = (var5 != 0);
                                          }
                                          if ((decompiledFrameRemainder0) &&
                                            (decompiledFrameRemainder0 = (param1 == 103))) {
                                            var17 = DialWidgetRenderer.field_f;
                                            var4 = -TunnelCamera.field_I.stringWidth(var17) + 640 >> 1;
                                            this.layoutTimedTextColumn(0, (String) null, 0, (String) null, (String) null, 0, -115);
                                            this.layoutTimedTextColumn(0, var17, var4, (String) null, (String) null, 1, -123);
                                            this.configureStoryIllustration(0, 1500, (RgbSprite) null, 0, 0);
                                            decompiledFrameRemainder0 = (var5 != 0);
                                          }
                                        }
                                        if (decompiledFrameRemainder0) {
                                          var18 = SkeletalAnimationRig.splitOnCharacter(0, '#', StatefulWidgetStyle.field_z);
                                          this.layoutPairedStoryTextColumns(50, var18[0], (String) null, 4, var18[1], 0, (String) null, 0, (String) null, false, (String) null, 0, 0, 320, 0);
                                          this.configureStoryIllustration(0, 500, (RgbSprite) null, 0, 0);
                                          decompiledFrameRemainder0 = (var5 != 0);
                                        }
                                      }
                                    }
                                  }
                                  if (decompiledFrameRemainder0) {
                                    var19 = SkeletalAnimationRig.splitOnCharacter(0, '#', KeyboardIdleAndMenuResources.field_b);
                                    this.layoutTimedTextColumn(var19[0].length() * 3 / 2, var19[1], 8 + TunnelCamera.field_I.stringWidth(var19[1]), (String) null, (String) null, 0, -79);
                                    this.layoutTimedTextColumn(0, (String) null, 8, var19[2], var19[0], 1, -94);
                                    this.configureStoryIllustration(0, 700, (RgbSprite) null, 0, 0);
                                    decompiledFrameRemainder0 = (var5 != 0);
                                  }
                                }
                              }
                            }
                          }
                        }
                        if (decompiledFrameRemainder0) {
                          var20 = SkeletalAnimationRig.splitOnCharacter(0, '#', VertexNormalAccumulator.field_e);
                          this.layoutTimedTextColumn(60, var20[1], 398, var20[2], var20[0], 0, -86);
                          this.layoutTimedTextColumn(20, SocketArchiveNetworkClient.field_s, 478, (String) null, (String) null, 1, -76);
                          this.configureStoryIllustration(396, 500, new RgbSprite(64, 64), 0, 406);
                          decompiledFrameRemainder0 = (var5 != 0);
                        }
                      }
                    }
                  }
                  if (decompiledFrameRemainder0) {
                    var21 = SkeletalAnimationRig.splitOnCharacter(0, '#', AccountRegistrationPanel.field_L);
                    this.layoutTimedTextColumn(0, (String) null, 0, (String) null, (String) null, 0, -105);
                    this.layoutCenteredStoryTextColumn(0, 320, var21[2], (byte) -97, var21[1], 1, var21[0]);
                    this.configureStoryIllustration(0, 1000, (RgbSprite) null, 0, 0);
                  }
                }
              }
            }
            if ((decompiledFrameRemainder0) &&
              (2 == param1 ||
              var5 != 0)) {
              var22 = SkeletalAnimationRig.splitOnCharacter(0, '#', Bzip2State.field_j);
              this.layoutStoryTextAroundCenter(var22[2], 0, 320, 0, var22[0], var22[1]);
              this.configureStoryIllustration(0, 400, (RgbSprite) null, 0, 0);
              if (var5 != 0) {
                var23 = SkeletalAnimationRig.splitOnCharacter(0, '#', ImageProducerRasterBuffer.field_k);
                this.layoutTimedTextColumn(var23[0].length() * 3 / 2, var23[1], 8 + TunnelCamera.field_I.stringWidth(var23[1]), (String) null, (String) null, 0, -87);
                this.layoutTimedTextColumn(0, (String) null, 8, var23[2], var23[0], 1, -126);
                this.configureStoryIllustration(376, 400, new RgbSprite(220, 104), 0, 420);
                var24 = SkeletalAnimationRig.splitOnCharacter(0, '#', PcmOutputWorker.field_e);
                this.layoutTimedTextColumn(180, (String) null, 632, var24[0], (String) null, 0, -116);
                this.layoutTimedTextColumn(0, var24[1], 8, (String) null, (String) null, 1, -79);
                this.configureStoryIllustration(0, 400, (RgbSprite) null, 0, 0);
              }
            }
          } else {
            var23 = SkeletalAnimationRig.splitOnCharacter(0, '#', ImageProducerRasterBuffer.field_k);
            this.layoutTimedTextColumn(var23[0].length() * 3 / 2, var23[1], 8 + TunnelCamera.field_I.stringWidth(var23[1]), (String) null, (String) null, 0, -87);
            this.layoutTimedTextColumn(0, (String) null, 8, var23[2], var23[0], 1, -126);
            this.configureStoryIllustration(376, 400, new RgbSprite(220, 104), 0, 420);
            if (var5 != 0) {
              var24 = SkeletalAnimationRig.splitOnCharacter(0, '#', PcmOutputWorker.field_e);
              this.layoutTimedTextColumn(180, (String) null, 632, var24[0], (String) null, 0, -116);
              this.layoutTimedTextColumn(0, var24[1], 8, (String) null, (String) null, 1, -79);
              this.configureStoryIllustration(0, 400, (RgbSprite) null, 0, 0);
            }
          }
        } else {
          var24 = SkeletalAnimationRig.splitOnCharacter(0, '#', PcmOutputWorker.field_e);
          this.layoutTimedTextColumn(180, (String) null, 632, var24[0], (String) null, 0, -116);
          this.layoutTimedTextColumn(0, var24[1], 8, (String) null, (String) null, 1, -79);
          this.configureStoryIllustration(0, 400, (RgbSprite) null, 0, 0);
        }

    }

    private final void layoutTimedTextColumn(int param0, String param1, int param2, String param3, String param4, int param5, int param6) {
        int[] dupTemp$0 = null;
        int[] arrayValue$1 = null;
        int[] arrayValue$2 = null;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var8 = null;
        try {
          this.field_n[param5][0] = param4;
          this.field_n[param5][1] = param1;
          this.field_n[param5][2] = param3;
          dupTemp$0 = this.field_k[param5];
          arrayValue$1 = this.field_k[param5];
          arrayValue$2 = this.field_k[param5];
          dupTemp$0[2] = param2;
          arrayValue$2[1] = param2;
          arrayValue$1[0] = param2;
          if (param6 >= -75) {
            field_l = false;
          }
          this.field_b[param5][0] = param0;
          if (param4 != null) {
            param0 = param0 + 3 * (1 + param4.length());
          }
          this.field_b[param5][1] = param0;
          if (param1 != null) {
            param0 = param0 + 3 * (param1.length() + 1);
          }
          this.field_b[param5][2] = param0;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var8 = decompiledCaughtException;
          stackIn_10_0 = var8;
          stackIn_10_1 = new StringBuilder().append("eg.I(").append(param0).append(',');
          if (param1 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          stackIn_13_1 = ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          stackIn_16_1 = ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',');
          if (param4 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(',').append(param5).append(',').append(param6).append(')').toString());
        }
    }

    private final void configureStoryIllustration(int param0, int param1, RgbSprite param2, int param3, int param4) {
        try {
          this.field_e = param1;
          this.field_d = param4;
          this.field_f = param2;
          this.field_g = param0;
          this.field_a = param3;
        } catch (RuntimeException runtimeException) {
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) runtimeException), "eg.K(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ',' + param3 + ',' + param4 + ')');
        }
    }

    private final void layoutStoryTextAroundCenter(String param0, int param1, int param2, int param3, String param4, String param5) {
        int[] dupTemp$0 = null;
        int[] arrayValue$1 = null;
        int stackIn_3_0 = 0;
        int stackIn_3_1 = 0;
        RuntimeException stackIn_18_0 = null;
        StringBuilder stackIn_18_1 = null;
        String stackIn_19_2 = null;
        StringBuilder stackIn_21_1 = null;
        String stackIn_22_2 = null;
        StringBuilder stackIn_24_1 = null;
        String stackIn_25_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var7_int = 0;
        RuntimeException var7 = null;
        String var8 = null;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        String var13 = null;
        String var14 = null;
        int var15 = 0;
        var15 = Confined.field_J ? 1 : 0;
        try {
          var7_int = param3;
          scanLoop1: while (true) {
            stackIn_3_0 = var7_int;
            stackIn_3_1 = 3;
            if (stackIn_3_0 < stackIn_3_1) {
              var8 = param4;
              param4 = param5;
              param5 = param0;
              var9 = TunnelCamera.field_I.stringWidth(var8);
              var10 = 0;
              var11 = 0;
              if (var15 != 0) {
                return;
              }
              var12 = var8.length();
              while (var11 < var12) {
                stackIn_3_0 = ~var10;
                stackIn_3_1 = -1;
                if (stackIn_3_0 <= stackIn_3_1) {
                  var12--;
                  var10 = var10 - TunnelCamera.field_I.charWidth(var8.charAt(var12));
                  continue;
                }
                var10 = var10 + TunnelCamera.field_I.charWidth(var8.charAt(var11));
                var11++;
              }
              var13 = var8.substring(0, var11);
              var14 = var8.substring(var12);
              this.field_n[0][var7_int] = var13;
              this.field_n[1][var7_int] = var14;
              this.field_k[0][var7_int] = TunnelCamera.field_I.stringWidth(var13) + param2 - var9 / 2;
              this.field_k[1][var7_int] = -TunnelCamera.field_I.stringWidth(var14) + (-(var9 / 2) + param2) + var9;
              dupTemp$0 = this.field_b[1];
              arrayValue$1 = this.field_b[0];
              dupTemp$0[var7_int] = param1;
              arrayValue$1[var7_int] = param1;
              if (var13.length() > var14.length()) {
                param1 = param1 + 3 * var13.length();
              } else {
                param1 = param1 + var14.length() * 3;
              }
              param1 += 3;
              var7_int++;
              continue scanLoop1;
            }
            break;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7 = decompiledCaughtException;
          stackIn_18_0 = var7;
          stackIn_18_1 = new StringBuilder().append("eg.G(");
          if (param0 == null) {
            stackIn_19_2 = "null";
          } else {
            stackIn_19_2 = "{...}";
          }
          stackIn_21_1 = ((StringBuilder) (Object) stackIn_18_1).append(stackIn_19_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_22_2 = "null";
          } else {
            stackIn_22_2 = "{...}";
          }
          stackIn_24_1 = ((StringBuilder) (Object) stackIn_21_1).append(stackIn_22_2).append(',');
          if (param5 == null) {
            stackIn_25_2 = "null";
          } else {
            stackIn_25_2 = "{...}";
          }
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) stackIn_18_0), ((StringBuilder) (Object) stackIn_24_1).append(stackIn_25_2).append(')').toString());
        }
    }

    final void drawStoryPanel(byte param0) {
        int stackIn_4_0 = 0;
        int stackIn_4_1 = 0;
        int stackIn_13_0 = 0;
        int stackIn_13_1 = 0;
        int stackIn_27_0 = 0;
        int stackIn_48_0 = 0;
        int stackIn_48_1 = 0;
        Object stackIn_51_0 = null;
        int stackIn_72_0 = 0;
        int stackIn_72_1 = 0;
        String stackIn_94_0 = null;
        int stackIn_97_0 = 0;
        int var2 = 0;
        int var3 = 0;
        int var4 = 0;
        String var5_ref_String = null;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        int var14 = 0;
        int var15 = 0;
        int var16 = 0;
        int var17 = 0;
        String var18 = null;
        String var19 = null;
        String var20 = null;
        String var21 = null;
        String var5_ref_StringLifetime1;
        String var20Lifetime1;
        int stackIn_13_0Lifetime1;
        int stackIn_13_1Lifetime1;
        int stackIn_27_0Lifetime1;
        int stackIn_48_0Lifetime1;
        int stackIn_48_1Lifetime1;
        int var4Lifetime1;
        int var5Lifetime1;
        int var6Lifetime1;
        int var7Lifetime1;
        int var8Lifetime1;
        int var9Lifetime1;
        int var11Lifetime1;
        int var12Lifetime1;
        int var13Lifetime1;
        int var14Lifetime1;
        int var15Lifetime1;
        int var16Lifetime1;
        int var4Lifetime1Lifetime1;
        var17 = Confined.field_J ? 1 : 0;
        this.renderStoryIllustration(983);
        var2 = SoftwareRasterizer.field_b;
        SoftwareRasterizer.field_b = 376;
        if (param0 < 118) {
          this.layoutStoryTextAroundCenter((String) null, 60, 120, -123, (String) null, (String) null);
        }
        var3 = this.getStoryTextOffset(-1, 0);
        var4 = 0;
        scanLoop1: while (true) {
          stackIn_4_0 = -4;
          stackIn_4_1 = ~var4;
          scanLoop2: while (true) {
            if (stackIn_4_0 < stackIn_4_1) {
              var18 = this.field_n[0][var4];
              stackIn_94_0 = var18;
              if (var17 != 0) {
                while (true) {
                  var20 = stackIn_94_0;
                  var5_ref_String = var20;
                  stackIn_51_0 = null;
                  break scanLoop2;
                }
              }
              if (stackIn_94_0 != null) {
                var6 = -this.field_b[0][var4] + this.field_a;
                var7 = var3 + 402 + 34 * var4;
                var8 = this.field_k[0][var4];
                var9 = (var6 - 20 + 3) / 3;
                if (var9 < 0) {
                  var9 = 0;
                }
                if (var18.length() < var9) {
                  var9 = var18.length();
                }
                var19 = var18.substring(var18.length() - var9);
                var8 = var8 - TunnelCamera.field_I.stringWidth(var19);
                TunnelCamera.field_I.drawString(var19, var8, var7, 16777215, -1);
                var6 = var6 - 3 * var9;
                var11 = var9;
                while (true) {
                  stackIn_13_0 = var18.length();
                  stackIn_13_1 = var11;
                  if (stackIn_13_0 <= stackIn_13_1) {
                    break;
                  }
                  stackIn_4_0 = ~var6;
                  stackIn_4_1 = -1;
                  if (var17 != 0) {
                    continue scanLoop2;
                  }
                  if (stackIn_4_0 >= stackIn_4_1) {
                    break;
                  }
                  var12 = 40 * (-var6 + 19);
                  var13 = var18.charAt(-var11 - 1 + var18.length());
                  var8 = var8 - TunnelCamera.field_I.charWidth((char) var13);
                  var6 -= 3;
                  var14 = 0;
                  while (var14 < 64) {
                    var15 = var14 * 5;
                    var16 = 64 - var14;
                    stackIn_13_0Lifetime1 = -1;
                    stackIn_13_1Lifetime1 = ~var14;
                    if (stackIn_13_0Lifetime1 == stackIn_13_1Lifetime1) {
                      var16 = 128;
                    }
                    TunnelCamera.field_I.drawCharacterAlpha((char) var13, -var15 - var12 + var8, var7, 16777215, var16);
                    var14++;
                  }
                  var11++;
                }
              }
              var4++;
              if (var17 == 0) {
                continue scanLoop1;
              }
            }
            var3 = this.getStoryTextOffset(-1, 1);
            var4 = 0;
            while (true) {
              stackIn_27_0 = -4;
              if (stackIn_27_0 >= ~var4) {
                break;
              }
              var20Lifetime1 = this.field_n[1][var4];
              var5_ref_StringLifetime1 = var20Lifetime1;
              stackIn_51_0 = null;
              if (var17 != 0) {
                break scanLoop2;
              }
              if (stackIn_51_0 != var20Lifetime1 ||
                var17 != 0) {
                var6Lifetime1 = this.field_a - this.field_b[1][var4];
                var7Lifetime1 = var3 + 402 + var4 * 34;
                var8Lifetime1 = this.field_k[1][var4];
                var9Lifetime1 = (var6Lifetime1 - 20 + 3) / 3;
                if (0 > var9Lifetime1) {
                  var9Lifetime1 = 0;
                }
                if (var20Lifetime1.length() < var9Lifetime1) {
                  var9Lifetime1 = var20Lifetime1.length();
                }
                var21 = var20Lifetime1.substring(0, var9Lifetime1);
                TunnelCamera.field_I.drawString(var21, var8Lifetime1, var7Lifetime1, 16777215, -1);
                var8Lifetime1 = var8Lifetime1 + TunnelCamera.field_I.stringWidth(var21);
                var6Lifetime1 = var6Lifetime1 - 3 * var9Lifetime1;
                var11Lifetime1 = var9Lifetime1;
                while (!(var11Lifetime1 >= var20Lifetime1.length())) {
                  stackIn_27_0Lifetime1 = var6Lifetime1;
                  if (stackIn_27_0Lifetime1 <= 0) {
                    break;
                  }
                  var12Lifetime1 = (-var6Lifetime1 + 19) * 40;
                  var13Lifetime1 = var20Lifetime1.charAt(var11Lifetime1);
                  var14Lifetime1 = 0;
                  while (var14Lifetime1 < 64) {
                    var15Lifetime1 = 5 * var14Lifetime1;
                    var16Lifetime1 = -var14Lifetime1 + 64;
                    stackIn_48_0 = ~var14Lifetime1;
                    stackIn_48_1 = -1;
                    if (stackIn_48_0 == stackIn_48_1) {
                      var16Lifetime1 = 128;
                    }
                    TunnelCamera.field_I.drawCharacterAlpha((char) var13Lifetime1, var8Lifetime1 + var12Lifetime1 + var15Lifetime1, var7Lifetime1, 16777215, var16Lifetime1);
                    var14Lifetime1++;
                  }
                  var6Lifetime1 -= 3;
                  stackIn_48_0Lifetime1 = var8Lifetime1;
                  stackIn_48_1Lifetime1 = TunnelCamera.field_I.charWidth((char) var13Lifetime1);
                  var8Lifetime1 = stackIn_48_0Lifetime1 + stackIn_48_1Lifetime1;
                  var11Lifetime1++;
                }
              }
              var4++;
            }
            AnimatedStoryPanel.tintStoryPanelPixels(0, 240640, SoftwareRasterizer.field_h, this.field_h);
            stackIn_51_0 = null;
            break;
          }
          break;
        }
        boolean decompiledFrameRemainder0 = true;
        if (stackIn_51_0 != this.field_f) {
          if (this.field_a < 30) {
            var4Lifetime1 = this.field_f.field_w * ((1 + this.field_a) * (1 + this.field_a)) / 961;
            var5 = 34 * this.field_f.field_u / (this.field_a + 4);
            this.field_f.drawScaled((this.field_f.field_u - var5 >> 1) + this.field_d, (this.field_f.field_w - var4Lifetime1 >> 1) + this.field_g, var5, var4Lifetime1);
            decompiledFrameRemainder0 = (var17 != 0);
          }
          if (decompiledFrameRemainder0) {
            if (this.field_e - this.field_a >= 30) {
              this.field_f.draw(this.field_d, this.field_g);
              if (var17 != 0) {
                var4Lifetime1Lifetime1 = this.field_f.field_w * 34 / (this.field_e + (-this.field_a + 4));
                var5Lifetime1 = this.field_f.field_u * (1 + (-this.field_a + this.field_e)) * (-this.field_a + (this.field_e + 1)) / 961;
                this.field_f.drawScaled(this.field_d + (this.field_f.field_u - var5Lifetime1 >> 1), this.field_g + (-var4Lifetime1Lifetime1 + this.field_f.field_w >> 1), var5Lifetime1, var4Lifetime1Lifetime1);
              }
            } else {
              var4Lifetime1Lifetime1 = this.field_f.field_w * 34 / (this.field_e + (-this.field_a + 4));
              var5Lifetime1 = this.field_f.field_u * (1 + (-this.field_a + this.field_e)) * (-this.field_a + (this.field_e + 1)) / 961;
              this.field_f.drawScaled(this.field_d + (this.field_f.field_u - var5Lifetime1 >> 1), this.field_g + (-var4Lifetime1Lifetime1 + this.field_f.field_w >> 1), var5Lifetime1, var4Lifetime1Lifetime1);
            }
          }
        }
        SoftwareRasterizer.field_b = var2;
        return;
    }

    private final int getStoryTextOffset(int param0, int param1) {
        int var3;
        int var4;
        int var5;
        int stackIn_11_0 = 0;
        var3 = 0;
        if (this.field_h == 12 &&
          param1 == 0) {
          var3 = 17;
        }
        boolean decompiledFrameRemainder0 = true;
        if (30 > this.field_e - this.field_a) {
          var3 = var3 + (-this.field_a + this.field_e - 30) * 4;
          decompiledFrameRemainder0 = !(!Confined.field_J);
        }
        if ((decompiledFrameRemainder0) && (6 == this.field_h ||
          this.field_h == 12)) {
          stackIn_11_0 = (this.field_h != 12) ? 350 : 500;
          var4 = stackIn_11_0;
          if (1 == param1) {
            var5 = -this.field_a + var4;
            if (var5 >= 0 &&
              var5 < 30) {
              var3 = var3 + (-120 + (-this.field_a + var4) * 4);
            }
          }
        }
        if (param0 != -1) {
          this.configureStoryIllustration(31, -68, (RgbSprite) null, -39, -88);
        }
        return var3;
    }

    public static void clearStaticReferences(byte param0) {
        field_j = null;
        int var1 = 110 % ((param0 - 14) / 46);
        field_m = null;
    }

    private final void applyTimedStoryEvents(int param0) {
        String[] var2;
        int var3;
        String[] var4;
        String[] var5;
        String[] var2Lifetime1;
        boolean decompiledFrameRemainder0 = true;
        var3 = Confined.field_J ? 1 : 0;
        if ((4 == this.field_h) &&
          (decompiledFrameRemainder0 = (this.field_a == 270))) {
          this.field_d = 0;
          decompiledFrameRemainder0 = (var3 != 0);
        }
        if (decompiledFrameRemainder0) {
          if ((this.field_h == 6) &&
            (decompiledFrameRemainder0 = (this.field_a == 350))) {
            var4 = SkeletalAnimationRig.splitOnCharacter(0, '#', HudAndOverlayLayoutResources.field_a);
            var2 = var4;
            this.layoutTimedTextColumn(350, var4[1], 256, var4[2], var4[0], 1, -90);
            decompiledFrameRemainder0 = (var3 != 0);
          }
          if (decompiledFrameRemainder0) {
            if ((7 == this.field_h) &&
              (decompiledFrameRemainder0 = (this.field_a == 239))) {
              this.field_f = new RgbSprite(56, 88);
              decompiledFrameRemainder0 = (var3 != 0);
            }
            if (decompiledFrameRemainder0) {
              if (this.field_h == 12) {
                if (this.field_a == 500) {
                  var5 = SkeletalAnimationRig.splitOnCharacter(0, '#', CachedArchiveSource.field_E);
                  var2Lifetime1 = var5;
                  this.layoutTimedTextColumn(500, var5[1], 202, var5[2], var5[0], 1, -92);
                  if ((var3 != 0) && (103 == this.field_h &&
                    300 == this.field_a &&
                    !this.field_c)) {
                    this.field_c = true;
                    KeyboardInput.field_f = 0;
                    DelayedServerPacket.field_u = BufferedSocket.field_l;
                  }
                }
              } else {
                if (103 == this.field_h &&
                  300 == this.field_a &&
                  !this.field_c) {
                  this.field_c = true;
                  KeyboardInput.field_f = 0;
                  DelayedServerPacket.field_u = BufferedSocket.field_l;
                }
              }
            }
          }
        }
        if (param0 <= 0) {
          this.drawStoryPanel((byte) -3);
        }
    }

    private final void renderStoryIllustration(int param0) {
        int stackIn_22_0 = 0;
        int stackIn_22_1 = 0;
        int stackIn_43_0 = 0;
        int stackIn_68_0 = 0;
        int stackIn_98_0 = 0;
        int stackIn_98_1 = 0;
        int[] var2 = null;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int[] var9_ref_int__ = null;
        int var9_int = 0;
        double var9 = 0.0;
        int var10 = 0;
        int var11_int = 0;
        double var11 = 0.0;
        double var12_double = 0.0;
        int var12 = 0;
        int var13_int = 0;
        double var13 = 0.0;
        double var14_double = 0.0;
        int var14 = 0;
        RgbSprite var15_ref_nf = null;
        double var15 = 0.0;
        double var16_double = 0.0;
        int var16 = 0;
        int var17_int = 0;
        double var17 = 0.0;
        int[] var18_ref_int__ = null;
        int var18 = 0;
        int var19_int = 0;
        double var19 = 0.0;
        int var20 = 0;
        int var21 = 0;
        int var22 = 0;
        int var23 = 0;
        int var24 = 0;
        int var25 = 0;
        int var26_int = 0;
        double var26 = 0.0;
        int var27_int = 0;
        double var27 = 0.0;
        int var28_int = 0;
        double var28 = 0.0;
        double var30 = 0.0;
        double var32 = 0.0;
        RgbSprite var34 = null;
        int var35 = 0;
        int[] var36 = null;
        Object var37 = null;
        Object var38 = null;
        int[] var39 = null;
        SoftwareModelMesh var40 = null;
        SoftwareModelMesh var41 = null;
        int var9_intLifetime1;
        int var13_intLifetime1;
        double var13Lifetime1;
        int var14Lifetime1;
        int var19_intLifetime1;
        int var20Lifetime1;
        int var21Lifetime1;
        int var21Lifetime2;
        int var22Lifetime1;
        int var23Lifetime1;
        int var24Lifetime1;
        int var24Lifetime2;
        int var24Lifetime3;
        int var25Lifetime1;
        int var25Lifetime2;
        int var26_intLifetime1;
        int var9_intLifetime2;
        int var9_intLifetime3;
        int var20Lifetime2;
        int var21Lifetime3;
        var38 = null;
        var37 = null;
        var35 = Confined.field_J ? 1 : 0;
        if (null == this.field_f) {
          return;
        }
        var6 = SoftwareRasterizer.field_i;
        var36 = SoftwareRasterizer.field_h;
        var2 = var36;
        if (param0 != 983) {
          this.layoutTimedTextColumn(2, (String) null, -122, (String) null, (String) null, -111, -17);
        }
        boolean decompiledFrameCompleted0 = true;
        boolean decompiledFrameRemainder1 = true;
        var3 = SoftwareRasterizer.field_g;
        var4 = SoftwareRasterizer.field_l;
        var7 = SoftwareRasterizer.field_b;
        var5 = SoftwareRasterizer.field_c;
        SoftwareRasterizer.field_g = this.field_f.field_u;
        var8 = SoftwareRasterizer.field_j;
        SoftwareRasterizer.field_h = this.field_f.field_z;
        SoftwareRasterizer.field_l = this.field_f.field_w;
        SoftwareRasterizer.resetClip();
        TriangleRasterizer.useRasterClip();
        if (this.field_h != 1) {
          if (this.field_h != 3) {
            if (4 == this.field_h) {
              SoftwareRasterizer.clearRaster();
              var9_ref_int__ = new int[]{0, 0, 0, 65536, 0, 0, 0, 65536, 0, 0, 0, 65536};
              boolean decompiledSharedTail0 = !(this.field_a < 170);
              if (!decompiledSharedTail0) {
                var10 = -(this.field_a * 70) + 15000;
                var11_int = -(-this.field_a + 170) * (-this.field_a + 170) / 14;
                var12_double = -((double)this.field_a * 0.011549972991138946) + 1.5707963267948966;
                var14_double = Math.sin(var12_double);
                var16_double = Math.cos(var12_double);
                var18_ref_int__ = new int[]{0, var11_int, var10, -65536, 0, 0, 0, (int)(65536.0 * var16_double), -(int)(var14_double * 65536.0), 0, (int)(var14_double * 65536.0), (int)(-65536.0 * var16_double)};
                var40 = (SoftwareModelMesh) (IsaacRandom.field_d.createModelWithLightTransform(96, 1365, 0, 0, -256, var18_ref_int__));
                var40.projectAndDrawWithTransforms(var9_ref_int__, var18_ref_int__);
                decompiledSharedTail0 = (var35 != 0);
              }
              if (decompiledSharedTail0) {
                var10 = (-170 + this.field_a) / 4;
                if (ClusterMine.field_db.length > var10) {
                  ClusterMine.field_db[var10].drawScaledAdditive(0, 0, 104, 104, 256);
                }
              }
              var10 = 0;
              while (true) {
                if (var10 < 5) {
                  var11_int = 170 - var10 * 5;
                  var12 = 50 - 40 * var10;
                  var13_int = -(70 * var11_int) + 15000;
                  var14 = (-var11_int + 170) * -(170 - var11_int) / 14;
                  stackIn_22_0 = ~var11_int;
                  stackIn_22_1 = ~this.field_a;
                  if (var35 == 0) {
                    boolean decompiledFrameRemainder0 = true;
                    if (stackIn_22_0 < stackIn_22_1) {
                      var15_ref_nf = DraggableWidgetContainer.field_O[this.field_a >> 2 & 3];
                      var20 = -(var10 * 20) + 45;
                      var16 = var12 + var20 * (var11_int - this.field_a);
                      var21 = 40 - var10 * 5;
                      var17_int = (var11_int - this.field_a) * var21 + var14;
                      var19_int = 35;
                      var18 = -((-this.field_a + var11_int) * 70) + var13_int;
                    } else {
                      var20 = this.field_a - var11_int;
                      decompiledFrameRemainder0 = !(ClusterMine.field_db.length <= var20);
                      if (decompiledFrameRemainder0) {
                        var18 = var13_int;
                        var15_ref_nf = ClusterMine.field_db[var20];
                        var19_int = 80;
                        var16 = var12;
                        var17_int = var14;
                      }
                    }
                    if (decompiledFrameRemainder0) {
                      var20Lifetime2 = var16 - var9_ref_int__[0];
                      var21Lifetime3 = -var9_ref_int__[1] + var17_int;
                      var22 = var18 - var9_ref_int__[2];
                      var23 = var9_ref_int__[5] * var22 + (var20Lifetime2 * var9_ref_int__[3] + var9_ref_int__[4] * var21Lifetime3) >> 16;
                      var24 = var9_ref_int__[8] * var22 + var20Lifetime2 * var9_ref_int__[6] + var9_ref_int__[7] * var21Lifetime3 >> 16;
                      var25 = var9_ref_int__[10] * var21Lifetime3 + (var9_ref_int__[9] * var20Lifetime2 + var9_ref_int__[11] * var22) >> 16;
                      if (var25 >= 100) {
                        var26_int = var23 * 640 / var25 + 52;
                        var27_int = 640 * var24 / var25 + 52;
                        var28_int = var19_int * 640 / var25;
                        var15_ref_nf.drawScaledAdditive(var26_int - var28_int, -var28_int + var27_int, 2 * var28_int, 2 * var28_int, 256);
                      }
                    }
                    var10++;
                    continue;
                  }
                } else {
                  var10 = -270 + this.field_a;
                  stackIn_22_0 = -1;
                  stackIn_22_1 = ~var10;
                }
                break;
              }
              if (stackIn_22_0 >= stackIn_22_1) {
                var11_int = 20000 - 68 * var10;
                var12 = -(-var10 + 240) * (240 - var10) / 23;
                var13 = -((double)var10 * 0.006544984694978735) + 1.5707963267948966;
                var15 = Math.sin(var13);
                var17 = Math.cos(var13);
                var39 = new int[]{0, var12, var11_int, -65536, 0, 0, 0, (int)(65536.0 * var17), -(int)(65536.0 * var15), 0, (int)(65536.0 * var15), (int)(-65536.0 * var17)};
                var41 = (SoftwareModelMesh) (IsaacRandom.field_d.createModelWithLightTransform(96, 1365, 0, 0, -256, var39));
                var41.projectAndDrawWithTransforms(var9_ref_int__, var39);
              }
              decompiledFrameRemainder1 = (var35 != 0);
            }
            if (decompiledFrameRemainder1) {
              if (this.field_h != 7) {
                if (this.field_h != 10) {
                  var9_int = FrameTimer.field_f[this.field_h - 6];
                  SoftwareRasterizer.clearRaster();
                  var10 = (int)(0.5 + 64.0 * HudAndOverlayLayoutResources.field_e[var9_int]);
                  var11_int = 64 - var10 >> 1;
                  SoundCache.field_i[var9_int].drawScaled(var11_int, var11_int, var10, var10);
                  TunnelEntity.field_w[15 & this.field_a >> 1].drawAdditive(0, 0, 256);
                  decompiledFrameRemainder1 = (var35 != 0);
                }
                if (decompiledFrameRemainder1) {
                  SoftwareRasterizer.clearRaster();
                  var9_int = (176 + (3 * this.field_a - 105)) % 176;
                  if (88 < var9_int) {
                    var9_int = 176 - var9_int;
                  }
                  SoftwareRasterizer.field_b = var9_int;
                  DialogFrameAndHudResources.field_c[1].draw(0, 0);
                  decompiledFrameRemainder1 = (var35 != 0);
                }
              }
              if (decompiledFrameRemainder1) {
                SoftwareRasterizer.clearRaster();
                var9_intLifetime2 = (2 * this.field_a - 70 + 176) % 176;
                if (var9_intLifetime2 > 88) {
                  var9_intLifetime2 = -var9_intLifetime2 + 176;
                }
                SoftwareRasterizer.field_b = var9_intLifetime2;
                DialogFrameAndHudResources.field_c[0].draw(0, 0);
                if (240 <= this.field_a) {
                  var9_intLifetime3 = (2 * this.field_a - 392) % 176;
                  if (var9_intLifetime3 > 88) {
                    var9_intLifetime3 = -var9_intLifetime3 + 176;
                  }
                  SoftwareRasterizer.field_b = var9_intLifetime3;
                  DialogFrameAndHudResources.field_c[2].draw(32, 0);
                }
                decompiledFrameRemainder1 = (var35 != 0);
              }
            }
          }
          if (decompiledFrameRemainder1) {
            var9_intLifetime1 = (this.field_a - 15) / 54;
            var10 = (-15 + this.field_a) % 54;
            stackIn_43_0 = (var10 < 35) ? 0 : 1;
            var11_int = stackIn_43_0;
            if (var11_int != 0 &&
              0.5 <= Math.random()) {
              var9_intLifetime1++;
            }
            var12 = var9_intLifetime1 * 7 % 18;
            SoftwareRasterizer.clearRaster();
            var13_intLifetime1 = (int)(0.5 + HudAndOverlayLayoutResources.field_e[var12] * 64.0);
            var14Lifetime1 = var13_intLifetime1;
            if (var11_int == 0) {
              var15 = 0.39269908169872414 * Math.pow(0.75, (double)var10);
            }
            if (var11_int != 0 ||
              var35 != 0) {
              var15 = 1.1780972450961724;
            }
            var17 = Math.tan((1.5707963267948966 - var15) / 2.0 + Math.random() * var15);
            var13_intLifetime1 = (int)Math.floor(0.5 + (double)var13_intLifetime1 * var17);
            var14Lifetime1 = (int)Math.floor(0.5 + (double)var14Lifetime1 / var17);
            var19_intLifetime1 = 64 - var13_intLifetime1 >> 1;
            var20Lifetime1 = -var14Lifetime1 + 64 >> 1;
            SoftwareRasterizer.fillCircle(31, 31, 31, 1);
            if (var11_int == 0) {
              SoundCache.field_i[var12].drawScaled(var19_intLifetime1, var20Lifetime1, var13_intLifetime1, var14Lifetime1);
            }
            if (var11_int != 0 ||
              var35 != 0) {
              SoundCache.field_i[var12].drawScaledWithIntensity(var19_intLifetime1, var20Lifetime1, var13_intLifetime1, var14Lifetime1, 160);
            }
            TunnelEntity.field_w[15 & this.field_a >> 1].drawAdditive(0, 0, 256);
            decompiledFrameRemainder1 = (var35 != 0);
          }
        }
        if (decompiledFrameRemainder1) {
          SoftwareRasterizer.clearRaster();
          var9 = Math.pow(1.007, (double)this.field_a);
          if (8.0 <= var9) {
            var9 = -(Math.exp((-var9 + 8.0) / 2.0) * 2.0) + 10.0;
          }
          var11 = var9;
          var13Lifetime1 = 1.5079644737231006 * Math.pow(0.996, (double)this.field_a);
          var15 = var9 * Math.cos(var13Lifetime1);
          var17 = (double)this.field_a * 0.6 / (double)DequeWidgetContainer.field_I[4] + ArchiveLoadingStateAndAssets.field_c[4];
          var17 = var17 * (-Math.pow(0.98, (double)this.field_a) + 1.0);
          var19 = -((double)DequeWidgetContainer.field_I[4] * var11) + 110.0;
          var21Lifetime1 = 0;
          scanLoop1: while (true) {
            if (var21Lifetime1 < 7) {
              var22 = (int)((double)DequeWidgetContainer.field_I[var21Lifetime1] * var11 + var19);
              var23 = 52;
              stackIn_68_0 = 127;
              if (var35 != 0) {
                break scanLoop1;
              }
              var24Lifetime1 = stackIn_68_0;
              while (var24Lifetime1 >= 0) {
                var25Lifetime1 = var22;
                var26_intLifetime1 = var23;
                var27 = 0.04908738521234052 * (double)var24Lifetime1;
                var22 = (int)(var19 + var11 * (Math.cos(var27) * (double)DequeWidgetContainer.field_I[var21Lifetime1]));
                var23 = (int)(52.0 + Math.sin(var27) * (double)DequeWidgetContainer.field_I[var21Lifetime1] * var15);
                SoftwareRasterizer.drawLine(var25Lifetime1, var26_intLifetime1, var22, var23, 2121792);
                var24Lifetime1--;
              }
              var21Lifetime1++;
              continue;
            }
            var21Lifetime1 = (int)(-(4.0 * var9) + var19);
            var22 = (int)(52.0 - 4.0 * var9);
            var23 = (int)(var19 + var9 * 4.0 + 1.0);
            stackIn_68_0 = (int)(52.0 + var9 * 4.0 + 1.0);
            break;
          }
          var24Lifetime2 = stackIn_68_0;
          DropTargetWidgetContainer.field_M[2].drawDownscaledAreaAveraged(var21Lifetime1, var22, -var21Lifetime1 + var23, var24Lifetime2 - var22);
          SoftwareRasterizer.addRadialGlow((int)(var19 * 16.0), 832, (int)(var9 * 5.0 * 16.0), 255, ClusterMissileShell.field_cb);
          var25Lifetime2 = 0;
          while (var25Lifetime2 < 7) {
            var26 = (double)this.field_a * 0.6 / (double)DequeWidgetContainer.field_I[var25Lifetime2] + ArchiveLoadingStateAndAssets.field_c[var25Lifetime2] - var17;
            var28 = var19 + var11 * (Math.cos(var26) * (double)DequeWidgetContainer.field_I[var25Lifetime2]);
            var30 = Math.sin(var26) * (double)DequeWidgetContainer.field_I[var25Lifetime2] * var15 + 52.0;
            var32 = (double)StartupLogoAndDisplayOptions.field_b[var25Lifetime2] * var9;
            var22Lifetime1 = (int)(-var32 + var30);
            var21Lifetime2 = (int)(var28 - var32);
            var23Lifetime1 = (int)(1.0 + (var32 + var28));
            var24Lifetime3 = (int)(var30 + var32 + 1.0);
            stackIn_98_0 = var25Lifetime2;
            stackIn_98_1 = 1;
            if (var35 != 0) {
              decompiledFrameCompleted0 = false;
              break;
            }
            if (stackIn_98_0 != stackIn_98_1 &&
              var25Lifetime2 != 5) {
              if (var25Lifetime2 != 2) {
                if (var25Lifetime2 != 3 &&
                  var25Lifetime2 != 6) {
                  if (4 > var25Lifetime2) {
                    var34 = ClusterMine.field_U[var25Lifetime2];
                  } else {
                    var34 = DiskCacheWorker.field_e[-4 + var25Lifetime2];
                  }
                } else {
                  var34 = FullscreenStatusDialog.field_mb[-3 + var25Lifetime2];
                }
              } else {
                var34 = ImageProducerRasterBuffer.field_o[0];
              }
            } else {
              SoftwareRasterizer.fillCircle((int)var28, (int)var30, (int)(var32 + 1.0), 0);
              var34 = TunnelEntity.field_w[0];
            }
            if (var21Lifetime2 < SoftwareRasterizer.field_i &&
              SoftwareRasterizer.field_c < var23Lifetime1 &&
              var22Lifetime1 < SoftwareRasterizer.field_j &&
              SoftwareRasterizer.field_b < var24Lifetime3) {
              var34.drawDownscaledAreaAveraged(var21Lifetime2, var22Lifetime1, var23Lifetime1 - var21Lifetime2, -var22Lifetime1 + var24Lifetime3);
            }
            if (3 == var25Lifetime2) {
              SoftwareRasterizer.addRadialGlow((int)(var28 * 16.0), (int)(16.0 * var30), (int)(var32 * 16.0), 96, ClusterMissileShell.field_gb);
            }
            if (var25Lifetime2 == 4) {
              SoftwareRasterizer.addRadialGlow((int)(var28 * 16.0), (int)(var30 * 16.0), (int)(var32 * 16.0), 128, ClusterMissileShell.field_cb);
            }
            if (5 == var25Lifetime2) {
              SoftwareRasterizer.addRadialGlow((int)(var28 * 16.0), (int)(var30 * 16.0), (int)(16.0 * var32), 64, ClusterMissileShell.field_cb);
            }
            var25Lifetime2++;
          }
        }
        if (decompiledFrameCompleted0) {
          SoftwareRasterizer.field_g = var3;
          SoftwareRasterizer.field_h = var36;
          SoftwareRasterizer.field_l = var4;
          SoftwareRasterizer.setClip(var5, var7, var6, var8);
          stackIn_98_0 = 0;
          stackIn_98_1 = 0;
        }
        TriangleRasterizer.setClip(stackIn_98_0, stackIn_98_1, 640, 376);
        return;
    }

    private final void layoutPairedStoryTextColumns(int param0, String param1, String param2, int param3, String param4, int param5, String param6, int param7, String param8, boolean param9, String param10, int param11, int param12, int param13, int param14) {
        boolean stackIn_4_0 = false;
        int stackIn_18_0 = 0;
        RuntimeException stackIn_23_0 = null;
        StringBuilder stackIn_23_1 = null;
        String stackIn_24_2 = null;
        StringBuilder stackIn_26_1 = null;
        String stackIn_27_2 = null;
        StringBuilder stackIn_29_1 = null;
        String stackIn_30_2 = null;
        StringBuilder stackIn_32_1 = null;
        String stackIn_33_2 = null;
        StringBuilder stackIn_35_1 = null;
        String stackIn_36_2 = null;
        StringBuilder stackIn_38_1 = null;
        String stackIn_39_2 = null;
        RuntimeException decompiledCaughtException = null;
        boolean stackOut_3_0;
        int var16_int = 0;
        RuntimeException var16 = null;
        String var17 = null;
        String var18 = null;
        int var19 = 0;
        int var20 = 0;
        int var21 = 0;
        var21 = Confined.field_J ? 1 : 0;
        try {
          var16_int = 0;
          boolean decompiledNaturalLoopExit0 = false;
          while (!(decompiledNaturalLoopExit0 = (var16_int >= 3))) {
            var17 = param6;
            param6 = param1;
            var18 = param10;
            param10 = param4;
            param1 = param8;
            param4 = param2;
            var19 = TunnelCamera.field_I.stringWidth(var17);
            var20 = TunnelCamera.field_I.stringWidth(var18);
            stackOut_3_0 = param9;
            stackIn_18_0 = stackOut_3_0 ? 1 : 0;
            stackIn_4_0 = stackOut_3_0;
            if (var21 == 0) {
              if (stackIn_4_0) {
                this.field_n[1][var16_int] = var17;
                this.field_n[0][var16_int] = var18;
                this.field_k[1][var16_int] = -((var20 + var19) / 2) + param13;
                this.field_k[0][var16_int] = (var20 + var19) / 2 + param13;
                this.field_b[1][var16_int] = param7;
                if (var17 != null) {
                  param7 = param7 + 3 * var17.length();
                }
                param7 = param7 + param12;
                this.field_b[0][var16_int] = param7;
                if (var18 != null) {
                  param7 = param7 + var18.length() * 3;
                }
                param7 = param7 + param11;
              } else {
                this.field_n[0][var16_int] = var17;
                this.field_n[1][var16_int] = var18;
                this.field_k[0][var16_int] = var19 + param13 - (var19 + var20) / 2;
                this.field_k[1][var16_int] = -var20 + (var19 + var20) / 2 + param13;
                this.field_b[0][var16_int] = param7;
                if (var17 != null) {
                  param7 = param7 + 3 * var17.length();
                }
                param7 = param7 + param12;
                this.field_b[1][var16_int] = param7;
                if (var18 != null) {
                  param7 = param7 + var18.length() * 3;
                }
                param7 = param7 + param11;
              }
              param12 = param0;
              param7 += 3;
              param11 = param5;
              param0 = param14;
              var16_int++;
              continue;
            }
            break;
          }
          if (decompiledNaturalLoopExit0) {
            stackIn_18_0 = param3;
          }
          if (stackIn_18_0 != 4) {
            field_j = (int[]) null;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var16 = decompiledCaughtException;
          stackIn_23_0 = var16;
          stackIn_23_1 = new StringBuilder().append("eg.F(").append(param0).append(',');
          if (param1 == null) {
            stackIn_24_2 = "null";
          } else {
            stackIn_24_2 = "{...}";
          }
          stackIn_26_1 = ((StringBuilder) (Object) stackIn_23_1).append(stackIn_24_2).append(',');
          if (param2 == null) {
            stackIn_27_2 = "null";
          } else {
            stackIn_27_2 = "{...}";
          }
          stackIn_29_1 = ((StringBuilder) (Object) stackIn_26_1).append(stackIn_27_2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_30_2 = "null";
          } else {
            stackIn_30_2 = "{...}";
          }
          stackIn_32_1 = ((StringBuilder) (Object) stackIn_29_1).append(stackIn_30_2).append(',').append(param5).append(',');
          if (param6 == null) {
            stackIn_33_2 = "null";
          } else {
            stackIn_33_2 = "{...}";
          }
          stackIn_35_1 = ((StringBuilder) (Object) stackIn_32_1).append(stackIn_33_2).append(',').append(param7).append(',');
          if (param8 == null) {
            stackIn_36_2 = "null";
          } else {
            stackIn_36_2 = "{...}";
          }
          stackIn_38_1 = ((StringBuilder) (Object) stackIn_35_1).append(stackIn_36_2).append(',').append(param9).append(',');
          if (param10 == null) {
            stackIn_39_2 = "null";
          } else {
            stackIn_39_2 = "{...}";
          }
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) stackIn_23_0), ((StringBuilder) (Object) stackIn_38_1).append(stackIn_39_2).append(',').append(param11).append(',').append(param12).append(',').append(param13).append(',').append(param14).append(')').toString());
        }
    }

    private final static void tintStoryPanelPixels(int param0, int param1, int[] param2, int param3) {
        int incrementValue$8 = 0;
        int incrementValue$9 = 0;
        int incrementValue$10 = 0;
        int incrementValue$11 = 0;
        int incrementValue$12 = 0;
        int incrementValue$13 = 0;
        int incrementValue$14 = 0;
        int incrementValue$15 = 0;
        int var4;
        int var5;
        int var6;
        int var7;
        int var8;
        int var9;
        int var10;
        int var11;
        int var12;
        int var13;
        int var14;
        var4 = HighscoresRequest.field_r & 63;
        var5 = (int)(Math.sin((double)var4 * 0.39269908169872414) * 65536.0);
        var6 = (int)(Math.cos((double)var4 * 0.39269908169872414) * 65536.0);
        var7 = (int)(Math.sin((double)var4 * 0.2945243112740431) * 65536.0);
        var8 = (int)(Math.cos((double)var4 * 0.2945243112740431) * 4096.0);
        var9 = (int)(Math.sin((double)var4 * -0.19634954084936207) * 65536.0);
        var10 = (int)(Math.cos((double)var4 * -0.19634954084936207) * 1024.0);
        var11 = (int)(Math.sin((double)var4 * 0.09817477042468103) * 65536.0);
        var12 = (int)(Math.cos((double)var4 * 0.09817477042468103) * 256.0);
        while (param1 < 307200) {
          if (param3 >= 100) {
            var13 = 192 + (var5 + var7 + var9 + var11 >> 13);
            if (var13 < 0) {
              var13 = 0;
            }
            if (var13 > 256) {
              var13 = 256;
            }
            var13 = var13 << 16;
            var14 = 64 + (-var5 + var7 - var9 + var11 >> 13);
            if (var14 < 0) {
              var14 = 0;
            }
            if (var14 > 256) {
              var14 = 256;
            }
          } else {
            var13 = 128 + (var5 + var7 + var9 + var11 >> 12);
            if (var13 < 0) {
              var13 = 0;
            }
            if (var13 > 256) {
              var13 = 256;
            }
            var14 = 192 + (-var5 + var7 - var9 + var11 >> 13);
            if (var14 < 0) {
              var14 = 0;
            }
            if (var14 > 256) {
              var14 = 256;
            }
          }
          var5 = var5 + var6;
          var6 = var6 - (var5 + 1 >> 1);
          var7 = var7 + var8;
          var8 = var8 - (var7 + 512 >> 10);
          var9 = var9 + var10;
          var10 = var10 - (var9 + 4096 >> 13);
          var11 = var11 + var12;
          var12 = var12 - (var11 + 32768 >> 16);
          param0 = param2[param1] & 255;
          incrementValue$8 = param1;
          param1++;
          param2[incrementValue$8] = (param0 * var14 & 65280) + (param0 * var13 >> 8 & 16711935);
          param0 = param2[param1] & 255;
          incrementValue$9 = param1;
          param1++;
          param2[incrementValue$9] = (param0 * var14 & 65280) + (param0 * var13 >> 8 & 16711935);
          param0 = param2[param1] & 255;
          incrementValue$10 = param1;
          param1++;
          param2[incrementValue$10] = (param0 * var14 & 65280) + (param0 * var13 >> 8 & 16711935);
          param0 = param2[param1] & 255;
          incrementValue$11 = param1;
          param1++;
          param2[incrementValue$11] = (param0 * var14 & 65280) + (param0 * var13 >> 8 & 16711935);
          param0 = param2[param1] & 255;
          incrementValue$12 = param1;
          param1++;
          param2[incrementValue$12] = (param0 * var14 & 65280) + (param0 * var13 >> 8 & 16711935);
          param0 = param2[param1] & 255;
          incrementValue$13 = param1;
          param1++;
          param2[incrementValue$13] = (param0 * var14 & 65280) + (param0 * var13 >> 8 & 16711935);
          param0 = param2[param1] & 255;
          incrementValue$14 = param1;
          param1++;
          param2[incrementValue$14] = (param0 * var14 & 65280) + (param0 * var13 >> 8 & 16711935);
          param0 = param2[param1] & 255;
          incrementValue$15 = param1;
          param1++;
          param2[incrementValue$15] = (param0 * var14 & 65280) + (param0 * var13 >> 8 & 16711935);
        }
    }

    final void tickStoryPanel(int param0) {
        int stackIn_26_0 = 0;
        Object stackIn_28_0 = null;
        int var2 = 0;
        int var3 = 0;
        String var4 = null;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        Object stackIn_28_0Lifetime1;
        var9 = Confined.field_J ? 1 : 0;
        this.applyTimedStoryEvents(param0 ^ -1772);
        var2 = 0;
        while (true) {
          if (var2 < 2) {
            stackIn_26_0 = 0;
            if (var9 == 0) {
              var3 = stackIn_26_0;
              while (var3 < 3) {
                var4 = this.field_n[var2][var3];
                stackIn_28_0 = null;
                if (stackIn_28_0 != var4) {
                  var5 = -20 + (this.field_a - this.field_b[var2][var3]);
                  if (var5 % 3 == 0) {
                    var6 = var5 / 3;
                    if (0 == var2) {
                      var6 = -var6 + (var4.length() - 1);
                    }
                    if (0 <= var6 &&
                      var6 < var4.length() &&
                      32 != var4.charAt(var6)) {
                      var7 = this.field_k[var2][var3];
                      if (0 != var2) {
                        var7 = var7 + TunnelCamera.field_I.stringWidth(var4.substring(0, var6));
                      } else {
                        var7 = var7 - TunnelCamera.field_I.stringWidth(var4.substring(var6));
                      }
                      var8 = 256 * var7 / 640;
                      if (var8 < 0) {
                        var8 = 0;
                      }
                      if (var8 > 256) {
                        var8 = 256;
                      }
                      BeveledCheckboxRenderer.rampScaledVolumeAndPan(6, param0 ^ -1717, 1, IntHashTable.field_a, var8);
                    }
                  }
                }
                var3++;
              }
              var2++;
              continue;
            }
          } else {
            stackIn_26_0 = param0;
          }
          if (stackIn_26_0 != -1671) {
            stackIn_28_0Lifetime1 = null;
            field_m = (String) (stackIn_28_0Lifetime1);
          }
          break;
        }
        this.field_a = this.field_a + 1;
        if (this.field_e != 0 &&
          this.field_e == this.field_a) {
          this.advanceStoryStage(170);
        }
        return;
    }

    private final void layoutCenteredStoryTextColumn(int param0, int param1, String param2, byte param3, String param4, int param5, String param6) {
        RuntimeException stackIn_11_0 = null;
        StringBuilder stackIn_11_1 = null;
        String stackIn_12_2 = null;
        StringBuilder stackIn_14_1 = null;
        String stackIn_15_2 = null;
        StringBuilder stackIn_17_1 = null;
        String stackIn_18_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var8 = null;
        try {
          this.field_n[param5][0] = param6;
          if (param3 != -97) {
            this.layoutPairedStoryTextColumns(-16, (String) null, (String) null, -44, (String) null, -25, (String) null, 43, (String) null, true, (String) null, 70, 13, 104, -106);
          }
          this.field_n[param5][1] = param4;
          this.field_n[param5][2] = param2;
          this.field_k[param5][0] = param1 - TunnelCamera.field_I.stringWidth(param6) / 2;
          this.field_k[param5][1] = param1 - TunnelCamera.field_I.stringWidth(param4) / 2;
          this.field_k[param5][2] = param1 - TunnelCamera.field_I.stringWidth(param2) / 2;
          this.field_b[param5][0] = param0;
          if (param6 != null) {
            param0 = param0 + (3 * param6.length() + 3);
          }
          this.field_b[param5][1] = param0;
          if (param4 != null) {
            param0 = param0 + (3 * param4.length() + 3);
          }
          this.field_b[param5][2] = param0;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var8 = decompiledCaughtException;
          stackIn_11_0 = var8;
          stackIn_11_1 = new StringBuilder().append("eg.A(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_12_2 = "null";
          } else {
            stackIn_12_2 = "{...}";
          }
          stackIn_14_1 = ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          stackIn_17_1 = ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(',').append(param5).append(',');
          if (param6 == null) {
            stackIn_18_2 = "null";
          } else {
            stackIn_18_2 = "{...}";
          }
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) stackIn_11_0), ((StringBuilder) (Object) stackIn_17_1).append(stackIn_18_2).append(')').toString());
        }
    }

    AnimatedStoryPanel(int param0) {
        this.field_k = new int[2][3];
        this.field_n = new String[2][3];
        this.field_b = new int[2][3];
        this.field_c = false;
        this.setStoryStage(-128, param0);
    }

    static {
        field_j = new int[]{1, 1, 1, 2, 2, 3, 5, 1, 3, 10, 1, 1, 2, 3, 1, 1, 3, 5, 10, 2};
        field_m = "<col=FFFFFF>Click on the game</col> to activate mouse control. Then you can steer in all four directions by <col=FFFFFF>aiming the pointer where you want to go</col>.";
        field_i = 256;
    }
}
