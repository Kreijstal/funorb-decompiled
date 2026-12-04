/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MembershipOfferSupport {
    static PlatformTaskDispatcher field_a;
    static String field_d;
    static QuickChatParameterType field_c;
    static String field_b;

    public static void clearStaticReferences(int param0) {
        if (param0 != -18277) {
          field_c = (QuickChatParameterType) null;
        }
        field_c = null;
        field_d = null;
        field_b = null;
        field_a = null;
    }

    final static void configureMembershipOffers(int param0, java.applet.Applet param1, byte param2, int param3, String[] param4, int param5) {
        String var6 = null;
        int var8 = 0;
        RuntimeException stackIn_18_0 = null;
        StringBuilder stackIn_18_1 = null;
        String stackIn_19_2 = null;
        StringBuilder stackIn_21_1 = null;
        String stackIn_22_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var6_ref = null;
        int var7 = 0;
        int var7Lifetime1;
        var8 = CrazyCrystals.field_B;
        try {
          ScoreTallyStep.field_b = param1.getParameter("overxgames");
          if (ScoreTallyStep.field_b == null) {
            ScoreTallyStep.field_b = "0";
          }
          SaveResultsAndMembershipSupport.field_b = param1.getParameter("overxachievements");
          if (null == SaveResultsAndMembershipSupport.field_b) {
            SaveResultsAndMembershipSupport.field_b = "0";
          }
          var6 = param1.getParameter("currency");
          if (var6 != null &&
            StickyBall.isDecimalInteger((CharSequence) ((Object) var6), (byte) -98)) {
            IntHashTable.field_d = SpiderCountStep.parseDecimalInteger(100, (CharSequence) ((Object) var6));
          } else {
            IntHashTable.field_d = 2;
          }
          ScoreTallyStep.field_a = param3;
          UiWidget.field_n = param0;
          LoginCredentials.field_e = param5;
          NetworkArchiveRequest.field_v = new RgbSprite[param4.length];
          for (var7 = 0; var7 < param4.length; var7++) {
            NetworkArchiveRequest.field_v[var7] = new RgbSprite(317, 34);
          }
          var7Lifetime1 = 16 % ((param2 - 5) / 62);
          LevelMusicCatalog.field_c = param4;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6_ref = decompiledCaughtException;
          stackIn_18_0 = var6_ref;
          stackIn_18_1 = new StringBuilder().append("cc.B(").append(param0).append(',');
          if (param1 == null) {
            stackIn_19_2 = "null";
          } else {
            stackIn_19_2 = "{...}";
          }
          stackIn_21_1 = ((StringBuilder) (Object) stackIn_18_1).append(stackIn_19_2).append(',').append(param2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_22_2 = "null";
          } else {
            stackIn_22_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_18_0), ((StringBuilder) (Object) stackIn_21_1).append(stackIn_22_2).append(',').append(param5).append(')').toString());
        }
    }

    static {
        field_d = "As you are under 13, we won't save your email address on our systems. Your email address will still be used to log in, but you won't recieve any emails from Jagex. For more information, please check the relevant parts of our <%0><hotspot=0>Terms and Conditions</hotspot><%1> and <%0><hotspot=1>Privacy Policy</hotspot><%1>.";
        field_c = new QuickChatParameterType(2, 4, 4, 0);
        field_b = "Music: ";
    }
}
