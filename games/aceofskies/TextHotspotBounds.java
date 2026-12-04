/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class TextHotspotBounds extends IntrusiveNode {
    int field_k;
    static int[] field_j;
    TextHotspotBounds field_f;
    static String field_l;
    int field_g;
    int field_i;
    int field_e;
    int field_h;

    public static void clearTextHotspotSharedReferences(byte param0) {
        field_j = null;
        if (param0 < -118) {
          field_l = null;
          return;
        }
        PcmSample var2 = (PcmSample) null;
        TextHotspotBounds.startSamplePlaybackAtRate((PcmSample) null, -12, (byte) -87);
        field_l = null;
    }

    final static SoundPlayback startSamplePlaybackAtRate(PcmSample param0, int param1, byte param2) {
        String stackIn_7_2 = null;
        try {
          if (param2 >= -18) {
            TextHotspotBounds.clearTextHotspotSharedReferences((byte) 24);
          }
          SoundPlayback stackIn_3_0 = EmailValidationError.startPcmPlayback(-23159, PcmSampleStream.createForPlaybackRate(param0, 100, param1));
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var3 = decompiledCaughtException;
          RuntimeException stackIn_6_0 = var3;
          StringBuilder stackIn_6_1 = new StringBuilder().append("jo.B(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param1).append(',').append(param2).append(')').toString());
        }
    }

    TextHotspotBounds(int param0, int param1, int param2, int param3, int param4) {
        this.field_g = param2;
        this.field_e = param4;
        this.field_k = param0;
        this.field_h = param3;
        this.field_i = param1;
    }

    static {
        field_l = "BEST HIGHSCORES";
        field_j = new int[4];
    }
}
