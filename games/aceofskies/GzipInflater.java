/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class GzipInflater {
    static EmailValidationError field_d;
    static int field_a;
    private java.util.zip.Inflater field_b;
    static String field_c;

    final static void flushReflectionCheckReplies(int param0) {
        int var4 = AceOfSkies.obfuscationControl ? 1 : 0;
        try {
          int var1_int = -36 % ((-50 - param0) / 48);
          CipherPacketBuffer var2 = LegacyOpenGlCubeTexture.outgoingPacket;
          while (ClientWidgetTheme.isFirstReflectionCheckReady(true)) {
            var2.writeCipheredOpcode(65, 8);
            int fieldTemp$0 = var2.position + 1;
            var2.position = var2.position + 1;
            int var3 = fieldTemp$0;
            ReflectionAndCountryListState.writeReflectionCheckResults(var2, 24732);
            LegacyOpenGlCubeTexture.outgoingPacket.patchByteLength(var2.position - var3, (byte) 118);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var1 = decompiledCaughtException;
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) var1), "ei.C(" + param0 + ')');
        }
    }

    final static void attachKeyboardListeners(int param0, java.awt.Component param1) {
        try {
          if (param0 < 95) {
            GzipInflater.clearStaticReferences(true);
          }
          param1.setFocusTraversalKeysEnabled(false);
          param1.addKeyListener(OpenGlBuffer.field_d);
          param1.addFocusListener(OpenGlBuffer.field_d);
        } catch (RuntimeException runtimeException) {
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "ei.D(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final static boolean loadClientNativeLibrary(String param0, byte param1) {
        String stackIn_7_2 = null;
        try {
          if (param1 != -16) {
            field_c = (String) null;
          }
          boolean stackIn_3_0 = SecondaryKeyHashTable.loadNativeLibraryForClass(PasswordInstructionsAndReloadLabels.class, -106, param0);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var2 = decompiledCaughtException;
          RuntimeException stackIn_6_0 = var2;
          StringBuilder stackIn_6_1 = new StringBuilder().append("ei.E(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param1).append(')').toString());
        }
    }

    final void decompress(byte[] param0, int param1, PacketBuffer param2) {
        try {
          try {
            if (31 != param2.payload[param2.position] ||
              param2.payload[param2.position + 1] != -117) {
              throw new RuntimeException("");
            }
            if (this.field_b == null) {
              this.field_b = new java.util.zip.Inflater(true);
            }
            try {
              this.field_b.setInput(param2.payload, param1 + param2.position, param2.payload.length - (8 + param2.position + 10));
              this.field_b.inflate(param0);
            } catch (Exception exception) {
              this.field_b.reset();
              throw new RuntimeException("");
            }
            this.field_b.reset();
          } catch (RuntimeException runtimeException) {
            throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "ei.B(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ')');
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    public GzipInflater() {
        this(-1, 1000000, 1000000);
    }

    public static void clearStaticReferences(boolean param0) {
        if (param0) {
          return;
        }
        field_c = null;
        field_d = null;
    }

    private GzipInflater(int param0, int param1, int param2) {
    }

    static {
        field_c = "Loading music";
        field_d = new EmailValidationError();
    }
}
