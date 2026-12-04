/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ViewportSizingController {
    private int field_i;
    private int field_j;
    private ViewportResizeListener field_s;
    private int field_e;
    private int field_o;
    private int field_n;
    static boolean field_t;
    private int field_q;
    private int field_h;
    static String field_a;
    private float field_k;
    private int field_g;
    private int field_u;
    private int field_f;
    private boolean field_b;
    static ContextMenuWidget field_c;
    private int field_d;
    private int field_m;
    private int field_p;
    private int field_l;
    private int field_r;

    final void updateViewport(int param0) {
        int fieldTemp$0 = 0;
        if (CellularNoiseTextureFilter.field_L != null) {
          return;
        }
        if (QuickChatPhraseDefinition.field_y <= 0) {
          this.field_b = false;
        }
        if (this.field_b) {
          fieldTemp$0 = this.field_m - 1;
          this.field_m = this.field_m - 1;
          if (fieldTemp$0 > 0) {
            return;
          }
          this.field_m = this.field_d;
          if (param0 != 16671) {
            return;
          }
          if (ChatPanelTransitionState.field_a < this.field_e) {
            this.field_b = false;
          } else {
            this.applyAdaptiveSize((byte) -128);
          }
          return;
        }
        if (this.field_r > ControlGuideIconResources.field_c) {
          AccountTextValidationRequest.field_f = (-ControlGuideIconResources.field_c + this.field_r) / 2;
        } else {
          if (0 < this.field_r) {
            AccountTextValidationRequest.field_f = 0;
          }
        }
        if (ControlGuideIconResources.field_c == this.field_j &&
          ChatMenuActions.field_a == this.field_u) {
          return;
        }
        this.field_s.resizeViewport(param0 - 14471, this.field_j, this.field_u);
    }

    final static void writeLobbySettingsUpdate(int param0, int param1) {
        int var4 = 0;
        BitPacketBuffer var2 = LobbyRoom.field_Wb;
        int var4Lifetime1;
        var2.writeCipheredByte(param1, 126);
        var2.position = var2.position + 1;
        int var3 = var2.position;
        var2.writeByte(5, -105);
        if (param0 == 953354214) {
          var2.writeByte(BezierTexturePrimitive.field_j.field_uc, -116);
          var4 = (BezierTexturePrimitive.field_j.field_xc << 6) + BezierTexturePrimitive.field_j.field_Ub;
          var2.writeByte(var4, -109);
          var2.writeBytes(0, -10140, BezierTexturePrimitive.field_j.field_fc, BezierTexturePrimitive.field_j.field_fc.length);
          var2.patchByteLength((byte) 6, -var3 + var2.position);
          return;
        }
        ViewportSizingController.setSceneViewportBounds(-18, (byte) -22, -75, 35, 98);
        var2.writeByte(BezierTexturePrimitive.field_j.field_uc, -116);
        var4Lifetime1 = (BezierTexturePrimitive.field_j.field_xc << 6) + BezierTexturePrimitive.field_j.field_Ub;
        var2.writeByte(var4Lifetime1, -109);
        var2.writeBytes(0, -10140, BezierTexturePrimitive.field_j.field_fc, BezierTexturePrimitive.field_j.field_fc.length);
        var2.patchByteLength((byte) 6, -var3 + var2.position);
    }

    final static java.net.URL rewriteAppletNavigationUrl(java.applet.Applet param0, java.net.URL param1, int param2) {
        Object var3 = null;
        Object var4 = null;
        java.net.URL stackIn_2_0 = null;
        java.net.URL stackIn_11_0 = null;
        Object stackIn_14_0 = null;
        StringBuilder stackIn_14_1 = null;
        String stackIn_15_2 = null;
        StringBuilder stackIn_17_1 = null;
        String stackIn_18_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param2 != 0) {
            stackIn_2_0 = (java.net.URL) null;
            return stackIn_2_0;
          }
          var3 = null;
          var4 = null;
          if (null != LoginCredentialRequest.field_b &&
            !LoginCredentialRequest.field_b.equals(param0.getParameter("settings"))) {
            var3 = LoginCredentialRequest.field_b;
            var4 = var3;
            var4 = var3;
          }
          if (null != ToggleOptionWidget.field_Ib &&
            !ToggleOptionWidget.field_Ib.equals(param0.getParameter("session"))) {
            var4 = ToggleOptionWidget.field_Ib;
          }
          stackIn_11_0 = DisplayNameSuggestionSupport.rewriteAppletUrlContext(-1, (String) (var4), -116, (String) (var3), param1);
          return stackIn_11_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_14_0 = var3;
          stackIn_14_1 = new StringBuilder().append("ar.E(");
          if (param0 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          stackIn_17_1 = ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(',');
          if (param1 == null) {
            stackIn_18_2 = "null";
          } else {
            stackIn_18_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) (stackIn_14_0), ((StringBuilder) (Object) stackIn_17_1).append(stackIn_18_2).append(',').append(param2).append(')').toString());
        }
    }

    public static void clearStaticReferences(int param0) {
        field_c = null;
        if (param0 != 0) {
          return;
        }
        field_a = null;
    }

    final void restoreWindowedSize(byte param0) {
        this.field_s.resizeViewport(2200, this.field_h, this.field_i);
        if (param0 != 118) {
          ViewportSizingController.setSceneViewportBounds(-117, (byte) 38, 100, 115, 15);
        }
    }

    final FullscreenFocusCanvas enterFullscreen(byte param0) {
        FullscreenFocusCanvas var2 = null;
        FullscreenFocusCanvas var2Lifetime1;
        this.field_i = ChatMenuActions.field_a;
        this.field_h = ControlGuideIconResources.field_c;
        this.field_s.resizeViewport(param0 ^ 2283, this.field_g, this.field_o);
        WidgetWrapper.field_F = false;
        if (param0 != 115) {
          this.field_k = -0.6264674663543701f;
          var2 = SoundCache.createFullscreenFocusCanvas(0, 0, (byte) 94, this.field_g, ClientRuntimeState.field_s, this.field_o);
          if (var2 == null) {
            this.restoreWindowedSize((byte) 118);
            return var2;
          }
          return var2;
        }
        var2Lifetime1 = SoundCache.createFullscreenFocusCanvas(0, 0, (byte) 94, this.field_g, ClientRuntimeState.field_s, this.field_o);
        if (var2Lifetime1 != null) {
          return var2Lifetime1;
        }
        this.restoreWindowedSize((byte) 118);
        return var2Lifetime1;
    }

    final void setRequestedSize(int param0, int param1, int param2) {
        this.field_n = param1;
        this.field_r = param2;
        if (param0 != 5) {
          field_c = (ContextMenuWidget) null;
        }
    }

    private final void applyAdaptiveSize(byte param0) {
        int var2;
        int var3;
        int var4;
        int var5;
        int var6;
        int var5Lifetime1;
        var6 = Vertigo2.field_L ? 1 : 0;
        var2 = this.field_r;
        var4 = 44 / ((param0 + 74) / 50);
        var3 = this.field_n;
        if (!this.canUseAdaptiveSize(false)) {
          this.field_b = false;
          return;
        }
        boolean decompiledFrameRemainder0 = true;
        if (var3 > this.field_p) {
          var3 = this.field_p;
        } else {
          if (var3 < this.field_f) {
            var3 = this.field_f;
            if (var2 > this.field_l) {
              var2 = this.field_l;
              if (this.field_k > 0.0f) {
                var5 = (int)(this.field_k * (float)var3 + 0.5f);
                if (var5 <= var2) {
                  if (var2 > var5) {
                    var2 = var5;
                  }
                } else {
                  var3 = (int)((float)var2 / this.field_k);
                }
              }
            } else {
              if (var2 < this.field_q) {
                var2 = this.field_q;
              }
              if (this.field_k > 0.0f) {
                var5 = (int)(this.field_k * (float)var3 + 0.5f);
                if (var5 <= var2) {
                  if (var2 > var5) {
                    var2 = var5;
                  }
                  if (ControlGuideIconResources.field_c != var2) {
                    this.field_s.resizeViewport(2200, var2, var3);
                  } else {
                    if (var3 != ChatMenuActions.field_a) {
                      this.field_s.resizeViewport(2200, var2, var3);
                    }
                  }
                  if (this.field_r <= 0) {
                    return;
                  }
                  AccountTextValidationRequest.field_f = (-ControlGuideIconResources.field_c + this.field_r) / 2;
                  return;
                }
                var3 = (int)((float)var2 / this.field_k);
              }
            }
            decompiledFrameRemainder0 = false;
          }
        }
        if (decompiledFrameRemainder0) {
          if (var2 > this.field_l) {
            var2 = this.field_l;
          } else {
            if (var2 < this.field_q) {
              var2 = this.field_q;
            }
          }
          if (this.field_k > 0.0f) {
            var5Lifetime1 = (int)(this.field_k * (float)var3 + 0.5f);
            if (var5Lifetime1 <= var2) {
              if (var2 > var5Lifetime1) {
                var2 = var5Lifetime1;
              }
            } else {
              var3 = (int)((float)var2 / this.field_k);
            }
          }
        }
        if (ControlGuideIconResources.field_c != var2) {
          this.field_s.resizeViewport(2200, var2, var3);
        } else {
          if (var3 != ChatMenuActions.field_a) {
            this.field_s.resizeViewport(2200, var2, var3);
          }
        }
        if (this.field_r <= 0) {
          return;
        }
        AccountTextValidationRequest.field_f = (-ControlGuideIconResources.field_c + this.field_r) / 2;
    }

    final static void setSceneViewportBounds(int param0, byte param1, int param2, int param3, int param4) {
        int var5 = -101 % ((-38 - param1) / 53);
        GameShell.field_z = param0;
        GrowableIntArray.field_g = param3;
        BezierTexturePrimitive.field_k = param2;
        MaskBlendTextureFilter.field_y = param4;
    }

    final boolean canUseAdaptiveSize(boolean param0) {
        if (param0) {
          this.updateViewport(41);
          if (this.field_e > ChatPanelTransitionState.field_a) {
            return false;
          }
          if (QuickChatPhraseDefinition.field_y > 0) {
            return true;
          }
          return false;
        }
        if (this.field_e > ChatPanelTransitionState.field_a) {
          return false;
        }
        if (QuickChatPhraseDefinition.field_y > 0) {
          return true;
        }
        return false;
    }

    private ViewportSizingController() throws Throwable {
        throw new Error();
    }

    final static AccountServiceResult pollAccountCreationResult(int param0) {
        if (ContactNamePrompt.field_Hb == ScrollableListLayout.field_a) {
          throw new IllegalStateException();
        }
        if (param0 != 0) {
          ViewportSizingController.setSceneViewportBounds(117, (byte) 91, 7, 99, -65);
          if (ContactNamePrompt.field_Hb == AccountCreationResultPanel.field_qb) {
            ContactNamePrompt.field_Hb = ScrollableListLayout.field_a;
            return NineSliceFrame.field_f;
          }
          return null;
        }
        if (ContactNamePrompt.field_Hb == AccountCreationResultPanel.field_qb) {
          ContactNamePrompt.field_Hb = ScrollableListLayout.field_a;
          return NineSliceFrame.field_f;
        }
        return null;
    }

    static {
        field_a = "Unlock in Standard Game";
        field_t = false;
    }
}
