/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AccountServiceAndBytePoolSupport {
    static int field_c;
    private int field_e;
    private int field_a;
    static boolean field_j;
    private boolean field_k;
    private int field_h;
    int field_f;
    private int field_d;
    static int[] field_i;
    int field_g;
    static String field_b;
    private int field_l;

    final boolean wasSelectionActivated(byte param0) {
        boolean stackIn_8_0 = false;
        if (param0 >= 0) {
          return false;
        }
        stackIn_8_0 = (this.field_d != 0) || (this.field_a == 84) || (this.field_a == 83);
        return stackIn_8_0;
    }

    final boolean isIncreaseKey(byte param0) {
        if (param0 > -25) {
          return true;
        }
        return 97 == this.field_a ? true : false;
    }

    final static Sprite createFirstDecodedRgbSprite(int param0) {
        int var4_int = 0;
        int var5 = SolKnight.field_L ? 1 : 0;
        int var1 = NameSuggestionAndMenuLayoutState.field_l[0] * DisplayMode.field_b[0];
        byte[] var2 = ConnectionLostAndAchievementResources.field_c[0];
        int[] var3 = new int[var1];
        for (var4_int = 0; var4_int < var1; var4_int++) {
          var3[var4_int] = GuestPlayConfirmationForm.field_H[WhirlpoolHasher.bitwiseAnd(255, (int) var2[var4_int])];
        }
        Sprite var4 = new Sprite(MouseInputHandler.field_a, AccountMenuPainter.field_e, IndexedSpriteState.field_h[param0], AccountFeedbackAndFrameHistory.field_d[0], NameSuggestionAndMenuLayoutState.field_l[0], DisplayMode.field_b[0], var3);
        FullscreenAndAccountMenuResources.clearSpriteDecodeBuffers((byte) -97);
        return var4;
    }

    public static void clearStaticReferences(byte param0) {
        field_b = null;
        int var1 = -18 / ((param0 + 23) / 53);
        field_i = null;
    }

    final static Boolean takePendingAccountValidationResult(int param0) {
        if (param0 > -109) {
          return (Boolean) null;
        }
        Boolean var1 = NodeHashTableIterator.field_b;
        NodeHashTableIterator.field_b = null;
        return var1;
    }

    final void handleHorizontalSelectionKey(int param0, boolean param1) {
        this.field_d = 0;
        this.field_e = 0;
        this.field_a = 0;
        if (this.field_l == 0 &&
          MatchingFieldValidator.field_n == 96) {
          if (0 >= this.field_f) {
            this.field_f = this.field_g;
          }
          this.field_f = this.field_f - 1;
          this.field_k = false;
        }
        if (0 == this.field_l) {
          this.field_a = MatchingFieldValidator.field_n;
        }
        if (this.field_l == 0 &&
          97 == MatchingFieldValidator.field_n) {
          this.field_f = this.field_f + 1;
          this.field_k = false;
          if (this.field_g <= this.field_f) {
            this.field_f = 0;
          }
        }
        if (this.field_l == 0 && (MatchingFieldValidator.field_n == 98 ||
          MatchingFieldValidator.field_n == 99)) {
          if (this.field_f < 0) {
            this.field_f = param0;
          }
          this.field_k = false;
        }
        if (param1) {
          this.field_a = -114;
        }
    }

    final static void enterReconnectProgressState(boolean param0) {
        if (10 == LevelIntroAndArchiveRecord.field_i ||
          !RegistrationAndSoundStatusText.canEnterReconnectFlow(6144)) {
          BitPacketBuffer.showReconnectDialog(-110);
          LevelIntroAndArchiveRecord.field_i = 11;
        }
        AppletInputAndLoginRandomState.field_o = true;
        if (param0) {
          field_c = 51;
        }
    }

    final void handleVerticalSelectionKey(boolean param0) {
        this.field_e = 0;
        this.field_d = 0;
        this.field_a = 0;
        if (0 == this.field_l &&
          MatchingFieldValidator.field_n == 98) {
          if (0 >= this.field_f) {
            this.field_f = this.field_g;
          }
          this.field_k = false;
          this.field_f = this.field_f - 1;
        }
        if (this.field_l == 0) {
          this.field_a = MatchingFieldValidator.field_n;
        }
        if (0 == this.field_l &&
          MatchingFieldValidator.field_n == 99) {
          this.field_f = this.field_f + 1;
          this.field_k = false;
          if (this.field_f >= this.field_g) {
            this.field_f = 0;
          }
        }
        if (!param0) {
          this.field_l = 75;
        }
    }

    final void updatePointerSelection(int param0, int param1, int param2) {
        if (param0 > -114) {
          AccountServiceAndBytePoolSupport.createFirstDecodedRgbSprite(54);
        }
        if (param1 >= this.field_g) {
          throw new IllegalArgumentException();
        }
        if (param2 >= this.field_g) {
          throw new IllegalArgumentException();
        }
        this.field_d = 0;
        this.field_a = 0;
        this.field_e = 0;
        if (MusicPatchNode.field_F != 0) {
          this.field_e = MusicPatchNode.field_F;
          this.field_d = MusicPatchNode.field_F;
          this.field_f = param2;
          this.field_k = true;
          this.field_h = ConfirmedEmailAvailabilityValidator.field_k;
          this.field_l = MusicPatchNode.field_F;
        }
        if (this.field_l != 0 &&
          LoginCredentialType.field_c != 0) {
          if (0 >= this.field_h) {
            this.field_h = GameApplet.field_i;
            this.field_e = this.field_l;
          }
          this.field_h = this.field_h - 1;
        }
        if (0 == MusicPatchNode.field_F &&
          LoginCredentialType.field_c == 0) {
          this.field_l = 0;
        }
        if (this.field_l == 0 && (this.field_k ||
          ArchiveSourceManager.field_d)) {
          if (param1 < 0) {
            if (this.field_k) {
              this.field_f = -1;
            }
          } else {
            if (param1 == this.field_f) {
            }
            this.field_f = param1;
            this.field_k = true;
          }
        }
    }

    final boolean isPointerHeld(int param0) {
        if (param0 <= 46) {
          return false;
        }
        return 0 != this.field_l ? true : false;
    }

    final void selectItemByKeyboard(byte param0, int param1) {
        if (param0 != 111) {
          this.isDecreaseKey(-3);
        }
        if (this.field_l == 0) {
          this.field_f = param1;
          this.field_k = false;
        }
    }

    final void recordSelectionKey(byte param0) {
        int var2 = 57 / ((param0 - 45) / 60);
        this.field_e = 0;
        this.field_a = 0;
        this.field_d = 0;
        if (this.field_l == 0) {
          this.field_a = MatchingFieldValidator.field_n;
        }
    }

    final void resetSelectionMode(boolean param0, int param1, int param2, int param3) {
        this.field_l = 0;
        this.field_k = param0 ? true : false;
        if (param3 < 119) {
          return;
        }
        if (!this.field_k) {
          this.field_f = param1;
        } else {
          this.field_f = param2;
        }
    }

    final boolean hasSelectionActivationEvent(int param0) {
        boolean stackIn_8_0 = false;
        if (param0 != 0) {
          this.field_e = 92;
        }
        stackIn_8_0 = (this.field_e != 0) || (this.field_a == 84) || (this.field_a == 83);
        return stackIn_8_0;
    }

    final boolean isSliderMaximumKey(int param0) {
        if (param0 != 12542) {
          this.field_h = -69;
        }
        return 103 == this.field_a ? true : false;
    }

    final static void appendRankingRowForSorting(int param0, boolean param1, int param2, int param3, int param4, int param5) {
        EditableTextField.field_I[GzipDecompressor.field_c] = param2;
        if (param1) {
          AccountServiceAndBytePoolSupport.createFirstDecodedRgbSprite(32);
        }
        RasterBuffer.field_e[GzipDecompressor.field_c] = GzipDecompressor.field_c;
        IntHashTable.field_c[GzipDecompressor.field_c] = param0;
        if (param0 > RadialSelectorWidget.field_I) {
          EmailFormatValidator.field_o = param0;
        }
        if (LoginPanel.field_G > param0) {
          SectorCacheStore.field_e = param0;
        }
        ScoreRowAndAchievementSprites.field_a[GzipDecompressor.field_c] = param5;
        ResizableModalDialog.field_M[GzipDecompressor.field_c] = param4;
        ComboAndScoreRowState.field_n[GzipDecompressor.field_c] = param3;
        int var6 = param3 + (param4 + param5);
        int var7 = 0 != var6 ? param5 * 1000 / var6 : 0;
        SoundLoadingAndRankingState.field_a[GzipDecompressor.field_c] = var7;
        GzipDecompressor.field_c = GzipDecompressor.field_c + 1;
        if (!(EmailFormatValidator.field_o >= var7)) {
          EmailFormatValidator.field_o = var7;
        }
        if (SectorCacheStore.field_e > var7) {
          SectorCacheStore.field_e = var7;
        }
    }

    final boolean isDecreaseKey(int param0) {
        if (param0 != 0) {
          this.field_a = 110;
        }
        return 96 == this.field_a ? true : false;
    }

    final boolean isSliderMinimumKey(byte param0) {
        if (param0 != 11) {
          return true;
        }
        return 102 == this.field_a ? true : false;
    }

    AccountServiceAndBytePoolSupport(int param0) {
        this.field_k = false;
        this.field_f = 0;
        this.field_g = param0;
    }

    static {
        field_c = 0;
        field_j = true;
    }
}
