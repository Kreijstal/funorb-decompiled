/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class NetworkArchiveRequest extends ArchiveRequest {
    static DualLinkNodeHashTable field_q;
    PacketBuffer field_p;
    int field_t;
    byte field_s;
    static int[][] field_r;

    final byte[] getData(byte param0) {
        if (!this.field_n &&
          this.field_p.position >= this.field_p.payload.length - this.field_s) {
          if (param0 < -106) {
            return this.field_p.payload;
          }
          return (byte[]) null;
        }
        throw new RuntimeException();
    }

    final static LogoMesh decodeLogoMesh(CipherPacketBuffer param0, byte param1) {
        int var7 = 0;
        LogoMesh stackIn_26_0 = null;
        RuntimeException stackIn_29_0 = null;
        StringBuilder stackIn_29_1 = null;
        String stackIn_30_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        LogoMesh var5 = null;
        int var6 = 0;
        int var8 = 0;
        CipherPacketBuffer var9 = null;
        var8 = Bounce.field_N;
        try {
          var2_int = param0.readBits(7, 8);
          if (param1 > -32) {
            var9 = (CipherPacketBuffer) null;
            NetworkArchiveRequest.decodeLogoMesh((CipherPacketBuffer) null, (byte) -64);
          }
          if (var2_int > 0) {
            throw new IllegalStateException("" + var2_int);
          }
          var3 = PackedBitInput.readBooleanBit(95, param0) ? 1 : 0;
          var4 = PackedBitInput.readBooleanBit(38, param0) ? 1 : 0;
          var5 = new LogoMesh();
          var5.field_k = (short)param0.readBits(7, 16);
          var5.field_g = QuickChatPhraseDefinition.readPackedShortArray(0, 16, var5.field_g, param0);
          var5.field_C = QuickChatPhraseDefinition.readPackedShortArray(0, 16, var5.field_C, param0);
          var5.field_J = QuickChatPhraseDefinition.readPackedShortArray(0, 16, var5.field_J, param0);
          var5.field_L = (short)param0.readBits(7, 16);
          var5.field_O = QuickChatPhraseDefinition.readPackedShortArray(0, 16, var5.field_O, param0);
          var5.field_P = QuickChatPhraseDefinition.readPackedShortArray(0, 16, var5.field_P, param0);
          var5.field_l = QuickChatPhraseDefinition.readPackedShortArray(0, 16, var5.field_l, param0);
          if (var3 != 0) {
            var5.field_d = (short)param0.readBits(7, 16);
            var5.field_f = QuickChatPhraseDefinition.readPackedShortArray(0, 16, var5.field_f, param0);
            var5.field_i = QuickChatPhraseDefinition.readPackedShortArray(0, 16, var5.field_i, param0);
            var5.field_x = QuickChatPhraseDefinition.readPackedShortArray(0, 16, var5.field_x, param0);
            var5.field_F = QuickChatPhraseDefinition.readPackedShortArray(0, 16, var5.field_F, param0);
            var5.field_I = QuickChatPhraseDefinition.readPackedShortArray(0, 16, var5.field_I, param0);
            var5.field_Q = QuickChatPhraseDefinition.readPackedShortArray(0, 16, var5.field_Q, param0);
          }
          if (var4 != 0) {
            param0.readBits(7, 16);
            var5.field_u = QuickChatPhraseDefinition.readPackedShortArray(0, 16, var5.field_u, param0);
            var5.field_s = QuickChatPhraseDefinition.readPackedShortArray(0, 16, var5.field_s, param0);
            var5.field_y = QuickChatPhraseDefinition.readPackedShortArray(0, 16, var5.field_y, param0);
            var5.field_B = QuickChatPhraseDefinition.readPackedShortArray(0, 16, var5.field_B, param0);
            var5.field_b = QuickChatPhraseDefinition.readPackedShortArray(0, 16, var5.field_b, param0);
          }
          if (PackedBitInput.readBooleanBit(91, param0)) {
            var5.field_p = QuickChatPhraseDefinition.readPackedShortArray(0, 16, var5.field_p, param0);
          }
          if (PackedBitInput.readBooleanBit(106, param0)) {
            var5.field_v = MultiplayerLeaderboardRequest.readPackedByteArray(true, var5.field_v, 16, param0);
            var6 = 0;
            for (var7 = 0; var7 < var5.field_v.length; var7++) {
              if ((255 & var5.field_v[var7]) > var6) {
                var6 = var5.field_v[var7] & 255;
              }
            }
            if (0 != var6) {
              var5.field_w = (byte)(1 + var6);
            } else {
              var5.field_v = null;
            }
          }
          stackIn_26_0 = var5;
          return stackIn_26_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_29_0 = var2;
          stackIn_29_1 = new StringBuilder().append("lf.D(");
          if (param0 == null) {
            stackIn_30_2 = "null";
          } else {
            stackIn_30_2 = "{...}";
          }
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) stackIn_29_0), ((StringBuilder) (Object) stackIn_29_1).append(stackIn_30_2).append(',').append(param1).append(')').toString());
        }
    }

    final static byte encodeCp1252Character(char param0, byte param1) {
        int var2;
        int var3;
        int var4;
        {
          var4 = Bounce.field_N;
          var3 = 35 / ((23 - param1) / 57);
          if ((param0 <= 0 ||
            128 <= param0) && (param0 < 160 ||
            param0 > 255)) {
            if (param0 == 8364) {
              var2 = -128;
            } else if (8218 == param0) {
              var2 = -126;
            } else if (param0 == 402) {
              var2 = -125;
            } else if (param0 == 8222) {
              var2 = -124;
            } else if (param0 == 8230) {
              var2 = -123;
            } else if (param0 == 8224) {
              var2 = -122;
            } else if (param0 == 8225) {
              var2 = -121;
            } else if (param0 == 710) {
              var2 = -120;
            } else if (8240 == param0) {
              var2 = -119;
            } else if (param0 == 352) {
              var2 = -118;
            } else if (param0 == 8249) {
              var2 = -117;
            } else if (param0 == 338) {
              var2 = -116;
            } else if (param0 == 381) {
              var2 = -114;
            } else if (8216 == param0) {
              var2 = -111;
            } else if (8217 == param0) {
              var2 = -110;
            } else if (param0 == 8220) {
              var2 = -109;
            } else if (param0 == 8221) {
              var2 = -108;
            } else if (param0 == 8226) {
              var2 = -107;
            } else if (8211 == param0) {
              var2 = -106;
            } else if (param0 == 8212) {
              var2 = -105;
            } else if (param0 == 732) {
              var2 = -104;
            } else if (8482 == param0) {
              var2 = -103;
            } else if (param0 == 353) {
              var2 = -102;
            } else if (param0 == 8250) {
              var2 = -101;
            } else if (339 == param0) {
              var2 = -100;
            } else if (382 == param0) {
              var2 = -98;
            } else if (param0 != 376) {
              var2 = 63;
            } else {
              var2 = -97;
            }
          } else {
            var2 = (byte)param0;
          }
        }
        return (byte) var2;
    }

    public static void clearSharedClientResources(boolean param0) {
        field_q = null;
        field_r = (int[][]) null;
        if (param0) {
          NetworkArchiveRequest.encodeCp1252Character('￙', (byte) -105);
        }
    }

    final int getProgressPercent(byte param0) {
        if (null == this.field_p) {
          return 0;
        }
        if (param0 >= -100) {
          return -110;
        }
        return 100 * this.field_p.position / (this.field_p.payload.length - this.field_s);
    }

    NetworkArchiveRequest() {
    }

    final static void insertNodeBefore(IntrusiveNode param0, IntrusiveNode param1, int param2) {
        try {
          if (null != param1.field_f) {
            param1.unlink(2);
          }
          if (param2 != -17957) {
            NetworkArchiveRequest.clearSharedClientResources(true);
          }
          param1.field_f = param0.field_f;
          param1.field_c = param0;
          param1.field_f.field_c = param1;
          param1.field_c.field_f = param1;
        } catch (RuntimeException runtimeException) {
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) runtimeException), "lf.G(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ')');
        }
    }

    final static AchievementStatusRequest enqueueNumberedGameServiceRequest(int param0, int param1) {
        AchievementStatusRequest var2 = new AchievementStatusRequest();
        if (param0 >= -59) {
          IntrusiveNode var3 = (IntrusiveNode) null;
          NetworkArchiveRequest.insertNodeBefore((IntrusiveNode) null, (IntrusiveNode) null, 33);
        }
        QuickChatPhraseDefinition.field_r.addLast(1, var2);
        IntrusiveDequeCursor.writeNumberedGameServiceRequest(2, param1);
        return var2;
    }

    static {
    }
}
