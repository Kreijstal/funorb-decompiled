/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class Base37TextSupport {
    static IndexedSprite[][] field_e;
    static String field_f;
    static String field_d;
    static int field_b;
    static int field_a;
    static int field_c;

    public static void clearStaticReferences(int param0) {
        field_e = (IndexedSprite[][]) null;
        field_d = null;
        field_f = null;
        int var1 = 71 % ((param0 - 4) / 55);
    }

    final static String decodeBase37DisplayName(long param0, byte param1) {
        int var4 = 0;
        long var5 = 0L;
        StringBuilder var7 = null;
        long var8 = 0L;
        int var10 = 0;
        int var11 = 0;
        StringBuilder discarded$0 = null;
        int var12 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        if (param0 <= 0L) {
          return null;
        }
        if (6582952005840035281L <= param0) {
          return null;
        }
        if (param0 % 37L != 0L) {
          int var3 = -106 / ((param1 - 32) / 62);
          var4 = 0;
          var5 = param0;
          while (var5 != 0L) {
            var5 = var5 / 37L;
            var4++;
          }
          var7 = new StringBuilder(var4);
          while (param0 != 0L) {
            var8 = param0;
            param0 = param0 / 37L;
            var10 = ModalDialog.field_K[(int)(-(param0 * 37L) + var8)];
            if (var10 == 95) {
              var11 = var7.length() - 1;
              var10 = 160;
              var7.setCharAt(var11, Character.toUpperCase(var7.charAt(var11)));
            }
            discarded$0 = var7.append((char) var10);
          }
          var7.reverse();
          var7.setCharAt(0, Character.toUpperCase(var7.charAt(0)));
          return var7.toString();
        }
        return null;
    }

    static {
        field_e = new IndexedSprite[2][];
        field_c = 67;
        field_f = "Error connecting to server. Please try using a different server.";
        field_d = "Please check if address is correct";
        field_b = 0;
    }
}
