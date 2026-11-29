/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MembershipOfferArtwork {
    static String field_a;
    static String field_b;
    static int field_c;

    public static void clearStaticReferences(byte param0) {
        field_b = null;
        if (param0 >= -15) {
          MembershipOfferArtwork.clearStaticReferences((byte) 74);
          field_a = null;
          return;
        }
        field_a = null;
    }

    final static void drawClippedSpriteHighlight(int param0, int param1, int param2, int param3, int param4, int param5, Sprite param6, int param7, byte param8) {
        int var9_int = 0;
        int var10 = 0;
        int var11 = 0;
        int var9_intLifetime1;
        int var10Lifetime1;
        try {
          var9_int = -param5 + (param3 + param6.field_t + param2);
          var10 = param0 + (param3 + (param2 + param6.field_t));
          var11 = param1 + (param6.field_s + (param6.field_y >> 1));
          SoftwareRasterizer.intersectClip(var9_int, 0, var10, var11 + param7);
          param6.drawAdditive(-1 + param2, param1 - 1, param4);
          param6.drawAdditive(param2 - 1, 1 + param1, param4);
          SoftwareRasterizer.restoreClip(SessionInputState.field_i);
          SoftwareRasterizer.intersectClip(var9_int + 1, 0, 1 + var10, var11 + param7);
          param6.drawAdditive(1 + param2, param1 - 1, param4);
          param6.drawAdditive(param2 + 1, param1 + 1, param4);
          SoftwareRasterizer.restoreClip(SessionInputState.field_i);
          int var12 = 39 / ((param8 + 29) / 63);
          var10Lifetime1 = param6.field_t + param6.field_v + param2 - param3 - param5;
          var9_intLifetime1 = param2 + (param6.field_t + param6.field_v) + (-param3 - param0);
          SoftwareRasterizer.intersectClip(var9_intLifetime1, var11 - param7, var10Lifetime1, 480);
          param6.drawAdditive(param2 - 1, param1 - 1, param4);
          param6.drawAdditive(-1 + param2, 1 + param1, param4);
          SoftwareRasterizer.restoreClip(SessionInputState.field_i);
          SoftwareRasterizer.intersectClip(1 + var9_intLifetime1, -param7 + var11, 1 + var10Lifetime1, 480);
          param6.drawAdditive(1 + param2, -1 + param1, param4);
          param6.drawAdditive(param2 + 1, 1 + param1, param4);
          SoftwareRasterizer.restoreClip(SessionInputState.field_i);
        } catch (RuntimeException runtimeException) {
          throw SavedRasterState.wrapClientException((Throwable) ((Object) runtimeException), "te.B(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ',' + (param6 != null ? "{...}" : "null") + ',' + param7 + ',' + param8 + ')');
        }
    }

    final static void configureMembershipPriceBadge(int param0, int param1, int param2, int param3, Sprite param4, int param5, int param6, int param7, int param8) {
        try {
          ArchiveSourceManager.field_i = param1;
          ByteStorage.field_a = param6;
          AgeValidator.field_o = param8;
          ClientShutdown.field_a = param0;
          IntrusiveDequeCursor.field_f = param4;
          RasterBuffer.field_d = param3;
          KeyboardMappingSupport.field_d = param2;
          if (param7 <= 59) {
            field_c = 117;
          }
          SessionInputState.field_g = param5;
        } catch (RuntimeException runtimeException) {
          throw SavedRasterState.wrapClientException((Throwable) ((Object) runtimeException), "te.A(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + (param4 != null ? "{...}" : "null") + ',' + param5 + ',' + param6 + ',' + param7 + ',' + param8 + ')');
        }
    }

    static {
        field_b = "Nuke";
        field_a = "NEW ACHIEVEMENT";
    }
}
