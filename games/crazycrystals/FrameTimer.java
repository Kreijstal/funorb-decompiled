/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

abstract class FrameTimer {
    static String field_c;
    static String field_a;
    static int[] field_b;

    final static NameAvailabilityCheck getOrReplaceNameAvailabilityCheck(String param0, int param1) {
        RuntimeException var2 = null;
        CipherPacketBuffer var3 = null;
        NameAvailabilityCheck stackIn_7_0 = null;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 != 28515) {
            var3 = (CipherPacketBuffer) null;
            FrameTimer.writeReflectionCheckReply((CipherPacketBuffer) null, -96);
          }
          if (RadialSelectorRenderer.field_e.isComplete(param1 ^ -28494) &&
            !param0.equals(RadialSelectorRenderer.field_e.getCheckedName(125))) {
            RadialSelectorRenderer.field_e = AccountCreationAndBoardSupport.createNameAvailabilityCheck(param0, (byte) 51);
          }
          stackIn_7_0 = RadialSelectorRenderer.field_e;
          return stackIn_7_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_10_0 = var2;
          stackIn_10_1 = new StringBuilder().append("ke.B(");
          if (param0 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',').append(param1).append(')').toString());
        }
    }

    abstract int advanceTicks(long param0, int param1);

    final static void showAccountProgressDialog(String param0, boolean param1, int param2) {
        try {
          ContentTransitionDialog.field_U = param1;
          InheritableUiStyle.field_t = true;
          SectorCacheStore.field_a = new ProgressMessageDialog(LastCrystalBonus.field_g, DelayedIncomingPacket.field_m, param0, NameCheckAndPixelEffects.field_d, ContentTransitionDialog.field_U);
          if (param2 != -13) {
            field_a = (String) null;
          }
          LastCrystalBonus.field_g.showDialog(-3264, SectorCacheStore.field_a);
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "ke.A(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ')');
        }
    }

    abstract long getDelayMillis(boolean param0);

    public static void clearStaticReferences(byte param0) {
        field_a = null;
        field_b = null;
        field_c = null;
        if (param0 < 123) {
          field_a = (String) null;
        }
    }

    final int waitAndCountTicks(long param0, int param1) {
        long var4 = this.getDelayMillis(true);
        if (param1 != -1) {
          return -69;
        }
        if (0L < var4) {
          SpiderClearingBonus.sleepMillis(true, var4);
        }
        return this.advanceTicks(param0, param1 ^ 18);
    }

    final static void writeReflectionCheckReply(CipherPacketBuffer param0, int param1) {
        try {
          int var5 = 0;
          int var10_int = 0;
          RuntimeException stackIn_69_0 = null;
          StringBuilder stackIn_69_1 = null;
          String stackIn_70_2 = null;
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
          Object var16 = null;
          java.lang.reflect.Field var16_ref = null;
          ReflectionCheckRequest var17 = null;
          Object var18 = null;
          Object var19 = null;
          java.lang.reflect.Field var20 = null;
          Object var21 = null;
          Object var23 = null;
          byte[][] var26 = null;
          java.lang.reflect.Field var27 = null;
          java.lang.reflect.Field var28 = null;
          java.lang.reflect.Method var29 = null;
          java.lang.reflect.Method var30 = null;
          int var8Lifetime1;
          var18 = null;
          var19 = null;
          var16 = null;
          var21 = null;
          var23 = null;
          var12 = CrazyCrystals.field_B;
          try {
            var13 = (ReflectionCheckRequest) (LevelRestartAndClientServices.field_b.beginForward(param1 + 41202));
            var17 = var13;
            if (var17 == null) {
              return;
            }
            if (param1 != -9129) {
              field_c = (String) null;
            }
            var3 = 0;
            for (var4 = 0; var17.field_i > var4; var4++) {
              if (null != var13.field_k[var4]) {
                if (var13.field_k[var4].status == 2) {
                  var13.field_n[var4] = -5;
                }
                if (var13.field_k[var4].status == 0) {
                  var3 = 1;
                }
              }
              if (var13.field_m[var4] != null) {
                if (var13.field_m[var4].status == 2) {
                  var13.field_n[var4] = -6;
                }
                if (var13.field_m[var4].status == 0) {
                  var3 = 1;
                }
              }
            }
            if (var3 != 0) {
              return;
            }
            var4 = param0.position;
            param0.writeInt(var17.field_l, param1 ^ 7255);
            for (var5 = 0; var5 < var17.field_i; var5++) {
              if (var17.field_n[var5] == 0) {
                try {
                  var6_int = var17.field_f[var5];
                  if (0 != var6_int) {
                    if (1 == var6_int) {
                      var16_ref = (java.lang.reflect.Field) (var17.field_k[var5].result);
                      var20 = var16_ref;
                      var20.setInt((Object) null, var17.field_g[var5]);
                      param0.writeByte(true, 0);
                    } else {
                      if (var6_int == 2) {
                        var28 = (java.lang.reflect.Field) (var17.field_k[var5].result);
                        var8 = var28.getModifiers();
                        param0.writeByte(true, 0);
                        param0.writeInt(var8, -16384);
                      }
                    }
                  } else {
                    var27 = (java.lang.reflect.Field) (var17.field_k[var5].result);
                    var8 = var27.getInt((Object) null);
                    param0.writeByte(true, 0);
                    param0.writeInt(var8, -16384);
                  }
                  if (var6_int == 3) {
                    var30 = (java.lang.reflect.Method) (var17.field_m[var5].result);
                    var26 = var17.field_h[var5];
                    var9 = new Object[var26.length];
                    for (var10_int = 0; var26.length > var10_int; var10_int++) {
                      var11 = new ObjectInputStream((InputStream) ((Object) new ByteArrayInputStream(var26[var10_int])));
                      var9[var10_int] = var11.readObject();
                    }
                    var10 = var30.invoke((Object) null, var9);
                    if (var10 == null) {
                      param0.writeByte(true, 0);
                    } else if (var10 instanceof Number) {
                      param0.writeByte(true, 1);
                      param0.writeLong(((Number) (var10)).longValue(), (byte) 13);
                    } else if (!(var10 instanceof String)) {
                      param0.writeByte(true, 4);
                    } else {
                      param0.writeByte(true, 2);
                      param0.writeString((String) (var10), (byte) -23);
                    }
                  } else {
                    if (var6_int == 4) {
                      var29 = (java.lang.reflect.Method) (var17.field_m[var5].result);
                      var8Lifetime1 = var29.getModifiers();
                      param0.writeByte(true, 0);
                      param0.writeInt(var8Lifetime1, -16384);
                    }
                  }
                } catch (java.lang.ClassNotFoundException decompiledCaughtParameter0) {
                  decompiledCaughtException = decompiledCaughtParameter0;
                  var6 = (ClassNotFoundException) (Object) decompiledCaughtException;
                  param0.writeByte(true, -10);
                } catch (java.io.InvalidClassException decompiledCaughtParameter1) {
                  decompiledCaughtException = decompiledCaughtParameter1;
                  var6_ref = (InvalidClassException) (Object) decompiledCaughtException;
                  param0.writeByte(true, -11);
                } catch (java.io.StreamCorruptedException decompiledCaughtParameter2) {
                  decompiledCaughtException = decompiledCaughtParameter2;
                  var6_ref2 = (StreamCorruptedException) (Object) decompiledCaughtException;
                  param0.writeByte(true, -12);
                } catch (java.io.OptionalDataException decompiledCaughtParameter3) {
                  decompiledCaughtException = decompiledCaughtParameter3;
                  var6_ref3 = (OptionalDataException) (Object) decompiledCaughtException;
                  param0.writeByte(true, -13);
                } catch (java.lang.IllegalAccessException decompiledCaughtParameter4) {
                  decompiledCaughtException = decompiledCaughtParameter4;
                  var6_ref4 = (IllegalAccessException) (Object) decompiledCaughtException;
                  param0.writeByte(true, -14);
                } catch (java.lang.IllegalArgumentException decompiledCaughtParameter5) {
                  decompiledCaughtException = decompiledCaughtParameter5;
                  var6_ref5 = (IllegalArgumentException) (Object) decompiledCaughtException;
                  param0.writeByte(true, -15);
                } catch (java.lang.reflect.InvocationTargetException decompiledCaughtParameter6) {
                  decompiledCaughtException = decompiledCaughtParameter6;
                  var6_ref6 = (java.lang.reflect.InvocationTargetException) (Object) decompiledCaughtException;
                  param0.writeByte(true, -16);
                } catch (java.lang.SecurityException decompiledCaughtParameter7) {
                  decompiledCaughtException = decompiledCaughtParameter7;
                  var6_ref7 = (SecurityException) (Object) decompiledCaughtException;
                  param0.writeByte(true, -17);
                } catch (java.io.IOException decompiledCaughtParameter8) {
                  decompiledCaughtException = decompiledCaughtParameter8;
                  var6_ref8 = (IOException) (Object) decompiledCaughtException;
                  param0.writeByte(true, -18);
                } catch (java.lang.NullPointerException decompiledCaughtParameter9) {
                  decompiledCaughtException = decompiledCaughtParameter9;
                  var6_ref9 = (NullPointerException) (Object) decompiledCaughtException;
                  param0.writeByte(true, -19);
                } catch (java.lang.Exception decompiledCaughtParameter10) {
                  decompiledCaughtException = decompiledCaughtParameter10;
                  var6_ref10 = (Exception) (Object) decompiledCaughtException;
                  param0.writeByte(true, -20);
                } catch (java.lang.Throwable decompiledCaughtParameter11) {
                  decompiledCaughtException = decompiledCaughtParameter11;
                  var6_ref11 = decompiledCaughtException;
                  param0.writeByte(true, -21);
                }
              } else {
                param0.writeByte(true, var17.field_n[var5]);
              }
            }
            param0.appendCrc32(var4, (byte) -101);
            var17.unlink(false);
            return;
          } catch (java.lang.RuntimeException decompiledCaughtParameter12) {
            decompiledCaughtException = decompiledCaughtParameter12;
            var2 = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_69_0 = var2;
            stackIn_69_1 = new StringBuilder().append("ke.C(");
            if (param0 == null) {
              stackIn_70_2 = "null";
            } else {
              stackIn_70_2 = "{...}";
            }
            throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_69_0), ((StringBuilder) (Object) stackIn_69_1).append(stackIn_70_2).append(',').append(param1).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    abstract void resetTiming(int param0);

    static {
        field_a = "Service unavailable";
        field_c = "Watch how the green player lets the rock start rolling, but intercepts it before it actually falls.";
        field_b = new int[5];
    }
}
