/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

final class CheckboxWidget extends ButtonWidget {
    static IntrusiveDeque field_C;
    static int field_B;

    final static boolean hasFriendWithName(byte param0, String param1) {
        RuntimeException var2 = null;
        boolean stackIn_5_0 = false;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 <= 84) {
            field_B = 72;
          }
          stackIn_5_0 = (null != BufferedRandomAccessFile.findFriendByName(param1, -1));
          return stackIn_5_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_8_0 = var2;
          stackIn_8_1 = new StringBuilder().append("em.S(").append(param0).append(',');
          if (param1 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(')').toString());
        }
    }

    final static ResourceArchive openCachedResourceArchive(boolean param0, int param1, boolean param2, boolean param3, int param4, int param5) {
        try {
          Object var6 = null;
          Object var7 = null;
          CachedArchiveSource var8 = null;
          ResourceArchive stackIn_12_0 = null;
          ResourceArchive stackIn_16_0 = null;
          Throwable decompiledCaughtException = null;
          try {
            var6 = null;
            if (null != ArchiveLoadStage.field_g.field_t) {
              HighscoreAndArchiveState.field_f = new BufferedRandomAccessFile(ArchiveLoadStage.field_g.field_t, 5200, 0);
              ArchiveLoadStage.field_g.field_t = null;
              var6 = new SectorCacheStore(255, HighscoreAndArchiveState.field_f, new BufferedRandomAccessFile(ArchiveLoadStage.field_g.field_i, 12000, 0), 2097152);
            }
            var7 = null;
            if (HighscoreAndArchiveState.field_f != null) {
              if (TextHotspotBounds.field_o == null) {
                TextHotspotBounds.field_o = new BufferedRandomAccessFile[ArchiveLoadStage.field_g.field_e.length];
              }
              if (null == TextHotspotBounds.field_o[param1]) {
                TextHotspotBounds.field_o[param1] = new BufferedRandomAccessFile(ArchiveLoadStage.field_g.field_e[param1], 12000, 0);
                ArchiveLoadStage.field_g.field_e[param1] = null;
              }
              var7 = new SectorCacheStore(param1, HighscoreAndArchiveState.field_f, TextHotspotBounds.field_o[param1], 2097152);
            }
            var8 = ArchiveSourceManager.field_h.getOrCreateArchiveSource(-24559, (SectorCacheStore) (var6), param1, (SectorCacheStore) (var7), param0);
            if (param5 != 50) {
              stackIn_12_0 = (ResourceArchive) null;
              return stackIn_12_0;
            }
            if (param2) {
              var8.prefetchAllGroups(-1);
            }
            stackIn_16_0 = new ResourceArchive(var8, param3, param4);
            return stackIn_16_0;
          } catch (java.io.IOException decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var6 = (IOException) (Object) decompiledCaughtException;
            throw new RuntimeException(((IOException) (var6)).toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final static void sleepMillis(long param0, boolean param1) {
        if (param0 <= 0L) {
          return;
        }
        if (param1) {
          field_C = (IntrusiveDeque) null;
          if (0L == param0 % 10L) {
            WidgetAppearanceState.sleepIgnoringInterrupts(param0 - 1L, (byte) -50);
            WidgetAppearanceState.sleepIgnoringInterrupts(1L, (byte) -50);
            return;
          }
          WidgetAppearanceState.sleepIgnoringInterrupts(param0, (byte) -50);
          return;
        }
        if (0L == param0 % 10L) {
          WidgetAppearanceState.sleepIgnoringInterrupts(param0 - 1L, (byte) -50);
          WidgetAppearanceState.sleepIgnoringInterrupts(1L, (byte) -50);
          return;
        }
        WidgetAppearanceState.sleepIgnoringInterrupts(param0, (byte) -50);
    }

    public static void resetDeclaredStaticState(int param0) {
        if (param0 != -27714) {
          field_B = 50;
          field_C = null;
          return;
        }
        field_C = null;
    }

    private CheckboxWidget(String param0, WidgetEventListener param1) {
        this(param0, GzipDecompressor.field_b.field_i, param1);
        try {
          this.field_h = GzipDecompressor.field_b.field_l;
        } catch (RuntimeException runtimeException) {
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) runtimeException), "em.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final static void postAwtWakeupEvent(Object param0, byte param1, PlatformTaskDispatcher param2) {
        int var3_int = 0;
        RuntimeException stackIn_17_0 = null;
        StringBuilder stackIn_17_1 = null;
        String stackIn_18_2 = null;
        StringBuilder stackIn_20_1 = null;
        String stackIn_21_2 = null;
        Throwable decompiledCaughtException = null;
        Exception var3 = null;
        RuntimeException var3_ref = null;
        int var4 = 0;
        String var5 = null;
        var4 = MonkeyPuzzle2.field_F ? 1 : 0;
        try {
          if (param2.field_b == null) {
            return;
          }
          for (var3_int = 0; 50 > var3_int; var3_int++) {
            if (param2.field_b.peekEvent() != null) {
              CheckboxWidget.sleepMillis(1L, false);
              continue;
            }
            break;
          }
          if (param1 != -101) {
            var5 = (String) null;
            CheckboxWidget.hasFriendWithName((byte) -42, (String) null);
          }
          try {
            if (param0 == null) {
              return;
            }
            param2.field_b.postEvent((java.awt.AWTEvent) ((Object) new java.awt.event.ActionEvent(param0, 1001, "dummy")));
            return;
          } catch (java.lang.Exception decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var3 = (Exception) (Object) decompiledCaughtException;
            return;
          }
        } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
          decompiledCaughtException = decompiledCaughtParameter1;
          var3_ref = (RuntimeException) (Object) decompiledCaughtException;
          stackIn_17_0 = var3_ref;
          stackIn_17_1 = new StringBuilder().append("em.BA(");
          if (param0 == null) {
            stackIn_18_2 = "null";
          } else {
            stackIn_18_2 = "{...}";
          }
          stackIn_20_1 = ((StringBuilder) (Object) stackIn_17_1).append(stackIn_18_2).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_21_2 = "null";
          } else {
            stackIn_21_2 = "{...}";
          }
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) stackIn_17_0), ((StringBuilder) (Object) stackIn_20_1).append(stackIn_21_2).append(')').toString());
        }
    }

    private CheckboxWidget(String param0, WidgetRenderer param1, WidgetEventListener param2) {
        super(param0, param1, param2);
        try {
          this.field_h = GzipDecompressor.field_b.field_l;
        } catch (RuntimeException runtimeException) {
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) runtimeException), "em.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    final void activateFromInput(int param0, int param1, int param2, int param3) {
        this.field_u = !this.field_u ? true : false;
        if (param0 < -23) {
          super.activateFromInput(-48, param1, param2, param3);
          return;
        }
        CheckboxWidget.resetDeclaredStaticState(-109);
        super.activateFromInput(-48, param1, param2, param3);
    }

    CheckboxWidget(String param0, WidgetEventListener param1, boolean param2) {
        this(param0, param1);
        try {
          this.field_u = param2 ? true : false;
        } catch (RuntimeException runtimeException) {
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) runtimeException), "em.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ')');
        }
    }

    static {
        field_C = new IntrusiveDeque();
    }
}
