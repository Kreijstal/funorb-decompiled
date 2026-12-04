/*
 * Decompiled by CFR-JS 0.4.0.
 */
class DungeonModalDialog {
    static String field_e;
    boolean field_d;
    static String field_b;
    int field_j;
    IntrusiveDeque field_f;
    private NormalMappedSprite field_g;
    static String[] field_c;
    int field_k;
    int field_a;
    static DungeonImageButton field_h;
    int field_i;
    NormalMappedSprite field_l;

    private final void drawDialogAndChildren(boolean param0) {
        DungeonWidget var4 = null;
        int var3 = DungeonAssault.field_K;
        DungeonWidget var4Lifetime1;
        if (param0) {
          this.field_a = 126;
        } else {
          DungeonAssaultScreen.lightDialogBackground(this.field_g, this.field_k, this.field_j, this.field_a, this.field_i);
          this.field_g.draw(this.field_k, this.field_j);
          var4 = (DungeonWidget) (this.field_f.beginBackward(-24172));
          while (var4 != null) {
            var4.drawWidgetAtHorizontalOffset(0);
            var4 = (DungeonWidget) (this.field_f.nextBackward(4));
          }
          return;
        }
        DungeonAssaultScreen.lightDialogBackground(this.field_g, this.field_k, this.field_j, this.field_a, this.field_i);
        this.field_g.draw(this.field_k, this.field_j);
        var4Lifetime1 = (DungeonWidget) (this.field_f.beginBackward(-24172));
        while (var4Lifetime1 != null) {
          var4Lifetime1.drawWidgetAtHorizontalOffset(0);
          var4Lifetime1 = (DungeonWidget) (this.field_f.nextBackward(4));
        }
    }

    DungeonModalDialog(int param0, int param1, int param2, int param3) {
        this();
        this.setDialogBounds(param1, param2, param0, -23241, param3);
    }

    final void setDialogBounds(int param0, int param1, int param2, int param3, int param4) {
        this.field_i = param4;
        this.field_j = param0;
        this.field_a = param1;
        this.field_k = param2;
        this.buildDialogBackground((byte) 37);
        FullscreenStatusDialog.field_ib = new int[this.field_i * this.field_a];
        if (param3 == -23241) {
          this.field_g = new NormalMappedSprite(new RgbSprite(this.field_a, this.field_i), new RgbSprite(this.field_a, this.field_i));
          return;
        }
        this.processDialogPointerInput(true);
        this.field_g = new NormalMappedSprite(new RgbSprite(this.field_a, this.field_i), new RgbSprite(this.field_a, this.field_i));
    }

    void buildDialogBackground(byte param0) {
        int var3_int = 0;
        int[] var4 = null;
        RgbSprite var5 = null;
        int var6 = DungeonAssault.field_K;
        int[] var7 = new int[64];
        int[] var2 = var7;
        for (var3_int = 0; 64 > var3_int; var3_int++) {
          var7[var3_int] = ClientSoundAndTextSupport.bitwiseOr(-2147483648, 65793 * (24 + var3_int));
        }
        RgbSprite var3 = ProceduralTextureGenerator.buildNoiseTexture(this.field_a, this.field_i, var7, 16, 8, 0.125);
        if (param0 == 37) {
          var4 = ProceduralTextureGenerator.buildNoiseNormalMap(this.field_a, this.field_i, 0.125);
          var5 = new RgbSprite(0, 0);
          var5.field_v = this.field_i;
          var5.field_B = var4;
          var5.field_y = this.field_a;
          this.field_l = new NormalMappedSprite(var3, var5);
          NormalMappedRenderTargetStack.pushNormalMappedRenderTarget(this.field_l);
          SocialListConnectionState.drawUncappedVerticalFrameTrim(-101, 0, this.field_i, 0);
          SocialListConnectionState.drawUncappedVerticalFrameTrim(21, this.field_a - 8, this.field_i, 0);
          ByteStorage.drawHorizontalFrameStrip(8, (byte) -127, this.field_a - 16, 0, true);
          ByteStorage.drawHorizontalFrameStrip(8, (byte) 50, this.field_a - 16, this.field_i - 8, true);
          DungeonAssaultScreen.drawInsetPanelShadow(8, 8, -16 + this.field_a, this.field_i - 16, 224, 32, 7, 128);
          NormalMappedRenderTargetStack.restoreRenderTarget();
          return;
        }
    }

