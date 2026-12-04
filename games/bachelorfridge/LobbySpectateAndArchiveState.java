/*
 * Decompiled by CFR-JS 0.4.0.
 */
class LobbySpectateAndArchiveState extends LobbyListAndActionState {
    static BattleScreen field_j;
    static String field_k;

    LobbySpectateAndArchiveState() {
    }

    public static void releaseStatics(byte param0) {
        field_k = null;
        field_j = null;
        int var1 = -64 % ((param0 - 74) / 49);
    }

    final static void initializeArchiveServices(ResourceArchive param0, ResourceArchive param1, int param2, ResourceArchive param3, ResourceArchive param4) {
        StartupArchiveState.field_a = param1;
        if (param2 != -21201) {
          return;
        }
        try {
          GreenCreatureParticleBurst.field_i = param4;
          TileFlameAndSharedArtwork.field_b = param0;
          SpriteSampleOperator.field_l = param3;
          BattleSoundAndArtworkState.field_d = new SoundCache(SpriteSampleOperator.field_l, GreenCreatureParticleBurst.field_i);
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "pu.I(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + (param3 != null ? "{...}" : "null") + ',' + (param4 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_k = "Spectate";
    }
}
