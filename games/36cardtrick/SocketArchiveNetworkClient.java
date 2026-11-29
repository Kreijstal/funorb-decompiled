/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

final class SocketArchiveNetworkClient extends ArchiveNetworkClient {
    static int field_o;
    private BufferedSocket field_m;
    static ValidationResultCode field_n;

    final static AccountRequestText getLoginNamePrefill(int param0) {
        if (param0 != 48) {
          field_n = (ValidationResultCode) null;
        }
        return new AccountRequestText(QuickChatPhraseLoader.getRequestedAccountNameText(-7705), UsernameLoginAndArchiveState.isAccountNameValidationPending(104));
    }

    public static void resetStaticState(int param0) {
        field_n = null;
        if (param0 != -14282) {
          field_o = -16;
        }
    }

    final void resetAfterValidationFailure(byte param0) {
        try {
          this.field_m.close(true);
        } catch (Exception exception) {
        }
        if (param0 != 0) {
          SocketArchiveNetworkClient.showBrowserLinkPanel((byte) 104);
        }
        this.field_b = this.field_b + 1;
        this.field_m = null;
        this.field_l = -1;
        this.field_f = (byte)(int)(1.0 + 255.0 * Math.random());
    }

    final void close(int param0) {
        if (this.field_m != null) {
          this.field_m.close(true);
        }
        if (param0 <= 22) {
          SocketArchiveNetworkClient.recordRankingRow(124, 36, 81, 117, -47, 33);
        }
    }

