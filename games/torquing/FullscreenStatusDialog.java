/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class FullscreenStatusDialog extends ResizableModalDialog implements WidgetActivationListener {
    static boolean[] field_P;
    static boolean field_R;
    private InteractiveWidget field_O;
    static BinaryBitmapFont field_N;
    static PalettedBitmapFont field_Q;

    public static void clearDeclaredStaticReferences(int param0) {
        field_Q = null;
        field_P = null;
        if (param0 != 50) {
          return;
        }
        field_N = null;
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
          if (AgeValidator.field_l == param1) {
            var3 = ScaledLine.field_h;
          } else {
            if (MeshFaceNormal.field_b == param1) {
              this.height = this.height + 10;
              var3 = AlternateUsernameLoginCredentials.field_j;
              if (AchievementStateRequest.canUseAdaptiveCanvasSize(-116)) {
                this.height = this.height + 20;
                var3 = ThresholdTextureOperation.field_v;
              }
            } else {
              if (param1 == AppletContextSupport.field_b) {
                var3 = AccountServiceResult.field_c;
                this.height = this.height + 30;
              }
            }
          }
          var4 = new UiWidget((String) (var3), (WidgetEventListener) null);
          var4.height = 80;
          var4.x = 0;
          var4.width = this.width;
          var4.y = 50;
          var4.renderer = (WidgetRenderer) ((Object) new DefaultTextWidgetRenderer(ProgressDialog.field_R, 10, 10, 0, 10, 16777215, -1, 1, 0, 16, 0, 0, true));
          this.addChild(var4, -6938);
          this.field_O = this.createCloseButton((WidgetEventListener) (this), true, ShapeRasterState.field_i);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_12_0 = var3;
          stackIn_12_1 = new StringBuilder().append("i.<init>(");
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
          throw RichTextWidget.wrapThrowable((Throwable) (stackIn_12_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(')').toString());
        }
    }

    public final void onWidgetActivated(byte param0, InteractiveWidget param1, int param2, int param3, int param4) {
        InteractiveWidget discarded$1 = null;
        String var7 = null;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var6 = null;
        try {
          if (this.field_O == param1) {
            this.closeStatusNotice(true);
          }
          if (param0 > -85) {
            var7 = (String) null;
            discarded$1 = this.createCloseButton((WidgetEventListener) null, false, (String) null);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_8_0 = var6;
          stackIn_8_1 = new StringBuilder().append("i.NA(").append(param0).append(',');
          if (param1 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(')').toString());
        }
    }

    final static byte[] getNoisePermutation(int param0, int param1) {
        NoisePermutationEntry var2;
        byte[] var3;
        Random var4;
        int var5;
        int var6;
        int var7;
        int var8;
        int var9;
        byte[] var10;
        byte[] var11;
        int var5Lifetime1;
        var9 = Torquing.field_u;
        if (param0 != 10758) {
          FullscreenStatusDialog.clearDeclaredStaticReferences(-52);
        }
        var2 = (NoisePermutationEntry) (PerlinNoiseTextureOperation.field_v.get((long)param1, 4604));
        if (var2 == null) {
          var11 = new byte[512];
          var10 = var11;
          var3 = var10;
          var4 = new Random((long)param1);
          for (var5 = 0; var5 < 255; var5++) {
            var3[var5] = (byte)var5;
          }
          for (var5Lifetime1 = 0; var5Lifetime1 < 255; var5Lifetime1++) {
            var6 = -var5Lifetime1 + 255;
            var7 = RadialSelectorWidget.nextBoundedRandomInt(var6, (byte) 124, var4);
            var8 = var11[var7];
            var3[var7] = var11[var6];
            var3[511 - var5Lifetime1] = (byte) var8;
            var3[var6] = (byte) var8;
          }
          var2 = new NoisePermutationEntry(var11);
          PerlinNoiseTextureOperation.field_v.put((long)param1, var2, 0);
        }
        return var2.field_v;
    }

    private final void closeStatusNotice(boolean param0) {
        if (!this.field_D) {
          return;
        }
        if (!param0) {
          field_N = (BinaryBitmapFont) null;
        }
        this.field_D = false;
    }

    private final InteractiveWidget createCloseButton(WidgetEventListener param0, boolean param1, String param2) {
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
          var4 = new InteractiveWidget(param2, param0);
          if (!param1) {
            field_R = true;
          }
          var4.renderer = (WidgetRenderer) ((Object) new ThemedButtonRenderer());
          var5 = -6 + this.height;
          this.height = this.height + 38;
          var4.setBounds((byte) -85, 15, var5, 30, -16 + (-14 + this.width));
          this.addChild(var4, -6938);
          this.refreshLayout((byte) 88);
          stackIn_3_0 = var4;
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4_ref = decompiledCaughtException;
          stackIn_6_0 = var4_ref;
          stackIn_6_1 = new StringBuilder().append("i.E(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          stackIn_9_1 = ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(')').toString());
        }
    }

    static int bitwiseXor(int param0, int param1) {
        return param0 ^ param1;
    }

    static {
        field_R = false;
        field_P = new boolean[112];
    }
}
