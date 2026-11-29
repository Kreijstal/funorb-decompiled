/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AccountRequestState {
    static boolean field_b;
    static String field_c;
    static int[] field_a;

    public final String toString() {
        throw new IllegalStateException();
    }

    final static IndexedSprite[] buildDecodedIndexedSprites(byte param0) {
        int var2 = 0;
        int var3 = Transmogrify.field_A ? 1 : 0;
        IndexedSprite[] var1 = new IndexedSprite[ArchiveProvider.field_b];
        for (var2 = 0; ArchiveProvider.field_b > var2; var2++) {
          var1[var2] = new IndexedSprite(NetworkArchiveRequest.field_y, FullscreenStatusDialog.field_U, BufferedSocket.field_j[var2], Bzip2State.field_a[var2], FullscreenAndSoundFactories.field_b[var2], DialogTransitionState.field_b[var2], Bzip2State.field_K[var2], EditableTextField.field_D);
        }
        if (param0 > 96) {
          MidiNoteMask.clearSpriteDecodeBuffers(121);
          return var1;
        }
        field_c = (String) null;
        MidiNoteMask.clearSpriteDecodeBuffers(121);
        return var1;
    }

    public static void clearStaticReferences(byte param0) {
        if (param0 != -74) {
          return;
        }
        field_a = null;
        field_c = null;
    }

    static {
        field_c = "Continue";
    }
}
