/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class ArchiveRequest extends DualLinkNode {
    boolean field_u;
    static String field_t;
    static int[] field_r;
    volatile boolean field_s;
    boolean field_q;

    final static void drawTiledHorizontalSpriteStrip(int param0, int param1, int param2, int param3, int param4, RgbSprite[] param5) {
        RuntimeException stackIn_13_0 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var6_int = 0;
        RuntimeException var6 = null;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        String var12 = null;
        var11 = Chess.field_G;
        try {
          if (param5 != null &&
            param1 > 0) {
            var6_int = param5[0].field_v;
            var7 = param5[2].field_v;
            if (param4 >= -82) {
              var12 = (String) null;
              ArchiveRequest.removeFriendByName(13, -74, (String) null);
            }
            var8 = param5[1].field_v;
            param5[0].drawTintedGray(param2, param3, param0);
            param5[2].drawTintedGray(param1 + (param2 - var7), param3, param0);
            SoftwareRasterizer.saveClip(IntrusiveNode.field_d);
            SoftwareRasterizer.intersectClip(param2 + var6_int, param3, -var7 + (param1 + param2), param3 + param5[1].field_u);
            var9 = param2 + var6_int;
            var10 = -var7 + (param1 + param2);
            for (param2 = var9; var10 > param2; param2 = param2 + var8) {
              param5[1].drawTintedGray(param2, param3, param0);
            }
            SoftwareRasterizer.restoreClip(IntrusiveNode.field_d);
            return;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_13_0 = var6;
          stackIn_13_1 = new StringBuilder().append("ab.F(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',');
          if (param5 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_13_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(')').toString());
        }
    }

    abstract int getProgressPercent(int param0);

    public static void clearStaticReferences(int param0) {
        field_r = null;
        int var1 = -110 / ((param0 + 27) / 41);
        field_t = null;
    }

    abstract byte[] getData(boolean param0);

    final static String removeFriendByName(int param0, int param1, String param2) {
        String stackIn_3_0 = null;
        String stackIn_6_0 = null;
        String stackIn_11_0 = null;
        Object stackIn_16_0 = null;
        RuntimeException stackIn_19_0 = null;
        StringBuilder stackIn_19_1 = null;
        String stackIn_20_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3 = null;
        int var5 = 0;
        int var6 = 0;
        ContactListRow var7 = null;
        ContactListRow var8 = null;
        BitPacketBuffer var9 = null;
        CharSequence var10 = null;
        var6 = Chess.field_G;
        try {
          var10 = (CharSequence) ((Object) param2);
          if (!AccountRequestState.isValidAccountName(var10, 21257)) {
            stackIn_3_0 = IntrusiveDequeIterator.field_a;
            return stackIn_3_0;
          }
          if (LobbyChatMessage.field_g != 2) {
            stackIn_6_0 = NodeHashTableIterator.field_b;
            return stackIn_6_0;
          }
          var8 = ProxySocketConnector.findFriendByName(-1, param2);
          if (param1 != 21250) {
            ArchiveRequest.initializeChessMenuLabels(3);
          }
          if (var8 == null) {
            stackIn_11_0 = MatchingFieldValidator.substituteIndexedPlaceholders(QuickChatCategoryCache.field_f, new String[]{param2}, (byte) -114);
            return stackIn_11_0;
          }
          ContactRosterAndTextSupport.field_e.beginBackwardFrom(var8, (byte) 123);
          while (true) {
            var7 = (ContactListRow) (ContactRosterAndTextSupport.field_e.nextBackward((byte) -110));
            if (var7 != null) {
              var7.field_Ib = var7.field_Ib - 1;
              continue;
            }
            break;
          }
          var8.unlink(-2193);
          var8.unlinkSecondary(-1);
          HorizontalSpriteSlider.field_w = HorizontalSpriteSlider.field_w - 1;
          var9 = EditableTextField.field_U;
          var9.writeCipheredByte(param0, -104);
          var9.position = var9.position + 1;
          var5 = var9.position;
          var9.writeByte(1, (byte) 66);
          var9.writeString(param1 - 21360, param2);
          var9.backpatchByteLength(var9.position - var5, -1);
          stackIn_16_0 = null;
          return (String) (stackIn_16_0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_19_0 = var3;
          stackIn_19_1 = new StringBuilder().append("ab.I(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_20_2 = "null";
          } else {
            stackIn_20_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_19_0), ((StringBuilder) (Object) stackIn_19_1).append(stackIn_20_2).append(')').toString());
        }
    }

    final static void clearContactRosters(byte param0) {
        DualLinkNode var1 = null;
        RuntimeException var1_ref = null;
        int var2 = 0;
        RuntimeException decompiledCaughtException = null;
        DualLinkNode var1Lifetime1;
        var2 = Chess.field_G;
        try {
          ByteStorage.field_a = null;
          TextFieldFrameRenderer.field_v = 0;
          HorizontalSpriteSlider.field_w = 0;
          ContactRosterAndTextSupport.field_e.clear(-31023);
          AudioAndLogoMaterialSupport.field_e.clear(-31023);
          var1 = DateInputWidget.field_M.first(false);
          while (var1 != null) {
            var1.unlinkSecondary(-1);
            var1 = DateInputWidget.field_M.next(0);
          }
          var1Lifetime1 = LobbyPlayerRow.field_Ib.first(false);
          while (var1Lifetime1 != null) {
            var1Lifetime1.unlinkSecondary(-1);
            var1Lifetime1 = LobbyPlayerRow.field_Ib.next(0);
          }
          LobbyChatMessage.field_g = 0;
          if (param0 < -40) {
            return;
          }
          field_t = (String) null;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1_ref = decompiledCaughtException;
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) var1_ref), "ab.G(" + param0 + ')');
        }
    }

    final static void initializeChessMenuLabels(int param0) {
        ModalDialogHost.field_R = new String[38];
        ModalDialogHost.field_R[16] = SecondaryNodeDeque.field_a;
        ModalDialogHost.field_R[17] = ChessScreenController.field_a;
        ModalDialogHost.field_R[7] = BirthDateChatEnableForm.field_L;
        ModalDialogHost.field_R[27] = PasswordLoginCredentials.field_g;
        ModalDialogHost.field_R[15] = LobbySessionSupport.field_b;
        ModalDialogHost.field_R[20] = AccountAndArchiveBootstrapSupport.field_c;
        ModalDialogHost.field_R[28] = RichTextWidget.field_Z;
        ModalDialogHost.field_R[6] = BirthDateChatEnableForm.field_L;
        ModalDialogHost.field_R[34] = LobbyRosterAndInterfaceSupport.field_e;
        ModalDialogHost.field_R[33] = ChessScreenAndThemeSupport.field_a;
        ModalDialogHost.field_R[13] = ChatAndFontSupport.field_b;
        ModalDialogHost.field_R[21] = PasswordLoginCredentials.field_g;
        ModalDialogHost.field_R[30] = DequeWidgetContainer.field_H;
        ModalDialogHost.field_R[32] = ArchiveSourceManager.field_k;
        ModalDialogHost.field_R[3] = TextFieldValidator.field_g;
        ModalDialogHost.field_R[18] = LobbyContextMenuController.field_h;
        ModalDialogHost.field_R[29] = LoginPanel.field_P;
        ModalDialogHost.field_R[22] = RichTextWidget.field_Z;
        ModalDialogHost.field_R[8] = DefaultWidgetThemeSupport.field_f;
        ModalDialogHost.field_R[24] = DequeWidgetContainer.field_H;
        ModalDialogHost.field_R[14] = HighscorePlayerEntry.field_c;
        ModalDialogHost.field_R[0] = ChessMenuAndNotationSupport.field_e;
        ModalDialogHost.field_R[11] = IntrusiveNodeHashTable.field_f;
        ModalDialogHost.field_R[23] = LoginPanel.field_P;
        ModalDialogHost.field_R[31] = LobbyActionPackets.field_b;
        ModalDialogHost.field_R[19] = ArchiveErrorAndLobbyText.field_a;
        ModalDialogHost.field_R[26] = ChessSceneryCatalog.field_c;
        ModalDialogHost.field_R[37] = LobbyPlayerRow.field_Zb;
        ModalDialogHost.field_R[2] = DiskArchiveRequest.field_y;
        ModalDialogHost.field_R[9] = PasswordValidationSupport.field_a;
        ModalDialogHost.field_R[param0] = FullscreenNoticeType.field_d;
        ModalDialogHost.field_R[10] = LobbyActionAndArchiveSupport.field_d;
        ModalDialogHost.field_R[5] = KeyboardInputHandler.field_c;
        ModalDialogHost.field_R[25] = ChessAchievementSubmission.field_p;
        ModalDialogHost.field_R[1] = LobbySessionSupport.field_a;
        PasswordLoginCredentials.field_d = new RoundedTextButton(0, 0, 120, 24, ModalDialogHost.field_R[9]);
        IntHashTable.field_b = new RoundedTextButton(0, 0, 120, 24, AchievementNotification.field_l);
    }

    ArchiveRequest() {
        this.field_s = true;
    }

    static {
        field_r = new int[8192];
        field_t = "This password contains your Player Name, and would be easy to guess";
    }
}
