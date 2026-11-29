/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class CacheEntry extends DualLinkNode {
    int field_t;
    static int field_s;
    static String field_q;
    static ProgressDialog field_r;

    public static void releaseDeclaredStaticReferences(int param0) {
        field_q = null;
        field_r = null;
        int var1 = 112 % ((param0 + 54) / 34);
    }

    CacheEntry(int param0) {
        this.field_t = param0;
    }

    final static void showDisplayNameSelection(byte param0) {
        if (IsaacCipher.field_m != null) {
          IsaacCipher.field_m.closeDialog(true);
        }
        UnderlinedTextRenderer.field_g = new DisplayNameSelectionPanel();
        if (param0 <= -43) {
          MandelbrotTextureOperation.field_x.replaceContent(UnderlinedTextRenderer.field_g, 33);
          return;
        }
        CacheEntry.releaseDeclaredStaticReferences(8);
        MandelbrotTextureOperation.field_x.replaceContent(UnderlinedTextRenderer.field_g, 33);
    }

    final static void queueBrowserPage(String param0, byte param1) {
        try {
          if (param1 != 31) {
            field_r = (ProgressDialog) null;
          }
          IntrusiveNodeHashTable.field_c = param0;
          TextureSampleOperation.setPendingAccountAction(param1 + 97, 12);
        } catch (RuntimeException runtimeException) {
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) runtimeException), "d.D(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    abstract Object getValue(int param0);

    abstract boolean isSoftReference(byte param0);

    static {
        field_q = "Account created successfully!";
        field_s = 0;
    }
}
