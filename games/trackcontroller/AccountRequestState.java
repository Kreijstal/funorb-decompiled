/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AccountRequestState {
    static String field_a;

    public final String toString() {
        throw new IllegalStateException();
    }

    public static void releaseStatics(int param0) {
        field_a = null;
        if (param0 > -90) {
          AccountRequestState.getDefaultAccountWidgetTheme(18);
        }
    }

    final static WidgetThemeAndTooltipStyle getDefaultAccountWidgetTheme(int param0) {
        if (param0 != -1461) {
          field_a = (String) null;
          if (null == GameConnectionSetup.field_c) {
            GameConnectionSetup.field_c = new WidgetThemeAndTooltipStyle();
            GameConnectionSetup.field_c.initializeDefaultWidgetTheme(13421772, RankingResponseHandler.field_c);
            GameConnectionSetup.field_c.field_m = 0;
            GameConnectionSetup.field_c.field_p = 6;
            GameConnectionSetup.field_c.field_c = InterfaceFontAndSpriteResources.field_a;
            GameConnectionSetup.field_c.field_d = 5;
            GameConnectionSetup.field_c.field_t = 2763306;
            GameConnectionSetup.field_c.field_q = 4;
            GameConnectionSetup.field_c.field_u = 14;
            GameConnectionSetup.field_c.field_a = 7697781;
            return GameConnectionSetup.field_c;
          }
          return GameConnectionSetup.field_c;
        }
        if (null != GameConnectionSetup.field_c) {
          return GameConnectionSetup.field_c;
        }
        GameConnectionSetup.field_c = new WidgetThemeAndTooltipStyle();
        GameConnectionSetup.field_c.initializeDefaultWidgetTheme(13421772, RankingResponseHandler.field_c);
        GameConnectionSetup.field_c.field_m = 0;
        GameConnectionSetup.field_c.field_p = 6;
        GameConnectionSetup.field_c.field_c = InterfaceFontAndSpriteResources.field_a;
        GameConnectionSetup.field_c.field_d = 5;
        GameConnectionSetup.field_c.field_t = 2763306;
        GameConnectionSetup.field_c.field_q = 4;
        GameConnectionSetup.field_c.field_u = 14;
        GameConnectionSetup.field_c.field_a = 7697781;
        return GameConnectionSetup.field_c;
    }

    static {
        field_a = "If you do nothing the game will revert to normal view in <%0> seconds.";
    }
}
