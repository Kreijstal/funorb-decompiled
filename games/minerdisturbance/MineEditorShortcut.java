/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MineEditorShortcut extends IntrusiveNode {
    static IntrusiveDeque field_v;
    int field_w;
    static int field_s;
    MineEditorAction field_u;
    static int field_t;
    static SecondaryNodeHashTable field_o;
    static String field_r;
    int field_q;
    static String field_p;
    String field_n;

    public static void clearStaticReferences(byte param0) {
        field_r = null;
        field_o = null;
        field_v = null;
        field_p = null;
        int var1 = -5 / ((-34 - param0) / 50);
    }

    final static void resetTooltipTracking(int param0) {
        SessionTransitionSupport.field_c = null;
        ContactListEntry.field_pb = 0;
        MusicPatchEnvelope.field_l = -1;
        if (param0 == 9358) {
          ProgressRecordSubmission.field_n = false;
          DelimitedTextField.field_q = -1;
          return;
        }
        field_s = -106;
        ProgressRecordSubmission.field_n = false;
        DelimitedTextField.field_q = -1;
    }

    final static void writeSavedDataAvailabilityQuery(int param0, int param1) {
        CipherPacketBuffer var2 = OutgoingGamePacketState.field_c;
        var2.writeCipheredByte((byte) -87, param1);
        var2.writeByte(param0, 25564);
        var2.writeByte(2, 25564);
    }

    MineEditorShortcut(MineEditorAction param0, int param1, int param2) {
        try {
          this.field_u = param0;
          this.field_n = param0.getEditorActionLabel((byte) -115);
          this.field_q = param1;
          this.field_w = param2;
        } catch (RuntimeException runtimeException) {
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) runtimeException), "tc.<init>(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ')');
        }
    }

    static {
        field_v = new IntrusiveDeque();
        field_r = "This password contains your Player Name, and would be easy to guess";
        field_p = "An alternative to conventional mining. Using this you can push rocks into gaps or force ore out of boulders. Essential for the eccentric dwarf.";
    }
}
