/*
 * Decompiled by CFR-JS 0.4.0.
 */
class BorderedTextFieldPainter extends DefaultTextWidgetRenderer {
    static FullscreenNoticeType field_o;

    final static int scoreSubmittedWord(byte param0) {
        StringBuilder discarded$1 = null;
        int var1_int = 0;
        RuntimeException var1 = null;
        int var2 = 0;
        int var4 = 0;
        LetterTile var5 = null;
        int var6 = 0;
        String var7 = null;
        int var8 = 0;
        LetterTile[] var9 = null;
        int stackIn_3_0 = 0;
        int stackIn_15_0 = 0;
        int stackIn_20_0 = 0;
        int stackIn_22_0 = 0;
        int stackIn_24_0 = 0;
        RuntimeException decompiledCaughtException = null;
        int var4Lifetime1;
        var6 = Transmogrify.field_A ? 1 : 0;
        try {
          DisplayNameAndTextResources.wordBuffer.setLength(0);
          if (param0 >= -107) {
            stackIn_3_0 = 87;
            return stackIn_3_0;
          }
          if (null == SoundPlaybackNode.submissionRack.tiles[0]) {
            stackIn_24_0 = 0;
            return stackIn_24_0;
          }
          if (!MouseInputHandler.field_c.isValidWord(-1, SoundPlaybackNode.submissionRack.tiles)) {
            stackIn_22_0 = -1;
            return stackIn_22_0;
          }
          var1_int = 0;
          var2 = 0;
          var9 = SoundPlaybackNode.submissionRack.tiles;
          for (var4 = 0; var4 < var9.length; var4++) {
            var5 = var9[var4];
            if (var5 != null) {
              discarded$1 = DisplayNameAndTextResources.wordBuffer.append((char)(255 & var5.letter));
              var2 = var2 != 0 | var5.doublesWordScore ? 1 : 0;
              var1_int = var1_int + (var5.baseValue + (var5.carryoverFlag << 1));
              continue;
            }
            break;
          }
          var7 = DisplayNameAndTextResources.wordBuffer.toString();
          var8 = 0;
          var4Lifetime1 = var8;
          while (true) {
            if (var8 >= WhirlpoolAndFullscreenPrompt.submittedWordCount) {
              if (var2 == 0) {
                return var1_int;
              }
              stackIn_20_0 = var1_int << 1;
              return stackIn_20_0;
            }
            if (!var7.equalsIgnoreCase(IterableNodeHashTable.usedWords[var8].toString())) {
              var8++;
              continue;
            }
            break;
          }
          stackIn_15_0 = -1;
          return stackIn_15_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) var1), "ni.D(" + param0 + ')');
        }
    }

    public final void paintWidget(int param0, int param1, boolean param2, byte param3, UiWidget param4) {
        try {
          int var6_int = -104 / ((param3 - 51) / 47);
          if (param2) {
            PendingAchievementSubmission.drawBeveledWidgetBorder(param0 + param4.field_p, param4.field_n + param1, 13612, param4.field_l, param4.field_h);
          }
          super.paintWidget(param0, param1, param2, (byte) 107, param4);
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) runtimeException), "ni.C(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + (param4 != null ? "{...}" : "null") + ')');
        }
    }

    public static void clearStaticReferences(int param0) {
        field_o = null;
        if (param0 != 255) {
          field_o = (FullscreenNoticeType) null;
        }
    }

    BorderedTextFieldPainter(BitmapFont param0, int param1) {
        super(param0, 4, 2, 2, 2, param1, -1, 0, 1, param0.field_y, -1, 2147483647, false);
    }

    BorderedTextFieldPainter(int param0) {
        this(MenuTheme.field_h, param0);
    }

    static {
        field_o = new FullscreenNoticeType();
    }
}
