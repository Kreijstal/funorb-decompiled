/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

final class LoginMethodPreference {
    static int[] field_b;
    static int field_d;
    static int[] field_a;
    static int field_f;
    static String field_h;
    static Sprite field_c;
    private String field_e;
    static String[] field_g;

    final boolean matchesLoginMethodToken(String param0, int param1) {
        RuntimeException var3 = null;
        boolean stackIn_3_0 = false;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 != 0) {
            field_d = 17;
          }
          stackIn_3_0 = this.field_e.equals(param0);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_6_0 = var3;
          stackIn_6_1 = new StringBuilder().append("hb.D(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param1).append(')').toString());
        }
    }

    final static StringBuilder resizeBuilderWithPadding(int param0, byte param1, StringBuilder param2, char param3) {
        int var4_int = 0;
        RuntimeException var4 = null;
        int var5 = 0;
        int var6 = 0;
        StringBuilder stackIn_6_0 = null;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        var6 = TorChallenge.field_F ? 1 : 0;
        try {
          var4_int = param2.length();
          param2.setLength(param0);
          var5 = var4_int;
          if (param1 != 30) {
            LoginMethodPreference.clearStaticReferences(false);
          }
          while (param0 > var5) {
            param2.setCharAt(var5, param3);
            var5++;
          }
          stackIn_6_0 = (StringBuilder) (param2);
          return stackIn_6_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_9_0 = var4;
          stackIn_9_1 = new StringBuilder().append("hb.B(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param3).append(')').toString());
        }
    }

    final static void writeReflectionCheckResults(IsaacPacketBuffer param0, int param1) {
        try {
          int var6 = 0;
          int var11_int = 0;
          RuntimeException stackIn_65_0 = null;
          StringBuilder stackIn_65_1 = null;
          String stackIn_66_2 = null;
          Throwable decompiledCaughtException = null;
          RuntimeException var2 = null;
          int var3 = 0;
          int var4 = 0;
          int var5 = 0;
          int var7_int = 0;
          ClassNotFoundException var7 = null;
          InvalidClassException var7_ref = null;
          StreamCorruptedException var7_ref2 = null;
          OptionalDataException var7_ref3 = null;
          IllegalAccessException var7_ref4 = null;
          IllegalArgumentException var7_ref5 = null;
          java.lang.reflect.InvocationTargetException var7_ref6 = null;
          SecurityException var7_ref7 = null;
          IOException var7_ref8 = null;
          NullPointerException var7_ref9 = null;
          Exception var7_ref10 = null;
          Throwable var7_ref11 = null;
          int var9 = 0;
          Object[] var10 = null;
          Object var11 = null;
          ObjectInputStream var12 = null;
          int var13 = 0;
          ReflectionCheckRequest var14 = null;
          Object var16 = null;
          Object var17 = null;
          Object var18 = null;
          java.lang.reflect.Field var18_ref = null;
          ReflectionCheckRequest var19 = null;
          java.lang.reflect.Field var20 = null;
          Object var21 = null;
          Object var23 = null;
          byte[][] var26 = null;
          java.lang.reflect.Field var27 = null;
          java.lang.reflect.Field var28 = null;
          java.lang.reflect.Method var29 = null;
          java.lang.reflect.Method var30 = null;
          int var9Lifetime1;
          var18 = null;
          var17 = null;
          var16 = null;
          var21 = null;
          var23 = null;
          var13 = TorChallenge.field_F ? 1 : 0;
          try {
            var14 = (ReflectionCheckRequest) (BenefitsAndVictoryAssets.field_d.first((byte) -79));
            var19 = var14;
            if (var19 == null) {
              return;
            }
            var4 = -59 % ((21 - param1) / 51);
            var3 = 0;
            for (var5 = 0; var19.field_p > var5; var5++) {
              if (null != var14.field_j[var5]) {
                if (2 == var14.field_j[var5].status) {
                  var14.field_o[var5] = -5;
                }
                if (0 == var14.field_j[var5].status) {
                  var3 = 1;
                }
              }
              if (null != var14.field_q[var5]) {
                if (var14.field_q[var5].status == 2) {
                  var14.field_o[var5] = -6;
                }
                if (0 == var14.field_q[var5].status) {
                  var3 = 1;
                }
              }
            }
            if (var3 != 0) {
              return;
            }
            var5 = param0.position;
            param0.writeInt(var19.field_l, false);
            for (var6 = 0; var6 < var19.field_p; var6++) {
              if (var19.field_o[var6] == 0) {
                try {
                  var7_int = var19.field_t[var6];
                  if (var7_int == 0) {
                    var28 = (java.lang.reflect.Field) (var19.field_j[var6].result);
                    var9 = var28.getInt((Object) null);
                    param0.writeByte(0, (byte) 122);
                    param0.writeInt(var9, false);
                  } else {
                    if (var7_int != 1) {
                      if (var7_int == 2) {
                        var27 = (java.lang.reflect.Field) (var19.field_j[var6].result);
                        var9 = var27.getModifiers();
                        param0.writeByte(0, (byte) 122);
                        param0.writeInt(var9, false);
                      }
                    } else {
                      var18_ref = (java.lang.reflect.Field) (var19.field_j[var6].result);
                      var20 = var18_ref;
                      var20.setInt((Object) null, var19.field_u[var6]);
                      param0.writeByte(0, (byte) 122);
                    }
                  }
                  if (var7_int == 3) {
                    var30 = (java.lang.reflect.Method) (var19.field_q[var6].result);
                    var26 = var19.field_s[var6];
                    var10 = new Object[var26.length];
                    for (var11_int = 0; var26.length > var11_int; var11_int++) {
                      var12 = new ObjectInputStream((InputStream) ((Object) new ByteArrayInputStream(var26[var11_int])));
                      var10[var11_int] = var12.readObject();
                    }
                    var11 = var30.invoke((Object) null, var10);
                    if (var11 == null) {
                      param0.writeByte(0, (byte) 122);
                    } else if (var11 instanceof Number) {
                      param0.writeByte(1, (byte) 122);
                      param0.writeLong(true, ((Number) (var11)).longValue());
                    } else if (!(var11 instanceof String)) {
                      param0.writeByte(4, (byte) 122);
                    } else {
                      param0.writeByte(2, (byte) 122);
                      param0.writeString((String) (var11), (byte) 123);
                    }
                  } else {
                    if (var7_int == 4) {
                      var29 = (java.lang.reflect.Method) (var19.field_q[var6].result);
                      var9Lifetime1 = var29.getModifiers();
                      param0.writeByte(0, (byte) 122);
                      param0.writeInt(var9Lifetime1, false);
                    }
                  }
                } catch (java.lang.ClassNotFoundException decompiledCaughtParameter0) {
                  decompiledCaughtException = decompiledCaughtParameter0;
                  var7 = (ClassNotFoundException) (Object) decompiledCaughtException;
                  param0.writeByte(-10, (byte) 122);
                } catch (java.io.InvalidClassException decompiledCaughtParameter1) {
                  decompiledCaughtException = decompiledCaughtParameter1;
                  var7_ref = (InvalidClassException) (Object) decompiledCaughtException;
                  param0.writeByte(-11, (byte) 122);
                } catch (java.io.StreamCorruptedException decompiledCaughtParameter2) {
                  decompiledCaughtException = decompiledCaughtParameter2;
                  var7_ref2 = (StreamCorruptedException) (Object) decompiledCaughtException;
                  param0.writeByte(-12, (byte) 122);
                } catch (java.io.OptionalDataException decompiledCaughtParameter3) {
                  decompiledCaughtException = decompiledCaughtParameter3;
                  var7_ref3 = (OptionalDataException) (Object) decompiledCaughtException;
                  param0.writeByte(-13, (byte) 122);
                } catch (java.lang.IllegalAccessException decompiledCaughtParameter4) {
                  decompiledCaughtException = decompiledCaughtParameter4;
                  var7_ref4 = (IllegalAccessException) (Object) decompiledCaughtException;
                  param0.writeByte(-14, (byte) 122);
                } catch (java.lang.IllegalArgumentException decompiledCaughtParameter5) {
                  decompiledCaughtException = decompiledCaughtParameter5;
                  var7_ref5 = (IllegalArgumentException) (Object) decompiledCaughtException;
                  param0.writeByte(-15, (byte) 122);
                } catch (java.lang.reflect.InvocationTargetException decompiledCaughtParameter6) {
                  decompiledCaughtException = decompiledCaughtParameter6;
                  var7_ref6 = (java.lang.reflect.InvocationTargetException) (Object) decompiledCaughtException;
                  param0.writeByte(-16, (byte) 122);
                } catch (java.lang.SecurityException decompiledCaughtParameter7) {
                  decompiledCaughtException = decompiledCaughtParameter7;
                  var7_ref7 = (SecurityException) (Object) decompiledCaughtException;
                  param0.writeByte(-17, (byte) 122);
                } catch (java.io.IOException decompiledCaughtParameter8) {
                  decompiledCaughtException = decompiledCaughtParameter8;
                  var7_ref8 = (IOException) (Object) decompiledCaughtException;
                  param0.writeByte(-18, (byte) 122);
                } catch (java.lang.NullPointerException decompiledCaughtParameter9) {
                  decompiledCaughtException = decompiledCaughtParameter9;
                  var7_ref9 = (NullPointerException) (Object) decompiledCaughtException;
                  param0.writeByte(-19, (byte) 122);
                } catch (java.lang.Exception decompiledCaughtParameter10) {
                  decompiledCaughtException = decompiledCaughtParameter10;
                  var7_ref10 = (Exception) (Object) decompiledCaughtException;
                  param0.writeByte(-20, (byte) 122);
                } catch (java.lang.Throwable decompiledCaughtParameter11) {
                  decompiledCaughtException = decompiledCaughtParameter11;
                  var7_ref11 = decompiledCaughtException;
                  param0.writeByte(-21, (byte) 122);
                }
              } else {
                param0.writeByte(var19.field_o[var6], (byte) 122);
              }
            }
            param0.appendCrc32(var5, 14430);
            var19.unlink(true);
            return;
          } catch (java.lang.RuntimeException decompiledCaughtParameter12) {
            decompiledCaughtException = decompiledCaughtParameter12;
            var2 = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_65_0 = var2;
            stackIn_65_1 = new StringBuilder().append("hb.E(");
            if (param0 == null) {
              stackIn_66_2 = "null";
            } else {
              stackIn_66_2 = "{...}";
            }
            throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_65_0), ((StringBuilder) (Object) stackIn_65_1).append(stackIn_66_2).append(',').append(param1).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final void rememberLoginMethod(java.applet.Applet param0, boolean param1) {
        try {
          WhirlpoolAndBrowserSupport.writeBrowserCookie(31536000L, this.field_e, param0, "jagex-last-login-method", 0);
          if (param1) {
            field_f = 78;
          }
        } catch (RuntimeException runtimeException) {
          throw LocalizedClientText.wrapException((Throwable) ((Object) runtimeException), "hb.C(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    public static void clearStaticReferences(boolean param0) {
        field_b = null;
        field_h = null;
        field_c = null;
        if (param0) {
          field_c = (Sprite) null;
        }
        field_g = null;
        field_a = null;
    }

    public final String toString() {
        throw new IllegalStateException();
    }

    LoginMethodPreference(String param0) {
        try {
          this.field_e = param0;
        } catch (RuntimeException runtimeException) {
          throw LocalizedClientText.wrapException((Throwable) ((Object) runtimeException), "hb.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_a = new int[4];
        field_b = new int[]{256, 256, 256, 256, 256, 256, 256, 256, 256, 256, 256, 256, 256, 256, 256, 256, 256};
        field_h = "Checking";
        field_f = 0;
    }
}
