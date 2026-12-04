/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class QuickChatAndAccountResources {
    static String[] field_g;
    static String field_e;
    static QuickChatCategoryArchive field_d;
    static int[] field_b;
    static String field_c;
    static int field_a;
    static String field_h;
    static boolean field_f;

    final static void configureMenuFrameLayout(byte param0, int param1, int param2, int param3, NineSliceFrame param4, NineSliceFrame param5) {
        LoginDialogState.field_h = param1;
        if (param0 <= 105) {
          return;
        }
        try {
          DialWidgetStyle.field_a = param5;
          ThreeSliceButtonStyle.field_y = param2;
          AppletNavigationSupport.field_a = param3;
          ScrollableWidgetPane.field_Jb = param4;
        } catch (RuntimeException runtimeException) {
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) runtimeException), "ni.B(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + (param4 != null ? "{...}" : "null") + ',' + (param5 != null ? "{...}" : "null") + ')');
        }
    }

    final static DefaultTextWidgetRenderer getDefaultButtonTextStyle(boolean param0) {
        if (!param0) {
          if (GrayscaleTintTextureFilter.field_F == null) {
            GrayscaleTintTextureFilter.field_F = new DefaultTextWidgetRenderer(LevelSelectionList.field_N, 20, 0, 0, 0, 11579568, -1, 0, 0, LevelSelectionList.field_N.field_z, -1, 2147483647, true);
          }
          return GrayscaleTintTextureFilter.field_F;
        }
        field_g = (String[]) null;
        if (GrayscaleTintTextureFilter.field_F == null) {
          GrayscaleTintTextureFilter.field_F = new DefaultTextWidgetRenderer(LevelSelectionList.field_N, 20, 0, 0, 0, 11579568, -1, 0, 0, LevelSelectionList.field_N.field_z, -1, 2147483647, true);
        }
        return GrayscaleTintTextureFilter.field_F;
    }

    public static void clearStaticReferences(boolean param0) {
        if (!param0) {
          field_b = null;
          field_d = null;
          field_c = null;
          field_e = null;
          field_g = null;
          field_h = null;
          return;
        }
        field_g = (String[]) null;
        field_b = null;
        field_d = null;
        field_c = null;
        field_e = null;
        field_g = null;
        field_h = null;
    }

    static {
        field_g = new String[]{"&***", "soldier", "killer", "upstart", "fighter", "survivor", "warrior", "subjugator", "conquistador", "tyrant", "despot", "duce", "vanquisher", "suzerain", "usurper", "conqueror", "leader", "patrician", "dominar", "baron", "caliph", "czar", "imperator", "khan", "satrap", "dictator", "magnate", "overlord", "rajah", "sultan", "rex", "lord", "caeser", "kaiser", "emperor", "monarch", "gerent", "maharajah", "mikado", "pasha", "shah"};
        field_b = new int[]{31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
        field_e = "Invite more players, or alternatively try changing the following settings:  ";
        field_h = "Create your own free Jagex account";
        field_c = "Name";
    }
}
