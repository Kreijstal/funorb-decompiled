/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AudioChannelLevels {
    static int field_c;
    static BinaryBitmapFont field_e;
    static RgbSprite field_b;
    static int[] field_a;
    int[] field_d;

    final static void showGuestPlayConfirmation(byte param0) {
        if (param0 == -126) {
          ThemedButtonRenderer.field_s.replaceContent(new GuestPlayConfirmationForm(), (byte) 110);
          return;
        }
        AudioChannelLevels.initializeStandaloneLoginFlow((byte) -27);
        ThemedButtonRenderer.field_s.replaceContent(new GuestPlayConfirmationForm(), (byte) 110);
    }

    final static void initializeStandaloneLoginFlow(byte param0) {
        if (param0 != 67) {
          field_b = (RgbSprite) null;
          if (DirectByteStorage.field_k) {
            EmailFormatValidator.field_r = true;
            MidiPcmStream.openAccountLoginForm(true, -23960);
            RememberedLoginMethod.field_c = 0;
            return;
          }
          throw new IllegalStateException();
        }
        if (DirectByteStorage.field_k) {
          EmailFormatValidator.field_r = true;
          MidiPcmStream.openAccountLoginForm(true, -23960);
          RememberedLoginMethod.field_c = 0;
          return;
        }
        throw new IllegalStateException();
    }

    public static void clearStaticReferences(byte param0) {
        field_a = null;
        int var1 = -20 % ((-5 - param0) / 55);
        field_b = null;
        field_e = null;
    }

    public AudioChannelLevels() {
        this.field_d = new int[16];
    }

    static {
        field_c = 0;
        field_a = new int[1024];
    }
}
