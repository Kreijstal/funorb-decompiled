/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class StrongCacheEntry extends CacheEntry {
    static RgbSprite[] field_z;
    static String field_x;
    static MusicTrack[] field_y;
    private Object field_A;

    StrongCacheEntry(Object param0, int param1) {
        super(param1);
        try {
          this.field_A = param0;
        } catch (RuntimeException runtimeException) {
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) runtimeException), "el.<init>(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final static void writeAccountFlagQuery(int param0, int param1) {
        BitPacketBuffer var2 = EditableTextField.field_U;
        var2.writeCipheredByte(param1, -60);
        if (param0 == 4) {
          var2.writeByte(1, (byte) -95);
          var2.writeByte(2, (byte) -56);
          return;
        }
        field_y = (MusicTrack[]) null;
        var2.writeByte(1, (byte) -95);
        var2.writeByte(2, (byte) -56);
    }

    public static void clearStaticReferences(byte param0) {
        int var1 = 86 / ((param0 - 49) / 47);
        field_z = null;
        field_y = null;
        field_x = null;
    }

    final boolean isSoftReference(int param0) {
        if (param0 > -87) {
          this.field_A = (Object) null;
          return false;
        }
        return false;
    }

    final Object getValue(int param0) {
        if (param0 != -10) {
          StrongCacheEntry.clearStaticReferences((byte) 45);
          return this.field_A;
        }
        return this.field_A;
    }

    final static void queueReturnToSignedOutLobby(int param0) {
        ChessBoardState.setAccountDialogAction(false, 4);
        int var1 = 73 % ((-38 - param0) / 61);
    }

    static {
        field_x = "You cannot chat to <%0> because <%0> is offline in your friend list.";
        field_y = new MusicTrack[7];
    }
}
