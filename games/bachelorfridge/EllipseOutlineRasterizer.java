/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class EllipseOutlineRasterizer extends LobbySpectateAndArchiveState {
    static HuffmanCodec field_l;

    final static void drawEllipseOutline(int param0, int param1, int param2, int param3, int param4, byte param5, int param6, int param7) {
        if (param5 != 88) {
          field_l = (HuffmanCodec) null;
          if (param1 < DualLinkNode.field_l) {
            TileEffectAnimation.fillClippedBorderedRectangle(param0, 127, param4, param7, param1, param3, param2, param6);
            return;
          }
          if (param0 > SnowAnimation.field_x) {
            TileEffectAnimation.fillClippedBorderedRectangle(param0, 127, param4, param7, param1, param3, param2, param6);
            return;
          }
          if (SpriteTileOperator.field_q > param6) {
            TileEffectAnimation.fillClippedBorderedRectangle(param0, 127, param4, param7, param1, param3, param2, param6);
            return;
          }
          if (GreenCreatureParticleBurst.field_n >= param4) {
            SuperSpeedEvent.fillBorderedRectangleRows(param2, param1, param3, param4, -1, param6, param0, param7);
            return;
          }
          TileEffectAnimation.fillClippedBorderedRectangle(param0, 127, param4, param7, param1, param3, param2, param6);
          return;
        }
        if (param1 < DualLinkNode.field_l) {
          TileEffectAnimation.fillClippedBorderedRectangle(param0, 127, param4, param7, param1, param3, param2, param6);
          return;
        }
        if (param0 > SnowAnimation.field_x) {
          TileEffectAnimation.fillClippedBorderedRectangle(param0, 127, param4, param7, param1, param3, param2, param6);
          return;
        }
        if (SpriteTileOperator.field_q > param6) {
          TileEffectAnimation.fillClippedBorderedRectangle(param0, 127, param4, param7, param1, param3, param2, param6);
          return;
        }
        if (GreenCreatureParticleBurst.field_n >= param4) {
          SuperSpeedEvent.fillBorderedRectangleRows(param2, param1, param3, param4, -1, param6, param0, param7);
          return;
        }
        TileEffectAnimation.fillClippedBorderedRectangle(param0, 127, param4, param7, param1, param3, param2, param6);
    }

    public static void releaseStatics(int param0) {
        if (param0 != 11178) {
          EllipseOutlineRasterizer.releaseStatics(-10);
          field_l = null;
          return;
        }
        field_l = null;
    }

    static {
    }
}
