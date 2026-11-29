/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MineRankDescriptions {
    static String[][] field_b;
    static EmailValidationError field_d;
    static boolean field_e;
    static String field_a;
    static String[][] field_c;
    private static String field_z;

    public static void clearStaticReferences(int param0) {
        field_b = (String[][]) null;
        if (param0 <= -115) {
          field_d = null;
          field_a = null;
          field_c = (String[][]) null;
          return;
        }
        field_a = (String) null;
        field_d = null;
        field_a = null;
        field_c = (String[][]) null;
    }

    static {
        field_z = "dh.A(";
        field_b = new String[][]{new String[]{"Oh dear, a whole lot of rock just landed on your head. The only thing that protected you was that hard hat you are wearing. You still need to dig yourself out, though.", "", "Press and hold <img=18> and either the <img=15>, <img=14> or <img=16> arrow to dig yourself out of this one."}};
        field_e = false;
        field_d = new EmailValidationError();
        field_c = new String[][]{new String[]{"is Worm Chow!", "is a Minor Miner", "is a Puddle Splasher", "the Meddling Miner", "the Macho Miner", "the Maestro Miner", "the Mega Miner", "the Magma Miner", "the Pit Lord", "of the 6M Crew (tm)"}, new String[]{"is Frozen Fodder!", "is an Insipid Explorer", "is a Chilly Caver", "the Determined Diver", "the Ice Breaker", "the Boreal Brave", "the Arctic Explorer", "is Iceman", "the Polar Prince", "H.R.H. King of the Snowmen"}};
        field_a = "Chilled to the Bone";
    }
}
