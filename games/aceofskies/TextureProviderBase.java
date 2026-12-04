/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class TextureProviderBase {
    static String[] field_b;
    static int score;
    static volatile boolean field_c;

    protected TextureProviderBase() throws Throwable {
        throw new Error();
    }

    public static void clearStaticReferences(byte param0) {
        if (param0 < 4) {
          TextureProviderBase.clearStaticReferences((byte) -22);
          field_b = null;
          return;
        }
        field_b = null;
    }

    final static Sprite[] createPartialNineSliceSprites(byte param0, int param1, int param2, int param3, int param4) {
        Sprite[] var6 = new Sprite[9];
        Sprite[] var5 = var6;
        Sprite dupTemp$0 = GuestPlayConfirmationForm.createSolidSquareSprite(param4, param1, true);
        var6[6] = dupTemp$0;
        var5[3] = dupTemp$0;
        var5[2] = dupTemp$0;
        var5[1] = dupTemp$0;
        var5[0] = dupTemp$0;
        if (param0 >= -28) {
          TextureProviderBase.clearStaticReferences((byte) 107);
          Sprite dupTemp$1 = GuestPlayConfirmationForm.createSolidSquareSprite(param2, param1, true);
          var6[8] = dupTemp$1;
          var5[7] = dupTemp$1;
          var5[5] = dupTemp$1;
          if (param3 != 0) {
            var6[4] = GuestPlayConfirmationForm.createSolidSquareSprite(param3, 64, true);
            return var5;
          }
          return var5;
        }
        Sprite dupTemp$2 = GuestPlayConfirmationForm.createSolidSquareSprite(param2, param1, true);
        var6[8] = dupTemp$2;
        var5[7] = dupTemp$2;
        var5[5] = dupTemp$2;
        if (param3 == 0) {
          return var5;
        }
        var6[4] = GuestPlayConfirmationForm.createSolidSquareSprite(param3, 64, true);
        return var5;
    }

    static {
        score = 0;
        field_c = false;
    }
}
