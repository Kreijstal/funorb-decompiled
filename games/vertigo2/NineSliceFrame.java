/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class NineSliceFrame {
    private Sprite[] field_e;
    static String field_c;
    static ArgbSprite field_a;
    static UiPanel field_g;
    static AccountServiceResult field_f;
    static int field_d;
    static int field_b;

    public static void clearStaticReferences(int param0) {
        if (param0 >= -122) {
          return;
        }
        field_c = null;
        field_g = null;
        field_a = null;
        field_f = null;
    }

    final void drawFrame(int param0, int param1, int param2, int param3, int param4) {
        NineSliceRenderer.drawNineSliceFrame(param0, param2, (byte) 116, this.field_e, param3, param1);
        if (param4 > -55) {
          NineSliceFrame.sendEmptyClientRequest(-42, 20);
        }
    }

    NineSliceFrame(Sprite[] param0) {
        try {
          this.field_e = param0;
        } catch (RuntimeException runtimeException) {
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) runtimeException), "mp.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    final static boolean handleChatComposerCommandKey(int param0, int param1, int param2) {
        String var4 = null;
        String var4Lifetime1;
        String var4Lifetime2;
        String var4Lifetime1Lifetime1;
        if (param2 != 19297) {
          NineSliceFrame.sendEmptyClientRequest(-127, -8);
        }
        int var3 = null != MultiplayerRejectionOverlayState.field_d ? 1 : 0;
        if (DebouncedFieldValidator.field_f == 9) {
          if (!RasterBuffer.canOpenQuickChatOptions(1, DelegatingCanvas.field_a, QuickChatCategoryArchive.field_d, TickMarkSliderStyle.field_b, ProgressMessageDialog.field_lb)) {
            if (DebouncedFieldValidator.field_f == 10) {
              if (var3 != 0) {
                return false;
              }
              FaceNormal.resetChatToPublicChannel((byte) -10);
              return true;
            }
            if (DebouncedFieldValidator.field_f != 11) {
              return false;
            }
            if (!ArchiveIndex.field_m) {
              return false;
            }
            if (ModalDialog.field_E == 2 &&
              !TileTextureFilter.isOnlineFriendOrRoomPlayer((byte) -126, BirthDateValidationStatus.field_a, FullscreenFocusCanvas.field_b)) {
              return false;
            }
            if (ModalDialog.field_E != 2) {
              if (var3 != 0) {
                return false;
              }
              if (SpriteLookupAndChatRateLimit.tryAcquireChatSendSlot(-6390)) {
                var4 = (String) null;
                ChatPacketAndOverlaySupport.writeChatMessagePacket(ModalDialog.field_E, FullscreenFocusCanvas.field_b, -84, (String) null, param0, CanvasInputAndMusicPatchSupport.field_c);
                return true;
              }
              return true;
            }
            if (!SpriteLookupAndChatRateLimit.tryAcquireChatSendSlot(-6390)) {
              return true;
            }
            var4Lifetime2 = (String) null;
            ChatPacketAndOverlaySupport.writeChatMessagePacket(ModalDialog.field_E, FullscreenFocusCanvas.field_b, -84, (String) null, param0, CanvasInputAndMusicPatchSupport.field_c);
            return true;
          }
          if (TickMarkSliderStyle.field_b != 2) {
            if (var3 == 0) {
              return GuestPlayConfirmationForm.prepareQuickChatReply(ProgressMessageDialog.field_lb, QuickChatCategoryArchive.field_d, (byte) 83, TickMarkSliderStyle.field_b, DelegatingCanvas.field_a);
            }
            return false;
          }
          return GuestPlayConfirmationForm.prepareQuickChatReply(ProgressMessageDialog.field_lb, QuickChatCategoryArchive.field_d, (byte) 83, TickMarkSliderStyle.field_b, DelegatingCanvas.field_a);
        }
        if (DebouncedFieldValidator.field_f == 10) {
          if (var3 != 0) {
            return false;
          }
          FaceNormal.resetChatToPublicChannel((byte) -10);
          return true;
        }
        if (DebouncedFieldValidator.field_f == 11 &&
          ArchiveIndex.field_m) {
          if (ModalDialog.field_E == 2 &&
            !TileTextureFilter.isOnlineFriendOrRoomPlayer((byte) -126, BirthDateValidationStatus.field_a, FullscreenFocusCanvas.field_b)) {
            return false;
          }
          if (ModalDialog.field_E != 2) {
            if (var3 == 0) {
              if (SpriteLookupAndChatRateLimit.tryAcquireChatSendSlot(-6390)) {
                var4Lifetime1 = (String) null;
                ChatPacketAndOverlaySupport.writeChatMessagePacket(ModalDialog.field_E, FullscreenFocusCanvas.field_b, -84, (String) null, param0, CanvasInputAndMusicPatchSupport.field_c);
              }
              return true;
            }
            return false;
          }
          if (SpriteLookupAndChatRateLimit.tryAcquireChatSendSlot(-6390)) {
            var4Lifetime1Lifetime1 = (String) null;
            ChatPacketAndOverlaySupport.writeChatMessagePacket(ModalDialog.field_E, FullscreenFocusCanvas.field_b, -84, (String) null, param0, CanvasInputAndMusicPatchSupport.field_c);
          }
          return true;
        }
        return false;
    }

    final static void sendEmptyClientRequest(int param0, int param1) {
        BitPacketBuffer var2 = null;
        BitPacketBuffer var2Lifetime1;
        if (param1 > 17) {
          var2 = LobbyRoom.field_Wb;
          var2.writeCipheredByte(param0, 118);
          var2.writeByte(1, 112);
          var2.writeByte(0, 99);
          return;
        }
        NineSliceFrame.sendEmptyClientRequest(-79, -52);
        var2Lifetime1 = LobbyRoom.field_Wb;
        var2Lifetime1.writeCipheredByte(param0, 118);
        var2Lifetime1.writeByte(1, 112);
        var2Lifetime1.writeByte(0, 99);
    }

    static {
        field_c = "Cancel";
    }
}
