/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class RatedQueueAndKeyboardState {
    static int[] field_a;
    static UiComponent field_b;

    final static void sendJoinRatedQueue(int param0, byte param1) {
        BitPacketBuffer var2 = null;
        BitPacketBuffer var2Lifetime1;
        if (param1 >= 42) {
          var2 = StandardContentDialog.field_fb;
          var2.writeCipheredByte(param0, (byte) 115);
          var2.writeByte(1, 0);
          var2.writeByte(0, 0);
          return;
        }
        RatedQueueAndKeyboardState.sendJoinRatedQueue(121, (byte) 73);
        var2Lifetime1 = StandardContentDialog.field_fb;
        var2Lifetime1.writeCipheredByte(param0, (byte) 115);
        var2Lifetime1.writeByte(1, 0);
        var2Lifetime1.writeByte(0, 0);
    }

    final static void switchBattleMusic(int param0, int param1) {
        int var3 = BachelorFridge.field_y;
        AirstrikeEvent.stopActiveMenuSounds(param1 ^ 92);
        if (0 != param0) {
          if (param0 == 1) {
            IntHashTable.field_c = PcmSampleStream.createWithVolume(HslAdjustOperator.field_m[1], 256, 96);
            ModalDialogSoundState.field_a = PcmSampleStream.createWithVolume(HslAdjustOperator.field_m[2], 256, 96);
            IntHashTable.field_c.setLoopCount(-1);
            ModalDialogSoundState.field_a.setLoopCount(-1);
            FridgePanelLayout.registerSampleStreamForPlayback(0, IntHashTable.field_c);
            FridgePanelLayout.registerSampleStreamForPlayback(0, ModalDialogSoundState.field_a);
            if (param1 != -1) {
              RatedQueueAndKeyboardState.sendJoinRatedQueue(-13, (byte) 0);
              return;
            }
            return;
          }
          if (2 != param0) {
            if (3 != param0) {
              if (param1 != -1) {
                RatedQueueAndKeyboardState.sendJoinRatedQueue(-13, (byte) 0);
                return;
              }
              return;
            }
            IntHashTable.field_c = PcmSampleStream.createWithVolume(HslAdjustOperator.field_m[1], 256, 96);
            ModalDialogSoundState.field_a = PcmSampleStream.createWithVolume(HslAdjustOperator.field_m[5], 256, 96);
            BattleSoundAndDisarmState.field_b = PcmSampleStream.createWithVolume(HslAdjustOperator.field_m[4], 256, 96);
            IntHashTable.field_c.setLoopCount(-1);
            ModalDialogSoundState.field_a.setLoopCount(-1);
            BattleSoundAndDisarmState.field_b.setLoopCount(-1);
            FridgePanelLayout.registerSampleStreamForPlayback(0, IntHashTable.field_c);
            FridgePanelLayout.registerSampleStreamForPlayback(~param1, ModalDialogSoundState.field_a);
            FridgePanelLayout.registerSampleStreamForPlayback(0, BattleSoundAndDisarmState.field_b);
            if (param1 == -1) {
              return;
            }
            RatedQueueAndKeyboardState.sendJoinRatedQueue(-13, (byte) 0);
            return;
          }
          IntHashTable.field_c = PcmSampleStream.createWithVolume(HslAdjustOperator.field_m[1], 256, 96);
          ModalDialogSoundState.field_a = PcmSampleStream.createWithVolume(HslAdjustOperator.field_m[3], 256, 96);
          IntHashTable.field_c.setLoopCount(-1);
          ModalDialogSoundState.field_a.setLoopCount(-1);
          FridgePanelLayout.registerSampleStreamForPlayback(param1 + 1, IntHashTable.field_c);
          FridgePanelLayout.registerSampleStreamForPlayback(0, ModalDialogSoundState.field_a);
          if (param1 == -1) {
            return;
          }
          RatedQueueAndKeyboardState.sendJoinRatedQueue(-13, (byte) 0);
          return;
        }
        IntHashTable.field_c = PcmSampleStream.createWithVolume(HslAdjustOperator.field_m[0], 256, 96);
        IntHashTable.field_c.setLoopCount(-1);
        FridgePanelLayout.registerSampleStreamForPlayback(0, IntHashTable.field_c);
        if (param1 == -1) {
          return;
        }
        RatedQueueAndKeyboardState.sendJoinRatedQueue(-13, (byte) 0);
    }

    public static void releaseStatics(byte param0) {
        field_b = null;
        field_a = null;
        if (param0 >= -123) {
          field_b = (UiComponent) null;
        }
    }

    static {
        field_a = new int[128];
    }
}
