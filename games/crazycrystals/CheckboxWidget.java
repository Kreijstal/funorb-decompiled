/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class CheckboxWidget extends InteractiveWidget {
    static GameConnectionStage field_F;
    static int field_H;
    static LoginRequestType field_C;
    static int field_D;
    static String field_G;

    final static void returnFromOfflinePlayToLogin(byte param0) {
        if (!BoundedRandomAccessFile.field_c) {
          throw new IllegalStateException();
        }
        DialogMessagePane.field_z = true;
        CheckboxRenderer.showLoginDialogForAction(false, 1);
        if (param0 >= -36) {
          field_C = (LoginRequestType) null;
        }
        HighScoreSubmission.field_s = 0;
    }

    final void activateFromInput(int param0, int param1, int param2, int param3) {
        if (param2 >= -75) {
          field_D = 123;
        }
        this.field_A = !this.field_A ? true : false;
        super.activateFromInput(param0, param1, -106, param3);
    }

    final static void loadScoreTallySounds(ResourceArchive param0, int param1, ResourceArchive param2) {
        RuntimeException stackIn_13_0 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var3_int = 0;
        RuntimeException var3 = null;
        int var4 = 0;
        int var3_intLifetime1;
        var4 = CrazyCrystals.field_B;
        try {
          BorderedTextFieldRenderer.field_q = VorbisSample.loadByName(param2, "initialset", "level-complete").decodeAllToPcm();
          MainMenu.field_h = VorbisSample.loadByName(param2, "initialset", "crystal1-appear").decodeAllToPcm();
          GameLoginHandshake.field_a = VorbisSample.loadByName(param2, "initialset", "crystal2-appear").decodeAllToPcm();
          TeleportTile.field_p = VorbisSample.loadByName(param2, "initialset", "bomb-appear").decodeAllToPcm();
          TextCountingAndTutorialAssets.field_b = VorbisSample.loadByName(param2, "initialset", "ball-appear").decodeAllToPcm();
          SpiderCountStep.field_m = VorbisSample.loadByName(param2, "initialset", "key-appear").decodeAllToPcm();
          SecondCrystalCountStep.field_k = VorbisSample.loadByName(param2, "initialset", "spider-appear").decodeAllToPcm();
          for (var3_int = 0; var3_int < 7; var3_int++) {
            AppletCookieAndAchievementAssets.field_b[var3_int] = VorbisSample.loadByName(param2, "initialset", "bonus" + var3_int + "-appear").decodeAllToPcm();
          }
          Bomb.field_x = VorbisSample.loadByName(param2, "initialset", "penalty-appear").decodeAllToPcm();
          ServiceAcknowledgment.field_i = VorbisSample.loadByName(param2, "initialset", "crystal1-disappear").decodeAllToPcm();
          StandardContentDialog.field_cb = VorbisSample.loadByName(param2, "initialset", "crystal2-disappear").decodeAllToPcm();
          HighScoreAndQuickChatSupport.field_d = VorbisSample.loadByName(param2, "initialset", "ball-disappear").decodeAllToPcm();
          HoleTile.field_l = VorbisSample.loadByName(param2, "initialset", "key-disappear").decodeAllToPcm();
          SpiderTallyStep.field_i = VorbisSample.loadByName(param2, "initialset", "spider-disappear").decodeAllToPcm();
          if (param1 < 22) {
            field_D = -59;
          }
          for (var3_intLifetime1 = 0; 7 > var3_intLifetime1; var3_intLifetime1++) {
            DraggableWidgetContainer.field_L[var3_intLifetime1] = VorbisSample.loadByName(param2, "initialset", "bonus" + var3_intLifetime1 + "-disappear").decodeAllToPcm();
          }
          TallyAnimationData.field_a = VorbisSample.loadByName(param2, "initialset", "penalty-disappear").decodeAllToPcm();
          SessionMenuAndScoreState.field_f = SynthesizedSoundEffect.loadByName(param0, "initialset", "score-count").toPcmSample();
          ClientExceptionSupport.field_e = VorbisSample.loadByName(param2, "initialset", "score-end").decodeAllToPcm();
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_13_0 = var3;
          stackIn_13_1 = new StringBuilder().append("of.B(");
          if (param0 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          stackIn_16_1 = ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_13_0), ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(')').toString());
        }
    }

    CheckboxWidget(String param0, WidgetEventListener param1, boolean param2) {
        this(param0, param1);
        try {
          this.field_A = param2 ? true : false;
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "of.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ')');
        }
    }

    private CheckboxWidget(String param0, WidgetEventListener param1) {
        this(param0, ReflectionCheckRequest.field_j.field_p, param1);
        try {
          this.field_i = ReflectionCheckRequest.field_j.field_i;
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "of.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final static boolean isGameSocketLoggedIn(int param0) {
        boolean stackIn_6_0 = false;
        if (param0 != 0) {
          return true;
        }
        stackIn_6_0 = (FieldValidationState.field_c != null) && (ScoreTallyRevealPhase.field_k == LevelCompleteEntrancePhase.field_h);
        return stackIn_6_0;
    }

    public static void clearDeclaredStaticReferences(int param0) {
        field_F = null;
        field_C = null;
        field_G = null;
        if (param0 != 3) {
          field_G = (String) null;
        }
    }

    private CheckboxWidget(String param0, WidgetRenderer param1, WidgetEventListener param2) {
        super(param0, param1, param2);
        try {
          this.field_i = ReflectionCheckRequest.field_j.field_i;
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "of.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_F = new GameConnectionStage();
        field_G = "'<%1>' levels complete<br><col=<%0>>Proceeding to Bonus Levels";
        field_C = new LoginRequestType(3);
    }
}
