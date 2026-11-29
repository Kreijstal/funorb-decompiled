/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class MeshDataBase {
    static LoginCredentialKind field_d;
    static int field_b;
    static String field_a;
    static int field_c;
    static IndexedSprite[] field_e;

    final static ChatMessage readChatMessage(int param0, boolean param1) {
        boolean stackIn_3_0 = false;
        int stackIn_9_0 = 0;
        int[] stackIn_25_0 = null;
        Throwable decompiledCaughtException = null;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        Exception var6 = null;
        int var7 = 0;
        IsaacPacketBuffer var8 = null;
        QuickChatPhrase var9 = null;
        var7 = Torquing.field_u;
        var8 = ScaledVectorShape.field_d;
        var3 = var8.readUnsignedByte((byte) -101);
        stackIn_3_0 = ((var3 & 128) != 0);
        ArchiveIndex.field_a = stackIn_3_0;
        NoisePermutationEntry.field_u = var3 & 127;
        FullscreenNoticeType.field_a = var8.readUnsignedByte((byte) -101);
        ReflectionCheckRequest.field_r = var8.readLong(9);
        if (NoisePermutationEntry.field_u != 2) {
          RasterState.field_n = 0;
          ShapeLineRasterizer.field_b = 0;
        } else {
          RasterState.field_n = var8.readUnsignedShort(7088);
          ShapeLineRasterizer.field_b = var8.readUnsignedMedium((byte) 62);
        }
        stackIn_9_0 = (var8.readUnsignedByte((byte) -101) != 1) ? 0 : 1;
        var4 = stackIn_9_0;
        TextureMetadata.field_c = var8.readString((byte) 125);
        if (var4 == 0) {
          TranslucentSpriteLayer.field_m = TextureMetadata.field_c;
        } else {
          TranslucentSpriteLayer.field_m = var8.readString((byte) 119);
        }
        if (NoisePermutationEntry.field_u == 1) {
          var8.readUnsignedShort(7088);
          var8.readString((byte) 125);
        } else {
          if (NoisePermutationEntry.field_u == 4) {
            var8.readUnsignedShort(7088);
            var8.readString((byte) 125);
          }
        }
        if (param0 != -11936) {
          field_c = -78;
        }
        if (!param1) {
          NanoFrameTimer.field_m = Torquing.readCompressedChatText(26657, 80, var8);
          DelegatingCanvas.field_a = null;
          return new ChatMessage(param1);
        }
        var5 = var8.readUnsignedShort(param0 ^ -13616);
        try {
          var9 = VoronoiTextureOperation.field_C.getPhrase(var5, 32767);
          NanoFrameTimer.field_m = var9.getPreviewText((byte) -127);
          if (!TranslucentSpriteLayer.field_m.equals(IntrusiveDequeCursor.field_e)) {
            stackIn_25_0 = var9.field_v;
          } else {
            stackIn_25_0 = null;
          }
          DelegatingCanvas.field_a = stackIn_25_0;
        } catch (java.lang.Exception decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = (Exception) (Object) decompiledCaughtException;
          ArchiveClientState.reportClientError("CC1", (Throwable) ((Object) var6), -9958);
          NanoFrameTimer.field_m = null;
          DelegatingCanvas.field_a = null;
          return new ChatMessage(param1);
        }
        return new ChatMessage(param1);
    }

    public static void clearStaticReferences(byte param0) {
        field_e = null;
        field_d = null;
        if (param0 >= -48) {
          field_e = (IndexedSprite[]) null;
          field_a = null;
          return;
        }
        field_a = null;
    }

    final static AccountServiceResult createAccountSuccessResult(int param0, boolean param1) {
        AccountServiceResult var2 = null;
        AccountServiceResult var2Lifetime1;
        if (param0 >= 6) {
          var2 = new AccountServiceResult(true);
          var2.field_g = param1 ? true : false;
          return var2;
        }
        field_a = (String) null;
        var2Lifetime1 = new AccountServiceResult(true);
        var2Lifetime1.field_g = param1 ? true : false;
        return var2Lifetime1;
    }

    static {
        field_d = new LoginCredentialKind(0);
        field_a = "Waiting for levels";
    }
}
