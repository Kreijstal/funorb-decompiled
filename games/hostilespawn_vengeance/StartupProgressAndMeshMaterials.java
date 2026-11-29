/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class StartupProgressAndMeshMaterials {
    ResourceArchive field_a;
    static int field_h;
    String field_c;
    String field_e;
    String field_g;
    static AccountConnectionPhase field_b;
    static RgbSprite field_d;
    int field_f;

    final static boolean isMarkedTileNearPlayer(int param0, int param1, int param2, int param3) {
        GridPoint var4;
        int var5;
        int var6;
        boolean stackIn_10_0 = false;
        if (AccountSessionSnapshot.field_a.field_i[param0] == 0) {
          return false;
        }
        var4 = TextHotspotBounds.field_m[0].field_j;
        if (param2 > -89) {
          return true;
        }
        var5 = -param3 + var4.field_e;
        var6 = -param1 + var4.field_g;
        stackIn_10_0 = (-20 < var5) && (20 > var5) && (var6 > -17) && (var6 < 17);
        return stackIn_10_0;
    }

    final static void setStartupProgress(int param0, String param1, float param2) {
        try {
          LoginCredentialKind.field_f = param2;
          if (param0 != 20) {
            StartupProgressAndMeshMaterials.tileXToScreenX(1.1003973141348942, -79);
          }
          HighscorePlayerNameEntry.field_c = param1;
        } catch (RuntimeException runtimeException) {
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) runtimeException), "gj.E(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ')');
        }
    }

    final static double tileXToScreenX(double param0, int param1) {
        if (param1 >= 0) {
          StartupProgressAndMeshMaterials.isMarkedTileNearPlayer(124, -103, 11, -7);
        }
        return -24.0 + (24.0 * param0 - (double)PendingByteArrayRead.field_p.field_e);
    }

    public static void clearStaticReferences(byte param0) {
        if (param0 > -5) {
          field_d = (RgbSprite) null;
        }
        field_d = null;
        field_b = null;
    }

    final static QuickChatParameterType[] listQuickChatParameterTypes(int param0) {
        if (param0 != -17) {
          field_d = (RgbSprite) null;
        }
        return new QuickChatParameterType[]{DualLinkNodeDeque.field_c, QuickChatPhraseArchive.field_c, LogoMeshDecoder.field_b, MatchingFieldValidator.field_x, LoginPanel.field_N, CrossfadingMidiPcmStream.field_G, BoundedRandomAccessFile.field_h, MusicPatchEnvelope.field_q, NanoFrameTimer.field_e, ResourceArchive.field_f, GzipDecompressor.field_a, MidiNoteMask.field_j, HighscoreSubmissionAndContactSupport.field_g, BoundedRandomAccessFile.field_a};
    }

    final static LogoMeshMaterial[] decodeLogoMeshMaterials(boolean param0, CipherPacketBuffer param1) {
        int var5 = 0;
        CipherPacketBuffer stackIn_3_0 = null;
        int stackIn_3_1 = 0;
        boolean stackIn_4_2 = false;
        Object stackIn_6_0 = null;
        CipherPacketBuffer stackIn_14_0 = null;
        int stackIn_14_1 = 0;
        boolean stackIn_15_2 = false;
        LogoMeshMaterial[] stackIn_19_0 = null;
        RuntimeException stackIn_22_0 = null;
        StringBuilder stackIn_22_1 = null;
        String stackIn_23_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        LogoMeshMaterial[] var4 = null;
        int var6 = 0;
        LogoMeshMaterial var6_ref_u = null;
        int var7 = 0;
        var7 = HostileSpawn.field_I ? 1 : 0;
        try {
          stackIn_3_0 = (CipherPacketBuffer) (param1);
          stackIn_3_1 = 8;
          stackIn_4_2 = !(param0);
          var2_int = ((CipherPacketBuffer) (Object) stackIn_3_0).readBits(stackIn_3_1, stackIn_4_2);
          if (0 < var2_int) {
            stackIn_6_0 = null;
            return (LogoMeshMaterial[]) (stackIn_6_0);
          }
          if (param0) {
            field_h = -34;
          }
          var3 = param1.readBits(12, true);
          var4 = new LogoMeshMaterial[var3];
          for (var5 = 0; var5 < var3; var5++) {
            if (!PacketBuffer.readBooleanBit((byte) 124, param1)) {
              var6 = param1.readBits(BitWidthAndAppletSessionSupport.getIntegerBitWidth(4, var5 - 1), true);
              var4[var5] = var4[var6];
            } else {
              var6_ref_u = new LogoMeshMaterial();
              param1.readBits(24, true);
              param1.readBits(24, true);
              var6_ref_u.field_i = param1.readBits(24, true);
              param1.readBits(9, true);
              param1.readBits(12, true);
              param1.readBits(12, true);
              stackIn_14_0 = (CipherPacketBuffer) (param1);
              stackIn_14_1 = 12;
              stackIn_15_2 = !(param0);
              ((CipherPacketBuffer) (Object) stackIn_14_0).readBits(stackIn_14_1, stackIn_15_2);
              var4[var5] = var6_ref_u;
            }
          }
          stackIn_19_0 = var4;
          return stackIn_19_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_22_0 = var2;
          stackIn_22_1 = new StringBuilder().append("gj.A(").append(param0).append(',');
          if (param1 == null) {
            stackIn_23_2 = "null";
          } else {
            stackIn_23_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_22_0), ((StringBuilder) (Object) stackIn_22_1).append(stackIn_23_2).append(')').toString());
        }
    }

    private StartupProgressAndMeshMaterials() throws Throwable {
        throw new Error();
    }

    static {
        field_b = new AccountConnectionPhase();
    }
}
