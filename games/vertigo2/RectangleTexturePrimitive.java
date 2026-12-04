/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class RectangleTexturePrimitive extends TextureDrawingPrimitive {
    private int field_i;
    private int field_s;
    static SpriteTextureMeshRenderer field_l;
    static int field_n;
    static String field_o;
    static Sprite field_q;
    static Sprite field_h;
    static UiPanel field_m;
    private int field_r;
    static String[] field_k;
    private int field_p;
    static int field_j;

    RectangleTexturePrimitive(int param0, int param1, int param2, int param3, int param4, int param5, int param6) {
        super(param4, param5, param6);
        this.field_i = param0;
        this.field_s = param2;
        this.field_r = param3;
        this.field_p = param1;
    }

    final static ChatMessage layoutChatTranscriptAndFindMessage(int param0, int param1, int param2, int param3) {
        Object stackIn_40_0 = null;
        UiPanel stackIn_40_1 = null;
        boolean stackIn_48_0 = false;
        Object var4;
        int var5;
        int var6;
        int var7;
        int var8;
        ChatMessage var8_ref_tn;
        int var9;
        ChatMessage var9_ref_tn;
        int var10_int;
        String var10;
        String var11;
        int var12;
        int var13;
        int var7Lifetime1;
        int var8Lifetime1;
        int var9Lifetime1;
        var13 = Vertigo2.field_L ? 1 : 0;
        LabeledWidgetContainer.field_R.field_Nb.field_M.clear(0);
        var4 = null;
        var5 = 0;
        var6 = 0;
        for (var7 = MultiplayerLobbyState.field_d - 1; 0 <= var7; var7--) {
          var8_ref_tn = RetryAndFullscreenState.field_l[var7];
          var9 = 0;
          if (!MusicPatchNode.field_r &&
            FullscreenNoticeType.field_b > var5) {
            var10_int = ArchiveProvider.getChatChannelVisibility(0, var8_ref_tn.field_s);
            if (var8_ref_tn.getChatRetentionPriority((byte) 44) >= var10_int && (var8_ref_tn.field_n ||
              !UiWidget.hasIgnoredPlayerWithName(var8_ref_tn.field_a, 113))) {
              var9 = 1;
            }
          }
          if (var9 == 0) {
            var8_ref_tn.field_e = null;
          } else {
            var5++;
            if (var8_ref_tn.field_e == null ||
              CellularNoiseTextureFilter.field_B) {
              if (var8_ref_tn.field_e == null) {
                ModelAnimationPlayer.field_g = ModelAnimationPlayer.field_g + 1;
              }
              var10 = CrossPatternTextureFilter.formatChatMessagePrefix(var8_ref_tn, 106);
              var11 = var10 + BitmapFont.escapeMarkup(var8_ref_tn.field_d);
              var12 = HighscoreAndChatSupport.getChatMessageColor(var8_ref_tn, 0);
              var8_ref_tn.field_e = new UiPanel(0L, QuickChatHelpPanel.field_Ib, var11);
              var8_ref_tn.field_e.field_A = var12;
              var8_ref_tn.field_e.field_B = (QuickChatHelpPanel.field_Ib.field_B >> 1 & 8355711) + var12 - (8355711 & var12 >> 1);
              var8_ref_tn.field_e.field_z = GameKeyHandler.field_f;
              var8_ref_tn.field_e.field_H = var12 + (-((var12 & 16711423) >> 1) + (8355711 & QuickChatHelpPanel.field_Ib.field_H >> 1));
              var6 = var6 + param3;
            }
          }
        }
        var7Lifetime1 = 0;
        for (var8 = 0; var8 < MultiplayerLobbyState.field_d; var8++) {
          var9_ref_tn = RetryAndFullscreenState.field_l[var8];
          if (null != var9_ref_tn.field_e) {
            LabeledWidgetContainer.field_R.field_Nb.addChildWidget(var9_ref_tn.field_e, 127);
            var9_ref_tn.field_e.setBoundsAndResetScroll(73, var9_ref_tn.field_e.measurePreferredWidth(-21391), param3, var7Lifetime1, param0);
            var7Lifetime1 = var7Lifetime1 + param3;
            if (var9_ref_tn.field_e.field_tb != 0) {
              var4 = var9_ref_tn;
            }
          }
        }
        var8Lifetime1 = -var7Lifetime1 - (-var6 - LabeledWidgetContainer.field_R.field_Nb.field_kb - LabeledWidgetContainer.field_R.field_Nb.field_db);
        if (param1 < 4) {
          return (ChatMessage) null;
        }
        LabeledWidgetContainer.field_R.field_Nb.field_db = LabeledWidgetContainer.field_R.field_Nb.field_db - var8Lifetime1;
        LabeledWidgetContainer.field_R.field_Nb.field_N = LabeledWidgetContainer.field_R.field_Nb.field_N + var8Lifetime1;
        if (CellularNoiseTextureFilter.field_B) {
          LabeledWidgetContainer.field_R.field_Nb.field_db = var7Lifetime1;
        }
        if (CellularNoiseTextureFilter.field_B) {
          CellularNoiseTextureFilter.field_B = false;
          LabeledWidgetContainer.field_R.field_Nb.field_L = 0;
          CrossPatternTextureFilter.field_z = true;
          LabeledWidgetContainer.field_R.field_Nb.field_N = LabeledWidgetContainer.field_R.field_Lb.field_db - LabeledWidgetContainer.field_R.field_Nb.field_db;
        }
        LabeledWidgetContainer.field_R.field_Nb.field_kb = var7Lifetime1 - LabeledWidgetContainer.field_R.field_Nb.field_db;
        if (MouseWheelInput.field_a) {
          stackIn_40_0 = null;
          stackIn_40_1 = SpriteArchiveAndClientClock.field_c;
          if (stackIn_40_0 != stackIn_40_1) {
            CrossPatternTextureFilter.field_z = true;
          }
        }
        var9Lifetime1 = -LabeledWidgetContainer.field_R.field_Nb.field_db + (-LabeledWidgetContainer.field_R.field_Nb.field_kb + LabeledWidgetContainer.field_R.field_Lb.field_db);
        if (CrossPatternTextureFilter.field_z) {
          LabeledWidgetContainer.field_R.field_Nb.field_L = -LabeledWidgetContainer.field_R.field_Nb.field_N + var9Lifetime1;
        }
        LabeledWidgetContainer.field_R.scrollContentByInput(param3, true, -1, param2 * 2 * param3);
        stackIn_48_0 = (LabeledWidgetContainer.field_R.field_Nb.field_L + LabeledWidgetContainer.field_R.field_Nb.field_N == var9Lifetime1);
        CrossPatternTextureFilter.field_z = stackIn_48_0;
        return (ChatMessage) (var4);
    }

    final void drawScaledOutline(int param0, int param1, int param2) {
        int var4 = this.field_i * param1 >> 12;
        int var5 = this.field_s * param1 >> 12;
        int var6 = this.field_p * param0 >> 12;
        int var7 = param0 * this.field_r >> 12;
        if (param2 != 45) {
          this.field_p = 90;
        }
        MeshMaterialDecoder.drawClippedRectangleBorder(this.field_a, var4, var7, var5, this.field_f, param2 - 131, var6);
    }

    public static void clearStaticReferences(boolean param0) {
        field_k = null;
        field_l = null;
        field_q = null;
        if (param0) {
          field_h = (Sprite) null;
        }
        field_o = null;
        field_m = null;
        field_h = null;
    }

    final void drawScaledFill(int param0, byte param1, int param2) {
        int var4 = this.field_i * param2 >> 12;
        int var5 = this.field_s * param2 >> 12;
        if (param1 >= -31) {
          this.field_p = -29;
        }
        int var6 = param0 * this.field_p >> 12;
        int var7 = this.field_r * param0 >> 12;
        TextFieldStyle.fillClippedSolidRectangle(this.field_g, var4, var7, var6, var5, -109);
    }

    final void drawScaledFillAndOutline(int param0, byte param1, int param2) {
        int var4 = this.field_i * param0 >> 12;
        int var5 = this.field_s * param0 >> 12;
        if (param1 < 26) {
          return;
        }
        int var6 = param2 * this.field_p >> 12;
        int var7 = this.field_r * param2 >> 12;
        MonochromeImageRowCache.fillClippedBorderedRectangle(var5, this.field_f, this.field_g, this.field_a, var7, var4, 0, var6);
    }

    static {
        field_n = 4;
        field_o = "Fullscreen play is an option available to subscribing members only. For more details see the website.";
        field_k = new String[]{"[BACKSPACE]", "[HOME]", "[F9]", "[F10]", "[F11]", "[ESC]"};
    }
}
