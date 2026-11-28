/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AchievementSubmission extends IntrusiveNode {
    static String field_l;
    int field_j;
    static boolean field_p;
    int field_o;
    static String field_m;
    int field_h;
    int field_k;
    int field_i;
    static String field_n;
    int field_g;

    final static void renderClientFrame(java.awt.Canvas param0, boolean param1, boolean param2) {
        int var3_int = 0;
        RuntimeException var3 = null;
        int var4 = 0;
        RuntimeException stackIn_15_0 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        RuntimeException decompiledCaughtException = null;
        var4 = Bounce.field_N;
        try {
          if (!param2) {
            return;
          }
          if (10 > LeaderboardQuery.field_k) {
            var3_int = 0;
            if (HuffmanDecoder.field_b) {
              HuffmanDecoder.field_b = false;
              var3_int = 1;
            }
            IntrusiveNode.drawStartupProgressBar(var3_int != 0, IntHashTable.field_d, -24, BouncedownMenu.getClientLoadingStatusText((byte) -26), LogoMesh.getClientLoadingProgressPercent((byte) -105));
            return;
          }
          if (!ProxyAuthenticationRequiredException.isStartupLogoAnimationFinished(250)) {
            SoftwareRasterizer.clearRaster();
            BufferedSocket.drawAnimatedStartupLogo(240, (byte) -66, 320);
            LayeredButtonRenderer.paintRasterToCanvas(param0, 0, 0, -25971);
            return;
          }
          if (ContentTransitionDialog.field_U != 0) {
            SoundCache.paintLoadingScreen(param0, 0);
            return;
          }
          MenuOverlay.drawMenuOverlay(false, param1, (byte) -48);
          LayeredButtonRenderer.paintRasterToCanvas(param0, 0, 0, -25971);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_15_0 = var3;
          stackIn_15_1 = new StringBuilder().append("ke.C(");
          if (param0 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) stackIn_15_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(',').append(param1).append(',').append(param2).append(')').toString());
        }
    }

    final static int roundUpPowerOfTwo(int param0, int param1) {
        param0--;
        if (param1 == 24636) {
          param0 = param0 | param0 >>> 1;
          param0 = param0 | param0 >>> 2;
          param0 = param0 | param0 >>> 4;
          param0 = param0 | param0 >>> 8;
          param0 = param0 | param0 >>> 16;
          return param0 + 1;
        }
        java.awt.Canvas var3 = (java.awt.Canvas) null;
        AchievementSubmission.renderClientFrame((java.awt.Canvas) null, false, false);
        param0 = param0 | param0 >>> 1;
        param0 = param0 | param0 >>> 2;
        param0 = param0 | param0 >>> 4;
        param0 = param0 | param0 >>> 8;
        param0 = param0 | param0 >>> 16;
        return param0 + 1;
    }

    public static void clearAchievementSharedReferences(int param0) {
        if (param0 == -196) {
          field_m = null;
          field_l = null;
          field_n = null;
          return;
        }
        java.awt.Canvas var2 = (java.awt.Canvas) null;
        AchievementSubmission.renderClientFrame((java.awt.Canvas) null, true, false);
        field_m = null;
        field_l = null;
        field_n = null;
    }

    AchievementSubmission(int param0, int param1, int param2, int param3, int param4, int param5) {
        this.field_k = param3;
        this.field_j = param4;
        this.field_g = param0;
        this.field_i = param1;
        this.field_h = param2;
        this.field_o = param5;
    }

    static {
        field_l = "Please check if address is correct";
        field_n = "Waiting for music";
    }
}
