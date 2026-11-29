/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class ChatMessage {
    private long field_r;
    private String field_n;
    int field_a;
    static int[] field_f;
    private boolean field_d;
    int field_i;
    String field_m;
    static java.util.zip.CRC32 field_q;
    int field_p;
    int[] field_k;
    private int field_c;
    static double[] field_b;
    static boolean field_g;
    static double[] field_e;
    private static long field_j;
    static double[] field_h;
    static PcmStreamMixer field_o;
    static double[] field_l;
    static String field_s;

    final static int wrapBalancedText(int param0, BitmapFont param1, String[] param2, byte param3, String param4) {
        int var9 = 0;
        int incrementValue$1 = 0;
        int incrementValue$2 = 0;
        int incrementValue$0 = 0;
        int stackIn_5_0 = 0;
        int stackIn_28_0 = 0;
        RuntimeException stackIn_31_0 = null;
        StringBuilder stackIn_31_1 = null;
        String stackIn_32_2 = null;
        StringBuilder stackIn_34_1 = null;
        String stackIn_35_2 = null;
        StringBuilder stackIn_37_1 = null;
        String stackIn_38_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var5_int = 0;
        RuntimeException var5 = null;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var10 = 0;
        String var11 = null;
        int var12 = 0;
        int var13 = 0;
        int var6Lifetime1;
        var13 = stellarshard.field_B;
        try {
          var5_int = param1.stringWidth(param4);
          if (param0 >= var5_int &&
            -1 == param4.indexOf("<br>")) {
            param2[0] = param4;
            stackIn_5_0 = 1;
            return stackIn_5_0;
          }
          var6 = (param0 + var5_int - 1) / param0;
          param0 = var5_int / var6;
          var6Lifetime1 = 0;
          var7 = 0;
          var8 = param4.length();
          if (param3 >= -127) {
            field_j = -93L;
          }
          for (var9 = 0; var9 < var8; var9++) {
            var10 = param4.charAt(var9);
            if (var10 == 32 ||
              var10 == 45) {
              var11 = param4.substring(var7, 1 + var9).trim();
              var12 = param1.stringWidth(var11);
              if (param0 <= var12) {
                var7 = var9 + 1;
                incrementValue$1 = var6Lifetime1;
                var6Lifetime1++;
                param2[incrementValue$1] = var11;
              }
            }
            if (var10 == 62 &&
              param4.regionMatches(-3 + var9, "<br>", 0, 4)) {
              incrementValue$2 = var6Lifetime1;
              var6Lifetime1++;
              param2[incrementValue$2] = param4.substring(var7, var9 - 3).trim();
              var7 = 1 + var9;
            }
          }
          if (var7 < var8) {
            incrementValue$0 = var6Lifetime1;
            var6Lifetime1++;
            param2[incrementValue$0] = param4.substring(var7, var8).trim();
          }
          stackIn_28_0 = var6Lifetime1;
          return stackIn_28_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_31_0 = var5;
          stackIn_31_1 = new StringBuilder().append("nj.B(").append(param0).append(',');
          if (param1 == null) {
            stackIn_32_2 = "null";
          } else {
            stackIn_32_2 = "{...}";
          }
          stackIn_34_1 = ((StringBuilder) (Object) stackIn_31_1).append(stackIn_32_2).append(',');
          if (param2 == null) {
            stackIn_35_2 = "null";
          } else {
            stackIn_35_2 = "{...}";
          }
          stackIn_37_1 = ((StringBuilder) (Object) stackIn_34_1).append(stackIn_35_2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_38_2 = "null";
          } else {
            stackIn_38_2 = "{...}";
          }
          throw SavedRasterState.wrapClientException((Throwable) ((Object) stackIn_31_0), ((StringBuilder) (Object) stackIn_37_1).append(stackIn_38_2).append(')').toString());
        }
    }

    final int getChatRetentionPriority(byte param0) {
        int var2;
        if (!this.field_d && (this.field_p != 2 ||
          this.field_c <= 0)) {
          if (~field_j == ~this.field_r) {
            return 1;
          }
          if (ClientRecordNode.field_r == 2 &&
            AchievementRecorder.hasSecondaryContactByName((byte) -19, this.field_n)) {
            return 1;
          }
          var2 = 53 % ((44 - param0) / 41);
          return 0;
        }
        return 2;
    }

    public static void clearChatSupportReferences(int param0) {
        field_h = null;
        field_f = null;
        field_s = null;
        field_q = null;
        field_l = null;
        field_o = null;
        field_b = null;
        if (param0 >= -6) {
          String var2 = (String) null;
          ChatMessage.wrapBalancedText(115, (BitmapFont) null, (String[]) null, (byte) -113, (String) null);
        }
        field_e = null;
    }

    ChatMessage(boolean param0) {
        this.field_c = CipheredBitPacketBuffer.field_t;
        this.field_a = Bzip2State.field_y;
        if (param0) {
          this.field_k = NanoFrameTimer.field_k;
        } else {
          this.field_k = null;
        }
        this.field_r = StartupFrameResources.field_d;
        this.field_m = IntrusiveDequeCursor.field_b;
        this.field_i = PasswordFieldRenderer.field_w;
        this.field_p = ValidationStatusIcon.field_J;
        this.field_d = HighscoreResponseHandler.field_d;
        this.field_n = FullscreenFrameFactory.field_d;
    }

    static {
        int var0 = 0;
        int var1 = 0;
        field_q = new java.util.zip.CRC32();
        field_b = new double[]{1.0, 0.7, 0.5, 0.3, 0.0, 0.7, 0.7, 0.35, 0.0, 0.0, 0.5, 0.35, 0.25, 0.15, 0.0, 0.3, 0.0, 0.15, 0.3, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0};
        field_e = new double[25];
        field_h = new double[25];
        field_l = new double[25];
        field_g = true;
        for (var0 = 0; var0 < 5; var0++) {
          for (var1 = 0; 5 > var1; var1++) {
            field_e[var0 + var1 * 5] = field_b[5 * var1 - var0 + 4];
            field_l[var1 * 5 + var0] = field_b[20 - (5 * var1 - var0)];
            field_h[var0 + var1 * 5] = field_b[-var0 + 4 + (4 - var1) * 5];
          }
        }
        field_s = "As you are under 13, we won't save your email address on our systems. Your email address will still be used to log in, but you won't recieve any emails from Jagex. For more information, please check the relevant parts of our <%0><hotspot=0>Terms and Conditions</hotspot><%1> and <%0><hotspot=1>Privacy Policy</hotspot><%1>.";
    }
}
