/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MusicPatchEnvelope {
    int field_c;
    static RgbSprite field_j;
    int field_b;
    static LoginRequestType field_p;
    static RgbSprite[] field_q;
    int field_e;
    static int field_l;
    byte[] field_o;
    int field_h;
    int field_i;
    static RgbSprite field_f;
    int field_m;
    byte[] field_n;
    static String field_d;
    static boolean field_k;
    static FullscreenNoticeType field_g;
    int field_a;

    final static void writeEncryptedCredentialPayload(PacketBuffer param0, java.math.BigInteger param1, java.math.BigInteger param2, byte param3, PacketBuffer param4) {
        try {
          HighscoreSubmissionQueue.writeHybridEncryptedPayload(param1, param4.position, param4.payload, param0, 5471, param2, 0);
          if (param3 > -110) {
            field_k = false;
          }
        } catch (RuntimeException runtimeException) {
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) runtimeException), "of.C(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + (param2 != null ? "{...}" : "null") + ',' + param3 + ',' + (param4 != null ? "{...}" : "null") + ')');
        }
    }

    final static void prepareOrthographicDungeonShadow(int param0) {
        int var1_int = 0;
        int var2 = 0;
        int var3 = 0;
        int var4 = DungeonAssault.field_K;
        try {
          if (param0 > -74) {
            field_g = (FullscreenNoticeType) null;
          }
          NormalMappedRenderTargetStack.saveRenderTarget();
          if (LinearSliderRenderer.field_e == null) {
            LinearSliderRenderer.field_e = new RgbSprite(268, 268);
            LinearSliderRenderer.field_e.field_w = -8;
            LinearSliderRenderer.field_e.field_A = -8;
          }
          LinearSliderRenderer.field_e.bindAsRenderTarget();
          SoftwareRasterizer.clearRaster();
          var1_int = 0;
          for (var2 = 0; var2 < 7; var2++) {
            for (var3 = 0; var3 < 7; var3++) {
              ClientSocialListSupport.drawDungeonPlanDoorMarkers(12 + var2 * 36, var1_int, 3, 36 * var3 + 12);
              var1_int++;
            }
          }
          SoftwareRasterizer.blurRectangle(2, 2, 0, 0, LinearSliderRenderer.field_e.field_y, LinearSliderRenderer.field_e.field_v);
          NormalMappedRenderTargetStack.restoreRenderTarget();
        } catch (RuntimeException runtimeException) {
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) runtimeException), "of.B(" + param0 + ')');
        }
    }

    public static void clearStaticReferences(byte param0) {
        if (param0 <= 44) {
          field_p = (LoginRequestType) null;
        }
        field_q = null;
        field_j = null;
        field_p = null;
        field_g = null;
        field_f = null;
        field_d = null;
    }

    static {
        field_p = new LoginRequestType(0);
        field_g = new FullscreenNoticeType();
    }
}
