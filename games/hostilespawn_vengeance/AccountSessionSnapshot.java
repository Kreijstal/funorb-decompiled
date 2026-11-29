/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

final class AccountSessionSnapshot {
    private int field_k;
    private String field_r;
    static LoginCredentialKind field_l;
    private long field_d;
    int field_e;
    String field_s;
    int field_i;
    static MissionMap field_a;
    static RgbSprite field_g;
    static RgbSprite field_j;
    static String field_h;
    static RgbSprite field_c;
    static String field_p;
    int[] field_o;
    int field_f;
    static int field_q;
    static RgbSprite[] field_m;
    static boolean[] field_b;
    private boolean field_n;

    final static void writeGameLoginPacket(LoginCredentials param0, byte param1, int param2, boolean param3, boolean param4) {
        RuntimeException stackIn_22_0 = null;
        StringBuilder stackIn_22_1 = null;
        String stackIn_23_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var5_int = 0;
        RuntimeException var5 = null;
        int var6 = 0;
        String var7 = null;
        try {
          MissionMusicFader.field_s[0] = AccountNameAndMenuSupport.field_b.nextInt();
          MissionMusicFader.field_s[1] = AccountNameAndMenuSupport.field_b.nextInt();
          MissionMusicFader.field_s[3] = (int)NetworkGameClient.field_y;
          MissionMusicFader.field_s[2] = (int)(NetworkGameClient.field_y >> 32);
          NightmareMissionScript.field_s.field_i = 0;
          NightmareMissionScript.field_s.writeInt(MissionMusicFader.field_s[0], param1 ^ -25324);
          NightmareMissionScript.field_s.writeInt(MissionMusicFader.field_s[1], param1 ^ -25324);
          if (param1 != -73) {
            return;
          }
          NightmareMissionScript.field_s.writeInt(MissionMusicFader.field_s[2], 25251);
          NightmareMissionScript.field_s.writeInt(MissionMusicFader.field_s[3], 25251);
          CheckboxWidgetRenderer.writeClientRandomSeed(24, NightmareMissionScript.field_s);
          NightmareMissionScript.field_s.writeShort((byte) -128, param2);
          param0.writeCredentials(NightmareMissionScript.field_s, -99);
          AccountRequestIdentifier.field_b.field_i = 0;
          if (!param3) {
            AccountRequestIdentifier.field_b.writeByte(param1 ^ -41, 16);
          } else {
            AccountRequestIdentifier.field_b.writeByte(120, 18);
          }
          AccountRequestIdentifier.field_b.field_i = AccountRequestIdentifier.field_b.field_i + 2;
          var5_int = AccountRequestIdentifier.field_b.field_i;
          AccountRequestIdentifier.field_b.writeInt(MenuWidget.field_bb, 25251);
          AccountRequestIdentifier.field_b.writeLong(9201, PacketBuffer.field_l);
          var6 = 0;
          if (ArchiveIndex.field_g) {
            var6 = var6 | 1;
          }
          if (PanelTextWidgetRenderer.field_u) {
            var6 = var6 | 4;
          }
          if (param4) {
            var6 = var6 | 8;
          }
          if (IntrusiveDequeCursor.field_b != null) {
            var6 = var6 | 16;
          }
          AccountRequestIdentifier.field_b.writeByte(param1 + 185, var6);
          var7 = PendingScoreLookup.readSavedAppletSettings(-110, BufferedRandomAccessFile.getActiveApplet(-1));
          if (var7 == null) {
            var7 = "";
          }
          AccountRequestIdentifier.field_b.writeString(var7, param1 ^ -73);
          if (IntrusiveDequeCursor.field_b != null) {
            AccountRequestIdentifier.field_b.writeCircumfixedString(122, IntrusiveDequeCursor.field_b);
          }
          AccountValidationAndPacketSupport.writeCredentialBufferPayload(AccountRequestIdentifier.field_b, GuestPlayConfirmationForm.field_L, 0, NetworkArchiveRequest.field_z, NightmareMissionScript.field_s);
          AccountRequestIdentifier.field_b.patchShortLength(true, -var5_int + AccountRequestIdentifier.field_b.field_i);
          RichTextLayout.flushOutgoingGamePackets(-1, -22370);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_22_0 = var5;
          stackIn_22_1 = new StringBuilder().append("ln.D(");
          if (param0 == null) {
            stackIn_23_2 = "null";
          } else {
            stackIn_23_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_22_0), ((StringBuilder) (Object) stackIn_22_1).append(stackIn_23_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(')').toString());
        }
    }

