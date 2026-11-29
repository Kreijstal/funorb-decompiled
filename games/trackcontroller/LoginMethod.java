/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

final class LoginMethod {
    static EmailValidationResult field_c;
    private String field_e;
    static String field_d;
    static Sprite field_a;
    static int field_b;

    public static void clearStaticReferences(int param0) {
        if (param0 <= -106) {
          field_c = null;
          field_d = null;
          field_a = null;
          return;
        }
        field_a = (Sprite) null;
        field_c = null;
        field_d = null;
        field_a = null;
    }

    final void rememberLoginMethod(java.applet.Applet param0, int param1) {
        try {
          if (param1 != -4) {
            field_a = (Sprite) null;
          }
          PendingProgressSubmission.writeBrowserCookie(this.field_e, 31536000L, param0, "jagex-last-login-method", param1 + 1004);
        } catch (RuntimeException runtimeException) {
          throw LevelGrid.toClientException((Throwable) ((Object) runtimeException), "bl.C(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final static void decodeAndQueueReflectionCheck(int param0, int param1, PlatformTaskDispatcher param2, PacketBuffer param3) {
        try {
          int var5 = 0;
          int var11_int = 0;
          int var12_int = 0;
          byte[] array$0 = null;
          RuntimeException stackIn_38_0 = null;
          StringBuilder stackIn_38_1 = null;
          String stackIn_39_2 = null;
          StringBuilder stackIn_41_1 = null;
          String stackIn_42_2 = null;
          Throwable decompiledCaughtException = null;
          RuntimeException var4 = null;
          int var6_int = 0;
          ClassNotFoundException var6 = null;
          SecurityException var6_ref = null;
          NullPointerException var6_ref2 = null;
          Exception var6_ref3 = null;
          Throwable var6_ref4 = null;
          String var7 = null;
          String var8 = null;
          int var9 = 0;
          String[] var10 = null;
          byte[][] var11 = null;
          Class[] var12 = null;
          int var13 = 0;
          int var14 = 0;
          String var15 = null;
          String var16 = null;
          int var17 = 0;
          PendingReflectionCheck var18 = null;
          byte[][] var19 = null;
          String var20 = null;
          byte[][] var21 = null;
          int var13Lifetime1;
          var14 = TrackController.field_F ? 1 : 0;
          try {
            var18 = new PendingReflectionCheck();
            var18.field_n = param3.readUnsignedByte(16383);
            var18.field_w = param3.readInt((byte) 113);
            var18.field_j = new PlatformTask[var18.field_n];
            var18.field_u = new int[var18.field_n];
            var18.field_i = new int[var18.field_n];
            var18.field_m = new int[var18.field_n];
            var18.field_v = new PlatformTask[var18.field_n];
            var18.field_p = new byte[var18.field_n][][];
            for (var5 = param0; var18.field_n > var5; var5++) {
              try {
                var6_int = param3.readUnsignedByte(param0 ^ 16383);
                if (0 != var6_int &&
                  var6_int != 1 &&
                  var6_int != 2) {
                  if (3 == var6_int ||
                    var6_int == 4) {
                    var20 = param3.readString(param0 + 0);
                    var8 = param3.readString(0);
                    var9 = param3.readUnsignedByte(16383);
                    var10 = new String[var9];
                    for (var11_int = 0; var9 > var11_int; var11_int++) {
                      var10[var11_int] = param3.readString(0);
                    }
                    var21 = new byte[var9][];
                    var19 = var21;
                    var11 = var19;
                    if (var6_int == 3) {
                      for (var12_int = 0; var9 > var12_int; var12_int++) {
                        var13 = param3.readInt((byte) 113);
                        array$0 = new byte[var13];
                        var11[var12_int] = array$0;
                        param3.readBytes(105, var21[var12_int], 0, var13);
                      }
                    }
                    var18.field_m[var5] = var6_int;
                    var12 = new Class[var9];
                    var17 = 0;
                    var13Lifetime1 = var17;
                    while (var9 > var17) {
                      var12[var17] = SocialContactEntry.resolveTypeDescriptor((byte) 11, var10[var17]);
                      var17++;
                    }
                    var18.field_v[var5] = param2.requestDeclaredMethod(var8, var12, 0, SocialContactEntry.resolveTypeDescriptor((byte) 11, var20));
                    var18.field_p[var5] = var21;
                  }
                } else {
                  var16 = param3.readString(param0 + 0);
                  var7 = var16;
                  var15 = param3.readString(param0 ^ 0);
                  var8 = var15;
                  var9 = 0;
                  if (var6_int == 1) {
                    var9 = param3.readInt((byte) 113);
                  }
                  var18.field_m[var5] = var6_int;
                  var18.field_u[var5] = var9;
                  var18.field_j[var5] = param2.requestDeclaredField(CheckmarkCheckboxRenderer.bitwiseXor(param0, -26462), var15, SocialContactEntry.resolveTypeDescriptor((byte) 11, var16));
                }
              } catch (java.lang.ClassNotFoundException decompiledCaughtParameter0) {
                decompiledCaughtException = decompiledCaughtParameter0;
                var6 = (ClassNotFoundException) (Object) decompiledCaughtException;
                var18.field_i[var5] = -1;
              } catch (java.lang.SecurityException decompiledCaughtParameter1) {
                decompiledCaughtException = decompiledCaughtParameter1;
                var6_ref = (SecurityException) (Object) decompiledCaughtException;
                var18.field_i[var5] = -2;
              } catch (java.lang.NullPointerException decompiledCaughtParameter2) {
                decompiledCaughtException = decompiledCaughtParameter2;
                var6_ref2 = (NullPointerException) (Object) decompiledCaughtException;
                var18.field_i[var5] = -3;
              } catch (java.lang.Exception decompiledCaughtParameter3) {
                decompiledCaughtException = decompiledCaughtParameter3;
                var6_ref3 = (Exception) (Object) decompiledCaughtException;
                var18.field_i[var5] = -4;
              } catch (java.lang.Throwable decompiledCaughtParameter4) {
                decompiledCaughtException = decompiledCaughtParameter4;
                var6_ref4 = decompiledCaughtException;
                var18.field_i[var5] = -5;
              }
            }
            IndexedSoundEffects.field_a.addLast((byte) -121, var18);
            return;
          } catch (java.lang.RuntimeException decompiledCaughtParameter5) {
            decompiledCaughtException = decompiledCaughtParameter5;
            var4 = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_38_0 = var4;
            stackIn_38_1 = new StringBuilder().append("bl.D(").append(param0).append(',').append(param1).append(',');
            if (param2 == null) {
              stackIn_39_2 = "null";
            } else {
              stackIn_39_2 = "{...}";
            }
            stackIn_41_1 = ((StringBuilder) (Object) stackIn_38_1).append(stackIn_39_2).append(',');
            if (param3 == null) {
              stackIn_42_2 = "null";
            } else {
              stackIn_42_2 = "{...}";
            }
            throw LevelGrid.toClientException((Throwable) ((Object) stackIn_38_0), ((StringBuilder) (Object) stackIn_41_1).append(stackIn_42_2).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    public final String toString() {
        throw new IllegalStateException();
    }

    final static int pollArchiveSocketConnection(byte param0) {
        try {
          int stackIn_17_0 = 0;
          int stackIn_30_0 = 0;
          int stackIn_35_0 = 0;
          int stackIn_38_0 = 0;
          int stackIn_40_0 = 0;
          Throwable decompiledCaughtException = null;
          int var1_int = 0;
          IOException var1 = null;
          PacketBuffer var2 = null;
          if (SecondaryNodeDeque.field_d.field_e >= 4) {
            if (SecondaryNodeDeque.field_d.field_b == -1) {
              return 3;
            }
            if (SecondaryNodeDeque.field_d.field_b == -2) {
              return 4;
            }
            return 1;
          }
          try {
            if (DisplayModeAndClientState.field_c == 0) {
              FullscreenStatusDialog.field_V = GamePacketAndLoginState.field_d.requestDirectSocket(35, IterableNodeHashTable.field_e, IntrusiveNode.field_g);
              DisplayModeAndClientState.field_c = DisplayModeAndClientState.field_c + 1;
            }
            if (1 == DisplayModeAndClientState.field_c) {
              if (FullscreenStatusDialog.field_V.status == 2) {
                stackIn_17_0 = AsyncUrlDownload.recordArchiveSocketFailureAndRotatePort(40, -1);
                return stackIn_17_0;
              }
              if (FullscreenStatusDialog.field_V.status == 1) {
                DisplayModeAndClientState.field_c = DisplayModeAndClientState.field_c + 1;
              }
            }
            if (param0 > -84) {
              field_a = (Sprite) null;
            }
            if (DisplayModeAndClientState.field_c == 2) {
              QuickChatPhraseDefinition.field_u = new BufferedSocket((java.net.Socket) (FullscreenStatusDialog.field_V.result), GamePacketAndLoginState.field_d);
              var2 = new PacketBuffer(13);
              ModalDialog.writeUpdateServerHandshake(MouseXAndInputSupport.field_a, var2, 17, LabeledWidgetContainer.field_T, GameStringTable.field_j);
              var2.writeByte(15, (byte) -100);
              var2.writeInt(false, StatefulWidgetTheme.field_r);
              QuickChatPhraseDefinition.field_u.enqueueWrite(-128, var2.payload, 13, 0);
              DisplayModeAndClientState.field_c = DisplayModeAndClientState.field_c + 1;
              CheckmarkCheckboxRenderer.field_b = ChatHistoryUpdates.correctedCurrentTimeMillis(false) + 30000L;
            }
            if (DisplayModeAndClientState.field_c == 3) {
              if (0 >= QuickChatPhraseDefinition.field_u.availableBytes(0)) {
                if (CheckmarkCheckboxRenderer.field_b < ChatHistoryUpdates.correctedCurrentTimeMillis(false)) {
                  stackIn_35_0 = AsyncUrlDownload.recordArchiveSocketFailureAndRotatePort(116, -2);
                  return stackIn_35_0;
                }
              } else {
                var1_int = QuickChatPhraseDefinition.field_u.readByteOrEof(-85);
                if (0 != var1_int) {
                  stackIn_30_0 = AsyncUrlDownload.recordArchiveSocketFailureAndRotatePort(39, var1_int);
                  return stackIn_30_0;
                }
                DisplayModeAndClientState.field_c = DisplayModeAndClientState.field_c + 1;
              }
            }
            if (DisplayModeAndClientState.field_c != 4) {
              stackIn_40_0 = -1;
              return stackIn_40_0;
            }
            SecondaryNodeDeque.field_d.attachSocket((byte) 121, FrameTimingAndBoardControlState.field_b, QuickChatPhraseDefinition.field_u);
            QuickChatPhraseDefinition.field_u = null;
            FullscreenStatusDialog.field_V = null;
            DisplayModeAndClientState.field_c = 0;
            stackIn_38_0 = 0;
            return stackIn_38_0;
          } catch (java.io.IOException decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var1 = (IOException) (Object) decompiledCaughtException;
            return AsyncUrlDownload.recordArchiveSocketFailureAndRotatePort(91, -3);
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    LoginMethod(String param0) {
        try {
          this.field_e = param0;
        } catch (RuntimeException runtimeException) {
          throw LevelGrid.toClientException((Throwable) ((Object) runtimeException), "bl.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    final boolean matchesLoginMethod(String param0, boolean param1) {
        RuntimeException var3 = null;
        boolean stackIn_4_0 = false;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (!param1) {
            stackIn_4_0 = this.field_e.equals(param0);
            return stackIn_4_0;
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_7_0 = var3;
          stackIn_7_1 = new StringBuilder().append("bl.E(");
          if (param0 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw LevelGrid.toClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',').append(param1).append(')').toString());
        }
    }

    static {
        field_d = "(Escape)";
        field_c = new EmailValidationResult();
    }
}
