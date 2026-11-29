/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class DebouncedFieldValidator implements FieldValidator {
    static String field_c;
    static String field_d;
    static int field_b;
    static SoftwareModelMesh field_e;
    private long field_a;
    static int field_f;

    final static int pollPendingAccountDialogAction(byte param0, int param1, boolean param2, int param3) {
        if (param0 <= 51) {
          return 108;
        }
        return ContactListRow.pollAccountDialogAction((byte) -76);
    }

    final static void layoutChatPanelTransition(byte param0) {
        int var1 = 0;
        int var2 = 0;
        int var3 = 0;
        int var1Lifetime1;
        int var2Lifetime1;
        int var3Lifetime1;
        if (param0 == -89) {
          var1 = LoginCredentialType.field_b * LoginCredentialType.field_b;
          var2 = var1 - CachedArchiveSource.field_F * CachedArchiveSource.field_F;
          var3 = VertexNormalAccumulator.field_a + var2 * (-VertexNormalAccumulator.field_a + Chess.field_E) / var1;
          AccountNameAvailabilityValidator.field_m.setWidgetBounds(ReflectionCheckRequest.field_x, 640, -2147483648, 120, var3);
          ClientDisplaySupport.layoutLobbyChatAndQuickChat(5, 640, 0, 22478, BirthDateValidator.field_g, -24 + Chess.field_E, QuickChatPhraseCache.field_e);
          return;
        }
        field_c = (String) null;
        var1Lifetime1 = LoginCredentialType.field_b * LoginCredentialType.field_b;
        var2Lifetime1 = var1Lifetime1 - CachedArchiveSource.field_F * CachedArchiveSource.field_F;
        var3Lifetime1 = VertexNormalAccumulator.field_a + var2Lifetime1 * (-VertexNormalAccumulator.field_a + Chess.field_E) / var1Lifetime1;
        AccountNameAvailabilityValidator.field_m.setWidgetBounds(ReflectionCheckRequest.field_x, 640, -2147483648, 120, var3Lifetime1);
        ClientDisplaySupport.layoutLobbyChatAndQuickChat(5, 640, 0, 22478, BirthDateValidator.field_g, -24 + Chess.field_E, QuickChatPhraseCache.field_e);
    }

    public final String getValidationMessage(boolean param0) {
        if (this.hasMissingInput(14496)) {
          return null;
        }
        if (350L + this.field_a > ClientClockAndDisplaySupport.correctedCurrentTimeMillis(2)) {
          return null;
        }
        if (!param0) {
          return this.evaluateValidationMessage(47);
        }
        DebouncedFieldValidator.drawLobbyLayers(-51, false);
        return this.evaluateValidationMessage(47);
    }

    abstract String evaluateValidationMessage(int param0);

    public final void recordInputChange(boolean param0) {
        this.field_a = ClientClockAndDisplaySupport.correctedCurrentTimeMillis(2);
        if (!param0) {
          field_c = (String) null;
        }
    }

    abstract FieldValidationResult evaluateValidationStatus(int param0);

    final static void drawLobbyLayers(int param0, boolean param1) {
        if (param0 != -7093) {
          return;
        }
        AccountRegistrationPanel.drawLobbyBaseLayers((byte) -23, param1);
        ChessScreenTransitionSupport.drawLobbyOverlays(0, param1);
    }

    public static void clearStaticReferences(int param0) {
        if (param0 != 350) {
          return;
        }
        field_d = null;
        field_c = null;
        field_e = null;
    }

    final static void initializeAppletClientComponents(int param0, String param1, int param2, int param3, int param4, PlatformTaskDispatcher param5, int param6, int param7, int param8) {
        try {
          MenuSelectionInput.field_g = param4;
          GrowableIntArray.field_h = param1;
          ChatVisibilityAndAccountResultState.field_f = param8;
          LobbyTableRow.field_oc = param6;
          ProgressReplyAndPointerSupport.field_n = param7;
          WidgetThemeAndTooltipStyle.field_t = param2;
          LobbyActionPackets.field_e = param3;
          AccountRegistrationPanel.field_N = param5;
          IntHashTable.field_c = (ArchiveNetworkClient) ((Object) new SocketArchiveNetworkClient());
          if (param0 != 350) {
            field_c = (String) null;
          }
          RegistrationAgreementPane.field_O = new DiskCacheWorker(param5);
          FullscreenStatusDialog.field_fb = new ArchiveSourceManager(IntHashTable.field_c, RegistrationAgreementPane.field_O);
        } catch (RuntimeException runtimeException) {
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) runtimeException), "jb.H(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + param3 + ',' + param4 + ',' + (param5 != null ? "{...}" : "null") + ',' + param6 + ',' + param7 + ',' + param8 + ')');
        }
    }

    final static String getActiveAccountIdentifier(int param0) {
        int var1 = -127 / ((param0 + 31) / 56);
        if (DelegatingCanvas.field_a == LobbyWidget.field_ub) {
          return MatchingFieldValidator.field_o;
        }
        if (!LobbyMenuAndLeaderboardState.field_c.isNameCheckComplete((byte) 107)) {
          return LobbyMenuAndLeaderboardState.field_c.getCheckedAccountName((byte) -98);
        }
        if (MidiPcmStream.field_A == LobbyWidget.field_ub) {
          return LobbyMenuAndLeaderboardState.field_c.getCheckedAccountName((byte) -83);
        }
        return LobbyMenuAndLeaderboardState.field_a;
    }

    public final FieldValidationResult getValidationStatus(int param0) {
        if (this.hasMissingInput(14496)) {
          return LobbyChatMenuState.field_d;
        }
        if (!(ClientClockAndDisplaySupport.correctedCurrentTimeMillis(2) >= (350L + this.field_a))) {
          return FullscreenAndMenuSupport.field_g;
        }
        if (param0 == 21314) {
          return this.evaluateValidationStatus(param0 - 21310);
        }
        field_e = (SoftwareModelMesh) null;
        return this.evaluateValidationStatus(param0 - 21310);
    }

    static {
        field_d = "Allow spectators?";
        field_c = "You do not have a suitable number of players for the current options.";
    }
}
