/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class PcmStreamMixer extends PcmStream {
    private IntrusiveDeque field_k;
    private IntrusiveDeque field_j;
    private int field_m;
    private int field_l;

    final int getSchedulingCost() {
        return 0;
    }

    final synchronized void removeChildStream(PcmStream param0) {
        param0.unlink(4);
    }

    final void playSampleWithDelay(PcmSample param0, int param1, int param2, int param3) {
        this.addChildStreamWithDelay(PcmSampleStream.createForPlaybackRate(param0, param1, param2), param3);
    }

    private final void skipChildFrames(int param0) {
        PcmStream var2 = (PcmStream) (this.field_k.beginForward(-3905));
        while (var2 != null) {
          var2.skipFrames(param0);
          var2 = (PcmStream) (this.field_k.nextForward(-16913));
        }
    }

    private final void addChildStreamWithDelay(PcmStream param0, int param1) {
        if (param1 > 0) {
          param0 = (PcmStream) ((Object) RotarySelectorRenderer.createDelayedPcmStream(29723, param1, param0));
        }
        this.addChildStream(param0);
    }

    final synchronized void removeOwnedListener(PcmMixerListener param0) {
        if (param0.field_g == null) {
          return;
        }
        if (param0.field_g == this) {
          this.normalizeListenerDeadlines();
          this.removeListener(param0);
          return;
        }
        throw new RuntimeException();
    }

    final void playSample(PcmSample param0, int param1, int param2) {
        this.addChildStream(PcmSampleStream.createForPlaybackRate(param0, param1, param2));
    }

    final PcmStream firstChildStream() {
        return (PcmStream) (this.field_k.beginForward(-3905));
    }

    final synchronized void skipFrames(int param0) {
        int var2 = 0;
        PcmMixerListener var3 = null;
        int var5 = 0;
        Throwable decompiledCaughtException = null;
        Object var4 = null;
        do {
          if (this.field_l < 0) {
            this.skipChildFrames(param0);
            return;
          }
          if (this.field_m + param0 < this.field_l) {
            this.field_m = this.field_m + param0;
            this.skipChildFrames(param0);
            return;
          }
          var2 = this.field_l - this.field_m;
          this.skipChildFrames(var2);
          param0 = param0 - var2;
          this.field_m = this.field_m + var2;
          this.normalizeListenerDeadlines();
          var3 = (PcmMixerListener) (this.field_j.beginForward(-3905));
          var4 = var3;
          synchronized (var4) {
            var5 = var3.onScheduledEvent(this);
            if (var5 >= 0) {
              var3.field_f = var5;
              this.insertListenerByDeadline(var3.next, var3);
            } else {
              var3.field_f = 0;
              this.removeListener(var3);
            }
          }
        } while (param0 != 0);
        return;
    }

    final PcmStream nextChildStream() {
        return (PcmStream) (this.field_k.nextForward(-16913));
    }

    final synchronized void addChildStream(PcmStream param0) {
        this.field_k.addFirst(-97, param0);
    }

    private final void mixChildStreams(int[] param0, int param1, int param2) {
        PcmStream var4 = (PcmStream) (this.field_k.beginForward(-3905));
        while (var4 != null) {
          var4.mixOrSkipFrames(param0, param1, param2);
          var4 = (PcmStream) (this.field_k.nextForward(-16913));
        }
    }

    final synchronized void addListener(PcmMixerListener param0) {
        if (param0.field_g == null) {
          this.normalizeListenerDeadlines();
          param0.field_g = this;
          param0.onAddedToMixer();
          this.insertListenerByDeadline(this.field_j.sentinel.next, param0);
          return;
        }
        throw new RuntimeException();
    }

    private final void removeListener(PcmMixerListener param0) {
        param0.unlink(4);
        param0.onRemovedFromMixer();
        param0.field_g = null;
        IntrusiveNode var2 = this.field_j.sentinel.next;
        if (var2 == this.field_j.sentinel) {
          this.field_l = -1;
        } else {
          this.field_l = ((PcmMixerListener) (var2)).field_f;
        }
    }

    final synchronized void mixInto(int[] param0, int param1, int param2) {
        int var4 = 0;
        PcmMixerListener var5 = null;
        int var7 = 0;
        Throwable decompiledCaughtException = null;
        Object var6 = null;
        do {
          if (this.field_l < 0) {
            this.mixChildStreams(param0, param1, param2);
            return;
          }
          if (this.field_m + param2 < this.field_l) {
            this.field_m = this.field_m + param2;
            this.mixChildStreams(param0, param1, param2);
            return;
          }
          var4 = this.field_l - this.field_m;
          this.mixChildStreams(param0, param1, var4);
          param1 = param1 + var4;
          param2 = param2 - var4;
          this.field_m = this.field_m + var4;
          this.normalizeListenerDeadlines();
          var5 = (PcmMixerListener) (this.field_j.beginForward(-3905));
          var6 = var5;
          synchronized (var6) {
            var7 = var5.onScheduledEvent(this);
            if (var7 >= 0) {
              var5.field_f = var7;
              this.insertListenerByDeadline(var5.next, var5);
            } else {
              var5.field_f = 0;
              this.removeListener(var5);
            }
          }
        } while (param2 != 0);
        return;
    }

    private final void normalizeListenerDeadlines() {
        PcmMixerListener var1 = null;
        if (this.field_m > 0) {
          var1 = (PcmMixerListener) (this.field_j.beginForward(-3905));
          while (var1 != null) {
            var1.field_f = var1.field_f - this.field_m;
            var1 = (PcmMixerListener) (this.field_j.nextForward(-16913));
          }
          this.field_l = this.field_l - this.field_m;
          this.field_m = 0;
        }
    }

    private final void insertListenerByDeadline(IntrusiveNode param0, PcmMixerListener param1) {
        while (true) {
          if (param0 == this.field_j.sentinel) {
            EditableTextField.insertNodeBefore(param0, param1, false);
            this.field_l = ((PcmMixerListener) (this.field_j.sentinel.next)).field_f;
            return;
          }
          if (((PcmMixerListener) (param0)).field_f <= param1.field_f) {
            param0 = param0.next;
            continue;
          }
          break;
        }
        EditableTextField.insertNodeBefore(param0, param1, false);
        this.field_l = ((PcmMixerListener) (this.field_j.sentinel.next)).field_f;
        return;
    }

    public PcmStreamMixer() {
        this.field_k = new IntrusiveDeque();
        this.field_j = new IntrusiveDeque();
        this.field_m = 0;
        this.field_l = -1;
    }
}
