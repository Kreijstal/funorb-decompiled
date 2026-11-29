/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class RegistrationAgreementPane extends DequeWidgetContainer implements TextHotspotListener, WidgetActivationListener {
    static int field_J;
    static int field_P;
    private AccountCreationResultPanel field_Q;
    private RichTextWidget field_N;
    private InteractiveWidget field_K;
    static boolean[][][] field_O;
    static String field_L;
    static ResourceArchive field_M;

    private final String getAgreementLinkClosingTag(int param0) {
        if (param0 <= 27) {
          this.field_Q = (AccountCreationResultPanel) null;
        }
        return "</col></u>";
    }

    final static void prepareMenuBackground(int param0, boolean param1) {
        int var2;
        int var3;
        int var4;
        int var5;
        int var6;
        int var7;
        Object var8;
        int var9;
        Sprite var10;
        int var2Lifetime1;
        int var2Lifetime2;
        int var2Lifetime3;
        int var2Lifetime4;
        int var3Lifetime1;
        int var3Lifetime2;
        int var3Lifetime3;
        int var3Lifetime4;
        int var4Lifetime1;
        int var4Lifetime2;
        int var4Lifetime3;
        int var5Lifetime1;
        int var5Lifetime2;
        int var5Lifetime3;
        var9 = TorChallenge.field_F ? 1 : 0;
        if (null != DraggableWidgetContainer.field_N) {
          DraggableWidgetContainer.field_N.bindAsRenderTarget();
          SoftwareRasterizer.clearRaster();
        } else {
          DraggableWidgetContainer.field_N = new Sprite(640, 480);
          DraggableWidgetContainer.field_N.bindAsRenderTarget();
        }
        if (3 != param0) {
          if (DualLinkNodeDeque.field_h == null) {
            RankingQuery.buildMenuBorderSprites((byte) 102);
          }
          SecondaryNodeDequeIterator.drawMenuBorder(52);
        } else {
          param0 = 0;
        }
        var2 = TowerWallArtwork.field_f[0];
        var3 = TowerWallArtwork.field_f[1];
        var5 = TowerWallArtwork.field_f[3];
        var4 = TowerWallArtwork.field_f[2];
        QuickChatPhraseArchive.drawNineSliceIntoSprite(DraggableWidgetContainer.field_N, InteractiveWidget.field_L, var3, var5, var2, var4, (byte) -55);
        if (param0 != 0 &&
          param0 != 1) {
          if (param0 == 2) {
            var3Lifetime1 = IsaacRandom.field_i[1];
            var5Lifetime1 = IsaacRandom.field_i[3];
            var4Lifetime1 = IsaacRandom.field_i[2];
            var2Lifetime1 = IsaacRandom.field_i[0];
            QuickChatPhraseArchive.drawNineSliceIntoSprite(DraggableWidgetContainer.field_N, InteractiveWidget.field_L, var3Lifetime1, var5Lifetime1, var2Lifetime1, var4Lifetime1, (byte) -55);
          }
        } else {
          var4Lifetime1 = GameSocketAndScoreSupport.field_b[2];
          var3Lifetime1 = GameSocketAndScoreSupport.field_b[1];
          var2Lifetime1 = GameSocketAndScoreSupport.field_b[0];
          var5Lifetime1 = GameSocketAndScoreSupport.field_b[3];
          QuickChatPhraseArchive.drawNineSliceIntoSprite(DraggableWidgetContainer.field_N, InteractiveWidget.field_L, var3Lifetime1, var5Lifetime1, var2Lifetime1, var4Lifetime1, (byte) -55);
        }
        var4Lifetime2 = LocalizedClientText.field_e[2];
        if (!param1) {
          field_L = (String) null;
        }
        var2Lifetime2 = LocalizedClientText.field_e[0];
        var5Lifetime2 = LocalizedClientText.field_e[3];
        var3Lifetime2 = LocalizedClientText.field_e[1];
        var10 = new Sprite(1 + var4Lifetime2 / 2, var5Lifetime2);
        QuickChatPhraseArchive.drawNineSliceIntoSprite(var10, MarkedSliderRenderer.field_h, 0, var5Lifetime2, 0, var4Lifetime2 / 2 + 1, (byte) -55);
        DraggableWidgetContainer.field_N.bindAsRenderTarget();
        var10.drawTransparent(var2Lifetime2, var3Lifetime2);
        var10.drawFlippedHorizontal(var2Lifetime2 + var4Lifetime2 / 2 - 2, var3Lifetime2);
        var7 = CachedArchiveSource.field_t[CommonInterfaceAssets.field_c].fullHeight;
        var6 = CachedArchiveSource.field_t[CommonInterfaceAssets.field_c].fullWidth;
        var8 = null;
        CachedArchiveSource.field_t[CommonInterfaceAssets.field_c].drawTransparent(var2Lifetime2 + (-var6 + var4Lifetime2 / 2) / 2 + 2, (var5Lifetime2 - var7) / 2 + var3Lifetime2);
        if (0 != param0 &&
          param0 != 2) {
          if (param0 == 1) {
            var3Lifetime3 = ArchiveSourceManager.field_a[1];
            var2Lifetime3 = ArchiveSourceManager.field_a[0];
            var4Lifetime3 = ArchiveSourceManager.field_a[2];
            var5Lifetime3 = ArchiveSourceManager.field_a[3];
            QuickChatPhraseArchive.drawNineSliceIntoSprite(DraggableWidgetContainer.field_N, InteractiveWidget.field_L, var3Lifetime3, var5Lifetime3, var2Lifetime3, var4Lifetime3, (byte) -55);
          }
        } else {
          var3Lifetime3 = ValidatedTextField.field_eb[CommonInterfaceAssets.field_c][1];
          var2Lifetime3 = ValidatedTextField.field_eb[CommonInterfaceAssets.field_c][0];
          DraggableWidgetContainer.field_N.bindAsRenderTarget();
          RasterStateAndInterfaceResources.field_f[CommonInterfaceAssets.field_c][0].drawTransparent(var2Lifetime3, var3Lifetime3);
          IterableNodeHashTable.field_h = new Sprite(RasterStateAndInterfaceResources.field_f[CommonInterfaceAssets.field_c][1].fullWidth, RasterStateAndInterfaceResources.field_f[CommonInterfaceAssets.field_c][1].fullHeight);
          LoginAndClientSupport.field_a = new Sprite(RasterStateAndInterfaceResources.field_f[CommonInterfaceAssets.field_c][1].fullWidth, RasterStateAndInterfaceResources.field_f[CommonInterfaceAssets.field_c][1].fullHeight);
          IterableNodeHashTable.field_h.bindAsRenderTarget();
          RasterStateAndInterfaceResources.field_f[CommonInterfaceAssets.field_c][1].drawBlendedTowardColor(0, 0, 0, 47211);
        }
        if (param0 == 0 ||
          2 == param0) {
          var3Lifetime4 = FullscreenStatusDialog.field_db[1];
          var2Lifetime4 = FullscreenStatusDialog.field_db[0];
          DraggableWidgetContainer.field_N.bindAsRenderTarget();
          NoticeAndArchiveSupport.field_b.drawTransparent(var2Lifetime4, var3Lifetime4);
        }
        SectorCacheStore.field_f.bindAsTarget(-53);
    }

    public final void onTextHotspotActivated(RichTextWidget param0, int param1, int param2, boolean param3) {
        int var6 = 0;
        InteractiveWidget var7 = null;
        RuntimeException stackIn_13_0 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var5 = null;
        var6 = TorChallenge.field_F ? 1 : 0;
        try {
          if (!param3) {
            var7 = (InteractiveWidget) null;
            this.onWidgetActivated((InteractiveWidget) null, -60, 57, -19, true);
          }
          if (0 == param1) {
            AlternateNumericLoginCredentials.queueAccountPageAction("terms.ws", (byte) -90);
          } else {
            if (param1 != 1) {
              if (param1 == 2) {
                AlternateNumericLoginCredentials.queueAccountPageAction("conduct.ws", (byte) -100);
              }
            } else {
              AlternateNumericLoginCredentials.queueAccountPageAction("privacy.ws", (byte) -79);
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_13_0 = var5;
          stackIn_13_1 = new StringBuilder().append("qh.D(");
          if (param0 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_13_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    final static void stopAmbientSoundLoops(boolean param0) {
        int var1_int = 0;
        RuntimeException var1 = null;
        int var2 = 0;
        CharSequence var3 = null;
        RuntimeException decompiledCaughtException = null;
        var2 = TorChallenge.field_F ? 1 : 0;
        try {
          if (!param0) {
            var3 = (CharSequence) null;
            RegistrationAgreementPane.parseSignedDecimalInt((CharSequence) null, (byte) -29);
          }
          for (var1_int = 0; var1_int < 2; var1_int++) {
            if (SpriteState.field_r != null &&
              var1_int < SpriteState.field_r.length &&
              SpriteState.field_r[var1_int] != null) {
              WeightedLruCache.removeChildAudioStream((byte) 15, SpriteState.field_r[var1_int]);
            }
            if (SpriteState.field_r != null &&
              SpriteState.field_r.length > var1_int) {
              SpriteState.field_r[var1_int] = null;
            }
            if (IntrusiveNode.field_g != null &&
              var1_int < IntrusiveNode.field_g.length) {
              IntrusiveNode.field_g[var1_int] = null;
            }
            if (TowerSoundAndEffectState.field_d != null &&
              TowerSoundAndEffectState.field_d.length > var1_int) {
              TowerSoundAndEffectState.field_d[var1_int] = false;
            }
            if (TextFieldFrameRenderer.field_u != null &&
              var1_int < TextFieldFrameRenderer.field_u.length) {
              TextFieldFrameRenderer.field_u[var1_int] = 0;
            }
            if (TowerAndBossState.field_h != null &&
              TowerAndBossState.field_h.length > var1_int) {
              TowerAndBossState.field_h[var1_int] = 0;
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var1), "qh.F(" + param0 + ')');
        }
    }

    final static int parseSignedDecimalInt(CharSequence param0, byte param1) {
        RuntimeException var2 = null;
        int stackIn_2_0 = 0;
        int stackIn_4_0 = 0;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 < -60) {
            stackIn_4_0 = EmailAvailabilityResult.parseIntInRadix((byte) -128, true, 10, param0);
            return stackIn_4_0;
          }
          stackIn_2_0 = 109;
          return stackIn_2_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_7_0 = var2;
          stackIn_7_1 = new StringBuilder().append("qh.B(");
          if (param0 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',').append(param1).append(')').toString());
        }
    }

    public static void clearDeclaredStaticReferences(byte param0) {
        if (param0 != -36) {
          field_O = (boolean[][][]) null;
        }
        field_O = (boolean[][][]) null;
        field_L = null;
        field_M = null;
    }

    final boolean handleKey(int param0, char param1, byte param2, UiComponent param3) {
        RuntimeException var5 = null;
        boolean stackIn_8_0 = false;
        boolean stackIn_12_0 = false;
        RuntimeException stackIn_15_0 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param2 <= 9) {
            RegistrationAgreementPane.clearDeclaredStaticReferences((byte) -104);
          }
          if (super.handleKey(param0, param1, (byte) 51, param3)) {
            return true;
          }
          if (param0 == 98) {
            stackIn_8_0 = this.focusPreviousChild(param3, (byte) -16);
            return stackIn_8_0;
          }
          if (99 != param0) {
            return false;
          }
          stackIn_12_0 = this.focusNextChild(109, param3);
          return stackIn_12_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_15_0 = var5;
          stackIn_15_1 = new StringBuilder().append("qh.E(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_15_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(')').toString());
        }
    }

    final static void quicksortPairedIntRangeDescending(int param0, int[] param1, byte param2, int[] param3, int param4) {
        int var10 = 0;
        int stackIn_8_0 = 0;
        RuntimeException stackIn_18_0 = null;
        StringBuilder stackIn_18_1 = null;
        String stackIn_19_2 = null;
        StringBuilder stackIn_21_1 = null;
        String stackIn_22_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var5_int = 0;
        RuntimeException var5 = null;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        var13 = TorChallenge.field_F ? 1 : 0;
        try {
          if (param2 != 75) {
            RegistrationAgreementPane.stopAmbientSoundLoops(false);
          }
          if (param0 < param4) {
            var5_int = (param0 + param4) / 2;
            var6 = param0;
            var7 = param3[var5_int];
            param3[var5_int] = param3[param4];
            param3[param4] = var7;
            var8 = param1[var5_int];
            param1[var5_int] = param1[param4];
            param1[param4] = var8;
            stackIn_8_0 = (var7 != 2147483647) ? 1 : 0;
            var9 = stackIn_8_0;
            for (var10 = param0; param4 > var10; var10++) {
              if (param3[var10] > (-(var9 & var10) + var7)) {
                var11 = param3[var10];
                param3[var10] = param3[var6];
                param3[var6] = var11;
                var12 = param1[var10];
                param1[var10] = param1[var6];
                param1[var6++] = var12;
              }
            }
            param3[param4] = param3[var6];
            param3[var6] = var7;
            param1[param4] = param1[var6];
            param1[var6] = var8;
            RegistrationAgreementPane.quicksortPairedIntRangeDescending(param0, param1, (byte) 75, param3, -1 + var6);
            RegistrationAgreementPane.quicksortPairedIntRangeDescending(1 + var6, param1, (byte) 75, param3, param4);
            return;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_18_0 = var5;
          stackIn_18_1 = new StringBuilder().append("qh.J(").append(param0).append(',');
          if (param1 == null) {
            stackIn_19_2 = "null";
          } else {
            stackIn_19_2 = "{...}";
          }
          stackIn_21_1 = ((StringBuilder) (Object) stackIn_18_1).append(stackIn_19_2).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_22_2 = "null";
          } else {
            stackIn_22_2 = "{...}";
          }
          throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_18_0), ((StringBuilder) (Object) stackIn_21_1).append(stackIn_22_2).append(',').append(param4).append(')').toString());
        }
    }

    public final void onWidgetActivated(InteractiveWidget param0, int param1, int param2, int param3, boolean param4) {
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var6 = null;
        try {
          if (this.field_K == param0) {
            ProxyAuthenticationRequiredException.submitRegistrationLogin(120);
            this.field_Q.closeDialog(77);
          }
          if (param4) {
            this.field_N = (RichTextWidget) null;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_8_0 = var6;
          stackIn_8_1 = new StringBuilder().append("qh.A(");
          if (param0 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(')').toString());
        }
    }

    private final String getAgreementLinkOpeningTag(boolean param0) {
        if (param0) {
          RichTextWidget var3 = (RichTextWidget) null;
          this.onTextHotspotActivated((RichTextWidget) null, -29, 80, false);
        }
        return "<u=2164A2><col=2164A2>";
    }

    RegistrationAgreementPane(AccountCreationResultPanel param0) {
        super(0, 0, 288, 0, (WidgetRenderer) null);
        String var7 = null;
        int var3 = 0;
        DefaultTextWidgetRenderer var4 = null;
        int var5 = 0;
        int var6 = 0;
        try {
          this.field_Q = param0;
          this.field_K = new InteractiveWidget(MenuAndAccountSupport.field_a, (WidgetEventListener) null);
          this.field_K.field_q = (WidgetRenderer) ((Object) new ButtonSpriteRenderer());
          var7 = ArchiveLoadRequirement.substituteIndexedPlaceholders(new String[]{this.getAgreementLinkOpeningTag(false), this.getAgreementLinkClosingTag(109)}, 0, DelayedGamePacket.field_m);
          var3 = 20;
          var4 = new DefaultTextWidgetRenderer(RasterBuffer.field_g, 0, 0, 0, 0, 16777215, -1, 3, 0, RasterBuffer.field_g.field_x, -1, 2147483647, true);
          this.field_N = new RichTextWidget(var7, var4);
          this.field_N.field_r = "";
          this.field_N.setHotspotTooltip(0, false, ReflectionCheckRequest.field_z);
          this.field_N.setHotspotTooltip(1, false, ReflectionCheckRequest.field_z);
          this.field_N.field_p = this.field_p - 40;
          this.field_N.field_k = (WidgetEventListener) (this);
          this.field_N.setTextBounds(var3, 2, -40 + this.field_p, 26);
          var3 = var3 + (15 + this.field_N.field_l);
          this.addChild(0, this.field_N);
          var5 = 4;
          var6 = 200;
          this.field_K.setBounds((byte) 105, 300 - var6 >> 1, 40, var6, var3);
          this.field_K.field_k = (WidgetEventListener) (this);
          this.addChild(0, this.field_K);
          this.setBounds((byte) 106, 0, var5 + 55 + var3, 300, 0);
        } catch (RuntimeException runtimeException) {
          throw LocalizedClientText.wrapException((Throwable) ((Object) runtimeException), "qh.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_J = 0;
        field_O = new boolean[][][]{new boolean[][]{new boolean[]{true, true, true}, new boolean[]{true, true, true}, new boolean[]{true, true, true}, new boolean[]{true, true, true}, new boolean[]{true, true, true}, new boolean[]{true, true, true}, new boolean[]{true, true, true}, new boolean[]{false, false, false}}, new boolean[][]{new boolean[]{true, true, true}, new boolean[]{true, true, true}, new boolean[]{true, true, true}, new boolean[]{true, true, true}, new boolean[]{true, true, true}, new boolean[]{true, true, true}, new boolean[]{true, true, true}, new boolean[]{false, false, false}}, new boolean[][]{new boolean[]{false, false, false}, new boolean[]{false, false, false}, new boolean[]{false, false, false}, new boolean[]{false, false, false}, new boolean[]{false, false, false}, new boolean[]{false, false, false}, new boolean[]{false, false, false}, new boolean[]{false, false, false}}, new boolean[][]{new boolean[]{false, false, false}, new boolean[]{false, false, false}, new boolean[]{false, false, false}, new boolean[]{false, false, false}, new boolean[]{false, false, false}, new boolean[]{false, false, false}, new boolean[]{false, false, false}, new boolean[]{false, false, false}}, new boolean[][]{new boolean[]{false, false, false}, new boolean[]{false, false, false}, new boolean[]{false, false, false}, new boolean[]{false, false, false}, new boolean[]{false, false, false}, new boolean[]{false, false, false}, new boolean[]{false, false, false}, new boolean[]{false, false, false}}, new boolean[][]{new boolean[]{false, false, false}, new boolean[]{false, false, false}, new boolean[]{false, false, false}, new boolean[]{false, false, false}, new boolean[]{false, false, false}, new boolean[]{false, false, false}, new boolean[]{false, false, false}, new boolean[]{false, false, false}}, new boolean[][]{new boolean[]{false, false, false}, new boolean[]{false, false, false}, new boolean[]{false, false, false}, new boolean[]{false, false, false}, new boolean[]{false, false, false}, new boolean[]{false, false, false}, new boolean[]{false, false, false}, new boolean[]{false, false, false}}, new boolean[][]{new boolean[]{false, false, false}, new boolean[]{false, false, false}, new boolean[]{true, true, true}, new boolean[]{false, false, false}, new boolean[]{false, false, false}, new boolean[]{false, false, false}, new boolean[]{false, false, false}, new boolean[]{false, false, false}}};
        field_L = "Waiting for music";
    }
}
