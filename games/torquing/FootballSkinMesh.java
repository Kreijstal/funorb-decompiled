/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class FootballSkinMesh extends MeshGeometry {
    static volatile int field_S;
    static Boolean field_T;
    static String field_U;
    static long[] field_V;
    static BufferedRandomAccessFile field_W;
    static double[][] field_O;

    final static void resetArchiveConnectionErrors(byte param0) {
        if (param0 != 106) {
          return;
        }
        ArchiveClientState.field_c.field_g = 0;
        ArchiveClientState.field_c.field_k = 0;
    }

    public static void clearStaticReferences(int param0) {
        field_O = (double[][]) null;
        field_T = null;
        field_U = null;
        field_V = null;
        field_W = null;
        if (param0 != 2) {
          field_O = (double[][]) null;
        }
    }

    private final int addRoundedVertex(double param0, double param1, double param2, byte param3) {
        if (param3 >= -12) {
          return 109;
        }
        return this.findOrAddVertex(WeightedLruCache.roundToInt(param0, (byte) -126), WeightedLruCache.roundToInt(param2, (byte) 120), WeightedLruCache.roundToInt(param1, (byte) 62));
    }

    FootballSkinMesh(int param0, boolean param1) {
        super(92, 180, 0);
        int var8_int = 0;
        int discarded$6 = 0;
        int var10 = 0;
        int var16 = 0;
        int discarded$4 = 0;
        int discarded$5 = 0;
        double var3 = 0.0;
        double[] var5 = null;
        double var6 = 0.0;
        double var8 = 0.0;
        double var9 = 0.0;
        double var11_double = 0.0;
        int var11 = 0;
        int var12 = 0;
        double var13_double = 0.0;
        int var13 = 0;
        int var14 = 0;
        double var15 = 0.0;
        double var17_double = 0.0;
        int var17 = 0;
        double var18 = 0.0;
        double var19 = 0.0;
        double var20 = 0.0;
        double var21 = 0.0;
        double var22 = 0.0;
        int var23 = 0;
        double var24 = 0.0;
        double var26 = 0.0;
        double var28 = 0.0;
        double var30 = 0.0;
        double var32 = 0.0;
        double var34 = 0.0;
        double var36 = 0.0;
        int var38 = 0;
        double var40 = 0.0;
        int var42 = 0;
        int[][] var59 = null;
        int[] var60 = null;
        int[] var61 = null;
        int[] var62 = null;
        int[] var63 = null;
        double[] var64 = null;
        int stackIn_8_0 = 0;
        int stackIn_8_1 = 0;
        int stackIn_24_0 = 0;
        int stackIn_24_1 = 0;
        int stackIn_40_0 = 0;
        int stackIn_40_1 = 0;
        int stackIn_50_0 = 0;
        int stackIn_50_1 = 0;
        double var11_doubleLifetime1;
        int var11Lifetime1;
        int var11Lifetime2;
        double var13_doubleLifetime1;
        int var13Lifetime1;
        int var14Lifetime1;
        double var15Lifetime1;
        int stackIn_24_0Lifetime1;
        int stackIn_24_1Lifetime1;
        int stackIn_40_0Lifetime1;
        int stackIn_40_1Lifetime1;
        int stackIn_50_0Lifetime1;
        int stackIn_50_1Lifetime1;
        int var13Lifetime1Lifetime1;
        var42 = Torquing.field_u;
        var3 = (Math.sqrt(5.0) + 1.0) / 2.0;
        var5 = new double[]{0.0, 1.0, var3 * 3.0, 0.0, 1.0, -3.0 * var3, 0.0, -1.0, 3.0 * var3, 0.0, -1.0, -3.0 * var3, 1.0, 3.0 * var3, 0.0, 1.0, var3 * -3.0, 0.0, -1.0, 3.0 * var3, 0.0, -1.0, -3.0 * var3, 0.0, 3.0 * var3, 0.0, 1.0, var3 * -3.0, 0.0, 1.0, 3.0 * var3, 0.0, -1.0, -3.0 * var3, 0.0, -1.0, 2.0, 2.0 * var3 + 1.0, var3, 2.0, 1.0 + var3 * 2.0, -var3, 2.0, -(var3 * 2.0) + -1.0, var3, 2.0, -(var3 * 2.0) + -1.0, -var3, -2.0, 1.0 + var3 * 2.0, var3, -2.0, 2.0 * var3 + 1.0, -var3, -2.0, -1.0 - var3 * 2.0, var3, -2.0, -(2.0 * var3) + -1.0, -var3, var3 * 2.0 + 1.0, var3, 2.0, 2.0 * var3 + 1.0, -var3, 2.0, -1.0 - 2.0 * var3, var3, 2.0, -(var3 * 2.0) + -1.0, -var3, 2.0, 1.0 + 2.0 * var3, var3, -2.0, var3 * 2.0 + 1.0, -var3, -2.0, -(var3 * 2.0) + -1.0, var3, -2.0, -(2.0 * var3) + -1.0, -var3, -2.0, var3, 2.0, 2.0 * var3 + 1.0, -var3, 2.0, var3 * 2.0 + 1.0, var3, 2.0, -1.0 - var3 * 2.0, -var3, 2.0, -(var3 * 2.0) + -1.0, var3, -2.0, 1.0 + var3 * 2.0, -var3, -2.0, var3 * 2.0 + 1.0, var3, -2.0, -(var3 * 2.0) + -1.0, -var3, -2.0, -1.0 - var3 * 2.0, 1.0, var3 + 2.0, 2.0 * var3, 1.0, 2.0 + var3, var3 * -2.0, 1.0, -var3 + -2.0, var3 * 2.0, 1.0, -var3 + -2.0, -2.0 * var3, -1.0, 2.0 + var3, 2.0 * var3, -1.0, 2.0 + var3, -2.0 * var3, -1.0, -var3 + -2.0, 2.0 * var3, -1.0, -2.0 - var3, var3 * -2.0, var3 + 2.0, var3 * 2.0, 1.0, var3 + 2.0, -2.0 * var3, 1.0, -var3 + -2.0, 2.0 * var3, 1.0, -var3 + -2.0, var3 * -2.0, 1.0, 2.0 + var3, 2.0 * var3, -1.0, var3 + 2.0, -2.0 * var3, -1.0, -var3 + -2.0, 2.0 * var3, -1.0, -2.0 - var3, -2.0 * var3, -1.0, 2.0 * var3, 1.0, 2.0 + var3, var3 * -2.0, 1.0, var3 + 2.0, var3 * 2.0, 1.0, -2.0 - var3, var3 * -2.0, 1.0, -2.0 - var3, 2.0 * var3, -1.0, 2.0 + var3, var3 * -2.0, -1.0, 2.0 + var3, 2.0 * var3, -1.0, -2.0 - var3, -2.0 * var3, -1.0, -2.0 - var3};
        var6 = (double)param0 / Math.sqrt(var5[1] * var5[1] + var5[0] * var5[0] + var5[2] * var5[2]);
        for (var8_int = 0; var8_int < 60; var8_int++) {
          var9 = var5[var8_int * 3];
          var11_double = var5[1 + var8_int * 3];
          var13_double = var5[var8_int * 3 + 2];
          discarded$6 = this.addRoundedVertex(var6 * var9, var13_double * var6, var11_double * var6, (byte) -100);
        }
        var8 = Double.POSITIVE_INFINITY;
        for (var10 = 1; var10 < 60; var10++) {
          var11_doubleLifetime1 = var5[var10 * 3] - var5[0];
          var13_doubleLifetime1 = -var5[1] + var5[1 + 3 * var10];
          var15 = -var5[2] + var5[var10 * 3 + 2];
          var8 = Math.min(var8, Math.sqrt(var13_doubleLifetime1 * var13_doubleLifetime1 + var11_doubleLifetime1 * var11_doubleLifetime1 + var15 * var15));
        }
        var59 = new int[60][3];
        var11 = 0;
        scanLoop1: while (true) {
          stackIn_8_0 = -61;
          stackIn_8_1 = ~var11;
          if (stackIn_8_0 < stackIn_8_1) {
            var60 = var59[var11];
            var61 = var59[var11];
            var59[var11][2] = -1;
            var60[0] = -1;
            var61[1] = -1;
            for (var14 = 0; var14 < 60; var14++) {
              stackIn_8_0 = var14;
              stackIn_8_1 = var11;
              if (stackIn_8_0 != stackIn_8_1) {
                var15Lifetime1 = var5[var14 * 3] - var5[3 * var11];
                var17_double = var5[var14 * 3 + 1] - var5[1 + 3 * var11];
                var19 = var5[2 + var14 * 3] - var5[var11 * 3 + 2];
                var21 = Math.sqrt(var15Lifetime1 * var15Lifetime1 + var17_double * var17_double + var19 * var19);
                if (var21 < 1.1 * var8) {
                  for (var23 = 0; -1 != var59[var11][var23]; var23++) {
                  }
                  var59[var11][var23] = var14;
                }
              }
            }
            var11++;
            continue scanLoop1;
          }
          break;
        }
        var11Lifetime1 = 0;
        while (60 > var11Lifetime1) {
          var62 = var59[var11Lifetime1];
          var13 = 0;
          while (true) {
            stackIn_24_0 = var13;
            stackIn_24_1 = var62.length;
            if (stackIn_24_0 >= stackIn_24_1) {
              var11Lifetime1++;
              break;
            }
            var14Lifetime1 = var62[var13];
            var63 = var59[var14Lifetime1];
            for (var16 = 0; var16 < var63.length; var16++) {
              var17 = var63[var16];
              stackIn_24_0Lifetime1 = ~var17;
              stackIn_24_1Lifetime1 = ~var11Lifetime1;
              if (stackIn_24_0Lifetime1 != stackIn_24_1Lifetime1) {
                var18 = var5[var17 * 3] + var5[var11Lifetime1 * 3] - 2.0 * var5[var14Lifetime1 * 3];
                var20 = var5[3 * var14Lifetime1] - var5[var11Lifetime1 * 3];
                var22 = -(var5[1 + 3 * var14Lifetime1] * 2.0) + (var5[3 * var11Lifetime1 + 1] + var5[1 + 3 * var17]);
                var24 = -var5[var11Lifetime1 * 3 + 1] + var5[var14Lifetime1 * 3 + 1];
                var26 = var5[2 + 3 * var11Lifetime1] + var5[var17 * 3 + 2] - 2.0 * var5[3 * var14Lifetime1 + 2];
                var28 = var5[var14Lifetime1 * 3 + 2] - var5[var11Lifetime1 * 3 + 2];
                var30 = -2.0 / (var28 * var26 + (var18 * var20 + var22 * var24));
                var32 = var5[var14Lifetime1 * 3] + var18 * var30;
                var34 = var5[var14Lifetime1 * 3 + 1] + var22 * var30;
                var36 = var26 * var30 + var5[2 + 3 * var14Lifetime1];
                if (param1) {
                  var6 = (double)param0 / Math.sqrt(var36 * var36 + (var32 * var32 + var34 * var34));
                }
                var38 = this.addRoundedVertex(var32 * var6, var36 * var6, var6 * var34, (byte) -116);
                var64 = new double[3];
                VectorMath3D.crossProductSecondByFirst(var5, 3 * var14Lifetime1, var5, 3 * var11Lifetime1, var64, 0);
                var40 = var34 * var64[1] + var32 * var64[0] + var64[2] * var36;
                if (var40 > 0.0) {
                  discarded$4 = this.findOrAddTriangle(var14Lifetime1, var38, 0, var11Lifetime1, false, 127);
                } else {
                  discarded$5 = this.findOrAddTriangle(var38, var14Lifetime1, 0, var11Lifetime1, false, 127);
                }
              }
            }
            var13++;
          }
        }
        var11Lifetime2 = 0;
        while (true) {
          stackIn_40_0 = this.field_f;
          stackIn_40_1 = var11Lifetime2;
          if (stackIn_40_0 <= stackIn_40_1) {
            return;
          }
          var12 = 0;
          var13Lifetime1 = 0;
          while (var13Lifetime1 < this.faceCount) {
            stackIn_50_0 = ~this.faceVertexA[var13Lifetime1];
            stackIn_50_1 = ~var11Lifetime2;
            if (stackIn_50_0 == stackIn_50_1 ||
              this.faceVertexB[var13Lifetime1] == var11Lifetime2 ||
              var11Lifetime2 == this.faceVertexC[var13Lifetime1]) {
              var12++;
            }
            var13Lifetime1++;
          }
          stackIn_50_0Lifetime1 = ~var12;
          stackIn_50_1Lifetime1 = -6;
          if (stackIn_50_0Lifetime1 == stackIn_50_1Lifetime1) {
            for (var13Lifetime1Lifetime1 = 0; this.faceCount > var13Lifetime1Lifetime1; var13Lifetime1Lifetime1++) {
              stackIn_40_0Lifetime1 = this.faceVertexA[var13Lifetime1Lifetime1];
              stackIn_40_1Lifetime1 = var11Lifetime2;
              if (stackIn_40_0Lifetime1 == stackIn_40_1Lifetime1 ||
                var11Lifetime2 == this.faceVertexB[var13Lifetime1Lifetime1] ||
                var11Lifetime2 == this.faceVertexC[var13Lifetime1Lifetime1]) {
                this.field_m[var13Lifetime1Lifetime1] = (short)32;
              }
            }
          }
          var11Lifetime2++;
        }
    }

    private final int findOrAddTriangle(int param0, int param1, int param2, int param3, boolean param4, int param5) {
        int discarded$1 = 0;
        int var7;
        int var8;
        var8 = Torquing.field_u;
        var7 = 0;
        if (param4) {
          discarded$1 = this.findOrAddTriangle(-98, 102, 31, -9, false, 113);
        }
        while (true) {
          if (var7 >= this.faceCount) {
            return super.addFace(param3, param0, param1, (byte)param2, (byte) -1, (short)param5, (short) -1);
          }
          if ((param3 != this.faceVertexA[var7] ||
            param0 != this.faceVertexB[var7] ||
            param1 != this.faceVertexC[var7]) &&
            (param3 != this.faceVertexB[var7] ||
            param0 != this.faceVertexC[var7] ||
            this.faceVertexA[var7] != param1) &&
            (param3 != this.faceVertexC[var7] ||
            this.faceVertexA[var7] != param0 ||
            this.faceVertexB[var7] != param1)) {
            var7++;
            continue;
          }
          break;
        }
        return var7;
    }

    static {
        field_S = 0;
        field_U = "Creating a Jagex account is simple and free. Your account will remember your progress, highscores and achievements in every game. You can also use it to play some of our multiplayer games - and Jagex's other games!<br><br><col=2164A2>Please note - if you have a RuneScape account, you can click 'Go Back' and use your existing account to log in!</col>";
        field_V = new long[32];
        field_O = new double[8][8];
    }
}
