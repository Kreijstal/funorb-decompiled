/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

final class CheckboxWidget extends InteractiveWidget {
    static RgbSprite field_M;
    static boolean[][] field_J;
    static QuickChatPhraseRepository field_O;
    private static String field_N;
    static int[] field_L;
    static IndexedSprite[] field_I;
    static RgbSprite field_K;

    private CheckboxWidget(String param0, WidgetRenderer param1, WidgetEventListener param2) {
        super(param0, param1, param2);
        try {
          this.field_l = MutableModelMesh.field_Q.field_h;
        } catch (RuntimeException runtimeException) {
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) runtimeException), "nc.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    final void activateFromInput(int param0, int param1, int param2, int param3) {
        this.field_A = !this.field_A ? true : false;
        super.activateFromInput(param0, param1, param2, param3);
    }

    private CheckboxWidget(String param0, WidgetEventListener param1) {
        this(param0, MutableModelMesh.field_Q.field_b, param1);
        try {
          this.field_l = MutableModelMesh.field_Q.field_h;
        } catch (RuntimeException runtimeException) {
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) runtimeException), "nc.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    CheckboxWidget(String param0, WidgetEventListener param1, boolean param2) {
        this(param0, param1);
        try {
          this.field_A = param2 ? true : false;
        } catch (RuntimeException runtimeException) {
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) runtimeException), "nc.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ')');
        }
    }

    final static void writeReflectionCheckResults(byte param0, BitPacketBuffer param1) {
        try {
          int var6 = 0;
          int var11_int = 0;
          RuntimeException stackIn_66_0 = null;
          StringBuilder stackIn_66_1 = null;
          String stackIn_67_2 = null;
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
          PendingReflectionCheck var14 = null;
          Object var16 = null;
          Object var17 = null;
          Object var18 = null;
          java.lang.reflect.Field var18_ref = null;
          PendingReflectionCheck var19 = null;
          java.lang.reflect.Field var20 = null;
          Object var22 = null;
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
          var22 = null;
          var23 = null;
          var13 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
          try {
            var14 = (PendingReflectionCheck) (AgeValidator.field_t.beginForward(-11151));
            var19 = var14;
            if (var19 == null) {
              return;
            }
            var4 = 108 / ((11 - param0) / 33);
            var3 = 0;
            for (var5 = 0; var19.field_r > var5; var5++) {
              if (var14.field_n[var5] != null) {
                if (var14.field_n[var5].status == 2) {
                  var14.field_p[var5] = -5;
                }
                if (var14.field_n[var5].status == 0) {
                  var3 = 1;
                }
              }
              if (null != var14.field_o[var5]) {
                if (var14.field_o[var5].status == 2) {
                  var14.field_p[var5] = -6;
                }
                if (var14.field_o[var5].status == 0) {
                  var3 = 1;
                }
              }
            }
            if (var3 != 0) {
              return;
            }
            var5 = param1.position;
            param1.writeInt(var19.field_l, (byte) 121);
            for (var6 = 0; var19.field_r > var6; var6++) {
              if (var19.field_p[var6] != 0) {
                param1.writeByte(var19.field_p[var6], (byte) -125);
              } else {
                try {
                  var7_int = var19.field_j[var6];
                  if (var7_int == 0) {
                    var28 = (java.lang.reflect.Field) (var19.field_n[var6].result);
                    var9 = var28.getInt((Object) null);
                    param1.writeByte(0, (byte) -122);
                    param1.writeInt(var9, (byte) 115);
                  } else {
                    if (var7_int != 1) {
                      if (var7_int == 2) {
                        var27 = (java.lang.reflect.Field) (var19.field_n[var6].result);
                        var9 = var27.getModifiers();
                        param1.writeByte(0, (byte) -87);
                        param1.writeInt(var9, (byte) 115);
                      }
                    } else {
                      var18_ref = (java.lang.reflect.Field) (var19.field_n[var6].result);
                      var20 = var18_ref;
                      var20.setInt((Object) null, var19.field_w[var6]);
                      param1.writeByte(0, (byte) -118);
                    }
                  }
                  if (var7_int == 3) {
                    var29 = (java.lang.reflect.Method) (var19.field_o[var6].result);
                    var26 = var19.field_t[var6];
                    var10 = new Object[var26.length];
                    for (var11_int = 0; var26.length > var11_int; var11_int++) {
                      var12 = new ObjectInputStream((InputStream) ((Object) new ByteArrayInputStream(var26[var11_int])));
                      var10[var11_int] = var12.readObject();
                    }
                    var11 = var29.invoke((Object) null, var10);
                    if (var11 == null) {
                      param1.writeByte(0, (byte) -110);
                    } else if (var11 instanceof Number) {
                      param1.writeByte(1, (byte) -116);
                      param1.writeLong(((Number) (var11)).longValue(), (byte) 122);
                    } else if (!(var11 instanceof String)) {
                      param1.writeByte(4, (byte) -114);
                    } else {
                      param1.writeByte(2, (byte) -121);
                      param1.writeString((String) (var11), -1);
                    }
                  } else {
                    if (var7_int == 4) {
                      var30 = (java.lang.reflect.Method) (var19.field_o[var6].result);
                      var9Lifetime1 = var30.getModifiers();
                      param1.writeByte(0, (byte) -122);
                      param1.writeInt(var9Lifetime1, (byte) -23);
                    }
                  }
                } catch (java.lang.ClassNotFoundException decompiledCaughtParameter0) {
                  decompiledCaughtException = decompiledCaughtParameter0;
                  var7 = (ClassNotFoundException) (Object) decompiledCaughtException;
                  param1.writeByte(-10, (byte) -105);
                } catch (java.io.InvalidClassException decompiledCaughtParameter1) {
                  decompiledCaughtException = decompiledCaughtParameter1;
                  var7_ref = (InvalidClassException) (Object) decompiledCaughtException;
                  param1.writeByte(-11, (byte) -108);
                } catch (java.io.StreamCorruptedException decompiledCaughtParameter2) {
                  decompiledCaughtException = decompiledCaughtParameter2;
                  var7_ref2 = (StreamCorruptedException) (Object) decompiledCaughtException;
                  param1.writeByte(-12, (byte) -113);
                } catch (java.io.OptionalDataException decompiledCaughtParameter3) {
                  decompiledCaughtException = decompiledCaughtParameter3;
                  var7_ref3 = (OptionalDataException) (Object) decompiledCaughtException;
                  param1.writeByte(-13, (byte) -126);
                } catch (java.lang.IllegalAccessException decompiledCaughtParameter4) {
                  decompiledCaughtException = decompiledCaughtParameter4;
                  var7_ref4 = (IllegalAccessException) (Object) decompiledCaughtException;
                  param1.writeByte(-14, (byte) -109);
                } catch (java.lang.IllegalArgumentException decompiledCaughtParameter5) {
                  decompiledCaughtException = decompiledCaughtParameter5;
                  var7_ref5 = (IllegalArgumentException) (Object) decompiledCaughtException;
                  param1.writeByte(-15, (byte) -128);
                } catch (java.lang.reflect.InvocationTargetException decompiledCaughtParameter6) {
                  decompiledCaughtException = decompiledCaughtParameter6;
                  var7_ref6 = (java.lang.reflect.InvocationTargetException) (Object) decompiledCaughtException;
                  param1.writeByte(-16, (byte) -102);
                } catch (java.lang.SecurityException decompiledCaughtParameter7) {
                  decompiledCaughtException = decompiledCaughtParameter7;
                  var7_ref7 = (SecurityException) (Object) decompiledCaughtException;
                  param1.writeByte(-17, (byte) -109);
                } catch (java.io.IOException decompiledCaughtParameter8) {
                  decompiledCaughtException = decompiledCaughtParameter8;
                  var7_ref8 = (IOException) (Object) decompiledCaughtException;
                  param1.writeByte(-18, (byte) -82);
                } catch (java.lang.NullPointerException decompiledCaughtParameter9) {
                  decompiledCaughtException = decompiledCaughtParameter9;
                  var7_ref9 = (NullPointerException) (Object) decompiledCaughtException;
                  param1.writeByte(-19, (byte) -84);
                } catch (java.lang.Exception decompiledCaughtParameter10) {
                  decompiledCaughtException = decompiledCaughtParameter10;
                  var7_ref10 = (Exception) (Object) decompiledCaughtException;
                  param1.writeByte(-20, (byte) -107);
                } catch (java.lang.Throwable decompiledCaughtParameter11) {
                  decompiledCaughtException = decompiledCaughtParameter11;
                  var7_ref11 = decompiledCaughtException;
                  param1.writeByte(-21, (byte) -98);
                }
              }
            }
            param1.appendCrc32(var5, (byte) -57);
            var19.unlink(-16175);
            return;
          } catch (java.lang.RuntimeException decompiledCaughtParameter12) {
            decompiledCaughtException = decompiledCaughtParameter12;
            var2 = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_66_0 = var2;
            stackIn_66_1 = new StringBuilder().append("nc.B(").append(param0).append(',');
            if (param1 == null) {
              stackIn_67_2 = "null";
            } else {
              stackIn_67_2 = "{...}";
            }
            throw TextButtonPainter.wrapClientException((Throwable) ((Object) stackIn_66_0), ((StringBuilder) (Object) stackIn_66_1).append(stackIn_67_2).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final static EmailValidationError validateEmailDomainLabel(String param0, byte param1) {
        int var3 = 0;
        int var2_int = 0;
        int var4 = 0;
        int var5 = 0;
        EmailValidationError stackIn_5_0 = null;
        EmailValidationError stackIn_8_0 = null;
        EmailValidationError stackIn_18_0 = null;
        EmailValidationError stackIn_22_0 = null;
        RuntimeException stackIn_27_0 = null;
        StringBuilder stackIn_27_1 = null;
        String stackIn_28_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        var5 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        try {
          var2_int = param0.length();
          if (param1 != -33) {
            field_L = (int[]) null;
          }
          if (var2_int == 0) {
            stackIn_5_0 = OutgoingClientTraffic.field_e;
            return stackIn_5_0;
          }
          if (var2_int > 63) {
            stackIn_8_0 = StartupMeshMaterial.field_f;
            return stackIn_8_0;
          }
          for (var3 = 0; var3 < var2_int; var3++) {
            var4 = param0.charAt(var3);
            if (45 == var4) {
              if (0 == var3 ||
                -1 + var2_int == var3) {
                stackIn_18_0 = LabeledWidgetContainer.field_H;
                return stackIn_18_0;
              }
            } else {
              if (-1 == field_N.indexOf(var4)) {
                stackIn_22_0 = LabeledWidgetContainer.field_H;
                return stackIn_22_0;
              }
            }
          }
          return null;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_27_0 = var2;
          stackIn_27_1 = new StringBuilder().append("nc.C(");
          if (param0 == null) {
            stackIn_28_2 = "null";
          } else {
            stackIn_28_2 = "{...}";
          }
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) stackIn_27_0), ((StringBuilder) (Object) stackIn_27_1).append(stackIn_28_2).append(',').append(param1).append(')').toString());
        }
    }

    final static void showAccountDialog(String param0, boolean param1, byte param2) {
        MouseWheelInput.field_c = true;
        if (param2 <= 71) {
          return;
        }
        try {
          CursorBackedSecondaryDeque.field_b = param1;
          WeightedReferenceCache.field_a = new ProgressMessageDialog(PcmResampler.field_c, AccountAndArchiveServices.field_e, param0, AppletSessionSupport.field_a, CursorBackedSecondaryDeque.field_b);
          PcmResampler.field_c.showDialog((byte) -110, (UiWidget) (WeightedReferenceCache.field_a));
        } catch (RuntimeException runtimeException) {
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) runtimeException), "nc.A(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ')');
        }
    }

    public static void clearStaticReferences(byte param0) {
        field_J = (boolean[][]) null;
        field_N = null;
        field_K = null;
        if (param0 < 31) {
          return;
        }
        field_L = null;
        field_I = null;
        field_M = null;
        field_O = null;
    }

    static {
        field_N = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
        field_L = new int[]{68, 39, 33, 23, 28, 0, 0, 0, 0, 0, 0, 127, 0, 69, 62, 60, 65, 128, 130, 25, 25, 25, 65, 36, 52, 59, 25, 58, 25, 58, 25, 0, 0, 0, 0, 68, 0, 0, 39, 33, 16, 0, 0, 0, 0, 0, 0, 42, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 5, 25, 25, 25, 65, 36, 52, 59, 25, 58, 25, 58, 25};
        field_J = new boolean[][]{new boolean[]{true, true, true, false}, new boolean[]{true, true, true, false}, new boolean[]{true, true, true, false}, new boolean[]{true, false, true, true}, new boolean[]{true, false, true, true}, new boolean[]{true, false, true, true}, new boolean[]{true, true, true, true}, new boolean[]{true, true, true, true}, new boolean[]{true, true, true, true}};
    }
}
