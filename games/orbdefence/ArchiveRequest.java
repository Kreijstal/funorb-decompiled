/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class ArchiveRequest extends DualLinkNode {
    static int field_m;
    static DiskCacheWorker field_o;
    static MenuSelectionInput field_k;
    boolean field_p;
    boolean field_n;
    volatile boolean field_l;

    abstract int getProgressPercent(int param0);

    final static String getActiveTooltipText(int param0) {
        if (param0 != -16470) {
          ArchiveRequest.getActiveTooltipText(114);
          if (AccountModalState.field_e) {
            return null;
          }
          if (AccountInterfaceSupport.field_g < MouseInputListener.field_b) {
            return null;
          }
          if (MouseInputListener.field_b + RememberedLoginMethod.field_i > AccountInterfaceSupport.field_g) {
            return GamePacketAndEffectsSupport.field_c;
          }
          return null;
        }
        if (AccountModalState.field_e) {
          return null;
        }
        if (AccountInterfaceSupport.field_g < MouseInputListener.field_b) {
          return null;
        }
        if (MouseInputListener.field_b + RememberedLoginMethod.field_i > AccountInterfaceSupport.field_g) {
          return GamePacketAndEffectsSupport.field_c;
        }
        return null;
    }

    final static void drawMenuOrbAnimationIfPresent(byte param0) {
        if (param0 < 112) {
          field_k = (MenuSelectionInput) null;
          if (!MenuRasterAndAnimationSupport.isMenuOrbAnimationAbsent(97)) {
            TextHotspotBounds.field_f.drawOrbAnimation(true);
            return;
          }
          return;
        }
        if (MenuRasterAndAnimationSupport.isMenuOrbAnimationAbsent(97)) {
          return;
        }
        TextHotspotBounds.field_f.drawOrbAnimation(true);
    }

    public static void releaseDeclaredStaticReferences(byte param0) {
        int var1 = 121 % ((-48 - param0) / 35);
        field_k = null;
        field_o = null;
    }

    abstract byte[] getData(int param0);

    final static void showLoginDialogWithOptions(int param0, boolean param1, boolean param2) {
        String var4 = (String) null;
        GuestPlayConfirmationForm.showLoginDialogWithIntGuard((String) null, 33, param2, param1);
        if (param0 > -65) {
          field_k = (MenuSelectionInput) null;
        }
    }

    ArchiveRequest() {
        this.field_l = true;
    }

    static {
    }
}
