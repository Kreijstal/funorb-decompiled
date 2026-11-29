/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class PreviewAndSpriteDecodeState {
    static int[] field_e;
    static Sprite[] field_d;
    static boolean[] field_c;
    static boolean field_b;
    static int field_f;
    static long field_a;

    public static void clearStaticReferences(int param0) {
        field_c = null;
        field_d = null;
        field_e = null;
        int var1 = 35 % ((param0 - 46) / 56);
    }

    final static void clearCharacterPreviewSprites(int param0) {
        int var1_int = 0;
        RuntimeException var1 = null;
        int var2 = 0;
        RuntimeException decompiledCaughtException = null;
        var2 = TorChallenge.field_F ? 1 : 0;
        try {
          if (CommonInterfaceAssets.field_d != null) {
            for (var1_int = 0; CommonInterfaceAssets.field_d.length > var1_int; var1_int++) {
              CommonInterfaceAssets.field_d[var1_int] = null;
            }
          }
          if (param0 != 0) {
            PreviewAndSpriteDecodeState.getRegistrationAge(-60);
          }
          CommonInterfaceAssets.field_d = null;
          TowerAndMenuAssets.field_g = null;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var1), "vd.A(" + param0 + ')');
        }
    }

    final static int getRegistrationAge(int param0) {
        if (param0 != 0) {
          field_e = (int[]) null;
          return GameConnectionState.field_f;
        }
        return GameConnectionState.field_f;
    }

    static {
        field_e = new int[4];
        field_d = new Sprite[3];
        field_b = false;
        field_a = 0L;
    }
}
