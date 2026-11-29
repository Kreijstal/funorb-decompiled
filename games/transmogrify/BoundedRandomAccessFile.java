/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

final class BoundedRandomAccessFile {
    static boolean field_b;
    static int field_e;
    private long field_c;
    private long field_g;
    private RandomAccessFile field_f;
    static ResourceArchive field_h;
    static String field_a;
    static int field_d;

    final void write(byte param0, byte[] param1, int param2, int param3) throws IOException {
        try {
          if ((this.field_g + (long)param2) > this.field_c) {
            this.field_f.seek(this.field_c);
            this.field_f.write(1);
            throw new EOFException();
          }
          if (param0 < 60) {
            field_e = 104;
          }
          this.field_f.write(param1, param3, param2);
          this.field_g = this.field_g + (long)param2;
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) runtimeException), "di.A(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + param3 + ')');
        }
    }

    final static char decodeCp1252Byte(int param0, byte param1) {
        int var2 = param1 & 255;
        if (var2 == 0) {
          throw new IllegalArgumentException("" + Integer.toString(var2, 16));
        }
        if (var2 < 128) {
          if (param0 > 55) {
            return (char)var2;
          }
          return '￭';
        }
        if (var2 >= 160) {
          if (param0 > 55) {
            return (char)var2;
          }
          return '￭';
        }
        int var3 = Cp1252ExtensionTable.field_a[-128 + var2];
        if (var3 == 0) {
          var3 = 63;
        }
        var2 = var3;
        if (param0 > 55) {
          return (char)var2;
        }
        return '￭';
    }

    final void close(boolean param0) throws IOException {
        if (this.field_f != null) {
          this.field_f.close();
          this.field_f = null;
          if (param0) {
            BoundedRandomAccessFile.clearSortBucketOffsets(86);
            return;
          }
          return;
        }
        if (!param0) {
          return;
        }
        BoundedRandomAccessFile.clearSortBucketOffsets(86);
    }

    final int read(byte[] param0, boolean param1, int param2, int param3) throws IOException {
        int var5_int = 0;
        RuntimeException var5 = null;
        int stackIn_5_0 = 0;
        int stackIn_7_0 = 0;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var5_int = this.field_f.read(param0, param3, param2);
          if (var5_int > 0) {
            this.field_g = this.field_g + (long)var5_int;
          }
          if (param1) {
            stackIn_7_0 = var5_int;
            return stackIn_7_0;
          }
          stackIn_5_0 = 34;
          return stackIn_5_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_10_0 = var5;
          stackIn_10_1 = new StringBuilder().append("di.I(");
          if (param0 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    protected final void finalize() throws Throwable {
        if (this.field_f != null) {
          System.out.println("");
          this.close(false);
        }
    }

    public static void clearStaticReferences(int param0) {
        field_h = null;
        field_a = null;
        if (param0 <= 3) {
          BoundedRandomAccessFile.clearStaticReferences(97);
        }
    }

    final static void showPostLoginMessage(int param0) {
        int var1;
        int var2;
        var2 = Transmogrify.field_A ? 1 : 0;
        DisplayNameAndMenuLayout.field_c = null;
        AccountAndGraphicsLoadingResources.field_g = false;
        if (AccountInputAndLoginState.field_d) {
          SecondaryNodeDequeIterator.field_d.showConnectionFailure(2121792);
          if (param0 == -4690) {
            return;
          }
          field_e = -128;
          return;
        }
        var1 = IntHashTable.field_d;
        if (var1 > 0) {
          if (var1 != 1) {
            DisplayNameAndMenuLayout.field_c = SliderRenderer.substituteIndexedPlaceholders(ArchiveNetworkClient.field_d, new String[]{Integer.toString(var1)}, (byte) -78);
          } else {
            DisplayNameAndMenuLayout.field_c = LoginFieldValue.field_d;
          }
          DisplayNameAndMenuLayout.field_c = DialogTransitionState.joinText(73, new CharSequence[]{(CharSequence) ((Object) DisplayNameAndMenuLayout.field_c), (CharSequence) ((Object) "<br>"), (CharSequence) ((Object) IterableNodeHashTable.field_b)});
        }
        SecondaryNodeDequeIterator.field_d.closeDialog(77);
        FullscreenFocusCanvas.showPostLoginMessageDialog(-86);
        if (param0 == -4690) {
          return;
        }
        field_e = -128;
        return;
    }

    BoundedRandomAccessFile(File param0, String param1, long param2) throws IOException {
        int var5_int = 0;
        try {
          if (param2 == -1L) {
            param2 = 9223372036854775807L;
          }
          if (param2 < param0.length()) {
            param0.delete();
          }
          this.field_f = new RandomAccessFile(param0, param1);
          this.field_g = 0L;
          this.field_c = param2;
          var5_int = this.field_f.read();
          if (var5_int != -1 &&
            !param1.equals("r")) {
            this.field_f.seek(0L);
            this.field_f.write(var5_int);
          }
          this.field_f.seek(0L);
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) runtimeException), "di.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ')');
        }
    }

    final void seek(boolean param0, long param1) throws IOException {
        this.field_f.seek(param1);
        if (param0) {
          field_e = -73;
          this.field_g = param1;
          return;
        }
        this.field_g = param1;
    }

    final long length(int param0) throws IOException {
        if (param0 != 16) {
          this.field_f = (RandomAccessFile) null;
          return this.field_f.length();
        }
        return this.field_f.length();
    }

    final static void clearSortBucketOffsets(int param0) {
        int[] var1 = null;
        int var2 = 0;
        int var3 = 0;
        int var4 = 0;
        int[] var5 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1_ref = null;
        var4 = Transmogrify.field_A ? 1 : 0;
        try {
          var5 = DebouncedFieldValidator.field_c;
          var1 = var5;
          var2 = 0;
          if (param0 != -11517) {
            BoundedRandomAccessFile.showPostLoginMessage(-51);
          }
          var3 = var5.length;
          while (var3 > var2) {
            var5[var2++] = 0;
            var5[var2++] = 0;
            var5[var2++] = 0;
            var5[var2++] = 0;
            var5[var2++] = 0;
            var5[var2++] = 0;
            var5[var2++] = 0;
            var5[var2++] = 0;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1_ref = decompiledCaughtException;
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) var1_ref), "di.B(" + param0 + ')');
        }
    }

    static {
        field_b = false;
        field_a = "Passwords must be between 5 and 20 letters and numbers";
    }
}
