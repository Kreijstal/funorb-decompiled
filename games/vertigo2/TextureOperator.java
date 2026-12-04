/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class TextureOperator extends IntrusiveNode {
    boolean field_o;
    int field_t;
    static String field_q;
    static UiPanel field_s;
    static QuickChatMenu field_n;
    static ArgbSprite field_p;
    ColorImageRowCache field_v;
    static char field_r;
    MonochromeImageRowCache field_x;
    TextureOperator[] inputs;
    static String field_w;

    void finishTextureConfiguration(int param0) {
        if (param0 >= -98) {
          TextureOperator.clearStaticReferences(false);
        }
    }

    final int[][] getInputColorRow(int param0, int param1, int param2) {
        if (param1 != 3) {
          return (int[][]) null;
        }
        if (!this.inputs[param0].field_o) {
          return this.inputs[param0].getColorRow(-3780, param2);
        }
        int[] var6 = this.inputs[param0].getMonochromeRow(param2, param1 ^ 110);
        int[] var4 = var6;
        int[][] var5 = new int[3][];
        var5[1] = var6;
        var5[2] = var6;
        var5[0] = var6;
        return var5;
    }

    int getRequiredTextureId(int param0) {
        if (param0 != 6557) {
          this.getMonochromeRow(-13, -120);
          return -1;
        }
        return -1;
    }

    void releaseTextureRowCaches(int param0) {
        if (this.field_o) {
          this.field_x.clearImageCache(false);
          this.field_x = null;
          if (param0 != 2) {
            this.getColorRow(109, -49);
            return;
          }
          return;
        }
        this.field_v.clearImageCache(32764);
        this.field_v = null;
        if (param0 != 2) {
          this.getColorRow(109, -49);
          return;
        }
    }

    int[] getMonochromeRow(int param0, int param1) {
        if (param1 <= 91) {
          return (int[]) null;
        }
        throw new IllegalStateException("This operation does not have a monochrome output");
    }

    public static void clearStaticReferences(boolean param0) {
        if (!param0) {
          return;
        }
        field_w = null;
        field_n = null;
        field_s = null;
        field_p = null;
        field_q = null;
    }

    final int[] getInputMonochromeRow(int param0, int param1, int param2) {
        if (param1 != -1) {
          this.field_o = false;
          if (!this.inputs[param0].field_o) {
            return this.inputs[param0].getColorRow(param1 - 3779, param2)[0];
          }
          return this.inputs[param0].getMonochromeRow(param2, 102);
        }
        if (!this.inputs[param0].field_o) {
          return this.inputs[param0].getColorRow(param1 - 3779, param2)[0];
        }
        return this.inputs[param0].getMonochromeRow(param2, 102);
    }

    int[][] getColorRow(int param0, int param1) {
        if (param0 != -3780) {
          return (int[][]) null;
        }
        throw new IllegalStateException("This operation does not have a colour output");
    }

    int getRequiredSpriteGroupId(byte param0) {
        if (param0 != -117) {
          this.finishTextureConfiguration(-71);
          return -1;
        }
        return -1;
    }

    void initializeTextureRowCaches(int param0, int param1, int param2) {
        int var4 = param2 != this.field_t ? this.field_t : param0;
        if (!this.field_o) {
          this.field_v = new ColorImageRowCache(var4, param0, param1);
          return;
        }
        this.field_x = new MonochromeImageRowCache(var4, param0, param1);
    }

    TextureOperator(int param0, boolean param1) {
        this.inputs = new TextureOperator[param0];
        this.field_o = param1 ? true : false;
    }

    void decodeTextureParameter(byte param0, int param1, PacketBuffer param2) {
        try {
          if (param0 != 110) {
            this.field_t = 59;
          }
        } catch (RuntimeException runtimeException) {
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) runtimeException), "ji.C(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_q = "Private";
        field_w = "<col=ee9d32>How to play Vertigo 2</col>";
    }
}
