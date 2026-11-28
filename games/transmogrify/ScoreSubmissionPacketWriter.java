/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ScoreSubmissionPacketWriter {
    static String[] field_a;

    public static void clearLoadingTextMessages(byte param0) {
        field_a = null;
        if (param0 >= -50) {
          PendingScoreSubmission var2 = (PendingScoreSubmission) null;
          ScoreSubmissionPacketWriter.writeScoreSubmissionPacket(true, -72, (PendingScoreSubmission) null);
        }
    }

    final static void writeScoreSubmissionPacket(boolean param0, int param1, PendingScoreSubmission param2) {
        int var5 = 0;
        BitPacketBuffer stackIn_3_0 = null;
        boolean stackIn_4_1 = false;
        RuntimeException stackIn_13_0 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3 = null;
        int var4 = 0;
        int var6 = 0;
        BitPacketBuffer var7 = null;
        BitPacketBuffer var8 = null;
        var6 = Transmogrify.field_A ? 1 : 0;
        try {
          var7 = LoginPanel.field_D;
          var8 = var7;
          stackIn_3_0 = var8;
          stackIn_4_1 = !(param0);
          ((BitPacketBuffer) (Object) stackIn_3_0).writeCipheredByte(stackIn_4_1, param1);
          var8.position = var8.position + 1;
          var4 = var8.position;
          var8.writeByte(6389, 1);
          var8.writeShort(param2.field_p, -159688920);
          var8.writeShort(param2.field_j, -159688920);
          var8.writeShort(param2.field_i, -159688920);
          var8.writeInt(-117, param2.field_g);
          if (!param0) {
            field_a = (String[]) null;
          }
          var8.writeInt(-124, param2.field_k);
          var8.writeInt(-119, param2.field_h);
          var8.writeInt(-119, param2.field_l);
          var8.writeByte(6389, param2.field_m.length);
          for (var5 = 0; var5 < param2.field_m.length; var5++) {
            var7.writeInt(-117, param2.field_m[var5]);
          }
          var8.appendCrc32(var4, -1323322296);
          var8.backpatchByteLength((byte) -42, var8.position - var4);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_13_0 = var3;
          stackIn_13_1 = new StringBuilder().append("ei.B(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) stackIn_13_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(')').toString());
        }
    }

    static {
        field_a = new String[]{"Loading text", "Lade Text", "Chargement du texte", "Carregando textos", "Tekst laden", "Cargando texto"};
    }
}
