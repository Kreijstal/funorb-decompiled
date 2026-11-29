/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class LoginCredentials {
    static int field_e;
    static IndexedSprite[] field_f;
    static Sprite[] field_d;
    static int[] field_c;
    static int field_g;
    static ProgressMessageDialog field_b;
    static String field_a;

    final static Sprite createSolidSquareSprite(int param0, int param1, int param2) {
        int var4 = 0;
        int var5 = Terraphoenix.field_V;
        Sprite var6 = new Sprite(param0, param0);
        Sprite var3 = var6;
        if (param2 >= 117) {
          for (var4 = 0; var3.pixels.length > var4; var4++) {
            var6.pixels[var4] = param1;
          }
          return var3;
        }
        return (Sprite) null;
    }

    final static void showOfflineLoginDialog(boolean param0, byte param1) {
        if (param1 != -126) {
          field_e = 80;
          ClientStartupAndLoginServices.showLoginDialog(param0, false, 115);
          return;
        }
        ClientStartupAndLoginServices.showLoginDialog(param0, false, 115);
    }

    final static void openOfflineLoginPanelAtStage(int param0) {
        if (!ResizableModalDialog.field_R) {
          throw new IllegalStateException();
        }
        PunctuationKeyMappings.field_b = true;
        LoginCredentials.showOfflineLoginDialog(true, (byte) -126);
        ContactListEntry.field_Jb = param0;
    }

    abstract void writeCredentials(byte param0, PacketBuffer param1);

    abstract LoginMethodCode getLoginMethod(int param0);

    public static void clearLoginCredentialStatics(int param0) {
        field_a = null;
        field_f = null;
        field_c = null;
        field_b = null;
        if (param0 != 0) {
          LoginCredentials.openOfflineLoginPanelAtStage(25);
          field_d = null;
          return;
        }
        field_d = null;
    }

    static {
        field_c = new int[8192];
        field_a = "Password is valid";
    }
}
