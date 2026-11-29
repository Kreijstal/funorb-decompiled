/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;
import java.util.*;

final class GrowableIntArray {
    private int field_a;
    static java.util.zip.CRC32 field_c;
    static String field_b;
    private boolean field_d;
    private int[] field_f;
    static int[] field_e;
    private int field_g;
    static int[] field_h;

    final int size(byte param0) {
        if (param0 <= 89) {
          this.removeAt(21, -99);
        }
        return 1 + this.field_g;
    }

    final void append(int param0, int param1) {
        this.set(this.field_g + param1, -11, param0);
    }

    private final void set(int param0, int param1, int param2) {
        if (this.field_g < param0) {
          this.field_g = param0;
        }
        if (this.field_f.length <= param0) {
          this.grow(param0, param1 ^ 43);
        }
        this.field_f[param0] = param2;
        if (param1 != -11) {
          this.size((byte) -34);
        }
    }

    final static void writeAchievementProgressQuery(int param0, int param1) {
        BitPacketBuffer var2 = NetworkArchiveRequest.field_r;
        if (param0 != 1) {
          GrowableIntArray.clearStaticReferences(-53);
        }
        var2.writeCipheredByte(param1, 0);
        var2.writeByte(-9469, 1);
        var2.writeByte(-9469, 2);
    }

    private final void grow(int param0, int param1) {
        int var4 = 48 % ((38 - param1) / 47);
        int[] var5 = new int[this.computeCapacity(16912, param0)];
        int[] var3 = var5;
        ArrayBlockSupport.copyIntRange(this.field_f, 0, var5, 0, this.field_f.length);
        this.field_f = var5;
    }

