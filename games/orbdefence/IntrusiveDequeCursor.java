/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class IntrusiveDequeCursor {
    private IntrusiveDeque field_c;
    static String field_b;
    private IntrusiveNode field_a;

    final static boolean isFullscreenOrFixedDisplay(boolean param0) {
        if (param0) {
          IntrusiveDequeCursor.markAppletStarted(62);
          return null != PacketBuffer.field_k ? true : EmailFormatValidator.field_o;
        }
        return null != PacketBuffer.field_k ? true : EmailFormatValidator.field_o;
    }

    final static void markAppletStarted(int param0) {
        LockedLevelAndStartupSupport.setAppletStartupMarker(AsyncUrlDownload.getActiveApplet((byte) -120), (byte) 67);
        if (param0 != 16711935) {
          IntrusiveDequeCursor.markAppletStarted(83);
        }
    }

    final IntrusiveNode nextBackward(boolean param0) {
        IntrusiveNode var2 = this.field_a;
        if (this.field_c.sentinel == var2) {
          this.field_a = null;
          return null;
        }
        this.field_a = var2.field_e;
        if (param0) {
          return var2;
        }
        return (IntrusiveNode) null;
    }

    final IntrusiveNode beginForwardAt(IntrusiveNode param0, byte param1) {
        IntrusiveNode var3 = null;
        RuntimeException var3_ref = null;
        Object stackIn_5_0 = null;
        IntrusiveNode stackIn_8_0 = null;
        IntrusiveNode stackIn_10_0 = null;
        RuntimeException stackIn_13_0 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 == null) {
            var3 = this.field_c.sentinel.field_c;
          } else {
            var3 = param0;
          }
          if (this.field_c.sentinel == var3) {
            this.field_a = null;
            stackIn_5_0 = null;
            return (IntrusiveNode) (stackIn_5_0);
          }
          this.field_a = var3.field_c;
          if (param1 <= -114) {
            stackIn_10_0 = var3;
            return stackIn_10_0;
          }
          stackIn_8_0 = (IntrusiveNode) null;
          return stackIn_8_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_13_0 = var3_ref;
          stackIn_13_1 = new StringBuilder().append("km.J(");
          if (param0 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) stackIn_13_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',').append(param1).append(')').toString());
        }
    }

    final static void setSlideshowTiming(byte param0, int param1) {
        ChatMessage.field_b = 100 * param1 / 150;
        ChatMessage.field_o = 400 * param1 / 150;
        if (param0 <= -18) {
          ChatMessage.field_a = (param1 << 16) / 150;
          return;
        }
    }

    final IntrusiveNode nextForward(byte param0) {
        IntrusiveNode var2 = null;
        IntrusiveNode var2Lifetime1;
        if (param0 >= -69) {
          this.field_a = (IntrusiveNode) null;
          var2 = this.field_a;
          if (this.field_c.sentinel != var2) {
            this.field_a = var2.field_c;
            return var2;
          }
          this.field_a = null;
          return null;
        }
        var2Lifetime1 = this.field_a;
        if (this.field_c.sentinel != var2Lifetime1) {
          this.field_a = var2Lifetime1.field_c;
          return var2Lifetime1;
        }
        this.field_a = null;
        return null;
    }

    final static void drawHorizontalAlphaGradient(int param0, int param1, int param2, int param3, int param4, int param5, int param6) {
        int incrementValue$2 = 0;
        int var7_int = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var7 = null;
        var13 = OrbDefence.field_D ? 1 : 0;
        try {
          var7_int = param4 + SoftwareRasterizer.field_f * param3;
          var8 = param2 & 16711935;
          param2 = param2 & 65280;
          var9 = 0;
          if (param1 <= 53) {
            field_b = (String) null;
          }
          while (param6 > var9) {
            var10 = (1 + var9) * (-param5 + param0) / (1 + param6) + param5;
            var11 = SoftwareRasterizer.field_b[var7_int];
            var12 = 16711935 & var11;
            var11 = var11 & 65280;
            var12 = (var8 * var10 & -16711936) + ((256 - var10) * var12 & -16711936);
            var11 = (16711680 & var10 * param2) + (16711680 & (-var10 + 256) * var11);
            incrementValue$2 = var7_int;
            var7_int++;
            SoftwareRasterizer.field_b[incrementValue$2] = ArchiveNetworkClient.bitwiseOr(var12, var11) >>> 8;
            var9++;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7 = decompiledCaughtException;
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) var7), "km.B(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ',' + param6 + ')');
        }
    }

    final static void clearKeyboardInputReference(int param0) {
        Object var1 = null;
        Throwable var2 = null;
        Throwable decompiledCaughtException = null;
        if (null == DefenceGameView.field_q) {
          if (param0 < -39) {
            return;
          }
          field_b = (String) null;
          return;
        }
        var1 = DefenceGameView.field_q;
        synchronized (var1) {
          DefenceGameView.field_q = null;
        }
        if (param0 >= -39) {
          field_b = (String) null;
        }
    }

    final static void sleepIgnoringInterrupts(long param0, int param1) {
        try {
          try {
            Thread.sleep(param0);
          } catch (InterruptedException interruptedException) {
          }
          if (param1 != -25680) {
            IntrusiveDequeCursor.clearKeyboardInputReference(-100);
            return;
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final IntrusiveNode beginBackward(int param0) {
        IntrusiveNode var2 = this.field_c.sentinel.field_e;
        if (param0 != 27935) {
          this.field_c = (IntrusiveDeque) null;
          if (this.field_c.sentinel != var2) {
            this.field_a = var2.field_e;
            return var2;
          }
          this.field_a = null;
          return null;
        }
        if (this.field_c.sentinel != var2) {
          this.field_a = var2.field_e;
          return var2;
        }
        this.field_a = null;
        return null;
    }

    public static void clearDeclaredStaticReferences(int param0) {
        field_b = null;
        if (param0 <= 89) {
          IntrusiveDequeCursor.setSlideshowTiming((byte) 49, 77);
        }
    }

    final IntrusiveNode beginBackwardAt(IntrusiveNode param0, byte param1) {
        IntrusiveNode var3 = null;
        RuntimeException var3_ref = null;
        Object stackIn_8_0 = null;
        IntrusiveNode stackIn_10_0 = null;
        RuntimeException stackIn_13_0 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != null) {
            var3 = param0;
          } else {
            var3 = this.field_c.sentinel.field_e;
          }
          if (param1 != -1) {
            IntrusiveDequeCursor.isFullscreenOrFixedDisplay(true);
          }
          if (this.field_c.sentinel == var3) {
            this.field_a = null;
            stackIn_8_0 = null;
            return (IntrusiveNode) (stackIn_8_0);
          }
          this.field_a = var3.field_e;
          stackIn_10_0 = var3;
          return stackIn_10_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_13_0 = var3_ref;
          stackIn_13_1 = new StringBuilder().append("km.D(");
          if (param0 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) stackIn_13_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',').append(param1).append(')').toString());
        }
    }

    IntrusiveDequeCursor(IntrusiveDeque param0) {
        try {
          this.field_c = param0;
        } catch (RuntimeException runtimeException) {
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) runtimeException), "km.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    final IntrusiveNode beginForward(int param0) {
        IntrusiveNode var2 = this.field_c.sentinel.field_c;
        if (var2 == this.field_c.sentinel) {
          this.field_a = null;
          return null;
        }
        this.field_a = var2.field_c;
        if (param0 == -7651) {
          return var2;
        }
        field_b = (String) null;
        return var2;
    }

    static {
        field_b = "Invalid password.";
    }
}
