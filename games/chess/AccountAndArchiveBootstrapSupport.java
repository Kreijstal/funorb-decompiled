/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

final class AccountAndArchiveBootstrapSupport {
    static RgbSprite[] field_b;
    static String field_a;
    static String field_c;
    static String field_d;

    final static void openAccountProgressDialog(byte param0) {
        AccountSessionState.resetAccountDialogState((byte) 33);
        if (param0 == -59) {
          SecondaryNodeHashTable.field_g = true;
          AudioVolumeAndLobbyText.field_d = true;
          LobbyOverlayState.field_e.closeAllDialogs(param0 ^ -59);
          MusicPatchNode.showAccountProgressDialog(-1845, AgeValidator.field_n, false);
          return;
        }
    }

    public static void clearAccountBootstrapResources(int param0) {
        if (param0 <= -96) {
          field_a = null;
          field_c = null;
          field_b = null;
          field_d = null;
          return;
        }
        byte[] var2 = (byte[]) null;
        AccountAndArchiveBootstrapSupport.createBitmapFontFromDecodedGlyphs(113, (byte[]) null);
        field_a = null;
        field_c = null;
        field_b = null;
        field_d = null;
    }

    final static ResourceArchive openCachedResourceArchive(int param0, int param1, boolean param2, int param3, boolean param4) {
        if (param3 != 935) {
          return (ResourceArchive) null;
        }
        return LobbyWidget.createCachedResourceArchive(param3 ^ -16417, param1, param0, param4, false, param2);
    }

    final static void finishDialogAnimations(int param0) {
        int var1 = 121 / ((param0 - 40) / 53);
        if (LobbyOverlayState.field_e != null) {
          LobbyOverlayState.field_e.snapAndPruneDialogs(10907);
        }
        if (null == FieldValidationResult.field_e) {
          MenuSelectionInput.resetTooltipState(-103);
          return;
        }
        FieldValidationResult.field_e.freezeNormalProgressAnimation(-30336);
        MenuSelectionInput.resetTooltipState(-103);
    }

