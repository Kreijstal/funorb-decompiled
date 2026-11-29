/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class PasswordHintAndPopupResources {
    static String field_c;
    static Sprite field_a;
    static String field_b;

    final static void initializeMainMenuActionLayouts(int param0) {
        int var2 = 0;
        int var2Lifetime1;
        ArchiveIndex.field_e = PowerupDescriptionsAndTypes.field_b.stringWidth(LoginMethodCookie.field_c[12]);
        int var1 = PowerupDescriptionsAndTypes.field_b.stringWidth(LoginMethodCookie.field_c[13]);
        if (var1 > ArchiveIndex.field_e) {
          ArchiveIndex.field_e = var1;
          LabeledWidgetContainer.configureMenuEntriesAndBounds(0, new int[]{0, 3, 19, 12, 13, 4, 20, 2, 14, 11}, true);
          LabeledWidgetContainer.configureMenuEntriesAndBounds(1, new int[]{1, 12, 13, 20, 3, 7}, true);
          LabeledWidgetContainer.configureMenuEntriesAndBounds(2, new int[]{15, 5}, true);
          LabeledWidgetContainer.configureMenuEntriesAndBounds(3, new int[]{17, 6, 18}, true);
          LabeledWidgetContainer.configureMenuEntriesAndBounds(4, new int[]{15, 5}, true);
          LabeledWidgetContainer.configureMenuEntriesAndBounds(5, new int[]{2, 6}, true);
          LabeledWidgetContainer.configureMenuEntriesAndBounds(6, new int[]{15, 16}, true);
          LabeledWidgetContainer.configureMenuEntriesAndBounds(7, new int[]{21, 5}, true);
          var2 = PowerupDescriptionsAndTypes.field_b.field_q + PowerupDescriptionsAndTypes.field_b.field_r + 4;
          if (param0 == -5695) {
            TooltipAndIndexedSpriteSupport.field_a[6] = PowerupDescriptionsAndTypes.field_b.field_q + (PowerupDescriptionsAndTypes.field_b.field_p + 200) + var2;
            HuffmanDecoder.field_c[6] = var2 * 2 + 24;
            return;
          }
          return;
        }
        LabeledWidgetContainer.configureMenuEntriesAndBounds(0, new int[]{0, 3, 19, 12, 13, 4, 20, 2, 14, 11}, true);
        LabeledWidgetContainer.configureMenuEntriesAndBounds(1, new int[]{1, 12, 13, 20, 3, 7}, true);
        LabeledWidgetContainer.configureMenuEntriesAndBounds(2, new int[]{15, 5}, true);
        LabeledWidgetContainer.configureMenuEntriesAndBounds(3, new int[]{17, 6, 18}, true);
        LabeledWidgetContainer.configureMenuEntriesAndBounds(4, new int[]{15, 5}, true);
        LabeledWidgetContainer.configureMenuEntriesAndBounds(5, new int[]{2, 6}, true);
        LabeledWidgetContainer.configureMenuEntriesAndBounds(6, new int[]{15, 16}, true);
        LabeledWidgetContainer.configureMenuEntriesAndBounds(7, new int[]{21, 5}, true);
        var2Lifetime1 = PowerupDescriptionsAndTypes.field_b.field_q + PowerupDescriptionsAndTypes.field_b.field_r + 4;
        if (param0 == -5695) {
          TooltipAndIndexedSpriteSupport.field_a[6] = PowerupDescriptionsAndTypes.field_b.field_q + (PowerupDescriptionsAndTypes.field_b.field_p + 200) + var2Lifetime1;
          HuffmanDecoder.field_c[6] = var2Lifetime1 * 2 + 24;
          return;
        }
    }

    public static void clearStaticReferences(int param0) {
        int var1 = 108 / ((param0 - 27) / 57);
        field_a = null;
        field_b = null;
        field_c = null;
    }

    static {
        field_c = "This password is part of your Player Name, and would be easy to guess";
        field_b = "Open in popup window";
    }
}
