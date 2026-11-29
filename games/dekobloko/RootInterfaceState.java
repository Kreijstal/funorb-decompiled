/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class RootInterfaceState {
    static RememberedLoginMethod mixedSupport061State0001;
    static SceneWidget sceneWidgetState0002;
    static boolean[] booleanArrayState0001;
    static ResourceArchive resourceArchiveState0001;
    static ModalDialogHost uiComponentPart016State0001;
    static ResourceArchive resourceArchiveState0002;
    static String stringState0018;
    static String stringState0019;
    static String stringState0020;
    private static String stringState0021;

    public static void clearStaticReferences(int integerArgument1) {
        stringState0020 = null;
        sceneWidgetState0002 = null;
        resourceArchiveState0001 = null;
        booleanArrayState0001 = null;
        stringState0019 = null;
        resourceArchiveState0002 = null;
        uiComponentPart016State0001 = null;
        mixedSupport061State0001 = null;
        if (integerArgument1 == 8) {
          stringState0018 = null;
          return;
        }
        booleanArrayState0001 = (boolean[]) null;
        stringState0018 = null;
    }

    static {
        stringState0021 = "ah.A(";
        booleanArrayState0001 = new boolean[8];
        mixedSupport061State0001 = new RememberedLoginMethod("email");
        stringState0018 = "This game has been updated! Please reload this page.";
        stringState0019 = "Solid shapes can come back to your bucket - watch out!";
        stringState0020 = "Unable to add friend - system busy";
    }
}
