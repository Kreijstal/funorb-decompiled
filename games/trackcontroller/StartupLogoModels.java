/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class StartupLogoModels {
    static Model[] field_a;
    static OverlayAndLoadingStatus field_b;

    final static void writeQueuedValuePacket(GameStringTable param0, int param1, int param2) {
        BitPacketBuffer var3 = LevelView.field_C;
        var3.writeCipheredByte(param1, 7);
        if (param2 != 10) {
          return;
        }
        try {
          var3.writeByte(param0.field_l, (byte) -95);
          var3.writeShort(param0.field_k, (byte) -122);
        } catch (RuntimeException runtimeException) {
          throw LevelGrid.toClientException((Throwable) ((Object) runtimeException), "ef.B(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ')');
        }
    }

    public static void clearStaticReferences(int param0) {
        field_b = null;
        field_a = null;
        if (param0 != 27887) {
          field_a = (Model[]) null;
        }
    }

    static {
        field_b = new OverlayAndLoadingStatus();
    }
}
