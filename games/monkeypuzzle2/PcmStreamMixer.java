/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class PcmStreamMixer extends PcmStream {
    private IntrusiveDeque field_l;
    private IntrusiveDeque field_i;
    private int field_k;
    private int field_j;

    final PcmStream nextChildStream() {
        return (PcmStream) (this.field_l.nextBackward((byte) 63));
    }

    final synchronized void mixInto(int[] param0, int param1, int param2) {
        int var4 = 0;
        PcmMixerListener var5 = null;
        int var7 = 0;
        Throwable decompiledCaughtException = null;
        Object var6 = null;
        do {
          if (this.field_j < 0) {
            this.mixChildStreams(param0, param1, param2);
            return;
          }
          if (this.field_k + param2 < this.field_j) {
            this.field_k = this.field_k + param2;
            this.mixChildStreams(param0, param1, param2);
            return;
          }
          var4 = this.field_j - this.field_k;
          this.mixChildStreams(param0, param1, var4);
          param1 = param1 + var4;
          param2 = param2 - var4;
          this.field_k = this.field_k + var4;
          this.normalizeListenerDeadlines();
          var5 = (PcmMixerListener) (this.field_i.beginBackward((byte) -117));
          var6 = var5;
          synchronized (var6) {
            var7 = var5.onScheduledEvent(this);
            if (var7 >= 0) {
              var5.field_e = var7;
              this.insertListenerByDeadline(var5.previous, var5);
            } else {
              var5.field_e = 0;
              this.removeListener(var5);
            }
          }
        } while (param2 != 0);
        return;
    }

    final PcmStream firstChildStream() {
        return (PcmStream) (this.field_l.beginBackward((byte) -117));
    }

    final int getSchedulingCost() {
        return 0;
    }

    final synchronized void removeChildStream(PcmStream param0) {
        param0.unlink(-19822);
    }

    private final void skipChildFrames(int param0) {
        PcmStream var2 = (PcmStream) (this.field_l.beginBackward((byte) -117));
        while (var2 != null) {
          var2.skipFrames(param0);
          var2 = (PcmStream) (this.field_l.nextBackward((byte) 63));
        }
    }

    final synchronized void removeOwnedListener(PcmMixerListener param0) {
        if (param0.field_f == null) {
          return;
        }
        if (param0.field_f == this) {
          this.normalizeListenerDeadlines();
          this.removeListener(param0);
          return;
        }
        throw new RuntimeException();
    }

    private final void mixChildStreams(int[] param0, int param1, int param2) {
        PcmStream var4 = (PcmStream) (this.field_l.beginBackward((byte) -117));
        while (var4 != null) {
          var4.mixOrSkipFrames(param0, param1, param2);
          var4 = (PcmStream) (this.field_l.nextBackward((byte) 63));
        }
    }

    final synchronized void skipFrames(int param0) {
        int var2 = 0;
        PcmMixerListener var3 = null;
        int var5 = 0;
        Throwable decompiledCaughtException = null;
        Object var4 = null;
        do {
          if (this.field_j < 0) {
            this.skipChildFrames(param0);
            return;
          }
          if (this.field_k + param0 < this.field_j) {
            this.field_k = this.field_k + param0;
            this.skipChildFrames(param0);
            return;
          }
          var2 = this.field_j - this.field_k;
          this.skipChildFrames(var2);
          param0 = param0 - var2;
          this.field_k = this.field_k + var2;
          this.normalizeListenerDeadlines();
          var3 = (PcmMixerListener) (this.field_i.beginBackward((byte) -117));
          var4 = var3;
          synchronized (var4) {
            var5 = var3.onScheduledEvent(this);
            if (var5 >= 0) {
              var3.field_e = var5;
              this.insertListenerByDeadline(var3.previous, var3);
            } else {
              var3.field_e = 0;
              this.removeListener(var3);
            }
          }
        } while (param0 != 0);
        return;
    }

    private final void removeListener(PcmMixerListener param0) {
        param0.unlink(-19822);
        param0.onRemovedFromMixer();
        param0.field_f = null;
        IntrusiveNode var2 = this.field_i.sentinel.previous;
        if (var2 == this.field_i.sentinel) {
          this.field_j = -1;
        } else {
          this.field_j = ((PcmMixerListener) (var2)).field_e;
        }
    }

    final synchronized void addListener(PcmMixerListener param0) {
        if (param0.field_f == null) {
          this.normalizeListenerDeadlines();
          param0.field_f = this;
          param0.onAddedToMixer();
          this.insertListenerByDeadline(this.field_i.sentinel.previous, param0);
          return;
        }
        throw new RuntimeException();
    }

    private final void normalizeListenerDeadlines() {
        PcmMixerListener var1 = null;
        if (this.field_k > 0) {
          var1 = (PcmMixerListener) (this.field_i.beginBackward((byte) -117));
          while (var1 != null) {
            var1.field_e = var1.field_e - this.field_k;
            var1 = (PcmMixerListener) (this.field_i.nextBackward((byte) 63));
          }
          this.field_j = this.field_j - this.field_k;
          this.field_k = 0;
        }
    }

    final synchronized void addChildStream(PcmStream param0) {
        this.field_l.addLast(param0, (byte) 13);
    }

    private final void insertListenerByDeadline(IntrusiveNode param0, PcmMixerListener param1) {
        while (true) {
          if (param0 == this.field_i.sentinel) {
            RegistrationAgreementPane.insertNodeAfter(param0, param1, -123);
            this.field_j = ((PcmMixerListener) (this.field_i.sentinel.previous)).field_e;
            return;
          }
          if (((PcmMixerListener) (param0)).field_e <= param1.field_e) {
            param0 = param0.previous;
            continue;
          }
          break;
        }
        RegistrationAgreementPane.insertNodeAfter(param0, param1, -123);
        this.field_j = ((PcmMixerListener) (this.field_i.sentinel.previous)).field_e;
        return;
    }

    public PcmStreamMixer() {
        this.field_l = new IntrusiveDeque();
        this.field_i = new IntrusiveDeque();
        this.field_j = -1;
        this.field_k = 0;
    }
}
