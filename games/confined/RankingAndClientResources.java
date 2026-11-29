/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class RankingAndClientResources {
    static long field_a;
    static int field_c;
    static GzipDecompressor field_d;
    static boolean[] field_e;
    static double[] field_b;

    final static boolean decodeSpriteSheetFromArchive(int param0, int param1, ResourceArchive param2, byte param3) {
        byte[] var4 = null;
        RuntimeException var4_ref = null;
        ResourceArchive var5 = null;
        byte[] var6 = null;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var6 = param2.getFile((byte) -2, param1, param0);
          var4 = var6;
          if (var6 == null) {
            return false;
          }
          if (param3 != 119) {
            var5 = (ResourceArchive) null;
            RankingAndClientResources.decodeSpriteSheetFromArchive(68, 108, (ResourceArchive) null, (byte) -5);
          }
          TunnelMesh.decodeIndexedSpriteGroup(false, var6);
          return true;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4_ref = decompiledCaughtException;
          stackIn_10_0 = var4_ref;
          stackIn_10_1 = new StringBuilder().append("mc.A(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',').append(param3).append(')').toString());
        }
    }

    final static String getAccountServiceIdentifier(int param0) {
        if (ModalDialog.field_Q == ValidatedTextField.field_fb) {
          return GameMenuDialog.field_o;
        }
        if (ValidatedTextField.field_fb == RichTextWidget.field_S) {
          return MovingTunnelEntity.field_F;
        }
        if (!AccountFormAndClientSupport.field_a.isAvailabilityCheckComplete(param0 ^ 17221)) {
          return MovingTunnelEntity.field_F;
        }
        if (param0 == 16) {
          return AudioAndDisplayResourceSupport.field_c;
        }
        return (String) null;
    }

    public static void resetStaticState(byte param0) {
        if (param0 == 58) {
          field_b = null;
          field_d = null;
          field_e = null;
          return;
        }
        field_a = -117L;
        field_b = null;
        field_d = null;
        field_e = null;
    }

    static {
        field_e = new boolean[112];
        field_d = new GzipDecompressor();
        field_b = new double[]{16.0, -672.0, -16.0};
    }
}
