/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class DefaultWidgetThemeSupport {
    static String field_f;
    static String field_d;
    static String field_a;
    static ResourceArchive field_e;
    static String field_b;
    static boolean field_g;
    static LobbyWidget[] field_c;

    final static WidgetThemeAndTooltipStyle getDefaultWidgetTheme(int param0) {
        if (param0 <= -54) {
          if (SocketConnector.field_b == null) {
            SocketConnector.field_b = new WidgetThemeAndTooltipStyle();
            SocketConnector.field_b.initializeWidgetThemeStyles(AccountUiAndPackedDataSupport.field_b, 7829367);
            SocketConnector.field_b.field_n = 6;
            SocketConnector.field_b.field_h = ChatAndFontSupport.field_a;
            SocketConnector.field_b.field_l = 0;
            SocketConnector.field_b.field_v = 4;
            SocketConnector.field_b.field_s = 14;
            SocketConnector.field_b.field_q = 5;
            SocketConnector.field_b.field_m = 2763306;
            SocketConnector.field_b.field_j = 7697781;
          }
          return SocketConnector.field_b;
        }
        return (WidgetThemeAndTooltipStyle) null;
    }

    public static void clearStaticReferences(byte param0) {
        field_f = null;
        field_c = null;
        field_a = null;
        field_d = null;
        field_e = null;
        field_b = null;
        if (param0 != 76) {
          field_b = (String) null;
        }
    }

    static {
        field_f = "End game (resign)";
        field_d = "Not yet achieved";
        field_b = "Location";
        field_a = "You need to play 1 more rated game to unlock this option.";
    }
}
