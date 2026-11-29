/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class IntRecordWriteRequest extends IntrusiveNode {
    int field_m;
    int field_v;
    int field_t;
    int field_r;
    static LoginPanel field_p;
    static double field_q;
    int field_u;
    static String field_o;
    int field_n;
    static ArchiveNetworkClient field_s;

    public static void clearStaticReferences(byte param0) {
        field_p = null;
        field_s = null;
        if (param0 != -50) {
          field_p = (LoginPanel) null;
          field_o = null;
          return;
        }
        field_o = null;
    }

    final static HighscoresRequest getOrRequestHighscores(int param0, int param1, int param2, int param3, byte param4) {
        Object var5;
        HighscoresRequest var5_ref;
        int var6;
        HighscoresRequest var7;
        HighscoresRequest var8;
        HighscoresRequest var5_refLifetime1;
        HighscoresRequest var5_refLifetime2;
        var5 = null;
        var6 = Confined.field_J ? 1 : 0;
        if (param4 == -30) {
          var5_ref = (HighscoresRequest) (RichTextWidget.field_T.beginForward(97));
          while (var5_ref != null) {
            if (param0 == var5_ref.field_w) {
              return var5_ref;
            }
            var5_ref = (HighscoresRequest) (RichTextWidget.field_T.nextForward(2123));
          }
          var7 = new HighscoresRequest();
          var7.field_s = param1;
          var7.field_w = param0;
          var7.field_o = param3;
          RichTextWidget.field_T.addLast((IntrusiveNode) (var7), (byte) 105);
          ProgressMessageDialog.writeHighscoreQueryRequest(param2, var7, 21821);
          return var7;
        }
        IntRecordWriteRequest.markAppletStartup(true);
        var5_refLifetime1 = (HighscoresRequest) (RichTextWidget.field_T.beginForward(97));
        while (var5_refLifetime1 != null) {
          if (param0 == var5_refLifetime1.field_w) {
            return var5_refLifetime1;
          }
          var5_refLifetime1 = (HighscoresRequest) (RichTextWidget.field_T.nextForward(2123));
        }
        var8 = new HighscoresRequest();
        var5_refLifetime2 = var8;
        var8.field_s = param1;
        var8.field_w = param0;
        var8.field_o = param3;
        RichTextWidget.field_T.addLast((IntrusiveNode) (var8), (byte) 105);
        ProgressMessageDialog.writeHighscoreQueryRequest(param2, var8, 21821);
        return var8;
    }

    final static void markAppletStartup(boolean param0) {
        if (!param0) {
          field_s = (ArchiveNetworkClient) null;
          CollisionAndPreferenceSupport.setAppletStartupMarker((byte) -94, EmailLoginCredentials.getActiveApplet(false));
          return;
        }
        CollisionAndPreferenceSupport.setAppletStartupMarker((byte) -94, EmailLoginCredentials.getActiveApplet(false));
    }

    private IntRecordWriteRequest() throws Throwable {
        throw new Error();
    }

    static {
        field_o = "Open in popup window";
    }
}
