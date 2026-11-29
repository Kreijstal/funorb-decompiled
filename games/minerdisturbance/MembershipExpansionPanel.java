/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MembershipExpansionPanel {
    private int field_d;
    private int field_n;
    static Sprite field_r;
    static String[][] field_b;
    static String field_e;
    private String field_h;
    private int field_s;
    private IndexedSprite[] field_l;
    static boolean field_i;
    static AccountRequestState field_p;
    private int field_f;
    private int field_m;
    private Sprite field_q;
    private String[] field_j;
    private Sprite field_g;
    private Sprite field_a;
    private MenuSelectionInput field_c;
    private boolean field_o;
    static String[] field_k;
    private int field_t;

    final static void attachKeyboardListeners(java.awt.Component param0, boolean param1) {
        try {
          if (!param1) {
            field_k = (String[]) null;
          }
          param0.setFocusTraversalKeysEnabled(false);
          param0.addKeyListener(MidiPcmStream.field_O);
          param0.addFocusListener(MidiPcmStream.field_O);
        } catch (RuntimeException runtimeException) {
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) runtimeException), "kd.K(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final static void initializeExpansionMenuSelection(int param0, byte param1) {
        WidgetAppearance.field_i[2].setHighscoreVolcanoMode((byte) 7, param0);
        if (param1 >= -77) {
          field_b = (String[][]) null;
        }
    }

    private final int handleExpansionKeyboardInput(int param0) {
        this.field_c.handleVerticalNavigation((byte) -34);
        if (param0 != 1) {
          String var3 = (String) null;
          this.drawScaledGradientText((byte) -68, -0.07744473218917847f, (Sprite) null, (int[]) null, (BitmapFont) null, -71, 72, (String) null, -74, -38);
        }
        if (this.field_c.isClickOrConfirmRequested(true)) {
          if (this.field_c.field_e == 0) {
            this.openExpansionSubscriptionPage((byte) -127);
            return 3;
          }
          if (this.field_c.field_e == 1) {
            return 1;
          }
        }
        if (DelimitedTextField.field_t == 13) {
          return 1;
        }
        return 0;
    }

    private final void prepareExpansionTitleAndPriceArtwork(int param0) {
        int var2 = 0;
        int var3 = 0;
        int[] var15 = null;
        int[] var13 = null;
        int[] var11 = null;
        int[] var9 = null;
        Sprite var5 = null;
        String var6 = null;
        String var7 = null;
        if (null == this.field_q) {
          if (null == DualLinkNode.field_r) {
            return;
          }
          this.field_q = new Sprite(622, 47);
          ArchiveProvider.pushSpriteRasterTarget(this.field_q, 125);
          SoftwareRasterizer.fillRectangleVerticalGradient(0, 0, 622, 47, 4540749, 65793);
          if (param0 > -69) {
            MembershipExpansionPanel.initializeExpansionMenuSelection(28, (byte) 95);
          }
          var2 = 16448250;
          var3 = 10068666;
          var15 = DisplayMode.buildRgbGradientPalette(var3, var2, (byte) 105);
          this.drawVerticalGradientText(622, this.field_h, DualLinkNode.field_r, (byte) 120, var15, 0, 47, 0);
          PlaceEffluviumOreEditorTool.popRasterTarget(true);
          this.field_a = new Sprite(475, 24);
          this.drawScaledGradientText((byte) 99, 0.75f, this.field_a, var15, DualLinkNode.field_r, -4, 475, StatefulWidgetRenderer.field_z, 24, 0);
          var13 = DisplayMode.buildRgbGradientPalette(526344, 526344, (byte) 105);
          var11 = var13;
          var9 = var11;
          var5 = new Sprite(121, 122);
          ArchiveProvider.pushSpriteRasterTarget(var5, 127);
          SoftwareRasterizer.fillRectangleVerticalGradient(0, 0, var5.field_y, var5.field_C / 2, 16180917, 16306250);
          SoftwareRasterizer.fillRectangleVerticalGradient(0, var5.field_C / 2, var5.field_y, var5.field_C, 16306250, 15568919);
          var6 = MineDebrisParticle.field_s;
          var7 = OutgoingGamePacketState.field_e;
          this.drawScaledGradientText((byte) 116, 0.5f, var5, var13, DualLinkNode.field_r, -16, var5.field_y, var6, var5.field_C, 0);
          this.drawScaledGradientText((byte) 113, 0.5f, var5, var13, DualLinkNode.field_r, 20, var5.field_y, var7, var5.field_C, 0);
          this.drawScaledGradientText((byte) 100, 0.699999988079071f, var5, var9, DualLinkNode.field_r, 12 + (-DualLinkNode.field_r.field_I + var5.field_C / 2), var5.field_y, ShowMinerAndLightAction.field_a[this.field_m], var5.field_C / 3, 0);
          PlaceEffluviumOreEditorTool.popRasterTarget(true);
          this.field_g = new Sprite(121, 122);
          ArchiveProvider.pushSpriteRasterTarget(this.field_g, 127);
          var5.drawRotated(this.field_g.field_y / 2, this.field_g.field_C / 2, -2048, 4096);
          PlaceEffluviumOreEditorTool.popRasterTarget(true);
          return;
        }
    }

    private final void drawExpansionSlide(byte param0) {
        IndexedSprite var2;
        int var3;
        int var4;
        int var5;
        IndexedSprite var6;
        IndexedSprite var7;
        IndexedSprite var2Lifetime1;
        var5 = MinerDisturbance.field_ab;
        if (null == this.field_l) {
          if (null == MineDepthProfile.field_m) {
            return;
          }
          MineDepthProfile.field_m.drawParagraph(BufferedSocket.field_e, 9, 58, 622, 196, 16754688, -1, 1, 1, 0);
          return;
        }
        var6 = this.field_l[this.field_s];
        var2 = var6;
        if (param0 != 72) {
          field_b = (String[][]) null;
        }
        if (var2 != null) {
          var6.draw(9, 58);
        } else {
          if (null != MineDepthProfile.field_m) {
            MineDepthProfile.field_m.drawParagraph(BufferedSocket.field_e, 9, 58, 622, 196, 16754688, -1, 1, 1, 0);
          }
        }
        if (IntrusiveNodeHashTable.field_g > this.field_n) {
          var7 = this.field_l[this.field_d];
          var2Lifetime1 = var7;
          if (var2Lifetime1 != null) {
            var3 = this.field_n * (var7.field_j + 60) / IntrusiveNodeHashTable.field_g;
            var4 = var3 - 30;
            if (this.field_o) {
              MidiNoteMask.drawIndexedSpriteWithHorizontalOpacityGradient(-256 * var4 / 30, (var7.field_j - var4) * 256 / 30, var7, 58, param0 - 72, 9);
            } else {
              MidiNoteMask.drawIndexedSpriteWithHorizontalOpacityGradient((-var4 + var7.field_j) * 256 / 30, -256 * var4 / 30, var7, 58, param0 - 72, 9);
            }
          }
        }
        return;
    }

    final void resetExpansionSlideshow(boolean param0, boolean param1) {
        this.field_t = 0;
        this.field_n = IntrusiveNodeHashTable.field_g;
        this.field_s = 0;
        this.field_f = 0;
        this.field_c.initializeSelection(0, -1, this.findExpansionButtonAtPoint(RasterTargetSnapshot.field_w, 11852, NodeHashTableIterator.field_e), param0);
        if (!param1) {
          MembershipExpansionPanel.initializeExpansionMenuSelection(-19, (byte) -79);
        }
    }

    private final void openExpansionSubscriptionPage(byte param0) {
        try {
          ArchiveIndex.openSubscriptionPage(RichTextLayout.getActiveApplet(-119), 88);
        } catch (Exception exception) {
          exception.printStackTrace();
        }
        if (param0 >= -27) {
          this.field_q = (Sprite) null;
        }
    }

    private final void configureMembershipExpansionPanel(boolean param0, String param1, java.applet.Applet param2, boolean param3, IndexedSprite[] param4, String[] param5) {
        RuntimeException runtimeException = null;
        String var7 = null;
        RuntimeException stackIn_14_0 = null;
        StringBuilder stackIn_14_1 = null;
        String stackIn_15_2 = null;
        StringBuilder stackIn_17_1 = null;
        String stackIn_18_2 = null;
        StringBuilder stackIn_20_1 = null;
        String stackIn_21_2 = null;
        StringBuilder stackIn_23_1 = null;
        String stackIn_24_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var7 = param2.getParameter("currency");
          if (var7 != null &&
            StripedProgressWidget.isDecimalInteger(-19804, (CharSequence) ((Object) var7))) {
            this.field_m = NamedSpriteLoader.parseDecimalInt((CharSequence) ((Object) var7), param3);
          } else {
            this.field_m = 2;
          }
          this.field_h = param1;
          this.field_c = new MenuSelectionInput(2);
          if (!param3) {
            return;
          }
          this.field_l = param4;
          this.field_j = param5;
          if (null != this.field_l &&
            this.field_l.length >= 3) {
            ClientException.field_e = param0;
            return;
          }
          throw new IllegalArgumentException("");
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_14_0 = runtimeException;
          stackIn_14_1 = new StringBuilder().append("kd.I(").append(param0).append(',');
          if (param1 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          stackIn_17_1 = ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(',');
          if (param2 == null) {
            stackIn_18_2 = "null";
          } else {
            stackIn_18_2 = "{...}";
          }
          stackIn_20_1 = ((StringBuilder) (Object) stackIn_17_1).append(stackIn_18_2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_21_2 = "null";
          } else {
            stackIn_21_2 = "{...}";
          }
          stackIn_23_1 = ((StringBuilder) (Object) stackIn_20_1).append(stackIn_21_2).append(',');
          if (param5 == null) {
            stackIn_24_2 = "null";
          } else {
            stackIn_24_2 = "{...}";
          }
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) stackIn_14_0), ((StringBuilder) (Object) stackIn_23_1).append(stackIn_24_2).append(')').toString());
        }
    }

    final void drawMembershipExpansionPanel(int param0) {
        int var2;
        int var3;
        int var4;
        int var2Lifetime1;
        int var2Lifetime2;
        int var3Lifetime1;
        var4 = MinerDisturbance.field_ab;
        SoftwareRasterizer.fillRectangleVerticalGradient(9, 9, 622, 47, 4540749, 65793);
        SoftwareRasterizer.fillRectangle(9, 257, 622, 33, 2585);
        SoftwareRasterizer.fillRectangleVerticalGradient(9, 265, 622, 11, 2585, 1515566);
        var2 = 0;
        var3 = 14;
        while (var2 < 4) {
          SoftwareRasterizer.fillRectangleVerticalGradient(var3, 331, 117, 90, 460551, 3881787);
          var3 += 121;
          var2++;
        }
        var2Lifetime1 = 0;
        var3Lifetime1 = 299;
        while (var2Lifetime1 < 2) {
          SoftwareRasterizer.fillRectangleVerticalGradient(508, var3Lifetime1, 127, 42, 1130115, 3365268);
          SoftwareRasterizer.fillRectangle(508, 42 + var3Lifetime1, 127, 42, 12410);
          var2Lifetime1++;
          var3Lifetime1 += 91;
        }
        this.drawExpansionSlide((byte) 72);
        if (ExpansionPanelState.field_c != null &&
          ExpansionPanelState.field_c.ensureIndexLoaded((byte) 105) &&
          ExpansionPanelState.field_c.tryLoadGroupByName(false, "members_expansion_screen") &&
          ExpansionPanelState.field_c.tryLoadGroupByName(false, "arialish12") &&
          ExpansionPanelState.field_c.tryLoadGroupByName(false, "pump32") &&
          null != AccountCreationResultPanel.field_xb &&
          AccountCreationResultPanel.field_xb.ensureIndexLoaded((byte) 95) &&
          AccountCreationResultPanel.field_xb.tryLoadGroupByName(false, "arialish12") &&
          AccountCreationResultPanel.field_xb.tryLoadGroupByName(false, "pump32")) {
          RegistrationAgreementPane.field_K = SoftwareMesh.loadNamedIndexedSprite("members_expansion_screen", ExpansionPanelState.field_c, "frame", (byte) -77);
          DialogFadeOutState.field_d = DelayedGamePacket.loadNamedRgbSprite("arrow", -29553, "members_expansion_screen", ExpansionPanelState.field_c);
          MineDepthProfile.field_m = AppletStartupSupport.loadNamedBinaryBitmapFont("arialish12", -102, AccountCreationResultPanel.field_xb, ExpansionPanelState.field_c, "");
          DualLinkNode.field_r = EmailLoginCredentials.loadNamedCoverageBitmapFont(AccountCreationResultPanel.field_xb, (byte) 125, "pump32", "", ExpansionPanelState.field_c);
          DisplaySupport.field_c = LoginDialogSupport.loadNamedRgbOrArgbSprite("benefit_orbs", ExpansionPanelState.field_c, -115, "members_expansion_screen");
          ClientException.field_f = LoginDialogSupport.loadNamedRgbOrArgbSprite("button_text", ExpansionPanelState.field_c, param0 - 235, "members_expansion_screen");
          PcmResampler.field_g = NamedSpriteLoader.loadNamedRgbOrArgbSpriteFrames("button_highlights", ExpansionPanelState.field_c, 10, "members_expansion_screen");
          ExpansionPanelState.field_c = null;
          AccountCreationResultPanel.field_xb = null;
        }
        this.prepareExpansionTitleAndPriceArtwork(param0 ^ -27);
        if (null == RegistrationAgreementPane.field_K) {
          return;
        }
        this.field_g.draw(376, 339);
        this.field_q.draw(9, 9);
        RegistrationAgreementPane.field_K.draw(0, 0);
        if (null != DialogFadeOutState.field_d) {
          DialogFadeOutState.field_d.draw(9, 257);
          DialogFadeOutState.field_d.drawHorizontalFlip(558, 257);
          if (257 < NodeHashTableIterator.field_e &&
            NodeHashTableIterator.field_e < 290) {
            var2Lifetime2 = 40 + (40 * MineMenuPage.lookupFixedPointSine(this.field_t << 4, (byte) -114) >> 16);
            if (0 < var2Lifetime2) {
              if (RasterTargetSnapshot.field_w > 9 &&
                82 > RasterTargetSnapshot.field_w) {
                DialogFadeOutState.field_d.drawAdditive(8, 256, var2Lifetime2);
                DialogFadeOutState.field_d.drawAdditive(10, 256, var2Lifetime2);
                DialogFadeOutState.field_d.drawAdditive(8, 258, var2Lifetime2);
                DialogFadeOutState.field_d.drawAdditive(10, 258, var2Lifetime2);
              } else {
                if (RasterTargetSnapshot.field_w > 558 &&
                  RasterTargetSnapshot.field_w < 631) {
                  DialogFadeOutState.field_d.flipHorizontal();
                  DialogFadeOutState.field_d.drawAdditive(557, 256, var2Lifetime2);
                  DialogFadeOutState.field_d.drawAdditive(559, 256, var2Lifetime2);
                  DialogFadeOutState.field_d.drawAdditive(557, 258, var2Lifetime2);
                  DialogFadeOutState.field_d.drawAdditive(559, 258, var2Lifetime2);
                  DialogFadeOutState.field_d.flipHorizontal();
                }
              }
            }
          }
        }
        this.field_a.draw(16, 302);
        MineDepthProfile.field_m.drawParagraph(this.field_j[this.field_s], 9, 257, 622, 33, 16754688, -1, 1, 1, 0);
        DisplaySupport.field_c.draw(30, 330);
        MineDepthProfile.field_m.drawParagraph(SavedDataReadRequest.field_o[0], 17, 428, 111, 35, 16754688, -1, 1, 1, 0);
        MineDepthProfile.field_m.drawParagraph(SavedDataReadRequest.field_o[1], 138, 428, 111, 35, 16754688, -1, 1, 1, 0);
        MineDepthProfile.field_m.drawParagraph(SavedDataReadRequest.field_o[2], 259, 428, 111, 35, 16754688, -1, 1, 1, 0);
        ClientException.field_f.draw(508 + (127 - ClientException.field_f.field_x) / 2, 315);
        if (0 == this.field_c.field_e) {
          PcmResampler.field_g[0].draw(508, 299);
        } else {
          if (this.field_c.field_e == 1) {
            PcmResampler.field_g[1].draw(508, 387);
          }
        }
        if (param0 != 117) {
          this.field_f = -44;
        }
    }

    private final int findExpansionButtonAtPoint(int param0, int param1, int param2) {
        if (RegistrationAgreementPane.field_K == null) {
          return -1;
        }
        if (param0 >= 508 && param0 < 635 && param2 >= 299 &&
          param2 < 386) {
          return 0;
        }
        if (param0 >= 508 && param0 < 635 && param2 >= 390 &&
          param2 < 475) {
          return 1;
        }
        if (param1 != 11852) {
          field_k = (String[]) null;
        }
        return -1;
    }

    private final void drawVerticalGradientText(int param0, String param1, BitmapFont param2, byte param3, int[] param4, int param5, int param6, int param7) {
        int var9_int = 0;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        java.awt.Component var13 = null;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var9 = null;
        var12 = MinerDisturbance.field_ab;
        try {
          CheckboxWidget.pushRasterTarget((byte) 127);
          for (var9_int = param5; param6 > var9_int; var9_int++) {
            SoftwareRasterizer.setClip(param7, var9_int, param0, 1 + var9_int);
            var10 = param4.length * var9_int / param6;
            var11 = param4[-1 + param4.length - var10];
            param2.drawParagraph(param1, param7, param5, param0, param6, var11, -1, 1, 1, 0);
          }
          PlaceEffluviumOreEditorTool.popRasterTarget(true);
          if (param3 <= 113) {
            var13 = (java.awt.Component) null;
            MembershipExpansionPanel.attachKeyboardListeners((java.awt.Component) null, true);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var9 = decompiledCaughtException;
          stackIn_9_0 = var9;
          stackIn_9_1 = new StringBuilder().append("kd.E(").append(param0).append(',');
          if (param1 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          stackIn_12_1 = ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',');
          if (param2 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          stackIn_15_1 = ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(',').append(param5).append(',').append(param6).append(',').append(param7).append(')').toString());
        }
    }

    final static void initializeLocalHintHistory(byte param0) {
        PlaceMythEditorTool.field_c = new MineHintHistory();
        if (param0 < 22) {
          MembershipExpansionPanel.initializeLocalHintHistory((byte) 62);
        }
    }

    private final void drawScaledGradientText(byte param0, float param1, Sprite param2, int[] param3, BitmapFont param4, int param5, int param6, String param7, int param8, int param9) {
        RuntimeException stackIn_4_0 = null;
        StringBuilder stackIn_4_1 = null;
        String stackIn_5_2 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var11_int = 0;
        RuntimeException var11 = null;
        int var12 = 0;
        Sprite var13 = null;
        int var14 = 0;
        try {
          var11_int = (int)((float)param6 / param1);
          var12 = (int)((float)param8 / param1);
          var14 = 84 % ((42 - param0) / 57);
          var13 = new Sprite(var11_int, var12);
          ArchiveProvider.pushSpriteRasterTarget(var13, 126);
          param2.drawScaled((int)((float)(-param9) / param1), (int)((float)(-param5) / param1), (int)((float)param2.field_y / param1), (int)((float)param2.field_C / param1));
          this.drawVerticalGradientText(var11_int, param7, param4, (byte) 116, param3, 0, var12, 0);
          PlaceEffluviumOreEditorTool.popRasterTarget(true);
          ArchiveProvider.pushSpriteRasterTarget(param2, 127);
          var13.drawScaledAveraged(param9, param5, param6, param8);
          PlaceEffluviumOreEditorTool.popRasterTarget(true);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var11 = decompiledCaughtException;
          stackIn_4_0 = var11;
          stackIn_4_1 = new StringBuilder().append("kd.A(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_5_2 = "null";
          } else {
            stackIn_5_2 = "{...}";
          }
          stackIn_7_1 = ((StringBuilder) (Object) stackIn_4_1).append(stackIn_5_2).append(',');
          if (param3 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          stackIn_10_1 = ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',');
          if (param4 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          stackIn_13_1 = ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',').append(param5).append(',').append(param6).append(',');
          if (param7 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) stackIn_4_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',').append(param8).append(',').append(param9).append(')').toString());
        }
    }

    public static void clearExpansionArtworkAndText(int param0) {
        field_p = null;
        field_b = (String[][]) null;
        field_k = null;
        if (param0 <= 67) {
          java.awt.Component var2 = (java.awt.Component) null;
          MembershipExpansionPanel.attachKeyboardListeners((java.awt.Component) null, true);
        }
        field_r = null;
        field_e = null;
    }

    final int updateExpansionSlidesAndInput(boolean param0, int param1) {
        int var3;
        int var4;
        int var5;
        int var6;
        int var4Lifetime1;
        var6 = MinerDisturbance.field_ab;
        this.field_f = this.field_f + 65536;
        while (MineAchievementMenu.multiplyFixedPoint16(4316, this.field_f, IntrusiveNodeHashTable.field_d) >= 65536) {
          this.field_t = this.field_t + 1;
          this.field_f = this.field_f - IntrusiveNodeHashTable.field_d;
        }
        var3 = -1;
        if (param1 != 1) {
          return 78;
        }
        if (null != this.field_l) {
          var3 = this.field_l.length;
        }
        if (var3 != -1) {
          boolean decompiledFrameRemainder0 = true;
          if (this.field_n < IntrusiveNodeHashTable.field_i) {
            this.field_n = this.field_n + 1;
            if (IntrusiveNodeHashTable.field_g < this.field_n && (null == this.field_l ||
              this.field_l[this.field_s] == null)) {
              this.field_n = this.field_n - 1;
              decompiledFrameRemainder0 = false;
            }
            else {
              if (this.field_n >= IntrusiveNodeHashTable.field_i &&
                this.field_l[(1 + this.field_s) % var3] == null) {
                this.field_n = this.field_n - 1;
              }
            }
          }
          if (this.field_n >= IntrusiveNodeHashTable.field_i) {
            this.field_d = this.field_s;
            if (this.field_o) {
              this.field_s = this.field_s + 1;
              if (this.field_s >= var3) {
                this.field_s = this.field_s - var3;
              }
            } else {
              this.field_s = this.field_s - 1;
              if (0 > this.field_s) {
                this.field_s = this.field_s + var3;
              }
            }
            this.field_n = this.field_n - IntrusiveNodeHashTable.field_i;
          }
          if (IntrusiveNodeHashTable.field_g < this.field_n) {
            this.field_o = true;
          }
        }
        if (DialogFadeOutState.field_d != null) {
          var4 = 0;
          if (ContentTransitionDialog.field_ab != 0 &&
            257 < GameAppletShell.field_e &&
            GameAppletShell.field_e < 290) {
            if (TintedButtonRenderer.field_w > 9 &&
              82 > TintedButtonRenderer.field_w) {
              var4 = 1;
              this.field_o = false;
              this.field_n = IntrusiveNodeHashTable.field_i;
            }
            if (TintedButtonRenderer.field_w > 558 &&
              TintedButtonRenderer.field_w < 631) {
              this.field_o = true;
              this.field_n = IntrusiveNodeHashTable.field_i;
              var4 = 1;
            }
          }
          if (var4 == 0 &&
            IntrusiveNodeHashTable.field_g < this.field_n &&
            GameAppletShell.field_e > 257 &&
            290 > GameAppletShell.field_e) {
            if (RasterTargetSnapshot.field_w > 9 &&
              82 > RasterTargetSnapshot.field_w) {
              this.field_n = IntrusiveNodeHashTable.field_g;
            }
            if (558 < RasterTargetSnapshot.field_w &&
              631 > RasterTargetSnapshot.field_w) {
              this.field_n = IntrusiveNodeHashTable.field_g;
            }
          }
        }
        if (!param0) {
          return 0;
        }
        this.field_c.updatePointerSelection(this.findExpansionButtonAtPoint(RasterTargetSnapshot.field_w, 11852, NodeHashTableIterator.field_e), this.findExpansionButtonAtPoint(TintedButtonRenderer.field_w, 11852, GameAppletShell.field_e), param1 ^ -2);
        var4Lifetime1 = 0;
        if (this.field_c.isClickOrConfirmRequested(true)) {
          if (this.field_c.field_e == 0) {
            var4Lifetime1 = 1;
          }
          if (this.field_c.field_e == 1) {
            return 2;
          }
        }
        if (ClientException.field_e) {
          while (PrintMineValueAction.pollKeyboardEvent((byte) 38)) {
            var5 = this.handleExpansionKeyboardInput(param1 + 0);
            if (var5 == 0) {
              continue;
            }
            return var5;
          }
        }
        if (var4Lifetime1 == 0) {
          return 0;
        }
        this.openExpansionSubscriptionPage((byte) -72);
        return 3;
    }

    MembershipExpansionPanel(java.applet.Applet param0, String param1, IndexedSprite[] param2, String[] param3) {
        this.field_f = 0;
        this.field_o = true;
        this.field_t = 0;
        try {
          this.configureMembershipExpansionPanel(true, param1, param0, true, param2, param3);
        } catch (RuntimeException runtimeException) {
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) runtimeException), "kd.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + (param2 != null ? "{...}" : "null") + ',' + (param3 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_b = new String[][]{new String[]{"Do not touch the lava or you will die! Lava rises quickly, so start making your way to the exit. Pools of water slow the lava, so try to leave them intact"}};
        field_e = "Play free version";
        field_p = new AccountRequestState();
        field_k = new String[]{"Waiting for text", "Warte auf Text", "En attente du texte", "Aguardando textos", "Op tekst wachten", "Esperando a texto"};
    }
}
