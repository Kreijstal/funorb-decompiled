/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class FullscreenNoticeType {
    static String field_c;
    static String field_b;
    static String field_d;
    static String field_e;
    static String field_f;
    static String[] field_a;

    final static void initializeLobbyChatResources(ResourceArchive param0, boolean param1, ResourceArchive param2, byte param3) {
        try {
          CachedArchiveSource.initializeChatWidgets(ContextMenuOverlayState.field_b, LobbyPlayerRow.field_Tb, LobbyFrameAndArchiveSupport.field_c, ContentTransitionDialog.field_eb, Bzip2State.field_o, EditableTextField.field_P, ChessMatchState.field_o, GameConnectionStage.field_d, param1, false, MarkerSliderRenderer.field_k, MatchPointerControl.field_a);
          StrongCacheEntry.field_z = HighscorePlayerEntry.loadSpriteFramesByName(param2, "chatfilter", 2993, "lobby");
          BitPacketBuffer.field_x[2] = GuestPlayConfirmationForm.field_K;
          BitPacketBuffer.field_x[1] = ViewportSizingController.field_g;
          if (param3 <= 70) {
            ResourceArchive var5 = (ResourceArchive) null;
            FullscreenNoticeType.initializeLobbyChatResources((ResourceArchive) null, false, (ResourceArchive) null, (byte) 17);
          }
          BitPacketBuffer.field_x[0] = ModalDialogHost.field_Q;
          LoginCredentials.initializeQuickChatResources(WeightedLruCache.field_k, param0, 1513239);
        } catch (RuntimeException runtimeException) {
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) runtimeException), "ij.C(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ',' + param3 + ')');
        }
    }

    public static void clearFullscreenNoticeReferences(int param0) {
        field_d = null;
        field_b = null;
        field_f = null;
        if (param0 == 255) {
          field_a = null;
          field_c = null;
          field_e = null;
          return;
        }
        FullscreenNoticeType.startLoginWithPendingAccountDetails(28);
        field_a = null;
        field_c = null;
        field_e = null;
    }

    final static void startLoginWithPendingAccountDetails(int param0) {
        LoginProgressAndTextSupport.showLoginProgressForCredentials(true, MatchingFieldValidator.field_o, -5136, NumericDateInputWidget.field_Q);
        if (param0 > -127) {
          field_d = (String) null;
          StartupProgressSupport.field_e = true;
          return;
        }
        StartupProgressSupport.field_e = true;
    }

    final static MusicPatch loadMusicPatch(int param0, int param1, ResourceArchive param2) {
        byte[] var3 = null;
        RuntimeException var3_ref = null;
        byte[] var4 = null;
        MusicPatch stackIn_2_0 = null;
        Object stackIn_5_0 = null;
        MusicPatch stackIn_7_0 = null;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 >= -23) {
            stackIn_2_0 = (MusicPatch) null;
            return stackIn_2_0;
          }
          var4 = param2.getFlatFile((byte) -74, param1);
          var3 = var4;
          if (var4 != null) {
            stackIn_7_0 = new MusicPatch(var4);
            return stackIn_7_0;
          }
          stackIn_5_0 = null;
          return (MusicPatch) (stackIn_5_0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_10_0 = var3_ref;
          stackIn_10_1 = new StringBuilder().append("ij.B(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(')').toString());
        }
    }

    public final String toString() {
        throw new IllegalStateException();
    }

    static {
        field_b = "The '<%0>' setting needs to be changed.";
        field_f = "Black's move";
        field_e = "Public";
        field_a = new String[]{"Jan", "Feb", "Mar", "Apr", "May", "Jun", "Jul", "Aug", "Sep", "Oct", "Nov", "Dec"};
        field_d = "Instructions";
    }
}
