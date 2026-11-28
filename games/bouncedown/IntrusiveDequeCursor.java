/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class IntrusiveDequeCursor {
    private IntrusiveDeque field_d;
    static int field_b;
    static boolean field_f;
    private IntrusiveNode field_a;
    static String field_c;
    static ResourceArchive field_e;

    final IntrusiveNode nextBackward(byte param0) {
        IntrusiveNode var2 = null;
        IntrusiveNode var2Lifetime1;
        if (param0 != 33) {
          this.field_d = (IntrusiveDeque) null;
          var2 = this.field_a;
          if (var2 != this.field_d.sentinel) {
            this.field_a = var2.field_f;
            return var2;
          }
          this.field_a = null;
          return null;
        }
        var2Lifetime1 = this.field_a;
        if (var2Lifetime1 != this.field_d.sentinel) {
          this.field_a = var2Lifetime1.field_f;
          return var2Lifetime1;
        }
        this.field_a = null;
        return null;
    }

    final IntrusiveNode beginForward(int param0) {
        IntrusiveNode var2 = null;
        IntrusiveNode var2Lifetime1;
        if (param0 != 22092) {
          this.field_d = (IntrusiveDeque) null;
          var2 = this.field_d.sentinel.field_c;
          if (this.field_d.sentinel == var2) {
            this.field_a = null;
            return null;
          }
          this.field_a = var2.field_c;
          return var2;
        }
        var2Lifetime1 = this.field_d.sentinel.field_c;
        if (this.field_d.sentinel == var2Lifetime1) {
          this.field_a = null;
          return null;
        }
        this.field_a = var2Lifetime1.field_c;
        return var2Lifetime1;
    }

    final IntrusiveNode beginForward(IntrusiveNode param0, int param1) {
        IntrusiveNode var3 = null;
        RuntimeException var3_ref = null;
        int var4 = 0;
        Object stackIn_6_0 = null;
        IntrusiveNode stackIn_8_0 = null;
        RuntimeException stackIn_11_0 = null;
        StringBuilder stackIn_11_1 = null;
        String stackIn_12_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != null) {
            var3 = param0;
          } else {
            var3 = this.field_d.sentinel.field_c;
          }
          if (var3 == this.field_d.sentinel) {
            this.field_a = null;
            stackIn_6_0 = null;
            return (IntrusiveNode) (stackIn_6_0);
          }
          this.field_a = var3.field_c;
          var4 = -84 % ((3 - param1) / 63);
          stackIn_8_0 = var3;
          return stackIn_8_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_11_0 = var3_ref;
          stackIn_11_1 = new StringBuilder().append("ea.E(");
          if (param0 == null) {
            stackIn_12_2 = "null";
          } else {
            stackIn_12_2 = "{...}";
          }
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) stackIn_11_0), ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(',').append(param1).append(')').toString());
        }
    }

    final IntrusiveNode beginBackward(int param0) {
        if (param0 != 50) {
          return (IntrusiveNode) null;
        }
        IntrusiveNode var2 = this.field_d.sentinel.field_f;
        if (var2 == this.field_d.sentinel) {
          this.field_a = null;
          return null;
        }
        this.field_a = var2.field_f;
        return var2;
    }

    final static void writeNumberedGameServiceRequest(int param0, int param1) {
        CipherPacketBuffer var2 = ReflectionCheck.field_p;
        var2.writeCipheredByte(true, param1);
        var2.writeByte(1, (byte) 65);
        var2.writeByte(param0, (byte) 71);
    }

    final IntrusiveNode nextForward(int param0) {
        IntrusiveNode var2 = this.field_a;
        if (param0 >= -82) {
          field_c = (String) null;
          if (this.field_d.sentinel == var2) {
            this.field_a = null;
            return null;
          }
          this.field_a = var2.field_c;
          return var2;
        }
        if (this.field_d.sentinel == var2) {
          this.field_a = null;
          return null;
        }
        this.field_a = var2.field_c;
        return var2;
    }

    public static void clearStaticReferences(int param0) {
        field_e = null;
        field_c = null;
        if (param0 != 17695) {
          byte[] var2 = (byte[]) null;
          IntrusiveDequeCursor.createBitmapFontFromDecodedGlyphs((byte[]) null, (byte) -62);
        }
    }

    final IntrusiveNode beginBackward(IntrusiveNode param0, int param1) {
        IntrusiveNode var3 = null;
        RuntimeException var3_ref = null;
        int var4 = 0;
        Object stackIn_5_0 = null;
        IntrusiveNode stackIn_7_0 = null;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != null) {
            var3 = param0;
          } else {
            var3 = this.field_d.sentinel.field_f;
          }
          if (this.field_d.sentinel == var3) {
            this.field_a = null;
            stackIn_5_0 = null;
            return (IntrusiveNode) (stackIn_5_0);
          }
          this.field_a = var3.field_f;
          var4 = -55 % ((59 - param1) / 37);
          stackIn_7_0 = var3;
          return stackIn_7_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_10_0 = var3_ref;
          stackIn_10_1 = new StringBuilder().append("ea.B(");
          if (param0 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',').append(param1).append(')').toString());
        }
    }

    final static void resetArchiveConnectionErrors(int param0) {
        SocketArchiveNetworkClient.field_p.field_l = 0;
        SocketArchiveNetworkClient.field_p.field_d = param0;
    }

    final static BinaryBitmapFont createBitmapFontFromDecodedGlyphs(byte[] param0, byte param1) {
        BinaryBitmapFont var2 = null;
        RuntimeException var2_ref = null;
        Object stackIn_2_0 = null;
        BinaryBitmapFont stackIn_6_0 = null;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 == null) {
            stackIn_2_0 = null;
            return (BinaryBitmapFont) (stackIn_2_0);
          }
          var2 = new BinaryBitmapFont(param0, ConfirmedEmailAvailabilityValidator.field_n, HuffmanDecoder.field_c, InheritableRenderProperties.field_V, NameCheckRequest.field_i, LoginMethodPreference.field_c);
          FlatCheckboxStyle.clearDecodedSpriteSheet((byte) 122);
          if (param1 < 47) {
            field_b = 93;
          }
          stackIn_6_0 = var2;
          return stackIn_6_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          stackIn_9_0 = var2_ref;
          stackIn_9_1 = new StringBuilder().append("ea.D(");
          if (param0 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param1).append(')').toString());
        }
    }

    IntrusiveDequeCursor(IntrusiveDeque param0) {
        try {
          this.field_d = param0;
        } catch (RuntimeException runtimeException) {
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) runtimeException), "ea.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_b = 50;
        field_f = false;
    }
}
