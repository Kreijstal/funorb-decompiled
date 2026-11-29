/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class AccountCreationPhaseAndText {
    static int[] field_c;
    static Sprite field_b;
    static String field_a;

    public static void clearAccountPhaseResources(int param0) {
        field_c = null;
        if (param0 != 45) {
          AccountCreationPhaseAndText.listLoginMethodPreferences((byte) -53);
          field_a = null;
          field_b = null;
          return;
        }
        field_a = null;
        field_b = null;
    }

    final static void initializePunctuationKeyMappings(int param0) {
        StartupAssetLoadingSequence.field_j[47] = 73;
        StartupAssetLoadingSequence.field_j[46] = 72;
        StartupAssetLoadingSequence.field_j[222] = 58;
        StartupAssetLoadingSequence.field_j[192] = 28;
        StartupAssetLoadingSequence.field_j[520] = 59;
        StartupAssetLoadingSequence.field_j[44] = 71;
        StartupAssetLoadingSequence.field_j[45] = 26;
        StartupAssetLoadingSequence.field_j[92] = 74;
        StartupAssetLoadingSequence.field_j[91] = 42;
        StartupAssetLoadingSequence.field_j[61] = 27;
        if (param0 == 4039) {
          StartupAssetLoadingSequence.field_j[93] = 43;
          StartupAssetLoadingSequence.field_j[59] = 57;
          return;
        }
        field_c = (int[]) null;
        StartupAssetLoadingSequence.field_j[93] = 43;
        StartupAssetLoadingSequence.field_j[59] = 57;
    }

    final static Sprite[] loadRgbSpriteFramesById(int param0, int param1, ResourceArchive param2, int param3) {
        RuntimeException var4 = null;
        Object stackIn_2_0 = null;
        Sprite[] stackIn_5_0 = null;
        Sprite[] stackIn_7_0 = null;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (!AccountValidationResult.decodeArchivedSpriteSheet((byte) -111, param1, param3, param2)) {
            stackIn_2_0 = null;
            return (Sprite[]) (stackIn_2_0);
          }
          if (param0 > 7) {
            stackIn_7_0 = AccountRequestState.buildDecodedRgbOrArgbSprites(255);
            return stackIn_7_0;
          }
          stackIn_5_0 = (Sprite[]) null;
          return stackIn_5_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_10_0 = var4;
          stackIn_10_1 = new StringBuilder().append("ge.F(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',').append(param3).append(')').toString());
        }
    }

    final boolean isEstablishedAccountConnectionPhase(byte param0) {
        if (param0 != 11) {
          this.isEstablishedAccountConnectionPhase((byte) -70);
          if (DebouncedFieldValidator.field_a == this) {
            return true;
          }
          if (ClientClockAndFramePresentation.field_b != this) {
            return this == IncomingChatAndAccountDialog.field_a ? true : false;
          }
          return true;
        }
        if (DebouncedFieldValidator.field_a == this) {
          return true;
        }
        if (ClientClockAndFramePresentation.field_b == this) {
          return true;
        }
        if (this != IncomingChatAndAccountDialog.field_a) {
          return false;
        }
        return true;
    }

    final static LoginMethodCookie[] listLoginMethodPreferences(byte param0) {
        if (param0 == 35) {
          return new LoginMethodCookie[]{WeaponInstructionsAndLoginMethod.field_a, SecondaryNodeDeque.field_b, IntrusiveNodeHashTable.field_c};
        }
        return (LoginMethodCookie[]) null;
    }

    public final String toString() {
        throw new IllegalStateException();
    }

    final static String formatCookieExpiryDate(byte param0, long param1) {
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var6Lifetime1;
        int var7Lifetime1;
        int var8Lifetime1;
        int var9Lifetime1;
        UtcCalendarAndPacketHelpers.field_b.setTime(new Date(param1));
        int var3 = UtcCalendarAndPacketHelpers.field_b.get(7);
        int var4 = UtcCalendarAndPacketHelpers.field_b.get(5);
        int var5 = UtcCalendarAndPacketHelpers.field_b.get(2);
        if (param0 == -36) {
          var6 = UtcCalendarAndPacketHelpers.field_b.get(1);
          var7 = UtcCalendarAndPacketHelpers.field_b.get(11);
          var8 = UtcCalendarAndPacketHelpers.field_b.get(12);
          var9 = UtcCalendarAndPacketHelpers.field_b.get(13);
          return BenefitsScreenResources.field_d[-1 + var3] + ", " + var4 / 10 + var4 % 10 + "-" + LoginDialogAndElapsedTime.field_c[var5] + "-" + var6 + " " + var7 / 10 + var7 % 10 + ":" + var8 / 10 + var8 % 10 + ":" + var9 / 10 + var9 % 10 + " GMT";
        }
        field_a = (String) null;
        var6Lifetime1 = UtcCalendarAndPacketHelpers.field_b.get(1);
        var7Lifetime1 = UtcCalendarAndPacketHelpers.field_b.get(11);
        var8Lifetime1 = UtcCalendarAndPacketHelpers.field_b.get(12);
        var9Lifetime1 = UtcCalendarAndPacketHelpers.field_b.get(13);
        return BenefitsScreenResources.field_d[-1 + var3] + ", " + var4 / 10 + var4 % 10 + "-" + LoginDialogAndElapsedTime.field_c[var5] + "-" + var6Lifetime1 + " " + var7Lifetime1 / 10 + var7Lifetime1 % 10 + ":" + var8Lifetime1 / 10 + var8Lifetime1 % 10 + ":" + var9Lifetime1 / 10 + var9Lifetime1 % 10 + " GMT";
    }

    static {
        field_c = new int[]{0, 0};
        field_a = "Creating your account";
    }
}
