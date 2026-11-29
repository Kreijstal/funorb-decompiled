/*
 * Decompiled by CFR-JS 0.4.0.
 */
class NumericLoginCredentials extends LoginCredentials {
    private long field_h;
    static IntrusiveDeque field_d;
    static int field_c;
    static boolean field_f;
    private String field_g;
    static boolean field_e;

    public static void releaseDeclaredStaticReferences(int param0) {
        if (param0 != -7345) {
          NumericLoginCredentials.releaseDeclaredStaticReferences(3);
          field_d = null;
          return;
        }
        field_d = null;
    }

    final static void insertAdjacentNode(byte param0, IntrusiveNode param1, IntrusiveNode param2) {
        RuntimeException var3 = null;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        StringBuilder stackIn_11_1 = null;
        String stackIn_12_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param2.previous != null) {
            param2.unlink(true);
          }
          param2.next = param1;
          param2.previous = param1.previous;
          param2.previous.next = param2;
          param2.next.previous = param2;
          if (param0 == 52) {
            return;
          }
          NumericLoginCredentials.releaseDeclaredStaticReferences(18);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_8_0 = var3;
          stackIn_8_1 = new StringBuilder().append("na.C(").append(param0).append(',');
          if (param1 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          stackIn_11_1 = ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',');
          if (param2 == null) {
            stackIn_12_2 = "null";
          } else {
            stackIn_12_2 = "{...}";
          }
          throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(')').toString());
        }
    }

    final void writeCredentials(PacketBuffer param0, int param1) {
        try {
          param0.writeLong(true, this.field_h);
          param0.writeBase38String(this.field_g, (byte) -73);
          if (param1 >= -29) {
            field_e = true;
          }
        } catch (RuntimeException runtimeException) {
          throw LocalizedClientText.wrapException((Throwable) ((Object) runtimeException), "na.A(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    LoginCredentialKind getCredentialKind(boolean param0) {
        if (!param0) {
          return (LoginCredentialKind) null;
        }
        return DisplayMode.field_g;
    }

    NumericLoginCredentials(long param0, String param1) {
        try {
          this.field_h = param0;
          this.field_g = param1;
        } catch (RuntimeException runtimeException) {
          throw LocalizedClientText.wrapException((Throwable) ((Object) runtimeException), "na.<init>(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_f = false;
        field_e = true;
        field_d = new IntrusiveDeque();
    }

    /* Full JVM integer arguments; original narrow signature preserved. */
    final static void insertAdjacentNodeWithIntGuard(int param0, IntrusiveNode param1, IntrusiveNode param2) {
        RuntimeException var3 = null;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        StringBuilder stackIn_11_1 = null;
        String stackIn_12_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param2.previous != null) {
            param2.unlink(true);
          }
          param2.next = param1;
          param2.previous = param1.previous;
          param2.previous.next = param2;
          param2.next.previous = param2;
          if (param0 == 52) {
            return;
          }
          NumericLoginCredentials.releaseDeclaredStaticReferences(18);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_8_0 = var3;
          stackIn_8_1 = new StringBuilder().append("na.C(").append(param0).append(',');
          if (param1 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          stackIn_11_1 = ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',');
          if (param2 == null) {
            stackIn_12_2 = "null";
          } else {
            stackIn_12_2 = "{...}";
          }
          throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(')').toString());
        }
    }
}
