/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class IntrusiveNodeHashTable {
    private int field_h;
    private int field_a;
    static IntrusiveDeque field_d;
    private IntrusiveNode field_e;
    private IntrusiveNode[] field_c;
    static String field_b;
    private IntrusiveNode field_g;
    static RgbSprite[] field_f;

    public static void clearStaticReferences(int param0) {
        field_f = null;
        int var1 = -69 % ((61 - param0) / 48);
        field_d = null;
        field_b = null;
    }

    final void put(long param0, int param1, IntrusiveNode param2) {
        IntrusiveNode var5 = null;
        try {
          if (null != param2.field_f) {
            param2.unlink(2);
          }
          if (param1 < 18) {
            IntrusiveNode var6 = (IntrusiveNode) null;
            this.put(-59L, -124, (IntrusiveNode) null);
          }
          var5 = this.field_c[(int)(param0 & (long)(this.field_a - 1))];
          param2.field_f = var5.field_f;
          param2.field_c = var5;
          param2.field_f.field_c = param2;
          param2.field_d = param0;
          param2.field_c.field_f = param2;
        } catch (RuntimeException runtimeException) {
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) runtimeException), "uk.E(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    final IntrusiveNode next(int param0) {
        int fieldTemp$1 = 0;
        int fieldTemp$0 = 0;
        int var3;
        IntrusiveNode var4;
        IntrusiveNode var5;
        IntrusiveNode var6;
        IntrusiveNode var9;
        var3 = Bounce.field_N;
        if (param0 <= ~this.field_h) {
          do {
            if (this.field_a <= this.field_h) {
              return null;
            }
            fieldTemp$1 = this.field_h;
            this.field_h = this.field_h + 1;
            var4 = this.field_c[fieldTemp$1].field_c;
            var5 = var4;
          } while (var4 == this.field_c[this.field_h - 1]);
          this.field_e = var5.field_c;
          return var5;
        }
        if (this.field_e != this.field_c[-1 + this.field_h]) {
          var9 = this.field_e;
          this.field_e = var9.field_c;
          return var9;
        }
        do {
          if (this.field_a <= this.field_h) {
            return null;
          }
          fieldTemp$0 = this.field_h;
          this.field_h = this.field_h + 1;
          var4 = this.field_c[fieldTemp$0].field_c;
          var6 = var4;
        } while (var4 == this.field_c[this.field_h - 1]);
        this.field_e = var6.field_c;
        return var6;
    }

    final IntrusiveNode findByKey(int param0, long param1) {
        IntrusiveNode var5 = null;
        int var6 = Bounce.field_N;
        IntrusiveNode var4 = this.field_c[(int)(param1 & (long)(this.field_a - 1))];
        this.field_g = var4.field_c;
        while (this.field_g != var4) {
          if (~param1 == ~this.field_g.field_d) {
            var5 = this.field_g;
            this.field_g = this.field_g.field_c;
            return var5;
          }
          this.field_g = this.field_g.field_c;
        }
        this.field_g = null;
        if (param0 < 7) {
          IntrusiveNodeHashTable.clearStaticReferences(-8);
          return null;
        }
        return null;
    }

    final IntrusiveNode first(int param0) {
        this.field_h = param0;
        return this.next(-1);
    }

    final static EmailValidationError validateNumericAddressSuffix(int param0, String param1) {
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        NineSliceSprite var6 = null;
        Object stackIn_9_0 = null;
        EmailValidationError stackIn_14_0 = null;
        RuntimeException stackIn_17_0 = null;
        StringBuilder stackIn_17_1 = null;
        String stackIn_18_2 = null;
        RuntimeException decompiledCaughtException = null;
        var5 = Bounce.field_N;
        try {
          var2_int = param1.length();
          var3 = 0;
          while (true) {
            if (var2_int <= var3) {
              if (param0 != -58) {
                var6 = (NineSliceSprite) null;
                IntrusiveNodeHashTable.configureMenuBordersAndSpacing((NineSliceSprite) null, 104, 43, (NineSliceSprite) null, -71, (byte) 23);
              }
              stackIn_14_0 = ContentTransitionDialog.field_R;
              return stackIn_14_0;
            }
            var4 = param1.charAt(var3);
            if (var4 < 48) {
              return null;
            }
            if (var4 <= 57) {
              var3++;
              continue;
            }
            break;
          }
          stackIn_9_0 = null;
          return (EmailValidationError) (stackIn_9_0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_17_0 = var2;
          stackIn_17_1 = new StringBuilder().append("uk.D(").append(param0).append(',');
          if (param1 == null) {
            stackIn_18_2 = "null";
          } else {
            stackIn_18_2 = "{...}";
          }
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) stackIn_17_0), ((StringBuilder) (Object) stackIn_17_1).append(stackIn_18_2).append(')').toString());
        }
    }

    final static void configureMenuBordersAndSpacing(NineSliceSprite param0, int param1, int param2, NineSliceSprite param3, int param4, byte param5) {
        try {
          if (param5 != 82) {
            IntrusiveNodeHashTable.clearStaticReferences(1);
          }
          SoftwareMeshFaceRenderer.field_a = param2;
          KeyboardListenerBinding.field_a = param3;
          ConfirmedEmailAvailabilityValidator.field_m = param1;
          MarkerSliderWidget.field_F = param0;
          GameClient.field_z = param4;
        } catch (RuntimeException runtimeException) {
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) runtimeException), "uk.A(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + (param3 != null ? "{...}" : "null") + ',' + param4 + ',' + param5 + ')');
        }
    }

    IntrusiveNodeHashTable(int param0) {
        int var2 = 0;
        IntrusiveNode dupTemp$1 = null;
        IntrusiveNode var3;
        this.field_h = 0;
        this.field_a = param0;
        this.field_c = new IntrusiveNode[param0];
        for (var2 = 0; param0 > var2; var2++) {
          dupTemp$1 = new IntrusiveNode();
          var3 = dupTemp$1;
          this.field_c[var2] = dupTemp$1;
          var3.field_c = var3;
          var3.field_f = var3;
        }
    }

    static {
        field_d = new IntrusiveDeque();
        field_b = "Close";
    }
}
