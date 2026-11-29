/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MeshTextureMappingSupport {
    static int[] field_c;
    static Sprite[] field_a;
    static String field_b;

    final static int findOrAddTextureTriangle(int param0, int param1, int param2, MeshGeometry param3, int param4, int param5, int param6, int param7, int param8, int param9, int param10) {
        int var14 = 0;
        int fieldTemp$1 = 0;
        int[] var11 = null;
        RuntimeException var11_ref = null;
        int var15 = 0;
        int[] var16 = null;
        int[] var17 = null;
        int[] var20 = null;
        int[] var25 = null;
        int[] var26 = null;
        int stackIn_8_0 = 0;
        int stackIn_11_0 = 0;
        RuntimeException stackIn_14_0 = null;
        StringBuilder stackIn_14_1 = null;
        String stackIn_15_2 = null;
        RuntimeException decompiledCaughtException = null;
        var15 = Torquing.field_u;
        try {
          ConstantColorTextureOperation.field_x[0] = param3.field_M[param7];
          ConstantColorTextureOperation.field_x[1] = param3.field_M[param0];
          ConstantColorTextureOperation.field_x[2] = param3.field_M[param1];
          LogoIntroResources.field_e[0] = param3.field_B[param7];
          LogoIntroResources.field_e[1] = param3.field_B[param0];
          LogoIntroResources.field_e[2] = param3.field_B[param1];
          DirectByteStorage.field_e[0] = param3.field_E[param7];
          DirectByteStorage.field_e[1] = param3.field_E[param0];
          DirectByteStorage.field_e[2] = param3.field_E[param1];
          GameKeyHandler.field_d[2] = param4;
          GameKeyHandler.field_d[1] = param2;
          GameKeyHandler.field_d[0] = param5;
          AccountNameAvailabilityValidator.field_p[1] = param8;
          AccountNameAvailabilityValidator.field_p[0] = param10;
          AccountNameAvailabilityValidator.field_p[2] = param6;
          TextureProjectionBasis.computeTextureBasis(ConstantColorTextureOperation.field_x, LogoIntroResources.field_e, DirectByteStorage.field_e, GameKeyHandler.field_d, AccountNameAvailabilityValidator.field_p);
          MeshVertexCapacitySupport.ensureMeshVertexCapacity(param3, -19729, 3);
          var20 = TextureProjectionBasis.field_b;
          var17 = var20;
          var16 = var17;
          var11 = var16;
          var25 = TextureProjectionBasis.field_c;
          var26 = TextureProjectionBasis.field_a;
          param7 = param3.findOrAddVertex(var20[0], var25[0], var26[0]);
          param0 = param3.findOrAddVertex(var20[param9], var25[1], var26[1]);
          param1 = param3.findOrAddVertex(var20[2], var25[2], var26[2]);
          for (var14 = 0; var14 < param3.field_k; var14++) {
            if (param7 == param3.field_u[var14] &&
              param0 == param3.field_n[var14] &&
              param3.field_x[var14] == param1) {
              stackIn_8_0 = var14;
              return stackIn_8_0;
            }
          }
          param3.field_s[param3.field_k] = (byte) 0;
          param3.field_u[param3.field_k] = (short)param7;
          param3.field_n[param3.field_k] = (short)param0;
          param3.field_x[param3.field_k] = (short)param1;
          fieldTemp$1 = param3.field_k;
          param3.field_k = param3.field_k + 1;
          stackIn_11_0 = fieldTemp$1;
          return stackIn_11_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var11_ref = decompiledCaughtException;
          stackIn_14_0 = var11_ref;
          stackIn_14_1 = new StringBuilder().append("dj.B(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) stackIn_14_0), ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(',').append(param4).append(',').append(param5).append(',').append(param6).append(',').append(param7).append(',').append(param8).append(',').append(param9).append(',').append(param10).append(')').toString());
        }
    }

    public static void clearStaticReferences(byte param0) {
        field_c = null;
        field_b = null;
        if (param0 != -62) {
          field_c = (int[]) null;
        }
        field_a = null;
    }

    static {
        field_c = new int[8192];
        field_b = "Passwords must be between 5 and 20 characters long";
    }
}
