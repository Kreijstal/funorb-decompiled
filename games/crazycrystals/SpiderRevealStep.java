/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class SpiderRevealStep extends SpiderTallyStep {
    static int field_n;
    private int field_l;
    static int[] field_j;
    static ModelMesh[] field_o;
    private int field_m;
    static PcmSample field_p;
    static FullscreenNoticeType field_r;
    static String field_q;
    static BitmapFont field_k;

    final PuzzleTile createTallyDisplayTile(boolean param0, int param1, int param2, int param3, AnimatedScoreTallyPhase param4) {
        RuntimeException var6 = null;
        String var7 = null;
        Spider stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0) {
            var7 = (String) null;
            SpiderRevealStep.createLoginCredentials(-72, true, 42L, (String) null, (String) null);
          }
          this.field_l = this.field_l + param3;
          this.field_m = this.field_m + 1;
          stackIn_3_0 = new Spider(IsaacRandom.field_g, true);
          return (PuzzleTile) ((Object) stackIn_3_0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_6_0 = var6;
          stackIn_6_1 = new StringBuilder().append("rn.H(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    final static String[] wrapTextAndNormalizeLineBreaks(String param0, byte param1) {
        int var2_int = 0;
        String[] var3 = null;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        String[] stackIn_8_0 = null;
        RuntimeException stackIn_11_0 = null;
        StringBuilder stackIn_11_1 = null;
        String stackIn_12_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        var6 = CrazyCrystals.field_B;
        try {
          var2_int = LevelMenuRow.field_q.lineCount(param0, 148);
          var3 = new String[var2_int];
          LevelMenuRow.field_q.wrapText(param0, new int[]{148}, var3);
          var4 = 0;
          while (true) {
            if (var4 >= var3.length) {
              var4 = -61 / ((param1 - 30) / 40);
              stackIn_8_0 = var3;
              return stackIn_8_0;
            }
            while (true) {
              var5 = var3[var4].indexOf("<br>");
              if (var5 >= 0) {
                var3[var4] = var3[var4].substring(0, var5) + var3[var4].substring(4 + var5);
                continue;
              }
              break;
            }
            var4++;
          }
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_11_0 = var2;
          stackIn_11_1 = new StringBuilder().append("rn.A(");
          if (param0 == null) {
            stackIn_12_2 = "null";
          } else {
            stackIn_12_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_11_0), ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(',').append(param1).append(')').toString());
        }
    }

    final void playQueuedTallySounds(byte param0) {
        TextLayout.field_d.playSampleWithPan(SecondCrystalCountStep.field_k, 100, 48 * KeyTile.field_m * this.field_m, this.field_l / this.field_m);
        this.field_m = 0;
        int var2 = -42 / ((29 - param0) / 42);
        this.field_l = 0;
    }

    final ScoreTallyStep nextTallyStep(byte param0) {
        if (param0 >= -127) {
          AnimatedScoreTallyPhase var3 = (AnimatedScoreTallyPhase) null;
          this.createTallyDisplayTile(true, 103, 109, -114, (AnimatedScoreTallyPhase) null);
        }
        return (ScoreTallyStep) ((Object) new ScoreModifierRevealStep());
    }

    final static LoginCredentials createLoginCredentials(int param0, boolean param1, long param2, String param3, String param4) {
        RuntimeException var6 = null;
        AlternateUsernameLoginCredentials stackIn_5_0 = null;
        EmailLoginCredentials stackIn_7_0 = null;
        EncodedNameLoginCredentials stackIn_11_0 = null;
        RuntimeException stackIn_14_0 = null;
        StringBuilder stackIn_14_1 = null;
        String stackIn_15_2 = null;
        StringBuilder stackIn_17_1 = null;
        String stackIn_18_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param2 == 0L &&
            param4 != null) {
            stackIn_7_0 = new EmailLoginCredentials(param4, param3);
            return (LoginCredentials) ((Object) stackIn_7_0);
          }
          if (param1) {
            stackIn_5_0 = new AlternateUsernameLoginCredentials(param2, param3);
            return (LoginCredentials) ((Object) stackIn_5_0);
          }
          if (param0 != 0) {
            field_o = (ModelMesh[]) null;
          }
          stackIn_11_0 = new EncodedNameLoginCredentials(param2, param3);
          return (LoginCredentials) ((Object) stackIn_11_0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_14_0 = var6;
          stackIn_14_1 = new StringBuilder().append("rn.D(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          stackIn_17_1 = ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(',');
          if (param4 == null) {
            stackIn_18_2 = "null";
          } else {
            stackIn_18_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_14_0), ((StringBuilder) (Object) stackIn_17_1).append(stackIn_18_2).append(')').toString());
        }
    }

    public static void clearClientSharedResources(int param0) {
        field_r = null;
        field_j = null;
        field_o = null;
        field_p = null;
        if (param0 >= -72) {
          SpiderRevealStep.getStartupLoadingStatusText(-52);
        }
        field_q = null;
        field_k = null;
    }

    SpiderRevealStep() {
        this.field_l = 0;
        this.field_m = 0;
    }

    final static String getStartupLoadingStatusText(int param0) {
        if (param0 < ~FirstCrystalCountStep.field_j) {
          return RasterStateSupport.field_b;
        }
        if (null != SecondaryNodeDeque.field_e) {
          if (!SecondaryNodeDeque.field_e.ensureIndexLoaded((byte) 102)) {
            return ModelMesh.field_h;
          }
          return QueuedKeyboardEvents.field_a;
        }
        if (!MembershipBenefitsMenu.field_k.ensureIndexLoaded((byte) 102)) {
          return MainMenu.field_n;
        }
        if (!MembershipBenefitsMenu.field_k.tryLoadGroupByName(-20402, "commonui")) {
          return ProfileDataRequest.field_j + " - " + MembershipBenefitsMenu.field_k.getGroupLoadPercentByName("commonui", -38) + "%";
        }
        if (!TextLinkRenderer.field_c.ensureIndexLoaded((byte) 102)) {
          return NetworkArchiveRequest.field_w;
        }
        if (!TextLinkRenderer.field_c.tryLoadGroupByName(param0 ^ 20403, "commonui")) {
          return PasswordValidator.field_k + " - " + TextLinkRenderer.field_c.getGroupLoadPercentByName("commonui", -60) + "%";
        }
        if (!FullscreenFocusCanvas.field_a.ensureIndexLoaded((byte) 102)) {
          return ClientServicesAndAudioState.field_d;
        }
        if (!FullscreenFocusCanvas.field_a.tryLoadAllGroups(false)) {
          return ResultScenePhase.field_a + " - " + FullscreenFocusCanvas.field_a.getArchiveLoadPercent(3492) + "%";
        }
        return ClientErrorReporter.field_a;
    }

    static {
        int var0 = 0;
        field_j = new int[16];
        for (var0 = 0; 16 > var0; var0++) {
          field_j[var0] = 198149 * var0;
        }
        field_q = null;
        field_r = new FullscreenNoticeType();
    }
}
