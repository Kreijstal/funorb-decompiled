/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class GuestPlayConfirmationForm extends WidgetContainer implements WidgetActivationListener {
    private InteractiveWidget field_F;
    static BirthDateValidationStatus field_G;
    private InteractiveWidget field_E;
    private InteractiveWidget field_H;

    public GuestPlayConfirmationForm() {
        super(0, 0, 476, 225, (WidgetListener) null);
        this.field_F = new InteractiveWidget(TextHotspotBounds.field_r, (WidgetEventListener) null);
        this.field_E = new InteractiveWidget(ChatPanelAndBackButtonResources.field_a, (WidgetEventListener) null);
        this.field_H = new InteractiveWidget(PixelCacheSlot.field_o, (WidgetEventListener) null);
        ThreeSliceButtonStyle var1 = new ThreeSliceButtonStyle();
        this.field_F.listener = (WidgetListener) ((Object) var1);
        this.field_E.listener = (WidgetListener) ((Object) var1);
        this.field_H.listener = (WidgetListener) ((Object) var1);
        int var2 = 4;
        int var3 = 326;
        int var4 = -var2 + var3 >> 1;
        this.field_E.setBounds(false, -var3 + this.width >> 1, -48 + this.height - var2, 30, var4);
        this.field_H.setBounds(false, var2 + (-var3 + this.width >> 1) + var4, -var2 + (this.height - 48), 30, var4);
        this.field_F.setBounds(false, -var3 + this.width >> 1, -(var2 * 2) + this.height - 78, 30, var3);
        this.field_E.field_v = (WidgetEventListener) (this);
        this.field_F.field_v = (WidgetEventListener) (this);
        this.field_H.field_v = (WidgetEventListener) (this);
        this.field_F.field_q = QuickChatAndAccountResources.field_h;
        this.field_H.field_q = ProceduralTextureGraph.field_z;
        this.addChild((byte) -30, this.field_E);
        this.addChild((byte) 113, this.field_F);
        this.addChild((byte) -29, this.field_H);
    }

    final boolean handleKey(char param0, int param1, int param2, UiWidget param3) {
        RuntimeException var5 = null;
        boolean stackIn_9_0 = false;
        boolean stackIn_12_0 = false;
        RuntimeException stackIn_17_0 = null;
        StringBuilder stackIn_17_1 = null;
        String stackIn_18_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 != 13) {
            return false;
          }
          if (super.handleKey(param0, param1 + 0, param2, param3)) {
            return true;
          }
          if (98 == param2) {
            stackIn_9_0 = this.focusPreviousChild(32345, param3);
            return stackIn_9_0;
          }
          if (param2 != 99) {
            return false;
          }
          stackIn_12_0 = this.focusNextChild((byte) -124, param3);
          return stackIn_12_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_17_0 = var5;
          stackIn_17_1 = new StringBuilder().append("qm.M(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_18_2 = "null";
          } else {
            stackIn_18_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_17_0), ((StringBuilder) (Object) stackIn_17_1).append(stackIn_18_2).append(')').toString());
        }
    }

    public final void onWidgetActivated(int param0, InteractiveWidget param1, byte param2, int param3, int param4) {
        RuntimeException runtimeException = null;
        int var6_int = 0;
        int var7 = 0;
        RuntimeException stackIn_11_0 = null;
        StringBuilder stackIn_11_1 = null;
        String stackIn_12_2 = null;
        RuntimeException decompiledCaughtException = null;
        var7 = Vertigo2.field_L ? 1 : 0;
        try {
          if (this.field_E != param1) {
            if (param1 == this.field_F) {
              ArchiveIndex.showRegistrationPanel((byte) -104);
            } else {
              if (param1 == this.field_H) {
                AlphaWidgetContainer.showConnectingAccountDialog(0);
              }
            }
          } else {
            ModalDialogHost.openBlankLoginForm((byte) -1);
          }
          var6_int = 21 % ((param2 + 63) / 51);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_11_0 = runtimeException;
          stackIn_11_1 = new StringBuilder().append("qm.C(").append(param0).append(',');
          if (param1 == null) {
            stackIn_12_2 = "null";
          } else {
            stackIn_12_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_11_0), ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(')').toString());
        }
    }

    final static int decodePlayerInputAction(int param0, byte param1) {
        if (param1 >= -104) {
          return 123;
        }
        return (60 & param0) >> 2;
    }

    final static boolean prepareQuickChatReply(int[] param0, String param1, byte param2, int param3, long param4) {
        QuickChatMenu var6 = null;
        RuntimeException var6_ref = null;
        CharSequence var7 = null;
        RuntimeException stackIn_12_0 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param2 < 76) {
            field_G = (BirthDateValidationStatus) null;
          }
          if (!RasterBuffer.canOpenQuickChatOptions(1, param4, param1, param3, param0)) {
            return false;
          }
          if (param3 == 1) {
            param3 = 0;
          }
          TextureMaterialProperties.field_g = param3;
          GameOverlayResources.field_b = param1;
          var7 = (CharSequence) ((Object) param1);
          ToggleOptionWidget.field_Kb = PlayerNameAndMenuSupport.normalizePlayerName(var7, 320);
          VerticalScrollbar.field_Nb = param4;
          var6 = QuickChatMenuBuilder.buildQuickChatPhraseMenu(GameMenuScreen.field_c, NineSliceFrame.field_g, 40, param0, DefaultTextWidgetRenderer.field_h);
          QuickChatAndRotationSupport.showQuickChatMenu(-42, var6);
          return true;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6_ref = decompiledCaughtException;
          stackIn_12_0 = var6_ref;
          stackIn_12_1 = new StringBuilder().append("qm.B(");
          if (param0 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          stackIn_15_1 = ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',');
          if (param1 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_12_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(')').toString());
        }
    }

    final void drawWidget(boolean param0, int param1, int param2, int param3) {
        int var5 = this.x + param2;
        int var6 = this.y + param3;
        WeightedCacheEntry.field_x.drawParagraph(TabbedWidgetPane.field_Jb, var5 + 20, var6 + 20, -40 + this.width, -50 + this.height, 16777215, -1, 1, 0, WeightedCacheEntry.field_x.field_z);
        super.drawWidget(param0, param1, param2, param3);
    }

    public static void clearStaticReferences(int param0) {
        field_G = null;
        if (param0 > -80) {
          field_G = (BirthDateValidationStatus) null;
        }
    }

    static {
        field_G = new BirthDateValidationStatus();
    }
}
