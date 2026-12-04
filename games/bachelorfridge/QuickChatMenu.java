/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class QuickChatMenu extends UiComponent {
    private QuickChatMenu field_Eb;
    static IndexedSprite field_wb;
    private int field_Ib;
    private int[] field_yb;
    private int field_Ab;
    private QuickChatMenu[] field_Hb;
    private int field_Bb;
    private LobbyOptionWidget[] field_vb;
    private char[] field_Db;
    private int field_Gb;
    private int field_xb;
    private int field_Fb;
    private int field_Cb;
    private int field_zb;

    public static void releaseStatics(int param0) {
        field_wb = null;
        if (param0 != 20038) {
          field_wb = (IndexedSprite) null;
        }
    }

    final int getOpenMenuWidth(boolean param0) {
        if (param0) {
          this.field_Db = (char[]) null;
        }
        return this.field_Fb + (this.field_Eb != null ? this.field_Eb.getOpenMenuWidth(param0) : 0);
    }

    final void layoutQuickChatMenu(byte param0, int param1, int param2, int param3, int param4, int param5) {
        int var7;
        int var8;
        int var9;
        int var7Lifetime1;
        var9 = BachelorFridge.field_y;
        if (param0 >= -91) {
          QuickChatMenu.releaseStatics(-20);
        }
        this.field_Fb = 2 * param4 + this.field_Gb;
        this.setBounds(this.field_Ib, 31407, this.field_Fb, param3, param2 - this.field_Ib);
        if (param1 != this.field_zb) {
          this.field_zb = param1;
          this.positionAnimatedMenuRows(this.field_Bb, false);
        }
        for (var7 = 0; this.field_Cb > var7; var7++) {
          this.field_vb[var7].layoutOptionRow(this.field_Fb, param4, this.field_Ab, 0, param5, (byte) -88, this.field_vb[var7].field_rb);
        }
        if (-1 != this.field_xb &&
          this.field_Hb[this.field_xb] != null) {
          var7Lifetime1 = this.field_Hb[this.field_xb].field_Cb;
          for (var8 = (this.field_xb + var7Lifetime1) * this.field_Ab + this.field_rb; var8 > param2; var8 = var8 - this.field_Ab) {
          }
          this.field_Hb[this.field_xb].layoutQuickChatMenu((byte) -97, this.field_vb[this.field_xb].field_M, var8, this.field_Fb + param3, param4, param5);
        }
    }

    private final void activateQuickChatEntry(int param0, int param1, int param2, boolean param3) {
        int var5;
        int var6;
        int var7;
        String var8;
        var7 = BachelorFridge.field_y;
        if (!param3) {
          this.updateQuickChatMenu(-125, -33, -91);
        }
        if (this.field_xb == param1) {
          this.closeQuickChatSubmenus((byte) -128);
          this.positionAnimatedMenuRows(0, false);
        } else {
          if (this.field_Hb[param1] == null) {
            if (this.field_yb[param1] == -1) {
              IntrusiveNodeHashTable.openQuickChatHelpOverlay(121);
              OhNoAnimation.closeQuickChatMenu(-26);
            } else {
              var5 = 32768 | this.field_yb[param1];
              var6 = ChatComposerState.field_d;
              if (0 == var6 &&
                null != SnowAnimation.field_w) {
                var6 = 1;
              }
              if (AccountRequestState.getChatFilterForChannel(var6, 26291) == 2) {
                HomingMissileEvent.updateChatFilterSetting(113, var6, param0, 1);
              }
              var8 = (String) null;
              PetAttackSpecial.writeChatMessageRequest(var5, ChatComposerState.field_d, 110, (String) null, AlternateUsernameCredentials.field_k, param2);
              TemporaryTileEffectAndLobbyState.recordPendingQuickChatSelection(IntrusiveDeque.field_a, (byte) -47, ChatComposerState.field_d, var5, AlternateUsernameCredentials.field_k);
              OhNoAnimation.closeQuickChatMenu(-26);
              FloatingNotice.resetLobbyRequestThrottle(true);
            }
          } else {
            this.closeQuickChatSubmenus((byte) -98);
            this.positionAnimatedMenuRows(0, false);
            this.field_xb = param1;
            this.field_Eb = this.field_Hb[this.field_xb];
            ReportAbusePanel.addQuickChatMenuItem(this.field_Eb, (byte) 59);
            this.field_Eb.positionAnimatedMenuRows(12, false);
          }
        }
    }

    private final void positionAnimatedMenuRows(int param0, boolean param1) {
        int var5 = 0;
        int var3 = 0;
        int var4 = 0;
        int var6 = BachelorFridge.field_y;
        this.field_Bb = param0;
        if (param1) {
          this.getOpenMenuWidth(false);
        }
        for (var5 = 0; this.field_Cb > var5; var5++) {
          var3 = var5 * this.field_Ab;
          var4 = this.field_Bb * this.field_Bb;
          this.field_vb[var5].field_rb = (var4 * (this.field_zb - this.field_M) + var3 * (-var4 + 144)) / 144;
        }
    }

    final void closeQuickChatSubmenus(byte param0) {
        int var3 = 0;
        LobbyOptionWidget var4 = null;
        int var5 = BachelorFridge.field_y;
        LobbyOptionWidget[] var6 = this.field_vb;
        LobbyOptionWidget[] var2 = var6;
        for (var3 = 0; var6.length > var3; var3++) {
          var4 = var6[var3];
          var4.field_t = false;
          var4.field_R = 0;
        }
        if (param0 > -90) {
          this.getOpenMenuWidth(false);
        }
        if (this.field_Eb != null) {
          this.field_Eb.closeQuickChatSubmenus((byte) -97);
          this.field_Eb.unlink(false);
        }
        this.field_Eb = null;
        this.field_xb = -1;
        this.positionAnimatedMenuRows(12, false);
    }

    final static boolean handleChatInputKeys(int param0, int param1, int param2, int param3) {
        if (param2 >= -82) {
          field_wb = (IndexedSprite) null;
        }
        if (MeshFaceNormal.field_c != null &&
          13 == TileSpriteParticleAnimation.field_k) {
          MeshFaceNormal.field_c = null;
          return true;
        }
        if (!CreatureSpriteRenderer.field_q) {
          if (MoveOrder.field_k ||
            TileSpriteParticleAnimation.field_k == 9 ||
            TileSpriteParticleAnimation.field_k == 10 ||
            11 == TileSpriteParticleAnimation.field_k) {
            return CachedRasterTextureProvider.handleQuickChatKey(103, param0, param1);
          }
          if (TileSpriteParticleAnimation.field_k == 80) {
            if (!PlaceCreatureEffect.canEnterFreeTextChat((byte) 23)) {
              return false;
            }
            CreatureSpriteRenderer.field_q = true;
            return true;
          }
          return false;
        }
        if (!PlaceCreatureEffect.canEnterFreeTextChat((byte) 64)) {
          return false;
        }
        int var4 = GzipDecompressor.handleChatComposerTextKey(param3, 1, param0) ? 1 : 0;
        if (TileSpriteParticleAnimation.field_k == 80 ||
          TileSpriteParticleAnimation.field_k == 84) {
          var4 = 1;
          CreatureSpriteRenderer.field_q = false;
        }
        if (TileSpriteParticleAnimation.field_k == 13) {
          ClamsEvent.resetChatInputMode(-125);
          var4 = 1;
          CreatureSpriteRenderer.field_q = false;
        }
        return var4 != 0;
    }

    QuickChatMenu(long param0, UiComponent param1, UiComponent param2, UiComponent param3, QuickChatMenu[] param4, int[] param5, String[] param6, char[] param7) {
        super(param0, param1);
        int var13 = 0;
        RuntimeException stackIn_15_0 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        StringBuilder stackIn_18_1 = null;
        String stackIn_19_2 = null;
        StringBuilder stackIn_21_1 = null;
        String stackIn_22_2 = null;
        StringBuilder stackIn_24_1 = null;
        String stackIn_25_2 = null;
        StringBuilder stackIn_27_1 = null;
        String stackIn_28_2 = null;
        StringBuilder stackIn_30_1 = null;
        String stackIn_31_2 = null;
        StringBuilder stackIn_33_1 = null;
        String stackIn_34_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var10 = null;
        String var11 = null;
        String var12 = null;
        Object var14 = null;
        int var15 = 0;
        BitmapFont var17 = null;
        BitmapFont var18 = null;
        this.field_xb = -1;
        try {
          this.field_Db = param7;
          this.field_yb = param5;
          this.field_Hb = param4;
          this.field_Cb = this.field_yb.length;
          var17 = param3.field_jb;
          var18 = var17;
          this.field_Ab = var18.field_B + (2 + var18.field_u);
          this.field_vb = new LobbyOptionWidget[this.field_Cb];
          this.field_Gb = 0;
          this.field_Ib = this.field_Cb * this.field_Ab;
          var11 = "<col=999999>";
          var12 = "</col>";
          for (var13 = 0; this.field_Cb > var13; var13++) {
            if (0 < this.field_Db[var13]) {
              param6[var13] = var11 + AccountNameSuggestionsAndClanText.characterToString((byte) -113, this.field_Db[var13]).toUpperCase() + ": " + var12 + param6[var13];
            }
            var14 = null;
            if (null != this.field_Hb[var13] ||
              this.field_yb[var13] == -1) {
              var14 = GameOptionValueList.field_a;
            }
            this.field_vb[var13] = new LobbyOptionWidget(0L, param2, (UiComponent) null, param3, (Sprite) (var14), param6[var13]);
            this.addChildComponent(-1, this.field_vb[var13]);
            var15 = var17.stringWidth(param6[var13]);
            if (var15 > this.field_Gb) {
              this.field_Gb = var15;
            }
          }
          this.field_Gb = this.field_Gb + (10 + GameOptionValueList.field_a.field_n);
          this.positionAnimatedMenuRows(12, false);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var10 = decompiledCaughtException;
          stackIn_15_0 = var10;
          stackIn_15_1 = new StringBuilder().append("nv.<init>(").append(param0).append(',');
          if (param1 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          stackIn_18_1 = ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(',');
          if (param2 == null) {
            stackIn_19_2 = "null";
          } else {
            stackIn_19_2 = "{...}";
          }
          stackIn_21_1 = ((StringBuilder) (Object) stackIn_18_1).append(stackIn_19_2).append(',');
          if (param3 == null) {
            stackIn_22_2 = "null";
          } else {
            stackIn_22_2 = "{...}";
          }
          stackIn_24_1 = ((StringBuilder) (Object) stackIn_21_1).append(stackIn_22_2).append(',');
          if (param4 == null) {
            stackIn_25_2 = "null";
          } else {
            stackIn_25_2 = "{...}";
          }
          stackIn_27_1 = ((StringBuilder) (Object) stackIn_24_1).append(stackIn_25_2).append(',');
          if (param5 == null) {
            stackIn_28_2 = "null";
          } else {
            stackIn_28_2 = "{...}";
          }
          stackIn_30_1 = ((StringBuilder) (Object) stackIn_27_1).append(stackIn_28_2).append(',');
          if (param6 == null) {
            stackIn_31_2 = "null";
          } else {
            stackIn_31_2 = "{...}";
          }
          stackIn_33_1 = ((StringBuilder) (Object) stackIn_30_1).append(stackIn_31_2).append(',');
          if (param7 == null) {
            stackIn_34_2 = "null";
          } else {
            stackIn_34_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_15_0), ((StringBuilder) (Object) stackIn_33_1).append(stackIn_34_2).append(')').toString());
        }
    }

    final boolean handleQuickChatShortcut(int param0, int param1, int param2) {
        int var4;
        int var5;
        int var6;
        int var7;
        int stackIn_3_0 = 0;
        var7 = BachelorFridge.field_y;
        stackIn_3_0 = (TileSpriteParticleAnimation.field_k != 85) ? 0 : 1;
        var4 = stackIn_3_0;
        if (null != this.field_Eb) {
          if (var4 != 0 &&
            -1 == this.field_Eb.field_xb) {
            this.closeQuickChatSubmenus((byte) -107);
            this.positionAnimatedMenuRows(0, false);
            return true;
          }
          return this.field_Eb.handleQuickChatShortcut(param0, param1 ^ 0, param2);
        }
        if (this.field_Eb == null &&
          this == UpdateConnectionMessages.field_d &&
          var4 != 0) {
          OhNoAnimation.closeQuickChatMenu(-26);
          return true;
        }
        var5 = DefeatedCreatureEntry.field_j;
        if (param1 != -19044) {
          this.field_zb = -75;
        }
        if (var5 > 0) {
          if (var5 == DirectionalCreatureSpriteReveal.field_l) {
            var5 = 63;
          }
          var6 = 0;
          while (var6 < this.field_Db.length) {
            if (var5 != this.field_Db[var6]) {
              var6++;
              continue;
            }
            this.activateQuickChatEntry(param2, var6, param0, true);
            return true;
          }
        }
        return false;
    }

    final boolean hasPressedMenuEntry(int param0) {
        int var2;
        LobbyOptionWidget[] var3;
        int var4;
        LobbyOptionWidget var5;
        int var6;
        int stackIn_7_0 = 0;
        int stackIn_7_1 = 0;
        int stackIn_10_1 = 0;
        int stackIn_18_0 = 0;
        var6 = BachelorFridge.field_y;
        var2 = 0;
        if (param0 != -16360) {
          this.field_Bb = -67;
        }
        var3 = this.field_vb;
        var4 = 0;
        while (var4 < var3.length) {
          var5 = var3[var4];
          stackIn_7_0 = var2;
          stackIn_7_1 = var5.field_R;
          if (stackIn_7_1 == 0) {
            stackIn_10_1 = 0;
          } else {
            stackIn_10_1 = 1;
          }
          var2 = stackIn_7_0 | stackIn_10_1;
          var4++;
        }
        if (var2 == 0 &&
          this.field_xb != -1 &&
          null != this.field_Hb[this.field_xb]) {
          stackIn_18_0 = (!this.field_Hb[this.field_xb].hasPressedMenuEntry(-16360)) ? 0 : 1;
          var2 = stackIn_18_0;
        }
        return var2 != 0;
    }

    final void updateQuickChatMenu(int param0, int param1, int param2) {
        int var4_int = 0;
        LobbyOptionWidget var5;
        int var6;
        LobbyOptionWidget stackIn_7_0 = null;
        boolean stackIn_8_1 = false;
        QuickChatMenu var4;
        QuickChatMenu var7;
        var6 = BachelorFridge.field_y;
        for (var4_int = 0; var4_int < this.field_vb.length; var4_int++) {
          var5 = this.field_vb[var4_int];
          if (var5.field_R == 1) {
            this.activateQuickChatEntry(param0, var4_int, param2, true);
            stackIn_7_0 = var5;
            stackIn_8_1 = (this.field_xb == var4_int);
            stackIn_7_0.field_t = stackIn_8_1;
          }
        }
        if (param1 != 30091) {
          return;
        }
        if (this.field_xb != -1) {
          var7 = this.field_Hb[this.field_xb];
          var4 = var7;
          if (var4 != null) {
            var7.updateQuickChatMenu(param0, param1 ^ 0, param2);
          }
        }
        if (this.field_Bb > 0) {
          this.positionAnimatedMenuRows(-1 + this.field_Bb, false);
        }
    }

    static {
    }
}
