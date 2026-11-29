/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LoadingTextAndAchievementArtwork {
    static LoginCredentialType field_d;
    static int[] field_b;
    static Sprite[] field_c;
    static PendingRankingTableRequest field_a;
    static int field_e;

    public static void clearStaticReferences(int param0) {
        field_b = null;
        field_a = null;
        field_c = null;
        field_d = null;
        if (param0 != -3) {
          LoadingTextAndAchievementArtwork.formatAssetLoadingStatus(-90);
        }
    }

    final static String formatAssetLoadingStatus(int param0) {
        if (IntrusiveDeque.field_d < 2) {
          return AccountRequestState.field_c;
        }
        if (null != LastLoginAndArchiveState.field_b) {
          if (!LastLoginAndArchiveState.field_b.ensureIndexLoaded((byte) 125)) {
            return MeshVertexData.field_L;
          }
          return HuffmanDecoder.field_e;
        }
        if (!PlayfieldEntity.field_y.ensureIndexLoaded((byte) 110)) {
          return MenuSelectionInput.field_f;
        }
        if (!PlayfieldEntity.field_y.tryLoadGroupByName("commonui", -9883)) {
          return FullscreenNoticeType.field_a + " - " + PlayfieldEntity.field_y.getGroupLoadPercentByName("commonui", (byte) 98) + "%";
        }
        if (!Bzip2State.field_k.ensureIndexLoaded((byte) 106)) {
          return LoginCredentialType.field_g;
        }
        if (!Bzip2State.field_k.tryLoadGroupByName("commonui", -9883)) {
          return SliderWidget.field_D + " - " + Bzip2State.field_k.getGroupLoadPercentByName("commonui", (byte) 116) + "%";
        }
        if (!SpriteAlignmentAndEntityQueue.field_b.ensureIndexLoaded((byte) 105)) {
          return DelayedIncomingPacket.field_i;
        }
        if (param0 > -125) {
          LoadingTextAndAchievementArtwork.formatAssetLoadingStatus(69);
        }
        if (!SpriteAlignmentAndEntityQueue.field_b.tryLoadAllGroups(29741)) {
          return MouseWheelSource.field_b + " - " + SpriteAlignmentAndEntityQueue.field_b.getArchiveLoadPercent((byte) 116) + "%";
        }
        return IntrusiveDequeIterator.field_a;
    }

    static {
        field_d = new LoginCredentialType(3);
        field_b = new int[4];
    }
}
