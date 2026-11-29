/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class StrongObjectCacheEntry extends WeightedObjectCacheEntry {
    static String field_s;
    private Object field_r;

    final static void beginGameScreenTransition(int param0, int param1, byte param2) {
        HighlightedTextWidgetRenderer.field_o = 1;
        IsaacRandom.field_e = param1;
        if (param2 > -22) {
          StrongObjectCacheEntry.releaseDeclaredStaticReferences(-126);
          AccountDialogLayout.field_a = param0;
          return;
        }
        AccountDialogLayout.field_a = param0;
    }

    final Object getValue(byte param0) {
        int var2 = -30 % ((param0 + 35) / 39);
        return this.field_r;
    }

    public static void releaseDeclaredStaticReferences(int param0) {
        if (param0 != 1) {
          field_s = (String) null;
          field_s = null;
          return;
        }
        field_s = null;
    }

    final boolean isSoftReference(int param0) {
        if (param0 != -19429) {
          this.isSoftReference(26);
          return false;
        }
        return false;
    }

    StrongObjectCacheEntry(Object param0, int param1) {
        super(param1);
        try {
          this.field_r = param0;
        } catch (RuntimeException runtimeException) {
          throw LevelGrid.toClientException((Throwable) ((Object) runtimeException), "ad.<init>(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    static {
        field_s = "Friends can be added in multiplayer<nbsp>games";
    }
}
