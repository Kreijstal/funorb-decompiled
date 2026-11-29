/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ClientRasterState {
    static Sprite field_a;
    static int[] field_c;
    static RasterBuffer field_b;

    final static boolean shouldPollDisconnectedDialog(byte param0) {
        if (param0 != 38) {
          ClientRasterState.buildDisconnectedGameHelpText(true);
          if (10 > CachedTextureProvider.field_i) {
            return false;
          }
          if (!DottedFocusRenderer.field_h) {
            return !PacketReceiveState.isGameSessionConnected(16158) ? true : false;
          }
          return false;
        }
        if (10 > CachedTextureProvider.field_i) {
          return false;
        }
        if (!DottedFocusRenderer.field_h) {
          return !PacketReceiveState.isGameSessionConnected(16158) ? true : false;
        }
        return false;
    }

    final static void buildDisconnectedGameHelpText(boolean param0) {
        WidgetVisualStyle.field_j = MeshVertexNormal.field_b + LogoIntroResources.field_b + TriangleShadowMask.field_f + LogoIntroResources.field_b + ByteArrayPoolStorage.field_a;
        if (!param0) {
          field_b = (RasterBuffer) null;
        }
    }

    public static void clearStaticReferences(int param0) {
        field_c = null;
        field_a = null;
        field_b = null;
        if (param0 < 73) {
          ClientRasterState.shouldPollDisconnectedDialog((byte) -45);
        }
    }

    static {
    }
}
