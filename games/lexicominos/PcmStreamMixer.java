/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class PcmStreamMixer extends PcmStream {
    private IntrusiveDeque field_m;
    private IntrusiveDeque field_l;
    private int field_o;
    private int field_n;

    private final void normalizeListenerDeadlines() {
        PcmMixerListener var1 = null;
        if (this.field_o > 0) {
          var1 = (PcmMixerListener) (this.field_l.beginForward(true));
          while (var1 != null) {
            var1.field_h = var1.field_h - this.field_o;
            var1 = (PcmMixerListener) (this.field_l.nextForward(2));
          }
          this.field_n = this.field_n - this.field_o;
          this.field_o = 0;
        }
    }

    final PcmStream nextChildStream() {
        return (PcmStream) (this.field_m.nextForward(2));
    }

    private final void insertListenerByDeadline(IntrusiveNode param0, PcmMixerListener param1) {
        while (true) {
          if (param0 == this.field_l.sentinel) {
            WordTileAnimation.insertNodeBefore(param0, 0, param1);
            this.field_n = ((PcmMixerListener) (this.field_l.sentinel.next)).field_h;
            return;
          }
          if (((PcmMixerListener) (param0)).field_h <= param1.field_h) {
            param0 = param0.next;
            continue;
          }
          break;
        }
        WordTileAnimation.insertNodeBefore(param0, 0, param1);
        this.field_n = ((PcmMixerListener) (this.field_l.sentinel.next)).field_h;
        return;
    }

    private final void skipChildFrames(int param0) {
        PcmStream var2 = (PcmStream) (this.field_m.beginForward(true));
        while (var2 != null) {
          var2.skipFrames(param0);
          var2 = (PcmStream) (this.field_m.nextForward(2));
        }
    }

    final synchronized void addChildStream(PcmStream param0) {
        this.field_m.addFirst(-68, param0);
    }

    final void playSample(PcmSample param0, int param1, int param2) {
        this.addChildStream(PcmSampleStream.createForPlaybackRate(param0, param1, param2));
    }

    final synchronized void skipFrames(int param0) {
        int var2 = 0;
        PcmMixerListener var3 = null;
        int var5 = 0;
        Throwable decompiledCaughtException = null;
        Object var4 = null;
        do {
          if (this.field_n < 0) {
            this.skipChildFrames(param0);
            return;
          }
          if (this.field_o + param0 < this.field_n) {
            this.field_o = this.field_o + param0;
            this.skipChildFrames(param0);
            return;
          }
          var2 = this.field_n - this.field_o;
          this.skipChildFrames(var2);
          param0 = param0 - var2;
          this.field_o = this.field_o + var2;
          this.normalizeListenerDeadlines();
          var3 = (PcmMixerListener) (this.field_l.beginForward(true));
          var4 = var3;
          synchronized (var4) {
            var5 = var3.onScheduledEvent(this);
            if (var5 >= 0) {
              var3.field_h = var5;
              this.insertListenerByDeadline(var3.next, var3);
            } else {
              var3.field_h = 0;
              this.removeListener(var3);
            }
          }
        } while (param0 != 0);
        return;
    }

    final int getSchedulingCost() {
        return 0;
    }

    final PcmStream firstChildStream() {
        return (PcmStream) (this.field_m.beginForward(true));
    }

    private final void mixChildStreams(int[] param0, int param1, int param2) {
        PcmStream var4 = (PcmStream) (this.field_m.beginForward(true));
        while (var4 != null) {
          var4.mixOrSkipFrames(param0, param1, param2);
          var4 = (PcmStream) (this.field_m.nextForward(2));
        }
    }

    final synchronized void mixInto(int[] param0, int param1, int param2) {
        int var4 = 0;
        PcmMixerListener var5 = null;
        int var7 = 0;
        Throwable decompiledCaughtException = null;
        Object var6 = null;
        do {
          if (this.field_n < 0) {
            this.mixChildStreams(param0, param1, param2);
            return;
          }
          if (this.field_o + param2 < this.field_n) {
            this.field_o = this.field_o + param2;
            this.mixChildStreams(param0, param1, param2);
            return;
          }
          var4 = this.field_n - this.field_o;
          this.mixChildStreams(param0, param1, var4);
          param1 = param1 + var4;
          param2 = param2 - var4;
          this.field_o = this.field_o + var4;
          this.normalizeListenerDeadlines();
          var5 = (PcmMixerListener) (this.field_l.beginForward(true));
          var6 = var5;
          synchronized (var6) {
            var7 = var5.onScheduledEvent(this);
            if (var7 >= 0) {
              var5.field_h = var7;
              this.insertListenerByDeadline(var5.next, var5);
            } else {
              var5.field_h = 0;
              this.removeListener(var5);
            }
          }
        } while (param2 != 0);
        return;
    }

    private final void removeListener(PcmMixerListener param0) {
        param0.unlink((byte) -119);
        param0.onRemovedFromMixer();
        IntrusiveNode var2 = this.field_l.sentinel.next;
        if (var2 == this.field_l.sentinel) {
          this.field_n = -1;
        } else {
          this.field_n = ((PcmMixerListener) (var2)).field_h;
        }
    }

    public PcmStreamMixer() {
        this.field_m = new IntrusiveDeque();
        this.field_l = new IntrusiveDeque();
        this.field_o = 0;
        this.field_n = -1;
    }
}
