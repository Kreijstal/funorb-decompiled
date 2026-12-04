/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class EmailLoginCredentials extends LoginCredentials {
    private String field_n;
    private String field_o;
    static int field_m;
    static String field_l;

    final void writeLoginCredentials(PacketBuffer param0, byte param1) {
        if (param1 >= -5) {
          return;
        }
        try {
          param0.writePrefixedString(2, this.field_o);
          param0.writeBase38String(this.field_n, (byte) 101);
        } catch (RuntimeException runtimeException) {
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) runtimeException), "vl.E(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final static String getAccountUsername(int param0) {
        if (DelegatingCanvas.field_f == WhirlpoolHasher.field_i) {
          return NodeHashTableIterator.field_i;
        }
        if (DelegatingCanvas.field_f == SpriteAnimationPlayer.field_d) {
          return GlowingOrbAnimation.field_o;
        }
        if (param0 != -29455) {
          EmailLoginCredentials.advanceDungeonProfileStage(32, (byte) 15);
          if (LinearSliderRenderer.field_b.hasCompleted(36)) {
            return DiskArchiveRequest.field_C;
          }
          return GlowingOrbAnimation.field_o;
        }
        if (LinearSliderRenderer.field_b.hasCompleted(36)) {
          return DiskArchiveRequest.field_C;
        }
        return GlowingOrbAnimation.field_o;
    }

    public static void clearStaticReferences(byte param0) {
        field_l = null;
        if (param0 > -51) {
          EmailLoginCredentials.advanceDungeonProfileStage(-115, (byte) 61);
        }
    }

    final static IndexedSprite[] buildDecodedIndexedSprites(int param0) {
        int var2 = 0;
        int var3 = DungeonAssault.field_K;
        IndexedSprite[] var1 = new IndexedSprite[CheckboxRenderer.field_d];
        for (var2 = 0; CheckboxRenderer.field_d > var2; var2++) {
          var1[var2] = new IndexedSprite(FindDragonDialog.field_x, DualLinkHashTable.field_i, MusicPatchPcmStream.field_t[var2], RichTextLayout.field_g[var2], DecodedSpriteMetrics.field_f[var2], DialControlRenderer.field_k[var2], DecodedSpritePixelBuffers.field_q[var2], CachedResourceArchiveFactory.field_b);
        }
        if (param0 <= -62) {
          SpriteDecodeBufferCleanup.clearDecodedSpriteBuffers(500);
          return var1;
        }
        EmailLoginCredentials.getAccountUsername(-93);
        SpriteDecodeBufferCleanup.clearDecodedSpriteBuffers(500);
        return var1;
    }

    final LoginRequestType getLoginRequestType(int param0) {
        int var2 = -64 / ((param0 + 56) / 41);
        return QueuedAchievementQuery.field_j;
    }

    final static void advanceDungeonProfileStage(int param0, byte param1) {
        if (!ScrollableWidgetContainer.isOfflineMode(true)) {
          if (!(param0 > DungeonProfileState.field_d.field_K)) {
            return;
          }
          DungeonProfileState.field_d.field_K = param0;
          DungeonRoomType.field_B.writeCipheredByte((byte) -78, 72);
          DungeonRoomType.field_B.writeByte(6, DungeonProfileState.field_d.field_K);
        }
        if (param1 == -49) {
          return;
        }
        int[] var3 = (int[]) null;
        EmailLoginCredentials.isPackedBitSet(105, 115, (int[]) null);
    }

    final static boolean isPackedBitSet(int param0, int param1, int[] param2) {
        RuntimeException var3 = null;
        boolean stackIn_5_0 = false;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 > -58) {
            field_l = (String) null;
          }
          stackIn_5_0 = ((param2[param0 >> 5] & 1 << (param0 & 31)) != 0);
          return stackIn_5_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_8_0 = var3;
          stackIn_8_1 = new StringBuilder().append("vl.G(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(')').toString());
        }
    }

    EmailLoginCredentials(String param0, String param1) {
        try {
          this.field_o = param0;
          this.field_n = param1;
        } catch (RuntimeException runtimeException) {
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) runtimeException), "vl.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_m = -1;
        field_l = "This target is much less powerful than you, and is <%0>% more likely to wake.<br>(Renown gambled: <%1>)";
    }
}
