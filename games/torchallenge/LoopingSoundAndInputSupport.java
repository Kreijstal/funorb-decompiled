/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LoopingSoundAndInputSupport {
    static String field_g;
    static LoginMethodPreference field_e;
    static String field_f;
    static int field_a;
    static int field_c;
    static int field_h;
    static int field_d;
    static int field_b;

    public static void clearStaticReferences(byte param0) {
        if (param0 <= -42) {
          field_f = null;
          field_g = null;
          field_e = null;
          return;
        }
        field_g = (String) null;
        field_f = null;
        field_g = null;
        field_e = null;
    }

    final static void stopPositionalSoundLoop(int param0) {
        CheckboxWidget.field_Q = false;
        QuickChatPhrase.field_s = -1;
        if (param0 <= 120) {
          java.awt.Component var2 = (java.awt.Component) null;
          LoopingSoundAndInputSupport.detachKeyboardListeners((byte) -66, (java.awt.Component) null);
          if (null != NoticeTextAndSoundState.field_d) {
            WeightedLruCache.removeChildAudioStream((byte) 15, NoticeTextAndSoundState.field_d);
            BenefitsAndTileCollisionState.field_n = -1;
            NoticeTextAndSoundState.field_d = null;
            IntrusiveDequeCursor.field_g = -1;
            return;
          }
          BenefitsAndTileCollisionState.field_n = -1;
          NoticeTextAndSoundState.field_d = null;
          IntrusiveDequeCursor.field_g = -1;
          return;
        }
        if (null == NoticeTextAndSoundState.field_d) {
          BenefitsAndTileCollisionState.field_n = -1;
          NoticeTextAndSoundState.field_d = null;
          IntrusiveDequeCursor.field_g = -1;
          return;
        }
        WeightedLruCache.removeChildAudioStream((byte) 15, NoticeTextAndSoundState.field_d);
        BenefitsAndTileCollisionState.field_n = -1;
        NoticeTextAndSoundState.field_d = null;
        IntrusiveDequeCursor.field_g = -1;
    }

    final static void stopTimedSoundLoop(int param0) {
        if (null != MusicPatchPcmStream.field_p) {
          WeightedLruCache.removeChildAudioStream((byte) 15, MusicPatchPcmStream.field_p);
        }
        int var1 = 50 % ((param0 - 45) / 48);
        MusicPatchPcmStream.field_p = null;
        OverlayLayoutState.field_a = null;
    }

    final static void detachKeyboardListeners(byte param0, java.awt.Component param1) {
        try {
          param1.removeKeyListener(ClientClockAndInterfaceSupport.field_d);
          if (param0 != 69) {
            java.awt.Component var3 = (java.awt.Component) null;
            LoopingSoundAndInputSupport.detachKeyboardListeners((byte) 28, (java.awt.Component) null);
          }
          param1.removeFocusListener(ClientClockAndInterfaceSupport.field_d);
          RichTextWidget.field_Q = -1;
        } catch (RuntimeException runtimeException) {
          throw LocalizedClientText.wrapException((Throwable) ((Object) runtimeException), "sd.B(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_f = "Music: ";
        field_e = new LoginMethodPreference("email");
        field_d = 0;
        field_b = -1;
    }
}
