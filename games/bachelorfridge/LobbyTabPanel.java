/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LobbyTabPanel {
    TabbedWidgetContainer field_a;
    static String field_c;
    static int field_d;
    static Sprite field_b;

    public static void releaseStatics(byte param0) {
        field_c = null;
        field_b = null;
        int var1 = 83 % ((param0 - 49) / 36);
    }

    LobbyTabPanel(String param0, UiComponent param1) {
        String[] var3 = null;
        UiComponent[] var4 = null;
        try {
          var3 = new String[]{param0, StripedProgressWidget.field_K, HailEvent.field_v};
          var4 = new UiComponent[]{param1, LoginCredentialsAndAppletState.field_d, (UiComponent) ((Object) RageAnimation.field_w)};
          this.field_a = new TabbedWidgetContainer(0L, CreatureActor.field_q, var3, FridgeCreature.field_f, var4, 0);
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "lm.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final void layoutLobbyTabPanel(int param0, int param1, int param2, int param3, byte param4) {
        int var6 = 24;
        int var7 = 5;
        if (param4 > 45) {
          this.field_a.layoutTabbedContainer(var7, param2, 0, param1, param3, param0, var6);
          FullscreenFocusCanvas.field_d.setBounds(LeaderboardRequestAndNoticeState.field_h, 31407, LoginCredentialsAndAppletState.field_d.field_sb, 0, 0);
          TileSpriteRevealEffect.field_k.setBounds(18, 31407, -82 + LoginCredentialsAndAppletState.field_d.field_sb + (-TextureCubicCurve.field_j - 2), 0, 2 + LeaderboardRequestAndNoticeState.field_h);
          IceTrayTopSpriteState.field_d.setBounds(18, 31407, TextureCubicCurve.field_j + 82, -2 + LoginCredentialsAndAppletState.field_d.field_sb + (-TextureCubicCurve.field_j - 80), 2 + LeaderboardRequestAndNoticeState.field_h);
          LobbyPlayerPanelAndNoiseState.field_a.setPanelBoundsAndLayout(LoginCredentialsAndAppletState.field_d.field_sb, 20 + LeaderboardRequestAndNoticeState.field_h + 2, 107, 2, 0, -22 + (LoginCredentialsAndAppletState.field_d.field_p - LeaderboardRequestAndNoticeState.field_h), 20, TextureCubicCurve.field_j);
          RageAnimation.field_w.layoutPanelContentAndFooter((byte) -125, TextureCubicCurve.field_j, 20, 2);
          return;
        }
    }

    static {
        field_c = "You can join this game";
    }
}
