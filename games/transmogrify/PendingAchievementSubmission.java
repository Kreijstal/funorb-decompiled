/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class PendingAchievementSubmission extends IntrusiveNode {
    int field_n;
    int field_i;
    int field_g;
    static int field_o;
    int field_k;
    int field_h;
    int field_m;
    static Sprite field_l;
    static int field_j;

    final static void drawBeveledWidgetBorder(int param0, int param1, int param2, int param3, int param4) {
        int var7 = 0;
        int var5_int = 0;
        int var6 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        java.awt.Component var11 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var5 = null;
        var10 = Transmogrify.field_A ? 1 : 0;
        try {
          SoftwareRasterizer.drawHorizontalLine(param0, param1, 1 + param3, 10000536);
          SoftwareRasterizer.drawHorizontalLine(param0, param1 + param4, 1 + param3, 12105912);
          var5_int = 1;
          if (param2 != 13612) {
            var11 = (java.awt.Component) null;
            PendingAchievementSubmission.attachMouseListeners((java.awt.Component) null, 106);
          }
          var6 = param4;
          if (SoftwareRasterizer.field_e > param1 + var5_int) {
            var5_int = -param1 + SoftwareRasterizer.field_e;
          }
          if (SoftwareRasterizer.field_f < param1 + var6) {
            var6 = -param1 + SoftwareRasterizer.field_f;
          }
          for (var7 = var5_int; var7 < var6; var7++) {
            var8 = 152 + 48 * var7 / param4;
            var9 = var8 | (var8 << 16 | var8 << 8);
            SoftwareRasterizer.field_h[param0 + (param1 + var7) * SoftwareRasterizer.field_c] = var9;
            SoftwareRasterizer.field_h[SoftwareRasterizer.field_c * (var7 + param1) + param0 + param3] = var9;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) var5), "jl.C(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ')');
        }
    }

    final static void handleAchievementServiceResponse(int param0) {
        int var7 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        int var2 = 0;
        int var3 = 0;
        int var4 = 0;
        PendingAchievementProgressRequest var4_ref_oi = null;
        PendingAchievementSubmission var5 = null;
        int var5_int = 0;
        int[] var6 = null;
        int var8 = 0;
        BitPacketBuffer var9 = null;
        int[] var10 = null;
        int[] var11 = null;
        var8 = Transmogrify.field_A ? 1 : 0;
        try {
          boolean decompiledFrameRemainder0 = true;
          var9 = WordLanguage.field_l;
          var2 = var9.readUnsignedByte((byte) 78);
          var3 = var9.readUnsignedByte((byte) 106);
          if (var2 == 0) {
            var4_ref_oi = (PendingAchievementProgressRequest) (GzipDecompressor.field_d.beginForward((byte) -95));
            if (var4_ref_oi == null) {
              NamedSpriteLoader.closeGameConnection(1);
              return;
            }
            var5_int = -var9.position + DisplayNameAndMenuLayout.field_a;
            var11 = var4_ref_oi.field_m;
            var10 = var11;
            var6 = var10;
            if (var5_int > var11.length << 2) {
              var5_int = var11.length << 2;
            }
            for (var7 = 0; var7 < var5_int; var7++) {
              var6[var7 >> 2] = var6[var7 >> 2] + (var9.readUnsignedByte((byte) 126) << (GameMenuScreen.bitwiseAnd(var7, 3) << 8));
            }
            var4_ref_oi.unlink(5);
          } else {
            if (var2 == 1) {
              var4 = var9.readSignedSmart(128);
              var5 = (PendingAchievementSubmission) (FullscreenStatusDialog.field_T.beginForward((byte) -95));
              while (var5 != null) {
                if (~var5.field_m != ~var3 ||
                  var4 != var5.field_i) {
                  var5 = (PendingAchievementSubmission) (FullscreenStatusDialog.field_T.nextForward(true));
                  continue;
                }
                break;
              }
              if (var5 == null) {
                NamedSpriteLoader.closeGameConnection(1);
                return;
              }
              var5.unlink(5);
              decompiledFrameRemainder0 = false;
            }
            else {
              ClientErrorReporter.reportClientError((Throwable) null, 46, "LR1: " + ProgressMessageDialog.formatGamePacketDiagnostics(48));
              NamedSpriteLoader.closeGameConnection(1);
            }
          }
          if (param0 != 1) {
            field_j = -22;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) var1), "jl.B(" + param0 + ')');
        }
    }

    public static void clearStaticReferences(byte param0) {
        field_l = null;
        if (param0 < 9) {
          field_l = (Sprite) null;
        }
    }

    private PendingAchievementSubmission() throws Throwable {
        throw new Error();
    }

    final static void attachMouseListeners(java.awt.Component param0, int param1) {
        try {
          param0.addMouseListener(ClientConnectionState.field_e);
          param0.addMouseMotionListener(ClientConnectionState.field_e);
          param0.addFocusListener(ClientConnectionState.field_e);
          if (param1 != 0) {
            PendingAchievementSubmission.handleAchievementServiceResponse(-37);
          }
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) runtimeException), "jl.D(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    static {
        field_j = 0;
    }
}
