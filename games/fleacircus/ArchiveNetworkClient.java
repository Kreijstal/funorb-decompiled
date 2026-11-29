/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class ArchiveNetworkClient {
    static LoginPacketSupport field_e;
    SecondaryNodeQueue field_o;
    static String field_i;
    static int field_a;
    static int field_l;
    static String field_j;
    static int field_r;
    SecondaryNodeQueue field_q;
    SecondaryNodeQueue field_n;
    SecondaryNodeQueue field_h;
    int field_k;
    long field_m;
    PacketBuffer field_d;
    PacketBuffer field_f;
    byte field_g;
    volatile int field_b;
    volatile int field_c;
    NetworkArchiveRequest field_p;

    abstract boolean pollNetwork(byte param0);

    abstract void close(int param0);

    final static void discardCountryListResponse(int param0, String param1) {
        try {
          if (param0 != 61) {
            String var3 = (String) null;
            ArchiveNetworkClient.discardCountryListResponse(86, (String) null);
          }
        } catch (RuntimeException runtimeException) {
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) runtimeException), "w.I(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final boolean isPriorityQueueFull(int param0) {
        int var2 = -6 / ((-53 - param0) / 34);
        return this.getPriorityRequestCount(1) >= 20 ? true : false;
    }

    abstract void resetAfterValidationFailure(byte param0);

    public static void clearStaticReferences(int param0) {
        field_i = null;
        int var1 = 114 / ((param0 + 33) / 34);
        field_e = null;
        field_j = null;
    }

    abstract void attachSocket(Object param0, boolean param1, byte param2);

    final static RgbSprite[] loadRgbSpriteFramesById(int param0, int param1, int param2, ResourceArchive param3) {
        int var4_int = 0;
        RuntimeException var4 = null;
        Object stackIn_2_0 = null;
        RgbSprite[] stackIn_4_0 = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var4_int = -54 % ((36 - param0) / 55);
          if (DelayedInboundPacket.decodeSpriteSheetFromArchive(param3, -32180, param2, param1)) {
            stackIn_4_0 = FullscreenNoticeType.buildDecodedRgbOrArgbSprites(-128);
            return stackIn_4_0;
          }
          stackIn_2_0 = null;
          return (RgbSprite[]) (stackIn_2_0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_7_0 = var4;
          stackIn_7_1 = new StringBuilder().append("w.D(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(')').toString());
        }
    }

    final NetworkArchiveRequest enqueueRequest(int param0, boolean param1, int param2, int param3, byte param4) {
        NetworkArchiveRequest stackIn_2_0 = null;
        boolean stackIn_3_1 = false;
        long var6;
        NetworkArchiveRequest var8;
        var6 = (long)param2 + ((long)param3 << 32);
        var8 = new NetworkArchiveRequest();
        stackIn_2_0 = var8;
        stackIn_3_1 = (!param1) ? false : true;
        stackIn_2_0.field_v = stackIn_3_1;
        var8.field_E = param4;
        var8.field_j = var6;
        if (param0 <= 126) {
          field_a = 47;
        }
        if (!param1) {
          if (this.getPrefetchRequestCount(-83) >= 20) {
            throw new RuntimeException();
          }
          this.field_n.addLast(var8, -1089421886);
          return var8;
        }
        if (this.getPriorityRequestCount(1) >= 20) {
          throw new RuntimeException();
        }
        this.field_o.addLast(var8, -1089421886);
        return var8;
    }

    final int getPrefetchRequestCount(int param0) {
        if (param0 <= -52) {
          return this.field_n.size((byte) 67) + this.field_h.size((byte) 20);
        }
        this.field_d = (PacketBuffer) null;
        return this.field_n.size((byte) 67) + this.field_h.size((byte) 20);
    }

    final boolean isPrefetchQueueFull(int param0) {
        int var2 = -126 % ((73 - param0) / 37);
        return this.getPrefetchRequestCount(-88) >= 20 ? true : false;
    }

    final static String readSavedAppletSettings(int param0, java.applet.Applet param1) {
        try {
          int var6 = 0;
          String var3 = null;
          String var4 = null;
          String[] var5 = null;
          int var7 = 0;
          int var8 = 0;
          String var9 = null;
          String stackIn_6_0 = null;
          String stackIn_12_0 = null;
          String stackIn_14_0 = null;
          RuntimeException stackIn_17_0 = null;
          StringBuilder stackIn_17_1 = null;
          String stackIn_18_2 = null;
          Throwable decompiledCaughtException = null;
          Throwable var2 = null;
          RuntimeException var2_ref = null;
          var8 = fleas.field_A ? 1 : 0;
          try {
            try {
              var9 = param1.getParameter("cookieprefix");
              var3 = var9 + "settings";
              var4 = (String) (JavaScriptBridge.callWithoutArguments("getcookies", param1, param0 - 250));
              var5 = NoticeActionState.splitOnCharacter(';', 122, var4);
              for (var6 = param0; var5.length > var6; var6++) {
                var7 = var5[var6].indexOf('=');
                if (var7 >= 0 &&
                  var5[var6].substring(0, var7).trim().equals(var3)) {
                  stackIn_6_0 = var5[var6].substring(1 + var7).trim();
                  return stackIn_6_0;
                }
              }
            } catch (java.lang.Throwable decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var2 = decompiledCaughtException;
            }
            if (CorrectedClock.field_g == null) {
              stackIn_14_0 = param1.getParameter("settings");
              return stackIn_14_0;
            }
            stackIn_12_0 = CorrectedClock.field_g;
            return stackIn_12_0;
          } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            var2_ref = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_17_0 = var2_ref;
            stackIn_17_1 = new StringBuilder().append("w.J(").append(param0).append(',');
            if (param1 == null) {
              stackIn_18_2 = "null";
            } else {
              stackIn_18_2 = "{...}";
            }
            throw GameAppletSupport.wrapClientException((Throwable) ((Object) stackIn_17_0), ((StringBuilder) (Object) stackIn_17_1).append(stackIn_18_2).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final int getPriorityRequestCount(int param0) {
        if (param0 == 1) {
          return this.field_o.size((byte) 5) + this.field_q.size((byte) 9);
        }
        this.field_g = (byte) 23;
        return this.field_o.size((byte) 5) + this.field_q.size((byte) 9);
    }

    ArchiveNetworkClient() {
        this.field_o = new SecondaryNodeQueue();
        this.field_q = new SecondaryNodeQueue();
        this.field_n = new SecondaryNodeQueue();
        this.field_h = new SecondaryNodeQueue();
        this.field_d = new PacketBuffer(6);
        this.field_c = 0;
        this.field_g = (byte) 0;
        this.field_b = 0;
        this.field_f = new PacketBuffer(10);
    }

    static {
        field_e = new LoginPacketSupport();
        field_i = "<%0>Trapdoor:<%1> if a flea stands on one of these, it opens and the flea falls through.";
        field_j = "Data server full or too many connections from your address. Please try again in a few minutes.";
    }
}
