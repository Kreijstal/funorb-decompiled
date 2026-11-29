/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class InputValidationIssue {
    static String field_b;
    static int field_c;
    static SoundCache field_a;

    final static int[] buildRotationTransform(int param0, int param1, int param2) {
        int var3 = HuffmanDecoder.sampleFixedPointSine(4096, param0);
        int var4 = DualLinkNode.lookupFixedPointCosine(98, param0);
        int var5 = HuffmanDecoder.sampleFixedPointSine(4096, param2);
        if (param1 > -44) {
          field_a = (SoundCache) null;
        }
        int var6 = DualLinkNode.lookupFixedPointCosine(-120, param2);
        int var7 = (int)((long)var5 * (long)var3 >> 16);
        int var8 = (int)((long)var6 * (long)var3 >> 16);
        int var9 = (int)((long)var4 * (long)var5 >> 16);
        int var10 = (int)((long)var4 * (long)var6 >> 16);
        return new int[]{0, 0, 0, var6, 0, var5, var7, var4, -var8, -var9, var3, var10};
    }

    public static void clearStaticReferences(boolean param0) {
        field_b = null;
        if (!param0) {
          return;
        }
        field_a = null;
    }

    final static void resetTileBoardLayout(boolean param0, byte param1) {
        int stackIn_7_0 = 0;
        int stackIn_15_0 = 0;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        LetterTile var2 = null;
        RuntimeException var2_ref = null;
        int var3 = 0;
        int var4 = 0;
        int var2_intLifetime1;
        var3 = Transmogrify.field_A ? 1 : 0;
        try {
          LeaderboardRequest.field_i = 0;
          TintedButtonSprites.field_d = param0;
          stackIn_7_0 = (param0) ? 0 : -1;
          PendingAchievementSubmission.field_j = stackIn_7_0;
          if (DirectByteStorage.field_f == null) {
            ConnectionErrorAndDialogLayout.field_c = new int[][]{new int[]{34, 190, DialogTransitionState.carryoverRack.tiles.length * AccountRegistrationPanel.field_K.field_n + 34, AccountRegistrationPanel.field_K.field_m + 190}};
            GameScenarioRepository.field_a = new int[][]{new int[]{161, 247, 161 + MusicPatch.newRack.tiles.length * AccountRegistrationPanel.field_K.field_n, AccountRegistrationPanel.field_K.field_m + 247}};
            DirectByteStorage.field_f = new int[][]{new int[]{34, 114, AccountRegistrationPanel.field_K.field_n * SoundPlaybackNode.submissionRack.tiles.length + 34, AccountRegistrationPanel.field_K.field_m + 114}, ConnectionErrorAndDialogLayout.field_c[0], GameScenarioRepository.field_a[0]};
            OverlayTextAndLoginSupport.field_c = new int[][]{DirectByteStorage.field_f[0], ConnectionErrorAndDialogLayout.field_c[0]};
          }
          DialogTransitionState.carryoverRack.clear(true);
          MusicPatch.newRack.clear(true);
          SoundPlaybackNode.submissionRack.originX = 34;
          DialogTransitionState.carryoverRack.originX = 34;
          MusicPatch.newRack.originX = 161;
          if (param1 != -13) {
            field_b = (String) null;
          }
          SoundPlaybackNode.submissionRack.originY = 114;
          DialogTransitionState.carryoverRack.originY = 190;
          MusicPatch.newRack.originY = 247;
          EmailLoginCredentials.field_n = new LongKeyObjectTable(1024, 8, 8);
          stackIn_15_0 = (!param0) ? 1 : 6;
          Bzip2State.field_A = stackIn_15_0;
          if (ArchiveSourceManager.field_b) {
            DirectByteStorage.field_j = DirectByteStorage.field_j - 1;
            PasswordFieldPainter.field_t = PasswordFieldPainter.field_t - 1;
            ArchiveSourceManager.field_b = false;
          }
          GameSessionSummary.field_d = null;
          GameLoadRequest.field_j = 0;
          CrossfadingMidiPcmStream.field_u.clear(-1);
          StrongCacheEntry.field_u = 0;
          ModalDialogHost.field_C = 0;
          EmailFormatValidator.field_n = EmailFormatValidator.field_n + (TextLayoutAndTileSupport.totalScore << 6);
          TextLayoutAndTileSupport.totalScore = 0;
          if (null != MouseInputHandler.field_c) {
            DirectByteStorage.field_j = DirectByteStorage.field_j - MouseInputHandler.field_c.field_o;
          }
          MouseInputHandler.field_c = BufferedRandomAccessFile.field_l[PendingScoreSubmission.field_n];
          DirectByteStorage.field_j = DirectByteStorage.field_j + MouseInputHandler.field_c.field_o;
          if (TintedButtonSprites.field_d &&
            null != MouseInputHandler.field_c.field_b) {
            for (var2_int = 0; var2_int < MouseInputHandler.field_c.field_b.length(); var2_int++) {
              MusicPatch.newRack.tiles[var2_int] = NodeHashTableIterator.createLetterTile(MusicPatch.newRack, var2_int, MouseInputHandler.field_c, (byte) 42, MouseInputHandler.field_c.field_b.charAt(var2_int));
              MusicPatch.newRack.tiles[var2_int].doublesWordScore = false;
            }
          }
          if (TintedButtonSprites.field_d &&
            null != MouseInputHandler.field_c.field_n) {
            if (GameSessionSummary.field_p != null) {
              GameSessionSummary.field_p.recycleTile(1);
            }
            GameSessionSummary.field_p = NodeHashTableIterator.createLetterTile(SharedTextAndAccountResults.field_d, 1, MouseInputHandler.field_c, (byte) 36, MouseInputHandler.field_c.field_n.charAt(1));
            var2 = GameSessionSummary.field_p;
            GameSessionSummary.field_p.destinationX = 1000;
            GameSessionSummary.field_p.doublesWordScore = true;
            var2.x = 1000;
          }
          var4 = 0;
          var2_intLifetime1 = var4;
          while (IterableNodeHashTable.usedWords.length > var4) {
            IterableNodeHashTable.usedWords[var4].setLength(0);
            IterableNodeHashTable.wordScores[var4] = 0;
            var4++;
          }
          SoundPlaybackNode.submissionRack.clear(true);
          DialogTransitionState.field_d = 0;
          WordSubmissionController.field_a = 0;
          GameSubmissionSupport.field_b = 0;
          WhirlpoolAndFullscreenPrompt.submittedWordCount = 0;
          ResizableModalDialog.field_J = 0;
          ClientConnectionState.field_a = 1;
          UpdateHandshakeAndSpriteResources.field_e = 0;
          GamePacketSupport.field_a = 0;
          GameKeyHandler.field_c = 0;
          WordDictionary.field_e = false;
          DialogTransitionState.field_c = 0;
          PasswordValidator.field_m = 1500;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) var2_ref), "rc.C(" + param0 + ',' + param1 + ')');
        }
    }

    public final String toString() {
        throw new IllegalStateException();
    }

    static {
        field_b = "Retry";
    }
}
