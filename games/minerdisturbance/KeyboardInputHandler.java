/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class KeyboardInputHandler implements java.awt.event.KeyListener, java.awt.event.FocusListener {
    static String field_b;
    static int field_c;
    static Sprite field_a;

    public final synchronized void keyReleased(java.awt.event.KeyEvent param0) {
        int var2_int = 0;
        RuntimeException stackIn_16_0 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        try {
          if (MidiPcmStream.field_O != null) {
            QuickChatPhraseRepository.field_b = 0;
            var2_int = param0.getKeyCode();
            if (0 <= var2_int &&
              HintAndKeyboardSupport.field_d.length > var2_int) {
              var2_int = HintAndKeyboardSupport.field_d[var2_int] & -129;
            } else {
              var2_int = -1;
            }
            if (MusicPatchNode.field_H >= 0 &&
              var2_int >= 0) {
              FillGasEditorTool.field_b[MusicPatchNode.field_H] = ~var2_int;
              MusicPatchNode.field_H = 127 & 1 + MusicPatchNode.field_H;
              if (ArchiveLoadProgress.field_b == MusicPatchNode.field_H) {
                MusicPatchNode.field_H = -1;
              }
            }
          }
          param0.consume();
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_16_0 = var2;
          stackIn_16_1 = new StringBuilder().append("gi.keyReleased(");
          if (param0 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) stackIn_16_0), ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(')').toString());
        }
    }

    final static void resendPendingSavedDataPackets(int param0, int param1) {
        IntrusiveNode var2 = null;
        int var3 = 0;
        SavedDataWriteRequest var4 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2_ref = null;
        var3 = MinerDisturbance.field_ab;
        try {
          var4 = (SavedDataWriteRequest) (DecodedSpriteFrames.field_a.beginForward(96));
          while (var4 != null) {
            MineHintAndSpriteState.writeSavedDataPacket(var4, param1, param0 - 195);
            var4 = (SavedDataWriteRequest) (DecodedSpriteFrames.field_a.nextForward((byte) 56));
          }
          if (param0 != 85) {
            KeyboardInputHandler.resendPendingSavedDataPackets(-40, 0);
          }
          var2 = MineHintAndSpriteState.field_b.beginForward(param0 - 8);
          while (var2 != null) {
            NanoFrameTimer.writeSavedDataQueryPacket(param1, 1);
            var2 = MineHintAndSpriteState.field_b.nextForward((byte) 56);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) var2_ref), "gi.B(" + param0 + ',' + param1 + ')');
        }
    }

    public static void clearStaticReferences(int param0) {
        field_a = null;
        if (param0 != 0) {
          return;
        }
        field_b = null;
    }

    public final synchronized void focusLost(java.awt.event.FocusEvent param0) {
        try {
          if (null != MidiPcmStream.field_O) {
            MusicPatchNode.field_H = -1;
          }
        } catch (RuntimeException runtimeException) {
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) runtimeException), "gi.focusLost(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    public final void focusGained(java.awt.event.FocusEvent param0) {
    }

    public final void keyTyped(java.awt.event.KeyEvent param0) {
        int var2_int = 0;
        int var3 = 0;
        try {
          if (null != MidiPcmStream.field_O) {
            var2_int = param0.getKeyChar();
            if (0 != var2_int && var2_int != 65535 &&
              FinishEditingAction.isSupportedCp1252KeyCharacter(93, (char) var2_int)) {
              var3 = 127 & 1 + MidiNoteMask.field_n;
              if (var3 != MineDebrisParticle.field_w) {
                ContentTransitionDialog.field_ib[MidiNoteMask.field_n] = -1;
                ArchiveLoadRequirement.field_n[MidiNoteMask.field_n] = (char)var2_int;
                MidiNoteMask.field_n = var3;
              }
            }
          }
          param0.consume();
        } catch (RuntimeException runtimeException) {
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) runtimeException), "gi.keyTyped(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    public final synchronized void keyPressed(java.awt.event.KeyEvent param0) {
        int var2_int = 0;
        RuntimeException stackIn_24_0 = null;
        StringBuilder stackIn_24_1 = null;
        String stackIn_25_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        int var3 = 0;
        int var3Lifetime1;
        try {
          if (null == MidiPcmStream.field_O) {
            return;
          }
          QuickChatPhraseRepository.field_b = 0;
          var2_int = param0.getKeyCode();
          if (var2_int >= 0 &&
            HintAndKeyboardSupport.field_d.length > var2_int) {
            var2_int = HintAndKeyboardSupport.field_d[var2_int];
            if ((128 & var2_int) != 0) {
              var2_int = -1;
            }
          } else {
            var2_int = -1;
          }
          if (0 <= MusicPatchNode.field_H &&
            var2_int >= 0) {
            FillGasEditorTool.field_b[MusicPatchNode.field_H] = var2_int;
            MusicPatchNode.field_H = 127 & MusicPatchNode.field_H + 1;
            if (MusicPatchNode.field_H == ArchiveLoadProgress.field_b) {
              MusicPatchNode.field_H = -1;
            }
          }
          if (0 <= var2_int) {
            var3 = MidiNoteMask.field_n + 1 & 127;
            if (var3 != MineDebrisParticle.field_w) {
              ContentTransitionDialog.field_ib[MidiNoteMask.field_n] = var2_int;
              ArchiveLoadRequirement.field_n[MidiNoteMask.field_n] = (char)0;
              MidiNoteMask.field_n = var3;
            }
          }
          var3Lifetime1 = param0.getModifiers();
          if (0 == (10 & var3Lifetime1) &&
            var2_int != 85 &&
            var2_int != 10) {
            return;
          }
          param0.consume();
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_24_0 = var2;
          stackIn_24_1 = new StringBuilder().append("gi.keyPressed(");
          if (param0 == null) {
            stackIn_25_2 = "null";
          } else {
            stackIn_25_2 = "{...}";
          }
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) stackIn_24_0), ((StringBuilder) (Object) stackIn_24_1).append(stackIn_25_2).append(')').toString());
        }
    }

    static {
        field_b = "2x multiplier: Doubles all points. Combines with 3x muliplier to make a 6x multiplier!";
    }
}
