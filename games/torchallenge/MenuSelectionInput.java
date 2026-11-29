/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MenuSelectionInput {
    private int field_g;
    static Sprite[] field_h;
    static int field_c;
    int field_b;
    int field_j;
    static int field_f;
    private int field_a;
    private int field_i;
    private int field_d;
    private boolean field_e;

    final boolean isPointerHeld(byte param0) {
        if (param0 > -46) {
          return false;
        }
        return 0 != this.field_i ? true : false;
    }

    final static Sprite[] loadSpriteFrames(int param0, int param1, ResourceArchive param2, byte param3) {
        RuntimeException var4 = null;
        Sprite[] stackIn_6_0 = null;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param3 != 17) {
            field_f = -112;
          }
          if (!SpriteLoader.decodeSpriteSheetFromArchive(param3 ^ 177, param2, param1, param0)) {
            return null;
          }
          stackIn_6_0 = WeightedCacheEntry.buildDecodedRgbSpriteFrames(param3 ^ 221);
          return stackIn_6_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_9_0 = var4;
          stackIn_9_1 = new StringBuilder().append("rl.F(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param3).append(')').toString());
        }
    }

    final boolean isActivationRequested(byte param0) {
        if (param0 < 35) {
          return false;
        }
        if (0 != this.field_d) {
          return true;
        }
        if (this.field_a == 84) {
          return true;
        }
        if (this.field_a != 83) {
          return false;
        }
        return true;
    }

    final static Sprite createFirstDecodedSprite(boolean param0) {
        int var4_int = 0;
        Sprite var4 = null;
        int var5 = TorChallenge.field_F ? 1 : 0;
        int var1 = MusicPatchPcmStream.field_r[0] * TextLayout.field_e[0];
        byte[] var7 = NineSliceFrame.field_a[0];
        int[] var3 = new int[var1];
        Sprite var4Lifetime1;
        int var4_intLifetime1;
        if (param0) {
          for (var4_int = 0; var1 > var4_int; var4_int++) {
            var3[var4_int] = WhirlpoolHasher.field_m[SavedProgressAndConnectionStatus.bitwiseAnd((int) var7[var4_int], 255)];
          }
          var4 = new Sprite(PasswordFieldRenderer.field_B, BenefitsAndLoginState.field_g, GameApplet.field_e[0], ImageProducerRasterBuffer.field_t[0], MusicPatchPcmStream.field_r[0], TextLayout.field_e[0], var3);
          TowerProjectionAndSpriteState.clearDecodedSpriteData(0);
          return var4;
        }
        field_c = 104;
        for (var4_intLifetime1 = 0; var1 > var4_intLifetime1; var4_intLifetime1++) {
          var3[var4_intLifetime1] = WhirlpoolHasher.field_m[SavedProgressAndConnectionStatus.bitwiseAnd((int) var7[var4_intLifetime1], 255)];
        }
        var4Lifetime1 = new Sprite(PasswordFieldRenderer.field_B, BenefitsAndLoginState.field_g, GameApplet.field_e[0], ImageProducerRasterBuffer.field_t[0], MusicPatchPcmStream.field_r[0], TextLayout.field_e[0], var3);
        TowerProjectionAndSpriteState.clearDecodedSpriteData(0);
        return var4Lifetime1;
    }

    final void handleVerticalNavigation(int param0) {
        this.field_d = 0;
        this.field_a = 0;
        if (param0 != 15275) {
          return;
        }
        if (this.field_i == 0 &&
          ModalDialog.field_J == 98) {
          if (this.field_j <= 0) {
            this.field_j = this.field_b;
          }
          this.field_e = false;
          this.field_j = this.field_j - 1;
        }
        if (this.field_i == 0) {
          this.field_a = ModalDialog.field_J;
        }
        if (0 != this.field_i) {
          return;
        }
        if (99 != ModalDialog.field_J) {
          return;
        }
        this.field_j = this.field_j + 1;
        this.field_e = false;
        if (this.field_b > this.field_j) {
          return;
        }
        this.field_j = 0;
    }

    final boolean isEndPressed(int param0) {
        if (param0 > -84) {
          return false;
        }
        return this.field_a == 103 ? true : false;
    }

    final void selectOption(int param0, int param1) {
        if (param0 < -119) {
          if (this.field_i == 0) {
            this.field_e = false;
            this.field_j = param1;
          }
          return;
        }
        this.field_d = -71;
        if (this.field_i == 0) {
          this.field_e = false;
          this.field_j = param1;
        }
    }

    final void handleHorizontalNavigation(int param0) {
        this.field_a = param0;
        this.field_d = 0;
        if (this.field_i == 0 &&
          ModalDialog.field_J == 96) {
          if (this.field_j <= 0) {
            this.field_j = this.field_b;
          }
          this.field_j = this.field_j - 1;
          this.field_e = false;
        }
        if (0 == this.field_i) {
          this.field_a = ModalDialog.field_J;
        }
        if (0 != this.field_i) {
          return;
        }
        if (ModalDialog.field_J != 97) {
          return;
        }
        this.field_j = this.field_j + 1;
        if (this.field_b <= this.field_j) {
          this.field_j = 0;
        }
        this.field_e = false;
    }

    public static void clearStaticReferences(byte param0) {
        if (param0 != -82) {
          field_h = (Sprite[]) null;
          field_h = null;
          return;
        }
        field_h = null;
    }

    final void handleArrowNavigation(int param0, int param1) {
        this.field_d = 0;
        this.field_a = 0;
        if (this.field_i == 0 &&
          ModalDialog.field_J == 96) {
          if (this.field_j <= 0) {
            this.field_j = this.field_b;
          }
          this.field_e = false;
          this.field_j = this.field_j - 1;
        }
        if (this.field_i == param0) {
          this.field_a = ModalDialog.field_J;
        }
        if (this.field_i == 0 &&
          97 == ModalDialog.field_J) {
          this.field_j = this.field_j + 1;
          if (this.field_b <= this.field_j) {
            this.field_j = 0;
          }
          this.field_e = false;
        }
        if (this.field_i != 0) {
          return;
        }
        if (ModalDialog.field_J != 98 &&
          ModalDialog.field_J != 99) {
          return;
        }
        if (this.field_j < 0) {
          this.field_j = param1;
        }
        this.field_e = false;
    }

    final static void releaseGameResources(int param0) {
        int var1 = 0;
        int var1Lifetime1;
        PasswordFieldRenderer.leaveFullscreenAndRestoreCanvas((byte) -98);
        if (null == LabeledWidgetContainer.field_P) {
          var1 = 0 / ((-30 - param0) / 53);
          TowerAndMenuAssets.clearKeyboardListenerReference((byte) -102);
          LevelProgressRequest.clearMouseListenerReference(-119);
          IsaacPacketBuffer.closeArchiveAndCacheServices((byte) 109);
          if (WhirlpoolHasher.hasActiveGameConnection(20422)) {
            TooltipAndWidgetTheme.field_s.writeCipheredOpcode(25, 1);
            ConnectionAndVolumeSupport.flushOutgoingGamePackets(0, -1);
          }
          GameSocketAndScoreSupport.closeGameSocket(-95);
          return;
        }
        BufferedCacheFile.detachCanvasInputListeners((byte) -100, LabeledWidgetContainer.field_P);
        var1Lifetime1 = 0 / ((-30 - param0) / 53);
        TowerAndMenuAssets.clearKeyboardListenerReference((byte) -102);
        LevelProgressRequest.clearMouseListenerReference(-119);
        IsaacPacketBuffer.closeArchiveAndCacheServices((byte) 109);
        if (WhirlpoolHasher.hasActiveGameConnection(20422)) {
          TooltipAndWidgetTheme.field_s.writeCipheredOpcode(25, 1);
          ConnectionAndVolumeSupport.flushOutgoingGamePackets(0, -1);
        }
        GameSocketAndScoreSupport.closeGameSocket(-95);
    }

    final void captureCurrentKey(int param0) {
        this.field_a = 0;
        this.field_d = param0;
        if (this.field_i == 0) {
          this.field_a = ModalDialog.field_J;
        }
    }

    final boolean isRightPressed(int param0) {
        if (param0 >= -109) {
          return true;
        }
        return this.field_a == 97 ? true : false;
    }

    final void initializeSelection(byte param0, boolean param1, int param2, int param3) {
        int var5 = 0;
        int var5Lifetime1;
        this.field_i = 0;
        this.field_e = param1 ? true : false;
        if (!this.field_e) {
          this.field_j = param2;
          var5 = -113 / ((-43 - param0) / 35);
          return;
        }
        this.field_j = param3;
        var5Lifetime1 = -113 / ((-43 - param0) / 35);
    }

    final boolean isHomePressed(int param0) {
        if (param0 == 8543) {
          return this.field_a == 102 ? true : false;
        }
        this.isActivationRequested((byte) 30);
        return this.field_a == 102 ? true : false;
    }

    final boolean isLeftPressed(boolean param0) {
        if (param0) {
          return true;
        }
        return this.field_a == 96 ? true : false;
    }

    final void updatePointerSelection(byte param0, int param1, int param2) {
        if (this.field_b <= param1) {
          throw new IllegalArgumentException();
        }
        if (this.field_b <= param2) {
          throw new IllegalArgumentException();
        }
        this.field_d = 0;
        this.field_a = 0;
        if (ArchiveNetworkClient.field_n == 0) {
          if (this.field_i != 0 &&
            0 != TowerSoundAndEffectState.field_e) {
            if (0 >= this.field_g) {
              this.field_g = ResizableModalDialog.field_W;
            }
            this.field_g = this.field_g - 1;
          }
          if (0 == ArchiveNetworkClient.field_n &&
            TowerSoundAndEffectState.field_e == 0) {
            this.field_i = 0;
            if (param0 <= 1) {
              this.field_d = 76;
            }
            if (this.field_i == 0) {
              if (!this.field_e &&
                !StripedProgressWidget.field_P) {
                return;
              }
              if (param1 < 0) {
                if (this.field_e) {
                  this.field_j = -1;
                }
              } else {
                if (param1 != this.field_j) {
                  this.field_e = true;
                  this.field_j = param1;
                } else {
                  this.field_e = true;
                  this.field_j = param1;
                }
              }
            }
            return;
          }
          if (param0 > 1) {
            if (this.field_i != 0) {
              return;
            }
            if (!this.field_e &&
              !StripedProgressWidget.field_P) {
              return;
            }
            if (param1 < 0) {
              if (!this.field_e) {
                return;
              }
              this.field_j = -1;
              return;
            }
            if (param1 != this.field_j) {
            }
            this.field_e = true;
            this.field_j = param1;
            return;
          }
          this.field_d = 76;
          if (this.field_i == 0) {
            if (!this.field_e &&
              !StripedProgressWidget.field_P) {
              return;
            }
            if (param1 < 0) {
              if (this.field_e) {
                this.field_j = -1;
              }
            } else {
              if (param1 != this.field_j) {
                this.field_e = true;
                this.field_j = param1;
              } else {
                this.field_e = true;
                this.field_j = param1;
              }
            }
          }
          return;
        }
        this.field_d = ArchiveNetworkClient.field_n;
        this.field_i = ArchiveNetworkClient.field_n;
        this.field_e = true;
        this.field_j = param2;
        this.field_g = EmailAndAppletSupport.field_a;
        if (this.field_i == 0) {
          if (0 == ArchiveNetworkClient.field_n &&
            TowerSoundAndEffectState.field_e == 0) {
            this.field_i = 0;
            if (param0 <= 1) {
              this.field_d = 76;
            }
            if (this.field_i == 0) {
              if (!this.field_e &&
                !StripedProgressWidget.field_P) {
                return;
              }
              if (param1 < 0) {
                if (this.field_e) {
                  this.field_j = -1;
                }
              } else {
                if (param1 != this.field_j) {
                  this.field_e = true;
                  this.field_j = param1;
                } else {
                  this.field_e = true;
                  this.field_j = param1;
                }
              }
            }
            return;
          }
          if (param0 <= 1) {
            this.field_d = 76;
            if (this.field_i == 0) {
              if (!this.field_e &&
                !StripedProgressWidget.field_P) {
                return;
              }
              if (param1 < 0) {
                if (this.field_e) {
                  this.field_j = -1;
                }
              } else {
                if (param1 != this.field_j) {
                  this.field_e = true;
                  this.field_j = param1;
                } else {
                  this.field_e = true;
                  this.field_j = param1;
                }
              }
            }
            return;
          }
        } else {
          if (0 != TowerSoundAndEffectState.field_e) {
            if (0 >= this.field_g) {
              this.field_g = ResizableModalDialog.field_W;
            }
            this.field_g = this.field_g - 1;
          }
          if (0 == ArchiveNetworkClient.field_n &&
            TowerSoundAndEffectState.field_e == 0) {
            this.field_i = 0;
            if (param0 <= 1) {
              this.field_d = 76;
            }
            if (this.field_i != 0) {
              return;
            }
            if (!this.field_e &&
              !StripedProgressWidget.field_P) {
              return;
            }
            if (param1 < 0) {
              if (!this.field_e) {
                return;
              }
              this.field_j = -1;
              return;
            }
            if (param1 == this.field_j) {
              this.field_e = true;
              this.field_j = param1;
              return;
            }
            this.field_e = true;
            this.field_j = param1;
            return;
          }
          if (param0 <= 1) {
            this.field_d = 76;
          }
        }
        if (this.field_i != 0) {
          return;
        }
        if (!this.field_e &&
          !StripedProgressWidget.field_P) {
          return;
        }
        if (param1 < 0) {
          if (!this.field_e) {
            return;
          }
          this.field_j = -1;
          return;
        }
        if (param1 != this.field_j) {
        }
        this.field_e = true;
        this.field_j = param1;
    }

    MenuSelectionInput(int param0) {
        this.field_j = 0;
        this.field_e = false;
        this.field_b = param0;
    }

    static {
        field_c = -1;
    }
}
