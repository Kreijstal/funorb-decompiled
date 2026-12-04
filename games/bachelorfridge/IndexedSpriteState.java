/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class IndexedSpriteState {
    int field_b;
    int field_c;
    int field_e;
    int field_d;
    int field_f;
    int field_a;
    private static String field_z;

    abstract void draw(int param0, int param1);

    abstract void drawWithOpacity(int param0, int param1, int param2);

    final static void a(int param0) {
        if (null != lr.field_k) {
          return;
        }
        lr.field_k = new String[35];
        lr.field_k[23] = SuperSpeedAnimation.field_x;
        lr.field_k[2] = QuickChatPhraseArchive.field_i;
        lr.field_k[21] = BananarangSpecial.field_t;
        lr.field_k[5] = ll.field_l;
        lr.field_k[6] = GasCloudEvent.field_t;
        lr.field_k[param0] = BagpipeSpecial.field_q;
        lr.field_k[18] = ResetSpecial.field_q;
        lr.field_k[26] = si.field_c;
        lr.field_k[8] = null;
        lr.field_k[17] = WidgetTheme.field_q;
        lr.field_k[33] = BitPacketBuffer.field_i;
        lr.field_k[34] = ShapeRasterState.field_a;
        AlphaWidgetContainer.field_G = new String[]{HazmatAnimation.field_w, SetTileTerrainEffect.field_i, ArchiveNetworkClient.field_g, mg.field_p};
        lr.field_k[11] = EffectBatchAnimation.field_m;
        lr.field_k[19] = WidgetWrapper.field_y;
        lr.field_k[13] = ArmPetAttackEffect.field_i;
        lr.field_k[24] = CreaturePartAnimationPose.field_c;
        lr.field_k[22] = InvertOperator.field_k;
        lr.field_k[1] = BoundedRandomAccessFile.field_a;
        lr.field_k[7] = nha.field_b;
        lr.field_k[9] = WeightedCacheEntry.field_o;
        lr.field_k[4] = WelcomeTutorialLesson.field_l;
        lr.field_k[20] = HomingMissileSpecial.field_q;
        lr.field_k[0] = dj.field_a;
    }

    static {
        field_z = "th.S(";
    }
}
