/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class ByteStorage {
    static int field_f;
    static int field_e;
    static int field_c;
    static Sprite field_b;
    static Archive field_d;
    static String field_g;
    static IndexedSprite[] field_a;

    final static void checkMenuAnimationGuard(byte param0) {
        if (param0 > -100) {
          field_f = -51;
        }
    }

    final static void initializeArmorDefinitions(boolean param0) {
        int var1_int = 0;
        int var2 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        var2 = Terraphoenix.field_V;
        try {
          if (param0) {
            return;
          }
          for (var1_int = 0; 4 > var1_int; var1_int++) {
            LoginDialogAndParagraphLayout.field_a[var1_int] = new ArmorDefinition(var1_int);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw WeightedObjectCache.wrapException((Throwable) ((Object) var1), "ke.E(" + param0 + ')');
        }
    }

    abstract byte[] getBytes(boolean param0);

    abstract void setBytes(byte[] param0, boolean param1);

    final static void setAppletStartupMarker(java.applet.Applet param0, byte param1) {
        String var2 = null;
        String var3 = null;
        long var4 = 0L;
        try {
          GameTextArchiveLoader.field_e = true;
          var2 = "tuhstatbut";
          var3 = "rvnadlm";
          var4 = -1L;
          BrowserCookieSupport.writeBrowserCookie(var3, var4, (byte) 116, param0, var2);
          int var6 = -64 / ((param1 + 40) / 38);
        } catch (RuntimeException runtimeException) {
          throw WeightedObjectCache.wrapException((Throwable) ((Object) runtimeException), "ke.D(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    public static void clearStaticReferences(boolean param0) {
        field_g = null;
        if (!param0) {
          field_d = null;
          field_b = null;
          field_a = null;
          return;
        }
        field_g = (String) null;
        field_d = null;
        field_b = null;
        field_a = null;
    }

    static {
        MembershipMenuHelpers.configureMenuAnimationProgress(50, 100);
        field_g = "Left click to select destination";
    }
}
