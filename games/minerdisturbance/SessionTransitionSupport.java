/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class SessionTransitionSupport {
    static boolean field_e;
    static boolean field_b;
    static ResourceArchive field_d;
    static volatile boolean field_a;
    static String field_c;

    final static void prepareDialogsForSessionTransition(int param0) {
        if (null != AccountDialogHostState.field_b) {
          AccountDialogHostState.field_b.snapAndPruneDialogs(true);
          if (null != AccountRequestState.field_e) {
            AccountRequestState.field_e.freezeNormalProgressAnimation(4595);
          }
          MineEditorShortcut.resetTooltipTracking(param0 ^ -9351);
          if (param0 == -9) {
            return;
          }
          field_c = (String) null;
          return;
        }
        if (null != AccountRequestState.field_e) {
          AccountRequestState.field_e.freezeNormalProgressAnimation(4595);
        }
        MineEditorShortcut.resetTooltipTracking(param0 ^ -9351);
        if (param0 != -9) {
          field_c = (String) null;
          return;
        }
    }

    final static boolean getAccountCreationOptIn(boolean param0) {
        if (!param0) {
          field_c = (String) null;
          return ArchiveIndex.field_o;
        }
        return ArchiveIndex.field_o;
    }

    public static void clearStaticReferences(int param0) {
        field_c = null;
        if (param0 != 26686) {
          return;
        }
        field_d = null;
    }

    final static void clearNewAchievementFlags(int param0) {
        int var2 = 0;
        int[] var1 = null;
        int var3 = 0;
        int[] var4 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1_ref = null;
        var3 = MinerDisturbance.field_ab;
        try {
          if (null == MidiPcmStream.field_x) {
            return;
          }
          var4 = MidiPcmStream.field_x;
          var1 = var4;
          if (param0 != 15257) {
            return;
          }
          for (var2 = 0; var2 < 8; var2++) {
            var4[var2] = 0;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1_ref = decompiledCaughtException;
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) var1_ref), "fa.B(" + param0 + ')');
        }
    }

    final static boolean hasSecondaryContactNamed(String param0, byte param1) {
        RuntimeException var2 = null;
        boolean stackIn_6_0 = false;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 >= 44) {
            stackIn_6_0 = (HighscoreAndContactSupport.findSecondaryContactByName(1, param0) != null);
            return stackIn_6_0;
          }
          return true;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_9_0 = var2;
          stackIn_9_1 = new StringBuilder().append("fa.E(");
          if (param0 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param1).append(')').toString());
        }
    }

    static {
        field_e = false;
        field_a = false;
        field_c = null;
    }
}
