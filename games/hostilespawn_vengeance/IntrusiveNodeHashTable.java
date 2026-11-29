/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class IntrusiveNodeHashTable implements Iterable {
    static RgbSprite field_a;
    private IntrusiveNode field_c;
    static String field_e;
    IntrusiveNode[] field_f;
    static String field_d;
    int field_b;

    final static void appendBoundedChatHistory(AccountSessionSnapshot param0, boolean param1) {
        int dupTemp$3 = 0;
        int dupTemp$0 = 0;
        int var3 = 0;
        int incrementValue$2 = 0;
        int fieldTemp$1 = 0;
        RuntimeException stackIn_22_0 = null;
        StringBuilder stackIn_22_1 = null;
        String stackIn_23_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var4 = 0;
        int var5 = 0;
        int var2_intLifetime1;
        int var2_intLifetime2;
        var5 = HostileSpawn.field_I ? 1 : 0;
        try {
          for (var2_int = 0; 3 > var2_int; var2_int++) {
            RadialSelectorRenderer.field_i[var2_int] = 0;
          }
          for (var2_intLifetime1 = 0; TrackedSoundNode.field_i > var2_intLifetime1; var2_intLifetime1++) {
            if (param0.field_f == DraggableWidgetContainer.field_J[var2_intLifetime1].field_f) {
              dupTemp$3 = DraggableWidgetContainer.field_J[var2_intLifetime1].getRetentionPriority(false);
              RadialSelectorRenderer.field_i[dupTemp$3] = RadialSelectorRenderer.field_i[dupTemp$3] + 1;
            }
          }
          dupTemp$0 = param0.getRetentionPriority(param1);
          RadialSelectorRenderer.field_i[dupTemp$0] = RadialSelectorRenderer.field_i[dupTemp$0] + 1;
          var2_intLifetime2 = 0;
          if (param1) {
            IntrusiveNodeHashTable.showLoginFormWithRememberedName(-18);
          }
          for (var3 = 0; var3 < TrackedSoundNode.field_i; var3++) {
            boolean decompiledFrameRemainder0 = true;
            if (DraggableWidgetContainer.field_J[var3].field_f == param0.field_f) {
              var4 = DraggableWidgetContainer.field_J[var3].getRetentionPriority(false);
              if (RadialSelectorRenderer.field_i[var4] > PendingByteArrayRead.field_n) {
                RadialSelectorRenderer.field_i[var4] = RadialSelectorRenderer.field_i[var4] - 1;
                decompiledFrameRemainder0 = false;
              }
            }
            if (decompiledFrameRemainder0) {
              incrementValue$2 = var2_intLifetime2;
              var2_intLifetime2++;
              DraggableWidgetContainer.field_J[incrementValue$2] = DraggableWidgetContainer.field_J[var3];
            }
          }
          TrackedSoundNode.field_i = var2_intLifetime2;
          fieldTemp$1 = TrackedSoundNode.field_i;
          TrackedSoundNode.field_i = TrackedSoundNode.field_i + 1;
          DraggableWidgetContainer.field_J[fieldTemp$1] = param0;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_22_0 = var2;
          stackIn_22_1 = new StringBuilder().append("ed.C(");
          if (param0 == null) {
            stackIn_23_2 = "null";
          } else {
            stackIn_23_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_22_0), ((StringBuilder) (Object) stackIn_22_1).append(stackIn_23_2).append(',').append(param1).append(')').toString());
        }
    }

    public final Iterator iterator() {
        return (Iterator) ((Object) new NodeHashTableIterator(this));
    }

    public static void clearStaticReferences(int param0) {
        if (param0 != -1) {
          return;
        }
        field_e = null;
        field_d = null;
        field_a = null;
    }

    final static void showLoginFormWithRememberedName(int param0) {
        if (!MatchingFieldValidator.field_o) {
          throw new IllegalStateException();
        }
        if (param0 != 0) {
          AccountSessionSnapshot var2 = (AccountSessionSnapshot) null;
          IntrusiveNodeHashTable.appendBoundedChatHistory((AccountSessionSnapshot) null, true);
        }
        if (null != AccountServiceResult.field_d) {
          AccountServiceResult.field_d.closeDialog((byte) -19);
        }
        String var1 = BufferedRandomAccessFile.getLoginNameWithFallback(-104);
        LoginPanelAndScoreState.field_e = new LoginPanel(var1, (String) null, true, false, false);
        ModalDialogUiState.field_e.showDialog(ThemedButtonRenderer.field_s, 86);
        ThemedButtonRenderer.field_s.replaceContent(LoginPanelAndScoreState.field_e, (byte) 110);
        ThemedButtonRenderer.field_s.finishResize(param0 ^ -108);
    }

    final IntrusiveNode get(long param0, int param1) {
        IntrusiveNode var5 = null;
        int var6 = HostileSpawn.field_I ? 1 : 0;
        IntrusiveNode var4 = this.field_f[(int)(param0 & (long)(this.field_b + param1))];
        this.field_c = var4.field_g;
        while (this.field_c != var4) {
          if (param0 == this.field_c.field_c) {
            var5 = this.field_c;
            this.field_c = this.field_c.field_g;
            return var5;
          }
          this.field_c = this.field_c.field_g;
        }
        this.field_c = null;
        return null;
    }

    final void put(byte param0, long param1, IntrusiveNode param2) {
        if (null != param2.field_f) {
          param2.unlink(120);
        }
        IntrusiveNode var5 = this.field_f[(int)(param1 & (long)(-1 + this.field_b))];
        if (param0 <= 59) {
          return;
        }
        try {
          param2.field_g = var5;
          param2.field_f = var5.field_f;
          param2.field_f.field_g = param2;
          param2.field_c = param1;
          param2.field_g.field_f = param2;
        } catch (RuntimeException runtimeException) {
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) runtimeException), "ed.B(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    final static void setSoundEffectsVolume(int param0, byte param1) {
        TrackedSoundNode var2 = null;
        int var3 = 0;
        boolean stackIn_14_0 = false;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2_ref = null;
        TrackedSoundNode var2Lifetime1;
        var3 = HostileSpawn.field_I ? 1 : 0;
        try {
          ValidationStatusIcon.field_O = param0;
          if (param1 >= -22) {
            return;
          }
          var2 = (TrackedSoundNode) (AlphaWidgetContainer.field_H.beginForward(-9));
          while (var2 != null) {
            if (!var2.field_j.isLinked(3000)) {
              var2.unlink(-69);
            } else {
              var2.field_h.setVolume(var2.field_l * ValidationStatusIcon.field_O + 128 >> 8);
            }
            var2 = (TrackedSoundNode) (AlphaWidgetContainer.field_H.nextForward(12684));
          }
          if (ArchiveNetworkClient.field_g != null) {
            var2Lifetime1 = (TrackedSoundNode) (ArchiveNetworkClient.field_g.beginForward(-69));
            while (var2Lifetime1 != null) {
              stackIn_14_0 = var2Lifetime1.field_j.isLinked(3000);
              if (stackIn_14_0) {
                var2Lifetime1.field_h.setVolume(var2Lifetime1.field_l * ValidationStatusIcon.field_O + 128 >> 8);
              } else {
                var2Lifetime1.unlink(119);
              }
              var2Lifetime1 = (TrackedSoundNode) (ArchiveNetworkClient.field_g.nextForward(12684));
            }
            return;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) var2_ref), "ed.F(" + param0 + ',' + param1 + ')');
        }
    }

    private IntrusiveNodeHashTable() throws Throwable {
        throw new Error();
    }

    static {
        field_d = "Log in / Create account";
        field_e = null;
    }
}
