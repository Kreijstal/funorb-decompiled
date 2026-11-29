/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

final class SocketArchiveNetworkClient extends ArchiveNetworkClient {
    static int field_o;
    static RgbSprite field_p;
    static String field_q;
    static RgbSprite field_s;
    private BufferedSocket field_r;
    static IndexedSprite[] field_n;
    static IndexedSprite field_t;

    final static RgbSprite[] loadRgbSpriteFramesByName(String param0, ResourceArchive param1, int param2, String param3) {
        int var4_int = 0;
        RuntimeException var4 = null;
        int var5 = 0;
        RgbSprite[] stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param2 >= -113) {
            field_s = (RgbSprite) null;
          }
          var4_int = param1.getGroupIdByName(param0, (byte) -83);
          var5 = param1.getFileIdByName((byte) -99, param3, var4_int);
          stackIn_3_0 = TextValidationStatus.loadRgbSpriteFramesById(param1, var4_int, -114, var5);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_6_0 = var4;
          stackIn_6_1 = new StringBuilder().append("cl.M(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          stackIn_9_1 = ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',');
          if (param1 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          stackIn_12_1 = ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(')').toString());
        }
    }

    final void attachSocket(Object param0, boolean param1, byte param2) {
        try {
          RuntimeException stackIn_24_0 = null;
          StringBuilder stackIn_24_1 = null;
          String stackIn_25_2 = null;
          Throwable decompiledCaughtException = null;
          int var4_int = 0;
          RuntimeException var4 = null;
          Exception var5 = null;
          NetworkArchiveRequest var5_ref = null;
          IOException var5_ref2 = null;
          Exception var6 = null;
          int var7 = 0;
          NetworkArchiveRequest var5_refLifetime1;
          var7 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
          try {
            var4_int = 2 % ((param2 + 59) / 40);
            if (this.field_r != null) {
              try {
                this.field_r.close(50);
              } catch (java.lang.Exception decompiledCaughtParameter0) {
                decompiledCaughtException = decompiledCaughtParameter0;
                var5 = (Exception) (Object) decompiledCaughtException;
              }
              this.field_r = null;
            }
            this.field_r = (BufferedSocket) (param0);
            this.sendProtocolSetup(6);
            this.sendConnectionState(param1, 0);
            this.field_g.position = 0;
            this.field_d = null;
            while (true) {
              var5_ref = (NetworkArchiveRequest) (this.field_m.removeFirst(5518));
              if (var5_ref != null) {
                this.field_i.addLast(var5_ref, 0);
                continue;
              }
              break;
            }
            while (true) {
              var5_refLifetime1 = (NetworkArchiveRequest) (this.field_b.removeFirst(5518));
              if (var5_refLifetime1 != null) {
                this.field_f.addLast(var5_refLifetime1, 0);
                continue;
              }
              break;
            }
            if (this.field_a != 0) {
              try {
                this.field_l.position = 0;
                this.field_l.writeByte(4, (byte) -96);
                this.field_l.writeByte((int) this.field_a, (byte) -126);
                this.field_l.writeInt(0, (byte) 120);
                this.field_r.queueWrite(this.field_l.payload.length, -30537, this.field_l.payload, 0);
              } catch (java.io.IOException decompiledCaughtParameter1) {
                decompiledCaughtException = decompiledCaughtParameter1;
                var5_ref2 = (IOException) (Object) decompiledCaughtException;
                try {
                  this.field_r.close(50);
                } catch (java.lang.Exception decompiledCaughtParameter2) {
                  decompiledCaughtException = decompiledCaughtParameter2;
                  var6 = (Exception) (Object) decompiledCaughtException;
                }
                this.field_h = -2;
                this.field_r = null;
                this.field_c = this.field_c + 1;
              }
            }
            this.field_j = 0;
            this.field_k = InterfaceThemeAndRosterSupport.correctedCurrentTimeMillis(false);
            return;
          } catch (java.lang.RuntimeException decompiledCaughtParameter3) {
            decompiledCaughtException = decompiledCaughtParameter3;
            var4 = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_24_0 = var4;
            stackIn_24_1 = new StringBuilder().append("cl.H(");
            if (param0 == null) {
              stackIn_25_2 = "null";
            } else {
              stackIn_25_2 = "{...}";
            }
            throw TextButtonPainter.wrapClientException((Throwable) ((Object) stackIn_24_0), ((StringBuilder) (Object) stackIn_24_1).append(stackIn_25_2).append(',').append(param1).append(',').append(param2).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final static void popRasterState(byte param0) {
        RasterStateSnapshot var1 = (RasterStateSnapshot) (CursorBackedSecondaryDeque.field_c.removeLast((byte) -106));
        if (var1 == null) {
          throw new IllegalStateException();
        }
        SoftwareRasterizer.setRasterBuffer(var1.field_i, var1.field_u, var1.field_r);
        SoftwareRasterizer.setClip(var1.field_j, var1.field_k, var1.field_o, var1.field_s);
        var1.field_i = null;
        if (param0 > -64) {
          field_n = (IndexedSprite[]) null;
        }
        IntrusiveNodeHashTable.field_g.addLast(var1, 255);
    }

    public SocketArchiveNetworkClient() {
    }

    final boolean pollNetwork(boolean param0) {
        try {
          int var2_int = 0;
          int stackIn_65_0 = 0;
          CursorBackedSecondaryDeque stackIn_68_0 = null;
          boolean stackIn_69_1 = false;
          int stackIn_84_0 = 0;
          Throwable decompiledCaughtException = null;
          long var2_long = 0L;
          NetworkArchiveRequest var2 = null;
          IOException var2_ref = null;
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
          String var17 = null;
          NetworkArchiveRequest var2Lifetime1;
          var16 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
          if (null != this.field_r) {
            var2_long = InterfaceThemeAndRosterSupport.correctedCurrentTimeMillis(param0);
            var4 = (int)(-this.field_k + var2_long);
            this.field_k = var2_long;
            if (200 < var4) {
              var4 = 200;
            }
            this.field_j = this.field_j + var4;
            if (30000 < this.field_j) {
              try {
                this.field_r.close(50);
              } catch (java.lang.Exception decompiledCaughtParameter0) {
                decompiledCaughtException = decompiledCaughtParameter0;
                var5_ref_Exception = (Exception) (Object) decompiledCaughtException;
              }
              this.field_r = null;
            }
          }
          if (null == this.field_r) {
            if (this.getPriorityRequestCount((byte) -123) != 0) {
              return false;
            }
            if (0 == this.getPrefetchRequestCount(114)) {
              return true;
            }
            return false;
          }
          try {
            this.field_r.checkWriteError((byte) -13);
            var2 = (NetworkArchiveRequest) (this.field_i.beginForward(true));
            while (var2 != null) {
              this.field_l.position = 0;
              this.field_l.writeByte(1, (byte) -117);
              this.field_l.writeLong40(1992910808, var2.secondaryKey);
              this.field_r.queueWrite(this.field_l.payload.length, -30537, this.field_l.payload, 0);
              this.field_m.addLast(var2, 0);
              var2 = (NetworkArchiveRequest) (this.field_i.nextForward(91));
            }
            var2Lifetime1 = (NetworkArchiveRequest) (this.field_f.beginForward(true));
            while (var2Lifetime1 != null) {
              this.field_l.position = 0;
              this.field_l.writeByte(0, (byte) -90);
              this.field_l.writeLong40(1992910808, var2Lifetime1.secondaryKey);
              this.field_r.queueWrite(this.field_l.payload.length, -30537, this.field_l.payload, 0);
              this.field_b.addLast(var2Lifetime1, 0);
              var2Lifetime1 = (NetworkArchiveRequest) (this.field_f.nextForward(-124));
            }
            if (param0) {
              var17 = (String) null;
              SocketArchiveNetworkClient.loadRgbSpriteFramesByName((String) null, (ResourceArchive) null, 114, (String) null);
            }
            for (var2_int = 0; var2_int < 100; var2_int++) {
              var3_int = this.field_r.availableBytes((byte) -122);
              if (var3_int < 0) {
                throw new IOException();
              }
              if (var3_int != 0) {
                this.field_j = 0;
                var4 = 0;
                if (null == this.field_d) {
                  var4 = 10;
                } else {
                  if (this.field_d.field_O == 0) {
                    var4 = 1;
                  }
                }
                if (0 < var4) {
                  var5 = -this.field_g.position + var4;
                  if (var3_int < var5) {
                    var5 = var3_int;
                  }
                  this.field_r.readFully((byte) -14, this.field_g.payload, this.field_g.position, var5);
                  if (this.field_a != 0) {
                    for (var6 = 0; var5 > var6; var6++) {
                      this.field_g.payload[this.field_g.position + var6] = (byte)ProxyAuthenticationRequiredException.bitwiseXor((int) this.field_g.payload[this.field_g.position + var6], (int) this.field_a);
                    }
                  }
                  this.field_g.position = this.field_g.position + var5;
                  if (var4 <= this.field_g.position) {
                    if (null != this.field_d) {
                      if (0 != this.field_d.field_O) {
                        throw new IOException();
                      }
                      if (this.field_g.payload[0] != -1) {
                        this.field_d = null;
                      } else {
                        this.field_d.field_O = 1;
                        this.field_g.position = 0;
                      }
                    } else {
                      this.field_g.position = 0;
                      var6 = this.field_g.readUnsignedByte(31760);
                      var7 = this.field_g.readInt(-121);
                      var8 = this.field_g.readUnsignedByte(31760);
                      var9 = this.field_g.readInt(119);
                      var10 = 127 & var8;
                      stackIn_65_0 = ((128 & var8) == 0) ? 0 : 1;
                      boolean decompiledFrameRemainder0 = true;
                      boolean decompiledFrameCompleted0 = true;
                      var11 = stackIn_65_0;
                      var12 = (long)var7 + ((long)var6 << 32);
                      var14 = null;
                      if (var11 != 0) {
                        var14_ref = (NetworkArchiveRequest) (this.field_b.beginForward(true));
                        while (var14_ref != null) {
                          if (var12 == var14_ref.secondaryKey) {
                            decompiledFrameCompleted0 = false;
                            break;
                          }
                          var14_ref = (NetworkArchiveRequest) (this.field_b.nextForward(114));
                        }
                        decompiledFrameRemainder0 = !(decompiledFrameCompleted0);
                      }
                      if ((decompiledFrameRemainder0) &&
                        (decompiledFrameCompleted0)) {
                        stackIn_68_0 = this.field_m;
                        stackIn_69_1 = !(param0);
                        var14_ref = (NetworkArchiveRequest) (((CursorBackedSecondaryDeque) (Object) stackIn_68_0).beginForward(stackIn_69_1));
                        while (var14_ref != null) {
                          if (var14_ref.secondaryKey == var12) {
                            break;
                          }
                          var14_ref = (NetworkArchiveRequest) (this.field_m.nextForward(89));
                        }
                      }
                      if (var14_ref == null) {
                        throw new IOException();
                      }
                      this.field_d = var14_ref;
                      stackIn_84_0 = (var10 != 0) ? 9 : 5;
                      var15 = stackIn_84_0;
                      this.field_d.field_K = new PacketBuffer(this.field_d.field_N + var9 + var15);
                      this.field_d.field_K.writeByte(var10, (byte) -99);
                      this.field_d.field_K.writeInt(var9, (byte) 107);
                      this.field_g.position = 0;
                      this.field_d.field_O = 10;
                    }
                  }
                } else {
                  var5 = -this.field_d.field_N + this.field_d.field_K.payload.length;
                  var6 = -this.field_d.field_O + 512;
                  if (-this.field_d.field_K.position + var5 < var6) {
                    var6 = -this.field_d.field_K.position + var5;
                  }
                  if (var3_int < var6) {
                    var6 = var3_int;
                  }
                  this.field_r.readFully((byte) -14, this.field_d.field_K.payload, this.field_d.field_K.position, var6);
                  if (this.field_a != 0) {
                    for (var7 = 0; var6 > var7; var7++) {
                      this.field_d.field_K.payload[this.field_d.field_K.position + var7] = (byte)ProxyAuthenticationRequiredException.bitwiseXor((int) this.field_d.field_K.payload[this.field_d.field_K.position + var7], (int) this.field_a);
                    }
                  }
                  this.field_d.field_K.position = this.field_d.field_K.position + var6;
                  this.field_d.field_O = this.field_d.field_O + var6;
                  if (this.field_d.field_K.position != var5) {
                    if (this.field_d.field_O == 512) {
                      this.field_d.field_O = 0;
                    }
                  } else {
                    this.field_d.unlinkSecondary(64);
                    this.field_d.field_u = false;
                    this.field_d = null;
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
              this.field_r.close(50);
            } catch (java.lang.Exception decompiledCaughtParameter2) {
              decompiledCaughtException = decompiledCaughtParameter2;
              var3 = (Exception) (Object) decompiledCaughtException;
            }
            this.field_c = this.field_c + 1;
            this.field_h = -2;
            this.field_r = null;
            if (0 == this.getPriorityRequestCount((byte) -82) &&
              this.getPrefetchRequestCount(105) == 0) {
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

    public static void clearDeclaredStaticReferences(int param0) {
        field_p = null;
        field_t = null;
        field_n = null;
        field_q = null;
        if (param0 != 0) {
          field_p = (RgbSprite) null;
        }
        field_s = null;
    }

    private final void sendConnectionState(boolean param0, int param1) {
        try {
          IOException iOException = null;
          PacketBuffer stackIn_4_0 = null;
          int stackIn_5_1 = 0;
          Throwable decompiledCaughtException = null;
          Exception var4 = null;
          if (this.field_r == null) {
            return;
          }
          try {
            this.field_l.position = param1;
            stackIn_4_0 = this.field_l;
            if (param0) {
              stackIn_5_1 = 2;
            } else {
              stackIn_5_1 = 3;
            }
            ((PacketBuffer) (Object) stackIn_4_0).writeByte(stackIn_5_1, (byte) -96);
            this.field_l.writeLong40(1992910808, 0L);
            this.field_r.queueWrite(this.field_l.payload.length, -30537, this.field_l.payload, 0);
          } catch (java.io.IOException decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            iOException = (IOException) (Object) decompiledCaughtException;
            try {
              this.field_r.close(50);
            } catch (java.lang.Exception decompiledCaughtParameter1) {
              decompiledCaughtException = decompiledCaughtParameter1;
              var4 = (Exception) (Object) decompiledCaughtException;
            }
            this.field_h = -2;
            this.field_c = this.field_c + 1;
            this.field_r = null;
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final void resetAfterValidationFailure(byte param0) {
        try {
          this.field_r.close(50);
        } catch (Exception exception) {
        }
        if (param0 != 122) {
          return;
        }
        this.field_c = this.field_c + 1;
        this.field_r = null;
        this.field_h = -1;
        this.field_a = (byte)(int)(Math.random() * 255.0 + 1.0);
    }

    final void close(byte param0) {
        int var2 = -8 / ((65 - param0) / 58);
        if (null != this.field_r) {
          this.field_r.close(50);
        }
    }

    private final void sendProtocolSetup(int param0) {
        try {
          IOException iOException = null;
          Throwable decompiledCaughtException = null;
          Exception var3 = null;
          if (null == this.field_r) {
            return;
          }
          try {
            this.field_l.position = 0;
            this.field_l.writeByte(param0, (byte) -92);
            this.field_l.writeMedium(3, false);
            this.field_l.writeShort(0, -17402);
            this.field_r.queueWrite(this.field_l.payload.length, param0 - 30543, this.field_l.payload, 0);
          } catch (java.io.IOException decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            iOException = (IOException) (Object) decompiledCaughtException;
            try {
              this.field_r.close(50);
            } catch (java.lang.Exception decompiledCaughtParameter1) {
              decompiledCaughtException = decompiledCaughtParameter1;
              var3 = (Exception) (Object) decompiledCaughtException;
            }
            this.field_r = null;
            this.field_h = -2;
            this.field_c = this.field_c + 1;
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    static {
        field_s = null;
        field_q = "Not yet achieved";
        field_p = null;
    }
}
