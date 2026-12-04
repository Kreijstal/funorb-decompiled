/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class QuickChatAndRotationSupport {
    static ArgbSprite field_a;
    static String field_d;
    static PacketBuffer field_b;
    static boolean field_c;

    final static void showQuickChatMenu(int param0, QuickChatMenu param1) {
        if (param1 == null) {
          return;
        }
        try {
          TextureOperator.field_n = param1;
          BirthDateChatEnableForm.field_L.field_M.clear(0);
          if (param0 >= -17) {
            QuickChatAndRotationSupport.buildFixedPointRotationMatrix(76, 115, true);
          }
          BirthDateChatEnableForm.field_L.addChildWidget(TextureOperator.field_n, 121);
          BufferedSocket.field_a = true;
        } catch (RuntimeException runtimeException) {
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) runtimeException), "hh.B(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    public static void clearStaticReferences(int param0) {
        field_b = null;
        if (param0 > -50) {
          field_b = (PacketBuffer) null;
          field_d = null;
          field_a = null;
          return;
        }
        field_d = null;
        field_a = null;
    }

    final static String readHuffmanCompressedText(byte param0, int param1, PacketBuffer param2) {
        int var3_int = 0;
        Exception var3 = null;
        RuntimeException var3_ref = null;
        byte[] var4 = null;
        String var5 = null;
        PacketBuffer var6 = null;
        String stackIn_5_0 = null;
        String stackIn_7_0 = null;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        Throwable decompiledCaughtException = null;
        try {
          try {
            if (param0 >= -63) {
              var6 = (PacketBuffer) null;
              QuickChatAndRotationSupport.readHuffmanCompressedText((byte) 33, -101, (PacketBuffer) null);
            }
            var3_int = param2.readSmart(-1317721944);
            if (var3_int > param1) {
              var3_int = param1;
            }
            var4 = new byte[var3_int];
            param2.position = param2.position + NumericDateInputWidget.field_M.decompress(25330, var4, var3_int, param2.position, 0, param2.payload);
            var5 = LobbyInitializationAndMath.decodeCp1252String(-125, var4, 0, var3_int);
            stackIn_5_0 = var5;
            return stackIn_5_0;
          } catch (java.lang.Exception decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var3 = (Exception) (Object) decompiledCaughtException;
            stackIn_7_0 = "Cabbage";
            return stackIn_7_0;
          }
        } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
          decompiledCaughtException = decompiledCaughtParameter1;
          var3_ref = (RuntimeException) (Object) decompiledCaughtException;
          stackIn_10_0 = var3_ref;
          stackIn_10_1 = new StringBuilder().append("hh.C(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(')').toString());
        }
    }

    final static int[] buildFixedPointRotationMatrix(int param0, int param1, boolean param2) {
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var3 = CampaignProgressUpdate.sampleFixedPointSine((byte) -28, param1);
        int var4 = CrossfadingMidiPcmStream.lookupFixedPointCosine((byte) -118, param1);
        int var5 = CampaignProgressUpdate.sampleFixedPointSine((byte) -28, param0);
        int var6 = CrossfadingMidiPcmStream.lookupFixedPointCosine((byte) -118, param0);
        if (!param2) {
          var7 = (int)((long)var5 * (long)var3 >> 16);
          var8 = (int)((long)var3 * (long)var6 >> 16);
          var9 = (int)((long)var4 * (long)var5 >> 16);
          var10 = (int)((long)var4 * (long)var6 >> 16);
          return new int[]{0, 0, 0, var6, 0, var5, var7, var4, -var8, -var9, var3, var10};
        }
        field_c = true;
        var7 = (int)((long)var5 * (long)var3 >> 16);
        var8 = (int)((long)var3 * (long)var6 >> 16);
        var9 = (int)((long)var4 * (long)var5 >> 16);
        var10 = (int)((long)var4 * (long)var6 >> 16);
        return new int[]{0, 0, 0, var6, 0, var5, var7, var4, -var8, -var9, var3, var10};
    }

    static {
        field_d = "Send private Quick Chat to <%0>";
    }
}
