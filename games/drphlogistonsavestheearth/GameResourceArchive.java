/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class GameResourceArchive {
    static IndexedSprite[] field_e;
    static int[] field_c;
    static ResourceArchive field_d;
    static AccountServiceResult field_a;
    static String[] field_b;

    final static void drawDialogScene(boolean param0, boolean param1, byte param2) {
        if (param2 >= -110) {
          field_e = (IndexedSprite[]) null;
          if (param1) {
            SoftwareRasterizer.fillRectangleAlpha(0, 0, SoftwareRasterizer.field_k, SoftwareRasterizer.field_c, 0, 192);
            AccountCredentialValue.drawDialogLayers((byte) -123, param1);
            return;
          }
          SoftwareRasterizer.clearRaster();
          AccountCredentialValue.drawDialogLayers((byte) -123, param1);
          return;
        }
        if (param1) {
          SoftwareRasterizer.fillRectangleAlpha(0, 0, SoftwareRasterizer.field_k, SoftwareRasterizer.field_c, 0, 192);
          AccountCredentialValue.drawDialogLayers((byte) -123, param1);
          return;
        }
        SoftwareRasterizer.clearRaster();
        AccountCredentialValue.drawDialogLayers((byte) -123, param1);
    }

    final static int getOverlayMenuWidth(boolean param0) {
        if (param0) {
          field_a = (AccountServiceResult) null;
          return ActorParticleTrail.field_a;
        }
        return ActorParticleTrail.field_a;
    }

    public static void clearStaticReferences(int param0) {
        field_b = null;
        field_a = null;
        field_c = null;
        field_d = null;
        field_e = null;
        if (param0 != 23050) {
          GameResourceArchive.clearStaticReferences(-121);
        }
    }

    static {
        field_b = new String[]{"All other member expansions", "Loads more Achievements", "Full community features"};
    }
}
