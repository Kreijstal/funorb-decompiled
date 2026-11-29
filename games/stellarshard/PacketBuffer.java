/*
 * Decompiled by CFR-JS 0.4.0.
 */
class PacketBuffer extends IntrusiveNode {
    static int field_q;
    static int field_p;
    static ResourceArchive field_n;
    int position;
    static String field_l;
    static AudioMixer field_m;
    static long field_o;
    byte[] payload;

    final int readUnsignedShortOrInt(int param0) {
        if (param0 != 26491) {
          return 2;
        }
        if (this.payload[this.position] < 0) {
          return this.readInt(false) & 2147483647;
        }
        return this.readUnsignedShort((byte) 100);
    }

    final void writeInt(int param0, int param1) {
        int fieldTemp$0 = this.position;
        this.position = this.position + 1;
        this.payload[fieldTemp$0] = (byte)(param1 >> 24);
        if (param0 != 0) {
          return;
        }
        int fieldTemp$1 = this.position;
        this.position = this.position + 1;
        this.payload[fieldTemp$1] = (byte)(param1 >> 16);
        int fieldTemp$2 = this.position;
        this.position = this.position + 1;
        this.payload[fieldTemp$2] = (byte)(param1 >> 8);
        int fieldTemp$3 = this.position;
        this.position = this.position + 1;
        this.payload[fieldTemp$3] = (byte)param1;
    }

    final void padZerosTo(int param0, int param1) {
        int fieldTemp$0 = 0;
        int var4;
        var4 = stellarshard.field_B;
        while (this.position < param0) {
          fieldTemp$0 = this.position;
          this.position = this.position + 1;
          this.payload[fieldTemp$0] = (byte) 0;
        }
        if (param1 == -18920) {
          return;
        }
        field_q = 77;
    }

    final String readPrefixedString(byte param0) {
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
        if (param0 != 94) {
          return (String) null;
        }
        var3 = this.position;
        do {
          fieldTemp$1 = this.position;
          this.position = this.position + 1;
        } while (this.payload[fieldTemp$1] != 0);
        var4 = this.position + (-var3 - 1);
        if (0 == var4) {
          return "";
        }
        return AgeValidator.decodeCp1252String(var4, (byte) 121, var3, this.payload);
    }

    final void writeByte(boolean param0, int param1) {
        int fieldTemp$0 = this.position;
        this.position = this.position + 1;
        this.payload[fieldTemp$0] = (byte)param1;
        if (param0) {
          field_p = 77;
        }
    }

    final String readString(byte param0) {
        int fieldTemp$0 = 0;
        int var2;
        int var3;
        var2 = this.position;
        do {
          fieldTemp$0 = this.position;
          this.position = this.position + 1;
        } while (this.payload[fieldTemp$0] != 0);
        var3 = -1 + (this.position - var2);
        if (var3 == 0) {
          return "";
        }
        if (param0 >= 78) {
          return AgeValidator.decodeCp1252String(var3, (byte) 93, var2, this.payload);
        }
        return (String) null;
    }

    final void writeLong40(int param0, long param1) {
        int fieldTemp$3 = 0;
        int fieldTemp$4 = 0;
        int fieldTemp$0 = this.position;
        this.position = this.position + 1;
        this.payload[fieldTemp$0] = (byte)(int)(param1 >> 32);
        int fieldTemp$1 = this.position;
        this.position = this.position + 1;
        this.payload[fieldTemp$1] = (byte)(int)(param1 >> 24);
        int fieldTemp$2 = this.position;
        this.position = this.position + 1;
        this.payload[fieldTemp$2] = (byte)(int)(param1 >> 16);
        if (param0 <= 9) {
          this.payload = (byte[]) null;
          fieldTemp$3 = this.position;
          this.position = this.position + 1;
          this.payload[fieldTemp$3] = (byte)(int)(param1 >> 8);
          fieldTemp$4 = this.position;
          this.position = this.position + 1;
          this.payload[fieldTemp$4] = (byte)(int)param1;
          return;
        }
        int fieldTemp$5 = this.position;
        this.position = this.position + 1;
        this.payload[fieldTemp$5] = (byte)(int)(param1 >> 8);
        int fieldTemp$6 = this.position;
        this.position = this.position + 1;
        this.payload[fieldTemp$6] = (byte)(int)param1;
    }

