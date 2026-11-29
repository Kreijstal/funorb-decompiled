/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

final class SocketJs5Transport extends Js5Transport {
    static QuickChatParameterKind field_t;
    static String field_s;
    static volatile int field_u;
    private BufferedSocket field_q;
    static int field_r;

    final static void blendHalfAlphaRgbSpan(int param0, int param1, int param2, int param3, int param4, int param5, int param6, int param7, int param8, int[] param9) {
        RuntimeException stackIn_13_0 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        int[] var10 = null;
        RuntimeException var10_ref = null;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        int var14 = 0;
        int var15 = 0;
        int var16 = 0;
        var16 = Torquing.field_u;
        try {
          if (param0 != -1709787119) {
            field_s = (String) null;
          }
          while (true) {
            param2--;
            if (0 <= param2) {
              var10 = param9;
              var11 = param7;
              var12 = param1;
              var13 = param4;
              var14 = param3;
              var15 = (var10[var11] & 16711422) >> 1;
              var10[var11] = var15 + FixedPointTrigSupport.bitwiseAnd(var12 >> 1, 16711680) + (FixedPointTrigSupport.bitwiseAnd(33423600, var13) >> 9) + (FixedPointTrigSupport.bitwiseAnd(var14, 33511660) >> 17);
              param3 = param3 + param6;
              param4 = param4 + param5;
              param1 = param1 + param8;
              param7++;
              if (var16 != 0) {
                return;
              }
              continue;
            }
            break;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var10_ref = decompiledCaughtException;
          stackIn_13_0 = var10_ref;
          stackIn_13_1 = new StringBuilder().append("fh.K(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(',').append(param6).append(',').append(param7).append(',').append(param8).append(',');
          if (param9 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) stackIn_13_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(')').toString());
        }
    }

    final boolean pollNetwork(int param0) {
        try {
          int stackIn_97_0 = 0;
          int stackIn_125_0 = 0;
          int stackIn_129_0 = 0;
          int stackIn_146_0 = 0;
          Throwable decompiledCaughtException = null;
          long var2_long = 0L;
          NetworkArchiveRequest var2 = null;
          int var2_int = 0;
          IOException var2_ref = null;
          RuntimeException var2_ref2 = null;
          int var3_int = 0;
          Exception var3 = null;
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
          int var5Lifetime1;
          int var6Lifetime1;
          int var7Lifetime1;
          int var6Lifetime1Lifetime1;
          var16 = Torquing.field_u;
          try {
            if (null != this.field_q) {
              var2_long = ClientClock.correctedCurrentTimeMillis(-1);
              var4 = (int)(-this.field_o + var2_long);
              if (200 < var4) {
                var4 = 200;
              }
              this.field_o = var2_long;
              this.field_l = this.field_l + var4;
              if (30000 < this.field_l) {
                try {
                  this.field_q.close(true);
                } catch (java.lang.Exception decompiledCaughtParameter0) {
                  decompiledCaughtException = decompiledCaughtParameter0;
                  var5_ref_Exception = (Exception) (Object) decompiledCaughtException;
                }
                this.field_q = null;
              }
            }
            if (this.field_q == null) {
              if (this.getPriorityRequestCount((byte) 0) == 0 &&
                this.getPrefetchRequestCount(param0 ^ -6280) == 0) {
                return true;
              }
              return false;
            }
            try {
              this.field_q.checkWriteError(22685);
              if (param0 != 20) {
                field_r = -12;
              }
              var2 = (NetworkArchiveRequest) (this.field_a.beginForward((byte) -101));
              scanLoop1: while (true) {
                if (null != var2) {
                  this.field_d.position = 0;
                  this.field_d.writeByte(90, 1);
                  this.field_d.writeLong40(var2.field_l, -19642);
                  this.field_q.enqueueWrite(0, this.field_d.payload, (byte) 77, this.field_d.payload.length);
                  this.field_h.addLast((byte) 122, var2);
                  var2 = (NetworkArchiveRequest) (this.field_a.nextForward(param0 + 24522));
                  if (var16 != 0) {
                    break scanLoop1;
                  }
                  if (var16 == 0) {
                    continue;
                  }
                }
                var2 = (NetworkArchiveRequest) (this.field_m.beginForward((byte) -49));
                break;
              }
              while (null != var2) {
                this.field_d.position = 0;
                this.field_d.writeByte(90, 0);
                this.field_d.writeLong40(var2.field_l, param0 ^ -19630);
                this.field_q.enqueueWrite(0, this.field_d.payload, (byte) -101, this.field_d.payload.length);
                this.field_b.addLast((byte) 119, var2);
                var2 = (NetworkArchiveRequest) (this.field_m.nextForward(24542));
                if (var16 == 0) {
                  continue;
                }
                break;
              }
              var2_int = 0;
              scanLoop2: while (true) {
                if (100 > var2_int) {
                  var3_int = this.field_q.availableBytes(-103);
                  stackIn_146_0 = var3_int;
                  if (var16 != 0) {
                    break scanLoop2;
                  }
                  if (stackIn_146_0 < 0) {
                    throw new IOException();
                  }
                  if (var3_int != 0) {
                    this.field_l = 0;
                    var4 = 0;
                    if (null == this.field_j) {
                      var4 = 10;
                      if (var16 != 0 &&
                        0 == this.field_j.field_x) {
                        var4 = 1;
                      }
                    } else {
                      if (0 == this.field_j.field_x) {
                        var4 = 1;
                      }
                    }
                    boolean decompiledFrameRemainder1 = true;
                    if (var4 <= 0) {
                      var5 = this.field_j.field_z.payload.length - this.field_j.field_y;
                      var6 = 512 - this.field_j.field_x;
                      if ((var5 - this.field_j.field_z.position) < var6) {
                        var6 = var5 - this.field_j.field_z.position;
                      }
                      if (var3_int < var6) {
                        var6 = var3_int;
                      }
                      boolean decompiledFrameCompleted4 = true;
                      this.field_q.readFully(var6, this.field_j.field_z.position, this.field_j.field_z.payload, (byte) -74);
                      if (this.field_f != 0) {
                        var7 = 0;
                        while (var6 > var7) {
                          this.field_j.field_z.payload[var7 + this.field_j.field_z.position] = (byte)FullscreenStatusDialog.bitwiseXor((int) this.field_j.field_z.payload[var7 + this.field_j.field_z.position], (int) this.field_f);
                          var7++;
                          if (var16 != 0) {
                            decompiledFrameCompleted4 = false;
                            break;
                          }
                          if (var16 == 0) {
                            continue;
                          }
                          break;
                        }
                      }
                      if (decompiledFrameCompleted4) {
                        this.field_j.field_x = this.field_j.field_x + var6;
                        this.field_j.field_z.position = this.field_j.field_z.position + var6;
                      }
                      if (~var5 == ~this.field_j.field_z.position) {
                        this.field_j.unlinkSecondary(0);
                        this.field_j.field_r = false;
                        this.field_j = null;
                        decompiledFrameRemainder1 = (var16 != 0);
                      }
                      if ((decompiledFrameRemainder1) &&
                        (decompiledFrameRemainder1 = (this.field_j.field_x == 512))) {
                        this.field_j.field_x = 0;
                      }
                    }
                    if ((decompiledFrameRemainder1) &&
                      (!(var4 <= 0) ||
                      var16 != 0)) {
                      var5Lifetime1 = var4 - this.field_c.position;
                      if (var5Lifetime1 > var3_int) {
                        var5Lifetime1 = var3_int;
                      }
                      boolean decompiledFrameCompleted3 = true;
                      this.field_q.readFully(var5Lifetime1, this.field_c.position, this.field_c.payload, (byte) -74);
                      if (this.field_f != 0) {
                        var6Lifetime1 = 0;
                        while (var6Lifetime1 < var5Lifetime1) {
                          this.field_c.payload[this.field_c.position + var6Lifetime1] = (byte)FullscreenStatusDialog.bitwiseXor((int) this.field_c.payload[this.field_c.position + var6Lifetime1], (int) this.field_f);
                          var6Lifetime1++;
                          if (var16 != 0) {
                            decompiledFrameCompleted3 = false;
                            break;
                          }
                          if (var16 == 0) {
                            continue;
                          }
                          break;
                        }
                      }
                      if (decompiledFrameCompleted3) {
                        this.field_c.position = this.field_c.position + var5Lifetime1;
                      }
                      if (!(var4 > this.field_c.position) ||
                        var16 != 0) {
                        if (null == this.field_j) {
                          this.field_c.position = 0;
                          var6Lifetime1Lifetime1 = this.field_c.readUnsignedByte((byte) -101);
                          var7Lifetime1 = this.field_c.readInt((byte) -117);
                          var8 = this.field_c.readUnsignedByte((byte) -101);
                          var9 = this.field_c.readInt((byte) -69);
                          var10 = var8 & 127;
                          stackIn_97_0 = ((128 & var8) == 0) ? 0 : 1;
                          boolean decompiledFrameCompleted2 = true;
                          boolean decompiledFrameCompleted0 = true;
                          boolean decompiledFrameRemainder0 = true;
                          boolean decompiledFrameCompleted1 = true;
                          var11 = stackIn_97_0;
                          var12 = (long)var7Lifetime1 + ((long)var6Lifetime1Lifetime1 << 32);
                          var14 = null;
                          if (var11 != 0) {
                            var14_ref = (NetworkArchiveRequest) (this.field_b.beginForward((byte) -127));
                            while (null != var14_ref) {
                              stackIn_125_0 = compareLongs(var14_ref.field_l, var12);
                              if (var16 != 0) {
                                decompiledFrameCompleted2 = false;
                                break;
                              }
                              if (stackIn_125_0 == 0 &&
                                var16 == 0) {
                                decompiledFrameCompleted1 = false;
                                break;
                              }
                              var14_ref = (NetworkArchiveRequest) (this.field_b.nextForward(24542));
                            }
                            if (decompiledFrameCompleted2) {
                              decompiledFrameRemainder0 = !(decompiledFrameCompleted1);
                            }
                          }
                          if ((decompiledFrameRemainder0) &&
                            (decompiledFrameCompleted2) &&
                            (decompiledFrameCompleted1)) {
                            var14_ref = (NetworkArchiveRequest) (this.field_h.beginForward((byte) -63));
                            while (null != var14_ref) {
                              stackIn_125_0 = compareLongs(var14_ref.field_l, var12);
                              if (var16 != 0) {
                                decompiledFrameCompleted0 = false;
                                break;
                              }
                              if (stackIn_125_0 == 0 &&
                                var16 == 0) {
                                break;
                              }
                              var14_ref = (NetworkArchiveRequest) (this.field_h.nextForward(24542));
                              if (var16 == 0) {
                                continue;
                              }
                              break;
                            }
                          }
                          if ((decompiledFrameCompleted2) &&
                            (decompiledFrameCompleted0)) {
                            if (var14_ref == null) {
                              throw new IOException();
                            }
                            stackIn_125_0 = -1;
                          }
                          stackIn_129_0 = (stackIn_125_0 != ~var10) ? 9 : 5;
                          var15 = stackIn_129_0;
                          this.field_j = var14_ref;
                          this.field_j.field_z = new PacketBuffer(var15 + var9 + this.field_j.field_y);
                          this.field_j.field_z.writeByte(90, var10);
                          this.field_j.field_z.writeInt((byte) 60, var9);
                          this.field_j.field_x = 10;
                          this.field_c.position = 0;
                          decompiledFrameRemainder1 = (var16 != 0);
                        }
                        if (decompiledFrameRemainder1) {
                          if (this.field_j.field_x == 0) {
                            if (this.field_c.payload[0] == -1) {
                              this.field_c.position = 0;
                              this.field_j.field_x = 1;
                              decompiledFrameRemainder1 = (var16 != 0);
                            }
                            if (decompiledFrameRemainder1) {
                              this.field_j = null;
                              decompiledFrameRemainder1 = (var16 != 0);
                            }
                          }
                          if (decompiledFrameRemainder1) {
                            throw new IOException();
                          }
                        }
                      }
                    }
                    var2_int++;
                    if (var16 == 0) {
                      continue;
                    }
                  }
                }
                stackIn_146_0 = 1;
                break;
              }
              return stackIn_146_0 != 0;
            } catch (java.io.IOException decompiledCaughtParameter1) {
              decompiledCaughtException = decompiledCaughtParameter1;
              var2_ref = (IOException) (Object) decompiledCaughtException;
              try {
                this.field_q.close(true);
              } catch (java.lang.Exception decompiledCaughtParameter2) {
                decompiledCaughtException = decompiledCaughtParameter2;
                var3 = (Exception) (Object) decompiledCaughtException;
              }
              this.field_g = this.field_g + 1;
              this.field_q = null;
              this.field_k = -2;
              if (this.getPriorityRequestCount((byte) 0) == 0 &&
                this.getPrefetchRequestCount(param0 ^ -6280) == 0) {
                return true;
              }
              return false;
            }
          } catch (java.lang.RuntimeException decompiledCaughtParameter3) {
            decompiledCaughtException = decompiledCaughtParameter3;
            var2_ref2 = (RuntimeException) (Object) decompiledCaughtException;
            throw RichTextWidget.wrapThrowable((Throwable) ((Object) var2_ref2), "fh.E(" + param0 + ')');
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final void resetAfterValidationFailure(byte param0) {
        Throwable decompiledCaughtException = null;
        Exception var2 = null;
        RuntimeException var2_ref = null;
        try {
          try {
            this.field_q.close(true);
          } catch (java.lang.Exception decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var2 = (Exception) (Object) decompiledCaughtException;
          }
          this.field_q = null;
          if (param0 >= -25) {
            field_r = 4;
          }
          this.field_g = this.field_g + 1;
          this.field_k = -1;
          this.field_f = (byte)(int)(1.0 + 255.0 * Math.random());
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
          decompiledCaughtException = decompiledCaughtParameter1;
          var2_ref = (RuntimeException) (Object) decompiledCaughtException;
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) var2_ref), "fh.G(" + param0 + ')');
        }
    }

    final void attachSocket(Object param0, boolean param1, byte param2) {
        try {
          RuntimeException stackIn_38_0 = null;
          StringBuilder stackIn_38_1 = null;
          String stackIn_39_2 = null;
          Throwable decompiledCaughtException = null;
          Exception var4 = null;
          NetworkArchiveRequest var4_ref = null;
          int var4_int = 0;
          RuntimeException var4_ref2 = null;
          IOException var5 = null;
          Exception var6 = null;
          int var7 = 0;
          var7 = Torquing.field_u;
          try {
            if (null != this.field_q) {
              try {
                this.field_q.close(true);
              } catch (java.lang.Exception decompiledCaughtParameter0) {
                decompiledCaughtException = decompiledCaughtParameter0;
                var4 = (Exception) (Object) decompiledCaughtException;
              }
              this.field_q = null;
            }
            this.field_q = (BufferedSocket) (param0);
            this.sendProtocolSetup((byte) 35);
            this.sendConnectionState(param1, 127);
            this.field_j = null;
            this.field_c.position = 0;
            scanLoop1: while (true) {
              var4_ref = (NetworkArchiveRequest) (this.field_h.pollFirst(-4));
              if (var4_ref != null) {
                this.field_a.addLast((byte) 118, var4_ref);
                if (var7 != 0) {
                  while (true) {
                    if (var4_ref != null) {
                      this.field_m.addLast((byte) 124, var4_ref);
                    }
                    break scanLoop1;
                  }
                }
                if (var7 == 0) {
                  continue;
                }
              }
              do {
                var4_ref = (NetworkArchiveRequest) (this.field_b.pollFirst(127));
                if (var4_ref == null) {
                  if (var7 == 0) {
                    break;
                  }
                } else {
                  this.field_m.addLast((byte) 124, var4_ref);
                }
              } while (var7 == 0);
              break;
            }
            var4_int = 55 / ((87 - param2) / 35);
            if (this.field_f != 0) {
              try {
                this.field_d.position = 0;
                this.field_d.writeByte(90, 4);
                this.field_d.writeByte(90, (int) this.field_f);
                this.field_d.writeInt((byte) 60, 0);
                this.field_q.enqueueWrite(0, this.field_d.payload, (byte) 54, this.field_d.payload.length);
              } catch (java.io.IOException decompiledCaughtParameter1) {
                decompiledCaughtException = decompiledCaughtParameter1;
                var5 = (IOException) (Object) decompiledCaughtException;
                try {
                  this.field_q.close(true);
                } catch (java.lang.Exception decompiledCaughtParameter2) {
                  decompiledCaughtException = decompiledCaughtParameter2;
                  var6 = (Exception) (Object) decompiledCaughtException;
                }
                this.field_g = this.field_g + 1;
                this.field_q = null;
                this.field_k = -2;
              }
            }
            this.field_l = 0;
            this.field_o = ClientClock.correctedCurrentTimeMillis(-1);
            return;
          } catch (java.lang.RuntimeException decompiledCaughtParameter3) {
            decompiledCaughtException = decompiledCaughtParameter3;
            var4_ref2 = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_38_0 = var4_ref2;
            stackIn_38_1 = new StringBuilder().append("fh.H(");
            if (param0 == null) {
              stackIn_39_2 = "null";
            } else {
              stackIn_39_2 = "{...}";
            }
            throw RichTextWidget.wrapThrowable((Throwable) ((Object) stackIn_38_0), ((StringBuilder) (Object) stackIn_38_1).append(stackIn_39_2).append(',').append(param1).append(',').append(param2).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final static void loadSharedInterfaceText(int param0, ResourceArchive param1) {
        class ClientTextLoader {
            RuntimeException stackIn_2611_0;
            StringBuilder stackIn_2611_1;
            String stackIn_2612_2;
            boolean stackIn_2620_0;
            RuntimeException decompiledCaughtException;
            byte[] var2;
            RuntimeException var2_ref;
            int var3;
            int param0;
            ResourceArchive param1;
            boolean finished;
            ClientTextLoader(int initialParam0, ResourceArchive initialParam1) {
                this.param0 = initialParam0;
                this.param1 = initialParam1;
                this.stackIn_2611_0 = null;
                this.stackIn_2611_1 = null;
                this.stackIn_2612_2 = null;
                this.stackIn_2620_0 = false;
                this.decompiledCaughtException = null;
                this.var2 = null;
                this.var2_ref = null;
                this.var3 = 0;
            }
            void loadLoginLobbyAndChatText() throws java.lang.RuntimeException {
                GuestPlayConfirmationForm.field_F = param1;
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "loginm3");
                if (var2 != null) {
                  IntrusiveNodeHashTable.field_h = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "loginm2");
                if (var2 != null) {
                  GrowableIntArray.field_e = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "loginm1");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "idlemessage20min");
                if (null != var2) {
                  QuickChatPhraseCache.field_b = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "error_js5crc");
                if (var2 != null) {
                  HighscoreTableRequest.field_r = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "error_js5io");
                if (null != var2) {
                  AccountDialogResources.field_a = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "error_js5connect_full");
                if (var2 != null) {
                  AccountNameCharacterRules.field_b = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "error_js5connect");
                if (var2 != null) {
                  MenuTransitionSupport.field_b = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "login_gameupdated");
                if (var2 != null) {
                  UsernameLoginCredentials.field_d = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "create_unable");
                if (var2 != null) {
                  TextureSampleOperation.field_u = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "create_ineligible");
                if (var2 != null) {
                  ClippedEllipseRasterizer.field_a = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "usernameprompt");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "passwordprompt");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "andagainprompt");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "ticketing_read");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "ticketing_ignore");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "ticketing_oneunread");
                if (var2 != null) {
                  ArchiveRequest.field_q = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "ticketing_xunread");
                if (var2 != null) {
                  EmailAvailabilityRequest.field_h = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "ticketing_gotowebsite");
                if (var2 != null) {
                  SpriteSheetDecoder.field_b = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "ticketing_waitingformessages");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "mu_chat_on");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "mu_chat_friends");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "mu_chat_off");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "mu_chat_lobby");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "mu_chat_public");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "mu_chat_ignore");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "mu_chat_tips");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "mu_chat_game");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "mu_chat_private");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "mu_x_entered_game");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "mu_x_joined_your_game");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "mu_x_entered_other_game");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "mu_x_left_lobby");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "mu_x_lost_con");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "mu_x_cannot_join_full");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "mu_x_cannot_join_inprogress");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "mu_x_declined_invite");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "mu_x_withdrew_request");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "mu_x_removed");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "mu_x_dropped_out");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "mu_entered_other_game");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "mu_game_is_full");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "mu_game_has_started");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "mu_you_declined_invite");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "mu_invite_withdrawn");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "mu_request_declined");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "mu_request_withdrawn");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "mu_all_players_have_left");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "mu_lobby_name");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "mu_lobby_rating");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "mu_lobby_friend_add");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "mu_lobby_friend_rm");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "mu_lobby_name_add");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "mu_lobby_name_rm");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "mu_lobby_location");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "mu_gamelist_all_games");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "mu_gamelist_status");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "mu_gamelist_owner");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "mu_gamelist_players");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "mu_gamelist_avg_rating");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "mu_gamelist_options");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "mu_gamelist_elapsed_time");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "mu_play_rated");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "mu_create_unrated");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "mu_options");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "mu_options_whocanjoin");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "mu_options_players");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "mu_options_dontmind");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "mu_options_allow_spectate");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "mu_options_ratedgametype");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "yes");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "no");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "mu_invite_players");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "close");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "add_x_to_friends");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "add_x_to_ignore");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "rm_x_from_friends");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "rm_x_from_ignore");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "send_pm_to_x");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "send_qc_to_x");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "send_pm");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "invite_accept_xs_game");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "invite_decline_xs_game");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "join_xs_game");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "join_request_xs_game");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "join_withdraw_request_xs_game");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "mu_gameopt_kick_x_from_this_game");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "mu_gameopt_withdraw_invite_to_x");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "mu_gameopt_accept_x_into_game");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "mu_gameopt_reject_x_from_game");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "mu_gameopt_invite_x_to_game");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "report_x_for_abuse");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "unable_to_send_message_password_a");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "unable_to_send_message_password_b");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "mu_chat_lobby_show_all");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "mu_chat_lobby_friends_only");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "mu_chat_lobby_friends");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "mu_chat_lobby_hide");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "mu_chat_game_show_all");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "mu_chat_game_friends_only");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "mu_chat_game_friends");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "mu_chat_game_hide");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "mu_chat_pm_show_all");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "mu_chat_pm_friends_only");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "mu_chat_pm_friends");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "mu_chat_invisible_and_silent_mode");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "you_have_been_removed_from_xs_game");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "your_rating_is_x");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "you_are_on_x_server");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "rated_game");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "unrated_game");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "rated_game_tips");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "searching_for_opponent_singular");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "searching_for_opponents_plural");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "find_opponent_singular");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "find_opponents_plural");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "rated_game_tips_setup_singular");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "rated_game_tips_setup_plural");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "waiting_to_start_hint");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "your_game");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "game_full");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "join_requests_one");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "join_requests_many");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "xs_game");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "waiting_for_x_to_start_game");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "game_options_changed");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "players_x_of_y");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "message_lobby");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "quickchat_lobby");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "message_game");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "message_team");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "quickchat_game");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "kick");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "inviting_x");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "x_wants_to_join");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "accept");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "reject");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "invite");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "status_concluded");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "status_spectate");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "status_playing");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "status_join");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "status_private");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "status_full");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "players_in_game");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "you_are_invited_to_xs_game");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "asking_to_join_xs_game");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "who_can_join");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "you_can_join");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "you_can_ask_to_join");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "you_cannot_join_in_progress");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "you_can_spectate");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "you_can_not_spectate");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "spectate_xs_game");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "hide_players_in_xs_game");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "show_players_in_xs_game");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "connecting_to_friend_server_twoline");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "loading");
                if (null != var2) {
                  MenuScreenState.field_e = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "offline");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "multiconst_invite_only");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "multiconst_clan");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "multiconst_friends");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "multiconst_similar_rating");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "multiconst_open");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "no_options_available");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "reportabuse");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "presstabtochat");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "pressf10toquickchat");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "dob_chatdisabled");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "dob_enterforchat");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "tab_hidechattemporarily");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "esc_cancelprivatemessage");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "esc_cancelthisline");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "privatequickchat_from_x");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "privatequickchat_to_x");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "privatechat_blankarea_explanation");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "publicchat_unavailable_ratedgame");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "privatechat_friend_offline");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "privatechat_friend_notlisted");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "chatviewscrolledup");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "thisisrunescapeclan");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "thisisrunescapeclan_notowner");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "runescapeclan");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "rated_membersonly");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "gameopt_membersonly");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "gameopt_1moreratedgame");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "gameopt_moreratedgames");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "gameopt_needrating");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "gameopt_unratedonly");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "gameopt_notunlocked");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "gameopt_cannotbecombined1");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "gameopt_cannotbecombined2");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "gameopt_playernotmember");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "gameopt_younotmember");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "gameopt_playerneedsrating");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "gameopt_youneedrating");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "gameopt_playerneedsratedgames");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "gameopt_youneedratedgames");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "gameopt_playerneeds1ratedgame");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "gameopt_youneed1ratedgame");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "gameopt_playerhasntunlocked");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "gameopt_youhaventunlocked");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "gameopt_trychanging1");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "gameopt_trychanging2");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "gameopt_needchanging1");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "gameopt_needchanging2");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "gameopt_mightchange");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "gameopt_playersdontqualify");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "gameopt_playersdontqualify_selectgametab");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "gameopt_unselectedoptions");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "gameopt_pleaseselectoption1");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "gameopt_pleaseselectoption2");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "gameopt_badnumplayers");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "gameopt_inviteplayers_or_trychanging1");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "gameopt_inviteplayers_or_trychanging2");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "gameopt_novalidcombos");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "gameopt_pleasetrychanging");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "ra_title");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "ra_mutethisplayer");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "ra_suggestmute");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "ra_intro");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "ra_intro_no_name");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "ra_explanation");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "rule_pillar_0");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "rule_0_0");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "rule_0_1");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "rule_0_2");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "rule_0_3");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "rule_0_4");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "rule_0_5");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "rule_pillar_1");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "rule_1_0");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "rule_1_1");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "rule_1_2");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "rule_1_3");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "rule_1_4");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "rule_pillar_2");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "rule_2_0");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "rule_2_1");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "rule_2_2");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "createafreeaccount");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "cancel");
                if (null != var2) {
                  TranslucentSpriteLayer.field_j = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "pleaselogintoplay");
            }
            void loadAccountFormsAndLoadingText() throws java.lang.RuntimeException {
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "pleaselogin");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "pleaselogin_member");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "invaliduserorpass");
                if (null != var2) {
                  LogoIntroResources.field_c = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "pleasetryagain");
                if (var2 != null) {
                  SpriteAlphaBuffers.field_a = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "pleasereenterpass");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "playfreeversion");
                if (var2 != null) {
                  MeshVertexCapacitySupport.field_a = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "reloadgame");
                if (var2 != null) {
                  DelayedPcmStream.field_n = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "toserverlist");
                if (null != var2) {
                  DialogHostState.field_b = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "tocustomersupport");
                if (null != var2) {
                  PolygonShadowCaster.field_u = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "changedisplayname");
                if (null != var2) {
                  GameKeyHandler.field_c = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "returntohomepage");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "justplay");
                if (null != var2) {
                  FrameTimer.field_c = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "justplay_excl");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "login");
                if (var2 != null) {
                  AchievementProgressUpdate.field_r = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "goback");
                if (null != var2) {
                  RichTextLayout.field_k = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "otheroptions");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "proceed");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "connectingtoserver");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "pleasewait");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "logging_in");
                if (var2 != null) {
                  LongArrayPoolEntry.field_m = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "reconnect");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "backtoerror");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "pleasecheckinternet");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "attemptingtoreconnect");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "connectionlost_reconnecting");
                if (var2 != null) {
                  MenuLayer.field_a = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "connectionlost_withreason");
                if (null != var2) {
                  ThresholdTextureOperation.field_w = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "passwordverificationrequired");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "invalidpass");
                if (var2 != null) {
                  TextureMetadata.field_a = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "retry");
                if (var2 != null) {
                  ContactLookupSupport.field_b = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "back");
                if (var2 != null) {
                  CubicCurveRasterizer.field_a = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "exitfullscreenmode");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "quittowebsite");
                if (param0 != 7) {
                  SocketJs5Transport.updateLoadingProgressDialog(0.4304375648498535f, (byte) 60, true, (String) null);
                }
                if (null != var2) {
                  PolygonShadowCaster.field_q = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "connectionrestored");
                if (null != var2) {
                  Model.field_j = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "warning_ifyouquit");
                if (null != var2) {
                  VoronoiTextureOperation.field_v = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "warning_ifyouquitorleavepage");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "resubscribe_withoutlosing_fs");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "resubscribe_withoutlosing");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "customersupport_withoutlosing_fs");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "customersupport_withoutlosing");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "js5help_withoutlosing_fs");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "js5help_withoutlosing");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "checkinternet_withoutlosing_fs");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "checkinternet_withoutlosing");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "create_intro");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "create_sameaccounttip_unnamed");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "dateofbirthprompt");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "fetchingcountrylist");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "countryprompt");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "countrylisterror");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "theonlypersonalquestions");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "create_submittingdata");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "check");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "create_pleasechooseausername");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "create_usernameblurb");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "checkingavailability");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "checking");
                if (null != var2) {
                  RandomBlockTextureOperation.field_C = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "create_namealreadytaken");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "create_sameaccounttip_named");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "create_nosuggestions");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "create_alternativelygoback");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "create_available");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "create_willnowshowtermsandconditions");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "fetchingterms");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "termserror");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "create_iagree");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "create_idisagree");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "create_pleasescrolldowntoaccept");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "create_linkaddress");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "openinpopupwindow");
                if (var2 != null) {
                  Js5Transport.field_e = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "create");
                if (var2 != null) {
                  AccountAndAchievementLabels.field_a = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "create_pleasechooseapassword");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "create_passwordblurb");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "create_nevergivepassword");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "creatingyouraccount");
                if (null != var2) {
                  ConstantColorTextureOperation.field_y = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "create_youmustaccept");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "create_passwordsdifferent");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "create_success");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "day");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "month");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "year");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "monthnames,0");
                if (var2 != null) {
                  LongArrayPoolEntry.field_j[0] = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "monthnames,1");
                if (var2 != null) {
                  LongArrayPoolEntry.field_j[1] = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "monthnames,2");
                if (null != var2) {
                  LongArrayPoolEntry.field_j[2] = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "monthnames,3");
                if (var2 != null) {
                  LongArrayPoolEntry.field_j[3] = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "monthnames,4");
                if (var2 != null) {
                  LongArrayPoolEntry.field_j[4] = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "monthnames,5");
                if (null != var2) {
                  LongArrayPoolEntry.field_j[5] = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "monthnames,6");
                if (null != var2) {
                  LongArrayPoolEntry.field_j[6] = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "monthnames,7");
                if (null != var2) {
                  LongArrayPoolEntry.field_j[7] = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "monthnames,8");
                if (null != var2) {
                  LongArrayPoolEntry.field_j[8] = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "monthnames,9");
                if (null != var2) {
                  LongArrayPoolEntry.field_j[9] = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "monthnames,10");
                if (null != var2) {
                  LongArrayPoolEntry.field_j[10] = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "monthnames,11");
                if (null != var2) {
                  LongArrayPoolEntry.field_j[11] = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "create_welcome");
                if (var2 != null) {
                  FootballSkinMesh.field_U = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "create_u13_welcome");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "create_createanaccount");
                if (var2 != null) {
                  CubicCurveRasterizer.field_e = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "create_username");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "create_displayname");
                if (var2 != null) {
                  ConfirmedEmailAvailabilityValidator.field_l = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "create_password");
                if (var2 != null) {
                  ColorGradientTextureOperation.field_v = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "create_password_confirm");
                if (null != var2) {
                  ValidationStatusWidget.field_K = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "create_email");
                if (var2 != null) {
                  ClippedEllipseRasterizer.field_b = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "create_email_confirm");
                if (null != var2) {
                  BrickPatternTextureOperation.field_E = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "create_age");
                if (null != var2) {
                  DualLinkNode.field_m = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "create_u13_email");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "create_u13_email_confirm");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "create_dob");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "create_country");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "create_alternatives_header");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "create_alternatives_select");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "create_suggestions");
                if (var2 != null) {
                  LevelRun.field_I = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "create_more_suggestions");
                if (null != var2) {
                  StartupLogoRenderer.field_b = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "create_select_alternative");
                if (var2 != null) {
                  DelayedIncomingPacket.field_l = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "create_optin_news");
                if (var2 != null) {
                  AccountConnectionPhase.field_a = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "create_agreeterms");
                if (null != var2) {
                  ClientClock.field_a = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "create_u13terms");
                if (var2 != null) {
                  DelegatingCanvas.field_d = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "login_username_email");
                if (var2 != null) {
                  GrowableIntArray.field_c = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "login_username");
                if (var2 != null) {
                  ProxySocketConnector.field_g = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "login_email");
                if (var2 != null) {
                  TileTextureOperation.field_v = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "login_username_tooltip");
                if (null != var2) {
                  MembershipTextResources.field_e = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "login_password_tooltip");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "login_login_tooltip");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "login_create_tooltip");
                if (null != var2) {
                  MatchingFieldValidator.field_q = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "login_justplay_tooltip");
                if (null != var2) {
                  ScaledRectangle.field_m = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "login_back_tooltip");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "login_no_displayname");
                if (var2 != null) {
                  AudioService.field_a = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "create_username_tooltip");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "create_username_hint");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "create_displayname_tooltip");
                if (null != var2) {
                  HighscoreRetrySupport.field_d = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "create_displayname_hint");
                if (var2 != null) {
                  IntroAndMenuResources.field_b = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "create_password_tooltip");
                if (var2 != null) {
                  IndexedSpriteFactory.field_a = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "create_password_hint");
                if (null != var2) {
                  FullscreenExitSupport.field_a = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "create_password_confirm_tooltip");
                if (var2 != null) {
                  ShadowMaskContribution.field_j = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "create_email_tooltip");
                if (null != var2) {
                  BufferedRandomAccessFile.field_c = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "create_email_confirm_tooltip");
                if (var2 != null) {
                  PolygonShadowCaster.field_j = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "create_age_tooltip");
                if (var2 != null) {
                  IsaacPacketBuffer.field_p = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "create_optin_news_tooltip");
                if (var2 != null) {
                  ArchiveContainerSupport.field_b = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "create_u13_email_tooltip");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "create_u13_email_confirm_tooltip");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "create_dob_tooltip");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "create_country_tooltip");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "create_optin_tooltip");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "create_continue");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "create_username_unavailable");
                if (var2 != null) {
                  ShapeRasterTextureOperation.field_u = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "create_username_available");
                if (var2 != null) {
                  EmailLoginCredentials.field_d = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "create_alert_namelength");
                if (null != var2) {
                  GameKeyHandler.field_b = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "create_alert_namechars");
                if (var2 != null) {
                  HighscoreSubmission.field_s = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "create_alert_nameleadingspace");
                if (var2 != null) {
                  LevelFileLoadState.field_b = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "create_alert_doublespace");
                if (var2 != null) {
                  TextureOperation.field_q = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "create_alert_passchars");
                if (var2 != null) {
                  AchievementStateRequest.field_q = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "create_alert_passrepeated");
                if (var2 != null) {
                  ThresholdTextureOperation.field_u = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "create_alert_passlength");
                if (var2 != null) {
                  MeshTextureMappingSupport.field_b = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "create_alert_passcontainsname");
                if (null != var2) {
                  MenuAndRankingLayout.field_a = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "create_alert_passcontainsemail");
                if (var2 != null) {
                  SoundCache.field_f = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "create_alert_passcontainsname_partial");
                if (var2 != null) {
                  AchievementStateRequest.field_o = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "create_alert_checkname");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "create_alert_invalidemail");
                if (null != var2) {
                  ColorToGrayscaleTextureOperation.field_t = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "create_alert_email_unavailable");
                if (null != var2) {
                  MouseInputHandler.field_c = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "create_alert_invaliddate");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "create_alert_invalidage");
                if (var2 != null) {
                  CheckboxRenderer.field_a = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "create_alert_yearrange");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "create_alert_mismatch");
                if (null != var2) {
                  ColorGradientTextureOperation.field_u = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "create_passwordvalid");
                if (var2 != null) {
                  AccountValidationSupport.field_b = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "create_emailvalid");
                if (null != var2) {
                  ScaledCubicCurve.field_h = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "create_account_success");
                if (null != var2) {
                  CacheEntry.field_q = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "invalid_name");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "cannot_add_yourself");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "unable_to_add_friend");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "unable_to_add_ignore");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "unable_to_delete_friend");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "unable_to_delete_ignore");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "friendlistfull");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "friendlistdupe");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "friendnotfound");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "ignorelistfull");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "ignorelistdupe");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "ignorenotfound");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "removeignorefirst");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "removefriendfirst");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "enterfriend_add");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "enterfriend_del");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "enterignore_add");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "enterignore_del");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "text_removed_from_game");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "text_lobby_pleaselogin_free");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "opengl");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "sse");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "purejava");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "waitingfor_graphics");
                if (var2 != null) {
                  ArchiveSourceManager.field_i = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "waitingfor_models");
                if (var2 != null) {
                  ArchiveLoadProgress.field_g = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "waitingfor_fonts");
                if (null != var2) {
                  ContactCandidateSupport.field_e = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "waitingfor_soundeffects");
                if (var2 != null) {
                  NineSliceSprite.field_a = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "waitingfor_music");
                if (var2 != null) {
                  SpriteSheetDecoder.field_a = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "waitingfor_instruments");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "waitingfor_levels");
                if (var2 != null) {
                  MeshDataBase.field_a = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "waitingfor_extradata");
                if (null != var2) {
                  AccountValidationSupport.field_d = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "waitingfor_languages");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "waitingfor_textures");
                if (null != var2) {
                  ArchiveConnectionSupport.field_a = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "waitingfor_animations");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "loading_graphics");
                if (null != var2) {
                  MenuSelectionInput.field_d = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "loading_models");
                if (null != var2) {
                  DottedFocusRenderer.field_c = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "loading_fonts");
                if (null != var2) {
                  ArchiveContainerSupport.field_c = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "loading_soundeffects");
                if (var2 != null) {
                  WidgetContainer.field_A = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "loading_music");
                if (var2 != null) {
                  NetworkArchiveRequest.field_A = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "loading_instruments");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "loading_levels");
                if (var2 != null) {
                  ArchiveConnectionProgress.field_a = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "loading_extradata");
                if (var2 != null) {
                  ResourceArchive.field_b = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "loading_languages");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "loading_textures");
                if (null != var2) {
                  ByteArrayPoolStorage.field_c = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "loading_animations");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "unpacking_graphics");
                if (var2 != null) {
                  QuickChatParameterKind.field_h = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "unpacking_models");
                if (var2 != null) {
                  MenuAndRankingLayout.field_d = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "unpacking_soundeffects");
                if (null != var2) {
                  RankingRequestWriter.field_a = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "unpacking_music");
                if (null != var2) {
                  SectorCacheStore.field_c = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "unpacking_levels");
                if (null != var2) {
                  StripedProgressWidget.field_D = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "unpacking_languages");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "unpacking_animations");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "unpacking_toolkit");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "instructions");
                if (var2 != null) {
                  MonochromeRowCache.field_n = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "tutorial");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "playtutorial");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "sound_colon");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "music_colon");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "fullscreen");
                if (var2 != null) {
                  MeshVertexCapacitySupport.field_b = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "screensize");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "highscores");
                if (var2 != null) {
                  DelayedPcmStream.field_u = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "rankings");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "achievements");
                if (null != var2) {
                  CrossGradientTextureOperation.field_y = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "achievementsthisgame");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "achievementsthissession");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "watchintroduction");
            }
            void loadMatchDisplayAndMembershipText() throws java.lang.RuntimeException {
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "quit");
                if (null != var2) {
                  EmailLoginCredentials.field_e = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "login_createaccount");
                if (null != var2) {
                  RasterStateSupport.field_a = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "tohighscores");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "returntomainmenu");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "returntopausemenu");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "returntooptionsmenu_notpaused");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "mainmenu");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "pausemenu");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "optionsmenu_notpaused");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "menu");
                if (null != var2) {
                  RasterBuffer.field_b = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "selectlevel");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "nextlevel");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "startgame");
                if (var2 != null) {
                  HighscoreTableRequest.field_l = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "newgame");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "resumegame");
                if (null != var2) {
                  RichTextLayout.field_j = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "resumetutorial");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "skip");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "skiptutorial");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "skipending");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "restartlevel");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "endtest");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "endgame");
                if (null != var2) {
                  PolarDisplacementTextureOperation.field_v = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "endtutorial");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "ok");
                if (var2 != null) {
                  NodeHashTableIterator.field_d = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "on");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "off");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "previous");
                if (var2 != null) {
                  BoxBlurTextureOperation.field_t = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "prev");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "next");
                if (var2 != null) {
                  ValidatedTextField.field_M = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "graphics_colon");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "hotseatmultiplayer");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "entermultiplayerlobby");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "singleplayergame");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "returntogame");
                if (var2 != null) {
                  SpriteAlphaBuffers.field_c = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "endgameresign");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "offerdraw");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "canceldraw");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "acceptdraw");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "resign");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "returntolobby");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "cont");
                if (var2 != null) {
                  ClientMusicState.field_d = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "continue_spectating");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "messages");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "graphics_fastest");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "graphics_medium");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "graphics_best");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "graphics_directx");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "graphics_opengl");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "graphics_java");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "graphics_quality_high");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "graphics_quality_low");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "graphics_mode");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "graphics_quality");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "mode");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "quality");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "keys");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "objective");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "currentobjective");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "pressescforpausemenu");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "pressescforpausemenuortoskiptutorial");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "pressescforoptionsmenu_doesntpause");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "pressescforoptionsmenu_doesntpause_short");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "powerups");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "latestlevel_suffix");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "unreachedlevel_name");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "unreachedlevel_cannotplayreason");
                if (null != var2) {
                  MeshVertexNormal.field_b = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "unreachedlevel_cannotplayreason_shorter");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "unreachedworld_cannotplayreason");
                if (var2 != null) {
                  MeshFaceNormal.field_g = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "memberslevel_name");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "memberslevel_cannotplayreason");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "membersworld_cannotplayreason");
                if (null != var2) {
                  ContactCandidateSupport.field_d = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "unreachedlevel_createtip");
                if (null != var2) {
                  TriangleShadowMask.field_f = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "unreachedlevel_createtip_line1");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "unreachedlevel_createtip_line2");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "unreachedlevel_logintip");
                if (null != var2) {
                  ByteArrayPoolStorage.field_a = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "memberslevel_logintip");
                if (var2 != null) {
                  IsaacCipher.field_i = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "displayname_none");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "levelxofy1");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "levelxofy2");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "levelxofy");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "ingame_level");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "mouseoveranicon");
                if (var2 != null) {
                  AchievementStateRequest.field_p = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "notyetachieved");
                if (var2 != null) {
                  TooltipPanel.field_t = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "achieved");
                if (null != var2) {
                  CubicCurveRasterizer.field_d = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "orbpoints");
                if (var2 != null) {
                  LevelObject.field_s = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "orbcoins");
                if (var2 != null) {
                  TextureOperation.field_j = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "orbpoints_colon");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "orbcoins_colon");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "achieved_colon_description");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "secretachievement");
                if (var2 != null) {
                  WeightedLruCache.field_f = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "no_highscores");
                if (var2 != null) {
                  RandomLineTextureOperation.field_v = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "hs_name");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "hs_level");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "hs_fromlevel");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "hs_tolevel");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "hs_score");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "hs_end");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "ingame_score");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "score_colon");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "mp_leavegame");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "mp_offerrematch");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "mp_offerrematch_unrated");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "mp_acceptrematch");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "mp_acceptrematch_unrated");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "mp_cancelrematch");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "mp_cancelrematch_unrated");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "mp_rematchnewgame");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "mp_rematchnewgame_unrated");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "mp_x_wantstodraw");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "mp_x_offersrematch");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "mp_x_offersrematch_unrated");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "mp_youofferrematch");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "mp_youofferrematch_unrated");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "mp_youofferdraw");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "mp_youresigned");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "mp_youresigned_rematch");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "mp_x_hasresignedandleft");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "mp_x_hasresigned_rematch");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "mp_x_hasresigned");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "mp_x_hasleft");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "mp_x_haswon");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "mp_youhavewon");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "mp_gamedrawn");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "mp_timeremaining");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "mp_x_turn");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "mp_yourturn");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "gameover");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "mp_hidechat");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "mp_showchat_nounread");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "mp_showchat_unread1");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "mp_showchat_unread2");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "click_to_quickchat");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "autorespond");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "quickchat_help");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "quickchat_help_title");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "quickchat_shortcut_help,0");
                if (null != var2) {
                  LevelCompletionUpdate.field_l[0] = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "quickchat_shortcut_help,1");
                if (var2 != null) {
                  LevelCompletionUpdate.field_l[1] = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "quickchat_shortcut_help,2");
                if (null != var2) {
                  LevelCompletionUpdate.field_l[2] = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "quickchat_shortcut_help,3");
                if (var2 != null) {
                  LevelCompletionUpdate.field_l[3] = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "quickchat_shortcut_help,4");
                if (var2 != null) {
                  LevelCompletionUpdate.field_l[4] = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "quickchat_shortcut_help,5");
                if (null != var2) {
                  LevelCompletionUpdate.field_l[5] = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "quickchat_shortcut_keys,0");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.field_a[0] = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "quickchat_shortcut_keys,1");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.field_a[1] = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "quickchat_shortcut_keys,2");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.field_a[2] = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "quickchat_shortcut_keys,3");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.field_a[3] = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "quickchat_shortcut_keys,4");
                if (null != var2) {
                  ProxyAuthenticationRequiredException.field_a[4] = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "quickchat_shortcut_keys,5");
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.field_a[5] = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "keychar_the_character_under_questionmark");
                if (null != var2) {
                  RangeRemapTextureOperation.decodeCp1252Byte(var2[0], 255);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "rating_noratings");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "rating_rating");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "rating_played");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "rating_won");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "rating_lost");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "rating_drawn");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "benefits_fullscreen");
                if (null != var2) {
                  AccountIdentifierState.field_e = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "benefits_noadverts");
                if (var2 != null) {
                  HighscorePlayerNameEntry.field_a = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "benefits_price");
                if (var2 != null) {
                  HighscoreSubmission.field_t = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "members_expansion_benefits,0");
                if (var2 != null) {
                  InvertTextureOperation.field_s[0] = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "members_expansion_benefits,1");
                if (var2 != null) {
                  InvertTextureOperation.field_s[1] = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "members_expansion_benefits,2");
                if (null != var2) {
                  InvertTextureOperation.field_s[2] = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "members_expansion_price_top");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "members_expansion_price_bottom");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "reconnect_lost_seq,0");
                if (var2 != null) {
                  FullscreenFocusCanvas.field_e[0] = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "reconnect_lost_seq,1");
                if (var2 != null) {
                  FullscreenFocusCanvas.field_e[1] = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "reconnect_lost_seq,2");
                if (null != var2) {
                  FullscreenFocusCanvas.field_e[2] = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "reconnect_lost_seq,3");
                if (var2 != null) {
                  FullscreenFocusCanvas.field_e[3] = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "reconnect_lost");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "reconnect_restored");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "reconnect_please_check");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "reconnect_wait");
                if (null != var2) {
                  ShapeLineRasterizer.field_a = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "reconnect_retry");
                if (var2 != null) {
                  AppletContextSupport.field_d = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "reconnect_resume");
                if (var2 != null) {
                  MenuAndRankingLayout.field_b = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "reconnect_or");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "reconnect_exitfs");
                if (null != var2) {
                  ValidatedTextField.field_P = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "reconnect_exitfs_quit");
                if (var2 != null) {
                  WeightedLruCache.field_c = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "reconnect_quit");
                if (var2 != null) {
                  ScaledVectorShape.field_f = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "reconnect_check_fs");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "reconnect_check_nonfs");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "fs_accept_beforeaccept");
                if (var2 != null) {
                  IntHashTable.field_b = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "fs_button_accept");
                if (null != var2) {
                  EmailFormatValidator.field_m = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "fs_accept_afteraccept");
                if (var2 != null) {
                  IsaacCipher.field_f = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "fs_button_cancel");
                if (var2 != null) {
                  DialogMessagePane.field_E = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "fs_accept_aftercancel");
                if (null != var2) {
                  ValidatedTextField.field_Q = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "fs_accept_countdown_sing");
                if (null != var2) {
                  SoundCache.field_c = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "fs_accept_countdown_pl");
                if (var2 != null) {
                  QuickChatParameterKind.field_f = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "fs_nonmember");
                if (var2 != null) {
                  DefaultTextWidgetRenderer.field_i = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "fs_button_close");
                if (null != var2) {
                  ShapeRasterState.field_i = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "fs_button_members");
                if (null != var2) {
                  ContactCandidateSupport.field_b = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "fs_unavailable");
                if (null != var2) {
                  IntroAnimationState.field_a = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "fs_unavailable_try_signed_applet");
                if (var2 != null) {
                  ScaledLine.field_h = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "fs_focus");
                if (null != var2) {
                  AlternateUsernameLoginCredentials.field_j = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "fs_focus_or_resolution");
                if (null != var2) {
                  ThresholdTextureOperation.field_v = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "fs_timeout");
                if (null != var2) {
                  AccountServiceResult.field_c = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "fs_button_tryagain");
                if (null != var2) {
                  ShadowMaskContribution.field_l = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "graphics_ui_fs_countdown");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "mb_caption_title");
                if (null != var2) {
                  LevelEntity.field_e = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "mb_including_gamename");
                if (null != var2) {
                  DiskCacheWorker.field_d = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "mb_full_access_1");
                if (var2 != null) {
                  MembershipTextResources.field_c = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "mb_full_access_2");
                if (var2 != null) {
                  ProceduralTextureGraph.field_r = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "mb_achievement_count_1");
                if (null != var2) {
                  IndexedSpriteLayer.field_c = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "mb_achievement_count_2");
                if (null != var2) {
                  TiledSpriteTextureOperation.field_B = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "mb_exclusive_1");
                if (null != var2) {
                  SliderScaleRenderer.field_a = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "mb_exclusive_2");
                if (null != var2) {
                  LongArrayPoolEntry.field_o = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "me_extra_benefits");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "hs_friend_tip");
                if (var2 != null) {
                  NoisePermutationEntry.field_r = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "hs_friend_tip_multi");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "hs_mode_name,0");
                if (var2 != null) {
                  NameSuggestionsPanel.field_C[0] = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "hs_mode_name,1");
                if (var2 != null) {
                  NameSuggestionsPanel.field_C[1] = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "hs_mode_name,2");
                if (var2 != null) {
                  NameSuggestionsPanel.field_C[2] = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "rating_mode_name,0");
                if (var2 != null) {
                  LabeledWidgetContainer.field_I[0] = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "rating_mode_name,1");
                if (var2 != null) {
                  LabeledWidgetContainer.field_I[1] = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "rating_mode_long_name,0");
                if (null != var2) {
                  HashNoiseTextureOperation.field_s[0] = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "rating_mode_long_name,1");
                if (var2 != null) {
                  HashNoiseTextureOperation.field_s[1] = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "graphics_config_fixed_size");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "graphics_config_resizable");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "graphics_config_fullscreen");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "graphics_config_done");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "graphics_config_apply");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "graphics_config_title");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "graphics_config_instruction");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "graphics_config_need_memory");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "pleasewait_dotdotdot");
                if (var2 != null) {
                  ReflectionCheckRequest.field_p = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "serviceunavailable");
                if (var2 != null) {
                  AchievementProgressUpdate.field_o = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "createtouse");
                if (null != var2) {
                  TriangleShadowMask.field_m = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "achievementsoffline");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "warning");
                if (var2 != null) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "DEFAULT_PLAYER_NAME");
                if (var2 != null) {
                  StripedProgressWidget.field_B = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "mustlogin1");
                if (null != var2) {
                  RangeRemapTextureOperation.field_s = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "mustlogin2,1");
                if (null != var2) {
                  NoisePermutationEntry.field_s[1] = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "mustlogin2,2");
                if (null != var2) {
                  NoisePermutationEntry.field_s[2] = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "mustlogin2,3");
                if (null != var2) {
                  NoisePermutationEntry.field_s[3] = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "mustlogin2,4");
                if (null != var2) {
                  NoisePermutationEntry.field_s[4] = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "mustlogin2,5");
                if (null != var2) {
                  NoisePermutationEntry.field_s[5] = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "mustlogin2,6");
                if (null != var2) {
                  NoisePermutationEntry.field_s[6] = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
            }
            void loadLoginPromptsAndSubscriptionText() throws java.lang.RuntimeException {
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "mustlogin2,7");
                if (null != var2) {
                  NoisePermutationEntry.field_s[7] = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "mustlogin3,1");
                if (var2 != null) {
                  TriangleContactSupport.field_m[1] = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "mustlogin3,2");
                if (null != var2) {
                  TriangleContactSupport.field_m[2] = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "mustlogin3,3");
                if (null != var2) {
                  TriangleContactSupport.field_m[3] = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "mustlogin3,4");
                if (null != var2) {
                  TriangleContactSupport.field_m[4] = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "mustlogin3,5");
                if (null != var2) {
                  TriangleContactSupport.field_m[5] = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "mustlogin3,6");
                if (var2 != null) {
                  TriangleContactSupport.field_m[6] = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "mustlogin3,7");
                if (null != var2) {
                  TriangleContactSupport.field_m[7] = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "discard");
                if (var2 != null) {
                  LoginPanel.field_M = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "mustlogin4,1");
                if (var2 != null) {
                  AccountServiceResult.field_f[1] = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "mustlogin4,2");
                if (var2 != null) {
                  AccountServiceResult.field_f[2] = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "mustlogin4,3");
                if (null != var2) {
                  AccountServiceResult.field_f[3] = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "mustlogin4,4");
                if (var2 != null) {
                  AccountServiceResult.field_f[4] = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "mustlogin4,5");
                if (null != var2) {
                  AccountServiceResult.field_f[5] = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "mustlogin4,6");
                if (null != var2) {
                  AccountServiceResult.field_f[6] = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "mustlogin4,7");
                if (var2 != null) {
                  AccountServiceResult.field_f[7] = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "mustlogin_notloggedin");
                if (null != var2) {
                  SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "mustlogin_alternate,1");
                if (null != var2) {
                  MenuScreen.field_f[1] = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "mustlogin_alternate,2");
                if (null != var2) {
                  MenuScreen.field_f[2] = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "mustlogin_alternate,3");
                if (var2 != null) {
                  MenuScreen.field_f[3] = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "mustlogin_alternate,4");
                if (var2 != null) {
                  MenuScreen.field_f[4] = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "mustlogin_alternate,5");
                if (null != var2) {
                  MenuScreen.field_f[5] = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "mustlogin_alternate,6");
                if (var2 != null) {
                  MenuScreen.field_f[6] = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "mustlogin_alternate,7");
                if (null != var2) {
                  MenuScreen.field_f[7] = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "subscription_cost_monthly,0");
                if (null != var2) {
                  MembershipPriceTable.field_b[0] = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "subscription_cost_monthly,1");
                if (var2 != null) {
                  MembershipPriceTable.field_b[1] = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "subscription_cost_monthly,2");
                if (var2 != null) {
                  MembershipPriceTable.field_b[2] = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "subscription_cost_monthly,3");
                if (null != var2) {
                  MembershipPriceTable.field_b[3] = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "subscription_cost_monthly,4");
                if (null != var2) {
                  MembershipPriceTable.field_b[4] = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "subscription_cost_monthly,5");
                if (var2 != null) {
                  MembershipPriceTable.field_b[5] = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "subscription_cost_monthly,6");
                if (var2 != null) {
                  MembershipPriceTable.field_b[6] = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "subscription_cost_monthly,7");
                if (var2 != null) {
                  MembershipPriceTable.field_b[7] = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "subscription_cost_monthly,8");
                if (var2 != null) {
                  MembershipPriceTable.field_b[8] = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "subscription_cost_monthly,9");
                if (null != var2) {
                  MembershipPriceTable.field_b[9] = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "subscription_cost_monthly,10");
                if (var2 != null) {
                  MembershipPriceTable.field_b[10] = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "subscription_cost_monthly,11");
                if (null != var2) {
                  MembershipPriceTable.field_b[11] = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "subscription_cost_monthly,12");
                if (var2 != null) {
                  MembershipPriceTable.field_b[12] = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                var2 = StatefulWidgetRenderer.loadLoginResourceGroupBytes((byte) -33, "sentence_separator");
                if (null != var2) {
                  LogoIntroResources.field_b = SecondaryNodeDeque.decodeCp1252(var2, false);
                }
                GuestPlayConfirmationForm.field_F = null;
            }
            void run() {
                var3 = Torquing.field_u;
                try {
                  loadLoginLobbyAndChatText();
                  if (finished) return;
                  loadAccountFormsAndLoadingText();
                  if (finished) return;
                  loadMatchDisplayAndMembershipText();
                  if (finished) return;
                  loadLoginPromptsAndSubscriptionText();
                  if (finished) return;
                } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
                  decompiledCaughtException = decompiledCaughtParameter0;
                  var2_ref = decompiledCaughtException;
                  stackIn_2611_0 = (RuntimeException) (var2_ref);
                  stackIn_2611_1 = new StringBuilder().append("fh.P(").append(param0).append(',');
                  if (param1 == null) {
                    stackIn_2612_2 = "null";
                  } else {
                    stackIn_2612_2 = "{...}";
                  }
                  throw RichTextWidget.wrapThrowable((Throwable) ((Object) stackIn_2611_0), ((StringBuilder) (Object) stackIn_2611_1).append(stackIn_2612_2).append(')').toString());
                }
                if (var3 != 0) {
                  stackIn_2620_0 = (!GameApplet.field_a);
                  GameApplet.field_a = stackIn_2620_0;
                }
            }
        }
        ClientTextLoader decompiledBody = new ClientTextLoader(param0, param1);
        decompiledBody.run();
    }

    final void close(byte param0) {
        int var2_int = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        try {
          if (null != this.field_q) {
            this.field_q.close(true);
          }
          var2_int = -75 % ((-32 - param0) / 37);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) var2), "fh.C(" + param0 + ')');
        }
    }

    public static void clearTransportSharedReferences(int param0) {
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        try {
          if (param0 != 3) {
            field_r = 13;
          }
          field_t = null;
          field_s = null;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) var1), "fh.Q(" + param0 + ')');
        }
    }

    private final void sendProtocolSetup(byte param0) {
        try {
          Throwable decompiledCaughtException = null;
          IOException var2 = null;
          RuntimeException var2_ref = null;
          Exception var3 = null;
          try {
            if (null == this.field_q) {
              return;
            }
            try {
              this.field_d.position = 0;
              this.field_d.writeByte(90, 6);
              this.field_d.writeMedium((byte) -121, 3);
              this.field_d.writeShort(0, 114);
              this.field_q.enqueueWrite(0, this.field_d.payload, (byte) -110, this.field_d.payload.length);
            } catch (java.io.IOException decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var2 = (IOException) (Object) decompiledCaughtException;
              try {
                this.field_q.close(true);
              } catch (java.lang.Exception decompiledCaughtParameter1) {
                decompiledCaughtException = decompiledCaughtParameter1;
                var3 = (Exception) (Object) decompiledCaughtException;
              }
              this.field_k = -2;
              this.field_g = this.field_g + 1;
              this.field_q = null;
            }
            if (param0 < 19) {
              this.pollNetwork(103);
            }
            return;
          } catch (java.lang.RuntimeException decompiledCaughtParameter2) {
            decompiledCaughtException = decompiledCaughtParameter2;
            var2_ref = (RuntimeException) (Object) decompiledCaughtException;
            throw RichTextWidget.wrapThrowable((Throwable) ((Object) var2_ref), "fh.L(" + param0 + ')');
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    private final void sendConnectionState(boolean param0, int param1) {
        try {
          PacketBuffer stackIn_6_0 = null;
          int stackIn_6_1 = 0;
          int stackIn_7_2 = 0;
          Throwable decompiledCaughtException = null;
          IOException var3 = null;
          RuntimeException var3_ref = null;
          Exception var4 = null;
          try {
            if (null == this.field_q) {
              return;
            }
            try {
              this.field_d.position = 0;
              stackIn_6_0 = this.field_d;
              stackIn_6_1 = 90;
              if (!param0) {
                stackIn_7_2 = 3;
              } else {
                stackIn_7_2 = 2;
              }
              ((PacketBuffer) (Object) stackIn_6_0).writeByte(stackIn_6_1, stackIn_7_2);
              this.field_d.writeLong40(0L, -19642);
              if (param1 < 126) {
                return;
              }
              this.field_q.enqueueWrite(0, this.field_d.payload, (byte) 99, this.field_d.payload.length);
            } catch (java.io.IOException decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var3 = (IOException) (Object) decompiledCaughtException;
              try {
                this.field_q.close(true);
              } catch (java.lang.Exception decompiledCaughtParameter1) {
                decompiledCaughtException = decompiledCaughtParameter1;
                var4 = (Exception) (Object) decompiledCaughtException;
              }
              this.field_k = -2;
              this.field_q = null;
              this.field_g = this.field_g + 1;
            }
            return;
          } catch (java.lang.RuntimeException decompiledCaughtParameter2) {
            decompiledCaughtException = decompiledCaughtParameter2;
            var3_ref = (RuntimeException) (Object) decompiledCaughtException;
            throw RichTextWidget.wrapThrowable((Throwable) ((Object) var3_ref), "fh.M(" + param0 + ',' + param1 + ')');
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    public SocketJs5Transport() {
    }

    final static short[] readPackedShortArray(IsaacPacketBuffer param0, int param1, short[] param2, int param3) {
        Object stackIn_5_0 = null;
        short[] stackIn_26_0 = null;
        RuntimeException stackIn_30_0 = null;
        StringBuilder stackIn_30_1 = null;
        String stackIn_31_2 = null;
        StringBuilder stackIn_34_1 = null;
        String stackIn_35_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var4_int = 0;
        RuntimeException var4 = null;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var7Lifetime1;
        var8 = Torquing.field_u;
        try {
          var4_int = param0.readBits(param3, 57);
          if (var4_int == 0) {
            stackIn_5_0 = null;
            return (short[]) (stackIn_5_0);
          }
          if (null == param2 ||
            ~var4_int != ~param2.length) {
            param2 = new short[var4_int];
          }
          boolean decompiledFrameCompleted0 = true;
          boolean decompiledFrameCompleted1 = true;
          var5 = param0.readBits(4, -62);
          var6 = (short)param0.readBits(16, -74);
          if (param1 >= var5) {
            var7 = 0;
            while (var4_int > var7) {
              param2[var7] = (short) var6;
              var7++;
              if (var8 != 0) {
                decompiledFrameCompleted1 = false;
                break;
              }
            }
          }
          if ((decompiledFrameCompleted1) &&
            (!(param1 >= var5) ||
            var8 != 0)) {
            var7Lifetime1 = 0;
            while (var4_int > var7Lifetime1) {
              stackIn_26_0 = (short[]) (param2);
              if (var8 != 0) {
                decompiledFrameCompleted0 = false;
                break;
              }
              stackIn_26_0[var7Lifetime1] = (short)(var6 + param0.readBits(var5, FullscreenStatusDialog.bitwiseXor(param1, -110)));
              var7Lifetime1++;
            }
          }
          if (decompiledFrameCompleted0) {
            stackIn_26_0 = (short[]) (param2);
          }
          return stackIn_26_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_30_0 = var4;
          stackIn_30_1 = new StringBuilder().append("fh.O(");
          if (param0 == null) {
            stackIn_31_2 = "null";
          } else {
            stackIn_31_2 = "{...}";
          }
          stackIn_34_1 = ((StringBuilder) (Object) stackIn_30_1).append(stackIn_31_2).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_35_2 = "null";
          } else {
            stackIn_35_2 = "{...}";
          }
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) stackIn_30_0), ((StringBuilder) (Object) stackIn_34_1).append(stackIn_35_2).append(',').append(param3).append(')').toString());
        }
    }

    final static void updateLoadingProgressDialog(float param0, byte param1, boolean param2, String param3) {
        RuntimeException stackIn_12_0 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var4 = null;
        try {
          if (CacheEntry.field_r == null) {
            CacheEntry.field_r = new ProgressDialog(DialogHostState.field_a, LevelRun.field_u);
            DialogHostState.field_a.showDialog(CacheEntry.field_r, (byte) 97);
          }
          CacheEntry.field_r.setProgress(param2, 116, param3, param0);
          SoftwareRasterizer.clearRaster();
          if (param1 != -98) {
            field_u = 78;
          }
          DirectByteStorage.drawAccountDialogLayers(true, param1 + 1);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_12_0 = var4;
          stackIn_12_1 = new StringBuilder().append("fh.N(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) stackIn_12_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(')').toString());
        }
    }

    static {
        field_u = 0;
        field_s = "TORQUING";
        field_r = 0;
        field_t = new QuickChatParameterKind(0, 2, 2, 1);
    }

    private static int compareLongs(long left, long right) {
        return left < right ? -1 : (left == right ? 0 : 1);
    }
}
