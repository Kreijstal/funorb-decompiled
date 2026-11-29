/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class TintedButtonRenderer extends DefaultTextWidgetRenderer {
    private int field_y;
    private int field_B;
    static boolean field_C;
    static String[][] field_u;
    static int field_w;
    static String[][] field_x;
    private Sprite[] field_E;
    private int field_D;
    static ClientConnectionState field_s;
    static int field_t;
    static BitmapFont field_A;
    static RawPcmStream field_v;
    static String field_z;

    public final void paintWidget(int param0, int param1, UiWidget param2, int param3, boolean param4) {
        int stackIn_8_0 = 0;
        int stackIn_15_0 = 0;
        int stackIn_18_0 = 0;
        RuntimeException stackIn_22_0 = null;
        StringBuilder stackIn_22_1 = null;
        String stackIn_23_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var6_int = 0;
        RuntimeException var6 = null;
        int var7 = 0;
        int var8 = 0;
        try {
          if (param0 != 12088) {
            field_w = -30;
          }
          if (!param2.field_x) {
            stackIn_8_0 = (param2.isFocused(38)) ? 1 : 0;
          } else {
            stackIn_8_0 = 1;
          }
          var6_int = stackIn_8_0;
          if (param2 instanceof InteractiveWidget) {
            param4 = param4 & ((InteractiveWidget) (param2)).field_E;
          }
          if (!param4) {
            stackIn_15_0 = this.field_D;
          } else {
            if (var6_int != 0) {
              stackIn_15_0 = this.field_B;
            } else {
              stackIn_15_0 = this.field_y;
            }
          }
          var7 = stackIn_15_0;
          stackIn_18_0 = (param4) ? 16777215 : 7105644;
          var8 = stackIn_18_0;
          DisplaySupport.drawTintedHorizontalThreeSlice(param1 + param2.field_u, this.field_E, var7, false, param3 + param2.field_t + (param2.field_q - this.field_E[0].field_A >> 1), param2.field_v);
          this.field_k.drawParagraph(param2.field_s, param2.field_u + param1, param3 + param2.field_t - 2, param2.field_v, param2.field_q, var8, -1, 1, 1, this.field_k.field_I);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_22_0 = var6;
          stackIn_22_1 = new StringBuilder().append("wi.B(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_23_2 = "null";
          } else {
            stackIn_23_2 = "{...}";
          }
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) stackIn_22_0), ((StringBuilder) (Object) stackIn_22_1).append(stackIn_23_2).append(',').append(param3).append(',').append(param4).append(')').toString());
        }
    }

    public TintedButtonRenderer() {
        this(2188450, 2591221, 9543);
    }

    public static void clearStaticReferences(byte param0) {
        field_x = (String[][]) null;
        field_z = null;
        field_v = null;
        field_A = null;
        field_s = null;
        field_u = (String[][]) null;
        int var1 = 103 % ((90 - param0) / 36);
    }

    private TintedButtonRenderer(int param0, int param1, int param2) {
        this.field_D = param2;
        this.field_E = FullscreenNoticeType.field_a;
        this.field_k = Bzip2State.field_g;
        this.field_y = param0;
        this.field_B = param1;
    }

    static {
        field_u = new String[][]{new String[]{"You can't get through boulders using a pickaxe. You can destroy them with dynamite, charges and the rock blaster. Press <img=19> to drop explosives or <img=21> to fire the blaster."}};
        field_t = 2;
        field_x = new String[][]{new String[]{"The bubble next to Moin indicates how much longer he can go without fresh air. It will appear whenever he is in gas (without a gas mask) or stays underwater for too long. You can refill it by moving him back into fresh air."}};
        field_w = 0;
        field_z = "Ranking: Frozen Fodder";
        field_s = new ClientConnectionState();
    }
}
