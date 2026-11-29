/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class TowerProjectionAndSpriteState {
    static int field_b;
    static int[][][] field_f;
    static String[][] field_d;
    static int[][] field_a;
    static String[][] field_c;
    static int[][][] field_e;

    final static void clearDecodedSpriteData(int param0) {
        ImageProducerRasterBuffer.field_t = null;
        NineSliceFrame.field_a = (byte[][]) null;
        GameApplet.field_e = null;
        WhirlpoolHasher.field_m = null;
        TextLayout.field_e = null;
        MusicPatchPcmStream.field_r = null;
        if (param0 != 0) {
          field_c = (String[][]) null;
        }
    }

    public final String toString() {
        throw new IllegalStateException();
    }

    final static void projectTowerStripEdges(int param0, int param1, int param2, int param3, int param4, int param5, int param6, int param7) {
        int[] dupTemp$0 = null;
        int[] dupTemp$1 = null;
        int var8;
        int var9;
        int var10;
        int var11;
        int var12;
        int var13;
        int var14;
        var14 = TorChallenge.field_F ? 1 : 0;
        var8 = -param0 + 32 * param4;
        var9 = var8 + 32;
        if (var8 < 0) {
          var10 = -1;
        } else {
          var10 = 1;
        }
        var8 = var8 * var10;
        if (var8 > 1024) {
          var10 = -var10;
        }
        if (var9 < 0) {
          var11 = -1;
        } else {
          var11 = 1;
        }
        var9 = var9 * var11;
        if (var9 > 1024) {
          var11 = -var11;
        }
        var12 = IntHashTable.field_a[var8];
        var13 = IntHashTable.field_a[var9];
        SocketConnector.field_l[param3][param2][0][0] = 320 + var10 * (CrossfadingMidiPcmStream.multiplyFixed16(1870096848, var12, 23592960) >> 16);
        SocketConnector.field_l[param3][param2][0][1] = 320 + var11 * (CrossfadingMidiPcmStream.multiplyFixed16(1870096848, var13, 23592960) >> 16);
        SocketConnector.field_l[param3][param2][1][0] = (CrossfadingMidiPcmStream.multiplyFixed16(1870096848, var12, 19398656) >> 16) * var10 + 320;
        SocketConnector.field_l[param3][param2][1][1] = 320 + var11 * (CrossfadingMidiPcmStream.multiplyFixed16(1870096848, var13, 19398656) >> 16);
        SocketConnector.field_l[param3][param2][2][0] = (CrossfadingMidiPcmStream.multiplyFixed16(1870096848, var12, 18874368) >> 16) * var10 + 320;
        SocketConnector.field_l[param3][param2][2][1] = 320 + var11 * (CrossfadingMidiPcmStream.multiplyFixed16(1870096848, var13, 18874368) >> 16);
        ArchiveNetworkClient.field_a[param3][param2] = param4 + param1 / 32;
        if (param6 > -5) {
          return;
        }
        if (0 > ArchiveNetworkClient.field_a[param3][param2]) {
          dupTemp$0 = ArchiveNetworkClient.field_a[param3];
          dupTemp$0[param2] = dupTemp$0[param2] + 64;
        }
        if (ArchiveNetworkClient.field_a[param3][param2] >= 64) {
          dupTemp$1 = ArchiveNetworkClient.field_a[param3];
          dupTemp$1[param2] = dupTemp$1[param2] - 64;
        }
        if ((param4 < 0 ||
          param4 > 64) &&
          (param4 > 0 ||
          param4 < -64)) {
          IntrusiveDequeCursor.field_b[ArchiveNetworkClient.field_a[param3][param2]][0] = 360 + (CrossfadingMidiPcmStream.multiplyFixed16(1870096848, CrossfadingMidiPcmStream.field_m[16 + var8], 23592960) >> 16);
          IntrusiveDequeCursor.field_b[ArchiveNetworkClient.field_a[param3][param2]][1] = 296 + (CrossfadingMidiPcmStream.multiplyFixed16(1870096848, CrossfadingMidiPcmStream.field_m[var8 + 16], 19398656) >> 16);
        } else {
          IntrusiveDequeCursor.field_b[ArchiveNetworkClient.field_a[param3][param2]][0] = -(CrossfadingMidiPcmStream.multiplyFixed16(1870096848, CrossfadingMidiPcmStream.field_m[16 + var8], 23592960) >> 16) + 360;
          IntrusiveDequeCursor.field_b[ArchiveNetworkClient.field_a[param3][param2]][1] = -(CrossfadingMidiPcmStream.multiplyFixed16(1870096848, CrossfadingMidiPcmStream.field_m[var8 + 16], 19398656) >> 16) + 296;
        }
    }

    final static boolean pollIncomingGamePacket(int param0, int[] param1) {
        int var5_int = 0;
        int var6 = 0;
        RuntimeException stackIn_39_0 = null;
        StringBuilder stackIn_39_1 = null;
        String stackIn_40_2 = null;
        RuntimeException decompiledCaughtException = null;
        long var2_long = 0L;
        RuntimeException var2 = null;
        DelayedGamePacket var4_ref_lc = null;
        int var4 = 0;
        DelayedGamePacket var5 = null;
        int var7 = 0;
        var7 = TorChallenge.field_F ? 1 : 0;
        try {
          if (InterfaceAndGamePacketState.field_d != AccountAndRankingSupport.field_c) {
            return false;
          }
          if (param0 != 16) {
            TowerProjectionAndSpriteState.clearDecodedSpriteData(72);
          }
          var2_long = ClientTimingAndPlayback.correctedCurrentTimeMillis(256);
          if (IntrusiveDeque.field_b != 0 &&
            StandardContentDialog.field_tb < 0) {
            var4_ref_lc = (DelayedGamePacket) (SpriteAndPanelRenderSupport.field_a.first((byte) -5));
            if (var4_ref_lc != null &&
              var2_long > var4_ref_lc.field_l) {
              var4_ref_lc.unlink(true);
              PcmOutputWorker.field_i = var4_ref_lc.field_q.length;
              ClientTimingAndPacketState.field_b.position = 0;
              for (var5_int = 0; var5_int < PcmOutputWorker.field_i; var5_int++) {
                ClientTimingAndPacketState.field_b.payload[var5_int] = var4_ref_lc.field_q[var5_int];
              }
              AchievementPopupEntry.field_j = RadialSelectorWidget.field_X;
              RadialSelectorWidget.field_X = NodeHashTableIterator.field_i;
              NodeHashTableIterator.field_i = TowerPassageAndCombatState.field_g;
              TowerPassageAndCombatState.field_g = var4_ref_lc.field_i;
              return true;
            }
          }
          while (true) {
            if (StandardContentDialog.field_tb < 0) {
              ClientTimingAndPacketState.field_b.position = 0;
              if (!ProgressDialog.fillIncomingPacketBuffer((byte) 119, 1)) {
                return false;
              }
              StandardContentDialog.field_tb = ClientTimingAndPacketState.field_b.readCipheredOpcode(11650);
              ClientTimingAndPacketState.field_b.position = 0;
              PcmOutputWorker.field_i = param1[StandardContentDialog.field_tb];
            }
            if (!NodeHashTableIterator.readIncomingPacketPayloadIfReady((byte) 124)) {
              return false;
            }
            if (IntrusiveDeque.field_b == 0) {
              AchievementPopupEntry.field_j = RadialSelectorWidget.field_X;
              RadialSelectorWidget.field_X = NodeHashTableIterator.field_i;
              NodeHashTableIterator.field_i = TowerPassageAndCombatState.field_g;
              TowerPassageAndCombatState.field_g = StandardContentDialog.field_tb;
              StandardContentDialog.field_tb = -1;
              return true;
            }
            var4 = IntrusiveDeque.field_b;
            if (0.0 != ArchiveIndex.field_i) {
              var4 = (int)((double)var4 + ClientTimingAndPacketState.field_a.nextGaussian() * ArchiveIndex.field_i);
              if (var4 < 0) {
                var4 = 0;
              }
            }
            var5 = new DelayedGamePacket((long)var4 + var2_long, StandardContentDialog.field_tb, new byte[PcmOutputWorker.field_i]);
            for (var6 = 0; var6 < PcmOutputWorker.field_i; var6++) {
              var5.field_q[var6] = ClientTimingAndPacketState.field_b.payload[var6];
            }
            SpriteAndPanelRenderSupport.field_a.addLast(var5, -111);
            StandardContentDialog.field_tb = -1;
          }
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_39_0 = var2;
          stackIn_39_1 = new StringBuilder().append("p.A(").append(param0).append(',');
          if (param1 == null) {
            stackIn_40_2 = "null";
          } else {
            stackIn_40_2 = "{...}";
          }
          throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_39_0), ((StringBuilder) (Object) stackIn_39_1).append(stackIn_40_2).append(')').toString());
        }
    }

    static int bitwiseOr(int param0, int param1) {
        return param0 | param1;
    }

    public static void clearPacketReaderSharedReferences(boolean param0) {
        field_d = (String[][]) null;
        field_a = (int[][]) null;
        if (!param0) {
          TowerProjectionAndSpriteState.clearDecodedSpriteData(-93);
        }
        field_f = (int[][][]) null;
        field_c = (String[][]) null;
        field_e = (int[][][]) null;
    }

    static {
        field_f = new int[10][2][2];
        field_a = new int[][]{new int[]{0, 119}, new int[]{0, 60}, new int[]{0, 60}};
        field_e = new int[][][]{new int[][]{new int[]{0, 2, 0}, new int[]{2, 0}, new int[]{2, 0}, new int[]{1, 2, 1, 2, 1, 2}, new int[]{2, 0}, new int[]{0}, new int[]{2, 2, 2, 2, 2, 2}}, new int[][]{new int[]{1, 0}, new int[]{1, 0, 1, 0}, new int[]{0, 1, 1, 1, 0, 0}, new int[]{0, 1, 1, 0, 1, 0}, new int[]{0, 1, 1, 0, 0}, new int[]{1, 1, 0, 1, 0}, new int[]{0}}, new int[][]{new int[]{0, 3, 0}, new int[]{0, 3}, new int[]{0, 2, 2, 0}, new int[]{0, 2, 2, 3, 3, 3}, new int[]{0, 2, 2}, new int[]{0}, new int[]{2, 2, 2, 2, 3, 3}}};
        field_c = new String[][]{new String[]{"Aerial attack", " - Hold while in the air."}, new String[]{"Charge attack", "."}, new String[]{"Attack upwards", " - Hold while attacking."}, new String[]{"Attack behind", " - Press while attacking."}};
        field_d = new String[][]{new String[]{"<img=1> / <img=0>", "<img=3> / <img=4> / <img=5>", "<img=7> / <img=6>", "<img=2>"}, new String[]{"<img=7> / <img=6>", "<img=7> / <img=6> + <img=2> +<br><img=1> / <img=0>", "<img=3>", "<img=1> / <img=0>"}};
    }
}
