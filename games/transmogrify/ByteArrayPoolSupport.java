/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ByteArrayPoolSupport {
    final static SoundPlaybackNode a(byte param0, PcmSample param1) {
        RuntimeException var2 = null;
        PcmSample var3 = null;
        SoundPlaybackNode stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 <= 77) {
            var3 = (PcmSample) null;
            ByteArrayPoolSupport.a((byte) -63, (PcmSample) null);
          }
          stackIn_3_0 = ic.registerSoundEffectPlayback(PcmSampleStream.createForPlaybackRate(param1, 100, 96), 4);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_6_0 = var2;
          stackIn_6_1 = new StringBuilder().append("vk.A(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    final synchronized static byte[] acquireByteArray(int param0, int param1) {
        byte[][] fieldTemp$4 = null;
        int fieldTemp$5 = 0;
        int fieldTemp$6 = 0;
        int fieldTemp$7 = 0;
        int var3 = 0;
        int dupTemp$8 = 0;
        byte[][] arrayValue$9 = null;
        byte[] var2_ref_byte__;
        int var2;
        byte[] var3_ref_byte__;
        byte[] var4;
        byte[] var3_ref_byte__Lifetime1;
        if (param0 == 100 &&
          cc.field_a > 0) {
          fieldTemp$4 = SecondaryNodeDeque.field_a;
          fieldTemp$5 = cc.field_a - 1;
          cc.field_a = cc.field_a - 1;
          var2_ref_byte__ = fieldTemp$4[fieldTemp$5];
          SecondaryNodeDeque.field_a[cc.field_a] = null;
          return var2_ref_byte__;
        }
        var2 = 11 % ((param1 + 3) / 47);
        if (5000 == param0 &&
          th.field_a > 0) {
          fieldTemp$6 = th.field_a - 1;
          th.field_a = th.field_a - 1;
          var3_ref_byte__ = UpdateServerConnector.field_e[fieldTemp$6];
          UpdateServerConnector.field_e[th.field_a] = null;
          return var3_ref_byte__;
        }
        if (param0 == 30000 &&
          0 < MenuPageLayouts.field_f) {
          fieldTemp$7 = MenuPageLayouts.field_f - 1;
          MenuPageLayouts.field_f = MenuPageLayouts.field_f - 1;
          var3_ref_byte__Lifetime1 = CacheEntry.field_p[fieldTemp$7];
          CacheEntry.field_p[MenuPageLayouts.field_f] = null;
          return var3_ref_byte__Lifetime1;
        }
        if (null != lb.field_c) {
          for (var3 = 0; var3 < de.field_b.length; var3++) {
            if (param0 == de.field_b[var3] &&
              HuffmanDecoder.field_b[var3] > 0) {
              dupTemp$8 = HuffmanDecoder.field_b[var3] - 1;
              arrayValue$9 = lb.field_c[var3];
              HuffmanDecoder.field_b[var3] = dupTemp$8;
              var4 = arrayValue$9[dupTemp$8];
              lb.field_c[var3][HuffmanDecoder.field_b[var3]] = null;
              return var4;
            }
          }
        }
        return new byte[param0];
    }

    static {
    }
}
