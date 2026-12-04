/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class NineSliceSprite {
    static String stringState0071;
    static IndexedSprite[][] indexedSpriteArrayArrayState0001;
    static int[] integerArrayState0020;
    static String stringState0072;
    static String stringState0073;
    static int integerState0100;
    private RgbSprite[] rgbSpriteArrayState0004;
    static String stringState0074;

    final static GameMenuAndAccountSupport requestAccountUnlockMasks(int integerArgument1, byte byteArgument2) {
        GameMenuAndAccountSupport mixedSupport033Local1 = new GameMenuAndAccountSupport();
        PcmPlayerService.nodeDequeState0028.addFirst(mixedSupport033Local1, 2777);
        ChatHistorySupport.writeAccountUnlockMaskRequest(integerArgument1, 65);
        if (byteArgument2 <= -81) {
          return mixedSupport033Local1;
        }
        integerState0100 = 118;
        return mixedSupport033Local1;
    }

    public static void clearStaticReferences(byte byteArgument1) {
        stringState0071 = null;
        stringState0072 = null;
        integerArrayState0020 = null;
        stringState0074 = null;
        stringState0073 = null;
        if (byteArgument1 == -94) {
          indexedSpriteArrayArrayState0001 = (IndexedSprite[][]) null;
          return;
        }
        stringState0071 = (String) null;
        indexedSpriteArrayArrayState0001 = (IndexedSprite[][]) null;
    }

    final static void createQuickChatHelpPanel(int integerArgument1) {
        GameTextResources.sceneWidgetPart001State0001 = new QuickChatHelpPanel(MusicTrack.sceneWidgetState0127, MatchOptionsAndSpecialTileArt.sceneWidgetState0119, FullscreenStatusDialog.sceneWidgetState0053, StrongObjectCacheEntry.sceneWidgetState0125, DialWidgetPainter.sceneWidgetPart003State0001, NameSuggestionsPanel.sceneWidgetState0019);
        if (integerArgument1 != 8) {
          NineSliceSprite.clearStaticReferences((byte) 88);
        }
    }

    NineSliceSprite(RgbSprite[] rgbSpriteArrayArgument1) {
        try {
          this.rgbSpriteArrayState0004 = rgbSpriteArrayArgument1;
        } catch (RuntimeException runtimeException) {
          throw ClientException.wrapClientException((Throwable) ((Object) runtimeException), "cc.<init>(" + (rgbSpriteArrayArgument1 != null ? "{...}" : "null") + ')');
        }
    }

    final void drawNineSlice(int integerArgument1, int integerArgument2, int integerArgument3, int integerArgument4, int integerArgument5) {
        int integerLocal1 = -29 / ((integerArgument2 + 69) / 54);
        GameplayControls.drawNineSliceSprites(integerArgument5, (byte) 50, this.rgbSpriteArrayState0004, integerArgument1, integerArgument4, integerArgument3);
    }

    static {
        stringState0071 = "Score: ";
        indexedSpriteArrayArrayState0001 = new IndexedSprite[8][];
        stringState0072 = "Colourful pieces are falling from the sky!";
        stringState0073 = "Staff impersonation";
        stringState0074 = "More suggestions";
    }
}
