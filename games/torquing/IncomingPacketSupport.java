/*
 * Decompiled by CFR-JS 0.4.0.
 */
class IncomingPacketSupport extends GameServiceRequestQueue {
    static AccountConnectionPhase field_b;
    static WidgetTheme field_c;

    final static int sampleFixedPointSine(byte param0, int param1) {
        int stackIn_5_0 = 0;
        int stackIn_9_0 = 0;
        int stackIn_15_0 = 0;
        int stackIn_19_0 = 0;
        if (param0 == 127) {
          param1 = param1 & 8191;
          if (param1 < 4096) {
            if (param1 < 2048) {
              stackIn_19_0 = HighscoreTableRequest.field_j[param1];
            } else {
              stackIn_19_0 = HighscoreTableRequest.field_j[4096 - param1];
            }
            return stackIn_19_0;
          }
          if (param1 >= 6144) {
            stackIn_15_0 = -HighscoreTableRequest.field_j[8192 - param1];
          } else {
            stackIn_15_0 = -HighscoreTableRequest.field_j[-4096 + param1];
          }
          return stackIn_15_0;
        }
        field_c = (WidgetTheme) null;
        param1 = param1 & 8191;
        if (param1 < 4096) {
          if (param1 < 2048) {
            stackIn_9_0 = HighscoreTableRequest.field_j[param1];
          } else {
            stackIn_9_0 = HighscoreTableRequest.field_j[4096 - param1];
          }
          return stackIn_9_0;
        }
        if (param1 >= 6144) {
          stackIn_5_0 = -HighscoreTableRequest.field_j[8192 - param1];
        } else {
          stackIn_5_0 = -HighscoreTableRequest.field_j[-4096 + param1];
        }
        return stackIn_5_0;
    }

    final static boolean isIncomingPayloadReady(int param0) {
        if (PacketReceiveState.field_a == -1) {
          if (!BufferedSocket.pollPacketBytes(1, 0)) {
            return false;
          }
          PacketReceiveState.field_a = ScaledVectorShape.field_d.readUnsignedByte((byte) -101);
          ScaledVectorShape.field_d.position = 0;
        }
        if (PacketReceiveState.field_a == -2) {
          if (!BufferedSocket.pollPacketBytes(2, 0)) {
            return false;
          }
          PacketReceiveState.field_a = ScaledVectorShape.field_d.readUnsignedShort(7088);
          ScaledVectorShape.field_d.position = 0;
        }
        if (param0 == 2) {
          return BufferedSocket.pollPacketBytes(PacketReceiveState.field_a, 0);
        }
        return true;
    }

    final static String getRequestedPolicyPage(int param0) {
        if (param0 != 2048) {
          IncomingPacketSupport.sampleFixedPointSine((byte) -71, 109);
          return IntrusiveNodeHashTable.field_c;
        }
        return IntrusiveNodeHashTable.field_c;
    }

    public static void clearStaticReferences(int param0) {
        field_b = null;
        field_c = null;
        if (param0 != 1) {
          IncomingPacketSupport.sampleFixedPointSine((byte) -16, 95);
        }
    }

    static {
        field_b = new AccountConnectionPhase();
    }
}
