/*
 * Decompiled by CFR-JS 0.4.0.
 */
class ProgressMessageDialog extends ContentTransitionDialog implements WidgetActivationListener {
    private StripedProgressWidget field_Bb;
    static String field_Lb;
    private boolean field_Mb;
    static MenuSelectionInput field_Jb;
    static RaidPresentationResources field_Ib;
    private boolean field_Db;
    private boolean field_Gb;
    static int field_Kb;
    static boolean field_Hb;
    private BitmapFont field_Cb;
    static int[] field_Fb;
    private boolean field_Eb;

    final void showResult(int param0, String param1, int param2) {
        boolean stackIn_6_1 = false;
        DialogMessagePane stackIn_13_0 = null;
        int stackIn_13_1 = 0;
        int stackIn_13_2 = 0;
        String stackIn_14_3;
        RuntimeException stackIn_29_0 = null;
        StringBuilder stackIn_29_1 = null;
        String stackIn_30_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var4 = null;
        int var5 = 0;
        DialogMessagePane var6 = null;
        var5 = DungeonAssault.field_K;
        try {
          if (this.field_Eb) {
            return;
          }
          stackIn_6_1 = (param2 == 256);
          this.field_Db = stackIn_6_1;
          if (param0 != 26889) {
            field_Fb = (int[]) null;
          }
          this.field_Eb = true;
          this.field_Bb.setColours(4210752, (byte) 94, 8405024);
          var6 = new DialogMessagePane(this, this.field_Cb, param1);
          if (param2 != 5) {
            if (param2 == 256) {
              var6.addListenerButton(ByteArrayPoolSupport.field_a, (WidgetEventListener) (this), (byte) -80);
            } else {
              stackIn_13_0 = var6;
              stackIn_13_1 = -1;
              stackIn_13_2 = 6824;
              if (!this.field_Mb) {
                stackIn_14_3 = DisplayNameSelectionPanel.field_O;
              } else {
                stackIn_14_3 = ByteArrayPoolSupport.field_a;
              }
              ((DialogMessagePane) (Object) stackIn_13_0).addActionButton(stackIn_13_1, stackIn_13_2, stackIn_14_3);
            }
          } else {
            var6.addActionButton(11, 6824, InsetIconLabelRenderer.field_b);
            var6.addActionButton(17, param0 - 20065, DungeonOverviewScreen.field_u);
          }
          if (param2 != 3) {
            if (4 == param2) {
              var6.addActionButton(8, 6824, NodeHashTableIterator.field_f);
            } else {
              if (param2 != 6) {
                if (9 != param2) {
                  this.replaceContent(1, var6);
                  return;
                }
                var6.addListenerButton(LogoMeshDecoder.field_a, (WidgetEventListener) (this), (byte) -97);
              } else {
                var6.addActionButton(9, 6824, TextFieldValidator.field_i);
              }
            }
          } else {
            var6.addActionButton(7, 6824, RaidActionResult.field_d);
          }
          this.replaceContent(1, var6);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_29_0 = var4;
          stackIn_29_1 = new StringBuilder().append("nk.M(").append(param0).append(',');
          if (param1 == null) {
            stackIn_30_2 = "null";
          } else {
            stackIn_30_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_29_0), ((StringBuilder) (Object) stackIn_29_1).append(stackIn_30_2).append(',').append(param2).append(')').toString());
        }
    }

    final boolean handleKey(UiWidget param0, char param1, int param2, byte param3) {
        RuntimeException var5 = null;
        boolean stackIn_8_0 = false;
        RuntimeException stackIn_11_0 = null;
        StringBuilder stackIn_11_1 = null;
        String stackIn_12_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param2 == 13) {
            this.closeDialog((byte) 115);
            return true;
          }
          if (param3 >= 55) {
            stackIn_8_0 = super.handleKey(param0, param1, param2, (byte) 92);
            return stackIn_8_0;
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_11_0 = var5;
          stackIn_11_1 = new StringBuilder().append("nk.W(");
          if (param0 == null) {
            stackIn_12_2 = "null";
          } else {
            stackIn_12_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_11_0), ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    final void closeDialog(byte param0) {
        if (!this.field_T) {
          return;
        }
        if (param0 < 48) {
          UiWidget var3 = (UiWidget) null;
          this.handleKey((UiWidget) null, 'ﾷ', 86, (byte) -102);
          this.field_T = false;
          if (this.field_Mb) {
            ScreenPoint.returnToLoginForm(0);
            return;
          }
          if (this.field_Gb) {
            DungeonWidgetContainer.showLoginForPendingAccount((byte) 95);
            return;
          }
          return;
        }
        this.field_T = false;
        if (this.field_Mb) {
          ScreenPoint.returnToLoginForm(0);
          return;
        }
        if (!this.field_Gb) {
          return;
        }
        DungeonWidgetContainer.showLoginForPendingAccount((byte) 95);
    }

    public static void releaseDeclaredStaticReferences(int param0) {
        field_Jb = null;
        field_Ib = null;
        field_Fb = null;
        field_Lb = null;
        if (param0 != 2121792) {
          ProgressMessageDialog.releaseDeclaredStaticReferences(57);
        }
    }

    ProgressMessageDialog(ModalDialogHost param0, BitmapFont param1, String param2, boolean param3, boolean param4) {
        super(param0, new DialogMessagePane((ProgressMessageDialog) null, param1, param2), 77, 10, 10);
        try {
          this.field_Mb = param3 ? true : false;
          this.field_Cb = param1;
          this.field_Eb = false;
          this.field_Db = false;
          this.field_Gb = param4 ? true : false;
          this.field_Bb = new StripedProgressWidget(13, 50, 274, 30, 15, 2113632, 4210752);
          this.field_Bb.field_R = true;
          this.addChild((byte) -63, (UiWidget) (this.field_Bb));
        } catch (RuntimeException runtimeException) {
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) runtimeException), "nk.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + (param2 != null ? "{...}" : "null") + ',' + param3 + ',' + param4 + ')');
        }
    }

    public void onWidgetActivated(InteractiveWidget param0, byte param1, int param2, int param3, int param4) {
        RuntimeException var6 = null;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 != 98) {
            return;
          }
          if (!this.field_Db) {
            ReflectionCheckRequest.openAppletRelativeUrl("tochangedisplayname.ws", DebouncedFieldValidator.getActiveApplet(true), (byte) 96);
            return;
          }
          DungeonFrameDrawing.setClientOverlayStage(param1 ^ 60, 3);
          this.closeDialog((byte) 123);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_8_0 = var6;
          stackIn_8_1 = new StringBuilder().append("nk.FA(");
          if (param0 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(')').toString());
        }
    }

    final void showConnectionFailure(int param0) {
        this.field_Bb.setColours(param0, (byte) 94, 2121792);
        DialogMessagePane var2 = new DialogMessagePane(this, this.field_Cb, DungeonImageButton.field_J);
        var2.addActionButton(15, 6824, DisplayNameAvailabilityCheck.field_c);
        this.replaceContent(param0 - 4210751, var2);
    }

    final static void updateTooltipState(String param0, byte param1) {
        int stackIn_18_0 = 0;
        RuntimeException stackIn_44_0 = null;
        StringBuilder stackIn_44_1 = null;
        String stackIn_45_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int var2_intLifetime1;
        var3 = DungeonAssault.field_K;
        try {
          if (ProgressUpdateRequest.field_q == -1 &&
            EmailLoginCredentials.field_m == -1) {
            ProgressUpdateRequest.field_q = RaiderSelectionWidget.field_S;
            EmailLoginCredentials.field_m = SpriteAnimation.field_h;
          }
          boolean decompiledFrameRemainder0 = true;
          ClientTooltipState.field_a = ClientTooltipState.field_a + 1;
          if (param0 == null) {
            decompiledFrameRemainder0 = (ScreenWipeTransition.field_c == null);
          } else {
            decompiledFrameRemainder0 = !(param0.equals(ScreenWipeTransition.field_c));
          }
          if (decompiledFrameRemainder0) {
            if (!CachedArchiveSource.field_f) {
              if (ClientTooltipState.field_a >= MusicPatchNode.field_z) {
                stackIn_18_0 = (ClientTooltipState.field_a < ConfirmedEmailAvailabilityValidator.field_p + MusicPatchNode.field_z) ? 1 : 0;
              } else {
                stackIn_18_0 = 0;
              }
            } else {
              stackIn_18_0 = 0;
            }
            var2_int = stackIn_18_0;
            if (param0 == null) {
              ClientTooltipState.field_a = 0;
            } else {
              if (CachedArchiveSource.field_f) {
                ClientTooltipState.field_a = MusicPatchNode.field_z;
              } else {
                if (var2_int == 0) {
                  ClientTooltipState.field_a = 0;
                } else {
                  ClientTooltipState.field_a = MusicPatchNode.field_z;
                }
              }
            }
            IntrusiveNodeHashTable.field_c = ProgressUpdateRequest.field_q;
            if (param0 == null) {
              if (var2_int != 0) {
                CachedArchiveSource.field_f = true;
              }
            } else {
              CachedArchiveSource.field_f = false;
            }
            ScaledAnimationFrameCache.field_l = EmailLoginCredentials.field_m;
          }
          if (!CachedArchiveSource.field_f &&
            ClientTooltipState.field_a < MusicPatchNode.field_z &&
            RoomConstructionOptionWidget.field_U) {
            ScaledAnimationFrameCache.field_l = EmailLoginCredentials.field_m;
            ClientTooltipState.field_a = 0;
            IntrusiveNodeHashTable.field_c = ProgressUpdateRequest.field_q;
          }
          ScreenWipeTransition.field_c = param0;
          if (CachedArchiveSource.field_f &&
            NanoFrameTimer.field_i == ClientTooltipState.field_a) {
            ClientTooltipState.field_a = 0;
            CachedArchiveSource.field_f = false;
          }
          EmailLoginCredentials.field_m = -1;
          var2_intLifetime1 = 76 % ((param1 + 27) / 44);
          ProgressUpdateRequest.field_q = -1;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_44_0 = var2;
          stackIn_44_1 = new StringBuilder().append("nk.O(");
          if (param0 == null) {
            stackIn_45_2 = "null";
          } else {
            stackIn_45_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_44_0), ((StringBuilder) (Object) stackIn_44_1).append(stackIn_45_2).append(',').append(param1).append(')').toString());
        }
    }

    static {
        field_Lb = "Exit without saving";
        field_Hb = false;
        field_Fb = new int[]{18, 10, 19, 24, 25, 26, 27};
        field_Jb = new MenuSelectionInput(field_Fb.length);
    }
}
