/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class SecondaryNodeDeque implements Iterable {
    DualLinkNode sentinel;
    static java.applet.Applet field_e;
    static String[] field_d;
    static int field_a;
    static IndexedSprite[] field_c;

    public final Iterator iterator() {
        return (Iterator) ((Object) new SecondaryNodeDequeIterator(this));
    }

    final static LogoMeshMaterial[] decodeStartupLogoMaterials(int param0, GamePacketBuffer param1) {
        int var5 = 0;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        LogoMeshMaterial[] var4 = null;
        int var6_int = 0;
        LogoMeshMaterial var6 = null;
        int var7 = 0;
        Object stackIn_3_0 = null;
        LogoMeshMaterial[] stackIn_11_0 = null;
        RuntimeException stackIn_14_0 = null;
        StringBuilder stackIn_14_1 = null;
        String stackIn_15_2 = null;
        RuntimeException decompiledCaughtException = null;
        var7 = MonkeyPuzzle2.field_F ? 1 : 0;
        try {
          var2_int = param1.readBits(8, 8);
          if (var2_int > 0) {
            stackIn_3_0 = null;
            return (LogoMeshMaterial[]) (stackIn_3_0);
          }
          var3 = param1.readBits(param0 - 4, param0);
          var4 = new LogoMeshMaterial[var3];
          for (var5 = 0; var5 < var3; var5++) {
            if (ValidationStatusWidget.readBooleanBit(100, param1)) {
              var6 = new LogoMeshMaterial();
              param1.readBits(8, 24);
              param1.readBits(8, 24);
              var6.field_e = param1.readBits(8, 24);
              param1.readBits(param0 - 4, 9);
              param1.readBits(8, 12);
              param1.readBits(8, 12);
              param1.readBits(param0 - 4, 12);
              var4[var5] = var6;
            } else {
              var6_int = param1.readBits(param0 ^ 4, GameSocketAndFullscreenSupport.integerBitWidth((byte) 105, var5 - 1));
              var4[var5] = var4[var6_int];
            }
          }
          stackIn_11_0 = var4;
          return stackIn_11_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_14_0 = var2;
          stackIn_14_1 = new StringBuilder().append("ni.C(").append(param0).append(',');
          if (param1 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) stackIn_14_0), ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(')').toString());
        }
    }

    final void addLast(int param0, DualLinkNode param1) {
        try {
          if (null != param1.field_e) {
            param1.unlinkSecondary(7847);
          }
          if (param0 != 12) {
            field_d = (String[]) null;
          }
          param1.field_g = this.sentinel;
          param1.field_e = this.sentinel.field_e;
          param1.field_e.field_g = param1;
          param1.field_g.field_e = param1;
        } catch (RuntimeException runtimeException) {
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) runtimeException), "ni.B(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final static void detachKeyboardListeners(java.awt.Component param0, byte param1) {
        try {
          param0.removeKeyListener(TextFieldValidator.field_k);
          if (param1 > -123) {
            java.awt.Component var3 = (java.awt.Component) null;
            SecondaryNodeDeque.detachKeyboardListeners((java.awt.Component) null, (byte) -124);
          }
          param0.removeFocusListener(TextFieldValidator.field_k);
          RasterStateSupport.field_a = -1;
        } catch (RuntimeException runtimeException) {
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) runtimeException), "ni.D(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final DualLinkNode removeFirst(byte param0) {
        if (param0 > -73) {
          GamePacketBuffer var3 = (GamePacketBuffer) null;
          SecondaryNodeDeque.decodeStartupLogoMaterials(109, (GamePacketBuffer) null);
        }
        DualLinkNode var2 = this.sentinel.field_g;
        if (var2 == this.sentinel) {
          return null;
        }
        var2.unlinkSecondary(7847);
        return var2;
    }

    private SecondaryNodeDeque() throws Throwable {
        throw new Error();
    }

    public static void clearStaticReferences(byte param0) {
        field_c = null;
        field_e = null;
        if (param0 < 81) {
          return;
        }
        field_d = null;
    }

    static {
        field_d = new String[255];
        field_a = 0;
        field_c = new IndexedSprite[4];
    }
}
