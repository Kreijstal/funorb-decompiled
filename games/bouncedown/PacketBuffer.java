/*
 * Decompiled by CFR-JS 0.4.0.
 */
class PacketBuffer extends IntrusiveNode {
    static MeshMaterial[] field_g;
    static RgbSprite field_j;
    int position;
    byte[] payload;

    final void writeMedium(int param0, int param1) {
        int fieldTemp$0 = this.position;
        this.position = this.position + 1;
        this.payload[fieldTemp$0] = (byte)(param0 >> 16);
        if (param1 != 490724880) {
          this.writeShort(-100, -16);
        }
        int fieldTemp$1 = this.position;
        this.position = this.position + 1;
        this.payload[fieldTemp$1] = (byte)(param0 >> 8);
        int fieldTemp$2 = this.position;
        this.position = this.position + 1;
        this.payload[fieldTemp$2] = (byte)param0;
    }

    final int readVarInt(int param0) {
        int fieldTemp$1 = 0;
        int var2;
        int var3;
        int var4;
        CharSequence var5;
        var4 = Bounce.field_N;
        int fieldTemp$0 = this.position;
        this.position = this.position + 1;
        var2 = this.payload[fieldTemp$0];
        var3 = 0;
        while (0 > var2) {
          var3 = (var3 | var2 & 127) << 7;
          fieldTemp$1 = this.position;
          this.position = this.position + 1;
          var2 = this.payload[fieldTemp$1];
        }
        if (param0 != -10937) {
          var5 = (CharSequence) null;
          PacketBuffer.encodeCp1252((CharSequence) null, false);
        }
        return var3 | var2;
    }

