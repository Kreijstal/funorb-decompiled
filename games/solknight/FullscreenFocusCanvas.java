/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class FullscreenFocusCanvas extends java.awt.Canvas implements java.awt.event.FocusListener {
    static int field_b;
    static int field_e;
    volatile boolean field_a;
    java.awt.Frame field_c;
    static boolean field_d;

    public final void focusLost(java.awt.event.FocusEvent param0) {
        try {
          this.field_a = true;
        } catch (RuntimeException runtimeException) {
          throw MusicPatch.wrapClientException((Throwable) ((Object) runtimeException), "jg.focusLost(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    public final void focusGained(java.awt.event.FocusEvent param0) {
    }

    final static void resendQueuedHighscoreRequests(int param0, byte param1) {
        int var3 = 0;
        PendingScoreSubmission var4 = null;
        LeaderboardTable var5 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        var3 = SolKnight.field_L ? 1 : 0;
        try {
          var4 = (PendingScoreSubmission) (PcmOutputWorker.field_c.beginBackward((byte) 51));
          while (var4 != null) {
            AccountAndGameInputState.writeHighscoreSubmission(false, param0, var4);
            var4 = (PendingScoreSubmission) (PcmOutputWorker.field_c.nextBackward(-121));
          }
          if (param1 >= -25) {
            field_e = -52;
          }
          var5 = (LeaderboardTable) (IsaacRandom.field_b.beginBackward((byte) 51));
          while (var5 != null) {
            WhirlpoolHasher.writeHighscoreTableRequest(var5, param0, -24045);
            var5 = (LeaderboardTable) (IsaacRandom.field_b.nextBackward(-119));
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw MusicPatch.wrapClientException((Throwable) ((Object) var2), "jg.C(" + param0 + ',' + param1 + ')');
        }
    }

    final void exitFullscreen(int param0, PlatformTaskDispatcher param1) {
        if (param0 != -3680) {
          return;
        }
        try {
          FullscreenAndAppletSupport.exitFullscreenAndDisposeFrame(param1, this.field_c, (byte) 126);
        } catch (RuntimeException runtimeException) {
          throw MusicPatch.wrapClientException((Throwable) ((Object) runtimeException), "jg.D(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final static void playMusicTrack(MusicTrack param0, int param1, boolean param2) {
        try {
          int var3_int = -44 / ((param1 - 35) / 40);
          InsetInputFieldRenderer.changeMusicTrack(param2, 123, 256, param0);
        } catch (RuntimeException runtimeException) {
          throw MusicPatch.wrapClientException((Throwable) ((Object) runtimeException), "jg.E(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ')');
        }
    }

    public final void update(java.awt.Graphics param0) {
    }

    final static String normalizeAccountName(CharSequence param0, int param1) {
        int var6 = 0;
        StringBuilder discarded$0 = null;
        Object stackIn_16_0 = null;
        RuntimeException stackIn_30_0 = null;
        StringBuilder stackIn_30_1 = null;
        String stackIn_31_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        StringBuilder var5 = null;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        var9 = SolKnight.field_L ? 1 : 0;
        try {
          if (param0 == null) {
            return null;
          }
          var2_int = 0;
          var3 = param0.length();
          while (var2_int < var3) {
            if (IntrusiveDequeIterator.isAccountNameSeparator(param0.charAt(var2_int), true)) {
              var2_int++;
              continue;
            }
            break;
          }
          while (var2_int < var3) {
            if (IntrusiveDequeIterator.isAccountNameSeparator(param0.charAt(var3 - 1), true)) {
              var3--;
              continue;
            }
            break;
          }
          var4 = var3 - var2_int;
          if (~var4 > param1) {
            return null;
          }
          if (var4 > 12) {
            stackIn_16_0 = null;
            return (String) (stackIn_16_0);
          }
          var5 = new StringBuilder(var4);
          for (var6 = var2_int; var3 > var6; var6++) {
            var7 = param0.charAt(var6);
            if (StripedProgressWidget.isAllowedDisplayNameCharacter(param1 + 2, (char) var7)) {
              var8 = AccountMenuPainter.normalizeAccountNameCharacter(2, (char) var7);
              if (var8 != 0) {
                discarded$0 = var5.append((char) var8);
              }
            }
          }
          if (0 != var5.length()) {
            return var5.toString();
          }
          return null;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_30_0 = var2;
          stackIn_30_1 = new StringBuilder().append("jg.B(");
          if (param0 == null) {
            stackIn_31_2 = "null";
          } else {
            stackIn_31_2 = "{...}";
          }
          throw MusicPatch.wrapClientException((Throwable) ((Object) stackIn_30_0), ((StringBuilder) (Object) stackIn_30_1).append(stackIn_31_2).append(',').append(param1).append(')').toString());
        }
    }

    final static void closeAccountFlow(byte param0) {
        MenuAndAccountFlowState.dismissAccountDialogs(param0 + 174);
        if (param0 != 81) {
          field_d = false;
        }
    }

    FullscreenFocusCanvas() {
    }

    public final void paint(java.awt.Graphics param0) {
    }

    static {
        field_b = 0;
        field_e = -1;
        field_d = false;
    }
}
