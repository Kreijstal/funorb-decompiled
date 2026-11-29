/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class NetworkArchiveRequest extends ArchiveRequest {
    byte field_F;
    static int[][] field_x;
    static int field_y;
    int field_C;
    static IntrusiveDeque field_D;
    static int field_B;
    PacketBuffer field_A;
    static int field_z;
    static int[] field_E;

    final int getProgressPercent(int param0) {
        if (param0 != 100) {
          NetworkArchiveRequest.clearStaticReferences(115);
        }
        if (this.field_A == null) {
          return 0;
        }
        return this.field_A.position * 100 / (-this.field_F + this.field_A.payload.length);
    }

    final static void compactFaceDepthBuckets(int param0) {
        int var2 = 0;
        int var1_int = 0;
        int var3 = 0;
        int var4 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        var4 = TorChallenge.field_F ? 1 : 0;
        try {
          var1_int = MouseInputHandler.field_b[0];
          for (var2 = 1; MouseInputHandler.field_b.length > var2; var2++) {
            var3 = MouseInputHandler.field_b[var2];
            ArrayBlockSupport.copyIntRange(QuickChatFieldType.field_e, var2 << 4, QuickChatFieldType.field_e, var1_int, var3);
            var1_int = var1_int + var3;
          }
          if (param0 != 2) {
            field_E = (int[]) null;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var1), "db.A(" + param0 + ')');
        }
    }

    final static void readSavedGameResponse(int param0) {
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        int var2 = 0;
        int var3 = 0;
        int var4 = 0;
        SavedGameUpdate var4_ref_eh = null;
        Object var5 = null;
        int var6 = 0;
        byte[] var8 = null;
        SavedGameLoadRequest var9 = null;
        IsaacPacketBuffer var10 = null;
        byte[] var11 = null;
        byte[] var12 = null;
        int var3Lifetime1;
        var6 = TorChallenge.field_F ? 1 : 0;
        try {
          boolean decompiledFrameRemainder0 = true;
          var10 = ClientTimingAndPacketState.field_b;
          var2 = var10.readUnsignedByte(-99);
          if (var2 == 0) {
            var9 = (SavedGameLoadRequest) (StatefulWidgetStyle.field_w.first((byte) -71));
            if (var9 == null) {
              GameSocketAndScoreSupport.closeGameSocket(-128);
              return;
            }
            var4 = var10.readUnsignedByte(-119);
            if (0 == var4) {
              var5 = null;
            } else {
              var12 = new byte[var4];
              var11 = var12;
              var8 = var11;
              var5 = var8;
              var10.readBytes(111, var12, var4, 0);
            }
            var10.position = var10.position + 4;
            if (!var10.verifyCrc32(0)) {
              GameSocketAndScoreSupport.closeGameSocket(-90);
              return;
            }
            var9.field_j = true;
            var9.field_q = (byte[]) (var5);
            var9.unlink(true);
          } else {
            if (var2 == 1) {
              var3 = var10.readInt(30);
              var4_ref_eh = (SavedGameUpdate) (FullscreenStatusDialog.field_cb.first((byte) 105));
              while (var4_ref_eh != null) {
                if (~var4_ref_eh.field_j != ~var3) {
                  var4_ref_eh = (SavedGameUpdate) (FullscreenStatusDialog.field_cb.next(-270));
                  continue;
                }
                break;
              }
              if (var4_ref_eh != null) {
                var4_ref_eh.unlink(true);
                decompiledFrameRemainder0 = false;
              }
              else {
                GameSocketAndScoreSupport.closeGameSocket(-114);
                return;
              }
            }
            if (decompiledFrameRemainder0) {
              WhirlpoolHasher.reportClientError("A1: " + PacketDiagnostics.formatIncomingPacketDiagnostics(-13299), (Throwable) null, (byte) -85);
              GameSocketAndScoreSupport.closeGameSocket(-96);
            }
          }
          var3Lifetime1 = -65 % ((param0 + 75) / 32);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var1), "db.F(" + param0 + ')');
        }
    }

    public static void clearStaticReferences(int param0) {
        field_x = (int[][]) null;
        int var1 = 106 % ((74 - param0) / 41);
        field_E = null;
        field_D = null;
    }

    final static void updateAmbientSoundSources(int param0) {
        int var5 = 0;
        RuntimeException decompiledCaughtException = null;
        int var1_int = 0;
        RuntimeException var1 = null;
        int var2 = 0;
        int var3 = 0;
        int var6 = 0;
        LevelEntity var7 = null;
        LevelEntity var8 = null;
        LevelEntity var9 = null;
        LevelEntity var10 = null;
        int var1_intLifetime1;
        var6 = TorChallenge.field_F ? 1 : 0;
        try {
          var2 = 68 / ((param0 + 12) / 39);
          var3 = 5;
          if (null != RosterEntryAndVolumeSupport.field_i &&
            SavedGameLoadRequest.field_n) {
            var7 = RosterEntryAndVolumeSupport.field_i;
            var9 = var7;
            var1_int = ContactEntry.getDistanceAttenuatedVolume(-1, var9.x, var9.y, -1, 123, BufferedSocket.field_p.y, -1, BufferedSocket.field_p.x);
            var1_int = ArchiveRequest.field_r * var1_int / 256;
            TowerAndBossState.field_h[1] = var1_int;
            CrossfadingMidiPcmStream.field_p[1] = var7.field_y;
          }
          TowerAndBossState.field_h[0] = 0;
          for (var5 = 0; var5 < var3; var5++) {
            if (null != RasterStateAndInterfaceResources.field_e[var5] &&
              RasterStateAndInterfaceResources.field_e[var5].field_nb) {
              var8 = RasterStateAndInterfaceResources.field_e[var5];
              var10 = var8;
              var1_intLifetime1 = ContactEntry.getDistanceAttenuatedVolume(-1, var10.x, var10.y, -1, -3, BufferedSocket.field_p.y, -1, BufferedSocket.field_p.x);
              var1_intLifetime1 = var1_intLifetime1 * ArchiveRequest.field_r / 256;
              if (TowerAndBossState.field_h[0] <= var1_intLifetime1) {
                TowerAndBossState.field_h[0] = var1_intLifetime1;
                CrossfadingMidiPcmStream.field_p[0] = var8.field_y;
              }
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var1), "db.C(" + param0 + ')');
        }
    }

    final byte[] getData(int param0) {
        if (!this.field_v &&
          -this.field_F + this.field_A.payload.length <= this.field_A.position) {
          if (param0 != 2) {
            field_z = 54;
          }
          return this.field_A.payload;
        }
        throw new RuntimeException();
    }

    NetworkArchiveRequest() {
    }

    static {
        field_x = new int[][]{new int[]{4, 4, 4}, new int[]{6, 6, 6}, new int[]{2, 2, 2}, new int[]{2, 2, 2}, new int[]{1, 1, 1}, new int[]{2, 2, 2}, new int[]{2, 2, 2}, new int[]{1, 1, 1}, new int[]{2, 2, 2}, new int[]{2, 2, 2}, new int[]{2, 2, 2}, new int[]{3, 2, 3}, new int[]{2, 4, 2}, new int[]{2, 6, 4}, new int[]{6, 6, 6}, new int[]{2, 5, 3}, new int[]{0, 5, 0}, new int[]{6, 0, 6}, new int[]{2, 2, 2}, new int[]{1, 1, 1}};
        field_D = new IntrusiveDeque();
        field_E = new int[]{-5, -5, -5};
        field_z = -1;
    }
}
