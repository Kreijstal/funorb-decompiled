/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MineGridAndClientState {
    static MineTile[][] field_b;
    static int field_c;
    static int field_d;
    static String field_a;

    public static void clearMineGridReferences(int param0) {
        field_a = null;
        field_b = (MineTile[][]) null;
        if (param0 != 20) {
          String var2 = (String) null;
          MineGridAndClientState.initializeAppletClientComponents(-111, (PlatformTaskDispatcher) null, -33, (String) null, 102, -126, -9, 121, -74);
        }
    }

    final static void initializeAppletClientComponents(int param0, PlatformTaskDispatcher param1, int param2, String param3, int param4, int param5, int param6, int param7, int param8) {
        try {
          MusicPatchPcmStream.field_y = param7;
          ProgressDialog.field_fb = param1;
          MineAchievementDescriptions.field_a = param3;
          if (param6 != 20) {
            field_a = (String) null;
          }
          AccountFormState.field_a = param8;
          IntHashTable.field_a = param5;
          TitleMusicAndTextSupport.field_f = param2;
          BeveledFrameFactory.field_c = param4;
          PlaceDiamondOreEditorTool.field_a = param0;
          CenterCameraOnMinerAction.field_c = (ArchiveNetworkClient) ((Object) new SocketArchiveNetworkClient());
          SocketArchiveNetworkClient.field_r = new DiskCacheWorker(param1);
          ValidatedTextField.field_U = new ArchiveSourceManager(CenterCameraOnMinerAction.field_c, SocketArchiveNetworkClient.field_r);
        } catch (RuntimeException runtimeException) {
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) runtimeException), "q.B(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + (param3 != null ? "{...}" : "null") + ',' + param4 + ',' + param5 + ',' + param6 + ',' + param7 + ',' + param8 + ')');
        }
    }

    static {
        field_d = 20;
        field_a = "Passwords must be between 5 and 20 characters long";
    }
}
