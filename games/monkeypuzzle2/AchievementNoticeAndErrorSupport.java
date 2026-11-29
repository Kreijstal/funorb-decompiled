/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AchievementNoticeAndErrorSupport {
    static volatile int field_g;
    static Sprite field_i;
    static int field_c;
    static int[] field_b;
    static boolean field_a;
    static FieldValidationState field_d;
    static Sprite[] field_f;
    static String field_e;
    static PcmSample[] field_h;

    public static void clearStaticReferences(boolean param0) {
        field_i = null;
        field_b = null;
        field_d = null;
        field_e = null;
        field_f = null;
        if (param0) {
          return;
        }
        field_h = null;
    }

    final static void initializeAchievementNotification(int param0) {
        if (param0 != 8192) {
          return;
        }
        AchievementNotificationEntry var3 = (AchievementNotificationEntry) (AchievementQueueAndSpriteState.field_e.beginBackward((byte) -117));
        var3 = var3;
        if (var3 == null) {
          return;
        }
        ValidatedTextField.field_N = 0;
        CheckboxWidget.field_B = 480;
        BoundedRandomAccessFile.field_j = BoundedRandomAccessFile.field_e.maxLineWidth(SocialContactEntry.field_hb[var3.field_h], 100) + 72;
        WidgetStyleProperties.field_B = 30 + BoundedRandomAccessFile.field_e.lineCount(SocialContactEntry.field_hb[var3.field_h], 100) * (BoundedRandomAccessFile.field_e.field_D + BoundedRandomAccessFile.field_e.field_C);
        if (WidgetStyleProperties.field_B < 62) {
          WidgetStyleProperties.field_B = 62;
          return;
        }
    }

    final static boolean isReconnectLogin(int param0) {
        int var1 = 51 % ((5 - param0) / 32);
        return LoginCredentialKind.field_a;
    }

    final static void printClientError(String param0, byte param1) {
        System.out.println("Error: " + DisplayMode.replaceSubstring("\n", 4, "%0a", param0));
        if (param1 < 7) {
          field_a = false;
        }
    }

    static {
        field_g = 0;
        field_b = new int[8192];
        field_e = "Player Name: ";
        field_h = new PcmSample[32];
        field_d = new FieldValidationState();
    }
}
