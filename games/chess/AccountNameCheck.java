/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AccountNameCheck {
    static EmailSyntaxResult field_a;
    static AudioOutput field_d;
    private String field_b;
    private boolean field_h;
    static String field_e;
    private boolean field_c;
    static String field_g;
    static SoftwareModelMesh field_f;

    final static void clearAccountNoticeAndRankingText(int param0) {
        if (param0 == 13) {
          EmailFormatValidator.field_p = null;
          LogoMeshData.field_m = null;
          NodeHashTableIterator.field_a = null;
          ArchiveSourceManager.field_l = null;
          DraggableWidgetContainer.field_S = false;
          return;
        }
        AccountNameCheck.clearAccountNoticeAndRankingText(22);
        EmailFormatValidator.field_p = null;
        LogoMeshData.field_m = null;
        NodeHashTableIterator.field_a = null;
        ArchiveSourceManager.field_l = null;
        DraggableWidgetContainer.field_S = false;
    }

    final static void unpackChatVisibilityPreferences(int param0, int param1) {
        ChatTextAndNavigationSupport.field_d = 3 & param1 >> 4;
        GuestPlayConfirmationForm.field_Q = (param1 & 13) >> 2;
        if (!(ChatTextAndNavigationSupport.field_d <= 2)) {
          ChatTextAndNavigationSupport.field_d = 2;
        }
        WeightedLruCache.field_d = 3 & param1;
        if (2 >= GuestPlayConfirmationForm.field_Q) {
          if (!(WeightedLruCache.field_d <= param0)) {
            WeightedLruCache.field_d = 2;
          }
          return;
        }
        GuestPlayConfirmationForm.field_Q = 2;
        if (!(WeightedLruCache.field_d <= param0)) {
          WeightedLruCache.field_d = 2;
        }
    }

    public static void clearStaticReferences(int param0) {
        field_d = null;
        field_a = null;
        field_e = null;
        if (param0 == 3) {
          field_g = null;
          field_f = null;
          return;
        }
        AccountNameCheck.clearStaticReferences(-32);
        field_g = null;
        field_f = null;
    }

    final void completeNameCheck(boolean param0, int param1) {
        if (param1 == -1730123902) {
          this.field_h = param0 ? true : false;
          this.field_c = true;
          return;
        }
        AccountNameCheck.clearAccountNoticeAndRankingText(-93);
        this.field_h = param0 ? true : false;
        this.field_c = true;
    }

    final boolean isNameCheckComplete(byte param0) {
        if (param0 < 94) {
          AccountNameCheck.clearStaticReferences(35);
          return this.field_c;
        }
        return this.field_c;
    }

    final boolean getNameCheckResult(int param0) {
        if (param0 > -14) {
          this.field_b = (String) null;
          return this.field_h;
        }
        return this.field_h;
    }

    final String getCheckedAccountName(byte param0) {
        int var2 = 34 % ((param0 + 10) / 60);
        return this.field_b;
    }

    AccountNameCheck(String param0) {
        this.field_h = false;
        this.field_c = false;
        try {
          this.field_b = param0;
        } catch (RuntimeException runtimeException) {
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) runtimeException), "mh.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_e = "White's move";
        field_g = "%L";
        field_a = new EmailSyntaxResult();
    }
}
