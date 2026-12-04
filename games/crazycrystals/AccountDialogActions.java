/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AccountDialogActions {
    static String field_e;
    static int field_d;
    static int field_g;
    static RgbSprite field_a;
    static String field_f;
    static FieldValidationState field_c;
    static int field_b;

    final static void publishAccountNameSuggestions(String[] args, int param1) {
        RuntimeException var2 = null;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 != 3928) {
            field_b = -46;
          }
          if (PlayerExplosionAnimation.field_i != null) {
            PlayerExplosionAnimation.field_i.field_L.setNameSuggestions(args, 0);
          }
          if (TileScoreTallyStep.field_d == null) {
            return;
          }
          TileScoreTallyStep.field_d.field_A.setNameSuggestions(args, 0);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_10_0 = var2;
          stackIn_10_1 = new StringBuilder().append("rk.C(");
          if (args == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',').append(param1).append(')').toString());
        }
    }

    public static void clearStaticReferences(byte param0) {
        if (param0 != 54) {
          return;
        }
        field_e = null;
        field_c = null;
        field_a = null;
        field_f = null;
    }

    final static void openOfflineLoginAtStage(int param0) {
        if (!BoundedRandomAccessFile.field_c) {
          throw new IllegalStateException();
        }
        DialogMessagePane.field_z = true;
        CheckboxRenderer.showLoginDialogForAction(true, param0 + 1);
        HighScoreSubmission.field_s = param0;
    }

    static {
        field_d = 54;
        field_e = "Waiting for sound effects";
        field_a = new RgbSprite(540, 140);
        field_f = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
        field_c = new FieldValidationState();
    }
}
