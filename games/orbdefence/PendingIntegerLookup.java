/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class PendingIntegerLookup extends IntrusiveNode {
    static QuickChatParameterType field_i;
    int field_h;
    int[] field_g;
    static int[] field_f;

    public static void clearStaticReferences(byte param0) {
        field_f = null;
        if (param0 < 120) {
          field_i = (QuickChatParameterType) null;
        }
        field_i = null;
    }

    final static String readIncomingPacketString(int param0) {
        if (param0 > -44) {
          field_i = (QuickChatParameterType) null;
        }
        return NetworkArchiveRequest.field_t.readString(2);
    }

    final static PcmStreamMixer getStartupPcmMixer(boolean param0) {
        if (param0) {
          return (PcmStreamMixer) null;
        }
        return PendingBinarySubmission.field_f;
    }

    final static void decodeAndQueueReflectionCheck(PacketBuffer param0, int param1, int param2, PlatformTaskDispatcher param3) {
        try {
          int var6 = 0;
          int var12_int = 0;
          int var13_int = 0;
          byte[] array$0 = null;
          String dupTemp$1 = null;
          RuntimeException stackIn_35_0 = null;
          StringBuilder stackIn_35_1 = null;
          String stackIn_36_2 = null;
          StringBuilder stackIn_38_1 = null;
          String stackIn_39_2 = null;
          Throwable decompiledCaughtException = null;
          RuntimeException var4 = null;
          int var5 = 0;
          int var7_int = 0;
          ClassNotFoundException var7 = null;
          SecurityException var7_ref = null;
          NullPointerException var7_ref2 = null;
          Exception var7_ref3 = null;
          Throwable var7_ref4 = null;
          String var9 = null;
          int var10 = 0;
          String[] var11 = null;
          byte[][] var12 = null;
          Class[] var13 = null;
          int var14 = 0;
          int var15 = 0;
          String var16 = null;
          String var17 = null;
          int var18 = 0;
          ReflectionCheckRequest var19 = null;
          byte[][] var20 = null;
          String var21 = null;
          byte[][] var22 = null;
          int var14Lifetime1;
          var15 = OrbDefence.field_D ? 1 : 0;
          try {
            var19 = new ReflectionCheckRequest();
            var19.field_o = param0.readUnsignedByte((byte) 90);
            var19.field_k = param0.readInt(0);
            var19.field_m = new int[var19.field_o];
            var19.field_n = new int[var19.field_o];
            var19.field_i = new PlatformTask[var19.field_o];
            var19.field_g = new byte[var19.field_o][][];
            var5 = 123 % ((param2 - 75) / 46);
            var19.field_l = new int[var19.field_o];
            var19.field_h = new PlatformTask[var19.field_o];
            for (var6 = 0; var19.field_o > var6; var6++) {
              try {
                var7_int = param0.readUnsignedByte((byte) 90);
                if (0 != var7_int &&
                  var7_int != 1 &&
                  var7_int != 2) {
                  if (3 == var7_int ||
                    4 == var7_int) {
                    var21 = param0.readString(2);
                    var9 = param0.readString(2);
                    var10 = param0.readUnsignedByte((byte) 90);
                    var11 = new String[var10];
                    for (var12_int = 0; var12_int < var10; var12_int++) {
                      var11[var12_int] = param0.readString(2);
                    }
                    var22 = new byte[var10][];
                    var20 = var22;
                    var12 = var20;
                    if (var7_int == 3) {
                      for (var13_int = 0; var13_int < var10; var13_int++) {
                        var14 = param0.readInt(0);
                        array$0 = new byte[var14];
                        var12[var13_int] = array$0;
                        param0.readBytes((byte) 115, var22[var13_int], 0, var14);
                      }
                    }
                    var19.field_l[var6] = var7_int;
                    var13 = new Class[var10];
                    var18 = 0;
                    var14Lifetime1 = var18;
                    while (var18 < var10) {
                      var13[var18] = AccountCreationSupport.resolveTypeDescriptor(var11[var18], 73);
                      var18++;
                    }
                    var19.field_i[var6] = param3.requestDeclaredMethod(var13, -334290960, var9, AccountCreationSupport.resolveTypeDescriptor(var21, 64));
                    var19.field_g[var6] = var22;
                  }
                } else {
                  var16 = param0.readString(2);
                  dupTemp$1 = param0.readString(2);
                  var17 = dupTemp$1;
                  var9 = dupTemp$1;
                  var10 = 0;
                  if (var7_int == 1) {
                    var10 = param0.readInt(0);
                  }
                  var19.field_l[var6] = var7_int;
                  var19.field_n[var6] = var10;
                  var19.field_h[var6] = param3.requestDeclaredField(AccountCreationSupport.resolveTypeDescriptor(var16, 43), var17, -128);
                }
              } catch (java.lang.ClassNotFoundException decompiledCaughtParameter0) {
                decompiledCaughtException = decompiledCaughtParameter0;
                var7 = (ClassNotFoundException) (Object) decompiledCaughtException;
                var19.field_m[var6] = -1;
              } catch (java.lang.SecurityException decompiledCaughtParameter1) {
                decompiledCaughtException = decompiledCaughtParameter1;
                var7_ref = (SecurityException) (Object) decompiledCaughtException;
                var19.field_m[var6] = -2;
              } catch (java.lang.NullPointerException decompiledCaughtParameter2) {
                decompiledCaughtException = decompiledCaughtParameter2;
                var7_ref2 = (NullPointerException) (Object) decompiledCaughtException;
                var19.field_m[var6] = -3;
              } catch (java.lang.Exception decompiledCaughtParameter3) {
                decompiledCaughtException = decompiledCaughtParameter3;
                var7_ref3 = (Exception) (Object) decompiledCaughtException;
                var19.field_m[var6] = -4;
              } catch (java.lang.Throwable decompiledCaughtParameter4) {
                decompiledCaughtException = decompiledCaughtParameter4;
                var7_ref4 = decompiledCaughtException;
                var19.field_m[var6] = -5;
              }
            }
            CircularSliderPainter.field_h.addLast(-78, var19);
            return;
          } catch (java.lang.RuntimeException decompiledCaughtParameter5) {
            decompiledCaughtException = decompiledCaughtParameter5;
            var4 = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_35_0 = var4;
            stackIn_35_1 = new StringBuilder().append("fb.B(");
            if (param0 == null) {
              stackIn_36_2 = "null";
            } else {
              stackIn_36_2 = "{...}";
            }
            stackIn_38_1 = ((StringBuilder) (Object) stackIn_35_1).append(stackIn_36_2).append(',').append(param1).append(',').append(param2).append(',');
            if (param3 == null) {
              stackIn_39_2 = "null";
            } else {
              stackIn_39_2 = "{...}";
            }
            throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) stackIn_35_0), ((StringBuilder) (Object) stackIn_38_1).append(stackIn_39_2).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final static void loadStartupLogoJingle(int param0, ResourceArchive param1) {
        VorbisSample var2 = null;
        try {
          if (param0 != -2) {
            PendingIntegerLookup.readIncomingPacketString(-98);
          }
          VorbisSample.decodeSetup(param1.getFileByName("", 1, "headers.packvorbis"));
          var2 = VorbisSample.loadByName(param1, "jagex logo2.packvorbis", "");
          var2.decodeAllToPcm();
        } catch (RuntimeException runtimeException) {
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) runtimeException), "fb.E(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final static AccountLookupText createAccountServiceLookupText(byte param0) {
        if (param0 >= -9) {
          field_i = (QuickChatParameterType) null;
        }
        String var1 = ClientResourceSupport.getAccountServiceIdentifier(114);
        if (var1 != null &&
          var1.indexOf('@') >= 0) {
          var1 = "";
        }
        return new AccountLookupText(ClientResourceSupport.getAccountServiceIdentifier(-31), ContextualClientException.isAccountDetailsValidationPhase(true));
    }

    private PendingIntegerLookup() throws Throwable {
        throw new Error();
    }

    static {
        field_i = new QuickChatParameterType(1, 2, 2, 0);
    }
}
