/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;
import java.util.*;

final class IntrusiveNodeHashTable implements Iterable {
    static String field_a;
    int field_e;
    private IntrusiveNode field_b;
    static String field_d;
    IntrusiveNode[] field_c;

    final static void closeArchiveAndCacheServices(byte param0) {
        try {
          int var1_int = 0;
          IOException iOException = null;
          int var3 = 0;
          Throwable decompiledCaughtException = null;
          RuntimeException var1 = null;
          IOException var2 = null;
          var3 = CrazyCrystals.field_B;
          try {
            if (null != FieldValidationState.field_d) {
              FieldValidationState.field_d.close((byte) 43);
            }
            if (null != LevelRestartAndClientServices.field_a) {
              LevelRestartAndClientServices.field_a.shutdown(-3);
            }
            if (null != ByteStorageAndMenuSupport.field_c) {
              try {
                ByteStorageAndMenuSupport.field_c.close(-200000001);
              } catch (java.io.IOException decompiledCaughtParameter0) {
                decompiledCaughtException = decompiledCaughtParameter0;
                iOException = (IOException) (Object) decompiledCaughtException;
              }
            }
            if (param0 != -127) {
              IntrusiveNodeHashTable.closeArchiveAndCacheServices((byte) 124);
            }
            if (DebouncedFieldValidator.field_d != null) {
              for (var1_int = 0; var1_int < DebouncedFieldValidator.field_d.length; var1_int++) {
                if (DebouncedFieldValidator.field_d[var1_int] != null) {
                  try {
                    DebouncedFieldValidator.field_d[var1_int].close(-200000001);
                  } catch (java.io.IOException decompiledCaughtParameter1) {
                    decompiledCaughtException = decompiledCaughtParameter1;
                    var2 = (IOException) (Object) decompiledCaughtException;
                  }
                }
              }
              return;
            }
            return;
          } catch (java.lang.RuntimeException decompiledCaughtParameter2) {
            decompiledCaughtException = decompiledCaughtParameter2;
            var1 = (RuntimeException) (Object) decompiledCaughtException;
            throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) var1), "ug.B(" + param0 + ')');
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    public final Iterator iterator() {
        return (Iterator) ((Object) new NodeHashTableIterator(this));
    }

    public static void clearStaticReferences(int param0) {
        field_d = null;
        if (param0 != 32) {
          field_d = (String) null;
        }
        field_a = null;
    }

    final static String formatIncomingPacketDiagnostics(int param0) {
        int var2 = 0;
        String var1;
        int var3;
        int var4;
        int var5;
        String var6;
        String var7;
        String var8;
        var5 = CrazyCrystals.field_B;
        var6 = "(" + CheckboxRenderer.field_m + " " + PositionedTileEntity.field_n + " " + Bzip2State.field_u + ") " + FullscreenNoticeType.field_b;
        var1 = var6;
        if (param0 != -1815) {
          return (String) null;
        }
        if (AccountDialogActions.field_b > 0) {
          var1 = var6 + ":";
          for (var2 = 0; AccountDialogActions.field_b > var2; var2++) {
            var7 = var1 + ' ';
            var3 = ConfirmedEmailAvailabilityValidator.field_n.payload[var2] & 255;
            var4 = var3 >> 4;
            var3 = var3 & 15;
            if (var4 >= 10) {
              var4 += 55;
            } else {
              var4 += 48;
            }
            var8 = var7 + (char)var4;
            if (10 <= var3) {
              var3 += 55;
            } else {
              var3 += 48;
            }
            var1 = var8 + (char)var3;
          }
        }
        return var1;
    }

    final IntrusiveNode get(long param0, int param1) {
        IntrusiveNode var6 = null;
        int var7 = CrazyCrystals.field_B;
        IntrusiveNode var4 = this.field_c[(int)((long)(-1 + this.field_e) & param0)];
        int var5 = -65 % ((param1 + 31) / 54);
        this.field_b = var4.field_b;
        while (var4 != this.field_b) {
          if (param0 == this.field_b.field_e) {
            var6 = this.field_b;
            this.field_b = this.field_b.field_b;
            return var6;
          }
          this.field_b = this.field_b.field_b;
        }
        this.field_b = null;
        return null;
    }

    private IntrusiveNodeHashTable() throws Throwable {
        throw new Error();
    }

    final void put(long param0, byte param1, IntrusiveNode param2) {
        IntrusiveNode var5 = null;
        try {
          if (null != param2.field_d) {
            param2.unlink(false);
          }
          var5 = this.field_c[(int)((long)(-1 + this.field_e) & param0)];
          param2.field_b = var5;
          param2.field_d = var5.field_d;
          if (param1 != 42) {
            field_a = (String) null;
          }
          param2.field_d.field_b = param2;
          param2.field_b.field_d = param2;
          param2.field_e = param0;
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "ug.A(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_a = "Fullscreen play is an option available to subscribing members only. For more details see the website.";
        field_d = "Members only";
    }
}
