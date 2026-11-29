/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class PrintMineValueAction implements MineEditorAction {
    static BinaryBitmapFont field_a;
    static PlatformTaskDispatcher field_b;

    final static boolean pollKeyboardEvent(byte param0) {
        Object var1 = null;
        Object var1_ref = null;
        Throwable var2 = null;
        boolean stackIn_7_0 = false;
        Throwable decompiledCaughtException = null;
        if (param0 < 32) {
          field_b = (PlatformTaskDispatcher) null;
        }
        var1_ref = MidiPcmStream.field_O;
        synchronized (var1_ref) {
          if (MineDebrisParticle.field_w == BufferedSocket.field_d) {
            return false;
          }
          DelimitedTextField.field_t = ContentTransitionDialog.field_ib[MineDebrisParticle.field_w];
          MeshMaterial.field_c = ArchiveLoadRequirement.field_n[MineDebrisParticle.field_w];
          MineDebrisParticle.field_w = 127 & 1 + MineDebrisParticle.field_w;
          stackIn_7_0 = true;
        }
        return stackIn_7_0;
    }

    public static void clearStaticReferences(int param0) {
        if (param0 != 1) {
          return;
        }
        field_a = null;
        field_b = null;
    }

    public final void activateEditorAction(boolean param0) {
        MineTile.printRemainingGemValue();
        if (param0) {
          field_a = (BinaryBitmapFont) null;
        }
    }

    final static void switchMidiTrack(boolean param0, MusicTrack param1, int param2, int param3, boolean param4, int param5) {
        Object var6 = null;
        Throwable var7 = null;
        Object stackIn_16_0 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        Throwable decompiledCaughtException = null;
        try {
          var6 = RankingQuery.field_o;
          synchronized (var6) {
            if (ActiveDialogState.field_b == param1) {
              return;
            }
            if (param3 != 1) {
              PrintMineValueAction.clearStaticReferences(-97);
            }
            ActiveDialogState.field_b = param1;
            if (null != ActiveDialogState.field_b) {
              MineMusicAndScoreState.field_a.scheduleMidiTrackSwitch(ActiveDialogState.field_b, param4, param0, param5, param2, -22604);
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = (RuntimeException) (Object) decompiledCaughtException;
          stackIn_16_0 = var6;
          stackIn_16_1 = new StringBuilder().append("mm.C(").append(param0).append(',');
          if (param1 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          throw DelimitedTextField.wrapClientException((Throwable) (stackIn_16_0), ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(')').toString());
        }
    }

    public final String getEditorActionLabel(byte param0) {
        int var2 = 104 % ((param0 + 33) / 62);
        return "Print Total Volcano Points";
    }

    static {
    }
}
