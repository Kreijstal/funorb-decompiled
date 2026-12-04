/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class DungeonBuilderInterfaceSupport {
    static RgbSprite field_a;
    static String field_c;
    static RgbSprite field_f;
    static String field_e;
    static String field_b;
    static boolean field_d;

    public static void clearStaticReferences(boolean param0) {
        field_f = null;
        field_e = null;
        field_b = null;
        if (param0) {
          field_a = null;
          field_c = null;
          return;
        }
        field_b = (String) null;
        field_a = null;
        field_c = null;
    }

    final static boolean shouldIncludeAccountEmailForValidation(byte param0) {
        if (param0 < -19) {
          return !LinearSliderRenderer.field_b.hasCompleted(36) ? true : false;
        }
        field_c = (String) null;
        return !LinearSliderRenderer.field_b.hasCompleted(36) ? true : false;
    }

    final static int findMembershipButtonAt(int param0, int param1, int param2) {
        if (null == MouseWheelInput.field_g) {
          return -1;
        }
        if (param2 == 1) {
          if (ArchiveLoadQueue.field_h <= param0 &&
            param0 < ArchiveLoadQueue.field_h + MouseWheelInput.field_g.field_y &&
            param1 >= DungeonGridAndButtonResources.field_b) {
            if (DungeonGridAndButtonResources.field_b + MouseWheelInput.field_g.field_v > param1) {
              return 0;
            }
            if (param0 < EditableTextField.field_T) {
              return -1;
            }
            if (param0 >= MouseWheelInput.field_g.field_y + EditableTextField.field_T) {
              return -1;
            }
            if (param1 < DungeonMusicAndMenuResources.field_f) {
              return -1;
            }
            if (MouseWheelInput.field_g.field_v + DungeonMusicAndMenuResources.field_f <= param1) {
              return -1;
            }
            return 1;
          }
          if (param0 >= EditableTextField.field_T &&
            param0 < MouseWheelInput.field_g.field_y + EditableTextField.field_T &&
            param1 >= DungeonMusicAndMenuResources.field_f &&
            MouseWheelInput.field_g.field_v + DungeonMusicAndMenuResources.field_f > param1) {
            return 1;
          }
          return -1;
        }
        field_f = (RgbSprite) null;
        if (ArchiveLoadQueue.field_h <= param0) {
          if (param0 >= ArchiveLoadQueue.field_h + MouseWheelInput.field_g.field_y) {
            if (param0 < EditableTextField.field_T) {
              return -1;
            }
            if (param0 >= MouseWheelInput.field_g.field_y + EditableTextField.field_T) {
              return -1;
            }
            if (param1 < DungeonMusicAndMenuResources.field_f) {
              return -1;
            }
            if (MouseWheelInput.field_g.field_v + DungeonMusicAndMenuResources.field_f > param1) {
              return 1;
            }
            return -1;
          }
          if (param1 >= DungeonGridAndButtonResources.field_b &&
            DungeonGridAndButtonResources.field_b + MouseWheelInput.field_g.field_v > param1) {
            return 0;
          }
        }
        if (param0 < EditableTextField.field_T) {
          return -1;
        }
        if (param0 >= MouseWheelInput.field_g.field_y + EditableTextField.field_T) {
          return -1;
        }
        if (param1 < DungeonMusicAndMenuResources.field_f) {
          return -1;
        }
        if (MouseWheelInput.field_g.field_v + DungeonMusicAndMenuResources.field_f <= param1) {
          return -1;
        }
        return 1;
    }

    final static void resendQueuedGameServiceRequests(int param0, byte param1) {
        int var2_int = 0;
        QueuedGameServiceRequest var3 = null;
        int var4 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        var4 = DungeonAssault.field_K;
        try {
          var2_int = -12 / ((param1 + 9) / 36);
          var3 = (QueuedGameServiceRequest) (GameRequestBuffers.field_f.beginBackward(-24172));
          while (var3 != null) {
            DungeonSoundEffectPlayback.writeGameServiceRequestPacket(param0, 62, var3);
            var3 = (QueuedGameServiceRequest) (GameRequestBuffers.field_f.nextBackward(4));
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) var2), "f.C(" + param0 + ',' + param1 + ')');
        }
    }

    static {
        field_b = "<%0>: <col=<%1>><%2></col>";
        field_c = "DUNGEON BUILDER";
        field_e = "A large, snarling wolf; it's grey fur is matted with blood.<br><br>If this monster detects a raider, its howl will alert monsters in adjacent rooms, increasing their <%detect> by 2.";
    }
}
