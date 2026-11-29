/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ReflectionCheckRequest extends IntrusiveNode {
    PlatformTask[] field_u;
    int[] field_q;
    byte[][][] field_o;
    PlatformTask[] field_n;
    int field_l;
    static int[] field_s;
    static String field_p;
    static long field_r;
    static IndexedSprite[] field_m;
    int[] field_k;
    int[] field_t;
    int field_j;

    final static void ensureMeshFaceCapacity(Model param0, int param1, int param2) {
        int var4 = 0;
        int var5 = 0;
        int[] var26 = null;
        int[] var17 = null;
        int[] var6 = null;
        int[] var27 = null;
        int[] var18 = null;
        int[] var7 = null;
        int[] var28 = null;
        int[] var19 = null;
        int[] var8 = null;
        byte[] var29 = null;
        byte[] var20 = null;
        byte[] var9 = null;
        byte[] var30 = null;
        byte[] var21 = null;
        byte[] var10 = null;
        short[] var31 = null;
        short[] var22 = null;
        short[] var11 = null;
        short[] var32 = null;
        short[] var23 = null;
        short[] var12 = null;
        MeshRenderCache var13 = null;
        byte[] var33 = null;
        byte[] var24 = null;
        byte[] var14 = null;
        short[] var34 = null;
        short[] var25 = null;
        short[] var15 = null;
        MeshGeometry var16 = param0.field_l;
        if (param1 != -27226) {
          return;
        }
        try {
          if (param2 + var16.faceCount > var16.faceVertexA.length) {
            var4 = var16.faceCount;
            var5 = 3 * (param2 + var4) / 2;
            var26 = new int[var5];
            var17 = var26;
            var6 = var17;
            var27 = new int[var5];
            var18 = var27;
            var7 = var18;
            var28 = new int[var5];
            var19 = var28;
            var8 = var19;
            var29 = new byte[var5];
            var20 = var29;
            var9 = var20;
            var30 = new byte[var5];
            var21 = var30;
            var10 = var21;
            var31 = new short[var5];
            var22 = var31;
            var11 = var22;
            ArrayBlockSupport.copyIntRange(var16.faceVertexA, 0, var26, 0, var4);
            var32 = new short[var5];
            var23 = var32;
            var12 = var23;
            ArrayBlockSupport.copyIntRange(var16.faceVertexB, 0, var27, 0, var4);
            ArrayBlockSupport.copyIntRange(var16.faceVertexC, 0, var28, 0, var4);
            ArrayBlockSupport.copyByteRange(var16.field_j, 0, var29, 0, var4);
            ArrayBlockSupport.copyByteRange(var16.field_D, 0, var30, 0, var4);
            ArrayBlockSupport.copy(var16.field_m, 0, var31, 0, var4);
            ArrayBlockSupport.copy(var16.field_A, 0, var32, 0, var4);
            var16.faceVertexC = var8;
            var16.faceVertexB = var7;
            var16.field_m = var11;
            var16.field_j = var9;
            var16.field_D = var10;
            var16.faceVertexA = var6;
            var16.field_A = var12;
            var13 = param0.field_q;
            if (var13.field_u != null) {
              var33 = new byte[var5];
              var24 = var33;
              var14 = var24;
              var34 = new short[var5];
              var25 = var34;
              var15 = var25;
              ArrayBlockSupport.copyByteRange(var13.field_u, 0, var33, 0, var4);
              ArrayBlockSupport.copy(var13.field_q, 0, var34, 0, var4);
              var13.field_u = var14;
              var13.field_q = var15;
            }
          }
        } catch (RuntimeException runtimeException) {
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) runtimeException), "pm.B(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ')');
        }
    }

    final static void refreshAccountDialogInput(byte param0) {
        if (param0 < 73) {
          return;
        }
        ShapeLineRasterizer.refreshDialogAndProgressState((byte) 84);
    }

    public static void clearStaticReferences(int param0) {
        if (param0 != 0) {
          return;
        }
        field_p = null;
        field_s = null;
        field_m = null;
    }

    ReflectionCheckRequest() {
    }

    static {
        field_p = "Please wait...";
        field_s = new int[8192];
    }
}
