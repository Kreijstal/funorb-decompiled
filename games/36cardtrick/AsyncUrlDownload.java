/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

final class AsyncUrlDownload implements Runnable {
    private PlatformTask field_k;
    private int field_i;
    private PacketBuffer field_c;
    private PlatformTask field_j;
    private PlatformTaskDispatcher field_f;
    static String field_e;
    static SecondaryNodeHashTable field_d;
    static String field_g;
    private PlatformTask field_b;
    private java.net.URL field_a;
    private DataInputStream field_h;

    public final void run() {
        try {
          int var1_int = 0;
          Object var1 = null;
          Throwable var2 = null;
          int var4 = 0;
          Throwable decompiledCaughtException = null;
          Object var2_ref = null;
          var4 = Main.field_T;
          try {
            while (this.field_c.position < this.field_c.payload.length) {
              var1_int = this.field_h.read(this.field_c.payload, this.field_c.position, this.field_c.payload.length - this.field_c.position);
              if (var1_int >= 0) {
                this.field_c.position = this.field_c.position + var1_int;
                continue;
              }
              break;
            }
            if (this.field_c.position == this.field_c.payload.length) {
              throw AsyncUrlDownload.<RuntimeException>throwUnchecked(new Exception("HG1: " + this.field_c.payload.length + " " + this.field_a));
            }
            var1 = this;
            synchronized (var1) {
              this.finalize();
              this.field_i = 3;
            }
          } catch (java.lang.Exception decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var1 = (Exception) (Object) decompiledCaughtException;
            var2_ref = this;
            synchronized (var2_ref) {
              this.finalize();
              this.field_i = this.field_i + 1;
            }
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final static void snapshotInputForFrame(int param0) {
        Throwable decompiledCaughtException = null;
        Object var1 = null;
        var1 = DropTargetWidgetContainer.field_B;
        synchronized (var1) {
          IntrusiveDequeIterator.field_a = IntrusiveDequeIterator.field_a + 1;
          DebouncedFieldValidator.field_c = GzipInflater.field_a;
          ButtonSpritesAndOverlayState.field_b = OutlinedTextWidgetRenderer.field_s;
          AchievementQueueAndOverlayResources.field_e = QuickChatPhraseDefinition.field_s;
          ArchiveIndex.field_s = AudioAndViewportState.field_d;
          if (param0 > -48) {
            AsyncUrlDownload.clearStaticReferences(-41);
          }
          AudioAndViewportState.field_d = false;
          LeaderboardDataRequest.field_h = LogoMeshResources.field_b;
          MouseInputHandler.field_a = PointerAndMeshState.field_d;
          ResizableModalDialog.field_N = FrameTimer.field_b;
          LogoMeshResources.field_b = 0;
        }
    }

    final synchronized boolean pollDownloadCompletion(boolean param0) {
        Throwable decompiledCaughtException = null;
        IOException var2 = null;
        OutputStream var3 = null;
        java.net.Socket var4 = null;
        CharSequence var5 = null;
        if (this.field_i >= 2) {
          return true;
        }
        if (this.field_i == 0) {
          if (null == this.field_k) {
            this.field_k = this.field_f.requestUrlStream(this.field_a, param0);
          }
          if (0 == this.field_k.status) {
            return false;
          }
          if (this.field_k.status != 1) {
            this.field_i = this.field_i + 1;
            this.field_k = null;
            return false;
          }
        }
        if (1 == this.field_i) {
          if (this.field_j == null) {
            this.field_j = this.field_f.requestDirectSocket(this.field_a.getHost(), (byte) -78, 443);
          }
          if (0 == this.field_j.status) {
            return false;
          }
          if (this.field_j.status != 1) {
            this.field_i = this.field_i + 1;
            this.field_j = null;
            return false;
          }
        }
        if (this.field_h == null) {
          try {
            if (0 == this.field_i) {
              this.field_h = (DataInputStream) (this.field_k.result);
            }
            if (1 == this.field_i) {
              var4 = (java.net.Socket) (this.field_j.result);
              var4.setSoTimeout(10000);
              var3 = var4.getOutputStream();
              var3.write(17);
              var5 = (CharSequence) ((Object) ("JAGGRAB " + this.field_a.getFile() + "\n\n"));
              var3.write(WhirlpoolHasher.encodeCp1252Bytes(var5, (byte) -127));
              this.field_h = new DataInputStream(var4.getInputStream());
            }
            this.field_c.position = 0;
          } catch (java.io.IOException decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var2 = (IOException) (Object) decompiledCaughtException;
            this.finalize();
            this.field_i = this.field_i + 1;
          }
        }
        if (this.field_b == null) {
          this.field_b = this.field_f.requestThreadStart(0, 5, (Runnable) (this));
        }
        if (!param0) {
          return false;
        }
        if (0 == this.field_b.status) {
          return false;
        }
        if (this.field_b.status == 1) {
          return false;
        }
        this.finalize();
        this.field_i = this.field_i + 1;
        return false;
    }

    final static boolean isAllowedPlayerNameCharacter(char param0, int param1) {
        char[] var2 = null;
        RuntimeException var2_ref = null;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        char[] var6 = null;
        RuntimeException decompiledCaughtException = null;
        char[] var2Lifetime1;
        int var3Lifetime1;
        int var4Lifetime1;
        var5 = Main.field_T;
        try {
          if (Character.isISOControl(param0)) {
            return false;
          }
          if (SecondaryNodeHashTable.isAsciiLetterOrDigit(param0, false)) {
            return true;
          }
          var6 = AwtRasterBuffer.field_f;
          var2 = var6;
          for (var3 = param1; var6.length > var3; var3++) {
            var4 = var6[var3];
            if (param0 == var4) {
              return true;
            }
          }
          var2Lifetime1 = AccountAgeAndContactCount.field_a;
          for (var3Lifetime1 = 0; var3Lifetime1 < var2Lifetime1.length; var3Lifetime1++) {
            var4Lifetime1 = var2Lifetime1[var3Lifetime1];
            if (var4Lifetime1 == param0) {
              return true;
            }
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) var2_ref), "rf.C(" + param0 + ',' + param1 + ')');
        }
    }

    protected final void finalize() {
        if (null != this.field_k) {
          if (null != this.field_k.result) {
            try {
              ((DataInputStream) (this.field_k.result)).close();
            } catch (Exception exception) {
            }
          }
          this.field_k = null;
        }
        if (this.field_j != null) {
          if (null != this.field_j.result) {
            try {
              ((java.net.Socket) (this.field_j.result)).close();
            } catch (Exception exception) {
            }
          }
          this.field_j = null;
        }
        if (null != this.field_h) {
          try {
            this.field_h.close();
          } catch (Exception exception) {
          }
          this.field_h = null;
        }
        this.field_b = null;
    }

    public static void clearStaticReferences(int param0) {
        if (param0 != -19749) {
          return;
        }
        field_e = null;
        field_g = null;
        field_d = null;
    }

    final static void sortAndLimitScoreRows(int param0, int param1) {
        int var2_int = 0;
        int var3 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        var3 = Main.field_T;
        try {
          AgeValidator.sortRankingRange(NameSuggestionsPanel.field_F, param1, DirectByteArrayStore.field_f, 0, true, TextHotspotBounds.field_h, 8192);
          if (param0 != -23243) {
            AsyncUrlDownload.snapshotInputForFrame(-100);
          }
          for (var2_int = 0; DirectByteArrayStore.field_f > var2_int; var2_int++) {
            GameMenuScreen.field_c[param1 + var2_int] = var2_int;
          }
          AgeValidator.sortRankingRange(MusicLoadAndRankingState.field_d, param1 + param1, DirectByteArrayStore.field_f + param1, param1, false, PlayerStatsRequest.field_g, 8192);
          if (param1 < DirectByteArrayStore.field_f) {
            DirectByteArrayStore.field_f = param1;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) var2), "rf.E(" + param0 + ',' + param1 + ')');
        }
    }

    final PacketBuffer getDownloadedResponse(int param0) {
        if (param0 >= -31) {
          return (PacketBuffer) null;
        }
        if (this.field_i != 3) {
          return null;
        }
        return this.field_c;
    }

    AsyncUrlDownload(PlatformTaskDispatcher param0, java.net.URL param1, int param2) {
        try {
          this.field_a = param1;
          this.field_f = param0;
          this.field_c = new PacketBuffer(param2);
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) runtimeException), "rf.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ')');
        }
    }

    static {
        field_e = "Difficulty: Easy";
        field_g = "If you do nothing the game will revert to normal view in <%0> second.";
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> RuntimeException throwUnchecked(Throwable throwable) throws T {
        throw (T) throwable;
    }
}
