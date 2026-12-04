/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class IndentedTextBuilder {
    private StringBuilder field_c;
    static Sprite[][] field_e;
    static String field_d;
    private int field_b;
    private boolean field_a;

    private final void appendNewline(int param0) {
        StringBuilder discarded$0 = this.field_c.append('\n');
        this.field_a = true;
        int var2 = -40 / ((param0 - 26) / 54);
    }

    private final void appendIndentation(int param0) {
        int var2 = 0;
        StringBuilder discarded$0 = null;
        int var3 = BachelorFridge.field_y;
        for (var2 = 0; this.field_b > var2; var2++) {
          discarded$0 = this.field_c.append(" ");
        }
        if (param0 > 99) {
          this.field_a = false;
          return;
        }
        field_e = (Sprite[][]) null;
        this.field_a = false;
    }

    final void adjustIndentation(int param0, int param1) {
        int var3 = -60 % ((param0 - 41) / 56);
        if (!this.field_a) {
          this.appendNewline(121);
        }
        this.field_b = this.field_b + param1;
    }

    final void appendLine(Object param0, int param1) {
        if (param1 != 4819) {
          return;
        }
        try {
          this.appendText(true, param0);
          this.appendNewline(83);
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "rha.H(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final String getText(byte param0) {
        if (param0 > -28) {
          field_d = (String) null;
          return this.field_c.toString();
        }
        return this.field_c.toString();
    }

    final static void drawStartupLogoAnimation(int param0, boolean param1, int param2) {
        int var3;
        int var4;
        int var5;
        int var6;
        int var7;
        int var8;
        int var6Lifetime1;
        int var7Lifetime1;
        var8 = BachelorFridge.field_y;
        if (WhirlpoolDigest.field_d < 0) {
          return;
        }
        var3 = -135 + param2;
        var4 = param0 - 35;
        var5 = 256;
        if (WhirlpoolDigest.field_d < 75) {
          var5 = (WhirlpoolDigest.field_d << 8) / 75;
        }
        if (WhirlpoolDigest.field_d > 200) {
          var5 = (250 - WhirlpoolDigest.field_d << 8) / 50;
        }
        ScoringTileFlash.pushSpriteRasterTarget(0, BuffVendorSpecial.field_r);
        TriangleRasterizer.useRasterClip();
        SoftwareRasterizer.clear();
        WidgetRenderStyle.drawDepthSortedModels(-8144);
        if (var5 < 256) {
          SoftwareRasterizer.fillRectangleAlpha(0, 0, SoftwareRasterizer.field_i, SoftwareRasterizer.field_c, 0, -var5 + 256);
          StartupArchiveState.restoreRasterState(110);
          if (WhirlpoolDigest.field_d < 150) {
            BuffVendorSpecial.field_r.drawHalfSize(var3, var4);
          } else {
            ShieldTileAnimation.field_g.drawWithOpacity(var3 + 15, var4 + 10, var5);
          }
          var6 = WhirlpoolDigest.field_d - 125;
          if (var6 > 0 &&
            var6 < 50) {
            if (var6 < 20) {
              var7 = var6 * 256 / 20;
              LeaderboardRequestAndNoticeState.field_j.drawAdditive(var3, var4, var7);
            } else {
              if (30 > var6) {
                LeaderboardRequestAndNoticeState.field_j.drawAdditive(var3, var4, 256);
              } else {
                var7 = (-(256 * var6) + 12800) / 20;
                LeaderboardRequestAndNoticeState.field_j.drawAdditive(var3, var4, var7);
              }
            }
          }
        } else {
          StartupArchiveState.restoreRasterState(110);
          if (WhirlpoolDigest.field_d >= 150) {
            ShieldTileAnimation.field_g.drawWithOpacity(var3 + 15, var4 + 10, var5);
            var6 = WhirlpoolDigest.field_d - 125;
            if (var6 > 0 &&
              var6 < 50) {
              regionExit1: {
                if (var6 < 20) {
                  var7 = var6 * 256 / 20;
                } else {
                  if (30 > var6) {
                    LeaderboardRequestAndNoticeState.field_j.drawAdditive(var3, var4, 256);
                    break regionExit1;
                  }
                  var7 = (-(256 * var6) + 12800) / 20;
                }
                LeaderboardRequestAndNoticeState.field_j.drawAdditive(var3, var4, var7);
              }
            }
          } else {
            BuffVendorSpecial.field_r.drawHalfSize(var3, var4);
            var6 = WhirlpoolDigest.field_d - 125;
            if (var6 > 0 &&
              var6 < 50) {
              if (var6 < 20) {
                var7 = var6 * 256 / 20;
                LeaderboardRequestAndNoticeState.field_j.drawAdditive(var3, var4, var7);
              } else {
                if (30 <= var6) {
                  var7 = (-(256 * var6) + 12800) / 20;
                  LeaderboardRequestAndNoticeState.field_j.drawAdditive(var3, var4, var7);
                } else {
                  LeaderboardRequestAndNoticeState.field_j.drawAdditive(var3, var4, 256);
                }
              }
            }
          }
        }
        if (param1) {
          IndentedTextBuilder.releaseStatics(-72);
        }
        var6Lifetime1 = WhirlpoolDigest.field_d - 140;
        if (var6Lifetime1 > 0) {
          var7Lifetime1 = 256;
          if (var6Lifetime1 < 20) {
            var7Lifetime1 = 256 * var6Lifetime1 / 20;
          }
          ClanLabelAndArtworkState.field_a.drawWithOpacity(var3 + 15, 10 + var4, var5 * var7Lifetime1 >> 8);
        }
    }

    private final void appendText(boolean param0, Object param1) {
        StringBuilder discarded$0 = null;
        try {
          if (!param0) {
            this.field_c = (StringBuilder) null;
          }
          if (this.field_a) {
            this.appendIndentation(101);
          }
          discarded$0 = this.field_c.append(param1.toString());
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "rha.B(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    public static void releaseStatics(int param0) {
        field_e = (Sprite[][]) null;
        field_d = null;
        int var1 = -18 % ((40 - param0) / 37);
    }

    final static void writeGameOptionEntry(CreatureProfile param0, PacketBuffer param1, byte param2) {
        if (param2 >= -61) {
          field_e = (Sprite[][]) null;
        }
        if (param0 == null) {
          param1.writeByte(-1, 0);
          return;
        }
        try {
          param0.writeCreatureData((byte) -59, param1);
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "rha.G(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ')');
        }
    }

    IndentedTextBuilder() {
        this.field_c = new StringBuilder(1024);
        this.field_a = true;
    }

    static {
    }
}
