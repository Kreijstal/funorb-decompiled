/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AchievementNotificationEntry extends IntrusiveNode {
    static String[] field_f;
    int field_h;
    static QuickChatParameterType field_e;
    static int[] field_g;

    final static void initializePuzzlePiecePools(int param0) {
        int var1_int = 0;
        PuzzlePiece var2 = null;
        int var3 = MonkeyPuzzle2.field_F ? 1 : 0;
        try {
          for (var1_int = param0; 1000 > var1_int; var1_int++) {
            var2 = new PuzzlePiece(-1, 0, var1_int);
            GameAssetsAndSpriteSupport.field_b.addFirst(-8212, var2);
            IntroAndAchievementSupport.field_a[var1_int] = var2;
            AccountFormTextValue.field_b.addFirst(param0 ^ -8212, new PuzzlePieceConnection((PuzzlePiece) null, (PuzzlePiece) null, 32.0f));
          }
          SecondaryNodeDequeIterator.field_b.bindAsRenderTarget();
          SoftwareRasterizer.fillCircle(SecondaryNodeDequeIterator.field_b.field_m >> 1, SecondaryNodeDequeIterator.field_b.field_n >> 1, (SecondaryNodeDequeIterator.field_b.field_m >> 1) - 1, 16711680);
          ClientRasterAndVectorSupport.field_a.setAsRasterTarget((byte) 115);
          MouseAndClearanceState.field_b = 0;
          IterableNodeHashTable.field_e = 0;
          GameMenuAndGuestPlaySupport.field_d = false;
          ArchiveShutdownAndResponseSupport.field_c = 0;
        } catch (RuntimeException runtimeException) {
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) runtimeException), "he.C(" + param0 + ')');
        }
    }

    AchievementNotificationEntry(int param0) {
        this.field_h = param0;
    }

    final static void resetDialogsForLoading(int param0) {
        if (param0 != 0) {
          field_f = (String[]) null;
          DomainValidationAndNoticeSupport.resetClientDialogState(true);
          return;
        }
        DomainValidationAndNoticeSupport.resetClientDialogState(true);
    }

    public static void clearDeclaredStaticReferences(int param0) {
        field_e = null;
        field_f = null;
        if (param0 != 4) {
          return;
        }
        field_g = null;
    }

    final static Sprite[] createBeveledNineSlice(byte param0, int param1, int param2, int param3, int param4) {
        Sprite dupTemp$0 = null;
        Sprite dupTemp$1 = null;
        Sprite[] var6 = null;
        Sprite[] var5 = null;
        Sprite[] var6Lifetime1;
        Sprite[] var5Lifetime1;
        if (param0 == 67) {
          var6 = new Sprite[9];
          var5 = var6;
          dupTemp$0 = ModelMesh.createSolidSquareSprite(param1, 74, param3);
          var6[6] = dupTemp$0;
          var5[3] = dupTemp$0;
          var5[2] = dupTemp$0;
          var5[1] = dupTemp$0;
          var5[0] = dupTemp$0;
          dupTemp$1 = ModelMesh.createSolidSquareSprite(param1, 74, param2);
          var6[8] = dupTemp$1;
          var5[7] = dupTemp$1;
          var5[5] = dupTemp$1;
          if (0 != param4) {
            var6[4] = ModelMesh.createSolidSquareSprite(64, 74, param4);
          }
          return var5;
        }
        AchievementNotificationEntry.resetDialogsForLoading(3);
        var6Lifetime1 = new Sprite[9];
        var5Lifetime1 = var6Lifetime1;
        Sprite dupTemp$2 = ModelMesh.createSolidSquareSprite(param1, 74, param3);
        var6Lifetime1[6] = dupTemp$2;
        var5Lifetime1[3] = dupTemp$2;
        var5Lifetime1[2] = dupTemp$2;
        var5Lifetime1[1] = dupTemp$2;
        var5Lifetime1[0] = dupTemp$2;
        Sprite dupTemp$3 = ModelMesh.createSolidSquareSprite(param1, 74, param2);
        var6Lifetime1[8] = dupTemp$3;
        var5Lifetime1[7] = dupTemp$3;
        var5Lifetime1[5] = dupTemp$3;
        if (0 != param4) {
          var6Lifetime1[4] = ModelMesh.createSolidSquareSprite(64, 74, param4);
        }
        return var5Lifetime1;
    }

    static {
        field_f = new String[]{"Waiting for text", "Warte auf Text", "En attente du texte", "Aguardando textos", "Op tekst wachten", "Esperando a texto"};
        field_e = new QuickChatParameterType(15, 0, 1, 0);
        field_g = new int[8192];
    }
}
