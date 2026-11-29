/*
 * Decompiled by CFR-JS 0.4.0.
 */
class EditableTextField extends InteractiveWidget {
    static int field_N;
    private int field_O;
    static int[] field_I;
    private boolean field_U;
    static int field_M;
    private int field_R;
    private boolean field_S;
    private int field_Q;
    private long field_T;
    private int field_K;
    static ModalDialogHost field_J;
    static int field_P;
    private long field_V;

    final static void drawStartupLogoAnimation(int param0, int param1, int param2) {
        int var3;
        int var4;
        int var5;
        int var6;
        int var7;
        int var8;
        int var6Lifetime1;
        int var7Lifetime1;
        var8 = SolKnight.field_L ? 1 : 0;
        if (BufferedSocket.field_h < 0) {
          return;
        }
        var3 = -135 + param1;
        var4 = param0 - 35;
        if (param2 < 15) {
          EditableTextField.showActiveAccountOverlay((byte) -22);
        }
        var5 = 256;
        if (75 > BufferedSocket.field_h) {
          var5 = (BufferedSocket.field_h << 8) / 75;
        }
        if (BufferedSocket.field_h > 200) {
          var5 = (250 - BufferedSocket.field_h << 8) / 50;
        }
        AgeValidator.pushRasterTargetForSprite(-118, ActionLinkButton.field_J);
        RasterProjectionTables.syncRasterClip();
        SoftwareRasterizer.clearRaster();
        MidiNoteMask.drawLogoMeshes(95);
        if (256 > var5) {
          SoftwareRasterizer.fillRectangleAlpha(0, 0, SoftwareRasterizer.field_a, SoftwareRasterizer.field_d, 0, -var5 + 256);
        }
        MidiPcmStream.popRasterState(4096);
        if (BufferedSocket.field_h < 150) {
          ActionLinkButton.field_J.drawHalfSize(var3, var4);
        } else {
          IntrusiveNode.field_e.drawWithOpacity(15 + var3, var4 + 10, var5);
        }
        var6 = BufferedSocket.field_h - 125;
        if (0 < var6 &&
          var6 < 50) {
          if (var6 < 20) {
            var7 = var6 * 256 / 20;
            ActionLinkButton.field_I.drawAdditive(var3, var4, var7);
          } else {
            if (30 <= var6) {
              var7 = (-(256 * var6) + 12800) / 20;
              ActionLinkButton.field_I.drawAdditive(var3, var4, var7);
            } else {
              ActionLinkButton.field_I.drawAdditive(var3, var4, 256);
            }
          }
        }
        var6Lifetime1 = -140 + BufferedSocket.field_h;
        if (var6Lifetime1 > 0) {
          var7Lifetime1 = 256;
          if (var6Lifetime1 < 20) {
            var7Lifetime1 = 256 * var6Lifetime1 / 20;
          }
          StatefulWidgetTheme.field_p.drawWithOpacity(var3 + 15, var4 + 10, var5 * var7Lifetime1 >> 8);
        }
    }

    final void drawWidget(int param0, int param1, int param2, int param3) {
        long var6;
        TextWidgetRenderer var8;
        long var6Lifetime1;
        if (null == this.field_w) {
          if (param3 == 0) {
            return;
          }
          this.field_U = false;
          return;
        }
        if (0 != param1) {
          if (param3 == 0) {
            return;
          }
          this.field_U = false;
          return;
        }
        this.field_w.paintWidget((byte) 126, param0, this.field_B, param2, (UiWidget) (this));
        if (!(this.field_w instanceof TextWidgetRenderer)) {
          if (param3 == 0) {
            return;
          }
          this.field_U = false;
          return;
        }
        var8 = (TextWidgetRenderer) ((Object) this.field_w);
        if (this.field_O == this.field_K) {
          var6 = ClientClockAndMusicLoadingText.correctedCurrentTimeMillis(param3 + 1);
          if (500L > (-this.field_V + var6) % 1000L) {
            var8.paintCaret(this.field_K, param0, 1, (UiWidget) (this), param2);
          }
          if (param3 == 0) {
            return;
          }
          this.field_U = false;
          return;
        }
        var8.paintSelection(this.field_O, (UiWidget) (this), this.field_K, 114, param0, param2);
        var6Lifetime1 = ClientClockAndMusicLoadingText.correctedCurrentTimeMillis(param3 + 1);
        if (500L > (-this.field_V + var6Lifetime1) % 1000L) {
          var8.paintCaret(this.field_K, param0, 1, (UiWidget) (this), param2);
        }
        if (param3 == 0) {
          return;
        }
        this.field_U = false;
        return;
    }

