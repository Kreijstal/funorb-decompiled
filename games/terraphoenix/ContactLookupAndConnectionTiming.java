/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ContactLookupAndConnectionTiming {
    static int[] field_b;
    static Sprite[] field_a;
    static int field_g;
    static long field_f;
    static Archive field_d;
    static long field_c;
    static String field_e;

    public static void clearSharedAccountAndGlyphStatics(boolean param0) {
        field_e = null;
        if (!param0) {
          field_a = null;
          field_d = null;
          field_b = null;
          return;
        }
        ContactLookupAndConnectionTiming.markAppletStarted((byte) -25);
        field_a = null;
        field_d = null;
        field_b = null;
    }

    final static ContactListEntry findPrimaryContactByName(byte param0, String param1) {
        String var2 = null;
        ContactListEntry var3 = null;
        String var4 = null;
        int var5 = 0;
        String var6 = null;
        CharSequence var7 = null;
        CharSequence var8 = null;
        Object stackIn_5_0 = null;
        ContactListEntry stackIn_16_0 = null;
        RuntimeException stackIn_21_0 = null;
        StringBuilder stackIn_21_1 = null;
        String stackIn_22_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2_ref = null;
        var5 = Terraphoenix.field_V;
        try {
          if (param0 != -85) {
            var6 = (String) null;
            ContactLookupAndConnectionTiming.findPrimaryContactByName((byte) 0, (String) null);
          }
          if (ClientNoticeSelectionState.field_f == null) {
            stackIn_5_0 = null;
            return (ContactListEntry) (stackIn_5_0);
          }
          var7 = (CharSequence) ((Object) param1);
          var2 = StripedProgressWidget.normalizeDisplayName((byte) 126, var7);
          if (var2 == null) {
            var2 = param1;
          }
          var3 = (ContactListEntry) (ClientNoticeSelectionState.field_f.get(param0 + 203, (long)var2.hashCode()));
          while (var3 != null) {
            var8 = (CharSequence) ((Object) var3.field_Lb);
            var4 = StripedProgressWidget.normalizeDisplayName((byte) 65, var8);
            if (var4 == null) {
              var4 = var3.field_Lb;
            }
            if (var4.equals(var2)) {
              stackIn_16_0 = var3;
              return stackIn_16_0;
            }
            var3 = (ContactListEntry) (ClientNoticeSelectionState.field_f.findNextByKey((byte) -92));
          }
          return null;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          stackIn_21_0 = var2_ref;
          stackIn_21_1 = new StringBuilder().append("dm.C(").append(param0).append(',');
          if (param1 == null) {
            stackIn_22_2 = "null";
          } else {
            stackIn_22_2 = "{...}";
          }
          throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_21_0), ((StringBuilder) (Object) stackIn_21_1).append(stackIn_22_2).append(')').toString());
        }
    }

    final static void markAppletStarted(byte param0) {
        if (param0 >= -32) {
          ContactLookupAndConnectionTiming.markAppletStarted((byte) 65);
          ByteStorage.setAppletStartupMarker(AppletAndClientServices.getHostApplet(false), (byte) -110);
          return;
        }
        ByteStorage.setAppletStartupMarker(AppletAndClientServices.getHostApplet(false), (byte) -110);
    }

    static {
        int var1 = 0;
        int var2 = 0;
        int var0;
        field_f = 20000000L;
        field_b = new int[256];
        for (var1 = 0; 256 > var1; var1++) {
          var0 = var1;
          for (var2 = 0; 8 > var2; var2++) {
            if ((1 & var0) != 1) {
              var0 = var0 >>> 1;
            } else {
              var0 = var0 >>> 1 ^ -306674912;
            }
          }
          field_b[var1] = var0;
        }
        field_e = "HEX-2";
    }
}
