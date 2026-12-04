/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class RatedGameAndSuddenDeathLabels {
    static Sprite[] field_c;
    static String field_d;
    static String field_b;
    static int[] field_a;

    public static void releaseStatics(int param0) {
        field_b = null;
        field_c = null;
        field_a = null;
        field_d = null;
        if (param0 < 44) {
          field_b = (String) null;
        }
    }

    final static void sendFridgeCreatureMove(int param0, FridgeCreature param1, int param2) {
        int var3_int = 0;
        if (AttackUpAllAnimation.isAccountBackActionPending(-29919)) {
          return;
        }
        try {
          StandardContentDialog.field_fb.writeCipheredByte(91, (byte) 104);
          StandardContentDialog.field_fb.position = StandardContentDialog.field_fb.position + 2;
          var3_int = StandardContentDialog.field_fb.position;
          StandardContentDialog.field_fb.writeByte(param0, 0);
          IndentedTextBuilder.writeGameOptionEntry(param1.field_g, StandardContentDialog.field_fb, (byte) -81);
          int var4 = 21 / ((param2 - 3) / 60);
          StandardContentDialog.field_fb.writeLengthShort((byte) -88, StandardContentDialog.field_fb.position - var3_int);
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "tw.C(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ')');
        }
    }

    final static ActiveSoundEffect registerSoundEffectStream(PcmSampleStream param0, byte param1) {
        ActiveSoundEffect var2 = null;
        RuntimeException var2_ref = null;
        ActiveSoundEffect stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var2 = new ActiveSoundEffect(param0, param0);
          if (param1 != -36) {
            field_d = (String) null;
          }
          SocketConnector.field_d.addLast(var2, true);
          FridgeInterface.field_a.addChildStream(param0);
          stackIn_3_0 = var2;
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          stackIn_6_0 = var2_ref;
          stackIn_6_1 = new StringBuilder().append("tw.B(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param1).append(')').toString());
        }
    }

    static {
        field_d = "Rated game";
        field_b = "Sudden Death";
        field_a = new int[8192];
    }
}
