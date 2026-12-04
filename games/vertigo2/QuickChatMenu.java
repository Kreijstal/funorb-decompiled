/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class QuickChatMenu extends UiPanel {
    private int[] field_Ob;
    private int field_Rb;
    static int[] field_Jb;
    private QuickChatMenu field_Ib;
    private char[] field_Hb;
    private int field_Pb;
    static int field_Vb;
    private int field_Tb;
    private int field_Mb;
    private QuickChatMenu[] field_Wb;
    private int field_Ub;
    private int field_Qb;
    static String[] field_Sb;
    private IconLabelWidget[] field_Lb;
    private int field_Kb;
    private int field_Nb;

    final boolean handleQuickChatMenuKey(int param0, boolean param1, int param2) {
        int var6 = 0;
        int var7 = Vertigo2.field_L ? 1 : 0;
        int var4 = DebouncedFieldValidator.field_f == 85 ? 1 : 0;
        if (null != this.field_Ib) {
          if (var4 != 0 &&
            this.field_Ib.field_Ub == -1) {
            this.resetMenuSelection((byte) 34);
            this.setExpansionTicks(0, 0);
            return true;
          }
          return this.field_Ib.handleQuickChatMenuKey(param0, false, param2);
        }
        if (null == this.field_Ib &&
          TextureOperator.field_n == this &&
          var4 != 0) {
          LinearRemapTextureFilter.closeQuickChatMenu(0);
          return true;
        }
        int var5 = TextureOperator.field_r;
        if (var5 > 0) {
          if (LoginCredentialRequest.field_c == var5) {
            var5 = 63;
          }
          for (var6 = 0; this.field_Hb.length > var6; var6++) {
            if (this.field_Hb[var6] == var5) {
              this.activateQuickChatOption(var6, param2, 32768, param0);
              return true;
            }
          }
        }
        if (param1) {
          this.resetMenuSelection((byte) -1);
        }
        return false;
    }

    QuickChatMenu(long param0, UiPanel param1, UiPanel param2, UiPanel param3, QuickChatMenu[] param4, int[] param5, String[] param6, char[] param7) {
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
        this.field_Ub = -1;
        try {
          this.field_Hb = param7;
          this.field_Wb = param4;
          this.field_Ob = param5;
          this.field_Tb = this.field_Ob.length;
          var17 = param3.field_z;
          var18 = var17;
          this.field_Mb = 2 + var18.field_z + var18.field_M;
          this.field_Rb = this.field_Mb * this.field_Tb;
          this.field_Lb = new IconLabelWidget[this.field_Tb];
          this.field_Nb = 0;
          var11 = "<col=999999>";
          var12 = "</col>";
          for (var13 = 0; var13 < this.field_Tb; var13++) {
            if (0 < this.field_Hb[var13]) {
              param6[var13] = var11 + RandomAccessCacheFile.characterToString(0, this.field_Hb[var13]).toUpperCase() + ": " + var12 + param6[var13];
            }
            var14 = null;
            if (this.field_Wb[var13] != null ||
              -1 == this.field_Ob[var13]) {
              var14 = ChatPanelSetup.field_g;
            }
            this.field_Lb[var13] = new IconLabelWidget(0L, param2, (UiPanel) null, param3, (Sprite) (var14), param6[var13]);
            this.addChildWidget(this.field_Lb[var13], 118);
            var15 = var17.stringWidth(param6[var13]);
            if (var15 > this.field_Nb) {
              this.field_Nb = var15;
            }
          }
          this.field_Nb = this.field_Nb + (ChatPanelSetup.field_g.field_x + 10);
          this.setExpansionTicks(0, 12);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var10 = decompiledCaughtException;
          stackIn_15_0 = var10;
          stackIn_15_1 = new StringBuilder().append("aa.<init>(").append(param0).append(',');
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
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_15_0), ((StringBuilder) (Object) stackIn_33_1).append(stackIn_34_2).append(')').toString());
        }
    }

    final void layoutQuickChatMenu(int param0, int param1, int param2, int param3, int param4, int param5) {
        int var7;
        int var8;
        int var9;
        int var10;
        int var8Lifetime1;
        var10 = Vertigo2.field_L ? 1 : 0;
        var7 = 22 % ((-86 - param5) / 40);
        this.field_Qb = param3 * 2 + this.field_Nb;
        this.setBoundsAndResetScroll(107, this.field_Qb, this.field_Rb, param0 - this.field_Rb, param4);
        if (param1 != this.field_Kb) {
          this.field_Kb = param1;
          this.setExpansionTicks(0, this.field_Pb);
        }
        for (var8 = 0; var8 < this.field_Tb; var8++) {
          this.field_Lb[var8].setIconLabelRowBounds(this.field_Lb[var8].field_N, this.field_Qb, param2, this.field_Mb, param3, 1, 0);
        }
        if (this.field_Ub != -1 &&
          this.field_Wb[this.field_Ub] != null) {
          var8Lifetime1 = this.field_Wb[this.field_Ub].field_Tb;
          for (var9 = this.field_N + this.field_Mb * (this.field_Ub + var8Lifetime1); param0 < var9; var9 = var9 - this.field_Mb) {
          }
          this.field_Wb[this.field_Ub].layoutQuickChatMenu(var9, this.field_Lb[this.field_Ub].field_C, param2, param3, param4 + this.field_Qb, 122);
        }
    }

    private final void setExpansionTicks(int param0, int param1) {
        int var5 = 0;
        int var3 = 0;
        int var4 = 0;
        int var6 = Vertigo2.field_L ? 1 : 0;
        this.field_Pb = param1;
        for (var5 = param0; this.field_Tb > var5; var5++) {
          var3 = this.field_Mb * var5;
          var4 = this.field_Pb * this.field_Pb;
          this.field_Lb[var5].field_N = ((-this.field_C + this.field_Kb) * var4 + var3 * (-var4 + 144)) / 144;
        }
    }

    final void resetMenuSelection(byte param0) {
        int var3 = 0;
        IconLabelWidget var4 = null;
        int var5 = Vertigo2.field_L ? 1 : 0;
        IconLabelWidget[] var6 = this.field_Lb;
        IconLabelWidget[] var2 = var6;
        for (var3 = 0; var6.length > var3; var3++) {
          var4 = var6[var3];
          var4.field_tb = 0;
          var4.field_V = false;
        }
        if (param0 != 34) {
          this.activateQuickChatOption(-5, -11, -120, 53);
        }
        if (null != this.field_Ib) {
          this.field_Ib.resetMenuSelection((byte) 34);
          this.field_Ib.unlink(2);
        }
        this.field_Ib = null;
        this.field_Ub = -1;
        this.setExpansionTicks(param0 ^ 34, 12);
    }

    final int getExpandedMenuWidth(int param0) {
        if (param0 != 12282) {
          this.field_Pb = 32;
        }
        return this.field_Qb + (this.field_Ib != null ? this.field_Ib.getExpandedMenuWidth(12282) : 0);
    }

    private final void activateQuickChatOption(int param0, int param1, int param2, int param3) {
        int var5;
        int var6;
        int var7;
        String var8;
        var7 = Vertigo2.field_L ? 1 : 0;
        if (this.field_Ub != param0) {
          if (this.field_Wb[param0] != null) {
            this.resetMenuSelection((byte) 34);
            this.setExpansionTicks(0, 0);
            this.field_Ub = param0;
            this.field_Ib = this.field_Wb[this.field_Ub];
            NormalMapTextureFilter.attachQuickChatSubmenu(this.field_Ib, -1);
            this.field_Ib.setExpansionTicks(0, 12);
          } else {
            if (this.field_Ob[param0] == -1) {
              RotationQuaternion.openQuickChatHelp((byte) 110);
              LinearRemapTextureFilter.closeQuickChatMenu(0);
            } else {
              var5 = this.field_Ob[param0] | 32768;
              var6 = TextureMaterialProperties.field_g;
              if (var6 == 0 &&
                null != BezierTexturePrimitive.field_j) {
                var6 = 1;
              }
              if (ArchiveProvider.getChatChannelVisibility(0, var6) == 2) {
                SecondaryNodeDequeIterator.setChatChannelFilter(var6, 1, param3, (byte) 119);
              }
              var8 = (String) null;
              ChatPacketAndOverlaySupport.writeChatMessagePacket(TextureMaterialProperties.field_g, GameOverlayResources.field_b, 47, (String) null, param1, var5);
              FrameTimer.recordPendingQuickChatSelection(TextureMaterialProperties.field_g, param2 - 32771, var5, VerticalScrollbar.field_Nb, GameOverlayResources.field_b);
              LinearRemapTextureFilter.closeQuickChatMenu(param2 - 32768);
              ColorImageRowCache.resetChatSendWindow((byte) 43);
            }
          }
        } else {
          this.resetMenuSelection((byte) 34);
          this.setExpansionTicks(param2 - 32768, 0);
        }
        if (param2 != 32768) {
          this.field_Wb = (QuickChatMenu[]) null;
        }
    }

    final void processPickedMenuOptions(int param0, int param1, int param2) {
        int var4_int = 0;
        IconLabelWidget var5;
        int var6;
        IconLabelWidget stackIn_7_0 = null;
        boolean stackIn_8_1 = false;
        QuickChatMenu var4;
        QuickChatMenu var7;
        var6 = Vertigo2.field_L ? 1 : 0;
        for (var4_int = 0; var4_int < this.field_Lb.length; var4_int++) {
          var5 = this.field_Lb[var4_int];
          if (1 == var5.field_tb) {
            this.activateQuickChatOption(var4_int, param0, 32768, param2);
            stackIn_7_0 = var5;
            stackIn_8_1 = (this.field_Ub == var4_int);
            stackIn_7_0.field_V = stackIn_8_1;
          }
        }
        if (param1 != 538) {
          this.resetMenuSelection((byte) -37);
        }
        if (this.field_Ub != -1) {
          var7 = this.field_Wb[this.field_Ub];
          var4 = var7;
          if (var4 != null) {
            var7.processPickedMenuOptions(param0, 538, param2);
          }
        }
        if (this.field_Pb > 0) {
          this.setExpansionTicks(0, -1 + this.field_Pb);
        }
    }

    public static void clearStaticReferences(int param0) {
        field_Jb = null;
        if (param0 != -29238) {
          QuickChatMenu.clearStaticReferences(73);
        }
        field_Sb = null;
    }

    final boolean hasPressedMenuOption(int param0) {
        int var4 = 0;
        IconLabelWidget var5 = null;
        int var6 = Vertigo2.field_L ? 1 : 0;
        int var2 = 0;
        IconLabelWidget[] var3 = this.field_Lb;
        for (var4 = param0; var3.length > var4; var4++) {
          var5 = var3[var4];
          var2 = var2 | (0 != var5.field_tb ? 1 : 0);
        }
        if (var2 == 0 && this.field_Ub != -1 &&
          this.field_Wb[this.field_Ub] != null) {
          var2 = this.field_Wb[this.field_Ub].hasPressedMenuOption(0) ? 1 : 0;
        }
        return var2 != 0;
    }

    static {
        field_Jb = new int[]{7, 28};
        field_Sb = new String[]{"Block", "Fan", "Portal", "Glue", "Barrier", "Trap", "Bomb", "Cracked", "Puller", "Pusher", "Metal", "Phased"};
    }
}
