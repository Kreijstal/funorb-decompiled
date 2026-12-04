/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class StartupArchiveState {
    static ResourceArchive field_a;
    static String[] field_b;

    final static EventEffect decodeCreatureStatOrHealthEffect(PacketBuffer param0, int param1) {
        CreatureRef var2 = null;
        RuntimeException var2_ref = null;
        int var3 = 0;
        int var4 = 0;
        ChangeCreatureStatOrHealthEffect stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var2 = CreatureReferenceAndRemovalState.readPackedCreatureReference(param0, (byte) 115);
          var3 = param0.readByte(true);
          var4 = param0.readSignedShort((byte) -85);
          if (param1 != 95) {
            field_a = (ResourceArchive) null;
          }
          stackIn_3_0 = new ChangeCreatureStatOrHealthEffect(var2, var3, var4);
          return (EventEffect) ((Object) stackIn_3_0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          stackIn_6_0 = var2_ref;
          stackIn_6_1 = new StringBuilder().append("db.A(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param1).append(')').toString());
        }
    }

    final static void restoreRasterState(int param0) {
        SavedRasterState var1 = (SavedRasterState) (TextureSampleOperator.field_o.removeLast((byte) -124));
        if (var1 == null) {
          throw new IllegalStateException();
        }
        SoftwareRasterizer.setTarget(var1.field_o, var1.field_f, var1.field_n);
        SoftwareRasterizer.setClip(var1.field_l, var1.field_j, var1.field_k, var1.field_h);
        if (param0 > 60) {
          var1.field_o = null;
          CreatureEvent.field_m.addLast(var1, true);
          return;
        }
        StartupArchiveState.restoreRasterState(-65);
        var1.field_o = null;
        CreatureEvent.field_m.addLast(var1, true);
    }

    public static void releaseStatics(int param0) {
        if (param0 != 0) {
          field_b = (String[]) null;
          field_a = null;
          field_b = null;
          return;
        }
        field_a = null;
        field_b = null;
    }

    final static boolean containsTextOrItsReverseIgnoringUnderscores(String param0, String param1, boolean param2) {
        String var3 = null;
        String var4 = null;
        boolean stackIn_7_0 = false;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3_ref = null;
        try {
          param0 = BoardChange.replaceCharacter((byte) 75, param0, '_', "");
          var3 = ArchiveNetworkClient.reverseString(param0, (byte) 106);
          if (param2) {
            var4 = (String) null;
            StartupArchiveState.containsTextOrItsReverseIgnoringUnderscores((String) null, (String) null, false);
          }
          stackIn_7_0 = (param1.indexOf(param0) != -1) || (param1.indexOf(var3) != -1);
          return stackIn_7_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_10_0 = var3_ref;
          stackIn_10_1 = new StringBuilder().append("db.B(");
          if (param0 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          stackIn_13_1 = ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',');
          if (param1 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',').append(param2).append(')').toString());
        }
    }

    static {
        field_b = new String[16];
    }
}
