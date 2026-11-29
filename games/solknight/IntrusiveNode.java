/*
 * Decompiled by CFR-JS 0.4.0.
 */
class IntrusiveNode {
    static IntrusiveDeque field_b;
    long key;
    IntrusiveNode next;
    IntrusiveNode previous;
    static Sprite field_e;
    static boolean[] field_f;
    static String field_c;

    final static void setMusicVolume(int param0, int param1) {
        MenuPainterAndWeaponResources.field_l = param0;
        if (param1 != 10) {
          IntrusiveNode.updateProgressViewActivity((byte) -29);
          LoginCipherSeedState.applyScaledAudioVolume((byte) -120);
          return;
        }
        LoginCipherSeedState.applyScaledAudioVolume((byte) -120);
    }

    public static void clearStaticReferences(int param0) {
        if (param0 == 12516) {
          field_e = null;
          field_b = null;
          field_c = null;
          field_f = null;
          return;
        }
        field_f = (boolean[]) null;
        field_e = null;
        field_b = null;
        field_c = null;
        field_f = null;
    }

    final void unlink(int obfuscationGuard) {
        if (null == this.next) {
          return;
        }
        this.next.previous = this.previous;
        this.previous.next = this.next;
        this.next = null;
        this.previous = null;
        if (obfuscationGuard != 10) {
          IntrusiveNode.clearStaticReferences(32);
        }
    }

    final boolean isLinked(boolean obfuscationGuard) {
        if (null == this.next) {
          return false;
        }
        if (obfuscationGuard) {
          field_e = (Sprite) null;
          return true;
        }
        return true;
    }

    final static boolean updateProgressViewActivity(byte param0) {
        if (param0 != 89) {
          field_f = (boolean[]) null;
          return ProgressDialog.refreshProgressDialogTimeout((byte) -94);
        }
        return ProgressDialog.refreshProgressDialogTimeout((byte) -94);
    }

    static {
        field_f = new boolean[10];
        field_c = "Retry";
        field_b = new IntrusiveDeque();
    }
}
