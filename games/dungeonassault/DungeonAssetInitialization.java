/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class DungeonAssetInitialization {
    static java.math.BigInteger field_d;
    static TexturedTitleSprite[] field_e;
    static String field_a;
    static RgbSprite field_f;
    static String field_b;
    static int field_c;
    static int[] field_g;

    final static void drawHalfBlendedTriangle(int param0, int param1, int param2, int param3, int param4, int param5, int param6, int param7) {
        int var9;
        var9 = DungeonAssault.field_K;
        if (param3 >= param7) {
          if (param3 < param6) {
            QueuedBinaryServiceSubmission.rasterizeHalfBlendedTriangle(param7, SoftwareRasterizer.field_b, param5, param6, param1, param3, param0, param2, 16);
          } else {
            if (param6 > param7) {
              QueuedBinaryServiceSubmission.rasterizeHalfBlendedTriangle(param7, SoftwareRasterizer.field_b, param5, param3, param2, param6, param0, param1, 16);
            } else {
              QueuedBinaryServiceSubmission.rasterizeHalfBlendedTriangle(param6, SoftwareRasterizer.field_b, param5, param3, param0, param7, param2, param1, 16);
            }
          }
        } else {
          if (param7 < param6) {
            QueuedBinaryServiceSubmission.rasterizeHalfBlendedTriangle(param3, SoftwareRasterizer.field_b, param5, param6, param0, param7, param1, param2, 16);
          } else {
            if (param3 >= param6) {
              QueuedBinaryServiceSubmission.rasterizeHalfBlendedTriangle(param6, SoftwareRasterizer.field_b, param5, param7, param1, param3, param2, param0, 16);
            } else {
              QueuedBinaryServiceSubmission.rasterizeHalfBlendedTriangle(param3, SoftwareRasterizer.field_b, param5, param7, param2, param6, param1, param0, 16);
            }
          }
        }
        if (param4 == 29108) {
          return;
        }
        DungeonAssetInitialization.correctedCurrentTimeMillis(114);
    }

    final static void openLoadingProgressOverlay(int param0) {
        LoginCredentials.showLoginProgressNotice(true);
        DungeonFrameDrawing.setClientOverlayStage(param0 ^ 61, param0);
    }

    final static void loadStartupLogoMeshesAndMaterials(int param0, ResourceArchive param1) {
        int var3 = 0;
        int var4 = 0;
        TriangleMesh var5 = null;
        int[] var6 = null;
        int var7 = 0;
        CipherPacketBuffer var8 = null;
        int var9 = 0;
        CipherPacketBuffer var10 = null;
        RuntimeException stackIn_12_0 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        int var4Lifetime1;
        var7 = DungeonAssault.field_K;
        try {
          if (param0 != 31913) {
            field_b = (String) null;
          }
          var8 = new CipherPacketBuffer(param1.getFileByName("logo.fo3d", "", (byte) -113));
          var10 = var8;
          var3 = var10.readUnsignedByte(true);
          var10.beginBitAccess(false);
          UsernameLoginCredentials.field_n = IndexedSpriteState.decodeStartupLogoMaterials(var10, (byte) -128);
          RaiderRecruitmentScreen.field_w = new TriangleMesh[var3];
          MasteryOrbWidget.field_R = new int[var3][];
          for (var4 = 0; var3 > var4; var4++) {
            RaiderRecruitmentScreen.field_w[var4] = LogoMeshDecoder.decodeLogoTriangleMesh(false, var8);
          }
          var10.endBitAccess((byte) 32);
          var9 = 0;
          var4Lifetime1 = var9;
          while (var9 < var3) {
            var5 = RaiderRecruitmentScreen.field_w[var9];
            var5.scaleVertices(1, false, 6, 6, 6);
            var5.computeMeshBoundsIfNeeded((byte) -127);
            var6 = new int[]{var5.field_H + var5.field_i >> 1, var5.field_p + var5.field_M >> 1, var5.field_a + var5.field_b >> 1};
            MasteryOrbWidget.field_R[var9] = var6;
            var5.translateVerticesFromIndex(0, -var6[0], -var6[2], -var6[1]);
            var9++;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_12_0 = var2;
          stackIn_12_1 = new StringBuilder().append("kd.E(").append(param0).append(',');
          if (param1 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_12_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(')').toString());
        }
    }

    final static void registerDungeonRoomTypes(int param0) {
        TextLayout.registerDungeonRoomType(false, 0, 0, 0, 0, 0, 0, 0, 0, new int[][]{}, 0, false, 0);
        TextLayout.registerDungeonRoomType(false, 0, 0, 1, 0, 0, 0, 0, 0, new int[][]{}, 0, false, 0);
        TextLayout.registerDungeonRoomType(false, 0, 0, 2, 0, 0, 0, 0, 0, new int[][]{}, 0, true, 0);
        TextLayout.registerDungeonRoomType(false, 0, 0, 3, 0, 0, 0, 0, param0 ^ 0, new int[][]{}, 0, false, 0);
        TextLayout.registerDungeonRoomType(false, 0, 0, 5, 1, 1, 0, 100, 0, new int[][]{}, 0, false, 1);
        TextLayout.registerDungeonRoomType(true, 0, 0, 4, 4, 1, 0, 200, param0 ^ 0, new int[][]{new int[]{11}}, 0, false, 1);
        TextLayout.registerDungeonRoomType(true, 0, 0, 6, 2, 1, 1, 300, 0, new int[][]{new int[]{1, 1}}, 3500, false, 2);
        TextLayout.registerDungeonRoomType(true, 0, 0, 7, 6, 1, 0, 500, 0, new int[][]{new int[]{11}}, 7500, false, 3);
        TextLayout.registerDungeonRoomType(false, 0, 0, 8, 3, 1, 1, 600, param0 ^ 0, new int[][]{new int[]{13}}, 11000, false, 4);
        TextLayout.registerDungeonRoomType(true, 0, 0, 9, 4, 1, 0, 800, 0, new int[][]{new int[]{1, 1}}, 16000, false, 3);
        TextLayout.registerDungeonRoomType(true, 0, 0, 11, 3, 1, 1, 1100, 0, new int[][]{}, 20000, true, 7);
        TextLayout.registerDungeonRoomType(true, 6, 8, 21, 5, 2, 1, 1400, param0 ^ 0, new int[][]{new int[]{15}}, 27500, false, 0);
        TextLayout.registerDungeonRoomType(true, 6, 0, 12, 6, 1, 0, 1500, 0, new int[][]{new int[]{14}}, 32000, true, 4);
        TextLayout.registerDungeonRoomType(true, 0, 0, 13, 7, 1, 1, 1800, 0, new int[][]{new int[]{1, 3}}, 39000, false, 7);
        TextLayout.registerDungeonRoomType(false, 0, 0, 10, 8, 1, 2, 2200, 0, new int[][]{new int[]{11}, new int[]{12}}, 55000, true, 4);
        TextLayout.registerDungeonRoomType(false, 0, 0, 14, 6, 1, 3, 2300, 0, new int[][]{}, 65000, true, 8);
        TextLayout.registerDungeonRoomType(false, 0, 0, 35, 2, 3, 0, 100, param0 + 0, new int[][]{new int[]{9, 1}}, 0, false, 0);
        TextLayout.registerDungeonRoomType(false, 0, 0, 36, 0, 3, 1, 1100, 0, new int[][]{new int[]{10}, new int[]{8, 2}}, 23000, false, 6);
        TextLayout.registerDungeonRoomType(false, 0, 0, 37, 9, 3, -1, 2200, 0, new int[][]{new int[]{9, 3}}, 60000, false, 0);
        TextLayout.registerDungeonRoomType(true, 1, 1, 15, 1, 2, 0, 100, 0, new int[][]{}, 0, false, 1);
        TextLayout.registerDungeonRoomType(true, 1, 1, 16, 2, 2, 0, 200, 0, new int[][]{new int[]{0, 1}}, 0, false, 0);
        TextLayout.registerDungeonRoomType(true, 2, 2, 17, 1, 2, 1, 300, 0, new int[][]{}, 4500, false, 1);
        TextLayout.registerDungeonRoomType(true, 2, 1, 25, 3, 2, param0, 350, 0, new int[][]{}, 5500, false, 1);
        TextLayout.registerDungeonRoomType(true, 2, 3, 18, 1, 2, 0, 400, param0 ^ 0, new int[][]{}, 6500, false, 1);
        TextLayout.registerDungeonRoomType(true, 2, 3, 24, 3, 2, 1, 500, 0, new int[][]{new int[]{0, 1}, new int[]{1, 1}}, 8500, false, 1);
        TextLayout.registerDungeonRoomType(true, 2, 3, 19, 1, 2, 0, 600, 0, new int[][]{}, 9500, false, 4);
        TextLayout.registerDungeonRoomType(true, 2, 4, 20, 3, 2, 0, 700, 0, new int[][]{new int[]{2}}, 11500, false, 0);
        TextLayout.registerDungeonRoomType(true, 5, 2, 23, 4, 2, -1, 800, 0, new int[][]{new int[]{5, 2}}, 12500, false, 3);
        TextLayout.registerDungeonRoomType(true, 2, 2, 27, 5, 2, 0, 850, param0 ^ 0, new int[][]{new int[]{0, 2}}, 14000, false, 2);
        TextLayout.registerDungeonRoomType(true, 3, 5, 30, 1, 2, -1, 900, 0, new int[][]{}, 18000, true, 4);
        TextLayout.registerDungeonRoomType(true, 5, 4, 28, 2, 2, 1, 1100, 0, new int[][]{new int[]{5, 2}, new int[]{0, 1}}, 21500, false, 6);
        TextLayout.registerDungeonRoomType(true, 6, 6, 31, 2, 2, 1, 1200, 0, new int[][]{}, 24500, true, 0);
        TextLayout.registerDungeonRoomType(true, 6, 2, 29, 4, 2, -1, 1300, 0, new int[][]{}, 26000, true, 6);
        TextLayout.registerDungeonRoomType(true, 4, 8, 26, 7, 2, 0, 1400, 0, new int[][]{new int[]{17}}, 30000, false, 0);
        TextLayout.registerDungeonRoomType(true, 7, 7, 22, 1, 2, 1, 1800, 0, new int[][]{new int[]{1, 2}}, 35000, false, 1);
        TextLayout.registerDungeonRoomType(true, 5, 4, 32, 7, 2, 1, 1900, 0, new int[][]{new int[]{6}}, 42000, true, 4);
        TextLayout.registerDungeonRoomType(true, 9, 5, 33, 8, 2, 2, 2200, 0, new int[][]{}, 62000, true, 5);
        TextLayout.registerDungeonRoomType(true, 10, 6, 34, 10, 2, 3, 3000, param0 + 0, new int[][]{new int[]{7}}, 70000, true, 5);
    }

    public static void clearStaticReferences(byte param0) {
        field_g = null;
        field_d = null;
        field_e = null;
        field_f = null;
        field_a = null;
        field_b = null;
        if (param0 > -43) {
          field_d = (java.math.BigInteger) null;
        }
    }

    final synchronized static long correctedCurrentTimeMillis(int param0) {
        long var1 = System.currentTimeMillis();
        if (var1 < IndexedSpriteState.field_f) {
          WidgetTransitionPhase.field_c = WidgetTransitionPhase.field_c + (-var1 + IndexedSpriteState.field_f);
          if (param0 == -2456) {
            IndexedSpriteState.field_f = var1;
            return WidgetTransitionPhase.field_c + var1;
          }
          DungeonAssetInitialization.registerDungeonRoomTypes(-64);
          IndexedSpriteState.field_f = var1;
          return WidgetTransitionPhase.field_c + var1;
        }
        if (param0 != -2456) {
          DungeonAssetInitialization.registerDungeonRoomTypes(-64);
          IndexedSpriteState.field_f = var1;
          return WidgetTransitionPhase.field_c + var1;
        }
        IndexedSpriteState.field_f = var1;
        return WidgetTransitionPhase.field_c + var1;
    }

    static {
        field_d = new java.math.BigInteger("6757747274818513864204534133465045479284128469717186816691454417744823753827902036844748836683348383638677747113757906301249837209713747402067689777172847");
        field_b = "Just play";
        field_a = "Fullscreen";
        field_g = new int[4];
    }
}
