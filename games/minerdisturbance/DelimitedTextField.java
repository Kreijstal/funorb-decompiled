/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class DelimitedTextField extends IntrusiveNode {
    static String[][] field_u;
    static int field_r;
    static String field_s;
    static int field_p;
    static String field_v;
    static String field_o;
    static int field_t;
    String field_n;
    static int field_q;

    final static ClientException wrapClientException(Throwable param0, String param1) {
        ClientException var2 = null;
        if (!(param0 instanceof ClientException)) {
          var2 = new ClientException(param0, param1);
        } else {
          var2 = (ClientException) ((Object) param0);
          var2.field_a = var2.field_a + ' ' + param1;
        }
        return var2;
    }

    public static void resetStaticState(byte param0) {
        if (param0 > -23) {
          field_r = 91;
        }
        field_s = null;
        field_v = null;
        field_o = null;
        field_u = (String[][]) null;
    }

    DelimitedTextField(String param0) {
        try {
          this.field_n = param0;
        } catch (RuntimeException runtimeException) {
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) runtimeException), "lj.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    final static SoftwareMesh decodePackedMesh(CipherPacketBuffer param0, byte param1) {
        int var7 = 0;
        SoftwareMesh stackIn_25_0 = null;
        RuntimeException stackIn_28_0 = null;
        StringBuilder stackIn_28_1 = null;
        String stackIn_29_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        SoftwareMesh var5 = null;
        int var6 = 0;
        int var8 = 0;
        CipherPacketBuffer var9 = null;
        var8 = MinerDisturbance.field_ab;
        try {
          var2_int = param0.readBits((byte) -70, 8);
          if (var2_int > 0) {
            throw new IllegalStateException("" + var2_int);
          }
          if (param1 != -62) {
            var9 = (CipherPacketBuffer) null;
            DelimitedTextField.decodePackedMesh((CipherPacketBuffer) null, (byte) 35);
          }
          var3 = MineDepthProfile.readBooleanBit(param0, (byte) 100) ? 1 : 0;
          var4 = MineDepthProfile.readBooleanBit(param0, (byte) 100) ? 1 : 0;
          var5 = new SoftwareMesh();
          var5.field_y = (short)param0.readBits((byte) -71, 16);
          var5.field_n = MusicPatchPcmStream.readPackedShortArray(param0, 16, -125, var5.field_n);
          var5.field_M = MusicPatchPcmStream.readPackedShortArray(param0, 16, -87, var5.field_M);
          var5.field_Q = MusicPatchPcmStream.readPackedShortArray(param0, 16, -126, var5.field_Q);
          var5.field_I = (short)param0.readBits((byte) -81, 16);
          var5.field_e = MusicPatchPcmStream.readPackedShortArray(param0, 16, -95, var5.field_e);
          var5.field_O = MusicPatchPcmStream.readPackedShortArray(param0, 16, -74, var5.field_O);
          var5.field_F = MusicPatchPcmStream.readPackedShortArray(param0, 16, -78, var5.field_F);
          if (var3 != 0) {
            var5.field_g = (short)param0.readBits((byte) -105, 16);
            var5.field_C = MusicPatchPcmStream.readPackedShortArray(param0, 16, -100, var5.field_C);
            var5.field_q = MusicPatchPcmStream.readPackedShortArray(param0, 16, -83, var5.field_q);
            var5.field_B = MusicPatchPcmStream.readPackedShortArray(param0, 16, -128, var5.field_B);
            var5.field_f = MusicPatchPcmStream.readPackedShortArray(param0, 16, -57, var5.field_f);
            var5.field_w = MusicPatchPcmStream.readPackedShortArray(param0, 16, -118, var5.field_w);
            var5.field_d = MusicPatchPcmStream.readPackedShortArray(param0, 16, -55, var5.field_d);
          }
          if (var4 != 0) {
            param0.readBits((byte) -67, 16);
            var5.field_s = MusicPatchPcmStream.readPackedShortArray(param0, 16, -66, var5.field_s);
            var5.field_u = MusicPatchPcmStream.readPackedShortArray(param0, 16, -62, var5.field_u);
            var5.field_i = MusicPatchPcmStream.readPackedShortArray(param0, 16, -84, var5.field_i);
            var5.field_a = MusicPatchPcmStream.readPackedShortArray(param0, 16, -70, var5.field_a);
            var5.field_P = MusicPatchPcmStream.readPackedShortArray(param0, 16, -69, var5.field_P);
          }
          if (MineDepthProfile.readBooleanBit(param0, (byte) 100)) {
            var5.field_G = MusicPatchPcmStream.readPackedShortArray(param0, 16, -70, var5.field_G);
          }
          if (MineDepthProfile.readBooleanBit(param0, (byte) 100)) {
            var5.field_x = OutgoingGamePacketState.readPackedByteArray(var5.field_x, param0, 16, -110);
            var6 = 0;
            for (var7 = 0; var7 < var5.field_x.length; var7++) {
              if (var6 < (var5.field_x[var7] & 255)) {
                var6 = 255 & var5.field_x[var7];
              }
            }
            if (var6 != 0) {
              var5.field_E = (byte)(var6 + 1);
            } else {
              var5.field_x = null;
            }
          }
          stackIn_25_0 = var5;
          return stackIn_25_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_28_0 = var2;
          stackIn_28_1 = new StringBuilder().append("lj.A(");
          if (param0 == null) {
            stackIn_29_2 = "null";
          } else {
            stackIn_29_2 = "{...}";
          }
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) stackIn_28_0), ((StringBuilder) (Object) stackIn_28_1).append(stackIn_29_2).append(',').append(param1).append(')').toString());
        }
    }

    static {
        field_s = "Some Miner";
        field_u = new String[][]{new String[]{"Effluvium: Effluvium is worth 750 points. You'll often find it surrounded by toxic, flammable gas."}};
        field_o = "Log in";
        field_v = "Dynamite: Explosives. Does not work underwater";
        field_q = -1;
    }
}
