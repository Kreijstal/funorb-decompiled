/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class PendingRankingTableRequest extends IntrusiveNode {
    long[][] field_q;
    int[][] field_n;
    String[][] field_m;
    static String field_p;
    static String field_r;
    int field_i;
    boolean field_o;
    int field_l;
    int field_k;
    static int[] field_j;

    final static void setTargetFrameRate(int param0, int param1) {
        GameServiceMode.field_f = 1000000000L / (long)param1;
        if (param0 > -103) {
          PendingAchievementSubmission var3 = (PendingAchievementSubmission) null;
          PendingRankingTableRequest.enqueueAndWriteAchievementSubmission(-55, (byte) 107, (PendingAchievementSubmission) null);
        }
    }

    public static void clearStaticReferences(byte param0) {
        int var1 = -100 % ((-71 - param0) / 39);
        field_p = null;
        field_j = null;
        field_r = null;
    }

    final static void enqueueAndWriteAchievementSubmission(int param0, byte param1, PendingAchievementSubmission param2) {
        try {
          if (param1 < 17) {
            PendingRankingTableRequest.setTargetFrameRate(-51, -77);
          }
          LoginCredentials.field_b.addLast((byte) -120, param2);
          LoginAndAchievementPackets.writeAchievementSubmissionPacket(param0, param2, 118);
        } catch (RuntimeException runtimeException) {
          throw LevelGrid.toClientException((Throwable) ((Object) runtimeException), "ti.B(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    final static IndexedSprite loadNamedIndexedSprite(String param0, Archive param1, String param2, int param3) {
        int var4_int = 0;
        RuntimeException var4 = null;
        int var5 = 0;
        IndexedSprite stackIn_2_0 = null;
        IndexedSprite stackIn_4_0 = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param3 != 17) {
            stackIn_2_0 = (IndexedSprite) null;
            return stackIn_2_0;
          }
          var4_int = param1.getGroupIdByName(true, param2);
          var5 = param1.getFileIdByName(param0, var4_int, -1);
          stackIn_4_0 = StandardContentDialog.loadFirstIndexedSpriteById(param1, var5, -127, var4_int);
          return stackIn_4_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_7_0 = var4;
          stackIn_7_1 = new StringBuilder().append("ti.D(");
          if (param0 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          stackIn_10_1 = ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',');
          if (param1 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          stackIn_13_1 = ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',');
          if (param2 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw LevelGrid.toClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',').append(param3).append(')').toString());
        }
    }

    final static void requestAppletQuit(byte param0) {
        if (param0 == -58) {
          ProxySocketConnector.setPendingAccountAction(17, (byte) -42);
          return;
        }
        String var2 = (String) null;
        PendingRankingTableRequest.loadNamedIndexedSprite((String) null, (Archive) null, (String) null, -73);
        ProxySocketConnector.setPendingAccountAction(17, (byte) -42);
    }

    PendingRankingTableRequest() {
    }

    static {
        field_r = "Confirm Password: ";
        field_p = "Type your age in years";
    }
}
