/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class DelayedGamePhase extends ResultScenePhase {
    private int field_e;
    static String field_h;
    static int field_f;
    private ResultScenePhase field_g;

    final static void initializePunctuationKeyMappings(int param0) {
        LoginResultAndFriendLookup.field_a[93] = 43;
        LoginResultAndFriendLookup.field_a[192] = 28;
        if (param0 == -25281) {
          LoginResultAndFriendLookup.field_a[520] = 59;
          LoginResultAndFriendLookup.field_a[222] = 58;
          LoginResultAndFriendLookup.field_a[44] = 71;
          LoginResultAndFriendLookup.field_a[46] = 72;
          LoginResultAndFriendLookup.field_a[92] = 74;
          LoginResultAndFriendLookup.field_a[47] = 73;
          LoginResultAndFriendLookup.field_a[59] = 57;
          LoginResultAndFriendLookup.field_a[45] = 26;
          LoginResultAndFriendLookup.field_a[91] = 42;
          LoginResultAndFriendLookup.field_a[61] = 27;
          return;
        }
    }

    final ResultScenePhase updatePhase(int param0) {
        this.field_e = this.field_e - 1;
        if (param0 == -2) {
          return 0 == this.field_e ? this.field_g : (ResultScenePhase) (this);
        }
        this.field_e = 15;
        return 0 == this.field_e ? this.field_g : (ResultScenePhase) (this);
    }

    final ResultScenePhase fastForwardPhase(byte param0) {
        if (param0 != -90) {
          DelayedGamePhase.clearStaticReferences(-31);
          return this.field_g;
        }
        return this.field_g;
    }

    public static void clearStaticReferences(int param0) {
        if (param0 != 58) {
          return;
        }
        field_h = null;
    }

    DelayedGamePhase(int param0, ResultScenePhase param1) {
        try {
          this.field_g = param1;
          this.field_e = param0;
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "o.<init>(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_h = null;
    }
}
