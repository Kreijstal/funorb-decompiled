/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class GameConnectionPhase {
    static Sprite field_d;
    static int field_a;
    static Sprite field_b;
    static int field_c;

    public final String toString() {
        throw new IllegalStateException();
    }

    final boolean canReadLoginReplyOrGamePackets(int param0) {
        boolean stackIn_8_0 = false;
        if (param0 != 2) {
          return true;
        }
        stackIn_8_0 = (this == LoginNoticeAndSpriteState.field_c) || (CompressedChatTextSupport.field_a == this) || (this == QuickChatPhraseArchive.field_b);
        return stackIn_8_0;
    }

    final static void playCollisionSound(int param0) {
        int var2 = 0;
        int var3 = MonkeyPuzzle2.field_F ? 1 : 0;
        int var1_int = 0;
        for (var2 = 0; var2 < SingleChildWidgetContainer.field_A; var2++) {
          if (null == SingleChildWidgetContainer.field_C[var2] ||
            SingleChildWidgetContainer.field_C[var2].isSamplePositionOutOfRange()) {
            var1_int = 1;
            break;
          }
        }
        if (var1_int == 0) {
          return;
        }
        try {
          SingleChildWidgetContainer.field_C[var2] = PcmSampleStream.createForPlaybackRate(AchievementNoticeAndErrorSupport.field_h[2], param0, 96);
          FieldValidationState.queueSoundSamplePlayback((byte) 38, SingleChildWidgetContainer.field_C[var2]);
        } catch (RuntimeException runtimeException) {
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) runtimeException), "ib.B(" + param0 + ')');
        }
    }

    public static void clearStaticReferences(int param0) {
        field_b = null;
        field_d = null;
        int var1 = 1 % ((-67 - param0) / 49);
    }

    static {
    }
}