    public static void clearStaticReferences(int param0) {
        field_b = null;
        field_l = null;
        field_a = null;
        if (param0 != 31311) {
          field_g = (RgbSprite) null;
        }
        field_h = null;
        field_c = null;
        field_g = null;
        field_m = null;
        field_p = null;
        field_j = null;
    }

    final static void writeReflectionCheckResponse(CipherPacketBuffer param0, byte param1) {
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
          var12 = HostileSpawn.field_I ? 1 : 0;
          try {
            var13 = (ReflectionCheckRequest) (BufferedSocket.field_o.beginForward(-97));
            var17 = var13;
            if (var17 == null) {
              return;
            }
            var3 = 0;
            for (var4 = 0; var17.field_t > var4; var4++) {
              if (null != var13.field_r[var4]) {
                if (var13.field_r[var4].status == 2) {
                  var13.field_m[var4] = -5;
                }
                if (var13.field_r[var4].status == 0) {
                  var3 = 1;
                }
              }
              if (var13.field_j[var4] != null) {
                if (var13.field_j[var4].status == 2) {
                  var13.field_m[var4] = -6;
                }
                if (var13.field_j[var4].status == 0) {
                  var3 = 1;
                }
              }
            }
            if (var3 != 0) {
              return;
            }
            if (param1 > -43) {
              field_p = (String) null;
            }
            var4 = param0.field_i;
            param0.writeInt(var17.field_h, 25251);
            for (var5 = 0; var17.field_t > var5; var5++) {
              if (var17.field_m[var5] == 0) {
                try {
                  var6_int = var17.field_q[var5];
                  if (var6_int != 0) {
                    if (var6_int == 1) {
                      var16_ref = (java.lang.reflect.Field) (var17.field_r[var5].result);
                      var20 = var16_ref;
                      var20.setInt((Object) null, var17.field_n[var5]);
                      param0.writeByte(87, 0);
                    } else {
                      if (var6_int == 2) {
                        var28 = (java.lang.reflect.Field) (var17.field_r[var5].result);
                        var8 = var28.getModifiers();
                        param0.writeByte(118, 0);
                        param0.writeInt(var8, 25251);
                      }
                    }
                  } else {
                    var27 = (java.lang.reflect.Field) (var17.field_r[var5].result);
                    var8 = var27.getInt((Object) null);
                    param0.writeByte(116, 0);
                    param0.writeInt(var8, 25251);
                  }
                  if (var6_int == 3) {
                    var29 = (java.lang.reflect.Method) (var17.field_j[var5].result);
                    var26 = var17.field_o[var5];
                    var9 = new Object[var26.length];
                    for (var10_int = 0; var10_int < var26.length; var10_int++) {
                      var11 = new ObjectInputStream((InputStream) ((Object) new ByteArrayInputStream(var26[var10_int])));
                      var9[var10_int] = var11.readObject();
                    }
                    var10 = var29.invoke((Object) null, var9);
                    if (var10 == null) {
                      param0.writeByte(120, 0);
                    } else if (var10 instanceof Number) {
                      param0.writeByte(81, 1);
                      param0.writeLong(9201, ((Number) (var10)).longValue());
                    } else if (!(var10 instanceof String)) {
                      param0.writeByte(84, 4);
                    } else {
                      param0.writeByte(125, 2);
                      param0.writeString((String) (var10), 0);
                    }
                  } else {
                    if (4 == var6_int) {
                      var30 = (java.lang.reflect.Method) (var17.field_j[var5].result);
                      var8Lifetime1 = var30.getModifiers();
                      param0.writeByte(84, 0);
                      param0.writeInt(var8Lifetime1, 25251);
                    }
                  }
                } catch (java.lang.ClassNotFoundException decompiledCaughtParameter0) {
                  decompiledCaughtException = decompiledCaughtParameter0;
                  var6 = (ClassNotFoundException) (Object) decompiledCaughtException;
                  param0.writeByte(112, -10);
                } catch (java.io.InvalidClassException decompiledCaughtParameter1) {
                  decompiledCaughtException = decompiledCaughtParameter1;
                  var6_ref = (InvalidClassException) (Object) decompiledCaughtException;
                  param0.writeByte(119, -11);
                } catch (java.io.StreamCorruptedException decompiledCaughtParameter2) {
                  decompiledCaughtException = decompiledCaughtParameter2;
                  var6_ref2 = (StreamCorruptedException) (Object) decompiledCaughtException;
                  param0.writeByte(105, -12);
                } catch (java.io.OptionalDataException decompiledCaughtParameter3) {
                  decompiledCaughtException = decompiledCaughtParameter3;
                  var6_ref3 = (OptionalDataException) (Object) decompiledCaughtException;
                  param0.writeByte(118, -13);
                } catch (java.lang.IllegalAccessException decompiledCaughtParameter4) {
                  decompiledCaughtException = decompiledCaughtParameter4;
                  var6_ref4 = (IllegalAccessException) (Object) decompiledCaughtException;
                  param0.writeByte(126, -14);
                } catch (java.lang.IllegalArgumentException decompiledCaughtParameter5) {
                  decompiledCaughtException = decompiledCaughtParameter5;
                  var6_ref5 = (IllegalArgumentException) (Object) decompiledCaughtException;
                  param0.writeByte(113, -15);
                } catch (java.lang.reflect.InvocationTargetException decompiledCaughtParameter6) {
                  decompiledCaughtException = decompiledCaughtParameter6;
                  var6_ref6 = (java.lang.reflect.InvocationTargetException) (Object) decompiledCaughtException;
                  param0.writeByte(102, -16);
                } catch (java.lang.SecurityException decompiledCaughtParameter7) {
                  decompiledCaughtException = decompiledCaughtParameter7;
                  var6_ref7 = (SecurityException) (Object) decompiledCaughtException;
                  param0.writeByte(121, -17);
                } catch (java.io.IOException decompiledCaughtParameter8) {
                  decompiledCaughtException = decompiledCaughtParameter8;
                  var6_ref8 = (IOException) (Object) decompiledCaughtException;
                  param0.writeByte(102, -18);
                } catch (java.lang.NullPointerException decompiledCaughtParameter9) {
                  decompiledCaughtException = decompiledCaughtParameter9;
                  var6_ref9 = (NullPointerException) (Object) decompiledCaughtException;
                  param0.writeByte(81, -19);
                } catch (java.lang.Exception decompiledCaughtParameter10) {
                  decompiledCaughtException = decompiledCaughtParameter10;
                  var6_ref10 = (Exception) (Object) decompiledCaughtException;
                  param0.writeByte(114, -20);
                } catch (java.lang.Throwable decompiledCaughtParameter11) {
                  decompiledCaughtException = decompiledCaughtParameter11;
                  var6_ref11 = decompiledCaughtException;
                  param0.writeByte(126, -21);
                }
              } else {
                param0.writeByte(116, var17.field_m[var5]);
              }
            }
            param0.appendCrc32(var4, -73);
            var17.unlink(-63);
            return;
          } catch (java.lang.RuntimeException decompiledCaughtParameter12) {
            decompiledCaughtException = decompiledCaughtParameter12;
            var2 = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_66_0 = var2;
            stackIn_66_1 = new StringBuilder().append("ln.A(");
            if (param0 == null) {
              stackIn_67_2 = "null";
            } else {
              stackIn_67_2 = "{...}";
            }
            throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_66_0), ((StringBuilder) (Object) stackIn_66_1).append(stackIn_67_2).append(',').append(param1).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final int getRetentionPriority(boolean param0) {
        if (!this.field_n && (this.field_f != 2 ||
          this.field_k <= 0)) {
          if (~NetworkGameClient.field_n == ~this.field_d) {
            return 1;
          }
          if (param0) {
            AccountSessionSnapshot.clearStaticReferences(-93);
          }
          if (DebouncedFieldValidator.field_b == 2 &&
            DiskCacheWorker.hasSecondaryContact(this.field_r, (byte) 111)) {
            return 1;
          }
          return 0;
        }
        return 2;
    }

    AccountSessionSnapshot(boolean param0) {
        if (param0) {
          this.field_o = BufferedRandomAccessFile.field_b;
        } else {
          this.field_o = null;
        }
        this.field_r = PositionalAmbientSoundLoop.field_o;
        this.field_s = DirectByteStorage.field_f;
        this.field_f = AccountServicePacketHandlers.field_b;
        this.field_k = StartupResourceLoadTracker.field_c;
        this.field_i = KeyboardInput.field_c;
        this.field_d = TextLineMetrics.field_c;
        this.field_e = TileLightingAndSpriteDecoding.field_e;
        this.field_n = PlanetsideMissionScript.field_k;
    }

    static {
        field_l = new LoginCredentialKind(2);
        field_h = "Options";
        field_p = "Explosive crates will detonate when heavily damaged.";
        field_b = new boolean[]{false, false};
    }
}
