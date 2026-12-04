/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class BattleStatisticsColumnLabels {
    static ParticleRandomAndLobbyLayoutState field_b;
    static int field_c;
    static String[] field_a;
    static int field_d;
    private static String field_z;

    public static void releaseStatics(int param0) {
        field_a = null;
        int var1 = 66 % ((param0 + 77) / 33);
        field_b = null;
    }

    static {
        field_z = "cp.A(";
        field_b = new ParticleRandomAndLobbyLayoutState();
        field_a = new String[]{"Name", "Kills", "Damage Done", "Healing Done", "Flies Taken", "Pit Pushes", "Status Changes"};
    }
}
