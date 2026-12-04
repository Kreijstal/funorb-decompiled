/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class RasterSpanAndClientResources {
    static Sprite[] field_b;
    static IntrusiveDeque field_a;
    static int field_c;

    final static void dismissTransientChatMenus(byte param0) {
        if (param0 < -36) {
          BirthDateChatEnableForm.closeClientContextMenu(34);
          MusicPatch.dismissContactListPrompt((byte) -41);
          WeaveTextureFilter.field_z = null;
          LinearRemapTextureFilter.closeQuickChatMenu(0);
          return;
        }
        field_b = (Sprite[]) null;
        BirthDateChatEnableForm.closeClientContextMenu(34);
        MusicPatch.dismissContactListPrompt((byte) -41);
        WeaveTextureFilter.field_z = null;
        LinearRemapTextureFilter.closeQuickChatMenu(0);
    }

    public static void clearStaticReferences(int param0) {
        field_b = null;
        if (param0 != -7) {
          field_b = (Sprite[]) null;
          field_a = null;
          return;
        }
        field_a = null;
    }

    final static void fillRasterSpan(int param0, int param1, int[] param2, int param3, int param4) {
        RuntimeException stackIn_11_0 = null;
        StringBuilder stackIn_11_1 = null;
        String stackIn_12_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var5_int = 0;
        RuntimeException var5 = null;
        int var6 = 0;
        var6 = Vertigo2.field_L ? 1 : 0;
        try {
          param1--;
          param3--;
          var5_int = -7 + param3;
          while (var5_int > param1) {
            param1++;
            param2[param1] = param4;
            param1++;
            param2[param1] = param4;
            param1++;
            param2[param1] = param4;
            param1++;
            param2[param1] = param4;
            param1++;
            param2[param1] = param4;
            param1++;
            param2[param1] = param4;
            param1++;
            param2[param1] = param4;
            param1++;
            param2[param1] = param4;
          }
          while (param1 < param3) {
            param1++;
            param2[param1] = param4;
          }
          if (param0 <= -73) {
            return;
          }
          field_c = -5;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_11_0 = var5;
          stackIn_11_1 = new StringBuilder().append("ki.A(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_12_2 = "null";
          } else {
            stackIn_12_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_11_0), ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(',').append(param3).append(',').append(param4).append(')').toString());
        }
    }

    static {
        field_a = new IntrusiveDeque();
    }
}
