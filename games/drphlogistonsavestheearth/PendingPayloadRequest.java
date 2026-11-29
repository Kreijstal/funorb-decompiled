/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class PendingPayloadRequest extends IntrusiveNode {
    static BitmapFont field_i;
    static BufferedRandomAccessFile field_h;
    static BufferedSocket field_j;

    public static void clearDeclaredStaticReferences(int param0) {
        if (param0 != 1) {
          field_j = (BufferedSocket) null;
        }
        field_h = null;
        field_j = null;
        field_i = null;
    }

    final static short[] readPackedShortArray(BitPacketBuffer param0, byte param1, int param2, short[] param3) {
        int var4_int = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        Object stackIn_3_0 = null;
        short[] stackIn_16_0 = null;
        RuntimeException stackIn_19_0 = null;
        StringBuilder stackIn_19_1 = null;
        String stackIn_20_2 = null;
        StringBuilder stackIn_22_1 = null;
        String stackIn_23_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var4 = null;
        var9 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        try {
          var4_int = param0.readBits(param2, (byte) 18);
          if (var4_int == 0) {
            stackIn_3_0 = null;
            return (short[]) (stackIn_3_0);
          }
          if (param3 == null ||
            var4_int != param3.length) {
            param3 = new short[var4_int];
          }
          var5 = -84 % ((-44 - param1) / 46);
          var6 = param0.readBits(4, (byte) -122);
          var7 = (short)param0.readBits(16, (byte) 90);
          if (var6 > 0) {
            for (var8 = 0; var4_int > var8; var8++) {
              param3[var8] = (short)(param0.readBits(var6, (byte) -107) + var7);
            }
          } else {
            for (var8 = 0; var8 < var4_int; var8++) {
              param3[var8] = (short)var7;
            }
          }
          stackIn_16_0 = (short[]) (param3);
          return stackIn_16_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_19_0 = var4;
          stackIn_19_1 = new StringBuilder().append("uj.C(");
          if (param0 == null) {
            stackIn_20_2 = "null";
          } else {
            stackIn_20_2 = "{...}";
          }
          stackIn_22_1 = ((StringBuilder) (Object) stackIn_19_1).append(stackIn_20_2).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_23_2 = "null";
          } else {
            stackIn_23_2 = "{...}";
          }
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) stackIn_19_0), ((StringBuilder) (Object) stackIn_22_1).append(stackIn_23_2).append(')').toString());
        }
    }

    final static int recordArchiveConnectionFailure(byte param0, int param1) {
        int var2;
        int var3;
        var3 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        GameplayHudResources.field_a = null;
        InteractiveWidget.field_C = 0;
        IterableNodeHashTable.field_e = null;
        var2 = LevelSession.field_ib;
        LevelSession.field_ib = EmailAvailabilityQuery.field_e;
        Cp1252TextSupport.field_a.field_c = Cp1252TextSupport.field_a.field_c + 1;
        EmailAvailabilityQuery.field_e = var2;
        if (param1 == 51) {
          Cp1252TextSupport.field_a.field_h = 2;
        } else {
          if (param1 != 50) {
            Cp1252TextSupport.field_a.field_h = 1;
          } else {
            Cp1252TextSupport.field_a.field_h = 5;
          }
        }
        if (Cp1252TextSupport.field_a.field_c >= 2 &&
          param1 == 51) {
          return 2;
        }
        if (Cp1252TextSupport.field_a.field_c >= 2 &&
          param1 == 50) {
          return 5;
        }
        if (Cp1252TextSupport.field_a.field_c >= 4) {
          return 1;
        }
        if (param0 != 85) {
          field_h = (BufferedRandomAccessFile) null;
        }
        return -1;
    }

    private PendingPayloadRequest() throws Throwable {
        throw new Error();
    }

    static {
    }
}
