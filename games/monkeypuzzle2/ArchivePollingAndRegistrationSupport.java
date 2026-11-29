/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ArchivePollingAndRegistrationSupport {
    static GameConnectionPhase field_a;

    public static void clearStaticReferences(int param0) {
        field_a = null;
        if (param0 < 85) {
          String var2 = (String) null;
          ArchivePollingAndRegistrationSupport.beginAccountCreation((String) null, 30, true, (String) null, 125, (AccountRegistrationPanel) null, (String) null);
        }
    }

    final static int pollArchiveNetwork(byte param0) {
        if (param0 > -39) {
          String var2 = (String) null;
          ArchivePollingAndRegistrationSupport.beginAccountCreation((String) null, -3, false, (String) null, 109, (AccountRegistrationPanel) null, (String) null);
          ArchiveSourceManager.field_h.pollArchiveSources(true);
          if (TrackerMusicModule.field_n.pollNetwork((byte) -122)) {
            return 0;
          }
          return ArchiveConnectionSupport.pollArchiveServerConnection(3);
        }
        ArchiveSourceManager.field_h.pollArchiveSources(true);
        if (TrackerMusicModule.field_n.pollNetwork((byte) -122)) {
          return 0;
        }
        return ArchiveConnectionSupport.pollArchiveServerConnection(3);
    }

    final static boolean beginAccountCreation(String param0, int param1, boolean param2, String param3, int param4, AccountRegistrationPanel param5, String param6) {
        RuntimeException var7 = null;
        AccountCreationResultPanel var8 = null;
        RuntimeException stackIn_15_0 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        StringBuilder stackIn_18_1 = null;
        String stackIn_19_2 = null;
        StringBuilder stackIn_21_1 = null;
        String stackIn_22_2 = null;
        StringBuilder stackIn_24_1 = null;
        String stackIn_25_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (HighscoreSubmissionAndStartupSupport.field_a != BufferedRandomAccessFile.field_d) {
            return false;
          }
          var8 = new AccountCreationResultPanel(VineParticle.field_j, param5);
          VineParticle.field_j.showDialog((byte) -33, var8);
          if (!ResourceArchive.hasStatsButtonSetting(false)) {
            IntrusiveNodeHashTable.field_a = null;
            ClientRasterAndVectorSupport.field_c = param0;
            LevelArchiveAndAudioSupport.field_b = param6;
            LevelArchiveAndAudioSupport.field_c = param2;
            ClientException.field_d = param4;
            BufferedRandomAccessFile.field_d = ConnectionAndSpriteSupport.field_b;
            LabeledWidgetContainer.field_F = param3;
          } else {
            var8.showAccountCreationConnectionFailure((byte) 114);
          }
          if (param1 <= 69) {
            ArchivePollingAndRegistrationSupport.clearStaticReferences(53);
          }
          return true;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7 = decompiledCaughtException;
          stackIn_15_0 = var7;
          stackIn_15_1 = new StringBuilder().append("kh.B(");
          if (param0 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          stackIn_18_1 = ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_19_2 = "null";
          } else {
            stackIn_19_2 = "{...}";
          }
          stackIn_21_1 = ((StringBuilder) (Object) stackIn_18_1).append(stackIn_19_2).append(',').append(param4).append(',');
          if (param5 == null) {
            stackIn_22_2 = "null";
          } else {
            stackIn_22_2 = "{...}";
          }
          stackIn_24_1 = ((StringBuilder) (Object) stackIn_21_1).append(stackIn_22_2).append(',');
          if (param6 == null) {
            stackIn_25_2 = "null";
          } else {
            stackIn_25_2 = "{...}";
          }
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) stackIn_15_0), ((StringBuilder) (Object) stackIn_24_1).append(stackIn_25_2).append(')').toString());
        }
    }

    static {
        field_a = new GameConnectionPhase();
    }
}
