/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LoginCredentialKind {
    static RgbSprite field_c;
    static String field_e;
    int field_a;
    static int field_b;
    static float field_f;
    static String field_d;

    public static void clearStaticReferences(int param0) {
        field_d = null;
        field_c = null;
        field_e = null;
        int var1 = 67 % ((47 - param0) / 46);
    }

    final static void writeIntegerRecordUpdate(int param0, PendingIntegerRecordUpdate param1, int param2) {
        CipherPacketBuffer var5 = null;
        int var4 = 0;
        try {
          var5 = AccountRequestIdentifier.field_b;
          var5.writeCipheredByte(19319, param2);
          var5.field_i = var5.field_i + 1;
          var4 = var5.field_i;
          var5.writeByte(105, param0);
          var5.writeByte(96, param1.field_i);
          var5.writeSignedSmart(-97, param1.field_m);
          var5.writeInt(param1.field_r, 25251);
          var5.writeInt(param1.field_l, param0 ^ 25250);
          var5.writeInt(param1.field_k, 25251);
          var5.writeInt(param1.field_h, 25251);
          var5.appendCrc32(var4, param0 - 70);
          var5.patchByteLength(-var4 + var5.field_i, -19720);
        } catch (RuntimeException runtimeException) {
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) runtimeException), "bl.B(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ')');
        }
    }

    public final String toString() {
        throw new IllegalStateException();
    }

    final static boolean rankingRowPrecedes(int param0, boolean param1, byte param2, int param3) {
        int var4;
        int var5;
        PendingIntegerRecordUpdate var6;
        int var4Lifetime1;
        int var5Lifetime1;
        PendingIntegerRecordUpdate var6Lifetime1;
        if (param1) {
          if (TileLightingAndSpriteDecoding.field_d[param0] < TileLightingAndSpriteDecoding.field_d[param3]) {
            return true;
          }
          if (TileLightingAndSpriteDecoding.field_d[param3] < TileLightingAndSpriteDecoding.field_d[param0]) {
            return false;
          }
          if (TextFieldValidator.field_n[param3] > TextFieldValidator.field_n[param0]) {
            return true;
          }
          if (TextFieldValidator.field_n[param3] < TextFieldValidator.field_n[param0]) {
            return false;
          }
          var4 = PasswordValidator.field_t[param0] + SubtilePosition.field_b[param0] + StandardContentDialog.field_mb[param0];
          var5 = PasswordValidator.field_t[param3] + (SubtilePosition.field_b[param3] + StandardContentDialog.field_mb[param3]);
          if (var4 < var5) {
            return true;
          }
          if (param2 != -72) {
            var6 = (PendingIntegerRecordUpdate) null;
            LoginCredentialKind.writeIntegerRecordUpdate(-109, (PendingIntegerRecordUpdate) null, 30);
          }
          if (var5 < var4) {
            return false;
          }
          return !(param0 >= param3);
        }
        if (TextFieldValidator.field_n[param0] < TextFieldValidator.field_n[param3]) {
          return true;
        }
        if (TextFieldValidator.field_n[param0] > TextFieldValidator.field_n[param3]) {
          return false;
        }
        if (TileLightingAndSpriteDecoding.field_d[param3] > TileLightingAndSpriteDecoding.field_d[param0]) {
          return true;
        }
        if (TileLightingAndSpriteDecoding.field_d[param3] < TileLightingAndSpriteDecoding.field_d[param0]) {
          return false;
        }
        var4Lifetime1 = PasswordValidator.field_t[param0] + SubtilePosition.field_b[param0] + StandardContentDialog.field_mb[param0];
        var5Lifetime1 = PasswordValidator.field_t[param3] + (SubtilePosition.field_b[param3] + StandardContentDialog.field_mb[param3]);
        if (var4Lifetime1 < var5Lifetime1) {
          return true;
        }
        if (param2 == -72) {
          if (var5Lifetime1 < var4Lifetime1) {
            return false;
          }
          return !(param0 >= param3);
        }
        var6Lifetime1 = (PendingIntegerRecordUpdate) null;
        LoginCredentialKind.writeIntegerRecordUpdate(-109, (PendingIntegerRecordUpdate) null, 30);
        if (var5Lifetime1 < var4Lifetime1) {
          return false;
        }
        if (param0 >= param3) {
          return false;
        }
        return true;
    }

    LoginCredentialKind(int param0) {
        this.field_a = param0;
    }

    static {
        field_e = "Enter mission briefing";
        field_d = "You need to choose a name before you can log in. This is the name that will be displayed to other players.";
        field_b = 0;
    }
}
