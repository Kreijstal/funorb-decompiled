/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class ContentTransitionDialog extends ResizableModalDialog {
    private int field_fb;
    static MouseInputHandler field_cb;
    private int field_hb;
    static LobbyWidget field_jb;
    private int field_qb;
    private UiWidget field_ib;
    private StartupProgressSupport field_lb;
    static String[] field_pb;
    private int field_nb;
    static RgbSprite[] field_db;
    static LobbyWidget field_ob;
    static IndexedSprite[] field_bb;
    private int field_mb;
    static int field_gb;
    private AlphaWidgetContainer field_kb;
    static LobbyWidget field_eb;

    final void finishResize(byte param0) {
        if (param0 >= -84) {
          field_jb = (LobbyWidget) null;
          if (this.field_lb == null) {
            super.finishResize((byte) -123);
            return;
          }
          if (this.field_lb != LobbyContextMenu.field_Tb) {
            this.setCenteredSize(this.field_ib.field_y + 12, (byte) 71, this.field_ib.field_C + (12 + this.field_qb));
            this.installContent(this.field_ib, (byte) -94);
          } else {
            this.field_lb = null;
            this.field_kb.field_R = 256;
            super.finishResize((byte) -123);
            return;
          }
          this.field_lb = null;
          this.field_kb.field_R = 256;
          super.finishResize((byte) -123);
          return;
        }
        if (this.field_lb == null) {
          super.finishResize((byte) -123);
          return;
        }
        if (this.field_lb != LobbyContextMenu.field_Tb) {
          this.setCenteredSize(this.field_ib.field_y + 12, (byte) 71, this.field_ib.field_C + (12 + this.field_qb));
          this.installContent(this.field_ib, (byte) -94);
        } else {
          this.field_lb = null;
          this.field_kb.field_R = 256;
          super.finishResize((byte) -123);
          return;
        }
        this.field_lb = null;
        this.field_kb.field_R = 256;
        super.finishResize((byte) -123);
    }

    boolean advanceDialogAnimation(byte param0) {
        int fieldTemp$0 = 0;
        int fieldTemp$1 = 0;
        int var3 = Chess.field_G;
        if (this.field_lb == null) {
          if (param0 < -4) {
            return super.advanceDialogAnimation((byte) -52);
          }
          field_bb = (IndexedSprite[]) null;
          return super.advanceDialogAnimation((byte) -52);
        }
        if (ChatTextAndNavigationSupport.field_f == this.field_lb) {
          fieldTemp$0 = this.field_fb + 1;
          this.field_fb = this.field_fb + 1;
          if (fieldTemp$0 == this.field_hb) {
            this.field_lb = ClientDisplaySupport.field_b;
            this.resizeDialog(this.field_nb, this.field_qb + 12 + this.field_ib.field_C, -18807, this.field_ib.field_y + 12);
            this.field_kb.field_R = 0;
            this.field_fb = 0;
            if (param0 >= -4) {
              field_bb = (IndexedSprite[]) null;
              return super.advanceDialogAnimation((byte) -52);
            }
            return super.advanceDialogAnimation((byte) -52);
          }
          this.field_kb.field_R = 256 - (this.field_fb << 8) / this.field_hb;
          if (param0 < -4) {
            return super.advanceDialogAnimation((byte) -52);
          }
          field_bb = (IndexedSprite[]) null;
          return super.advanceDialogAnimation((byte) -52);
        }
        if (LobbyContextMenu.field_Tb == this.field_lb) {
          fieldTemp$1 = this.field_fb + 1;
          this.field_fb = this.field_fb + 1;
          if (this.field_mb == fieldTemp$1) {
            this.field_kb.field_R = 256;
            this.field_lb = null;
            if (param0 < -4) {
              return super.advanceDialogAnimation((byte) -52);
            }
            field_bb = (IndexedSprite[]) null;
            return super.advanceDialogAnimation((byte) -52);
          }
          this.field_kb.field_R = (this.field_fb << 8) / this.field_mb;
          if (param0 < -4) {
            return super.advanceDialogAnimation((byte) -52);
          }
          field_bb = (IndexedSprite[]) null;
          return super.advanceDialogAnimation((byte) -52);
        }
        if (param0 < -4) {
          return super.advanceDialogAnimation((byte) -52);
        }
        field_bb = (IndexedSprite[]) null;
        return super.advanceDialogAnimation((byte) -52);
    }

    ContentTransitionDialog(ModalDialogHost param0, UiWidget param1, int param2, int param3, int param4) {
        super(param0, param1.field_y + 12, param1.field_C + (param2 + 12));
        try {
          this.field_qb = param2;
          this.field_mb = param3;
          this.field_hb = param3;
          this.field_nb = param4;
          this.installContent(param1, (byte) -119);
        } catch (RuntimeException runtimeException) {
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) runtimeException), "bj.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + param3 + ',' + param4 + ')');
        }
    }

    final boolean snapDialogAnimation(int param0) {
        this.finishResize((byte) -106);
        if (param0 < 46) {
          return true;
        }
        return super.snapDialogAnimation(119);
    }

    private final void installContent(UiWidget param0, byte param1) {
        try {
          if (null != this.field_kb) {
            this.field_kb.unlink(-2193);
          }
          if (param0 != null) {
            param0.setBounds(this.field_qb + 6, 34, param0.field_C, param0.field_y, 6);
            this.field_kb = new AlphaWidgetContainer(param0);
          } else {
            this.field_kb = new AlphaWidgetContainer();
          }
          this.addChild(this.field_kb, 95);
          if (param1 > -18) {
            this.finishResize((byte) -62);
          }
          this.field_ib = null;
        } catch (RuntimeException runtimeException) {
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) runtimeException), "bj.W(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final void resizeCompleted(int param0) {
        if (param0 != 194) {
          return;
        }
        if (this.field_lb == ChatTextAndNavigationSupport.field_f) {
          return;
        }
        this.field_fb = 0;
        this.field_lb = LobbyContextMenu.field_Tb;
        this.installContent(this.field_ib, (byte) -27);
        this.field_kb.field_R = 0;
        this.field_ib = null;
    }

    boolean handleKey(char param0, int param1, int param2, UiWidget param3) {
        RuntimeException var5 = null;
        RuntimeException stackIn_13_0 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (super.handleKey(param0, param1, param2, param3)) {
            return true;
          }
          if (this.field_kb == null) {
            return false;
          }
          if (param1 == 98) {
            this.field_kb.takeFocus(~param2, param3);
          }
          if (param1 == 99) {
            this.field_kb.takeFocus(0, param3);
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_13_0 = var5;
          stackIn_13_1 = new StringBuilder().append("bj.KA(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_13_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(')').toString());
        }
    }

    final static int integerPower(int param0, int param1, int param2) {
        int var3_int = 0;
        RuntimeException var3 = null;
        int var4 = 0;
        int stackIn_3_0 = 0;
        int stackIn_12_0 = 0;
        RuntimeException decompiledCaughtException = null;
        var4 = Chess.field_G;
        try {
          if (param1 != -12076) {
            stackIn_3_0 = -33;
            return stackIn_3_0;
          }
          var3_int = 1;
          while (param0 > 1) {
            if ((1 & param0) != 0) {
              var3_int = var3_int * param2;
            }
            param0 = param0 >> 1;
            param2 = param2 * param2;
          }
          if (1 != param0) {
            return var3_int;
          }
          stackIn_12_0 = var3_int * param2;
          return stackIn_12_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) var3), "bj.R(" + param0 + ',' + param1 + ',' + param2 + ')');
        }
    }

    public static void releaseDeclaredStaticReferences(int param0) {
        if (param0 > 35) {
          field_eb = null;
          field_cb = null;
          field_db = null;
          field_pb = null;
          field_ob = null;
          field_bb = null;
          field_jb = null;
          return;
        }
    }

    final static void queueAudioEffectStream(PcmSampleStream param0, boolean param1) {
        if (!param1) {
          return;
        }
        try {
          AchievementNotification.field_n.addFirst((IntrusiveNode) (new ActiveMusicStream(param0, param0)), (byte) -57);
          SavedRasterState.field_s.addChildStream(param0);
        } catch (RuntimeException runtimeException) {
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) runtimeException), "bj.S(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    void replaceContent(UiWidget param0, int param1) {
        RuntimeException var3 = null;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          this.field_ib = param0;
          if (param1 <= 45) {
            return;
          }
          if (this.field_lb == ClientDisplaySupport.field_b) {
            this.resizeDialog(this.field_nb, this.field_ib.field_C + this.field_qb + 12, -18807, this.field_ib.field_y + 12);
            this.field_fb = 0;
            return;
          }
          if (this.field_lb == ChatTextAndNavigationSupport.field_f) {
            return;
          }
          this.field_lb = ChatTextAndNavigationSupport.field_f;
          this.field_fb = 0;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_9_0 = var3;
          stackIn_9_1 = new StringBuilder().append("bj.T(");
          if (param0 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param1).append(')').toString());
        }
    }

    static {
        field_cb = new MouseInputHandler();
    }
}
