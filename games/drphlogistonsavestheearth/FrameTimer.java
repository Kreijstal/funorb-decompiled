/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class FrameTimer {
    static String field_c;
    static String field_b;
    static IndexedSprite[] field_a;

    abstract long getDelayMillis(int param0);

    public static void clearStaticReferences(boolean param0) {
        field_b = null;
        if (!param0) {
          field_a = (IndexedSprite[]) null;
        }
        field_c = null;
        field_a = null;
    }

    abstract int advanceTicks(long param0, int param1);

    abstract void resetTiming(boolean param0);

    final static StartupMeshMaterial[] readStartupMeshMaterials(int param0, BitPacketBuffer param1) {
        int var5 = 0;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        StartupMeshMaterial[] var4 = null;
        StartupMeshMaterial var6_ref_ej = null;
        int var6 = 0;
        int var7 = 0;
        Object stackIn_3_0 = null;
        StartupMeshMaterial[] stackIn_6_0 = null;
        StartupMeshMaterial[] stackIn_14_0 = null;
        RuntimeException stackIn_17_0 = null;
        StringBuilder stackIn_17_1 = null;
        String stackIn_18_2 = null;
        RuntimeException decompiledCaughtException = null;
        var7 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        try {
          var2_int = param1.readBits(8, (byte) 48);
          if (var2_int > 0) {
            stackIn_3_0 = null;
            return (StartupMeshMaterial[]) (stackIn_3_0);
          }
          if (param0 < 13) {
            stackIn_6_0 = (StartupMeshMaterial[]) null;
            return stackIn_6_0;
          }
          var3 = param1.readBits(12, (byte) -123);
          var4 = new StartupMeshMaterial[var3];
          for (var5 = 0; var5 < var3; var5++) {
            if (!AppletNavigationSupport.readBooleanBit(param1, false)) {
              var6 = param1.readBits(PendingIndexedRequest.measureIntegerBitLength(109, var5 - 1), (byte) 53);
              var4[var5] = var4[var6];
            } else {
              var6_ref_ej = new StartupMeshMaterial();
              param1.readBits(24, (byte) 40);
              param1.readBits(24, (byte) 95);
              var6_ref_ej.field_d = param1.readBits(24, (byte) 114);
              param1.readBits(9, (byte) 62);
              param1.readBits(12, (byte) 42);
              param1.readBits(12, (byte) 75);
              param1.readBits(12, (byte) -115);
              var4[var5] = var6_ref_ej;
            }
          }
          stackIn_14_0 = var4;
          return stackIn_14_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_17_0 = var2;
          stackIn_17_1 = new StringBuilder().append("m.F(").append(param0).append(',');
          if (param1 == null) {
            stackIn_18_2 = "null";
          } else {
            stackIn_18_2 = "{...}";
          }
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) stackIn_17_0), ((StringBuilder) (Object) stackIn_17_1).append(stackIn_18_2).append(')').toString());
        }
    }

    final static QuickChatParameterType findQuickChatParameterType(int param0, byte param1) {
        int var3 = 0;
        int var4 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        QuickChatParameterType[] var5 = MidiPcmStream.listQuickChatParameterTypes((byte) -23);
        QuickChatParameterType[] var2 = var5;
        for (var3 = 0; var5.length > var3; var3++) {
          if (param0 == var5[var3].field_d) {
            return var5[var3];
          }
        }
        if (param1 == 46) {
          return null;
        }
        field_b = (String) null;
        return null;
    }

    final int waitAndCountTicks(long param0, int param1) {
        if (param1 != 1) {
          field_a = (IndexedSprite[]) null;
        }
        long var4 = this.getDelayMillis(param1 + 0);
        if (0L < var4) {
          CommonInterfaceResources.sleepMillis(var4, true);
        }
        return this.advanceTicks(param0, -110);
    }

    static {
        field_c = "Invalid Login or Password<br><br>For accounts created after the 24th of November 2010, please use your email address to log in.<br><br>Otherwise please log in with your username.";
        field_b = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789!#$%&'*+-/=?^_{}~";
    }
}
