/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class SecondaryNodeDeque implements Iterable {
    static String field_b;
    DualLinkNode sentinel;
    static AccountConnectionPhase field_f;
    static int field_e;
    static String field_d;
    static int[] field_c;

    private SecondaryNodeDeque() throws Throwable {
        throw new Error();
    }

    public final Iterator iterator() {
        return (Iterator) ((Object) new SecondaryNodeDequeIterator(this));
    }

    public static void clearStaticReferences(int param0) {
        field_b = null;
        if (param0 > -51) {
          field_c = (int[]) null;
        }
        field_f = null;
        field_c = null;
        field_d = null;
    }

    final DualLinkNode removeFirst(int param0) {
        if (param0 != 0) {
          this.removeFirst(117);
        }
        DualLinkNode var2 = this.sentinel.secondaryNext;
        if (this.sentinel == var2) {
          return null;
        }
        var2.unlinkSecondary((byte) 13);
        return var2;
    }

    final static void applyQueuedKeyboardChanges(int param0) {
        Object var1 = null;
        int var2 = 0;
        int var4 = 0;
        Throwable decompiledCaughtException = null;
        RuntimeException var1_ref = null;
        var4 = Terraphoenix.field_V;
        try {
          var1 = BattleMessage.field_g;
          synchronized (var1) {
            InteractiveWidget.field_F = InteractiveWidget.field_F + 1;
            BattleUnit.field_V = ModalDialogHost.field_M;
            if (0 > MeshMaterial.field_e) {
              for (var2 = 0; var2 < 112; var2++) {
                AsyncUrlDownload.field_e[var2] = false;
              }
              MeshMaterial.field_e = SquadEquipmentScreen.field_h;
            } else {
              while (SquadEquipmentScreen.field_h != MeshMaterial.field_e) {
                var2 = LoginDialogAndParagraphLayout.field_g[SquadEquipmentScreen.field_h];
                SquadEquipmentScreen.field_h = SquadEquipmentScreen.field_h + 1 & 127;
                if (var2 >= 0) {
                  AsyncUrlDownload.field_e[var2] = true;
                  continue;
                }
                AsyncUrlDownload.field_e[~var2] = false;
              }
            }
            ModalDialogHost.field_M = ClientErrorsAndLoadingText.field_g;
          }
          if (param0 != 1) {
            SecondaryNodeDeque.clearStaticReferences(122);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1_ref = (RuntimeException) (Object) decompiledCaughtException;
          throw WeightedObjectCache.wrapException((Throwable) ((Object) var1_ref), "tc.B(" + param0 + ')');
        }
    }

    final void addLast(DualLinkNode param0, byte param1) {
        try {
          if (param0.secondaryPrevious != null) {
            param0.unlinkSecondary((byte) 13);
          }
          param0.secondaryPrevious = this.sentinel.secondaryPrevious;
          param0.secondaryNext = this.sentinel;
          param0.secondaryPrevious.secondaryNext = param0;
          int var3_int = -73 / ((param1 + 57) / 49);
          param0.secondaryNext.secondaryPrevious = param0;
        } catch (RuntimeException runtimeException) {
          throw WeightedObjectCache.wrapException((Throwable) ((Object) runtimeException), "tc.E(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final static String decodeCp1252String(byte param0, byte[] param1, int param2, int param3) {
        int var6 = 0;
        int incrementValue$0 = 0;
        char[] var4 = null;
        int var5 = 0;
        int var7 = 0;
        int var9 = 0;
        char[] var10 = null;
        char[] var11 = null;
        char[] var12 = null;
        String stackIn_16_0 = null;
        RuntimeException stackIn_19_0 = null;
        StringBuilder stackIn_19_1 = null;
        String stackIn_20_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var4_ref = null;
        int var8 = 0;
        var9 = Terraphoenix.field_V;
        try {
          var12 = new char[param2];
          var11 = var12;
          var10 = var11;
          var4 = var10;
          if (param0 != -114) {
            field_b = (String) null;
          }
          var5 = 0;
          for (var6 = 0; var6 < param2; var6++) {
            var7 = 255 & param1[var6 + param3];
            if (var7 != 0) {
              if (var7 >= 128 &&
                var7 < 160) {
                var8 = SpriteState.field_s[var7 - 128];
                if (0 == var8) {
                  var8 = 63;
                }
                var7 = var8;
              }
              incrementValue$0 = var5;
              var5++;
              var10[incrementValue$0] = (char)var7;
            }
          }
          stackIn_16_0 = new String(var12, 0, var5);
          return stackIn_16_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4_ref = decompiledCaughtException;
          stackIn_19_0 = var4_ref;
          stackIn_19_1 = new StringBuilder().append("tc.C(").append(param0).append(',');
          if (param1 == null) {
            stackIn_20_2 = "null";
          } else {
            stackIn_20_2 = "{...}";
          }
          throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_19_0), ((StringBuilder) (Object) stackIn_19_1).append(stackIn_20_2).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    final static int squaredScreenDistance(boolean param0, int param1, int param2, int param3, int param4) {
        if (param0) {
          field_d = (String) null;
        }
        return (param1 - param3) * (-param3 + param1) + (-param2 + param4) * (-param2 + param4);
    }

    static {
        field_b = "This password is part of your Player Name, and would be easy to guess";
        field_f = new AccountConnectionPhase();
        field_d = "Unfortunately your configuration doesn't support fullscreen mode.";
    }
}
