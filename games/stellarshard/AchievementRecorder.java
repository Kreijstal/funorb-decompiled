/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AchievementRecorder {
    static AccountPasswordRules field_d;
    static String field_b;
    static String field_e;
    static String field_c;
    static String field_a;

    final static boolean hasSecondaryContactByName(byte param0, String param1) {
        int var2_int = 0;
        RuntimeException var2 = null;
        boolean stackIn_3_0 = false;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var2_int = 5 / ((param0 - 42) / 39);
          stackIn_3_0 = (ProgressMessageDialog.findSecondaryContactByName(true, param1) != null);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_6_0 = var2;
          stackIn_6_1 = new StringBuilder().append("hj.B(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw SavedRasterState.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    final static void decodeStartupLogoSound(ResourceArchive param0, int param1) {
        VorbisSample.decodeSetup(param0.getFileByName("headers.packvorbis", "", (byte) -12));
        VorbisSample var2 = VorbisSample.loadByName(param0, "jagex logo2.packvorbis", "");
        if (param1 != 23987) {
          return;
        }
        try {
          var2.decodeAllToPcm();
        } catch (RuntimeException runtimeException) {
          throw SavedRasterState.wrapClientException((Throwable) ((Object) runtimeException), "hj.E(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final static void pushSpriteRasterTarget(Sprite param0, int param1) {
        LabeledWidgetContainer.saveCurrentRasterState(false);
        if (param1 != 1) {
          return;
        }
        try {
          SoftwareRasterizer.setRasterBuffer(param0.field_z, param0.field_w, param0.field_x);
        } catch (RuntimeException runtimeException) {
          throw SavedRasterState.wrapClientException((Throwable) ((Object) runtimeException), "hj.A(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final static void recordAchievementEarned(int param0, int param1, int param2) {
        ArchiveIndex.field_d = ArchiveIndex.field_d + param1;
        AccountTextCharacterCheck.field_f = AccountTextCharacterCheck.field_f + NineSliceRenderer.field_b * param1;
        int var3 = param2 << param1;
        if ((var3 & ScorePopup.field_d) != 0) {
          return;
        }
        ScorePopup.field_d = ScorePopup.field_d | var3;
        ProxyAuthenticationRequiredException.field_a = ProxyAuthenticationRequiredException.field_a | var3;
        EmailLoginCredentials.field_i.addLast(-46, new AchievementNotification(param1));
        if (TooltipState.field_c) {
          return;
        }
        if (DualLinkNode.isStandaloneMode(-1)) {
          GamePacketState.field_c.addLast(-47, new PendingProgressSubmission(param1, param0, PendingRankingTableRequest.field_p, AccountTextCharacterCheck.field_f, ArchiveIndex.field_d, NineSliceRenderer.field_b));
          return;
        }
        IntHashTable.queueProgressSubmission(ArchiveIndex.field_d, NineSliceRenderer.field_b, (byte) 15, PendingRankingTableRequest.field_p, AccountTextCharacterCheck.field_f, param1, param0, 4);
    }

    public static void clearStaticReferences(int param0) {
        field_c = null;
        field_a = null;
        field_b = null;
        int var1 = 61 % ((66 - param0) / 55);
        field_d = null;
        field_e = null;
    }

    static {
        field_d = new AccountPasswordRules();
        field_c = "Collect the powerups shown below to improve your weapons and defences.";
        field_b = "From only <%0>/month";
        field_a = "Connection timed out. Please try using a different server.";
        field_e = "Create a free account to start using this feature";
    }
}
