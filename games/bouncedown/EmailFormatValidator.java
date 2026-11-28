/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class EmailFormatValidator extends TextFieldValidator {
    static LoginMethodPreference field_k;
    static PcmStreamMixer field_l;
    static long field_n;
    static int field_p;
    static MouseInputHandler field_o;
    static int field_m;
    static String field_j;

    final String getValidationMessage(String param0, byte param1) {
        RuntimeException var3 = null;
        String stackIn_3_0 = null;
        String stackIn_7_0 = null;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (this.getValidationStatus(param0, (byte) 54) == MeshMaterial.field_e) {
            stackIn_3_0 = AchievementSubmission.field_l;
            return stackIn_3_0;
          }
          if (param1 != -114) {
            EmailFormatValidator.rebuildLeaderboardMenu(false, -29, 82);
          }
          stackIn_7_0 = AsyncAssetDownload.field_g;
          return stackIn_7_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_10_0 = var3;
          stackIn_10_1 = new StringBuilder().append("nj.C(");
          if (param0 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',').append(param1).append(')').toString());
        }
    }

    final LoginPacketWriter getValidationStatus(String param0, byte param1) {
        int var3_int = 0;
        RuntimeException var3 = null;
        LoginPacketWriter stackIn_2_0 = null;
        int stackIn_6_0 = 0;
        LoginPacketWriter stackIn_8_0 = null;
        LoginPacketWriter stackIn_10_0 = null;
        RuntimeException stackIn_13_0 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 != 54) {
            stackIn_2_0 = (LoginPacketWriter) null;
            return stackIn_2_0;
          }
          stackIn_6_0 = (null != DualLinkNodeHashTable.validateEmailAddress(param0, 4011)) ? 0 : 1;
          var3_int = stackIn_6_0;
          if (var3_int != 0) {
            stackIn_10_0 = LoginScreenData.field_a;
            return stackIn_10_0;
          }
          stackIn_8_0 = MeshMaterial.field_e;
          return stackIn_8_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_13_0 = var3;
          stackIn_13_1 = new StringBuilder().append("nj.B(");
          if (param0 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) stackIn_13_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',').append(param1).append(')').toString());
        }
    }

    public static void clearStaticReferences(int param0) {
        field_l = null;
        field_k = null;
        if (param0 != 22382) {
          EmailFormatValidator.clearStaticReferences(83);
        }
        field_o = null;
        field_j = null;
    }

    EmailFormatValidator(EditableTextField param0) {
        super(param0);
    }

    final static void rebuildLeaderboardMenu(boolean param0, int param1, int param2) {
        int stackIn_57_0 = 0;
        int stackIn_60_0 = 0;
        String[] stackIn_67_0 = null;
        int stackIn_67_1 = 0;
        String stackIn_68_2 = null;
        String[] stackIn_72_0 = null;
        int stackIn_72_1 = 0;
        int stackIn_72_2 = 0;
        int stackIn_72_3 = 0;
        String stackIn_75_2 = null;
        boolean stackIn_91_0 = false;
        int stackIn_115_0 = 0;
        int stackIn_116_1 = 0;
        RuntimeException decompiledCaughtException = null;
        int var3_int = 0;
        RuntimeException var3 = null;
        int var4 = 0;
        String[] var4_ref_String__ = null;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        String[] var10 = null;
        String var11 = null;
        String var12 = null;
        String[] var4_ref_String__Lifetime1;
        int var5Lifetime1;
        int var5Lifetime2;
        int var5Lifetime3;
        int var6Lifetime1;
        int var8Lifetime1;
        int var3_intLifetime1;
        int var4Lifetime1;
        int var4Lifetime2;
        int var4Lifetime3;
        int var7Lifetime1;
        int var7Lifetime2;
        int var8Lifetime2;
        int var8Lifetime3;
        int var5Lifetime2Lifetime1;
        int var7Lifetime1Lifetime1;
        var9 = Bounce.field_N;
        try {
          IntrusiveDequeCursor.field_f = true;
          QuickChatPhraseDefinition.field_u = param2;
          if (QuickChatPhraseDefinition.field_u == 0) {
            var3_int = LinkTextStyle.wrapTextByWidth(EditableTextField.field_E, ClientException.field_g, MarkerSliderRenderer.field_g, 1, ResourceArchive.field_a);
            var4 = 3 + var3_int;
            DropTargetWidgetContainer.field_E = new String[var4];
            IterableNodeHashTable.field_a = new int[var4];
            for (var5 = 0; var4 > var5; var5++) {
              IterableNodeHashTable.field_a[var5] = -1;
            }
            CipherPacketBuffer.field_n = new int[2];
            for (var5 = 0; var3_int > var5; var5++) {
              DropTargetWidgetContainer.field_E[var5] = ClientException.field_g[var5];
            }
            DropTargetWidgetContainer.field_E[var4 - 3] = "";
            DropTargetWidgetContainer.field_E[-2 + var4] = SocketArchiveNetworkClient.field_o;
            IterableNodeHashTable.field_a[var4 - 2] = 0;
            CipherPacketBuffer.field_n[0] = 4;
            DropTargetWidgetContainer.field_E[-1 + var4] = IntrusiveNodeHashTable.field_b;
            IterableNodeHashTable.field_a[var4 - 1] = 1;
            CipherPacketBuffer.field_n[1] = 5;
          } else if (1 == QuickChatPhraseDefinition.field_u) {
            var3_int = LinkTextStyle.wrapTextByWidth(EditableTextField.field_E, ClientException.field_g, MarkerSliderRenderer.field_g, 1, ResourceArchive.field_a);
            var4 = var3_int + 2;
            DropTargetWidgetContainer.field_E = new String[var4];
            IterableNodeHashTable.field_a = new int[var4];
            for (var5 = 0; var4 > var5; var5++) {
              IterableNodeHashTable.field_a[var5] = -1;
            }
            CipherPacketBuffer.field_n = new int[1];
            for (var5 = 0; var3_int > var5; var5++) {
              DropTargetWidgetContainer.field_E[var5] = ClientException.field_g[var5];
            }
            DropTargetWidgetContainer.field_E[var4 - 2] = "";
            DropTargetWidgetContainer.field_E[-1 + var4] = IntrusiveNodeHashTable.field_b;
            IterableNodeHashTable.field_a[var4 - 1] = 0;
            CipherPacketBuffer.field_n[0] = 5;
          } else if (2 != QuickChatPhraseDefinition.field_u) {
            if (QuickChatPhraseDefinition.field_u == 3) {
              if (DebouncedFieldValidator.field_e.privilegedTasksEnabled) {
                var3_int = LinkTextStyle.wrapTextByWidth(EditableTextField.field_E, ClientException.field_g, MarkerSliderRenderer.field_f, param1 + 25699, ResourceArchive.field_a);
              } else {
                var3_int = LinkTextStyle.wrapTextByWidth(EditableTextField.field_E, ClientException.field_g, ProxySocketConnector.field_f, param1 + 25699, ResourceArchive.field_a);
              }
              var4 = 2 + var3_int;
              DropTargetWidgetContainer.field_E = new String[var4];
              IterableNodeHashTable.field_a = new int[var4];
              for (var5 = 0; var5 < var4; var5++) {
                IterableNodeHashTable.field_a[var5] = -1;
              }
              CipherPacketBuffer.field_n = new int[1];
              for (var5 = 0; var3_int > var5; var5++) {
                DropTargetWidgetContainer.field_E[var5] = ClientException.field_g[var5];
              }
              DropTargetWidgetContainer.field_E[-2 + var4] = "";
              DropTargetWidgetContainer.field_E[-1 + var4] = IntrusiveNodeHashTable.field_b;
              IterableNodeHashTable.field_a[var4 - 1] = 0;
              CipherPacketBuffer.field_n[0] = 5;
            } else if (QuickChatPhraseDefinition.field_u == 4) {
              var3_int = LinkTextStyle.wrapTextByWidth(EditableTextField.field_E, ClientException.field_g, MenuOverlay.field_a, 1, ResourceArchive.field_a);
              var4 = var3_int + 2;
              IterableNodeHashTable.field_a = new int[var4];
              DropTargetWidgetContainer.field_E = new String[var4];
              for (var5 = 0; var5 < var4; var5++) {
                IterableNodeHashTable.field_a[var5] = -1;
              }
              CipherPacketBuffer.field_n = new int[1];
              for (var5 = 0; var3_int > var5; var5++) {
                DropTargetWidgetContainer.field_E[var5] = ClientException.field_g[var5];
              }
              DropTargetWidgetContainer.field_E[var4 - 2] = "";
              DropTargetWidgetContainer.field_E[var4 - 1] = IntrusiveNodeHashTable.field_b;
              IterableNodeHashTable.field_a[-1 + var4] = 0;
              CipherPacketBuffer.field_n[0] = 5;
            } else {
              if (5 != QuickChatPhraseDefinition.field_u) {
                throw new IllegalArgumentException();
              }
              var3_int = LinkTextStyle.wrapTextByWidth(EditableTextField.field_E, ClientException.field_g, LeaderboardQueries.field_g, param1 + 25699, ResourceArchive.field_a);
              var4 = 3 + var3_int;
              DropTargetWidgetContainer.field_E = new String[var4];
              IterableNodeHashTable.field_a = new int[var4];
              for (var5 = 0; var5 < var4; var5++) {
                IterableNodeHashTable.field_a[var5] = -1;
              }
              CipherPacketBuffer.field_n = new int[2];
              for (var5 = 0; var5 < var3_int; var5++) {
                DropTargetWidgetContainer.field_E[var5] = ClientException.field_g[var5];
              }
              DropTargetWidgetContainer.field_E[-3 + var4] = "";
              DropTargetWidgetContainer.field_E[var4 - 2] = RasterStateStack.field_f;
              IterableNodeHashTable.field_a[-2 + var4] = 0;
              CipherPacketBuffer.field_n[0] = 3;
              DropTargetWidgetContainer.field_E[-1 + var4] = IntrusiveNodeHashTable.field_b;
              IterableNodeHashTable.field_a[var4 - 1] = 1;
              CipherPacketBuffer.field_n[1] = 5;
            }
          } else {
            var3_int = LinkTextStyle.wrapTextByWidth(EditableTextField.field_E, ClientException.field_g, BufferedRandomAccessFile.replaceIndexedTextPlaceholders(TextFieldValidator.field_g, new String[]{"<br><%0><br>"}, (byte) -126), 1, ResourceArchive.field_a);
            var4 = -1;
            for (var5 = 0; var3_int > var5; var5++) {
              if (!"<%0>".equals(ClientException.field_g[var5])) {
                continue;
              }
              var4 = var5;
              break;
            }
            if (var4 == -1) {
              throw new IllegalStateException();
            }
            RegistrationAgreementPane.field_E = new String[var4];
            ArrayBlockSupport.copyObjectRange(ClientException.field_g, 0, RegistrationAgreementPane.field_E, 0, var4);
            StripedProgressWidget.field_E = new String[var3_int - var4 - 1];
            ArrayBlockSupport.copyObjectRange(ClientException.field_g, var4 + 1, StripedProgressWidget.field_E, 0, -var4 + (var3_int - 1));
            var4 = -1;
            var3_int = LinkTextStyle.wrapTextByWidth(EditableTextField.field_E, ClientException.field_g, BufferedRandomAccessFile.replaceIndexedTextPlaceholders(DropTargetWidgetContainer.field_B, new String[]{"<br><%0><br>"}, (byte) -126), param1 ^ -25697, ResourceArchive.field_a);
            for (var5 = 0; var3_int > var5; var5++) {
              if (!"<%0>".equals(ClientException.field_g[var5])) {
                continue;
              }
              var4 = var5;
              break;
            }
            if (-1 == var4) {
              throw new IllegalStateException();
            }
            StrongCacheEntry.field_r = new String[var4];
            ArrayBlockSupport.copyObjectRange(ClientException.field_g, 0, StrongCacheEntry.field_r, 0, var4);
            FlatCheckboxStyle.field_k = new String[-1 + (var3_int - var4)];
            ArrayBlockSupport.copyObjectRange(ClientException.field_g, var4 + 1, FlatCheckboxStyle.field_k, 0, var3_int + (-var4 - 1));
            if (RegistrationAgreementPane.field_E.length >= StrongCacheEntry.field_r.length) {
              stackIn_57_0 = RegistrationAgreementPane.field_E.length;
            } else {
              stackIn_57_0 = StrongCacheEntry.field_r.length;
            }
            var5 = stackIn_57_0;
            if (FlatCheckboxStyle.field_k.length > StripedProgressWidget.field_E.length) {
              stackIn_60_0 = FlatCheckboxStyle.field_k.length;
            } else {
              stackIn_60_0 = StripedProgressWidget.field_E.length;
            }
            var6 = stackIn_60_0;
            var7 = var6 + (7 + var5);
            DropTargetWidgetContainer.field_E = new String[var7];
            IterableNodeHashTable.field_a = new int[var7];
            for (var8 = 0; var7 > var8; var8++) {
              IterableNodeHashTable.field_a[var8] = -1;
            }
            IterableNodeHashTable.field_a[1] = 0;
            DropTargetWidgetContainer.field_E[0] = AccountNameAvailabilityValidator.field_l;
            DropTargetWidgetContainer.field_E[1] = RegistrationAgreementPane.field_F;
            CipherPacketBuffer.field_n = new int[2];
            CipherPacketBuffer.field_n[0] = 5;
            CipherPacketBuffer.field_n[1] = 2;
            IterableNodeHashTable.field_a[3] = 1;
            DropTargetWidgetContainer.field_E[4] = SpriteGeometry.field_u;
            DropTargetWidgetContainer.field_E[5] = "";
            DropTargetWidgetContainer.field_E[3] = AchievementPopup.field_g;
            DropTargetWidgetContainer.field_E[2] = field_j;
            for (var8Lifetime2 = 0; var8Lifetime2 < var5; var8Lifetime2++) {
              stackIn_67_0 = DropTargetWidgetContainer.field_E;
              stackIn_67_1 = 6 + var8Lifetime2;
              if (-var5 + StrongCacheEntry.field_r.length + var8Lifetime2 < 0) {
                stackIn_68_2 = "";
              } else {
                stackIn_68_2 = StrongCacheEntry.field_r[-var5 + var8Lifetime2 + StrongCacheEntry.field_r.length];
              }
              stackIn_67_0[stackIn_67_1] = stackIn_68_2;
            }
            DropTargetWidgetContainer.field_E[6 + var5] = null;
            IterableNodeHashTable.field_a[var5 + 6] = -2;
            for (var8Lifetime3 = 0; var6 > var8Lifetime3; var8Lifetime3++) {
              stackIn_72_0 = DropTargetWidgetContainer.field_E;
              stackIn_72_1 = var8Lifetime3 + (7 + var5);
              stackIn_72_2 = var8Lifetime3;
              stackIn_72_3 = FlatCheckboxStyle.field_k.length;
              if (stackIn_72_2 >= stackIn_72_3) {
                stackIn_75_2 = "";
              } else {
                stackIn_75_2 = FlatCheckboxStyle.field_k[var8Lifetime3];
              }
              stackIn_72_0[stackIn_72_1] = stackIn_75_2;
            }
            KeyDisplayNames.field_a = ClientClock.correctedCurrentTimeMillis(109);
          }
          LeaderboardMenuState.field_f.field_f = CipherPacketBuffer.field_n.length;
          if (param1 != -25698) {
            EmailFormatValidator.clearStaticReferences(-32);
          }
          var3_intLifetime1 = 0;
          for (var4Lifetime1 = 0; var4Lifetime1 < DropTargetWidgetContainer.field_E.length; var4Lifetime1++) {
            stackIn_91_0 = !(IterableNodeHashTable.field_a[var4Lifetime1] < 0);
            var5Lifetime1 = SectorCacheStore.measureMenuTextWidth(stackIn_91_0, DropTargetWidgetContainer.field_E[var4Lifetime1], true);
            if (var5Lifetime1 > var3_intLifetime1) {
              var3_intLifetime1 = var5Lifetime1;
            }
          }
          if (QuickChatPhraseDefinition.field_u == 2) {
            var10 = RegistrationAgreementPane.field_E;
            var4_ref_String__ = var10;
            for (var5Lifetime2 = 0; var10.length > var5Lifetime2; var5Lifetime2++) {
              var11 = var10[var5Lifetime2];
              var7Lifetime1 = SectorCacheStore.measureMenuTextWidth(false, var11, true);
              if (var3_intLifetime1 < var7Lifetime1) {
                var3_intLifetime1 = var7Lifetime1;
              }
            }
            var4_ref_String__Lifetime1 = StripedProgressWidget.field_E;
            for (var5Lifetime2Lifetime1 = 0; var5Lifetime2Lifetime1 < var4_ref_String__Lifetime1.length; var5Lifetime2Lifetime1++) {
              var12 = var4_ref_String__Lifetime1[var5Lifetime2Lifetime1];
              var7Lifetime1Lifetime1 = SectorCacheStore.measureMenuTextWidth(false, var12, true);
              if (var3_intLifetime1 < var7Lifetime1Lifetime1) {
                var3_intLifetime1 = var7Lifetime1Lifetime1;
              }
            }
          }
          AwtRasterBuffer.field_a = (SoftwareMeshFaceRenderer.field_a + ConfirmedEmailAvailabilityValidator.field_m << 1) * LeaderboardMenuState.field_f.field_f;
          TextHotspotBounds.field_p = var3_intLifetime1 + LoginMenuResources.field_h - (var3_intLifetime1 >> 1);
          AchievementDescriptions.field_b = LoginMenuResources.field_h - (var3_intLifetime1 >> 1);
          for (var4Lifetime2 = 0; var4Lifetime2 < DropTargetWidgetContainer.field_E.length; var4Lifetime2++) {
            stackIn_115_0 = AwtRasterBuffer.field_a;
            if (IterableNodeHashTable.field_a[var4Lifetime2] >= 0) {
              stackIn_116_1 = ViewportSizingController.field_j;
            } else {
              stackIn_116_1 = GuestPlayConfirmationForm.field_D;
            }
            AwtRasterBuffer.field_a = stackIn_115_0 + stackIn_116_1;
          }
          LoginCredentialsFactory.field_a = LoginHandshakeStage.field_a - (AwtRasterBuffer.field_a >> 1);
          NetworkArchiveRequest.field_r = new int[DropTargetWidgetContainer.field_E.length][];
          var4Lifetime3 = 0;
          var5Lifetime3 = LoginCredentialsFactory.field_a;
          while (DropTargetWidgetContainer.field_E.length > var4Lifetime3) {
            var6Lifetime1 = IterableNodeHashTable.field_a[var4Lifetime3];
            if (var6Lifetime1 >= 0) {
              var7Lifetime2 = SectorCacheStore.measureMenuTextWidth(true, DropTargetWidgetContainer.field_E[var4Lifetime3], true);
              var5Lifetime3 = var5Lifetime3 + SoftwareMeshFaceRenderer.field_a;
              var8Lifetime1 = -(var7Lifetime2 >> 1) + LoginMenuResources.field_h;
              NetworkArchiveRequest.field_r[var4Lifetime3] = new int[4];
              NetworkArchiveRequest.field_r[var4Lifetime3][0] = -GameClient.field_z + var8Lifetime1;
              NetworkArchiveRequest.field_r[var4Lifetime3][1] = var5Lifetime3;
              NetworkArchiveRequest.field_r[var4Lifetime3][2] = (GameClient.field_z << 1) + var7Lifetime2;
              NetworkArchiveRequest.field_r[var4Lifetime3][3] = ViewportSizingController.field_j + (ConfirmedEmailAvailabilityValidator.field_m << 1);
              var5Lifetime3 = var5Lifetime3 + (ViewportSizingController.field_j + (SoftwareMeshFaceRenderer.field_a + (ConfirmedEmailAvailabilityValidator.field_m << 1)));
            } else {
              var5Lifetime3 = var5Lifetime3 + GuestPlayConfirmationForm.field_D;
            }
            var4Lifetime3++;
          }
          if (QuickChatPhraseDefinition.field_u != 2) {
            LeaderboardMenuState.field_f.resetMenuSelection(param0, -125, EmailLoginCredentials.findMenuActionAt(DialogMessagePane.field_C, (byte) -101, StripedProgressWidget.field_y), 0);
          } else {
            LeaderboardMenuState.field_f.resetMenuSelection(param0, 99, -1, -1);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) var3), "nj.A(" + param0 + ',' + param1 + ',' + param2 + ')');
        }
    }

    static {
        field_k = new LoginMethodPreference("email");
        field_m = 64;
        field_o = new MouseInputHandler();
        field_j = "to keep fullscreen or";
    }
}
