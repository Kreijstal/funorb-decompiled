/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

final class DialogMessagePane extends DequeWidgetContainer implements WidgetActivationListener {
    static int field_K;
    static String field_J;
    static int[] field_E;
    static String field_H;
    private BitmapFont field_I;
    private String field_A;
    private int field_D;
    private int[] field_C;
    private InteractiveWidget[] field_B;
    static String field_F;
    private ProgressMessageDialog field_G;

    private final void growActions(int param0, int param1) {
        int var5 = 0;
        int var6 = OrbDefence.field_D ? 1 : 0;
        int var5Lifetime1;
        if (this.field_D >= param0) {
          return;
        }
        InteractiveWidget[] var7 = new InteractiveWidget[param0];
        InteractiveWidget[] var3 = var7;
        int[] var4 = new int[param0];
        if (param1 == 11339) {
          for (var5 = 0; this.field_D > var5; var5++) {
            var7[var5] = this.field_B[var5];
            var4[var5] = this.field_C[var5];
          }
          this.field_B = var3;
          this.field_C = var4;
          this.field_D = param0;
          return;
        }
        this.drawWidget(44, 28, 45, 89);
        for (var5Lifetime1 = 0; this.field_D > var5Lifetime1; var5Lifetime1++) {
          var7[var5Lifetime1] = this.field_B[var5Lifetime1];
          var4[var5Lifetime1] = this.field_C[var5Lifetime1];
        }
        this.field_B = var3;
        this.field_C = var4;
        this.field_D = param0;
    }

