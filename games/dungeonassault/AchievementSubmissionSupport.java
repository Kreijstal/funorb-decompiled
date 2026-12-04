/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AchievementSubmissionSupport {
    static String field_a;
    static String[] field_b;

    public static void clearStaticReferences(byte param0) {
        if (param0 >= -50) {
          field_a = (String) null;
          field_a = null;
          field_b = null;
          return;
        }
        field_a = null;
        field_b = null;
    }

    final static void enqueueAndSendAchievementSubmission(int param0, byte param1, AchievementSubmission param2) {
        try {
          if (param1 != 84) {
            field_a = (String) null;
          }
          InsetIconLabelRenderer.field_j.addFirst(param2, false);
          RaidPresentationResources.writeAchievementSubmissionPacket(param0, param2, (byte) 50);
        } catch (RuntimeException runtimeException) {
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) runtimeException), "vb.A(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_b = new String[]{"Immortality", "The immortal nature of the <%0> means that it cannot be killed by any normal means."};
        field_a = "Your raider was trapped and killed.";
    }
}
