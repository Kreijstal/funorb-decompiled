/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ClientStartupSupport {
    static IntrusiveDeque field_f;
    static int field_b;
    static FrameTimer field_d;
    static String field_a;
    static String field_g;
    static String field_c;
    static int field_e;

    final static ResourceArchive openStartupArchive(boolean param0, int param1, boolean param2, int param3, boolean param4) {
        if (param4) {
          return DefaultTextWidgetRenderer.createCachedResourceArchive(-104, param1, false, param2, param0, param3);
        }
        field_c = (String) null;
        return DefaultTextWidgetRenderer.createCachedResourceArchive(-104, param1, false, param2, param0, param3);
    }

    public static void clearStaticReferences(byte param0) {
        field_f = null;
        field_d = null;
        field_a = null;
        field_g = null;
        if (param0 >= 125) {
          field_c = null;
          return;
        }
        field_d = (FrameTimer) null;
        field_c = null;
    }

    final static void enterInteractiveLoginStage(byte param0) {
        if (ClientStartupState.field_b == 10) {
          InteractiveLoginLauncher.launchInteractiveLogin((byte) 117);
          ClientStartupState.field_b = 11;
        } else {
          if (!ClearFluidEditorTool.isStartupReadinessCheckEnabled(false)) {
            InteractiveLoginLauncher.launchInteractiveLogin((byte) 117);
            ClientStartupState.field_b = 11;
          }
        }
        if (param0 > -2) {
          field_d = (FrameTimer) null;
        }
        HuffmanDecoder.field_a = true;
    }

    final static boolean tryLoadStartupArchiveGroups(ResourceArchive param0, byte param1) {
        RuntimeException var2 = null;
        boolean stackIn_3_0 = false;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 <= 122) {
            ClientStartupSupport.clearStaticReferences((byte) 53);
          }
          stackIn_3_0 = param0.tryLoadAllGroups(-1);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_6_0 = var2;
          stackIn_6_1 = new StringBuilder().append("eb.D(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param1).append(')').toString());
        }
    }

    static {
        field_b = 0;
        field_a = "Visit the Account Management section on the main site to view.";
        field_f = new IntrusiveDeque();
        field_c = "Warning: if you quit, you will lose any game you are in the middle of!";
        field_g = "By clicking Create, you agree to the <%0><hotspot=0>Terms of Use</hotspot><%1> and <%0><hotspot=1>Privacy Policy</hotspot><%1>.";
        field_e = 0;
    }
}
