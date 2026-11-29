/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class FullscreenStatusDialog extends ResizableModalDialog implements WidgetActivationListener {
    static char[] field_db;
    private InteractiveWidget field_eb;
    static volatile boolean field_cb;
    static ClientConnectionState field_bb;
    static String field_ab;
    static DisplayNameSelectionPanel field_Z;

    public final void onWidgetActivated(int param0, byte param1, InteractiveWidget param2, int param3, int param4) {
        RuntimeException var6 = null;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 != 6) {
            return;
          }
          if (this.field_eb != param2) {
            return;
          }
          this.closeStatusNotice(2738);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_8_0 = var6;
          stackIn_8_1 = new StringBuilder().append("bh.B(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param3).append(',').append(param4).append(')').toString());
        }
    }

    public static void releaseDeclaredStaticReferences(byte param0) {
        field_Z = null;
        field_db = null;
        field_bb = null;
        if (param0 < 64) {
          field_ab = (String) null;
          field_ab = null;
          return;
        }
        field_ab = null;
    }

    private final InteractiveWidget createCloseButton(String param0, byte param1, WidgetEventListener param2) {
        InteractiveWidget var4 = null;
        RuntimeException var4_ref = null;
        int var5 = 0;
        InteractiveWidget stackIn_2_0 = null;
        InteractiveWidget stackIn_4_0 = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var4 = new InteractiveWidget(param0, param2);
          var4.field_A = (WidgetRenderer) ((Object) new TintedButtonRenderer());
          var5 = -6 + this.field_q;
          this.field_q = this.field_q + 38;
          if (param1 != 62) {
            stackIn_2_0 = (InteractiveWidget) null;
            return stackIn_2_0;
          }
          var4.setBounds(30, -113, 15, -16 + (this.field_v - 14), var5);
          this.addChild(-1, var4);
          this.refreshLayout(-5257);
          stackIn_4_0 = var4;
          return stackIn_4_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4_ref = decompiledCaughtException;
          stackIn_7_0 = var4_ref;
          stackIn_7_1 = new StringBuilder().append("bh.H(");
          if (param0 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          stackIn_10_1 = ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(')').toString());
        }
    }

    final static BinaryBitmapFont buildDecodedBinaryBitmapFont(byte param0, byte[] param1) {
        BinaryBitmapFont var2 = null;
        RuntimeException var2_ref = null;
        BinaryBitmapFont stackIn_2_0 = null;
        Object stackIn_5_0 = null;
        BinaryBitmapFont stackIn_7_0 = null;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 < 78) {
            stackIn_2_0 = (BinaryBitmapFont) null;
            return stackIn_2_0;
          }
          if (param1 == null) {
            stackIn_5_0 = null;
            return (BinaryBitmapFont) (stackIn_5_0);
          }
          var2 = new BinaryBitmapFont(param1, QuickChatParameterType.field_d, EmailLoginCredentials.field_e, SpriteDecodeWidths.field_b, MusicPatchEnvelope.field_e, ClientException.field_b);
          LoginCredentialKind.clearSpriteDecodeBuffers((byte) 106);
          stackIn_7_0 = var2;
          return stackIn_7_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          stackIn_10_0 = var2_ref;
          stackIn_10_1 = new StringBuilder().append("bh.I(").append(param0).append(',');
          if (param1 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(')').toString());
        }
    }

    final static void clearStartupLoadingBarResources(byte param0) {
        int var1 = 120 % ((param0 + 7) / 60);
        MouseInputHandler.field_a = null;
        DisplaySupport.field_a = null;
    }

    private final void closeStatusNotice(int param0) {
        if (!this.field_K) {
          return;
        }
        if (param0 == 2738) {
          this.field_K = false;
          return;
        }
        byte[] var3 = (byte[]) null;
        FullscreenStatusDialog.buildDecodedBinaryBitmapFont((byte) 29, (byte[]) null);
        this.field_K = false;
    }

    final static String decodeCp1252Bytes(byte[] param0, int param1) {
        int var2_int = 0;
        RuntimeException var2 = null;
        String stackIn_1_0 = null;
        RuntimeException stackIn_4_0 = null;
        StringBuilder stackIn_4_1 = null;
        String stackIn_5_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var2_int = -110 / ((-64 - param1) / 54);
          stackIn_1_0 = TitleMusicAndTextSupport.decodeCp1252String((byte) 41, param0.length, param0, 0);
          return stackIn_1_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_4_0 = var2;
          stackIn_4_1 = new StringBuilder().append("bh.A(");
          if (param0 == null) {
            stackIn_5_2 = "null";
          } else {
            stackIn_5_2 = "{...}";
          }
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) stackIn_4_0), ((StringBuilder) (Object) stackIn_4_1).append(stackIn_5_2).append(',').append(param1).append(')').toString());
        }
    }

    final static void registerMineEditorShortcut(MineEditorAction param0, byte param1) {
        int var4 = 0;
        int var2_int = ClientSoundAndShortcutSupport.field_b.size((byte) 66);
        int var3 = var2_int / 12;
        if (param1 != -115) {
          PacketBuffer var5 = (PacketBuffer) null;
          FullscreenStatusDialog.readBooleanByte((PacketBuffer) null, -119);
        }
        if (4 <= var3) {
          return;
        }
        try {
          var4 = var2_int + (1 - var3 * 12);
          ClientSoundAndShortcutSupport.field_b.addLast((byte) -105, new MineEditorShortcut(param0, var3, var4));
        } catch (RuntimeException runtimeException) {
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) runtimeException), "bh.C(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final static boolean readBooleanByte(PacketBuffer param0, int param1) {
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int stackIn_5_0 = 0;
        int stackIn_6_0 = 0;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 != -29320) {
            field_db = (char[]) null;
          }
          var2_int = param0.readUnsignedByte((byte) -54);
          stackIn_5_0 = (var2_int == 1) ? 1 : 0;
          var3 = stackIn_5_0;
          stackIn_6_0 = var3;
          return stackIn_6_0 != 0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_9_0 = var2;
          stackIn_9_1 = new StringBuilder().append("bh.F(");
          if (param0 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param1).append(')').toString());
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
          if (param1 == MenuSelectionInput.field_r) {
            var3 = PlaceIceEditorTool.field_d;
          } else {
            if (ConfirmedEmailAvailabilityValidator.field_k != param1) {
              if (param1 == MineAudioAndAssetSupport.field_a) {
                var3 = Bzip2State.field_F;
                this.field_q = this.field_q + 30;
              }
            } else {
              var3 = SoundCache.field_f;
              this.field_q = this.field_q + 10;
              if (BoundedRandomAccessFile.isAdaptiveCanvasResizeAllowed(0)) {
                this.field_q = this.field_q + 20;
                var3 = StatefulWidgetRenderer.field_s;
              }
            }
          }
          var4 = new UiWidget((String) (var3), (WidgetEventListener) null);
          var4.field_u = 0;
          var4.field_v = this.field_v;
          var4.field_t = 50;
          var4.field_q = 80;
          var4.field_A = (WidgetRenderer) ((Object) new DefaultTextWidgetRenderer(AchievementSubmission.field_q, 10, 10, 0, 10, 16777215, -1, 1, 0, 16, 0, 0, true));
          this.addChild(-1, var4);
          this.field_eb = this.createCloseButton(AccountServiceResult.field_f, (byte) 62, (WidgetEventListener) (this));
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_12_0 = var3;
          stackIn_12_1 = new StringBuilder().append("bh.<init>(");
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
          throw DelimitedTextField.wrapClientException((Throwable) (stackIn_12_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(')').toString());
        }
    }

    static {
        field_db = new char[]{(char)95, (char)97, (char)98, (char)99, (char)100, (char)101, (char)102, (char)103, (char)104, (char)105, (char)106, (char)107, (char)108, (char)109, (char)110, (char)111, (char)112, (char)113, (char)114, (char)115, (char)116, (char)117, (char)118, (char)119, (char)120, (char)121, (char)122, (char)48, (char)49, (char)50, (char)51, (char)52, (char)53, (char)54, (char)55, (char)56, (char)57};
        field_cb = true;
        field_bb = new ClientConnectionState();
        field_ab = "Ranking: Ice Breaker";
    }
}
