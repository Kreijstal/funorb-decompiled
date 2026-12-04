/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class ArchiveProvider {
    static DomainValidationStatus field_a;
    static boolean field_b;
    static UiPanel field_d;
    static String field_c;

    abstract int getGroupRequestProgressPercent(int param0, int param1);

    final static boolean isAsciiDigit(boolean param0, char param1) {
        if (param0) {
          return true;
        }
        if (param1 < 48) {
          return false;
        }
        if (57 < param1) {
          return false;
        }
        return true;
    }

    abstract byte[] takeGroupData(boolean param0, int param1);

    final static int getChatChannelVisibility(int param0, int param1) {
        int var2 = 0;
        if (param1 == param0) {
          var2 = TileTextureFilter.field_B;
        }
        if (param1 == 1) {
          var2 = ConfirmedEmailAvailabilityValidator.field_p;
        }
        if (param1 == 2) {
          var2 = SpriteLookupAndChatRateLimit.field_b;
        }
        return var2;
    }

    public static void resetStaticState(int param0) {
        field_a = null;
        if (param0 != 0) {
          field_b = true;
          field_c = null;
          field_d = null;
          return;
        }
        field_c = null;
        field_d = null;
    }

    abstract ArchiveIndex loadIndex(boolean param0);

    static {
        field_a = new DomainValidationStatus();
        field_c = "CRC mismatch - unable to get a valid download. Please check any firewall/antivirus/filtering software.";
    }
}
