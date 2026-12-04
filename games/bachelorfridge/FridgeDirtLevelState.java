/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class FridgeDirtLevelState extends LobbySpectateAndArchiveState {
    static int[] field_l;
    static int field_m;

    final static void sendFridgeConfiguration(byte param0, FridgeCreature param1, boolean param2, int param3, int[] param4) {
        int var7 = 0;
        int var8 = 0;
        int var9 = BachelorFridge.field_y;
        if (AttackUpAllAnimation.isAccountBackActionPending(-29919)) {
          return;
        }
        StandardContentDialog.field_fb.writeCipheredByte(88, (byte) 114);
        StandardContentDialog.field_fb.position = StandardContentDialog.field_fb.position + 2;
        int var5_int = StandardContentDialog.field_fb.position;
        IndentedTextBuilder.writeGameOptionEntry(param1.field_g, StandardContentDialog.field_fb, (byte) -119);
        StandardContentDialog.field_fb.writeByte(param2 ? 1 : 0, 0);
        StandardContentDialog.field_fb.writeByte(param3, 0);
        int[] var6 = param4;
        if (param0 != 42) {
          return;
        }
        try {
          for (var7 = 0; var6.length > var7; var7++) {
            var8 = var6[var7];
            StandardContentDialog.field_fb.writeByte(var8, 0);
          }
          StandardContentDialog.field_fb.writeLengthShort((byte) -88, StandardContentDialog.field_fb.position - var5_int);
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "ep.D(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + param3 + ',' + (param4 != null ? "{...}" : "null") + ')');
        }
    }

    final static void queueAccountUiAction(int param0, int param1) {
        TBomberEvent.field_r = param0;
        if (param1 != 8192) {
          FridgeDirtLevelState.writeSpectateLobbyGameRequest(true, 42, 63);
        }
    }

    public static void releaseStatics(int param0) {
        if (param0 != 1) {
          return;
        }
        field_l = null;
    }

    final static void writeSpectateLobbyGameRequest(boolean param0, int param1, int param2) {
        BitPacketBuffer var3 = StandardContentDialog.field_fb;
        var3.writeCipheredByte(param1, (byte) 107);
        var3.writeByte(3, 0);
        var3.writeByte(8, 0);
        if (!param0) {
          var3.writeShort(param2, -123);
          return;
        }
    }

    static {
        field_l = new int[8192];
        field_m = 0;
    }
}
