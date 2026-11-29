/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MissionDebriefLabels {
    static AccountRegistrationPanel field_b;
    static String[] field_c;
    private static long[] field_d;
    static int[] field_f;
    static AccountRequestState field_a;
    static int field_e;

    final static void initializeArchiveServices(int param0, String param1, int param2, int param3, int param4, int param5, int param6, PlatformTaskDispatcher param7, int param8) {
        try {
          ArchiveRequest.field_v = param0;
          PanelAndSpriteSupport.field_b = param7;
          AlternateNumericNameCredentials.field_s = param3;
          BeveledTextFieldStyle.field_y = param2;
          ClientNoticeSelectionState.field_c = param8;
          InteractiveWidget.field_B = param1;
          AccountCreationResultPanel.field_wb = param5;
          ArmorDefinition.field_h = param4;
          if (param6 != 128) {
            field_d = (long[]) null;
          }
          StandardContentDialog.field_kb = (ArchiveNetworkClient) ((Object) new SocketArchiveNetworkClient());
          GzipDecompressor.field_c = new DiskCacheWorker(param7);
          ClientArchiveResources.field_a = new ArchiveSourceManager(StandardContentDialog.field_kb, GzipDecompressor.field_c);
        } catch (RuntimeException runtimeException) {
          throw WeightedObjectCache.wrapException((Throwable) ((Object) runtimeException), "pe.A(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ',' + param6 + ',' + (param7 != null ? "{...}" : "null") + ',' + param8 + ')');
        }
    }

    public static void clearStaticReferences(byte param0) {
        field_c = null;
        field_f = null;
        field_b = null;
        field_d = null;
        field_a = null;
        if (param0 != -107) {
          field_a = (AccountRequestState) null;
        }
    }

    final static void configureNoticeFonts(int param0, BitmapFont param1, int param2, BitmapFont param3) {
        if (param2 != 48) {
          return;
        }
        try {
          SoundCache.field_h = param1;
          WeightedObjectCache.field_a = param3;
          ResearchScreen.field_c = param0;
          CachedArchiveSource.setNoticeCenter(SoftwareRasterizer.field_k / 2, 21361, SoftwareRasterizer.field_j / 2);
          AccountErrorAndNoticeLayout.configureNoticeTextMetrics(param3.field_p + param3.field_u, param2 - 19653, param1.field_p + param1.field_u, param3.field_u, param1.field_u);
        } catch (RuntimeException runtimeException) {
          throw WeightedObjectCache.wrapException((Throwable) ((Object) runtimeException), "pe.B(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + (param3 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        int var2 = 0;
        int var3 = 0;
        long var0;
        field_d = new long[256];
        field_c = new String[]{"Hostiles Neutralised", "Aliens Killed", "Grunts Killed", "Area secured", "Research base secured", "Airbase secured", "Manufacturing facility secured", "Alien transporter recovered", "Alien invader recovered", "Alien database stolen", "Alien codes stolen", "Warhead recovered", "Transporter captured", "Warhead set and ready", "Resources collected", "UFO escaped", "Base lost", "Assault failed", "Warhead lost", "Attack team failed", "Resources not recovered", "Soldiers wounded", "Soldiers lost", "Soldiers abandoned", "Difficulty bonus:", "Speed bonus:", "Mission score: ", "Game score: ", "Zombies Killed"};
        for (var2 = 0; var2 < 256; var2++) {
          var0 = (long)var2;
          for (var3 = 0; var3 < 8; var3++) {
            if ((var0 & 1L) != 1L) {
              var0 = var0 >>> 1;
            } else {
              var0 = -3932672073523589310L ^ var0 >>> 1;
            }
          }
          field_d[var2] = var0;
        }
        field_f = new int[]{128, 68, 68, 68, 68, 68, 68, 68, 68, 68, 68, 68, 68, 68, 58, 58, 58, 58, 58, 58, 58, 58, 108, 88, 98, 98, 48, 48, 128, 108, 58, 128, 128, 128, 128, 128, 48, 128, 78, 78, 68, 68, 68, 68, 50, 50, 40, 50, 50, 40, 50, 40, 50, 40, 50, 40, 50, 40, 50, 40, 50, 50, 70, 40, 128, 38, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 100, 128, 50, 50, 60, 50, 128, 98, 128, 128, 88, 118, 128, 78, 48, 128};
    }
}
