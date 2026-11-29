/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ChatColorAndFrameSupport {
    static EmailSyntaxResult field_b;
    static String[][] field_g;
    static String field_e;
    static IndexedSprite field_c;
    static String[] field_a;
    static String field_d;
    static int field_f;

    final static int getChatMessageColor(int param0, LobbyChatMessage param1) {
        int var2_int = 0;
        int var3 = 0;
        int stackIn_17_0 = 0;
        RuntimeException stackIn_20_0 = null;
        StringBuilder stackIn_20_1 = null;
        String stackIn_21_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        int var2_intLifetime1;
        var3 = Chess.field_G;
        try {
          var2_int = AccountNameAvailabilityValidator.field_l;
          if (param1.field_k != 2) {
            if (4 != param1.field_k) {
              if (~NetworkGameClient.field_t == ~param1.field_m) {
                var2_intLifetime1 = TextFieldValidator.field_i[param1.field_k];
              } else {
                var2_intLifetime1 = LabeledWidgetContainer.field_P[param1.field_k];
              }
            } else {
              var2_intLifetime1 = LabeledWidgetContainer.field_P[param1.field_k];
            }
          } else {
            if (!param1.field_d) {
              if (param1.field_e == 0 &&
                param1.field_q == 0) {
                var2_intLifetime1 = TextFieldValidator.field_i[param1.field_k];
              } else {
                var2_intLifetime1 = LabeledWidgetContainer.field_P[param1.field_k];
              }
            } else {
              var2_intLifetime1 = AccountNameAvailabilityValidator.field_l;
            }
          }
          if (param0 != -1) {
            field_c = (IndexedSprite) null;
          }
          stackIn_17_0 = var2_intLifetime1;
          return stackIn_17_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_20_0 = var2;
          stackIn_20_1 = new StringBuilder().append("wh.A(").append(param0).append(',');
          if (param1 == null) {
            stackIn_21_2 = "null";
          } else {
            stackIn_21_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_20_0), ((StringBuilder) (Object) stackIn_20_1).append(stackIn_21_2).append(')').toString());
        }
    }

    final static RgbSprite[] createGradientNineSliceFrame(int param0, int param1, int param2, int param3, int param4, int param5) {
        RgbSprite var17 = null;
        int[] var19 = SoftwareRasterizer.field_d;
        int[] var18 = var19;
        int[] var16 = var18;
        int[] var6 = var16;
        int var7 = SoftwareRasterizer.field_h;
        int var8 = 7 % ((param0 + 10) / 58);
        int var9 = SoftwareRasterizer.field_c;
        RgbSprite var10 = new RgbSprite(param2, param1 - 2 * param2);
        var10.bindAsRenderTarget();
        SoftwareRasterizer.fillRectangleVerticalGradient(0, 0, param2, -(2 * param2) + param1, param3, param4);
        RgbSprite var11 = new RgbSprite(param2, param2);
        var11.bindAsRenderTarget();
        SoftwareRasterizer.fillRectangle(0, 0, param2, param2, param3);
        RgbSprite var12 = new RgbSprite(16, param2);
        var12.bindAsRenderTarget();
        SoftwareRasterizer.fillRectangle(0, 0, 16, param2, param3);
        RgbSprite var13 = new RgbSprite(param2, param2);
        var13.bindAsRenderTarget();
        SoftwareRasterizer.fillRectangle(0, 0, param2, param2, param4);
        RgbSprite var14 = new RgbSprite(16, param2);
        var14.bindAsRenderTarget();
        SoftwareRasterizer.fillRectangle(0, 0, 16, param2, param4);
        Object var15 = null;
        if (param5 > 0) {
          var17 = new RgbSprite(16, 16);
          var15 = var17;
          var17.bindAsRenderTarget();
          SoftwareRasterizer.fillRectangle(0, 0, 16, 16, param5);
        }
        SoftwareRasterizer.setRasterBuffer(var19, var7, var9);
        return new RgbSprite[]{var11, var12, var11, var10, (RgbSprite) (var15), var10, var13, var14, var13};
    }

    public static void clearStaticReferences(byte param0) {
        field_e = null;
        if (param0 == -46) {
          field_a = null;
          field_b = null;
          field_g = (String[][]) null;
          field_d = null;
          field_c = null;
          return;
        }
        field_b = (EmailSyntaxResult) null;
        field_a = null;
        field_b = null;
        field_g = (String[][]) null;
        field_d = null;
        field_c = null;
    }

    static {
        field_a = new String[]{null, "Or click", "Or click", "Or click", "Or click", "Or click", "Or click", "Or click"};
        field_e = "Email (Login):";
        field_g = new String[][]{new String[]{"60", "50", "40", "30", "20", "10", "5"}};
        field_d = "Unable to connect to the data server. Please check any firewall you are using.";
        field_f = 0;
        field_b = new EmailSyntaxResult();
    }
}
