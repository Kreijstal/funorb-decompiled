/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class GameMenuState extends WidgetStyleProperties {
    static String field_Z;
    static java.math.BigInteger field_ab;
    static LoginDialogSupport field_bb;
    static GameMenuPage[] field_cb;

    final static void setNoticeTextMetrics(int param0, int param1, int param2, int param3, int param4) {
        DiskCacheWorker.field_f = param1;
        GameReadinessSupport.field_c = param3;
        int var5 = 79 % ((52 - param0) / 57);
        DisplayNameSelectionPanel.field_D = param4;
        PendingRankingRequest.field_j = param2;
    }

    final static void initializeArchiveServices(int param0, int param1, int param2, String param3, byte param4, int param5, int param6, PlatformTaskDispatcher param7, int param8) {
        try {
          SpriteGeometry.field_m = param2;
          DequeWidgetContainer.field_z = param5;
          FullscreenAndDialogSupport.field_b = param6;
          TimedIncomingPacket.field_f = param1;
          AppletSessionCookieSupport.field_b = param7;
          InteractiveWidget.field_x = param0;
          MembershipBenefitsScreen.field_c = param3;
          if (param4 <= 87) {
            PlatformTaskDispatcher var10 = (PlatformTaskDispatcher) null;
            GameMenuState.initializeArchiveServices(13, 122, -103, (String) null, (byte) 38, 59, -112, (PlatformTaskDispatcher) null, -9);
          }
          TrackedSoundEffect.field_k = param8;
          AchievementNotification.field_h = (ArchiveNetworkClient) ((Object) new SocketArchiveNetworkClient());
          ArchiveRequest.field_o = new DiskCacheWorker(param7);
          TextLineMetrics.field_b = new ArchiveSourceManager(AchievementNotification.field_h, ArchiveRequest.field_o);
        } catch (RuntimeException runtimeException) {
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) runtimeException), "nc.C(" + param0 + ',' + param1 + ',' + param2 + ',' + (param3 != null ? "{...}" : "null") + ',' + param4 + ',' + param5 + ',' + param6 + ',' + (param7 != null ? "{...}" : "null") + ',' + param8 + ')');
        }
    }

    private GameMenuState() throws Throwable {
        super(0L, (WidgetStyleProperties) null);
        throw new Error();
    }

    public static void clearMenuAndArchiveReferences(int param0) {
        field_ab = null;
        field_Z = null;
        field_cb = null;
        if (param0 == 8864) {
          field_bb = null;
          return;
        }
        GameMenuState.setNoticeTextMetrics(109, 73, 59, 19, -97);
        field_bb = null;
    }

    static {
        field_ab = new java.math.BigInteger("6757747274818513864204534133465045479284128469717186816691454417744823753827902036844748836683348383638677747113757906301249837209713747402067689777172847");
        field_bb = new LoginDialogSupport();
        field_cb = new GameMenuPage[9];
    }
}