    final static void writeReflectionCheckReplies(BitPacketBuffer param0, boolean param1) {
        try {
          int var5 = 0;
          int var10_int = 0;
          RuntimeException stackIn_66_0 = null;
          StringBuilder stackIn_66_1 = null;
          String stackIn_67_2 = null;
          Throwable decompiledCaughtException = null;
          RuntimeException var2 = null;
          int var3 = 0;
          int var4 = 0;
          int var6_int = 0;
          ClassNotFoundException var6 = null;
          InvalidClassException var6_ref = null;
          StreamCorruptedException var6_ref2 = null;
          OptionalDataException var6_ref3 = null;
          IllegalAccessException var6_ref4 = null;
          IllegalArgumentException var6_ref5 = null;
          java.lang.reflect.InvocationTargetException var6_ref6 = null;
          SecurityException var6_ref7 = null;
          IOException var6_ref8 = null;
          NullPointerException var6_ref9 = null;
          Exception var6_ref10 = null;
          Throwable var6_ref11 = null;
          int var8 = 0;
          Object[] var9 = null;
          Object var10 = null;
          ObjectInputStream var11 = null;
          int var12 = 0;
          ReflectionCheckRequest var13 = null;
          java.lang.reflect.Field var15 = null;
          Object var16 = null;
          java.lang.reflect.Field var16_ref = null;
          ReflectionCheckRequest var17 = null;
          Object var18 = null;
          java.lang.reflect.Field var19 = null;
          Object var20 = null;
          Object var22 = null;
          byte[][] var25 = null;
          java.lang.reflect.Field var26 = null;
          java.lang.reflect.Method var27 = null;
          java.lang.reflect.Method var28 = null;
          int var8Lifetime1;
          var18 = null;
          var16 = null;
          var20 = null;
          var22 = null;
          var12 = Main.field_T;
          try {
            var13 = (ReflectionCheckRequest) (IntrusiveNodeHashTable.field_e.beginForward((byte) 74));
            var17 = var13;
            if (var17 == null) {
              return;
            }
            var3 = param1 ? 1 : 0;
            for (var4 = 0; var4 < var17.field_o; var4++) {
              if (var13.field_p[var4] != null) {
                if (2 == var13.field_p[var4].status) {
                  var13.field_i[var4] = -5;
                }
                if (0 == var13.field_p[var4].status) {
                  var3 = 1;
                }
              }
              if (var13.field_r[var4] != null) {
                if (2 == var13.field_r[var4].status) {
                  var13.field_i[var4] = -6;
                }
                if (0 == var13.field_r[var4].status) {
                  var3 = 1;
                }
              }
            }
            if (var3 != 0) {
              return;
            }
            var4 = param0.position;
            param0.writeInt(-246, var17.field_j);
            for (var5 = 0; var17.field_o > var5; var5++) {
              if (var17.field_i[var5] == 0) {
                try {
                  var6_int = var17.field_k[var5];
                  if (var6_int != 0) {
                    if (1 != var6_int) {
                      if (var6_int == 2) {
                        var15 = (java.lang.reflect.Field) (var17.field_p[var5].result);
                        var8 = var15.getModifiers();
                        param0.writeByte(-9469, 0);
                        param0.writeInt(-246, var8);
                      }
                    } else {
                      var16_ref = (java.lang.reflect.Field) (var17.field_p[var5].result);
                      var19 = var16_ref;
                      var19.setInt((Object) null, var17.field_m[var5]);
                      param0.writeByte(-9469, 0);
                    }
                  } else {
                    var26 = (java.lang.reflect.Field) (var17.field_p[var5].result);
                    var8 = var26.getInt((Object) null);
                    param0.writeByte(-9469, 0);
                    param0.writeInt(-246, var8);
                  }
                  if (var6_int == 3) {
                    var28 = (java.lang.reflect.Method) (var17.field_r[var5].result);
                    var25 = var17.field_l[var5];
                    var9 = new Object[var25.length];
                    for (var10_int = 0; var25.length > var10_int; var10_int++) {
                      var11 = new ObjectInputStream((InputStream) ((Object) new ByteArrayInputStream(var25[var10_int])));
                      var9[var10_int] = var11.readObject();
                    }
                    var10 = var28.invoke((Object) null, var9);
                    if (var10 == null) {
                      param0.writeByte(-9469, 0);
                    } else if (var10 instanceof Number) {
                      param0.writeByte(-9469, 1);
                      param0.writeLong(((Number) (var10)).longValue(), (byte) 98);
                    } else if (!(var10 instanceof String)) {
                      param0.writeByte(-9469, 4);
                    } else {
                      param0.writeByte(-9469, 2);
                      param0.writeString((String) (var10), 19235);
                    }
                  } else {
                    if (var6_int == 4) {
                      var27 = (java.lang.reflect.Method) (var17.field_r[var5].result);
                      var8Lifetime1 = var27.getModifiers();
                      param0.writeByte(-9469, 0);
                      param0.writeInt(-246, var8Lifetime1);
                    }
                  }
                } catch (java.lang.ClassNotFoundException decompiledCaughtParameter0) {
                  decompiledCaughtException = decompiledCaughtParameter0;
                  var6 = (ClassNotFoundException) (Object) decompiledCaughtException;
                  param0.writeByte(-9469, -10);
                } catch (java.io.InvalidClassException decompiledCaughtParameter1) {
                  decompiledCaughtException = decompiledCaughtParameter1;
                  var6_ref = (InvalidClassException) (Object) decompiledCaughtException;
                  param0.writeByte(-9469, -11);
                } catch (java.io.StreamCorruptedException decompiledCaughtParameter2) {
                  decompiledCaughtException = decompiledCaughtParameter2;
                  var6_ref2 = (StreamCorruptedException) (Object) decompiledCaughtException;
                  param0.writeByte(-9469, -12);
                } catch (java.io.OptionalDataException decompiledCaughtParameter3) {
                  decompiledCaughtException = decompiledCaughtParameter3;
                  var6_ref3 = (OptionalDataException) (Object) decompiledCaughtException;
                  param0.writeByte(-9469, -13);
                } catch (java.lang.IllegalAccessException decompiledCaughtParameter4) {
                  decompiledCaughtException = decompiledCaughtParameter4;
                  var6_ref4 = (IllegalAccessException) (Object) decompiledCaughtException;
                  param0.writeByte(-9469, -14);
                } catch (java.lang.IllegalArgumentException decompiledCaughtParameter5) {
                  decompiledCaughtException = decompiledCaughtParameter5;
                  var6_ref5 = (IllegalArgumentException) (Object) decompiledCaughtException;
                  param0.writeByte(-9469, -15);
                } catch (java.lang.reflect.InvocationTargetException decompiledCaughtParameter6) {
                  decompiledCaughtException = decompiledCaughtParameter6;
                  var6_ref6 = (java.lang.reflect.InvocationTargetException) (Object) decompiledCaughtException;
                  param0.writeByte(-9469, -16);
                } catch (java.lang.SecurityException decompiledCaughtParameter7) {
                  decompiledCaughtException = decompiledCaughtParameter7;
                  var6_ref7 = (SecurityException) (Object) decompiledCaughtException;
                  param0.writeByte(-9469, -17);
                } catch (java.io.IOException decompiledCaughtParameter8) {
                  decompiledCaughtException = decompiledCaughtParameter8;
                  var6_ref8 = (IOException) (Object) decompiledCaughtException;
                  param0.writeByte(-9469, -18);
                } catch (java.lang.NullPointerException decompiledCaughtParameter9) {
                  decompiledCaughtException = decompiledCaughtParameter9;
                  var6_ref9 = (NullPointerException) (Object) decompiledCaughtException;
                  param0.writeByte(-9469, -19);
                } catch (java.lang.Exception decompiledCaughtParameter10) {
                  decompiledCaughtException = decompiledCaughtParameter10;
                  var6_ref10 = (Exception) (Object) decompiledCaughtException;
                  param0.writeByte(-9469, -20);
                } catch (java.lang.Throwable decompiledCaughtParameter11) {
                  decompiledCaughtException = decompiledCaughtParameter11;
                  var6_ref11 = decompiledCaughtException;
                  param0.writeByte(-9469, -21);
                }
              } else {
                param0.writeByte(-9469, var17.field_i[var5]);
              }
            }
            param0.appendCrc32(var4, (byte) 5);
            var17.unlink(121);
            return;
          } catch (java.lang.RuntimeException decompiledCaughtParameter12) {
            decompiledCaughtException = decompiledCaughtParameter12;
            var2 = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_66_0 = var2;
            stackIn_66_1 = new StringBuilder().append("fl.F(");
            if (param0 == null) {
              stackIn_67_2 = "null";
            } else {
              stackIn_67_2 = "{...}";
            }
            throw ClientExceptionFactory.wrapException((Throwable) ((Object) stackIn_66_0), ((StringBuilder) (Object) stackIn_66_1).append(stackIn_67_2).append(',').append(param1).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    private final int computeCapacity(int param0, int param1) {
        int var3;
        int var4;
        var4 = Main.field_T;
        var3 = this.field_f.length;
        while (param1 >= var3) {
          if (!this.field_d) {
            var3 = var3 + this.field_a;
            continue;
          }
          if (var3 != 0) {
            var3 = var3 * this.field_a;
            continue;
          }
          var3 = 1;
        }
        if (param0 != 16912) {
          this.removeAt(-83, -127);
        }
        return var3;
    }

    final int get(int param0, int param1) {
        int var3 = -78 / ((29 - param1) / 32);
        if (param0 > this.field_g) {
          throw new ArrayIndexOutOfBoundsException(param0);
        }
        return this.field_f[param0];
    }

    final void removeAt(int param0, int param1) {
        if (param1 >= param0 &&
          param1 <= this.field_g) {
          if (this.field_g != param1) {
            ArrayBlockSupport.copyIntRange(this.field_f, param1 + 1, this.field_f, param1, -param1 + this.field_g);
          }
          this.field_g = this.field_g - 1;
          return;
        }
        throw new ArrayIndexOutOfBoundsException(param1);
    }

    private GrowableIntArray() throws Throwable {
        throw new Error();
    }

    public static void clearStaticReferences(int param0) {
        if (param0 != 31237) {
          field_h = (int[]) null;
        }
        field_c = null;
        field_b = null;
        field_h = null;
        field_e = null;
    }

    static {
        field_b = "Password: ";
        field_e = new int[8192];
        field_h = new int[8192];
        field_c = new java.util.zip.CRC32();
    }
}