    final boolean pollNetwork(byte param0) {
        try {
          int stackIn_46_0 = 0;
          int stackIn_61_0 = 0;
          Throwable decompiledCaughtException = null;
          long var2_long = 0L;
          int var2_int = 0;
          NetworkArchiveRequest var2 = null;
          IOException var2_ref = null;
          NetworkArchiveRequest var3 = null;
          int var3_int = 0;
          Exception var3_ref = null;
          int var4 = 0;
          Exception var5_ref_Exception = null;
          int var5 = 0;
          int var6 = 0;
          int var7 = 0;
          int var8 = 0;
          int var9 = 0;
          int var10 = 0;
          int var11 = 0;
          long var12 = 0L;
          Object var14 = null;
          NetworkArchiveRequest var14_ref = null;
          int var15 = 0;
          int var16 = 0;
          int var2_intLifetime1;
          var16 = Main.field_T;
          if (null != this.field_m) {
            var2_long = ClientClockAndStartupResources.correctedCurrentTimeMillis(25);
            var4 = (int)(-this.field_d + var2_long);
            this.field_d = var2_long;
            if (var4 > 200) {
              var4 = 200;
            }
            this.field_k = this.field_k + var4;
            if (this.field_k > 30000) {
              try {
                this.field_m.close(true);
              } catch (java.lang.Exception decompiledCaughtParameter0) {
                decompiledCaughtException = decompiledCaughtParameter0;
                var5_ref_Exception = (Exception) (Object) decompiledCaughtException;
              }
              this.field_m = null;
            }
          }
          if (null == this.field_m) {
            if (0 != this.getPriorityRequestCount((byte) -35)) {
              return false;
            }
            if (this.getPrefetchRequestCount(-21040) == 0) {
              return true;
            }
            return false;
          }
          try {
            this.field_m.checkWriteError((byte) -44);
            var2_int = -9 / ((-82 - param0) / 34);
            var3 = (NetworkArchiveRequest) (this.field_g.beginForward((byte) -112));
            while (var3 != null) {
              this.field_c.position = 0;
              this.field_c.writeByte(-9469, 1);
              this.field_c.writeLong40(var3.field_j, 101);
              this.field_m.queueWrite(0, (byte) -89, this.field_c.payload.length, this.field_c.payload);
              this.field_h.addLast((byte) -90, var3);
              var3 = (NetworkArchiveRequest) (this.field_g.nextForward((byte) -122));
            }
            var2 = (NetworkArchiveRequest) (this.field_a.beginForward((byte) -107));
            while (var2 != null) {
              this.field_c.position = 0;
              this.field_c.writeByte(-9469, 0);
              this.field_c.writeLong40(var2.field_j, 100);
              this.field_m.queueWrite(0, (byte) -89, this.field_c.payload.length, this.field_c.payload);
              this.field_e.addLast((byte) -96, var2);
              var2 = (NetworkArchiveRequest) (this.field_a.nextForward((byte) -122));
            }
            for (var2_intLifetime1 = 0; var2_intLifetime1 < 100; var2_intLifetime1++) {
              var3_int = this.field_m.availableBytes(-125);
              if (var3_int < 0) {
                throw new IOException();
              }
              if (var3_int != 0) {
                this.field_k = 0;
                var4 = 0;
                if (this.field_j != null) {
                  if (this.field_j.field_t == 0) {
                    var4 = 1;
                  }
                } else {
                  var4 = 10;
                }
                if (0 >= var4) {
                  var5 = -this.field_j.field_u + this.field_j.field_s.payload.length;
                  var6 = -this.field_j.field_t + 512;
                  if (var6 > -this.field_j.field_s.position + var5) {
                    var6 = var5 - this.field_j.field_s.position;
                  }
                  if (var3_int < var6) {
                    var6 = var3_int;
                  }
                  this.field_m.readFully((byte) 66, this.field_j.field_s.payload, var6, this.field_j.field_s.position);
                  if (this.field_f != 0) {
                    for (var7 = 0; var6 > var7; var7++) {
                      this.field_j.field_s.payload[var7 + this.field_j.field_s.position] = (byte)AppletUrlAndChatText.bitwiseXor((int) this.field_j.field_s.payload[var7 + this.field_j.field_s.position], (int) this.field_f);
                    }
                  }
                  this.field_j.field_t = this.field_j.field_t + var6;
                  this.field_j.field_s.position = this.field_j.field_s.position + var6;
                  if (this.field_j.field_s.position == var5) {
                    this.field_j.unlinkSecondary(12);
                    this.field_j.field_n = false;
                    this.field_j = null;
                  } else {
                    if (this.field_j.field_t == 512) {
                      this.field_j.field_t = 0;
                    }
                  }
                } else {
                  var5 = -this.field_i.position + var4;
                  if (var5 > var3_int) {
                    var5 = var3_int;
                  }
                  this.field_m.readFully((byte) 66, this.field_i.payload, var5, this.field_i.position);
                  if (this.field_f != 0) {
                    for (var6 = 0; var6 < var5; var6++) {
                      this.field_i.payload[var6 + this.field_i.position] = (byte)AppletUrlAndChatText.bitwiseXor((int) this.field_i.payload[var6 + this.field_i.position], (int) this.field_f);
                    }
                  }
                  this.field_i.position = this.field_i.position + var5;
                  if (var4 <= this.field_i.position) {
                    if (this.field_j != null) {
                      if (this.field_j.field_t != 0) {
                        throw new IOException();
                      }
                      if (this.field_i.payload[0] != -1) {
                        this.field_j = null;
                      } else {
                        this.field_j.field_t = 1;
                        this.field_i.position = 0;
                      }
                    } else {
                      this.field_i.position = 0;
                      var6 = this.field_i.readUnsignedByte(64);
                      var7 = this.field_i.readInt((byte) 125);
                      var8 = this.field_i.readUnsignedByte(16);
                      var9 = this.field_i.readInt((byte) 126);
                      var10 = var8 & 127;
                      stackIn_46_0 = ((var8 & 128) == 0) ? 0 : 1;
                      boolean decompiledFrameRemainder0 = true;
                      boolean decompiledFrameCompleted0 = true;
                      var11 = stackIn_46_0;
                      var12 = (long)var7 + ((long)var6 << 32);
                      var14 = null;
                      if (var11 != 0) {
                        var14_ref = (NetworkArchiveRequest) (this.field_e.beginForward((byte) -109));
                        while (var14_ref != null) {
                          if (~var12 == ~var14_ref.field_j) {
                            decompiledFrameCompleted0 = false;
                            break;
                          }
                          var14_ref = (NetworkArchiveRequest) (this.field_e.nextForward((byte) -122));
                        }
                        decompiledFrameRemainder0 = !(decompiledFrameCompleted0);
                      }
                      if ((decompiledFrameRemainder0) &&
                        (decompiledFrameCompleted0)) {
                        var14_ref = (NetworkArchiveRequest) (this.field_h.beginForward((byte) -128));
                        while (var14_ref != null) {
                          if (~var14_ref.field_j == ~var12) {
                            break;
                          }
                          var14_ref = (NetworkArchiveRequest) (this.field_h.nextForward((byte) -122));
                        }
                      }
                      if (var14_ref == null) {
                        throw new IOException();
                      }
                      stackIn_61_0 = (var10 != 0) ? 9 : 5;
                      var15 = stackIn_61_0;
                      this.field_j = var14_ref;
                      this.field_j.field_s = new PacketBuffer(this.field_j.field_u + (var15 + var9));
                      this.field_j.field_s.writeByte(-9469, var10);
                      this.field_j.field_s.writeInt(-246, var9);
                      this.field_i.position = 0;
                      this.field_j.field_t = 10;
                    }
                  }
                }
                continue;
              }
              break;
            }
            return true;
          } catch (java.io.IOException decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            var2_ref = (IOException) (Object) decompiledCaughtException;
            try {
              this.field_m.close(true);
            } catch (java.lang.Exception decompiledCaughtParameter2) {
              decompiledCaughtException = decompiledCaughtParameter2;
              var3_ref = (Exception) (Object) decompiledCaughtException;
            }
            this.field_m = null;
            this.field_b = this.field_b + 1;
            this.field_l = -2;
            if (this.getPriorityRequestCount((byte) 74) == 0 &&
              0 == this.getPrefetchRequestCount(-21040)) {
              return true;
            }
            return false;
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final static void recordRankingRow(int param0, int param1, int param2, int param3, int param4, int param5) {
        MusicLoadAndRankingState.field_c[DirectByteArrayStore.field_f] = param4;
        if (param3 != -23576) {
          field_o = 23;
        }
        GameMenuScreen.field_c[DirectByteArrayStore.field_f] = DirectByteArrayStore.field_f;
        ConfirmedEmailAvailabilityValidator.field_n[DirectByteArrayStore.field_f] = param1;
        if (NameSuggestionsPanel.field_F < param1) {
          MusicLoadAndRankingState.field_d = param1;
        }
        if (param1 < TextHotspotBounds.field_h) {
          PlayerStatsRequest.field_g = param1;
        }
        ProxySocketConnector.field_h[DirectByteArrayStore.field_f] = param2;
        TextLayout.field_b[DirectByteArrayStore.field_f] = param0;
        AchievementQueueAndOverlayResources.field_c[DirectByteArrayStore.field_f] = param5;
        int var6 = param5 + (param2 + param0);
        int var7 = var6 == 0 ? 0 : 1000 * param2 / var6;
        CheckboxRenderer.field_l[DirectByteArrayStore.field_f] = var7;
        if (!(PlayerStatsRequest.field_g <= var7)) {
          PlayerStatsRequest.field_g = var7;
        }
        if (!(var7 <= MusicLoadAndRankingState.field_d)) {
          MusicLoadAndRankingState.field_d = var7;
        }
        DirectByteArrayStore.field_f = DirectByteArrayStore.field_f + 1;
    }

    final void attachSocket(Object param0, boolean param1, boolean param2) {
        try {
          RuntimeException stackIn_26_0 = null;
          StringBuilder stackIn_26_1 = null;
          String stackIn_27_2 = null;
          Throwable decompiledCaughtException = null;
          Exception var4 = null;
          NetworkArchiveRequest var4_ref = null;
          IOException var4_ref2 = null;
          RuntimeException var4_ref3 = null;
          Exception var5 = null;
          int var6 = 0;
          NetworkArchiveRequest var4_refLifetime1;
          var6 = Main.field_T;
          try {
            if (param2) {
              field_o = 20;
            }
            if (this.field_m != null) {
              try {
                this.field_m.close(true);
              } catch (java.lang.Exception decompiledCaughtParameter0) {
                decompiledCaughtException = decompiledCaughtParameter0;
                var4 = (Exception) (Object) decompiledCaughtException;
              }
              this.field_m = null;
            }
            this.field_m = (BufferedSocket) (param0);
            this.sendProtocolSetup(29034);
            this.sendConnectionState((byte) 85, param1);
            this.field_i.position = 0;
            this.field_j = null;
            while (true) {
              var4_ref = (NetworkArchiveRequest) (this.field_h.removeFirst(-99));
              if (var4_ref != null) {
                this.field_g.addLast((byte) -124, var4_ref);
                continue;
              }
              break;
            }
            while (true) {
              var4_refLifetime1 = (NetworkArchiveRequest) (this.field_e.removeFirst(121));
              if (var4_refLifetime1 != null) {
                this.field_a.addLast((byte) -120, var4_refLifetime1);
                continue;
              }
              break;
            }
            if (this.field_f != 0) {
              try {
                this.field_c.position = 0;
                this.field_c.writeByte(-9469, 4);
                this.field_c.writeByte(-9469, (int) this.field_f);
                this.field_c.writeInt(-246, 0);
                this.field_m.queueWrite(0, (byte) -89, this.field_c.payload.length, this.field_c.payload);
              } catch (java.io.IOException decompiledCaughtParameter1) {
                decompiledCaughtException = decompiledCaughtParameter1;
                var4_ref2 = (IOException) (Object) decompiledCaughtException;
                try {
                  this.field_m.close(true);
                } catch (java.lang.Exception decompiledCaughtParameter2) {
                  decompiledCaughtException = decompiledCaughtParameter2;
                  var5 = (Exception) (Object) decompiledCaughtException;
                }
                this.field_m = null;
                this.field_l = -2;
                this.field_b = this.field_b + 1;
              }
            }
            this.field_k = 0;
            this.field_d = ClientClockAndStartupResources.correctedCurrentTimeMillis(114);
            return;
          } catch (java.lang.RuntimeException decompiledCaughtParameter3) {
            decompiledCaughtException = decompiledCaughtParameter3;
            var4_ref3 = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_26_0 = var4_ref3;
            stackIn_26_1 = new StringBuilder().append("a.C(");
            if (param0 == null) {
              stackIn_27_2 = "null";
            } else {
              stackIn_27_2 = "{...}";
            }
            throw ClientExceptionFactory.wrapException((Throwable) ((Object) stackIn_26_0), ((StringBuilder) (Object) stackIn_26_1).append(stackIn_27_2).append(',').append(param1).append(',').append(param2).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final static void drawHalfBlendedSpan(int param0, int param1, int param2, int[] param3, int param4) {
        int[] var5 = null;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int[] var9 = null;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var5_ref = null;
        var8 = Main.field_T;
        try {
          while (true) {
            param2--;
            if (param2 < 0) {
              if (param4 != -1483723263) {
                field_n = (ValidationResultCode) null;
              }
              return;
            }
            var9 = param3;
            var5 = var9;
            var6 = param0;
            var7 = param1;
            var9[var6] = ScoreRowDecoder.bitwiseAnd(8355711, var9[var6] >> 1) + var7;
            param0++;
          }
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5_ref = decompiledCaughtException;
          stackIn_8_0 = var5_ref;
          stackIn_8_1 = new StringBuilder().append("a.L(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param4).append(')').toString());
        }
    }

    private final void sendConnectionState(byte param0, boolean param1) {
        try {
          IOException iOException = null;
          int var3 = 0;
          PacketBuffer stackIn_5_0 = null;
          int stackIn_5_1 = 0;
          int stackIn_6_2 = 0;
          Throwable decompiledCaughtException = null;
          Exception var5 = null;
          if (null == this.field_m) {
            return;
          }
          var3 = -115 / ((param0 + 61) / 55);
          try {
            this.field_c.position = 0;
            stackIn_5_0 = this.field_c;
            stackIn_5_1 = -9469;
            if (!param1) {
              stackIn_6_2 = 3;
            } else {
              stackIn_6_2 = 2;
            }
            ((PacketBuffer) (Object) stackIn_5_0).writeByte(stackIn_5_1, stackIn_6_2);
            this.field_c.writeLong40(0L, 121);
            this.field_m.queueWrite(0, (byte) -89, this.field_c.payload.length, this.field_c.payload);
          } catch (java.io.IOException decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            iOException = (IOException) (Object) decompiledCaughtException;
            try {
              this.field_m.close(true);
            } catch (java.lang.Exception decompiledCaughtParameter1) {
              decompiledCaughtException = decompiledCaughtParameter1;
              var5 = (Exception) (Object) decompiledCaughtException;
            }
            this.field_l = -2;
            this.field_m = null;
            this.field_b = this.field_b + 1;
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final static IndexedSprite copyIndexedSpriteWithPalette(IndexedSprite param0, int[] param1, int param2) {
        IndexedSprite var3 = null;
        RuntimeException var3_ref = null;
        int var4 = 0;
        IndexedSprite stackIn_1_0 = null;
        RuntimeException stackIn_4_0 = null;
        StringBuilder stackIn_4_1 = null;
        String stackIn_5_2 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var3 = new IndexedSprite(0, 0, 0);
          var3.field_c = param0.field_c;
          var3.field_j = param1;
          var3.field_b = param0.field_b;
          var3.field_i = param0.field_i;
          var3.field_g = param0.field_g;
          var3.field_h = param0.field_h;
          var3.field_e = param0.field_e;
          var3.field_f = param0.field_f;
          var4 = 69 % ((69 - param2) / 42);
          stackIn_1_0 = var3;
          return stackIn_1_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_4_0 = var3_ref;
          stackIn_4_1 = new StringBuilder().append("a.S(");
          if (param0 == null) {
            stackIn_5_2 = "null";
          } else {
            stackIn_5_2 = "{...}";
          }
          stackIn_7_1 = ((StringBuilder) (Object) stackIn_4_1).append(stackIn_5_2).append(',');
          if (param1 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) stackIn_4_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',').append(param2).append(')').toString());
        }
    }

    private final void sendProtocolSetup(int param0) {
        try {
          IOException iOException = null;
          Throwable decompiledCaughtException = null;
          Exception var3 = null;
          if (this.field_m == null) {
            return;
          }
          if (param0 != 29034) {
            field_n = (ValidationResultCode) null;
          }
          try {
            this.field_c.position = 0;
            this.field_c.writeByte(-9469, 6);
            this.field_c.writeMedium(3, (byte) 60);
            this.field_c.writeShort(0, param0 ^ 5330);
            this.field_m.queueWrite(0, (byte) -89, this.field_c.payload.length, this.field_c.payload);
          } catch (java.io.IOException decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            iOException = (IOException) (Object) decompiledCaughtException;
            try {
              this.field_m.close(true);
            } catch (java.lang.Exception decompiledCaughtParameter1) {
              decompiledCaughtException = decompiledCaughtParameter1;
              var3 = (Exception) (Object) decompiledCaughtException;
            }
            this.field_b = this.field_b + 1;
            this.field_m = null;
            this.field_l = -2;
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final static void showBrowserLinkPanel(byte param0) {
        if (param0 <= 28) {
          field_n = (ValidationResultCode) null;
        }
        IntrusiveNodeHashTable.field_h.replaceContent(new GuestPlayConfirmationForm(), (byte) 35);
    }

    final static void drawTextWithGlow(int param0, String param1, int param2, int param3, int param4, int param5) {
        int var6_int = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = Main.field_T;
        try {
          for (var6_int = -3; var6_int <= 3; var6_int++) {
            for (var7 = -3; var7 <= 3; var7++) {
              var8 = (var6_int >= 0 ? var6_int : -var6_int) + (var7 >= 0 ? var7 : -var7);
              if (4 >= var8) {
                LoginMethodPreference.field_b.drawStringAlpha(param1, var6_int + param3, var7 + param5, param0, -1, 256 - var8 * 48);
              }
            }
          }
          LoginMethodPreference.field_b.drawString(param1, param3, param5, param4, param2);
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) runtimeException), "a.N(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ')');
        }
    }

    public SocketArchiveNetworkClient() {
    }

    static {
        field_n = new ValidationResultCode();
    }
}
