/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class SavedGameEntry {
    int field_f;
    static String[] field_d;
    String field_j;
    static byte[] field_i;
    private int field_l;
    int[] field_k;
    int field_b;
    private String field_g;
    int field_a;
    private boolean field_e;
    static String field_h;
    private long field_c;

    final int getRecentSessionCategory(int param0) {
        if (param0 != 0) {
          this.field_a = -18;
        }
        if (this.field_e) {
          return 2;
        }
        if (2 == this.field_f &&
          this.field_l > 0) {
          return 2;
        }
        if (~this.field_c == ~OpaqueRidgedNoiseVolume.field_v) {
          return 1;
        }
        if (TaggedUiOptionAndLogoState.field_a != 2) {
          return 0;
        }
        if (ScorchMark.isIgnoredPlayerName(param0 - 8759, this.field_g)) {
          return 1;
        }
        return 0;
    }

    public static void clearStaticReferences(byte param0) {
        field_i = null;
        int var1 = -86 % ((param0 - 49) / 51);
        field_h = null;
        field_d = null;
    }

    final static void blendHalfOpacityGradientSpan(byte param0, int param1, int param2, int[] param3, int param4, int param5, int param6, int param7, int param8, int param9) {
        String stackIn_9_2 = null;
        int var16 = AceOfSkies.obfuscationControl ? 1 : 0;
        try {
          if (param0 != 118) {
            field_d = (String[]) null;
          }
          while (true) {
            param6--;
            if (0 > param6) {
              return;
            }
            int[] var17 = param3;
            int[] var10 = var17;
            int var11 = param7;
            int var12 = param1;
            int var13 = param9;
            int var14 = param2;
            int var15 = (var17[var11] & 16711422) >> 1;
            var10[var11] = var15 + (CanvasListenerRegistration.bitwiseAnd(33423360, var12) >> 1) + ((CanvasListenerRegistration.bitwiseAnd(33423495, var13) >> 9) + CanvasListenerRegistration.bitwiseAnd(var14 >> 17, 255));
            param1 = param1 + param8;
            param9 = param9 + param5;
            param2 = param2 + param4;
            param7++;
          }
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var10_ref = decompiledCaughtException;
          RuntimeException stackIn_8_0 = var10_ref;
          StringBuilder stackIn_8_1 = new StringBuilder().append("s.A(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param4).append(',').append(param5).append(',').append(param6).append(',').append(param7).append(',').append(param8).append(',').append(param9).append(')').toString());
        }
    }

    final static void showLoginDialogWithCredentials(String param0, boolean param1, String param2) {
        try {
          GuestPlayConfirmationForm.showLoginDialogWithPrefilledFields(1, param1, param0, param2);
        } catch (RuntimeException runtimeException) {
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "s.B(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    SavedGameEntry(boolean param0) {
        this.field_c = NodeHashTableIterator.field_g;
        this.field_j = DisplayNameSelectionPanel.field_x;
        this.field_g = GuestPlayConfirmationForm.field_t;
        this.field_a = CrossfadingMidiPcmStream.field_t;
        this.field_f = QueuedArchivePayload.field_f;
        this.field_e = PointerAndTextureVariantState.field_b;
        this.field_l = QuickChatPhraseArchive.field_b;
        if (param0) {
          this.field_k = DirectByteStorage.field_e;
        } else {
          this.field_k = null;
        }
        this.field_b = GrowableIntArray.field_a;
    }

    static {
        field_d = new String[]{"explosion1", "explosion2", "explosion3", "big plane explosion", "ufo explosion_fall", "ufo explosion_impact"};
        field_i = new byte[520];
        field_h = "Resume Game";
    }
}
