/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class DiskCacheWorker implements Runnable {
    private DualLinkNodeDeque field_d;
    static int field_c;
    static String[] field_f;
    private Thread field_e;
    private boolean field_a;
    int field_b;

    public static void clearStaticReferences(byte param0) {
        if (param0 <= 50) {
          return;
        }
        field_f = null;
    }

    final static int processLeaderboardMenuInput(int param0) {
        int stackIn_28_0 = 0;
        RuntimeException decompiledCaughtException = null;
        int var1_int = 0;
        RuntimeException var1 = null;
        int var2 = 0;
        int var3 = 0;
        int var4 = 0;
        long var5 = 0L;
        int var7 = 0;
        int var8 = 0;
        var8 = Bounce.field_N;
        try {
          var1_int = 0;
          var3 = 115 % ((param0 - 53) / 58);
          var2 = 0;
          while (DisplayNameSelectionPanel.pollKeyEvent((byte) -15)) {
            LeaderboardMenuState.field_f.handleMenuSelectionKey((byte) 110);
            if (LeaderboardMenuState.field_f.hasSelectionActivationInput(-1)) {
              var1_int = 1;
            }
            if (13 != ArchiveLoadStep.field_f) {
              continue;
            }
            var2 = 1;
          }
          LeaderboardMenuState.field_f.updatePointerSelection(EmailLoginCredentials.findMenuActionAt(DialogMessagePane.field_C, (byte) -94, StripedProgressWidget.field_y), EmailLoginCredentials.findMenuActionAt(AppletClientReference.field_a, (byte) -125, ClientStartupResources.field_a), -798);
          if (LeaderboardMenuState.field_f.hasSelectionActivationInput(-1)) {
            var1_int = 1;
          }
          var4 = 0;
          if (var1_int != 0 &&
            0 <= LeaderboardMenuState.field_f.field_b) {
            var4 = CipherPacketBuffer.field_n[LeaderboardMenuState.field_f.field_b];
            if (var4 == 2 ||
              var4 == 5) {
              LabeledWidgetContainer.clearLeaderboardPanelState((byte) 105);
            }
          } else {
            if (var2 != 0 &&
              QuickChatPhraseDefinition.field_u != 2) {
              LabeledWidgetContainer.clearLeaderboardPanelState((byte) 52);
            }
          }
          if (0 == var4 &&
            QuickChatPhraseDefinition.field_u == 2) {
            var5 = ClientClock.correctedCurrentTimeMillis(84) - KeyDisplayNames.field_a;
            var7 = (int)((-var5 + 10999L) / 1000L);
            if (0 >= var7) {
              EmailFormatValidator.rebuildLeaderboardMenu(true, -25698, 5);
              var4 = 2;
            }
          }
          stackIn_28_0 = var4;
          return stackIn_28_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) var1), "vi.A(" + param0 + ')');
        }
    }

    final static void handleLeaderboardResponsePacket(int param0) {
        int var8_int = 0;
        String[][] dupTemp$0 = null;
        long[][] dupTemp$1 = null;
        int[][] dupTemp$2 = null;
        int var19 = 0;
        int incrementValue$3 = 0;
        int incrementValue$4 = 0;
        int incrementValue$5 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        int var2 = 0;
        int var3 = 0;
        long var4 = 0L;
        LeaderboardQuery var4_ref_sa = null;
        int var5 = 0;
        LeaderboardSubmission var6 = null;
        int var6_int = 0;
        int var7 = 0;
        String[][] var8 = null;
        String[][] var9 = null;
        long[][] var10 = null;
        int[][] var11 = null;
        int var12 = 0;
        int var13 = 0;
        int var14 = 0;
        int var15 = 0;
        int var16 = 0;
        int var17 = 0;
        int var18 = 0;
        int var20 = 0;
        String var21 = null;
        long var22 = 0L;
        int var24 = 0;
        int var25 = 0;
        int var26 = 0;
        CipherPacketBuffer var27 = null;
        int var3Lifetime1;
        int var25Lifetime1;
        int var25Lifetime2;
        var26 = Bounce.field_N;
        try {
          var27 = TaggedServerDataRequest.field_g;
          if (param0 != 1) {
            return;
          }
          var2 = var27.readUnsignedByte((byte) -91);
          if (var2 == 0) {
            var3 = var27.readUnsignedShort(-1640531527);
            var4_ref_sa = (LeaderboardQuery) (LoginCredentialsFactory.field_f.beginForward((byte) -113));
            while (var4_ref_sa != null) {
              if (var3 != var4_ref_sa.field_n) {
                var4_ref_sa = (LeaderboardQuery) (LoginCredentialsFactory.field_f.nextForward((byte) -65));
                continue;
              }
              break;
            }
            if (var4_ref_sa == null) {
              ClientConnectionSupport.closeGameConnection((byte) 18);
              return;
            }
            var5 = var27.readUnsignedByte((byte) -105);
            if (var5 != 0) {
              var6_int = var4_ref_sa.field_g;
              ArchiveNetworkClient.field_f[0].field_b = SocialListPriority.field_b;
              var7 = var4_ref_sa.field_m;
              ArchiveNetworkClient.field_f[0].field_a = null;
              ArchiveNetworkClient.field_f[0].field_e = false;
              for (var8_int = 1; var5 > var8_int; var8_int++) {
                ArchiveNetworkClient.field_f[var8_int].field_b = var27.readString(true);
                ArchiveNetworkClient.field_f[var8_int].field_e = false;
                if (var27.readUnsignedByte((byte) -99) != 1) {
                  ArchiveNetworkClient.field_f[var8_int].field_a = null;
                } else {
                  ArchiveNetworkClient.field_f[var8_int].field_a = var27.readString(true);
                }
              }
              dupTemp$0 = new String[3][var6_int];
              var4_ref_sa.field_h = dupTemp$0;
              var8 = dupTemp$0;
              var9 = new String[3][var6_int];
              dupTemp$1 = new long[3][var6_int];
              var4_ref_sa.field_l = dupTemp$1;
              var10 = dupTemp$1;
              dupTemp$2 = new int[3][var7 * var6_int];
              var4_ref_sa.field_o = dupTemp$2;
              var11 = dupTemp$2;
              var12 = 0;
              var13 = 0;
              var14 = 0;
              var15 = 0;
              var16 = 0;
              var17 = 0;
              var18 = var27.readUnsignedByte((byte) -68);
              if (var18 > 0) {
                for (var19 = 0; var18 > var19; var19++) {
                  var20 = var27.readUnsignedByte((byte) -74);
                  var21 = ArchiveNetworkClient.field_f[var20].field_b;
                  var22 = var27.readLong((byte) -121);
                  var24 = var27.position;
                  if (var6_int > var19) {
                    var8[0][var12] = var21;
                    var9[0][var12] = ArchiveNetworkClient.field_f[var20].field_a;
                    var10[0][var12] = var22;
                    var12++;
                    for (var25 = 0; var25 < var7; var25++) {
                      incrementValue$3 = var15;
                      var15++;
                      var11[0][incrementValue$3] = var27.readInt(-3);
                    }
                  }
                  if (var21 != null &&
                    ValidationStatusWidget.isLocalPlayerName(var21, 126)) {
                    var8[1][var13] = SocialListPriority.field_b;
                    var9[1][var13] = null;
                    var10[1][var13] = var22;
                    var27.position = var24;
                    var13++;
                    for (var25Lifetime1 = 0; var25Lifetime1 < var7; var25Lifetime1++) {
                      incrementValue$4 = var16;
                      var16++;
                      var11[1][incrementValue$4] = var27.readInt(-3);
                    }
                  }
                  if (var14 < var6_int &&
                    !ArchiveNetworkClient.field_f[var20].field_e) {
                    ArchiveNetworkClient.field_f[var20].field_e = true;
                    var8[2][var14] = var21;
                    var9[2][var14] = ArchiveNetworkClient.field_f[var20].field_a;
                    var10[2][var14] = var22;
                    var27.position = var24;
                    var14++;
                    for (var25Lifetime2 = 0; var25Lifetime2 < var7; var25Lifetime2++) {
                      incrementValue$5 = var17;
                      var17++;
                      var11[2][incrementValue$5] = var27.readInt(-3);
                    }
                  }
                }
              }
            }
            var4_ref_sa.field_i = true;
            var4_ref_sa.unlink(2);
            return;
          }
          if (var2 == 1) {
            var3Lifetime1 = var27.readUnsignedShort(-1640531527);
            var4 = var27.readLong((byte) -121);
            var6 = (LeaderboardSubmission) (MenuOverlay.field_b.beginForward((byte) -92));
            while (var6 != null) {
              if (var6.field_j != var3Lifetime1) {
                var6 = (LeaderboardSubmission) (MenuOverlay.field_b.nextForward((byte) -42));
                continue;
              }
              break;
            }
            if (var6 == null) {
              ClientConnectionSupport.closeGameConnection((byte) 18);
              return;
            }
            var6.field_o = var4;
            var6.unlink(2);
            return;
          }
          ValidatedTextField.reportClientError((Throwable) null, (byte) 100, "HS1: " + ValidationStatusIcon.formatPacketDiagnostics(-105));
          ClientConnectionSupport.closeGameConnection((byte) 18);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) var1), "vi.G(" + param0 + ')');
        }
    }

    final void shutdown(int param0) {
        try {
          this.field_a = true;
          synchronized (this.field_d) {
            this.field_d.notifyAll();
          }
          try {
            if (param0 != -1) {
              DiskCacheWorker.processLeaderboardMenuInput(-89);
            }
            this.field_e.join();
          } catch (InterruptedException interruptedException) {
          }
          this.field_e = null;
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final static java.applet.Applet getActiveApplet(int param0) {
        if (MeshMaterial.field_c != null) {
          return MeshMaterial.field_c;
        }
        if (param0 != 0) {
          DiskCacheWorker.handleLeaderboardResponsePacket(-98);
        }
        return (java.applet.Applet) ((Object) AppletClientReference.field_c);
    }

    private final void enqueue(DiskArchiveRequest param0, int param1) {
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        Throwable decompiledCaughtException = null;
        Object var3 = null;
        RuntimeException var3_ref = null;
        try {
          var3 = this.field_d;
          synchronized (var3) {
            this.field_d.addLast((byte) -78, param0);
            this.field_b = this.field_b + 1;
            if (param1 > -25) {
              field_c = 84;
            }
            this.field_d.notifyAll();
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = (RuntimeException) (Object) decompiledCaughtException;
          stackIn_10_0 = var3_ref;
          stackIn_10_1 = new StringBuilder().append("vi.F(");
          if (param0 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',').append(param1).append(')').toString());
        }
    }

    final DiskArchiveRequest requestRead(int param0, int param1, SectorCacheStore param2) {
        DiskArchiveRequest var4 = null;
        RuntimeException var4_ref = null;
        DiskArchiveRequest stackIn_1_0 = null;
        RuntimeException stackIn_4_0 = null;
        StringBuilder stackIn_4_1 = null;
        String stackIn_5_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var4 = new DiskArchiveRequest();
          var4.field_r = param2;
          var4.field_m = false;
          var4.field_p = param0;
          var4.field_j = (long)param1;
          this.enqueue(var4, -126);
          stackIn_1_0 = var4;
          return stackIn_1_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4_ref = decompiledCaughtException;
          stackIn_4_0 = var4_ref;
          stackIn_4_1 = new StringBuilder().append("vi.D(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_5_2 = "null";
          } else {
            stackIn_5_2 = "{...}";
          }
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) stackIn_4_0), ((StringBuilder) (Object) stackIn_4_1).append(stackIn_5_2).append(')').toString());
        }
    }

    final DiskArchiveRequest readNow(int param0, SectorCacheStore param1, boolean param2) {
        DiskArchiveRequest var4 = null;
        RuntimeException var4_ref = null;
        Object var5 = null;
        DiskArchiveRequest var6 = null;
        int var8 = 0;
        DiskArchiveRequest stackIn_8_0 = null;
        DiskArchiveRequest stackIn_16_0 = null;
        boolean stackIn_17_1 = false;
        DiskArchiveRequest stackIn_18_0 = null;
        RuntimeException stackIn_21_0 = null;
        StringBuilder stackIn_21_1 = null;
        String stackIn_22_2 = null;
        Throwable decompiledCaughtException = null;
        var8 = Bounce.field_N;
        try {
          var4 = new DiskArchiveRequest();
          var4.field_p = 1;
          var5 = this.field_d;
          synchronized (var5) {
            var6 = (DiskArchiveRequest) (this.field_d.beginForward(-86));
            while (var6 != null) {
              if (~(long)param0 == ~var6.field_j &&
                param1 == var6.field_r &&
                2 == var6.field_p) {
                var4.field_n = false;
                var4.field_s = var6.field_s;
                stackIn_8_0 = var4;
                return stackIn_8_0;
              }
              var6 = (DiskArchiveRequest) (this.field_d.nextForward(0));
            }
          }
          var4.field_s = param1.read(106, param0);
          stackIn_16_0 = var4;
          stackIn_17_1 = (param2);
          stackIn_16_0.field_m = stackIn_17_1;
          var4.field_n = false;
          stackIn_18_0 = var4;
          return stackIn_18_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4_ref = (RuntimeException) (Object) decompiledCaughtException;
          stackIn_21_0 = var4_ref;
          stackIn_21_1 = new StringBuilder().append("vi.C(").append(param0).append(',');
          if (param1 == null) {
            stackIn_22_2 = "null";
          } else {
            stackIn_22_2 = "{...}";
          }
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) stackIn_21_0), ((StringBuilder) (Object) stackIn_21_1).append(stackIn_22_2).append(',').append(param2).append(')').toString());
        }
    }

    final DiskArchiveRequest requestWrite(SectorCacheStore param0, int param1, byte param2, byte[] param3) {
        DiskArchiveRequest var5 = null;
        RuntimeException var5_ref = null;
        int var6 = 0;
        DiskArchiveRequest stackIn_1_0 = null;
        RuntimeException stackIn_4_0 = null;
        StringBuilder stackIn_4_1 = null;
        String stackIn_5_2 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var5 = new DiskArchiveRequest();
          var5.field_m = false;
          var5.field_s = param3;
          var6 = 92 / ((-20 - param2) / 55);
          var5.field_r = param0;
          var5.field_p = 2;
          var5.field_j = (long)param1;
          this.enqueue(var5, -117);
          stackIn_1_0 = var5;
          return stackIn_1_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5_ref = decompiledCaughtException;
          stackIn_4_0 = var5_ref;
          stackIn_4_1 = new StringBuilder().append("vi.E(");
          if (param0 == null) {
            stackIn_5_2 = "null";
          } else {
            stackIn_5_2 = "{...}";
          }
          stackIn_7_1 = ((StringBuilder) (Object) stackIn_4_1).append(stackIn_5_2).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) stackIn_4_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(')').toString());
        }
    }

    public final void run() {
        try {
          InterruptedException interruptedException = null;
          int var5 = 0;
          DiskArchiveRequest var7 = null;
          int decompiledRegionSelector0 = 0;
          Throwable decompiledCaughtException = null;
          Object var2 = null;
          Exception var2_ref = null;
          String var6 = null;
          var5 = Bounce.field_N;
          while (!this.field_a) {
            var2 = this.field_d;
            synchronized (var2) {
              var7 = (DiskArchiveRequest) (this.field_d.removeFirst(-1));
              if (var7 != null) {
                this.field_b = this.field_b - 1;
                decompiledRegionSelector0 = 1;
              } else {
                try {
                  this.field_d.wait();
                } catch (java.lang.InterruptedException decompiledCaughtParameter0) {
                  decompiledCaughtException = decompiledCaughtParameter0;
                  interruptedException = (InterruptedException) (Object) decompiledCaughtException;
                }
                decompiledRegionSelector0 = 0;
              }
            }
            if (decompiledRegionSelector0 == 0) {
              continue;
            }
            try {
              if (var7.field_p == 2) {
                var7.field_r.write(var7.field_s.length, (byte) 118, (int)var7.field_j, var7.field_s);
                var7.field_n = false;
              } else {
                if (3 == var7.field_p) {
                  var7.field_s = var7.field_r.read(102, (int)var7.field_j);
                  var7.field_n = false;
                } else {
                  var7.field_n = false;
                }
              }
            } catch (java.lang.Exception decompiledCaughtParameter1) {
              decompiledCaughtException = decompiledCaughtParameter1;
              var2_ref = (Exception) (Object) decompiledCaughtException;
              var6 = (String) null;
              ValidatedTextField.reportClientError((Throwable) ((Object) var2_ref), (byte) 100, (String) null);
              var7.field_n = false;
            }
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    DiskCacheWorker(PlatformTaskDispatcher param0) {
        PlatformTask var2 = null;
        this.field_d = new DualLinkNodeDeque();
        this.field_a = false;
        this.field_b = 0;
        try {
          var2 = param0.requestThreadStart(5, (byte) -123, (Runnable) (this));
          while (0 == var2.status) {
            SecondaryNodeDeque.sleepMillis(10L, 19406);
          }
          if (var2.status == 2) {
            throw new RuntimeException();
          }
          this.field_e = (Thread) (var2.result);
        } catch (RuntimeException runtimeException) {
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) runtimeException), "vi.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_c = 0;
        field_f = new String[]{"Move back to the previous menu level.", "Return to the top level of the menu.", "Auto-respond to the last thing in your chat window.", "Open the Quick Chat menu.", "Repeat the last thing you said.", "Close the Quick Chat menu."};
    }
}
