/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class TileDropGraphBuilder {
    static PacketBuffer field_a;
    static String field_b;
    static String field_c;

    public static void clearStaticReferences(int param0) {
        field_a = null;
        field_c = null;
        field_b = null;
        if (param0 != -1) {
          field_b = (String) null;
        }
    }

    final static IntrusiveDeque buildTileFallConstraintGraph(char[][] param0, int param1, TileDropComponent param2) {
        int var7 = 0;
        int var10 = 0;
        TileDropComponent stackIn_12_0 = null;
        IntrusiveDeque stackIn_20_0 = null;
        RuntimeException stackIn_23_0 = null;
        StringBuilder stackIn_23_1 = null;
        String stackIn_24_2 = null;
        StringBuilder stackIn_26_1 = null;
        String stackIn_27_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3 = null;
        int var4 = 0;
        int var5 = 0;
        TileDropComponent[] var6 = null;
        int var8 = 0;
        TileDropComponent var9 = null;
        TileDropComponent var11 = null;
        int var12 = 0;
        IntrusiveDeque var13 = null;
        TileDropComponent var14 = null;
        var12 = Lexicominos.field_L ? 1 : 0;
        try {
          var13 = new IntrusiveDeque();
          var13.addLast(param1 ^ 118, param2);
          var4 = param0.length;
          var5 = param0[param1].length;
          var6 = new TileDropComponent[var4];
          for (var7 = 0; var7 < var5; var7++) {
            var8 = -1;
            var9 = param2;
            for (var10 = 0; var4 > var10; var10++) {
              if (param0[var10][var7] != 0) {
                var14 = var6[var10];
                var11 = var14;
                if (var10 > 0 &&
                  var6[var10 - 1] != null) {
                  if (var14 != null) {
                    stackIn_12_0 = var14.mergeTileComponents(param1 ^ 23446, var6[-1 + var10]);
                  } else {
                    stackIn_12_0 = var6[-1 + var10];
                  }
                  var11 = stackIn_12_0;
                }
                if (var11 == null) {
                  var11 = new TileDropComponent();
                  var13.addLast(111, var11);
                }
                var11.addTileAndFallConstraint(var9, var7, -1009900016, var10, var10 - var8 - 1);
                var9 = var11;
                var6[var10] = var11;
                var8 = var10;
              } else {
                var6[var10] = null;
              }
            }
          }
          stackIn_20_0 = var13;
          return stackIn_20_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_23_0 = var3;
          stackIn_23_1 = new StringBuilder().append("of.A(");
          if (param0 == null) {
            stackIn_24_2 = "null";
          } else {
            stackIn_24_2 = "{...}";
          }
          stackIn_26_1 = ((StringBuilder) (Object) stackIn_23_1).append(stackIn_24_2).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_27_2 = "null";
          } else {
            stackIn_27_2 = "{...}";
          }
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) stackIn_23_0), ((StringBuilder) (Object) stackIn_26_1).append(stackIn_27_2).append(')').toString());
        }
    }

    static {
        field_a = new PacketBuffer(256);
        field_c = null;
        field_b = "Secret achievement";
    }
}
