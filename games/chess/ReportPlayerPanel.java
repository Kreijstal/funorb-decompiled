/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ReportPlayerPanel extends LobbyWidget {
    private LobbyWidget field_Eb;
    long field_Lb;
    private LobbyWidget field_Fb;
    private LobbyWidget field_Hb;
    private LobbyWidget field_Ib;
    private int field_Gb;
    private LobbyWidget[] field_Jb;
    private LobbyWidget field_Nb;
    private LobbyWidget field_Ob;
    static String field_Qb;
    private LobbyCheckbox field_Kb;
    private StringBuilder field_Pb;
    static String field_Mb;

    private final int appendReportReasonButton(LobbyWidget param0, int param1, int param2, byte param3, LobbyWidget param4) {
        int var6_int = 0;
        RuntimeException var6 = null;
        int stackIn_3_0 = 0;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          param1 += 8;
          if (param3 != -42) {
            this.getReportComment(false);
          }
          var6_int = param4.field_xb.textHeight(param4.field_db, -(param4.field_z * 2) + param2, param4.field_K);
          param4.setWidgetBounds(0, param2, -2147483648, var6_int, param1);
          param0.addChildWidget((byte) 127, param4);
          param1 = param1 + (0 + var6_int);
          stackIn_3_0 = param1;
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_6_0 = var6;
          stackIn_6_1 = new StringBuilder().append("pc.G(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          stackIn_9_1 = ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(')').toString());
        }
    }

    ReportPlayerPanel(int param0, int param1, int param2, int param3, int param4, LobbyWidget param5, LobbyWidget param6, LobbyWidget param7, LobbyWidget param8, LobbyCheckbox param9, LobbyWidget param10, String param11, long param12) {
        super(0L, param5);
        StringBuilder discarded$1 = null;
        RuntimeException runtimeException = null;
        LobbyWidget[] var15 = null;
        int var15_int = 0;
        int var16 = 0;
        int var17 = 0;
        int var18 = 0;
        int var19 = 0;
        int var20 = 0;
        int var21 = 0;
        int var22 = 0;
        int var23 = 0;
        int var24 = 0;
        int var25 = 0;
        int var26 = 0;
        int var27 = 0;
        LobbyWidget[] var28 = null;
        Object stackIn_7_0;
        LobbyCheckbox stackIn_7_1;
        LobbyCheckbox stackIn_7_2;
        long stackIn_7_3;
        LobbyCheckbox stackIn_7_4;
        Object stackIn_8_0;
        LobbyCheckbox stackIn_8_1;
        LobbyCheckbox stackIn_8_2;
        String stackIn_8_5;
        LobbyWidget stackIn_15_0 = null;
        boolean stackIn_16_1 = false;
        Object stackIn_19_0 = null;
        String stackIn_19_1 = null;
        RuntimeException stackIn_55_0 = null;
        StringBuilder stackIn_55_1 = null;
        String stackIn_56_2 = null;
        StringBuilder stackIn_58_1 = null;
        String stackIn_59_2 = null;
        StringBuilder stackIn_61_1 = null;
        String stackIn_62_2 = null;
        StringBuilder stackIn_64_1 = null;
        String stackIn_65_2 = null;
        StringBuilder stackIn_67_1 = null;
        String stackIn_68_2 = null;
        StringBuilder stackIn_70_1 = null;
        String stackIn_71_2 = null;
        StringBuilder stackIn_73_1 = null;
        String stackIn_74_2 = null;
        RuntimeException decompiledCaughtException = null;
        Object stackIn_7_0Lifetime1;
        LobbyCheckbox stackIn_7_1Lifetime1;
        LobbyCheckbox stackIn_7_2Lifetime1;
        Object stackIn_8_0Lifetime1;
        LobbyCheckbox stackIn_8_1Lifetime1;
        LobbyCheckbox stackIn_8_2Lifetime1;
        int var16Lifetime1;
        int var17Lifetime1;
        int var18Lifetime1;
        int var19Lifetime1;
        int var20Lifetime1;
        int var21Lifetime1;
        int var16Lifetime2;
        int var17Lifetime2;
        int var17Lifetime3;
        int var17Lifetime4;
        int var18Lifetime2;
        int var18Lifetime3;
        int var18Lifetime4;
        int var18Lifetime5;
        int var20Lifetime2;
        int var20Lifetime3;
        var27 = Chess.field_G;
        this.field_Gb = -2;
        try {
          this.field_Lb = param12;
          this.field_Nb = new LobbyWidget(0L, param6, RichTextWidget.field_W.toUpperCase());
          this.field_Nb.field_fb = 1;
          this.addChildWidget((byte) 125, this.field_Nb);
          this.field_Fb = new LobbyWidget(0L, param7);
          this.field_Nb.addChildWidget((byte) 126, this.field_Fb);
          this.field_Eb = new LobbyWidget(0L, (LobbyWidget) null);
          this.addChildWidget((byte) 125, this.field_Eb);
          if (param11 != null) {
            this.field_Hb = new LobbyWidget(0L, param8, ChessMatchState.field_a);
            this.field_Hb.field_ib = 11184810;
            this.field_Hb.field_fb = 1;
            this.field_Eb.addChildWidget((byte) 127, this.field_Hb);
            this.field_Ob = new LobbyWidget(0L, param8, MidiNoteMask.field_m);
            this.field_Ob.field_fb = 1;
            this.field_Ob.field_ib = 11184810;
            this.field_Eb.addChildWidget((byte) 124, this.field_Ob);
            this.field_Ib = new LobbyWidget(0L, param8);
            this.field_Ib.field_ib = 16764006;
            this.field_Eb.addChildWidget((byte) 125, this.field_Ib);
            this.field_Ib.field_S = "|";
            if (!(5 > StandardContentDialog.field_rb) ||
              !(TypeZeroEncodedNameCredentials.field_t < 2)) {
              regionExit1: {
                stackIn_7_0 = this;
                stackIn_7_1 = null;
                stackIn_7_2 = null;
                stackIn_7_3 = 0L;
                stackIn_7_4 = (LobbyCheckbox) (param9);
                if (StandardContentDialog.field_rb < 7) {
                  stackIn_7_0Lifetime1 = this;
                  stackIn_7_1Lifetime1 = null;
                  stackIn_7_2Lifetime1 = null;
                  if (TypeZeroEncodedNameCredentials.field_t < 2) {
                    stackIn_8_0 = this;
                    stackIn_8_1 = null;
                    stackIn_8_2 = null;
                    stackIn_8_5 = BrowserLoginMethod.field_a;
                    break regionExit1;
                  }
                }
                stackIn_8_0Lifetime1 = this;
                stackIn_8_1Lifetime1 = null;
                stackIn_8_2Lifetime1 = null;
                stackIn_8_5 = SavedRasterState.field_m;
              }
              this.field_Kb = new LobbyCheckbox(stackIn_7_3, stackIn_7_4, stackIn_8_5);
              this.field_Eb.addChildWidget((byte) 127, this.field_Kb);
            }
            var28 = new LobbyWidget[3];
            var15 = var28;
            var28[0] = new LobbyWidget(0L, (LobbyWidget) null);
            this.field_Eb.addChildWidget((byte) 126, var28[0]);
            var28[1] = new LobbyWidget(0L, (LobbyWidget) null);
            this.field_Eb.addChildWidget((byte) 126, var28[1]);
            var28[2] = new LobbyWidget(0L, (LobbyWidget) null);
            this.field_Eb.addChildWidget((byte) 124, var28[2]);
            this.field_Jb = new LobbyWidget[TextHotspotBounds.field_j];
            var16 = 0;
            boolean decompiledNaturalLoopExit0 = false;
            while (!(decompiledNaturalLoopExit0 = (!(var16 < TextHotspotBounds.field_j)))) {
              stackIn_19_0 = null;
              stackIn_19_1 = MusicPatchPcmStream.field_t[var16];
              if (var27 == 0) {
                if (stackIn_19_0 != stackIn_19_1) {
                  this.field_Jb[var16] = new LobbyWidget(0L, param10, MusicPatchPcmStream.field_t[var16]);
                  this.field_Jb[var16].field_fb = 0;
                  stackIn_15_0 = this.field_Jb[var16];
                  stackIn_16_1 = (param11 != null);
                  stackIn_15_0.field_tb = stackIn_16_1;
                  this.field_Eb.addChildWidget((byte) 125, this.field_Jb[var16]);
                }
                var16++;
                continue;
              }
              break;
            }
            if (decompiledNaturalLoopExit0) {
              this.field_Pb = new StringBuilder(12);
              stackIn_19_0 = null;
              stackIn_19_1 = (String) (param11);
            }
            if (stackIn_19_0 != stackIn_19_1) {
              discarded$1 = this.field_Pb.append(param11);
            }
            var16Lifetime2 = 0;
            var17 = param6.field_xb.stringWidth(AudioAndLogoMaterialSupport.field_h);
            if (var16Lifetime2 < var17) {
              var16Lifetime2 = var17;
            }
            var17Lifetime2 = param6.field_xb.stringWidth(ScrollableLobbyPanel.field_Gb);
            if (var16Lifetime2 < var17Lifetime2) {
              var16Lifetime2 = var17Lifetime2;
            }
            var17Lifetime3 = param6.field_xb.stringWidth(IntHashTable.field_d);
            if (var16Lifetime2 < var17Lifetime3) {
              var16Lifetime2 = var17Lifetime3;
            }
            var17Lifetime4 = 0;
            while (true) {
              if (!(var17Lifetime4 < TextHotspotBounds.field_j)) {
                if (var16Lifetime2 > 140) {
                  var16Lifetime2 = 140;
                }
                var17Lifetime4 = 0;
                break;
              }
              if (var27 == 0) {
                if (this.field_Jb[var17Lifetime4] != null) {
                  var18 = this.field_Jb[var17Lifetime4].measureUnconstrainedWidth((byte) -88);
                  if (var18 > var16Lifetime2) {
                    var16Lifetime2 = var18;
                  }
                }
                var17Lifetime4++;
                continue;
              }
              break;
            }
            var18Lifetime2 = 0;
            var18Lifetime3 = 0;
            var18Lifetime3 = this.appendReportReasonHeading(AudioAndLogoMaterialSupport.field_h, (byte) 108, param6, var18Lifetime3, var16Lifetime2, var28[0]);
            var18Lifetime3 = this.appendReportReasonButton(var28[0], var18Lifetime3, var16Lifetime2, (byte) -42, this.field_Jb[6]);
            var18Lifetime3 = this.appendReportReasonButton(var28[0], var18Lifetime3, var16Lifetime2, (byte) -42, this.field_Jb[9]);
            var18Lifetime3 = this.appendReportReasonButton(var28[0], var18Lifetime3, var16Lifetime2, (byte) -42, this.field_Jb[5]);
            var18Lifetime3 = this.appendReportReasonButton(var28[0], var18Lifetime3, var16Lifetime2, (byte) -42, this.field_Jb[7]);
            var18Lifetime3 = this.appendReportReasonButton(var28[0], var18Lifetime3, var16Lifetime2, (byte) -42, this.field_Jb[15]);
            var18Lifetime3 = this.appendReportReasonButton(var28[0], var18Lifetime3, var16Lifetime2, (byte) -42, this.field_Jb[4]);
            if (var17Lifetime4 < var18Lifetime3) {
              var17Lifetime4 = var18Lifetime3;
            }
            var18Lifetime4 = 0;
            var18Lifetime4 = this.appendReportReasonHeading(ScrollableLobbyPanel.field_Gb, (byte) 108, param6, var18Lifetime4, var16Lifetime2, var28[1]);
            var18Lifetime4 = this.appendReportReasonButton(var28[1], var18Lifetime4, var16Lifetime2, (byte) -42, this.field_Jb[16]);
            var18Lifetime4 = this.appendReportReasonButton(var28[1], var18Lifetime4, var16Lifetime2, (byte) -42, this.field_Jb[17]);
            var18Lifetime4 = this.appendReportReasonButton(var28[1], var18Lifetime4, var16Lifetime2, (byte) -42, this.field_Jb[18]);
            var18Lifetime4 = this.appendReportReasonButton(var28[1], var18Lifetime4, var16Lifetime2, (byte) -42, this.field_Jb[19]);
            var18Lifetime4 = this.appendReportReasonButton(var28[1], var18Lifetime4, var16Lifetime2, (byte) -42, this.field_Jb[20]);
            if (var18Lifetime4 > var17Lifetime4) {
              var17Lifetime4 = var18Lifetime4;
            }
            var18Lifetime5 = 0;
            var18Lifetime5 = this.appendReportReasonHeading(IntHashTable.field_d, (byte) 108, param6, var18Lifetime5, var16Lifetime2, var28[2]);
            var18Lifetime5 = this.appendReportReasonButton(var28[2], var18Lifetime5, var16Lifetime2, (byte) -42, this.field_Jb[13]);
            var18Lifetime5 = this.appendReportReasonButton(var28[2], var18Lifetime5, var16Lifetime2, (byte) -42, this.field_Jb[21]);
            var18Lifetime5 = this.appendReportReasonButton(var28[2], var18Lifetime5, var16Lifetime2, (byte) -42, this.field_Jb[11]);
            if (var17Lifetime4 < var18Lifetime5) {
              var17Lifetime4 = var18Lifetime5;
            }
            var19 = 26 + 3 * var16Lifetime2;
            var20 = this.field_Nb.measureUnconstrainedWidth((byte) 122);
            if (var20 > var19) {
              var19 = var20;
            }
            if (null != this.field_Kb) {
              var20Lifetime2 = this.field_Kb.measureCheckboxWidth((byte) 119, 4);
              if (var20Lifetime2 > var19) {
                var19 = var20Lifetime2;
              }
            }
            this.field_Nb.setWidgetBounds(0, 13 + (var19 + 13), -2147483648, 24, 0);
            this.field_Fb.setWidgetBounds(-20 + this.field_Nb.field_M, 15, -2147483648, 15, 5);
            var21 = 10;
            this.field_Hb.setWidgetBounds(13, var19, -2147483648, SoundCache.field_g * 2, var21);
            var21 = var21 + 2 * SoundCache.field_g;
            this.field_Ob.setWidgetBounds(13, var19, -2147483648, SoundCache.field_g * 2, var21);
            var21 = var21 + (SoundCache.field_g * 2 + 10);
            this.field_Ib.setWidgetBounds(0, 0, -2147483648, SoundCache.field_g, var21);
            var21 = var21 + (10 + SoundCache.field_g);
            if (this.field_Kb != null) {
              var20Lifetime3 = this.field_Kb.measureCheckboxWidth((byte) 123, 4);
              this.field_Kb.setCheckboxBounds(SoundCache.field_g, 13 + (-var20Lifetime3 + var19) / 2, (byte) 127, 4, var20Lifetime3, var21);
              var21 = var21 + (SoundCache.field_g + 10);
            }
            var28[0].setWidgetBounds(13, var16Lifetime2, -2147483648, var17Lifetime4, var21);
            var28[1].setWidgetBounds(26 + var16Lifetime2, var16Lifetime2, -2147483648, var17Lifetime4, var21);
            var28[2].setWidgetBounds(26 + 2 * var16Lifetime2 + 13, var16Lifetime2, -2147483648, var17Lifetime4, var21);
            var22 = var21;
            this.field_Eb.setWidgetBounds(0, 13 + var19 + 13, -2147483648, var22 - (-var17Lifetime4 - 10), 24);
            this.field_Eb.field_Ab = ChatColorAndFrameSupport.createGradientNineSliceFrame(-116, this.field_Eb.field_pb, 3, 11579568, 8421504, 2105376);
            var23 = var19 + 13 + 13;
            var24 = 24 + var22 + (var17Lifetime4 + 10);
            var25 = HighscorePlayerEntry.fitPopupWidth(var23, true, param0, param2);
            var26 = ChatTextAndNavigationSupport.fitPopupVerticalPosition(param1, var24, param3, 0);
            this.setWidgetBounds(var25, var23, -2147483648, var24, var26);
            if (var27 == 0) {
              return;
            }
          }
          this.field_Hb = new LobbyWidget(0L, param8, ClientAudioAndRenderSupport.field_c);
          this.field_Hb.field_ib = 11184810;
          this.field_Hb.field_fb = 1;
          this.field_Eb.addChildWidget((byte) 125, this.field_Hb);
          var15_int = 226;
          var16Lifetime1 = 10;
          var17Lifetime1 = this.field_Hb.field_xb.lineCount(this.field_Hb.field_db, var15_int);
          this.field_Hb.setWidgetBounds(13, var15_int, -2147483648, SoundCache.field_g * var17Lifetime1, var16Lifetime1);
          var16Lifetime1 = var16Lifetime1 + SoundCache.field_g * var17Lifetime1;
          this.field_Eb.setWidgetBounds(0, 13 + var15_int + 13, -2147483648, var16Lifetime1 + 10, 24);
          this.field_Eb.field_Ab = ChatColorAndFrameSupport.createGradientNineSliceFrame(93, this.field_Eb.field_pb, 3, 11579568, 8421504, 2105376);
          var18Lifetime1 = 26 + var15_int;
          var19Lifetime1 = var16Lifetime1 + 34;
          var20Lifetime1 = HighscorePlayerEntry.fitPopupWidth(var18Lifetime1, true, param0, param2);
          var21Lifetime1 = ChatTextAndNavigationSupport.fitPopupVerticalPosition(param1, var19Lifetime1, param3, 0);
          this.setWidgetBounds(var20Lifetime1, var18Lifetime1, -2147483648, var19Lifetime1, var21Lifetime1);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_55_0 = runtimeException;
          stackIn_55_1 = new StringBuilder().append("pc.<init>(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',');
          if (param5 == null) {
            stackIn_56_2 = "null";
          } else {
            stackIn_56_2 = "{...}";
          }
          stackIn_58_1 = ((StringBuilder) (Object) stackIn_55_1).append(stackIn_56_2).append(',');
          if (param6 == null) {
            stackIn_59_2 = "null";
          } else {
            stackIn_59_2 = "{...}";
          }
          stackIn_61_1 = ((StringBuilder) (Object) stackIn_58_1).append(stackIn_59_2).append(',');
          if (param7 == null) {
            stackIn_62_2 = "null";
          } else {
            stackIn_62_2 = "{...}";
          }
          stackIn_64_1 = ((StringBuilder) (Object) stackIn_61_1).append(stackIn_62_2).append(',');
          if (param8 == null) {
            stackIn_65_2 = "null";
          } else {
            stackIn_65_2 = "{...}";
          }
          stackIn_67_1 = ((StringBuilder) (Object) stackIn_64_1).append(stackIn_65_2).append(',');
          if (param9 == null) {
            stackIn_68_2 = "null";
          } else {
            stackIn_68_2 = "{...}";
          }
          stackIn_70_1 = ((StringBuilder) (Object) stackIn_67_1).append(stackIn_68_2).append(',');
          if (param10 == null) {
            stackIn_71_2 = "null";
          } else {
            stackIn_71_2 = "{...}";
          }
          stackIn_73_1 = ((StringBuilder) (Object) stackIn_70_1).append(stackIn_71_2).append(',');
          if (param11 == null) {
            stackIn_74_2 = "null";
          } else {
            stackIn_74_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_55_0), ((StringBuilder) (Object) stackIn_73_1).append(stackIn_74_2).append(',').append(param12).append(')').toString());
        }
    }

    final String getReportComment(boolean param0) {
        if (!param0) {
          this.field_Pb = (StringBuilder) null;
        }
        return this.field_Pb.toString();
    }

    private final int appendReportReasonHeading(String param0, byte param1, LobbyWidget param2, int param3, int param4, LobbyWidget param5) {
        LobbyWidget var7 = null;
        RuntimeException var7_ref = null;
        int stackIn_3_0 = 0;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var7 = new LobbyWidget(0L, param2, 0, param3, param4, 24, param0);
          if (param1 != 108) {
            field_Qb = (String) null;
          }
          param5.addChildWidget((byte) 126, var7);
          param3 += 32;
          stackIn_3_0 = param3;
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7_ref = decompiledCaughtException;
          stackIn_6_0 = var7_ref;
          stackIn_6_1 = new StringBuilder().append("pc.A(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          stackIn_9_1 = ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          stackIn_12_1 = ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param3).append(',').append(param4).append(',');
          if (param5 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(')').toString());
        }
    }

    final int pollReportReasonSelection(boolean param0, byte param1) {
        LobbyCheckbox stackIn_6_0 = null;
        boolean stackIn_7_1 = false;
        LobbyWidget stackIn_15_0 = null;
        boolean stackIn_16_1 = false;
        int var3;
        int var4;
        boolean decompiledFrameCompleted0 = true;
        var4 = Chess.field_G;
        this.updateRootWidgetInput(param0, (byte) 88);
        if (this.field_Ib != null) {
          this.field_Ib.field_db = this.field_Pb.toString();
          this.field_Ib.field_mb = (this.field_M - this.field_Ib.field_xb.stringWidth(this.field_Ib.field_db)) / 2;
          this.field_Ib.field_M = -this.field_Ib.field_mb + this.field_M;
          if (this.field_Kb != null &&
            this.field_Kb.field_L != 0) {
            stackIn_6_0 = this.field_Kb;
            stackIn_7_1 = !(this.field_Kb.field_gb);
            stackIn_6_0.field_gb = stackIn_7_1;
          }
          var3 = 0;
          while (!(var3 >= TextHotspotBounds.field_j)) {
            if (var4 != 0) {
              decompiledFrameCompleted0 = false;
              break;
            }
            if (null != this.field_Jb[var3]) {
              stackIn_15_0 = this.field_Jb[var3];
              stackIn_16_1 = !(this.field_Pb.length() <= 0);
              stackIn_15_0.field_tb = stackIn_16_1;
              if (this.field_Jb[var3].field_tb &&
                this.field_Jb[var3].field_L != 0) {
                return var3;
              }
            }
            var3++;
          }
        }
        if ((decompiledFrameCompleted0) &&
          (this.field_Fb.field_L == 0)) {
          if (param0 &&
            0 != QuickChatCacheSupport.field_d &&
            this.field_L == 0) {
            return -1;
          }
          if (param1 != -95) {
            this.field_Ib = (LobbyWidget) null;
          }
          return this.field_Gb;
        }
        return -1;
    }

    final boolean checkReportPanelDismissal(byte param0) {
        if (this.field_Gb != -2) {
          return false;
        }
        if (param0 != 95) {
          this.field_Nb = (LobbyWidget) null;
        }
        if (AccountRequestText.field_a != 13) {
          return true;
        }
        this.field_Gb = -1;
        return true;
    }

    final boolean isReportMuteSelected(boolean param0) {
        boolean stackIn_6_0 = false;
        if (param0) {
          ReportPlayerPanel.updateSelectedLobbyTablePanel(false, 126, false, false, 82);
        }
        stackIn_6_0 = (null != this.field_Kb) && (this.field_Kb.field_gb);
        return stackIn_6_0;
    }

    final static void updateSelectedLobbyTablePanel(boolean param0, int param1, boolean param2, boolean param3, int param4) {
        LobbyWidget stackIn_19_0 = null;
        boolean stackIn_20_1 = false;
        int stackIn_35_0 = 0;
        int stackIn_35_1 = 0;
        int stackIn_44_0 = 0;
        int stackIn_56_0 = 0;
        int stackIn_56_1 = 0;
        int stackIn_65_0 = 0;
        int stackIn_69_0 = 0;
        boolean stackIn_114_0 = false;
        int stackIn_131_0 = 0;
        boolean stackIn_142_0 = false;
        boolean stackIn_159_0 = false;
        int stackIn_165_0 = 0;
        LobbyWidget stackIn_184_0 = null;
        boolean stackIn_185_1 = false;
        LobbyWidget stackIn_189_0 = null;
        boolean stackIn_190_1 = false;
        LobbyWidget stackIn_194_0 = null;
        boolean stackIn_195_1 = false;
        RuntimeException decompiledCaughtException = null;
        boolean stackOut_113_0;
        boolean stackOut_141_0;
        boolean stackOut_158_0;
        LobbyWidget var5 = null;
        int var5_int = 0;
        RuntimeException var5_ref = null;
        LobbyWidget var6 = null;
        LobbyWidget var7 = null;
        LobbyWidget var8 = null;
        int var9 = 0;
        String var9_ref_String = null;
        String var10_ref_String = null;
        int var10 = 0;
        int var11_int = 0;
        Object var11 = null;
        int var12 = 0;
        int[] var13 = null;
        int var13_int = 0;
        String var13_ref = null;
        int var14_int = 0;
        String var14 = null;
        int var15 = 0;
        int var16 = 0;
        int var17_int = 0;
        IntrusiveDeque var17 = null;
        Object var18 = null;
        int var18_int = 0;
        LobbyPlayerRow var18_ref = null;
        int var19 = 0;
        int[] var20 = null;
        int[] var21 = null;
        String var22 = null;
        String var23 = null;
        int[] var24 = null;
        int stackIn_56_0Lifetime1;
        int stackIn_56_1Lifetime1;
        int stackIn_65_0Lifetime1;
        int var13_intLifetime1;
        int var18_intLifetime1;
        int var13_intLifetime2;
        var18 = null;
        var19 = Chess.field_G;
        try {
          ByteStorage.layoutSlidingLobbyTabs(AccountRequestState.field_c, true);
          if (null != LobbyScrollbar.field_Rb) {
            LobbyAssetsAndRequests.field_d.field_tb = true;
            ProgressReplyAndPointerSupport.field_j.field_pb = 0;
            var5 = ProgressReplyAndPointerSupport.field_j;
            var5.field_M = 0;
            ChessScreenController.field_g.field_pb = 0;
            var6 = ChessScreenController.field_g;
            var6.field_M = 0;
            ActiveMusicStream.field_j.field_pb = 0;
            var7 = ActiveMusicStream.field_j;
            var7.field_M = 0;
            if (LobbyWidget.isLocalLobbyTableHost(-12)) {
              LobbyAssetsAndRequests.field_f.field_db = FullscreenStatusDialog.field_cb.toUpperCase();
              var9 = (2 + BirthDateValidator.field_k.field_M) / 2;
              ProgressReplyAndPointerSupport.field_j.setWidgetBounds(0, var9 - 2, -2147483648, 40, -40 + BirthDateValidator.field_k.field_pb);
              if (LobbyScrollbar.field_Rb.field_Xb < LobbyScrollbar.field_Rb.field_hc) {
                ProgressReplyAndPointerSupport.field_j.field_db = AccountNameAvailabilityValidator.field_v.toUpperCase();
                ProgressReplyAndPointerSupport.field_j.field_tb = true;
                if (var19 != 0) {
                  ProgressReplyAndPointerSupport.field_j.field_db = ChessMoveRecord.field_b.toUpperCase();
                  ProgressReplyAndPointerSupport.field_j.field_tb = false;
                }
              } else {
                ProgressReplyAndPointerSupport.field_j.field_db = ChessMoveRecord.field_b.toUpperCase();
                ProgressReplyAndPointerSupport.field_j.field_tb = false;
              }
              ProgressReplyAndPointerSupport.field_j.field_Ab = StatefulWidgetRenderer.field_x.field_Ab;
              if (VertexNormalAccumulator.field_f > 0) {
                boolean decompiledSharedTail2 = (1 != VertexNormalAccumulator.field_f);
                if (!decompiledSharedTail2) {
                  var10_ref_String = SocketArchiveNetworkClient.field_A;
                  decompiledSharedTail2 = (var19 != 0);
                }
                if (decompiledSharedTail2) {
                  var10_ref_String = MatchingFieldValidator.substituteIndexedPlaceholders(WidgetThemeAndTooltipStyle.field_b, new String[]{Integer.toString(VertexNormalAccumulator.field_f)}, (byte) -119);
                }
                ProgressReplyAndPointerSupport.field_j.field_db = ProgressReplyAndPointerSupport.field_j.field_db + "<br>" + var10_ref_String;
                if ((16 & DelegatingCanvas.field_c) == 0 &&
                  !LobbyOverlayState.field_a) {
                  ProgressReplyAndPointerSupport.field_j.field_Ab = StatefulWidgetRenderer.field_x.field_Q;
                }
              }
              ChessScreenController.field_g.setWidgetBounds(var9, BirthDateValidator.field_k.field_M - var9, -2147483648, 40, BirthDateValidator.field_k.field_pb - 40);
              ChessScreenController.field_g.field_db = ReflectionCheckRequest.field_k.toUpperCase();
              var8 = ChessScreenController.field_g;
              stackIn_19_0 = ChessScreenController.field_g;
              stackIn_20_1 = (param2) && (0L == BoundedRandomAccessFile.field_e);
              stackIn_19_0.field_tb = stackIn_20_1;
              var10 = 2;
              if (null != IndexedSpriteState.field_n) {
                if (null == LobbyTabbedPanel.field_Jb) {
                  StartupArchiveAndPanelStyle.field_d = new boolean[LobbySessionSupport.field_e];
                  LobbyTabbedPanel.field_Jb = new byte[LobbySessionSupport.field_e];
                }
                var11_int = 0;
                do {
                  if (!(var11_int < LobbySessionSupport.field_e)) {
                    var10 = 0;
                    break;
                  }
                  StartupArchiveAndPanelStyle.field_d[var11_int] = false;
                  var11_int++;
                } while (var19 == 0);
                scanLoop1: while (true) {
                  if (2 > var10) {
                    var11_int = 0;
                    stackIn_69_0 = 0;
                    if (var19 != 0) {
                      break scanLoop1;
                    }
                    var12 = stackIn_69_0;
                    while (true) {
                      stackIn_35_0 = ~var12;
                      stackIn_35_1 = ~IndexedSpriteState.field_n.length;
                      if (stackIn_35_0 > stackIn_35_1) {
                        var24 = IndexedSpriteState.field_n[var12];
                        var21 = var24;
                        var20 = var21;
                        var13 = var20;
                        stackIn_65_0 = 0;
                        var14_int = stackIn_65_0;
                        scanLoop2: while (true) {
                          if (var24.length > var14_int) {
                            var15 = var24[var14_int];
                            var16 = var20[1 + var14_int];
                            stackIn_56_0 = var15;
                            stackIn_56_1 = -1;
                            if (stackIn_56_0 == stackIn_56_1) {
                              if (0 == var10) {
                                stackIn_44_0 = LobbyScrollbar.field_Rb.field_hc;
                              } else {
                                stackIn_44_0 = LobbyScrollbar.field_Rb.field_Xb;
                              }
                              var17_int = stackIn_44_0;
                              if (~var16 != ~var17_int &&
                                var19 == 0) {
                                break scanLoop2;
                              }
                            } else {
                              if (~var16 != ~(255 & LobbyScrollbar.field_Rb.field_sc[var15]) &&
                                var19 == 0) {
                                break scanLoop2;
                              }
                            }
                            var14_int += 2;
                            continue;
                          }
                          var11_int = 1;
                          var14_int = -1;
                          var15 = 0;
                          while (true) {
                            stackIn_56_0Lifetime1 = ~var24.length;
                            stackIn_56_1Lifetime1 = ~var15;
                            if (stackIn_56_0Lifetime1 >= stackIn_56_1Lifetime1) {
                              break;
                            }
                            var16 = var24[var15];
                            stackIn_35_0 = var14_int;
                            stackIn_35_1 = var16;
                            if (stackIn_35_0 < stackIn_35_1) {
                              var14_int = var16;
                            }
                            var15 += 2;
                          }
                          StartupArchiveAndPanelStyle.field_d[var14_int] = true;
                          break;
                        }
                        var12++;
                        continue;
                      }
                      break;
                    }
                    stackIn_65_0Lifetime1 = var11_int;
                    if (stackIn_65_0Lifetime1 == 0) {
                      var10++;
                      continue;
                    }
                  }
                  stackIn_69_0 = -3;
                  break;
                }
                if (!(stackIn_69_0 < ~TypeZeroEncodedNameCredentials.field_t) &&
                  ScrollableLobbyPane.field_Jb[12]) {
                  var10 = 2;
                }
              }
              boolean decompiledFrameRemainder0 = true;
              boolean decompiledFrameRemainder2 = true;
              boolean decompiledFrameCompleted0 = true;
              boolean decompiledFrameRemainder3 = true;
              if ((var10 >= 2) &&
                (decompiledFrameRemainder0 = (null != NameSuggestionsPanel.field_L ||
                ProgressReplyAndPointerSupport.field_k != null ||
                ClientLoadingAndRosterSupport.field_b != null ||
                BitPacketBuffer.field_r != null))) {
                var11_int = 0;
                var12 = 0;
                var13_int = 0;
                var14_int = 0;
                var15 = 0;
                var16 = 0;
                boolean decompiledNaturalLoopExit0 = false;
                while (!(decompiledNaturalLoopExit0 = (!(var16 < LobbySessionSupport.field_e)))) {
                  var17_int = LobbyScrollbar.field_Rb.field_sc[var16] & 255;
                  if (var19 == 0) {
                    if (null != NameSuggestionsPanel.field_L &&
                      NameSuggestionsPanel.field_L[var16] != null &&
                      NameSuggestionsPanel.field_L[var16][var17_int]) {
                      var11_int = 1;
                    }
                    if (null != ProgressReplyAndPointerSupport.field_k &&
                      null != ProgressReplyAndPointerSupport.field_k[var16]) {
                      var18_int = ProgressReplyAndPointerSupport.field_k[var16][var17_int];
                      if (var18_int > var13_int) {
                        var13_int = var18_int;
                      }
                      if (var18_int != 0 &&
                        !AlphaWidgetContainer.field_U) {
                        var11_int = 1;
                      }
                    }
                    if (ClientLoadingAndRosterSupport.field_b != null &&
                      ClientLoadingAndRosterSupport.field_b[var16] != null) {
                      var18_intLifetime1 = ClientLoadingAndRosterSupport.field_b[var16][var17_int];
                      if (var18_intLifetime1 > var14_int) {
                        var14_int = var18_intLifetime1;
                      }
                      if (var18_intLifetime1 != 0 &&
                        !AlphaWidgetContainer.field_U) {
                        var11_int = 1;
                      }
                    }
                    if (null != BitPacketBuffer.field_r &&
                      BitPacketBuffer.field_r[var16] != null) {
                      var15 = var15 | BitPacketBuffer.field_r[var16][var17_int];
                    }
                    var16++;
                    continue;
                  }
                  break;
                }
                if (decompiledNaturalLoopExit0) {
                  var16 = 0;
                }
                var17 = RichTextWidget.field_S.field_Kb.field_I;
                var18_ref = (LobbyPlayerRow) (var17.beginBackward(-18110));
                scanLoop3: while (true) {
                  boolean decompiledFrameRemainder1 = true;
                  if (var18_ref != null) {
                    stackOut_113_0 = var18_ref.isOutsidePlayerList(1);
                    stackIn_131_0 = stackOut_113_0 ? 1 : 0;
                    stackIn_114_0 = stackOut_113_0;
                    if (var19 != 0) {
                      break scanLoop3;
                    }
                    if (!stackIn_114_0) {
                      if (var11_int != 0 &&
                        !var18_ref.field_Hb) {
                        var16 = 1;
                        decompiledFrameRemainder1 = false;
                      }
                      else {
                        if (var13_int > var18_ref.field_Pb) {
                          var16 = 1;
                          decompiledFrameRemainder1 = false;
                        }
                        else {
                          if (var18_ref.field_Jb < var14_int) {
                            var16 = 1;
                            decompiledFrameRemainder1 = false;
                          }
                          else {
                            if ((var15 & ~var18_ref.field_Wb) > 0) {
                              var16 = 1;
                              decompiledFrameRemainder1 = false;
                            }
                            else {
                              if (var12 != 0) {
                                var16 = 1;
                                decompiledFrameRemainder1 = false;
                              }
                            }
                          }
                        }
                      }
                    }
                    if (decompiledFrameRemainder1) {
                      var18_ref = (LobbyPlayerRow) (var17.nextBackward((byte) -107));
                      continue;
                    }
                  }
                  stackIn_131_0 = -3;
                  break;
                }
                if (stackIn_131_0 >= ~TypeZeroEncodedNameCredentials.field_t &&
                  ScrollableLobbyPane.field_Jb[12]) {
                  var16 = 0;
                }
                if ((var16 == 0) &&
                  (decompiledFrameRemainder0 = (var19 != 0))) {
                  ChessScreenController.field_g.field_tb = false;
                  decompiledFrameRemainder0 = !(!ChessScreenController.field_g.field_Db);
                  if (decompiledFrameRemainder0) {
                    var11 = null;
                    var12 = 0;
                    var13_intLifetime2 = 0;
                    decompiledFrameRemainder3 = !(var13_intLifetime2 >= LobbySessionSupport.field_e);
                    if (decompiledFrameRemainder3) {
                      stackOut_141_0 = StartupArchiveAndPanelStyle.field_d[var13_intLifetime2];
                      stackIn_165_0 = stackOut_141_0 ? 1 : 0;
                      stackIn_142_0 = stackOut_141_0;
                      decompiledFrameRemainder2 = false;
                    }
                  }
                }
                if ((decompiledFrameRemainder3) &&
                  (decompiledFrameRemainder2) &&
                  (decompiledFrameRemainder0)) {
                  ChessScreenController.field_g.field_tb = false;
                  if (ChessScreenController.field_g.field_Db) {
                    boolean decompiledSharedTail1 = (LobbySessionSupport.field_f.field_a.field_Hb != 0);
                    if (!decompiledSharedTail1) {
                      field_Mb = TextDecodingAndLobbyAssets.field_e;
                      decompiledSharedTail1 = (var19 != 0);
                    }
                    if (decompiledSharedTail1) {
                      field_Mb = MatchingFieldValidator.substituteIndexedPlaceholders(ArchiveNetworkClient.field_j, new String[]{ChatTextAndNavigationSupport.field_b}, (byte) -119);
                    }
                  }
                  decompiledFrameRemainder0 = (var19 != 0);
                }
              }
              if ((decompiledFrameRemainder3) &&
                (decompiledFrameRemainder2) &&
                (decompiledFrameRemainder0)) {
                ChessScreenController.field_g.field_tb = false;
                decompiledFrameRemainder0 = !(!ChessScreenController.field_g.field_Db);
                if (decompiledFrameRemainder0) {
                  var11 = null;
                  var12 = 0;
                  var13_intLifetime1 = 0;
                  while (!(var13_intLifetime1 >= LobbySessionSupport.field_e)) {
                    stackOut_158_0 = StartupArchiveAndPanelStyle.field_d[var13_intLifetime1];
                    stackIn_165_0 = stackOut_158_0 ? 1 : 0;
                    stackIn_159_0 = stackOut_158_0;
                    if (var19 != 0) {
                      decompiledFrameCompleted0 = false;
                      break;
                    }
                    if (stackIn_159_0) {
                      var23 = "<col=A00000>" + MidiNoteMask.field_n[var13_intLifetime1] + "</col>";
                      if (var11 == null) {
                        var11 = var23;
                      } else {
                        var12 = 1;
                        var11 = (String) (var11) + ", " + var23;
                      }
                    }
                    var13_intLifetime1++;
                  }
                }
              }
              if ((decompiledFrameRemainder2) &&
                (decompiledFrameRemainder0) &&
                (decompiledFrameCompleted0)) {
                stackIn_165_0 = -1;
              }
              if (decompiledFrameRemainder0) {
                if (stackIn_165_0 == ~var10) {
                  var13_ref = IsaacCipher.field_c;
                  boolean decompiledSharedTail0 = (var12 == 0);
                  if (!decompiledSharedTail0) {
                    var14 = LobbyFrameAndArchiveSupport.field_d + (String) (var11);
                    decompiledSharedTail0 = (var19 != 0);
                  }
                  if (decompiledSharedTail0) {
                    var14 = MatchingFieldValidator.substituteIndexedPlaceholders(SettingsTextAndOverlayState.field_d, new String[]{(String) (var11)}, (byte) -88);
                  }
                } else {
                  var13_ref = DebouncedFieldValidator.field_c;
                  if (var12 == 0) {
                    var14 = MatchingFieldValidator.substituteIndexedPlaceholders(LobbyChatMessage.field_j, new String[]{(String) (var11)}, (byte) -66);
                    if (var19 != 0) {
                      var14 = field_Qb + (String) (var11);
                    }
                  } else {
                    var14 = field_Qb + (String) (var11);
                  }
                }
                field_Mb = "<col=A00000>" + var13_ref + "<br>" + var14;
              }
              if (var19 != 0) {
                var9_ref_String = LobbyScrollbar.field_Rb.field_Gb;
                LobbyAssetsAndRequests.field_f.field_db = MatchingFieldValidator.substituteIndexedPlaceholders(InteractiveWidget.field_D, new String[]{var9_ref_String}, (byte) -88).toUpperCase();
                ActiveMusicStream.field_j.setWidgetBounds(0, BirthDateValidator.field_k.field_M, -2147483648, 40, BirthDateValidator.field_k.field_pb - 40);
                ActiveMusicStream.field_j.field_db = MatchingFieldValidator.substituteIndexedPlaceholders(DraggableWidgetContainer.field_R, new String[]{var9_ref_String}, (byte) -93);
                var8 = ActiveMusicStream.field_j;
              }
            } else {
              var9_ref_String = LobbyScrollbar.field_Rb.field_Gb;
              LobbyAssetsAndRequests.field_f.field_db = MatchingFieldValidator.substituteIndexedPlaceholders(InteractiveWidget.field_D, new String[]{var9_ref_String}, (byte) -88).toUpperCase();
              ActiveMusicStream.field_j.setWidgetBounds(0, BirthDateValidator.field_k.field_M, -2147483648, 40, BirthDateValidator.field_k.field_pb - 40);
              ActiveMusicStream.field_j.field_db = MatchingFieldValidator.substituteIndexedPlaceholders(DraggableWidgetContainer.field_R, new String[]{var9_ref_String}, (byte) -93);
              var8 = ActiveMusicStream.field_j;
            }
            if (BoundedRandomAccessFile.field_e != 0L) {
              var9 = (int)(BoundedRandomAccessFile.field_e - ClientClockAndDisplaySupport.correctedCurrentTimeMillis(2));
              var9 = (999 + var9) / 1000;
              if (var9 < 1) {
                var9 = 1;
              }
              var8.field_db = MatchingFieldValidator.substituteIndexedPlaceholders(PendingProgressQuery.field_n, new String[]{Integer.toString(var9)}, (byte) -119);
            }
            PasswordLoginCredentials.field_j.field_db = MatchingFieldValidator.substituteIndexedPlaceholders(SecondaryNodeHashTable.field_a, new String[]{Integer.toString(LobbyScrollbar.field_Rb.field_Xb), Integer.toString(LobbyScrollbar.field_Rb.field_hc)}, (byte) -44);
          }
          stackIn_184_0 = ModalDialogHost.field_T;
          stackIn_185_1 = (param0) && (!param3) && (!LobbyOverlayState.field_a);
          ((LobbyWidget) (Object) stackIn_184_0).updateRootWidgetInput(stackIn_185_1, (byte) 88);
          stackIn_189_0 = BirthDateValidator.field_k;
          stackIn_190_1 = (param0) && (!param3) && (!LobbyOverlayState.field_a);
          ((LobbyWidget) (Object) stackIn_189_0).updateRootWidgetInput(stackIn_190_1, (byte) 88);
          stackIn_194_0 = RichTextLayout.field_i;
          stackIn_195_1 = (param0) && (!param3) && (LobbyOverlayState.field_a);
          ((LobbyWidget) (Object) stackIn_194_0).updateRootWidgetInput(stackIn_195_1, (byte) 88);
          LobbySessionSupport.field_f.field_a.processTabSelection((byte) 109);
          var5_int = -71 % ((-3 - param1) / 54);
          if (null != LobbyScrollbar.field_Rb) {
            if (LobbyAssetsAndRequests.field_d.field_L != 0) {
              ConfirmedEmailAvailabilityValidator.writeCancelTableAction(param4, LobbyScrollbar.field_Rb.getLobbyTableId((byte) -80), 28113);
            }
            if (ChessScreenController.field_g.field_L != 0) {
              SocketArchiveNetworkClient.field_w = true;
            }
            if (ProgressReplyAndPointerSupport.field_j.field_L != 0) {
              LobbyOverlayState.field_a = true;
            }
            if (BufferedSocket.field_d.field_L != 0) {
              LobbyOverlayState.field_a = false;
            }
            NameSuggestionsPanel.updateLobbyGameOptionControls(LobbyScrollbar.field_Rb, false, param4, true);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5_ref = decompiledCaughtException;
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) var5_ref), "pc.C(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ')');
        }
    }

    public static void clearDeclaredStaticReferences(int param0) {
        field_Qb = null;
        if (param0 != 0) {
          return;
        }
        field_Mb = null;
    }

    static {
        field_Qb = "Invite more players, or alternatively try changing the following settings:  ";
    }
}
