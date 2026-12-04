/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

abstract class RenderEffect {
    static String field_d;
    HardwareRenderer field_b;
    static Hashtable field_e;
    static boolean field_c;
    static int field_a;

    abstract void disableEffect(boolean param0);

    abstract void refreshEffectState(boolean param0, boolean param1);

    void updateEffectTextureTransform(int param0) {
        if (param0 != 18580) {
          this.updateEffectProjection(-55);
        }
    }

    void updateEffectRenderMode(int param0) {
        if (param0 > -117) {
          field_e = (Hashtable) null;
        }
    }

    abstract boolean isEffectSupported(int param0);

    abstract void bindEffectTexture(int param0, int param1, HardwareTexture param2);

    public static void clearDeclaredStaticReferences(byte param0) {
        field_e = null;
        int var1 = -89 % ((0 - param0) / 52);
        field_d = null;
    }

    void updateEffectProjection(int param0) {
        if (param0 != 404277666) {
          field_e = (Hashtable) null;
        }
    }

    abstract void updateEffectParameters(int param0, int param1, int param2);

    abstract void enableEffect(boolean param0, byte param1);

    final static DisplayMode[] enumerateDisplayModes(SystemTaskService param0, int param1) {
        String stackIn_22_2 = null;
        int var7 = AceOfSkies.obfuscationControl ? 1 : 0;
        try {
          if (!param0.isFullscreenAvailable((byte) 84)) {
            DisplayMode[] stackIn_3_0 = new DisplayMode[]{};
            return stackIn_3_0;
          }
          SystemTask var8 = param0.requestDisplayModes(param1 ^ 1175069693);
          while (var8.status == 0) {
            IntrusiveNode.sleepMillis(10L, false);
          }
          if (param1 != 1175069442) {
            DisplayMode[] stackIn_9_0 = (DisplayMode[]) null;
            return stackIn_9_0;
          }
          if (var8.status == 2) {
            DisplayMode[] stackIn_13_0 = new DisplayMode[]{};
            return stackIn_13_0;
          }
          int[] var10 = (int[]) (var8.result);
          int[] var9 = var10;
          int[] var3 = var9;
          DisplayMode[] var4 = new DisplayMode[var10.length >> 2];
          for (int var5 = 0; var5 < var4.length; var5++) {
            DisplayMode var6 = new DisplayMode();
            var4[var5] = var6;
            var6.field_f = var3[var5 << 2];
            var6.field_b = var3[1 + (var5 << 2)];
            var6.field_d = var3[(var5 << 2) + 2];
            var6.field_a = var3[3 + (var5 << 2)];
          }
          DisplayMode[] stackIn_18_0 = var4;
          return stackIn_18_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var2 = decompiledCaughtException;
          RuntimeException stackIn_21_0 = var2;
          StringBuilder stackIn_21_1 = new StringBuilder().append("sk.M(");
          if (param0 == null) {
            stackIn_22_2 = "null";
          } else {
            stackIn_22_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_21_0), ((StringBuilder) (Object) stackIn_21_1).append(stackIn_22_2).append(',').append(param1).append(')').toString());
        }
    }

    void updateEffectFogParameters(int param0) {
        if (param0 != 10) {
          field_a = -26;
        }
    }

    void updateEffectModelView(byte param0) {
        if (param0 != -25) {
          HardwareTexture var3 = (HardwareTexture) null;
          this.bindEffectTexture(98, 67, (HardwareTexture) null);
        }
    }

    RenderEffect(HardwareRenderer param0) {
        try {
          this.field_b = param0;
        } catch (RuntimeException runtimeException) {
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "sk.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_d = "Achieved";
        field_e = new Hashtable();
        field_c = false;
    }
}
