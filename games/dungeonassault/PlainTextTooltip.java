/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class PlainTextTooltip extends DungeonTooltip {
    static boolean field_l;
    static RgbSprite field_j;
    static int field_d;
    static String field_g;
    static String field_i;
    private String field_h;
    private String field_m;
    static String field_k;
    static int field_e;
    private String field_f;

    PlainTextTooltip(String param0) {
        this((String) null, param0, param0);
    }

    public static void clearStaticReferences(byte param0) {
        field_k = null;
        field_i = null;
        field_j = null;
        field_g = null;
        if (param0 != 29) {
          PlainTextTooltip.clearStaticReferences((byte) -101);
        }
    }

    final RgbSprite renderTooltipSprite(byte param0) {
        int var2 = 0;
        int var3 = 0;
        RgbSprite var5 = null;
        if (this.field_m != null) {
          var2 = DungeonOverviewScreen.field_v.stringWidth(this.field_m);
          var3 = DungeonOverviewScreen.field_v.field_H + DungeonOverviewScreen.field_v.field_E;
          int var4 = 87 % ((param0 + 58) / 35);
          var5 = new RgbSprite(var2, var3);
          NormalMappedRenderTargetStack.pushColorRenderTarget(var5);
          DungeonOverviewScreen.field_v.drawString(this.field_m, 0, DungeonOverviewScreen.field_v.field_H, 16777215, -1);
          NormalMappedRenderTargetStack.restoreRenderTarget();
          return var5;
        }
        return null;
    }

    PlainTextTooltip(String param0, String param1, String param2) {
        try {
          this.field_h = param1;
          this.field_m = param2;
          this.field_f = param0;
        } catch (RuntimeException runtimeException) {
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) runtimeException), "e.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    final void showTooltipInDisplay(int param0, AnimatedTooltipDisplay param1) {
        try {
          if (param0 != 0) {
            field_e = -78;
          }
          param1.displayFormattedTooltipText(false, InteractiveWidget.field_H.substituteNamedPlaceholders(this.field_f, (byte) -48), (byte) 91, InteractiveWidget.field_H.substituteNamedPlaceholders(this.field_h, (byte) -48), 16777215);
        } catch (RuntimeException runtimeException) {
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) runtimeException), "e.A(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_k = "Death Knight";
        field_g = "Revive this <%0>, allowing them to fight again, at a cost of <%1> Treasure.";
        field_i = "Fail to spot the dart launchers hidden in this room and a raider will find himself peppered with sharp bits of metal.<br><br>This trap is poisonous, and may kill raiders if they fail a <%defence> roll against this room's <%attack>.";
        field_e = 20;
    }
}
