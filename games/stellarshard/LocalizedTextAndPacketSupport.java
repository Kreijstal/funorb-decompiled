/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

final class LocalizedTextAndPacketSupport {
    static String field_a;

    public static void clearStaticReferences(boolean param0) {
        field_a = null;
        if (param0) {
          field_a = (String) null;
        }
    }

    final static MusicTrackDefinition loadTrackerModuleById(int param0, int param1, int param2, ResourceArchive param3, SoundCache param4) {
        byte[] var5 = null;
        RuntimeException var5_ref = null;
        byte[] var6 = null;
        MusicTrackDefinition stackIn_2_0 = null;
        Object stackIn_5_0 = null;
        MusicTrackDefinition stackIn_7_0 = null;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 != 24325) {
            stackIn_2_0 = (MusicTrackDefinition) null;
            return stackIn_2_0;
          }
          var6 = param3.getFile(param2, 16, param0);
          var5 = var6;
          if (var6 != null) {
            stackIn_7_0 = new MusicTrackDefinition(new PacketBuffer(var6), param4);
            return stackIn_7_0;
          }
          stackIn_5_0 = null;
          return (MusicTrackDefinition) (stackIn_5_0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5_ref = decompiledCaughtException;
          stackIn_10_0 = var5_ref;
          stackIn_10_1 = new StringBuilder().append("ca.B(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          stackIn_13_1 = ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',');
          if (param4 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw SavedRasterState.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(')').toString());
        }
    }

    final static void writeProgressSubmissionPacket(int param0, PendingProgressSubmission param1, byte param2) {
        CipheredBitPacketBuffer var4 = null;
        int var5 = 0;
        try {
          int var3_int = 112 / ((11 - param2) / 36);
          var4 = StandardContentDialog.field_fb;
          var4.writeCipheredByte(param0, 950);
          var4.position = var4.position + 1;
          var5 = var4.position;
          var4.writeByte(false, 1);
          var4.writeByte(false, param1.field_l);
          var4.writeByte(false, param1.field_s);
          var4.writeInt(0, param1.field_m);
          var4.writeInt(0, param1.field_n);
          var4.writeInt(0, param1.field_q);
          var4.writeInt(0, param1.field_p);
          var4.appendCrc32(var5, (byte) -3);
          var4.backpatchByteLength(var4.position - var5, (byte) -94);
        } catch (RuntimeException runtimeException) {
          throw SavedRasterState.wrapClientException((Throwable) ((Object) runtimeException), "ca.A(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ')');
        }
    }

    final static byte[] readNamedGameTextBytes(int param0, String param1) {
        RuntimeException var2 = null;
        byte[] stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 < 84) {
            field_a = (String) null;
          }
          stackIn_3_0 = StripedProgressWidget.field_y.getFileByName("", param1, (byte) -12);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_6_0 = var2;
          stackIn_6_1 = new StringBuilder().append("ca.C(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw SavedRasterState.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    final static void writeClientRandomSeed(PacketBuffer param0, int param1) {
        try {
          int var4 = 0;
          RuntimeException runtimeException = null;
          byte[] var2 = null;
          int var3_int = 0;
          Exception var3 = null;
          int var5 = 0;
          byte[] var6 = null;
          RuntimeException stackIn_21_0 = null;
          StringBuilder stackIn_21_1 = null;
          String stackIn_22_2 = null;
          Throwable decompiledCaughtException = null;
          var5 = stellarshard.field_B;
          try {
            var6 = new byte[24];
            var2 = var6;
            if (TooltipState.field_a != null) {
              try {
                TooltipState.field_a.seek(0L, 0);
                TooltipState.field_a.readFully(0, var6);
                for (var3_int = 0; 24 > var3_int; var3_int++) {
                  if (0 == var6[var3_int]) {
                    continue;
                  }
                  break;
                }
                if (var3_int >= 24) {
                  throw new IOException();
                }
              } catch (java.lang.Exception decompiledCaughtParameter0) {
                decompiledCaughtException = decompiledCaughtParameter0;
                var3 = (Exception) (Object) decompiledCaughtException;
                for (var4 = 0; var4 < 24; var4++) {
                  var2[var4] = (byte)-1;
                }
              }
            }
            if (param1 != -23074) {
              field_a = (String) null;
            }
            param0.writeBytes(24, 0, (byte) -13, var2);
            return;
          } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            runtimeException = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_21_0 = runtimeException;
            stackIn_21_1 = new StringBuilder().append("ca.E(");
            if (param0 == null) {
              stackIn_22_2 = "null";
            } else {
              stackIn_22_2 = "{...}";
            }
            throw SavedRasterState.wrapClientException((Throwable) ((Object) stackIn_21_0), ((StringBuilder) (Object) stackIn_21_1).append(stackIn_22_2).append(',').append(param1).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    static {
        field_a = "Confirm Email:";
    }
}
