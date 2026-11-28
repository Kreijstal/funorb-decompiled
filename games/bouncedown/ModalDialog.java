/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class ModalDialog extends DequeWidgetContainer {
    static boolean field_z;
    static LoginHandshakeStage field_C;
    static byte[][][] field_B;
    private ModalDialogHost field_E;
    boolean field_D;
    private int field_A;

    private final int getTargetAlpha(int param0) {
        if (param0 == 0) {
          return this.field_D ? this != this.field_E.getTopOpenDialog(false) ? 0 : 256 : 0;
        }
        this.getFocusedChild((byte) 91);
        return this.field_D ? this != this.field_E.getTopOpenDialog(false) ? 0 : 256 : 0;
    }

    ModalDialog(ModalDialogHost param0, int param1, int param2) {
        super(ReflectionCheckQueue.field_a - param1 >> 1, -param2 + ArchiveLoadProgress.field_e >> 1, param1, param2, (WidgetRenderer) null);
        try {
          this.field_D = false;
          this.field_E = param0;
          this.field_A = 0;
        } catch (RuntimeException runtimeException) {
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) runtimeException), "ri.<init>(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ')');
        }
    }

    final static RgbSprite[] loadRgbSpriteFramesByName(String param0, ResourceArchive param1, boolean param2, String param3) {
        int var4_int = 0;
        RuntimeException var4 = null;
        int var5 = 0;
        RgbSprite[] stackIn_1_0 = null;
        RuntimeException stackIn_4_0 = null;
        StringBuilder stackIn_4_1 = null;
        String stackIn_5_2 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var4_int = param1.getGroupIdByName(param0, param2);
          var5 = param1.getFileIdByName(var4_int, param3, 125);
          stackIn_1_0 = SocialListLookup.loadRgbSprites(-69, var4_int, param1, var5);
          return stackIn_1_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_4_0 = var4;
          stackIn_4_1 = new StringBuilder().append("ri.DA(");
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
          stackIn_10_1 = ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) stackIn_4_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(')').toString());
        }
    }

    final UiWidget getFocusedChild(byte param0) {
        UiWidget var2 = super.getFocusedChild(param0);
        if (var2 != null) {
          return var2;
        }
        return (UiWidget) (this);
    }

    boolean snapDialogAnimation(byte param0) {
        if (param0 != -33) {
          this.field_E = (ModalDialogHost) null;
          this.field_A = this.getTargetAlpha(0);
          if (this.field_A != 0) {
            return false;
          }
          if (!this.field_D) {
            return true;
          }
          return false;
        }
        this.field_A = this.getTargetAlpha(0);
        if (this.field_A != 0) {
          return false;
        }
        if (!this.field_D) {
          return true;
        }
        return false;
    }

    final void drawWidget(int param0, int param1, int param2, int param3) {
        if (0 == this.field_A) {
          return;
        }
        if (this.field_A >= 256) {
          if (0 == param0) {
            this.drawDialogBackground(param1 + this.field_i, -104, this.field_r + param3);
            super.drawWidget(param0, param1, 105, param3);
            return;
          }
          return;
        }
        if (DualLinkNodeDeque.field_d == null) {
          DualLinkNodeDeque.field_d = new RgbSprite(this.field_k, this.field_m);
          QuickChatPhraseCache.setSpriteRasterTarget(DualLinkNodeDeque.field_d, 1);
          SoftwareRasterizer.clearRaster();
          this.drawDialogBackground(0, -11, 0);
          if (param2 >= 33) {
            super.drawWidget(param0, -param1 - this.field_i, 34, -param3 - this.field_r);
            LoginNameValue.restoreRasterTarget(-121);
            DualLinkNodeDeque.field_d.drawWithOpacity(param3 + this.field_r, this.field_i + param1, this.field_A);
            return;
          }
          this.field_D = true;
          super.drawWidget(param0, -param1 - this.field_i, 34, -param3 - this.field_r);
          LoginNameValue.restoreRasterTarget(-121);
          DualLinkNodeDeque.field_d.drawWithOpacity(param3 + this.field_r, this.field_i + param1, this.field_A);
          return;
        }
        if (DualLinkNodeDeque.field_d.field_s < this.field_k) {
          DualLinkNodeDeque.field_d = new RgbSprite(this.field_k, this.field_m);
          QuickChatPhraseCache.setSpriteRasterTarget(DualLinkNodeDeque.field_d, 1);
          SoftwareRasterizer.clearRaster();
          this.drawDialogBackground(0, -11, 0);
          if (param2 >= 33) {
            super.drawWidget(param0, -param1 - this.field_i, 34, -param3 - this.field_r);
            LoginNameValue.restoreRasterTarget(-121);
            DualLinkNodeDeque.field_d.drawWithOpacity(param3 + this.field_r, this.field_i + param1, this.field_A);
            return;
          }
          this.field_D = true;
          super.drawWidget(param0, -param1 - this.field_i, 34, -param3 - this.field_r);
          LoginNameValue.restoreRasterTarget(-121);
          DualLinkNodeDeque.field_d.drawWithOpacity(param3 + this.field_r, this.field_i + param1, this.field_A);
          return;
        }
        if (DualLinkNodeDeque.field_d.field_q < this.field_m) {
          DualLinkNodeDeque.field_d = new RgbSprite(this.field_k, this.field_m);
          QuickChatPhraseCache.setSpriteRasterTarget(DualLinkNodeDeque.field_d, 1);
          SoftwareRasterizer.clearRaster();
          this.drawDialogBackground(0, -11, 0);
          if (param2 >= 33) {
            super.drawWidget(param0, -param1 - this.field_i, 34, -param3 - this.field_r);
            LoginNameValue.restoreRasterTarget(-121);
            DualLinkNodeDeque.field_d.drawWithOpacity(param3 + this.field_r, this.field_i + param1, this.field_A);
            return;
          }
          this.field_D = true;
          super.drawWidget(param0, -param1 - this.field_i, 34, -param3 - this.field_r);
          LoginNameValue.restoreRasterTarget(-121);
          DualLinkNodeDeque.field_d.drawWithOpacity(param3 + this.field_r, this.field_i + param1, this.field_A);
          return;
        }
        QuickChatPhraseCache.setSpriteRasterTarget(DualLinkNodeDeque.field_d, 1);
        SoftwareRasterizer.clearRaster();
        this.drawDialogBackground(0, -11, 0);
        if (param2 >= 33) {
          super.drawWidget(param0, -param1 - this.field_i, 34, -param3 - this.field_r);
          LoginNameValue.restoreRasterTarget(-121);
          DualLinkNodeDeque.field_d.drawWithOpacity(param3 + this.field_r, this.field_i + param1, this.field_A);
          return;
        }
        this.field_D = true;
        super.drawWidget(param0, -param1 - this.field_i, 34, -param3 - this.field_r);
        LoginNameValue.restoreRasterTarget(-121);
        DualLinkNodeDeque.field_d.drawWithOpacity(param3 + this.field_r, this.field_i + param1, this.field_A);
    }

    public static void clearModalDialogResources(int param0) {
        field_B = (byte[][][]) null;
        if (param0 == -11673) {
          field_C = null;
          return;
        }
        String var2 = (String) null;
        ModalDialog.loadRgbSpriteFramesByName((String) null, (ResourceArchive) null, true, (String) null);
        field_C = null;
    }

    final void setCenteredSize(int param0, int param1, int param2) {
        if (param0 == -463076575) {
          this.setBounds(param2, 80, param1, -param1 + ReflectionCheckQueue.field_a >> 1, ArchiveLoadProgress.field_e - param2 >> 1);
          return;
        }
    }

    boolean advanceDialogAnimation(byte param0) {
        boolean stackIn_12_0 = false;
        boolean stackIn_25_0 = false;
        int var2;
        int var3;
        int var2Lifetime1;
        int var3Lifetime1;
        if (param0 != 21) {
          this.field_D = false;
          var2 = this.getTargetAlpha(0);
          var3 = var2 - this.field_A;
          if (var3 > 0) {
            this.field_A = this.field_A + (-1 + var3 + 8) / 8;
          }
          if (0 > var3) {
            this.field_A = this.field_A + (-15 + var3) / 16;
          }
          if (this.field_A != 0) {
            return false;
          }
          if (var2 != 0) {
            return false;
          }
          stackIn_25_0 = !(this.field_D);
          return stackIn_25_0;
        }
        var2Lifetime1 = this.getTargetAlpha(0);
        var3Lifetime1 = var2Lifetime1 - this.field_A;
        if (var3Lifetime1 > 0) {
          this.field_A = this.field_A + (-1 + var3Lifetime1 + 8) / 8;
        }
        if (0 > var3Lifetime1) {
          this.field_A = this.field_A + (-15 + var3Lifetime1) / 16;
        }
        stackIn_12_0 = (this.field_A == 0) && (var2Lifetime1 == 0) && (!this.field_D);
        return stackIn_12_0;
    }

    abstract void drawDialogBackground(int param0, int param1, int param2);

    static {
        field_C = new LoginHandshakeStage();
    }
}
