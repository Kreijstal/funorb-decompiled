/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class GzipDecompressor {
    static int[] field_a;
    static boolean field_c;
    private static GzipDecompressor field_e;
    private java.util.zip.Inflater field_f;
    static int field_b;
    static LoginHandshakeStage field_d;

    public GzipDecompressor() {
        this(-1, 1000000, 1000000);
    }

    public static void clearStaticReferences(int param0) {
        if (param0 <= -115) {
          field_d = null;
          field_a = null;
          field_e = null;
          return;
        }
        java.awt.Component var2 = (java.awt.Component) null;
        GzipDecompressor.detachMouseInput((java.awt.Component) null, (byte) 78);
        field_d = null;
        field_a = null;
        field_e = null;
    }

    final static void resendRankingListRequests(int param0, byte param1) {
        PendingRankingListRequest var5 = null;
        int var4 = stellarshard.field_B;
        try {
          var5 = (PendingRankingListRequest) (RankingRequestState.field_b.beginForward(-86));
          while (var5 != null) {
            ArchiveNetworkClient.writeRankingListRequestPacket(param0, (byte) -118, var5);
            var5 = (PendingRankingListRequest) (RankingRequestState.field_b.nextForward((byte) 55));
          }
          int var3 = -66 % ((param1 - 25) / 54);
        } catch (RuntimeException runtimeException) {
          throw SavedRasterState.wrapClientException((Throwable) ((Object) runtimeException), "sl.C(" + param0 + ',' + param1 + ')');
        }
    }

    final static byte[] decompressArchiveContainer(byte param0, byte[] param1) {
        byte[] stackIn_9_0 = null;
        byte[] stackIn_23_0 = null;
        RuntimeException stackIn_26_0 = null;
        StringBuilder stackIn_26_1 = null;
        String stackIn_27_2 = null;
        Throwable decompiledCaughtException = null;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        byte[] var5_ref_byte__ = null;
        byte[] var6 = null;
        Object var7 = null;
        String[] var9 = null;
        PacketBuffer var10 = null;
        byte[] var11 = null;
        byte[] var12 = null;
        byte[] var13 = null;
        byte[] var14 = null;
        try {
          var10 = new PacketBuffer(param1);
          var3 = var10.readUnsignedByte(4);
          if (param0 >= -57) {
            var9 = (String[]) null;
            GzipDecompressor.completeAccountNameCheck((String) null, 44, (byte) -44, (String[]) null);
          }
          var4 = var10.readInt(false);
          if (var4 >= 0 && (0 == DropTargetWidgetContainer.field_B ||
            !(var4 > DropTargetWidgetContainer.field_B))) {
            if (var3 == 0) {
              var13 = new byte[var4];
              var11 = var13;
              var5_ref_byte__ = var11;
              var10.readBytes(0, (byte) -118, var4, var13);
              stackIn_9_0 = var5_ref_byte__;
              return stackIn_9_0;
            }
            var5 = var10.readInt(false);
            if (var5 >= 0 && (DropTargetWidgetContainer.field_B == 0 ||
              !(DropTargetWidgetContainer.field_B < var5))) {
              var14 = new byte[var5];
              var12 = var14;
              var6 = var12;
              if (var3 == 1) {
                Bzip2Decompressor.decompress(var14, var5, param1, var4, 9);
              } else {
                var7 = field_e;
                synchronized (var7) {
                  field_e.decompress(-1, var14, var10);
                }
              }
              stackIn_23_0 = var6;
              return stackIn_23_0;
            }
            throw new RuntimeException();
          }
          throw new RuntimeException();
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = (RuntimeException) (Object) decompiledCaughtException;
          stackIn_26_0 = var2;
          stackIn_26_1 = new StringBuilder().append("sl.G(").append(param0).append(',');
          if (param1 == null) {
            stackIn_27_2 = "null";
          } else {
            stackIn_27_2 = "{...}";
          }
          throw SavedRasterState.wrapClientException((Throwable) ((Object) stackIn_26_0), ((StringBuilder) (Object) stackIn_26_1).append(stackIn_27_2).append(')').toString());
        }
    }

    final static void completeAccountNameCheck(String param0, int param1, byte param2, String[] param3) {
        String[] var4 = null;
        RuntimeException var4_ref = null;
        int var5 = 0;
        String[] var6 = null;
        boolean stackIn_13_0 = false;
        RuntimeException stackIn_17_0 = null;
        StringBuilder stackIn_17_1 = null;
        String stackIn_18_2 = null;
        StringBuilder stackIn_20_1 = null;
        String stackIn_21_2 = null;
        RuntimeException decompiledCaughtException = null;
        var5 = stellarshard.field_B;
        try {
          DiskArchiveRequest.field_E = PendingRankingListRequest.field_m;
          if (param2 >= -15) {
            return;
          }
          if (param1 == 255) {
            stackIn_13_0 = !(PendingRankingRequest.field_k >= 13);
            NineSliceRenderer.field_d = SingleChildWidgetContainer.createAccountSuccessResult(stackIn_13_0, 0);
            var6 = (String[]) null;
            PendingClientRecord.publishAccountNameSuggestions((String[]) null, true);
            return;
          }
          if (param1 < 100) {
            NineSliceRenderer.field_d = ArchiveNetworkClient.createAccountErrorResult(param1, true, param0);
            return;
          }
          if (param1 > 105) {
            NineSliceRenderer.field_d = ArchiveNetworkClient.createAccountErrorResult(param1, true, param0);
            return;
          }
          var4 = param3;
          PendingClientRecord.publishAccountNameSuggestions(var4, true);
          NineSliceRenderer.field_d = ObjectCacheEntry.createAccountSuggestionsResult(true, param3);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4_ref = decompiledCaughtException;
          stackIn_17_0 = var4_ref;
          stackIn_17_1 = new StringBuilder().append("sl.A(");
          if (param0 == null) {
            stackIn_18_2 = "null";
          } else {
            stackIn_18_2 = "{...}";
          }
          stackIn_20_1 = ((StringBuilder) (Object) stackIn_17_1).append(stackIn_18_2).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_21_2 = "null";
          } else {
            stackIn_21_2 = "{...}";
          }
          throw SavedRasterState.wrapClientException((Throwable) ((Object) stackIn_17_0), ((StringBuilder) (Object) stackIn_20_1).append(stackIn_21_2).append(')').toString());
        }
    }

    private final void decompress(int param0, byte[] param1, PacketBuffer param2) {
        try {
          RuntimeException stackIn_16_0 = null;
          StringBuilder stackIn_16_1 = null;
          String stackIn_17_2 = null;
          StringBuilder stackIn_19_1 = null;
          String stackIn_20_2 = null;
          Throwable decompiledCaughtException = null;
          Exception var4 = null;
          RuntimeException var4_ref = null;
          try {
            if (param2.payload[param2.position] == 31 &&
              param2.payload[param2.position + 1] == -117) {
              if (this.field_f == null) {
                this.field_f = new java.util.zip.Inflater(true);
              }
              try {
                this.field_f.setInput(param2.payload, param2.position + 10, -10 - param2.position - (8 - param2.payload.length));
                if (param0 != -1) {
                  return;
                }
                this.field_f.inflate(param1);
              } catch (java.lang.Exception decompiledCaughtParameter0) {
                decompiledCaughtException = decompiledCaughtParameter0;
                var4 = (Exception) (Object) decompiledCaughtException;
                this.field_f.reset();
                throw new RuntimeException("");
              }
              this.field_f.reset();
              return;
            }
            throw new RuntimeException("");
          } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            var4_ref = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_16_0 = var4_ref;
            stackIn_16_1 = new StringBuilder().append("sl.E(").append(param0).append(',');
            if (param1 == null) {
              stackIn_17_2 = "null";
            } else {
              stackIn_17_2 = "{...}";
            }
            stackIn_19_1 = ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(',');
            if (param2 == null) {
              stackIn_20_2 = "null";
            } else {
              stackIn_20_2 = "{...}";
            }
            throw SavedRasterState.wrapClientException((Throwable) ((Object) stackIn_16_0), ((StringBuilder) (Object) stackIn_19_1).append(stackIn_20_2).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final static void handleAccountFlagClearPacket(byte param0) {
        AccountCreationActions.field_c = false;
        if (param0 != 51) {
          field_b = -49;
          EditableTextField.field_N.readUnsignedByte(4);
          return;
        }
        EditableTextField.field_N.readUnsignedByte(4);
    }

    final static void detachMouseInput(java.awt.Component param0, byte param1) {
        try {
          param0.removeMouseListener(AccountDialogState.field_c);
          param0.removeMouseMotionListener(AccountDialogState.field_c);
          param0.removeFocusListener(AccountDialogState.field_c);
          MenuRowController.field_g = 0;
          if (param1 < 89) {
            field_c = true;
          }
        } catch (RuntimeException runtimeException) {
          throw SavedRasterState.wrapClientException((Throwable) ((Object) runtimeException), "sl.F(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    private GzipDecompressor(int param0, int param1, int param2) {
    }

    static {
        field_a = new int[12];
        field_e = new GzipDecompressor();
        field_b = 0;
    }
}
