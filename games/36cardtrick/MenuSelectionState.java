/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MenuSelectionState {
    boolean field_h;
    static RawPcmStream field_d;
    private int field_g;
    private int field_b;
    private int field_e;
    int field_i;
    private int field_j;
    static QuickChatDynamicCommand field_a;
    int field_k;
    private int field_f;
    static String field_c;

    final boolean hasMenuActivationInput(int param0) {
        boolean stackIn_8_0 = false;
        if (param0 != -1) {
          this.field_h = true;
        }
        stackIn_8_0 = (this.field_f != 0) || (this.field_e == 84) || (this.field_e == 83);
        return stackIn_8_0;
    }

    final void resetMenuInputSample(int param0) {
        this.field_b = 0;
        this.field_e = 0;
        if (param0 <= 92) {
          return;
        }
        this.field_f = 0;
        if (this.field_j == 0) {
          this.field_e = MarkerSliderRenderer.field_d;
        }
    }

    final boolean isPointerPressActive(byte param0) {
        if (param0 >= -34) {
          this.isEndPressed(110);
        }
        return 0 != this.field_j ? true : false;
    }

    final void updatePointerSelection(int param0, byte param1, int param2) {
        int var4;
        if (param0 >= this.field_i) {
          throw new IllegalArgumentException();
        }
        var4 = -73 / ((83 - param1) / 32);
        if (this.field_i <= param2) {
          throw new IllegalArgumentException();
        }
        this.field_b = 0;
        this.field_f = 0;
        this.field_e = 0;
        if (LeaderboardDataRequest.field_h != 0) {
          this.field_g = ArchiveLoadStep.field_k;
          this.field_j = LeaderboardDataRequest.field_h;
          this.field_h = true;
          this.field_k = param2;
          this.field_f = LeaderboardDataRequest.field_h;
          this.field_b = LeaderboardDataRequest.field_h;
        }
        if (0 != this.field_j &&
          DebouncedFieldValidator.field_c != 0) {
          if (this.field_g <= 0) {
            this.field_g = MusicLoadAndRankingState.field_b;
            this.field_f = this.field_j;
          }
          this.field_g = this.field_g - 1;
        }
        if (LeaderboardDataRequest.field_h == 0 &&
          0 == DebouncedFieldValidator.field_c) {
          this.field_j = 0;
        }
        if (0 == this.field_j) {
          if (!this.field_h &&
            !ArchiveIndex.field_s) {
            return;
          }
          if (0 > param0) {
            if (this.field_h) {
              this.field_k = -1;
            }
          } else {
            if (this.field_k != param0) {
            }
            this.field_k = param0;
            this.field_h = true;
          }
        }
        return;
    }

    final void applyVerticalKeyboardNavigation(byte param0) {
        this.field_b = 0;
        this.field_f = 0;
        this.field_e = 0;
        if (this.field_j == 0) {
          this.field_e = MarkerSliderRenderer.field_d;
        }
        if (this.field_j == 0 &&
          MarkerSliderRenderer.field_d == 96) {
          if (this.field_k <= 0) {
            this.field_k = this.field_i;
          }
          this.field_k = this.field_k - 1;
          this.field_h = false;
        }
        if (this.field_j == 0 &&
          97 == MarkerSliderRenderer.field_d) {
          this.field_k = this.field_k + 1;
          if (this.field_i <= this.field_k) {
            this.field_k = 0;
          }
          this.field_h = false;
        }
        if (param0 <= 10) {
          this.field_b = 25;
        }
    }

    final boolean isPreviousOptionRequested(int param0) {
        boolean stackIn_7_0 = false;
        if (param0 != 2) {
          return true;
        }
        stackIn_7_0 = (this.field_f == 2) || (this.field_e == 96);
        return stackIn_7_0;
    }

    final void setKeyboardSelection(int param0, int param1) {
        if (0 == this.field_j) {
          this.field_h = false;
          this.field_k = param1;
        }
        if (param0 != 31973) {
          this.field_e = 70;
        }
    }

    final void applyHorizontalKeyboardNavigation(byte param0) {
        this.field_e = 0;
        this.field_b = 0;
        this.field_f = 0;
        if (param0 != 76) {
          return;
        }
        if (this.field_j == 0) {
          this.field_e = MarkerSliderRenderer.field_d;
        }
        if (0 == this.field_j &&
          MarkerSliderRenderer.field_d == 98) {
          if (this.field_k <= 0) {
            this.field_k = this.field_i;
          }
          this.field_k = this.field_k - 1;
          this.field_h = false;
        }
        if (this.field_j == 0 &&
          MarkerSliderRenderer.field_d == 99) {
          this.field_k = this.field_k + 1;
          this.field_h = false;
          if (this.field_i <= this.field_k) {
            this.field_k = 0;
          }
        }
    }

    final static void appendChatHistory(int param0, ChatMessage param1) {
        int dupTemp$3 = 0;
        int dupTemp$0 = 0;
        int var3 = 0;
        int incrementValue$2 = 0;
        int fieldTemp$1 = 0;
        RuntimeException stackIn_24_0 = null;
        StringBuilder stackIn_24_1 = null;
        String stackIn_25_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var4 = 0;
        int var5 = 0;
        int var2_intLifetime1;
        int var2_intLifetime2;
        var5 = Main.field_T;
        try {
          for (var2_int = 0; var2_int < 3; var2_int++) {
            DiskArchiveRequest.field_u[var2_int] = 0;
          }
          for (var2_intLifetime1 = 0; var2_intLifetime1 < LoginMessagesAndChatCount.field_c; var2_intLifetime1++) {
            if (param1.field_k == MenuThemeAndChatHistory.field_b[var2_intLifetime1].field_k) {
              dupTemp$3 = MenuThemeAndChatHistory.field_b[var2_intLifetime1].getChatMessageDisplayCategory(2);
              DiskArchiveRequest.field_u[dupTemp$3] = DiskArchiveRequest.field_u[dupTemp$3] + 1;
            }
          }
          dupTemp$0 = param1.getChatMessageDisplayCategory(2);
          DiskArchiveRequest.field_u[dupTemp$0] = DiskArchiveRequest.field_u[dupTemp$0] + 1;
          var2_intLifetime2 = 0;
          for (var3 = 0; var3 < LoginMessagesAndChatCount.field_c; var3++) {
            boolean decompiledFrameRemainder0 = true;
            if (MenuThemeAndChatHistory.field_b[var3].field_k == param1.field_k) {
              var4 = MenuThemeAndChatHistory.field_b[var3].getChatMessageDisplayCategory(2);
              if (TextLayout.field_e < DiskArchiveRequest.field_u[var4]) {
                DiskArchiveRequest.field_u[var4] = DiskArchiveRequest.field_u[var4] - 1;
                decompiledFrameRemainder0 = false;
              }
            }
            if (decompiledFrameRemainder0) {
              incrementValue$2 = var2_intLifetime2;
              var2_intLifetime2++;
              MenuThemeAndChatHistory.field_b[incrementValue$2] = MenuThemeAndChatHistory.field_b[var3];
            }
          }
          LoginMessagesAndChatCount.field_c = var2_intLifetime2;
          fieldTemp$1 = LoginMessagesAndChatCount.field_c;
          LoginMessagesAndChatCount.field_c = LoginMessagesAndChatCount.field_c + 1;
          MenuThemeAndChatHistory.field_b[fieldTemp$1] = param1;
          if (param0 != 7743) {
            field_a = (QuickChatDynamicCommand) null;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_24_0 = var2;
          stackIn_24_1 = new StringBuilder().append("lh.L(").append(param0).append(',');
          if (param1 == null) {
            stackIn_25_2 = "null";
          } else {
            stackIn_25_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) stackIn_24_0), ((StringBuilder) (Object) stackIn_24_1).append(stackIn_25_2).append(')').toString());
        }
    }

    final boolean isEndPressed(int param0) {
        if (param0 != -12819) {
          this.isHomePressed((byte) -69);
        }
        return this.field_e == 103 ? true : false;
    }

    final boolean isHomePressed(byte param0) {
        if (param0 != 68) {
          this.field_k = 95;
        }
        return this.field_e == 102 ? true : false;
    }

    final boolean hasNewMenuActivationInput(int param0) {
        boolean stackIn_8_0 = false;
        if (param0 != -85) {
          field_a = (QuickChatDynamicCommand) null;
        }
        stackIn_8_0 = (this.field_b != 0) || (this.field_e == 84) || (83 == this.field_e);
        return stackIn_8_0;
    }

    MenuSelectionState(int param0) {
        this.field_h = false;
        this.field_k = 0;
        this.field_i = param0;
    }

    public static void clearStaticReferences(int param0) {
        field_a = null;
        if (param0 != 7865) {
          MenuSelectionState.clearStaticReferences(-76);
        }
        field_c = null;
        field_d = null;
    }

    final boolean isNextOptionRequested(int param0) {
        boolean stackIn_9_0 = false;
        if (param0 != 14354) {
          return false;
        }
        stackIn_9_0 = (this.field_f == 1) || (97 == this.field_e) || (this.field_e == 84) || (this.field_e == 83);
        return stackIn_9_0;
    }

    final static IndexedSprite loadIndexedSpriteByName(String param0, ResourceArchive param1, String param2, int param3) {
        int var4_int = 0;
        RuntimeException var4 = null;
        int var5 = 0;
        int var6 = 0;
        IndexedSprite stackIn_1_0 = null;
        RuntimeException stackIn_4_0 = null;
        StringBuilder stackIn_4_1 = null;
        String stackIn_5_2 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var4_int = param1.getGroupIdByName(18659, param2);
          var5 = 1 % ((param3 - 43) / 62);
          var6 = param1.getFileIdByName(var4_int, param0, (byte) 7);
          stackIn_1_0 = UsernameLoginAndArchiveState.loadFirstIndexedSpriteById(var4_int, param1, var6, -8691);
          return stackIn_1_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_4_0 = var4;
          stackIn_4_1 = new StringBuilder().append("lh.O(");
          if (param0 == null) {
            stackIn_5_2 = "null";
          } else {
            stackIn_5_2 = "{...}";
          }
          stackIn_7_1 = ((StringBuilder) (Object) stackIn_4_1).append(stackIn_5_2).append(',');
          if (param1 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          stackIn_10_1 = ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',');
          if (param2 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) stackIn_4_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',').append(param3).append(')').toString());
        }
    }

    final void initializeSelection(int param0, int param1, int param2, boolean param3) {
        this.field_j = 0;
        int var5 = 124 / ((param0 - 42) / 55);
        this.field_h = param3 ? true : false;
        if (this.field_h) {
          this.field_k = param1;
        } else {
          this.field_k = param2;
        }
    }

    static {
        field_a = new QuickChatDynamicCommand(11, 0, 1, 2);
    }
}
