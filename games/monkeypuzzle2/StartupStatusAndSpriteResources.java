/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class StartupStatusAndSpriteResources {
    static int[] field_c;
    static Sprite[] field_a;
    static Sprite field_b;

    final static void checkStartupResourceGuard(int param0) {
        if (param0 != -25376) {
          StartupStatusAndSpriteResources.checkStartupResourceGuard(-79);
        }
    }

    final static String getStartupLoadingStatus(byte param0) {
        int var1;
        if (2 > SliderPainter.field_a) {
          return MonkeyPuzzle2.field_E;
        }
        if (null != ClientStartupAndDialogSupport.field_a) {
          if (!ClientStartupAndDialogSupport.field_a.ensureIndexLoaded(71)) {
            return IntrusiveNode.field_b;
          }
          return KeyboardInputHandler.field_a;
        }
        if (!RadialSelectorWidget.field_B.ensureIndexLoaded(116)) {
          return MenuAndReconnectSupport.field_i;
        }
        if (!RadialSelectorWidget.field_B.tryLoadGroupByName(0, "commonui")) {
          return LogoMeshMaterial.field_a + " - " + RadialSelectorWidget.field_B.getGroupLoadPercentByName("commonui", (byte) -81) + "%";
        }
        if (!DebouncedFieldValidator.field_a.ensureIndexLoaded(102)) {
          return DiskCacheWorker.field_b;
        }
        if (!DebouncedFieldValidator.field_a.tryLoadGroupByName(0, "commonui")) {
          return MouseAndClearanceState.field_e + " - " + DebouncedFieldValidator.field_a.getGroupLoadPercentByName("commonui", (byte) -81) + "%";
        }
        var1 = 112 % ((param0 - 21) / 62);
        if (!WidgetStyleProperties.field_m.ensureIndexLoaded(-108)) {
          return EmailAvailabilityQuery.field_f;
        }
        if (!WidgetStyleProperties.field_m.tryLoadAllGroups(0)) {
          return CircularSelectorPainter.field_b + " - " + WidgetStyleProperties.field_m.getArchiveLoadPercent(true) + "%";
        }
        return DisplayMode.field_h;
    }

    public static void clearStaticReferences(int param0) {
        field_c = null;
        field_b = null;
        field_a = null;
        if (param0 != 16384) {
          field_b = (Sprite) null;
        }
    }

    static {
        field_c = new int[16384];
    }
}