    final boolean verifyCrc32(boolean param0) {
        this.position = this.position - 4;
        int var2 = MusicTrackDefinition.computeCrc32(0, this.payload, this.position, -107);
        int var3 = this.readInt(false);
        if (var3 == var2) {
          return true;
        }
        if (!param0) {
          return true;
        }
        return false;
    }

    final void writeShort(int param0, int param1) {
        int fieldTemp$1 = 0;
        int fieldTemp$0 = this.position;
        this.position = this.position + 1;
        this.payload[fieldTemp$0] = (byte)(param0 >> 8);
        if (param1 > -110) {
          this.position = 36;
          fieldTemp$1 = this.position;
          this.position = this.position + 1;
          this.payload[fieldTemp$1] = (byte)param0;
          return;
        }
        int fieldTemp$2 = this.position;
        this.position = this.position + 1;
        this.payload[fieldTemp$2] = (byte)param0;
    }

    final byte readByte(int param0) {
        int var2 = 103 % ((param0 - 45) / 56);
        int fieldTemp$0 = this.position;
        this.position = this.position + 1;
        return this.payload[fieldTemp$0];
    }

    final String readNullableString(int param0) {
        if (this.payload[this.position] == param0) {
          this.position = this.position + 1;
          return null;
        }
        return this.readString((byte) 87);
    }

    final int appendCrc32(int param0, byte param1) {
        int var3 = 0;
        int var3Lifetime1;
        if (param1 != -3) {
          field_l = (String) null;
          var3 = MusicTrackDefinition.computeCrc32(param0, this.payload, this.position, -65);
          this.writeInt(0, var3);
          return var3;
        }
        var3Lifetime1 = MusicTrackDefinition.computeCrc32(param0, this.payload, this.position, -65);
        this.writeInt(0, var3Lifetime1);
        return var3Lifetime1;
    }

