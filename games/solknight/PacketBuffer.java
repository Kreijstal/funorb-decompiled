/*
 * Decompiled by CFR-JS 0.4.0.
 */
class PacketBuffer extends IntrusiveNode {
    static Sprite[] field_k;
    static AccountRequestState field_i;
    int position;
    static EmailValidationError field_h;
    static int field_j;
    byte[] payload;

    final long readLong(int obfuscationGuard) {
        long var2 = (long)this.readInt(true) & 4294967295L;
        if (obfuscationGuard != 10526) {
          field_h = (EmailValidationError) null;
        }
        long var4 = 4294967295L & (long)this.readInt(true);
        return var4 + (var2 << 32);
    }

    final void writeByte(int param0, int param1) {
        int var3 = 16 % ((-52 - param0) / 49);
        int fieldTemp$0 = this.position;
        this.position = this.position + 1;
        this.payload[fieldTemp$0] = (byte)param1;
    }

    final int readInt(boolean obfuscationGuard) {
        if (!obfuscationGuard) {
          return -122;
        }
        this.position = this.position + 4;
        return ((this.payload[this.position - 2] & 255) << 8) + ((-16777216 & this.payload[-4 + this.position] << 24) + ((255 & this.payload[-3 + this.position]) << 16) + (255 & this.payload[this.position - 1]));
    }

    final static AccountServiceResult pollAccountNameCheck(String param0, byte param1) {
        RuntimeException var2 = null;
        Object stackIn_4_0 = null;
        Object stackIn_9_0 = null;
        AccountServiceResult stackIn_11_0 = null;
        RuntimeException stackIn_14_0 = null;
        StringBuilder stackIn_14_1 = null;
        String stackIn_15_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 < 98) {
            PacketBuffer.isAsciiLetterOrDigit('*', 15);
          }
          if (ContentTransitionDialog.field_Z == field_i) {
            stackIn_4_0 = null;
            return (AccountServiceResult) (stackIn_4_0);
          }
          if (field_i == Archive.field_d &&
            param0.equals(StarSpritesAndAccountText.field_r)) {
            field_i = MatchingFieldValidator.field_p;
            stackIn_11_0 = TextFieldValidator.field_h;
            return stackIn_11_0;
          }
          StarSpritesAndAccountText.field_r = param0;
          TextFieldValidator.field_h = null;
          field_i = ContentTransitionDialog.field_Z;
          stackIn_9_0 = null;
          return (AccountServiceResult) (stackIn_9_0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_14_0 = var2;
          stackIn_14_1 = new StringBuilder().append("gb.EA(");
          if (param0 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          throw MusicPatch.wrapClientException((Throwable) ((Object) stackIn_14_0), ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(',').append(param1).append(')').toString());
        }
    }

    final int readUnsignedShortOrInt(int param0) {
        if (param0 != 6715) {
          return -126;
        }
        if (this.payload[this.position] >= 0) {
          return this.readUnsignedShort(59);
        }
        return 2147483647 & this.readInt(true);
    }

    final int readUnsignedSmart(boolean param0) {
        int var2 = this.payload[this.position] & 255;
        if (param0) {
          this.padZerosTo((byte) 69, 86);
        }
        if (var2 < 128) {
          return this.readUnsignedByte(255);
        }
        return -32768 + this.readUnsignedShort(-118);
    }

