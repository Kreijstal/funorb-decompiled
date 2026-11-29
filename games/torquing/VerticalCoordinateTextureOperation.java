/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class VerticalCoordinateTextureOperation extends TextureOperation {
    static IntrusiveDeque field_t;
    static MeshVertexCapacitySupport field_s;
    static MeshVertexCapacitySupport field_u;

    public static void clearDeclaredStaticReferences(byte param0) {
        if (param0 <= 104) {
          field_s = (MeshVertexCapacitySupport) null;
        }
        field_t = null;
        field_s = null;
        field_u = null;
    }

    final int[] getMonochromeRow(byte param0, int param1) {
        if (param0 <= 86) {
          field_s = (MeshVertexCapacitySupport) null;
        }
        int[] var4 = this.field_l.getRow(param1, 25657);
        int[] var3 = var4;
        if (this.field_l.field_b) {
          ArrayBlockSupport.fillInts(var4, 0, AccountValidationSupport.field_c, ByteStorage.field_a[param1]);
        }
        return var4;
    }

    public VerticalCoordinateTextureOperation() {
        super(0, true);
    }

    final static void drawStartupLogoMeshes(int param0) {
        int var15 = 0;
        int var17_int = 0;
        int var18 = 0;
        int var1_int = 0;
        int[] var2 = null;
        int var3 = 0;
        VertexMesh var4_ref_of = null;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10_int = 0;
        double var10 = 0.0;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        int var14 = 0;
        int var16 = 0;
        int var19 = 0;
        int[] var20 = null;
        int[] var21 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        VertexMesh var17 = null;
        int var3Lifetime1;
        int var5Lifetime1;
        int var6Lifetime1;
        int var7Lifetime1;
        int var8Lifetime1;
        int var9Lifetime1;
        double var10Lifetime1;
        int var12Lifetime1;
        int var13Lifetime1;
        var19 = Torquing.field_u;
        try {
          TextureSampleOperation.field_t = new int[]{0, 0, -8144, 65536, 0, 0, 0, -65536, 0, 0, 0, 65536};
          var1_int = MenuSelectionInput.field_a.length;
          var21 = new int[var1_int];
          var20 = var21;
          var2 = var20;
          for (var3 = 0; var1_int > var3; var3++) {
            var4_ref_of = MenuSelectionInput.field_a[var3];
            var4_ref_of.computeBounds(32767);
            EmailFormatValidator.setLogoPieceTransform(-105, var3);
            var5 = var4_ref_of.field_A + var4_ref_of.field_g >> 1;
            var6 = var4_ref_of.field_H + var4_ref_of.field_x >> 1;
            var7 = var4_ref_of.field_p + var4_ref_of.field_e >> 1;
            var8 = TextureSampleOperation.field_t[9] >> 2;
            var9 = TextureSampleOperation.field_t[10] >> 2;
            var10_int = TextureSampleOperation.field_t[11] >> 2;
            var11 = var10_int * HslAdjustTextureOperation.field_B[5] + (HslAdjustTextureOperation.field_B[4] * var9 + HslAdjustTextureOperation.field_B[3] * var8) >> 14;
            var12 = var9 * HslAdjustTextureOperation.field_B[7] + HslAdjustTextureOperation.field_B[6] * var8 + HslAdjustTextureOperation.field_B[8] * var10_int >> 14;
            var13 = var10_int * HslAdjustTextureOperation.field_B[11] + HslAdjustTextureOperation.field_B[10] * var9 + HslAdjustTextureOperation.field_B[9] * var8 >> 14;
            var2[var3] = var11 * var5 + var12 * var6 + var7 * var13 >> 16;
          }
          var3Lifetime1 = TextureSampleOperation.field_t[9] >> 8;
          var4 = TextureSampleOperation.field_t[10] >> 8;
          var5Lifetime1 = TextureSampleOperation.field_t[11] >> 8;
          var6Lifetime1 = SingleChildWidgetContainer.field_z << 4;
          var7Lifetime1 = 0;
          var8Lifetime1 = IncomingPacketSupport.sampleFixedPointSine((byte) 127, var6Lifetime1) >> 8;
          var9Lifetime1 = SocketConnector.sampleFixedPointCosine(2048, var6Lifetime1) >> 8;
          if (NoisePermutationEntry.field_t != -1 &&
            -1 != QuickChatParameterKind.field_e) {
            var9Lifetime1 = -128;
            var7Lifetime1 = -320 + NoisePermutationEntry.field_t;
            var8Lifetime1 = -QuickChatParameterKind.field_e + 240;
          }
          var10 = 256.0 / Math.sqrt((double)(var9Lifetime1 * var9Lifetime1 + (var8Lifetime1 * var8Lifetime1 + var7Lifetime1 * var7Lifetime1)));
          var9Lifetime1 = (int)((double)var9Lifetime1 * var10);
          var8Lifetime1 = (int)((double)var8Lifetime1 * var10);
          var7Lifetime1 = (int)((double)var7Lifetime1 * var10);
          var12Lifetime1 = var7Lifetime1 - var3Lifetime1;
          var13Lifetime1 = -var4 + var8Lifetime1;
          var14 = -var5Lifetime1 + var9Lifetime1;
          if (param0 < 93) {
            return;
          }
          var10Lifetime1 = 256.0 / Math.sqrt((double)(var14 * var14 + (var12Lifetime1 * var12Lifetime1 + var13Lifetime1 * var13Lifetime1)));
          var13Lifetime1 = (int)((double)var13Lifetime1 * var10Lifetime1);
          var12Lifetime1 = (int)((double)var12Lifetime1 * var10Lifetime1);
          var14 = (int)((double)var14 * var10Lifetime1);
          for (var15 = 0; MenuSelectionInput.field_a.length > var15; var15++) {
            var16 = 0;
            for (var17_int = 1; var17_int < MenuSelectionInput.field_a.length; var17_int++) {
              if (var21[var16] < var21[var17_int]) {
                var16 = var17_int;
              }
            }
            var21[var16] = -2147483648;
            var17 = MenuSelectionInput.field_a[var16];
            EmailFormatValidator.setLogoPieceTransform(-127, var16);
            for (var18 = 0; 3 > var18; var18++) {
              HslAdjustTextureOperation.field_B[var18] = HslAdjustTextureOperation.field_B[var18] + MembershipTextResources.field_d[var15][var18];
            }
            IntHashTable.projectMeshAndBucketFaces(var17, (byte) -77, false, TextureSampleOperation.field_t, HslAdjustTextureOperation.field_B, true, false);
            RandomBlockTextureOperation.drawLitMeshFaces(var7Lifetime1, var14, var17, var9Lifetime1, (byte) 126, var13Lifetime1, var12Lifetime1, var8Lifetime1);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) var1), "so.A(" + param0 + ')');
        }
    }

    static {
        field_t = new IntrusiveDeque();
        field_s = new MeshVertexCapacitySupport();
        field_u = new MeshVertexCapacitySupport();
    }
}
