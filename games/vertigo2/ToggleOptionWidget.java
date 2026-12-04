/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ToggleOptionWidget extends UiPanel {
    static String field_Ib;
    private UiPanel field_Hb;
    private UiPanel field_Jb;
    static String field_Kb;

    ToggleOptionWidget(long param0, ToggleOptionWidget param1, String param2) {
        this(param0, param1.field_Hb, param1.field_Jb, param2);
    }

    final int measureToggleOptionWidth(int param0, int param1) {
        if (param1 == 0) {
          return param0 + this.field_Hb.measurePreferredWidth(-21391) + this.field_Jb.measurePreferredWidth(-21391);
        }
        ToggleOptionWidget.showLoginForAccountCreation(61);
        return param0 + this.field_Hb.measurePreferredWidth(-21391) + this.field_Jb.measurePreferredWidth(-21391);
    }

    private final void layoutToggleOptionChildren(byte param0, int param1) {
        int var3 = 0;
        int var3Lifetime1;
        this.field_Hb.setBoundsAndResetScroll(79, this.field_Hb.measurePreferredWidth(-21391), this.field_db, 0, 0);
        if (param0 <= -63) {
          var3 = this.field_Hb.field_Fb + param1;
          this.field_Jb.setBoundsAndResetScroll(80, this.field_Fb - var3, this.field_db, 0, var3);
          return;
        }
        field_Kb = (String) null;
        var3Lifetime1 = this.field_Hb.field_Fb + param1;
        this.field_Jb.setBoundsAndResetScroll(80, this.field_Fb - var3Lifetime1, this.field_db, 0, var3Lifetime1);
    }

    private ToggleOptionWidget(long param0, UiPanel param1, UiPanel param2, String param3) {
        super(param0, (UiPanel) null);
        try {
          this.field_Hb = new UiPanel(0L, param1);
          this.field_Jb = new UiPanel(0L, param2);
          this.field_Jb.field_S = param3;
          this.addChildWidget(this.field_Hb, 126);
          this.addChildWidget(this.field_Jb, 121);
          this.inheritParentDrawStateInChildren(-2147483648);
        } catch (RuntimeException runtimeException) {
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) runtimeException), "sm.<init>(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + (param2 != null ? "{...}" : "null") + ',' + (param3 != null ? "{...}" : "null") + ')');
        }
    }

    final void setToggleOptionBounds(int param0, int param1, int param2, int param3, int param4, int param5) {
        if (param3 > -6) {
          return;
        }
        this.setBoundsAndResetScroll(119, param0, param2, param1, param5);
        this.layoutToggleOptionChildren((byte) -101, param4);
    }

    ToggleOptionWidget(long param0, Sprite param1, Sprite param2, int param3, UiPanel param4, String param5) {
        this(param0, (UiPanel) null, param4, param5);
        try {
          this.field_Hb.field_Db = param2;
          this.field_Hb.field_ab = param3;
          this.field_Hb.field_mb = param1;
        } catch (RuntimeException runtimeException) {
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) runtimeException), "sm.<init>(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + (param2 != null ? "{...}" : "null") + ',' + param3 + ',' + (param4 != null ? "{...}" : "null") + ',' + (param5 != null ? "{...}" : "null") + ')');
        }
    }

    final static void showLoginForAccountCreation(int param0) {
        if (!ArchiveNetworkClient.field_e) {
          throw new IllegalStateException();
        }
        if (BirthDateValidator.field_l != null) {
          BirthDateValidator.field_l.closeDialog((byte) 93);
        }
        String var1 = AnimationSkeleton.getSuggestedLoginName(0);
        LoginDialogState.field_d = new LoginPanel(var1, (String) null, true, false, false);
        AccountServiceResult.field_e.showDialog(SpectatorOverlayResources.field_b, 0);
        if (param0 == -14284) {
          SpectatorOverlayResources.field_b.replaceContent(false, LoginDialogState.field_d);
          SpectatorOverlayResources.field_b.finishResize((byte) -23);
          return;
        }
        ToggleOptionWidget.showLoginForAccountCreation(8);
        SpectatorOverlayResources.field_b.replaceContent(false, LoginDialogState.field_d);
        SpectatorOverlayResources.field_b.finishResize((byte) -23);
    }

    public static void clearStaticReferences(byte param0) {
        if (param0 != 76) {
          return;
        }
        field_Ib = null;
        field_Kb = null;
    }

    static {
    }
}
