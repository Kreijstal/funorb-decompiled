/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ViewportControllerSupport {
    static int field_a;
    static ViewportSizingController field_b;

    final static DefaultTextWidgetRenderer getValidationStatusTextRenderer(int param0) {
        int var1 = 63 / ((-10 - param0) / 63);
        if (DualLinkNodeDeque.field_e != null) {
          return DualLinkNodeDeque.field_e;
        }
        DualLinkNodeDeque.field_e = new DefaultTextWidgetRenderer(GzipDecompressor.field_d, 20, 0, 0, 0, 11579568, -1, 0, 0, GzipDecompressor.field_d.field_s, -1, 2147483647, true);
        return DualLinkNodeDeque.field_e;
    }

    public static void clearStaticReferences(int param0) {
        if (param0 != 1567641170) {
          return;
        }
        field_b = null;
    }

    final static String getDisplayNameValidationMessage(byte param0, CharSequence param1, boolean param2) {
        String var3 = null;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        String stackIn_3_0 = null;
        String stackIn_9_0 = null;
        RuntimeException stackIn_14_0 = null;
        StringBuilder stackIn_14_1 = null;
        String stackIn_15_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3_ref = null;
        var6 = Bounce.field_N;
        try {
          var3 = InheritableRenderProperties.validateDisplayName(param2, param1, false);
          var4 = 68 / ((-7 - param0) / 57);
          if (var3 != null) {
            stackIn_3_0 = var3;
            return stackIn_3_0;
          }
          var5 = 0;
          while (true) {
            if (param1.length() <= var5) {
              return null;
            }
            if (DialogMessagePane.isAccountNameCharacter(2, param1.charAt(var5))) {
              var5++;
              continue;
            }
            break;
          }
          stackIn_9_0 = AccountErrorFactory.field_d;
          return stackIn_9_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_14_0 = var3_ref;
          stackIn_14_1 = new StringBuilder().append("vd.C(").append(param0).append(',');
          if (param1 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) stackIn_14_0), ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(',').append(param2).append(')').toString());
        }
    }

    final static void readPackedPlayerResult(byte param0, PacketBuffer param1) {
        int var2_int = 0;
        int var2_intLifetime1;
        int var2_intLifetime2;
        try {
          if (param0 <= 35) {
            field_a = 33;
          }
          DirectByteStorage.field_b = param1.readUnsignedShort(-1640531527) << 5;
          var2_int = param1.readUnsignedByte((byte) -104);
          MouseWheelInput.field_a = (7 & var2_int) << 18;
          DirectByteStorage.field_b = DirectByteStorage.field_b + (var2_int >> 3);
          MouseWheelInput.field_a = MouseWheelInput.field_a + (param1.readUnsignedShort(-1640531527) << 2);
          var2_intLifetime1 = param1.readUnsignedByte((byte) -119);
          TextLayout.field_b = (63 & var2_intLifetime1) << 15;
          MouseWheelInput.field_a = MouseWheelInput.field_a + (var2_intLifetime1 >> 6);
          TextLayout.field_b = TextLayout.field_b + (param1.readUnsignedByte((byte) -119) << 7);
          var2_intLifetime2 = param1.readUnsignedByte((byte) -119);
          EmailLoginCredentials.field_i = (1 & var2_intLifetime2) << 16;
          TextLayout.field_b = TextLayout.field_b + (var2_intLifetime2 >> 1);
          EmailLoginCredentials.field_i = EmailLoginCredentials.field_i + param1.readUnsignedShort(-1640531527);
        } catch (RuntimeException runtimeException) {
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) runtimeException), "vd.B(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_a = 6;
        field_b = null;
    }
}
