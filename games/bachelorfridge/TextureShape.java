/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class TextureShape {
    int field_e;
    static AccountServiceResult field_d;
    int field_f;
    int field_a;
    static UiComponent field_b;
    static String field_c;

    abstract void drawStrokeOnly(int param0, int param1, int param2);

    abstract void drawFillAndStroke(byte param0, int param1, int param2);

    public static void clearTextureShapeSharedAssets(byte param0) {
        field_d = null;
        field_b = null;
        if (param0 <= -121) {
          field_c = null;
          return;
        }
        PacketBuffer var2 = (PacketBuffer) null;
        TextureShape.decodeChangeHealthAndStatusEffect(-98, (PacketBuffer) null);
        field_c = null;
    }

    final static EventEffect decodeChangeHealthAndStatusEffect(int param0, PacketBuffer param1) {
        CreatureRef var2 = null;
        RuntimeException var2_ref = null;
        int var3 = 0;
        int var4 = 0;
        ChangeHealthAndStatusEffect stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var2 = CreatureReferenceAndRemovalState.readPackedCreatureReference(param1, (byte) 96);
          var3 = param1.readSignedShort((byte) -85);
          if (param0 > -37) {
            TextureShape.clearTextureShapeSharedAssets((byte) 104);
          }
          var4 = param1.readByte(true);
          stackIn_3_0 = new ChangeHealthAndStatusEffect(var2, var3, var4);
          return (EventEffect) ((Object) stackIn_3_0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          stackIn_6_0 = var2_ref;
          stackIn_6_1 = new StringBuilder().append("vo.E(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    TextureShape(int param0, int param1, int param2) {
        this.field_e = param2;
        this.field_f = param1;
        this.field_a = param0;
    }

    abstract void drawFillOnly(int param0, int param1, int param2);

    static {
        field_c = "Please enter a year between <%0> and <%1>";
    }
}
