/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ArchiveNetworkStatus {
    static RgbSprite[] field_a;

    final static int pollArchiveNetworkStatus(byte param0) {
        InheritableRenderProperties.field_Q.pollArchiveSources(-16840);
        if (!SocketArchiveNetworkClient.field_p.pollNetwork((byte) 71)) {
          return ArchiveConnectionHandshake.pollArchiveNetworkConnection(true);
        }
        if (param0 > 34) {
          return 0;
        }
        field_a = (RgbSprite[]) null;
        return 0;
    }

    final static String getPendingBrowserPage(int param0) {
        int var1 = -38 / ((-40 - param0) / 62);
        return LayeredWidgetStyle.field_j;
    }

    public static void clearStaticReferences(int param0) {
        if (param0 != 233) {
          field_a = (RgbSprite[]) null;
          field_a = null;
          return;
        }
        field_a = null;
    }

    final static char normalizeAccountNameCharacter(int param0, char param1) {
        int var2;
        int var3;
        var3 = Bounce.field_N;
        if (param0 != 31400) {
          return 'U';
        }
        var2 = param1;
        if (var2 == 32) {
          return '_';
        }
        if (160 == var2) {
          return '_';
        }
        if (var2 == 95) {
          return '_';
        }
        if (var2 == 45) {
          return '_';
        }
        if (91 == var2) {
          return param1;
        }
        if (var2 == 93) {
          return param1;
        }
        if (var2 == 35) {
          return param1;
        }
        if (var2 == 224) {
          return 'a';
        }
        if (225 == var2) {
          return 'a';
        }
        if (226 == var2) {
          return 'a';
        }
        if (228 == var2) {
          return 'a';
        }
        if (var2 == 227) {
          return 'a';
        }
        if (var2 == 192) {
          return 'a';
        }
        if (var2 == 193) {
          return 'a';
        }
        if (var2 == 194) {
          return 'a';
        }
        if (var2 == 196) {
          return 'a';
        }
        if (var2 == 195) {
          return 'a';
        }
        if (var2 == 232) {
          return 'e';
        }
        if (233 == var2) {
          return 'e';
        }
        if (var2 == 234) {
          return 'e';
        }
        if (var2 == 235) {
          return 'e';
        }
        if (var2 == 200) {
          return 'e';
        }
        if (var2 == 201) {
          return 'e';
        }
        if (var2 == 202) {
          return 'e';
        }
        if (203 == var2) {
          return 'e';
        }
        if (237 == var2) {
          return 'i';
        }
        if (var2 == 238) {
          return 'i';
        }
        if (var2 == 239) {
          return 'i';
        }
        if (var2 == 205) {
          return 'i';
        }
        if (var2 == 206) {
          return 'i';
        }
        if (var2 == 207) {
          return 'i';
        }
        if (242 == var2) {
          return 'o';
        }
        if (var2 == 243) {
          return 'o';
        }
        if (var2 == 244) {
          return 'o';
        }
        if (var2 == 246) {
          return 'o';
        }
        if (245 == var2) {
          return 'o';
        }
        if (var2 == 210) {
          return 'o';
        }
        if (var2 == 211) {
          return 'o';
        }
        if (212 == var2) {
          return 'o';
        }
        if (var2 == 214) {
          return 'o';
        }
        if (213 == var2) {
          return 'o';
        }
        if (var2 == 249) {
          return 'u';
        }
        if (250 == var2) {
          return 'u';
        }
        if (var2 == 251) {
          return 'u';
        }
        if (252 == var2) {
          return 'u';
        }
        if (var2 == 217) {
          return 'u';
        }
        if (var2 == 218) {
          return 'u';
        }
        if (var2 == 219) {
          return 'u';
        }
        if (var2 == 220) {
          return 'u';
        }
        if (231 == var2) {
          return 'c';
        }
        if (var2 == 199) {
          return 'c';
        }
        if (var2 == 255) {
          return 'y';
        }
        if (var2 == 376) {
          return 'y';
        }
        if (var2 == 241) {
          return 'n';
        }
        if (var2 == 209) {
          return 'n';
        }
        if (var2 != 223) {
          return Character.toLowerCase(param1);
        }
        return 'b';
    }

    static {
    }
}