    final static BinaryBitmapFont createBitmapFontFromDecodedGlyphs(int param0, byte[] param1) {
        BinaryBitmapFont var2 = null;
        RuntimeException var2_ref = null;
        Object stackIn_4_0 = null;
        BinaryBitmapFont stackIn_6_0 = null;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != -1) {
            AccountAndArchiveBootstrapSupport.openCachedResourceArchive(-117, -92, false, -84, false);
          }
          if (param1 == null) {
            stackIn_4_0 = null;
            return (BinaryBitmapFont) (stackIn_4_0);
          }
          var2 = new BinaryBitmapFont(param1, FrameAndChatAssets.field_a, FullscreenFocusCanvas.field_c, ArchiveNetworkClient.field_b, SpriteDecodeAndDisplaySupport.field_c, ChatAndSpriteState.field_d);
          ProgressDialog.clearDecodedSpriteWorkspace(4210752);
          stackIn_6_0 = var2;
          return stackIn_6_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          stackIn_9_0 = var2_ref;
          stackIn_9_1 = new StringBuilder().append("sh.E(").append(param0).append(',');
          if (param1 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(')').toString());
        }
    }

    final static boolean isLeapYear(int param0, int param1) {
        if (param1 < 0) {
          return (1 + param1) % 4 == 0 ? true : false;
        }
        if (1582 > param1) {
          return 0 == param1 % 4 ? true : false;
        }
        if (0 != param1 % 4) {
          return false;
        }
        if (param1 % 100 != 0) {
          return true;
        }
        if (param1 % 400 != 0) {
          return false;
        }
        if (param0 == 14222) {
          return true;
        }
        return true;
    }

    final static int pollArchiveNetworkConnection(int param0) {
        try {
          int stackIn_14_0 = 0;
          int stackIn_23_0 = 0;
          int stackIn_26_0 = 0;
          int stackIn_32_0 = 0;
          int stackIn_34_0 = 0;
          Throwable decompiledCaughtException = null;
          int var1_int = 0;
          IOException var1 = null;
          PacketBuffer var2 = null;
          if (4 <= IntHashTable.field_c.field_g) {
            if (IntHashTable.field_c.field_c == -1) {
              return 3;
            }
            if (-2 == IntHashTable.field_c.field_c) {
              return 4;
            }
            return 1;
          }
          try {
            if (TextFieldValidator.field_k == 0) {
              LoginCredentials.field_b = AccountRegistrationPanel.field_N.requestDirectSocket(GrowableIntArray.field_h, false, MenuSelectionInput.field_g);
              TextFieldValidator.field_k = TextFieldValidator.field_k + 1;
            }
            if (TextFieldValidator.field_k == 1) {
              if (LoginCredentials.field_b.status == 2) {
                stackIn_14_0 = LobbyFrameAndArchiveSupport.handleArchiveConnectionFailure(125, -1);
                return stackIn_14_0;
              }
              if (LoginCredentials.field_b.status == 1) {
                TextFieldValidator.field_k = TextFieldValidator.field_k + 1;
              }
            }
            if (TextFieldValidator.field_k == 2) {
              ClientOverlayAndReplySupport.field_a = new BufferedSocket((java.net.Socket) (LoginCredentials.field_b.result), AccountRegistrationPanel.field_N);
              var2 = new PacketBuffer(13);
              LobbyContextMenuController.writeLobbyConnectionHandshake(LobbyActionPackets.field_e, 11, ProgressReplyAndPointerSupport.field_n, WidgetThemeAndTooltipStyle.field_t, var2);
              var2.writeByte(15, (byte) 95);
              var2.writeInt(LobbyTableRow.field_oc, (byte) -81);
              ClientOverlayAndReplySupport.field_a.queueWrite(0, 13, (byte) -92, var2.data);
              TextFieldValidator.field_k = TextFieldValidator.field_k + 1;
              ContactListRow.field_Pb = 30000L + ClientClockAndDisplaySupport.correctedCurrentTimeMillis(2);
            }
            if (TextFieldValidator.field_k == 3) {
              if (ClientOverlayAndReplySupport.field_a.availableBytes(0) > 0) {
                var1_int = ClientOverlayAndReplySupport.field_a.readSingleByte((byte) -103);
                if (0 != var1_int) {
                  stackIn_26_0 = LobbyFrameAndArchiveSupport.handleArchiveConnectionFailure(118, var1_int);
                  return stackIn_26_0;
                }
                TextFieldValidator.field_k = TextFieldValidator.field_k + 1;
              } else {
                if (ClientClockAndDisplaySupport.correctedCurrentTimeMillis(2) > ContactListRow.field_Pb) {
                  stackIn_23_0 = LobbyFrameAndArchiveSupport.handleArchiveConnectionFailure(-92, -2);
                  return stackIn_23_0;
                }
              }
            }
            if (param0 != 32288) {
              AccountAndArchiveBootstrapSupport.finishDialogAnimations(24);
            }
            if (TextFieldValidator.field_k != 4) {
              stackIn_34_0 = -1;
              return stackIn_34_0;
            }
            IntHashTable.field_c.attachSocket((byte) 45, ClientOverlayAndReplySupport.field_a, LobbyActionAndArchiveSupport.field_b);
            ClientOverlayAndReplySupport.field_a = null;
            LoginCredentials.field_b = null;
            TextFieldValidator.field_k = 0;
            stackIn_32_0 = 0;
            return stackIn_32_0;
          } catch (java.io.IOException decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var1 = (IOException) (Object) decompiledCaughtException;
            return LobbyFrameAndArchiveSupport.handleArchiveConnectionFailure(-18, -3);
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final static void openDefaultQuickChatChannel(boolean param0) {
        ChatAndSpriteState.field_g = 0;
        if (param0) {
          return;
        }
        WhirlpoolHasher.openRootQuickChatMenu(true);
    }

    static {
        field_a = "Withdraw invitation to <%0> to join this game";
        field_c = "Pawn";
        field_d = "Names should contain a maximum of 12 characters";
    }
}
