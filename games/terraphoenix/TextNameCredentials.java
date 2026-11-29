/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class TextNameCredentials extends LoginCredentials {
    private String field_j;
    static Archive field_h;
    static String field_i;
    private String field_k;

    final static void clearStaticReferences(int param0) {
        if (param0 != -22284) {
          field_h = (Archive) null;
        }
    }

    final LoginMethodCode getLoginMethod(int param0) {
        if (param0 != 0) {
          field_h = (Archive) null;
          return DialogFadePhase.field_a;
        }
        return DialogFadePhase.field_a;
    }

    final static boolean isServerSelectionBypassed(byte param0) {
        if (param0 > -71) {
          field_i = (String) null;
          return true;
        }
        return true;
    }

    public static void clearStaticReferences(byte param0) {
        field_h = null;
        field_i = null;
        if (param0 != -118) {
          TextNameCredentials.clearStaticReferences((byte) 116);
        }
    }

    final void writeCredentials(byte param0, PacketBuffer param1) {
        param1.writePrefixedString(this.field_k, -89);
        if (param0 != -2) {
          return;
        }
        try {
          param1.writeBase38String(-97, this.field_j);
        } catch (RuntimeException runtimeException) {
          throw WeightedObjectCache.wrapException((Throwable) ((Object) runtimeException), "mi.E(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    TextNameCredentials(String param0, String param1) {
        try {
          this.field_j = param1;
          this.field_k = param0;
        } catch (RuntimeException runtimeException) {
          throw WeightedObjectCache.wrapException((Throwable) ((Object) runtimeException), "mi.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_i = "To server list";
    }
}
