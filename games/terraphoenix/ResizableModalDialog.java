/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class ResizableModalDialog extends ModalDialog {
    private int field_P;
    private int field_T;
    private int field_S;
    static boolean field_R;
    private int field_Q;
    private int field_V;
    private int field_U;

    final void resizeDialog(int param0, int param1, int param2, byte param3) {
        if (param0 <= 0) {
          this.setCenteredSize(98, param2, param1);
          return;
        }
        this.field_S = this.width;
        if (param3 != -80) {
          return;
        }
        this.field_P = param1;
        this.field_Q = this.height;
        this.field_U = param2;
        this.field_T = param0;
        this.field_V = 0;
    }

    ResizableModalDialog(ModalDialogHost param0, int param1, int param2) {
        super(param0, param1, param2);
        this.field_T = 0;
        this.field_V = 0;
    }

    void resizeCompleted(byte param0) {
        if (param0 != 109) {
          this.field_U = 62;
        }
    }

    static int bitwiseOr(int param0, int param1) {
        return param0 | param1;
    }

    final static int updateMembershipSlides(byte param0, boolean param1) {
        int stackIn_61_0 = 0;
        int stackIn_65_0 = 0;
        int stackIn_68_0 = 0;
        int stackIn_73_0 = 0;
        int stackIn_76_0 = 0;
        int stackIn_79_0 = 0;
        int stackIn_81_0 = 0;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        var5 = Terraphoenix.field_V;
        try {
          ArchiveProvider.field_d = ArchiveProvider.field_d + 65536;
          while (65536 <= MembershipOfferParameters.multiplyFixed16(ArchiveProvider.field_d, -117, ByteStorage.field_e)) {
            ClientException.field_e = ClientException.field_e + 1;
            ArchiveProvider.field_d = ArchiveProvider.field_d - ByteStorage.field_e;
          }
          if (param0 > -100) {
            field_R = false;
          }
          var2_int = -1;
          if (SquadInventory.field_f == null) {
            if (ArchiveLoadProgress.field_l != null) {
              var2_int = ArchiveLoadProgress.field_l.length;
            }
          } else {
            var2_int = SquadInventory.field_f.length;
          }
          if (-1 != var2_int) {
            boolean decompiledFrameRemainder0 = true;
            if (ByteStorage.field_f > ProgressSubmission.field_p) {
              ProgressSubmission.field_p = ProgressSubmission.field_p + 1;
              if (ByteStorage.field_c < ProgressSubmission.field_p && (null == SquadInventory.field_f ||
                null == SquadInventory.field_f[ProgressSubmission.field_q])) {
                ProgressSubmission.field_p = ProgressSubmission.field_p - 1;
                decompiledFrameRemainder0 = false;
              }
              else {
                if (ProgressSubmission.field_p >= ByteStorage.field_f &&
                  SquadInventory.field_f[(1 + ProgressSubmission.field_q) % var2_int] == null) {
                  ProgressSubmission.field_p = ProgressSubmission.field_p - 1;
                }
              }
            }
            if (ByteStorage.field_f <= ProgressSubmission.field_p) {
              AchievementNotification.field_h = ProgressSubmission.field_q;
              if (BattleSpriteRasterizer.field_c) {
                ProgressSubmission.field_q = ProgressSubmission.field_q + 1;
                if (var2_int <= ProgressSubmission.field_q) {
                  ProgressSubmission.field_q = ProgressSubmission.field_q - var2_int;
                }
              } else {
                ProgressSubmission.field_q = ProgressSubmission.field_q - 1;
                if (ProgressSubmission.field_q < 0) {
                  ProgressSubmission.field_q = ProgressSubmission.field_q + var2_int;
                }
              }
              ProgressSubmission.field_p = ProgressSubmission.field_p - ByteStorage.field_f;
            }
            if (ByteStorage.field_c < ProgressSubmission.field_p) {
              BattleSpriteRasterizer.field_c = true;
            }
          }
          if (AccountConnectionState.field_a != null) {
            var3 = 357 - AccountConnectionState.field_a.field_u / 2;
            var4 = 0;
            if (DiskArchiveRequest.field_I != 0 &&
              StartupMeshRenderer.field_c > var3 &&
              StartupMeshRenderer.field_c < var3 + AccountConnectionState.field_a.field_t) {
              if (-AccountConnectionState.field_a.field_r + 269 < AccountFormLabels.field_c &&
                AccountFormLabels.field_c < 269) {
                var4 = 1;
                BattleSpriteRasterizer.field_c = false;
                ProgressSubmission.field_p = ByteStorage.field_f;
              }
              if (586 < AccountFormLabels.field_c &&
                AccountConnectionState.field_a.field_r + 586 > AccountFormLabels.field_c) {
                BattleSpriteRasterizer.field_c = true;
                ProgressSubmission.field_p = ByteStorage.field_f;
                var4 = 1;
              }
            }
            if (var4 == 0 &&
              ByteStorage.field_c < ProgressSubmission.field_p &&
              MouseWheelInput.field_b > var3 &&
              AccountConnectionState.field_a.field_t + var3 > MouseWheelInput.field_b) {
              if (DisplayMode.field_j > 269 - AccountConnectionState.field_a.field_r &&
                269 > DisplayMode.field_j) {
                ProgressSubmission.field_p = ByteStorage.field_c;
              }
              if (586 < DisplayMode.field_j &&
                DisplayMode.field_j < AccountConnectionState.field_a.field_r + 586) {
                ProgressSubmission.field_p = ByteStorage.field_c;
              }
            }
          }
          if (!param1) {
            return 0;
          }
          ProgressMessageDialog.field_ob.updatePointerSelection(MembershipMenuHelpers.findMembershipButtonAt(10472, DisplayMode.field_j, MouseWheelInput.field_b), 127, MembershipMenuHelpers.findMembershipButtonAt(10472, AccountFormLabels.field_c, StartupMeshRenderer.field_c));
          if (ProgressMessageDialog.field_ob.isClickOrConfirmRequested((byte) -121)) {
            if (0 == ProgressMessageDialog.field_ob.field_h) {
              stackIn_61_0 = 3;
              return stackIn_61_0;
            }
            if (ProgressMessageDialog.field_ob.field_h == 1) {
              stackIn_65_0 = 2;
              return stackIn_65_0;
            }
          }
          stackIn_68_0 = 1;
          while (true) {
            if (!DefaultTextWidgetRenderer.pollKeyboardEvent(stackIn_68_0)) {
              stackIn_81_0 = 0;
              return stackIn_81_0;
            }
            ProgressMessageDialog.field_ob.handleHorizontalSelectionKey((byte) -125, 0);
            if (ProgressMessageDialog.field_ob.isClickOrConfirmRequested((byte) -121)) {
              if (ProgressMessageDialog.field_ob.field_h == 0) {
                stackIn_73_0 = 3;
                return stackIn_73_0;
              }
              if (ProgressMessageDialog.field_ob.field_h == 1) {
                stackIn_76_0 = 1;
                return stackIn_76_0;
              }
            }
            if (KeyboardState.field_c != 13) {
              stackIn_68_0 = 1;
              continue;
            }
            break;
          }
          stackIn_79_0 = 1;
          return stackIn_79_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw WeightedObjectCache.wrapException((Throwable) ((Object) var2), "ei.GB(" + param0 + ',' + param1 + ')');
        }
    }

    boolean snapDialogAnimation(int param0) {
        int var2 = -90 % ((param0 + 2) / 63);
        this.finishResize(-2065096856);
        return super.snapDialogAnimation(-127);
    }

    void drawDialogBackground(int param0, int param1, byte param2) {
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
        int var15;
        int var16;
        Object var17;
        int var4Lifetime1;
        int var4Lifetime2;
        int var5Lifetime1;
        int var5Lifetime2;
        int var6Lifetime1;
        int var6Lifetime2;
        int var7Lifetime1;
        int var7Lifetime2;
        int var8Lifetime1;
        int var8Lifetime2;
        int var9Lifetime1;
        int var9Lifetime2;
        int var13Lifetime1;
        int var14Lifetime1;
        int var15Lifetime1;
        int var13Lifetime2;
        var16 = Terraphoenix.field_V;
        SoftwareRasterizer.fillRectangleVerticalGradient(6 + param0, param1 + 35, this.width - 12, this.height - 40, 2105376, 0);
        var4 = 35;
        var5 = 211;
        var6 = 194;
        var7 = 0;
        var8 = param1;
        while (var7 < var4) {
          if (var8 >= SoftwareRasterizer.field_d &&
            var8 < SoftwareRasterizer.field_c) {
            regionExit1: {
              regionExit2: {
                var9 = (var6 - var5) * var7 / var4 + var5;
                var10 = 0;
                var11 = this.width;
                if (var7 <= 20) {
                  while (var10 <= 20) {
                    var12 = (-var7 + 20) * (20 - var7) + (20 - var10) * (20 - var10);
                    if (var12 <= 462) {
                      if (var12 < 420) {
                        if (var7 > 20) {
                          break regionExit1;
                        }
                        var12 = var11;
                        var11 -= 21;
                        var13 = 0;
                        while (var13 <= 20) {
                          var14 = var13 * var13 + (-var7 + 20) * (20 - var7);
                          if (462 < var14) {
                            break;
                          }
                          if (var14 >= 420) {
                            var15 = (462 - var14) * var9 / 42;
                            var15 = var15 | (var15 << 8 | var15 << 16);
                            SoftwareRasterizer.field_i[SoftwareRasterizer.field_k * var8 + param0 + var11] = var15;
                          } else {
                            var12 = 1 + var11;
                          }
                          var13++;
                          var11++;
                        }
                        break regionExit2;
                      }
                      var13Lifetime2 = (-var12 + 462) * var9 / 42;
                      var13Lifetime2 = var13Lifetime2 | (var13Lifetime2 << 16 | var13Lifetime2 << 8);
                      SoftwareRasterizer.field_i[param0 + (var8 * SoftwareRasterizer.field_k + var10)] = var13Lifetime2;
                    }
                    var10++;
                  }
                }
                if (var7 > 20) {
                  break regionExit1;
                }
                var12 = var11;
                var11 -= 21;
                var13Lifetime1 = 0;
                while (var13Lifetime1 <= 20) {
                  var14Lifetime1 = var13Lifetime1 * var13Lifetime1 + (-var7 + 20) * (20 - var7);
                  if (462 < var14Lifetime1) {
                    break;
                  }
                  if (var14Lifetime1 >= 420) {
                    var15Lifetime1 = (462 - var14Lifetime1) * var9 / 42;
                    var15Lifetime1 = var15Lifetime1 | (var15Lifetime1 << 8 | var15Lifetime1 << 16);
                    SoftwareRasterizer.field_i[SoftwareRasterizer.field_k * var8 + param0 + var11] = var15Lifetime1;
                  } else {
                    var12 = 1 + var11;
                  }
                  var13Lifetime1++;
                  var11++;
                }
              }
              var11 = var12;
            }
            var9 = var9 | (var9 << 16 | var9 << 8);
            SoftwareRasterizer.drawHorizontalLine(param0 + var10, var8, -var10 + var11, var9);
          }
          var7++;
          var8++;
        }
        if (param2 != 82) {
          var17 = (Object) null;
          ResizableModalDialog.extractBytes((Object) null, false, true);
        }
        var6Lifetime1 = 169;
        var5Lifetime1 = 194;
        var4Lifetime1 = 22;
        var7Lifetime1 = 0;
        var8Lifetime1 = 35 + param1;
        while (var4Lifetime1 > var7Lifetime1) {
          var9Lifetime1 = var7Lifetime1 * (-var5Lifetime1 + var6Lifetime1) / var4Lifetime1 + var5Lifetime1;
          var9Lifetime1 = var9Lifetime1 | (var9Lifetime1 << 8 | var9Lifetime1 << 16);
          SoftwareRasterizer.drawHorizontalLine(param0, var8Lifetime1, 6, var9Lifetime1);
          SoftwareRasterizer.drawHorizontalLine(this.width + (param0 - 6), var8Lifetime1, 6, var9Lifetime1);
          var7Lifetime1++;
          var8Lifetime1++;
        }
        AchievementNotification.field_o.draw(this.width + param0 - 90, 10 + param1);
        AccountIdentifier.drawHorizontalThreeSlice(param1 + 35, BattleState.field_p, 5 + param0, 121, this.width - 10);
        AccountIdentifier.drawHorizontalThreeSlice(-22 + (this.height + param1), CampaignSaveQueue.field_f, param0, 126, this.width);
        var4Lifetime2 = this.height - 79;
        var5Lifetime2 = 169;
        var6Lifetime2 = 127;
        var7Lifetime2 = 0;
        var8Lifetime2 = 57 + param1;
        while (var7Lifetime2 < var4Lifetime2) {
          var9Lifetime2 = (-var5Lifetime2 + var6Lifetime2) * var7Lifetime2 / var4Lifetime2 + var5Lifetime2;
          var9Lifetime2 = var9Lifetime2 | (var9Lifetime2 << 16 | var9Lifetime2 << 8);
          SoftwareRasterizer.drawHorizontalLine(param0, var8Lifetime2, 6, var9Lifetime2);
          SoftwareRasterizer.drawHorizontalLine(-6 + (param0 + this.width), var8Lifetime2, 6, var9Lifetime2);
          var8Lifetime2++;
          var7Lifetime2++;
        }
    }

    final static void attachMouseListeners(java.awt.Component param0, int param1) {
        try {
          param0.addMouseListener(ClientSharedState.mouseHandler);
          if (param1 != -24289) {
            String var3 = (String) null;
            ResizableModalDialog.getOrRefreshAccountTextValidation(-4, (String) null);
          }
          param0.addMouseMotionListener(ClientSharedState.mouseHandler);
          param0.addFocusListener(ClientSharedState.mouseHandler);
        } catch (RuntimeException runtimeException) {
          throw WeightedObjectCache.wrapException((Throwable) ((Object) runtimeException), "ei.HB(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    void finishResize(int param0) {
        if (param0 != -2065096856) {
          java.awt.Component var3 = (java.awt.Component) null;
          ResizableModalDialog.attachMouseListeners((java.awt.Component) null, -28);
        }
        if (0 >= this.field_T) {
          return;
        }
        this.setCenteredSize(98, this.field_U, this.field_P);
        this.field_T = 0;
        this.resizeCompleted((byte) 109);
    }

    boolean advanceDialogAnimation(byte param0) {
        int var2 = 0;
        int var3 = 0;
        int fieldTemp$0 = 0;
        int var4 = 0;
        int var5 = 0;
        if (param0 != -121) {
          Object var6 = (Object) null;
          ResizableModalDialog.extractBytes((Object) null, true, false);
        }
        if (this.field_T > 0) {
          var2 = this.field_P;
          var3 = this.field_U;
          fieldTemp$0 = this.field_V + 1;
          this.field_V = this.field_V + 1;
          if (fieldTemp$0 >= this.field_T) {
            this.field_T = 0;
            this.resizeCompleted((byte) 109);
          } else {
            var4 = this.field_V * (this.field_T * 2 - this.field_V);
            var5 = this.field_T * this.field_T;
            var3 = this.field_Q + (this.field_U - this.field_Q) * var4 / var5;
            var2 = var4 * (-this.field_S + this.field_P) / var5 + this.field_S;
          }
          this.setCenteredSize(98, var3, var2);
        }
        return super.advanceDialogAnimation((byte) -121);
    }

    final static TextValidationResult getOrRefreshAccountTextValidation(int param0, String param1) {
        int var2_int = 0;
        RuntimeException var2 = null;
        TextValidationResult stackIn_5_0 = null;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var2_int = -124 % ((param0 - 26) / 49);
          if (FrameTimer.field_a.hasValidationResponse(-71) &&
            !param1.equals(FrameTimer.field_a.getSubmittedText(-110))) {
            FrameTimer.field_a = UiWidget.createAccountTextValidation(param1, 20);
          }
          stackIn_5_0 = FrameTimer.field_a;
          return stackIn_5_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_8_0 = var2;
          stackIn_8_1 = new StringBuilder().append("ei.AC(").append(param0).append(',');
          if (param1 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(')').toString());
        }
    }

    final static byte[] extractBytes(Object param0, boolean param1, boolean param2) {
        byte[] var3 = null;
        RuntimeException var3_ref = null;
        ByteStorage var4 = null;
        byte[] stackIn_2_0 = null;
        byte[] stackIn_9_0 = null;
        byte[] stackIn_11_0 = null;
        byte[] stackIn_14_0 = null;
        RuntimeException stackIn_18_0 = null;
        StringBuilder stackIn_18_1 = null;
        String stackIn_19_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param2) {
            stackIn_2_0 = (byte[]) null;
            return stackIn_2_0;
          }
          if (param0 == null) {
            return null;
          }
          if (!(param0 instanceof byte[])) {
            if (!(param0 instanceof ByteStorage)) {
              throw new IllegalArgumentException();
            }
            var4 = (ByteStorage) (param0);
            stackIn_14_0 = var4.getBytes(false);
            return stackIn_14_0;
          }
          var3 = (byte[]) (param0);
          if (!param1) {
            stackIn_11_0 = var3;
            return stackIn_11_0;
          }
          stackIn_9_0 = MembershipOfferParameters.copyBytes(0, var3);
          return stackIn_9_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_18_0 = var3_ref;
          stackIn_18_1 = new StringBuilder().append("ei.CC(");
          if (param0 == null) {
            stackIn_19_2 = "null";
          } else {
            stackIn_19_2 = "{...}";
          }
          throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_18_0), ((StringBuilder) (Object) stackIn_18_1).append(stackIn_19_2).append(',').append(param1).append(',').append(param2).append(')').toString());
        }
    }

    static {
        field_R = true;
    }

    /* Full JVM integer arguments; original narrow signature preserved. */
    final static int updateMembershipSlidesWithIntGuard(int param0, boolean param1) {
        int stackIn_61_0 = 0;
        int stackIn_65_0 = 0;
        int stackIn_68_0 = 0;
        int stackIn_73_0 = 0;
        int stackIn_76_0 = 0;
        int stackIn_79_0 = 0;
        int stackIn_81_0 = 0;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        var5 = Terraphoenix.field_V;
        try {
          ArchiveProvider.field_d = ArchiveProvider.field_d + 65536;
          while (65536 <= MembershipOfferParameters.multiplyFixed16(ArchiveProvider.field_d, -117, ByteStorage.field_e)) {
            ClientException.field_e = ClientException.field_e + 1;
            ArchiveProvider.field_d = ArchiveProvider.field_d - ByteStorage.field_e;
          }
          if (param0 > -100) {
            field_R = false;
          }
          var2_int = -1;
          if (SquadInventory.field_f == null) {
            if (ArchiveLoadProgress.field_l != null) {
              var2_int = ArchiveLoadProgress.field_l.length;
            }
          } else {
            var2_int = SquadInventory.field_f.length;
          }
          if (-1 != var2_int) {
            boolean decompiledFrameRemainder0 = true;
            if (ByteStorage.field_f > ProgressSubmission.field_p) {
              ProgressSubmission.field_p = ProgressSubmission.field_p + 1;
              if (ByteStorage.field_c < ProgressSubmission.field_p && (null == SquadInventory.field_f ||
                null == SquadInventory.field_f[ProgressSubmission.field_q])) {
                ProgressSubmission.field_p = ProgressSubmission.field_p - 1;
                decompiledFrameRemainder0 = false;
              }
              else {
                if (ProgressSubmission.field_p >= ByteStorage.field_f &&
                  SquadInventory.field_f[(1 + ProgressSubmission.field_q) % var2_int] == null) {
                  ProgressSubmission.field_p = ProgressSubmission.field_p - 1;
                }
              }
            }
            if (ByteStorage.field_f <= ProgressSubmission.field_p) {
              AchievementNotification.field_h = ProgressSubmission.field_q;
              if (BattleSpriteRasterizer.field_c) {
                ProgressSubmission.field_q = ProgressSubmission.field_q + 1;
                if (var2_int <= ProgressSubmission.field_q) {
                  ProgressSubmission.field_q = ProgressSubmission.field_q - var2_int;
                }
              } else {
                ProgressSubmission.field_q = ProgressSubmission.field_q - 1;
                if (ProgressSubmission.field_q < 0) {
                  ProgressSubmission.field_q = ProgressSubmission.field_q + var2_int;
                }
              }
              ProgressSubmission.field_p = ProgressSubmission.field_p - ByteStorage.field_f;
            }
            if (ByteStorage.field_c < ProgressSubmission.field_p) {
              BattleSpriteRasterizer.field_c = true;
            }
          }
          if (AccountConnectionState.field_a != null) {
            var3 = 357 - AccountConnectionState.field_a.field_u / 2;
            var4 = 0;
            if (DiskArchiveRequest.field_I != 0 &&
              StartupMeshRenderer.field_c > var3 &&
              StartupMeshRenderer.field_c < var3 + AccountConnectionState.field_a.field_t) {
              if (-AccountConnectionState.field_a.field_r + 269 < AccountFormLabels.field_c &&
                AccountFormLabels.field_c < 269) {
                var4 = 1;
                BattleSpriteRasterizer.field_c = false;
                ProgressSubmission.field_p = ByteStorage.field_f;
              }
              if (586 < AccountFormLabels.field_c &&
                AccountConnectionState.field_a.field_r + 586 > AccountFormLabels.field_c) {
                BattleSpriteRasterizer.field_c = true;
                ProgressSubmission.field_p = ByteStorage.field_f;
                var4 = 1;
              }
            }
            if (var4 == 0 &&
              ByteStorage.field_c < ProgressSubmission.field_p &&
              MouseWheelInput.field_b > var3 &&
              AccountConnectionState.field_a.field_t + var3 > MouseWheelInput.field_b) {
              if (DisplayMode.field_j > 269 - AccountConnectionState.field_a.field_r &&
                269 > DisplayMode.field_j) {
                ProgressSubmission.field_p = ByteStorage.field_c;
              }
              if (586 < DisplayMode.field_j &&
                DisplayMode.field_j < AccountConnectionState.field_a.field_r + 586) {
                ProgressSubmission.field_p = ByteStorage.field_c;
              }
            }
          }
          if (!param1) {
            return 0;
          }
          ProgressMessageDialog.field_ob.updatePointerSelection(MembershipMenuHelpers.findMembershipButtonAt(10472, DisplayMode.field_j, MouseWheelInput.field_b), 127, MembershipMenuHelpers.findMembershipButtonAt(10472, AccountFormLabels.field_c, StartupMeshRenderer.field_c));
          if (ProgressMessageDialog.field_ob.isClickOrConfirmRequested((byte) -121)) {
            if (0 == ProgressMessageDialog.field_ob.field_h) {
              stackIn_61_0 = 3;
              return stackIn_61_0;
            }
            if (ProgressMessageDialog.field_ob.field_h == 1) {
              stackIn_65_0 = 2;
              return stackIn_65_0;
            }
          }
          stackIn_68_0 = 1;
          while (true) {
            if (!DefaultTextWidgetRenderer.pollKeyboardEvent(stackIn_68_0)) {
              stackIn_81_0 = 0;
              return stackIn_81_0;
            }
            ProgressMessageDialog.field_ob.handleHorizontalSelectionKey((byte) -125, 0);
            if (ProgressMessageDialog.field_ob.isClickOrConfirmRequested((byte) -121)) {
              if (ProgressMessageDialog.field_ob.field_h == 0) {
                stackIn_73_0 = 3;
                return stackIn_73_0;
              }
              if (ProgressMessageDialog.field_ob.field_h == 1) {
                stackIn_76_0 = 1;
                return stackIn_76_0;
              }
            }
            if (KeyboardState.field_c != 13) {
              stackIn_68_0 = 1;
              continue;
            }
            break;
          }
          stackIn_79_0 = 1;
          return stackIn_79_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw WeightedObjectCache.wrapException((Throwable) ((Object) var2), "ei.GB(" + param0 + ',' + param1 + ')');
        }
    }
}
