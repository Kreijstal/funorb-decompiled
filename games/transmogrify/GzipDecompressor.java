/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class GzipDecompressor {
    private java.util.zip.Inflater field_b;
    static IntrusiveDeque field_d;
    static String[] field_e;
    static int[] field_a;
    static String field_c;

    final void decompress(PacketBuffer param0, int param1, byte[] param2) {
        try {
          try {
            if (param0.payload[param0.position] != 31 ||
              param0.payload[1 + param0.position] != -117) {
              throw new RuntimeException("");
            }
            if (param1 >= -106) {
              GzipDecompressor.restoreWindowedDisplay(51);
            }
            if (null == this.field_b) {
              this.field_b = new java.util.zip.Inflater(true);
            }
            try {
              this.field_b.setInput(param0.payload, param0.position + 10, param0.payload.length - 10 + (-param0.position - 8));
              this.field_b.inflate(param2);
            } catch (Exception exception) {
              this.field_b.reset();
              throw new RuntimeException("");
            }
            this.field_b.reset();
          } catch (RuntimeException runtimeException) {
            throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) runtimeException), "qd.F(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ')');
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    public GzipDecompressor() {
        this(-1, 1000000, 1000000);
    }

    private GzipDecompressor(int param0, int param1, int param2) {
    }

    final static void initializeGameMenuPages(int param0) {
        MenuPageLayouts.field_h[4] = new int[]{5};
        int var1 = -67 / ((param0 + 11) / 43);
        MusicPatchPcmStream.field_l[4] = new GameMenuScreen(4);
        DisplayNameAndMenuLayout.defineMenuPageLayout(2, 43, new int[]{8, 9, 10, 5}, (byte) 98, 400, 30, 396);
        MusicPatchPcmStream.field_l[2] = new GameMenuScreen(2);
    }

    final static byte[] readLocalizedResource(int param0, String param1) {
        RuntimeException var2 = null;
        byte[] stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != 10) {
            field_c = (String) null;
          }
          stackIn_3_0 = AccountServiceResult.field_h.getFileByName(param1, (byte) 102, "");
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_6_0 = var2;
          stackIn_6_1 = new StringBuilder().append("qd.E(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    public static void clearStaticReferences(int param0) {
        field_d = null;
        field_c = null;
        if (param0 > 7) {
          field_e = null;
          field_a = null;
          return;
        }
        field_a = (int[]) null;
        field_e = null;
        field_a = null;
    }

    final static void restoreWindowedDisplay(int param0) {
        if (null == StartupLogoCompositor.field_c) {
          return;
        }
        AchievementNotice.detachCanvasInputListeners(StartupLogoCompositor.field_c, (byte) 106);
        StartupLogoCompositor.field_c.exitFullscreen(-100, ClientClockAndArchiveSupport.field_b);
        if (param0 == 5) {
          StartupLogoCompositor.field_c = null;
          if (GameMenuScreen.field_b != null) {
            GameMenuScreen.field_b.restoreWindowedSize((byte) -126);
          }
          AchievementNotice.field_k.requestFocus();
          return;
        }
        ResourceArchive var2 = (ResourceArchive) null;
        GzipDecompressor.tryLoadStartupArchiveGroups((ResourceArchive) null, (byte) 107);
        StartupLogoCompositor.field_c = null;
        if (GameMenuScreen.field_b != null) {
          GameMenuScreen.field_b.restoreWindowedSize((byte) -126);
        }
        AchievementNotice.field_k.requestFocus();
    }

    final static boolean tryLoadStartupArchiveGroups(ResourceArchive param0, byte param1) {
        int var2_int = 0;
        RuntimeException var2 = null;
        boolean stackIn_1_0 = false;
        RuntimeException stackIn_4_0 = null;
        StringBuilder stackIn_4_1 = null;
        String stackIn_5_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var2_int = -52 % ((-18 - param1) / 34);
          stackIn_1_0 = param0.tryLoadAllGroups(32031);
          return stackIn_1_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_4_0 = var2;
          stackIn_4_1 = new StringBuilder().append("qd.D(");
          if (param0 == null) {
            stackIn_5_2 = "null";
          } else {
            stackIn_5_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) stackIn_4_0), ((StringBuilder) (Object) stackIn_4_1).append(stackIn_5_2).append(',').append(param1).append(')').toString());
        }
    }

    static {
        field_d = new IntrusiveDeque();
        field_e = new String[]{"Showing by rating", "Showing by win percentage"};
        field_c = "Please try again in a few minutes.";
    }
}
