/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class DequeCursor {
    static String field_j;
    static IndexedSprite[] field_l;
    static String field_k;
    static int field_e;
    static RgbSprite field_b;
    static boolean field_i;
    static int field_a;
    static IndexedSprite field_h;
    private IntrusiveNode field_g;
    static IndexedSprite[] field_f;
    private IntrusiveDeque field_c;
    static String field_d;

    final IntrusiveNode nextForward(byte param0) {
        IntrusiveNode var2 = this.field_g;
        if (var2 == this.field_c.sentinel) {
          this.field_g = null;
          return null;
        }
        if (param0 >= -66) {
          ProgressQuery var3 = (ProgressQuery) null;
          DequeCursor.writeProgressQueryPacket(58, (ProgressQuery) null, -74);
        }
        this.field_g = var2.next;
        return var2;
    }

    final IntrusiveNode beginForwardAt(IntrusiveNode param0, byte param1) {
        IntrusiveNode var3 = null;
        RuntimeException var3_ref = null;
        Object stackIn_8_0 = null;
        IntrusiveNode stackIn_10_0 = null;
        RuntimeException stackIn_13_0 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 >= -67) {
            field_l = (IndexedSprite[]) null;
          }
          if (param0 != null) {
            var3 = param0;
          } else {
            var3 = this.field_c.sentinel.next;
          }
          if (this.field_c.sentinel == var3) {
            this.field_g = null;
            stackIn_8_0 = null;
            return (IntrusiveNode) (stackIn_8_0);
          }
          this.field_g = var3.next;
          stackIn_10_0 = var3;
          return stackIn_10_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_13_0 = var3_ref;
          stackIn_13_1 = new StringBuilder().append("rh.D(");
          if (param0 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) stackIn_13_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',').append(param1).append(')').toString());
        }
    }

    final static void writeProgressQueryPacket(int param0, ProgressQuery param1, int param2) {
        BitPacketBuffer var3 = null;
        try {
          var3 = WhirlpoolHasher.field_p;
          var3.writeCipheredByte(param2, -18392);
          var3.writeByte(param1.field_m, (byte) -113);
          if (param0 < 53) {
            field_e = 70;
          }
          var3.writeShort(param1.field_h, -17402);
        } catch (RuntimeException runtimeException) {
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) runtimeException), "rh.F(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ')');
        }
    }

    final IntrusiveNode beginBackwardAt(IntrusiveNode param0, int param1) {
        IntrusiveNode var3 = null;
        RuntimeException var3_ref = null;
        IntrusiveNode stackIn_2_0 = null;
        Object stackIn_8_0 = null;
        IntrusiveNode stackIn_10_0 = null;
        RuntimeException stackIn_13_0 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 != -2) {
            stackIn_2_0 = (IntrusiveNode) null;
            return stackIn_2_0;
          }
          if (param0 != null) {
            var3 = param0;
          } else {
            var3 = this.field_c.sentinel.previous;
          }
          if (var3 != this.field_c.sentinel) {
            this.field_g = var3.previous;
            stackIn_10_0 = var3;
            return stackIn_10_0;
          }
          this.field_g = null;
          stackIn_8_0 = null;
          return (IntrusiveNode) (stackIn_8_0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_13_0 = var3_ref;
          stackIn_13_1 = new StringBuilder().append("rh.I(");
          if (param0 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) stackIn_13_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',').append(param1).append(')').toString());
        }
    }

    final static String normalizeDisplayName(int param0, CharSequence param1) {
        int var7 = 0;
        StringBuilder discarded$0 = null;
        Object stackIn_3_0 = null;
        Object stackIn_16_0 = null;
        Object stackIn_26_0 = null;
        String stackIn_28_0 = null;
        RuntimeException stackIn_31_0 = null;
        StringBuilder stackIn_31_1 = null;
        String stackIn_32_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        StringBuilder var6 = null;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        var10 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        try {
          if (param1 == null) {
            stackIn_3_0 = null;
            return (String) (stackIn_3_0);
          }
          var2_int = 0;
          var3 = param1.length();
          while (var3 > var2_int) {
            if (AchievementSubmission.isAccountNameSeparator(param1.charAt(var2_int), 90)) {
              var2_int++;
              continue;
            }
            break;
          }
          var4 = 113 / ((60 - param0) / 54);
          while (var3 > var2_int) {
            if (AchievementSubmission.isAccountNameSeparator(param1.charAt(var3 - 1), 89)) {
              var3--;
              continue;
            }
            break;
          }
          var5 = -var2_int + var3;
          if (var5 < 1) {
            return null;
          }
          if (var5 > 12) {
            stackIn_16_0 = null;
            return (String) (stackIn_16_0);
          }
          var6 = new StringBuilder(var5);
          for (var7 = var2_int; var7 < var3; var7++) {
            var8 = param1.charAt(var7);
            if (ValidationIndicatorPainter.isAllowedDisplayNameCharacter((char) var8, (byte) 78)) {
              var9 = PendingReflectionCheck.normalizeAccountNameCharacter(249, (char) var8);
              if (var9 != 0) {
                discarded$0 = var6.append((char) var9);
              }
            }
          }
          if (var6.length() != 0) {
            stackIn_28_0 = var6.toString();
            return stackIn_28_0;
          }
          stackIn_26_0 = null;
          return (String) (stackIn_26_0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_31_0 = var2;
          stackIn_31_1 = new StringBuilder().append("rh.A(").append(param0).append(',');
          if (param1 == null) {
            stackIn_32_2 = "null";
          } else {
            stackIn_32_2 = "{...}";
          }
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) stackIn_31_0), ((StringBuilder) (Object) stackIn_31_1).append(stackIn_32_2).append(')').toString());
        }
    }

    final IntrusiveNode beginBackward(int param0) {
        IntrusiveNode var2 = this.field_c.sentinel.previous;
        if (this.field_c.sentinel == var2) {
          this.field_g = null;
          return null;
        }
        this.field_g = var2.previous;
        if (param0 > -71) {
          return (IntrusiveNode) null;
        }
        return var2;
    }

    DequeCursor(IntrusiveDeque param0) {
        try {
          this.field_c = param0;
        } catch (RuntimeException runtimeException) {
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) runtimeException), "rh.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    final IntrusiveNode beginForward(int param0) {
        IntrusiveNode var2 = this.field_c.sentinel.next;
        if (var2 == this.field_c.sentinel) {
          this.field_g = null;
          return null;
        }
        if (param0 != -1) {
          IntrusiveNode var3 = (IntrusiveNode) null;
          this.beginBackwardAt((IntrusiveNode) null, -101);
        }
        this.field_g = var2.next;
        return var2;
    }

    public static void clearStaticReferences(int param0) {
        field_l = null;
        field_f = null;
        field_k = null;
        field_d = null;
        field_h = null;
        field_b = null;
        if (param0 != -2) {
          DequeCursor.clearStaticReferences(-8);
        }
        field_j = null;
    }

    final IntrusiveNode nextBackward(byte param0) {
        IntrusiveNode var2 = this.field_g;
        if (var2 == this.field_c.sentinel) {
          this.field_g = null;
          return null;
        }
        if (param0 != 87) {
          field_k = (String) null;
        }
        this.field_g = var2.previous;
        return var2;
    }

    static {
        field_k = "Quit";
        field_b = null;
    }
}
