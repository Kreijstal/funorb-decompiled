/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LogoMeshDecoder {
    static String field_g;
    static RgbSprite field_c;
    static RgbSprite field_e;
    static String field_a;
    static String field_b;
    static String field_d;
    static String field_f;

    final static void refreshDungeonRoomSprites(int param0) {
        int var1_int = 0;
        DungeonTileState var2 = null;
        int var3 = 0;
        HuffmanDecoder var4 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        DungeonTileState var2Lifetime1;
        var3 = DungeonAssault.field_K;
        try {
          if (param0 != 16) {
            var4 = (HuffmanDecoder) null;
            LogoMeshDecoder.setChatHuffmanCodec((byte) 115, (HuffmanDecoder) null);
          }
          for (var1_int = 0; var1_int < 49; var1_int++) {
            var2 = DungeonRoomPreviewState.field_c[var1_int];
            if (var2 != null) {
              var2.field_f = DungeonAssaultScreen.createRoomStatAndStatusIndicators(var2, false, false, 0);
            }
            var2Lifetime1 = DungeonProfileState.field_d.field_L[var1_int];
            if (var2Lifetime1 != null) {
              var2Lifetime1.field_f = DungeonAssaultScreen.createRoomStatAndStatusIndicators(var2Lifetime1, false, false, 0);
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) var1), "df.A(" + param0 + ')');
        }
    }

    final static int getMinutesSinceGameEpoch(byte param0) {
        if (param0 != -38) {
          return -45;
        }
        return (int)(-16912800L + DungeonAssetInitialization.correctedCurrentTimeMillis(-2456) / 60000L);
    }

    final static TriangleMesh decodeLogoTriangleMesh(boolean param0, CipherPacketBuffer param1) {
        int var7 = 0;
        TriangleMesh stackIn_27_0 = null;
        RuntimeException stackIn_30_0 = null;
        StringBuilder stackIn_30_1 = null;
        String stackIn_31_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        TriangleMesh var5 = null;
        int var6 = 0;
        int var8 = 0;
        var8 = DungeonAssault.field_K;
        try {
          var2_int = param1.readBits(114, 8);
          if (0 < var2_int) {
            throw new IllegalStateException("" + var2_int);
          }
          var3 = ArchiveChecksumSupport.readBooleanBit(param1, -123) ? 1 : 0;
          var4 = ArchiveChecksumSupport.readBooleanBit(param1, 90) ? 1 : 0;
          var5 = new TriangleMesh();
          var5.field_B = (short)param1.readBits(-101, 16);
          var5.field_L = MeshCoordinateDecoding.readPackedShortArray(param1, var5.field_L, (byte) 31, 16);
          var5.field_S = MeshCoordinateDecoding.readPackedShortArray(param1, var5.field_S, (byte) 31, 16);
          var5.field_z = MeshCoordinateDecoding.readPackedShortArray(param1, var5.field_z, (byte) 31, 16);
          var5.field_h = (short)param1.readBits(-43, 16);
          var5.field_A = MeshCoordinateDecoding.readPackedShortArray(param1, var5.field_A, (byte) 31, 16);
          var5.field_x = MeshCoordinateDecoding.readPackedShortArray(param1, var5.field_x, (byte) 31, 16);
          var5.field_N = MeshCoordinateDecoding.readPackedShortArray(param1, var5.field_N, (byte) 31, 16);
          if (param0) {
            field_a = (String) null;
          }
          if (var3 != 0) {
            var5.field_c = (short)param1.readBits(-79, 16);
            var5.field_d = MeshCoordinateDecoding.readPackedShortArray(param1, var5.field_d, (byte) 31, 16);
            var5.field_P = MeshCoordinateDecoding.readPackedShortArray(param1, var5.field_P, (byte) 31, 16);
            var5.field_v = MeshCoordinateDecoding.readPackedShortArray(param1, var5.field_v, (byte) 31, 16);
            var5.field_e = MeshCoordinateDecoding.readPackedShortArray(param1, var5.field_e, (byte) 31, 16);
            var5.field_s = MeshCoordinateDecoding.readPackedShortArray(param1, var5.field_s, (byte) 31, 16);
            var5.field_F = MeshCoordinateDecoding.readPackedShortArray(param1, var5.field_F, (byte) 31, 16);
          }
          if (var4 != 0) {
            param1.readBits(-97, 16);
            var5.field_t = MeshCoordinateDecoding.readPackedShortArray(param1, var5.field_t, (byte) 31, 16);
            var5.field_Q = MeshCoordinateDecoding.readPackedShortArray(param1, var5.field_Q, (byte) 31, 16);
            var5.field_I = MeshCoordinateDecoding.readPackedShortArray(param1, var5.field_I, (byte) 31, 16);
            var5.field_n = MeshCoordinateDecoding.readPackedShortArray(param1, var5.field_n, (byte) 31, 16);
            var5.field_C = MeshCoordinateDecoding.readPackedShortArray(param1, var5.field_C, (byte) 31, 16);
          }
          if (ArchiveChecksumSupport.readBooleanBit(param1, -120)) {
            var5.field_o = MeshCoordinateDecoding.readPackedShortArray(param1, var5.field_o, (byte) 31, 16);
          }
          if (ArchiveChecksumSupport.readBooleanBit(param1, 95)) {
            var5.field_y = DungeonWidget.readPackedByteArray(param1, false, 16, var5.field_y);
            var6 = 0;
            for (var7 = 0; var7 < var5.field_y.length; var7++) {
              if (var6 < (255 & var5.field_y[var7])) {
                var6 = var5.field_y[var7] & 255;
              }
            }
            if (var6 == 0) {
              var5.field_y = null;
            } else {
              var5.field_w = (byte)(1 + var6);
            }
          }
          stackIn_27_0 = var5;
          return stackIn_27_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_30_0 = var2;
          stackIn_30_1 = new StringBuilder().append("df.E(").append(param0).append(',');
          if (param1 == null) {
            stackIn_31_2 = "null";
          } else {
            stackIn_31_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_30_0), ((StringBuilder) (Object) stackIn_30_1).append(stackIn_31_2).append(')').toString());
        }
    }

    final static void setChatHuffmanCodec(byte param0, HuffmanDecoder param1) {
        try {
          TriangleMesh.field_G = param1;
          if (param0 != 11) {
            CipherPacketBuffer var3 = (CipherPacketBuffer) null;
            LogoMeshDecoder.decodeLogoTriangleMesh(true, (CipherPacketBuffer) null);
          }
        } catch (RuntimeException runtimeException) {
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) runtimeException), "df.C(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    public static void clearStaticReferences(int param0) {
        field_d = null;
        field_b = null;
        field_g = null;
        field_f = null;
        field_e = null;
        if (param0 != 255) {
          CipherPacketBuffer var2 = (CipherPacketBuffer) null;
          LogoMeshDecoder.decodeLogoTriangleMesh(true, (CipherPacketBuffer) null);
        }
        field_c = null;
        field_a = null;
    }

    static {
        field_g = "Necromancer";
        field_b = "<col=FF0000>Attack -1, Defence -1</col>";
        field_d = "Orb of Brilliance";
        field_a = "Change display name";
        field_f = "The larger and better trained saurus warriors are far superior in combat than their smaller brethren, using their innate agility to ensure success against all foes.";
    }
}
