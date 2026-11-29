/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class IgnoreListState {
    static String field_c;
    static SecondaryNodeHashTable field_b;
    static boolean field_a;

    public static void clearStaticReferences(int param0) {
        field_b = null;
        if (param0 != -3) {
          return;
        }
        field_c = null;
    }

    final static void applyPackedClientPreferences(byte param0, int param1) {
        MenuAssetsAndLoginText.field_a = (59 & param1) >> 4;
        if (param0 <= 77) {
          field_c = (String) null;
          IntrusiveDequeIterator.field_c = param1 >> 2 & 3;
          if (!(2 >= MenuAssetsAndLoginText.field_a)) {
            MenuAssetsAndLoginText.field_a = 2;
          }
          AlphaWidgetContainer.field_E = param1 & 3;
          if (!(IntrusiveDequeIterator.field_c <= 2)) {
            IntrusiveDequeIterator.field_c = 2;
          }
          if (AlphaWidgetContainer.field_E > 2) {
            AlphaWidgetContainer.field_E = 2;
            return;
          }
          return;
        }
        IntrusiveDequeIterator.field_c = param1 >> 2 & 3;
        if (!(2 >= MenuAssetsAndLoginText.field_a)) {
          MenuAssetsAndLoginText.field_a = 2;
        }
        AlphaWidgetContainer.field_E = param1 & 3;
        if (!(IntrusiveDequeIterator.field_c <= 2)) {
          IntrusiveDequeIterator.field_c = 2;
        }
        if (AlphaWidgetContainer.field_E <= 2) {
          return;
        }
        AlphaWidgetContainer.field_E = 2;
    }

    static {
        field_c = "The account name you use to access RuneScape and other Jagex.com games";
    }
}
