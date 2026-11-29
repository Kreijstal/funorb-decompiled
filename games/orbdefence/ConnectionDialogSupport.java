/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ConnectionDialogSupport {
    static QuickChatParameterType field_a;
    static volatile int field_b;

    final static void decreaseSoundEffectsVolume(int param0) {
        int var1 = 0;
        if (TickSliderPainter.field_f > 32) {
          var1 = TickSliderPainter.field_f % 32;
          if (var1 == 0) {
            var1 = 32;
          }
          GamePacketAndEffectsSupport.setSoundEffectsVolume(TickSliderPainter.field_f - var1, (byte) -122);
          if (param0 < 64) {
            field_b = -78;
            return;
          }
          return;
        }
        GamePacketAndEffectsSupport.setSoundEffectsVolume(0, (byte) -120);
        if (param0 < 64) {
          field_b = -78;
          return;
        }
    }

    public static void clearStaticReferences(byte param0) {
        field_a = null;
        if (param0 >= -81) {
          field_a = (QuickChatParameterType) null;
        }
    }

    final static void handleConnectionResultDialog(boolean param0) {
        int var1;
        int var2;
        var2 = OrbDefence.field_D ? 1 : 0;
        QuickChatPhrase.field_p = param0;
        AccountModalState.field_a = null;
        if (RasterStateSnapshot.field_j) {
          ResourceOrb.field_q.showConnectionFailure((byte) -62);
        } else {
          var1 = BufferedSocket.field_j;
          if (var1 > 0) {
            if (1 == var1) {
              AccountModalState.field_a = ChatAndAccountNameSupport.field_d;
            } else {
              AccountModalState.field_a = CrossfadingMidiPcmStream.substituteIndexedPlaceholders(-415993727, new String[]{Integer.toString(var1)}, NetworkArchiveRequest.field_x);
            }
            AccountModalState.field_a = DebouncedFieldValidator.joinCharSequences(new CharSequence[]{(CharSequence) ((Object) AccountModalState.field_a), (CharSequence) ((Object) "<br>"), (CharSequence) ((Object) CrossCheckboxPainter.field_p)}, (byte) -123);
          }
          ResourceOrb.field_q.closeDialog(4210752);
          DualLinkNode.resetAccountDialogs(-1);
        }
    }

    final static void advanceStartupLogoTick(boolean param0) {
        if (ClientClockAndIntroState.field_b == -DualLinkDequeIterator.field_h + 0) {
          if (!param0) {
            ClientClockAndIntroState.field_b = ClientClockAndIntroState.field_b + 1;
            return;
          }
          field_b = 78;
          ClientClockAndIntroState.field_b = ClientClockAndIntroState.field_b + 1;
          return;
        }
        if (ClientClockAndIntroState.field_b == -DualLinkDequeIterator.field_h + 250) {
          if (!param0) {
            ClientClockAndIntroState.field_b = ClientClockAndIntroState.field_b + 1;
            return;
          }
          field_b = 78;
          ClientClockAndIntroState.field_b = ClientClockAndIntroState.field_b + 1;
          return;
        }
        if (!param0) {
          ClientClockAndIntroState.field_b = ClientClockAndIntroState.field_b + 1;
          return;
        }
        field_b = 78;
        ClientClockAndIntroState.field_b = ClientClockAndIntroState.field_b + 1;
    }

    final static void pushRasterClipAndIntersect(int param0, int param1, int param2, int param3, int param4) {
        if (param4 == 734) {
          LabeledWidgetContainer.pushRasterState(125);
          SoftwareRasterizer.intersectClip(param1, param3, param0, param2);
          return;
        }
        ConnectionDialogSupport.pushRasterClipAndIntersect(92, -81, -78, 79, -42);
        LabeledWidgetContainer.pushRasterState(125);
        SoftwareRasterizer.intersectClip(param1, param3, param0, param2);
    }

    static {
        field_a = new QuickChatParameterType(10, 2, 2, 0);
        field_b = 0;
    }
}
