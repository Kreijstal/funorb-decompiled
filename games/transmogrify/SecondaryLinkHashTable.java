/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class SecondaryLinkHashTable {
    private int field_b;
    private DualLinkNode[] field_c;
    static String field_d;
    private long field_a;
    private DualLinkNode field_e;

    final DualLinkNode findFirstByKey(long param0, byte param1) {
        DualLinkNode var4;
        int var5;
        DualLinkNode var6;
        int var7;
        var7 = Transmogrify.field_A ? 1 : 0;
        this.field_a = param0;
        var4 = this.field_c[(int)((long)(-1 + this.field_b) & param0)];
        var5 = -40 % ((74 - param1) / 47);
        this.field_e = var4.field_h;
        while (true) {
          if (this.field_e == var4) {
            this.field_e = null;
            return null;
          }
          if (this.field_e.field_j != param0) {
            this.field_e = this.field_e.field_h;
            continue;
          }
          break;
        }
        var6 = this.field_e;
        this.field_e = this.field_e.field_h;
        return var6;
    }

    public static void clearStaticReferences(byte param0) {
        if (param0 != 83) {
          SecondaryLinkHashTable.clearStaticReferences((byte) -101);
          field_d = null;
          return;
        }
        field_d = null;
    }

    final static void recordMaximumHeapMegabytes(byte param0) {
        try {
          Throwable decompiledCaughtException = null;
          java.lang.reflect.Method var1 = null;
          Exception var1_ref = null;
          Runtime var2 = null;
          Throwable var2_ref = null;
          Long var3 = null;
          Object[] var4 = null;
          try {
            var1 = Runtime.class.getMethod("maxMemory", new Class[]{});
            if (var1 != null) {
              try {
                var2 = Runtime.getRuntime();
                var4 = (Object[]) null;
                var3 = (Long) (var1.invoke((Object) (var2), (Object[]) null));
                ActionButtonRenderer.field_p = 1 + (int)(var3.longValue() / 1048576L);
              } catch (java.lang.Throwable decompiledCaughtParameter0) {
                decompiledCaughtException = decompiledCaughtParameter0;
                var2_ref = decompiledCaughtException;
              }
            }
            if (param0 != -124) {
              field_d = (String) null;
              return;
            }
          } catch (java.lang.Exception decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            var1_ref = (Exception) (Object) decompiledCaughtException;
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final DualLinkNode findNextByKey(int param0) {
        DualLinkNode var2;
        int var3_int;
        DualLinkNode var3;
        int var4;
        var4 = Transmogrify.field_A ? 1 : 0;
        if (null == this.field_e) {
          return null;
        }
        var2 = this.field_c[(int)((long)(-1 + this.field_b) & this.field_a)];
        while (true) {
          if (this.field_e == var2) {
            var3_int = -43 % ((param0 + 19) / 55);
            this.field_e = null;
            return null;
          }
          if (~this.field_e.field_j != ~this.field_a) {
            this.field_e = this.field_e.field_h;
            continue;
          }
          break;
        }
        var3 = this.field_e;
        this.field_e = this.field_e.field_h;
        return var3;
    }

    SecondaryLinkHashTable(int param0) {
        int var2 = 0;
        DualLinkNode dupTemp$0 = null;
        DualLinkNode var3 = null;
        this.field_c = new DualLinkNode[param0];
        this.field_b = param0;
        for (var2 = 0; param0 > var2; var2++) {
          dupTemp$0 = new DualLinkNode();
          var3 = dupTemp$0;
          this.field_c[var2] = dupTemp$0;
          var3.field_h = var3;
          var3.field_g = var3;
        }
    }

    final void put(int param0, long param1, DualLinkNode param2) {
        DualLinkNode var5 = null;
        try {
          if (null != param2.field_g) {
            param2.unlinkSecondary((byte) -59);
          }
          var5 = this.field_c[(int)((long)(this.field_b - 1) & param1)];
          param2.field_g = var5.field_g;
          param2.field_h = var5;
          param2.field_g.field_h = param2;
          param2.field_j = param1;
          if (param0 != 19200) {
            this.findNextByKey(117);
          }
          param2.field_h.field_g = param2;
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) runtimeException), "wb.B(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_d = "Creating a Jagex account is simple and free. Your account will remember your progress, highscores and achievements in every game. You can also use it to play some of our multiplayer games - and Jagex's other games!<br><br><col=2164A2>Please note - if you have a RuneScape account, you can click 'Go Back' and use your existing account to log in!</col>";
    }
}
