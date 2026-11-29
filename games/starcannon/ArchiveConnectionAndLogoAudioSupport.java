/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ArchiveConnectionAndLogoAudioSupport {
    static AccountCreationPhaseAndText field_a;
    static String field_b;

    public static void clearStaticReferences(byte param0) {
        field_a = null;
        if (param0 > -100) {
          return;
        }
        field_b = null;
    }

    final static void loadLogoSound(byte param0, ResourceArchive param1) {
        VorbisSample.decodeSetup(param1.getFileByName("headers.packvorbis", (byte) 45, ""));
        VorbisSample var2 = VorbisSample.loadByName(param1, "jagex logo2.packvorbis", "");
        if (param0 != 115) {
          return;
        }
        try {
          var2.decodeAllToPcm();
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "dh.B(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_a = new AccountCreationPhaseAndText();
        field_b = "Checking";
    }
}
