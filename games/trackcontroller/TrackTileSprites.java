/*
 * Decompiled by CFR-JS 0.4.0.
 */
class TrackTileSprites extends DualLinkNode {
    static Sprite field_p;
    static int field_o;
    static int[] field_q;
    static Sprite[] tileSprites;
    static java.awt.Frame field_s;

    final static int getKeyboardIdleTicks(boolean param0) {
        if (param0) {
          TrackTileSprites.serviceAudioAndPruneFinishedEffects((byte) 79);
          return EmailValidationResult.field_b;
        }
        return EmailValidationResult.field_b;
    }

    final static void serviceAudioAndPruneFinishedEffects(byte param0) {
        PcmSoundEffectVolumeEntry var1 = null;
        int var2 = 0;
        boolean stackIn_20_0 = false;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1_ref = null;
        PcmSoundEffectVolumeEntry var1Lifetime1;
        var2 = TrackController.field_F ? 1 : 0;
        try {
          PrimaryAudioOutputState.field_b.serviceOutput();
          if (param0 > -57) {
            field_o = 87;
          }
          SpriteState.field_x.serviceOutput();
          NodeHashTable.field_e = NodeHashTable.field_e - 1;
          if (0 == NodeHashTable.field_e) {
            NodeHashTable.field_e = 200;
            var1 = (PcmSoundEffectVolumeEntry) (LoginCredentials.field_a.first(2));
            while (var1 != null) {
              if (!var1.field_k.isLinked(10000536)) {
                var1.unlink(-40);
              }
              var1 = (PcmSoundEffectVolumeEntry) (LoginCredentials.field_a.next(10));
            }
            if (OverlayAndSoundEffectState.field_c != null) {
              var1Lifetime1 = (PcmSoundEffectVolumeEntry) (OverlayAndSoundEffectState.field_c.first(2));
              while (var1Lifetime1 != null) {
                if (!var1Lifetime1.field_k.isLinked(10000536)) {
                  var1Lifetime1.unlink(-29);
                }
                var1Lifetime1 = (PcmSoundEffectVolumeEntry) (OverlayAndSoundEffectState.field_c.next(10));
              }
            }
          }
          if (null != DraggableWidgetContainer.field_P) {
            stackIn_20_0 = DraggableWidgetContainer.field_P.isMidiReady((byte) -64);
            if (stackIn_20_0) {
              return;
            }
            GameShell.field_n = null;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1_ref = decompiledCaughtException;
          throw LevelGrid.toClientException((Throwable) ((Object) var1_ref), "ii.H(" + param0 + ')');
        }
    }

    public static void clearStaticReferences(int param0) {
        field_s = null;
        field_p = null;
        if (param0 == -5146) {
          field_q = null;
          tileSprites = null;
          return;
        }
        field_s = (java.awt.Frame) null;
        field_q = null;
        tileSprites = null;
    }

    TrackTileSprites() {
    }

    static {
    }
}
