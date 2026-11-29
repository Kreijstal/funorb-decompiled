/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class QuickChatPhraseLoader {
    private WeightedLruCache field_f;
    private ResourceArchive field_g;
    static GameConnectionPhase field_c;
    static String field_e;
    static int field_b;
    static String field_a;
    private ResourceArchive field_d;

    public static void clearStaticReferences(byte param0) {
        if (param0 > -51) {
          return;
        }
        field_a = null;
        field_c = null;
        field_e = null;
    }

    final static boolean isAsciiLetterOrDigit(boolean param0, char param1) {
        boolean stackIn_28_0 = false;
        boolean stackIn_50_0 = false;
        boolean stackIn_64_0 = false;
        if (param0) {
          field_e = (String) null;
          if (48 > param1) {
            if (65 <= param1 &&
              param1 <= 90) {
              return true;
            }
            if (param1 < 97) {
              return false;
            }
            if (param1 > 122) {
              return false;
            }
            return true;
          }
          if (param1 <= 57) {
            return true;
          }
          if (65 > param1) {
            if (param1 < 97) {
              return false;
            }
            if (param1 <= 122) {
              return true;
            }
            return false;
          }
          if (param1 <= 90) {
            return true;
          }
          stackIn_28_0 = (param1 >= 97) && (param1 <= 122);
          return stackIn_28_0;
        }
        if (48 > param1) {
          if (65 > param1) {
            if (param1 < 97) {
              return false;
            }
            if (param1 > 122) {
              return false;
            }
            return true;
          }
          if (param1 <= 90) {
            return true;
          }
          stackIn_64_0 = (param1 >= 97) && (param1 <= 122);
          return stackIn_64_0;
        }
        if (param1 <= 57) {
          return true;
        }
        if (65 > param1) {
          if (param1 < 97) {
            return false;
          }
          if (param1 > 122) {
            return false;
          }
          return true;
        }
        if (param1 <= 90) {
          return true;
        }
        stackIn_50_0 = (param1 >= 97) && (param1 <= 122);
        return stackIn_50_0;
    }

    final QuickChatPhrase getQuickChatPhrase(int param0, int param1) {
        byte[] var4 = null;
        if (param0 != -11244) {
          return (QuickChatPhrase) null;
        }
        QuickChatPhrase var3 = (QuickChatPhrase) (this.field_f.getCachedValue((long)param1, 0));
        if (var3 != null) {
          return var3;
        }
        if (param1 >= 32768) {
          var4 = this.field_g.getFile(1, false, 32767 & param1);
        } else {
          var4 = this.field_d.getFile(1, false, param1);
        }
        var3 = new QuickChatPhrase();
        if (var4 != null) {
          var3.decodeQuickChatPhrase((byte) 67, new PacketBuffer(var4));
        }
        if (param1 >= 32768) {
          var3.markRepliesAsGlobalPhrases((byte) -77);
        }
        this.field_f.putCachedValue(var3, (byte) -100, (long)param1);
        return var3;
    }

    final static void resendPendingRankingRequests(int param0, int param1) {
        PendingRankingRequest var2 = null;
        int var3 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2_ref = null;
        var3 = OrbDefence.field_D ? 1 : 0;
        try {
          if (param0 != 15968) {
            QuickChatPhraseLoader.clearStaticReferences((byte) 53);
          }
          var2 = (PendingRankingRequest) (ProxySocketConnector.field_h.beginForward((byte) -25));
          while (var2 != null) {
            MeshMaterial.writeRankingRequestPacket(var2, param1, param0 ^ 15999);
            var2 = (PendingRankingRequest) (ProxySocketConnector.field_h.nextForward(853));
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) var2_ref), "nh.C(" + param0 + ',' + param1 + ')');
        }
    }

    private QuickChatPhraseLoader() throws Throwable {
        throw new Error();
    }

    static {
        field_e = "Wave";
        field_a = "ENERGY";
        field_c = new GameConnectionPhase();
    }
}
