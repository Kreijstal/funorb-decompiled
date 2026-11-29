/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MultiplierPickupSprites {
    static IndexedSprite[] field_a;

    public static void clearStaticReferences(byte param0) {
        if (param0 != -58) {
          return;
        }
        field_a = null;
    }

    final static void loadStartupLogoAudio(boolean param0, ResourceArchive param1) {
        VorbisSample var2 = null;
        VorbisSample.decodeSetup(param1.getFileByName("headers.packvorbis", "", 24874));
        if (param0) {
          return;
        }
        try {
          var2 = VorbisSample.loadByName(param1, "jagex logo2.packvorbis", "");
          var2.decodeAllToPcm();
        } catch (RuntimeException runtimeException) {
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) runtimeException), "c.A(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_a = new IndexedSprite[5];
    }
}
