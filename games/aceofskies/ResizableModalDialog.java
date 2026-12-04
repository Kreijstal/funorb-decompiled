/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class ResizableModalDialog extends ModalDialog {
    private int field_B;
    private int field_H;
    private int field_I;
    static TextureCoordinateGenerationMode field_A;
    private int field_E;
    static String field_C;
    private int field_G;
    private int field_D;
    static Sprite[] field_F;

    void drawDialogBackground(boolean param0, int param1, int param2) {
        int var16 = AceOfSkies.obfuscationControl ? 1 : 0;
        SoftwareRasterizer.fillRectangleVerticalGradient(param1 + 6, param2 + 35, -12 + this.field_q, this.field_n - 40, 2105376, 0);
        int var4 = 35;
        int var5 = 211;
        int var6 = 194;
        if (param0) {
          return;
        }
        int var7 = 0;
        int var8 = param2;
        while (var4 > var7) {
          if (SoftwareRasterizer.clipTop <= var8 &&
            var8 < SoftwareRasterizer.clipBottom) {
            int var9 = var5 + (var6 - var5) * var7 / var4;
            int var10 = 0;
            int var11 = this.field_q;
            if (var7 <= 20) {
              while (var10 <= 20) {
                int var12 = (-var10 + 20) * (20 - var10) + (20 - var7) * (20 - var7);
                if (var12 <= 462) {
                  if (var12 < 420) {
                    break;
                  }
                  int var13 = (462 - var12) * var9 / 42;
                  var13 = var13 | (var13 << 8 | var13 << 16);
                  SoftwareRasterizer.framebuffer[var10 + param1 + var8 * SoftwareRasterizer.stride] = var13;
                }
                var10++;
              }
            }
            if (var7 <= 20) {
              int var12Lifetime1 = var11;
              var11 -= 21;
              for (int var13Lifetime1 = 0; var13Lifetime1 <= 20; var13Lifetime1++) {
                int var14 = var13Lifetime1 * var13Lifetime1 + (20 - var7) * (20 - var7);
                if (var14 <= 462) {
                  if (var14 < 420) {
                    var12Lifetime1 = 1 + var11;
                  } else {
                    int var15 = (462 - var14) * var9 / 42;
                    var15 = var15 | (var15 << 16 | var15 << 8);
                    SoftwareRasterizer.framebuffer[var8 * SoftwareRasterizer.stride + param1 + var11] = var15;
                  }
                  var11++;
                  continue;
                }
                break;
              }
              var11 = var12Lifetime1;
            }
            var9 = var9 | (var9 << 8 | var9 << 16);
            SoftwareRasterizer.drawHorizontalLine(param1 + var10, var8, -var10 + var11, var9);
          }
          var8++;
          var7++;
        }
        int var5Lifetime1 = 194;
        int var6Lifetime1 = 169;
        int var4Lifetime1 = 22;
        int var7Lifetime1 = 0;
        int var8Lifetime1 = 35 + param2;
        while (var7Lifetime1 < var4Lifetime1) {
          int var9Lifetime1 = (var6Lifetime1 - var5Lifetime1) * var7Lifetime1 / var4Lifetime1 + var5Lifetime1;
          var9Lifetime1 = var9Lifetime1 | (var9Lifetime1 << 8 | var9Lifetime1 << 16);
          SoftwareRasterizer.drawHorizontalLine(param1, var8Lifetime1, 6, var9Lifetime1);
          SoftwareRasterizer.drawHorizontalLine(this.field_q + param1 - 6, var8Lifetime1, 6, var9Lifetime1);
          var8Lifetime1++;
          var7Lifetime1++;
        }
        TaggedUiOptionAndLogoState.field_b.draw(-90 + (param1 + this.field_q), param2 + 10);
        HardwareUnlitEffect.drawTiledHorizontalStrip(ArchiveProvider.field_c, param1 + 5, (byte) -121, 35 + param2, this.field_q - 10);
        HardwareUnlitEffect.drawTiledHorizontalStrip(HighscoreQuery.field_k, param1, (byte) -114, this.field_n + param2 - 22, this.field_q);
        int var4Lifetime2 = this.field_n - 79;
        int var6Lifetime2 = 127;
        int var5Lifetime2 = 169;
        int var7Lifetime2 = 0;
        int var8Lifetime2 = param2 + 57;
        while (var4Lifetime2 > var7Lifetime2) {
          int var9Lifetime2 = var7Lifetime2 * (var6Lifetime2 - var5Lifetime2) / var4Lifetime2 + var5Lifetime2;
          var9Lifetime2 = var9Lifetime2 | (var9Lifetime2 << 8 | var9Lifetime2 << 16);
          SoftwareRasterizer.drawHorizontalLine(param1, var8Lifetime2, 6, var9Lifetime2);
          SoftwareRasterizer.drawHorizontalLine(-6 + this.field_q + param1, var8Lifetime2, 6, var9Lifetime2);
          var8Lifetime2++;
          var7Lifetime2++;
        }
        return;
    }

    final void resizeDialog(int param0, int param1, int param2, int param3) {
        if (param3 <= 0) {
          this.setCenteredSize(param2, (byte) 29, param1);
          return;
        }
        this.field_G = this.field_n;
        this.field_H = param1;
        this.field_D = 0;
        this.field_E = this.field_q;
        int var5 = 28 / ((param0 - 21) / 32);
        this.field_I = param3;
        this.field_B = param2;
    }

    void finishResize(byte param0) {
        if (this.field_I <= 0) {
          return;
        }
        this.setCenteredSize(this.field_B, (byte) 29, this.field_H);
        this.field_I = 0;
        this.resizeCompleted((byte) -89);
        if (param0 < 26) {
          this.finishResize((byte) 41);
        }
    }

    boolean snapDialogAnimation(int param0) {
        int var2 = -13 % ((param0 - 20) / 62);
        this.finishResize((byte) 36);
        return super.snapDialogAnimation(112);
    }

    final static void updateSampleVolumeAndPitch(int param0, boolean param1, SoundPlayback param2, int param3) {
        if (param2 == null) {
          return;
        }
        try {
          param2.setPlaybackSampleStepMagnitude(-2580, param0);
          param2.setPlaybackVolume(-128, param3);
          if (param1) {
            SoundPlayback var5 = (SoundPlayback) null;
            ResizableModalDialog.updateSampleVolumeAndPitch(53, false, (SoundPlayback) null, -102);
          }
        } catch (RuntimeException runtimeException) {
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "rg.MA(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ',' + param3 + ')');
        }
    }

    public static void clearStaticReferences(boolean param0) {
        if (!param0) {
          field_A = (TextureCoordinateGenerationMode) null;
        }
        field_F = null;
        field_A = null;
        field_C = null;
    }

    void resizeCompleted(byte param0) {
        if (param0 > -28) {
          ResizableModalDialog.clearStaticReferences(true);
        }
    }

    boolean advanceDialogAnimation(int param0) {
        if (param0 != 11) {
          this.resizeDialog(1, 39, 77, -45);
        }
        if (this.field_I <= 0) {
        } else {
          int var2 = this.field_B;
          int var3 = this.field_H;
          int fieldTemp$0 = this.field_D + 1;
          this.field_D = this.field_D + 1;
          if (fieldTemp$0 >= this.field_I) {
            this.field_I = 0;
            this.resizeCompleted((byte) -85);
          } else {
            int var4 = (2 * this.field_I - this.field_D) * this.field_D;
            int var5 = this.field_I * this.field_I;
            var2 = var4 * (-this.field_E + this.field_B) / var5 + this.field_E;
            var3 = (-this.field_G + this.field_H) * var4 / var5 + this.field_G;
          }
          this.setCenteredSize(var2, (byte) 29, var3);
        }
        return super.advanceDialogAnimation(param0 + 0);
    }

    ResizableModalDialog(ModalDialogHost param0, int param1, int param2) {
        super(param0, param1, param2);
        this.field_I = 0;
        this.field_D = 0;
    }

    static {
        field_C = "menu_select";
        field_A = new TextureCoordinateGenerationMode();
    }
}
