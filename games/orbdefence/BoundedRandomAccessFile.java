/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

final class BoundedRandomAccessFile {
    static QuickChatParameterType field_j;
    private RandomAccessFile field_d;
    static int field_b;
    static String field_c;
    private long field_e;
    static int[] field_i;
    static String field_a;
    static String field_k;
    static String field_h;
    private long field_g;
    static String field_f;

    protected final void finalize() throws Throwable {
        if (null != this.field_d) {
          System.out.println("");
          this.close(100);
        }
    }

    final static void drawNoticeWithSpriteFrame(int param0, int param1, boolean param2, RgbSprite[] param3) {
        try {
          ContextualClientException.field_b = new NineSliceFrame(param3);
          CachedArchiveSource.field_z = param1;
          RememberedLoginMethod.field_d = param0;
          ClientNoticeArtwork.drawClientNoticeFrame(-1178583839);
          if (param2) {
            BoundedRandomAccessFile.clearStaticReferences(74);
          }
        } catch (RuntimeException runtimeException) {
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) runtimeException), "gl.D(" + param0 + ',' + param1 + ',' + param2 + ',' + (param3 != null ? "{...}" : "null") + ')');
        }
    }

    final static boolean initializeMenuPageLayouts(int param0) {
        int var1 = 0;
        int var2 = 0;
        int var1Lifetime1;
        int var2Lifetime1;
        int var2Lifetime2;
        int var2Lifetime3;
        if (RasterStateSnapshot.field_q[0] != null) {
          return false;
        }
        AchievementNotification.defineMenuPageLayout(170, 470, 34, (byte) -92, new int[]{26, 0, 3, 12, 13, 4, 2, 14, 11}, 0, 160);
        AchievementNotification.defineMenuPageLayout(50, 288, 32, (byte) -87, new int[]{1, 12, 13, 3, 25, 7}, 1, 200);
        AchievementNotification.defineMenuPageLayout(200, 440, 32, (byte) -90, new int[]{15, 5}, 2, 400);
        AchievementNotification.defineMenuPageLayout(170, 470, 32, (byte) -79, new int[]{17, 6, 18}, 3, 430);
        AchievementNotification.defineMenuPageLayout(260, 512, 32, (byte) -103, new int[]{15, 5}, 4, 400);
        AchievementNotification.defineMenuPageLayout(260, 498, 32, (byte) -121, new int[]{2, 5}, 5, 400);
        AchievementNotification.defineMenuPageLayout(170, 470, 32, (byte) -96, new int[]{15, 16}, 6, 200);
        AchievementNotification.defineMenuPageLayout(50, 288, 32, (byte) -116, new int[]{}, 7, 400);
        AchievementNotification.defineMenuPageLayout(100, 540, 32, (byte) -122, new int[]{19, 20, 21, 22, 23, 24, 15, 5}, 8, 300);
        if (param0 != 10489) {
          field_h = (String) null;
          FrameTimer.field_c = TextHotspotBounds.field_t.stringWidth(MusicPatchPcmStream.field_n[12]);
          var1 = TextHotspotBounds.field_t.stringWidth(MusicPatchPcmStream.field_n[13]);
          if (var1 > FrameTimer.field_c) {
            FrameTimer.field_c = var1;
            var2 = TextHotspotBounds.field_t.field_E - (-TextHotspotBounds.field_t.field_B - 4);
            StartupMesh.field_o[6] = var2 + TextHotspotBounds.field_t.field_B + (200 + TextHotspotBounds.field_t.field_H);
            IterableNodeHashTable.field_e[6] = 2 * var2 + 30;
            return true;
          }
          var2Lifetime3 = TextHotspotBounds.field_t.field_E - (-TextHotspotBounds.field_t.field_B - 4);
          StartupMesh.field_o[6] = var2Lifetime3 + TextHotspotBounds.field_t.field_B + (200 + TextHotspotBounds.field_t.field_H);
          IterableNodeHashTable.field_e[6] = 2 * var2Lifetime3 + 30;
          return true;
        }
        FrameTimer.field_c = TextHotspotBounds.field_t.stringWidth(MusicPatchPcmStream.field_n[12]);
        var1Lifetime1 = TextHotspotBounds.field_t.stringWidth(MusicPatchPcmStream.field_n[13]);
        if (var1Lifetime1 <= FrameTimer.field_c) {
          var2Lifetime1 = TextHotspotBounds.field_t.field_E - (-TextHotspotBounds.field_t.field_B - 4);
          StartupMesh.field_o[6] = var2Lifetime1 + TextHotspotBounds.field_t.field_B + (200 + TextHotspotBounds.field_t.field_H);
          IterableNodeHashTable.field_e[6] = 2 * var2Lifetime1 + 30;
          return true;
        }
        FrameTimer.field_c = var1Lifetime1;
        var2Lifetime2 = TextHotspotBounds.field_t.field_E - (-TextHotspotBounds.field_t.field_B - 4);
        StartupMesh.field_o[6] = var2Lifetime2 + TextHotspotBounds.field_t.field_B + (200 + TextHotspotBounds.field_t.field_H);
        IterableNodeHashTable.field_e[6] = 2 * var2Lifetime2 + 30;
        return true;
    }

    public static void clearStaticReferences(int param0) {
        field_a = null;
        field_i = null;
        field_f = null;
        field_k = null;
        field_j = null;
        if (param0 == 128) {
          field_c = null;
          field_h = null;
          return;
        }
        BoundedRandomAccessFile.clearStaticReferences(78);
        field_c = null;
        field_h = null;
    }

    final void write(int param0, byte param1, int param2, byte[] param3) throws IOException {
        try {
          int var5_int = 5 / ((65 - param1) / 60);
          if ((this.field_g + (long)param2) > this.field_e) {
            this.field_d.seek(this.field_e);
            this.field_d.write(1);
            throw new EOFException();
          }
          this.field_d.write(param3, param0, param2);
          this.field_g = this.field_g + (long)param2;
        } catch (RuntimeException runtimeException) {
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) runtimeException), "gl.G(" + param0 + ',' + param1 + ',' + param2 + ',' + (param3 != null ? "{...}" : "null") + ')');
        }
    }

    final int read(int param0, int param1, int param2, byte[] param3) throws IOException {
        int var5_int = 0;
        RuntimeException var5 = null;
        int stackIn_5_0 = 0;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var5_int = this.field_d.read(param3, param0, param1);
          if (var5_int > 0) {
            this.field_g = this.field_g + (long)var5_int;
          }
          if (param2 != -4837) {
            BoundedRandomAccessFile.clearStaticReferences(7);
          }
          stackIn_5_0 = var5_int;
          return stackIn_5_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_8_0 = var5;
          stackIn_8_1 = new StringBuilder().append("gl.E(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(')').toString());
        }
    }

    final void close(int param0) throws IOException {
        if (null != this.field_d) {
          this.field_d.close();
          this.field_d = null;
          if (param0 < 6) {
            field_f = (String) null;
            return;
          }
          return;
        }
        if (param0 >= 6) {
          return;
        }
        field_f = (String) null;
    }

    final void seek(int param0, long param1) throws IOException {
        if (param0 == -9025) {
          this.field_d.seek(param1);
          this.field_g = param1;
          return;
        }
        BoundedRandomAccessFile.initializeMenuPageLayouts(-115);
        this.field_d.seek(param1);
        this.field_g = param1;
    }

    final long length(int param0) throws IOException {
        if (param0 != 1) {
          BoundedRandomAccessFile.clearStaticReferences(-119);
          return this.field_d.length();
        }
        return this.field_d.length();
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
          this.field_d = new RandomAccessFile(param0, param1);
          this.field_e = param2;
          this.field_g = 0L;
          var5_int = this.field_d.read();
          if (var5_int != -1 &&
            !param1.equals("r")) {
            this.field_d.seek(0L);
            this.field_d.write(var5_int);
          }
          this.field_d.seek(0L);
        } catch (RuntimeException runtimeException) {
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) runtimeException), "gl.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ')');
        }
    }

    static {
        field_j = new QuickChatParameterType(9, 0, 4, 1);
        field_c = "BARRIER";
        field_i = new int[128];
        field_a = "Music: ";
        field_h = "Email: ";
        field_k = "Just play";
        field_f = "Highscores";
    }
}
