/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LineTexturePrimitive extends TextureDrawingPrimitive {
    private int field_j;
    private int field_q;
    static String[] field_l;
    private int field_k;
    static LobbyRosterAndAchievementLabels field_m;
    private int field_o;
    static String field_i;
    static String field_n;
    static BirthDateValidationStatus field_r;
    static java.applet.Applet field_h;
    static String field_p;

    final static boolean hasInvalidPasswordLength(String param0, byte param1) {
        RuntimeException var2 = null;
        String var3 = null;
        RuntimeException stackIn_12_0 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != null &&
            param0.length() >= DirectByteStorage.field_h) {
            if (param0.length() > ProgressDialog.field_Y) {
              return true;
            }
            if (param1 != -113) {
              var3 = (String) null;
              LineTexturePrimitive.hasInvalidPasswordLength((String) null, (byte) 14);
            }
            return false;
          }
          return true;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_12_0 = var2;
          stackIn_12_1 = new StringBuilder().append("nh.C(");
          if (param0 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_12_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',').append(param1).append(')').toString());
        }
    }

    LineTexturePrimitive(int param0, int param1, int param2, int param3, int param4, int param5) {
        super(-1, param4, param5);
        this.field_q = param2;
        this.field_j = param0;
        this.field_o = param3;
        this.field_k = param1;
    }

    public static void clearStaticReferences(boolean param0) {
        field_h = null;
        field_m = null;
        field_i = null;
        field_n = null;
        field_l = null;
        if (!param0) {
          field_r = null;
          field_p = null;
          return;
        }
        field_n = (String) null;
        field_r = null;
        field_p = null;
    }

    final void drawScaledFillAndOutline(int param0, byte param1, int param2) {
        if (param1 < 26) {
          field_i = (String) null;
        }
    }

    final void drawScaledFill(int param0, byte param1, int param2) {
        if (param1 >= -31) {
          this.field_k = 41;
        }
    }

    final void drawScaledOutline(int param0, int param1, int param2) {
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        if (param2 == 45) {
          var4 = param1 * this.field_j >> 12;
          var5 = this.field_q * param1 >> 12;
          var6 = param0 * this.field_k >> 12;
          var7 = param0 * this.field_o >> 12;
          FixedPointTrigAndRasterSupport.drawClippedRasterLine(var7, var5, (byte) -4, var6, this.field_a, var4);
          return;
        }
    }

    static {
        field_l = new String[]{"Jan", "Feb", "Mar", "Apr", "May", "Jun", "Jul", "Aug", "Sep", "Oct", "Nov", "Dec"};
        field_m = new LobbyRosterAndAchievementLabels();
        field_i = "2 players compete to paint as much of the map as possible in their own colour - either purple or blue. In this mode you can only pick up your own colour of paint and any paint you pick up is immediately replaced. Also note that you can't paint the blocks that the paint pots are on. When the time limit is reached, the player with the most blocks of their colour is victorious.";
        field_n = "<%0> is already on your friend list.";
        field_r = new BirthDateValidationStatus();
        field_p = "Unpacking graphics";
    }
}