    final void writeString(int param0, String param1) {
        int var3_int = 0;
        CharSequence var5 = null;
        int fieldTemp$0 = 0;
        try {
          if (param0 != -256) {
            String var4 = (String) null;
            this.writeBase38String((String) null, (byte) 7);
          }
          var3_int = param1.indexOf('\0');
          if (var3_int >= 0) {
            throw new IllegalArgumentException("");
          }
          var5 = (CharSequence) ((Object) param1);
          this.position = this.position + ArchiveNetworkClient.encodeCp1252Subsequence(this.payload, var5, param1.length(), 0, (byte) -110, this.position);
          fieldTemp$0 = this.position;
          this.position = this.position + 1;
          this.payload[fieldTemp$0] = (byte) 0;
        } catch (RuntimeException runtimeException) {
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) runtimeException), "wi.BA(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final int readUnsignedShort(int param0) {
        this.position = this.position + 2;
        if (param0 != -1640531527) {
          return 71;
        }
        return (this.payload[-1 + this.position] & 255) + ((255 & this.payload[-2 + this.position]) << 8);
    }

    final void writeLong(int param0, long param1) {
        int fieldTemp$0 = this.position;
        this.position = this.position + 1;
        this.payload[fieldTemp$0] = (byte)(int)(param1 >> 56);
        if (param0 != 252186072) {
          this.backpatchIntLength((byte) -78, 113);
        }
        int fieldTemp$1 = this.position;
        this.position = this.position + 1;
        this.payload[fieldTemp$1] = (byte)(int)(param1 >> 48);
        int fieldTemp$2 = this.position;
        this.position = this.position + 1;
        this.payload[fieldTemp$2] = (byte)(int)(param1 >> 40);
        int fieldTemp$3 = this.position;
        this.position = this.position + 1;
        this.payload[fieldTemp$3] = (byte)(int)(param1 >> 32);
        int fieldTemp$4 = this.position;
        this.position = this.position + 1;
        this.payload[fieldTemp$4] = (byte)(int)(param1 >> 24);
        int fieldTemp$5 = this.position;
        this.position = this.position + 1;
        this.payload[fieldTemp$5] = (byte)(int)(param1 >> 16);
        int fieldTemp$6 = this.position;
        this.position = this.position + 1;
        this.payload[fieldTemp$6] = (byte)(int)(param1 >> 8);
        int fieldTemp$7 = this.position;
        this.position = this.position + 1;
        this.payload[fieldTemp$7] = (byte)(int)param1;
    }

    final long readLong(byte param0) {
        if (param0 != -121) {
          this.writeByte(105, (byte) 93);
        }
        long var2 = (long)this.readInt(-3) & 4294967295L;
        long var4 = (long)this.readInt(param0 + 118) & 4294967295L;
        return var4 + (var2 << 32);
    }

    final int readSignedSmart(int param0) {
        int var2 = 255 & this.payload[this.position];
        if (var2 >= param0) {
          return -49152 + this.readUnsignedShort(-1640531527);
        }
        return this.readUnsignedByte((byte) -68) - 64;
    }

    final void writeVarInt(int param0, int param1) {
        if ((-128 & param0) != 0) {
          if ((param0 & -16384) != 0) {
            if ((param0 & -2097152) != 0) {
              if ((-268435456 & param0) != 0) {
                this.writeByte(128 | param0 >>> 28, (byte) 97);
              }
              this.writeByte(param0 >>> 21 | 128, (byte) 91);
            }
            this.writeByte((2108379 | param0) >>> 14, (byte) 118);
          }
          this.writeByte(param0 >>> 7 | 128, (byte) 69);
        }
        if (param1 != -13440) {
          this.writeInt(-64, (byte) 89);
        }
        this.writeByte(param0 & 127, (byte) 85);
    }

    final void writeBase38String(String param0, byte param1) {
        int var8 = 0;
        RuntimeException stackIn_26_0 = null;
        StringBuilder stackIn_26_1 = null;
        String stackIn_27_2 = null;
        RuntimeException decompiledCaughtException = null;
        long var3_long = 0L;
        RuntimeException var3 = null;
        long var5 = 0L;
        int var7 = 0;
        int var9 = 0;
        int var10 = 0;
        RgbSprite[] var11 = null;
        var10 = Bounce.field_N;
        try {
          var3_long = 0L;
          var5 = 0L;
          var7 = param0.length();
          for (var8 = 19; var8 >= 0; var8--) {
            var3_long = var3_long * 38L;
            if (var8 < var7) {
              var9 = param0.charAt(var8);
              if (65 <= var9 &&
                var9 <= 90) {
                var3_long = var3_long + (long)(2 + (var9 - 65));
              } else {
                if (var9 >= 97 &&
                  var9 <= 122) {
                  var3_long = var3_long + (long)(2 + var9 - 97);
                } else {
                  if (var9 >= 48 &&
                    var9 <= 57) {
                    var3_long = var3_long + (long)(-48 + var9 + 28);
                  } else {
                    var3_long = var3_long + 1L;
                  }
                }
              }
            }
            if (var8 == 10) {
              var5 = var3_long;
              var3_long = 0L;
            }
          }
          if (param1 >= -52) {
            var11 = (RgbSprite[]) null;
            PacketBuffer.setMenuOverlayFrame((RgbSprite[]) null, 99, -16, (byte) -80);
          }
          this.writeLong56(494545288, var3_long);
          this.writeLong56(494545288, var5);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_26_0 = var3;
          stackIn_26_1 = new StringBuilder().append("wi.VA(");
          if (param0 == null) {
            stackIn_27_2 = "null";
          } else {
            stackIn_27_2 = "{...}";
          }
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) stackIn_26_0), ((StringBuilder) (Object) stackIn_26_1).append(stackIn_27_2).append(',').append(param1).append(')').toString());
        }
    }

    final void writeLong40(long param0, byte param1) {
        int fieldTemp$0 = this.position;
        this.position = this.position + 1;
        this.payload[fieldTemp$0] = (byte)(int)(param0 >> 32);
        int fieldTemp$1 = this.position;
        this.position = this.position + 1;
        this.payload[fieldTemp$1] = (byte)(int)(param0 >> 24);
        int fieldTemp$2 = this.position;
        this.position = this.position + 1;
        this.payload[fieldTemp$2] = (byte)(int)(param0 >> 16);
        if (param1 != -29) {
          return;
        }
        int fieldTemp$3 = this.position;
        this.position = this.position + 1;
        this.payload[fieldTemp$3] = (byte)(int)(param0 >> 8);
        int fieldTemp$4 = this.position;
        this.position = this.position + 1;
        this.payload[fieldTemp$4] = (byte)(int)param0;
    }

    final static byte[] encodeCp1252(CharSequence param0, boolean param1) {
        int var4 = 0;
        byte[] stackIn_69_0 = null;
        RuntimeException stackIn_72_0 = null;
        StringBuilder stackIn_72_1 = null;
        String stackIn_73_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        byte[] var3 = null;
        int var5 = 0;
        int var6 = 0;
        var6 = Bounce.field_N;
        try {
          var2_int = param0.length();
          if (!param1) {
            PacketBuffer.clearStaticReferences((byte) -22);
          }
          var3 = new byte[var2_int];
          for (var4 = 0; var4 < var2_int; var4++) {
            {
              var5 = param0.charAt(var4);
              if ((var5 <= 0 ||
                var5 >= 128) && (var5 < 160 ||
                var5 > 255)) {
                switch (var5) {
                  case 8364:
                    var3[var4] = (byte)-128;
                    break;
                  case 8218:
                    var3[var4] = (byte)-126;
                    break;
                  case 402:
                    var3[var4] = (byte)-125;
                    break;
                  case 8222:
                    var3[var4] = (byte)-124;
                    break;
                  case 8230:
                    var3[var4] = (byte)-123;
                    break;
                  case 8224:
                    var3[var4] = (byte)-122;
                    break;
                  case 8225:
                    var3[var4] = (byte)-121;
                    break;
                  case 710:
                    var3[var4] = (byte)-120;
                    break;
                  case 8240:
                    var3[var4] = (byte)-119;
                    break;
                  case 352:
                    var3[var4] = (byte)-118;
                    break;
                  case 8249:
                    var3[var4] = (byte)-117;
                    break;
                  case 338:
                    var3[var4] = (byte)-116;
                    break;
                  case 381:
                    var3[var4] = (byte)-114;
                    break;
                  case 8216:
                    var3[var4] = (byte)-111;
                    break;
                  case 8217:
                    var3[var4] = (byte)-110;
                    break;
                  case 8220:
                    var3[var4] = (byte)-109;
                    break;
                  case 8221:
                    var3[var4] = (byte)-108;
                    break;
                  case 8226:
                    var3[var4] = (byte)-107;
                    break;
                  case 8211:
                    var3[var4] = (byte)-106;
                    break;
                  case 8212:
                    var3[var4] = (byte)-105;
                    break;
                  case 732:
                    var3[var4] = (byte)-104;
                    break;
                  case 8482:
                    var3[var4] = (byte)-103;
                    break;
                  case 353:
                    var3[var4] = (byte)-102;
                    break;
                  case 8250:
                    var3[var4] = (byte)-101;
                    break;
                  case 339:
                    var3[var4] = (byte)-100;
                    break;
                  case 382:
                    var3[var4] = (byte)-98;
                    break;
                  default:
                    var3[var4] = (byte)63;
                    break;
                  case 376:
                    var3[var4] = (byte)-97;
                    break;
                }
              } else {
                var3[var4] = (byte)var5;
              }
            }
          }
          stackIn_69_0 = var3;
          return stackIn_69_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_72_0 = var2;
          stackIn_72_1 = new StringBuilder().append("wi.SA(");
          if (param0 == null) {
            stackIn_73_2 = "null";
          } else {
            stackIn_73_2 = "{...}";
          }
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) stackIn_72_0), ((StringBuilder) (Object) stackIn_72_1).append(stackIn_73_2).append(',').append(param1).append(')').toString());
        }
    }

    final static void setMenuOverlayFrame(RgbSprite[] param0, int param1, int param2, byte param3) {
        try {
          LeaderboardMenuState.field_g = new NineSliceSprite(param0);
          ArchiveProvider.field_a = param1;
          if (param3 != -126) {
            field_j = (RgbSprite) null;
          }
          AccountRegistrationPanel.field_H = param2;
          AccountCreationController.updateMenuFrameBounds(param3 + 126);
        } catch (RuntimeException runtimeException) {
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) runtimeException), "wi.PA(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + param3 + ')');
        }
    }

    final void decryptXteaRange(int param0, int[] param1, int param2, int param3) {
        int incrementValue$0 = 0;
        RuntimeException stackIn_13_0 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var5_int = 0;
        RuntimeException var5 = null;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        int[] var14 = null;
        var13 = Bounce.field_N;
        try {
          var5_int = this.position;
          this.position = param2;
          if (param0 <= 4) {
            var14 = (int[]) null;
            this.encryptXtea((int[]) null, -54);
          }
          var6 = (param3 - param2) / 8;
          var7 = 0;
          while (true) {
            if (var6 <= var7) {
              this.position = var5_int;
              return;
            }
            var8 = this.readInt(-3);
            var9 = this.readInt(-3);
            var10 = -957401312;
            var11 = -1640531527;
            var12 = 32;
            while (true) {
              incrementValue$0 = var12;
              var12--;
              if (incrementValue$0 > 0) {
                var9 = var9 - (var8 + (var8 >>> 5 ^ var8 << 4) ^ param1[var10 >>> 11 & -1533018109] + var10);
                var10 = var10 - var11;
                var8 = var8 - ((var9 << 4 ^ var9 >>> 5) + var9 ^ param1[var10 & 3] + var10);
                continue;
              }
              break;
            }
            this.position = this.position - 8;
            this.writeInt(var8, (byte) 47);
            this.writeInt(var9, (byte) -59);
            var7++;
          }
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_13_0 = var5;
          stackIn_13_1 = new StringBuilder().append("wi.O(").append(param0).append(',');
          if (param1 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) stackIn_13_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    final void readBytes(byte param0, int param1, byte[] param2, int param3) {
        int var5_int = 0;
        int fieldTemp$0 = 0;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var5 = null;
        int var6 = 0;
        var6 = Bounce.field_N;
        try {
          if (param0 < 121) {
            this.writeInt(99, (byte) 102);
          }
          for (var5_int = param3; param1 + param3 > var5_int; var5_int++) {
            fieldTemp$0 = this.position;
            this.position = this.position + 1;
            param2[var5_int] = this.payload[fieldTemp$0];
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_9_0 = var5;
          stackIn_9_1 = new StringBuilder().append("wi.NA(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param3).append(')').toString());
        }
    }

    final static void initializeKeyCodeMappings(int param0) {
        RichTextLayout.field_o[61] = 27;
        RichTextLayout.field_o[59] = 57;
        RichTextLayout.field_o[91] = 42;
        RichTextLayout.field_o[45] = 26;
        RichTextLayout.field_o[44] = 71;
        RichTextLayout.field_o[192] = 28;
        RichTextLayout.field_o[520] = 59;
        RichTextLayout.field_o[222] = 58;
        RichTextLayout.field_o[92] = 74;
        RichTextLayout.field_o[46] = 72;
        RichTextLayout.field_o[93] = 43;
        RichTextLayout.field_o[param0] = 73;
    }

    final void writeByte(int param0, byte param1) {
        int fieldTemp$0 = this.position;
        this.position = this.position + 1;
        this.payload[fieldTemp$0] = (byte)param0;
        if (param1 <= 47) {
          this.payload = (byte[]) null;
        }
    }

    final void backpatchShortLength(int param0, int param1) {
        if (param0 > -97) {
          return;
        }
        this.payload[-2 + (this.position - param1)] = (byte)(param1 >> 8);
        this.payload[-1 + (-param1 + this.position)] = (byte)param1;
    }

    final int readUnsignedSmart(int param0) {
        if (param0 <= 93) {
          this.readSignedSmart(-27);
        }
        int var2 = 255 & this.payload[this.position];
        if (var2 < 128) {
          return this.readUnsignedByte((byte) -107);
        }
        return -32768 + this.readUnsignedShort(-1640531527);
    }

    final static void populateTextCharacterOffsets(BitmapFont param0, String param1, int param2, boolean param3, TextLineMetrics param4) {
        RuntimeException stackIn_20_0 = null;
        StringBuilder stackIn_20_1 = null;
        String stackIn_21_2 = null;
        StringBuilder stackIn_23_1 = null;
        String stackIn_24_2 = null;
        StringBuilder stackIn_26_1 = null;
        String stackIn_27_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var5_int = 0;
        RuntimeException var5 = null;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        var9 = Bounce.field_N;
        try {
          var5_int = 0;
          var6 = -1;
          var7 = 1;
          if (param3) {
            PacketBuffer.hasAppletStartupMarker((byte) 50);
          }
          while (param1.length() > var7) {
            var8 = param1.charAt(var7);
            if (var8 == 60) {
              var6 = param4.field_a[0] + (var5_int >> 8) + param0.stringWidth(param1.substring(0, var7));
            }
            if (var6 != -1) {
              param4.field_a[var7] = var6;
            } else {
              if (var8 == 32) {
                var5_int = var5_int + param2;
              }
              param4.field_a[var7] = param4.field_a[0] + (var5_int >> 8) - (-param0.stringWidth(param1.substring(0, 1 + var7)) + param0.charWidth((char) var8));
            }
            if (62 == var8) {
              var6 = -1;
            }
            var7++;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_20_0 = var5;
          stackIn_20_1 = new StringBuilder().append("wi.TA(");
          if (param0 == null) {
            stackIn_21_2 = "null";
          } else {
            stackIn_21_2 = "{...}";
          }
          stackIn_23_1 = ((StringBuilder) (Object) stackIn_20_1).append(stackIn_21_2).append(',');
          if (param1 == null) {
            stackIn_24_2 = "null";
          } else {
            stackIn_24_2 = "{...}";
          }
          stackIn_26_1 = ((StringBuilder) (Object) stackIn_23_1).append(stackIn_24_2).append(',').append(param2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_27_2 = "null";
          } else {
            stackIn_27_2 = "{...}";
          }
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) stackIn_20_0), ((StringBuilder) (Object) stackIn_26_1).append(stackIn_27_2).append(')').toString());
        }
    }

    final boolean verifyCrc32(int param0) {
        this.position = this.position - 4;
        int var2 = ImageProducerRasterBuffer.computeCrc32(this.position, this.payload, 0, (byte) -33);
        if (param0 >= -9) {
          CharSequence var4 = (CharSequence) null;
          PacketBuffer.encodeCp1252((CharSequence) null, false);
        }
        int var3 = this.readInt(-3);
        if (var3 != var2) {
          return false;
        }
        return true;
    }

    final void padZerosTo(int param0, boolean param1) {
        int fieldTemp$0 = 0;
        int var4;
        var4 = Bounce.field_N;
        if (param1) {
          return;
        }
        while (param0 > this.position) {
          fieldTemp$0 = this.position;
          this.position = this.position + 1;
          this.payload[fieldTemp$0] = (byte) 0;
        }
    }

    public static void clearStaticReferences(byte param0) {
        field_g = null;
        if (param0 != -127) {
          return;
        }
        field_j = null;
    }

    final void writeBytes(int param0, boolean param1, int param2, byte[] param3) {
        int var5_int = 0;
        int fieldTemp$0 = 0;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var5 = null;
        int var6 = 0;
        int[] var7 = null;
        var6 = Bounce.field_N;
        try {
          if (!param1) {
            var7 = (int[]) null;
            this.encryptXtea((int[]) null, -101);
          }
          for (var5_int = param0; param0 + param2 > var5_int; var5_int++) {
            fieldTemp$0 = this.position;
            this.position = this.position + 1;
            this.payload[fieldTemp$0] = param3[var5_int];
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_9_0 = var5;
          stackIn_9_1 = new StringBuilder().append("wi.EA(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(')').toString());
        }
    }

    final String readString(boolean param0) {
        int fieldTemp$0 = 0;
        int var2;
        int var3;
        var2 = this.position;
        if (!param0) {
          field_g = (MeshMaterial[]) null;
        }
        do {
          fieldTemp$0 = this.position;
          this.position = this.position + 1;
        } while (0 != this.payload[fieldTemp$0]);
        var3 = -1 + (this.position - var2);
        if (var3 == 0) {
          return "";
        }
        return ArchiveLoadStep.decodeCp1252String(var2, -3789, var3, this.payload);
    }

    final void encryptXtea(int[] param0, int param1) {
        int incrementValue$2 = 0;
        int var3_int = 0;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3 = null;
        var11 = Bounce.field_N;
        try {
          var3_int = this.position / 8;
          this.position = 0;
          var5 = -98 % ((54 - param1) / 49);
          var4 = 0;
          while (true) {
            if (var3_int <= var4) {
              return;
            }
            var6 = this.readInt(-3);
            var7 = this.readInt(-3);
            var8 = 0;
            var9 = -1640531527;
            var10 = 32;
            while (true) {
              incrementValue$2 = var10;
              var10--;
              if (0 < incrementValue$2) {
                var6 = var6 + (var8 + param0[var8 & 3] ^ (var7 >>> 5 ^ var7 << 4) + var7);
                var8 = var8 + var9;
                var7 = var7 + (var8 + param0[(var8 & 6638) >>> 11] ^ var6 + (var6 >>> 5 ^ var6 << 4));
                continue;
              }
              break;
            }
            this.position = this.position - 8;
            this.writeInt(var6, (byte) -101);
            this.writeInt(var7, (byte) -93);
            var4++;
          }
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_10_0 = var3;
          stackIn_10_1 = new StringBuilder().append("wi.M(");
          if (param0 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',').append(param1).append(')').toString());
        }
    }

    final void backpatchIntLength(byte param0, int param1) {
        this.payload[-param1 + this.position - 4] = (byte)(param1 >> 24);
        this.payload[-3 + (-param1 + this.position)] = (byte)(param1 >> 16);
        this.payload[-param1 + this.position - 2] = (byte)(param1 >> 8);
        this.payload[this.position + (-param1 - 1)] = (byte)param1;
        if (param0 >= -6) {
          CharSequence var4 = (CharSequence) null;
          PacketBuffer.encodeCp1252((CharSequence) null, true);
        }
    }

    final void applyRsa(byte param0, java.math.BigInteger param1, java.math.BigInteger param2) {
        int var4_int = 0;
        byte[] var5 = null;
        java.math.BigInteger var6 = null;
        java.math.BigInteger var7 = null;
        byte[] var8 = null;
        try {
          var4_int = this.position;
          this.position = 0;
          var5 = new byte[var4_int];
          this.readBytes((byte) 127, var4_int, var5, 0);
          var6 = new java.math.BigInteger(var5);
          var7 = var6.modPow(param1, param2);
          var8 = var7.toByteArray();
          if (param0 != 50) {
            this.writeShort(-77, 83);
          }
          this.position = 0;
          this.writeShort(-750655096, var8.length);
          this.writeBytes(0, true, var8.length, var8);
        } catch (RuntimeException runtimeException) {
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) runtimeException), "wi.W(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    final int readUnsignedMedium(byte param0) {
        if (param0 != -83) {
          this.readUnsignedShortOrInt(7);
        }
        this.position = this.position + 3;
        return ((255 & this.payload[this.position - 3]) << 16) + (65280 & this.payload[-2 + this.position] << 8) + (255 & this.payload[this.position - 1]);
    }

    final void backpatchByteLength(int param0, boolean param1) {
        if (!param1) {
          this.position = -47;
        }
        this.payload[-1 + (-param0 + this.position)] = (byte)param0;
    }

    final String readNullableString(byte param0) {
        if (this.payload[this.position] == 0) {
          this.position = this.position + 1;
          return null;
        }
        int var2 = 66 % ((-31 - param0) / 32);
        return this.readString(true);
    }

    final void writeShort(int param0, int param1) {
        if (param0 != -750655096) {
          this.backpatchShortLength(-109, 118);
        }
        int fieldTemp$0 = this.position;
        this.position = this.position + 1;
        this.payload[fieldTemp$0] = (byte)(param1 >> 8);
        int fieldTemp$1 = this.position;
        this.position = this.position + 1;
        this.payload[fieldTemp$1] = (byte)param1;
    }

    final static boolean hasAppletStartupMarker(byte param0) {
        if (param0 <= 32) {
          return true;
        }
        return NameSuggestionsPanel.hasStartupMarkerCookie(false, DiskCacheWorker.getActiveApplet(0));
    }

    final void writePrefixedString(String param0, byte param1) {
        int var3_int = 0;
        int fieldTemp$0 = 0;
        CharSequence var4 = null;
        int fieldTemp$1 = 0;
        try {
          if (param1 != -67) {
            field_g = (MeshMaterial[]) null;
          }
          var3_int = param0.indexOf('\0');
          if (0 <= var3_int) {
            throw new IllegalArgumentException("");
          }
          fieldTemp$0 = this.position;
          this.position = this.position + 1;
          this.payload[fieldTemp$0] = (byte) 0;
          var4 = (CharSequence) ((Object) param0);
          this.position = this.position + ArchiveNetworkClient.encodeCp1252Subsequence(this.payload, var4, param0.length(), 0, (byte) -110, this.position);
          fieldTemp$1 = this.position;
          this.position = this.position + 1;
          this.payload[fieldTemp$1] = (byte) 0;
        } catch (RuntimeException runtimeException) {
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) runtimeException), "wi.HA(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final byte readByte(int param0) {
        int var2 = 55 / ((2 - param0) / 40);
        int fieldTemp$0 = this.position;
        this.position = this.position + 1;
        return this.payload[fieldTemp$0];
    }

    final int readInt(int param0) {
        this.position = this.position + 4;
        if (param0 != -3) {
          return 76;
        }
        return (255 & this.payload[-1 + this.position]) + ((16711680 & this.payload[-3 + this.position] << 16) + ((this.payload[this.position - 4] << 24 & -16777216) + ((255 & this.payload[this.position - 2]) << 8)));
    }

    final int readUnsignedShortOrInt(int param0) {
        if (param0 < 43) {
          return -82;
        }
        if (this.payload[this.position] < 0) {
          return this.readInt(-3) & 2147483647;
        }
        return this.readUnsignedShort(-1640531527);
    }

    private final void writeLong56(int param0, long param1) {
        int fieldTemp$0 = this.position;
        this.position = this.position + 1;
        this.payload[fieldTemp$0] = (byte)(int)(param1 >> 48);
        if (param0 != 494545288) {
          return;
        }
        int fieldTemp$1 = this.position;
        this.position = this.position + 1;
        this.payload[fieldTemp$1] = (byte)(int)(param1 >> 40);
        int fieldTemp$2 = this.position;
        this.position = this.position + 1;
        this.payload[fieldTemp$2] = (byte)(int)(param1 >> 32);
        int fieldTemp$3 = this.position;
        this.position = this.position + 1;
        this.payload[fieldTemp$3] = (byte)(int)(param1 >> 24);
        int fieldTemp$4 = this.position;
        this.position = this.position + 1;
        this.payload[fieldTemp$4] = (byte)(int)(param1 >> 16);
        int fieldTemp$5 = this.position;
        this.position = this.position + 1;
        this.payload[fieldTemp$5] = (byte)(int)(param1 >> 8);
        int fieldTemp$6 = this.position;
        this.position = this.position + 1;
        this.payload[fieldTemp$6] = (byte)(int)param1;
    }

    PacketBuffer(int param0) {
        this.position = 0;
        this.payload = ByteArrayPoolSupport.acquireByteArray(10000, param0);
    }

    PacketBuffer(byte[] param0) {
        try {
          this.position = 0;
          this.payload = param0;
        } catch (RuntimeException runtimeException) {
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) runtimeException), "wi.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    final void writeInt(int param0, byte param1) {
        int fieldTemp$0 = this.position;
        this.position = this.position + 1;
        this.payload[fieldTemp$0] = (byte)(param0 >> 24);
        int fieldTemp$1 = this.position;
        this.position = this.position + 1;
        this.payload[fieldTemp$1] = (byte)(param0 >> 16);
        int var3 = -78 % ((param1 - 1) / 39);
        int fieldTemp$2 = this.position;
        this.position = this.position + 1;
        this.payload[fieldTemp$2] = (byte)(param0 >> 8);
        int fieldTemp$3 = this.position;
        this.position = this.position + 1;
        this.payload[fieldTemp$3] = (byte)param0;
    }

    final int appendCrc32(int param0, int param1) {
        if (param1 != -1) {
          this.position = 26;
        }
        int var3 = ImageProducerRasterBuffer.computeCrc32(this.position, this.payload, param0, (byte) -33);
        this.writeInt(var3, (byte) -87);
        return var3;
    }

    final int readUnsignedByte(byte param0) {
        if (param0 >= -63) {
          field_g = (MeshMaterial[]) null;
        }
        int fieldTemp$0 = this.position;
        this.position = this.position + 1;
        return 255 & this.payload[fieldTemp$0];
    }

    final String readPrefixedString(boolean param0) {
        int fieldTemp$1 = 0;
        int var2;
        int var3;
        int var4;
        int fieldTemp$0 = this.position;
        this.position = this.position + 1;
        var2 = this.payload[fieldTemp$0];
        if (var2 != 0) {
          throw new IllegalStateException("");
        }
        var3 = this.position;
        do {
          fieldTemp$1 = this.position;
          this.position = this.position + 1;
        } while (0 != this.payload[fieldTemp$1]);
        if (!param0) {
          field_g = (MeshMaterial[]) null;
        }
        var4 = -var3 + (this.position - 1);
        if (var4 == 0) {
          return "";
        }
        return ArchiveLoadStep.decodeCp1252String(var3, -3789, var4, this.payload);
    }

    static {
    }
}
