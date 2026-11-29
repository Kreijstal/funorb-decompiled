/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AchievementProgressRequest extends IntrusiveNode {
    boolean field_j;
    int[] field_p;
    int field_h;
    static int field_o;
    static QuickChatDynamicCommand field_g;
    static String field_n;
    static RgbSprite field_i;
    static FullscreenNoticeType field_l;
    static RgbSprite[] field_k;
    static boolean field_m;

    public static void resetStaticState(byte param0) {
        field_i = null;
        field_k = null;
        field_l = null;
        if (param0 == 112) {
          field_g = null;
          field_n = null;
          return;
        }
        field_o = 1;
        field_g = null;
        field_n = null;
    }

    final static void playIndexedUiSound(byte param0, int param1) {
        ReflectionCheckRequest.playSoundAtRate(CommonUiResources.field_c[param1], BufferedSocket.field_c[param1], false);
        if (param0 != 111) {
          field_k = (RgbSprite[]) null;
        }
    }

    AchievementProgressRequest() {
        this.field_j = false;
    }

    final static boolean isLocalPlayerName(boolean param0, String param1) {
        RuntimeException var2 = null;
        CharSequence var3 = null;
        boolean stackIn_3_0 = false;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (!param0) {
            AchievementProgressRequest.resetStaticState((byte) -48);
          }
          var3 = (CharSequence) ((Object) param1);
          stackIn_3_0 = ContactListEntry.field_fb.equals(LoginCredentials.normalizeAccountName((byte) 116, var3));
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_6_0 = var2;
          stackIn_6_1 = new StringBuilder().append("rc.B(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    static {
        field_g = new QuickChatDynamicCommand(10, 2, 2, 0);
        field_n = "Select pairs of tiles to reveal them. If they match, they are removed from the<nbsp>game.<br><br>Remember the tiles you've revealed and track them as they move to clear the<nbsp>board.<br><br>Don't waste time, but think before you click, because the number of mistakes you can make is<nbsp>limited.";
        field_i = new RgbSprite(270, 70);
        field_l = new FullscreenNoticeType();
    }
}
