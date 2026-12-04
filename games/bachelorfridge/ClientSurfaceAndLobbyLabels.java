/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ClientSurfaceAndLobbyLabels extends IntrusiveNode {
    static int field_g;
    static Sprite[] field_i;
    static StandardContentDialog field_l;
    int[] field_m;
    static IndexedSprite field_f;
    static String[] field_k;
    boolean field_j;
    static Sprite field_h;

    final static int lookupCatalogTextIndex(int param0, int param1, int param2) {
        String var3 = TextInputWidget.field_E[param0][param2];
        var3 = var3.trim();
        var3 = var3.toLowerCase();
        if (!var3.equals("")) {
          int var4 = 53 / ((4 - param1) / 41);
          return ((IntegerValueNode) (DualLinkNode.field_f.get(true, (long)var3.hashCode()))).field_h;
        }
        return -1;
    }

    public static void releaseStatics(int param0) {
        field_k = null;
        field_l = null;
        field_h = null;
        field_f = null;
        if (param0 != -1) {
          return;
        }
        field_i = null;
    }

    ClientSurfaceAndLobbyLabels() {
        this.field_j = false;
    }

    static {
    }
}
