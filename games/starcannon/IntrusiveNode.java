/*
 * Decompiled by CFR-JS 0.4.0.
 */
class IntrusiveNode {
    IntrusiveNode previous;
    long key;
    IntrusiveNode next;
    static PowerupType field_e;
    static int field_c;

    final static String readSessionCookiePacketValue(int param0) {
        if (param0 != 1) {
          IntrusiveNode.clearDeclaredStaticReferences(false);
          return RichTextLayout.field_p.readString(param0 ^ -14);
        }
        return RichTextLayout.field_p.readString(param0 ^ -14);
    }

    final boolean isLinked(byte obfuscationGuard) {
        int var2 = -51 / ((-50 - obfuscationGuard) / 46);
        if (this.previous == null) {
          return false;
        }
        return true;
    }

    final void unlink(int obfuscationGuard) {
        if (null == this.previous) {
          return;
        }
        this.previous.next = this.next;
        if (obfuscationGuard == 4) {
          this.next.previous = this.previous;
          this.next = null;
          this.previous = null;
          return;
        }
        field_c = 114;
        this.next.previous = this.previous;
        this.next = null;
        this.previous = null;
    }

    public static void clearDeclaredStaticReferences(boolean param0) {
        if (param0) {
          IntrusiveNode.clearDeclaredStaticReferences(false);
          field_e = null;
          return;
        }
        field_e = null;
    }

    static {
        field_e = new PowerupType(4, 1, 1, 1);
    }
}
