/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class FullscreenStatusDialog extends ResizableModalDialog implements WidgetActivationListener {
    private InteractiveWidget field_X;
    static int field_ab;
    static String field_Y;
    static String field_Z;
    static IndexedSprite[] field_W;

    private final void closeStatusNotice(int param0) {
        int var2 = 93 % ((68 - param0) / 58);
        if (!this.field_J) {
          return;
        }
        this.field_J = false;
    }

    final static String decodeBase37DisplayName(long param0, int param1) {
        StringBuilder discarded$0 = null;
        int var3;
        long var4;
        StringBuilder var6;
        long var7;
        int var9;
        int var10;
        int var11;
        var11 = Terraphoenix.field_V;
        if (0L >= param0) {
          return null;
        }
        if (param0 >= 6582952005840035281L) {
          return null;
        }
        if (param0 % 37L == 0L) {
          return null;
        }
        var3 = 0;
        var4 = param0;
        while (var4 != 0L) {
          var4 = var4 / 37L;
          var3++;
        }
        var6 = new StringBuilder(var3);
        while (param0 != 0L) {
          var7 = param0;
          param0 = param0 / 37L;
          var9 = LoadingProgressState.field_a[(int)(var7 - 37L * param0)];
          if (var9 == 95) {
            var10 = var6.length() - 1;
            var9 = 160;
            var6.setCharAt(var10, Character.toUpperCase(var6.charAt(var10)));
          }
          discarded$0 = var6.append((char) var9);
        }
        var6.reverse();
        if (param1 != -12382) {
          return (String) null;
        }
        var6.setCharAt(0, Character.toUpperCase(var6.charAt(0)));
        return var6.toString();
    }

    public final void onWidgetActivated(InteractiveWidget param0, int param1, int param2, int param3, int param4) {
        try {
          if (this.field_X == param0) {
            this.closeStatusNotice(126);
          }
          int var6_int = 102 % ((-5 - param4) / 57);
        } catch (RuntimeException runtimeException) {
          throw WeightedObjectCache.wrapException((Throwable) ((Object) runtimeException), "hi.I(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ')');
        }
    }

    private final InteractiveWidget createCloseButton(boolean param0, String param1, WidgetEventListener param2) {
        InteractiveWidget var4 = null;
        RuntimeException var4_ref = null;
        int var5 = 0;
        InteractiveWidget stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var4 = new InteractiveWidget(param1, param2);
          if (param0) {
            field_W = (IndexedSprite[]) null;
          }
          var4.listener = (WidgetActionListener) ((Object) new ActionButtonStyle());
          var5 = -6 + this.height;
          this.height = this.height + 38;
          var4.setBounds(var5, (byte) 80, -16 + (-14 + this.width), 15, 30);
          this.addChild((byte) 95, var4);
          this.refreshLayout(0);
          stackIn_3_0 = var4;
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4_ref = decompiledCaughtException;
          stackIn_6_0 = var4_ref;
          stackIn_6_1 = new StringBuilder().append("hi.G(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          stackIn_9_1 = ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',');
          if (param2 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(')').toString());
        }
    }

    FullscreenStatusDialog(ModalDialogHost param0, FullscreenNoticeType param1) {
        super(param0, 200, 150);
        Object var3 = null;
        Object stackIn_12_0 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        RuntimeException decompiledCaughtException = null;
        UiWidget var4 = null;
        try {
          var3 = null;
          if (ClientErrorsAndLoadingText.field_d == param1) {
            var3 = DelayedGamePacket.field_h;
          } else {
            if (ProxySocketConnector.field_e != param1) {
              if (param1 == BattleProjectile.field_r) {
                this.height = this.height + 30;
                var3 = GameArchiveAndMembershipSupport.field_a;
              }
            } else {
              var3 = CachedArchiveSource.field_i;
              this.height = this.height + 10;
              if (CheckboxWidgetRenderer.canUseAdaptiveSize(-20512)) {
                var3 = PcmPlayerPump.field_a;
                this.height = this.height + 20;
              }
            }
          }
          var4 = new UiWidget((String) (var3), (WidgetEventListener) null);
          var4.height = 80;
          var4.y = 50;
          var4.width = this.width;
          var4.x = 0;
          var4.listener = (WidgetActionListener) ((Object) new DefaultTextWidgetRenderer(DelayedGamePacket.field_l, 10, 10, 0, 10, 16777215, -1, 1, 0, 16, 0, 0, true));
          this.addChild((byte) 95, var4);
          this.field_X = this.createCloseButton(false, RasterBuffer.field_e, (WidgetEventListener) (this));
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_12_0 = var3;
          stackIn_12_1 = new StringBuilder().append("hi.<init>(");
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
          throw WeightedObjectCache.wrapException((Throwable) (stackIn_12_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(')').toString());
        }
    }

    public static void clearDisplayNameSupportStatics(int param0) {
        field_Z = null;
        if (param0 != 0) {
          FullscreenStatusDialog.decodeBase37DisplayName(-21L, -41);
          field_Y = null;
          field_W = null;
          return;
        }
        field_Y = null;
        field_W = null;
    }

    static {
        field_Y = " cost: 14tus";
        field_Z = "The account name you use to access RuneScape and other Jagex.com games";
    }
}
