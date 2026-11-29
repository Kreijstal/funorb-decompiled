/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class GameScreenMenuLayout {
    static int[][] field_f;
    static int[] field_e;
    static boolean[] field_i;
    static int[] field_h;
    static int[] field_a;
    static int[] field_b;
    static int[] field_d;
    static int field_c;
    static int field_g;

    final static void refreshProgressDialogs(byte param0) {
        if (param0 <= 111) {
          GameScreenMenuLayout.openGameResourceArchive(45, (byte) -128);
          ProgressDialogRefresh.refreshProgressDialogAndResetHover((byte) 25);
          return;
        }
        ProgressDialogRefresh.refreshProgressDialogAndResetHover((byte) 25);
    }

    final static void initializeMidiAudioOutput(int param0, boolean param1, int param2, PlatformTaskDispatcher param3, java.awt.Component param4, MidiPlayer param5) {
        if (param0 != 15) {
          return;
        }
        try {
          ClientAudioAndAccountSetup.initializeGameAudioOutputs((byte) -109, param1, param5, param2, param4, 1024, param3, param2);
        } catch (RuntimeException runtimeException) {
          throw LevelGrid.toClientException((Throwable) ((Object) runtimeException), "mf.A(" + param0 + ',' + param1 + ',' + param2 + ',' + (param3 != null ? "{...}" : "null") + ',' + (param4 != null ? "{...}" : "null") + ',' + (param5 != null ? "{...}" : "null") + ')');
        }
    }

    final static void handleProgressResponsePacket(byte param0) {
        int var8 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        int var2 = 0;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        PendingProgressQuery var5_ref_nk = null;
        PendingProgressSubmission var6 = null;
        int var6_int = 0;
        int[] var7 = null;
        int var9 = 0;
        BitPacketBuffer var10 = null;
        int[] var11 = null;
        int[] var12 = null;
        var9 = TrackController.field_F ? 1 : 0;
        try {
          var10 = HyperlinkRenderer.field_a;
          var2 = var10.readUnsignedByte(16383);
          var3 = var10.readUnsignedByte(16383);
          var4 = -16 / ((38 - param0) / 45);
          if (0 == var2) {
            var5_ref_nk = (PendingProgressQuery) (GrowableIntArray.field_e.first(2));
            if (var5_ref_nk == null) {
              GameKeyHandler.closeGameSocket((byte) 113);
              return;
            }
            var6_int = ConfirmedEmailAvailabilityValidator.field_o - var10.position;
            var12 = var5_ref_nk.field_m;
            var11 = var12;
            var7 = var11;
            if (var12.length << 2 < var6_int) {
              var6_int = var12.length << 2;
            }
            for (var8 = 0; var6_int > var8; var8++) {
              var7[var8 >> 2] = var7[var8 >> 2] + (var10.readUnsignedByte(16383) << RandomAccessCacheFile.bitwiseAnd(var8 << 8, 768));
            }
            var5_ref_nk.field_k = true;
            var5_ref_nk.unlink(-71);
            return;
          }
          if (var2 != 1) {
            WeightedObjectCache.reportClientError((Throwable) null, 0, "LR1: " + SoundCache.formatInboundPacketDebug(96));
            GameKeyHandler.closeGameSocket((byte) 126);
            return;
          }
          var5 = var10.readSignedSmart(118);
          var6 = (PendingProgressSubmission) (ProgressRequestQueue.field_c.first(2));
          while (var6 != null) {
            if (var3 != var6.field_k ||
              var5 != var6.field_q) {
              var6 = (PendingProgressSubmission) (ProgressRequestQueue.field_c.next(10));
              continue;
            }
            break;
          }
          if (var6 != null) {
            var6.unlink(-78);
            return;
          }
          GameKeyHandler.closeGameSocket((byte) 112);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw LevelGrid.toClientException((Throwable) ((Object) var1), "mf.B(" + param0 + ')');
        }
    }

    public static void resetStaticState(byte param0) {
        field_h = null;
        field_e = null;
        field_d = null;
        if (param0 < -16) {
          field_a = null;
          field_i = null;
          field_b = null;
          field_f = (int[][]) null;
          return;
        }
        field_c = 67;
        field_a = null;
        field_i = null;
        field_b = null;
        field_f = (int[][]) null;
    }

    final static int floorDivide(int param0, int param1, int param2) {
        int var3 = 0;
        int var3Lifetime1;
        if (param1 == 14) {
          var3 = param2 >>> 31;
          return -var3 + (param2 + var3) / param0;
        }
        field_b = (int[]) null;
        var3Lifetime1 = param2 >>> 31;
        return -var3Lifetime1 + (param2 + var3Lifetime1) / param0;
    }

    final static void readPackedScoreRow(int param0, PacketBuffer param1) {
        int var2_int = 0;
        int var2_intLifetime1;
        int var2_intLifetime2;
        try {
          MouseXAndInputSupport.field_c = param1.readUnsignedShort((byte) -126) << 5;
          var2_int = param1.readUnsignedByte(16383);
          MouseXAndInputSupport.field_c = MouseXAndInputSupport.field_c + (var2_int >> 3);
          FrameTimingAndBoardControlState.field_d = 1835008 & var2_int << 18;
          FrameTimingAndBoardControlState.field_d = FrameTimingAndBoardControlState.field_d + (param1.readUnsignedShort((byte) -97) << 2);
          var2_intLifetime1 = param1.readUnsignedByte(param0 ^ 16369);
          FrameTimingAndBoardControlState.field_d = FrameTimingAndBoardControlState.field_d + (var2_intLifetime1 >> 6);
          RotarySelectionButton.field_Q = 2064384 & var2_intLifetime1 << 15;
          RotarySelectionButton.field_Q = RotarySelectionButton.field_Q + (param1.readUnsignedByte(16383) << 7);
          if (param0 != 14) {
            GameScreenMenuLayout.resetStaticState((byte) 127);
          }
          var2_intLifetime2 = param1.readUnsignedByte(param0 ^ 16369);
          LoginCredentialKind.field_a = var2_intLifetime2 << 16 & 65536;
          RotarySelectionButton.field_Q = RotarySelectionButton.field_Q + (var2_intLifetime2 >> 1);
          LoginCredentialKind.field_a = LoginCredentialKind.field_a + param1.readUnsignedShort((byte) -50);
        } catch (RuntimeException runtimeException) {
          throw LevelGrid.toClientException((Throwable) ((Object) runtimeException), "mf.E(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final static Archive openGameResourceArchive(int param0, byte param1) {
        int var2 = 19 / ((param1 - 24) / 42);
        return ByteStorage.openCachedResourceArchive(true, param0, false, false, 1, 9);
    }

    static {
        int var4 = 0;
        boolean[] var0;
        boolean[] var1;
        boolean[] var2;
        boolean[] var3;
        int[] var72;
        int[] var73;
        int[] var74;
        int[] var75;
        int[] var76;
        int[] var77;
        int[] var78;
        int[] var79;
        int[] var80;
        int[] var81;
        int[] var82;
        int[] var83;
        int[] var84;
        int[] var85;
        int[] var86;
        int[] var87;
        int[] var88;
        field_e = new int[17];
        field_i = new boolean[17];
        field_h = new int[17];
        field_f = new int[17][];
        field_f[2] = new int[]{1, 19, 26, 10};
        field_f[5] = new int[]{12, 11};
        field_f[10] = new int[]{19, 10};
        field_f[6] = new int[]{12, 14};
        field_f[9] = new int[]{11};
        field_f[4] = new int[]{12, 10};
        field_f[0] = new int[]{0, 6, 2, 3, 13, 21, 17, 16};
        field_f[1] = new int[]{0, 7, 2, 3, 13, 22, 18, 16};
        field_f[15] = new int[]{19, 20};
        field_f[16] = new int[]{22, 11};
        field_f[8] = new int[]{19, 10};
        field_f[3] = new int[]{1, 26, 11};
        field_f[7] = new int[]{12, 15};
        field_f[14] = new int[]{27};
        field_f[11] = new int[]{23, 24, 25, 11};
        field_f[12] = new int[]{4, 2, 3, 13, 26, 8, 5};
        field_f[13] = new int[]{4, 2, 3, 26, 9, 5};
        field_a = new int[17];
        field_d = new int[17];
        field_b = new int[17];
        var0 = field_i;
        var1 = field_i;
        field_i[7] = true;
        var2 = field_i;
        var1[5] = true;
        var2[6] = true;
        field_i[8] = true;
        var0[4] = true;
        field_i[16] = true;
        var3 = field_i;
        field_i[11] = true;
        var3[10] = true;
        for (var4 = 0; var4 < 17; var4++) {
          field_a[var4] = 467;
          field_h[var4] = 229;
          field_e[var4] = -2147483648;
          if (!field_i[var4]) {
            field_d[var4] = 26;
            field_b[var4] = 156;
          } else {
            field_d[var4] = 156;
            field_b[var4] = 26;
          }
        }
        var72 = field_a;
        field_a[1] = 151;
        var72[0] = 151;
        var73 = field_h;
        field_h[1] = 152;
        var73[0] = 152;
        var75 = field_h;
        var74 = field_h;
        field_h[7] = 438;
        var76 = field_h;
        var74[5] = 438;
        var75[4] = 438;
        var76[6] = 438;
        var77 = field_a;
        var78 = field_a;
        field_a[7] = 21;
        var79 = field_a;
        var77[4] = 21;
        var78[5] = 21;
        var79[6] = 21;
        var82 = field_d;
        var80 = field_d;
        field_d[7] = 221;
        var81 = field_d;
        var80[5] = 221;
        var81[6] = 221;
        var82[4] = 221;
        var83 = field_h;
        var84 = field_h;
        field_h[16] = 438;
        var83[8] = 438;
        var84[9] = 438;
        field_a[16] = 125;
        var85 = field_a;
        var85[8] = 125;
        field_a[9] = 242;
        var86 = field_d;
        var87 = field_d;
        field_d[16] = 234;
        field_h[10] = 438;
        field_h[11] = 412;
        var86[8] = 234;
        var87[9] = 234;
        field_d[11] = 182;
        field_a[11] = 242 - field_d[11];
        field_a[10] = 125;
        field_d[10] = 234;
        field_h[2] = -(26 * field_f[2].length) + 457;
        field_h[3] = 457 - 26 * field_f[3].length;
        field_a[3] = 100;
        var88 = field_a;
        field_h[15] = 206;
        var88[2] = 100;
        field_a[15] = 242;
        field_e[4] = 0;
        field_e[5] = 1;
        field_e[12] = -1;
        field_e[9] = 1;
        field_d[15] = 78;
        field_e[10] = 0;
        field_e[13] = -1;
        field_e[7] = 13;
        field_e[11] = 1;
        field_e[6] = 12;
        field_e[3] = 1;
        field_e[8] = 0;
        field_e[16] = 11;
        field_e[2] = 0;
        field_e[14] = -3;
        field_c = 0;
    }
}
