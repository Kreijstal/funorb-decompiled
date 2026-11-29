/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class RotatedTrackSpriteFrames {
    static QuickChatParameterType field_e;
    static String field_a;
    static volatile boolean field_c;
    static int field_d;
    static String field_f;
    static int[] field_b;

    public static void clearStaticReferences(int param0) {
        field_b = null;
        if (param0 != -2069072125) {
          return;
        }
        field_a = null;
        field_e = null;
        field_f = null;
    }

    final static void buildRotatedTrackSpriteFrames(int param0) {
        Sprite var1 = null;
        int var2 = 0;
        int var3 = 0;
        int var4 = 0;
        Sprite[] stackIn_5_0 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1_ref = null;
        var4 = TrackController.field_F ? 1 : 0;
        try {
          var1 = TrackTileSprites.tileSprites[39];
          var2 = 40;
          var3 = 0;
          if (param0 != 208) {
            return;
          }
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1_ref = decompiledCaughtException;
          throw LevelGrid.toClientException((Throwable) ((Object) var1_ref), "mj.A(" + param0 + ')');
        }
        stackIn_5_0 = SecondaryNodeQueueWithCursor.field_d;
        try {
          while (stackIn_5_0.length > var3) {
            SecondaryNodeQueueWithCursor.field_d[var3] = new Sprite(var2, var2);
            SecondaryNodeQueueWithCursor.field_d[var3].bindAsRenderTarget();
            var1.drawRotatedAbout(208, 208, var2 << 3, var2 << 3, (int)(0.5 + 16384.0 * (double)var3 / 26.0), 4096);
            var3++;
            stackIn_5_0 = SecondaryNodeQueueWithCursor.field_d;
          }
          ClientRasterAndDialogState.field_b.setAsRasterTarget(-91);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
          decompiledCaughtException = decompiledCaughtParameter1;
          var1_ref = decompiledCaughtException;
          throw LevelGrid.toClientException((Throwable) ((Object) var1_ref), "mj.A(" + param0 + ')');
        }
    }

    static {
        field_a = "This password contains repeated characters, and would be easy to guess";
        field_f = "All";
        field_c = false;
        field_e = new QuickChatParameterType(1, 2, 2, 0);
    }
}