    final void decryptXteaRange(int param0, int[] param1, int param2, int param3) {
        int var5_int = 0;
        int var6 = 0;
        int var7 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        int incrementValue$0 = 0;
        int var14 = stellarshard.field_B;
        try {
          var5_int = this.position;
          this.position = param2;
          var6 = (-param2 + param3) / 8;
          var7 = 0;
          int var8 = -113 % ((param0 - 29) / 33);
          while (var6 > var7) {
            var9 = this.readInt(false);
            var10 = this.readInt(false);
            var11 = -957401312;
            var12 = -1640531527;
            var13 = 32;
            while (true) {
              incrementValue$0 = var13;
              var13--;
              if (incrementValue$0 <= 0) {
                break;
              }
              var10 = var10 - (var9 + (var9 >>> 5 ^ var9 << 4) ^ var11 + param1[(7205 & var11) >>> 11]);
              var11 = var11 - var12;
              var9 = var9 - (var11 + param1[3 & var11] ^ (var10 >>> 5 ^ var10 << 4) + var10);
            }
            this.position = this.position - 8;
            this.writeInt(0, var9);
            this.writeInt(0, var10);
            var7++;
          }
          this.position = var5_int;
        } catch (RuntimeException runtimeException) {
          throw SavedRasterState.wrapClientException((Throwable) ((Object) runtimeException), "ka.HA(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + param3 + ')');
        }
    }

    final int readUnsignedShort(byte param0) {
        if (param0 < 21) {
          return 45;
        }
        this.position = this.position + 2;
        return (this.payload[this.position - 2] << 8 & 65280) + (255 & this.payload[this.position - 1]);
    }

    public static void clearStaticReferences(byte param0) {
        field_n = null;
        field_l = null;
        field_m = null;
        int var1 = -51 / ((param0 + 64) / 48);
    }

    final void writeSignedSmart(byte param0, int param1) {
        if (param1 >= 64) {
          if (16384 <= param1) {
            if (param0 < 3) {
              return;
            }
            throw new IllegalArgumentException();
          }
          if (param1 < -16384) {
            if (param0 < 3) {
              return;
            }
            throw new IllegalArgumentException();
          }
          this.writeShort(param1 + 49152, -128);
          return;
        }
        if (param1 < -64) {
          if (16384 <= param1) {
            if (param0 < 3) {
              return;
            }
            throw new IllegalArgumentException();
          }
          if (param1 < -16384) {
            if (param0 < 3) {
              return;
            }
            throw new IllegalArgumentException();
          }
          this.writeShort(param1 + 49152, -128);
          return;
        }
        this.writeByte(false, param1 + 64);
    }

    final void writeString(String param0, int param1) {
        int var3_int = 0;
        CharSequence var4 = null;
        int fieldTemp$0 = 0;
        if (param1 != -9799) {
          return;
        }
        try {
          var3_int = param0.indexOf('\0');
          if (var3_int >= 0) {
            throw new IllegalArgumentException("");
          }
          var4 = (CharSequence) ((Object) param0);
          this.position = this.position + GameTickState.encodeCp1252Subsequence(this.payload, param1 + 9689, this.position, 0, var4, param0.length());
          fieldTemp$0 = this.position;
          this.position = this.position + 1;
          this.payload[fieldTemp$0] = (byte) 0;
        } catch (RuntimeException runtimeException) {
          throw SavedRasterState.wrapClientException((Throwable) ((Object) runtimeException), "ka.DA(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final void applyRsa(boolean param0, java.math.BigInteger param1, java.math.BigInteger param2) {
        int var4_int = 0;
        byte[] var5 = null;
        java.math.BigInteger var6 = null;
        java.math.BigInteger var7 = null;
        byte[] var8 = null;
        try {
          if (param0) {
            this.payload = (byte[]) null;
          }
          var4_int = this.position;
          this.position = 0;
          var5 = new byte[var4_int];
          this.readBytes(0, (byte) -108, var4_int, var5);
          var6 = new java.math.BigInteger(var5);
          var7 = var6.modPow(param2, param1);
          var8 = var7.toByteArray();
          this.position = 0;
          this.writeShort(var8.length, -123);
          this.writeBytes(var8.length, 0, (byte) -13, var8);
        } catch (RuntimeException runtimeException) {
          throw SavedRasterState.wrapClientException((Throwable) ((Object) runtimeException), "ka.SA(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    final void writeBytes(int param0, int param1, byte param2, byte[] param3) {
        int var5_int = 0;
        int fieldTemp$0 = 0;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var5 = null;
        int var6 = 0;
        var6 = stellarshard.field_B;
        try {
          if (param2 != -13) {
            return;
          }
          for (var5_int = param1; param1 + param0 > var5_int; var5_int++) {
            fieldTemp$0 = this.position;
            this.position = this.position + 1;
            this.payload[fieldTemp$0] = param3[var5_int];
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_9_0 = var5;
          stackIn_9_1 = new StringBuilder().append("ka.NA(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw SavedRasterState.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(')').toString());
        }
    }

    final void readBytes(int param0, byte param1, int param2, byte[] param3) {
        int var5_int = 0;
        int fieldTemp$0 = 0;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var5 = null;
        int var6 = 0;
        String var7 = null;
        var6 = stellarshard.field_B;
        try {
          if (param1 >= -99) {
            var7 = (String) null;
            this.writeBase38String(true, (String) null);
          }
          for (var5_int = param0; var5_int < param2 + param0; var5_int++) {
            fieldTemp$0 = this.position;
            this.position = this.position + 1;
            param3[var5_int] = this.payload[fieldTemp$0];
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_9_0 = var5;
          stackIn_9_1 = new StringBuilder().append("ka.KA(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw SavedRasterState.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(')').toString());
        }
    }

    final int readUnsignedByte(int param0) {
        int fieldTemp$0 = 0;
        if (param0 != 4) {
          this.position = 119;
          fieldTemp$0 = this.position;
          this.position = this.position + 1;
          return 255 & this.payload[fieldTemp$0];
        }
        int fieldTemp$1 = this.position;
        this.position = this.position + 1;
        return 255 & this.payload[fieldTemp$1];
    }

    final long readLong(int param0) {
        if (param0 != 0) {
          return 47L;
        }
        long var2 = (long)this.readInt(false) & 4294967295L;
        long var4 = 4294967295L & (long)this.readInt(false);
        return var4 + (var2 << 32);
    }

    final void writeMedium(int param0, byte param1) {
        if (param1 <= 118) {
          return;
        }
        int fieldTemp$0 = this.position;
        this.position = this.position + 1;
        this.payload[fieldTemp$0] = (byte)(param0 >> 16);
        int fieldTemp$1 = this.position;
        this.position = this.position + 1;
        this.payload[fieldTemp$1] = (byte)(param0 >> 8);
        int fieldTemp$2 = this.position;
        this.position = this.position + 1;
        this.payload[fieldTemp$2] = (byte)param0;
    }

    final int readUnsignedSmart(byte param0) {
        int var2 = 255 & this.payload[this.position];
        int var3 = -99 / ((58 - param0) / 37);
        if (var2 < 128) {
          return this.readUnsignedByte(4);
        }
        return -32768 + this.readUnsignedShort((byte) 24);
    }

    final int readInt(boolean param0) {
        this.position = this.position + 4;
        if (param0) {
          field_o = 122L;
          return (this.payload[this.position - 1] & 255) + ((this.payload[this.position - 2] << 8 & 65280) + ((this.payload[-3 + this.position] & 255) << 16)) + (-16777216 & this.payload[-4 + this.position] << 24);
        }
        return (this.payload[this.position - 1] & 255) + ((this.payload[this.position - 2] << 8 & 65280) + ((this.payload[-3 + this.position] & 255) << 16)) + (-16777216 & this.payload[-4 + this.position] << 24);
    }

    final void backpatchByteLength(int param0, byte param1) {
        this.payload[-param0 + this.position - 1] = (byte)param0;
        int var3 = 41 % ((param1 + 11) / 53);
    }

    final void writePrefixedString(int param0, String param1) {
        int var3_int = 0;
        int fieldTemp$0 = 0;
        CharSequence var5 = null;
        int fieldTemp$1 = 0;
        try {
          var3_int = param1.indexOf('\0');
          if (var3_int >= 0) {
            throw new IllegalArgumentException("");
          }
          fieldTemp$0 = this.position;
          this.position = this.position + 1;
          this.payload[fieldTemp$0] = (byte) 0;
          var5 = (CharSequence) ((Object) param1);
          this.position = this.position + GameTickState.encodeCp1252Subsequence(this.payload, -53, this.position, 0, var5, param1.length());
          int var4 = 89 % ((37 - param0) / 39);
          fieldTemp$1 = this.position;
          this.position = this.position + 1;
          this.payload[fieldTemp$1] = (byte) 0;
        } catch (RuntimeException runtimeException) {
          throw SavedRasterState.wrapClientException((Throwable) ((Object) runtimeException), "ka.R(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final void encryptXtea(byte param0, int[] param1) {
        int incrementValue$0 = 0;
        RuntimeException stackIn_12_0 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var3_int = 0;
        RuntimeException var3 = null;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        var10 = stellarshard.field_B;
        try {
          var3_int = this.position / 8;
          this.position = 0;
          if (param0 != 12) {
            this.payload = (byte[]) null;
          }
          var4 = 0;
          while (true) {
            if (var3_int <= var4) {
              return;
            }
            var5 = this.readInt(false);
            var6 = this.readInt(false);
            var7 = 0;
            var8 = -1640531527;
            var9 = 32;
            while (true) {
              incrementValue$0 = var9;
              var9--;
              if (incrementValue$0 > 0) {
                var5 = var5 + (var6 + (var6 << 4 ^ var6 >>> 5) ^ param1[3 & var7] + var7);
                var7 = var7 + var8;
                var6 = var6 + (var7 + param1[729808899 & var7 >>> 11] ^ var5 + (var5 >>> 5 ^ var5 << 4));
                continue;
              }
              break;
            }
            this.position = this.position - 8;
            this.writeInt(0, var5);
            this.writeInt(0, var6);
            var4++;
          }
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_12_0 = var3;
          stackIn_12_1 = new StringBuilder().append("ka.RA(").append(param0).append(',');
          if (param1 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw SavedRasterState.wrapClientException((Throwable) ((Object) stackIn_12_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(')').toString());
        }
    }

    final void writeBase38String(boolean param0, String param1) {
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
        var10 = stellarshard.field_B;
        try {
          var3_long = 0L;
          var5 = 0L;
          var7 = param1.length();
          for (var8 = 19; 0 <= var8; var8--) {
            var3_long = var3_long * 38L;
            if (var8 < var7) {
              var9 = param1.charAt(var8);
              if (var9 >= 65 &&
                90 >= var9) {
                var3_long = var3_long + (long)(2 - (-var9 + 65));
              } else if (var9 >= 97 &&
                122 >= var9) {
                var3_long = var3_long + (long)(var9 + 2 - 97);
              } else if (var9 >= 48 &&
                57 >= var9) {
                var3_long = var3_long + (long)(var9 - 20);
              } else {
                var3_long = var3_long + 1L;
              }
              if (var8 == 10) {
                var5 = var3_long;
                var3_long = 0L;
              }
            } else {
              if (var8 == 10) {
                var5 = var3_long;
                var3_long = 0L;
              }
            }
          }
          this.writeLong56(8, var3_long);
          if (param0) {
            return;
          }
          this.writeLong56(8, var5);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_26_0 = var3;
          stackIn_26_1 = new StringBuilder().append("ka.P(").append(param0).append(',');
          if (param1 == null) {
            stackIn_27_2 = "null";
          } else {
            stackIn_27_2 = "{...}";
          }
          throw SavedRasterState.wrapClientException((Throwable) ((Object) stackIn_26_0), ((StringBuilder) (Object) stackIn_26_1).append(stackIn_27_2).append(')').toString());
        }
    }

    final int readSignedSmart(int param0) {
        int var2 = 0;
        int var2Lifetime1;
        if (param0 != -64) {
          field_n = (ResourceArchive) null;
          var2 = this.payload[this.position] & 255;
          if (var2 >= 128) {
            return -49152 + this.readUnsignedShort((byte) 43);
          }
          return this.readUnsignedByte(4) - 64;
        }
        var2Lifetime1 = this.payload[this.position] & 255;
        if (var2Lifetime1 >= 128) {
          return -49152 + this.readUnsignedShort((byte) 43);
        }
        return this.readUnsignedByte(4) - 64;
    }

    final int readUnsignedMedium(boolean param0) {
        this.position = this.position + 3;
        if (!param0) {
          this.readUnsignedMedium(true);
          return (255 & this.payload[this.position - 1]) + ((this.payload[-3 + this.position] << 16 & 16711680) + ((255 & this.payload[-2 + this.position]) << 8));
        }
        return (255 & this.payload[this.position - 1]) + ((this.payload[-3 + this.position] << 16 & 16711680) + ((255 & this.payload[-2 + this.position]) << 8));
    }

    PacketBuffer(int param0) {
        this.position = 0;
        this.payload = ByteArrayPoolSupport.acquireByteArray(param0, true);
    }

    private final void writeLong56(int param0, long param1) {
        int fieldTemp$0 = this.position;
        this.position = this.position + 1;
        this.payload[fieldTemp$0] = (byte)(int)(param1 >> 48);
        int fieldTemp$1 = this.position;
        this.position = this.position + 1;
        this.payload[fieldTemp$1] = (byte)(int)(param1 >> 40);
        if (param0 != 8) {
          return;
        }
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

    PacketBuffer(byte[] param0) {
        try {
          this.position = 0;
          this.payload = param0;
        } catch (RuntimeException runtimeException) {
          throw SavedRasterState.wrapClientException((Throwable) ((Object) runtimeException), "ka.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    final void writeLong(byte param0, long param1) {
        int fieldTemp$0 = this.position;
        this.position = this.position + 1;
        this.payload[fieldTemp$0] = (byte)(int)(param1 >> 56);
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
        if (param0 < 116) {
          return;
        }
        int fieldTemp$6 = this.position;
        this.position = this.position + 1;
        this.payload[fieldTemp$6] = (byte)(int)(param1 >> 8);
        int fieldTemp$7 = this.position;
        this.position = this.position + 1;
        this.payload[fieldTemp$7] = (byte)(int)param1;
    }

    final void backpatchShortLength(int param0, int param1) {
        this.payload[-2 - param1 + this.position] = (byte)(param1 >> 8);
        this.payload[-param1 + (this.position + param0)] = (byte)param1;
    }

    static {
        field_l = "Bounce gun";
    }
}
