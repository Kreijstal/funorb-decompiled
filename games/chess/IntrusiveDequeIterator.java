/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class IntrusiveDequeIterator {
    static int field_f;
    private IntrusiveNode field_c;
    private IntrusiveDeque field_b;
    static String field_g;
    static LobbyWidget field_e;
    static String field_a;
    static boolean field_d;
    static String field_h;

    public static void clearStaticReferences(int param0) {
        int var1 = -79 / ((-15 - param0) / 45);
        field_a = null;
        field_g = null;
        field_h = null;
        field_e = null;
    }

    final IntrusiveNode beginBackwardAt(boolean param0, IntrusiveNode param1) {
        IntrusiveNode var3 = null;
        RuntimeException var3_ref = null;
        Object stackIn_6_0 = null;
        IntrusiveNode stackIn_10_0 = null;
        RuntimeException stackIn_13_0 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 != null) {
            var3 = param1;
          } else {
            var3 = this.field_b.sentinel.previous;
          }
          if (var3 == this.field_b.sentinel) {
            this.field_c = null;
            stackIn_6_0 = null;
            return (IntrusiveNode) (stackIn_6_0);
          }
          this.field_c = var3.previous;
          if (param0) {
            IntrusiveDequeIterator.clearStaticReferences(89);
          }
          stackIn_10_0 = var3;
          return stackIn_10_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_13_0 = var3_ref;
          stackIn_13_1 = new StringBuilder().append("qj.H(").append(param0).append(',');
          if (param1 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_13_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(')').toString());
        }
    }

    final IntrusiveNode beginForwardAt(IntrusiveNode param0, byte param1) {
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
          var4 = -115 % ((27 - param1) / 56);
          if (param0 == null) {
            var3 = this.field_b.sentinel.next;
          } else {
            var3 = param0;
          }
          if (var3 == this.field_b.sentinel) {
            this.field_c = null;
            stackIn_6_0 = null;
            return (IntrusiveNode) (stackIn_6_0);
          }
          this.field_c = var3.next;
          stackIn_8_0 = var3;
          return stackIn_8_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_11_0 = var3_ref;
          stackIn_11_1 = new StringBuilder().append("qj.B(");
          if (param0 == null) {
            stackIn_12_2 = "null";
          } else {
            stackIn_12_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_11_0), ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(',').append(param1).append(')').toString());
        }
    }

    final IntrusiveNode nextForward(byte param0) {
        IntrusiveNode var2 = this.field_c;
        if (var2 == this.field_b.sentinel) {
          this.field_c = null;
          return null;
        }
        if (param0 <= -52) {
          this.field_c = var2.next;
          return var2;
        }
        IntrusiveDequeIterator.clearStaticReferences(92);
        this.field_c = var2.next;
        return var2;
    }

    IntrusiveDequeIterator(IntrusiveDeque param0) {
        try {
          this.field_b = param0;
        } catch (RuntimeException runtimeException) {
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) runtimeException), "qj.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    final static RgbSprite[] loadSpriteFramesById(int param0, int param1, byte param2, ResourceArchive param3) {
        RuntimeException var4 = null;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param2 != 108) {
            field_e = (LobbyWidget) null;
          }
          if (EmailFormatValidator.decodeSpriteSheetFromArchive(param1, param0, param3, (byte) 83)) {
            return ChessMatchState.decodeRgbSpriteArray((byte) -109);
          }
          return null;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_8_0 = var4;
          stackIn_8_1 = new StringBuilder().append("qj.G(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(')').toString());
        }
    }

    final IntrusiveNode beginBackward(int param0) {
        IntrusiveNode var2 = this.field_b.sentinel.previous;
        if (param0 != -20229) {
          return (IntrusiveNode) null;
        }
        if (this.field_b.sentinel == var2) {
          this.field_c = null;
          return null;
        }
        this.field_c = var2.previous;
        return var2;
    }

    final IntrusiveNode nextBackward(int param0) {
        IntrusiveNode var2 = this.field_c;
        if (this.field_b.sentinel == var2) {
          this.field_c = null;
          return null;
        }
        if (param0 == 8922) {
          this.field_c = var2.previous;
          return var2;
        }
        return (IntrusiveNode) null;
    }

    final IntrusiveNode beginForward(byte param0) {
        IntrusiveNode var2 = this.field_b.sentinel.next;
        if (var2 != this.field_b.sentinel) {
          this.field_c = var2.next;
          int var3 = -4 / ((66 - param0) / 34);
          return var2;
        }
        this.field_c = null;
        return null;
    }

    static {
        field_f = 1;
        field_g = "Confirm Email:";
        field_a = "Invalid name";
        field_d = false;
        field_h = "Players";
    }
}
