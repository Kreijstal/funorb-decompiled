/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ClientNoticeAndLevelHeaderSupport {
    static QuickChatParameterType field_a;
    static IndexedSprite[] field_d;
    static String field_e;
    static String field_c;
    static String[] field_b;

    final static void drawClientNoticeFrame(byte param0) {
        int var1 = ClientClockAndRandomSupport.getNoticeContentWidth(1);
        int var2 = SocketConnector.getNoticeContentHeight((byte) 113);
        AccountNameAvailabilityValidator.field_u.drawFrame(var1 + (SocialContactEntry.field_cb << 1), -SocialContactEntry.field_cb + ArchiveShutdownAndResponseSupport.field_g, false, -VineParticle.field_h + ArchiveRequest.field_k, (VineParticle.field_h << 1) + var2);
        DomainValidationAndNoticeSupport.drawClientNoticeRows((byte) -107);
        if (param0 == -123) {
          return;
        }
        ClientNoticeAndLevelHeaderSupport.readLevelSceneIndex(42, -55);
    }

    public static void clearSharedReferences(int param0) {
        field_c = null;
        field_d = null;
        field_e = null;
        field_b = null;
        field_a = null;
        if (param0 != 17812) {
          float[] var2 = (float[]) null;
          ClientNoticeAndLevelHeaderSupport.addVectors((float[]) null, (byte) 107, (float[]) null);
        }
    }

    final static float[] addVectors(float[] param0, byte param1, float[] param2) {
        float[] var3 = null;
        RuntimeException var3_ref = null;
        float[] var4 = null;
        float[] stackIn_2_0 = null;
        float[] stackIn_4_0 = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 != -2) {
            stackIn_2_0 = (float[]) null;
            return stackIn_2_0;
          }
          var4 = new float[2];
          var3 = var4;
          var4[0] = param0[0] + param2[0];
          var4[1] = param2[1] + param0[1];
          stackIn_4_0 = var4;
          return stackIn_4_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_7_0 = var3_ref;
          stackIn_7_1 = new StringBuilder().append("vj.D(");
          if (param0 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          stackIn_10_1 = ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(')').toString());
        }
    }

    final static int readLevelSceneIndex(int param0, int param1) {
        byte[] var4 = NodeHashTableIterator.field_d.getFileByName("level" + (param1 + param0), "", -125);
        byte[] var2 = var4;
        if (var4 == null) {
          return -1;
        }
        PacketBuffer var3 = new PacketBuffer(var4);
        var3.readUnsignedByte((byte) 114);
        return var3.readUnsignedByte((byte) 114);
    }

    final static void drawAllDialogLayers(int param0, boolean param1) {
        if (param0 == 1) {
          VineParticle.field_j.drawAllLayers(0, 0, 112);
          return;
        }
        float[] var3 = (float[]) null;
        ClientNoticeAndLevelHeaderSupport.addVectors((float[]) null, (byte) 50, (float[]) null);
        VineParticle.field_j.drawAllLayers(0, 0, 112);
    }

    static {
        field_a = new QuickChatParameterType(13, 0, 1, 0);
        field_c = "Return to Main Menu";
        field_e = "Achieved";
        field_b = new String[]{null, "To store your progress, you must log in or create a free account.#Alternatively, click <%0> to discard it and continue.", "To store your score, you must log in or create a free account.#Alternatively, click <%0> to discard it and continue.", "To store your score and progress, you must log in or create a free account.#Alternatively, click <%0> to discard them and continue.", "To store your achievements, you must log in or create a free account.#Alternatively, click <%0> to discard them and continue.", "To store your achievements and progress, you must log in or create a free account.#Alternatively, click <%0> to discard them and continue.", "To store your achievements and score, you must log in or create a free account.#Alternatively, click <%0> to discard them and continue.", "To store your achievements, score and progress, you must log in or create a free account.#Alternatively, click <%0> to discard them and continue."};
    }
}
