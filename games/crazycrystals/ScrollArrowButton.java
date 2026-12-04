/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ScrollArrowButton extends MenuControl {
    private boolean field_i;
    static String field_h;
    static int field_j;

    final static void submitCampaignHighScore(int param0, int param1, int param2, int param3, int param4, int param5, int param6) {
        int var7 = param2 - param3;
        int var8 = var7 + (param2 + param4 * 100) * 100;
        ClientClockSupport.field_b = new HighScoreSubmission(param6, param1, BallClearingBonus.field_j, LoginMethodToken.field_g, field_j, ArchiveNetworkClient.field_l, new int[]{var8});
        if (param0 > -74) {
          field_h = (String) null;
        }
        if (!CampaignAndOfflineSupport.isOfflinePlayActive(-53)) {
          BombClearingBonus.queueAndWriteScoreSubmission(3, 51, ClientClockSupport.field_b);
        }
        MusicPatch.field_q = param3;
        FloorTile.field_m = param4;
        NineSliceRenderer.field_b = param2;
    }

    public static void resetStaticState(int param0) {
        if (param0 != 31441) {
          field_j = -109;
        }
        field_h = null;
    }

    ScrollArrowButton(int param0, int param1, int param2, int param3, boolean param4) {
        this.field_a = param0;
        this.field_c = param3;
        this.field_d = param1;
        this.field_i = param4 ? true : false;
        this.field_b = param2;
    }

    final void drawMenuControl(boolean param0, int param1, int param2) {
        ScoreTransferStep.drawMenuButtonFrame(this.field_c, param0, this.field_d, this.field_a, this.field_b, false);
        this.drawArrowGlyph(0, this.field_d, param2 + 1, this.field_a - 1);
        this.drawArrowGlyph(0, this.field_d, 2, param2 + this.field_a);
        this.drawArrowGlyph(0, this.field_d - 1, 2, this.field_a);
        this.drawArrowGlyph(0, 1 + this.field_d, 2, this.field_a);
        this.drawArrowGlyph(param1, this.field_d, param2 + 1, this.field_a);
    }

    final static long getMillisSinceGameSocketRead(int param0) {
        if (param0 != -1322) {
          field_j = 104;
        }
        return -MidiPcmStream.field_y + ClientClockSupport.correctedCurrentTimeMillis((byte) 82);
    }

    private final void drawArrowGlyph(int param0, int param1, int param2, int param3) {
        int var5 = 0;
        int var6 = CrazyCrystals.field_B;
        if (param2 != 2) {
          this.drawArrowGlyph(-104, 80, -33, 70);
        }
        if (!this.field_i) {
          for (var5 = 0; var5 < 7; var5++) {
            SoftwareRasterizer.drawHorizontalLine(-var5 + (-1 + (14 + param3)), -8 + (15 + param1 + var5), 2 + var5 * 2, param0);
          }
          SoftwareRasterizer.fillRectangle(-3 + (14 + param3), param1 + 15 - 1, 6, 7, param0);
        } else {
          SoftwareRasterizer.fillRectangle(param3 + 15 - 4, -7 + (-1 + param1) + 15, 6, 7, param0);
          for (var5 = 0; var5 < 7; var5++) {
            SoftwareRasterizer.drawHorizontalLine(-8 + (15 + param3) + var5, -1 + (15 + param1) + var5, 14 - var5 * 2, param0);
          }
        }
    }

    static {
        field_h = "Sticky Ball";
    }
}
