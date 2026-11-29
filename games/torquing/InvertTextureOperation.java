/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class InvertTextureOperation extends TextureOperation {
    static int field_v;
    static String field_u;
    static int field_t;
    static String[] field_s;

    final static void openLoginFormWithOptions(boolean param0, byte param1, boolean param2) {
        String var4 = (String) null;
        IntHashTable.showLoginForm(param0, (String) null, param2, 4805);
        if (param1 != 126) {
          InvertTextureOperation.openLoginFormWithOptions(false, (byte) -96, true);
        }
    }

    final int[][] getColorRow(int param0, int param1) {
        int var11 = 0;
        int var12 = Torquing.field_u;
        int[][] var20 = this.field_r.getRow(15142, param1);
        int[][] var15 = var20;
        int[][] var13 = var15;
        int[][] var3 = var13;
        if (!this.field_r.field_b) {
          if (param0 == -29116) {
            return var3;
          }
          return (int[][]) null;
        }
        int[][] var28 = this.getColorInputRow(24066, param1, 0);
        int[] var29 = var28[0];
        int[] var30 = var28[1];
        int[] var31 = var28[2];
        int[] var8 = var20[0];
        int[] var9 = var20[1];
        int[] var10 = var20[2];
        for (var11 = 0; AccountValidationSupport.field_c > var11; var11++) {
          var8[var11] = 4096 - var29[var11];
          var9[var11] = 4096 - var30[var11];
          var10[var11] = -var31[var11] + 4096;
        }
        if (param0 == -29116) {
          return var3;
        }
        return (int[][]) null;
    }

    final static void setMusicVolume(int param0, int param1) {
        if (param1 == VertexMesh.field_m) {
          return;
        }
        VertexMesh.field_m = param1;
        if (ClientMusicState.field_c != null) {
          ClientMusicState.field_c.setMasterVolume(64 * param1 / 160);
          if (param0 > -11) {
            InvertTextureOperation.setMusicVolume(-97, 25);
            return;
          }
          return;
        }
        if (param0 <= -11) {
          return;
        }
        InvertTextureOperation.setMusicVolume(-97, 25);
    }

    final int[] getMonochromeRow(byte param0, int param1) {
        int var5 = 0;
        int[] var3;
        int[] var4;
        int var6;
        int[] var7;
        var6 = Torquing.field_u;
        var7 = this.field_l.getRow(param1, 25657);
        var3 = var7;
        if (this.field_l.field_b) {
          var4 = this.getMonochromeInputRow(0, 0, param1);
          for (var5 = 0; AccountValidationSupport.field_c > var5; var5++) {
            var7[var5] = -var4[var5] + 4096;
          }
        }
        if (param0 > 86) {
          return var3;
        }
        field_v = 42;
        return var3;
    }

    public static void resetStaticState(boolean param0) {
        field_s = null;
        if (!param0) {
          field_t = 116;
          field_u = null;
          return;
        }
        field_u = null;
    }

    final void decodeParameter(PacketBuffer param0, int param1, int param2) {
        RuntimeException var4 = null;
        boolean stackIn_5_1 = false;
        RuntimeException stackIn_11_0 = null;
        StringBuilder stackIn_11_1 = null;
        String stackIn_12_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param2 == 0) {
            stackIn_5_1 = (param0.readUnsignedByte((byte) -101) == 1);
            this.field_p = stackIn_5_1;
          }
          if (param1 == 35) {
            return;
          }
          InvertTextureOperation.setMusicVolume(-102, -67);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_11_0 = var4;
          stackIn_11_1 = new StringBuilder().append("ea.H(");
          if (param0 == null) {
            stackIn_12_2 = "null";
          } else {
            stackIn_12_2 = "{...}";
          }
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) stackIn_11_0), ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(',').append(param1).append(',').append(param2).append(')').toString());
        }
    }

    public InvertTextureOperation() {
        super(1, false);
    }

    static {
        field_u = "Gyro<br>Press 'INS' or 'CTRL' to brake";
        field_s = new String[]{"All other member expansions", "Loads more Achievements", "Full community features"};
        field_v = -2147483648;
    }
}