    private final void writeLong56(int param0, long param1) {
        int fieldTemp$0 = this.position;
        this.position = this.position + 1;
        this.payload[fieldTemp$0] = (byte)(int)(param1 >> 48);
        int fieldTemp$1 = this.position;
        this.position = this.position + 1;
        this.payload[fieldTemp$1] = (byte)(int)(param1 >> 40);
        int fieldTemp$2 = this.position;
        this.position = this.position + 1;
        this.payload[fieldTemp$2] = (byte)(int)(param1 >> 32);
        if (param0 != -37) {
          return;
        }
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

    final void writeBase38String(int param0, String param1) {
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
        var10 = SolKnight.field_L ? 1 : 0;
        try {
          var3_long = 0L;
          var5 = 0L;
          if (param0 < 41) {
            field_j = 105;
          }
          var7 = param1.length();
          for (var8 = 19; 0 <= var8; var8--) {
            var3_long = var3_long * 38L;
            if (var8 < var7) {
              var9 = param1.charAt(var8);
              if (var9 >= 65 &&
                var9 <= 90) {
                var3_long = var3_long + (long)(-65 + (var9 + 2));
              } else {
                if (97 <= var9 &&
                  122 >= var9) {
                  var3_long = var3_long + (long)(2 + (var9 - 97));
                } else {
                  if (var9 >= 48 &&
                    57 >= var9) {
                    var3_long = var3_long + (long)(-48 + (28 + var9));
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
          this.writeLong56(-37, var3_long);
          this.writeLong56(-37, var5);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_26_0 = var3;
          stackIn_26_1 = new StringBuilder().append("gb.PA(").append(param0).append(',');
          if (param1 == null) {
            stackIn_27_2 = "null";
          } else {
            stackIn_27_2 = "{...}";
          }
          throw MusicPatch.wrapClientException((Throwable) ((Object) stackIn_26_0), ((StringBuilder) (Object) stackIn_26_1).append(stackIn_27_2).append(')').toString());
        }
    }

    final void readBytes(int param0, int param1, int param2, byte[] param3) {
        int var5_int = 0;
        int fieldTemp$0 = 0;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var5 = null;
        int var6 = 0;
        var6 = SolKnight.field_L ? 1 : 0;
        try {
          for (var5_int = param1; param1 + param0 > var5_int; var5_int++) {
            fieldTemp$0 = this.position;
            this.position = this.position + 1;
            param3[var5_int] = this.payload[fieldTemp$0];
          }
          if (param2 >= -109) {
            this.writeLong56(-27, 8L);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_9_0 = var5;
          stackIn_9_1 = new StringBuilder().append("gb.S(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw MusicPatch.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(')').toString());
        }
    }

    final void writeVarInt(byte param0, int param1) {
        if ((-128 & param1) != 0) {
          if ((param1 & -16384) != 0) {
            if (0 != (-2097152 & param1)) {
              if ((-268435456 & param1) != 0) {
                this.writeByte(-115, 128 | param1 >>> 28);
              }
              this.writeByte(38, 128 | param1 >>> 21);
            }
            this.writeByte(-128, param1 >>> 14 | 128);
          }
          this.writeByte(param0 - 83, 128 | param1 >>> 7);
        }
        this.writeByte(param0 + 97, 127 & param1);
        if (param0 != -25) {
          field_h = (EmailValidationError) null;
        }
    }

    final void padZerosTo(byte param0, int param1) {
        int fieldTemp$0 = 0;
        int var4;
        var4 = SolKnight.field_L ? 1 : 0;
        if (param0 != -65) {
          field_j = 4;
        }
        while (param1 > this.position) {
          fieldTemp$0 = this.position;
          this.position = this.position + 1;
          this.payload[fieldTemp$0] = (byte) 0;
        }
    }

    final int readSignedSmart(int param0) {
        int var2 = 101 / ((-54 - param0) / 41);
        int var3 = 255 & this.payload[this.position];
        if (128 <= var3) {
          return this.readUnsignedShort(91) - 49152;
        }
        return -64 + this.readUnsignedByte(255);
    }

    final void writeBytes(int param0, int param1, byte[] param2, int param3) {
        int var5_int = 0;
        int fieldTemp$0 = 0;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var5 = null;
        int var6 = 0;
        var6 = SolKnight.field_L ? 1 : 0;
        try {
          if (param0 != 8) {
            field_h = (EmailValidationError) null;
          }
          for (var5_int = param3; var5_int < param3 + param1; var5_int++) {
            fieldTemp$0 = this.position;
            this.position = this.position + 1;
            this.payload[fieldTemp$0] = param2[var5_int];
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_9_0 = var5;
          stackIn_9_1 = new StringBuilder().append("gb.NA(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw MusicPatch.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param3).append(')').toString());
        }
    }

    final int readUnsignedByte(int obfuscationGuard) {
        if (obfuscationGuard != 255) {
          this.writeVarInt((byte) 56, -16);
        }
        int fieldTemp$0 = this.position;
        this.position = this.position + 1;
        return 255 & this.payload[fieldTemp$0];
    }

    final boolean verifyCrc32(int param0) {
        this.position = this.position - param0;
        int var2 = WidgetContainer.computeCrc32(-27129, this.payload, this.position, 0);
        int var3 = this.readInt(true);
        if (var3 == var2) {
          return true;
        }
        return false;
    }

    final byte readByte(byte obfuscationGuard) {
        if (obfuscationGuard != -14) {
          return (byte) -103;
        }
        int fieldTemp$0 = this.position;
        this.position = this.position + 1;
        return this.payload[fieldTemp$0];
    }

    final String readNullableString(int param0) {
        if (param0 <= 73) {
          field_j = -112;
        }
        if (0 == this.payload[this.position]) {
          this.position = this.position + 1;
          return null;
        }
        return this.readString(72);
    }

    final void writeShort(boolean param0, int param1) {
        int fieldTemp$0 = this.position;
        this.position = this.position + 1;
        this.payload[fieldTemp$0] = (byte)(param1 >> 8);
        if (!param0) {
          return;
        }
        int fieldTemp$1 = this.position;
        this.position = this.position + 1;
        this.payload[fieldTemp$1] = (byte)param1;
    }

    final String readPrefixedString(boolean param0) {
        int fieldTemp$1 = 0;
        int var2;
        int var3;
        int var4;
        int fieldTemp$0 = this.position;
        this.position = this.position + 1;
        var2 = this.payload[fieldTemp$0];
        if (0 != var2) {
          throw new IllegalStateException("");
        }
        var3 = this.position;
        do {
          fieldTemp$1 = this.position;
          this.position = this.position + 1;
        } while (this.payload[fieldTemp$1] != 0);
        if (param0) {
          return (String) null;
        }
        var4 = this.position - (var3 + 1);
        if (var4 == 0) {
          return "";
        }
        return MenuScreensAndTextLoading.decodeCp1252String(this.payload, var3, var4, 160);
    }

    final int readVarInt(byte param0) {
        int fieldTemp$1 = 0;
        int var2;
        int var3;
        int var4;
        var4 = SolKnight.field_L ? 1 : 0;
        int fieldTemp$0 = this.position;
        this.position = this.position + 1;
        var2 = this.payload[fieldTemp$0];
        if (param0 != 120) {
          return -115;
        }
        var3 = 0;
        while (var2 < 0) {
          var3 = (var2 & 127 | var3) << 7;
          fieldTemp$1 = this.position;
          this.position = this.position + 1;
          var2 = this.payload[fieldTemp$1];
        }
        return var3 | var2;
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
        var10 = SolKnight.field_L ? 1 : 0;
        try {
          var3_int = this.position / 8;
          this.position = 0;
          var4 = 0;
          while (true) {
            if (var4 >= var3_int) {
              if (param0 <= 21) {
                field_h = (EmailValidationError) null;
              }
              return;
            }
            var5 = this.readInt(true);
            var6 = this.readInt(true);
            var7 = 0;
            var8 = -1640531527;
            var9 = 32;
            while (true) {
              incrementValue$0 = var9;
              var9--;
              if (incrementValue$0 > 0) {
                var5 = var5 + (var6 + (var6 >>> 5 ^ var6 << 4) ^ var7 + param1[var7 & 3]);
                var7 = var7 + var8;
                var6 = var6 + (var5 + (var5 >>> 5 ^ var5 << 4) ^ param1[(var7 & 6297) >>> 11] + var7);
                continue;
              }
              break;
            }
            this.position = this.position - 8;
            this.writeInt(var5, false);
            this.writeInt(var6, false);
            var4++;
          }
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_12_0 = var3;
          stackIn_12_1 = new StringBuilder().append("gb.VA(").append(param0).append(',');
          if (param1 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw MusicPatch.wrapClientException((Throwable) ((Object) stackIn_12_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(')').toString());
        }
    }

    final static void switchMenuScreen(boolean param0, int param1, int param2) {
        NameSuggestionsPanel.field_H = 0;
        MenuPainterAndFontLoadingState.field_f = param1;
        if (param2 >= -126) {
          field_h = (EmailValidationError) null;
        }
        if (MenuPainterAndFontLoadingState.field_f >= 0) {
          MenuScreensAndTextLoading.screens[MenuPainterAndFontLoadingState.field_f].initializeMenuLayout(param0, 3367);
        }
    }

    final void writePrefixedString(int param0, String param1) {
        int fieldTemp$0 = 0;
        CharSequence var4 = null;
        int fieldTemp$1 = 0;
        int var3_int = param1.indexOf('\0');
        if (var3_int >= 0) {
          throw new IllegalArgumentException("");
        }
        if (param0 != -1955895016) {
          return;
        }
        try {
          fieldTemp$0 = this.position;
          this.position = this.position + 1;
          this.payload[fieldTemp$0] = (byte) 0;
          var4 = (CharSequence) ((Object) param1);
          this.position = this.position + LocalizedGameTextLoader.encodeCp1252(this.position, var4, param1.length(), 352, this.payload, 0);
          fieldTemp$1 = this.position;
          this.position = this.position + 1;
          this.payload[fieldTemp$1] = (byte) 0;
        } catch (RuntimeException runtimeException) {
          throw MusicPatch.wrapClientException((Throwable) ((Object) runtimeException), "gb.CB(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final static boolean isAsciiLetterOrDigit(char param0, int param1) {
        boolean stackIn_13_0 = false;
        if (param1 <= 119) {
          return false;
        }
        stackIn_13_0 = ((!(param0 < 48) &&
          !(param0 > 57)) ||
          (!(65 > param0) &&
          !(param0 > 90)) ||
          (!(param0 < 97) &&
          !(param0 > 122)));
        return stackIn_13_0;
    }

    final void writeLong(long param0, byte param1) {
        int fieldTemp$0 = this.position;
        this.position = this.position + 1;
        this.payload[fieldTemp$0] = (byte)(int)(param0 >> 56);
        int fieldTemp$1 = this.position;
        this.position = this.position + 1;
        this.payload[fieldTemp$1] = (byte)(int)(param0 >> 48);
        int fieldTemp$2 = this.position;
        this.position = this.position + 1;
        this.payload[fieldTemp$2] = (byte)(int)(param0 >> 40);
        int fieldTemp$3 = this.position;
        this.position = this.position + 1;
        this.payload[fieldTemp$3] = (byte)(int)(param0 >> 32);
        int fieldTemp$4 = this.position;
        this.position = this.position + 1;
        this.payload[fieldTemp$4] = (byte)(int)(param0 >> 24);
        if (param1 <= 16) {
          PacketBuffer.isAsciiLetterOrDigit('$', -122);
        }
        int fieldTemp$5 = this.position;
        this.position = this.position + 1;
        this.payload[fieldTemp$5] = (byte)(int)(param0 >> 16);
        int fieldTemp$6 = this.position;
        this.position = this.position + 1;
        this.payload[fieldTemp$6] = (byte)(int)(param0 >> 8);
        int fieldTemp$7 = this.position;
        this.position = this.position + 1;
        this.payload[fieldTemp$7] = (byte)(int)param0;
    }

    final int readUnsignedMedium(boolean obfuscationGuard) {
        this.position = this.position + 3;
        if (obfuscationGuard) {
          return -116;
        }
        return ((255 & this.payload[this.position - 3]) << 16) + (((this.payload[this.position - 2] & 255) << 8) + (this.payload[this.position - 1] & 255));
    }

    final void writeLong40(long param0, int param1) {
        int fieldTemp$0 = this.position;
        this.position = this.position + 1;
        this.payload[fieldTemp$0] = (byte)(int)(param0 >> 32);
        int fieldTemp$1 = this.position;
        this.position = this.position + 1;
        this.payload[fieldTemp$1] = (byte)(int)(param0 >> 24);
        int fieldTemp$2 = this.position;
        this.position = this.position + 1;
        this.payload[fieldTemp$2] = (byte)(int)(param0 >> 16);
        int fieldTemp$3 = this.position;
        this.position = this.position + 1;
        this.payload[fieldTemp$3] = (byte)(int)(param0 >> 8);
        int fieldTemp$4 = this.position;
        this.position = this.position + 1;
        this.payload[fieldTemp$4] = (byte)(int)param0;
        if (param1 != 25576) {
          this.verifyCrc32(-66);
        }
    }

    final void writeSignedSmart(int param0, byte param1) {
        if (param1 < 64) {
          field_j = -15;
        }
        if (param0 < 64 &&
          param0 >= -64) {
          this.writeByte(-116, param0 + 64);
          return;
        }
        if (16384 > param0 &&
          param0 >= -16384) {
          this.writeShort(true, param0 + 49152);
          return;
        }
        throw new IllegalArgumentException();
    }

    final String readString(int obfuscationGuard) {
        int fieldTemp$0 = 0;
        int var2;
        int var3;
        if (obfuscationGuard < 8) {
          this.writeLong40(80L, 109);
        }
        var2 = this.position;
        do {
          fieldTemp$0 = this.position;
          this.position = this.position + 1;
        } while (this.payload[fieldTemp$0] != 0);
        var3 = this.position - var2 - 1;
        if (0 != var3) {
          return MenuScreensAndTextLoading.decodeCp1252String(this.payload, var2, var3, 160);
        }
        return "";
    }

    final void writeInt(int param0, boolean param1) {
        int fieldTemp$0 = this.position;
        this.position = this.position + 1;
        this.payload[fieldTemp$0] = (byte)(param0 >> 24);
        int fieldTemp$1 = this.position;
        this.position = this.position + 1;
        this.payload[fieldTemp$1] = (byte)(param0 >> 16);
        int fieldTemp$2 = this.position;
        this.position = this.position + 1;
        this.payload[fieldTemp$2] = (byte)(param0 >> 8);
        int fieldTemp$3 = this.position;
        this.position = this.position + 1;
        this.payload[fieldTemp$3] = (byte)param0;
        if (param1) {
          this.position = 84;
        }
    }

    final void writeString(String param0, int param1) {
        int var3_int = 0;
        CharSequence var4 = null;
        int fieldTemp$0 = 0;
        try {
          var3_int = param0.indexOf('\0');
          if (var3_int >= 0) {
            throw new IllegalArgumentException("");
          }
          var4 = (CharSequence) ((Object) param0);
          this.position = this.position + LocalizedGameTextLoader.encodeCp1252(this.position, var4, param0.length(), 352, this.payload, param1);
          fieldTemp$0 = this.position;
          this.position = this.position + 1;
          this.payload[fieldTemp$0] = (byte) 0;
        } catch (RuntimeException runtimeException) {
          throw MusicPatch.wrapClientException((Throwable) ((Object) runtimeException), "gb.AB(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final void backpatchByteLength(int param0, int param1) {
        this.payload[-param1 + (this.position - param0)] = (byte)param1;
    }

    final void applyRsa(java.math.BigInteger param0, int param1, java.math.BigInteger param2) {
        int var4_int = 0;
        byte[] var5 = null;
        java.math.BigInteger var6 = null;
        java.math.BigInteger var7 = null;
        byte[] var8 = null;
        try {
          var4_int = this.position;
          this.position = 0;
          var5 = new byte[var4_int];
          if (param1 != 59769888) {
            this.writeShort(false, 58);
          }
          this.readBytes(var4_int, 0, -111, var5);
          var6 = new java.math.BigInteger(var5);
          var7 = var6.modPow(param2, param0);
          var8 = var7.toByteArray();
          this.position = 0;
          this.writeShort(true, var8.length);
          this.writeBytes(8, var8.length, var8, 0);
        } catch (RuntimeException runtimeException) {
          throw MusicPatch.wrapClientException((Throwable) ((Object) runtimeException), "gb.BA(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    final void backpatchShortLength(int param0, boolean param1) {
        this.payload[-param0 + (this.position - 2)] = (byte)(param0 >> 8);
        this.payload[this.position + (-param0 - 1)] = (byte)param0;
        if (!param1) {
          String var4 = (String) null;
          this.writeString((String) null, -30);
        }
    }

    public static void clearBufferStatics(int param0) {
        field_k = null;
        if (param0 != -11) {
          PacketBuffer.switchMenuScreen(false, -86, 67);
        }
        field_h = null;
        field_i = null;
    }

    final int readUnsignedShort(int obfuscationGuard) {
        this.position = this.position + 2;
        int var2 = -76 / ((-63 - obfuscationGuard) / 36);
        return (255 & this.payload[-1 + this.position]) + ((255 & this.payload[-2 + this.position]) << 8);
    }

    final void decryptXteaRange(int[] param0, int param1, int param2, int param3) {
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
        var13 = SolKnight.field_L ? 1 : 0;
        try {
          var5_int = this.position;
          this.position = param1;
          var6 = (-param1 + param3) / 8;
          if (param2 != 5838) {
            return;
          }
          var7 = 0;
          while (true) {
            if (var7 >= var6) {
              this.position = var5_int;
              return;
            }
            var8 = this.readInt(true);
            var9 = this.readInt(true);
            var10 = -957401312;
            var11 = -1640531527;
            var12 = 32;
            while (true) {
              incrementValue$0 = var12;
              var12--;
              if (incrementValue$0 > 0) {
                var9 = var9 - ((var8 >>> 5 ^ var8 << 4) + var8 ^ var10 + param0[(6680 & var10) >>> 11]);
                var10 = var10 - var11;
                var8 = var8 - (param0[3 & var10] + var10 ^ var9 + (var9 << 4 ^ var9 >>> 5));
                continue;
              }
              break;
            }
            this.position = this.position - 8;
            this.writeInt(var8, false);
            this.writeInt(var9, false);
            var7++;
          }
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_13_0 = var5;
          stackIn_13_1 = new StringBuilder().append("gb.TA(");
          if (param0 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw MusicPatch.wrapClientException((Throwable) ((Object) stackIn_13_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    final void backpatchIntLength(byte param0, int param1) {
        if (param0 > -10) {
          this.backpatchIntLength((byte) -13, 19);
        }
        this.payload[this.position + (-param1 - 4)] = (byte)(param1 >> 24);
        this.payload[-3 + (-param1 + this.position)] = (byte)(param1 >> 16);
        this.payload[-2 - param1 + this.position] = (byte)(param1 >> 8);
        this.payload[-param1 + this.position - 1] = (byte)param1;
    }

    final int appendCrc32(boolean param0, int param1) {
        if (!param0) {
          this.position = -7;
        }
        int var3 = WidgetContainer.computeCrc32(-27129, this.payload, this.position, param1);
        this.writeInt(var3, false);
        return var3;
    }

    final void writeMedium(int param0, int param1) {
        if (param1 != 2132504424) {
          this.position = 1;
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

    PacketBuffer(int capacity) {
        this.position = 0;
        this.payload = ByteArrayPoolSupport.acquireByteArray(capacity, -1);
    }

    PacketBuffer(byte[] payload) {
        try {
          this.position = 0;
          this.payload = payload;
        } catch (RuntimeException runtimeException) {
          throw MusicPatch.wrapClientException((Throwable) ((Object) runtimeException), "gb.<init>(" + (payload != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_h = new EmailValidationError();
        field_j = 0;
    }
}
