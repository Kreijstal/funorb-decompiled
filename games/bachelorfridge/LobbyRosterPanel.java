/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LobbyRosterPanel extends UiComponent {
    UiComponent field_wb;
    static String field_Cb;
    static int field_vb;
    static byte[][] field_zb;
    UiComponent field_yb;
    static int field_Bb;
    VerticalScrollPane field_xb;
    UiComponent field_Ab;

    final static boolean canAppendDisplayNameCharacter(CharSequence param0, char param1, byte param2) {
        int var3_int = 0;
        RuntimeException var3 = null;
        RuntimeException stackIn_22_0 = null;
        StringBuilder stackIn_22_1 = null;
        String stackIn_23_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (!RaiseSpecial.isPermittedDisplayNameCharacter(true, param1)) {
            return false;
          }
          if (param0 == null) {
            return false;
          }
          var3_int = param0.length();
          if (param2 != -19) {
            return false;
          }
          if (12 <= var3_int) {
            return false;
          }
          if (!MassPoisonSpecial.isDisplayNameSeparator(true, param1)) {
            return true;
          }
          if (var3_int != 0) {
            return true;
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_22_0 = var3;
          stackIn_22_1 = new StringBuilder().append("ok.DA(");
          if (param0 == null) {
            stackIn_23_2 = "null";
          } else {
            stackIn_23_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_22_0), ((StringBuilder) (Object) stackIn_22_1).append(stackIn_23_2).append(',').append(param1).append(',').append(param2).append(')').toString());
        }
    }

    final static UiComponent getContactListRowsWidget(byte param0) {
        if (param0 != -15) {
          return (UiComponent) null;
        }
        return LobbyJoinActionState.field_n.field_vb;
    }

    LobbyRosterPanel(long param0, LobbyRosterPanel param1, String param2, String param3) {
        this(param0, param1, param1.field_xb.field_wb, param1.field_xb.field_xb, param1.field_Ab, param2, param3);
    }

    LobbyRosterPanel(long param0, UiComponent param1, UiComponent param2, VerticalScrollbar param3, UiComponent param4, String param5, String param6) {
        super(param0, param1);
        try {
          this.field_wb = new UiComponent(0L, (UiComponent) null);
          this.field_xb = new VerticalScrollPane(0L, this.field_wb, param2, param3);
          this.field_Ab = new UiComponent(0L, param4);
          this.field_yb = new UiComponent(0L, param4);
          this.field_Ab.field_Z = param5;
          this.field_yb.field_Z = param6;
          this.addChildComponent(-1, this.field_xb);
          this.addChildComponent(-1, this.field_Ab);
          this.addChildComponent(-1, this.field_yb);
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "ok.<init>(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + (param2 != null ? "{...}" : "null") + ',' + (param3 != null ? "{...}" : "null") + ',' + (param4 != null ? "{...}" : "null") + ',' + (param5 != null ? "{...}" : "null") + ',' + (param6 != null ? "{...}" : "null") + ')');
        }
    }

    final static int getCreatureSoundDuration(int param0, int param1) {
        PcmSample var2 = CreatureBounceAnimation.getCreatureSoundSample((byte) -126, param0);
        if (var2 == null) {
          return 0;
        }
        if (param1 == -26684) {
          return TimedAreaAttackAnimation.getPcmSampleDurationTicks(-64, var2);
        }
        CharSequence var3 = (CharSequence) null;
        LobbyRosterPanel.canAppendDisplayNameCharacter((CharSequence) null, 'H', (byte) -6);
        return TimedAreaAttackAnimation.getPcmSampleDurationTicks(-64, var2);
    }

    final void layoutPanelContentAndFooter(byte param0, int param1, int param2, int param3) {
        int var5 = (param3 + this.field_sb) / 2;
        int var6 = this.field_p - param2;
        this.field_xb.layoutVerticalScrollPane((byte) -58, -param3 + var6, 0, 0, this.field_sb, param1, param3);
        this.field_Ab.field_p = param2;
        this.field_Ab.field_sb = var5 - param3;
        this.field_Ab.field_rb = var6;
        this.field_Ab.field_kb = 0;
        this.field_yb.field_kb = var5;
        this.field_yb.field_p = param2;
        this.field_yb.field_rb = var6;
        if (param0 < -111) {
          this.field_yb.field_sb = -var5 + this.field_sb;
          return;
        }
        LobbyRosterPanel.drawClippedCubicCurve(-29, false, 23, -1, 94, -81, 85, -77, -85, -41);
        this.field_yb.field_sb = -var5 + this.field_sb;
    }

    public static void releaseStatics(int param0) {
        field_Cb = null;
        if (param0 != 7576) {
          LobbyRosterPanel.getCreatureSoundDuration(53, 83);
          field_zb = (byte[][]) null;
          return;
        }
        field_zb = (byte[][]) null;
    }

    final static void drawClippedCubicCurve(int param0, boolean param1, int param2, int param3, int param4, int param5, int param6, int param7, int param8, int param9) {
        if (param1) {
          return;
        }
        if (DualLinkNode.field_l > param4) {
          ResetEvent.drawClippedCubicBezierCurve(param4, param5, param6, param0, param9, param7, param8, -128, param2, param3);
          return;
        }
        if (SnowAnimation.field_x < param4) {
          ResetEvent.drawClippedCubicBezierCurve(param4, param5, param6, param0, param9, param7, param8, -128, param2, param3);
          return;
        }
        if (param5 < DualLinkNode.field_l) {
          ResetEvent.drawClippedCubicBezierCurve(param4, param5, param6, param0, param9, param7, param8, -128, param2, param3);
          return;
        }
        if (param5 > SnowAnimation.field_x) {
          ResetEvent.drawClippedCubicBezierCurve(param4, param5, param6, param0, param9, param7, param8, -128, param2, param3);
          return;
        }
        if (param6 < DualLinkNode.field_l) {
          ResetEvent.drawClippedCubicBezierCurve(param4, param5, param6, param0, param9, param7, param8, -128, param2, param3);
          return;
        }
        if (SnowAnimation.field_x < param6) {
          ResetEvent.drawClippedCubicBezierCurve(param4, param5, param6, param0, param9, param7, param8, -128, param2, param3);
          return;
        }
        if (param8 < DualLinkNode.field_l) {
          ResetEvent.drawClippedCubicBezierCurve(param4, param5, param6, param0, param9, param7, param8, -128, param2, param3);
          return;
        }
        if (SnowAnimation.field_x < param8) {
          ResetEvent.drawClippedCubicBezierCurve(param4, param5, param6, param0, param9, param7, param8, -128, param2, param3);
          return;
        }
        if (SpriteTileOperator.field_q > param0) {
          ResetEvent.drawClippedCubicBezierCurve(param4, param5, param6, param0, param9, param7, param8, -128, param2, param3);
          return;
        }
        if (param0 > GreenCreatureParticleBurst.field_n) {
          ResetEvent.drawClippedCubicBezierCurve(param4, param5, param6, param0, param9, param7, param8, -128, param2, param3);
          return;
        }
        if (SpriteTileOperator.field_q > param3) {
          ResetEvent.drawClippedCubicBezierCurve(param4, param5, param6, param0, param9, param7, param8, -128, param2, param3);
          return;
        }
        if (GreenCreatureParticleBurst.field_n < param3) {
          ResetEvent.drawClippedCubicBezierCurve(param4, param5, param6, param0, param9, param7, param8, -128, param2, param3);
          return;
        }
        if (param7 < SpriteTileOperator.field_q) {
          ResetEvent.drawClippedCubicBezierCurve(param4, param5, param6, param0, param9, param7, param8, -128, param2, param3);
          return;
        }
        if (param7 > GreenCreatureParticleBurst.field_n) {
          ResetEvent.drawClippedCubicBezierCurve(param4, param5, param6, param0, param9, param7, param8, -128, param2, param3);
          return;
        }
        if (SpriteTileOperator.field_q > param2) {
          ResetEvent.drawClippedCubicBezierCurve(param4, param5, param6, param0, param9, param7, param8, -128, param2, param3);
          return;
        }
        if (GreenCreatureParticleBurst.field_n < param2) {
          ResetEvent.drawClippedCubicBezierCurve(param4, param5, param6, param0, param9, param7, param8, -128, param2, param3);
          return;
        }
        LobbyRatingAndInvitePrompts.drawInterpolatedRasterLine(param2, param5, param7, param0, 123, param4, param6, param3, param9, param8);
    }

    final void setPanelBoundsAndLayout(int param0, int param1, int param2, int param3, int param4, int param5, int param6, int param7) {
        this.field_rb = param1;
        this.field_sb = param0;
        this.field_kb = param4;
        this.field_p = param5;
        this.layoutPanelContentAndFooter((byte) -126, param7, param6, param3);
        if (param2 <= 78) {
          field_Bb = 33;
        }
    }

    static {
        field_zb = new byte[50][];
        field_Cb = "Connection lost. <%0>";
    }
}
