/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LogoIntroResources {
    static String field_b;
    static int[] field_e;
    static String field_d;
    static String field_c;
    static Sprite field_a;

    public static void clearStaticReferences(int param0) {
        field_c = null;
        field_d = null;
        if (param0 == -11784) {
          field_e = null;
          field_b = null;
          field_a = null;
          return;
        }
        LogoIntroResources.setMenuOverlayCenter(101, -52, -57);
        field_e = null;
        field_b = null;
        field_a = null;
    }

    final static void initializeLogoIntro(int param0, boolean param1, PcmStreamMixer param2, ResourceArchive param3) {
        try {
          if (param1) {
            field_c = (String) null;
          }
          PolygonShadowCaster.field_A = NoisePermutationEntry.getTargetFramesPerSecond((byte) 57) * param0 / 1000;
          TriangleShadowMask.predecodeLogoAudio(param3, 28922);
          IntroLogoMeshLoader.loadIntroLogoMeshes(6, param3);
          DelayedPcmStream.loadIntroFinalFrameSections((byte) 66, param3);
          FlipTextureOperation.initializeLogoRasterization((byte) 96);
          MenuLayer.buildStartupLogoGlowSprite(true);
          SingleChildWidgetContainer.field_z = 0 - PolygonShadowCaster.field_A;
        } catch (RuntimeException runtimeException) {
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) runtimeException), "cl.A(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ',' + (param3 != null ? "{...}" : "null") + ')');
        }
    }

    final static void setMenuOverlayCenter(int param0, int param1, int param2) {
        if (param0 >= -64) {
          field_e = (int[]) null;
          RankingRequestWriter.field_b = param2;
          CrossedWaveMaskTextureOperation.field_A = param1;
          return;
        }
        RankingRequestWriter.field_b = param2;
        CrossedWaveMaskTextureOperation.field_A = param1;
    }

    static {
        field_e = new int[3];
        field_b = " ";
        field_c = "Invalid Login or Password<br><br>For accounts created after the 24th of November 2010, please use your email address to log in.<br><br>Otherwise please log in with your username.";
    }
}
