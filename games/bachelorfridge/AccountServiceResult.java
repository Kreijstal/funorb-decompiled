/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AccountServiceResult {
    static Sprite[] field_b;
    String[] suggestions;
    String message;
    static String field_i;
    static String field_f;
    boolean field_h;
    int statusCode;
    static int[] field_c;
    boolean success;

    public static void releaseStatics(int param0) {
        field_f = null;
        if (param0 == 0) {
          field_c = null;
          field_b = null;
          field_i = null;
          return;
        }
        field_c = (int[]) null;
        field_c = null;
        field_b = null;
        field_i = null;
    }

    final static void showActiveArenaBattle(Sprite param0, BattleScreen param1, byte param2) {
        int var5 = 0;
        int var4 = 0;
        boolean stackIn_6_0 = false;
        String stackIn_9_0 = null;
        boolean stackIn_27_0 = false;
        int[] stackIn_28_1 = null;
        RuntimeException stackIn_35_0 = null;
        StringBuilder stackIn_35_1 = null;
        String stackIn_36_2 = null;
        StringBuilder stackIn_38_1 = null;
        String stackIn_39_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var3_int = 0;
        RuntimeException var3 = null;
        CreatureActor[] var4_ref_ad__ = null;
        CreatureActor var6 = null;
        int var7 = 0;
        BattleScreen var8 = null;
        var7 = BachelorFridge.field_y;
        try {
          LobbySpectateAndArchiveState.field_j = param1;
          EmailValidationError.field_a = LobbySpectateAndArchiveState.field_j.field_G;
          if (param2 != -111) {
            var8 = (BattleScreen) null;
            AccountServiceResult.showActiveArenaBattle((Sprite) null, (BattleScreen) null, (byte) 68);
          }
          var3_int = LobbySpectateAndArchiveState.field_j.field_h.field_b;
          stackIn_6_0 = (var3_int == LobbySpectateAndArchiveState.field_j.field_n);
          FridgeFoodTutorialLesson.field_m = stackIn_6_0;
          if (var3_int < 0) {
            stackIn_9_0 = null;
          } else {
            stackIn_9_0 = LobbySpectateAndArchiveState.field_j.field_h.field_y[LobbySpectateAndArchiveState.field_j.field_h.field_b];
          }
          NameSuggestionsPanel.field_G = stackIn_9_0;
          ReportRulesAndMenuArtworkState.field_m = param0;
          if (null != EmailValidationError.field_a) {
            var4_ref_ad__ = EmailValidationError.field_a;
            for (var5 = 0; var4_ref_ad__.length > var5; var5++) {
              var6 = var4_ref_ad__[var5];
              if (var6 != null) {
                var6.restoreCreatureRestingPose(false);
              }
            }
            DraggableWidgetContainer.field_F = 0;
            for (var4 = 0; EmailValidationError.field_a.length > var4; var4++) {
              if (EmailValidationError.field_a[var4] != null) {
                DraggableWidgetContainer.field_F = DraggableWidgetContainer.field_F + 1;
              }
            }
            AttackOrder.updateBattleTurnControlLabel((byte) -117);
          } else {
            DraggableWidgetContainer.field_F = 0;
          }
          stackIn_27_0 = true;
          if (1 != LobbySpectateAndArchiveState.field_j.field_h.field_o) {
            stackIn_28_1 = AchievementsMenu.field_o;
          } else {
            stackIn_28_1 = UiWidget.field_l;
          }
          KeyboardSnapshotUpdater.calculateRightAlignedColumnBounds(stackIn_27_0, stackIn_28_1);
          if (FridgeFoodTutorialLesson.field_m) {
            LinkWidgetRenderer.playClientMusicAtFullVolume(FridgePlayerProfile.field_d, false, (byte) 73);
          } else {
            LinkWidgetRenderer.playClientMusicAtFullVolume(ByteStorage.field_h, false, (byte) 73);
          }
          UiWidget.field_g = false;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_35_0 = var3;
          stackIn_35_1 = new StringBuilder().append("eq.A(");
          if (param0 == null) {
            stackIn_36_2 = "null";
          } else {
            stackIn_36_2 = "{...}";
          }
          stackIn_38_1 = ((StringBuilder) (Object) stackIn_35_1).append(stackIn_36_2).append(',');
          if (param1 == null) {
            stackIn_39_2 = "null";
          } else {
            stackIn_39_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_35_0), ((StringBuilder) (Object) stackIn_38_1).append(stackIn_39_2).append(',').append(param2).append(')').toString());
        }
    }

    AccountServiceResult(boolean param0) {
        this.success = param0 ? true : false;
    }

    static {
        field_i = "Change display name";
        field_f = "You need to choose a name before you can log in. This is the name that will be displayed to other players.";
        field_c = new int[]{75, 165, 244, 324, 403};
    }
}