    void notifyTextChanged(int param0) {
        int var2 = -18 % ((param0 + 67) / 44);
        if (!(this.field_n instanceof TextFieldListener)) {
          return;
        }
        ((TextFieldListener) (this.field_n)).onTextChanged(this, (byte) -79);
    }

    final void setText(int param0, boolean param1, String param2) {
        int dupTemp$1 = 0;
        int var4_int = 0;
        int var5 = 0;
        RuntimeException stackIn_12_0 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var4 = null;
        try {
          if (param2 == null) {
            param2 = "";
          }
          var4_int = 60 / ((param0 + 30) / 60);
          this.field_i = param2;
          var5 = param2.length();
          if (this.field_Q != -1 &&
            var5 > this.field_Q) {
            this.field_i = this.field_i.substring(0, this.field_Q);
          }
          dupTemp$1 = this.field_i.length();
          this.field_O = dupTemp$1;
          this.field_K = dupTemp$1;
          if (!param1) {
            this.notifyTextChanged(30);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_12_0 = var4;
          stackIn_12_1 = new StringBuilder().append("vg.G(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw MusicPatch.wrapClientException((Throwable) ((Object) stackIn_12_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(')').toString());
        }
    }

    private final String getSelectedText(int param0) {
        int var2 = this.field_K > this.field_O ? this.field_O : this.field_K;
        int var3 = this.field_K <= this.field_O ? this.field_O : this.field_K;
        if (param0 == -33) {
          return this.field_i.substring(var2, var3);
        }
        return (String) null;
    }

    final void clearText(int param0) {
        this.field_K = 0;
        this.field_O = 0;
        this.field_i = "";
        if (param0 < -79) {
          this.notifyTextChanged(-124);
          return;
        }
        this.notifyTextChanged(-49);
        this.notifyTextChanged(-124);
    }

    private final int findPreviousWordBoundary(int param0) {
        int var2;
        int var3;
        int var2Lifetime1;
        var3 = SolKnight.field_L ? 1 : 0;
        if (param0 >= 110) {
          if (this.field_K == 0) {
            return this.field_K;
          }
          for (var2 = this.field_K - 1; var2 > 0; var2--) {
            if (this.field_i.charAt(-1 + var2) == 32) {
              return var2;
            }
          }
          return var2;
        }
        this.notifyTextChanged(14);
        if (this.field_K == 0) {
          return this.field_K;
        }
        for (var2Lifetime1 = this.field_K - 1; var2Lifetime1 > 0; var2Lifetime1--) {
          if (this.field_i.charAt(-1 + var2Lifetime1) == 32) {
            return var2Lifetime1;
          }
        }
        return var2Lifetime1;
    }

    private final void submitText(boolean param0) {
        if (!param0) {
          field_N = -95;
          if (this.field_n instanceof TextFieldListener) {
            ((TextFieldListener) (this.field_n)).onTextSubmitted(this, true);
            return;
          }
          return;
        }
        if (!(this.field_n instanceof TextFieldListener)) {
          return;
        }
        ((TextFieldListener) (this.field_n)).onTextSubmitted(this, true);
    }

    private final void copySelection(int param0) {
        String var2 = this.getSelectedText(-33);
        if (!(param0 <= ~var2.length())) {
          java.awt.Toolkit.getDefaultToolkit().getSystemClipboard().setContents((java.awt.datatransfer.Transferable) ((Object) new java.awt.datatransfer.StringSelection(this.getSelectedText(-33))), (java.awt.datatransfer.ClipboardOwner) null);
        }
    }

    void updatePointer(int param0, int param1, int param2, UiWidget param3) {
        TextWidgetRenderer var5 = null;
        int var6 = 0;
        super.updatePointer(param0, param1 + 0, param2, param3);
        if (param1 != 18874) {
          return;
        }
        try {
          this.scrollCaretIntoView((byte) -119);
          if (1 == this.field_u) {
            if (this.field_w instanceof TextWidgetRenderer) {
              var5 = (TextWidgetRenderer) ((Object) this.field_w);
              var6 = var5.findTextOffsetAtScreenPosition((UiWidget) (this), 0, PacketBuffer.field_j, BufferedSocket.field_m, param2, param0);
              if (-1 != var6) {
                if (this.field_U &&
                  var6 < this.field_R &&
                  var6 > this.field_O) {
                  var6 = this.field_R;
                }
                this.field_K = var6;
              }
            }
            this.field_V = ClientClockAndMusicLoadingText.correctedCurrentTimeMillis(param1 ^ 18875);
          }
        } catch (RuntimeException runtimeException) {
          throw MusicPatch.wrapClientException((Throwable) ((Object) runtimeException), "vg.JA(" + param0 + ',' + param1 + ',' + param2 + ',' + (param3 != null ? "{...}" : "null") + ')');
        }
    }

    final static void showActiveAccountOverlay(byte param0) {
        if (!RandomAccessCacheFile.isAccountFlowActive((byte) -107)) {
          return;
        }
        if (param0 <= 1) {
          return;
        }
        MenuAndCacheResources.showGameOverlay(false, true, 4);
    }

    private final void scrollCaretIntoView(byte param0) {
        TextLayout var3;
        int var4;
        int var5;
        int var6;
        int var7;
        int var8;
        int var9;
        TextWidgetRenderer var10;
        var9 = SolKnight.field_L ? 1 : 0;
        if (!this.field_S) {
          this.field_q = 0;
          this.field_k = 0;
          return;
        }
        if (!(this.field_w instanceof TextWidgetRenderer)) {
          return;
        }
        var10 = (TextWidgetRenderer) ((Object) this.field_w);
        var3 = var10.getTextLayout(-21480, (UiWidget) (this));
        var6 = -33 % ((-72 - param0) / 42);
        var4 = var3.getMaxLineRightX(62);
        var5 = var10.getTextAreaWidth(265, (UiWidget) (this));
        var7 = var10.getFontLineHeight(3) >> 1;
        if (-var7 + var5 > var4) {
          this.field_q = 0;
          this.field_k = 0;
          return;
        }
        var8 = this.field_k + var3.getXForTextOffset(0, this.field_K);
        if (-var7 + var5 < var8) {
          this.field_k = this.field_k - (var8 + var7 - var5);
        } else {
          if (var7 > var8) {
            this.field_k = var7 - var8 + this.field_k;
          }
        }
        if (this.field_k > 0) {
          this.field_k = 0;
          return;
        }
        if (this.field_k >= -var5 + var7) {
          return;
        }
        this.field_k = var7 - var5;
        return;
    }

    final boolean handleKey(char param0, byte param1, int param2, UiWidget param3) {
        int dupTemp$0 = 0;
        int stackIn_33_1 = 0;
        int stackIn_61_1 = 0;
        RuntimeException stackIn_78_0 = null;
        StringBuilder stackIn_78_1 = null;
        String stackIn_79_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var5_int = 0;
        RuntimeException var5 = null;
        try {
          this.field_V = ClientClockAndMusicLoadingText.correctedCurrentTimeMillis(1);
          if (60 == param0) {
            return false;
          }
          if (param0 == 62) {
            return false;
          }
          if (param0 >= 32 &&
            param0 <= 126) {
            if (this.field_O != this.field_K) {
              this.deleteSelection(11002);
            }
            if (-1 == this.field_Q ||
              !(this.field_i.length() >= this.field_Q)) {
              if (this.field_K >= this.field_i.length()) {
                this.field_i = this.field_i + param0;
                dupTemp$0 = this.field_i.length();
                this.field_K = dupTemp$0;
                this.field_O = dupTemp$0;
              } else {
                this.field_i = this.field_i.substring(0, this.field_K) + param0 + this.field_i.substring(this.field_K, this.field_i.length());
                this.field_K = this.field_K + 1;
                this.field_O = this.field_K;
              }
              this.notifyTextChanged(111);
            }
            return true;
          }
          if (85 != param2) {
            if (param2 != 101) {
              if (param2 == 13) {
                this.clearText(-115);
                return true;
              }
              if (param2 == 96) {
                if (0 < this.field_K) {
                  if (!GameAssetsAndFrameTimerState.field_d[82]) {
                    stackIn_61_1 = this.field_K - 1;
                  } else {
                    stackIn_61_1 = this.findPreviousWordBoundary(117);
                  }
                  this.moveCaret(stackIn_61_1, -6331);
                  return true;
                }
              } else {
                if (param2 != 97) {
                  if (param2 == 102) {
                    this.moveCaret(0, -6331);
                    return true;
                  }
                  if (103 == param2) {
                    this.moveCaret(this.field_i.length(), -6331);
                    return true;
                  }
                  if (param2 == 84) {
                    this.submitText(true);
                    return true;
                  }
                  if (GameAssetsAndFrameTimerState.field_d[82] &&
                    param2 == 65) {
                    this.cutSelection(108);
                    return true;
                  }
                  if (GameAssetsAndFrameTimerState.field_d[82] &&
                    param2 == 66) {
                    this.copySelection(-1);
                    return true;
                  }
                  if (GameAssetsAndFrameTimerState.field_d[82] &&
                    param2 == 67) {
                    this.pasteClipboardText((byte) -78);
                    return true;
                  }
                } else {
                  if (this.field_K < this.field_i.length()) {
                    if (!GameAssetsAndFrameTimerState.field_d[82]) {
                      stackIn_33_1 = 1 + this.field_K;
                    } else {
                      stackIn_33_1 = this.findNextWordBoundary(11365);
                    }
                    this.moveCaret(stackIn_33_1, -6331);
                    return true;
                  }
                }
              }
            } else {
              if (this.field_K != this.field_O) {
                this.deleteSelection(11002);
                return true;
              }
              if (this.field_K < this.field_i.length()) {
                this.field_O = this.field_K + 1;
                this.deleteSelection(11002);
                return true;
              }
            }
          } else {
            if (this.field_O != this.field_K) {
              this.deleteSelection(11002);
              return true;
            }
            if (0 < this.field_K) {
              this.field_O = this.field_K - 1;
              this.deleteSelection(11002);
              return true;
            }
          }
          var5_int = -50 % ((31 - param1) / 56);
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_78_0 = var5;
          stackIn_78_1 = new StringBuilder().append("vg.C(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_79_2 = "null";
          } else {
            stackIn_79_2 = "{...}";
          }
          throw MusicPatch.wrapClientException((Throwable) ((Object) stackIn_78_0), ((StringBuilder) (Object) stackIn_78_1).append(stackIn_79_2).append(')').toString());
        }
    }

    public static void releaseDeclaredStaticReferences(int param0) {
        field_I = null;
        if (param0 <= 96) {
          return;
        }
        field_J = null;
    }

    private final void deleteSelection(int param0) {
        int var2 = 0;
        int var3 = 0;
        if (this.field_O != this.field_K) {
          var2 = this.field_K > this.field_O ? this.field_O : this.field_K;
          var3 = this.field_O >= this.field_K ? this.field_O : this.field_K;
          this.field_O = var2;
          this.field_K = var2;
          this.field_i = this.field_i.substring(0, var2) + this.field_i.substring(var3, this.field_i.length());
          this.notifyTextChanged(-125);
        }
        if (param0 == 11002) {
          return;
        }
        this.moveCaret(-118, 85);
    }

    private final void insertTextAtCaret(int param0, String param1) {
        int var3_int = 0;
        RuntimeException stackIn_12_0 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3 = null;
        int var3_intLifetime1;
        try {
          if (this.field_Q != -1) {
            var3_int = this.field_Q - this.field_i.length();
            if (0 <= var3_int) {
              return;
            }
            param1 = param1.substring(0, var3_int);
          }
          if (this.field_K != this.field_i.length()) {
            this.field_i = this.field_i.substring(0, this.field_K) + param1 + this.field_i.substring(this.field_K, this.field_i.length());
          } else {
            this.field_i = this.field_i + param1;
          }
          var3_intLifetime1 = 81 / ((param0 + 40) / 63);
          this.field_K = this.field_K + param1.length();
          this.field_O = this.field_K;
          this.notifyTextChanged(-114);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_12_0 = var3;
          stackIn_12_1 = new StringBuilder().append("vg.L(").append(param0).append(',');
          if (param1 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw MusicPatch.wrapClientException((Throwable) ((Object) stackIn_12_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(')').toString());
        }
    }

    final static void writeGameDataRequest(int param0, ComboAndFullscreenStatusState param1, int param2) {
        BitPacketBuffer var5 = OutgoingPacketAndAccountPromptState.field_c;
        BitPacketBuffer var3 = var5;
        var5.writeCipheredByte(param0, -2147483648);
        var5.position = var5.position + 1;
        int var4 = var5.position;
        var5.writeByte(-104, 1);
        if (null != param1.field_k) {
          var5.writeByte(-126, param1.field_k.length);
          var5.writeBytes(8, param1.field_k.length, param1.field_k, 0);
        } else {
          var5.writeByte(126, 0);
        }
        var5.appendCrc32(true, var4);
        var5.position = var5.position - 4;
        if (param2 < 113) {
          return;
        }
        try {
          param1.field_i = var5.readInt(true);
          var5.backpatchByteLength(1, -var4 + var5.position);
        } catch (RuntimeException runtimeException) {
          throw MusicPatch.wrapClientException((Throwable) ((Object) runtimeException), "vg.R(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ')');
        }
    }

    EditableTextField(String param0, WidgetEventListener param1, int param2) {
        super(param0, param1);
        this.field_R = -1;
        this.field_U = false;
        this.field_T = 0L;
        try {
          this.field_Q = param2;
          this.field_w = IndexedSpriteState.field_f.field_h;
          this.setText(-90, true, param0);
          this.field_S = true;
          this.field_V = ClientClockAndMusicLoadingText.correctedCurrentTimeMillis(1);
        } catch (RuntimeException runtimeException) {
          throw MusicPatch.wrapClientException((Throwable) ((Object) runtimeException), "vg.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ')');
        }
    }

    final boolean pointerPressed(int param0, int param1, boolean param2, int param3, int param4, int param5, UiWidget param6) {
        int stackIn_7_1 = 0;
        boolean stackIn_10_1 = false;
        RuntimeException stackIn_22_0 = null;
        StringBuilder stackIn_22_1 = null;
        String stackIn_23_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var8_int = 0;
        long var8_long = 0L;
        RuntimeException var8 = null;
        try {
          if (!super.pointerPressed(param0, param1, param2, param3, param4, param5, param6)) {
            return false;
          }
          if (!(this.field_w instanceof TextWidgetRenderer)) {
            return false;
          }
          var8_int = ((TextWidgetRenderer) ((Object) this.field_w)).findTextOffsetAtScreenPosition((UiWidget) (this), 0, PacketBuffer.field_j, BufferedSocket.field_m, param5, param1);
          if (-1 != var8_int) {
            stackIn_7_1 = var8_int;
          } else {
            stackIn_7_1 = 0;
          }
          this.moveCaret(stackIn_7_1, -6331);
          var8_long = ClientClockAndMusicLoadingText.correctedCurrentTimeMillis(1);
          stackIn_10_1 = !(-this.field_T + var8_long >= 250L);
          this.field_U = stackIn_10_1;
          if (this.field_U) {
            this.field_O = this.findPreviousWordBoundary(126);
            this.field_K = this.findNextWordBoundary(11365);
            if (this.field_K > 0 &&
              this.field_i.charAt(this.field_K - 1) == 32) {
              this.field_K = this.field_K - 1;
            }
            this.field_R = this.field_K;
          }
          this.field_T = var8_long;
          return true;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var8 = decompiledCaughtException;
          stackIn_22_0 = var8;
          stackIn_22_1 = new StringBuilder().append("vg.S(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(',');
          if (param6 == null) {
            stackIn_23_2 = "null";
          } else {
            stackIn_23_2 = "{...}";
          }
          throw MusicPatch.wrapClientException((Throwable) ((Object) stackIn_22_0), ((StringBuilder) (Object) stackIn_22_1).append(stackIn_23_2).append(')').toString());
        }
    }

    private final void cutSelection(int param0) {
        this.copySelection(-1);
        int var2 = 123 % ((50 - param0) / 42);
        this.deleteSelection(11002);
    }

    private final void moveCaret(int param0, int param1) {
        this.field_K = param0;
        if (!GameAssetsAndFrameTimerState.field_d[81]) {
          this.field_O = this.field_K;
          if (param1 != -6331) {
            this.submitText(false);
            return;
          }
          return;
        }
        if (param1 == -6331) {
          return;
        }
        this.submitText(false);
    }

    private final void pasteClipboardText(byte param0) {
        try {
          Throwable decompiledCaughtException = null;
          String var2 = null;
          Exception var2_ref = null;
          try {
            var2 = (String) (java.awt.Toolkit.getDefaultToolkit().getSystemClipboard().getContents((Object) null).getTransferData(java.awt.datatransfer.DataFlavor.stringFlavor));
            if (param0 != -78) {
              return;
            }
            this.deleteSelection(11002);
            this.insertTextAtCaret(-107, var2);
          } catch (java.lang.Exception decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var2_ref = (Exception) (Object) decompiledCaughtException;
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    private final int findNextWordBoundary(int param0) {
        int var2;
        int var3;
        int var4;
        int var2Lifetime1;
        int var3Lifetime1;
        var4 = SolKnight.field_L ? 1 : 0;
        if (param0 == 11365) {
          var2 = this.field_i.length();
          if (this.field_K == var2) {
            return this.field_K;
          }
          for (var3 = this.field_K + 1; var2 > var3; var3++) {
            if (this.field_i.charAt(-1 + var3) == 32) {
              return var3;
            }
          }
          return var3;
        }
        field_I = (int[]) null;
        var2Lifetime1 = this.field_i.length();
        if (this.field_K == var2Lifetime1) {
          return this.field_K;
        }
        for (var3Lifetime1 = this.field_K + 1; var2Lifetime1 > var3Lifetime1; var3Lifetime1++) {
          if (this.field_i.charAt(-1 + var3Lifetime1) == 32) {
            return var3Lifetime1;
          }
        }
        return var3Lifetime1;
    }

    static {
        field_M = 200;
    }
}
