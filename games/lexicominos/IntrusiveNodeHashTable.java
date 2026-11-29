/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class IntrusiveNodeHashTable {
    private IntrusiveNode[] field_f;
    private IntrusiveNode field_b;
    static RgbSprite[] field_a;
    private int field_c;
    private int field_d;
    private IntrusiveNode field_e;

    final static void startLoopingSoundEffect(int param0, boolean param1) {
        PcmSampleStream var2;
        PcmSampleStream stackIn_4_0 = null;
        boolean stackIn_5_1 = false;
        var2 = BitPacketBuffer.field_o[param0];
        if (!param1) {
          return;
        }
        stackIn_4_0 = var2;
        stackIn_5_1 = (param1) ? false : true;
        if (((PcmSampleStream) (Object) stackIn_4_0).isLinked(stackIn_5_1)) {
          return;
        }
        var2.setLoopCount(-1);
        var2.setSamplePosition(0);
        if (FullscreenNoticeType.field_e < 0) {
          var2.setScaledVolume(0);
        } else {
          var2.setScaledVolume(FullscreenNoticeType.field_e * 128 / 256);
        }
        MusicPatch.field_j.addChildStream(var2);
    }

    final IntrusiveNode findByKey(long param0, byte param1) {
        IntrusiveNode var4;
        IntrusiveNode var5;
        int var6;
        IntrusiveNode var4Lifetime1;
        IntrusiveNode var5Lifetime1;
        var6 = Lexicominos.field_L ? 1 : 0;
        if (param1 > 82) {
          var4 = this.field_f[(int)((long)(this.field_d - 1) & param0)];
          this.field_e = var4.next;
          while (true) {
            if (this.field_e == var4) {
              this.field_e = null;
              return null;
            }
            if (this.field_e.key != param0) {
              this.field_e = this.field_e.next;
              continue;
            }
            break;
          }
          var5 = this.field_e;
          this.field_e = this.field_e.next;
          return var5;
        }
        field_a = (RgbSprite[]) null;
        var4Lifetime1 = this.field_f[(int)((long)(this.field_d - 1) & param0)];
        this.field_e = var4Lifetime1.next;
        while (true) {
          if (this.field_e == var4Lifetime1) {
            this.field_e = null;
            return null;
          }
          if (this.field_e.key != param0) {
            this.field_e = this.field_e.next;
            continue;
          }
          break;
        }
        var5Lifetime1 = this.field_e;
        this.field_e = this.field_e.next;
        return var5Lifetime1;
    }

    final IntrusiveNode next(byte param0) {
        int fieldTemp$1 = 0;
        int fieldTemp$0 = 0;
        int var3;
        IntrusiveNode var4;
        IntrusiveNode var8;
        IntrusiveNode var11;
        var3 = Lexicominos.field_L ? 1 : 0;
        if (this.field_c <= 0) {
          do {
            if (this.field_d <= this.field_c) {
              if (param0 == -91) {
                return null;
              }
              IntrusiveNodeHashTable.clearStaticReferences(true);
              return null;
            }
            fieldTemp$1 = this.field_c;
            this.field_c = this.field_c + 1;
            var4 = this.field_f[fieldTemp$1].next;
          } while (this.field_f[this.field_c - 1] == var4);
          this.field_b = var4.next;
          return var4;
        }
        if (this.field_f[this.field_c - 1] != this.field_b) {
          var11 = this.field_b;
          this.field_b = var11.next;
          return var11;
        }
        do {
          if (this.field_d <= this.field_c) {
            if (param0 == -91) {
              return null;
            }
            IntrusiveNodeHashTable.clearStaticReferences(true);
            return null;
          }
          fieldTemp$0 = this.field_c;
          this.field_c = this.field_c + 1;
          var8 = this.field_f[fieldTemp$0].next;
        } while (this.field_f[this.field_c - 1] == var8);
        this.field_b = var8.next;
        return var8;
    }

    public static void clearStaticReferences(boolean param0) {
        if (!param0) {
          field_a = (RgbSprite[]) null;
          field_a = null;
          return;
        }
        field_a = null;
    }

    final static int hashCp1252Text(int param0, CharSequence param1) {
        int var4 = 0;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int var5 = 0;
        int stackIn_7_0 = 0;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        var5 = Lexicominos.field_L ? 1 : 0;
        try {
          var2_int = param1.length();
          var3 = 0;
          if (param0 != 1048576) {
            field_a = (RgbSprite[]) null;
          }
          for (var4 = 0; var2_int > var4; var4++) {
            var3 = -var3 + (var3 << 5) + Cp1252Encoder.encodeCp1252Character(true, param1.charAt(var4));
          }
          stackIn_7_0 = var3;
          return stackIn_7_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_10_0 = var2;
          stackIn_10_1 = new StringBuilder().append("na.D(").append(param0).append(',');
          if (param1 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(')').toString());
        }
    }

    final IntrusiveNode first(byte param0) {
        this.field_c = 0;
        if (param0 >= -85) {
          this.field_e = (IntrusiveNode) null;
          return this.next((byte) -91);
        }
        return this.next((byte) -91);
    }

    final void put(IntrusiveNode param0, byte param1, long param2) {
        IntrusiveNode var5 = null;
        try {
          if (null != param0.previous) {
            param0.unlink((byte) -122);
          }
          var5 = this.field_f[(int)((long)(-1 + this.field_d) & param2)];
          if (param1 >= -46) {
            field_a = (RgbSprite[]) null;
          }
          param0.previous = var5.previous;
          param0.next = var5;
          param0.previous.next = param0;
          param0.next.previous = param0;
          param0.key = param2;
        } catch (RuntimeException runtimeException) {
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) runtimeException), "na.E(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ')');
        }
    }

    final static void recordMaximumHeapMegabytes(byte param0) {
        try {
          int decompiledRegionSelector0 = 0;
          Throwable decompiledCaughtException = null;
          int var1_int = 0;
          Exception var1 = null;
          java.lang.reflect.Method var2 = null;
          Runtime var3 = null;
          Throwable var3_ref = null;
          Long var4 = null;
          Object[] var5 = null;
          try {
            var1_int = 103 % ((param0 - 25) / 40);
            var2 = Runtime.class.getMethod("maxMemory", new Class[]{});
            if (var2 != null) {
              try {
                var3 = Runtime.getRuntime();
                var5 = (Object[]) null;
                var4 = (Long) (var2.invoke((Object) (var3), (Object[]) null));
                AlphaWidgetContainer.field_C = (int)(var4.longValue() / 1048576L) + 1;
                decompiledRegionSelector0 = 0;
              } catch (java.lang.Throwable decompiledCaughtParameter0) {
                decompiledCaughtException = decompiledCaughtParameter0;
                var3_ref = decompiledCaughtException;
                decompiledRegionSelector0 = 1;
              }
              if (decompiledRegionSelector0 == 0) {
              }
            }
          } catch (java.lang.Exception decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            var1 = (Exception) (Object) decompiledCaughtException;
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    IntrusiveNodeHashTable(int param0) {
        int var2 = 0;
        IntrusiveNode dupTemp$1 = null;
        IntrusiveNode var3;
        this.field_c = 0;
        this.field_d = param0;
        this.field_f = new IntrusiveNode[param0];
        for (var2 = 0; var2 < param0; var2++) {
          dupTemp$1 = new IntrusiveNode();
          var3 = dupTemp$1;
          this.field_f[var2] = dupTemp$1;
          var3.next = var3;
          var3.previous = var3;
        }
    }

    final static void writeGameSubmission(byte param0, PendingGameSubmission param1, int param2) {
        int var4 = 0;
        BitPacketBuffer var5 = SpriteGeometry.field_q;
        var5.writeCipheredByte(param2, 0);
        if (param0 > -77) {
          return;
        }
        try {
          var5.position = var5.position + 1;
          var4 = var5.position;
          var5.writeByte(1, -1);
          var5.writeByte(param1.field_o, -1);
          var5.writeSignedSmart(108, param1.field_h);
          var5.writeInt(param1.field_i, -32287);
          var5.writeInt(param1.field_m, -32287);
          var5.writeInt(param1.field_n, -32287);
          var5.writeInt(param1.field_l, -32287);
          var5.appendCrc32(var4, (byte) 71);
          var5.backpatchByteLength(-var4 + var5.position, (byte) -124);
        } catch (RuntimeException runtimeException) {
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) runtimeException), "na.I(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ')');
        }
    }

    static {
        field_a = new RgbSprite[15];
    }
}
