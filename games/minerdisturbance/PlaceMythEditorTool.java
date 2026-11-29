/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

final class PlaceMythEditorTool implements MineEditorAction {
    static int field_a;
    static int field_b;
    static String field_d;
    static Sprite[] field_e;
    static MineHintHistory field_c;

    public static void clearStaticReferences(int param0) {
        field_e = null;
        field_c = null;
        if (param0 != 2) {
          field_c = (MineHintHistory) null;
        }
        field_d = null;
    }

    final static void writeReflectionCheckResults(byte param0, CipherPacketBuffer param1) {
        try {
          int var5 = 0;
          int var10_int = 0;
          RuntimeException stackIn_70_0 = null;
          StringBuilder stackIn_70_1 = null;
          String stackIn_71_2 = null;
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
          var12 = MinerDisturbance.field_ab;
          try {
            var13 = (ReflectionCheckRequest) (StatefulWidgetRenderer.field_t.beginForward(105));
            var17 = var13;
            if (param0 != 119) {
              field_e = (Sprite[]) null;
            }
            if (var17 == null) {
              return;
            }
            var3 = 0;
            for (var4 = 0; var4 < var17.field_y; var4++) {
              if (var13.field_r[var4] != null) {
                if (var13.field_r[var4].status == 2) {
                  var13.field_w[var4] = -5;
                }
                if (var13.field_r[var4].status == 0) {
                  var3 = 1;
                }
              }
              if (null != var13.field_q[var4]) {
                if (var13.field_q[var4].status == 2) {
                  var13.field_w[var4] = -6;
                }
                if (0 == var13.field_q[var4].status) {
                  var3 = 1;
                }
              }
            }
            if (var3 != 0) {
              return;
            }
            var4 = param1.position;
            param1.writeInt((byte) 107, var17.field_n);
            for (var5 = 0; var17.field_y > var5; var5++) {
              if (0 != var17.field_w[var5]) {
                param1.writeByte(var17.field_w[var5], 25564);
              } else {
                try {
                  var6_int = var17.field_s[var5];
                  if (var6_int != 0) {
                    if (var6_int != 1) {
                      if (var6_int == 2) {
                        var15 = (java.lang.reflect.Field) (var17.field_r[var5].result);
                        var8 = var15.getModifiers();
                        param1.writeByte(0, 25564);
                        param1.writeInt((byte) 95, var8);
                      }
                    } else {
                      var16_ref = (java.lang.reflect.Field) (var17.field_r[var5].result);
                      var19 = var16_ref;
                      var19.setInt((Object) null, var17.field_p[var5]);
                      param1.writeByte(0, 25564);
                    }
                  } else {
                    var26 = (java.lang.reflect.Field) (var17.field_r[var5].result);
                    var8 = var26.getInt((Object) null);
                    param1.writeByte(0, 25564);
                    param1.writeInt((byte) 120, var8);
                  }
                  if (var6_int == 3) {
                    var28 = (java.lang.reflect.Method) (var17.field_q[var5].result);
                    var25 = var17.field_v[var5];
                    var9 = new Object[var25.length];
                    for (var10_int = 0; var10_int < var25.length; var10_int++) {
                      var11 = new ObjectInputStream((InputStream) ((Object) new ByteArrayInputStream(var25[var10_int])));
                      var9[var10_int] = var11.readObject();
                    }
                    var10 = var28.invoke((Object) null, var9);
                    if (var10 == null) {
                      param1.writeByte(0, 25564);
                    } else if (var10 instanceof Number) {
                      param1.writeByte(1, 25564);
                      param1.writeLong(-1, ((Number) (var10)).longValue());
                    } else if (!(var10 instanceof String)) {
                      param1.writeByte(4, 25564);
                    } else {
                      param1.writeByte(2, 25564);
                      param1.writeString(23446, (String) (var10));
                    }
                  } else {
                    if (var6_int == 4) {
                      var27 = (java.lang.reflect.Method) (var17.field_q[var5].result);
                      var8Lifetime1 = var27.getModifiers();
                      param1.writeByte(0, 25564);
                      param1.writeInt((byte) 108, var8Lifetime1);
                    }
                  }
                } catch (java.lang.ClassNotFoundException decompiledCaughtParameter0) {
                  decompiledCaughtException = decompiledCaughtParameter0;
                  var6 = (ClassNotFoundException) (Object) decompiledCaughtException;
                  param1.writeByte(-10, 25564);
                } catch (java.io.InvalidClassException decompiledCaughtParameter1) {
                  decompiledCaughtException = decompiledCaughtParameter1;
                  var6_ref = (InvalidClassException) (Object) decompiledCaughtException;
                  param1.writeByte(-11, 25564);
                } catch (java.io.StreamCorruptedException decompiledCaughtParameter2) {
                  decompiledCaughtException = decompiledCaughtParameter2;
                  var6_ref2 = (StreamCorruptedException) (Object) decompiledCaughtException;
                  param1.writeByte(-12, 25564);
                } catch (java.io.OptionalDataException decompiledCaughtParameter3) {
                  decompiledCaughtException = decompiledCaughtParameter3;
                  var6_ref3 = (OptionalDataException) (Object) decompiledCaughtException;
                  param1.writeByte(-13, param0 ^ 25515);
                } catch (java.lang.IllegalAccessException decompiledCaughtParameter4) {
                  decompiledCaughtException = decompiledCaughtParameter4;
                  var6_ref4 = (IllegalAccessException) (Object) decompiledCaughtException;
                  param1.writeByte(-14, 25564);
                } catch (java.lang.IllegalArgumentException decompiledCaughtParameter5) {
                  decompiledCaughtException = decompiledCaughtParameter5;
                  var6_ref5 = (IllegalArgumentException) (Object) decompiledCaughtException;
                  param1.writeByte(-15, 25564);
                } catch (java.lang.reflect.InvocationTargetException decompiledCaughtParameter6) {
                  decompiledCaughtException = decompiledCaughtParameter6;
                  var6_ref6 = (java.lang.reflect.InvocationTargetException) (Object) decompiledCaughtException;
                  param1.writeByte(-16, 25564);
                } catch (java.lang.SecurityException decompiledCaughtParameter7) {
                  decompiledCaughtException = decompiledCaughtParameter7;
                  var6_ref7 = (SecurityException) (Object) decompiledCaughtException;
                  param1.writeByte(-17, 25564);
                } catch (java.io.IOException decompiledCaughtParameter8) {
                  decompiledCaughtException = decompiledCaughtParameter8;
                  var6_ref8 = (IOException) (Object) decompiledCaughtException;
                  param1.writeByte(-18, param0 + 25445);
                } catch (java.lang.NullPointerException decompiledCaughtParameter9) {
                  decompiledCaughtException = decompiledCaughtParameter9;
                  var6_ref9 = (NullPointerException) (Object) decompiledCaughtException;
                  param1.writeByte(-19, 25564);
                } catch (java.lang.Exception decompiledCaughtParameter10) {
                  decompiledCaughtException = decompiledCaughtParameter10;
                  var6_ref10 = (Exception) (Object) decompiledCaughtException;
                  param1.writeByte(-20, 25564);
                } catch (java.lang.Throwable decompiledCaughtParameter11) {
                  decompiledCaughtException = decompiledCaughtParameter11;
                  var6_ref11 = decompiledCaughtException;
                  param1.writeByte(-21, 25564);
                }
              }
            }
            param1.appendCrc32(-84, var4);
            var17.unlink(param0 - 85);
            return;
          } catch (java.lang.RuntimeException decompiledCaughtParameter12) {
            decompiledCaughtException = decompiledCaughtParameter12;
            var2 = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_70_0 = var2;
            stackIn_70_1 = new StringBuilder().append("pj.C(").append(param0).append(',');
            if (param1 == null) {
              stackIn_71_2 = "null";
            } else {
              stackIn_71_2 = "{...}";
            }
            throw DelimitedTextField.wrapClientException((Throwable) ((Object) stackIn_70_0), ((StringBuilder) (Object) stackIn_70_1).append(stackIn_71_2).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    public final void activateEditorAction(boolean param0) {
        PlaceGoldOreEditorTool.field_a = 4;
        SecondaryNodeHashTable.field_g = 9;
        if (param0) {
          ResourceArchive var3 = (ResourceArchive) null;
          PlaceMythEditorTool.loadPalettedBitmapFontById(106, 69, (ResourceArchive) null, 17, (ResourceArchive) null);
        }
    }

    public final String getEditorActionLabel(byte param0) {
        int var2 = -73 % ((param0 + 33) / 62);
        return "Add Myth";
    }

    final static void requestFullscreenAndShowStatus(boolean param0, byte param1) {
        int var2;
        int var3;
        var3 = MinerDisturbance.field_ab;
        if (field_a > 0) {
          if (null == CachedArchiveSource.field_o) {
            MineMenuInitialization.field_d = ContactListEntry.createFullscreenFocusCanvas((byte) -124, 640, 0, 480, 0, ClientPlatformState.field_a);
          } else {
            MineMenuInitialization.field_d = CachedArchiveSource.field_o.enterFullscreen((byte) -70);
            ClearRockEditorTool.notifyBrowserResizeState((byte) -128, 2);
          }
          if (null != MineMenuInitialization.field_d) {
            var2 = 2;
            CanvasSupport.attachCanvasInputListeners((byte) -13, MineMenuInitialization.field_d);
          } else {
            var2 = 3;
          }
        } else {
          var2 = (!IncomingGamePacketState.isGuestSession(false)) ? 1 : 0;
        }
        if (param1 > -117) {
          return;
        }
        if (CachedArchiveSource.field_o == null &&
          ArchiveRequest.field_w) {
          GuestPlayConfirmationForm.showClientNotice(126, param0, var2);
        }
    }

    final static PalettedBitmapFont loadPalettedBitmapFontById(int param0, int param1, ResourceArchive param2, int param3, ResourceArchive param4) {
        RuntimeException var5 = null;
        PalettedBitmapFont stackIn_6_0 = null;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != -10) {
            field_a = 81;
          }
          if (!Bzip2State.decodeSpriteSheetFromArchive(param3, 258, param1, param2)) {
            return null;
          }
          stackIn_6_0 = GameTextResources.buildDecodedSpriteBitmapFont(param4.getFile(false, param1, param3), param0 - 6623);
          return stackIn_6_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_9_0 = var5;
          stackIn_9_1 = new StringBuilder().append("pj.E(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          stackIn_12_1 = ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(')').toString());
        }
    }

    static {
        field_d = "Invalid password.";
    }
}
