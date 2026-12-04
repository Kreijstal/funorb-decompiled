/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LevelLostScene extends AnimatedResultScene {
    static int[] field_i;
    private int field_j;
    int field_n;
    static boolean field_m;
    private double field_l;
    private int field_h;
    static long field_f;
    int field_o;
    private int field_g;
    private int field_k;

    final static void setLoginResponseMessage(int param0, String[] param1, int param2, String param3) {
        RuntimeException var4 = null;
        int var5 = 0;
        boolean stackIn_13_0 = false;
        RuntimeException stackIn_17_0 = null;
        StringBuilder stackIn_17_1 = null;
        String stackIn_18_2 = null;
        StringBuilder stackIn_20_1 = null;
        String stackIn_21_2 = null;
        RuntimeException decompiledCaughtException = null;
        var5 = CrazyCrystals.field_B;
        try {
          if (param0 != -13405) {
            field_m = false;
          }
          AccountCreationAndBoardSupport.field_c = ValidationStatusWidget.field_P;
          if (param2 == 255) {
            stackIn_13_0 = !(MirrorTile.field_n >= 13);
            BombTallyStep.field_i = PlayerAndAccountResultSupport.createAccountSuccessResult(stackIn_13_0, (byte) 119);
            return;
          }
          if (param2 < 100) {
            BombTallyStep.field_i = AccountErrorAndReportState.createAccountErrorResult(param3, 20, param2);
            return;
          }
          if (param2 <= 105) {
            BombTallyStep.field_i = ResizableModalDialog.createAccountSuggestionsResult(param1, 169);
            return;
          }
          BombTallyStep.field_i = AccountErrorAndReportState.createAccountErrorResult(param3, 20, param2);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_17_0 = var4;
          stackIn_17_1 = new StringBuilder().append("r.I(").append(param0).append(',');
          if (param1 == null) {
            stackIn_18_2 = "null";
          } else {
            stackIn_18_2 = "{...}";
          }
          stackIn_20_1 = ((StringBuilder) (Object) stackIn_17_1).append(stackIn_18_2).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_21_2 = "null";
          } else {
            stackIn_21_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_17_0), ((StringBuilder) (Object) stackIn_20_1).append(stackIn_21_2).append(')').toString());
        }
    }

    final static String repeatCharacter(boolean param0, char param1, int param2) {
        int var4 = 0;
        int var5 = CrazyCrystals.field_B;
        char[] var6 = new char[param2];
        char[] var3 = var6;
        if (param0) {
          for (var4 = 0; param2 > var4; var4++) {
            var6[var4] = param1;
          }
          return new String(var6);
        }
        return (String) null;
    }

    public static void clearStaticReferences(int param0) {
        if (param0 != 27) {
          field_i = (int[]) null;
          field_i = null;
          return;
        }
        field_i = null;
    }

    final void drawResultScene(int param0) {
        if (param0 != -1771219320) {
          this.drawResultScene(26);
          this.drawResultBoard(this.field_l, true);
          return;
        }
        this.drawResultBoard(this.field_l, true);
    }

    LevelLostScene() {
        String[] var3 = null;
        String[] var4 = null;
        String[] var5 = null;
        Cp1252AndClientTiming.setTargetFrameRate(false, 60);
        TextLayout.field_d.playSampleWithPan(RankingTableRequest.field_k, 100, 128 * StrongCacheEntry.field_r, 8192);
        if (SecondCrystalRevealStep.field_g == 1) {
          var3 = new String[]{"     @   @@@ @ @ @@@ @       ", "     @   @   @ @ @   @       ", "     @   @   @ @ @   @       ", "     @   @@  @ @ @@  @       ", "     @   @    @  @   @       ", "     @   @    @  @   @       ", "     @@@ @@@  @  @@@ @@@     ", "                             ", "@ @ @@ @@@ @  @@@ @@@ @@ @  @", "@ @ @  @ @ @  @ @ @ @ @  @@ @", "@ @ @  @ @ @  @ @ @ @ @  @@ @", "@ @ @@ @@  @  @ @ @@  @@ @ @@", " @  @  @ @ @  @ @ @ @ @  @ @@", " @  @  @ @ @  @ @ @ @ @  @  @", " @  @@ @ @ @@ @@@ @ @ @@ @  @"};
          this.field_g = 35;
          this.field_l = 7.8;
          this.field_k = 17;
          this.field_h = 33;
          this.field_o = 50;
          this.field_j = 3;
          this.field_n = (int)Math.ceil(this.field_l * (double)this.field_h * 0.5 - (double)(-7 + this.field_h) * this.field_l + 240.0);
          FloatingScoreLabel.field_a = ProfileDataRequest.buildAsciiTileBoard(this.field_g, -27919, this.field_k, var3, this.field_j, this.field_h);
          GameLoginHandshake.field_b = (int)Math.floor(-240.0 + (-((double)this.field_k * this.field_l) + this.field_l * (double)this.field_h * 0.5));
          this.field_c = (ResultScenePhase) ((Object) new LevelLostEntrancePhase(this));
          return;
        }
        if (SecondCrystalRevealStep.field_g != 2) {
          if (SecondCrystalRevealStep.field_g == 3) {
            var4 = new String[]{"        @@@ @@@ @  @ @@@ @@@         ", "         @  @   @@ @  @  @           ", "         @  @@@ @ @@  @  @@@         ", "         @  @   @  @  @  @           ", "         @  @@@ @  @  @  @@@         ", "                                     ", "@  @ @@@ @ @  @  @ @ @@@ @  @ @@@ @@@", "@@ @ @ @ @ @ @ @ @@@ @   @@ @  @  @  ", "@ @@ @ @ @ @ @ @ @ @ @@@ @ @@  @  @@@", "@  @ @ @  @  @@@ @ @ @   @  @  @  @  ", "@  @ @@@  @  @ @ @ @ @@@ @  @  @  @@@"};
            this.field_j = 3;
            this.field_l = 6.0;
            this.field_o = 50;
            this.field_h = 27;
            this.field_g = 44;
            this.field_k = 15;
            this.field_n = (int)Math.ceil(this.field_l * (double)this.field_h * 0.5 - (double)(-7 + this.field_h) * this.field_l + 240.0);
            FloatingScoreLabel.field_a = ProfileDataRequest.buildAsciiTileBoard(this.field_g, -27919, this.field_k, var4, this.field_j, this.field_h);
            GameLoginHandshake.field_b = (int)Math.floor(-240.0 + (-((double)this.field_k * this.field_l) + this.field_l * (double)this.field_h * 0.5));
            this.field_c = (ResultScenePhase) ((Object) new LevelLostEntrancePhase(this));
            return;
          }
          this.field_k = 13;
          this.field_h = 23;
          this.field_g = 25;
          this.field_l = 12.0;
          var5 = new String[]{"@   @@@ @ @ @@@ @  ", "@   @   @ @ @   @  ", "@   @@  @ @ @@  @  ", "@   @    @  @   @  ", "@@@ @@@  @  @@@ @@@", "                   ", "  @   @@@ @@@ @@@  ", "  @   @ @ @    @   ", "  @   @ @ @@@  @   ", "  @   @ @   @  @   ", "  @@@ @@@ @@@  @   "};
          this.field_j = 3;
          this.field_o = 30;
          this.field_n = (int)Math.ceil(this.field_l * (double)this.field_h * 0.5 - (double)(-7 + this.field_h) * this.field_l + 240.0);
          FloatingScoreLabel.field_a = ProfileDataRequest.buildAsciiTileBoard(this.field_g, -27919, this.field_k, var5, this.field_j, this.field_h);
          GameLoginHandshake.field_b = (int)Math.floor(-240.0 + (-((double)this.field_k * this.field_l) + this.field_l * (double)this.field_h * 0.5));
          this.field_c = (ResultScenePhase) ((Object) new LevelLostEntrancePhase(this));
          return;
        }
        this.field_h = 27;
        this.field_o = 33;
        this.field_l = 9.4;
        this.field_k = 15;
        this.field_g = 30;
        this.field_j = 3;
        String[] var6 = new String[]{"@  @ @@@ @ @ @@@  @  @ @", "@@ @  @  @ @ @   @ @ @ @", "@ @@  @  @ @ @@  @@@ @ @", "@  @  @   @  @   @ @ @ @", "@  @ @@@  @  @@@ @ @ @@@", "                        ", "  @@@ @@@ @@@@ @@  @ @  ", "  @ @ @   @  @ @ @ @ @  ", "  @@@ @@  @@@  @ @ @ @  ", "  @   @   @  @ @ @ @ @  ", "  @   @@@ @  @ @@  @@@  "};
        this.field_n = (int)Math.ceil(this.field_l * (double)this.field_h * 0.5 - (double)(-7 + this.field_h) * this.field_l + 240.0);
        FloatingScoreLabel.field_a = ProfileDataRequest.buildAsciiTileBoard(this.field_g, -27919, this.field_k, var6, this.field_j, this.field_h);
        GameLoginHandshake.field_b = (int)Math.floor(-240.0 + (-((double)this.field_k * this.field_l) + this.field_l * (double)this.field_h * 0.5));
        this.field_c = (ResultScenePhase) ((Object) new LevelLostEntrancePhase(this));
    }

    static {
        field_m = false;
    }
}
