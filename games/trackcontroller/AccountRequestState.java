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
          AccountRequestState.a(18);
        }
    }

    final static WidgetThemeAndTooltipStyle a(int param0) {
        if (param0 != -1461) {
          field_a = (String) null;
          if (null == uj.field_c) {
            uj.field_c = new WidgetThemeAndTooltipStyle();
            uj.field_c.initializeDefaultWidgetTheme(13421772, RankingResponseHandler.field_c);
            uj.field_c.field_m = 0;
            uj.field_c.field_p = 6;
            uj.field_c.field_c = InterfaceFontAndSpriteResources.field_a;
            uj.field_c.field_d = 5;
            uj.field_c.field_t = 2763306;
            uj.field_c.field_q = 4;
            uj.field_c.field_u = 14;
            uj.field_c.field_a = 7697781;
            return uj.field_c;
          }
          return uj.field_c;
        }
        if (null != uj.field_c) {
          return uj.field_c;
        }
        uj.field_c = new WidgetThemeAndTooltipStyle();
        uj.field_c.initializeDefaultWidgetTheme(13421772, RankingResponseHandler.field_c);
        uj.field_c.field_m = 0;
        uj.field_c.field_p = 6;
        uj.field_c.field_c = InterfaceFontAndSpriteResources.field_a;
        uj.field_c.field_d = 5;
        uj.field_c.field_t = 2763306;
        uj.field_c.field_q = 4;
        uj.field_c.field_u = 14;
        uj.field_c.field_a = 7697781;
        return uj.field_c;
    }

    static {
        field_a = "If you do nothing the game will revert to normal view in <%0> seconds.";
    }
}
