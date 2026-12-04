/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class DeferredGamePacket extends IntrusiveNode {
    int field_j;
    static int field_k;
    long field_l;
    static RgbSprite field_n;
    static String[] field_i;
    static int field_o;
    byte[] field_m;

    public static void clearDeclaredStaticReferences(int param0) {
        field_n = null;
        if (param0 != 10625) {
          field_n = (RgbSprite) null;
          field_i = null;
          return;
        }
        field_i = null;
    }

    final static String getRequestedPolicyPage(int param0) {
        if (param0 != -21) {
          DeferredGamePacket.clearDeclaredStaticReferences(85);
          return DungeonConstructionBudget.field_d;
        }
        return DungeonConstructionBudget.field_d;
    }

    DeferredGamePacket(long param0, int param1, byte[] param2) {
        try {
          this.field_m = param2;
          this.field_l = param0;
          this.field_j = param1;
        } catch (RuntimeException runtimeException) {
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) runtimeException), "ao.<init>(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    final static boolean shouldDrawStartupScreen(byte param0) {
        int var1 = -108 / ((param0 - 29) / 43);
        if (CheckboxRenderer.field_c < 20) {
          return true;
        }
        if (!AccountServiceResult.isClientAndArchiveStartupReady(22084)) {
          return true;
        }
        if (ContentTransitionDialog.field_sb <= 0) {
          return false;
        }
        if (!SecondaryNodeDeque.isStartupDisplayAllowed(false)) {
          return true;
        }
        return false;
    }

    static {
        field_i = new String[]{"Pit Immunity", "Such is the dexterity of the <%0> that he can traverse any pit without danger of failure."};
    }
}
