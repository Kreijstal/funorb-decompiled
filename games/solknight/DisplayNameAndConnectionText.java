/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class DisplayNameAndConnectionText {
    static String field_a;
    static String field_c;
    static int[] field_b;

    final static CoverageBitmapFont loadSpriteFontById(Archive param0, int param1, int param2, boolean param3, Archive param4) {
        RuntimeException var5 = null;
        Object stackIn_2_0 = null;
        CoverageBitmapFont stackIn_6_0 = null;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (!SoundLoadingAndRankingState.decodeSpriteSheetFromArchive(71, param1, param2, param0)) {
            stackIn_2_0 = null;
            return (CoverageBitmapFont) (stackIn_2_0);
          }
          if (!param3) {
            DisplayNameAndConnectionText.clearDeclaredStaticReferences(75);
          }
          stackIn_6_0 = NameSuggestionsPanel.createDecodedSpriteFont(true, param4.getFile(param2, 12257, param1));
          return stackIn_6_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_9_0 = var5;
          stackIn_9_1 = new StringBuilder().append("cd.A(");
          if (param0 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          stackIn_12_1 = ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw MusicPatch.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(')').toString());
        }
    }

    public static void clearDeclaredStaticReferences(int param0) {
        field_c = null;
        field_a = null;
        field_b = null;
        if (param0 != 8192) {
          Archive var2 = (Archive) null;
          DisplayNameAndConnectionText.loadSpriteFontById((Archive) null, 73, -128, false, (Archive) null);
        }
    }

    static {
        field_c = "Unable to connect to the data server. Please check any firewall you are using.";
        field_a = "You need to choose a name before you can log in. This is the name that will be displayed to other players.";
        field_b = new int[8192];
    }
}
