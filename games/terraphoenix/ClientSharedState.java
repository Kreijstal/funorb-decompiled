/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ClientSharedState {
    static MouseInputHandler mouseHandler;
    static FullscreenFocusCanvas field_b;
    static String field_a;
    static int[] field_c;
    static String field_e;

    final static int[] createAchievementStateWords(int param0) {
        if (param0 != 3922) {
          return (int[]) null;
        }
        return new int[8];
    }

    final static void selectStartupLoadingMessages(int param0, int param1) {
        NodeHashTableIterator.field_i = BattleMessage.field_c[param0];
        ProgressMessageDialog.field_hb = SingleChildWidgetContainer.field_C[param0];
        CampaignSaveQueue.field_e = LevelMap.field_h[param0];
        int var2 = 48 % ((-54 - param1) / 46);
    }

    final static int pollClientAccountUi(boolean param0, int param1, int param2, int param3) {
        if (param3 <= 32) {
          return -113;
        }
        return PcmResampler.pollAccountUiActions(1);
    }

    final static boolean containsNameOrReverseIgnoringUnderscores(String param0, int param1, String param2) {
        int var3_int = 0;
        String var4 = null;
        boolean stackIn_5_0 = false;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        StringBuilder stackIn_11_1 = null;
        String stackIn_12_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3 = null;
        try {
          var3_int = 81 / ((param1 - 57) / 41);
          param2 = DefaultWidgetThemeSupport.replaceCharacter(125, "", param2, '_');
          var4 = ArmourAssetsAndSpriteOutlines.reverseString((byte) -117, param0);
          stackIn_5_0 = (param2.indexOf(param0) != -1) || (param2.indexOf(var4) != -1);
          return stackIn_5_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_8_0 = var3;
          stackIn_8_1 = new StringBuilder().append("a.A(");
          if (param0 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          stackIn_11_1 = ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_12_2 = "null";
          } else {
            stackIn_12_2 = "{...}";
          }
          throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(')').toString());
        }
    }

    public static void clearStaticReferences(int param0) {
        field_b = null;
        mouseHandler = null;
        field_e = null;
        field_a = null;
        if (param0 > 8) {
          field_c = null;
          return;
        }
        field_c = (int[]) null;
        field_c = null;
    }

    static {
        mouseHandler = new MouseInputHandler();
        field_a = "Passwords can only contain letters and numbers";
        field_e = "Instructions";
    }
}
