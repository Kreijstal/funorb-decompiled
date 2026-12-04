/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ScoreTallyCountPhase extends AnimatedScoreTallyPhase {
    final int handleTallyBoardFull(int param0) {
        if (param0 != -1) {
          this.createPostTallyPhase(true);
          return 0;
        }
        return 0;
    }

    final static IndexedSprite takeFirstDecodedIndexedSprite(int param0) {
        IndexedSprite var1 = null;
        if (param0 <= -33) {
          var1 = new IndexedSprite(SecondaryIntrusiveDeque.field_c, CloneableTileOverlay.field_o, PlayerExplosionAnimation.field_k[0], MouseWheelInput.field_a[0], PlayerExplosionAnimation.field_l[0], SessionMenuAndScoreState.field_c[0], DecodedSpritePixels.field_c[0], BouncyBall.field_z);
          TextLinkRenderer.clearDecodedSpriteData(2188450);
          return var1;
        }
        return (IndexedSprite) null;
    }

    final ResultScenePhase createPostTallyPhase(boolean param0) {
        if (!param0) {
          return (ResultScenePhase) ((Object) new DelayedGamePhase(60, new ScoreTransferStep()));
        }
        this.createPostTallyPhase(true);
        return (ResultScenePhase) ((Object) new DelayedGamePhase(60, new ScoreTransferStep()));
    }

    ScoreTallyCountPhase() {
        super(new SecondCrystalCountStep());
    }

    static {
    }
}
