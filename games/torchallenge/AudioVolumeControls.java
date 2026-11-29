/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AudioVolumeControls {
    static Sprite[] field_b;
    static TowerLevelSession field_a;
    static IntrusiveDeque field_c;

    final static void increaseVolumeStep(int param0, int param1, int param2) {
        int var3;
        int var4;
        int var5;
        int var6;
        int var7;
        int var3Lifetime1;
        int var3Lifetime2;
        int var4Lifetime1;
        int var4Lifetime2;
        int var5Lifetime1;
        int var5Lifetime2;
        int var6Lifetime1;
        int var6Lifetime2;
        var7 = TorChallenge.field_F ? 1 : 0;
        if (param0 > 49) {
          if (0 == param1) {
            var3 = ArchiveRequest.field_r;
          } else {
            if (1 != param1) {
              return;
            }
            var3 = FrameTimingAndBossAssets.field_h;
          }
          if (param2 * 7 >> 3 <= var3) {
            if (0 == param1) {
              RosterEntryAndVolumeSupport.setGameSoundVolume(param2, (byte) 87);
              return;
            }
            if (1 != param1) {
              return;
            }
            ConnectionAndVolumeSupport.setMusicVolume(param2, -1);
            return;
          }
          var4 = var3 % (param2 >> 3);
          var5 = (param2 >> 3) + (var3 - var4);
          var6 = -(param2 >> 3 << 3) + param2;
          if (var6 >= param2 - var5) {
            var5 = param2;
          }
          if (0 == param1) {
            RosterEntryAndVolumeSupport.setGameSoundVolume(var5, (byte) 106);
            return;
          }
          if (param1 != 1) {
            return;
          }
          ConnectionAndVolumeSupport.setMusicVolume(var5, -1);
          return;
        }
        AudioVolumeControls.increaseVolumeStep(34, 8, 89);
        if (0 == param1) {
          var3Lifetime1 = ArchiveRequest.field_r;
          if (param2 * 7 >> 3 <= var3Lifetime1) {
            if (0 == param1) {
              RosterEntryAndVolumeSupport.setGameSoundVolume(param2, (byte) 87);
              return;
            }
            if (1 != param1) {
              return;
            }
            ConnectionAndVolumeSupport.setMusicVolume(param2, -1);
            return;
          }
          var4Lifetime1 = var3Lifetime1 % (param2 >> 3);
          var5Lifetime1 = (param2 >> 3) + (var3Lifetime1 - var4Lifetime1);
          var6Lifetime1 = -(param2 >> 3 << 3) + param2;
          if (var6Lifetime1 >= param2 - var5Lifetime1) {
            var5Lifetime1 = param2;
          }
          if (0 == param1) {
            RosterEntryAndVolumeSupport.setGameSoundVolume(var5Lifetime1, (byte) 106);
            return;
          }
          if (param1 != 1) {
            return;
          }
          ConnectionAndVolumeSupport.setMusicVolume(var5Lifetime1, -1);
          return;
        }
        if (1 != param1) {
          return;
        }
        var3Lifetime2 = FrameTimingAndBossAssets.field_h;
        if (param2 * 7 >> 3 <= var3Lifetime2) {
          if (0 == param1) {
            RosterEntryAndVolumeSupport.setGameSoundVolume(param2, (byte) 87);
            return;
          }
          if (1 != param1) {
            return;
          }
          ConnectionAndVolumeSupport.setMusicVolume(param2, -1);
          return;
        }
        var4Lifetime2 = var3Lifetime2 % (param2 >> 3);
        var5Lifetime2 = (param2 >> 3) + (var3Lifetime2 - var4Lifetime2);
        var6Lifetime2 = -(param2 >> 3 << 3) + param2;
        if (var6Lifetime2 >= param2 - var5Lifetime2) {
          var5Lifetime2 = param2;
        }
        if (0 == param1) {
          RosterEntryAndVolumeSupport.setGameSoundVolume(var5Lifetime2, (byte) 106);
          return;
        }
        if (param1 != 1) {
          return;
        }
        ConnectionAndVolumeSupport.setMusicVolume(var5Lifetime2, -1);
        return;
    }

    public static void clearStaticReferences(int param0) {
        int var1 = 26 % ((-23 - param0) / 43);
        field_b = null;
        field_a = null;
        field_c = null;
    }

    static {
        field_c = new IntrusiveDeque();
    }
}
