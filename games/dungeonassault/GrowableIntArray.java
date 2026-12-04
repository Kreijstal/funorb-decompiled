/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class GrowableIntArray {
    static String field_h;
    private int field_b;
    static int[] field_e;
    private int[] field_f;
    private boolean field_a;
    static int field_d;
    private int field_g;
    static String field_c;

    private final int computeCapacity(int param0, int param1) {
        int var3;
        int var4;
        var4 = DungeonAssault.field_K;
        if (param1 != -13676) {
          this.removeAt(-126, 111);
        }
        var3 = this.field_f.length;
        while (var3 <= param0) {
          if (!this.field_a) {
            var3 = var3 + this.field_g;
            continue;
          }
          if (0 != var3) {
            var3 = var3 * this.field_g;
            continue;
          }
          var3 = 1;
        }
        return var3;
    }

    private final void set(int param0, int param1, int param2) {
        if (param1 != 0) {
          return;
        }
        if (this.field_b < param0) {
          this.field_b = param0;
        }
        if (this.field_f.length <= param0) {
          this.grow(-93, param0);
        }
        this.field_f[param0] = param2;
    }

    private final void grow(int param0, int param1) {
        int[] var5 = new int[this.computeCapacity(param1, -13676)];
        int[] var3 = var5;
        int var4 = -83 / ((param0 - 57) / 59);
        ArrayBlockSupport.copyIntRange(this.field_f, 0, var5, 0, this.field_f.length);
        this.field_f = var5;
    }

    final static SocketConnector createProxySocketConnector(int param0, byte param1, String param2) {
        int var3_int = 0;
        RuntimeException var3 = null;
        ProxySocketConnector var4 = null;
        ProxySocketConnector stackIn_1_0 = null;
        RuntimeException stackIn_4_0 = null;
        StringBuilder stackIn_4_1 = null;
        String stackIn_5_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var3_int = -123 % ((-9 - param1) / 37);
          var4 = new ProxySocketConnector();
          ((SocketConnector) ((Object) var4)).field_f = param0;
          ((SocketConnector) ((Object) var4)).field_a = param2;
          stackIn_1_0 = var4;
          return (SocketConnector) ((Object) stackIn_1_0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_4_0 = var3;
          stackIn_4_1 = new StringBuilder().append("bp.J(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_5_2 = "null";
          } else {
            stackIn_5_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_4_0), ((StringBuilder) (Object) stackIn_4_1).append(stackIn_5_2).append(')').toString());
        }
    }

    final static void drawClippedDarkeningMask(int param0, RgbSprite param1, int param2, byte param3) {
        RuntimeException stackIn_20_0 = null;
        StringBuilder stackIn_20_1 = null;
        String stackIn_21_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var4_int = 0;
        RuntimeException var4 = null;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var10Lifetime1;
        int var10Lifetime2;
        try {
          param2 = param2 + param1.field_w;
          param0 = param0 + param1.field_A;
          if (param3 != 99) {
            return;
          }
          var4_int = param2 + param0 * SoftwareRasterizer.field_i;
          var5 = 0;
          var6 = param1.field_v;
          var7 = param1.field_y;
          var8 = SoftwareRasterizer.field_i - var7;
          if (SoftwareRasterizer.field_f > param0) {
            var10 = -param0 + SoftwareRasterizer.field_f;
            var5 = var5 + var7 * var10;
            param0 = SoftwareRasterizer.field_f;
            var6 = var6 - var10;
            var4_int = var4_int + var10 * SoftwareRasterizer.field_i;
          }
          var9 = 0;
          if (var6 + param0 > SoftwareRasterizer.field_e) {
            var6 = var6 - (-SoftwareRasterizer.field_e + param0 + var6);
          }
          if (SoftwareRasterizer.field_j > param2) {
            var10Lifetime1 = SoftwareRasterizer.field_j - param2;
            var7 = var7 - var10Lifetime1;
            param2 = SoftwareRasterizer.field_j;
            var9 = var9 + var10Lifetime1;
            var8 = var8 + var10Lifetime1;
            var5 = var5 + var10Lifetime1;
            var4_int = var4_int + var10Lifetime1;
          }
          if (SoftwareRasterizer.field_h < param2 + var7) {
            var10Lifetime2 = param2 + (var7 - SoftwareRasterizer.field_h);
            var8 = var8 + var10Lifetime2;
            var7 = var7 - var10Lifetime2;
            var9 = var9 + var10Lifetime2;
          }
          if (var7 > 0 &&
            var6 > 0) {
            SecondaryNodeDequeIterator.darkenRgbWithSpriteMask(var4_int, 0, (byte) 104, var6, var9, param1.field_B, var5, var7, SoftwareRasterizer.field_b, var8);
            return;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_20_0 = var4;
          stackIn_20_1 = new StringBuilder().append("bp.D(").append(param0).append(',');
          if (param1 == null) {
            stackIn_21_2 = "null";
          } else {
            stackIn_21_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_20_0), ((StringBuilder) (Object) stackIn_20_1).append(stackIn_21_2).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    final void removeAt(int param0, int param1) {
        if (0 > param0 ||
          this.field_b < param0) {
          throw new ArrayIndexOutOfBoundsException(param0);
        }
        if (param0 != this.field_b) {
          ArrayBlockSupport.copyIntRange(this.field_f, param0 + 1, this.field_f, param0, -param0 + this.field_b);
        }
        int var3 = 125 / ((param1 - 16) / 53);
        this.field_b = this.field_b - 1;
    }

    final static void setMembershipFrameAndTitle(RgbSprite param0, byte param1, String param2) {
        try {
          IndexedParticleEmitter.field_m = param2;
          ModalDialog.field_Q = param0;
          if (param1 != 51) {
            field_h = (String) null;
          }
        } catch (RuntimeException runtimeException) {
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) runtimeException), "bp.G(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    final int get(int param0, int param1) {
        if (param0 != -814) {
          return 73;
        }
        if (param1 > this.field_b) {
          throw new ArrayIndexOutOfBoundsException(param1);
        }
        return this.field_f[param1];
    }

    public static void clearStaticReferences(int param0) {
        field_c = null;
        field_h = null;
        field_e = null;
        if (param0 != -1) {
          RgbSprite var2 = (RgbSprite) null;
          GrowableIntArray.drawClippedDarkeningMask(-29, (RgbSprite) null, 36, (byte) -4);
        }
    }

    final int size(byte param0) {
        if (param0 > -36) {
          return 3;
        }
        return 1 + this.field_b;
    }

    final void append(int param0, int param1) {
        if (param1 > -66) {
          String var4 = (String) null;
          GrowableIntArray.setMembershipFrameAndTitle((RgbSprite) null, (byte) 50, (String) null);
        }
        this.set(1 + this.field_b, 0, param0);
    }

    final static void consumeKeyboardQueue(int param0) {
        Object var1 = null;
        int var2 = 0;
        int var4 = 0;
        Throwable decompiledCaughtException = null;
        RuntimeException var1_ref = null;
        var4 = DungeonAssault.field_K;
        try {
          var1 = NetworkGameClient.field_C;
          synchronized (var1) {
            LoginCredentials.field_g = LoginCredentials.field_g + 1;
            ArchiveSourceManager.field_i = CombatState.field_x;
            if (0 > GuestPlayConfirmationForm.field_M) {
              for (var2 = 0; var2 < 112; var2++) {
                SpriteFrameSkin.field_e[var2] = false;
              }
              GuestPlayConfirmationForm.field_M = KeyboardQueueState.field_b;
            } else {
              while (KeyboardQueueState.field_b != GuestPlayConfirmationForm.field_M) {
                var2 = RaiderRecruitmentScreen.field_r[KeyboardQueueState.field_b];
                KeyboardQueueState.field_b = 127 & KeyboardQueueState.field_b + 1;
                if (0 <= var2) {
                  SpriteFrameSkin.field_e[var2] = true;
                  continue;
                }
                SpriteFrameSkin.field_e[~var2] = false;
              }
            }
            if (param0 <= 28) {
              return;
            }
            CombatState.field_x = KeyboardEventState.field_c;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1_ref = (RuntimeException) (Object) decompiledCaughtException;
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) var1_ref), "bp.B(" + param0 + ')');
        }
    }

    private GrowableIntArray() throws Throwable {
        throw new Error();
    }

    static {
        field_h = "Treasure: <col=DB0100><%0></col>";
        field_c = "Your raider was trapped and incapacitated.";
        field_e = IntrusiveNodeHashTable.createEightSlotWorkArray(-1);
    }
}
