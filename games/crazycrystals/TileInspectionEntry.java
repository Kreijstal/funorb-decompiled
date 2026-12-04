/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class TileInspectionEntry {
    static PcmSample field_c;
    String field_b;
    String[] field_o;
    int field_f;
    static int field_k;
    PuzzleTile field_a;
    private int field_d;
    TileInspectionEntry field_n;
    RgbSprite field_l;
    boolean field_i;
    private int field_j;
    int field_g;
    static int field_e;
    private int field_h;
    private int field_m;

    final void drawTileInspectionPanel(int param0) {
        this.drawInspectionEntry(-25, 158);
        if (param0 > -33) {
          this.field_m = -49;
        }
    }

    public static void clearStaticReferences(int param0) {
        if (param0 != 12) {
          return;
        }
        field_c = null;
    }

    private final void drawInspectionEntry(int param0, int param1) {
        int var4;
        int var5;
        int var6;
        int var7;
        String var7_ref_String;
        String var8;
        int var9;
        int var10;
        int var11;
        int var12;
        RasterClipSnapshot var13;
        String var14;
        String var15;
        String var16;
        String var17;
        String var18;
        String var19;
        String var20;
        String var21;
        String var22;
        String var7_ref_StringLifetime1;
        var11 = CrazyCrystals.field_B;
        var13 = RasterClipManager.pushClippedRasterArea(72 + (param1 + 4), 486, 0, 534, param1 + 4);
        var4 = -126 % ((71 - param0) / 38);
        if (var13 == null) {
          return;
        }
        if (this.field_a != null) {
          this.field_a.drawTile(24, 35, 24, false, 24 + (param1 + 4), 486);
        }
        if (this.field_l != null) {
          param1 -= 2;
          this.field_l.draw(486, 12 + (param1 + 4));
        }
        var13.restoreClip((byte) -85);
        if (this.field_i) {
          var5 = FriendlyFirePenalty.field_l.stringWidth(this.field_b);
          var6 = this.field_b.lastIndexOf(' ');
          if (0 <= var6 &&
            96 < var5) {
            var21 = this.field_b.substring(0, var6);
            var22 = this.field_b.substring(var6 + 1);
            var9 = FriendlyFirePenalty.field_l.stringWidth(var21);
            var10 = FriendlyFirePenalty.field_l.stringWidth(var22);
            GzipDecompressor.drawTileHelpHeading((byte) -20, var9, var21, param1 + 4 + 31);
            GzipDecompressor.drawTileHelpHeading((byte) -20, var10, var22, 36 + param1 + 4 + 15);
          } else {
            GzipDecompressor.drawTileHelpHeading((byte) -20, var5, this.field_b, 36 + (param1 + 4 + 5));
          }
          if (null != this.field_l) {
            param1 -= 12;
          }
          var12 = 0;
          var7 = var12;
          while (this.field_o.length > var12) {
            LevelMenuRow.field_q.drawString(this.field_o[var12], 486, 4 + (4 + param1 + 72) + (12 + var12 * 12), 8438015, -1);
            var12++;
          }
        } else {
          var5 = FriendlyFirePenalty.field_l.stringWidth(this.field_b);
          var6 = this.field_b.lastIndexOf(' ');
          if (var6 >= 0 &&
            FriendlyFirePenalty.field_l.stringWidth(this.field_b) > 96) {
            var16 = this.field_b.substring(0, var6);
            var8 = var16;
            var7_ref_String = var8;
            var8 = var16;
            var17 = this.field_b.substring(1 + var6);
            var8 = var17;
            var7_ref_String = var8;
            var8 = var17;
            var9 = FriendlyFirePenalty.field_l.stringWidth(var16);
            if (var6 >= this.field_h) {
              var19 = var16.substring(0, this.field_h);
              var7_ref_String = var19;
              var7_ref_String = var19;
              var7_ref_String = var19;
              if ((this.field_d | this.field_j) == 0 &&
                (8 & this.field_m) == 0) {
                var7_ref_String = var19 + '_';
              }
              GzipDecompressor.drawTileHelpHeading((byte) -20, var9, var7_ref_String, -1 + (param1 + 36));
            } else {
              var10 = FriendlyFirePenalty.field_l.stringWidth(var17);
              var18 = var17.substring(0, -var6 + (this.field_h - 1));
              var8 = var18;
              var7_ref_String = var8;
              var8 = var18;
              var8 = var18;
              if ((this.field_j | this.field_d) == 0 &&
                (this.field_m & 8) == 0) {
                var8 = var18 + '_';
                var7_ref_String = var8;
                var7_ref_String = var8;
              }
              GzipDecompressor.drawTileHelpHeading((byte) -20, var9, var16, -1 + (param1 + 36));
              GzipDecompressor.drawTileHelpHeading((byte) -20, var10, var8, 15 + (param1 + 4 + 36));
            }
          } else {
            var14 = this.field_b;
            var7_ref_String = var14;
            var8 = var7_ref_String;
            var7_ref_String = var14;
            var15 = var14.substring(0, this.field_h);
            var7_ref_String = var15;
            var8 = var7_ref_String;
            var7_ref_String = var15;
            var7_ref_String = var15;
            if ((this.field_d | this.field_j) == 0 &&
              (8 & this.field_m) == 0) {
              var7_ref_String = var15 + '_';
              var8 = var7_ref_String;
              var7_ref_String = var8;
              var8 = var7_ref_String;
            }
            GzipDecompressor.drawTileHelpHeading((byte) -20, var5, var7_ref_String, 41 + (param1 + 4));
          }
          if (this.field_l != null) {
            param1 -= 12;
          }
          for (var7 = 0; var7 < this.field_d; var7++) {
            LevelMenuRow.field_q.drawString(this.field_o[var7], 486, var7 * 12 + (72 + param1 + 4) + 4 + 12, 8438015, -1);
          }
          var20 = this.field_o[this.field_d].substring(0, this.field_j);
          var7_ref_StringLifetime1 = var20;
          if (0 != (this.field_d | this.field_j) &&
            0 != this.field_g &&
            (8 & this.field_m) == 0) {
            var7_ref_StringLifetime1 = var20 + '_';
          }
          LevelMenuRow.field_q.drawString(var7_ref_StringLifetime1, 486, 12 * this.field_d + (param1 + 92), 8438015, -1);
        }
        if (this.field_n != null && (this.field_i ||
          0 == this.field_g)) {
          this.field_n.drawInspectionEntry(121, this.field_o.length * 12 + 12 + (4 + param1) + 58);
        }
    }

    final static double[] calculateBoardOverviewCamera(int param0, int param1, int param2) {
        if (param0 < 39) {
          field_e = -61;
        }
        int var3 = (IntrusiveDequeIterator.field_d[0].length - 2 * param2) * 48;
        int var4 = 48 * (IntrusiveDequeIterator.field_d.length - 2 * param1);
        int var5 = var3 >= var4 ? var3 : var4;
        double var6 = (double)(param2 * 48) + (double)var3 * 0.5;
        double var8 = (double)(48 * param1) + (double)var4 * 0.5;
        double var10 = 24.0;
        if (var5 > 480) {
          var10 = 480.0 * var10 / (double)var5;
          var6 = var10 * var6 / 24.0;
          var8 = var8 * var10 / 24.0;
        }
        return new double[]{var6, var8, var10};
    }

    private final boolean advanceInspectionTextReveal(byte param0) {
        int stackIn_17_1 = 0;
        int var2;
        int var3;
        var3 = CrazyCrystals.field_B;
        this.field_m = 1 + this.field_m & 15;
        if (param0 != 71) {
          this.field_a = (PuzzleTile) null;
        }
        if (this.field_g <= 0) {
          if (this.field_n == null) {
            return false;
          }
          this.field_f = this.field_f - this.field_n.field_f;
          var2 = this.field_n.advanceInspectionTextReveal((byte) 71) ? 1 : 0;
          this.field_f = this.field_f + this.field_n.field_f;
          return var2 != 0;
        }
        this.field_g = this.field_g - 1;
        if (this.field_g == 0) {
          if (this.field_h < this.field_b.length()) {
            this.field_h = this.field_h + 1;
            if (this.field_h != this.field_b.length()) {
              stackIn_17_1 = 4;
            } else {
              stackIn_17_1 = 30;
            }
            this.field_g = stackIn_17_1;
          } else {
            if (this.field_o.length > this.field_d) {
              if (this.field_j < this.field_o[this.field_d].length()) {
                if (this.field_o[this.field_d].charAt(this.field_j) != 60) {
                  this.field_j = this.field_j + 1;
                } else {
                  this.field_j = this.field_o[this.field_d].indexOf('>', this.field_j + 1) + 1;
                }
                this.field_g = 2;
                this.field_f = this.field_f + 1;
                return true;
              }
              if (this.field_o.length - 1 > this.field_d) {
                this.field_j = 0;
                this.field_d = this.field_d + 1;
                this.field_g = 2;
              }
            }
          }
        }
        return true;
    }

    final TileInspectionEntry skipInspectionTextOrClose(byte param0) {
        if (0 < this.field_g &&
          !this.field_i) {
          this.field_i = true;
          if (null != this.field_n) {
            this.field_n.skipInspectionTextOrClose((byte) -112);
          }
          return this;
        }
        if (param0 > -91) {
          this.field_i = true;
        }
        if (null == this.field_n) {
          return null;
        }
        this.field_n = this.field_n.skipInspectionTextOrClose((byte) -105);
        if (null == this.field_n) {
          return null;
        }
        return this;
    }

    final TileInspectionEntry updateInspectionPanel(int param0) {
        if (null != this.field_a) {
          PuzzleTile[][] var3 = (PuzzleTile[][]) null;
          this.field_a.refreshTileBoardState(57, 0, (PuzzleTile[][]) null, 0);
        }
        if (param0 != -28530) {
          return (TileInspectionEntry) null;
        }
        if (this.advanceInspectionTextReveal((byte) 71)) {
          return this;
        }
        this.field_f = this.field_f - 1;
        if (this.field_f == 0) {
          return null;
        }
        return this;
    }

    TileInspectionEntry(PuzzleTile param0, String param1, String[] param2) {
        this.field_f = 300;
        this.field_d = 0;
        this.field_j = 0;
        this.field_g = 30;
        this.field_h = 0;
        this.field_m = 0;
        try {
          this.field_b = param1;
          this.field_a = param0;
          this.field_o = param2;
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "nj.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    TileInspectionEntry(RgbSprite param0, String param1, String param2) {
        this.field_f = 300;
        this.field_d = 0;
        this.field_j = 0;
        this.field_g = 30;
        this.field_h = 0;
        this.field_m = 0;
        try {
          this.field_l = param0;
          this.field_b = param1;
          this.field_o = SpiderRevealStep.wrapTextAndNormalizeLineBreaks(param2, (byte) 74);
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "nj.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_e = 0;
    }
}
