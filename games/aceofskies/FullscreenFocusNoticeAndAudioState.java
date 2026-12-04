/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class FullscreenFocusNoticeAndAudioState {
    static String[][] field_d;
    static String field_b;
    static SpriteData[] powerBulbSpriteData;
    static boolean field_a;

    public static void clearStaticReferences(int param0) {
        if (param0 != 20525) {
          return;
        }
        field_d = (String[][]) null;
        field_b = null;
        powerBulbSpriteData = null;
    }

    final static void resendQueuedBinaryRequests(int param0, int param1) {
        int var3 = AceOfSkies.obfuscationControl ? 1 : 0;
        try {
          if (param1 != 2048) {
            field_b = (String) null;
          }
          QueuedBinaryRequest var4 = (QueuedBinaryRequest) (ContactListEntry.field_eb.first(268435455));
          while (var4 != null) {
            BinaryRequestAndTextFieldSupport.writeBinaryPayloadRequest(var4, param0, (byte) 62);
            var4 = (QueuedBinaryRequest) (ContactListEntry.field_eb.next((byte) 103));
          }
          IntrusiveNode var2 = DisplayNameSelectionPanel.field_z.first(268435455);
          while (var2 != null) {
            AchievementDescriptionsAndLogoMeshes.writeSingleByteRequest(0, param0);
            var2 = DisplayNameSelectionPanel.field_z.next((byte) 103);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var2_ref = decompiledCaughtException;
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) var2_ref), "tt.C(" + param0 + ',' + param1 + ')');
        }
    }

    final static void exitFullscreen(int param0) {
        if (null == CheckboxPainter.field_a) {
          return;
        }
        CanvasListenerRegistration.attachCanvasInputListeners(CheckboxPainter.field_a, param0 ^ -32631);
        CheckboxPainter.field_a.exitFullscreen((byte) 87, AccountValidationOutcome.field_b);
        CheckboxPainter.field_a = null;
        if (null != OpenGlTurbulenceVolume.field_s) {
          OpenGlTurbulenceVolume.field_s.restoreWindowedSize(1);
          if (param0 != -32546) {
            powerBulbSpriteData = (SpriteData[]) null;
            OpenGlFoamWaterReflectionEffect.field_f.requestFocus();
            return;
          }
          OpenGlFoamWaterReflectionEffect.field_f.requestFocus();
          return;
        }
        if (param0 == -32546) {
          OpenGlFoamWaterReflectionEffect.field_f.requestFocus();
          return;
        }
        powerBulbSpriteData = (SpriteData[]) null;
        OpenGlFoamWaterReflectionEffect.field_f.requestFocus();
    }

    final static boolean hasFlag2048(int param0, boolean param1, int param2) {
        if (param1) {
          return 0 != (param0 & 2048) ? true : false;
        }
        field_d = (String[][]) null;
        return 0 != (param0 & 2048) ? true : false;
    }

    static {
        field_d = new String[][]{new String[]{"single_shot1", "single_shot2", "single_shot3", "single_shot4", "single_shot5"}, new String[]{"double_shot1", "double_shot2", "double_shot3", "double_shot4", "double_shot5"}, new String[]{"spreader_shot1", "spreader_shot2"}, new String[]{"gattling_loop1", "gattling_loop2", "gattling_loop3", "gattling_loop4"}, new String[]{"ufo_shot1", "ufo_shot2", "ufo_shot3", "ufo_shot4"}};
        field_b = "Unfortunately there was a focus problem while setting fullscreen mode. You could try disabling any multiple monitor drivers or window enhancements, if you have any enabled.";
        field_a = false;
    }
}
