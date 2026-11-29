/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class PendingIntegerArrayRequest extends IntrusiveNode {
    static String field_i;
    static RgbSprite field_p;
    static int field_h;
    static boolean field_m;
    static int field_n;
    int[] field_j;
    boolean field_l;
    static RgbSprite field_k;
    static boolean field_o;

    final static void setAccountNoticeAndShow(byte param0, boolean param1, String param2, String param3) {
        SingleChildWidgetContainer.field_y = param2;
        if (param0 <= 109) {
          return;
        }
        try {
          LabeledCheckboxRenderer.field_e = param3;
          TileLightingAndSpriteDecoding.showLoginDialog(param1, (byte) -24, AccountServiceResult.field_i);
        } catch (RuntimeException runtimeException) {
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) runtimeException), "ri.B(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ',' + (param3 != null ? "{...}" : "null") + ')');
        }
    }

    final static void drawTimedPaletteRings(int param0, int param1, WorldObject param2, int param3) {
        try {
          if (param0 <= 77) {
            field_o = true;
          }
          WeightedObjectCache.drawExpandingPaletteRings(param2.field_e, MedicalMissionScript.field_f, MedicalMissionScript.field_d, param3, -1, param1);
        } catch (RuntimeException runtimeException) {
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) runtimeException), "ri.C(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ',' + param3 + ')');
        }
    }

    PendingIntegerArrayRequest() {
        this.field_l = false;
    }

    public static void clearStaticReferences(int param0) {
        field_p = null;
        field_i = null;
        if (param0 != -1) {
          PendingIntegerArrayRequest.clearStaticReferences(-71);
          field_k = null;
          return;
        }
        field_k = null;
    }

    static {
        field_h = -1;
        field_i = "Create";
    }
}
