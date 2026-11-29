/*
 * Decompiled by CFR-JS 0.4.0.
 */
class SpriteSampleTextureOperation extends TextureOperation {
    int[] field_s;
    static String field_t;
    int field_u;
    static int field_w;
    static long field_v;
    int field_x;
    private int field_y;

    int[][] getColorRow(int param0, int param1) {
        int incrementValue$0 = 0;
        int stackIn_6_0 = 0;
        int[][] var3;
        int[] var4;
        int[] var5;
        int[] var6;
        int var7;
        int var8;
        int var9;
        int var10;
        int var11;
        int[][] var12;
        int[][] var13;
        int[][] var14;
        var11 = Torquing.field_u;
        var14 = this.field_r.getRow(15142, param1);
        var13 = var14;
        var12 = var13;
        var3 = var12;
        if (this.field_r.field_b &&
          this.ensureSourceSpriteLoaded(-31292)) {
          var4 = var14[0];
          var5 = var14[1];
          var6 = var14[2];
          if (this.field_u == MatchingFieldValidator.field_o) {
            stackIn_6_0 = param1;
          } else {
            stackIn_6_0 = this.field_u * param1 / MatchingFieldValidator.field_o;
          }
          var7 = stackIn_6_0 * this.field_x;
          if (this.field_x != AccountValidationSupport.field_c) {
            for (var8 = 0; var8 < AccountValidationSupport.field_c; var8++) {
              var9 = var8 * this.field_x / AccountValidationSupport.field_c;
              var10 = this.field_s[var7 + var9];
              var6[var8] = FixedPointTrigSupport.bitwiseAnd(255, var10) << 4;
              var5[var8] = FixedPointTrigSupport.bitwiseAnd(65280, var10) >> 4;
              var4[var8] = FixedPointTrigSupport.bitwiseAnd(16711680, var10) >> 12;
            }
          } else {
            for (var8 = 0; var8 < AccountValidationSupport.field_c; var8++) {
              incrementValue$0 = var7;
              var7++;
              var9 = this.field_s[incrementValue$0];
              var6[var8] = FixedPointTrigSupport.bitwiseAnd(255, var9) << 4;
              var5[var8] = FixedPointTrigSupport.bitwiseAnd(65280, var9) >> 4;
              var4[var8] = FixedPointTrigSupport.bitwiseAnd(16711680, var9) >> 12;
            }
          }
        }
        if (param0 == -29116) {
          return var3;
        }
        return (int[][]) null;
    }

    final int getSpriteDependencyId(byte param0) {
        if (param0 <= 26) {
          return -10;
        }
        return this.field_y;
    }

    final static String getStartupLoadingStatus(int param0) {
        if (2 > HashNoiseTextureOperation.field_x) {
          return AppletContextSupport.field_c;
        }
        if (null != UnderlinedTextRenderer.field_f) {
          if (!UnderlinedTextRenderer.field_f.ensureIndexLoaded(-12749)) {
            return Torquing.field_w;
          }
          return DelegatingCanvas.field_b;
        }
        if (!AppletHostSupport.field_a.ensureIndexLoaded(-12749)) {
          return ArchiveSourceManager.field_i;
        }
        if (!AppletHostSupport.field_a.tryLoadGroupByName(true, "commonui")) {
          return MenuSelectionInput.field_d + " - " + AppletHostSupport.field_a.getGroupLoadPercentByName((byte) 102, "commonui") + "%";
        }
        if (param0 > -93) {
          field_t = (String) null;
        }
        if (!CrossGradientTextureOperation.field_v.ensureIndexLoaded(-12749)) {
          return ContactCandidateSupport.field_e;
        }
        if (!CrossGradientTextureOperation.field_v.tryLoadGroupByName(true, "commonui")) {
          return ArchiveContainerSupport.field_c + " - " + CrossGradientTextureOperation.field_v.getGroupLoadPercentByName((byte) 50, "commonui") + "%";
        }
        if (!DottedFocusRenderer.field_a.ensureIndexLoaded(-12749)) {
          return AccountValidationSupport.field_d;
        }
        if (!DottedFocusRenderer.field_a.tryLoadAllGroups(-19375)) {
          return ResourceArchive.field_b + " - " + DottedFocusRenderer.field_a.getArchiveLoadPercent((byte) -32) + "%";
        }
        return ReflectionCheckRequest.field_p;
    }

