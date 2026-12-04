/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class CampaignScoreSubmission extends IntrusiveNode {
    int field_p;
    long field_r;
    int field_A;
    int field_t;
    int field_u;
    private static long[] field_z;
    int field_v;
    int[] field_o;
    int field_y;
    int field_q;
    static ConnectionPhase field_D;
    static int[] field_w;
    static String field_s;
    static int[][] field_C;
    static Archive field_n;
    static String field_x;
    static String field_B;

    final static void resetLoginPanelAndAccountState(byte param0) {
        if (null != AccountServiceResult.field_e) {
          AccountServiceResult.field_e.snapAndPruneDialogs(0);
        }
        if (null != SelectiveColorScaleTextureFilter.field_F) {
          SelectiveColorScaleTextureFilter.field_F.freezeNormalProgressAnimation(true);
        }
        if (param0 != -45) {
          return;
        }
        MandelbrotTextureFilter.resetAccountPanelState((byte) -90);
    }

    final static void initializeArchiveNetwork(int param0, int param1, int param2, String param3, int param4, int param5, PlatformTaskDispatcher param6, int param7, byte param8) {
        MouseWheelInput.field_h = param5;
        if (param8 != 112) {
          return;
        }
        try {
          MatchingFieldValidator.field_q = param7;
          RandomLineTextureFilter.field_D = param1;
          FullscreenFocusCanvas.field_a = param0;
          IrregularBrickTextureFilter.field_H = param3;
          RotationQuaternion.field_f = param6;
          MatchingFieldValidator.field_l = param2;
          ScrollableWidgetPane.field_Kb = param4;
          CheckboxSpriteStyle.field_e = (ArchiveNetworkClient) ((Object) new SocketArchiveNetworkClient());
          CanvasInputAndMusicPatchSupport.field_a = new DiskCacheWorker(param6);
          MusicTransitionSupport.field_c = new ArchiveSourceManager(CheckboxSpriteStyle.field_e, CanvasInputAndMusicPatchSupport.field_a);
        } catch (RuntimeException runtimeException) {
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) runtimeException), "vi.C(" + param0 + ',' + param1 + ',' + param2 + ',' + (param3 != null ? "{...}" : "null") + ',' + param4 + ',' + param5 + ',' + (param6 != null ? "{...}" : "null") + ',' + param7 + ',' + param8 + ')');
        }
    }

    final static String getAlternativeButtonPromptPrefix(byte param0, boolean param1, boolean param2, boolean param3) {
        if (param0 <= 103) {
          field_z = (long[]) null;
        }
        int var4 = 0;
        if (param1) {
          var4 += 4;
        }
        if (param2) {
          var4 += 2;
        }
        if (param3) {
          var4++;
        }
        return FixedPointTrigAndRasterSupport.field_d[var4];
    }

    public static void clearStaticReferences(byte param0) {
        if (param0 > -67) {
          return;
        }
        field_D = null;
        field_x = null;
        field_B = null;
        field_C = (int[][]) null;
        field_s = null;
        field_n = null;
        field_w = null;
        field_z = null;
    }

    CampaignScoreSubmission(int param0, int param1, int param2, int param3, int param4, int param5, int[] param6) {
        int fieldTemp$0 = 0;
        try {
          this.field_q = param4;
          this.field_y = param1;
          fieldTemp$0 = ValidatedTextField.field_X;
          ValidatedTextField.field_X = ValidatedTextField.field_X + 1;
          this.field_u = 65535 & fieldTemp$0;
          this.field_A = param5;
          this.field_p = param3;
          this.field_t = param2;
          this.field_v = param0;
          this.field_o = param6;
        } catch (RuntimeException runtimeException) {
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) runtimeException), "vi.<init>(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ',' + (param6 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        int var2 = 0;
        int var3 = 0;
        long var0;
        field_z = new long[256];
        for (var2 = 0; var2 < 256; var2++) {
          var0 = (long)var2;
          for (var3 = 0; var3 < 8; var3++) {
            if ((1L & var0) != 1L) {
              var0 = var0 >>> 1;
            } else {
              var0 = var0 >>> 1 ^ -3932672073523589310L;
            }
          }
          field_z[var2] = var0;
        }
        field_D = new ConnectionPhase();
        field_B = "Detail: ";
        field_x = "Continue";
        field_s = "Kick <%0> from this game";
    }

    /* Full JVM integer arguments; original narrow signature preserved. */
    final static String getAlternativeButtonPromptPrefixWithIntGuard(int param0, boolean param1, boolean param2, boolean param3) {
        if (param0 <= 103) {
          field_z = (long[]) null;
        }
        int var4 = 0;
        if (param1) {
          var4 += 4;
        }
        if (param2) {
          var4 += 2;
        }
        if (param3) {
          var4++;
        }
        return FixedPointTrigAndRasterSupport.field_d[var4];
    }
}
