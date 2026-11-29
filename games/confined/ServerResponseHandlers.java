/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

final class ServerResponseHandlers {
    static String field_b;
    static int field_a;

    final static void resetOpeningStory(int param0) {
        if (param0 >= -86) {
          field_a = 92;
        }
        StandardContentDialog.field_tb = 0;
        StartupLogoMesh.field_f = new AnimatedStoryPanel(0);
        DelayedServerPacket.field_u = PrimaryNodeDeque.field_c;
        KeyboardInput.field_f = -1;
    }

    final static void handleHighscoreResponsePacket(int param0) {
        int var8_int = 0;
        String[][] dupTemp$0 = null;
        long[][] dupTemp$1 = null;
        int[][] dupTemp$2 = null;
        int var19 = 0;
        int incrementValue$3 = 0;
        int incrementValue$4 = 0;
        int incrementValue$5 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        int var2 = 0;
        int var3 = 0;
        HighscoresRequest var4 = null;
        long var4_long = 0L;
        int var5 = 0;
        int var6 = 0;
        HighscoreSubmissionRequest var6_ref_bj = null;
        int var7 = 0;
        String[][] var8 = null;
        String[][] var9 = null;
        long[][] var10 = null;
        int[][] var11 = null;
        int var12 = 0;
        int var13 = 0;
        int var14 = 0;
        int var15 = 0;
        int var16 = 0;
        int var17 = 0;
        int var18 = 0;
        int var20 = 0;
        String var21 = null;
        long var22 = 0L;
        int var24 = 0;
        int var25 = 0;
        int var26 = 0;
        CipherPacketBuffer var28 = null;
        int var3Lifetime1;
        int var25Lifetime1;
        int var25Lifetime2;
        var26 = Confined.field_J ? 1 : 0;
        try {
          if (param0 != -10964) {
            field_b = (String) null;
          }
          var28 = QuickChatParameterType.field_c;
          var2 = var28.readUnsignedByte(32);
          if (var2 == 0) {
            var3 = var28.readUnsignedShort((byte) 25);
            var4 = (HighscoresRequest) (RichTextWidget.field_T.beginForward(86));
            while (var4 != null) {
              if (var3 != var4.field_w) {
                var4 = (HighscoresRequest) (RichTextWidget.field_T.nextForward(2123));
                continue;
              }
              break;
            }
            if (var4 == null) {
              ProjectedBeam.closeAccountConnection(117);
              return;
            }
            var5 = var28.readUnsignedByte(32);
            if (var5 != 0) {
              var6 = var4.field_o;
              AccountServiceResult.field_e[0].field_a = false;
              AccountServiceResult.field_e[0].field_g = ConfirmedEmailAvailabilityValidator.field_m;
              var7 = var4.field_s;
              AccountServiceResult.field_e[0].field_b = null;
              for (var8_int = 1; var8_int < var5; var8_int++) {
                AccountServiceResult.field_e[var8_int].field_g = var28.readString(true);
                AccountServiceResult.field_e[var8_int].field_a = false;
                if (var28.readUnsignedByte(param0 + 10996) != 1) {
                  AccountServiceResult.field_e[var8_int].field_b = null;
                } else {
                  AccountServiceResult.field_e[var8_int].field_b = var28.readString(true);
                }
              }
              dupTemp$0 = new String[3][var6];
              var4.field_u = dupTemp$0;
              var8 = dupTemp$0;
              var9 = new String[3][var6];
              dupTemp$1 = new long[3][var6];
              var4.field_p = dupTemp$1;
              var10 = dupTemp$1;
              dupTemp$2 = new int[3][var6 * var7];
              var4.field_q = dupTemp$2;
              var11 = dupTemp$2;
              var12 = 0;
              var13 = 0;
              var14 = 0;
              var15 = 0;
              var16 = 0;
              var17 = 0;
              var18 = var28.readUnsignedByte(32);
              if (var18 > 0) {
                for (var19 = 0; var18 > var19; var19++) {
                  var20 = var28.readUnsignedByte(32);
                  var21 = AccountServiceResult.field_e[var20].field_g;
                  var22 = var28.readLong((byte) -68);
                  var24 = var28.position;
                  if (var19 < var6) {
                    var8[0][var12] = var21;
                    var9[0][var12] = AccountServiceResult.field_e[var20].field_b;
                    var10[0][var12] = var22;
                    for (var25 = 0; var7 > var25; var25++) {
                      incrementValue$3 = var15;
                      var15++;
                      var11[0][incrementValue$3] = var28.readInt((byte) 52);
                    }
                    var12++;
                  }
                  if (var21 != null &&
                    AccountAndLogoSupport.matchesLocalDisplayName(var21, 61)) {
                    var8[1][var13] = ConfirmedEmailAvailabilityValidator.field_m;
                    var9[1][var13] = null;
                    var10[1][var13] = var22;
                    var28.position = var24;
                    var13++;
                    for (var25Lifetime1 = 0; var7 > var25Lifetime1; var25Lifetime1++) {
                      incrementValue$4 = var16;
                      var16++;
                      var11[1][incrementValue$4] = var28.readInt((byte) 37);
                    }
                  }
                  if (var14 < var6 &&
                    !AccountServiceResult.field_e[var20].field_a) {
                    AccountServiceResult.field_e[var20].field_a = true;
                    var8[2][var14] = var21;
                    var9[2][var14] = AccountServiceResult.field_e[var20].field_b;
                    var10[2][var14] = var22;
                    var14++;
                    var28.position = var24;
                    for (var25Lifetime2 = 0; var7 > var25Lifetime2; var25Lifetime2++) {
                      incrementValue$5 = var17;
                      var17++;
                      var11[2][incrementValue$5] = var28.readInt((byte) 100);
                    }
                  }
                }
              }
            }
            var4.field_t = true;
            var4.unlink(true);
            return;
          }
          if (1 == var2) {
            var3Lifetime1 = var28.readUnsignedShort((byte) 25);
            var4_long = var28.readLong((byte) -68);
            var6_ref_bj = (HighscoreSubmissionRequest) (MatchingFieldValidator.field_k.beginForward(82));
            while (var6_ref_bj != null) {
              if (var6_ref_bj.field_p != var3Lifetime1) {
                var6_ref_bj = (HighscoreSubmissionRequest) (MatchingFieldValidator.field_k.nextForward(2123));
                continue;
              }
              break;
            }
            if (var6_ref_bj == null) {
              ProjectedBeam.closeAccountConnection(108);
              return;
            }
            var6_ref_bj.field_v = var4_long;
            var6_ref_bj.unlink(true);
            return;
          }
          ShockwaveBlast.reportClientError("HS1: " + AccountDiagnosticsAndInterfaceResources.formatIncomingPacketDiagnostics(param0 ^ -10970), true, (Throwable) null);
          ProjectedBeam.closeAccountConnection(102);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) var1), "md.C(" + param0 + ')');
        }
    }

    final static void writeReflectionCheckReplies(CipherPacketBuffer param0, byte param1) {
        try {
          int var5 = 0;
          int var10_int = 0;
          RuntimeException stackIn_68_0 = null;
          StringBuilder stackIn_68_1 = null;
          String stackIn_69_2 = null;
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
          Object var22 = null;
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
          var22 = null;
          var23 = null;
          var12 = Confined.field_J ? 1 : 0;
          try {
            var13 = (ReflectionCheckRequest) (BasicMine.field_cb.beginForward(26));
            var17 = var13;
            if (var17 == null) {
              return;
            }
            var3 = 0;
            for (var4 = 0; var4 < var17.field_r; var4++) {
              if (null != var13.field_m[var4]) {
                if (var13.field_m[var4].status == 2) {
                  var13.field_u[var4] = -5;
                }
                if (var13.field_m[var4].status == 0) {
                  var3 = 1;
                }
              }
              if (null != var13.field_q[var4]) {
                if (var13.field_q[var4].status == 2) {
                  var13.field_u[var4] = -6;
                }
                if (var13.field_q[var4].status == 0) {
                  var3 = 1;
                }
              }
            }
            if (var3 != 0) {
              return;
            }
            var4 = param0.position;
            param0.writeInt(-116, var17.field_t);
            for (var5 = 0; var5 < var17.field_r; var5++) {
              if (0 == var17.field_u[var5]) {
                try {
                  var6_int = var17.field_o[var5];
                  if (var6_int != 0) {
                    if (var6_int == 1) {
                      var16_ref = (java.lang.reflect.Field) (var17.field_m[var5].result);
                      var20 = var16_ref;
                      var20.setInt((Object) null, var17.field_v[var5]);
                      param0.writeByte(94, 0);
                    } else {
                      if (var6_int == 2) {
                        var28 = (java.lang.reflect.Field) (var17.field_m[var5].result);
                        var8 = var28.getModifiers();
                        param0.writeByte(117, 0);
                        param0.writeInt(-121, var8);
                      }
                    }
                  } else {
                    var27 = (java.lang.reflect.Field) (var17.field_m[var5].result);
                    var8 = var27.getInt((Object) null);
                    param0.writeByte(120, 0);
                    param0.writeInt(-110, var8);
                  }
                  if (var6_int == 3) {
                    var29 = (java.lang.reflect.Method) (var17.field_q[var5].result);
                    var26 = var17.field_s[var5];
                    var9 = new Object[var26.length];
                    for (var10_int = 0; var26.length > var10_int; var10_int++) {
                      var11 = new ObjectInputStream((InputStream) ((Object) new ByteArrayInputStream(var26[var10_int])));
                      var9[var10_int] = var11.readObject();
                    }
                    var10 = var29.invoke((Object) null, var9);
                    if (var10 == null) {
                      param0.writeByte(96, 0);
                    } else if (var10 instanceof Number) {
                      param0.writeByte(104, 1);
                      param0.writeLong(((Number) (var10)).longValue(), (byte) 110);
                    } else if (!(var10 instanceof String)) {
                      param0.writeByte(94, 4);
                    } else {
                      param0.writeByte(102, 2);
                      param0.writeString((String) (var10), -67);
                    }
                  } else {
                    if (4 == var6_int) {
                      var30 = (java.lang.reflect.Method) (var17.field_q[var5].result);
                      var8Lifetime1 = var30.getModifiers();
                      param0.writeByte(90, 0);
                      param0.writeInt(-126, var8Lifetime1);
                    }
                  }
                } catch (java.lang.ClassNotFoundException decompiledCaughtParameter0) {
                  decompiledCaughtException = decompiledCaughtParameter0;
                  var6 = (ClassNotFoundException) (Object) decompiledCaughtException;
                  param0.writeByte(95, -10);
                } catch (java.io.InvalidClassException decompiledCaughtParameter1) {
                  decompiledCaughtException = decompiledCaughtParameter1;
                  var6_ref = (InvalidClassException) (Object) decompiledCaughtException;
                  param0.writeByte(100, -11);
                } catch (java.io.StreamCorruptedException decompiledCaughtParameter2) {
                  decompiledCaughtException = decompiledCaughtParameter2;
                  var6_ref2 = (StreamCorruptedException) (Object) decompiledCaughtException;
                  param0.writeByte(103, -12);
                } catch (java.io.OptionalDataException decompiledCaughtParameter3) {
                  decompiledCaughtException = decompiledCaughtParameter3;
                  var6_ref3 = (OptionalDataException) (Object) decompiledCaughtException;
                  param0.writeByte(88, -13);
                } catch (java.lang.IllegalAccessException decompiledCaughtParameter4) {
                  decompiledCaughtException = decompiledCaughtParameter4;
                  var6_ref4 = (IllegalAccessException) (Object) decompiledCaughtException;
                  param0.writeByte(100, -14);
                } catch (java.lang.IllegalArgumentException decompiledCaughtParameter5) {
                  decompiledCaughtException = decompiledCaughtParameter5;
                  var6_ref5 = (IllegalArgumentException) (Object) decompiledCaughtException;
                  param0.writeByte(103, -15);
                } catch (java.lang.reflect.InvocationTargetException decompiledCaughtParameter6) {
                  decompiledCaughtException = decompiledCaughtParameter6;
                  var6_ref6 = (java.lang.reflect.InvocationTargetException) (Object) decompiledCaughtException;
                  param0.writeByte(114, -16);
                } catch (java.lang.SecurityException decompiledCaughtParameter7) {
                  decompiledCaughtException = decompiledCaughtParameter7;
                  var6_ref7 = (SecurityException) (Object) decompiledCaughtException;
                  param0.writeByte(93, -17);
                } catch (java.io.IOException decompiledCaughtParameter8) {
                  decompiledCaughtException = decompiledCaughtParameter8;
                  var6_ref8 = (IOException) (Object) decompiledCaughtException;
                  param0.writeByte(115, -18);
                } catch (java.lang.NullPointerException decompiledCaughtParameter9) {
                  decompiledCaughtException = decompiledCaughtParameter9;
                  var6_ref9 = (NullPointerException) (Object) decompiledCaughtException;
                  param0.writeByte(106, -19);
                } catch (java.lang.Exception decompiledCaughtParameter10) {
                  decompiledCaughtException = decompiledCaughtParameter10;
                  var6_ref10 = (Exception) (Object) decompiledCaughtException;
                  param0.writeByte(125, -20);
                } catch (java.lang.Throwable decompiledCaughtParameter11) {
                  decompiledCaughtException = decompiledCaughtParameter11;
                  var6_ref11 = decompiledCaughtException;
                  param0.writeByte(97, -21);
                }
              } else {
                param0.writeByte(99, var17.field_u[var5]);
              }
            }
            if (param1 <= 125) {
              ServerResponseHandlers.clearStaticReferences((byte) 97);
            }
            param0.appendCrc32(26199, var4);
            var17.unlink(true);
            return;
          } catch (java.lang.RuntimeException decompiledCaughtParameter12) {
            decompiledCaughtException = decompiledCaughtParameter12;
            var2 = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_68_0 = var2;
            stackIn_68_1 = new StringBuilder().append("md.G(");
            if (param0 == null) {
              stackIn_69_2 = "null";
            } else {
              stackIn_69_2 = "{...}";
            }
            throw TextLineMetrics.wrapClientException((Throwable) ((Object) stackIn_68_0), ((StringBuilder) (Object) stackIn_68_1).append(stackIn_69_2).append(',').append(param1).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    public static void clearStaticReferences(byte param0) {
        int var1 = 84 % ((param0 - 33) / 48);
        field_b = null;
    }

    final static AccountTextValue getAccountIdentifierRequestValue(int param0) {
        if (param0 < 6) {
          ServerResponseHandlers.clearStaticReferences((byte) 101);
        }
        String var1 = RankingAndClientResources.getAccountServiceIdentifier(16);
        if (var1 != null &&
          var1.indexOf('@') >= 0) {
          var1 = "";
        }
        return new AccountTextValue(RankingAndClientResources.getAccountServiceIdentifier(16), HomingProjectile.hasAccountNameCheckSucceeded(50));
    }

    final static void handleProgressRecordResponse(byte param0) {
        int var7 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        int var2 = 0;
        int[] var3 = null;
        int[] var4 = null;
        CipherPacketBuffer var5 = null;
        int var6 = 0;
        int var8 = 0;
        int[] var10 = null;
        int[] var11 = null;
        ProgressSubmissionRequest var12 = null;
        CipherPacketBuffer var13 = null;
        ProgressMarkerRequest var14 = null;
        int[] var15 = null;
        Object var16 = null;
        ProgressMarkerRequest var16_ref = null;
        int[] var17 = null;
        var16 = null;
        var8 = Confined.field_J ? 1 : 0;
        try {
          if (param0 <= 85) {
            field_b = (String) null;
          }
          var13 = QuickChatParameterType.field_c;
          var2 = var13.readUnsignedByte(32);
          if (var2 == 0) {
            var11 = EntityShieldEffects.newEmptyProgressValues(16317);
            var17 = var11;
            var15 = var17;
            var3 = var15;
            var10 = var11;
            var4 = var10;
            var5 = var13;
            var6 = ((PacketBuffer) ((Object) var5)).readUnsignedByte(32);
            for (var7 = 0; var6 > var7; var7++) {
              var10[var7] = ((PacketBuffer) ((Object) var5)).readInt((byte) 61);
            }
            var16_ref = (ProgressMarkerRequest) (DebouncedFieldValidator.field_d.beginForward(-120));
            if (var16_ref == null) {
              ProjectedBeam.closeAccountConnection(105);
              return;
            }
            var16_ref.field_p = var3;
            var16_ref.field_s = var17[0];
            var16_ref.field_o = true;
            var16_ref.unlink(true);
            return;
          }
          if (1 == var2) {
            var12 = (ProgressSubmissionRequest) (DiskArchiveRequest.field_y.beginForward(-125));
            if (var12 == null) {
              ProjectedBeam.closeAccountConnection(118);
              return;
            }
            var12.unlink(true);
          } else {
            if (var2 != 2) {
              ShockwaveBlast.reportClientError("A1: " + AccountDiagnosticsAndInterfaceResources.formatIncomingPacketDiagnostics(10), true, (Throwable) null);
              ProjectedBeam.closeAccountConnection(122);
            } else {
              var14 = (ProgressMarkerRequest) (DebouncedFieldValidator.field_d.beginForward(121));
              if (var14 == null) {
                ProjectedBeam.closeAccountConnection(126);
                return;
              }
              var14.field_p = EntityShieldEffects.newEmptyProgressValues(16317);
              var14.field_o = true;
              var14.field_s = var14.field_p[0];
              var14.unlink(true);
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) var1), "md.B(" + param0 + ')');
        }
    }

    final static boolean shouldDrawInternalView(int param0) {
        boolean stackIn_7_0 = false;
        if (param0 >= -73) {
          ServerResponseHandlers.resetOpeningStory(-115);
        }
        stackIn_7_0 = (ConfirmedEmailAvailabilityValidator.field_n) && (!HighscoresRequest.field_v.field_B.field_z) && (HighscoresRequest.field_v.field_K == null);
        return stackIn_7_0;
    }

    static {
        field_b = "1 homing missile";
        field_a = 500;
    }
}