    public static void resetStaticState(byte param0) {
        field_t = null;
        if (param0 < 112) {
          field_w = 110;
        }
    }

    final boolean ensureSourceSpriteLoaded(int param0) {
        if (this.field_s != null) {
          return true;
        }
        if (param0 != -31292) {
          return true;
        }
        if (this.field_y < 0) {
          return false;
        }
        IndexedSpriteData var2 = 0 <= ConstantColorTextureOperation.field_u ? IndexedSpriteData.loadFirstSprite(ArchiveLoadProgress.field_a, ConstantColorTextureOperation.field_u, this.field_y) : IndexedSpriteData.loadFirstSprite(ArchiveLoadProgress.field_a, this.field_y);
        var2.expandToCanvas();
        this.field_s = var2.toArgbPixels();
        this.field_u = var2.field_e;
        this.field_x = var2.field_d;
        return true;
    }

    final void decodeParameter(PacketBuffer param0, int param1, int param2) {
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var4 = null;
        try {
          if (param1 != 35) {
            this.field_x = -83;
          }
          if (0 == param2) {
            this.field_y = param0.readUnsignedShort(7088);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_8_0 = var4;
          stackIn_8_1 = new StringBuilder().append("ro.H(");
          if (param0 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param1).append(',').append(param2).append(')').toString());
        }
    }

    final void clearRowCaches(byte param0) {
        int var2 = -128 % ((-63 - param0) / 62);
        super.clearRowCaches((byte) 91);
        this.field_s = null;
    }

    public SpriteSampleTextureOperation() {
        super(0, false);
        this.field_y = -1;
    }

    final static boolean areStartupUiAssetsReady(byte param0, ResourceArchive param1, ResourceArchive param2, ResourceArchive param3) {
        int var4_int = 0;
        RuntimeException var4 = null;
        RuntimeException stackIn_19_0 = null;
        StringBuilder stackIn_19_1 = null;
        String stackIn_20_2 = null;
        StringBuilder stackIn_22_1 = null;
        String stackIn_23_2 = null;
        StringBuilder stackIn_25_1 = null;
        String stackIn_26_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (!param1.ensureIndexLoaded(-12749)) {
            return false;
          }
          if (!param1.tryLoadGroupByName(true, "commonui")) {
            return false;
          }
          if (param3.ensureIndexLoaded(-12749) &&
            param3.tryLoadGroupByName(true, "commonui")) {
            var4_int = -28 / ((param0 + 42) / 52);
            if (param2.ensureIndexLoaded(-12749) &&
              param2.tryLoadGroupByName(true, "button.gif")) {
              return true;
            }
            return false;
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_19_0 = var4;
          stackIn_19_1 = new StringBuilder().append("ro.O(").append(param0).append(',');
          if (param1 == null) {
            stackIn_20_2 = "null";
          } else {
            stackIn_20_2 = "{...}";
          }
          stackIn_22_1 = ((StringBuilder) (Object) stackIn_19_1).append(stackIn_20_2).append(',');
          if (param2 == null) {
            stackIn_23_2 = "null";
          } else {
            stackIn_23_2 = "{...}";
          }
          stackIn_25_1 = ((StringBuilder) (Object) stackIn_22_1).append(stackIn_23_2).append(',');
          if (param3 == null) {
            stackIn_26_2 = "null";
          } else {
            stackIn_26_2 = "{...}";
          }
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) stackIn_19_0), ((StringBuilder) (Object) stackIn_25_1).append(stackIn_26_2).append(')').toString());
        }
    }

    static {
        field_w = -1;
        field_t = "LOW";
    }
}
