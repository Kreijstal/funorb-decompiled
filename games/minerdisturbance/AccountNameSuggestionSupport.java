/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AccountNameSuggestionSupport {
    static String[] field_a;
    static int[] field_b;

    final static byte[] encodeMineHintHistory(byte param0) {
        CipherPacketBuffer var1 = null;
        CipherPacketBuffer var1Lifetime1;
        if (param0 == -92) {
          var1 = new CipherPacketBuffer(10);
          var1.writeByte(2, 25564);
          GrowableIntArray.field_j.writeHintFlags(param0 + 27529, var1);
          return var1.payload;
        }
        field_a = (String[]) null;
        var1Lifetime1 = new CipherPacketBuffer(10);
        var1Lifetime1.writeByte(2, 25564);
        GrowableIntArray.field_j.writeHintFlags(param0 + 27529, var1Lifetime1);
        return var1Lifetime1.payload;
    }

    final static void publishAccountNameSuggestions(String[] args, int param1) {
        RuntimeException var2 = null;
        String[] var3 = null;
        RuntimeException stackIn_11_0 = null;
        StringBuilder stackIn_11_1 = null;
        String stackIn_12_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (AccountFormState.field_b != null) {
            AccountFormState.field_b.field_U.setNameSuggestions((byte) -123, args);
          }
          if (param1 != 18423) {
            var3 = (String[]) null;
            AccountNameSuggestionSupport.publishAccountNameSuggestions((String[]) null, 63);
          }
          if (FullscreenStatusDialog.field_Z == null) {
            return;
          }
          FullscreenStatusDialog.field_Z.field_K.setNameSuggestions((byte) 118, args);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_11_0 = var2;
          stackIn_11_1 = new StringBuilder().append("en.B(");
          if (args == null) {
            stackIn_12_2 = "null";
          } else {
            stackIn_12_2 = "{...}";
          }
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) stackIn_11_0), ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(',').append(param1).append(')').toString());
        }
    }

    public static void clearAccountSuggestionReferences(int param0) {
        field_a = null;
        field_b = null;
        if (param0 != 10) {
          AccountNameSuggestionSupport.encodeMineHintHistory((byte) -13);
        }
    }

    static {
        field_a = new String[]{"Current score: <%0>", "Current score: <%0>", "Current score: <%0>", "Current score: <%0>", "Iron mined: <%0>/25", "Silver mined: <%0>/25", "Gold mined: <%0>/25", "Effluvium mined: <%0>/25", "Diamonds mined: <%0>/10", "Equipment collected: <%0>", null, "Underwater gems collected: <%0>/25", "Gems mined from rocks: <%0>/25", "Diamonds mined: <%0>/10", "Current score: <%0>", "Current score: <%0>", "Current score: <%0>", "Current score: <%0>", "Freezium mined: <%0>/25", "Points in oil: <%0>", null, "Walrus-free points: <%0>", null, null, "Snow blocks mined: <%0>", "Current score: <%0>", "Oil burnt: <%0>%", "Tutorial tips seen: <%0>/<%1>", "Ice blocks created: <%0>", null, null, "Seconds into game: <%0>", null, "Longest Explosion: <%0> sec."};
        field_b = new int[4];
    }
}
