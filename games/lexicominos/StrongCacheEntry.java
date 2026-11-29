/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class StrongCacheEntry extends WeightedCacheEntry {
    static QuickChatParameterType field_w;
    static int field_t;
    private Object field_v;
    static int[] field_x;
    static String field_u;
    static byte[][] field_s;

    final Object getCachedValue(byte param0) {
        if (param0 != 30) {
          StrongCacheEntry.releaseDeclaredStaticReferences(70);
          return this.field_v;
        }
        return this.field_v;
    }

    final static RgbSprite[] buildWidgetFrameSprites(int param0, int param1, boolean param2, int param3) {
        if (!param2) {
          return ArchiveNetworkClient.buildSolidNineSliceFrame(param0, param1, 1, param3, 3);
        }
        field_s = (byte[][]) null;
        return ArchiveNetworkClient.buildSolidNineSliceFrame(param0, param1, 1, param3, 3);
    }

    final boolean isSoftReference(byte param0) {
        int var2 = -20 % ((-6 - param0) / 48);
        return false;
    }

    public static void releaseDeclaredStaticReferences(int param0) {
        field_w = null;
        field_s = (byte[][]) null;
        field_u = null;
        if (param0 != -8601) {
          StrongCacheEntry.releaseDeclaredStaticReferences(-12);
          field_x = null;
          return;
        }
        field_x = null;
    }

    StrongCacheEntry(Object param0, int param1) {
        super(param1);
        try {
          this.field_v = param0;
        } catch (RuntimeException runtimeException) {
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) runtimeException), "gj.<init>(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    static {
        field_x = new int[128];
        field_s = new byte[50][];
        field_u = "Visit the Account Management section on the main site to view.";
        field_w = new QuickChatParameterType(0, 2, 2, 1);
    }
}
