/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class NineSliceSprite {
    private Sprite[] field_d;
    static boolean field_b;
    static int field_c;
    static String field_a;

    final static TextureOperation decodeTextureOperation(int param0, PacketBuffer param1) {
        int var5 = 0;
        int var2_int = 0;
        RuntimeException var2 = null;
        TextureOperation var3 = null;
        int var4 = 0;
        int var6 = 0;
        int var7 = 0;
        TextureOperation stackIn_3_0 = null;
        TextureOperation stackIn_8_0 = null;
        RuntimeException stackIn_11_0 = null;
        StringBuilder stackIn_11_1 = null;
        String stackIn_12_2 = null;
        RuntimeException decompiledCaughtException = null;
        var7 = Torquing.field_u;
        try {
          param1.readUnsignedByte((byte) -101);
          var2_int = param1.readUnsignedByte((byte) -101);
          var3 = AchievementUnlockEvent.createTextureOperation(var2_int, 37);
          var3.field_k = param1.readUnsignedByte((byte) -101);
          var4 = param1.readUnsignedByte((byte) -101);
          if (param0 >= -46) {
            stackIn_3_0 = (TextureOperation) null;
            return stackIn_3_0;
          }
          for (var5 = 0; var4 > var5; var5++) {
            var6 = param1.readUnsignedByte((byte) -101);
            var3.decodeParameter(param1, 35, var6);
          }
          var3.postDecode((byte) 125);
          stackIn_8_0 = var3;
          return stackIn_8_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_11_0 = var2;
          stackIn_11_1 = new StringBuilder().append("fn.B(").append(param0).append(',');
          if (param1 == null) {
            stackIn_12_2 = "null";
          } else {
            stackIn_12_2 = "{...}";
          }
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) stackIn_11_0), ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(')').toString());
        }
    }

    NineSliceSprite(Sprite[] param0) {
        try {
          this.field_d = param0;
        } catch (RuntimeException runtimeException) {
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) runtimeException), "fn.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    public static void clearSoundLoadingLabel(boolean param0) {
        field_a = null;
        if (param0) {
          PacketBuffer var2 = (PacketBuffer) null;
          NineSliceSprite.decodeTextureOperation(15, (PacketBuffer) null);
        }
    }

    final void draw(int param0, int param1, int param2, byte param3, int param4) {
        int var6 = 84 / ((param3 + 59) / 54);
        NineSliceSpriteSupport.drawNineSliceSprites(param0, param1, (byte) 71, param4, param2, this.field_d);
    }

    static {
        field_b = false;
        field_a = "Waiting for sound effects";
    }
}
