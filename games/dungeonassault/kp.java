/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class kp {
    static String field_d;
    static ef field_b;
    static int field_c;
    static int field_e;
    static int[] field_a;

    final static void a(int param0) {
        ib.exitFullscreen(930);
        if (null != AwtRasterBuffer.field_h) {
          VerticalScrollbar.detachCanvasInputListeners(AwtRasterBuffer.field_h, -32);
          ContentTransitionDialog.i((byte) -32);
          LoginRequestType.clearGlobalPointerInputListener(52);
          UiWidget.closeArchiveAndCacheServices((byte) -99);
          if (ef.b(0)) {
            DungeonRoomType.field_B.writeCipheredByte((byte) -87, 1);
            op.a(0, 0);
          }
          AsyncUrlDownload.a(param0 - 72);
          if (param0 != 1) {
            field_b = (ef) null;
            return;
          }
          return;
        }
        ContentTransitionDialog.i((byte) -32);
        LoginRequestType.clearGlobalPointerInputListener(52);
        UiWidget.closeArchiveAndCacheServices((byte) -99);
        if (ef.b(0)) {
          DungeonRoomType.field_B.writeCipheredByte((byte) -87, 1);
          op.a(0, 0);
        }
        AsyncUrlDownload.a(param0 - 72);
        if (param0 == 1) {
          return;
        }
        field_b = (ef) null;
    }

    public static void clearStaticReferences(int param0) {
        field_a = null;
        if (param0 != 0) {
          return;
        }
        field_b = null;
        field_d = null;
    }

    static {
        field_d = "You are not currently logged in to the game.";
        field_b = new ef();
    }
}
