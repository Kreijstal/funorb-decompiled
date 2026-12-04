/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class TextureOperator extends IntrusiveNode {
    MonochromeRowCache field_j;
    TextureOperator[] field_g;
    ColorRowCache field_h;
    int field_i;
    boolean field_f;

    int[] getMonochromeRow(int param0, int param1) {
        if (param1 != 0) {
          return (int[]) null;
        }
        throw new IllegalStateException("This operation does not have a monochrome output");
    }

    final static EventEffect decodeSetMoveSlotCooldownEffect(boolean param0, PacketBuffer param1) {
        CreatureRef var2 = null;
        RuntimeException var2_ref = null;
        int var3 = 0;
        EventEffect stackIn_2_0 = null;
        SetMoveSlotCooldownEffect stackIn_4_0 = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0) {
            stackIn_2_0 = (EventEffect) null;
            return stackIn_2_0;
          }
          var2 = CreatureReferenceAndRemovalState.readPackedCreatureReference(param1, (byte) 60);
          var3 = param1.readUnsignedByte(16711935);
          stackIn_4_0 = new SetMoveSlotCooldownEffect(var2, var3);
          return (EventEffect) ((Object) stackIn_4_0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          stackIn_7_0 = var2_ref;
          stackIn_7_1 = new StringBuilder().append("k.S(").append(param0).append(',');
          if (param1 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(')').toString());
        }
    }

    int getSpriteId(int param0) {
        if (param0 != -2359) {
          PacketBuffer var3 = (PacketBuffer) null;
          this.decodeParameter((byte) 23, (PacketBuffer) null, 74);
          return -1;
        }
        return -1;
    }

    int getTextureId(byte param0) {
        if (param0 <= 35) {
          this.field_j = (MonochromeRowCache) null;
          return -1;
        }
        return -1;
    }

    void releaseRowCache(int param0) {
        if (this.field_f) {
          this.field_j.clearMonochromeRows(0);
          this.field_j = null;
          if (param0 != -256) {
            this.field_f = false;
            return;
          }
          return;
        }
        this.field_h.clearColorRows(false);
        this.field_h = null;
        if (param0 != -256) {
          this.field_f = false;
          return;
        }
    }

    void finishDecoding(byte param0) {
        if (param0 != -68) {
          this.field_i = 42;
        }
    }

    final int[] getInputMonochromeRow(int param0, int param1, byte param2) {
        if (param2 <= 104) {
          this.field_j = (MonochromeRowCache) null;
          if (this.field_g[param0].field_f) {
            return this.field_g[param0].getMonochromeRow(param1, 0);
          }
          return this.field_g[param0].getColorRow(false, param1)[0];
        }
        if (this.field_g[param0].field_f) {
          return this.field_g[param0].getMonochromeRow(param1, 0);
        }
        return this.field_g[param0].getColorRow(false, param1)[0];
    }

    int[][] getColorRow(boolean param0, int param1) {
        if (param0) {
          this.getInputColorRow((byte) 115, -14, 40);
          throw new IllegalStateException("This operation does not have a colour output");
        }
        throw new IllegalStateException("This operation does not have a colour output");
    }

    TextureOperator(int param0, boolean param1) {
        this.field_g = new TextureOperator[param0];
        this.field_f = param1 ? true : false;
    }

    final int[][] getInputColorRow(byte param0, int param1, int param2) {
        int[] var6 = null;
        int[][] var5 = null;
        if (param0 >= -57) {
          return (int[][]) null;
        }
        if (this.field_g[param1].field_f) {
          var6 = this.field_g[param1].getMonochromeRow(param2, 0);
          int[] var4 = var6;
          var5 = new int[3][];
          var5[1] = var6;
          var5[0] = var6;
          var5[2] = var6;
          return var5;
        }
        return this.field_g[param1].getColorRow(false, param2);
    }

    void decodeParameter(byte param0, PacketBuffer param1, int param2) {
        try {
          if (param0 != -71) {
            PacketBuffer var5 = (PacketBuffer) null;
            TextureOperator.decodeSetMoveSlotCooldownEffect(false, (PacketBuffer) null);
          }
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "k.E(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ')');
        }
    }

    void createRowCache(int param0, byte param1, int param2) {
        if (param1 >= -9) {
          return;
        }
        int var4 = this.field_i == 255 ? param0 : this.field_i;
        if (!this.field_f) {
          this.field_h = new ColorRowCache(var4, param0, param2);
          return;
        }
        this.field_j = new MonochromeRowCache(var4, param0, param2);
    }

    final static void saveSoftwareRasterClipBounds(int param0) {
        ColorRowCache.field_d = SoftwareRasterizer.field_k;
        RasterClipAndTileIconState.field_m = SoftwareRasterizer.field_f;
        RichTextLayout.field_r = SoftwareRasterizer.field_h;
        if (param0 != 3685) {
          return;
        }
        FlyAnimation.field_D = SoftwareRasterizer.field_j;
    }

    static {
    }
}
