/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class PcmStreamMixer extends PcmStream {
    private IntrusiveDeque field_k;
    private IntrusiveDeque field_j;
    private int field_l;
    private int field_i;

    private final void removeListener(PcmMixerListener param0) {
        param0.unlink(-126);
        param0.onRemovedFromMixer();
        IntrusiveNode var2 = this.field_j.sentinel.next;
        if (var2 == this.field_j.sentinel) {
          this.field_i = -1;
        } else {
          this.field_i = ((PcmMixerListener) (var2)).field_e;
        }
    }

    private final void insertListenerByDeadline(IntrusiveNode param0, PcmMixerListener param1) {
        while (true) {
          if (param0 == this.field_j.sentinel) {
            InstrumentPatch.insertAdjacentNodeWithIntGuard(-20, param0, param1);
            this.field_i = ((PcmMixerListener) (this.field_j.sentinel.next)).field_e;
            return;
          }
          if (((PcmMixerListener) (param0)).field_e <= param1.field_e) {
            param0 = param0.next;
            continue;
          }
          break;
        }
        InstrumentPatch.insertAdjacentNodeWithIntGuard(-20, param0, param1);
        this.field_i = ((PcmMixerListener) (this.field_j.sentinel.next)).field_e;
        return;
    }

    final synchronized void mixInto(int[] param0, int param1, int param2) {
        Throwable decompiledCaughtException = null;
        do {
          if (this.field_i < 0) {
            this.mixChildStreams(param0, param1, param2);
            return;
          }
          if (this.field_l + param2 < this.field_i) {
            this.field_l = this.field_l + param2;
            this.mixChildStreams(param0, param1, param2);
            return;
          }
          int var4 = this.field_i - this.field_l;
          this.mixChildStreams(param0, param1, var4);
          param1 = param1 + var4;
          param2 = param2 - var4;
          this.field_l = this.field_l + var4;
          this.normalizeListenerDeadlines();
          PcmMixerListener var5 = (PcmMixerListener) (this.field_j.first(268435455));
          Object var6 = var5;
          synchronized (var6) {
            int var7 = var5.onScheduledEvent(this);
            if (var7 >= 0) {
              var5.field_e = var7;
              this.insertListenerByDeadline(var5.next, var5);
            } else {
              var5.field_e = 0;
              this.removeListener(var5);
            }
          }
        } while (param2 != 0);
        return;
    }

    private final void normalizeListenerDeadlines() {
        if (this.field_l > 0) {
          PcmMixerListener var1 = (PcmMixerListener) (this.field_j.first(268435455));
          while (var1 != null) {
            var1.field_e = var1.field_e - this.field_l;
            var1 = (PcmMixerListener) (this.field_j.next((byte) 103));
          }
          this.field_i = this.field_i - this.field_l;
          this.field_l = 0;
        }
    }

    final synchronized void addSubstream(PcmStream stream) {
        this.field_k.addFirst(stream, 25611);
    }

    private final void skipChildFrames(int param0) {
        PcmStream var2 = (PcmStream) (this.field_k.first(268435455));
        while (var2 != null) {
          var2.skipFrames(param0);
          var2 = (PcmStream) (this.field_k.next((byte) 103));
        }
    }

    final PcmStream nextChildStream() {
        return (PcmStream) (this.field_k.next((byte) 103));
    }

    private final void mixChildStreams(int[] param0, int param1, int param2) {
        PcmStream var4 = (PcmStream) (this.field_k.first(268435455));
        while (var4 != null) {
          var4.mixOrSkipFrames(param0, param1, param2);
          var4 = (PcmStream) (this.field_k.next((byte) 103));
        }
    }

    final synchronized void skipFrames(int param0) {
        Throwable decompiledCaughtException = null;
        do {
          if (this.field_i < 0) {
            this.skipChildFrames(param0);
            return;
          }
          if (this.field_l + param0 < this.field_i) {
            this.field_l = this.field_l + param0;
            this.skipChildFrames(param0);
            return;
          }
          int var2 = this.field_i - this.field_l;
          this.skipChildFrames(var2);
          param0 = param0 - var2;
          this.field_l = this.field_l + var2;
          this.normalizeListenerDeadlines();
          PcmMixerListener var3 = (PcmMixerListener) (this.field_j.first(268435455));
          Object var4 = var3;
          synchronized (var4) {
            int var5 = var3.onScheduledEvent(this);
            if (var5 >= 0) {
              var3.field_e = var5;
              this.insertListenerByDeadline(var3.next, var3);
            } else {
              var3.field_e = 0;
              this.removeListener(var3);
            }
          }
        } while (param0 != 0);
        return;
    }

    final synchronized void removeSubstream(PcmStream stream) {
        stream.unlink(-126);
    }

    final PcmStream firstChildStream() {
        return (PcmStream) (this.field_k.first(268435455));
    }

    final int getSchedulingCost() {
        return 0;
    }

    public PcmStreamMixer() {
        this.field_k = new IntrusiveDeque();
        this.field_j = new IntrusiveDeque();
        this.field_i = -1;
        this.field_l = 0;
    }
}
