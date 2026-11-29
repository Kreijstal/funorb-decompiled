/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MineIntroAndHintSupport {
    static boolean[] field_a;
    static Sprite[] field_b;

    public static void clearStaticReferences(byte param0) {
        if (param0 < 35) {
          return;
        }
        field_b = null;
        field_a = null;
    }

    final static void loadStartupIntroAssets(byte param0, ResourceArchive param1, PcmStreamMixer param2, int param3) {
        try {
          AccountConnectionResources.field_d = param3 * ViewportSizingController.getTickRate((byte) -116) / 1000;
          StartupMediaSupport.loadLogoJingle(param1, (byte) -101);
          ArchiveLoadRequirement.loadStartupLogoMeshesAndMaterials(param1, 347664612);
          if (param0 <= 94) {
            field_a = (boolean[]) null;
          }
          MineDebrisParticle.loadFinalFrameArtwork(param1, (byte) 29);
          HuffmanDecoder.initializeLogoShadingTable(8);
          ClientSoundAndShortcutSupport.prepareStartupLogoGlow(140);
          LoadingProgressSupport.field_x = 0 - AccountConnectionResources.field_d;
        } catch (RuntimeException runtimeException) {
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) runtimeException), "fi.A(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + (param2 != null ? "{...}" : "null") + ',' + param3 + ')');
        }
    }

    static {
        field_a = new boolean[35];
        field_a[16] = true;
        field_a[26] = true;
        field_a[10] = true;
        field_a[34] = true;
        field_a[1] = true;
        field_a[0] = true;
        field_a[6] = true;
        field_a[4] = true;
        field_a[32] = true;
        field_a[29] = true;
        field_a[9] = true;
    }
}
