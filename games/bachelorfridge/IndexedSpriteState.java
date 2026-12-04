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

    final static void initializeLocalizedMenuLabels(int param0) {
        if (null != ArenaBoardLayout.field_k) {
          return;
        }
        ArenaBoardLayout.field_k = new String[35];
        ArenaBoardLayout.field_k[23] = SuperSpeedAnimation.field_x;
        ArenaBoardLayout.field_k[2] = QuickChatPhraseArchive.field_i;
        ArenaBoardLayout.field_k[21] = BananarangSpecial.field_t;
        ArenaBoardLayout.field_k[5] = InstructionsCaptionState.field_l;
        ArenaBoardLayout.field_k[6] = GasCloudEvent.field_t;
        ArenaBoardLayout.field_k[param0] = BagpipeSpecial.field_q;
        ArenaBoardLayout.field_k[18] = ResetSpecial.field_q;
        ArenaBoardLayout.field_k[26] = RatedGameAndNextLabels.field_c;
        ArenaBoardLayout.field_k[8] = null;
        ArenaBoardLayout.field_k[17] = WidgetTheme.field_q;
        ArenaBoardLayout.field_k[33] = BitPacketBuffer.field_i;
        ArenaBoardLayout.field_k[34] = ShapeRasterState.field_a;
        AlphaWidgetContainer.field_G = new String[]{HazmatAnimation.field_w, SetTileTerrainEffect.field_i, ArchiveNetworkClient.field_g, CreatureBounceAnimation.field_p};
        ArenaBoardLayout.field_k[11] = EffectBatchAnimation.field_m;
        ArenaBoardLayout.field_k[19] = WidgetWrapper.field_y;
        ArenaBoardLayout.field_k[13] = ArmPetAttackEffect.field_i;
        ArenaBoardLayout.field_k[24] = CreaturePartAnimationPose.field_c;
        ArenaBoardLayout.field_k[22] = InvertOperator.field_k;
        ArenaBoardLayout.field_k[1] = BoundedRandomAccessFile.field_a;
        ArenaBoardLayout.field_k[7] = MenuAndFriendRemovalState.field_b;
        ArenaBoardLayout.field_k[9] = WeightedCacheEntry.field_o;
        ArenaBoardLayout.field_k[4] = WelcomeTutorialLesson.field_l;
        ArenaBoardLayout.field_k[20] = HomingMissileSpecial.field_q;
        ArenaBoardLayout.field_k[0] = ActiveBattleScreenState.field_a;
    }

    static {
        field_z = "th.S(";
    }
}
