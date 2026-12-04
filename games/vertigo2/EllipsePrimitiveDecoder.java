/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class EllipsePrimitiveDecoder {
    static String field_b;
    static String field_a;

    public static void clearStaticReferences(boolean param0) {
        field_a = null;
        field_b = null;
        if (!param0) {
          field_b = (String) null;
        }
    }

    final static EllipseTexturePrimitive decodeEllipsePrimitive(byte param0, PacketBuffer param1) {
        RuntimeException var2 = null;
        EllipseTexturePrimitive stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 <= 80) {
            field_b = (String) null;
          }
          stackIn_3_0 = new EllipseTexturePrimitive(param1.readSignedShort(2), param1.readSignedShort(2), param1.readSignedShort(2), param1.readSignedShort(2), param1.readUnsignedMedium(0), param1.readUnsignedMedium(0), param1.readUnsignedByte(-11));
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_6_0 = var2;
          stackIn_6_1 = new StringBuilder().append("rb.A(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    static {
        field_b = "You are offering to draw.";
        field_a = "Achievements";
    }
}
