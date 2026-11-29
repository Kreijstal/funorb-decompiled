/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

final class ProxyAuthenticationRequiredException extends IOException {
    static String field_a;
    static int[] field_f;
    static boolean field_c;
    static String field_e;
    static PcmResampler field_g;
    static int[] field_b;
    static String field_d;

    ProxyAuthenticationRequiredException(String param0) {
        super(param0);
    }

    static int bitwiseXor(int param0, int param1) {
        return param0 ^ param1;
    }

    final static RgbSprite loadRgbSpriteByName(String param0, ResourceArchive param1, String param2, boolean param3) {
        int var4_int = 0;
        RuntimeException var4 = null;
        int var5 = 0;
        RgbSprite stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var4_int = param1.getGroupIdByName(param0, (byte) -122);
          if (!param3) {
            ProxyAuthenticationRequiredException.exitFullscreen(false);
          }
          var5 = param1.getFileIdByName((byte) -91, param2, var4_int);
          stackIn_3_0 = TextHotspotBounds.loadFirstRgbSpriteById(var4_int, param1, var5, 16711680);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_6_0 = var4;
          stackIn_6_1 = new StringBuilder().append("qk.D(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          stackIn_9_1 = ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',');
          if (param1 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          stackIn_12_1 = ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',');
          if (param2 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',').append(param3).append(')').toString());
        }
    }

    final static void exitFullscreen(boolean param0) {
        if (!param0) {
          field_a = (String) null;
          if (null != ArchiveSourceManager.field_l) {
            CheckboxPainter.detachCanvasInputListeners(-5, ArchiveSourceManager.field_l);
            ArchiveSourceManager.field_l.exitFullscreen(ResourceLoadingProgress.field_d, true);
            ArchiveSourceManager.field_l = null;
            DiskCacheWorker.field_g.requestFocus();
            return;
          }
          return;
        }
        if (null == ArchiveSourceManager.field_l) {
          return;
        }
        CheckboxPainter.detachCanvasInputListeners(-5, ArchiveSourceManager.field_l);
        ArchiveSourceManager.field_l.exitFullscreen(ResourceLoadingProgress.field_d, true);
        ArchiveSourceManager.field_l = null;
        DiskCacheWorker.field_g.requestFocus();
    }

    public static void clearStaticReferences(int param0) {
        field_a = null;
        field_b = null;
        field_d = null;
        if (param0 == 65280) {
          field_f = null;
          field_e = null;
          field_g = null;
          return;
        }
        field_f = (int[]) null;
        field_f = null;
        field_e = null;
        field_g = null;
    }

    final static FrameTimer createFrameClock(int param0) {
        if (param0 != 65280) {
          return (FrameTimer) null;
        }
        return (FrameTimer) ((Object) new NanoFrameTimer());
    }

    static {
        field_f = new int[128];
        field_c = false;
        field_a = "Creating a Jagex account is simple and free. Your account will remember your progress, highscores and achievements in every game. You can also use it to play some of our multiplayer games - and Jagex's other games!<br><br><col=2164A2>Please note - if you have a RuneScape account, you can click 'Go Back' and use your existing account to log in!</col>";
        field_b = new int[]{16777215, 16777215, 65280, 16711680, 16776960, 65535, 16776960, 16776960, 16711680, 16711680, 16711680, 65535, 65280, 16776960, 65280, 16746496, 16746496, 65535, 65535, 16711680, 16711680, 16711680, 16711680, 16711680, 16711680, 16711680, 16711680, 16711680, 16711680, 16711680, 16711680, 16711680, 16711680, 16711680, 16711680, 16777215, 65280, 16776960, 16777215, 65280, 16711680, 16711680, 16711680, 16711680, 16711680, 16711680, 16711680, 65280, 16711680, 16711680, 16711680, 16711680, 16711680, 16711680, 16711680, 16711680, 16711680, 16711680, 16711680, 16711680, 16711680, 16711680, 16711680, 16711680, 16711680, 16711680, 16711680, 16711680, 16711680, 16711680, 16711680, 16711680, 16711680, 16711680, 16711680, 16711680, 16711680};
        field_e = "Please wait";
        field_d = "Quit to website";
    }
}
