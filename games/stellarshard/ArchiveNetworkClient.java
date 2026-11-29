/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class ArchiveNetworkClient {
    SecondaryNodeQueue field_o;
    static int field_f;
    static int field_n;
    static int field_b;
    static PlatformTaskDispatcher field_d;
    static String[] field_e;
    SecondaryNodeQueue field_q;
    static Sprite field_h;
    SecondaryNodeQueue field_j;
    SecondaryNodeQueue field_k;
    PacketBuffer field_c;
    int field_m;
    long field_l;
    volatile int field_g;
    PacketBuffer field_a;
    byte field_p;
    volatile int field_i;
    NetworkArchiveRequest field_r;

    final int getPriorityRequestCount(byte param0) {
        if (param0 > -77) {
          this.isPrefetchQueueFull(-118);
        }
        return this.field_o.size((byte) -7) + this.field_q.size((byte) -7);
    }

    abstract void close(byte param0);

    abstract boolean pollNetwork(int param0);

    final static AccountServiceResult createAccountErrorResult(int param0, boolean param1, String param2) {
        AccountServiceResult var3 = null;
        RuntimeException var3_ref = null;
        AccountServiceResult stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var3 = new AccountServiceResult(false);
          var3.statusCode = param0;
          var3.message = param2;
          if (!param1) {
            field_f = -59;
          }
          stackIn_3_0 = var3;
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_6_0 = var3_ref;
          stackIn_6_1 = new StringBuilder().append("fb.O(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw SavedRasterState.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    public static void clearMembershipAndRequestSupportReferences(int param0) {
        field_d = null;
        field_e = null;
        field_h = null;
        if (param0 != -2918) {
          java.applet.Applet var2 = (java.applet.Applet) null;
          ArchiveNetworkClient.configureMembershipOffers(47, (String[]) null, 113, (java.applet.Applet) null, 32, -16);
        }
    }

    final int getPrefetchRequestCount(int param0) {
        if (param0 != 0) {
          this.pollNetwork(72);
        }
        return this.field_j.size((byte) -7) + this.field_k.size((byte) -7);
    }

    final static void writeRankingListRequestPacket(int param0, byte param1, PendingRankingListRequest param2) {
        CipheredBitPacketBuffer var3 = StandardContentDialog.field_fb;
        var3.writeCipheredByte(param0, 950);
        var3.writeByte(false, param2.field_o);
        if (param1 > -117) {
          return;
        }
        try {
          var3.writeByte(false, param2.field_t);
        } catch (RuntimeException runtimeException) {
          throw SavedRasterState.wrapClientException((Throwable) ((Object) runtimeException), "fb.R(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    final boolean isPriorityQueueFull(int param0) {
        if (param0 != 2) {
          this.field_k = (SecondaryNodeQueue) null;
        }
        return 20 <= this.getPriorityRequestCount((byte) -87) ? true : false;
    }

    final NetworkArchiveRequest enqueueRequest(byte param0, int param1, boolean param2, int param3, boolean param4) {
        long var6 = ((long)param3 << 32) + (long)param1;
        if (!param4) {
          return (NetworkArchiveRequest) null;
        }
        NetworkArchiveRequest var8 = new NetworkArchiveRequest();
        var8.field_F = param0;
        var8.field_u = param2 ? true : false;
        var8.field_o = var6;
        if (param2) {
          if (!(20 > this.getPriorityRequestCount((byte) -92))) {
            throw new RuntimeException();
          }
          this.field_o.addLast((byte) 124, var8);
        } else {
          if (this.getPrefetchRequestCount(0) >= 20) {
            throw new RuntimeException();
          }
          this.field_j.addLast((byte) 125, var8);
        }
        return var8;
    }

    abstract void resetAfterValidationFailure(int param0);

    abstract void attachSocket(boolean param0, Object param1, int param2);

    final boolean isPrefetchQueueFull(int param0) {
        int var2 = -34 / ((-29 - param0) / 36);
        return this.getPrefetchRequestCount(0) >= 20 ? true : false;
    }

    final static void decodeAndQueueReflectionCheck(PacketBuffer param0, int param1, PlatformTaskDispatcher param2, int param3) {
        try {
          int var5 = 0;
          int var11_int = 0;
          int var12_int = 0;
          byte[] array$0 = null;
          RuntimeException stackIn_38_0 = null;
          StringBuilder stackIn_38_1 = null;
          String stackIn_39_2 = null;
          StringBuilder stackIn_41_1 = null;
          String stackIn_42_2 = null;
          Throwable decompiledCaughtException = null;
          RuntimeException var4 = null;
          int var6_int = 0;
          ClassNotFoundException var6 = null;
          SecurityException var6_ref = null;
          NullPointerException var6_ref2 = null;
          Exception var6_ref3 = null;
          Throwable var6_ref4 = null;
          String var7 = null;
          String var8 = null;
          int var9 = 0;
          String[] var10 = null;
          byte[][] var11 = null;
          Class[] var12 = null;
          int var13 = 0;
          int var14 = 0;
          String var15 = null;
          String var16 = null;
          int var17 = 0;
          PendingReflectionCheck var18 = null;
          byte[][] var19 = null;
          byte[][] var20 = null;
          int var13Lifetime1;
          var14 = stellarshard.field_B;
          try {
            var18 = new PendingReflectionCheck();
            var18.field_s = param0.readUnsignedByte(4);
            var18.field_l = param0.readInt(false);
            var18.field_p = new int[var18.field_s];
            var18.field_n = new int[var18.field_s];
            var18.field_k = new int[var18.field_s];
            var18.field_r = new PlatformTask[var18.field_s];
            var18.field_m = new byte[var18.field_s][][];
            var18.field_q = new PlatformTask[var18.field_s];
            if (param3 != 20) {
              return;
            }
            for (var5 = 0; var5 < var18.field_s; var5++) {
              try {
                var6_int = param0.readUnsignedByte(4);
                if (var6_int != 0 &&
                  var6_int != 1 &&
                  var6_int != 2) {
                  if (3 == var6_int ||
                    var6_int == 4) {
                    var7 = param0.readString((byte) 106);
                    var8 = param0.readString((byte) 117);
                    var9 = param0.readUnsignedByte(param3 ^ 16);
                    var10 = new String[var9];
                    for (var11_int = 0; var9 > var11_int; var11_int++) {
                      var10[var11_int] = param0.readString((byte) 85);
                    }
                    var20 = new byte[var9][];
                    var19 = var20;
                    var11 = var19;
                    if (var6_int == 3) {
                      for (var12_int = 0; var9 > var12_int; var12_int++) {
                        var13 = param0.readInt(false);
                        array$0 = new byte[var13];
                        var11[var12_int] = array$0;
                        param0.readBytes(0, (byte) -106, var13, var20[var12_int]);
                      }
                    }
                    var18.field_k[var5] = var6_int;
                    var12 = new Class[var9];
                    var17 = 0;
                    var13Lifetime1 = var17;
                    while (var9 > var17) {
                      var12[var17] = PendingProgressReply.resolveTypeDescriptor(var10[var17], -61);
                      var17++;
                    }
                    var18.field_q[var5] = param2.requestDeclaredMethod(var8, var12, param3 + 94, PendingProgressReply.resolveTypeDescriptor(var7, ClientClock.bitwiseXor(param3, -73)));
                    var18.field_m[var5] = var20;
                  }
                } else {
                  var15 = param0.readString((byte) 102);
                  var7 = var15;
                  var16 = param0.readString((byte) 102);
                  var8 = var16;
                  var9 = 0;
                  if (var6_int == 1) {
                    var9 = param0.readInt(false);
                  }
                  var18.field_k[var5] = var6_int;
                  var18.field_n[var5] = var9;
                  var18.field_r[var5] = param2.requestDeclaredField(PendingProgressReply.resolveTypeDescriptor(var15, -112), 0, var16);
                }
              } catch (java.lang.ClassNotFoundException decompiledCaughtParameter0) {
                decompiledCaughtException = decompiledCaughtParameter0;
                var6 = (ClassNotFoundException) (Object) decompiledCaughtException;
                var18.field_p[var5] = -1;
              } catch (java.lang.SecurityException decompiledCaughtParameter1) {
                decompiledCaughtException = decompiledCaughtParameter1;
                var6_ref = (SecurityException) (Object) decompiledCaughtException;
                var18.field_p[var5] = -2;
              } catch (java.lang.NullPointerException decompiledCaughtParameter2) {
                decompiledCaughtException = decompiledCaughtParameter2;
                var6_ref2 = (NullPointerException) (Object) decompiledCaughtException;
                var18.field_p[var5] = -3;
              } catch (java.lang.Exception decompiledCaughtParameter3) {
                decompiledCaughtException = decompiledCaughtParameter3;
                var6_ref3 = (Exception) (Object) decompiledCaughtException;
                var18.field_p[var5] = -4;
              } catch (java.lang.Throwable decompiledCaughtParameter4) {
                decompiledCaughtException = decompiledCaughtParameter4;
                var6_ref4 = decompiledCaughtException;
                var18.field_p[var5] = -5;
              }
            }
            ReflectionCheckQueue.field_c.addLast(param3 - 136, var18);
            return;
          } catch (java.lang.RuntimeException decompiledCaughtParameter5) {
            decompiledCaughtException = decompiledCaughtParameter5;
            var4 = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_38_0 = var4;
            stackIn_38_1 = new StringBuilder().append("fb.S(");
            if (param0 == null) {
              stackIn_39_2 = "null";
            } else {
              stackIn_39_2 = "{...}";
            }
            stackIn_41_1 = ((StringBuilder) (Object) stackIn_38_1).append(stackIn_39_2).append(',').append(param1).append(',');
            if (param2 == null) {
              stackIn_42_2 = "null";
            } else {
              stackIn_42_2 = "{...}";
            }
            throw SavedRasterState.wrapClientException((Throwable) ((Object) stackIn_38_0), ((StringBuilder) (Object) stackIn_41_1).append(stackIn_42_2).append(',').append(param3).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final static void configureMembershipOffers(int param0, String[] param1, int param2, java.applet.Applet param3, int param4, int param5) {
        int var7 = 0;
        RuntimeException stackIn_21_0 = null;
        StringBuilder stackIn_21_1 = null;
        String stackIn_22_2 = null;
        StringBuilder stackIn_24_1 = null;
        String stackIn_25_2 = null;
        RuntimeException decompiledCaughtException = null;
        String var6 = null;
        RuntimeException var6_ref = null;
        int var8 = 0;
        PlatformTaskDispatcher var9 = null;
        var8 = stellarshard.field_B;
        try {
          ChatHistory.field_d = param3.getParameter("overxgames");
          if (ChatHistory.field_d == null) {
            ChatHistory.field_d = "0";
          }
          TextFieldRenderer.field_r = param3.getParameter("overxachievements");
          if (null == TextFieldRenderer.field_r) {
            TextFieldRenderer.field_r = "0";
          }
          var6 = param3.getParameter("currency");
          if (var6 == null) {
            DebouncedFieldValidator.field_a = 2;
          } else {
            if (!RichTextWidget.canParseDecimalInt((byte) 19, (CharSequence) ((Object) var6))) {
              DebouncedFieldValidator.field_a = 2;
            } else {
              DebouncedFieldValidator.field_a = ResourceArchive.parseDecimalInt((CharSequence) ((Object) var6), (byte) 125);
            }
          }
          ArchiveRequest.field_x = param5;
          ViewportSizingController.field_a = param0;
          ArchiveRequest.field_t = param2;
          DraggableWidgetContainer.field_C = new Sprite[param1.length];
          for (var7 = 0; param1.length > var7; var7++) {
            DraggableWidgetContainer.field_C[var7] = new Sprite(317, 34);
          }
          if (param4 != -1) {
            var9 = (PlatformTaskDispatcher) null;
            ArchiveNetworkClient.decodeAndQueueReflectionCheck((PacketBuffer) null, 60, (PlatformTaskDispatcher) null, 71);
          }
          SessionInputState.field_d = param1;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6_ref = decompiledCaughtException;
          stackIn_21_0 = var6_ref;
          stackIn_21_1 = new StringBuilder().append("fb.L(").append(param0).append(',');
          if (param1 == null) {
            stackIn_22_2 = "null";
          } else {
            stackIn_22_2 = "{...}";
          }
          stackIn_24_1 = ((StringBuilder) (Object) stackIn_21_1).append(stackIn_22_2).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_25_2 = "null";
          } else {
            stackIn_25_2 = "{...}";
          }
          throw SavedRasterState.wrapClientException((Throwable) ((Object) stackIn_21_0), ((StringBuilder) (Object) stackIn_24_1).append(stackIn_25_2).append(',').append(param4).append(',').append(param5).append(')').toString());
        }
    }

    ArchiveNetworkClient() {
        this.field_o = new SecondaryNodeQueue();
        this.field_q = new SecondaryNodeQueue();
        this.field_j = new SecondaryNodeQueue();
        this.field_k = new SecondaryNodeQueue();
        this.field_c = new PacketBuffer(6);
        this.field_p = (byte) 0;
        this.field_i = 0;
        this.field_g = 0;
        this.field_a = new PacketBuffer(10);
    }

    static {
        field_n = 0;
        field_f = 0;
    }
}
