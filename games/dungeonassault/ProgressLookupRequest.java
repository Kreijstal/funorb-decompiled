/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ProgressLookupRequest extends IntrusiveNode {
    int[] field_l;
    static QuickChatParameterType field_p;
    static int field_n;
    static String field_m;
    int field_j;
    static String field_k;
    static String field_i;
    static VolumeAdjustedMusicTrack field_o;

    final static Object storeBytes(boolean param0, boolean param1, byte[] param2) {
        DirectByteStorage var3 = null;
        RuntimeException var3_ref = null;
        byte[] var4 = null;
        DirectByteStorage stackIn_8_0 = null;
        byte[] stackIn_11_0 = null;
        byte[] stackIn_13_0 = null;
        RuntimeException stackIn_16_0 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param2 == null) {
            return null;
          }
          if (param0) {
            var4 = (byte[]) null;
            ProgressLookupRequest.storeBytes(false, true, (byte[]) null);
          }
          if (136 < param2.length) {
            var3 = new DirectByteStorage();
            ((ByteStorage) ((Object) var3)).setBytes(param2, 105);
            stackIn_8_0 = var3;
            return stackIn_8_0;
          }
          if (param1) {
            stackIn_13_0 = ScreenPoint.copyBytes((byte) 49, param2);
            return stackIn_13_0;
          }
          stackIn_11_0 = (byte[]) (param2);
          return stackIn_11_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_16_0 = var3_ref;
          stackIn_16_1 = new StringBuilder().append("kj.B(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_16_0), ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(')').toString());
        }
    }

    final static void sortAndLimitRankingsRows(int param0, int param1) {
        int var2_int = 0;
        int var3 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        var3 = DungeonAssault.field_K;
        try {
          DequeWidgetContainer.sortRankingsRowRange(SectorCacheStore.field_d, (byte) 93, DungeonGridDimensions.field_e, param1, param0, SoundCache.field_d, true);
          for (var2_int = 0; var2_int < SoundCache.field_d; var2_int++) {
            WhirlpoolHasher.field_k[param0 + var2_int] = var2_int;
          }
          DequeWidgetContainer.sortRankingsRowRange(OverlayActionState.field_d, (byte) -65, SingleChildWidgetContainer.field_B, param0, param0 + param0, SoundCache.field_d + param0, false);
          if (param0 < SoundCache.field_d) {
            SoundCache.field_d = param0;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) var2), "kj.C(" + param0 + ',' + param1 + ')');
        }
    }

    final static void drawLoadingProgressDialog(String param0, boolean param1, int param2, float param3) {
        try {
          if (null == MusicPatchPcmStream.field_r) {
            MusicPatchPcmStream.field_r = new ProgressDialog(IndexedParticleEmitter.field_w, DecodedSpritePixelBuffers.field_o);
            IndexedParticleEmitter.field_w.showDialog(MusicPatchPcmStream.field_r, -1);
          }
          MusicPatchPcmStream.field_r.setProgress(param1, param0, param3, (byte) 45);
          if (param2 != -2958) {
            ProgressLookupRequest.resetStaticState(93);
          }
          SoftwareRasterizer.clearRaster();
          ByteStorage.drawAccountOverlayWidgets(true, (byte) -106);
        } catch (RuntimeException runtimeException) {
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) runtimeException), "kj.A(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + param3 + ')');
        }
    }

    public static void resetStaticState(int param0) {
        field_m = null;
        field_p = null;
        field_o = null;
        if (param0 > -26) {
          field_n = -19;
        }
        field_k = null;
        field_i = null;
    }

    private ProgressLookupRequest() throws Throwable {
        throw new Error();
    }

    static {
        field_n = 0;
        field_m = "Loading extra data";
        field_p = new QuickChatParameterType(6, 0, 4, 2);
        field_k = "Checking";
        field_i = "A knight in very nasty-looking, black, skeletal armour, holding a shield with a skull on it and a magical sword. Through countless victorious battles, this raider has gained a mastery over death.";
    }
}