    DialogMessagePane(ProgressMessageDialog param0, BitmapFont param1, String param2) {
        super(0, 0, 288, 0, (WidgetRenderer) null);
        int var4_int = 0;
        this.field_D = 0;
        try {
          this.field_G = param0;
          this.field_A = param2;
          this.field_I = param1;
          var4_int = null != this.field_A ? this.field_I.textHeight(this.field_A, 260, this.field_I.field_H) : 0;
          this.setBounds(0, 0, var4_int + 22, (byte) -90, 288);
        } catch (RuntimeException runtimeException) {
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) runtimeException), "ec.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    final InteractiveWidget addListenerButton(String param0, int param1, WidgetEventListener param2) {
        InteractiveWidget var4 = null;
        RuntimeException var4_ref = null;
        int var5 = 0;
        InteractiveWidget stackIn_1_0 = null;
        RuntimeException stackIn_4_0 = null;
        StringBuilder stackIn_4_1 = null;
        String stackIn_5_2 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var4 = new InteractiveWidget(param0, param2);
          var4.field_j = (WidgetRenderer) ((Object) new ThreeSliceButtonPainter());
          var5 = -2 + this.field_r;
          this.setBounds(0, 0, this.field_r - param1, (byte) -90, this.field_m);
          var4.setBounds(7, var5, 30, (byte) -90, -14 + this.field_m);
          this.addChild(var4, (byte) 74);
          stackIn_1_0 = var4;
          return stackIn_1_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4_ref = decompiledCaughtException;
          stackIn_4_0 = var4_ref;
          stackIn_4_1 = new StringBuilder().append("ec.G(");
          if (param0 == null) {
            stackIn_5_2 = "null";
          } else {
            stackIn_5_2 = "{...}";
          }
          stackIn_7_1 = ((StringBuilder) (Object) stackIn_4_1).append(stackIn_5_2).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) stackIn_4_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(')').toString());
        }
    }

    public final void onWidgetActivated(byte param0, int param1, int param2, InteractiveWidget param3, int param4) {
        int var7 = 0;
        int var6_int = 0;
        int var8 = OrbDefence.field_D ? 1 : 0;
        int var6_intLifetime1;
        try {
          for (var6_int = 0; this.field_D > var6_int; var6_int++) {
            if (param3 == this.field_B[var6_int]) {
              var7 = this.field_C[var6_int];
              if (-1 != var7) {
                SecondaryNodeDeque.queueAccountDialogAction(this.field_C[var6_int], 0);
                break;
              }
              this.field_G.closeDialog(4210752);
              break;
            }
          }
          var6_intLifetime1 = -66 / ((param0 + 3) / 62);
        } catch (RuntimeException runtimeException) {
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) runtimeException), "ec.M(" + param0 + ',' + param1 + ',' + param2 + ',' + (param3 != null ? "{...}" : "null") + ',' + param4 + ')');
        }
    }

    final void addActionButton(String param0, int param1, int param2) {
        int var4_int = 0;
        RuntimeException var4 = null;
        RuntimeException stackIn_5_0 = null;
        StringBuilder stackIn_5_1 = null;
        String stackIn_6_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var4_int = this.field_D;
          this.growActions(1 + var4_int, 11339);
          this.field_B[var4_int] = this.addListenerButton(param0, ChatAndAccountNameSupport.bitwiseXor(param2, 15824), (WidgetEventListener) (this));
          this.field_C[var4_int] = param1;
          if (param2 == -15858) {
            return;
          }
          DialogMessagePane.requestReconnectAndCheckConnectionLostState(23);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_5_0 = var4;
          stackIn_5_1 = new StringBuilder().append("ec.Q(");
          if (param0 == null) {
            stackIn_6_2 = "null";
          } else {
            stackIn_6_2 = "{...}";
          }
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) stackIn_5_0), ((StringBuilder) (Object) stackIn_5_1).append(stackIn_6_2).append(',').append(param1).append(',').append(param2).append(')').toString());
        }
    }

    final static void initializeGameConnectionState(String param0, int param1, boolean param2, int param3, boolean param4, int param5, int param6, int param7, int param8, long param9, int param10, PlatformTaskDispatcher param11, int param12, int param13) {
        try {
          RuntimeException stackIn_16_0 = null;
          StringBuilder stackIn_16_1 = null;
          String stackIn_17_2 = null;
          StringBuilder stackIn_19_1 = null;
          String stackIn_20_2 = null;
          Throwable decompiledCaughtException = null;
          IOException var15 = null;
          RuntimeException var15_ref = null;
          try {
            NetworkArchiveRequest.field_t = new BitPacketBuffer(param1);
            GameOutputPacketState.field_b = new BitPacketBuffer(param7);
            ChatAndAccountNameSupport.field_a = param12;
            TilePathCandidate.field_e = param3;
            PasswordTextPainter.field_v = param6;
            ArchiveProvider.field_e = param0;
            LogoRotationSupport.field_a = param10;
            DisplayNameSelectionPanel.field_G = param9;
            SocialContactEntry.field_eb = param5;
            StatefulWidgetPainter.field_x = param8;
            if (param13 <= 23) {
              return;
            }
            PendingServiceRequest.field_i = param11;
            PacketBuffer.field_g = param4;
            DefaultTextWidgetRenderer.field_b = param2;
            if (null == PendingServiceRequest.field_i.field_v) {
              return;
            }
            try {
              InteractiveWidget.field_y = new BufferedRandomAccessFile(PendingServiceRequest.field_i.field_v, 64, 0);
              return;
            } catch (java.io.IOException decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var15 = (IOException) (Object) decompiledCaughtException;
              throw new RuntimeException(var15.toString());
            }
          } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            var15_ref = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_16_0 = var15_ref;
            stackIn_16_1 = new StringBuilder().append("ec.O(");
            if (param0 == null) {
              stackIn_17_2 = "null";
            } else {
              stackIn_17_2 = "{...}";
            }
            stackIn_19_1 = ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(',').append(param6).append(',').append(param7).append(',').append(param8).append(',').append(param9).append(',').append(param10).append(',');
            if (param11 == null) {
              stackIn_20_2 = "null";
            } else {
              stackIn_20_2 = "{...}";
            }
            throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) stackIn_16_0), ((StringBuilder) (Object) stackIn_19_1).append(stackIn_20_2).append(',').append(param12).append(',').append(param13).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final static void clearMeshFaceDepthBuckets(int param0) {
        int[] var1 = null;
        int var2 = 0;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        int[] var6 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1_ref = null;
        var5 = OrbDefence.field_D ? 1 : 0;
        try {
          var6 = ClientClockAndIntroState.field_a;
          var1 = var6;
          var2 = 0;
          var3 = -114 / ((4 - param0) / 42);
          var4 = var6.length;
          while (var2 < var4) {
            var6[var2++] = 0;
            var6[var2++] = 0;
            var6[var2++] = 0;
            var6[var2++] = 0;
            var6[var2++] = 0;
            var6[var2++] = 0;
            var6[var2++] = 0;
            var6[var2++] = 0;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1_ref = decompiledCaughtException;
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) var1_ref), "ec.H(" + param0 + ')');
        }
    }

    public static void clearDeclaredStaticReferences(byte param0) {
        field_E = null;
        field_F = null;
        field_H = null;
        field_J = null;
        if (param0 != 122) {
          DialogMessagePane.clearMeshFaceDepthBuckets(20);
        }
    }

    final void drawWidget(int param0, int param1, int param2, int param3) {
        super.drawWidget(param0, param1, param2, param3);
        this.field_I.drawParagraph(this.field_A, param3 + this.field_s + 14, param0 + this.field_n + 10, -28 + this.field_m, this.field_r, 16777215, -1, 0, 0, this.field_I.field_H);
    }

    final static boolean requestReconnectAndCheckConnectionLostState(int param0) {
        if (param0 == 783) {
          StandardContentDialog.field_Y = true;
          SharedInterfaceResources.field_c = ClientClockAndIntroState.correctedCurrentTimeMillis(114) + 15000L;
          return TextFieldValidator.field_k == 11 ? true : false;
        }
        return false;
    }

    static {
        field_H = "Passwords can only contain letters and numbers";
        field_J = "Create your own free Jagex account";
        field_F = "Player";
    }
}
