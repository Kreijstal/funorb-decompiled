/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class IntrusiveDequeIterator {
    private IntrusiveDeque field_b;
    private IntrusiveNode field_a;

    final static void initializeFullscreenOverlay(boolean param0, byte param1) {
        int var2;
        int var3;
        int var2Lifetime1;
        int var2Lifetime2;
        var3 = SolKnight.field_L ? 1 : 0;
        if (param1 != 66) {
          return;
        }
        if (0 < ComboAndFullscreenStatusState.field_l) {
          if (null == MusicPatch.field_l) {
            FullscreenCanvasState.field_k = MusicPatchEnvelope.createFullscreenFocusCanvas(480, 0, DialogPhaseAndAppletAudioState.field_c, 640, (byte) -81, 0);
          } else {
            FullscreenCanvasState.field_k = MusicPatch.field_l.enterFullscreen(false);
            SecondaryNodeHashTable.notifyAppletResize(2, param1 + 1);
          }
          if (null == FullscreenCanvasState.field_k) {
            var2 = 3;
          } else {
            var2 = 2;
            DropTargetWidgetContainer.attachCanvasInputListeners((byte) -50, FullscreenCanvasState.field_k);
          }
          if (null != MusicPatch.field_l) {
            return;
          }
          if (AccountServiceAndBytePoolSupport.field_j) {
            MenuAndCacheResources.showGameOverlay(param0, true, var2);
          }
          return;
        }
        if (!UsernameLoginCredentials.isGuestSessionMode(507)) {
          var2Lifetime1 = 1;
          if (null != MusicPatch.field_l) {
            return;
          }
          if (!AccountServiceAndBytePoolSupport.field_j) {
            return;
          }
          MenuAndCacheResources.showGameOverlay(param0, true, var2Lifetime1);
          return;
        }
        var2Lifetime2 = 0;
        if (null != MusicPatch.field_l) {
          return;
        }
        if (!AccountServiceAndBytePoolSupport.field_j) {
          return;
        }
        MenuAndCacheResources.showGameOverlay(param0, true, var2Lifetime2);
    }

    final IntrusiveNode beginForwardAt(IntrusiveNode param0, int param1) {
        IntrusiveNode var3 = null;
        RuntimeException var3_ref = null;
        Object stackIn_8_0 = null;
        IntrusiveNode stackIn_10_0 = null;
        RuntimeException stackIn_13_0 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 <= 108) {
            IntrusiveDequeIterator.initializeFullscreenOverlay(false, (byte) -115);
          }
          if (param0 != null) {
            var3 = param0;
          } else {
            var3 = this.field_b.sentinel.next;
          }
          if (this.field_b.sentinel == var3) {
            this.field_a = null;
            stackIn_8_0 = null;
            return (IntrusiveNode) (stackIn_8_0);
          }
          this.field_a = var3.next;
          stackIn_10_0 = var3;
          return stackIn_10_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_13_0 = var3_ref;
          stackIn_13_1 = new StringBuilder().append("ck.A(");
          if (param0 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw MusicPatch.wrapClientException((Throwable) ((Object) stackIn_13_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',').append(param1).append(')').toString());
        }
    }

    final IntrusiveNode beginBackward(byte param0) {
        int var2 = -121 % ((param0 - 30) / 44);
        IntrusiveNode var3 = this.field_b.sentinel.previous;
        if (var3 != this.field_b.sentinel) {
          this.field_a = var3.previous;
          return var3;
        }
        this.field_a = null;
        return null;
    }

    final IntrusiveNode nextForward(int param0) {
        IntrusiveNode var2 = this.field_a;
        if (var2 == this.field_b.sentinel) {
          this.field_a = null;
          return null;
        }
        this.field_a = var2.next;
        if (param0 == 640) {
          return var2;
        }
        this.nextDequeNode(19);
        return var2;
    }

    final IntrusiveNode beginBackwardAt(int param0, IntrusiveNode param1) {
        IntrusiveNode var3 = null;
        RuntimeException var3_ref = null;
        Object stackIn_6_0 = null;
        IntrusiveNode stackIn_10_0 = null;
        RuntimeException stackIn_13_0 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 == null) {
            var3 = this.field_b.sentinel.previous;
          } else {
            var3 = param1;
          }
          if (var3 == this.field_b.sentinel) {
            this.field_a = null;
            stackIn_6_0 = null;
            return (IntrusiveNode) (stackIn_6_0);
          }
          this.field_a = var3.previous;
          if (param0 != 26229) {
            this.field_a = (IntrusiveNode) null;
          }
          stackIn_10_0 = var3;
          return stackIn_10_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_13_0 = var3_ref;
          stackIn_13_1 = new StringBuilder().append("ck.D(").append(param0).append(',');
          if (param1 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw MusicPatch.wrapClientException((Throwable) ((Object) stackIn_13_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(')').toString());
        }
    }

    final IntrusiveNode beginForward(int param0) {
        IntrusiveNode var2 = null;
        IntrusiveNode var2Lifetime1;
        if (param0 != -25119) {
          this.field_b = (IntrusiveDeque) null;
          var2 = this.field_b.sentinel.next;
          if (this.field_b.sentinel == var2) {
            this.field_a = null;
            return null;
          }
          this.field_a = var2.next;
          return var2;
        }
        var2Lifetime1 = this.field_b.sentinel.next;
        if (this.field_b.sentinel == var2Lifetime1) {
          this.field_a = null;
          return null;
        }
        this.field_a = var2Lifetime1.next;
        return var2Lifetime1;
    }

    final static boolean isAccountNameSeparator(char param0, boolean param1) {
        if (!param1) {
          IntrusiveDequeIterator.isAccountNameSeparator('=', true);
          if (160 == param0) {
            return true;
          }
          if (param0 == 32) {
            return true;
          }
          if (param0 == 95) {
            return true;
          }
          if (param0 != 45) {
            return false;
          }
          return true;
        }
        if (160 == param0) {
          return true;
        }
        if (param0 == 32) {
          return true;
        }
        if (param0 == 95) {
          return true;
        }
        if (param0 != 45) {
          return false;
        }
        return true;
    }

    IntrusiveDequeIterator(IntrusiveDeque param0) {
        try {
          this.field_b = param0;
        } catch (RuntimeException runtimeException) {
          throw MusicPatch.wrapClientException((Throwable) ((Object) runtimeException), "ck.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    final IntrusiveNode nextDequeNode(int param0) {
        IntrusiveNode var2 = this.field_a;
        if (this.field_b.sentinel == var2) {
          this.field_a = null;
          return null;
        }
        if (param0 > 111) {
          this.field_a = var2.previous;
          return var2;
        }
        return (IntrusiveNode) null;
    }

    static {
    }
}
