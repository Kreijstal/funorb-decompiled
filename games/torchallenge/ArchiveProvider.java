/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class ArchiveProvider {
    static String field_f;
    static TooltipAndWidgetTheme field_e;
    static String[] field_d;
    static String field_c;
    static int[] field_b;
    static boolean field_a;
    private static String field_z;

    abstract byte[] takeGroupData(int param0, byte param1);

    public static void clearStaticReferences(int param0) {
        field_b = null;
        int var1 = -83 % ((param0 + 25) / 51);
        field_f = null;
        field_c = null;
        field_e = null;
        field_d = null;
    }

    final static String replaceLiteralText(String param0, String param1, int param2, String param3) {
        int var4 = 0;
        int var5 = 0;
        String stackIn_6_0 = null;
        var5 = TorChallenge.field_F ? 1 : 0;
        var4 = param0.indexOf(param3);
        if (param2 != 0) {
          field_d = (String[]) null;
        }
        while (true) {
          if (var4 == -1) {
            return param0;
          }
          param0 = param0.substring(0, var4) + param1 + param0.substring(var4 + param3.length());
          stackIn_6_0 = (String) (param0);
          if (var5 != 0) {
            return stackIn_6_0;
          }
          var4 = ((String) (Object) stackIn_6_0).indexOf(param3, var4 + param1.length());
        }
    }

    abstract ArchiveIndex loadIndex(int param0);

    abstract int getGroupRequestProgressPercent(int param0, int param1);

    static {
        field_z = "kl.J(";
        field_f = "Great wisdom can be found here.";
        field_c = "Click";
        field_d = new String[]{"Bonus crystal", "Health potion", "Extra life", "Help post"};
        field_b = new int[8192];
    }
}
