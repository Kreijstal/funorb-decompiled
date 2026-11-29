/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MenuBackdropState extends GameServiceRequestQueue {
    static IntrusiveNodeHashTable field_e;
    static String field_d;
    static String field_b;
    static int field_c;

    public static void clearStaticReferences(int param0) {
        field_b = null;
        field_d = null;
        if (param0 != 160) {
          MenuBackdropState.isMenuOverlayVisible(104);
          field_e = null;
          return;
        }
        field_e = null;
    }

    static long bitwiseAnd(long param0, long param1) {
        return param0 & param1;
    }

    final static void configureMenuBackdrop(int param0, int param1, NineSliceSprite param2, byte param3) {
        try {
          AccountServiceResult.field_h = param0;
          QuickChatPhrase.field_x = param2;
          StripePatternTextureOperation.field_y = param1;
          if (param3 != -58) {
            field_d = (String) null;
          }
        } catch (RuntimeException runtimeException) {
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) runtimeException), "on.C(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ',' + param3 + ')');
        }
    }

    final static boolean isMenuOverlayVisible(int param0) {
        if (param0 != 160) {
          field_e = (IntrusiveNodeHashTable) null;
          return FullscreenStatusDialog.field_R;
        }
        return FullscreenStatusDialog.field_R;
    }

    static {
        field_e = new IntrusiveNodeHashTable(64);
        field_c = 160;
    }
}
