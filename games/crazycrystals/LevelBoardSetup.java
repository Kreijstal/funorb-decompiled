/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class LevelBoardSetup {
    static String field_a;

    final static boolean sortsAfterContact(ContactListEntry param0, int param1, ContactListEntry param2) {
        int var3_int = 0;
        RuntimeException var3 = null;
        int var4 = 0;
        ContactListEntry var5 = null;
        RuntimeException stackIn_18_0 = null;
        StringBuilder stackIn_18_1 = null;
        String stackIn_19_2 = null;
        StringBuilder stackIn_21_1 = null;
        String stackIn_22_2 = null;
        RuntimeException decompiledCaughtException = null;
        var4 = CrazyCrystals.field_B;
        try {
          if (param1 != 0) {
            var5 = (ContactListEntry) null;
            LevelBoardSetup.sortsAfterContact((ContactListEntry) null, -78, (ContactListEntry) null);
          }
          var3_int = -param2.field_db + param0.field_db;
          if (NameSuggestionsPanel.field_z != param0.field_cb) {
            if (null == param0.field_cb) {
              var3_int += 200;
            }
          } else {
            var3_int -= 200;
          }
          if (NameSuggestionsPanel.field_z == param2.field_cb) {
            var3_int += 200;
          } else {
            if (null == param2.field_cb) {
              var3_int -= 200;
            }
          }
          return !(var3_int <= 0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_18_0 = var3;
          stackIn_18_1 = new StringBuilder().append("ll.C(");
          if (param0 == null) {
            stackIn_19_2 = "null";
          } else {
            stackIn_19_2 = "{...}";
          }
          stackIn_21_1 = ((StringBuilder) (Object) stackIn_18_1).append(stackIn_19_2).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_22_2 = "null";
          } else {
            stackIn_22_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_18_0), ((StringBuilder) (Object) stackIn_21_1).append(stackIn_22_2).append(')').toString());
        }
    }

    final static void resetAndStartCurrentLevel(int param0, boolean param1, boolean param2) {
        try {
          RuntimeException decompiledCaughtException = null;
          RuntimeException var3 = null;
          PuzzleTile[][] var4 = null;
          int var5 = 0;
          int var6 = 0;
          int var7 = 0;
          int var8 = 0;
          int var9 = 0;
          CampaignLevel var10 = null;
          int var5Lifetime1;
          var9 = CrazyCrystals.field_B;
          try {
            ContactSortAndLevelState.field_c = ScrollArrowButton.field_j;
            AccountNameAvailabilityValidator.field_k = ArchiveNetworkClient.field_l;
            if (param0 >= -80) {
              return;
            }
            TextLineMetrics.field_c = BallClearingBonus.field_j;
            LoginPanel.field_I = LoginMethodToken.field_g;
            if (param2) {
              DebouncedFieldValidator.field_a = null;
            } else {
              if (null != DebouncedFieldValidator.field_a &&
                DebouncedFieldValidator.field_a.field_l == null) {
                DebouncedFieldValidator.field_a = null;
              }
            }
            var10 = (CampaignLevel) (CampaignAndOfflineSupport.field_a.elementAt(PlayerExplosionAnimation.field_o));
            ArchiveIndex.field_q = 0;
            ProxyAuthenticationRequiredException.field_d = 0;
            MouseWheelInput.field_b = 0;
            var4 = var10.field_b;
            PlayerAndAccountResultSupport.field_a = new PlayerTileEntity[3];
            ModalDialogHost.field_B = 0;
            FirstCrystalTallyStep.field_h = 0;
            ScoreModifierCountStep.field_o = new Vector();
            IntrusiveDequeIterator.field_e = 0;
            SecondaryIntrusiveDeque.field_d = 0;
            for (var5 = 0; var5 < 3; var5++) {
              PlayerResultState.field_a[var5].resetLevelStatistics((byte) 118);
            }
            var5Lifetime1 = -3 + var4[0].length;
            var6 = -3 + var4.length;
            var7 = (var6 - 2) / 2 + 4;
            ServicePayloadRequest.field_f = var7;
            var8 = 4 + (var5Lifetime1 - 2) / 2;
            MostCrystalsBonus.field_i = var8;
            WidgetStateStyle.field_d = 0;
            LoadingScreenState.field_c = 0;
            BoundedRandomAccessFile.field_e = 0;
            ArchivedSpriteDecoder.field_c = new int[2];
            IntrusiveDequeIterator.field_d = CipherPacketBuffer.copyPuzzleTilesWithBorder(var8, false, var7, -93, var4);
            AccountNameAvailabilityValidator.updateBoardTileNeighbors(var8, -8383, var7, IntrusiveDequeIterator.field_d);
            if (null == SpiderRevealStep.field_q ||
              !SpiderRevealStep.field_q.equals(LevelMusicCatalog.field_b[var10.field_d])) {
              SecondCrystalTallyStep.setBoardMusicTrack(FloatingScoreLabel.field_j[var10.field_d], LevelMusicCatalog.field_b[var10.field_d], (byte) 80);
            }
            ResizableModalDialog.field_O = 0;
            ConfirmedEmailAvailabilityValidator.field_l = TileInspectionEntry.calculateBoardOverviewCamera(45, var8, var7);
            if (!param1) {
              ReflectionCheckAndCameraState.field_d = null;
              StartupProgressState.field_c = null;
              EmailLoginCredentials.field_i = ContactListEntry.computePlayerCameraTarget((byte) -126);
              if (EmailLoginCredentials.field_i == null) {
                EmailLoginCredentials.field_i = ConfirmedEmailAvailabilityValidator.field_l;
              }
            } else {
              ReflectionCheckAndCameraState.field_d = ConfirmedEmailAvailabilityValidator.field_l;
              EmailLoginCredentials.field_i = ConfirmedEmailAvailabilityValidator.field_l;
              StartupProgressState.field_c = ContactListEntry.computePlayerCameraTarget((byte) -125);
              if (null != StartupProgressState.field_c) {
                AchievementSubmission.field_j = -60;
                Spider.updateBoardCameraTransitionDuration(22075);
              } else {
                StartupProgressState.field_c = EmailLoginCredentials.field_i;
                AchievementSubmission.field_j = -60;
                Spider.updateBoardCameraTransitionDuration(22075);
              }
            }
            CipherPacketBuffer.field_k[2] = 0;
            CipherPacketBuffer.field_k[1] = 0;
            ServiceAcknowledgment.field_f = false;
            DelayedIncomingPacket.field_f = 0;
            ProxyAuthenticationRequiredException.field_c = 0;
            CipherPacketBuffer.field_k[0] = 32;
            return;
          } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var3 = decompiledCaughtException;
            throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) var3), "ll.A(" + param0 + ',' + param1 + ',' + param2 + ')');
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    public static void clearStaticReferences(byte param0) {
        if (param0 > -84) {
          field_a = (String) null;
          field_a = null;
          return;
        }
        field_a = null;
    }

    static {
        field_a = "Press F12 for access to all levels";
    }
}
