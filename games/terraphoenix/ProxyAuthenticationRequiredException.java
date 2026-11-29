/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

final class ProxyAuthenticationRequiredException extends IOException {
    static int field_g;
    static volatile boolean field_d;
    static int field_f;
    static IndexedSprite[] field_h;
    static int field_e;
    static int field_c;
    static BufferedRandomAccessFile[] field_b;
    static int[] field_a;

    final static void resetTooltipState(int param0) {
        ArchiveProvider.field_c = false;
        CheckboxWidgetRenderer.field_m = -1;
        SquadMemberProfile.field_j = 0;
        if (param0 > 77) {
          CampaignSaveRequest.field_j = null;
          EquipmentCategoryLabels.field_b = -1;
          return;
        }
        ProxyAuthenticationRequiredException.clearStaticReferences(27);
        CampaignSaveRequest.field_j = null;
        EquipmentCategoryLabels.field_b = -1;
    }

    public static void clearStaticReferences(int param0) {
        field_a = null;
        field_h = null;
        field_b = null;
        int var1 = -76 / ((param0 + 70) / 49);
    }

    ProxyAuthenticationRequiredException(String param0) {
        super(param0);
    }

    static {
        field_g = 0;
        field_d = true;
        field_f = 56;
        field_e = 70;
    }
}
