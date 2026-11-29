/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class GameMenuPage {
    private MenuSelectionInput field_f;
    private int field_c;
    private int field_g;
    static String field_d;
    static String field_b;
    private int field_a;
    private int field_i;
    private int field_j;
    static boolean field_e;
    private int field_h;

    private final boolean isMenuOptionVisible(int param0, int param1) {
        int var3 = -15 % ((param1 - 65) / 58);
        if (this.field_a == 3) {
          if (param0 == 0 &&
            AccountDialogAndAgeSupport.field_a == 0) {
            return false;
          }
          if (param0 == 2) {
            if (PcmOutputWorker.field_i.length - 1 != AccountDialogAndAgeSupport.field_a) {
              return true;
            }
            return false;
          }
        }
        return true;
    }

    private final void handleMenuNavigationKey(byte param0) {
        int var3 = 0;
        var3 = OrbDefence.field_D ? 1 : 0;
        if (RegistrationAgreementPane.field_K == 41) {
          AccountNameAndLevelPreviewSupport.renderLevelPreviewThumbnails(110);
        }
        if (this.field_a == 2 &&
          !GuestPlayState.isGuestPlay((byte) -98)) {
          if (RegistrationAgreementPane.field_K == 96) {
            if (0 < this.field_f.field_h) {
              if (this.field_f.field_h != 3) {
                this.field_f.selectOption(0, this.field_f.field_h - 1);
                if (var3 != 0) {
                  this.field_f.selectOption(0, 2);
                }
              }
            } else {
              this.field_f.selectOption(0, 2);
            }
          }
          if (97 == RegistrationAgreementPane.field_K) {
            if (this.field_f.field_h >= 2) {
              if (this.field_f.field_h == 2) {
                this.field_f.selectOption(0, 0);
                if (var3 != 0) {
                  this.field_f.selectOption(0, this.field_f.field_h + 1);
                }
              }
            } else {
              this.field_f.selectOption(0, this.field_f.field_h + 1);
            }
          }
          if (RegistrationAgreementPane.field_K == 99) {
            if (!(this.field_f.field_h >= 0) ||
              !(this.field_f.field_h <= 2)) {
              this.field_f.selectOption(0, TextLayout.field_e);
              if (var3 != 0) {
                this.field_f.selectOption(0, 3);
              }
            } else {
              this.field_f.selectOption(0, 3);
            }
          }
          if (RegistrationAgreementPane.field_K == 98) {
            if (this.field_f.field_h == 3) {
              this.field_f.selectOption(0, TextLayout.field_e);
              if (var3 != 0) {
                this.field_f.selectOption(0, 3);
              }
            } else {
              this.field_f.selectOption(0, 3);
            }
          }
          this.field_f.captureCurrentKey(0);
          return;
        }
        if (param0 < 94) {
          return;
        }
        if (this.field_a == 3) {
          this.field_f.handleHorizontalNavigation((byte) 101);
          if (RegistrationAgreementPane.field_K != 96 &&
            97 != RegistrationAgreementPane.field_K) {
            return;
          }
          while (!this.isMenuOptionVisible(this.field_f.field_h, -58)) {
            this.field_f.handleHorizontalNavigation((byte) -123);
            if (var3 == 0) {
              continue;
            }
            break;
          }
          return;
        }
        if (this.field_a == 7) {
          this.field_f.handleHorizontalNavigation((byte) -114);
          return;
        }
        this.field_f.handleVerticalNavigation((byte) -74);
        if (RegistrationAgreementPane.field_K == 98 ||
          RegistrationAgreementPane.field_K == 99) {
          while (!this.isMenuOptionVisible(this.field_f.field_h, -30)) {
            this.field_f.handleVerticalNavigation((byte) -74);
            if (var3 != 0) {
              break;
            }
          }
        }

    }

    private final void drawLevelSelectionPanel(boolean param0) {
        RgbSprite stackIn_15_0 = null;
        int stackIn_15_1 = 0;
        int stackIn_15_2 = 0;
        int stackIn_16_3;
        RgbSprite stackIn_21_0 = null;
        int stackIn_21_1 = 0;
        int stackIn_21_2 = 0;
        int stackIn_22_3;
        RgbSprite stackIn_27_0 = null;
        int stackIn_27_1 = 0;
        int stackIn_27_2 = 0;
        int stackIn_29_3;
        RgbSprite stackIn_34_0 = null;
        int stackIn_34_1 = 0;
        int stackIn_34_2 = 0;
        int stackIn_35_3;
        RgbSprite stackIn_40_0 = null;
        int stackIn_40_1 = 0;
        int stackIn_40_2 = 0;
        int stackIn_41_3;
        int var2 = 0;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        var11 = OrbDefence.field_D ? 1 : 0;
        var2 = this.drawMenuBackdrop((byte) -12);
        var3 = 123;
        var4 = 123;
        var5 = 394;
        var6 = 284;
        var7 = 0;
        SoftwareRasterizer.drawRectangleOutline(var3 + var7, var7 + var4, -(var7 * 2) + var5, -(2 * var7) + var6, var2);
        var7++;
        SoftwareRasterizer.drawRectangleOutline(var3 + var7, var4 + var7, var5 - var7 * 2, -(2 * var7) + var6, var2);
        var7++;
        if (param0) {
          this.updateMenuPage(false);
        }
        SoftwareRasterizer.drawRectangleOutline(var7 + var3, var4 + var7, var5 - var7 * 2, var6 - var7 * 2, 0);
        var7++;
        var8 = var7 + var4;
        do {
          if ((-var7 + (var4 + var6)) <= var8) {
            this.drawGlowingMenuTitle(-29253, StrongCacheEntry.field_u);
            var8 = 100;
            break;
          }
          SoftwareRasterizer.addHorizontalLine(var7 + var3, var8, var5 - var7 * 2, 2232627);
          SoftwareRasterizer.drawHorizontalLineAlpha(var7 + var3, var8, var5 - var7 * 2, 0, 128);
          var8++;
        } while (var11 == 0);
        var9 = 60;
        var8 = var8 + (-20 + var9 * 3 / 2);
        if (this.field_f.field_h == 0) {
          TextFieldValidator.field_g[0].drawAdditive(340, var8, 255);
        }
        var10 = FriendListAndLoginState.isGuestOrMembershipUnavailable((byte) 123) ? 1 : 0;
        if (this.field_f.field_h == 1) {
          stackIn_15_0 = TextFieldValidator.field_g[1];
          stackIn_15_1 = 340;
          stackIn_15_2 = var8;
          if (var10 == 0) {
            stackIn_16_3 = 255;
          } else {
            stackIn_16_3 = 64;
          }
          ((RgbSprite) (Object) stackIn_15_0).drawAdditive(stackIn_15_1, stackIn_15_2, stackIn_16_3);
        }
        if (this.field_f.field_h == 2) {
          stackIn_21_0 = TextFieldValidator.field_g[2];
          stackIn_21_1 = 340;
          stackIn_21_2 = var8;
          if (var10 == 0) {
            stackIn_22_3 = 255;
          } else {
            stackIn_22_3 = 64;
          }
          ((RgbSprite) (Object) stackIn_21_0).drawAdditive(stackIn_21_1, stackIn_21_2, stackIn_22_3);
        }
        if (this.field_f.field_h == 3) {
          stackIn_27_0 = TextFieldValidator.field_g[3];
          stackIn_27_1 = 340;
          stackIn_27_2 = var8;
          if ((8 & DefencePlayerState.field_g) != 0 &&
            var10 == 0) {
            stackIn_29_3 = 255;
          } else {
            stackIn_29_3 = 64;
          }
          ((RgbSprite) (Object) stackIn_27_0).drawAdditive(stackIn_27_1, stackIn_27_2, stackIn_29_3);
        }
        if (this.field_f.field_h == 4) {
          stackIn_34_0 = TextFieldValidator.field_g[4];
          stackIn_34_1 = 340;
          stackIn_34_2 = var8;
          if (0 != (4194304 & DefencePlayerState.field_g) &&
            var10 == 0) {
            stackIn_35_3 = 255;
          } else {
            stackIn_35_3 = 64;
          }
          ((RgbSprite) (Object) stackIn_34_0).drawAdditive(stackIn_34_1, stackIn_34_2, stackIn_35_3);
        }
        if (this.field_f.field_h == 5) {
          stackIn_40_0 = TextFieldValidator.field_g[5];
          stackIn_40_1 = 340;
          stackIn_40_2 = var8;
          if (0 != (4194304 & DefencePlayerState.field_g) &&
            var10 == 0) {
            stackIn_41_3 = 255;
          } else {
            stackIn_41_3 = 64;
          }
          ((RgbSprite) (Object) stackIn_40_0).drawAdditive(stackIn_40_1, stackIn_40_2, stackIn_41_3);
        }
        return;
    }

    private final int getOptionTop(int param0, byte param1) {
        if (this.field_a == 2 &&
          !GuestPlayState.isGuestPlay((byte) -120)) {
          if (param0 < 3) {
            return -6 + StartupMesh.field_o[this.field_a];
          }
          return -6 + (StartupMesh.field_o[this.field_a] + IterableNodeHashTable.field_e[this.field_a]);
        }
        if (2 == this.field_a &&
          GuestPlayState.isGuestPlay((byte) 108)) {
          return -6 + (IterableNodeHashTable.field_e[this.field_a] * param0 + StartupMesh.field_o[this.field_a]);
        }
        if (this.field_a == 3) {
          return StartupMesh.field_o[this.field_a] - 32;
        }
        if (4 != this.field_a &&
          this.field_a != 5) {
          if (param1 < 12) {
            field_e = false;
          }
          if (this.field_a == 8) {
            if (param0 == 0) {
              return 140;
            }
            if (param0 == 1) {
              return 178;
            }
            if (param0 == 2) {
              return 216;
            }
            if (param0 == 3) {
              return 254;
            }
            if (4 == param0) {
              return 292;
            }
            if (param0 == 5) {
              return 330;
            }
            if (param0 == 6) {
              return 368;
            }
            if (RasterStateSnapshot.field_q[this.field_a][param0] == 5) {
              return 415;
            }
          }
          return StartupMesh.field_o[this.field_a] + param0 * IterableNodeHashTable.field_e[this.field_a];
        }
        if (RasterStateSnapshot.field_q[this.field_a].length <= 1) {
          return -4 + (IterableNodeHashTable.field_e[this.field_a] * param0 + 430);
        }
        return 382 - (-((IterableNodeHashTable.field_e[this.field_a] + 12) * param0) + 4);
    }

    private final int getOptionHeight(int param0, byte param1) {
        if (param1 < 105) {
          field_e = false;
        }
        return 30;
    }

    final void initializeMenuSelection(byte param0, int param1, boolean param2) {
        if (this.field_f.field_h != -1) {
          param1 = this.field_f.field_h;
        }
        this.field_f.initializeSelection(param1, this.findOptionAt(DiskCacheWorker.field_d, -21016, AccountNameAndSpriteSupport.field_a), 0, param2);
        int var4 = 14 % ((param0 + 59) / 40);
    }

    public static void clearStaticReferences(int param0) {
        field_b = null;
        field_d = null;
        int var1 = 95 / ((param0 + 25) / 33);
    }

    final void updateMenuPage(boolean param0) {
        boolean stackIn_13_0 = false;
        int stackIn_32_0 = 0;
        int stackIn_37_0 = 0;
        int stackIn_37_1 = 0;
        int var2;
        int var3;
        var3 = OrbDefence.field_D ? 1 : 0;
        PendingValueRequest.advanceMenuOrbIfPresent(-21108);
        if (param0) {
          field_e = false;
        }
        if (this.field_j > 0) {
          this.field_j = this.field_j - 1;
        }
        if (100 > StrongCacheEntry.field_o) {
          StrongCacheEntry.field_o = StrongCacheEntry.field_o + 1;
        }
        if (this.field_a == 7) {
          stackIn_13_0 = !(ResourceArchive.refreshReconnectDeadline(-116));
          var2 = StartupMesh.updateMembershipSlides(stackIn_13_0, false);
          if (var2 == 3) {
            if (PacketBuffer.field_k != null) {
              DefencePlayerState.exitFullscreen(true);
            }
            GameConnectionPhase.openSubscriptionPage((byte) -102, AsyncUrlDownload.getActiveApplet((byte) -120));
          }
          if (1 == var2) {
            MenuPageTransitionSupport.transitionToMenuPage((byte) 119, 0, false);
          }
          if (var2 != 2) {
            return;
          }
          MenuPageTransitionSupport.transitionToMenuPage((byte) -117, 0, true);
          return;
        }
        boolean decompiledNaturalLoopExit0 = false;
        while (!(decompiledNaturalLoopExit0 = (!WeightedCacheEntry.pollKeyboardEvent(32722)))) {
          stackIn_37_0 = -14;
          stackIn_37_1 = ~RegistrationAgreementPane.field_K;
          if (var3 == 0) {
            if (stackIn_37_0 == stackIn_37_1) {
              if (this.field_a != 1) {
                if (this.field_a == 6) {
                  continue;
                }
                MenuPageTransitionSupport.transitionToMenuPage((byte) 111, ProxyAuthenticationRequiredException.field_e, false);
                continue;
              }
              MenuPageTransitionSupport.transitionToMenuPage((byte) -74, -1, false);
              MouseInputListener.playSoundEffect(IntrusiveNodeHashTable.field_a[44], (byte) -11);
              stackIn_32_0 = (StartupMeshAndSettingsSupport.field_b > 0) ? 0 : 7;
              ProxyAuthenticationRequiredException.field_e = stackIn_32_0;
              continue;
            }
            this.handleMenuNavigationKey((byte) 126);
            if (this.field_f.field_h == -1) {
              continue;
            }
            this.handleMenuOption(this.field_f.field_h, false, false);
            continue;
          }
          break;
        }
        if (decompiledNaturalLoopExit0) {
          this.field_f.updatePointerSelection(this.findOptionAt(MeshProjectionSupport.field_c, -21016, AccountCreationResultPanel.field_fb), -1, this.findOptionAt(DiskCacheWorker.field_d, -21016, AccountNameAndSpriteSupport.field_a));
          stackIn_37_0 = this.field_f.field_h;
          stackIn_37_1 = -1;
        }
        if (stackIn_37_0 != stackIn_37_1) {
          this.handleMenuOption(this.field_f.field_h, param0, true);
        }
        if (0 != ChatAndAccountNameSupport.field_e) {
          this.field_i = AccountCreationResultPanel.field_fb;
          this.field_c = MeshProjectionSupport.field_c;
        }
        return;
    }

    private final int getOptionLeft(int param0, int param1) {
        if (this.field_a == 2 &&
          !GuestPlayState.isGuestPlay((byte) -95)) {
          if (3 > param1) {
            return IntrusiveDeque.field_a[this.field_a] + 200 * param1;
          }
          return 200 + IntrusiveDeque.field_a[this.field_a];
        }
        if (this.field_a == 2 &&
          GuestPlayState.isGuestPlay((byte) 47)) {
          return IntrusiveDeque.field_a[this.field_a] - 100;
        }
        if (this.field_a == 3) {
          return 200 * param1 + 20;
        }
        if (this.field_a == 4 ||
          5 == this.field_a) {
          return 120;
        }
        if (this.field_a == 8 &&
          param1 <= 3) {
          return IntrusiveDeque.field_a[this.field_a] - 100;
        }
        if (param0 != -29187) {
          return -35;
        }
        return IntrusiveDeque.field_a[this.field_a];
    }

    final static void openQuitPage(int param0, java.applet.Applet param1) {
        try {
          java.net.URL var2 = null;
          java.applet.Applet var3 = null;
          RuntimeException stackIn_7_0 = null;
          StringBuilder stackIn_7_1 = null;
          String stackIn_8_2 = null;
          Throwable decompiledCaughtException = null;
          Exception var2_ref = null;
          RuntimeException var2_ref2 = null;
          try {
            try {
              var2 = new java.net.URL(param1.getCodeBase(), "quit.ws");
              param1.getAppletContext().showDocument(DefenceRun.applyAppletSessionSettingsToUrl(param1, var2, -114), "_top");
              if (param0 > -96) {
                var3 = (java.applet.Applet) null;
                GameMenuPage.openQuitPage(106, (java.applet.Applet) null);
              }
            } catch (java.lang.Exception decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var2_ref = (Exception) (Object) decompiledCaughtException;
              var2_ref.printStackTrace();
            }
            return;
          } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            var2_ref2 = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_7_0 = var2_ref2;
            stackIn_7_1 = new StringBuilder().append("ja.A(").append(param0).append(',');
            if (param1 == null) {
              stackIn_8_2 = "null";
            } else {
              stackIn_8_2 = "{...}";
            }
            throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    private final int findOptionAt(int param0, int param1, int param2) {
        int discarded$1 = 0;
        int var4;
        int var5;
        int var6;
        boolean stackIn_14_0 = false;
        var6 = OrbDefence.field_D ? 1 : 0;
        if (param1 != -21016) {
          discarded$1 = this.getOptionLeft(-111, -21);
        }
        var4 = 0;
        while (var4 < RasterStateSnapshot.field_q[this.field_a].length) {
          var5 = this.getOptionTop(var4, (byte) 53);
          stackIn_14_0 = this.isMenuOptionVisible(var4, 126);
          if (var6 != 0) {
            return stackIn_14_0 ? 1 : 0;
          }
          if (stackIn_14_0 &&
            this.getOptionLeft(-29187, var4) <= param2 &&
            param2 < this.getOptionRight(param1 ^ 21067, var4) &&
            param0 >= var5 &&
            param0 < this.getOptionHeight(var4, (byte) 117) + var5) {
            return var4;
          }
          var4++;
        }
        return -1;
    }

    private final void handleMenuOption(int param0, boolean param1, boolean param2) {
        int stackIn_76_0 = 0;
        int stackIn_81_0 = 0;
        boolean stackIn_86_0 = false;
        int stackIn_91_0 = 0;
        int stackIn_182_0 = 0;
        int stackIn_204_0 = 0;
        int var4;
        int var5;
        int var6;
        int var7;
        int var8;
        int var9;
        int var6Lifetime1;
        int var7Lifetime1;
        int var8Lifetime1;
        int var6Lifetime2;
        int var6Lifetime3;
        var9 = OrbDefence.field_D ? 1 : 0;
        var4 = RasterStateSnapshot.field_q[this.field_a][param0];
        if (this.field_f.isActivationRequested((byte) -1)) {
          MouseInputListener.playSoundEffect(IntrusiveNodeHashTable.field_a[0], (byte) -11);
          if ((var9 != 0) &&
            (~this.field_g != ~var4)) {
            this.field_g = var4;
            MouseInputListener.playSoundEffect(IntrusiveNodeHashTable.field_a[30], (byte) -11);
          }
        } else {
          if (~this.field_g != ~var4) {
            this.field_g = var4;
            MouseInputListener.playSoundEffect(IntrusiveNodeHashTable.field_a[30], (byte) -11);
          }
        }
        regionExit1: {
          boolean decompiledFrameRemainder3 = true;
          boolean decompiledFrameRemainder22 = true;
          boolean decompiledFrameRemainder21 = true;
          boolean decompiledFrameRemainder20 = true;
          boolean decompiledFrameRemainder19 = true;
          boolean decompiledFrameRemainder18 = true;
          boolean decompiledFrameRemainder17 = true;
          boolean decompiledFrameRemainder16 = true;
          boolean decompiledFrameRemainder15 = true;
          boolean decompiledFrameRemainder14 = true;
          boolean decompiledFrameRemainder13 = true;
          boolean decompiledFrameRemainder12 = true;
          boolean decompiledFrameRemainder11 = true;
          boolean decompiledFrameRemainder10 = true;
          boolean decompiledFrameRemainder9 = true;
          boolean decompiledFrameRemainder8 = true;
          boolean decompiledFrameRemainder7 = true;
          boolean decompiledFrameRemainder6 = true;
          boolean decompiledFrameRemainder5 = true;
          boolean decompiledFrameRemainder4 = true;
          boolean decompiledFrameRemainder2 = true;
          var6 = var4;
          if (var6 != 0) {
            decompiledFrameRemainder2 = (var6 != 19 ||
              var9 != 0);
            if (((decompiledFrameRemainder2) &&
              (decompiledFrameRemainder2 = (20 != var6)) &&
              (decompiledFrameRemainder2 = (var6 != 21)) &&
              (decompiledFrameRemainder2 = (var6 != 22)) &&
              (decompiledFrameRemainder2 = (var6 != 23)) &&
              (decompiledFrameRemainder2 = (24 != var6 ||
              var9 != 0))) &&
              (decompiledFrameRemainder4 = (var6 != 26)) &&
              (decompiledFrameRemainder5 = (var6 != 25 ||
              var9 != 0)) &&
              (decompiledFrameRemainder6 = (var6 != 1)) &&
              (decompiledFrameRemainder7 = (5 != var6 ||
              var9 != 0)) &&
              (decompiledFrameRemainder8 = (var6 != 16)) &&
              (decompiledFrameRemainder9 = (var6 != 14 ||
              var9 != 0)) &&
              (decompiledFrameRemainder10 = (var6 != 3 ||
              var9 != 0)) &&
              (decompiledFrameRemainder11 = (var6 != 6 ||
              var9 != 0)) &&
              (decompiledFrameRemainder12 = (2 != var6 ||
              var9 != 0)) &&
              (decompiledFrameRemainder13 = (var6 != 12)) &&
              (decompiledFrameRemainder14 = (var6 != 13)) &&
              (decompiledFrameRemainder15 = (var6 != 4)) &&
              (decompiledFrameRemainder16 = (7 != var6)) &&
              (decompiledFrameRemainder17 = (var6 != 8 ||
              var9 != 0)) &&
              (decompiledFrameRemainder18 = (var6 != 9)) &&
              (decompiledFrameRemainder19 = (var6 != 10)) &&
              (decompiledFrameRemainder20 = (15 != var6)) &&
              (decompiledFrameRemainder21 = (var6 != 17)) &&
              (decompiledFrameRemainder22 = (var6 != 18 ||
              var9 != 0))) {
              if (var6 != 11) {
                break regionExit1;
              }
              decompiledFrameRemainder3 = (var9 != 0);
            }
          }
          if ((decompiledFrameRemainder22) &&
            (decompiledFrameRemainder21) &&
            (decompiledFrameRemainder20) &&
            (decompiledFrameRemainder19) &&
            (decompiledFrameRemainder18) &&
            (decompiledFrameRemainder17) &&
            (decompiledFrameRemainder16) &&
            (decompiledFrameRemainder15) &&
            (decompiledFrameRemainder14) &&
            (decompiledFrameRemainder13) &&
            (decompiledFrameRemainder12) &&
            (decompiledFrameRemainder11) &&
            (decompiledFrameRemainder10) &&
            (decompiledFrameRemainder9) &&
            (decompiledFrameRemainder8) &&
            (decompiledFrameRemainder7) &&
            (decompiledFrameRemainder6) &&
            (decompiledFrameRemainder5) &&
            (decompiledFrameRemainder4) &&
            (decompiledFrameRemainder3) &&
            (decompiledFrameRemainder2)) {
            if (!this.field_f.isActivationRequested((byte) -1)) {
              break regionExit1;
            }
            MenuPageTransitionSupport.transitionToMenuPage((byte) -115, 8, param2);
            ProxyAuthenticationRequiredException.field_e = this.field_a;
            if (var9 == 0) {
              break regionExit1;
            }
          }
          if ((decompiledFrameRemainder22) &&
            (decompiledFrameRemainder21) &&
            (decompiledFrameRemainder20) &&
            (decompiledFrameRemainder19) &&
            (decompiledFrameRemainder18) &&
            (decompiledFrameRemainder17) &&
            (decompiledFrameRemainder16) &&
            (decompiledFrameRemainder15) &&
            (decompiledFrameRemainder14) &&
            (decompiledFrameRemainder13) &&
            (decompiledFrameRemainder12) &&
            (decompiledFrameRemainder11) &&
            (decompiledFrameRemainder10) &&
            (decompiledFrameRemainder9) &&
            (decompiledFrameRemainder8) &&
            (decompiledFrameRemainder7) &&
            (decompiledFrameRemainder6) &&
            (decompiledFrameRemainder5) &&
            (decompiledFrameRemainder4) &&
            (decompiledFrameRemainder3)) {
            if (!this.field_f.isActivationRequested((byte) -1)) {
              break regionExit1;
            }
            boolean decompiledFrameRemainder1 = true;
            if (var4 == 22) {
              decompiledFrameRemainder1 = (0 == (DefencePlayerState.field_g & 8));
              if ((decompiledFrameRemainder1) &&
                (var9 == 0)) {
                break regionExit1;
              }
            }
            if ((decompiledFrameRemainder1) && ((23 == var4 ||
              var4 == 24) && 0 == (DefencePlayerState.field_g & 4194304))) {
              break regionExit1;
            }
            if (var4 >= 20 &&
              0 >= StartupMeshAndSettingsSupport.field_b &&
              var9 == 0) {
              break regionExit1;
            }
            MouseInputListener.playSoundEffect(IntrusiveNodeHashTable.field_a[44], (byte) -11);
            SingleChildWidgetContainer.field_x = null;
            DropTargetWidgetContainer.field_A = null;
            SecondaryNodeDeque.field_f = new DefenceGameView(-19 + var4);
            MenuPageTransitionSupport.transitionToMenuPage((byte) -79, -1, param2);
            stackIn_76_0 = (0 < StartupMeshAndSettingsSupport.field_b) ? 0 : 7;
            ProxyAuthenticationRequiredException.field_e = stackIn_76_0;
            if (var9 == 0) {
              break regionExit1;
            }
          }
          if ((decompiledFrameRemainder22) &&
            (decompiledFrameRemainder21) &&
            (decompiledFrameRemainder20) &&
            (decompiledFrameRemainder19) &&
            (decompiledFrameRemainder18) &&
            (decompiledFrameRemainder17) &&
            (decompiledFrameRemainder16) &&
            (decompiledFrameRemainder15) &&
            (decompiledFrameRemainder14) &&
            (decompiledFrameRemainder13) &&
            (decompiledFrameRemainder12) &&
            (decompiledFrameRemainder11) &&
            (decompiledFrameRemainder10) &&
            (decompiledFrameRemainder9) &&
            (decompiledFrameRemainder8) &&
            (decompiledFrameRemainder7) &&
            (decompiledFrameRemainder6) &&
            (decompiledFrameRemainder5) &&
            (decompiledFrameRemainder3)) {
            if (!this.field_f.isActivationRequested((byte) -1)) {
              break regionExit1;
            }
            MouseInputListener.playSoundEffect(IntrusiveNodeHashTable.field_a[44], (byte) -11);
            SingleChildWidgetContainer.field_x = null;
            DropTargetWidgetContainer.field_A = null;
            SecondaryNodeDeque.field_f = new DefenceGameView(0);
            MenuPageTransitionSupport.transitionToMenuPage((byte) 117, -1, param2);
            stackIn_81_0 = (StartupMeshAndSettingsSupport.field_b > 0) ? 0 : 7;
            ProxyAuthenticationRequiredException.field_e = stackIn_81_0;
            if (var9 == 0) {
              break regionExit1;
            }
          }
          if ((decompiledFrameRemainder22) &&
            (decompiledFrameRemainder21) &&
            (decompiledFrameRemainder20) &&
            (decompiledFrameRemainder19) &&
            (decompiledFrameRemainder18) &&
            (decompiledFrameRemainder17) &&
            (decompiledFrameRemainder16) &&
            (decompiledFrameRemainder15) &&
            (decompiledFrameRemainder14) &&
            (decompiledFrameRemainder13) &&
            (decompiledFrameRemainder12) &&
            (decompiledFrameRemainder11) &&
            (decompiledFrameRemainder10) &&
            (decompiledFrameRemainder9) &&
            (decompiledFrameRemainder8) &&
            (decompiledFrameRemainder7) &&
            (decompiledFrameRemainder6) &&
            (decompiledFrameRemainder3)) {
            if (!this.field_f.isActivationRequested((byte) -1)) {
              break regionExit1;
            }
            stackIn_86_0 = !(RememberedLoginMethod.field_f);
            RememberedLoginMethod.field_f = stackIn_86_0;
            if (var9 == 0) {
              break regionExit1;
            }
          }
          if ((decompiledFrameRemainder22) &&
            (decompiledFrameRemainder21) &&
            (decompiledFrameRemainder20) &&
            (decompiledFrameRemainder19) &&
            (decompiledFrameRemainder18) &&
            (decompiledFrameRemainder17) &&
            (decompiledFrameRemainder16) &&
            (decompiledFrameRemainder15) &&
            (decompiledFrameRemainder14) &&
            (decompiledFrameRemainder13) &&
            (decompiledFrameRemainder12) &&
            (decompiledFrameRemainder11) &&
            (decompiledFrameRemainder10) &&
            (decompiledFrameRemainder9) &&
            (decompiledFrameRemainder8) &&
            (decompiledFrameRemainder7) &&
            (decompiledFrameRemainder3)) {
            if (!this.field_f.isActivationRequested((byte) -1)) {
              break regionExit1;
            }
            MouseInputListener.playSoundEffect(IntrusiveNodeHashTable.field_a[44], (byte) -11);
            MenuPageTransitionSupport.transitionToMenuPage((byte) -24, -1, param2);
            stackIn_91_0 = (StartupMeshAndSettingsSupport.field_b <= 0) ? 7 : 0;
            ProxyAuthenticationRequiredException.field_e = stackIn_91_0;
            if (var9 == 0) {
              break regionExit1;
            }
          }
          if ((decompiledFrameRemainder22) &&
            (decompiledFrameRemainder21) &&
            (decompiledFrameRemainder20) &&
            (decompiledFrameRemainder19) &&
            (decompiledFrameRemainder18) &&
            (decompiledFrameRemainder17) &&
            (decompiledFrameRemainder16) &&
            (decompiledFrameRemainder15) &&
            (decompiledFrameRemainder14) &&
            (decompiledFrameRemainder13) &&
            (decompiledFrameRemainder12) &&
            (decompiledFrameRemainder11) &&
            (decompiledFrameRemainder10) &&
            (decompiledFrameRemainder9) &&
            (decompiledFrameRemainder8) &&
            (decompiledFrameRemainder3)) {
            var5 = 12;
            if (~var5 != ~WidgetTheme.field_p) {
              TextFieldValidator.switchMidiTrack(AccountLookupText.field_b[var5], 2, false, 1, true, 2);
            }
            WidgetTheme.field_p = var5;
            if (!this.field_f.isActivationRequested((byte) -1)) {
              break regionExit1;
            }
            if (ProxyAuthenticationRequiredException.field_e != 7) {
              MenuPageTransitionSupport.transitionToMenuPage((byte) -128, 0, param2);
              if (var9 == 0) {
                break regionExit1;
              }
            }
            MenuPageTransitionSupport.transitionToMenuPage((byte) 118, 7, param2);
            if (var9 == 0) {
              break regionExit1;
            }
          }
          if ((decompiledFrameRemainder22) &&
            (decompiledFrameRemainder21) &&
            (decompiledFrameRemainder20) &&
            (decompiledFrameRemainder19) &&
            (decompiledFrameRemainder18) &&
            (decompiledFrameRemainder17) &&
            (decompiledFrameRemainder16) &&
            (decompiledFrameRemainder15) &&
            (decompiledFrameRemainder14) &&
            (decompiledFrameRemainder13) &&
            (decompiledFrameRemainder12) &&
            (decompiledFrameRemainder11) &&
            (decompiledFrameRemainder10) &&
            (decompiledFrameRemainder9) &&
            (decompiledFrameRemainder3)) {
            if (!this.field_f.isActivationRequested((byte) -1)) {
              break regionExit1;
            }
            MenuPageTransitionSupport.transitionToMenuPage((byte) 114, 7, param2);
            TextLayout.field_f = 0;
            DefencePlayerState.field_g = 0;
            MouseWheelInput.field_b.clear(false);
            if (var9 == 0) {
              break regionExit1;
            }
          }
          if ((decompiledFrameRemainder22) &&
            (decompiledFrameRemainder21) &&
            (decompiledFrameRemainder20) &&
            (decompiledFrameRemainder19) &&
            (decompiledFrameRemainder18) &&
            (decompiledFrameRemainder17) &&
            (decompiledFrameRemainder16) &&
            (decompiledFrameRemainder15) &&
            (decompiledFrameRemainder14) &&
            (decompiledFrameRemainder13) &&
            (decompiledFrameRemainder12) &&
            (decompiledFrameRemainder11) &&
            (decompiledFrameRemainder10) &&
            (decompiledFrameRemainder3)) {
            if (!this.field_f.isActivationRequested((byte) -1)) {
              break regionExit1;
            }
            MenuPageTransitionSupport.transitionToMenuPage((byte) 110, 4, param2);
            ProxyAuthenticationRequiredException.field_e = this.field_a;
            if (var9 == 0) {
              break regionExit1;
            }
          }
          if ((decompiledFrameRemainder22) &&
            (decompiledFrameRemainder21) &&
            (decompiledFrameRemainder20) &&
            (decompiledFrameRemainder19) &&
            (decompiledFrameRemainder18) &&
            (decompiledFrameRemainder17) &&
            (decompiledFrameRemainder16) &&
            (decompiledFrameRemainder15) &&
            (decompiledFrameRemainder14) &&
            (decompiledFrameRemainder13) &&
            (decompiledFrameRemainder12) &&
            (decompiledFrameRemainder11) &&
            (decompiledFrameRemainder3)) {
            if (!this.field_f.isActivationRequested((byte) -1)) {
              break regionExit1;
            }
            AccountDialogAndAgeSupport.field_a = 0;
            MenuPageTransitionSupport.transitionToMenuPage((byte) 127, 3, param2);
            ProxyAuthenticationRequiredException.field_e = this.field_a;
            if (var9 == 0) {
              break regionExit1;
            }
          }
          if ((decompiledFrameRemainder22) &&
            (decompiledFrameRemainder21) &&
            (decompiledFrameRemainder20) &&
            (decompiledFrameRemainder19) &&
            (decompiledFrameRemainder18) &&
            (decompiledFrameRemainder17) &&
            (decompiledFrameRemainder16) &&
            (decompiledFrameRemainder15) &&
            (decompiledFrameRemainder14) &&
            (decompiledFrameRemainder13) &&
            (decompiledFrameRemainder12) &&
            (decompiledFrameRemainder3)) {
            if (!this.field_f.isActivationRequested((byte) -1)) {
              break regionExit1;
            }
            MenuPageTransitionSupport.transitionToMenuPage((byte) -80, ProxyAuthenticationRequiredException.field_e, param2);
            if (var9 == 0) {
              break regionExit1;
            }
          }
          if ((decompiledFrameRemainder22) &&
            (decompiledFrameRemainder21) &&
            (decompiledFrameRemainder20) &&
            (decompiledFrameRemainder19) &&
            (decompiledFrameRemainder18) &&
            (decompiledFrameRemainder17) &&
            (decompiledFrameRemainder16) &&
            (decompiledFrameRemainder15) &&
            (decompiledFrameRemainder14) &&
            (decompiledFrameRemainder13) &&
            (decompiledFrameRemainder3)) {
            if (!this.field_f.isActivationRequested((byte) -1)) {
              break regionExit1;
            }
            MenuPageTransitionSupport.transitionToMenuPage((byte) -45, 2, param2);
            if (var9 == 0) {
              break regionExit1;
            }
          }
          if ((decompiledFrameRemainder22) &&
            (decompiledFrameRemainder21) &&
            (decompiledFrameRemainder20) &&
            (decompiledFrameRemainder19) &&
            (decompiledFrameRemainder18) &&
            (decompiledFrameRemainder17) &&
            (decompiledFrameRemainder16) &&
            (decompiledFrameRemainder15) &&
            (decompiledFrameRemainder14) &&
            (decompiledFrameRemainder3)) {
            if (this.field_f.isHomePressed(-119)) {
              GamePacketAndEffectsSupport.setSoundEffectsVolume(0, (byte) -127);
              MouseInputListener.playSoundEffect(IntrusiveNodeHashTable.field_a[0], (byte) -11);
            }
            if (this.field_f.isEndPressed(false)) {
              GamePacketAndEffectsSupport.setSoundEffectsVolume(256, (byte) -119);
              MouseInputListener.playSoundEffect(IntrusiveNodeHashTable.field_a[0], (byte) -11);
            }
            if (this.field_f.isLeftPressed(106)) {
              ConnectionDialogSupport.decreaseSoundEffectsVolume(74);
              MouseInputListener.playSoundEffect(IntrusiveNodeHashTable.field_a[0], (byte) -11);
            }
            if (this.field_f.isRightPressed((byte) 127)) {
              NetworkGameClient.increaseSoundEffectsVolume(!param1);
              MouseInputListener.playSoundEffect(IntrusiveNodeHashTable.field_a[0], (byte) -11);
            }
            if (!this.field_f.isPointerHeld((byte) 126)) {
              break regionExit1;
            }
            var6Lifetime3 = FrameTimer.field_c + 128 + 9;
            var7 = (-var6Lifetime3 + this.getOptionLeft(-29187, param0) + this.getOptionRight(-118, param0) >> 1) + (FrameTimer.field_c + 8);
            var8 = AccountNameAndSpriteSupport.field_a - var7 << 1;
            if (var8 <= 0) {
              GamePacketAndEffectsSupport.setSoundEffectsVolume(0, (byte) -118);
              if (var9 != 0) {
                if (var8 >= 256) {
                  GamePacketAndEffectsSupport.setSoundEffectsVolume(256, (byte) -127);
                  GamePacketAndEffectsSupport.setSoundEffectsVolume(var8, (byte) -118);
                } else {
                  GamePacketAndEffectsSupport.setSoundEffectsVolume(var8, (byte) -118);
                }
              }
            } else {
              if (var8 >= 256) {
                GamePacketAndEffectsSupport.setSoundEffectsVolume(256, (byte) -127);
                if (var9 != 0) {
                  GamePacketAndEffectsSupport.setSoundEffectsVolume(var8, (byte) -118);
                }
              } else {
                GamePacketAndEffectsSupport.setSoundEffectsVolume(var8, (byte) -118);
              }
            }
            if (0 >= this.field_j) {
              MouseInputListener.playSoundEffect(IntrusiveNodeHashTable.field_a[0], (byte) -11);
              this.field_j = 25;
            }
            if (var9 == 0) {
              break regionExit1;
            }
          }
          if ((decompiledFrameRemainder22) &&
            (decompiledFrameRemainder21) &&
            (decompiledFrameRemainder20) &&
            (decompiledFrameRemainder19) &&
            (decompiledFrameRemainder18) &&
            (decompiledFrameRemainder17) &&
            (decompiledFrameRemainder16) &&
            (decompiledFrameRemainder15) &&
            (decompiledFrameRemainder3)) {
            if (this.field_f.isHomePressed(-121)) {
              IndexedSpriteState.setMusicVolume(0, -23235);
            }
            if (this.field_f.isEndPressed(param1)) {
              IndexedSpriteState.setMusicVolume(256, -23235);
            }
            if (this.field_f.isLeftPressed(100)) {
              SingleChildWidgetContainer.decreaseMusicVolume(117);
            }
            if (this.field_f.isRightPressed((byte) 125)) {
              MouseInputListener.increaseMusicVolume(2);
            }
            if (!this.field_f.isPointerHeld((byte) -21)) {
              break regionExit1;
            }
            var6Lifetime2 = 9 + (FrameTimer.field_c + 128);
            var7Lifetime1 = 8 + (-var6Lifetime2 + (this.getOptionLeft(-29187, param0) + this.getOptionRight(-95, param0)) >> 1) + FrameTimer.field_c;
            var8Lifetime1 = AccountNameAndSpriteSupport.field_a - var7Lifetime1 << 1;
            if (var8Lifetime1 > 0) {
              if (var8Lifetime1 < 256) {
                IndexedSpriteState.setMusicVolume(var8Lifetime1, -23235);
                if (var9 != 0) {
                  IndexedSpriteState.setMusicVolume(256, -23235);
                  IndexedSpriteState.setMusicVolume(0, -23235);
                }
              } else {
                IndexedSpriteState.setMusicVolume(256, -23235);
                if (var9 != 0) {
                  IndexedSpriteState.setMusicVolume(0, -23235);
                }
              }
            } else {
              IndexedSpriteState.setMusicVolume(0, -23235);
            }
            if (var9 == 0) {
              break regionExit1;
            }
          }
          if ((decompiledFrameRemainder22) &&
            (decompiledFrameRemainder21) &&
            (decompiledFrameRemainder20) &&
            (decompiledFrameRemainder19) &&
            (decompiledFrameRemainder18) &&
            (decompiledFrameRemainder17) &&
            (decompiledFrameRemainder16) &&
            (decompiledFrameRemainder3)) {
            if (!this.field_f.isActivationRequested((byte) -1)) {
              break regionExit1;
            }
            if (null == PacketBuffer.field_k) {
              var6Lifetime1 = param2 ? 1 : 0;
              ReflectionCheckRequest.applyDefaultAccountUiTheme(8, ProxyAuthenticationRequiredException.field_d, var6Lifetime1 != 0, RegistrationAgreementPane.field_I.field_B + RegistrationAgreementPane.field_I.field_E, 6, 6, RegistrationAgreementPane.field_I, RegistrationAgreementPane.field_I.field_E, (byte) 5, 320, 240, ParagraphTextPainter.field_f);
              if (var9 == 0) {
                break regionExit1;
              }
            }
            DefencePlayerState.exitFullscreen(true);
            if (var9 == 0) {
              break regionExit1;
            }
          }
          if ((decompiledFrameRemainder22) &&
            (decompiledFrameRemainder21) &&
            (decompiledFrameRemainder20) &&
            (decompiledFrameRemainder19) &&
            (decompiledFrameRemainder18) &&
            (decompiledFrameRemainder17) &&
            (decompiledFrameRemainder3)) {
            if (WidgetTheme.field_p != 12) {
              TextFieldValidator.switchMidiTrack(AccountLookupText.field_b[12], 2, false, 1, true, 2);
            }
            WidgetTheme.field_p = 12;
            if (!this.field_f.isActivationRequested((byte) -1)) {
              break regionExit1;
            }
            boolean decompiledFrameRemainder0 = true;
            MouseInputListener.playSoundEffect(IntrusiveNodeHashTable.field_a[45], (byte) -11);
            if (!GuestPlayState.isGuestPlay((byte) 73)) {
              SecondaryNodeDeque.field_f.queueRunHighscore(-1);
              SingleChildWidgetContainer.field_x = null;
              if (TextLayout.field_f == 0) {
                MenuPageTransitionSupport.transitionToMenuPage((byte) -7, 2, param2);
                decompiledFrameRemainder0 = (var9 != 0);
              }
              if (decompiledFrameRemainder0) {
                MenuPageTransitionSupport.transitionToMenuPage((byte) 125, 5, param2);
                if (var9 != 0) {
                  if (ActiveDefenceRunState.field_c.field_e[0].field_d > 0) {
                    MenuPageTransitionSupport.transitionToMenuPage((byte) 38, 6, param2);
                    MenuPageTransitionSupport.transitionToMenuPage((byte) -25, 0, param2);
                  } else {
                    MenuPageTransitionSupport.transitionToMenuPage((byte) -25, 0, param2);
                  }
                }
              }
            } else {
              if (ActiveDefenceRunState.field_c.field_e[0].field_d > 0) {
                MenuPageTransitionSupport.transitionToMenuPage((byte) 38, 6, param2);
                if (var9 != 0) {
                  MenuPageTransitionSupport.transitionToMenuPage((byte) -25, 0, param2);
                }
              } else {
                MenuPageTransitionSupport.transitionToMenuPage((byte) -25, 0, param2);
              }
            }
            stackIn_182_0 = (StartupMeshAndSettingsSupport.field_b > 0) ? 0 : 7;
            ProxyAuthenticationRequiredException.field_e = stackIn_182_0;
            if (var9 == 0) {
              break regionExit1;
            }
          }
          if ((decompiledFrameRemainder22) &&
            (decompiledFrameRemainder21) &&
            (decompiledFrameRemainder20) &&
            (decompiledFrameRemainder19) &&
            (decompiledFrameRemainder18) &&
            (decompiledFrameRemainder3)) {
            if (!this.field_f.isActivationRequested((byte) -1)) {
              break regionExit1;
            }
            TextLayout.field_e = 0;
            if (var9 == 0) {
              break regionExit1;
            }
          }
          if ((decompiledFrameRemainder22) &&
            (decompiledFrameRemainder21) &&
            (decompiledFrameRemainder20) &&
            (decompiledFrameRemainder19) &&
            (decompiledFrameRemainder3)) {
            if (!this.field_f.isActivationRequested((byte) -1)) {
              break regionExit1;
            }
            TextLayout.field_e = 1;
            if (var9 == 0) {
              break regionExit1;
            }
          }
          if ((decompiledFrameRemainder22) &&
            (decompiledFrameRemainder21) &&
            (decompiledFrameRemainder20) &&
            (decompiledFrameRemainder3)) {
            if (!this.field_f.isActivationRequested((byte) -1)) {
              break regionExit1;
            }
            TextLayout.field_e = 2;
            if (var9 == 0) {
              break regionExit1;
            }
          }
          if ((decompiledFrameRemainder22) &&
            (decompiledFrameRemainder21) &&
            (decompiledFrameRemainder3)) {
            if (!this.field_f.isActivationRequested((byte) -1)) {
              break regionExit1;
            }
            if (this.field_a == 4 ||
              2 == this.field_a ||
              this.field_a == 8) {
              ArchiveSourceManager.queueMenuPageExit(this.field_a, 19741, this.field_a);
              if (var9 == 0) {
                break regionExit1;
              }
            }
            if (6 != this.field_a) {
              break regionExit1;
            }
            stackIn_204_0 = (TextLayout.field_f == 0) ? 2 : 5;
            ArchiveSourceManager.queueMenuPageExit(stackIn_204_0, 19741, 6);
            if (var9 == 0) {
              break regionExit1;
            }
          }
          if ((decompiledFrameRemainder22) &&
            (decompiledFrameRemainder3)) {
            if (!this.field_f.isActivationRequested((byte) -1)) {
              break regionExit1;
            }
            if (!this.isMenuOptionVisible(param0, -114)) {
              break regionExit1;
            }
            AccountDialogAndAgeSupport.field_a = AccountDialogAndAgeSupport.field_a - 1;
            if (this.isMenuOptionVisible(param0, -44)) {
              break regionExit1;
            }
            this.field_f.field_h = 2;
            if (var9 == 0) {
              break regionExit1;
            }
          }
          if (decompiledFrameRemainder3) {
            if (!this.field_f.isActivationRequested((byte) -1)) {
              break regionExit1;
            }
            if (!this.isMenuOptionVisible(param0, 126)) {
              break regionExit1;
            }
            AccountDialogAndAgeSupport.field_a = AccountDialogAndAgeSupport.field_a + 1;
            if (this.isMenuOptionVisible(param0, 125)) {
              break regionExit1;
            }
            this.field_f.field_h = 0;
            if (var9 == 0) {
              break regionExit1;
            }
          }
          if (this.field_f.isActivationRequested((byte) -1)) {
            if (PacketBuffer.field_k != null) {
              DefencePlayerState.exitFullscreen(!param1);
            }
            GameMenuPage.openQuitPage(-99, AsyncUrlDownload.getActiveApplet((byte) -120));
          }
        }
        if (param1) {
          this.field_j = 123;
        }
    }

    final void restoreDefaultOptionSelection(boolean param0, byte param1) {
        int var3 = 0;
        if (param1 <= 8) {
          this.field_f = (MenuSelectionInput) null;
        }
        if (7 == this.field_a) {
          var3 = -1;
        }
        if (this.field_a == 0 &&
          this.field_f.field_h != -1) {
          var3 = this.field_f.field_h;
        }
        if (this.field_a == 1 &&
          this.field_f.field_h != -1 &&
          MenuPageState.field_c != -1) {
          var3 = this.field_f.field_h;
        }
        if (3 == this.field_a) {
          var3 = 2;
        }
        this.field_f.initializeSelection(var3, this.findOptionAt(DiskCacheWorker.field_d, -21016, AccountNameAndSpriteSupport.field_a), 0, param0);
        this.field_h = -1;
        if (this.field_a == 7) {
          ThreeSliceButtonPainter.initializeMembershipButtonSelection(0, param0);
        }
    }

    private final void drawHighscorePanel(int param0) {
        int stackIn_51_0 = 0;
        int stackIn_51_1 = 0;
        int stackIn_93_0 = 0;
        int stackIn_93_1 = 0;
        String stackIn_96_0 = null;
        int var2 = 0;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8_int = 0;
        String var8 = null;
        int var9_int = 0;
        String var9 = null;
        int var10 = 0;
        BinaryBitmapFont var10_ref_sc = null;
        int var11_int = 0;
        HighscoreTable var11 = null;
        String[] var12 = null;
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
        String var24 = null;
        int var25 = 0;
        int var26 = 0;
        int var27 = 0;
        int var28 = 0;
        int[] var32 = null;
        String var9Lifetime1;
        int var10Lifetime1;
        int var18Lifetime1;
        int var18Lifetime2;
        int var19Lifetime1;
        int var19Lifetime2;
        int var20Lifetime1;
        int var21Lifetime1;
        int var22Lifetime1;
        int var26Lifetime1;
        int var18Lifetime2Lifetime1;
        int var19Lifetime2Lifetime1;
        var28 = OrbDefence.field_D ? 1 : 0;
        var3 = this.drawMenuBackdrop((byte) -12);
        var4 = 123;
        var5 = 108;
        var6 = 394;
        if (ArchiveRequest.field_m == 2) {
          var6 += 20;
          var4 -= 10;
        }
        var7 = 280;
        if (ArchiveRequest.field_m == 3) {
          var4 -= 10;
          var6 += 20;
        }
        var2 = 0;
        if (param0 <= 34) {
          this.field_i = -11;
        }
        SoftwareRasterizer.drawRectangleOutline(var2 + var4, var2 + var5, -(var2 * 2) + var6, -(var2 * 2) + var7, var3);
        var2++;
        SoftwareRasterizer.drawRectangleOutline(var4 + var2, var2 + var5, -(var2 * 2) + var6, var7 - var2 * 2, var3);
        var2++;
        SoftwareRasterizer.drawRectangleOutline(var4 + var2, var2 + var5, -(2 * var2) + var6, -(2 * var2) + var7, 0);
        var2++;
        var8_int = var2 + var5;
        while (var5 - (-var7 + var2) > var8_int) {
          SoftwareRasterizer.drawHorizontalLineAlpha(var2 + var4, var8_int, var6 - 2 * var2, 0, 128);
          var8_int++;
          if (var28 == 0) {
            continue;
          }
          break;
        }
        var8 = RememberedLoginMethod.field_a;
        if (TextLayout.field_e == 1) {
          var8 = EmailLoginCredentials.field_e;
        }
        if (2 == TextLayout.field_e) {
          var8 = ProxyAuthenticationRequiredException.field_c;
        }
        boolean decompiledFrameCompleted0 = true;
        boolean decompiledFrameRemainder3 = true;
        boolean decompiledFrameRemainder2 = true;
        boolean decompiledFrameRemainder1 = true;
        boolean decompiledFrameCompleted1 = true;
        this.drawGlowingMenuTitle(-29253, var8);
        if (!GuestPlayState.isGuestPlay((byte) 67)) {
          var9_int = 0;
          while (var9_int < 6) {
            var10 = 0;
            var11_int = 0;
            stackIn_51_0 = -1;
            stackIn_51_1 = ~var9_int;
            if (var28 != 0) {
              decompiledFrameCompleted1 = false;
              break;
            }
            if (stackIn_51_0 == stackIn_51_1) {
              var11_int = 160;
              var10 = 75;
            }
            if (var9_int == 1) {
              var11_int = 240;
              var10 = 75;
            }
            if (var9_int == 2) {
              var11_int = 320;
              var10 = 75;
            }
            if (var9_int == 3) {
              var11_int = 160;
              var10 = 565;
            }
            if (var9_int == 4) {
              var11_int = 240;
              var10 = 565;
            }
            if (5 == var9_int) {
              var11_int = 320;
              var10 = 565;
            }
            var11_int -= 30;
            var10 -= 40;
            if ((GuestPlayState.isGuestPlay((byte) 74) ||
              !(StartupMeshAndSettingsSupport.field_b > 0)) && var9_int > 0) {
              WorldParticle.field_n.drawHalfSize(var10 + 8, var11_int);
            }
            if (~GuestPlayState.field_a != ~var9_int) {
              TextFieldValidator.field_g[var9_int].drawScaledAdditive(var10, var11_int, 80, 60, 255);
              if (!(var10 > AccountNameAndSpriteSupport.field_a) &&
                !(DiskCacheWorker.field_d < var11_int) &&
                !(AccountNameAndSpriteSupport.field_a >= (var10 + 80)) &&
                !((60 + var11_int) <= DiskCacheWorker.field_d) &&
                CheckboxWidget.field_G == 1) {
                SingleChildWidgetContainer.field_x = null;
                GuestPlayState.field_a = var9_int;
              }
            } else {
              AccountNameAndMenuTextSupport.field_ab.drawAdditive(var10, var11_int - 5, 192);
              TextFieldValidator.field_g[var9_int].drawScaledAdditive(var10, var11_int, 80, 60, 255);
            }
            RegistrationAgreementPane.field_I.drawCentred(WeightedLruCache.field_g[var9_int], 40 + var10, var11_int + 70, 16777215, 0);
            var9_int++;
          }
        }
        if ((decompiledFrameCompleted1) &&
          (decompiledFrameRemainder2 = !(GuestPlayState.isGuestPlay((byte) -99))) &&
          (decompiledFrameRemainder1 = (SingleChildWidgetContainer.field_x == null))) {
          stackIn_51_0 = 1;
          stackIn_51_1 = 3;
        }
        if ((decompiledFrameRemainder2) &&
          (decompiledFrameRemainder1)) {
          SingleChildWidgetContainer.field_x = RasterBuffer.requestHighscoreTable(stackIn_51_0, stackIn_51_1, GuestPlayState.field_a, 10, (byte) -38);
        }
        if (decompiledFrameRemainder2) {
          boolean decompiledFrameRemainder0 = true;
          var10_ref_sc = RegistrationAgreementPane.field_I;
          var11 = SingleChildWidgetContainer.field_x;
          if (!var11.field_h) {
            var9 = FrameClockAndArchiveSupport.field_f;
            decompiledFrameRemainder0 = (var28 != 0);
          }
          if (decompiledFrameRemainder0) {
            if (null == var11.field_i) {
              var9 = CredentialPacketBuffer.field_b;
              decompiledFrameRemainder0 = (var28 != 0);
            }
            if (decompiledFrameRemainder0) {
              var9 = PcmOutputWorker.field_a;
              var12 = var11.field_i[TextLayout.field_e];
              var32 = var11.field_l[TextLayout.field_e];
              var14 = ValidatedTextField.findSubmittedHighscoreRow(TextLayout.field_e, -1, DropTargetWidgetContainer.field_A, var11);
              var10_ref_sc.stringWidth("10. ");
              var15 = ClientFontResources.field_c.field_H + 140;
              var16 = 310;
              var17 = 320;
              var15 -= 20;
              var18 = 128;
              var19 = 512;
              var20 = 28900 - (ClientFontResources.field_c.field_H / 2 + (240 - var15)) * (240 + (-var15 + ClientFontResources.field_c.field_H / 2));
              var21 = 128;
              if (var20 > 0) {
                var21 = (int)Math.sqrt((double)var20);
              }
              var18Lifetime1 = -var21 + var17;
              var19Lifetime1 = 320 + var21;
              var22 = 16777215;
              if (~var2 == ~var14) {
                var22 = 16759807;
              }
              var10_ref_sc.drawString(MeshProjectionSupport.field_d, var18Lifetime1, var15, var22, -1);
              var10_ref_sc.drawCentred(QuickChatPhraseLoader.field_e, var16 + (var19Lifetime1 - 320) / 4, var15, var22, -1);
              var10_ref_sc.drawRightAligned(NameSuggestionsPanel.field_F, var19Lifetime1, var15, var22, -1);
              var15 += 20;
              var2 = 0;
              while (var2 < 10) {
                var18Lifetime2 = 128;
                var19Lifetime2 = 512;
                var20Lifetime1 = 28900 - (-var15 + 240 + ClientFontResources.field_c.field_H / 2) * (ClientFontResources.field_c.field_H / 2 + (-var15 + 240));
                var21Lifetime1 = 128;
                stackIn_93_0 = -1;
                stackIn_93_1 = ~var20Lifetime1;
                if (var28 != 0) {
                  decompiledFrameCompleted0 = false;
                  break;
                }
                if (stackIn_93_0 > stackIn_93_1) {
                  var21Lifetime1 = (int)Math.sqrt((double)var20Lifetime1);
                }
                var18Lifetime2Lifetime1 = var17 - var21Lifetime1;
                var19Lifetime2Lifetime1 = 320 + var21Lifetime1;
                if (null != var12[var2]) {
                  var22Lifetime1 = 16777215;
                  var23 = var32[var2];
                  var24 = var12[var2];
                  if (var2 == var14) {
                    SoftwareRasterizer.fillRoundedRectangleAlpha(var18Lifetime2Lifetime1 - 30, -12 + var15, -var18Lifetime2Lifetime1 + (60 + var19Lifetime2Lifetime1), 16, 6, 16759807, 64);
                    var22Lifetime1 = 16759807;
                  }
                  boolean decompiledFrameRemainder4 = true;
                  ClientFontResources.field_c.drawRightAligned(1 + var2 + ". ", var18Lifetime2Lifetime1 - 1, var15, 0, 0);
                  ClientFontResources.field_c.drawString(var24, var18Lifetime2Lifetime1 - 1, var15, 0, 0);
                  ClientFontResources.field_c.drawRightAligned(1 + var2 + ". ", var18Lifetime2Lifetime1, -1 + var15, 0, 0);
                  ClientFontResources.field_c.drawString(var24, var18Lifetime2Lifetime1, var15 - 1, 0, 0);
                  ClientFontResources.field_c.drawRightAligned(var2 + 1 + ". ", var18Lifetime2Lifetime1, var15, var22Lifetime1, -1);
                  ClientFontResources.field_c.drawString(var24, var18Lifetime2Lifetime1, var15, var22Lifetime1, -1);
                  var25 = var23 % 105;
                  if (var25 >= 100) {
                    var26 = 0;
                    while ((var25 - 99) > var26) {
                      AccountNameAndMenuTextSupport.field_ab.drawQuarterSizeAveraged(-11 + var16 + ((var19Lifetime2Lifetime1 - 320) / 4 + (8 * (100 - (var25 - 2 * var26)) + (int)(Math.sin((double)var2 + 0.005 * (double)ClientClockAndIntroState.correctedCurrentTimeMillis(-78)) * 8.0))), var15 - 14);
                      var26++;
                    }
                    ClientFontResources.field_c.drawCentred(this.formatScoreResultLabel(var25, -70), (-320 + var19Lifetime2Lifetime1) / 4 + var16, var15 - 1, 0, 0);
                    ClientFontResources.field_c.drawCentred(this.formatScoreResultLabel(var25, -86), var16 + ((var19Lifetime2Lifetime1 - 320) / 4 - 1), var15, 0, 0);
                    ClientFontResources.field_c.drawCentred(this.formatScoreResultLabel(var25, -75), (var19Lifetime2Lifetime1 - 320) / 4 + var16, var15, var22Lifetime1, -1);
                    decompiledFrameRemainder4 = false;
                  }
                  else {
                    if (var25 < 100 &&
                      0 < var25) {
                      var26Lifetime1 = 11 + (-1 + var25) / 11 * 11;
                      var27 = DefaultTextWidgetRenderer.field_f[GuestPlayState.field_a][-1 + var26Lifetime1];
                      CircularSliderPainter.field_g[12 * var27].drawQuarterSizeAveraged(-11 + (var19Lifetime2Lifetime1 - 320) / 4 - (-var16 - (int)(8.0 * Math.sin(0.005 * (double)ClientClockAndIntroState.correctedCurrentTimeMillis(122) + (double)var2))), var15 - 16);
                      ClientFontResources.field_c.drawCentred(this.formatScoreResultLabel(var25, -114), var16 + (var19Lifetime2Lifetime1 - 320) / 4, var15 - 1, 0, 0);
                      ClientFontResources.field_c.drawCentred(this.formatScoreResultLabel(var25, -124), -1 + var16 + (-320 + var19Lifetime2Lifetime1) / 4, var15, 0, 0);
                      ClientFontResources.field_c.drawCentred(this.formatScoreResultLabel(var25, -81), var16 + (-320 + var19Lifetime2Lifetime1) / 4, var15, var22Lifetime1, -1);
                    } else {
                      ClientFontResources.field_c.drawCentred(this.formatScoreResultLabel(var25, -126), -1 + (var16 + (-320 + var19Lifetime2Lifetime1) / 4), var15, 0, 0);
                      ClientFontResources.field_c.drawCentred(this.formatScoreResultLabel(var25, -80), (-320 + var19Lifetime2Lifetime1) / 4 + var16, -1 + var15, 0, 0);
                      ClientFontResources.field_c.drawCentred(this.formatScoreResultLabel(var25, -75), var16 + (-320 + var19Lifetime2Lifetime1) / 4, var15, var22Lifetime1, -1);
                    }
                  }
                  ClientFontResources.field_c.drawRightAligned(this.formatGroupedScore(var23 / 105, -1001), var19Lifetime2Lifetime1 - 1, var15, 0, 0);
                  ClientFontResources.field_c.drawRightAligned(this.formatGroupedScore(var23 / 105, -1001), var19Lifetime2Lifetime1, var15 - 1, 0, 0);
                  ClientFontResources.field_c.drawRightAligned(this.formatGroupedScore(var23 / 105, -1001), var19Lifetime2Lifetime1, var15, var22Lifetime1, -1);
                  var9 = "";
                }
                var15 += 20;
                var2++;
              }
              if ((decompiledFrameCompleted0) &&
                (SecondaryNodeDeque.field_f != null &&
                var14 == -1 &&
                ~GuestPlayState.field_a == ~SecondaryNodeDeque.field_f.field_b)) {
                SoftwareRasterizer.fillRoundedRectangleAlpha(148, var15 - 12, 344, 16, 6, 16759807, 64);
                ClientFontResources.field_c.drawString(WeightedLruCache.field_h, 168, var15, 16759807, -1);
                ClientFontResources.field_c.drawCentred(this.formatScoreResultLabel(ActiveDefenceRunState.field_c.field_x, -88), 348, var15, 16759807, -1);
                ClientFontResources.field_c.drawRightAligned(this.formatGroupedScore(ActiveDefenceRunState.field_c.field_e[0].field_d, -1001), 462, var15, 16759807, -1);
              }
            }
          }
          if (decompiledFrameCompleted0) {
            decompiledFrameRemainder3 = (var28 != 0);
          }
        }
        if ((decompiledFrameRemainder3) &&
          (decompiledFrameCompleted0)) {
          var9 = PcmOutputWorker.field_a;
        }
        if (decompiledFrameCompleted0) {
          stackIn_93_0 = RegistrationAgreementPane.field_I.field_H;
          stackIn_93_1 = 240;
        }
        var10Lifetime1 = stackIn_93_0 + stackIn_93_1;
        RegistrationAgreementPane.field_I.drawCentred(var9, 320, var10Lifetime1, 16777215, -1);
        if (!GuestPlayState.isGuestPlay((byte) -92)) {
          stackIn_96_0 = LabeledWidgetContainer.field_L;
        } else {
          stackIn_96_0 = GameArchiveAndDisplayNameSupport.field_a;
        }
        var9Lifetime1 = stackIn_96_0;
        ClientFontResources.field_c.drawCentred(var9Lifetime1, 320, 220 + RegistrationAgreementPane.field_I.field_H + 140, 16777215, -1);
    }

    private final void drawMenuOption(byte param0, boolean param1, int param2) {
        int stackIn_13_0 = 0;
        int stackIn_99_0 = 0;
        int stackIn_99_1 = 0;
        int stackIn_102_0 = 0;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        String var8 = null;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        BinaryBitmapFont var12 = null;
        int var13 = 0;
        int var14 = 0;
        int var15 = 0;
        int var16 = 0;
        int var17 = 0;
        int var18 = 0;
        int var19 = 0;
        int var13Lifetime1;
        int var14Lifetime1;
        int var15Lifetime1;
        int var18Lifetime1;
        var19 = OrbDefence.field_D ? 1 : 0;
        if (param0 != 16) {
          this.restoreDefaultOptionSelection(true, (byte) 123);
        }
        var4 = this.getOptionTop(param2, (byte) 24);
        var5 = this.getOptionLeft(param0 ^ -29203, param2);
        var6 = this.getOptionRight(-97, param2);
        var7 = RasterStateSnapshot.field_q[this.field_a][param2];
        var8 = MusicPatchPcmStream.field_n[var7];
        if (var8 == null) {
          var8 = "ERROR: missing text";
        }
        var9 = -var5 + this.getOptionRight(param0 - 128, param2);
        var10 = this.getOptionHeight(param2, (byte) 123);
        if (param1) {
        }
        if (var7 >= 8 &&
          10 >= var7 &&
          TextLayout.field_e != param2) {
        }
        stackIn_13_0 = (param1) ? 16759807 : 16777215;
        var11 = stackIn_13_0;
        var12 = RegistrationAgreementPane.field_I;
        var13 = -var12.field_B + (-ProxyAuthenticationRequiredException.field_d[0].field_t + (var10 - ProxyAuthenticationRequiredException.field_d[6].field_t)) - var12.field_H;
        var13Lifetime1 = -16;
        if (var7 != 12 &&
          var7 != 13) {
          var14 = 1;
          if (var7 == 20 && (!(StartupMeshAndSettingsSupport.field_b > 0) ||
            GuestPlayState.isGuestPlay((byte) 120))) {
            var14 = 0;
          }
          if (var7 == 21 && (!(StartupMeshAndSettingsSupport.field_b > 0) ||
            GuestPlayState.isGuestPlay((byte) 49))) {
            var14 = 0;
          }
          if (22 == var7 && (0 == (DefencePlayerState.field_g & 8) ||
            !(StartupMeshAndSettingsSupport.field_b > 0) ||
            GuestPlayState.isGuestPlay((byte) 118))) {
            var14 = 0;
          }
          if (23 == var7 && ((4194304 & DefencePlayerState.field_g) == 0 ||
            !(StartupMeshAndSettingsSupport.field_b > 0) ||
            GuestPlayState.isGuestPlay((byte) 59))) {
            var14 = 0;
          }
          if (var7 == 24 && ((DefencePlayerState.field_g & 4194304) == 0 ||
            !(StartupMeshAndSettingsSupport.field_b > 0) ||
            GuestPlayState.isGuestPlay((byte) 43))) {
            var14 = 0;
          }
          boolean decompiledFrameRemainder1 = true;
          var15 = 32;
          if (var7 < 19 ||
            var7 > 24) {
            if (16777215 == var11) {
              BufferedSocket.field_a.setAsRasterTarget(param0 - 56);
              TextHotspotBounds.field_t.drawCentred(var8.toLowerCase(), (var9 >> 1) + var5, ProxyAuthenticationRequiredException.field_d[0].field_t + (var4 + (TextHotspotBounds.field_t.field_H + (var13Lifetime1 >> 1))), 0, -1);
              MenuRasterAndAnimationSupport.field_b.bindAsRenderTarget();
              decompiledFrameRemainder1 = (var19 != 0);
            }
            if (decompiledFrameRemainder1) {
              TextHotspotBounds.field_t.drawCentred(var8.toLowerCase(), (var9 >> 1) + var5, (var13Lifetime1 >> 1) + (ProxyAuthenticationRequiredException.field_d[0].field_t + (TextHotspotBounds.field_t.field_H + var4)), 1, -1);
              if (var11 == 16777215) {
                SoftwareRasterizer.blurRectangle(2, 2, 10 + var5, var4 - 1, var6 + (-var5 - 20), var15);
              }
              if (var11 != 16777215 ||
                var19 != 0) {
                SoftwareRasterizer.blurRectangle(10, 2, var5 + 10, var4 - 1, -20 - var5 + var6, var15);
              }
              BufferedSocket.field_a.setAsRasterTarget(param0 - 56);
              TextHotspotBounds.field_t.drawCentred(var8.toLowerCase(), (var9 >> 1) + var5, ProxyAuthenticationRequiredException.field_d[0].field_t + (var4 + (TextHotspotBounds.field_t.field_H + (var13Lifetime1 >> 1))), 0, -1);
              MenuRasterAndAnimationSupport.field_b.bindAsRenderTarget();
            }
          }
          if ((decompiledFrameRemainder1) && (!(var7 < 19) &&
            !(var7 > 24) || var19 != 0)) {
            var5 = 150;
            if (var11 == 16777215) {
              BufferedSocket.field_a.setAsRasterTarget(param0 ^ -56);
              TextHotspotBounds.field_t.drawString(var8.toLowerCase(), var5, (var13Lifetime1 >> 1) + ProxyAuthenticationRequiredException.field_d[0].field_t + (var4 + TextHotspotBounds.field_t.field_H), 0, -1);
              MenuRasterAndAnimationSupport.field_b.bindAsRenderTarget();
              if (var19 != 0) {
                TextHotspotBounds.field_t.drawString(var8.toLowerCase(), var5, (var13Lifetime1 >> 1) + (TextHotspotBounds.field_t.field_H + (var4 + ProxyAuthenticationRequiredException.field_d[0].field_t)), 1, -1);
                if (16777215 != var11) {
                  SoftwareRasterizer.blurRectangle(10, 2, -10 + var5, -1 + var4, -20 + (var6 - var5), var15);
                }
                SoftwareRasterizer.blurRectangle(2, 2, -10 + var5, var4 - 1, -20 + (-var5 + var6), var15);
                BufferedSocket.field_a.setAsRasterTarget(-40);
                TextHotspotBounds.field_t.drawString(var8.toLowerCase(), var5, var4 + TextHotspotBounds.field_t.field_H - (-ProxyAuthenticationRequiredException.field_d[0].field_t - (var13Lifetime1 >> 1)), 0, -1);
                MenuRasterAndAnimationSupport.field_b.bindAsRenderTarget();
              }
            } else {
              TextHotspotBounds.field_t.drawString(var8.toLowerCase(), var5, (var13Lifetime1 >> 1) + (TextHotspotBounds.field_t.field_H + (var4 + ProxyAuthenticationRequiredException.field_d[0].field_t)), 1, -1);
              SoftwareRasterizer.blurRectangle(10, 2, -10 + var5, -1 + var4, -20 + (var6 - var5), var15);
              if (16777215 == var11 ||
                var19 != 0) {
                SoftwareRasterizer.blurRectangle(2, 2, -10 + var5, var4 - 1, -20 + (-var5 + var6), var15);
              }
              BufferedSocket.field_a.setAsRasterTarget(-40);
              TextHotspotBounds.field_t.drawString(var8.toLowerCase(), var5, var4 + TextHotspotBounds.field_t.field_H - (-ProxyAuthenticationRequiredException.field_d[0].field_t - (var13Lifetime1 >> 1)), 0, -1);
              MenuRasterAndAnimationSupport.field_b.bindAsRenderTarget();
            }
          }
          boolean decompiledFrameRemainder0 = true;
          if (var14 == 0) {
            if (!(StartupMeshAndSettingsSupport.field_b > 0) ||
              GuestPlayState.isGuestPlay((byte) -117)) {
              WorldParticle.field_n.drawQuarterSizeAveraged(8 + TextHotspotBounds.field_t.stringWidth(var8.toLowerCase()) + var5, -4 + var4);
              decompiledFrameRemainder0 = (var11 == 16759807);
              if (decompiledFrameRemainder0) {
                ClientFontResources.field_c.drawParagraph(CheckboxWidget.field_I, 340, 210, 160, 80, 16711680, 0, 1, 1, 18);
                decompiledFrameRemainder0 = (var19 != 0);
              }
            }
            if (decompiledFrameRemainder0) {
              DelegatingCanvas.field_d.drawQuarterSizeAveraged(var5 + (TextHotspotBounds.field_t.stringWidth(var8.toLowerCase()) + 8), var4 - 4);
              if (var11 == 16759807) {
                var16 = 2;
                if (var7 == 22) {
                  var16 = 3;
                  if (var19 != 0 && (var7 == 23 ||
                    24 == var7)) {
                    var16 = 22;
                  }
                } else {
                  if (var7 == 23 ||
                    24 == var7) {
                    var16 = 22;
                  }
                }
                ClientFontResources.field_c.drawParagraph(CrossfadingMidiPcmStream.substituteIndexedPlaceholders(-415993727, new String[]{HighscoreTable.field_j[var16]}, LockedLevelAndStartupSupport.field_b), 340, 210, 160, 80, 16711680, -1, 1, 1, 18);
              }
            }
          }
        }
        if (var7 == 12 ||
          var7 == 13 || var19 != 0) {
          var5 -= 8;
          var14Lifetime1 = 128 + FrameTimer.field_c + 9;
          var15Lifetime1 = var5 + (-var14Lifetime1 + var9 >> 1);
          var16 = 32;
          if (var11 != 16777215) {
            TextHotspotBounds.field_t.drawRightAligned(var8.toLowerCase(), var5 + (var9 >> 1), (var13Lifetime1 >> 1) + (var4 + TextHotspotBounds.field_t.field_H + ProxyAuthenticationRequiredException.field_d[0].field_t), 1, -1);
            SoftwareRasterizer.blurRectangle(10, 2, 10 + var5, -1 + var4, -20 + var6 - var5, var16);
            BufferedSocket.field_a.setAsRasterTarget(-40);
            TextHotspotBounds.field_t.drawRightAligned(var8.toLowerCase(), (var9 >> 1) + var5, ProxyAuthenticationRequiredException.field_d[0].field_t + TextHotspotBounds.field_t.field_H + (var4 + (var13Lifetime1 >> 1)), 0, -1);
            MenuRasterAndAnimationSupport.field_b.bindAsRenderTarget();
          }
          if (var11 == 16777215 ||
            var19 != 0) {
            BufferedSocket.field_a.setAsRasterTarget(param0 ^ -56);
            TextHotspotBounds.field_t.drawRightAligned(var8.toLowerCase(), (var9 >> 1) + var5, ProxyAuthenticationRequiredException.field_d[0].field_t + TextHotspotBounds.field_t.field_H + (var4 + (var13Lifetime1 >> 1)), 0, -1);
            MenuRasterAndAnimationSupport.field_b.bindAsRenderTarget();
          }
          var15Lifetime1 = var15Lifetime1 + (FrameTimer.field_c + 16);
          var17 = 0;
          var18 = var15Lifetime1;
          while (true) {
            if (var18 < (128 + var15Lifetime1)) {
              stackIn_99_0 = 0;
              stackIn_99_1 = var17;
              if (var19 == 0) {
                if (stackIn_99_0 == stackIn_99_1) {
                  SoftwareRasterizer.fillRectangle(-2 + var18, -var17 - 2 - 1 + (var4 + var10 / 2), 12, var17 * 2 + 6, 3351108);
                } else {
                  SoftwareRasterizer.fillRectangle(var18, -1 + var4 + var10 / 2 - 2 - var17, 10, 6 + var17 * 2, 3351108);
                }
                if (var17 == 3) {
                  SoftwareRasterizer.fillRectangle(var18 + 22, -var17 - 3 + (var4 + var10 / 2), 12, 2 * var17 + 6, 3351108);
                } else {
                  SoftwareRasterizer.fillRectangle(var18 + 22, -var17 - 2 + (-1 + var10 / 2 + var4), 10, var17 * 2 + 6, 3351108);
                }
                SoftwareRasterizer.fillRectangle(var18, -var17 + var10 / 2 + (var4 - 1), 8, 2 + var17 * 2, var11);
                SoftwareRasterizer.fillRectangle(var18 + 24, -var17 + (-1 + var4 + var10 / 2), 8, var17 * 2 + 2, var11);
                SoftwareRasterizer.fillRectangle(var18 + 12, -2 + (-1 + var10 / 2 + var4), 8, 6, 3351108);
                SoftwareRasterizer.fillRectangle(var18 + 14, var4 + var10 / 2 - 1, 4, 2, var11);
                var17++;
                var18 += 32;
                continue;
              }
            } else {
              stackIn_99_0 = var7;
              stackIn_99_1 = 12;
            }
            break;
          }
          if (stackIn_99_0 != stackIn_99_1) {
            stackIn_102_0 = ImageProducerRasterBuffer.field_g;
          } else {
            stackIn_102_0 = TickSliderPainter.field_f;
          }
          var18Lifetime1 = stackIn_102_0;
          SoftwareRasterizer.fillRectangle(-2 + (var15Lifetime1 + (var18Lifetime1 >> 1)) - 2, 3 + (var4 - 2), 8, 4 + (-6 + var10), 3351108);
          SoftwareRasterizer.fillRectangle(var15Lifetime1 - (-(var18Lifetime1 >> 1) + 2), 3 + var4, 4, -6 + var10, var11);
        }
    }

    private final String formatGroupedScore(int param0, int param1) {
        String var3 = null;
        int var4 = 0;
        int var5 = 0;
        String var6 = null;
        int stackIn_10_0 = 0;
        int stackIn_10_1 = 0;
        String var3Lifetime1;
        String var3Lifetime2;
        String var6Lifetime1;
        String var6Lifetime2;
        var5 = OrbDefence.field_D ? 1 : 0;
        var3 = "";
        var6 = var3;
        var3Lifetime1 = var6;
        var6Lifetime1 = var3Lifetime1;
        var3Lifetime2 = var6Lifetime1;
        boolean decompiledNaturalLoopExit0 = false;
        while (!(decompiledNaturalLoopExit0 = (param0 < 1000))) {
          var4 = param0 % 1000;
          var6Lifetime2 = var4 + var3Lifetime2;
          var3Lifetime2 = var6Lifetime2;
          var3Lifetime2 = var6Lifetime2;
          var3Lifetime2 = var6Lifetime2;
          param0 = param0 / 1000;
          stackIn_10_0 = 10;
          stackIn_10_1 = var4;
          if (var5 == 0) {
            if (stackIn_10_0 > stackIn_10_1) {
              var3Lifetime2 = TickSliderPainter.field_k + "00" + var6Lifetime2;
            } else if (100 > var4) {
              var3Lifetime2 = TickSliderPainter.field_k + "0" + var3Lifetime2;
            } else {
              var3Lifetime2 = TickSliderPainter.field_k + var3Lifetime2;
            }
            continue;
          }
          break;
        }
        if (decompiledNaturalLoopExit0) {
          stackIn_10_0 = param1;
          stackIn_10_1 = -1001;
        }
        if (stackIn_10_0 != stackIn_10_1) {
          this.field_j = 107;
        }
        return param0 + var3Lifetime2;
    }

    private final int getOptionRight(int param0, int param1) {
        if (param0 >= -92) {
          GameMenuPage.clearStaticReferences(-40);
        }
        if (this.field_a == 2 &&
          !GuestPlayState.isGuestPlay((byte) 68)) {
          return this.getOptionLeft(-29187, param1) + 180;
        }
        if (this.field_a == 2 &&
          GuestPlayState.isGuestPlay((byte) 68)) {
          return PendingBinarySubmission.field_g[this.field_a] + 100;
        }
        if (this.field_a == 3) {
          return this.getOptionLeft(-29187, param1) + 200;
        }
        if (this.field_a != 4 &&
          this.field_a != 5) {
          return PendingBinarySubmission.field_g[this.field_a];
        }
        return 400 + this.getOptionLeft(-29187, param1);
    }

    private final int drawMenuBackdrop(byte param0) {
        int stackIn_31_0 = 0;
        int stackIn_40_0 = 0;
        int stackIn_51_0 = 0;
        int var2 = 0;
        int var3 = 0;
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
        int var15_int = 0;
        long var15 = 0L;
        int var16 = 0;
        int var17 = 0;
        int var18 = 0;
        int var19 = 0;
        int var20 = 0;
        int var5Lifetime1;
        int var6Lifetime1;
        int var13Lifetime1;
        int var15_intLifetime1;
        int var16Lifetime1;
        int var17Lifetime1;
        int var17Lifetime2;
        int var18Lifetime1;
        int var18Lifetime2;
        var20 = OrbDefence.field_D ? 1 : 0;
        var2 = 2228258;
        if (1 != this.field_a) {
          SoftwareRasterizer.fillRectangle(0, 240, 640, 240, 4456516);
          var3 = 5;
          var4 = 0;
          do {
            if (var4 >= 640) {
              var4 = 240;
              break;
            }
            SoftwareRasterizer.addVerticalLine(var4, 240, 240, var2);
            var4 = var4 + var3;
          } while (var20 == 0);
          do {
            if (var4 >= 480) {
              var4 = 240;
              break;
            }
            SoftwareRasterizer.addHorizontalLine(0, var4, 640, var2);
            var4 = var4 + var3;
          } while (var20 == 0);
          do {
            if (var4 >= 480) {
              var4 = 0;
              SoftwareRasterizer.drawRectangleOutline(var4, var4, -(var4 * 2) + 640, -(2 * var4) + 480, 9737364);
              var4++;
              SoftwareRasterizer.drawRectangleOutline(var4, var4, 640 - 2 * var4, -(2 * var4) + 480, 9737364);
              var4++;
              SoftwareRasterizer.drawRectangleOutline(var4, var4, -(var4 * 2) + 640, -(var4 * 2) + 480, 9737364);
              var4++;
              SoftwareRasterizer.drawRectangleOutline(var4, var4, -(var4 * 2) + 640, 480 - 2 * var4, 0);
              var4++;
              SoftwareRasterizer.drawRectangleOutline(var4, var4, -(2 * var4) + 640, -(2 * var4) + 480, 5789784);
              var4++;
              break;
            }
            SoftwareRasterizer.drawHorizontalLineAlpha(0, var4, 640, 0, (480 - var4) * 256 / 240);
            var4++;
          } while (var20 == 0);
          SoftwareRasterizer.drawRectangleOutline(var4, var4, -(2 * var4) + 640, 480 - 2 * var4, 0);
        }
        var3 = 4000;
        var3 = (4000 * StrongCacheEntry.field_o + 3695 * (-StrongCacheEntry.field_o + 100)) / 100;
        SoftwareRasterizer.fillCircle(320, 240, var3 * 215 / 4000, 0);
        SoftwareRasterizer.addRadialGlowClippedSpans(5112, 3832, var3, 256, FrameClockAndArchiveSupport.field_b);
        var4 = 300 * StrongCacheEntry.field_o / 100 + 3200;
        if (param0 != -12) {
          this.field_i = -86;
        }
        var5 = 320;
        var6 = 240;
        var7 = 120 * var4 / 3200;
        var8 = var4 * 100 / 3200;
        var9 = var4 * 3 / 4;
        var10 = var7 * var7;
        var11 = var8 * var8;
        var12 = var9 * var9 >>> 8;
        var14 = 0;
        var15_int = -var7;
        boolean decompiledNaturalLoopExit1 = false;
        while (!(decompiledNaturalLoopExit1 = (var15_int >= 0))) {
          var13 = var14;
          stackIn_31_0 = var12 * (var10 - (1 + var15_int) * (1 + var15_int));
          if (var20 == 0) {
            var16 = stackIn_31_0;
            while ((var10 * var14 * var14) < var16) {
              var14++;
            }
            var17 = var15_int + (var7 + (10 + (var6 - (var4 >> 4))));
            var18 = -52 * (var7 + var15_int) / (var7 + var8) + 60;
            SoftwareRasterizer.drawHorizontalLineAlpha(-var13 + var5, var17, 2 * var13, 16777215, var18);
            IntrusiveDequeCursor.drawHorizontalAlphaGradient(var18, 121, 16777215, var17, -var14 + var5, 0, var14 - var13);
            IntrusiveDequeCursor.drawHorizontalAlphaGradient(0, 80, 16777215, var17, var5 + var13, var18, -var13 + var14);
            var15_int++;
            continue;
          }
          break;
        }
        if (decompiledNaturalLoopExit1) {
          stackIn_31_0 = 0;
        }
        var15_intLifetime1 = stackIn_31_0;
        boolean decompiledNaturalLoopExit0 = false;
        while (!(decompiledNaturalLoopExit0 = (var15_intLifetime1 >= var8))) {
          var13Lifetime1 = var14;
          stackIn_40_0 = (var11 - (1 + var15_intLifetime1) * (1 + var15_intLifetime1)) * var12;
          if (var20 == 0) {
            var16Lifetime1 = stackIn_40_0;
            while (var14 * (var14 * var11) > var16Lifetime1) {
              var14--;
            }
            var17Lifetime1 = var15_intLifetime1 + 10 + (var6 - (var4 >> 4) + var7);
            var18Lifetime1 = (var7 + var15_intLifetime1) * -52 / (var7 + var8) + 60;
            SoftwareRasterizer.drawHorizontalLineAlpha(-var14 + var5, var17Lifetime1, var14 * 2, 16777215, var18Lifetime1);
            IntrusiveDequeCursor.drawHorizontalAlphaGradient(var18Lifetime1, 125, 16777215, var17Lifetime1, -var13Lifetime1 + var5, 0, var13Lifetime1 - var14);
            IntrusiveDequeCursor.drawHorizontalAlphaGradient(0, param0 + 90, 16777215, var17Lifetime1, var14 + var5, var18Lifetime1, var13Lifetime1 - var14);
            var15_intLifetime1++;
            continue;
          }
          break;
        }
        if (decompiledNaturalLoopExit0) {
          stackIn_40_0 = -2;
        }
        if (stackIn_40_0 != ~this.field_a) {
          var15 = ClientClockAndIntroState.correctedCurrentTimeMillis(121);
          SoftwareRasterizer.setClip(6, 6, 634, 474);
          var17Lifetime2 = 10;
          while (var17Lifetime2 < 540) {
            stackIn_51_0 = var17Lifetime2;
            if (var20 != 0) {
              return stackIn_51_0;
            }
            if (stackIn_51_0 < 120 ||
              var17Lifetime2 > 440) {
              var5Lifetime1 = (int)((double)var17Lifetime2 + Math.cos(0.0001 * (double)var15 + (double)var17Lifetime2) * 32.0);
              var6Lifetime1 = (int)(80.0 * Math.sin((double)var17Lifetime2 + 0.0003 * (double)var15));
              var6Lifetime1 += 480;
              var18Lifetime2 = 0;
              var19 = (int)(((double)var15 * 0.01 + (double)var17Lifetime2) % (double)SpriteFrameWidths.field_a[var18Lifetime2]);
              CircularSliderPainter.field_g[var19 + var18Lifetime2 * 12].draw(var5Lifetime1, var6Lifetime1);
            }
            var17Lifetime2 += 64;
          }
          SoftwareRasterizer.resetClip();
        }
        return var2;
    }

    private final void drawTutorialPanel(int param0) {
        int stackIn_15_0 = 0;
        boolean stackIn_18_0 = false;
        BinaryBitmapFont stackIn_21_0 = null;
        String stackIn_21_1 = null;
        int stackIn_21_2 = 0;
        int stackIn_22_3 = 0;
        int stackIn_26_0 = 0;
        boolean stackIn_60_0 = false;
        int stackIn_67_0 = 0;
        boolean stackOut_17_0;
        boolean stackOut_59_0;
        int var2 = 0;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        String[] var9 = null;
        int[] var10 = null;
        int var11 = 0;
        int var12 = 0;
        long var12_long = 0L;
        double var12_double = 0.0;
        int var13 = 0;
        int var14 = 0;
        int var15 = 0;
        int var16 = 0;
        double var16_double = 0.0;
        int var17 = 0;
        int var18 = 0;
        int var19 = 0;
        int var20 = 0;
        int[] var21 = null;
        int[] var22 = null;
        int var12Lifetime1;
        int var13Lifetime1;
        int var13Lifetime2;
        int var13Lifetime3;
        int var14Lifetime1;
        int var15Lifetime1;
        int var16Lifetime1;
        int var12Lifetime1Lifetime1;
        int var12Lifetime1Lifetime2;
        int var12Lifetime1Lifetime3;
        int var13Lifetime2Lifetime1;
        int var14Lifetime1Lifetime1;
        int var15Lifetime1Lifetime1;
        int var15Lifetime1Lifetime2;
        var20 = OrbDefence.field_D ? 1 : 0;
        var3 = this.drawMenuBackdrop((byte) -12);
        var4 = 53;
        var5 = 108;
        var6 = 534;
        var7 = 284;
        var2 = 0;
        SoftwareRasterizer.drawRectangleOutline(var2 + var4, var2 + var5, -(2 * var2) + var6, -(2 * var2) + var7, var3);
        var2++;
        SoftwareRasterizer.drawRectangleOutline(var2 + var4, var5 + var2, var6 - var2 * 2, -(var2 * 2) + var7, var3);
        var2++;
        SoftwareRasterizer.drawRectangleOutline(var2 + var4, var2 + var5, -(var2 * 2) + var6, var7 - var2 * 2, 0);
        var2++;
        var8 = var2 + var5;
        do {
          if (var8 >= (-var2 + var7 + var5)) {
            this.drawGlowingMenuTitle(-29253, TextFieldValidator.field_l);
            var8 = 18;
            break;
          }
          SoftwareRasterizer.drawHorizontalLineAlpha(var2 + var4, var8, var6 - var2 * 2, 0, 128);
          var8++;
        } while (var20 == 0);
        if (2 <= AccountDialogAndAgeSupport.field_a) {
          var8 = 20;
        }
        var9 = new String[50];
        var22 = new int[50];
        var21 = var22;
        var10 = var21;
        var11 = 0;
        boolean decompiledNaturalLoopExit1 = false;
        while (!(decompiledNaturalLoopExit1 = (var11 >= 50))) {
          var10[var11] = var6 - 24;
          stackIn_15_0 = 5;
          if (var20 == 0) {
            if (stackIn_15_0 == AccountDialogAndAgeSupport.field_a) {
              var10[var11] = var10[var11] - 64;
            }
            var11++;
            continue;
          }
          break;
        }
        if (decompiledNaturalLoopExit1) {
          var11 = ClientFontResources.field_c.wrapText(CrossfadingMidiPcmStream.substituteIndexedPlaceholders(-415993727, new String[]{"          "}, PcmOutputWorker.field_i[AccountDialogAndAgeSupport.field_a]), var22, var9);
          stackIn_15_0 = 0;
        }
        var12 = stackIn_15_0;
        boolean decompiledNaturalLoopExit0 = false;
        while (!(decompiledNaturalLoopExit0 = (var11 <= var12))) {
          stackOut_17_0 = var9[var12].startsWith("<b>");
          stackIn_26_0 = stackOut_17_0 ? 1 : 0;
          stackIn_18_0 = stackOut_17_0;
          if (var20 == 0) {
            if (!stackIn_18_0) {
              stackIn_21_0 = ClientFontResources.field_c;
              stackIn_21_1 = var9[var12];
              stackIn_21_2 = 12 + var4;
              if (AccountDialogAndAgeSupport.field_a == 5) {
                stackIn_22_3 = 64;
              } else {
                stackIn_22_3 = 0;
              }
              ((BinaryBitmapFont) (Object) stackIn_21_0).drawString(stackIn_21_1, stackIn_21_2 + stackIn_22_3, var8 * (-(var11 / 2) + var12) + var7 / 2 + var5, 16777215, 0);
            } else {
              RegistrationAgreementPane.field_I.drawString(var9[var12], var4 + 12, (var12 - var11 / 2) * var8 + (var5 + var7 / 2), 16777215, 0);
            }
            var12++;
            continue;
          }
          break;
        }
        if (decompiledNaturalLoopExit0) {
          stackIn_26_0 = param0;
        }
        if (stackIn_26_0 > -74) {
          field_d = (String) null;
        }
        RegistrationAgreementPane.field_I.drawCentred(PcmOutputWorker.formatCurrentAndTotal(PcmOutputWorker.field_i.length, (byte) -2, AccountDialogAndAgeSupport.field_a + 1), 555, 380, 16777215, -1);
        if (AccountDialogAndAgeSupport.field_a != 0) {
          if (AccountDialogAndAgeSupport.field_a != 1) {
            boolean decompiledFrameRemainder1 = true;
            boolean decompiledFrameCompleted1 = true;
            boolean decompiledFrameCompleted0 = true;
            if (AccountDialogAndAgeSupport.field_a == 2) {
              var12Lifetime1 = 80;
              var13 = 165;
              var2 = 0;
              while (var2 < 5) {
                if (var20 != 0) {
                  return;
                }
                boolean decompiledFrameRemainder0 = true;
                if (var2 > 4 && (GuestPlayState.isGuestPlay((byte) -75) ||
                  !(StartupMeshAndSettingsSupport.field_b > 0))) {
                  var13 = var13 + var8 * 2;
                  WorldParticle.field_n.drawQuarterSizeAveraged(var12Lifetime1, -40 + var13);
                  decompiledFrameRemainder0 = false;
                }
                else {
                  TrackedSoundEffect.field_g[0 + 7 * var2].drawHalfSize(var12Lifetime1, var13);
                  TrackedSoundEffect.field_g[2 + 7 * var2].drawRotated(-92, var12Lifetime1 + 20, 12 + var13, 10000, 2048);
                  var14 = var13;
                  if (var2 == 2) {
                    var13 -= 4;
                  }
                  if (var2 == 3) {
                    var13 -= 6;
                  }
                  if (4 == var2) {
                    var13 -= 8;
                  }
                  TrackedSoundEffect.field_g[var2 * 7 + 1].drawHalfSize(var12Lifetime1, var13);
                  var13 = var14 + 2 * var8;
                }
                var2++;
              }
              decompiledFrameRemainder1 = (var20 != 0);
            }
            if (decompiledFrameRemainder1) {
              if (AccountDialogAndAgeSupport.field_a == 3) {
                var12Lifetime1Lifetime1 = 10 + var4;
                var13Lifetime1 = 170;
                var2 = 0;
                while (var2 < 4) {
                  CircularSliderPainter.field_g[var2 * 12].drawHalfSize(var12Lifetime1Lifetime1, var13Lifetime1);
                  var13Lifetime1 = var13Lifetime1 + var8 * 2;
                  var2++;
                  if (var20 != 0) {
                    return;
                  }
                }
                decompiledFrameRemainder1 = false;
              }
              else {
                if (AccountDialogAndAgeSupport.field_a == 4) {
                  var12Lifetime1Lifetime2 = var4 + 10;
                  var13Lifetime2 = 170;
                  var2 = 4;
                  while (8 > var2) {
                    if (var20 != 0) {
                      decompiledFrameCompleted1 = false;
                      break;
                    }
                    if (var2 < 8 ||
                      !GuestPlayState.isGuestPlay((byte) 93) &&
                      !(StartupMeshAndSettingsSupport.field_b <= 0)) {
                      CircularSliderPainter.field_g[12 * var2].drawHalfSize(var12Lifetime1Lifetime2, var13Lifetime2);
                      var13Lifetime2 = var13Lifetime2 + var8 * 2;
                    } else {
                      var13Lifetime2 = var13Lifetime2 + 2 * var8;
                      WorldParticle.field_n.drawQuarterSizeAveraged(var12Lifetime1Lifetime2 + 9, -36 + var13Lifetime2);
                    }
                    var2++;
                  }
                  if ((decompiledFrameCompleted1) &&
                    (decompiledFrameRemainder1 = (var20 != 0))) {
                    var12Lifetime1Lifetime2 = 10 + var4;
                    var13Lifetime2Lifetime1 = 170;
                    var2 = 0;
                    decompiledFrameRemainder1 = !(var2 >= 4);
                    if (decompiledFrameRemainder1) {
                      CircularSliderPainter.field_g[var2 * 12].drawHalfSize(var12Lifetime1Lifetime2, var13Lifetime2Lifetime1);
                      var13Lifetime2Lifetime1 = var13Lifetime2Lifetime1 + var8 * 2;
                      var2++;
                      return;
                    }
                  }
                }
                if ((decompiledFrameRemainder1) &&
                  (decompiledFrameCompleted1)) {
                  if (AccountDialogAndAgeSupport.field_a != 5) {
                    if (AccountDialogAndAgeSupport.field_a != 6) {
                      return;
                    }
                    var12Lifetime1Lifetime3 = 20 + var4;
                    var13Lifetime3 = 155;
                    var2 = 9;
                    while (true) {
                      if (10 >= var2) {
                        stackOut_59_0 = GuestPlayState.isGuestPlay((byte) 42);
                        stackIn_67_0 = stackOut_59_0 ? 1 : 0;
                        stackIn_60_0 = stackOut_59_0;
                        if (var20 == 0) {
                          if (stackIn_60_0 ||
                            !(0 < StartupMeshAndSettingsSupport.field_b)) {
                            var13Lifetime3 = var13Lifetime3 + var8 * 2;
                            WorldParticle.field_n.drawQuarterSizeAveraged(var12Lifetime1Lifetime3, -40 + var13Lifetime3);
                          } else {
                            CircularSliderPainter.field_g[var2 * 12].drawHalfSize(var12Lifetime1Lifetime3 - 8, var13Lifetime3);
                            var13Lifetime3 = var13Lifetime3 + var8 * 2;
                          }
                          var2++;
                          continue;
                        }
                      } else {
                        var13Lifetime3 = 295;
                        stackIn_67_0 = 5;
                      }
                      break;
                    }
                    var2 = stackIn_67_0;
                    while (6 >= var2) {
                      if (var20 != 0) {
                        decompiledFrameCompleted0 = false;
                        break;
                      }
                      if (!GuestPlayState.isGuestPlay((byte) -96) &&
                        StartupMeshAndSettingsSupport.field_b > 0) {
                        if (var2 != 6) {
                          TrackedSoundEffect.field_g[0 + 7 * var2].drawHalfSize(var12Lifetime1Lifetime3, var13Lifetime3);
                        } else {
                          TrackedSoundEffect.field_g[0 + 7 * var2].drawHalfSize(16 + var12Lifetime1Lifetime3, var13Lifetime3);
                          TrackedSoundEffect.field_g[0 + var2 * 7].drawHalfSize(var12Lifetime1Lifetime3 - 16, var13Lifetime3);
                        }
                        TrackedSoundEffect.field_g[2 + 7 * var2].drawRotated(-89, var12Lifetime1Lifetime3 + 20, var13Lifetime3 + 12, 38000, 2048);
                        var14Lifetime1 = var13Lifetime3;
                        if (2 == var2) {
                          var13Lifetime3 -= 4;
                        }
                        if (var2 == 3) {
                          var13Lifetime3 -= 6;
                        }
                        if (var2 == 4) {
                          var13Lifetime3 -= 8;
                        }
                        if (var2 == 6) {
                          var15 = 200;
                          var16 = var12Lifetime1Lifetime3;
                          var17 = 6 + var13Lifetime3;
                          var18 = 32 + var12Lifetime1Lifetime3;
                          var19 = var13Lifetime3 + 6;
                          SoftwareRasterizer.addLineWithIntensity(-1 + var16, var17, var18 - 1, var19, 11176191, var15);
                          SoftwareRasterizer.addLineWithIntensity(var16 + 1, var17, 1 + var18, var19, 11176191, var15);
                          SoftwareRasterizer.addLineWithIntensity(var16, var17 - 1, var18, -1 + var19, 11176191, var15);
                          SoftwareRasterizer.addLineWithIntensity(var16, 1 + var17, var18, var19 + 1, 11176191, var15);
                          SoftwareRasterizer.addLineWithIntensity(var16, var17, var18, var19, 16777215, var15);
                          TrackedSoundEffect.field_g[1 + var2 * 7].drawHalfSize(16 + var12Lifetime1Lifetime3, var13Lifetime3);
                          TrackedSoundEffect.field_g[var2 * 7 + 1].drawHalfSize(-16 + var12Lifetime1Lifetime3, var13Lifetime3);
                        } else {
                          TrackedSoundEffect.field_g[1 + 7 * var2].drawHalfSize(var12Lifetime1Lifetime3, var13Lifetime3);
                        }
                        var13Lifetime3 = var14Lifetime1 + 2 * var8;
                      } else {
                        var13Lifetime3 = var13Lifetime3 + 2 * var8;
                        WorldParticle.field_n.drawQuarterSizeAveraged(var12Lifetime1Lifetime3, var13Lifetime3 - 40);
                      }
                      var2++;
                    }
                    if (decompiledFrameCompleted0) {
                      decompiledFrameRemainder1 = (var20 != 0);
                    }
                  }
                  if ((decompiledFrameRemainder1) &&
                    (decompiledFrameCompleted0)) {
                    var12_long = ClientClockAndIntroState.correctedCurrentTimeMillis(-65);
                    var14Lifetime1Lifetime1 = 95;
                    var15Lifetime1 = 190;
                    var16_double = -Math.abs(Math.sin(0.005 * (double)var12_long + (double)var2));
                    SoftwareRasterizer.fillCircleAlpha(var14Lifetime1Lifetime1, (int)((double)var15Lifetime1 + var16_double * 5.0), 16, 16742399, 64);
                    SoftwareRasterizer.fillCircleAlpha(var14Lifetime1Lifetime1, (int)((double)var15Lifetime1 + var16_double * 4.0), 15, 16751103, 96);
                    SoftwareRasterizer.fillCircleAlpha(var14Lifetime1Lifetime1, (int)((double)var15Lifetime1 + var16_double * 3.0), 14, 16759807, 128);
                    SoftwareRasterizer.fillCircleAlpha(var14Lifetime1Lifetime1, (int)((double)var15Lifetime1 + 2.0 * var16_double), 13, 16768511, 192);
                    SoftwareRasterizer.fillCircle(var14Lifetime1Lifetime1, var15Lifetime1, 12, 16777215);
                    SoftwareRasterizer.fillCircle(var14Lifetime1Lifetime1, (int)((double)var15Lifetime1 + var16_double * 2.0), 6, 16768511);
                    SoftwareRasterizer.fillCircle(var14Lifetime1Lifetime1, (int)(3.0 * var16_double + (double)var15Lifetime1), 5, 16759807);
                    SoftwareRasterizer.fillCircle(var14Lifetime1Lifetime1, (int)(4.0 * var16_double + (double)var15Lifetime1), 4, 16751103);
                    SoftwareRasterizer.fillCircle(var14Lifetime1Lifetime1, (int)(5.0 * var16_double + (double)var15Lifetime1), 3, 16742399);
                    var14Lifetime1Lifetime1 = 80;
                    var15Lifetime1Lifetime1 = 240;
                    TrackedSoundEffect.field_g[0].drawHalfSize(var14Lifetime1Lifetime1, var15Lifetime1Lifetime1);
                    TrackedSoundEffect.field_g[2].drawRotated(-89, 20 + var14Lifetime1Lifetime1, 12 + var15Lifetime1Lifetime1, 10000, 2048);
                    TrackedSoundEffect.field_g[1].drawHalfSize(var14Lifetime1Lifetime1, var15Lifetime1Lifetime1);
                    var16Lifetime1 = (int)(Math.sin((double)var12_long * 0.01) * 48.0) + 64;
                    SoftwareRasterizer.addRadialGlow(15 + var14Lifetime1Lifetime1 << 4, 2 + var15Lifetime1Lifetime1 << 4, var16Lifetime1, 255, ResourceArchive.field_f);
                    var14Lifetime1Lifetime1 = 85 + (int)(Math.sin(0.003 * (double)var12_long) * 8.0);
                    var15Lifetime1Lifetime2 = 312 - Math.abs((int)(4.0 * Math.sin(0.0065 * (double)var12_long)));
                    CircularSliderPainter.field_g[0].drawQuarterSizeAveraged(var14Lifetime1Lifetime1, var15Lifetime1Lifetime2);
                    return;
                  }
                }
              }
            }
          } else {
            var12_double = (double)ClientClockAndIntroState.correctedCurrentTimeMillis(-128) * 0.0025;
            AccountNameAndMenuTextSupport.field_ab.drawAdditive((int)(88.0 * Math.cos(var12_double)) + 370, 114 + (int)(Math.sin(1.9 * var12_double) * 4.0), 10);
            var12_double = var12_double + 0.15;
            AccountNameAndMenuTextSupport.field_ab.drawAdditive(370 + (int)(Math.cos(var12_double) * 98.0), (int)(Math.sin(1.9 * var12_double) * 4.0) + 114, 30);
            var12_double = var12_double + 0.15;
            AccountNameAndMenuTextSupport.field_ab.drawAdditive(370 + (int)(108.0 * Math.cos(var12_double)), 114 + (int)(4.0 * Math.sin(1.9 * var12_double)), 50);
            var12_double = var12_double + 0.15;
            AccountNameAndMenuTextSupport.field_ab.drawAdditive((int)(118.0 * Math.cos(var12_double)) + 370, 114 + (int)(Math.sin(1.9 * var12_double) * 4.0), 70);
            var12_double = var12_double + 0.15;
            AccountNameAndMenuTextSupport.field_ab.draw((int)(128.0 * Math.cos(var12_double)) + 370, (int)(Math.sin(var12_double * 1.9) * 4.0) + 114);
          }
        }
        return;
    }

    private final String formatScoreResultLabel(int param0, int param1) {
        int discarded$0 = 0;
        if (param0 == 100) {
          return SpritePaletteDecodeState.field_d;
        }
        if (param0 == 101) {
          return QuickChatPhrase.field_q;
        }
        if (param0 == 102) {
          return TextHotspotBounds.field_r;
        }
        if (param1 > -65) {
          discarded$0 = this.getOptionRight(-118, -13);
        }
        if (param0 == 103) {
          return AgeValidator.field_o;
        }
        if (param0 == 104) {
          return PacketBuffer.field_h;
        }
        return Integer.toString(param0);
    }

    final void drawMenuPage(byte param0) {
        int discarded$0 = 0;
        BinaryBitmapFont stackIn_36_0 = null;
        int stackIn_36_1 = 0;
        boolean stackIn_36_2 = false;
        boolean stackIn_37_3 = false;
        boolean stackIn_40_4 = false;
        BinaryBitmapFont stackIn_42_0 = null;
        boolean stackIn_42_1 = false;
        boolean stackIn_43_2 = false;
        boolean stackIn_46_3 = false;
        BinaryBitmapFont stackIn_48_0 = null;
        int stackIn_48_1 = 0;
        boolean stackIn_49_2 = false;
        boolean stackIn_52_3 = false;
        boolean stackIn_57_0 = false;
        int stackIn_60_1 = 0;
        boolean stackIn_61_2 = false;
        int stackIn_64_0 = 0;
        boolean stackOut_56_0;
        int var2 = 0;
        RgbSprite var3_ref_hj = null;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var2Lifetime1;
        int var2Lifetime2;
        int var2Lifetime3;
        int var3Lifetime1;
        int var4Lifetime1;
        int var5Lifetime1;
        int var6Lifetime1;
        int var7Lifetime1;
        int var8Lifetime1;
        int var9Lifetime1;
        int var2Lifetime4;
        int var3Lifetime2;
        boolean decompiledFrameRemainder1 = true;
        var10 = OrbDefence.field_D ? 1 : 0;
        if (this.field_a == 0) {
          if (LoginCredentialKind.field_b.field_o != 640) {
            var3_ref_hj = LoginCredentialKind.field_b.copy();
            var3_ref_hj.normalizeCanvas();
            var3_ref_hj.bindAsRenderTarget();
            LoginCredentialKind.field_b.drawSilhouette(0, 0, 16711935);
            SoftwareRasterizer.blurRectangle(5, 5, 0, 0, 640, 128);
            LoginCredentialKind.field_b.draw(0, 0);
            BufferedSocket.field_a.setAsRasterTarget(-40);
            LoginCredentialKind.field_b = var3_ref_hj;
          }
          var3 = this.drawMenuBackdrop((byte) -12);
          var4 = IntrusiveDeque.field_a[this.field_a];
          var5 = StartupMesh.field_o[this.field_a] - 24;
          var6 = PendingBinarySubmission.field_g[this.field_a] - IntrusiveDeque.field_a[this.field_a];
          var7 = 48 + RasterStateSnapshot.field_q[this.field_a].length * IterableNodeHashTable.field_e[this.field_a] - 16;
          var2 = 0;
          var8 = StrongCacheEntry.field_o * 255 / 100;
          SoftwareRasterizer.drawRectangleOutlineAlpha(var2 + var4, var2 + var5, -(var2 * 2) + var6, -(2 * var2) + var7, var3, var8);
          var2++;
          SoftwareRasterizer.drawRectangleOutlineAlpha(var4 + var2, var2 + var5, -(2 * var2) + var6, var7 - var2 * 2, var3, var8);
          var2++;
          SoftwareRasterizer.drawRectangleOutlineAlpha(var2 + var4, var5 + var2, -(var2 * 2) + var6, -(2 * var2) + var7, 0, var8);
          var2++;
          var9 = var5 + var2;
          while (true) {
            if ((-var2 + (var7 + var5)) > var9) {
              SoftwareRasterizer.addHorizontalLineWithIntensity(var2 + var4, var9, -(2 * var2) + var6, 2232627, var8);
              var9++;
              if (var10 == 0) {
                continue;
              }
            } else {
              LoginCredentialKind.field_b.drawAdditive(10, StrongCacheEntry.field_o - 65, 255 * StrongCacheEntry.field_o / 100);
              ArchiveRequest.drawMenuOrbAnimationIfPresent((byte) 124);
            }
            break;
          }
          decompiledFrameRemainder1 = (var10 != 0);
        }
        if ((decompiledFrameRemainder1) &&
          (1 == this.field_a)) {
          var2Lifetime4 = this.drawMenuBackdrop((byte) -12);
          IntrusiveDeque.field_a[this.field_a] = IntrusiveDeque.field_a[0];
          PendingBinarySubmission.field_g[this.field_a] = PendingBinarySubmission.field_g[0];
          var3Lifetime2 = IntrusiveDeque.field_a[this.field_a];
          var4Lifetime1 = StartupMesh.field_o[this.field_a] - 24;
          var5Lifetime1 = -IntrusiveDeque.field_a[this.field_a] + PendingBinarySubmission.field_g[this.field_a];
          var6Lifetime1 = 48 + RasterStateSnapshot.field_q[this.field_a].length * IterableNodeHashTable.field_e[this.field_a];
          var7Lifetime1 = 0;
          var8Lifetime1 = StrongCacheEntry.field_o * 255 / 100;
          SoftwareRasterizer.drawRectangleOutlineAlpha(var3Lifetime2 + var7Lifetime1, var4Lifetime1 + var7Lifetime1, -(var7Lifetime1 * 2) + var5Lifetime1, var6Lifetime1 - 2 * var7Lifetime1, var2Lifetime4, var8Lifetime1);
          var7Lifetime1++;
          SoftwareRasterizer.drawRectangleOutlineAlpha(var7Lifetime1 + var3Lifetime2, var4Lifetime1 + var7Lifetime1, -(var7Lifetime1 * 2) + var5Lifetime1, -(2 * var7Lifetime1) + var6Lifetime1, var2Lifetime4, var8Lifetime1);
          var7Lifetime1++;
          SoftwareRasterizer.drawRectangleOutlineAlpha(var3Lifetime2 + var7Lifetime1, var7Lifetime1 + var4Lifetime1, var5Lifetime1 - 2 * var7Lifetime1, -(var7Lifetime1 * 2) + var6Lifetime1, 0, var8Lifetime1);
          var7Lifetime1++;
          var9Lifetime1 = var7Lifetime1 + var4Lifetime1;
          while (true) {
            if (-var7Lifetime1 + var6Lifetime1 + var4Lifetime1 > var9Lifetime1) {
              SoftwareRasterizer.addHorizontalLineWithIntensity(var3Lifetime2 + var7Lifetime1, var9Lifetime1, var5Lifetime1 - var7Lifetime1 * 2, 2232627, var8Lifetime1);
              var9Lifetime1++;
              if (var10 == 0) {
                continue;
              }
            } else {
              LoginCredentialKind.field_b.drawAdditive(10, 35, 255);
            }
            break;
          }
          ArchiveRequest.drawMenuOrbAnimationIfPresent((byte) 124);
        }
        boolean decompiledFrameRemainder0 = true;
        MenuRasterAndAnimationSupport.field_b.bindAsRenderTarget();
        SoftwareRasterizer.clearRaster();
        BufferedSocket.field_a.setAsRasterTarget(-40);
        if (this.field_a == 8) {
          this.drawLevelSelectionPanel(false);
          decompiledFrameRemainder0 = (var10 != 0);
        }
        if (decompiledFrameRemainder0) {
          if (this.field_a == 2) {
            this.drawHighscorePanel(120);
            decompiledFrameRemainder0 = (var10 != 0);
          }
          if (decompiledFrameRemainder0) {
            if (3 == this.field_a) {
              this.drawTutorialPanel(-95);
              decompiledFrameRemainder0 = (var10 != 0);
            }
            if (decompiledFrameRemainder0) {
              if (4 != this.field_a) {
                if (this.field_a == 5) {
                  this.drawAchievementsPanel((byte) 127, true);
                  decompiledFrameRemainder0 = (var10 != 0);
                }
                if (decompiledFrameRemainder0) {
                  if ((6 != this.field_a) &&
                    (decompiledFrameRemainder0 = (this.field_a == 7))) {
                    MembershipBenefitsScreen.drawMembershipBenefitsScreen(241);
                    return;
                  }
                  if (decompiledFrameRemainder0) {
                    discarded$0 = this.drawMenuBackdrop((byte) -12);
                    StartupMesh.field_o[this.field_a] = 230;
                    SecondaryNodeDeque.field_f.field_i = ActiveDefenceRunState.field_c.field_e[0].field_d;
                    var2Lifetime1 = RegistrationAgreementPane.field_I.field_H + 160;
                    var3Lifetime1 = RegistrationAgreementPane.field_I.field_B + (RegistrationAgreementPane.field_I.field_E + 4);
                    RegistrationAgreementPane.field_I.drawCentred(RasterBuffer.field_b, 320, var2Lifetime1, 16777215, -1);
                    stackIn_36_0 = RegistrationAgreementPane.field_I;
                    stackIn_36_1 = -113;
                    stackIn_36_2 = false;
                    stackIn_37_3 = (0 != SecondaryNodeDeque.field_f.field_i);
                    stackIn_40_4 = (TextLayout.field_f != 0);
                    ((BinaryBitmapFont) (Object) stackIn_36_0).drawCentred(WidgetStyleLayer.getSaveResultsLoginPromptWithIntGuard(stackIn_36_1, stackIn_36_2, stackIn_37_3, stackIn_40_4), 320, var3Lifetime1 + var2Lifetime1, 16777215, -1);
                    stackIn_42_0 = RegistrationAgreementPane.field_I;
                    stackIn_42_1 = false;
                    stackIn_43_2 = (TextLayout.field_f != 0);
                    stackIn_46_3 = (0 != SecondaryNodeDeque.field_f.field_i);
                    ((BinaryBitmapFont) (Object) stackIn_42_0).drawCentred(AccountInterfaceSupport.getDiscardResultsPromptPrefix(stackIn_42_1, stackIn_43_2, stackIn_46_3, 30775), 320, var2Lifetime1 + 5 * var3Lifetime1 + 30, 16777215, -1);
                    stackIn_48_0 = RegistrationAgreementPane.field_I;
                    stackIn_48_1 = -14189;
                    stackIn_49_2 = (SecondaryNodeDeque.field_f.field_i != 0);
                    stackIn_52_3 = (TextLayout.field_f != 0);
                    ((BinaryBitmapFont) (Object) stackIn_48_0).drawCentred(GrowableIntArray.getDiscardResultsPromptSuffix(stackIn_48_1, stackIn_49_2, stackIn_52_3, false), 320, 60 + 8 * var3Lifetime1 + var2Lifetime1, 16777215, -1);
                    if (var10 != 0) {
                      this.drawAchievementsPanel((byte) 125, false);
                    }
                  }
                }
              } else {
                this.drawAchievementsPanel((byte) 125, false);
              }
            }
          }
        }
        MenuRasterAndAnimationSupport.field_b.bindAsRenderTarget();
        var2Lifetime2 = 0;
        boolean decompiledNaturalLoopExit0 = false;
        while (!(decompiledNaturalLoopExit0 = (!(this.field_f.field_i > var2Lifetime2)))) {
          stackOut_56_0 = this.isMenuOptionVisible(var2Lifetime2, 126);
          stackIn_64_0 = stackOut_56_0 ? 1 : 0;
          stackIn_57_0 = stackOut_56_0;
          if (var10 == 0) {
            if (stackIn_57_0) {
              stackIn_60_1 = 16;
              stackIn_61_2 = (~var2Lifetime2 == ~this.field_f.field_h);
              this.drawMenuOption((byte) stackIn_60_1, stackIn_61_2, var2Lifetime2);
            }
            var2Lifetime2++;
            continue;
          }
          break;
        }
        if (decompiledNaturalLoopExit0) {
          BufferedSocket.field_a.setAsRasterTarget(-40);
          stackIn_64_0 = -91 % ((-83 - param0) / 34);
        }
        var2Lifetime3 = stackIn_64_0;
        MenuRasterAndAnimationSupport.field_b.drawAdditive(0, 0, 255 * StrongCacheEntry.field_o / 100);
        return;
    }

    private final void drawAchievementsPanel(byte param0, boolean param1) {
        int stackIn_8_0 = 0;
        int stackIn_61_0 = 0;
        int stackIn_61_1 = 0;
        int stackIn_82_0 = 0;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9_int = 0;
        String var9 = null;
        boolean[] var10 = null;
        boolean[] var11 = null;
        boolean[] var12 = null;
        boolean[] var13 = null;
        int var14 = 0;
        int var15 = 0;
        int var16 = 0;
        int var17 = 0;
        int var18 = 0;
        int var19 = 0;
        int var20_int = 0;
        String var20 = null;
        Object var21_ref = null;
        RgbSprite var21_ref_hj = null;
        int var21 = 0;
        int var22 = 0;
        int var23 = 0;
        int var24 = 0;
        String var20Lifetime1;
        int var3Lifetime1;
        int var5Lifetime1;
        int var5Lifetime2;
        int var5Lifetime3;
        int var5Lifetime4;
        int var14Lifetime1;
        int var14Lifetime2;
        int var14Lifetime3;
        int var22Lifetime1;
        int var23Lifetime1;
        var24 = OrbDefence.field_D ? 1 : 0;
        var4 = this.drawMenuBackdrop((byte) -12);
        var5 = 53;
        var6 = 108;
        var7 = 534;
        var8 = 312;
        var3 = 0;
        SoftwareRasterizer.drawRectangleOutline(var5 + var3, var3 + var6, -(var3 * 2) + var7, -(2 * var3) + var8, var4);
        var3++;
        SoftwareRasterizer.drawRectangleOutline(var3 + var5, var3 + var6, -(2 * var3) + var7, -(2 * var3) + var8, var4);
        var3++;
        SoftwareRasterizer.drawRectangleOutline(var5 + var3, var6 + var3, var7 - var3 * 2, var8 - var3 * 2, 0);
        var3++;
        var9_int = var3 + var6;
        while (var8 + (var6 - var3) > var9_int) {
          SoftwareRasterizer.drawHorizontalLineAlpha(var3 + var5, var9_int, -(var3 * 2) + var7, 0, 192);
          var9_int++;
          if (var24 == 0) {
            continue;
          }
          break;
        }
        var9 = SpriteDecodeOffsetsAndPlatformState.field_b;
        if (param1) {
          var9 = field_d;
        }
        this.drawGlowingMenuTitle(-29253, var9);
        var10 = new boolean[]{false, false, false, true, false, false, false, false, true, false, false, false, false, false, false, false, false, false, true, true, true, true, true, false};
        var11 = new boolean[]{true, false, false, false, false, false, false, true, true, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false};
        var12 = new boolean[]{false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, true, true, false, false, false, false, false, false};
        var13 = new boolean[]{false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, true};
        var5Lifetime1 = 102;
        var14 = 120;
        var15 = 0;
        if (param1) {
          stackIn_8_0 = TextLayout.field_f;
        } else {
          stackIn_8_0 = DefencePlayerState.field_g;
        }
        var16 = stackIn_8_0;
        var17 = -1;
        var18 = PendingTurretShot.isFeatureFlagSet(0, false) ? 1 : 0;
        var19 = 0;
        if (param0 < 115) {
          field_e = true;
        }
        var20_int = 0;
        boolean decompiledNaturalLoopExit0 = false;
        while (!(decompiledNaturalLoopExit0 = (!(var20_int < HighscoreTable.field_j.length)))) {
          var21_ref = null;
          stackIn_61_0 = -1;
          stackIn_61_1 = ~(var16 & 1 << var20_int);
          if (var24 == 0) {
            boolean decompiledFrameRemainder2 = true;
            if (stackIn_61_0 != stackIn_61_1) {
              var21_ref_hj = RichTextLayout.field_o[var20_int];
            } else {
              decompiledFrameRemainder2 = !(param1);
              if (decompiledFrameRemainder2) {
                if (var12[var20_int] ||
                  var13[var20_int] &&
                  var18 == 0) {
                  var19++;
                  decompiledFrameRemainder2 = false;
                }
                else {
                  if (StartupMeshAndSettingsSupport.field_b <= 0 &&
                    var10[var20_int]) {
                    var21_ref_hj = WorldParticle.field_n;
                  } else {
                    var21_ref_hj = DelegatingCanvas.field_d;
                  }
                }
              }
            }
            if (decompiledFrameRemainder2) {
              var22 = var5Lifetime1;
              var23 = var14;
              if (var12[var20_int] ||
                var13[var20_int] &&
                var18 == 0) {
                var23 = 120;
                if (var19 > 0) {
                  var22 = 482;
                } else {
                  var22 = 64;
                }
                var19++;
              }
              if (var22 <= AccountNameAndSpriteSupport.field_a &&
                (var22 + 32) >= AccountNameAndSpriteSupport.field_a &&
                DiskCacheWorker.field_d >= var23 &&
                DiskCacheWorker.field_d <= (32 + var23)) {
                SoftwareRasterizer.addRadialGlow(var22 + 16 << 4, 16 + var23 << 4, 384, 255, ResourceArchive.field_f);
                var17 = var20_int;
              }
              var21_ref_hj.drawQuarterSizeAveraged(var22, var23);
              if (var22 <= this.field_i &&
                this.field_i <= (32 + var22) &&
                this.field_c >= var23 &&
                var23 + 32 >= this.field_c) {
                if (this.field_h != var20_int) {
                  this.field_h = var20_int;
                } else {
                  this.field_h = -1;
                }
                this.field_i = -1;
              }
              if (this.field_h == var20_int) {
                SoftwareRasterizer.addRadialGlow(16 + var22 << 4, 16 + var23 << 4, 384, 255, ResourceArchive.field_f);
              }
              if (!var12[var20_int]) {
                var5Lifetime1 += 38;
                if (522 < var5Lifetime1) {
                  var15 += 32;
                  var5Lifetime1 = 83;
                  var14 = 120 + var15;
                }
              }
            }
            var20_int++;
            continue;
          }
          break;
        }
        if (decompiledNaturalLoopExit0) {
          stackIn_61_0 = 0;
          stackIn_61_1 = this.field_h;
        }
        if (stackIn_61_0 <= stackIn_61_1) {
          var17 = this.field_h;
        }
        if (var17 == -1) {
          RegistrationAgreementPane.field_I.drawCentred(DefenceTileMap.field_f, 320, 264, 16777215, -1);
          if (!GuestPlayState.isGuestPlay((byte) 62)) {
            return;
          }
          RegistrationAgreementPane.field_I.drawCentred(GameArchiveAndDisplayNameSupport.field_a, 320, 32 + (3 * RegistrationAgreementPane.field_I.field_H + 232), 16777215, -1);
          if (var24 == 0) {
            return;
          }
        }
        var14Lifetime1 = 220;
        var5Lifetime2 = 470;
        RegistrationAgreementPane.field_I.drawCentred(BufferedRandomAccessFile.field_e, var5Lifetime2 - 1, var14Lifetime1, 0, 0);
        RegistrationAgreementPane.field_I.drawCentred(BufferedRandomAccessFile.field_e, var5Lifetime2, -1 + var14Lifetime1, 0, 0);
        RegistrationAgreementPane.field_I.drawCentred(BufferedRandomAccessFile.field_e, var5Lifetime2, var14Lifetime1, 11154431, -1);
        var14Lifetime1 += 24;
        var20 = Integer.toString(100 * StartupMesh.field_D[var17]);
        if (var11[var17] &&
          (var16 & 1 << var17) == 0) {
          var20 = OrbDefence.field_E;
        }
        boolean decompiledFrameRemainder1 = true;
        boolean decompiledFrameCompleted0 = true;
        boolean decompiledFrameRemainder0 = true;
        RegistrationAgreementPane.field_I.drawCentred(var20, -1 + var5Lifetime2, var14Lifetime1, 0, 0);
        RegistrationAgreementPane.field_I.drawCentred(var20, var5Lifetime2, -1 + var14Lifetime1, 0, 0);
        RegistrationAgreementPane.field_I.drawCentred(var20, var5Lifetime2, var14Lifetime1, 16777215, -1);
        var5Lifetime2 = 470;
        var14Lifetime1 = 280;
        RegistrationAgreementPane.field_I.drawCentred(WeightedCacheEntry.field_n, -1 + var5Lifetime2, var14Lifetime1, 0, 0);
        RegistrationAgreementPane.field_I.drawCentred(WeightedCacheEntry.field_n, var5Lifetime2, -1 + var14Lifetime1, 0, 0);
        RegistrationAgreementPane.field_I.drawCentred(WeightedCacheEntry.field_n, var5Lifetime2, var14Lifetime1, 11154431, -1);
        if (var11[var17] &&
          0 == (var16 & 1 << var17)) {
          var14Lifetime1 += 32;
          RegistrationAgreementPane.field_I.drawCentred(var20, var5Lifetime2 - 1, var14Lifetime1, 0, 0);
          RegistrationAgreementPane.field_I.drawCentred(var20, var5Lifetime2, var14Lifetime1 - 1, 0, 0);
          RegistrationAgreementPane.field_I.drawCentred(var20, var5Lifetime2, var14Lifetime1, 16777215, -1);
          decompiledFrameRemainder0 = (var24 != 0);
        }
        if (decompiledFrameRemainder0) {
          var5Lifetime2 = var5Lifetime2 - (QuickChatParameterType.field_e.field_o / 2 + (-1 + StartupMesh.field_D[var17]) * QuickChatParameterType.field_e.field_o / 6);
          var3Lifetime1 = 0;
          while (!(StartupMesh.field_D[var17] <= var3Lifetime1)) {
            QuickChatParameterType.field_e.draw(var5Lifetime2, 12 + var14Lifetime1);
            var5Lifetime2 = var5Lifetime2 + QuickChatParameterType.field_e.field_o / 3;
            var3Lifetime1++;
            if (var24 != 0) {
              decompiledFrameCompleted0 = false;
              break;
            }
          }
        }
        if ((decompiledFrameCompleted0) &&
          ((1 << var17 & var16) != 0)) {
          stackIn_82_0 = 1;
          decompiledFrameRemainder1 = false;
        }
        if (decompiledFrameRemainder1) {
          stackIn_82_0 = 0;
        }
        var21 = stackIn_82_0;
        var14Lifetime2 = 220;
        var5Lifetime3 = 170;
        if (var21 != 0) {
          RegistrationAgreementPane.field_I.drawCentred(BufferedSocket.field_g, -1 + var5Lifetime3, var14Lifetime2, 0, 0);
          RegistrationAgreementPane.field_I.drawCentred(BufferedSocket.field_g, var5Lifetime3, var14Lifetime2 - 1, 0, 0);
          RegistrationAgreementPane.field_I.drawCentred(BufferedSocket.field_g, var5Lifetime3, var14Lifetime2, 2293572, -1);
        }
        if (var21 == 0 ||
          var24 != 0) {
          RegistrationAgreementPane.field_I.drawCentred(TimedIncomingPacket.field_k, var5Lifetime3 - 1, var14Lifetime2, 0, 0);
          RegistrationAgreementPane.field_I.drawCentred(TimedIncomingPacket.field_k, var5Lifetime3, -1 + var14Lifetime2, 0, 0);
          RegistrationAgreementPane.field_I.drawCentred(TimedIncomingPacket.field_k, var5Lifetime3, var14Lifetime2, 16720452, -1);
        }
        var22Lifetime1 = 160;
        var20Lifetime1 = AccountRequestState.field_b[var17];
        var14Lifetime2 += 10;
        if (var11[var17] &&
          (1 << var17 & var16) == 0) {
          var20Lifetime1 = MenuOrbAnimation.field_h;
        }
        RegistrationAgreementPane.field_I.drawParagraph(var20Lifetime1, -1 + var5Lifetime3 - var22Lifetime1 / 2, 8 + var14Lifetime2, var22Lifetime1, 480, 0, 0, 1, 0, RegistrationAgreementPane.field_I.field_H);
        RegistrationAgreementPane.field_I.drawParagraph(var20Lifetime1, var5Lifetime3 - var22Lifetime1 / 2, 8 + var14Lifetime2 - 1, var22Lifetime1, 480, 0, 0, 1, 0, RegistrationAgreementPane.field_I.field_H);
        RegistrationAgreementPane.field_I.drawParagraph(var20Lifetime1, var5Lifetime3 - var22Lifetime1 / 2, 8 + var14Lifetime2, var22Lifetime1, 480, 16777215, -1, 1, 0, RegistrationAgreementPane.field_I.field_H);
        var14Lifetime3 = 350;
        var5Lifetime4 = 320;
        RegistrationAgreementPane.field_I.drawCentred(HighscoreTable.field_j[var17], var5Lifetime4 - 1, var14Lifetime3, 0, 0);
        RegistrationAgreementPane.field_I.drawCentred(HighscoreTable.field_j[var17], var5Lifetime4, -1 + var14Lifetime3, 0, 0);
        RegistrationAgreementPane.field_I.drawCentred(HighscoreTable.field_j[var17], var5Lifetime4, var14Lifetime3, 16777215, -1);
        var23Lifetime1 = 200;
        if (var21 != 0) {
          RichTextLayout.field_o[var17].draw(256, var23Lifetime1);
          if (var24 != 0) {
            if (StartupMeshAndSettingsSupport.field_b <= 0 &&
              var10[var17]) {
              WorldParticle.field_n.draw(256, var23Lifetime1);
              DelegatingCanvas.field_d.draw(256, var23Lifetime1);
            } else {
              DelegatingCanvas.field_d.draw(256, var23Lifetime1);
            }
          }
        } else {
          if (StartupMeshAndSettingsSupport.field_b <= 0 &&
            var10[var17]) {
            WorldParticle.field_n.draw(256, var23Lifetime1);
            if (var24 != 0) {
              DelegatingCanvas.field_d.draw(256, var23Lifetime1);
            }
          } else {
            DelegatingCanvas.field_d.draw(256, var23Lifetime1);
          }
        }
        var23Lifetime1 = var23Lifetime1 + RegistrationAgreementPane.field_I.field_H;
        return;
    }

    private final void drawGlowingMenuTitle(int param0, String param1) {
        int var3_int = 0;
        MenuRasterAndAnimationSupport.field_b.bindAsRenderTarget();
        if (param0 != -29253) {
          return;
        }
        try {
          param1 = param1.toUpperCase();
          var3_int = TextHotspotBounds.field_t.stringWidth(param1);
          TextHotspotBounds.field_t.drawCentred(param1, 320, 96, 1, -1);
          SoftwareRasterizer.blurRectangle(5, 5, -(var3_int / 2) + 315, 59, 10 + var3_int, 42);
          TextHotspotBounds.field_t.drawCentred(param1, 320, 96, 0, -1);
          BufferedSocket.field_a.setAsRasterTarget(-40);
        } catch (RuntimeException runtimeException) {
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) runtimeException), "ja.Q(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    GameMenuPage(int param0) {
        this.field_i = -1;
        this.field_h = -1;
        this.field_a = param0;
        this.field_f = new MenuSelectionInput(RasterStateSnapshot.field_q[param0].length);
        GameReadinessSupport.initializeMenuInteractionState(true);
    }

    static {
        field_b = "Player names can be up to 12 letters, numbers and underscores";
        field_d = "ACHIEVEMENTS THIS GAME";
    }
}
