/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class EmailValidationError {
    static FadingTooltip[] field_c;
    static int[] field_a;
    static int field_e;
    static ResourceArchive field_d;
    static String field_b;

    final static boolean rankingEntryPrecedes(boolean param0, int param1, boolean param2, int param3) {
        int var4;
        int var5;
        int var4Lifetime1;
        int var5Lifetime1;
        if (!param0) {
          if (LoginCredentialType.field_a[param3] > LoginCredentialType.field_a[param1]) {
            return true;
          }
          if (LoginCredentialType.field_a[param3] < LoginCredentialType.field_a[param1]) {
            return false;
          }
          if (RankingScoreColumn.field_b[param1] < RankingScoreColumn.field_b[param3]) {
            return true;
          }
          if (RankingScoreColumn.field_b[param3] < RankingScoreColumn.field_b[param1]) {
            return false;
          }
          var4 = PendingControlRequest.field_i[param1] + RankingRatioNumeratorColumn.field_b[param1] + RankingRequest.field_q[param1];
          var5 = PendingControlRequest.field_i[param3] + RankingRatioNumeratorColumn.field_b[param3] + RankingRequest.field_q[param3];
          if (!param2) {
            EmailValidationError.clearStaticReferences(33);
          }
          if (var4 < var5) {
            return true;
          }
          if (var5 < var4) {
            return false;
          }
          return !(param1 >= param3);
        }
        if (RankingScoreColumn.field_b[param1] < RankingScoreColumn.field_b[param3]) {
          return true;
        }
        if (RankingScoreColumn.field_b[param3] < RankingScoreColumn.field_b[param1]) {
          return false;
        }
        if (LoginCredentialType.field_a[param3] > LoginCredentialType.field_a[param1]) {
          return true;
        }
        if (LoginCredentialType.field_a[param1] > LoginCredentialType.field_a[param3]) {
          return false;
        }
        var4Lifetime1 = PendingControlRequest.field_i[param1] + RankingRatioNumeratorColumn.field_b[param1] + RankingRequest.field_q[param1];
        var5Lifetime1 = PendingControlRequest.field_i[param3] + RankingRatioNumeratorColumn.field_b[param3] + RankingRequest.field_q[param3];
        if (param2) {
          if (var4Lifetime1 < var5Lifetime1) {
            return true;
          }
          if (var5Lifetime1 < var4Lifetime1) {
            return false;
          }
          return !(param1 >= param3);
        }
        EmailValidationError.clearStaticReferences(33);
        if (var4Lifetime1 < var5Lifetime1) {
          return true;
        }
        if (var5Lifetime1 < var4Lifetime1) {
          return false;
        }
        if (param1 >= param3) {
          return false;
        }
        return true;
    }

    final static void writeConnectionHandshakeHeader(int param0, int param1, byte param2, int param3, PacketBuffer param4) {
        try {
          param4.writeByte(-11, 12);
          param4.writeShort((byte) -103, 17);
          int var5_int = 104 % ((-72 - param2) / 52);
          param4.writeShort((byte) 119, param1);
          param4.writeShort((byte) -122, param0);
          param4.writeByte(-11, param3);
        } catch (RuntimeException runtimeException) {
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) runtimeException), "ob.B(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + (param4 != null ? "{...}" : "null") + ')');
        }
    }

    public final String toString() {
        throw new IllegalStateException();
    }

    public static void clearStaticReferences(int param0) {
        int var1 = 45 % ((20 - param0) / 53);
        field_a = null;
        field_b = null;
        field_c = null;
        field_d = null;
    }

    static {
        field_e = 0;
        field_c = new FadingTooltip[34];
        field_b = "Loading extra data";
    }
}
