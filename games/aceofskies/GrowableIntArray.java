/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class GrowableIntArray {
    private int field_f;
    private int field_d;
    private boolean field_e;
    private int[] field_c;
    static ResourceArchive musicPatchArchive;
    static int field_a;

    private final void grow(int param0, int param1) {
        if (param0 == -1) {
          int[] var4 = new int[this.computeCapacity((byte) -82, param1)];
          int[] var3 = var4;
          ArrayBlockSupport.copyIntRange(this.field_c, 0, var4, 0, this.field_c.length);
          this.field_c = var4;
          return;
        }
        this.size((byte) -66);
        int[] var4Lifetime1 = new int[this.computeCapacity((byte) -82, param1)];
        int[] var3Lifetime1 = var4Lifetime1;
        ArrayBlockSupport.copyIntRange(this.field_c, 0, var4Lifetime1, 0, this.field_c.length);
        this.field_c = var4Lifetime1;
    }

    final void removeAt(int param0, byte param1) {
        if (param1 != -58) {
          this.append((byte) 9, 30);
          if (param0 < 0) {
            throw new ArrayIndexOutOfBoundsException(param0);
          }
          if (param0 > this.field_f) {
            throw new ArrayIndexOutOfBoundsException(param0);
          }
          if (this.field_f == param0) {
            this.field_f = this.field_f - 1;
            return;
          }
          ArrayBlockSupport.copyIntRange(this.field_c, 1 + param0, this.field_c, param0, this.field_f - param0);
          this.field_f = this.field_f - 1;
          return;
        }
        if (param0 < 0) {
          throw new ArrayIndexOutOfBoundsException(param0);
        }
        if (param0 > this.field_f) {
          throw new ArrayIndexOutOfBoundsException(param0);
        }
        if (this.field_f == param0) {
          this.field_f = this.field_f - 1;
          return;
        }
        ArrayBlockSupport.copyIntRange(this.field_c, 1 + param0, this.field_c, param0, this.field_f - param0);
        this.field_f = this.field_f - 1;
    }

    final static ResourceArchive openMasterIndexArchive(int param0, int param1) {
        if (param0 > -23) {
          return (ResourceArchive) null;
        }
        return IterableNodeHashTable.openIndexedResourceArchive(true, false, false, (byte) -65, 1, param1);
    }

    final void append(byte param0, int param1) {
        this.set((byte) -70, this.field_f + 1, param1);
        if (param0 != -50) {
          this.field_d = -75;
        }
    }

    private final int computeCapacity(byte param0, int param1) {
        int var4 = AceOfSkies.obfuscationControl ? 1 : 0;
        int var3 = this.field_c.length;
        while (param1 >= var3) {
          if (!this.field_e) {
            var3 = var3 + this.field_d;
            continue;
          }
          if (var3 == 0) {
            var3 = 1;
            continue;
          }
          var3 = var3 * this.field_d;
        }
        if (param0 >= -35) {
          return -27;
        }
        return var3;
    }

    public static void clearStaticReferences(byte param0) {
        if (param0 > -36) {
          return;
        }
        musicPatchArchive = null;
    }

    private GrowableIntArray() throws Throwable {
        throw new Error();
    }

    private final void set(byte param0, int param1, int param2) {
        if (this.field_f < param1) {
          this.field_f = param1;
        }
        if (param1 >= this.field_c.length) {
          this.grow(-1, param1);
        }
        int var4 = 117 % ((param0 + 31) / 32);
        this.field_c[param1] = param2;
    }

    final int get(int param0, int param1) {
        if (param1 != 1) {
          return 54;
        }
        if (this.field_f < param0) {
          throw new ArrayIndexOutOfBoundsException(param0);
        }
        return this.field_c[param0];
    }

    final int size(byte param0) {
        int var2 = -107 / ((51 - param0) / 55);
        return this.field_f + 1;
    }

    static {
    }
}
