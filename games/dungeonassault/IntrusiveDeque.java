/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class IntrusiveDeque {
    static int field_b;
    static int field_f;
    static Random field_d;
    IntrusiveNode sentinel;
    static String field_a;
    private IntrusiveNode iterationCursor;

    static int bitwiseXor(int param0, int param1) {
        return param0 ^ param1;
    }

    final IntrusiveNode removeLast(byte param0) {
        IntrusiveNode var2 = this.sentinel.previous;
        if (param0 != -124) {
          this.nextBackward(80);
          if (var2 != this.sentinel) {
            var2.unlink(false);
            return var2;
          }
          return null;
        }
        if (var2 != this.sentinel) {
          var2.unlink(false);
          return var2;
        }
        return null;
    }

    final void clear(int param0) {
        IntrusiveNode var2;
        int var3;
        IntrusiveNode var4;
        var3 = DungeonAssault.field_K;
        while (true) {
          var2 = this.sentinel.previous;
          if (var2 != this.sentinel) {
            var2.unlink(false);
            continue;
          }
          break;
        }
        if (param0 == -4) {
          this.iterationCursor = null;
          return;
        }
        var4 = (IntrusiveNode) null;
        this.addLast((IntrusiveNode) null, false);
        this.iterationCursor = null;
        return;
    }

    final IntrusiveNode nextForward(int param0) {
        IntrusiveNode var2 = this.iterationCursor;
        if (this.sentinel == var2) {
          this.iterationCursor = null;
          return null;
        }
        this.iterationCursor = var2.next;
        if (param0 == 20) {
          return var2;
        }
        IntrusiveNode var3 = (IntrusiveNode) null;
        this.addFirst((IntrusiveNode) null, false);
        return var2;
    }

    final static void selectInstructionPage(int param0, int param1) {
        RaidActionResult.field_e = param1;
        if (ProgressMessageDialog.field_Jb.field_b < 0) {
          if (param0 != 20631) {
            field_b = 78;
            return;
          }
          return;
        }
        if (MouseWheelInput.isInstructionOptionEnabled(ProgressMessageDialog.field_Jb.field_b, (byte) -124)) {
          if (param0 != 20631) {
            field_b = 78;
            return;
          }
          return;
        }
        ProgressMessageDialog.field_Jb.field_b = 1;
        if (param0 != 20631) {
          field_b = 78;
          return;
        }
    }

    final boolean isEmpty(byte param0) {
        if (param0 <= -55) {
          return this.sentinel.previous == this.sentinel ? true : false;
        }
        this.sentinel = (IntrusiveNode) null;
        return this.sentinel.previous == this.sentinel ? true : false;
    }

    final static void configureReverbStream(float param0, float param1, float param2, float param3, float param4, int param5, float param6) {
        if (null == GlowingOrbAnimation.field_h) {
          GlowingOrbAnimation.field_h = new ReverbPcmStream(IntrusiveNodeHashTable.field_j);
          AchievementIconEntry.field_n.setRootStream(GlowingOrbAnimation.field_h);
        }
        GlowingOrbAnimation.field_h.setReverbInputGain(param4);
        GlowingOrbAnimation.field_h.setCombFeedbackGain(param1);
        GlowingOrbAnimation.field_h.setDampingTimeMicros(param6);
        GlowingOrbAnimation.field_h.setWetGain(param3);
        GlowingOrbAnimation.field_h.setDryGain(param0);
        GlowingOrbAnimation.field_h.setStereoWidth(param2);
        if (param5 != 0) {
          field_b = 91;
          return;
        }
    }

    final static boolean hasCanvasFocus(int param0) {
        if (param0 != 20) {
          return false;
        }
        return null == RegistrationAgreementPane.field_R ? DungeonWidget.field_o : true;
    }

    public static void clearStaticReferences(int param0) {
        field_a = null;
        field_d = null;
        if (param0 == -4) {
          return;
        }
        IntrusiveDeque.clearStaticReferences(69);
    }

    final void addFirst(IntrusiveNode param0, boolean param1) {
        RuntimeException var3 = null;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0.next != null) {
            param0.unlink(param1);
          }
          param0.next = this.sentinel.next;
          param0.previous = this.sentinel;
          param0.next.previous = param0;
          param0.previous.next = param0;
          if (!param1) {
            return;
          }
          field_d = (Random) null;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_8_0 = var3;
          stackIn_8_1 = new StringBuilder().append("md.H(");
          if (param0 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param1).append(')').toString());
        }
    }

    final IntrusiveNode nextBackward(int param0) {
        IntrusiveNode var2 = null;
        IntrusiveNode var2Lifetime1;
        if (param0 != 4) {
          RgbSprite var3 = (RgbSprite) null;
          IntrusiveDeque.padSpriteToFourPixelAlignment(-3, (RgbSprite) null);
          var2 = this.iterationCursor;
          if (var2 == this.sentinel) {
            this.iterationCursor = null;
            return null;
          }
          this.iterationCursor = var2.previous;
          return var2;
        }
        var2Lifetime1 = this.iterationCursor;
        if (var2Lifetime1 == this.sentinel) {
          this.iterationCursor = null;
          return null;
        }
        this.iterationCursor = var2Lifetime1.previous;
        return var2Lifetime1;
    }

    final IntrusiveNode beginBackward(int param0) {
        IntrusiveNode var2 = null;
        IntrusiveNode var2Lifetime1;
        if (param0 != -24172) {
          field_d = (Random) null;
          var2 = this.sentinel.previous;
          if (var2 != this.sentinel) {
            this.iterationCursor = var2.previous;
            return var2;
          }
          this.iterationCursor = null;
          return null;
        }
        var2Lifetime1 = this.sentinel.previous;
        if (var2Lifetime1 != this.sentinel) {
          this.iterationCursor = var2Lifetime1.previous;
          return var2Lifetime1;
        }
        this.iterationCursor = null;
        return null;
    }

    final IntrusiveNode removeFirst(int param0) {
        IntrusiveNode var2 = this.sentinel.next;
        if (param0 != 0) {
          this.sentinel = (IntrusiveNode) null;
          if (this.sentinel != var2) {
            var2.unlink(false);
            return var2;
          }
          return null;
        }
        if (this.sentinel != var2) {
          var2.unlink(false);
          return var2;
        }
        return null;
    }

    final static void padSpriteToFourPixelAlignment(int param0, RgbSprite param1) {
        int var8 = 0;
        int incrementValue$0 = 0;
        int incrementValue$1 = 0;
        RuntimeException stackIn_14_0 = null;
        StringBuilder stackIn_14_1 = null;
        String stackIn_15_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int[] var4 = null;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var9 = 0;
        var9 = DungeonAssault.field_K;
        try {
          if ((3 & (param1.field_A | (param1.field_w | (param1.field_v | param1.field_y)))) == 0) {
            return;
          }
          var2_int = (3 & param1.field_w) + param1.field_y;
          var2_int = -(3 & var2_int) + 4 + var2_int;
          var3 = (param1.field_A & 3) + param1.field_v;
          var3 = var3 - ((3 & var3) - 4);
          var4 = new int[var3 * var2_int];
          var5 = 0;
          var6 = (3 & param1.field_w) + var2_int * (param1.field_A & 3);
          var7 = 0;
          if (param0 <= 42) {
            field_f = -7;
          }
          while (param1.field_v > var7) {
            for (var8 = 0; param1.field_y > var8; var8++) {
              incrementValue$0 = var6;
              var6++;
              incrementValue$1 = var5;
              var5++;
              var4[incrementValue$0] = param1.field_B[incrementValue$1];
            }
            var6 = var6 + (var2_int - param1.field_y);
            var7++;
          }
          param1.field_y = var2_int;
          param1.field_w = param1.field_w & -4;
          param1.field_v = var3;
          param1.field_A = param1.field_A & -4;
          param1.field_B = var4;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_14_0 = var2;
          stackIn_14_1 = new StringBuilder().append("md.O(").append(param0).append(',');
          if (param1 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_14_0), ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(')').toString());
        }
    }

    final void addLast(IntrusiveNode param0, boolean param1) {
        try {
          if (null != param0.next) {
            param0.unlink(false);
          }
          if (param1) {
            field_a = (String) null;
          }
          param0.next = this.sentinel;
          param0.previous = this.sentinel.previous;
          param0.next.previous = param0;
          param0.previous.next = param0;
        } catch (RuntimeException runtimeException) {
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) runtimeException), "md.L(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final IntrusiveNode beginForward(int param0) {
        IntrusiveNode var2 = null;
        IntrusiveNode var2Lifetime1;
        if (param0 != -14205) {
          field_a = (String) null;
          var2 = this.sentinel.next;
          if (var2 == this.sentinel) {
            this.iterationCursor = null;
            return null;
          }
          this.iterationCursor = var2.next;
          return var2;
        }
        var2Lifetime1 = this.sentinel.next;
        if (var2Lifetime1 == this.sentinel) {
          this.iterationCursor = null;
          return null;
        }
        this.iterationCursor = var2Lifetime1.next;
        return var2Lifetime1;
    }

    public IntrusiveDeque() {
        this.sentinel = new IntrusiveNode();
        this.sentinel.previous = this.sentinel;
        this.sentinel.next = this.sentinel;
    }

    static {
        field_b = 20;
        field_a = "FULL ACCESS";
        field_d = new Random(6L);
    }
}
