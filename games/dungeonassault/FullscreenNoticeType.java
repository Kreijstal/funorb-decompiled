/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class FullscreenNoticeType {
    static int field_c;
    static int[] field_b;
    static String field_a;

    final static boolean rankingEntryPrecedes(int param0, boolean param1, int param2, int param3) {
        int var4;
        int var5;
        int var4Lifetime1;
        int var4Lifetime2;
        int var5Lifetime1;
        int var5Lifetime2;
        int var4Lifetime3;
        int var5Lifetime3;
        if (param1) {
          if (SavedRasterState.field_t[param2] < SavedRasterState.field_t[param3]) {
            return true;
          }
          if (SavedRasterState.field_t[param2] > SavedRasterState.field_t[param3]) {
            return false;
          }
          if (TextHotspotBounds.field_n[param2] < TextHotspotBounds.field_n[param3]) {
            return true;
          }
          if (TextHotspotBounds.field_n[param3] < TextHotspotBounds.field_n[param2]) {
            return false;
          }
          if (param0 == 2) {
            var4 = CrossfadingMidiPcmStream.field_w[param2] + DungeonMaskArtwork.field_d[param2] + IntrusiveNodeHashTable.field_m[param2];
            var5 = DungeonMaskArtwork.field_d[param3] - (-IntrusiveNodeHashTable.field_m[param3] - CrossfadingMidiPcmStream.field_w[param3]);
            if (var5 > var4) {
              return true;
            }
            if (var4 > var5) {
              return false;
            }
            return !(param2 >= param3);
          }
          FullscreenNoticeType.applyPackedSocialSettings((byte) -57, 96);
          var4Lifetime3 = CrossfadingMidiPcmStream.field_w[param2] + DungeonMaskArtwork.field_d[param2] + IntrusiveNodeHashTable.field_m[param2];
          var5Lifetime3 = DungeonMaskArtwork.field_d[param3] - (-IntrusiveNodeHashTable.field_m[param3] - CrossfadingMidiPcmStream.field_w[param3]);
          if (var5Lifetime3 > var4Lifetime3) {
            return true;
          }
          if (var4Lifetime3 > var5Lifetime3) {
            return false;
          }
          return !(param2 >= param3);
        }
        if (TextHotspotBounds.field_n[param2] < TextHotspotBounds.field_n[param3]) {
          return true;
        }
        if (TextHotspotBounds.field_n[param2] > TextHotspotBounds.field_n[param3]) {
          return false;
        }
        if (SavedRasterState.field_t[param2] < SavedRasterState.field_t[param3]) {
          return true;
        }
        if (SavedRasterState.field_t[param2] > SavedRasterState.field_t[param3]) {
          return false;
        }
        if (param0 == 2) {
          var4Lifetime1 = CrossfadingMidiPcmStream.field_w[param2] + DungeonMaskArtwork.field_d[param2] + IntrusiveNodeHashTable.field_m[param2];
          var5Lifetime1 = DungeonMaskArtwork.field_d[param3] - (-IntrusiveNodeHashTable.field_m[param3] - CrossfadingMidiPcmStream.field_w[param3]);
          if (var5Lifetime1 > var4Lifetime1) {
            return true;
          }
          if (var4Lifetime1 > var5Lifetime1) {
            return false;
          }
          return !(param2 >= param3);
        }
        FullscreenNoticeType.applyPackedSocialSettings((byte) -57, 96);
        var4Lifetime2 = CrossfadingMidiPcmStream.field_w[param2] + DungeonMaskArtwork.field_d[param2] + IntrusiveNodeHashTable.field_m[param2];
        var5Lifetime2 = DungeonMaskArtwork.field_d[param3] - (-IntrusiveNodeHashTable.field_m[param3] - CrossfadingMidiPcmStream.field_w[param3]);
        if (var5Lifetime2 > var4Lifetime2) {
          return true;
        }
        if (var4Lifetime2 > var5Lifetime2) {
          return false;
        }
        if (param2 >= param3) {
          return false;
        }
        return true;
    }

    public final String toString() {
        throw new IllegalStateException();
    }

    final static void applyPackedSocialSettings(byte param0, int param1) {
        UiWidget.field_k = (param1 & 54) >> 4;
        ClientSoundAndTextSupport.field_d = (12 & param1) >> 2;
        if (param0 >= -58) {
          field_a = (String) null;
        }
        if (2 < UiWidget.field_k) {
          UiWidget.field_k = 2;
        }
        GzipDecompressor.field_c = param1 & 3;
        if (2 < ClientSoundAndTextSupport.field_d) {
          ClientSoundAndTextSupport.field_d = 2;
        }
        if (2 < GzipDecompressor.field_c) {
          GzipDecompressor.field_c = 2;
        }
    }

    public static void resetStaticState(int param0) {
        field_a = null;
        field_b = null;
        if (param0 >= -79) {
          field_c = -80;
        }
    }

    static {
        field_c = 4;
        field_a = "EXIT";
    }
}
