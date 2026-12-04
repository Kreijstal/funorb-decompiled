/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ArchiveLoadTask {
    static java.math.BigInteger field_j;
    ResourceArchive field_h;
    int field_i;
    String field_c;
    String field_b;
    String field_f;
    static RgbSprite[] field_g;
    static PcmSample field_a;
    static QuickChatParameterType field_e;
    static PuzzleTile[] field_d;

    final static void snapshotPointerInputForFrame(byte param0) {
        int var2 = 0;
        Throwable decompiledCaughtException = null;
        Object var1 = null;
        var1 = IntrusiveDequeIterator.field_b;
        synchronized (var1) {
          AccountFlowAndDeathAnimationSupport.field_c = MenuOverlay.field_b;
          PasswordFieldRenderer.field_s = PasswordFieldRenderer.field_s + 1;
          ScoreModifierCountStep.field_i = PlayerTileEntity.field_C;
          IsaacRandom.field_h = OffsetSparkBurstOverlay.field_s;
          DualLinkNode.field_h = ArchiveRequest.field_m;
          ArchiveRequest.field_m = false;
          WallTile.field_v = AlphaWidgetContainer.field_y;
          LoadingScreenState.field_a = FloatingScoreLabel.field_g;
          ProfileDataRequest.field_h = ValidationStatusIcon.field_I;
          AlphaWidgetContainer.field_y = 0;
          var2 = 33 % ((-53 - param0) / 49);
        }
    }

    public static void clearArchiveTaskSharedReferences(int param0) {
        field_j = null;
        field_g = null;
        field_a = null;
        field_e = null;
        if (param0 == -26377) {
          field_d = null;
          return;
        }
        ArchiveLoadTask.snapshotPointerInputForFrame((byte) -120);
        field_d = null;
    }

    private ArchiveLoadTask() throws Throwable {
        throw new Error();
    }

    static {
        field_j = new java.math.BigInteger("6757747274818513864204534133465045479284128469717186816691454417744823753827902036844748836683348383638677747113757906301249837209713747402067689777172847");
        field_e = new QuickChatParameterType(4, 1, 1, 1);
    }
}
