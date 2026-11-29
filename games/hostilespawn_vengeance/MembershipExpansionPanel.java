/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MembershipExpansionPanel {
    private int field_t;
    private int field_o;
    private RgbSprite field_e;
    private RgbSprite field_h;
    private MenuSelectionInput field_u;
    private int field_b;
    private String[] field_a;
    private int field_s;
    private boolean field_j;
    private String field_n;
    static int[] field_w;
    private int field_v;
    private int field_f;
    private IndexedSprite[] field_p;
    static int[] field_y;
    private RgbSprite field_i;
    static int[] field_g;
    static String field_x;
    static String field_A;
    static RgbSprite field_d;
    static AccountRequestState field_q;
    static int field_z;
    static String field_k;
    static int[] field_c;
    static String field_m;
    static RawPcmStream field_l;
    static RgbSprite field_r;

    final int updateSlideshowAndInput(int param0, boolean param1) {
        int var3;
        int var4;
        int var5;
        int var6;
        int var4Lifetime1;
        var6 = HostileSpawn.field_I ? 1 : 0;
        this.field_s = this.field_s + 65536;
        while (DualLinkDeque.multiplyFixed16(65535, ActiveMissionAndAudioState.field_d, this.field_s) >= 65536) {
          this.field_v = this.field_v + 1;
          this.field_s = this.field_s - ActiveMissionAndAudioState.field_d;
        }
        var3 = param0;
        if (null != this.field_p) {
          var3 = this.field_p.length;
        }
        if (var3 != -1) {
          boolean decompiledFrameRemainder0 = true;
          if (this.field_f < ActiveMissionAndAudioState.field_h) {
            this.field_f = this.field_f + 1;
            if (this.field_f > ActiveMissionAndAudioState.field_k && (null == this.field_p ||
              null == this.field_p[this.field_b])) {
              this.field_f = this.field_f - 1;
              decompiledFrameRemainder0 = false;
            }
            else {
              if (this.field_f >= ActiveMissionAndAudioState.field_h &&
                null == this.field_p[(1 + this.field_b) % var3]) {
                this.field_f = this.field_f - 1;
              }
            }
          }
          if (ActiveMissionAndAudioState.field_h <= this.field_f) {
            this.field_o = this.field_b;
            this.field_f = this.field_f - ActiveMissionAndAudioState.field_h;
            if (!this.field_j) {
              this.field_b = this.field_b - 1;
              if (this.field_b < 0) {
                this.field_b = this.field_b + var3;
              }
            } else {
              this.field_b = this.field_b + 1;
              if (this.field_b >= var3) {
                this.field_b = this.field_b - var3;
              }
            }
          }
          if (this.field_f > ActiveMissionAndAudioState.field_k) {
            this.field_j = true;
          }
        }
        if (CursorNodeHashTable.field_b != null) {
          var4 = 0;
          if (LogoMesh.field_o != 0 &&
            257 < HuffmanDecoder.field_b &&
            HuffmanDecoder.field_b < 290) {
            if (HudTextAndScoreLookupSupport.field_a > 9 &&
              82 > HudTextAndScoreLookupSupport.field_a) {
              this.field_f = ActiveMissionAndAudioState.field_h;
              var4 = 1;
              this.field_j = false;
            }
            if (558 < HudTextAndScoreLookupSupport.field_a &&
              HudTextAndScoreLookupSupport.field_a < 631) {
              var4 = 1;
              this.field_f = ActiveMissionAndAudioState.field_h;
              this.field_j = true;
            }
          }
          if (var4 == 0 &&
            ActiveMissionAndAudioState.field_k < this.field_f &&
            HuffmanDecoder.field_b > 257 &&
            HuffmanDecoder.field_b < 290) {
            if (MousePositionAndCp1252Input.field_c > 9 &&
              MousePositionAndCp1252Input.field_c < 82) {
              this.field_f = ActiveMissionAndAudioState.field_k;
            }
            if (MousePositionAndCp1252Input.field_c > 558 &&
              631 > MousePositionAndCp1252Input.field_c) {
              this.field_f = ActiveMissionAndAudioState.field_k;
            }
          }
        }
        if (!param1) {
          return 0;
        }
        this.field_u.updatePointerSelection((byte) -127, this.findButtonAtPoint(MousePositionAndCp1252Input.field_c, CachedArchiveSource.field_m, -1300), this.findButtonAtPoint(HudTextAndScoreLookupSupport.field_a, HuffmanDecoder.field_b, -1300));
        var4Lifetime1 = 0;
        if (this.field_u.isActivationRequested(0)) {
          if (0 == this.field_u.field_f) {
            var4Lifetime1 = 1;
          }
          if (this.field_u.field_f == 1) {
            return 2;
          }
        }
        if (TormentMissionScript.field_e) {
          while (AlphaWidgetContainer.pollKeyboardEvent((byte) -100)) {
            var5 = this.handleKeyboardSelection(true);
            if (var5 != 0) {
              return var5;
            }
          }
        }
        if (var4Lifetime1 == 0) {
          return 0;
        }
        this.openMembershipLink((byte) -36);
        return 3;
    }

    private final int handleKeyboardSelection(boolean param0) {
        this.field_u.handlePreviousNextKey(0);
        if (this.field_u.isActivationRequested(0)) {
          if (0 == this.field_u.field_f) {
            this.openMembershipLink((byte) -36);
            return 3;
          }
          if (this.field_u.field_f == 1) {
            return 1;
          }
        }
        if (InfestStationMissionScript.field_e == 13) {
          return 1;
        }
        if (!param0) {
          return -53;
        }
        return 0;
    }

    public static void clearStaticReferences(int param0) {
        field_q = null;
        field_g = null;
        field_y = null;
        int var1 = -97 % ((68 - param0) / 55);
        field_x = null;
        field_d = null;
        field_w = null;
        field_A = null;
        field_c = null;
        field_m = null;
        field_k = null;
        field_l = null;
        field_r = null;
    }

    private final void drawVerticalGradientText(int param0, int[] param1, int param2, String param3, int param4, int param5, BitmapFont param6, int param7) {
        int discarded$0 = 0;
        int var9_int = 0;
        int var10 = 0;
        int var11 = 0;
        int var12 = HostileSpawn.field_I ? 1 : 0;
        try {
          LogoMesh.pushRasterState(511);
          if (param4 != 1) {
            discarded$0 = this.handleKeyboardSelection(false);
          }
          for (var9_int = param2; var9_int < param5; var9_int++) {
            SoftwareRasterizer.setClip(param0, var9_int, param7, var9_int + 1);
            var10 = var9_int * param1.length / param5;
            var11 = param1[-1 + (param1.length - var10)];
            param6.drawParagraph(param3, param0, param2, param7, param5, var11, -1, 1, 1, 0);
          }
          RasterAndMixerState.popRasterState(false);
        } catch (RuntimeException runtimeException) {
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) runtimeException), "e.K(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + (param3 != null ? "{...}" : "null") + ',' + param4 + ',' + param5 + ',' + (param6 != null ? "{...}" : "null") + ',' + param7 + ')');
        }
    }

    final static void updateBrowserNavigationLinks(int param0, java.applet.Applet param1) {
        try {
          RuntimeException stackIn_8_0 = null;
          StringBuilder stackIn_8_1 = null;
          String stackIn_9_2 = null;
          Throwable decompiledCaughtException = null;
          Throwable var2 = null;
          RuntimeException var2_ref = null;
          String var3 = null;
          java.net.URL var4 = null;
          try {
            try {
              var4 = param1.getCodeBase();
              var3 = ByteStorage.addUpdatedSessionParameters(param1, true, var4).getFile();
              JavaScriptBridge.callWithArguments(param1, new Object[]{"home", var3 + "home.ws"}, "updatelinks", -13730);
              JavaScriptBridge.callWithArguments(param1, new Object[]{"gamelist", var3 + "togamelist.ws"}, "updatelinks", param0 ^ -28622);
              JavaScriptBridge.callWithArguments(param1, new Object[]{"serverlist", var3 + "toserverlist.ws"}, "updatelinks", -13730);
              JavaScriptBridge.callWithArguments(param1, new Object[]{"options", var3 + "options.ws"}, "updatelinks", -13730);
              if (param0 != 23148) {
                field_z = 29;
              }
              JavaScriptBridge.callWithArguments(param1, new Object[]{"terms", var3 + "terms.ws"}, "updatelinks", -13730);
              JavaScriptBridge.callWithArguments(param1, new Object[]{"privacy", var3 + "privacy.ws"}, "updatelinks", param0 - 36878);
            } catch (java.lang.Throwable decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var2 = decompiledCaughtException;
            }
            return;
          } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            var2_ref = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_8_0 = var2_ref;
            stackIn_8_1 = new StringBuilder().append("e.B(").append(param0).append(',');
            if (param1 == null) {
              stackIn_9_2 = "null";
            } else {
              stackIn_9_2 = "{...}";
            }
            throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    private final void drawSlideshow(int param0) {
        IndexedSprite var2;
        int var3;
        int var4;
        int var5;
        IndexedSprite var6;
        IndexedSprite var7;
        IndexedSprite var2Lifetime1;
        var5 = HostileSpawn.field_I ? 1 : 0;
        if (this.field_p == null) {
          if (AudioChannelLevels.field_e != null) {
            AudioChannelLevels.field_e.drawParagraph(Base37AccountNames.field_e, 9, 58, 622, 196, 16754688, -1, 1, 1, 0);
          }
          return;
        }
        var6 = this.field_p[this.field_b];
        var2 = var6;
        if (var2 != null) {
          var6.drawOpaque(9, 58);
        } else {
          if (AudioChannelLevels.field_e != null) {
            AudioChannelLevels.field_e.drawParagraph(Base37AccountNames.field_e, 9, 58, 622, 196, 16754688, -1, 1, 1, 0);
          }
        }
        if (param0 != 9) {
          return;
        }
        if (ActiveMissionAndAudioState.field_k > this.field_f) {
          var7 = this.field_p[this.field_o];
          var2Lifetime1 = var7;
          if (var2Lifetime1 != null) {
            var3 = this.field_f * (var7.field_i + 60) / ActiveMissionAndAudioState.field_k;
            var4 = var3 - 30;
            if (!this.field_j) {
              TextIdentifierCredentials.drawIndexedSpriteWithHorizontalAlphaGradient(256 * (-var4 + var7.field_i) / 30, param0 + 108, var7, 9, var4 * -256 / 30, 58);
            } else {
              TextIdentifierCredentials.drawIndexedSpriteWithHorizontalAlphaGradient(var4 * -256 / 30, 126, var2Lifetime1, 9, 256 * (-var4 + var7.field_i) / 30, 58);
            }
          }
        }
        return;
    }

    private final int findButtonAtPoint(int param0, int param1, int param2) {
        if (null == ModalDialogUiState.field_g) {
          return -1;
        }
        if (param0 >= 508 &&
          param0 < 635 &&
          param1 >= 299 &&
          386 > param1) {
          return 0;
        }
        if (param2 != -1300) {
          return -46;
        }
        if (param0 >= 508 && 635 > param0 && param1 >= 390 &&
          param1 < 475) {
          return 1;
        }
        return -1;
    }

    private final void drawScaledGradientText(int param0, int param1, int[] param2, BitmapFont param3, int param4, String param5, float param6, int param7, RgbSprite param8, int param9) {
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
        RgbSprite var13 = null;
        try {
          var11_int = (int)((float)param9 / param6);
          var12 = (int)((float)param1 / param6);
          var13 = new RgbSprite(var11_int, var12);
          RasterAndKeyboardOperations.pushSpriteRaster(var13, param4 - 120);
          param8.drawScaled((int)((float)(-param7) / param6), (int)((float)(-param0) / param6), (int)((float)param8.field_z / param6), (int)((float)param8.field_A / param6));
          this.drawVerticalGradientText(param4, param2, 0, param5, 1, var12, param3, var11_int);
          RasterAndMixerState.popRasterState(false);
          RasterAndKeyboardOperations.pushSpriteRaster(param8, -128);
          var13.drawDownscaledAreaAveraged(param7, param0, param9, param1);
          RasterAndMixerState.popRasterState(false);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var11 = decompiledCaughtException;
          stackIn_4_0 = var11;
          stackIn_4_1 = new StringBuilder().append("e.F(").append(param0).append(',').append(param1).append(',');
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
          stackIn_10_1 = ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',').append(param4).append(',');
          if (param5 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          stackIn_13_1 = ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',').append(param6).append(',').append(param7).append(',');
          if (param8 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_4_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',').append(param9).append(')').toString());
        }
    }

    private final void openMembershipLink(byte param0) {
        try {
          if (param0 != -36) {
            BitmapFont var3 = (BitmapFont) null;
            this.drawVerticalGradientText(-82, (int[]) null, -17, (String) null, -50, 44, (BitmapFont) null, 100);
          }
          HostileSpawn.openSubscriptionPage(BufferedRandomAccessFile.getActiveApplet(param0 ^ 35), -53);
        } catch (Exception exception) {
          exception.printStackTrace();
        }
    }

    private final void configurePanel(IndexedSprite[] param0, String param1, String[] param2, java.applet.Applet param3, int param4, boolean param5) {
        String var7 = null;
        RuntimeException stackIn_13_0 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        StringBuilder stackIn_19_1 = null;
        String stackIn_20_2 = null;
        StringBuilder stackIn_22_1 = null;
        String stackIn_23_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var7_ref = null;
        int var8 = 0;
        try {
          var7 = param3.getParameter("currency");
          if (var7 != null &&
            TextInputField.isDecimalInteger((byte) 90, (CharSequence) ((Object) var7))) {
            this.field_t = TextFieldValidator.parseDecimalInteger(87, (CharSequence) ((Object) var7));
          } else {
            this.field_t = 2;
          }
          this.field_n = param1;
          this.field_u = new MenuSelectionInput(2);
          this.field_p = param0;
          var8 = 22 % ((28 - param4) / 47);
          this.field_a = param2;
          if (this.field_p != null &&
            this.field_p.length >= 3) {
            TormentMissionScript.field_e = param5;
            return;
          }
          throw new IllegalArgumentException("");
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7_ref = decompiledCaughtException;
          stackIn_13_0 = var7_ref;
          stackIn_13_1 = new StringBuilder().append("e.I(");
          if (param0 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          stackIn_16_1 = ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',');
          if (param1 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          stackIn_19_1 = ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(',');
          if (param2 == null) {
            stackIn_20_2 = "null";
          } else {
            stackIn_20_2 = "{...}";
          }
          stackIn_22_1 = ((StringBuilder) (Object) stackIn_19_1).append(stackIn_20_2).append(',');
          if (param3 == null) {
            stackIn_23_2 = "null";
          } else {
            stackIn_23_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_13_0), ((StringBuilder) (Object) stackIn_22_1).append(stackIn_23_2).append(',').append(param4).append(',').append(param5).append(')').toString());
        }
    }

    final void resetSlideshowAndSelection(byte param0, boolean param1) {
        this.field_s = 0;
        this.field_b = 0;
        this.field_f = ActiveMissionAndAudioState.field_k;
        this.field_v = 0;
        if (param0 > -37) {
          java.applet.Applet var4 = (java.applet.Applet) null;
          MembershipExpansionPanel.updateBrowserNavigationLinks(103, (java.applet.Applet) null);
        }
        this.field_u.initializeSelection(param1, 0, this.findButtonAtPoint(MousePositionAndCp1252Input.field_c, CachedArchiveSource.field_m, -1300), -1);
    }

    private final void buildPanelTextSprites(int param0) {
        int var2;
        int var3;
        RgbSprite var5;
        String var6;
        String var7;
        int[] var8;
        int[] var9;
        int[] var10;
        int[] var11;
        if (null == this.field_i &&
          RadialSelectorRenderer.field_e != null) {
          this.field_i = new RgbSprite(622, 47);
          RasterAndKeyboardOperations.pushSpriteRaster(this.field_i, -119);
          SoftwareRasterizer.fillRectangleVerticalGradient(0, 0, 622, 47, 4540749, 65793);
          var2 = 16448250;
          var3 = 10068666;
          var11 = AccountCreationResultPanel.buildColorRamp(true, var2, var3);
          var10 = var11;
          var9 = var10;
          this.drawVerticalGradientText(0, var11, 0, this.field_n, 1, 47, RadialSelectorRenderer.field_e, 622);
          RasterAndMixerState.popRasterState(false);
          this.field_e = new RgbSprite(475, 24);
          this.drawScaledGradientText(-4, 24, var9, RadialSelectorRenderer.field_e, 0, ClientAwtAndPacketSupport.field_f, 0.75f, 0, this.field_e, 475);
          var8 = AccountCreationResultPanel.buildColorRamp(true, 526344, 526344);
          var5 = new RgbSprite(121, 122);
          RasterAndKeyboardOperations.pushSpriteRaster(var5, -121);
          SoftwareRasterizer.fillRectangleVerticalGradient(0, 0, var5.field_z, var5.field_A / 2, 16180917, 16306250);
          SoftwareRasterizer.fillRectangleVerticalGradient(0, var5.field_A / 2, var5.field_z, var5.field_A, 16306250, 15568919);
          var6 = FullscreenFocusCanvas.field_b;
          var7 = ArchiveSourceManager.field_m;
          this.drawScaledGradientText(-16, var5.field_A, var8, RadialSelectorRenderer.field_e, 0, var6, 0.5f, param0, var5, var5.field_z);
          this.drawScaledGradientText(20, var5.field_A, var8, RadialSelectorRenderer.field_e, param0 + 0, var7, 0.5f, 0, var5, var5.field_z);
          this.drawScaledGradientText(var5.field_A / 2 - RadialSelectorRenderer.field_e.field_y + 12, var5.field_A / 3, var8, RadialSelectorRenderer.field_e, 0, LoginPanel.field_E[this.field_t], 0.699999988079071f, 0, var5, var5.field_z);
          RasterAndMixerState.popRasterState(false);
          this.field_h = new RgbSprite(121, 122);
          RasterAndKeyboardOperations.pushSpriteRaster(this.field_h, -126);
          var5.drawRotated(this.field_h.field_z / 2, this.field_h.field_A / 2, -2048, 4096);
          RasterAndMixerState.popRasterState(false);
          return;
        }
    }

    final void drawExpansionPanel(byte param0) {
        int var2;
        int var3;
        int var4;
        int var2Lifetime1;
        int var2Lifetime2;
        int var3Lifetime1;
        var4 = HostileSpawn.field_I ? 1 : 0;
        SoftwareRasterizer.fillRectangleVerticalGradient(9, 9, 622, 47, 4540749, 65793);
        if (param0 != -67) {
          this.drawExpansionPanel((byte) 85);
        }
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
          SoftwareRasterizer.fillRectangle(508, var3Lifetime1 + 42, 127, 42, 12410);
          var3Lifetime1 += 91;
          var2Lifetime1++;
        }
        this.drawSlideshow(9);
        if (null != AccountNameAndMenuSupport.field_c &&
          AccountNameAndMenuSupport.field_c.ensureIndexLoaded(-15879) &&
          AccountNameAndMenuSupport.field_c.tryLoadGroupByName(-8088, "members_expansion_screen") &&
          AccountNameAndMenuSupport.field_c.tryLoadGroupByName(-8088, "arialish12") &&
          AccountNameAndMenuSupport.field_c.tryLoadGroupByName(-8088, "pump32") &&
          PendingServerRequest.field_i != null &&
          PendingServerRequest.field_i.ensureIndexLoaded(-15879) &&
          PendingServerRequest.field_i.tryLoadGroupByName(-8088, "arialish12") &&
          PendingServerRequest.field_i.tryLoadGroupByName(param0 ^ 8149, "pump32")) {
          ModalDialogUiState.field_g = SceneryObject.loadNamedIndexedSprite("members_expansion_screen", param0 + 67, "frame", AccountNameAndMenuSupport.field_c);
          CursorNodeHashTable.field_b = MouseInput.loadNamedSprite("members_expansion_screen", param0 + 181, "arrow", AccountNameAndMenuSupport.field_c);
          AudioChannelLevels.field_e = ArchiveIndex.loadNamedCoverageFont("arialish12", PendingServerRequest.field_i, 84, AccountNameAndMenuSupport.field_c, "");
          RadialSelectorRenderer.field_e = ScrollableMenuPane.loadNamedColorBitmapFont(AccountNameAndMenuSupport.field_c, 126, "", PendingServerRequest.field_i, "pump32");
          FullscreenFocusCanvas.field_j = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("members_expansion_screen", "benefit_orbs", AccountNameAndMenuSupport.field_c, false);
          DropTargetWidgetContainer.field_D = SpriteLoadingAndHighscoreSupport.loadNamedRgbSprite("members_expansion_screen", "button_text", AccountNameAndMenuSupport.field_c, false);
          InvasionMissionScript.field_h = DelayedPacket.loadNamedRgbSprites(AccountNameAndMenuSupport.field_c, param0 ^ -49, "members_expansion_screen", "button_highlights");
          PendingServerRequest.field_i = null;
          AccountNameAndMenuSupport.field_c = null;
        }
        this.buildPanelTextSprites(param0 + 67);
        if (ModalDialogUiState.field_g == null) {
          return;
        }
        this.field_h.draw(376, 339);
        this.field_i.draw(9, 9);
        ModalDialogUiState.field_g.drawOpaque(0, 0);
        if (null != CursorNodeHashTable.field_b) {
          CursorNodeHashTable.field_b.draw(9, 257);
          CursorNodeHashTable.field_b.drawFlippedHorizontal(558, 257);
          if (CachedArchiveSource.field_m > 257 &&
            CachedArchiveSource.field_m < 290) {
            var2Lifetime2 = 40 + (40 * TextIdentifierCredentials.sampleMenuSineTable(this.field_v << 4, false) >> 16);
            if (var2Lifetime2 > 0) {
              if (MousePositionAndCp1252Input.field_c > 9 &&
                82 > MousePositionAndCp1252Input.field_c) {
                CursorNodeHashTable.field_b.drawAdditive(8, 256, var2Lifetime2);
                CursorNodeHashTable.field_b.drawAdditive(10, 256, var2Lifetime2);
                CursorNodeHashTable.field_b.drawAdditive(8, 258, var2Lifetime2);
                CursorNodeHashTable.field_b.drawAdditive(10, 258, var2Lifetime2);
              } else {
                if (MousePositionAndCp1252Input.field_c > 558 &&
                  MousePositionAndCp1252Input.field_c < 631) {
                  CursorNodeHashTable.field_b.flipHorizontal();
                  CursorNodeHashTable.field_b.drawAdditive(557, 256, var2Lifetime2);
                  CursorNodeHashTable.field_b.drawAdditive(559, 256, var2Lifetime2);
                  CursorNodeHashTable.field_b.drawAdditive(557, 258, var2Lifetime2);
                  CursorNodeHashTable.field_b.drawAdditive(559, 258, var2Lifetime2);
                  CursorNodeHashTable.field_b.flipHorizontal();
                }
              }
            }
          }
        }
        this.field_e.draw(16, 302);
        AudioChannelLevels.field_e.drawParagraph(this.field_a[this.field_b], 9, 257, 622, 33, 16754688, -1, 1, 1, 0);
        FullscreenFocusCanvas.field_j.draw(30, 330);
        AudioChannelLevels.field_e.drawParagraph(TextHotspotBounds.field_n[0], 17, 428, 111, 35, 16754688, -1, 1, 1, 0);
        AudioChannelLevels.field_e.drawParagraph(TextHotspotBounds.field_n[1], 138, 428, 111, 35, 16754688, -1, 1, 1, 0);
        AudioChannelLevels.field_e.drawParagraph(TextHotspotBounds.field_n[2], 259, 428, 111, 35, 16754688, -1, 1, 1, 0);
        DropTargetWidgetContainer.field_D.draw((127 - DropTargetWidgetContainer.field_D.field_u) / 2 + 508, 315);
        if (this.field_u.field_f != 0) {
          if (this.field_u.field_f == 1) {
            InvasionMissionScript.field_h[1].draw(508, 387);
          }
        } else {
          InvasionMissionScript.field_h[0].draw(508, 299);
        }
    }

    MembershipExpansionPanel(java.applet.Applet param0, String param1, IndexedSprite[] param2, String[] param3) {
        this.field_j = true;
        this.field_s = 0;
        this.field_v = 0;
        try {
          this.configurePanel(param2, param1, param3, param0, -82, true);
        } catch (RuntimeException runtimeException) {
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) runtimeException), "e.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + (param2 != null ? "{...}" : "null") + ',' + (param3 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        int var0_int = 0;
        int[] var1 = null;
        int var2 = 0;
        field_w = MusicPatch.newEightIntArray(false);
        field_y = MusicPatch.newEightIntArray(false);
        field_g = MusicPatch.newEightIntArray(false);
        for (var0_int = 18; var0_int < 42; var0_int++) {
          var1 = field_w;
          var2 = var0_int;
          var1[var2 >> 5] = AccountValidationError.bitwiseOr(var1[var2 >> 5], 1 << PcmOutputWorker.bitwiseAnd(var2, 31));
        }
        int[] var17 = field_y;
        int[] var3 = var17;
        int[] var0 = var3;
        var0[0] = AccountValidationError.bitwiseOr(var17[0], 131072);
        int[] var18 = field_y;
        int[] var4 = var18;
        var0 = var4;
        var0[0] = AccountValidationError.bitwiseOr(var18[0], 1073741824);
        int[] var19 = field_y;
        int[] var5 = var19;
        var0 = var5;
        var0[1] = AccountValidationError.bitwiseOr(var19[1], 1);
        int[] var20 = field_g;
        int[] var6 = var20;
        var0 = var6;
        var0[0] = AccountValidationError.bitwiseOr(var20[0], 262144);
        int[] var21 = field_g;
        int[] var7 = var21;
        var0 = var7;
        var0[0] = AccountValidationError.bitwiseOr(var21[0], 2097152);
        int[] var22 = field_g;
        int[] var8 = var22;
        var0 = var8;
        var0[0] = AccountValidationError.bitwiseOr(var22[0], 4194304);
        int[] var23 = field_g;
        int[] var9 = var23;
        var0 = var9;
        var0[0] = AccountValidationError.bitwiseOr(var23[0], 8388608);
        int[] var24 = field_g;
        int[] var10 = var24;
        var0 = var10;
        var0[0] = AccountValidationError.bitwiseOr(var24[0], 16777216);
        int[] var25 = field_g;
        int[] var11 = var25;
        var0 = var11;
        var0[0] = AccountValidationError.bitwiseOr(var25[0], 33554432);
        int[] var26 = field_g;
        int[] var12 = var26;
        var0 = var12;
        var0[0] = AccountValidationError.bitwiseOr(var26[0], 67108864);
        int[] var27 = field_g;
        int[] var13 = var27;
        var0 = var13;
        var0[0] = AccountValidationError.bitwiseOr(var27[0], 134217728);
        int[] var28 = field_g;
        int[] var14 = var28;
        var0 = var14;
        var0[0] = AccountValidationError.bitwiseOr(var28[0], 268435456);
        int[] var29 = field_g;
        int[] var15 = var29;
        var0 = var15;
        var0[0] = AccountValidationError.bitwiseOr(var29[0], 536870912);
        int[] var30 = field_g;
        int[] var16 = var30;
        var0 = var16;
        var0[0] = AccountValidationError.bitwiseOr(var30[0], -2147483648);
        field_x = "Create your own free Jagex account";
        field_A = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789!#$%&'*+-/=?^_{}~";
        field_z = 0;
        field_q = new AccountRequestState();
        field_m = "Check the shuttle bays for a way off the station.";
        field_c = new int[]{41, 327, 41};
        field_k = "These reactor detonations are destabilising the level. I'd better not blow up any more.";
        field_l = null;
    }
}
