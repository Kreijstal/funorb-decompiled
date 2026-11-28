/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class BouncedownMenuEntry {
    private double field_d;
    static RgbSprite[] field_h;
    private int field_l;
    private BouncedownMenu field_k;
    String field_f;
    private boolean field_j;
    int field_c;
    int field_i;
    private int field_g;
    private int field_m;
    static int[] field_b;
    static ProgressMessageDialog field_a;
    static String field_e;

    private final void drawOutlinedCenteredText(int param0, int param1, String param2, int param3, int param4) {
        try {
          if (param4 != 21641) {
            field_e = (String) null;
          }
          WeightedObjectCache.field_f.drawCentred(param2, param3 - 2, param0, 0, 0);
          WeightedObjectCache.field_f.drawCentred(param2, -1 + param3, param0, 0, 0);
          WeightedObjectCache.field_f.drawCentred(param2, param3, -1 + param0, 0, 0);
          WeightedObjectCache.field_f.drawCentred(param2, param3 - 1, param0, 0, -1);
          WeightedObjectCache.field_f.drawCentred(param2, param3, -2 + param0, 0, 0);
          WeightedObjectCache.field_f.drawCentred(param2, param3 + 2, param0, 0, -1);
          WeightedObjectCache.field_f.drawCentred(param2, param3, 2 + param0, 0, -1);
          WeightedObjectCache.field_f.drawCentred(param2, param3, param0, param1, 0);
        } catch (RuntimeException runtimeException) {
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) runtimeException), "nk.B(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ',' + param3 + ',' + param4 + ')');
        }
    }

    private final int drawOutlinedHeadingParagraph(int param0, int param1, int param2, int param3, String param4, int param5, int param6, int param7, int param8, int param9) {
        RuntimeException var11 = null;
        int stackIn_3_0 = 0;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          WeightedObjectCache.field_f.drawParagraph(param4, -2 + param0, param5, param7, param2, 0, 0, param3, param6, param9);
          WeightedObjectCache.field_f.drawParagraph(param4, param0, param5 - 2, param7, param2, 0, 0, param3, param6, param9);
          WeightedObjectCache.field_f.drawParagraph(param4, -1 + param0, -1 + param5, param7, param2, 0, 0, param3, param6, param9);
          WeightedObjectCache.field_f.drawParagraph(param4, param0, param5, param7, param2, 0, 0, param3, param6, param9);
          WeightedObjectCache.field_f.drawParagraph(param4, 1 + param0, param5 - 1, param7, param2, 0, 0, param3, param6, param9);
          if (param8 != 20066) {
            this.field_f = (String) null;
          }
          WeightedObjectCache.field_f.drawParagraph(param4, param0 - 1, param5 + 1, param7, param2, 0, 0, param3, param6, param9);
          stackIn_3_0 = WeightedObjectCache.field_f.drawParagraph(param4, param0, param5, param7, param2, param1, -1, param3, param6, param9);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var11 = decompiledCaughtException;
          stackIn_6_0 = var11;
          stackIn_6_1 = new StringBuilder().append("nk.A(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param5).append(',').append(param6).append(',').append(param7).append(',').append(param8).append(',').append(param9).append(')').toString());
        }
    }

    final void applyMenuAction(int param0, byte param1, boolean param2) {
        Slime dupTemp$0 = null;
        Slime dupTemp$1 = null;
        Slime dupTemp$2 = null;
        Slime dupTemp$3 = null;
        BouncedownMenu stackIn_76_0 = null;
        int stackIn_77_1 = 0;
        BouncedownMenu stackIn_82_0 = null;
        int stackIn_83_1 = 0;
        boolean stackIn_89_0 = false;
        boolean stackIn_99_0 = false;
        MidiPcmStream stackIn_103_0 = null;
        MusicTrack stackIn_104_1 = null;
        BouncedownMenu stackIn_129_0 = null;
        int stackIn_130_1 = 0;
        BouncedownMenu stackIn_147_0 = null;
        int stackIn_148_1 = 0;
        Throwable decompiledCaughtException = null;
        int var4 = 0;
        int var5_int = 0;
        Object var5 = null;
        int var6 = 0;
        int var8 = 0;
        var8 = Bounce.field_N;
        if (PcmResampler.field_g) {
          return;
        }
        if (!param2) {
          this.field_k.field_o = false;
        }
        regionExit1: {
          regionExit2: {
            var5_int = this.field_i;
            if (0 != var5_int) {
              if (1 != var5_int &&
                var5_int != 2) {
                switch (var5_int) {
                  case 3:
                    if (param0 != 0) {
                      return;
                    }
                    this.field_k.field_l = false;
                    this.field_k.field_d = true;
                    stackIn_76_0 = this.field_k;
                    if (!param2) {
                      stackIn_77_1 = 0;
                    } else {
                      stackIn_77_1 = -1;
                    }
                    stackIn_76_0.field_n = stackIn_77_1;
                    this.field_k.field_e = false;
                    break regionExit2;
                  case 4:
                    if (param0 != 0) {
                      return;
                    }
                    stackIn_82_0 = this.field_k;
                    if (!param2) {
                      stackIn_83_1 = 11;
                    } else {
                      stackIn_83_1 = -1;
                    }
                    stackIn_82_0.field_n = stackIn_83_1;
                    this.field_k.field_e = true;
                    this.field_k.field_d = false;
                    this.field_k.field_l = false;
                    if (SpriteButtonStyle.isOfflineMode(767564065)) {
                      break regionExit2;
                    }
                    LeaderboardQueries.field_f = LeaderboardQueries.getOrQueueLeaderboardQuery(3, 10, 1, -16947, 13);
                    break regionExit2;
                  case 5:
                    if (param0 == 0) {
                      stackIn_89_0 = !(InteractiveWidget.field_x);
                      InteractiveWidget.field_x = stackIn_89_0;
                      break regionExit2;
                    }
                    DiskArchiveRequest.field_w = DiskArchiveRequest.field_w + param0;
                    if (0 > DiskArchiveRequest.field_w) {
                      DiskArchiveRequest.field_w = 0;
                    }
                    if (DiskArchiveRequest.field_w > 256) {
                      DiskArchiveRequest.field_w = 256;
                      break regionExit2;
                    }
                    var4 = -114 / ((36 - param1) / 33);
                    break regionExit1;
                  case 6:
                    if (param0 != 0) {
                      DefaultTextWidgetRenderer.field_a = DefaultTextWidgetRenderer.field_a + param0;
                      if (DefaultTextWidgetRenderer.field_a < 0) {
                        DefaultTextWidgetRenderer.field_a = 0;
                      }
                      if (DefaultTextWidgetRenderer.field_a > 256) {
                        DefaultTextWidgetRenderer.field_a = 256;
                      }
                      AchievementStatusRequest.field_l.setMasterVolume(DefaultTextWidgetRenderer.field_a / 2, 100);
                      break regionExit2;
                    }
                    stackIn_99_0 = !(MouseInputHandler.field_a);
                    MouseInputHandler.field_a = stackIn_99_0;
                    var5 = LoginCredentialsFactory.field_d;
                    synchronized (var5) {
                      if (!MouseInputHandler.field_a) {
                        AchievementStatusRequest.field_l.stop(-22719);
                      } else {
                        stackIn_103_0 = AchievementStatusRequest.field_l;
                        if (PcmResampler.field_g) {
                          stackIn_104_1 = PanelSpriteFactory.field_c;
                        } else {
                          stackIn_104_1 = AccountCreationResultPanel.field_mb;
                        }
                        ((MidiPcmStream) (Object) stackIn_103_0).playTrack(stackIn_104_1, true, 123);
                      }
                      LoginCredentialsFactory.field_d.flushAndMarkDrainCheck();
                    }
                    break regionExit2;
                  case 7:
                    if (param0 != 0) {
                      return;
                    }
                    if (DialWidgetRenderer.field_f != null) {
                      ContentTransitionDialog.detachCanvasInputListeners(DialWidgetRenderer.field_f, (byte) 122);
                      DialWidgetRenderer.field_f.exitFullscreen((byte) -124, DebouncedFieldValidator.field_e);
                      DialWidgetRenderer.field_f = null;
                      MusicPatchEnvelope.field_h.requestFocus();
                      break regionExit2;
                    }
                    AccountNameAvailabilityValidator.requestFullscreen(30432);
                    if (param2) {
                      break regionExit2;
                    }
                    DisplayNameSelectionFlow.field_b = 0;
                    break regionExit2;
                  case 8:
                    if (param0 != 0) {
                      return;
                    }
                    this.field_k.field_l = true;
                    stackIn_129_0 = this.field_k;
                    if (!param2) {
                      stackIn_130_1 = 0;
                    } else {
                      stackIn_130_1 = -1;
                    }
                    stackIn_129_0.field_n = stackIn_130_1;
                    PostLoginMessageDialog.field_a = 0;
                    this.field_k.field_d = false;
                    this.field_k.field_e = false;
                    break regionExit2;
                  case 9:
                    if (param0 != 0) {
                      return;
                    }
                    if (null != DialWidgetRenderer.field_f) {
                      ContentTransitionDialog.detachCanvasInputListeners(DialWidgetRenderer.field_f, (byte) 84);
                      DialWidgetRenderer.field_f.exitFullscreen((byte) -127, DebouncedFieldValidator.field_e);
                      DialWidgetRenderer.field_f = null;
                      MusicPatchEnvelope.field_h.requestFocus();
                    }
                    TextFieldStyle.openQuitPage(DiskCacheWorker.getActiveApplet(0), 6091);
                    break regionExit2;
                  case 11:
                  case 14:
                  default:
                    if (10 != var5_int &&
                      12 != var5_int &&
                      var5_int != 13) {
                      if (var5_int != 11) {
                        if ((var5_int == 14)) {
                          if (param0 != 0) {
                            return;
                          }
                          ProxyAuthenticationRequiredException.resetToInitialLoginDialog(-6144);
                          MusicPatch.field_j = 3;
                        }
                      } else {
                        if (param2) {
                          CipherPacketBuffer.field_k = 1;
                          if (DialogMessagePane.field_C < 256) {
                            CipherPacketBuffer.field_k = 0;
                          }
                          if (!(DialogMessagePane.field_C <= 384)) {
                            CipherPacketBuffer.field_k = 2;
                          }
                        } else {
                          if (param0 >= 0) {
                            CipherPacketBuffer.field_k = CipherPacketBuffer.field_k + 1;
                          } else {
                            CipherPacketBuffer.field_k = CipherPacketBuffer.field_k - 1;
                          }
                          if (CipherPacketBuffer.field_k < 0) {
                            CipherPacketBuffer.field_k = CipherPacketBuffer.field_k + 3;
                          }
                          this.field_k.field_o = false;
                          if (CipherPacketBuffer.field_k >= 3) {
                            CipherPacketBuffer.field_k = CipherPacketBuffer.field_k - 3;
                          }
                          this.field_k.field_n = this.field_m;
                        }
                      }
                      break regionExit2;
                    }
                    if (this.field_i == 13) {
                      if (param0 >= 0) {
                        if (param0 > 0) {
                          AccountNameFormatter.field_j = 235;
                        }
                      } else {
                        AccountNameFormatter.field_j = 0;
                      }
                    }
                    if (param0 != 0) {
                      return;
                    }
                    this.field_k.field_d = false;
                    this.field_k.field_e = false;
                    this.field_k.field_l = false;
                    stackIn_147_0 = this.field_k;
                    if (param2) {
                      stackIn_148_1 = -1;
                    } else {
                      stackIn_148_1 = 0;
                    }
                    stackIn_147_0.field_n = stackIn_148_1;
                    break regionExit2;
                }
              }
            } else {
              if (param0 != 0) {
                return;
              }
              UnreadMessageState.field_a = 0;
              PostLoginMessageDialog.field_a = 0;
              LeaderboardQueries.field_f = null;
              AgeValidator.field_l = 0;
              UnreadMessageState.field_e = 0;
              LayeredWidgetStyle.field_f = 0;
              MarkerSliderRenderer.field_j = 0;
              GuestPlayConfirmationForm.field_C = 0;
              PasswordValidator.field_k = false;
              EmailLoginCredentials.field_f = 0;
              DisplayNameSelectionFlow.field_c = 0;
              LoginNameValue.field_a = 0;
            }
            if (param0 != 0) {
              return;
            }
            var4 = this.field_i + 1;
            QuickChatPhraseDefinition.field_w = 0;
            this.field_k.field_b = false;
            ClientMenuSupport.field_c = ClientMenuSupport.field_c - ClientClock.field_c;
            HighscoresMenuState.field_c = var4;
            StartupLogoRenderer.field_c = 1.0;
            PcmResampler.field_g = true;
            LoginFormResources.field_b = 1;
            ClientClock.field_c = 0;
            if (MouseInputHandler.field_a) {
              var5 = LoginCredentialsFactory.field_d;
              synchronized (var5) {
                AchievementStatusRequest.field_l.playTrack(PanelSpriteFactory.field_c, true, 89);
                LoginCredentialsFactory.field_d.flushAndMarkDrainCheck();
              }
            }
            LogoMesh.field_q = -1;
            for (var5_int = 0; 3 > var5_int; var5_int++) {
              LeaderboardSubmission.field_n[var5_int].resetSlime(true);
            }
            if (var4 == 2) {
              dupTemp$0 = LeaderboardSubmission.field_n[0];
              dupTemp$0.field_u = dupTemp$0.field_u - 20.0;
              dupTemp$1 = LeaderboardSubmission.field_n[1];
              dupTemp$1.field_u = dupTemp$1.field_u + 20.0;
            }
            if (var4 == 3) {
              dupTemp$2 = LeaderboardSubmission.field_n[0];
              dupTemp$2.field_u = dupTemp$2.field_u - 40.0;
              dupTemp$3 = LeaderboardSubmission.field_n[1];
              dupTemp$3.field_u = dupTemp$3.field_u + 40.0;
            }
            LoginFormResources.field_b = var4;
            for (var5_int = 0; var5_int < PlayfieldPlatforms.field_b; var5_int++) {
              var6 = (int)(Math.random() * 384.0 + 64.0);
              if (0 == var5_int) {
                var6 = 256;
              }
              if (var5_int == 1) {
                var6 = 64;
              }
              if (var5_int == 2) {
                var6 = 448;
              }
              if (3 == var5_int) {
                var6 = 160;
              }
              if (4 == var5_int) {
                var6 = 352;
              }
              if (var5_int == 5) {
                var6 = 256;
              }
              PlayfieldPlatforms.field_c[var5_int].respawnPlatform(33, 0, (double)var6);
              PlayfieldPlatforms.field_c[var5_int].field_h = (double)(320 + var5_int * 64);
              if (var5_int == 0) {
                PlayfieldPlatforms.field_c[var5_int].field_b = var4;
              }
            }
          }
          var4 = -114 / ((36 - param1) / 33);
        }
    }

    private final void drawShadedMenuPanel(int param0, int param1, int param2, int param3, int param4) {
        LoginNameValue.drawNineSlice(param2, param0, LoginFlowState.field_d, (byte) -87, param4, param1);
        SoftwareRasterizer.fillRectangleAlpha(4 + param1, param0 + param3, -8 + param4, param2 - 8, 0, 192);
    }

    private final int drawShadowedBodyParagraph(int param0, int param1, int param2, int param3, int param4, int param5, String param6, int param7, int param8, int param9) {
        RuntimeException var11 = null;
        int stackIn_1_0 = 0;
        RuntimeException stackIn_4_0 = null;
        StringBuilder stackIn_4_1 = null;
        String stackIn_5_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          ResourceArchive.field_e.drawParagraph(param6, param8 + param2, param9, param1, param0, 0, 0, param7, param3, param4);
          ResourceArchive.field_e.drawParagraph(param6, param8, -1 + param9, param1, param0, 0, 0, param7, param3, param4);
          stackIn_1_0 = ResourceArchive.field_e.drawParagraph(param6, param8, param9, param1, param0, param5, -1, param7, param3, param4);
          return stackIn_1_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var11 = decompiledCaughtException;
          stackIn_4_0 = var11;
          stackIn_4_1 = new StringBuilder().append("nk.G(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(',');
          if (param6 == null) {
            stackIn_5_2 = "null";
          } else {
            stackIn_5_2 = "{...}";
          }
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) stackIn_4_0), ((StringBuilder) (Object) stackIn_4_1).append(stackIn_5_2).append(',').append(param7).append(',').append(param8).append(',').append(param9).append(')').toString());
        }
    }

    final void drawMenuEntry(int param0, int param1) {
        int discarded$0 = 0;
        RgbSprite discarded$1 = null;
        RgbSprite stackIn_68_0 = null;
        int stackIn_68_1 = 0;
        int stackIn_69_2 = 0;
        int stackIn_180_0 = 0;
        int var3;
        int var4;
        int var5;
        int var6_int;
        String var6;
        int var7;
        String var7_ref_String;
        int var8;
        int var9;
        int var10;
        int var11;
        int var12;
        int var13;
        int var14;
        int var15;
        int var16;
        String[] var17;
        String var18;
        String var19;
        String var20;
        String var21;
        String var22;
        String var23;
        String var24;
        String[] var25;
        String var26;
        String var27;
        String var28;
        int var4Lifetime1;
        int var5Lifetime1;
        int var7Lifetime1;
        int var7Lifetime2;
        int var7Lifetime3;
        int var8Lifetime1;
        int var8Lifetime2;
        int var8Lifetime3;
        int var8Lifetime4;
        int var9Lifetime1;
        int var9Lifetime2;
        int var9Lifetime3;
        int var10Lifetime1;
        int var10Lifetime2;
        int var10Lifetime3;
        int var12Lifetime1;
        int var12Lifetime2;
        int var13Lifetime1;
        int var13Lifetime2;
        int var14Lifetime1;
        int var7Lifetime3Lifetime1;
        int var8Lifetime3Lifetime1;
        int var9Lifetime2Lifetime1;
        int var10Lifetime2Lifetime1;
        int var10Lifetime3Lifetime1;
        String var6Lifetime1;
        String var19Lifetime1;
        var16 = Bounce.field_N;
        if (this.field_g <= -10 &&
          0 <= this.field_i) {
          return;
        }
        if (param1 != 16741888) {
          this.field_d = 0.04776527549427232;
        }
        if (this.field_g < -310 &&
          0 > this.field_i) {
          return;
        }
        var3 = 1;
        if (this.field_c == 0 && (this.field_k.field_e ||
          this.field_k.field_d ||
          this.field_k.field_l)) {
          this.field_j = false;
          var3 = 0;
        }
        if (this.field_c == 1 &&
          !this.field_k.field_e) {
          var3 = 0;
          this.field_j = false;
        }
        if (this.field_c == 2 &&
          !this.field_k.field_l) {
          var3 = 0;
          this.field_j = false;
        }
        if (this.field_c == 3 &&
          !this.field_k.field_d) {
          var3 = 0;
          this.field_j = false;
        }
        if (this.field_i == 13) {
          if (!this.field_k.field_d) {
            RichTextLayout.field_j = 0;
            AccountNameFormatter.field_j = 0;
          }
          if (250 < RichTextLayout.field_j) {
            AccountNameFormatter.field_j = -AccountNameFormatter.field_j + 235;
            RichTextLayout.field_j = RichTextLayout.field_j - 250;
          }
          AppletShell.field_b = (9 * AppletShell.field_b + AccountNameFormatter.field_j) / 10;
          var4 = 80;
          var5 = 240;
          if (3 == Slime.field_a) {
            var5 += 30;
            var4 += 40;
          }
          var6_int = this.field_l;
          this.field_l = -12 + (-480 + this.field_g) + 96 + 8;
          this.field_l = this.field_l + this.drawOutlinedHeadingParagraph(80, 16741888, 480, 1, Bounce.field_A[1], this.field_l, 0, 480, 20066, 20) * 20;
          this.field_l = this.field_l + 10;
          this.field_l = this.field_l + this.drawOutlinedHeadingParagraph(80, 16741888, 480, 1, Bounce.field_A[2], this.field_l, 0, 480, 20066, 20) * 20;
          this.field_l = this.field_l + this.drawOutlinedHeadingParagraph(80, 16741888, 480, 1, Bounce.field_A[3], this.field_l, 0, 480, 20066, 20) * 20;
          this.field_l = this.field_l + 10;
          var7 = -this.field_l - 40 + this.field_g;
          this.drawShadedMenuPanel(this.field_l, 80, var7, 4, 480);
          SoftwareRasterizer.setClip(84, this.field_l + 4, 556, -4 + var7 + this.field_l);
          var8 = AppletShell.field_b;
          this.field_l = this.field_l - var8;
          var9 = 6;
          var10 = 120 + (320 - ClientConnectionSupport.field_c.field_t / 2);
          this.field_l = this.field_l + 8;
          ClientConnectionSupport.field_c.draw(var10, var9 + this.field_l);
          this.field_l = this.field_l + this.drawOutlinedHeadingParagraph(60 + (var4 - ResourceArchive.field_e.stringWidth(Bounce.field_A[4]) / 2), 16741888, 480, 1, Bounce.field_A[4], this.field_l, 0, var5, param1 - 16721822, 20) * 20;
          if (Slime.field_a == 3) {
            this.field_l = this.field_l - 6;
          }
          this.field_l = this.field_l + 24;
          var11 = HuffmanDecoder.field_f % 24;
          if (var11 <= 12) {
            MeshMaterial.field_f.draw(var10, var9 + (this.field_l + PackedBitInput.field_a.field_q - MeshMaterial.field_f.field_q));
          } else {
            PackedBitInput.field_a.draw(var10, var9 + this.field_l);
          }
          this.field_l = this.field_l + this.drawOutlinedHeadingParagraph(-(ResourceArchive.field_e.stringWidth(Bounce.field_A[5]) / 2) + var4 + 60, 16741888, 480, 1, Bounce.field_A[5], this.field_l, 0, var5, 20066, 20) * 20;
          this.field_l = this.field_l + 8;
          this.field_l = this.field_l + 12 * this.drawShadowedBodyParagraph(480, 480, -1, 0, 12, 16777215, Bounce.field_A[6], 1, 80, this.field_l);
          if (Slime.field_a == 3) {
            this.field_l = this.field_l - 6;
          }
          this.field_l = this.field_l + 22;
          DisplayNameSelectionPanel.field_F.drawWithOpacity(var10, var9 + this.field_l, (int)(128.0 + 128.0 * Math.sin((double)(HuffmanDecoder.field_f / 4))));
          this.field_l = this.field_l + 20 * this.drawOutlinedHeadingParagraph(var4 + 60 - ResourceArchive.field_e.stringWidth(Bounce.field_A[7]) / 2, 16741888, 480, 1, Bounce.field_A[7], this.field_l, 0, var5, 20066, 20);
          this.field_l = this.field_l + 8;
          this.field_l = this.field_l + this.drawShadowedBodyParagraph(480, 480, -1, 0, 12, 16777215, Bounce.field_A[8], 1, 80, this.field_l) * 12;
          if (Slime.field_a == 3) {
            this.field_l = this.field_l - 6;
          }
          this.field_l = this.field_l + 22;
          StartupAndLoginResources.field_n[HuffmanDecoder.field_f / 8 % 6].draw(var10, var9 + this.field_l);
          this.field_l = this.field_l + 20 * this.drawOutlinedHeadingParagraph(57 + (var4 - ResourceArchive.field_e.stringWidth(Bounce.field_A[9]) / 2), 16741888, 480, 1, Bounce.field_A[9], this.field_l, 0, var5, param1 - 16721822, 20);
          this.field_l = this.field_l + 8;
          this.field_l = this.field_l + this.drawShadowedBodyParagraph(480, 480, -1, 0, 12, 16777215, Bounce.field_A[10], 1, 80, this.field_l) * 12;
          if (Slime.field_a == 3) {
            this.field_l = this.field_l + 4;
          }
          this.field_l = this.field_l + 26;
          MatchingFieldValidator.field_j[HuffmanDecoder.field_f / 8 % 3].draw(var10, this.field_l + var9);
          this.field_l = this.field_l + 20 * this.drawOutlinedHeadingParagraph(-(ResourceArchive.field_e.stringWidth(Bounce.field_A[11]) / 2) + (60 + var4), 16741888, 480, 1, Bounce.field_A[11], this.field_l, 0, var5, 20066, 20);
          this.field_l = this.field_l + 8;
          this.field_l = this.field_l + this.drawShadowedBodyParagraph(480, 480, param1 - 16741889, 0, 12, 16777215, Bounce.field_A[12], 1, 80, this.field_l) * 12;
          this.field_l = this.field_l + 22;
          AccountErrorFactory.field_e[HuffmanDecoder.field_f / 8 % 3].draw(var10, this.field_l + var9);
          this.field_l = this.field_l + 20 * this.drawOutlinedHeadingParagraph(-(ResourceArchive.field_e.stringWidth(Bounce.field_A[13]) / 2) + 60 + var4, 16741888, 480, 1, Bounce.field_A[13], this.field_l, 0, var5, 20066, 20);
          this.field_l = this.field_l + 8;
          this.field_l = this.field_l + 12 * this.drawShadowedBodyParagraph(480, 480, param1 - 16741889, 0, 12, 16777215, Bounce.field_A[14], 1, 80, this.field_l);
          this.field_l = this.field_l + 22;
          field_h[HuffmanDecoder.field_f / 8 % 4].draw(var10, var9 + this.field_l);
          LoadingTextLabels.field_d[0].draw(var10, this.field_l + var9 - LoadingTextLabels.field_d[0].field_q);
          this.field_l = this.field_l + 20 * this.drawOutlinedHeadingParagraph(-(ResourceArchive.field_e.stringWidth(Bounce.field_A[15]) / 2) + (var4 + 60), 16741888, 480, 1, Bounce.field_A[15], this.field_l, 0, var5, param1 ^ 16726114, 20);
          this.field_l = this.field_l + 8;
          this.field_l = this.field_l + this.drawShadowedBodyParagraph(480, 480, param1 ^ -16741889, 0, 12, 16777215, Bounce.field_A[16], 1, 80, this.field_l) * 12;
          this.field_l = this.field_l + 12 * this.drawShadowedBodyParagraph(480, 480, param1 - 16741889, 0, 12, 16777215, Bounce.field_A[17], 1, 80, this.field_l);
          SoftwareRasterizer.resetClip();
          this.field_l = var6_int;
        }
        var4Lifetime1 = 320;
        var5Lifetime1 = param0;
        var18 = this.field_f;
        var6 = var18;
        var6Lifetime1 = var18;
        if (this.field_k.field_b) {
          if (this.field_j &&
            this.field_k.field_n == -1 &&
            var3 != 0) {
            var5Lifetime1 = 16777215;
          }
          if (this.field_m == this.field_k.field_n &&
            var3 != 0) {
            var5Lifetime1 = 16777215;
          }
          if (this.field_i == 7 &&
            !QuickChatPhraseCache.isFullscreenAvailable(DebouncedFieldValidator.field_e, 30256)) {
            var5Lifetime1 = 8930338;
          }
        }
        if (this.field_i == -1) {
          var7Lifetime1 = this.field_g - 35;
          var8Lifetime1 = 295;
          this.drawShadedMenuPanel(var7Lifetime1, 80, var8Lifetime1, 4, 480);
          AccountRequestState.field_b.draw(320 - AccountRequestState.field_b.field_t / 2, this.field_g - 120);
          SoftwareRasterizer.setClip(84, var7Lifetime1 + 4, 556, -4 + (var7Lifetime1 + var8Lifetime1));
        }
        if (this.field_i == 1) {
          stackIn_68_0 = ClientMenuSupport.field_e;
          stackIn_68_1 = 20;
          if (-160 + this.field_g >= 0) {
            stackIn_69_2 = 0;
          } else {
            stackIn_69_2 = -160 + this.field_g;
          }
          ((RgbSprite) (Object) stackIn_68_0).draw(stackIn_68_1, stackIn_69_2);
        }
        if (this.field_i == 13) {
          MenuSelectionInput.field_k.draw(-(MenuSelectionInput.field_k.field_t / 2) + 320, this.field_g - 470);
        }
        if (this.field_i < 0 &&
          ProxyAuthenticationRequiredException.field_c == this.field_i) {
          var6Lifetime1 = Bounce.field_A[18] + var18;
          var19 = var6Lifetime1;
          var6Lifetime1 = var19;
          var5Lifetime1 = 16711680;
        }
        if (this.field_i == 10 &&
          !SpriteButtonStyle.isOfflineMode(767564065)) {
          var19Lifetime1 = TaggedServerDataRequest.field_m;
          var6Lifetime1 = var19Lifetime1;
          var6Lifetime1 = var19Lifetime1;
          ResourceArchive.field_e.drawCentred(var19Lifetime1, -1 + var4Lifetime1, -70 + this.field_g, 0, 0);
          ResourceArchive.field_e.drawCentred(var19Lifetime1, var4Lifetime1, this.field_g - 1 - 70, 0, 0);
          ResourceArchive.field_e.drawCentred(var19Lifetime1, var4Lifetime1, -70 + this.field_g, 16777215, -1);
        }
        if (7 == this.field_i) {
          if (null != DialWidgetRenderer.field_f) {
            var6Lifetime1 = var6Lifetime1 + Bounce.field_A[19];
          } else {
            var6Lifetime1 = var6Lifetime1 + Bounce.field_A[20];
          }
        }
        if (this.field_i == 13) {
          var20 = WeightedObjectCache.field_c;
          var7_ref_String = var20;
          var8Lifetime2 = WeightedObjectCache.field_f.stringWidth(var20);
          var9Lifetime1 = var4Lifetime1;
          if (0 == AccountNameFormatter.field_j) {
            var7_ref_String = FrameTimer.field_b;
            var9Lifetime1 += 150;
          } else {
            var9Lifetime1 -= 150;
          }
          var10Lifetime1 = var9Lifetime1 - var8Lifetime2 / 2;
          var11 = this.field_g - WeightedObjectCache.field_f.field_s - 10;
          var12 = var8Lifetime2;
          var13 = 8 + WeightedObjectCache.field_f.field_s;
          var14 = 16697912;
          if (var10Lifetime1 <= DialogMessagePane.field_C &&
            DialogMessagePane.field_C < var10Lifetime1 + var12 &&
            var11 <= StripedProgressWidget.field_y &&
            var13 + var11 > StripedProgressWidget.field_y &&
            this.field_k.field_o &&
            var3 != 0) {
            if (RasterStateSnapshot.field_m != 0) {
              AccountNameFormatter.field_j = -AccountNameFormatter.field_j + 235;
            }
            var14 = 16777215;
          }
          this.drawOutlinedCenteredText(-10 + this.field_g, var14, var7_ref_String.toUpperCase(), var9Lifetime1, param1 ^ 16720521);
        }
        regionExit1: {
          if (this.field_i != 5) {
            if (this.field_i != 6) {
              if (this.field_i != 12 &&
                10 != this.field_i &&
                this.field_i != 13 && (this.field_i != 4 ||
                this.field_m != 1 ||
                var6Lifetime1 != HighscoresMenuState.field_d) && this.field_i != 14) {
                if (this.field_i == 11 &&
                  !SpriteButtonStyle.isOfflineMode(767564065)) {
                  var7Lifetime2 = WeightedObjectCache.field_f.stringWidth(MenuOverlay.field_d[1]);
                  for (var8Lifetime3 = 0; var8Lifetime3 < 3; var8Lifetime3++) {
                    var4Lifetime1 = 320 + (48 + var7Lifetime2) * (var8Lifetime3 - 1);
                    var26 = MenuOverlay.field_d[var8Lifetime3];
                    var9Lifetime2 = var4Lifetime1 - (var7Lifetime2 / 2 + 5);
                    var10Lifetime2 = this.field_g - (WeightedObjectCache.field_f.field_s + 10);
                    var11 = var7Lifetime2 + 10;
                    var12Lifetime1 = WeightedObjectCache.field_f.field_s;
                    var13Lifetime1 = param0;
                    if (~CipherPacketBuffer.field_k == ~var8Lifetime3) {
                      var13Lifetime1 = 16729088;
                    }
                    var5Lifetime1 = 16741888;
                    if (var9Lifetime2 <= DialogMessagePane.field_C &&
                      var11 + var9Lifetime2 > DialogMessagePane.field_C &&
                      StripedProgressWidget.field_y >= var10Lifetime2 &&
                      StripedProgressWidget.field_y < var10Lifetime2 + var12Lifetime1 &&
                      this.field_k.field_o &&
                      var3 != 0) {
                      this.field_j = true;
                      this.field_k.field_n = this.field_m;
                      var13Lifetime1 = (var13Lifetime1 == 16729088) ? 16746632 : 16777096;
                      if (RasterStateSnapshot.field_m != 0) {
                      }
                    }
                    if (CipherPacketBuffer.field_k == var8Lifetime3) {
                      var5Lifetime1 = 16768544;
                    }
                    boolean decompiledFrameRemainder0 = true;
                    if (this.field_k.field_o &&
                      this.field_k.field_n == this.field_m) {
                      if ((var13Lifetime1 == 16777096 ||
                        var13Lifetime1 == 16746632)) {
                        var5Lifetime1 = 16777215;
                      }
                      decompiledFrameRemainder0 = false;
                    }
                    else {
                      if (this.field_k.field_n == this.field_m && (var13Lifetime1 == 16729088 ||
                        16746632 == var13Lifetime1)) {
                        var5Lifetime1 = 16777215;
                      }
                    }
                    this.drawOutlinedCenteredText(-10 + this.field_g, var5Lifetime1, var26.toUpperCase(), var4Lifetime1, 21641);
                  }
                } else {
                  if (0 <= this.field_i) {
                    this.drawOutlinedCenteredText(this.field_g, var5Lifetime1, var6Lifetime1, var4Lifetime1, 21641);
                  } else {
                    var17 = SecondaryNodeDequeIterator.splitOnCharacter(-108, ',', var6Lifetime1);
                    var25 = var17;
                    if (var17.length <= 2) {
                      discarded$0 = this.drawOutlinedHeadingParagraph(140, var5Lifetime1, 480, 1, var6Lifetime1, this.field_g - 75, 0, 360, 20066, 20);
                    } else {
                      if (var5Lifetime1 == 16741888 &&
                        (this.field_i & 1) == 0) {
                        var5Lifetime1 = 7785983;
                      }
                      if (var17[0].length() <= 4) {
                        WeightedObjectCache.field_f.drawRightAligned(var25[0], var4Lifetime1 - 136, -4 + this.field_g, 0, 0);
                        WeightedObjectCache.field_f.drawRightAligned(var25[0], var4Lifetime1 - 135, this.field_g - 1 - 4, 0, 0);
                        WeightedObjectCache.field_f.drawRightAligned(var25[0], -135 + var4Lifetime1, this.field_g - 4, var5Lifetime1, -1);
                        WeightedObjectCache.field_f.drawString(var25[1], -1 + (var4Lifetime1 - 125), -4 + this.field_g, 0, 0);
                        WeightedObjectCache.field_f.drawString(var25[1], -125 + var4Lifetime1, -4 + (-1 + this.field_g), 0, 0);
                        WeightedObjectCache.field_f.drawString(var25[1], var4Lifetime1 - 125, this.field_g - 4, var5Lifetime1, -1);
                      } else {
                        WeightedObjectCache.field_f.drawRightAligned(var17[0], -135 + (var4Lifetime1 - 1), -4 + this.field_g, 0, 0);
                        WeightedObjectCache.field_f.drawRightAligned(var17[0], var4Lifetime1 - 135, this.field_g - 1 - 4, 0, 0);
                        WeightedObjectCache.field_f.drawRightAligned(var17[0], var4Lifetime1 - 135, this.field_g - 4, var5Lifetime1, -1);
                        WeightedObjectCache.field_f.drawString(var17[1], var4Lifetime1 - 125 - 1, -4 + this.field_g, 0, 0);
                        WeightedObjectCache.field_f.drawString(var17[1], -125 + var4Lifetime1, this.field_g - 5, 0, 0);
                        WeightedObjectCache.field_f.drawString(var17[1], -125 + var4Lifetime1, this.field_g - 4, var5Lifetime1, -1);
                      }
                      WeightedObjectCache.field_f.drawString(var25[2], 75 + var4Lifetime1 - 1, -4 + this.field_g, 0, 0);
                      WeightedObjectCache.field_f.drawString(var25[2], 75 + var4Lifetime1, -4 + (-1 + this.field_g), 0, 0);
                      WeightedObjectCache.field_f.drawString(var25[2], var4Lifetime1 + 75, this.field_g - 4, var5Lifetime1, -1);
                    }
                    if ((this.field_i == -10)) {
                      SoftwareRasterizer.resetClip();
                    }
                  }
                }
                break regionExit1;
              }
              var7Lifetime2 = WeightedObjectCache.field_f.stringWidth(var6Lifetime1);
              var8Lifetime3Lifetime1 = -(var7Lifetime2 / 2) + var4Lifetime1;
              var9Lifetime2Lifetime1 = -WeightedObjectCache.field_f.field_s + this.field_g - 10;
              var10Lifetime2Lifetime1 = var7Lifetime2;
              var11 = 8 + WeightedObjectCache.field_f.field_s;
              if (DialogMessagePane.field_C >= var8Lifetime3Lifetime1 &&
                DialogMessagePane.field_C < var8Lifetime3Lifetime1 + var10Lifetime2Lifetime1 &&
                StripedProgressWidget.field_y >= var9Lifetime2Lifetime1 &&
                var11 + var9Lifetime2Lifetime1 > StripedProgressWidget.field_y &&
                this.field_k.field_o &&
                var3 != 0) {
                this.field_k.field_n = this.field_m;
                this.field_j = true;
                if (RasterStateSnapshot.field_m == 0) {
                }
              }
              this.drawOutlinedCenteredText(this.field_g - 10, var5Lifetime1, var6Lifetime1.toUpperCase(), var4Lifetime1, 21641);
            } else {
              if (!MouseInputHandler.field_a &&
                param0 == var5Lifetime1) {
                var5Lifetime1 = 8930338;
              }
              this.drawOutlinedCenteredText(this.field_g, var5Lifetime1, var6Lifetime1, var4Lifetime1 - WeightedObjectCache.field_f.stringWidth(var6Lifetime1) / 2 - 35, 21641);
              var23 = "----------------";
              var6Lifetime1 = var23;
              this.drawOutlinedCenteredText(2 + this.field_g, var5Lifetime1, var6Lifetime1, -35 + (WeightedObjectCache.field_f.stringWidth(var23) / 2 + var4Lifetime1), 21641);
              var24 = "l";
              var6Lifetime1 = var24;
              var7Lifetime2 = DefaultTextWidgetRenderer.field_a / 2 + var4Lifetime1;
              this.drawOutlinedCenteredText(this.field_g, var5Lifetime1, var6Lifetime1, var7Lifetime2 + WeightedObjectCache.field_f.stringWidth(var24) / 2 - 35, param1 - 16720247);
            }
          } else {
            if (!InteractiveWidget.field_x &&
              param0 == var5Lifetime1) {
              var5Lifetime1 = 8930338;
            }
            this.drawOutlinedCenteredText(this.field_g, var5Lifetime1, var6Lifetime1, -35 + (var4Lifetime1 - WeightedObjectCache.field_f.stringWidth(var6Lifetime1) / 2), 21641);
            var21 = "----------------";
            var6Lifetime1 = var21;
            this.drawOutlinedCenteredText(this.field_g + 2, var5Lifetime1, var6Lifetime1, WeightedObjectCache.field_f.stringWidth(var21) / 2 + (var4Lifetime1 - 35), 21641);
            var22 = "l";
            var6Lifetime1 = var22;
            var7Lifetime2 = DiskArchiveRequest.field_w / 2 + var4Lifetime1;
            this.drawOutlinedCenteredText(this.field_g, var5Lifetime1, var6Lifetime1, -35 + var7Lifetime2 + WeightedObjectCache.field_f.stringWidth(var22) / 2, param1 - 16720247);
          }
        }
        if (12 == this.field_i) {
          AccountServiceResponseHandler.field_a.draw(-(AccountServiceResponseHandler.field_a.field_t / 2) + 320, -430 + this.field_g);
          discarded$1 = new RgbSprite(32, 32);
          ClientClock.field_b = -1;
          var7Lifetime3 = 140;
          var7Lifetime3Lifetime1 = 144;
          var8Lifetime4 = this.field_g - 318;
          if (0 < PostLoginMessageDialog.field_a) {
            stackIn_180_0 = PostLoginMessageDialog.field_a;
          } else {
            if (!SpriteButtonStyle.isOfflineMode(767564065)) {
              stackIn_180_0 = TextHotspotBounds.field_g;
            } else {
              stackIn_180_0 = 0;
            }
          }
          var9Lifetime3 = stackIn_180_0;
          var8Lifetime4 -= 24;
          if (!SectorCacheStore.isFeatureEnabled(0, (byte) 88) &&
            (var9Lifetime3 & 512) <= 0) {
            this.drawShadedMenuPanel(-6 + (var8Lifetime4 - 4), -4 + var7Lifetime3Lifetime1 - 6, 53, 4, 373);
          } else {
            var7Lifetime3Lifetime1 -= 20;
            this.drawShadedMenuPanel(-6 + var8Lifetime4 - 4, -6 + (var7Lifetime3Lifetime1 - 4), 53, 4, 413);
          }
          var10Lifetime3 = -WeightedObjectCache.field_f.field_s + (-228 + this.field_g);
          this.drawShadedMenuPanel(var10Lifetime3 - 5, 75, 3 * WeightedObjectCache.field_f.field_s + 138, 4, 490);
          if (PostLoginMessageDialog.field_a <= 0) {
            var28 = Bounce.field_A[25];
            this.drawOutlinedCenteredText(-272 + this.field_g, 16777215, var28, 320, 21641);
          } else {
            var27 = Bounce.field_A[24];
            this.drawOutlinedCenteredText(-44 + this.field_g - 228, 16777215, var27, 320, 21641);
          }
          var10Lifetime3Lifetime1 = 1;
          for (var11 = 0; EmailValidationError.field_b.length > var11; var11++) {
            var12Lifetime2 = 1;
            if (var11 == 9 &&
              (var9Lifetime3 & 1 << var11) == 0 &&
              !SectorCacheStore.isFeatureEnabled(0, (byte) 88)) {
              var12Lifetime2 = 0;
            }
            regionExit2: {
              if (var12Lifetime2 != 0) {
                var13Lifetime2 = 0;
                if (var7Lifetime3Lifetime1 <= DialogMessagePane.field_C &&
                  DialogMessagePane.field_C <= var7Lifetime3Lifetime1 + 32 &&
                  var8Lifetime4 <= StripedProgressWidget.field_y &&
                  StripedProgressWidget.field_y <= var8Lifetime4 + 32) {
                  ClientClock.field_b = var11;
                  var13Lifetime2 = 2;
                }
                if (PlayfieldPlatforms.field_a == var11) {
                  var13Lifetime2 = 2;
                  SoftwareRasterizer.fillCircle(var7Lifetime3Lifetime1 + 16, 16 + var8Lifetime4, 20, 0);
                  SoftwareRasterizer.fillCircle(16 + var7Lifetime3Lifetime1, 16 + var8Lifetime4, 18, 16741888);
                  SoftwareRasterizer.fillCircle(16 + var7Lifetime3Lifetime1, var8Lifetime4 + 16, 16, 0);
                }
                if ((var9Lifetime3 & 1 << var11) == 0) {
                  if (PostLoginMessageDialog.field_a > 0) {
                    break regionExit2;
                  }
                  LeaderboardMenuState.field_c.drawDownscaledAreaAveraged(-var13Lifetime2 + var7Lifetime3Lifetime1, -var13Lifetime2 + var8Lifetime4, 32 + var13Lifetime2 * 2, var13Lifetime2 * 2 + 32);
                } else {
                  DualLinkNode.field_h[var11].drawDownscaledAreaAveraged(var7Lifetime3Lifetime1 - var13Lifetime2, -var13Lifetime2 + var8Lifetime4, 32 + var13Lifetime2 * 2, 2 * var13Lifetime2 + 32);
                }
                if (var11 == PlayfieldPlatforms.field_a ||
                  !(DialogMessagePane.field_C < var7Lifetime3Lifetime1) &&
                  !(DialogMessagePane.field_C > 32 + var7Lifetime3Lifetime1) &&
                  !(var8Lifetime4 > StripedProgressWidget.field_y) &&
                  !(StripedProgressWidget.field_y > var8Lifetime4 + 32) &&
                  -1 == PlayfieldPlatforms.field_a) {
                  this.drawOutlinedCenteredText(-228 + this.field_g, 16741888, EmailValidationError.field_b[var11], 400, 21641);
                  var10Lifetime3Lifetime1 = 0;
                  if ((1 << var11 & var9Lifetime3) != 0) {
                    this.drawOutlinedCenteredText(WeightedObjectCache.field_f.field_s + this.field_g - 228, 16741888, NineSliceSprite.field_f, 400, 21641);
                  } else {
                    this.drawOutlinedCenteredText(WeightedObjectCache.field_f.field_s + (-228 + this.field_g), 16711680, GameLoginHandshake.field_c, 400, 21641);
                  }
                  var14Lifetime1 = this.field_g + (-228 + 4 * WeightedObjectCache.field_f.field_s / 2);
                  if ((var9Lifetime3 & 1 << var11) == 0) {
                    LeaderboardMenuState.field_c.draw(112, -36 + (1 + var14Lifetime1));
                  } else {
                    DualLinkNode.field_h[var11].draw(112, 1 + (var14Lifetime1 - 36));
                  }
                  var15 = 0;
                  if (Slime.field_a == 3) {
                    var15 += 20;
                  }
                  var14Lifetime1 = var14Lifetime1 + 20 * this.drawOutlinedHeadingParagraph(240 - var15 + 30, 8840959, 480, 1, AchievementDescriptions.field_a[var11], var14Lifetime1, 0, -300 + (560 + var15 * 2), 20066, 20);
                  var14Lifetime1 += 10;
                  var14Lifetime1 = var14Lifetime1 + this.drawOutlinedHeadingParagraph(270, 8840959, 480, 1, BufferedRandomAccessFile.replaceIndexedTextPlaceholders(BufferedRandomAccessFile.field_g, new String[]{Integer.toString(PasswordValidator.field_j[var11])}, (byte) -126), var14Lifetime1, 0, 260, 20066, 20) * 20;
                  var14Lifetime1 = var14Lifetime1 + this.drawOutlinedHeadingParagraph(270, 8840959, 480, 1, BufferedRandomAccessFile.replaceIndexedTextPlaceholders(AsyncAssetDownload.field_m, new String[]{Integer.toString(AlphaWidgetContainer.field_A[var11])}, (byte) -126), var14Lifetime1, 0, 260, 20066, 20) * 20;
                }
                var7Lifetime3Lifetime1 += 40;
              }
            }
          }
          if (var10Lifetime3Lifetime1 != 0) {
            var11 = -228 + this.field_g;
            var11 = var11 + WeightedObjectCache.field_f.field_s;
            if (Slime.field_a == 0) {
              this.drawOutlinedCenteredText(var11, 16741888, LoginScreenController.field_b, 320, param1 ^ 16720521);
            } else {
              WeightedObjectCache.field_f.drawParagraph(LoginScreenController.field_b, 128, var11, 384, 256, 16741888, -1, 1, 0, 20);
            }
            if (SpriteButtonStyle.isOfflineMode(767564065)) {
              var11 += 40;
            }
          }
        }
    }

    final boolean updateAnimationAndPointer(boolean param0, byte param1) {
        boolean stackIn_29_0 = false;
        int stackIn_65_0 = 0;
        int stackIn_68_1 = 0;
        int stackIn_73_0 = 0;
        int stackIn_74_1 = 0;
        int stackIn_78_1 = 0;
        int stackIn_81_0 = 0;
        int stackIn_82_1 = 0;
        int stackIn_86_1 = 0;
        boolean stackIn_93_0 = false;
        int var3;
        int var4;
        int var5;
        int var6;
        int var7;
        int var8;
        int var9;
        var3 = WeightedObjectCache.field_f.stringWidth(this.field_f) + 32;
        if (this.field_i == 11) {
          var3 = 512;
        }
        if (this.field_i == 5 ||
          this.field_i == 6) {
          var3 = 270;
        }
        var4 = this.field_l;
        if (!param0) {
          var4 = -40;
          if (this.field_i < 0) {
            var4 -= 320;
          }
        }
        if (var4 > this.field_g) {
          this.field_d = this.field_d + 2.0;
        }
        if (this.field_g > var4) {
          this.field_d = this.field_d - 2.0;
        }
        this.field_d = 9.0 * this.field_d / 10.0;
        if (0.5 > Math.abs(this.field_d)) {
          this.field_d = 0.0;
        }
        if (param1 != -72) {
          field_b = (int[]) null;
        }
        if (0.0 > this.field_d) {
          this.field_d = this.field_d + 0.5;
        }
        if (0.0 < this.field_d) {
          this.field_d = this.field_d - 0.5;
        }
        this.field_g = (int)((double)this.field_g + this.field_d);
        if (!param0) {
          stackIn_29_0 = !(-10 >= this.field_g);
          return stackIn_29_0;
        }
        if (this.field_i >= 0) {
          if (this.field_k.field_o &&
            RasterStateSnapshot.field_m == 0) {
            this.field_j = false;
          }
          if (DialogMessagePane.field_C > 320 - var3 / 2 &&
            DialogMessagePane.field_C < 320 + var3 / 2 &&
            -WeightedObjectCache.field_f.field_s + this.field_g < StripedProgressWidget.field_y &&
            this.field_g > StripedProgressWidget.field_y &&
            RasterStateSnapshot.field_m == 0 &&
            this.field_k.field_o) {
            this.field_k.field_n = this.field_m;
            this.field_j = true;
          }
        }
        if (12 == this.field_i ||
          this.field_i == 10 ||
          this.field_i == 13) {
          var5 = WeightedObjectCache.field_f.stringWidth(this.field_f);
          var6 = 320 - var5 / 2;
          var7 = this.field_g - WeightedObjectCache.field_f.field_s;
          var8 = var5;
          var9 = WeightedObjectCache.field_f.field_s;
          if (var6 <= DialogMessagePane.field_C &&
            DialogMessagePane.field_C < var6 + var8 &&
            StripedProgressWidget.field_y >= var7 &&
            StripedProgressWidget.field_y < var7 + var9 &&
            this.field_k.field_o &&
            RasterStateSnapshot.field_m == 0) {
            this.field_j = true;
            this.field_k.field_n = this.field_m;
          }
        }
        boolean decompiledFrameRemainder2 = true;
        if (param0 &&
          this.field_j) {
          if (this.field_i != 5 &&
            this.field_i != 6) {
            if ((SectorCacheStore.field_e == 1)) {
              this.applyMenuAction(0, (byte) 114, true);
            }
            decompiledFrameRemainder2 = false;
          }
          else {
            if (RasterStateSnapshot.field_m == 1) {
              boolean decompiledFrameRemainder1 = true;
              boolean decompiledFrameRemainder0 = true;
              stackIn_65_0 = 0;
              if (this.field_i == 5) {
                decompiledFrameRemainder0 = !(InteractiveWidget.field_x);
              } else {
                decompiledFrameRemainder0 = !(MouseInputHandler.field_a);
              }
              if (decompiledFrameRemainder0) {
                stackIn_68_1 = 1;
                decompiledFrameRemainder1 = false;
              }
              if (decompiledFrameRemainder1) {
                stackIn_68_1 = 0;
              }
              if (stackIn_65_0 != stackIn_68_1) {
                this.applyMenuAction(0, (byte) 104, true);
              }
              stackIn_73_0 = -320 + (DialogMessagePane.field_C + 33);
              if (this.field_i != 5) {
                stackIn_74_1 = DefaultTextWidgetRenderer.field_a;
              } else {
                stackIn_74_1 = DiskArchiveRequest.field_w;
              }
              if (stackIn_73_0 < stackIn_74_1 / 2) {
                if (this.field_i == 5) {
                  stackIn_78_1 = DiskArchiveRequest.field_w;
                } else {
                  stackIn_78_1 = DefaultTextWidgetRenderer.field_a;
                }
                this.applyMenuAction(-(stackIn_78_1 / 2) + (35 + DialogMessagePane.field_C) - 322, (byte) -51, true);
              }
              stackIn_81_0 = DialogMessagePane.field_C - 320 + 33;
              if (this.field_i != 5) {
                stackIn_82_1 = DefaultTextWidgetRenderer.field_a;
              } else {
                stackIn_82_1 = DiskArchiveRequest.field_w;
              }
              if (stackIn_81_0 > stackIn_82_1 / 2) {
                if (this.field_i == 5) {
                  stackIn_86_1 = DiskArchiveRequest.field_w;
                } else {
                  stackIn_86_1 = DefaultTextWidgetRenderer.field_a;
                }
                this.applyMenuAction(-(stackIn_86_1 / 2) + (2 + (-320 + DialogMessagePane.field_C)) + 35, (byte) 84, true);
              }
            }
          }
        }
        stackIn_93_0 = !(this.field_g <= -10);
        return stackIn_93_0;
    }

    public static void clearStaticReferences(int param0) {
        if (param0 >= -68) {
          return;
        }
        field_b = null;
        field_a = null;
        field_h = null;
        field_e = null;
    }

    BouncedownMenuEntry(int param0, int param1, String param2, int param3, BouncedownMenu param4) {
        try {
          this.field_k = param4;
          this.field_i = param3;
          this.field_f = param2;
          param1 += 128;
          this.field_g = -100;
          this.field_l = param1;
          this.field_d = (double)(-(480 - param1)) / 10.0;
          this.field_m = param0;
          this.field_j = false;
        } catch (RuntimeException runtimeException) {
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) runtimeException), "nk.<init>(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ',' + param3 + ',' + (param4 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_b = new int[8192];
        field_e = "Suggested names: ";
    }
}
