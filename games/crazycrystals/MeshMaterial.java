/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MeshMaterial {
    static String field_c;
    static String field_a;
    int field_b;

    static int bitwiseOr(int param0, int param1) {
        return param0 | param1;
    }

    public static void clearStaticReferences(int param0) {
        if (param0 != -2) {
          MeshMaterial.initializeAccountDialogHost(102);
          field_c = null;
          field_a = null;
          return;
        }
        field_c = null;
        field_a = null;
    }

    final static void initializeAccountDialogHost(int param0) {
        ReflectionCheckRequest.field_j = FirstCrystalTallyStep.getDefaultAccountWidgetStyle(-9918);
        if (param0 == -3121) {
          LastCrystalBonus.field_g = new ModalDialogHost();
          LoginPanel.openLoginForm(param0 ^ 3095, true, true);
          return;
        }
        PacketBuffer var2 = (PacketBuffer) null;
        MeshMaterial.readBooleanByte((PacketBuffer) null, -93);
        LastCrystalBonus.field_g = new ModalDialogHost();
        LoginPanel.openLoginForm(param0 ^ 3095, true, true);
    }

    final static int divideRoundingDown(int param0, int param1, int param2) {
        int var3 = 0;
        int var3Lifetime1;
        if (param1 >= 23) {
          var3 = param2 >>> 31;
          return -var3 + (param2 + var3) / param0;
        }
        PacketBuffer var4 = (PacketBuffer) null;
        MeshMaterial.readBooleanByte((PacketBuffer) null, 46);
        var3Lifetime1 = param2 >>> 31;
        return -var3Lifetime1 + (param2 + var3Lifetime1) / param0;
    }

    final static boolean readBooleanByte(PacketBuffer param0, int param1) {
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int stackIn_3_0 = 0;
        int stackIn_4_0 = 0;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var2_int = param0.readUnsignedByte(255);
          stackIn_3_0 = (param1 != ~var2_int) ? 0 : 1;
          var3 = stackIn_3_0;
          stackIn_4_0 = var3;
          return stackIn_4_0 != 0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_7_0 = var2;
          stackIn_7_1 = new StringBuilder().append("hm.C(");
          if (param0 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',').append(param1).append(')').toString());
        }
    }

    static {
        field_a = "Click on the spider to find out about it. Many hints are hidden this way.";
    }
}