    void processDialogPointerInput(boolean param0) {
        WeightedLruCache.processWidgetPointerInput(this.field_f, true);
        if (param0) {
          field_c = (String[]) null;
        }
    }

    public static void clearModalDialogReferences(int param0) {
        field_b = null;
        field_c = null;
        field_e = null;
        field_h = null;
        if (param0 <= 42) {
          CharSequence var2 = (CharSequence) null;
          DungeonModalDialog.formatCanonicalDisplayName((CharSequence) null, (byte) 88);
        }
    }

    void disposeDialogWidgets(int param0) {
        DungeonWidget var4 = null;
        int var3 = DungeonAssault.field_K;
        DungeonWidget var4Lifetime1;
        if (param0 > -115) {
          this.field_i = -43;
        } else {
          var4 = (DungeonWidget) (this.field_f.beginBackward(-24172));
          while (var4 != null) {
            var4.detachWidget((byte) 30);
            var4 = (DungeonWidget) (this.field_f.nextBackward(4));
          }
          return;
        }
        var4Lifetime1 = (DungeonWidget) (this.field_f.beginBackward(-24172));
        while (var4Lifetime1 != null) {
          var4Lifetime1.detachWidget((byte) 30);
          var4Lifetime1 = (DungeonWidget) (this.field_f.nextBackward(4));
        }
    }

    DungeonModalDialog(int param0, int param1) {
        this();
        this.centerDialogInGameArea(param0, 0, param1);
    }

    void advanceDialogAnimation(byte param0) {
        int var2 = -121 % ((-34 - param0) / 57);
    }

    final void centerDialogInGameArea(int param0, int param1, int param2) {
        this.setDialogBounds(-param2 + 480 >> 1, param0, 640 - param0 >> 1, -23241, param2);
        if (param1 != 0) {
          this.drawDialog(-9);
        }
    }

    final void renderDialogBackgroundBuffer(byte param0) {
        DungeonWidget var2 = null;
        int var3 = DungeonAssault.field_K;
        DungeonWidget var2Lifetime1;
        NormalMappedRenderTargetStack.pushNormalMappedRenderTarget(this.field_g);
        if (param0 > -12) {
          this.field_g = (NormalMappedSprite) null;
        } else {
          this.field_l.drawOpaque(0, 0);
          var2 = (DungeonWidget) (this.field_f.beginBackward(-24172));
          while (var2 != null) {
            var2.drawWidgetBackground(-this.field_k, -this.field_j, (byte) -96);
            var2 = (DungeonWidget) (this.field_f.nextBackward(4));
          }
          NormalMappedRenderTargetStack.restoreRenderTarget();
          return;
        }
        this.field_l.drawOpaque(0, 0);
        var2Lifetime1 = (DungeonWidget) (this.field_f.beginBackward(-24172));
        while (var2Lifetime1 != null) {
          var2Lifetime1.drawWidgetBackground(-this.field_k, -this.field_j, (byte) -96);
          var2Lifetime1 = (DungeonWidget) (this.field_f.nextBackward(4));
        }
        NormalMappedRenderTargetStack.restoreRenderTarget();
    }

    void drawDialog(int param0) {
        int var2 = -91 / ((param0 - 41) / 63);
        this.drawDialogAndChildren(false);
    }

    void handleDialogKey(boolean param0) {
        if (param0) {
          this.field_g = (NormalMappedSprite) null;
        }
    }

    final static String formatCanonicalDisplayName(CharSequence param0, byte param1) {
        int var2_int = 0;
        RuntimeException var2 = null;
        String var3 = null;
        String stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var2_int = -121 % ((param1 - 36) / 62);
          var3 = BoundedRandomSupport.decodeBase37DisplayName(TextHotspotBounds.encodeBase37AccountName(param0, 2), -1);
          if (var3 == null) {
            var3 = "";
          }
          stackIn_3_0 = var3;
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_6_0 = var2;
          stackIn_6_1 = new StringBuilder().append("kl.BA(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param1).append(')').toString());
        }
    }

    public DungeonModalDialog() {
        this.field_f = new IntrusiveDeque();
        this.field_d = false;
    }

    static {
        field_e = "Renown gained: ";
        field_c = new String[]{"£3.20", "€4.25", "US$ 5.00", "Can$ 4.95", "Aus$ 6.50", "Krn 29.95", "", "Rp 160", "Rng 17.95", "NZ$ 7.95", "SG$ 6.95", "Krn 44.95", "R$ 7,00"};
        field_b = "Glamour";
    }
}
