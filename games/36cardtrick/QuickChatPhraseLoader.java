/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class QuickChatPhraseLoader {
    static ArchiveSourceManager field_b;
    static String field_d;
    private ResourceArchive field_e;
    static String field_a;
    static String field_c;
    private ResourceArchive field_g;
    private WeightedObjectCache field_f;

    final static String getRequestedAccountNameText(int param0) {
        if (AchievementNotification.field_g == ResizableModalDialog.field_P) {
          return MenuSelectionState.field_c;
        }
        if (!NameSuggestionSupport.field_a.hasValidationResult(640)) {
          return NameSuggestionSupport.field_a.getRequestedName(640);
        }
        if (AchievementNotification.field_g == DirectByteArrayStore.field_d) {
          return NameSuggestionSupport.field_a.getRequestedName(640);
        }
        if (param0 == -7705) {
          return StripedProgressWidget.field_y;
        }
        QuickChatPhraseLoader.clearStaticReferences((byte) -105);
        return StripedProgressWidget.field_y;
    }

    public static void clearStaticReferences(byte param0) {
        field_d = null;
        field_c = null;
        field_b = null;
        field_a = null;
        if (param0 >= -69) {
          QuickChatPhraseLoader.clearStaticReferences((byte) 55);
        }
    }

    final QuickChatPhraseDefinition getPhraseDefinition(int param0, int param1) {
        byte[] var4 = null;
        QuickChatPhraseDefinition var3 = (QuickChatPhraseDefinition) (this.field_f.get((long)param0, -1));
        if (var3 != null) {
          return var3;
        }
        if (param1 >= ~param0) {
          var4 = this.field_e.getFile(param0 & 32767, (byte) -115, 1);
        } else {
          var4 = this.field_g.getFile(param0, (byte) -115, 1);
        }
        var3 = new QuickChatPhraseDefinition();
        if (var4 != null) {
          var3.decode((byte) 48, new PacketBuffer(var4));
        }
        if (param0 < 32768) {
          this.field_f.put(param1 ^ -32889, var3, (long)param0);
          return var3;
        }
        var3.markLinkedPhraseIdsGlobal((byte) -43);
        this.field_f.put(param1 ^ -32889, var3, (long)param0);
        return var3;
    }

    private QuickChatPhraseLoader() throws Throwable {
        throw new Error();
    }

    static {
        field_d = "Email: ";
        field_c = "Type your password again to make sure it's correct";
    }
}
