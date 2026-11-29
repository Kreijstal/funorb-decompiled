/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

final class EmailFormatValidator extends TextFieldValidator {
    static int[] field_n;
    static String field_m;
    static String field_l;

    public static void clearStaticReferences(byte param0) {
        field_n = null;
        if (param0 >= -52) {
          return;
        }
        field_m = null;
        field_l = null;
    }

    final static IntegerDequeNode packWordRectangle(int param0, int param1, byte param2, int param3, int param4) {
        param3 = -param3 + 11;
        if (param2 == 14) {
          return new IntegerDequeNode(-18 + 18 * ((param0 * 12 + param3) * 12 + param1) + param4 - 1);
        }
        return (IntegerDequeNode) null;
    }

    EmailFormatValidator(EditableTextField param0) {
        super(param0);
    }

    final FieldValidationState getValidationStatus(int param0, String param1) {
        int var3_int = 0;
        RuntimeException var3 = null;
        int stackIn_3_0 = 0;
        FieldValidationState stackIn_5_0 = null;
        FieldValidationState stackIn_8_0 = null;
        FieldValidationState stackIn_10_0 = null;
        RuntimeException stackIn_13_0 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          stackIn_3_0 = (WidgetStyleProperties.validateEmailAddress((byte) -100, param1) != null) ? 0 : 1;
          var3_int = stackIn_3_0;
          if (param0 != 0) {
            stackIn_5_0 = (FieldValidationState) null;
            return stackIn_5_0;
          }
          if (var3_int != 0) {
            stackIn_10_0 = WeightedCacheEntry.field_p;
            return stackIn_10_0;
          }
          stackIn_8_0 = AccountTextSupport.field_b;
          return stackIn_8_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_13_0 = var3;
          stackIn_13_1 = new StringBuilder().append("pc.H(").append(param0).append(',');
          if (param1 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) stackIn_13_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(')').toString());
        }
    }

    final String getValidationMessage(byte param0, String param1) {
        RuntimeException var3 = null;
        String stackIn_2_0 = null;
        String stackIn_5_0 = null;
        String stackIn_7_0 = null;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != -126) {
            stackIn_2_0 = (String) null;
            return stackIn_2_0;
          }
          if (this.getValidationStatus(0, param1) != AccountTextSupport.field_b) {
            stackIn_7_0 = DiskArchiveRequest.field_x;
            return stackIn_7_0;
          }
          stackIn_5_0 = FloatingScoreLabel.field_j;
          return stackIn_5_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_10_0 = var3;
          stackIn_10_1 = new StringBuilder().append("pc.F(").append(param0).append(',');
          if (param1 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(')').toString());
        }
    }

    final static int pollAccountServiceHandshake(int param0) {
        try {
          int stackIn_13_0 = 0;
          int stackIn_22_0 = 0;
          int stackIn_26_0 = 0;
          int stackIn_29_0 = 0;
          int stackIn_31_0 = 0;
          Throwable decompiledCaughtException = null;
          int var1_int = 0;
          IOException var1 = null;
          PacketBuffer var2 = null;
          if (LoginCredentials.field_b.field_p >= 4) {
            if (LoginCredentials.field_b.field_j == -1) {
              return 3;
            }
            if (LoginCredentials.field_b.field_j != -2) {
              return 1;
            }
            return 4;
          }
          try {
            if (StrongCacheEntry.field_t == param0) {
              ClientRasterPresenter.field_b = ArchiveLoadStep.field_g.requestDirectSocket(MusicPatchEnvelope.field_i, (byte) 121, CoverageFontBuilder.field_d);
              StrongCacheEntry.field_t = StrongCacheEntry.field_t + 1;
            }
            if (StrongCacheEntry.field_t == 1) {
              if (ClientRasterPresenter.field_b.status == 2) {
                stackIn_13_0 = DualLinkNode.handleAccountServiceConnectionFailure(-51, -1);
                return stackIn_13_0;
              }
              if (ClientRasterPresenter.field_b.status == 1) {
                StrongCacheEntry.field_t = StrongCacheEntry.field_t + 1;
              }
            }
            if (StrongCacheEntry.field_t == 2) {
              ContentTransitionDialog.field_X = new BufferedSocket((java.net.Socket) (ClientRasterPresenter.field_b.result), ArchiveLoadStep.field_g);
              var2 = new PacketBuffer(13);
              LoginIdentifier.writeAccountServiceHandshakeHeader((byte) -48, AccountTextSupport.field_e, var2, WordBoard.field_q, ChatPacketDecoder.field_b);
              var2.writeByte(15, ~param0);
              var2.writeInt(AsyncUrlDownload.field_e, -32287);
              ContentTransitionDialog.field_X.queueWrite(var2.payload, 13, 111, 0);
              StrongCacheEntry.field_t = StrongCacheEntry.field_t + 1;
              IntrusiveDequeCursor.field_f = ClientTimingSupport.correctedCurrentTimeMillis(0) + 30000L;
            }
            if (3 == StrongCacheEntry.field_t) {
              if (0 >= ContentTransitionDialog.field_X.availableBytes(-6448)) {
                if (ClientTimingSupport.correctedCurrentTimeMillis(0) > IntrusiveDequeCursor.field_f) {
                  stackIn_26_0 = DualLinkNode.handleAccountServiceConnectionFailure(-51, -2);
                  return stackIn_26_0;
                }
              } else {
                var1_int = ContentTransitionDialog.field_X.readSingleByte(291208897);
                if (var1_int != 0) {
                  stackIn_22_0 = DualLinkNode.handleAccountServiceConnectionFailure(-51, var1_int);
                  return stackIn_22_0;
                }
                StrongCacheEntry.field_t = StrongCacheEntry.field_t + 1;
              }
            }
            if (StrongCacheEntry.field_t != 4) {
              stackIn_31_0 = -1;
              return stackIn_31_0;
            }
            LoginCredentials.field_b.attachSocket(Lexicominos.field_E, param0 - 110, ContentTransitionDialog.field_X);
            ClientRasterPresenter.field_b = null;
            ContentTransitionDialog.field_X = null;
            StrongCacheEntry.field_t = 0;
            stackIn_29_0 = 0;
            return stackIn_29_0;
          } catch (java.io.IOException decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var1 = (IOException) (Object) decompiledCaughtException;
            return DualLinkNode.handleAccountServiceConnectionFailure(-51, -3);
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    static {
        field_n = new int[8192];
        field_m = "Fullscreen play is an option available to subscribing members only. For more details see the website.";
        field_l = "Service unavailable";
    }
}
