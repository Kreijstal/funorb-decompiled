/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ContactNamePrompt extends UiPanel {
    private StringBuilder field_Kb;
    static long[] field_Mb;
    private UiPanel field_Nb;
    static boolean field_Ib;
    static AccountRequestState field_Hb;
    private UiPanel field_Jb;
    private int field_Ob;
    static PlayerContextMenu field_Lb;

    private final boolean handleContactNameKey(int param0) {
        StringBuilder discarded$15 = null;
        StringBuilder discarded$16 = null;
        StringBuilder discarded$17 = null;
        boolean discarded$18 = false;
        StringBuilder discarded$19 = null;
        boolean discarded$20 = false;
        StringBuilder discarded$21 = null;
        boolean discarded$22 = false;
        boolean discarded$23 = false;
        boolean discarded$14 = false;
        StringBuilder discarded$9 = null;
        boolean discarded$10 = false;
        StringBuilder discarded$12 = null;
        boolean discarded$13 = false;
        boolean discarded$11 = false;
        StringBuilder discarded$5 = null;
        StringBuilder discarded$6 = null;
        StringBuilder discarded$7 = null;
        boolean discarded$8 = false;
        StringBuilder discarded$0 = null;
        boolean discarded$1 = false;
        StringBuilder discarded$2 = null;
        boolean discarded$3 = false;
        boolean discarded$4 = false;
        int var2;
        int var2Lifetime1;
        if (0 != this.field_Ob) {
          return false;
        }
        if (DebouncedFieldValidator.field_f != 85) {
          if (12 > this.field_Kb.length()) {
            var2 = Character.toLowerCase(TextureOperator.field_r);
            if (32 == var2) {
              var2 = 95;
            }
            if (var2 == 95 &&
              0 < this.field_Kb.length()) {
              discarded$15 = this.field_Kb.append((char) var2);
              if (ReflectionCheckRequest.isAsciiLetter((char) var2, (byte) -109)) {
                discarded$16 = this.field_Kb.append((char) var2);
              } else {
                if (ArchiveProvider.isAsciiDigit(false, (char) var2)) {
                  discarded$17 = this.field_Kb.append((char) var2);
                }
              }
              if (param0 != 1) {
                discarded$18 = this.handleContactNameKey(-66);
              }
              if (84 == DebouncedFieldValidator.field_f) {
                if (0 >= this.field_Kb.length()) {
                  this.field_Ob = 1;
                } else {
                  this.field_S = this.field_Kb.toString();
                  this.field_Ob = 2;
                }
              }
              if (DebouncedFieldValidator.field_f != 13) {
                return true;
              }
              this.field_Ob = 1;
              return true;
            }
            if (ReflectionCheckRequest.isAsciiLetter((char) var2, (byte) -109)) {
              discarded$19 = this.field_Kb.append((char) var2);
              if (param0 != 1) {
                discarded$20 = this.handleContactNameKey(-66);
              }
              if (84 == DebouncedFieldValidator.field_f) {
                if (0 >= this.field_Kb.length()) {
                  this.field_Ob = 1;
                } else {
                  this.field_S = this.field_Kb.toString();
                  this.field_Ob = 2;
                }
              }
              if (DebouncedFieldValidator.field_f == 13) {
                this.field_Ob = 1;
              }
              return true;
            }
            if (ArchiveProvider.isAsciiDigit(false, (char) var2)) {
              discarded$21 = this.field_Kb.append((char) var2);
              if (param0 != 1) {
                discarded$22 = this.handleContactNameKey(-66);
              }
              if (84 == DebouncedFieldValidator.field_f) {
                if (0 >= this.field_Kb.length()) {
                  this.field_Ob = 1;
                } else {
                  this.field_S = this.field_Kb.toString();
                  this.field_Ob = 2;
                }
              }
              if (DebouncedFieldValidator.field_f == 13) {
                this.field_Ob = 1;
              }
              return true;
            }
          }
          if (param0 != 1) {
            discarded$23 = this.handleContactNameKey(-66);
            if (84 == DebouncedFieldValidator.field_f) {
              if (0 >= this.field_Kb.length()) {
                this.field_Ob = 1;
              } else {
                this.field_S = this.field_Kb.toString();
                this.field_Ob = 2;
              }
            }
            if (DebouncedFieldValidator.field_f == 13) {
              this.field_Ob = 1;
            }
            return true;
          }
          if (84 == DebouncedFieldValidator.field_f) {
            if (0 >= this.field_Kb.length()) {
              this.field_Ob = 1;
            } else {
              this.field_S = this.field_Kb.toString();
              this.field_Ob = 2;
            }
          }
          if (DebouncedFieldValidator.field_f == 13) {
            this.field_Ob = 1;
          }
          return true;
        }
        if (this.field_Kb.length() > 0) {
          VerticalGradientTextureFilter.resizeBuilderWithPadding(true, ' ', -1 + this.field_Kb.length(), this.field_Kb);
        }
        if (12 <= this.field_Kb.length()) {
          if (param0 == 1) {
            if (84 == DebouncedFieldValidator.field_f) {
              if (0 >= this.field_Kb.length()) {
                this.field_Ob = 1;
              } else {
                this.field_S = this.field_Kb.toString();
                this.field_Ob = 2;
              }
            }
            if (DebouncedFieldValidator.field_f == 13) {
              this.field_Ob = 1;
            }
            return true;
          }
          discarded$14 = this.handleContactNameKey(-66);
          if (84 == DebouncedFieldValidator.field_f) {
            if (0 >= this.field_Kb.length()) {
              this.field_Ob = 1;
            } else {
              this.field_S = this.field_Kb.toString();
              this.field_Ob = 2;
            }
          }
          if (DebouncedFieldValidator.field_f == 13) {
            this.field_Ob = 1;
          }
          return true;
        }
        var2Lifetime1 = Character.toLowerCase(TextureOperator.field_r);
        if (32 == var2Lifetime1) {
          var2Lifetime1 = 95;
        }
        if (var2Lifetime1 != 95) {
          if (ReflectionCheckRequest.isAsciiLetter((char) var2Lifetime1, (byte) -109)) {
            discarded$9 = this.field_Kb.append((char) var2Lifetime1);
            if (param0 != 1) {
              discarded$10 = this.handleContactNameKey(-66);
            }
            if (84 == DebouncedFieldValidator.field_f) {
              if (0 >= this.field_Kb.length()) {
                this.field_Ob = 1;
              } else {
                this.field_S = this.field_Kb.toString();
                this.field_Ob = 2;
              }
            }
            if (DebouncedFieldValidator.field_f == 13) {
              this.field_Ob = 1;
            }
            return true;
          }
          if (ArchiveProvider.isAsciiDigit(false, (char) var2Lifetime1)) {
            discarded$12 = this.field_Kb.append((char) var2Lifetime1);
            if (param0 != 1) {
              discarded$13 = this.handleContactNameKey(-66);
            }
            if (84 == DebouncedFieldValidator.field_f) {
              if (0 >= this.field_Kb.length()) {
                this.field_Ob = 1;
              } else {
                this.field_S = this.field_Kb.toString();
                this.field_Ob = 2;
              }
            }
            if (DebouncedFieldValidator.field_f == 13) {
              this.field_Ob = 1;
            }
            return true;
          }
          if (param0 != 1) {
            discarded$11 = this.handleContactNameKey(-66);
            if (84 == DebouncedFieldValidator.field_f) {
              if (0 >= this.field_Kb.length()) {
                this.field_Ob = 1;
              } else {
                this.field_S = this.field_Kb.toString();
                this.field_Ob = 2;
              }
            }
            if (DebouncedFieldValidator.field_f == 13) {
              this.field_Ob = 1;
            }
            return true;
          }
          if (84 == DebouncedFieldValidator.field_f) {
            if (0 >= this.field_Kb.length()) {
              this.field_Ob = 1;
            } else {
              this.field_S = this.field_Kb.toString();
              this.field_Ob = 2;
            }
          }
          if (DebouncedFieldValidator.field_f == 13) {
            this.field_Ob = 1;
          }
          return true;
        }
        if (0 < this.field_Kb.length()) {
          discarded$5 = this.field_Kb.append((char) var2Lifetime1);
          if (ReflectionCheckRequest.isAsciiLetter((char) var2Lifetime1, (byte) -109)) {
            discarded$6 = this.field_Kb.append((char) var2Lifetime1);
          } else {
            if (ArchiveProvider.isAsciiDigit(false, (char) var2Lifetime1)) {
              discarded$7 = this.field_Kb.append((char) var2Lifetime1);
            }
          }
          if (param0 != 1) {
            discarded$8 = this.handleContactNameKey(-66);
          }
          if (84 == DebouncedFieldValidator.field_f) {
            if (0 >= this.field_Kb.length()) {
              this.field_Ob = 1;
            } else {
              this.field_S = this.field_Kb.toString();
              this.field_Ob = 2;
            }
          }
          if (DebouncedFieldValidator.field_f == 13) {
            this.field_Ob = 1;
          }
          return true;
        }
        if (ReflectionCheckRequest.isAsciiLetter((char) var2Lifetime1, (byte) -109)) {
          discarded$0 = this.field_Kb.append((char) var2Lifetime1);
          if (param0 != 1) {
            discarded$1 = this.handleContactNameKey(-66);
          }
          if (84 == DebouncedFieldValidator.field_f) {
            if (0 >= this.field_Kb.length()) {
              this.field_Ob = 1;
            } else {
              this.field_S = this.field_Kb.toString();
              this.field_Ob = 2;
            }
          }
          if (DebouncedFieldValidator.field_f == 13) {
            this.field_Ob = 1;
          }
          return true;
        }
        if (ArchiveProvider.isAsciiDigit(false, (char) var2Lifetime1)) {
          discarded$2 = this.field_Kb.append((char) var2Lifetime1);
          if (param0 != 1) {
            discarded$3 = this.handleContactNameKey(-66);
            if (84 == DebouncedFieldValidator.field_f) {
              if (0 >= this.field_Kb.length()) {
                this.field_Ob = 1;
              } else {
                this.field_S = this.field_Kb.toString();
                this.field_Ob = 2;
              }
            }
            if (DebouncedFieldValidator.field_f == 13) {
              this.field_Ob = 1;
            }
            return true;
          }
          if (84 == DebouncedFieldValidator.field_f) {
            if (0 >= this.field_Kb.length()) {
              this.field_Ob = 1;
            } else {
              this.field_S = this.field_Kb.toString();
              this.field_Ob = 2;
            }
          }
          if (DebouncedFieldValidator.field_f == 13) {
            this.field_Ob = 1;
          }
          return true;
        }
        if (param0 == 1) {
          if (84 == DebouncedFieldValidator.field_f) {
            if (0 >= this.field_Kb.length()) {
              this.field_Ob = 1;
            } else {
              this.field_S = this.field_Kb.toString();
              this.field_Ob = 2;
            }
          }
          if (DebouncedFieldValidator.field_f == 13) {
            this.field_Ob = 1;
          }
          return true;
        }
        discarded$4 = this.handleContactNameKey(-66);
        if (84 == DebouncedFieldValidator.field_f) {
          if (0 >= this.field_Kb.length()) {
            this.field_Ob = 1;
          } else {
            this.field_S = this.field_Kb.toString();
            this.field_Ob = 2;
          }
        }
        if (DebouncedFieldValidator.field_f == 13) {
          this.field_Ob = 1;
        }
        return true;
    }

    public static void clearStaticReferences(int param0) {
        if (param0 >= -58) {
          field_Hb = (AccountRequestState) null;
          field_Hb = null;
          field_Mb = null;
          field_Lb = null;
          return;
        }
        field_Hb = null;
        field_Mb = null;
        field_Lb = null;
    }

    final int pollContactNamePrompt(boolean param0, int param1) {
        StringBuilder discarded$0 = null;
        StringBuilder discarded$1 = null;
        StringBuilder discarded$2 = null;
        StringBuilder discarded$3 = null;
        int var4;
        var4 = Vertigo2.field_L ? 1 : 0;
        this.layoutWidgetInRaster(0, param0);
        if (param1 <= 69) {
          return -110;
        }
        if (!param0) {
          this.field_Jb.field_S = this.field_Kb.toString();
          return this.field_Ob;
        }
        while (true) {
          if (!NodeHashTableIterator.pollKeyEvent(false)) {
            this.field_Jb.field_S = this.field_Kb.toString();
            if (!param0) {
              return this.field_Ob;
            }
            if (MouseClickAndLobbyFrameState.field_c == 0) {
              return this.field_Ob;
            }
            if (this.field_tb != 0) {
              return this.field_Ob;
            }
            this.field_Ob = 1;
            return this.field_Ob;
          }
          if (DebouncedFieldValidator.field_f == 85 &&
            this.field_Kb.length() > 0) {
            VerticalGradientTextureFilter.resizeBuilderWithPadding(true, ' ', this.field_Kb.length() - 1, this.field_Kb);
          }
          if (ClientRuntimeState.canAppendAccountNameCharacter((CharSequence) ((Object) this.field_Kb), TextureOperator.field_r, (byte) 31)) {
            discarded$0 = this.field_Kb.append(TextureOperator.field_r);
          } else {
            if (0 == this.field_Kb.length() &&
              TextureOperator.field_r == 91) {
              discarded$1 = this.field_Kb.append(TextureOperator.field_r);
            } else {
              if (1 == this.field_Kb.length() &&
                35 == TextureOperator.field_r) {
                discarded$2 = this.field_Kb.append(TextureOperator.field_r);
              } else {
                if (93 == TextureOperator.field_r) {
                  discarded$3 = this.field_Kb.append(TextureOperator.field_r);
                }
              }
            }
          }
          if (DebouncedFieldValidator.field_f != 84) {
            if (DebouncedFieldValidator.field_f == 13) {
              return 1;
            }
            continue;
          }
          break;
        }
        if (this.field_Kb.length() <= 0) {
          return 1;
        }
        this.field_S = this.field_Kb.toString();
        return 2;
    }

    ContactNamePrompt(int param0, int param1, int param2, int param3, String param4, UiPanel param5, UiPanel param6, UiPanel param7) {
        super(0L, param5);
        RuntimeException stackIn_5_0 = null;
        StringBuilder stackIn_5_1 = null;
        String stackIn_6_2 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        StringBuilder stackIn_11_1 = null;
        String stackIn_12_2 = null;
        StringBuilder stackIn_14_1 = null;
        String stackIn_15_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var9_int = 0;
        RuntimeException var9 = null;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        this.field_Ob = 0;
        try {
          this.field_Nb = new UiPanel(0L, param6, param4);
          this.addChildWidget(this.field_Nb, 127);
          this.field_Jb = new UiPanel(0L, param7);
          this.field_Jb.field_A = 16764006;
          this.addChildWidget(this.field_Jb, 123);
          this.field_Jb.field_J = "|";
          this.field_Kb = new StringBuilder(12);
          var9_int = this.field_Nb.measurePreferredWidth(-21391);
          this.field_Nb.setBoundsAndResetScroll(80, var9_int, Archive.field_f, 3, 5);
          this.field_Jb.setBoundsAndResetScroll(81, var9_int, Archive.field_f, Archive.field_f + 3, 5);
          var10 = 5 + var9_int + 5;
          var11 = 3 + (3 + 2 * Archive.field_f);
          var12 = TickMarkSlider.fitPopupHorizontalPosition(var10, param2, param0, 1);
          var13 = SocialListPane.fitPopupVerticalPosition(param3, 0, var11, param1);
          this.setBoundsAndResetScroll(123, var10, var11, var13, var12);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var9 = decompiledCaughtException;
          stackIn_5_0 = var9;
          stackIn_5_1 = new StringBuilder().append("un.<init>(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_6_2 = "null";
          } else {
            stackIn_6_2 = "{...}";
          }
          stackIn_8_1 = ((StringBuilder) (Object) stackIn_5_1).append(stackIn_6_2).append(',');
          if (param5 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          stackIn_11_1 = ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',');
          if (param6 == null) {
            stackIn_12_2 = "null";
          } else {
            stackIn_12_2 = "{...}";
          }
          stackIn_14_1 = ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(',');
          if (param7 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_5_0), ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(')').toString());
        }
    }

    final static boolean handleContactNamePromptInput(byte param0) {
        if (param0 != -67) {
          ContactNamePrompt.handleContactNamePromptInput((byte) -87);
          if (PlayerNameAndMenuSupport.field_d == null) {
            return false;
          }
          if (PlayerNameAndMenuSupport.field_d.handleContactNameKey(1)) {
            return true;
          }
          return false;
        }
        if (PlayerNameAndMenuSupport.field_d == null) {
          return false;
        }
        if (PlayerNameAndMenuSupport.field_d.handleContactNameKey(1)) {
          return true;
        }
        return false;
    }

    final static UiPanel getCurrentRoomPlayerRows(byte param0) {
        int var1 = -13 / ((37 - param0) / 47);
        return TextHotspotBounds.getCurrentRoomPlayerRows(2);
    }

    static {
        field_Mb = new long[1000];
    }
}
