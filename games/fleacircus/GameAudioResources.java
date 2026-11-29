/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class GameAudioResources {
    static IntrusiveDeque field_f;
    static String field_b;
    static String field_h;
    static BitmapFont field_e;
    static ResourceArchive field_a;
    static int field_i;
    static int field_d;
    static RgbSprite field_g;
    static RgbSprite field_c;

    final static void resendPendingHighscoreRequests(int param0, int param1) {
        int var3 = 0;
        HighscoreSubmission var4 = null;
        HighscoreTableRequest var5 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        var3 = fleas.field_A ? 1 : 0;
        try {
          if (param1 != 0) {
            field_b = (String) null;
          }
          var4 = (HighscoreSubmission) (MenuControl.field_j.beginForward((byte) 47));
          while (var4 != null) {
            GameSubmissionPackets.writeHighscoreSubmission(param1 ^ -4471, param0, var4);
            var4 = (HighscoreSubmission) (MenuControl.field_j.nextForward((byte) -105));
          }
          var5 = (HighscoreTableRequest) (ResizableModalDialog.field_S.beginForward((byte) 47));
          while (var5 != null) {
            AccountCreationStage.writeHighscoreTableRequest(-14722, var5, param0);
            var5 = (HighscoreTableRequest) (ResizableModalDialog.field_S.nextForward((byte) -105));
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) var2), "pb.A(" + param0 + ',' + param1 + ')');
        }
    }

    final static void compactFaceDepthBuckets(byte param0) {
        int var2 = 0;
        int var1_int = 0;
        int var3 = 0;
        int var4 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        var4 = fleas.field_A ? 1 : 0;
        try {
          var1_int = LoginProtocolState.field_c[0];
          if (param0 <= 42) {
            return;
          }
          for (var2 = 1; LoginProtocolState.field_c.length > var2; var2++) {
            var3 = LoginProtocolState.field_c[var2];
            ArrayBlockSupport.copyIntRange(DraggableWidgetContainer.field_J, var2 << 4, DraggableWidgetContainer.field_J, var1_int, var3);
            var1_int = var1_int + var3;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) var1), "pb.B(" + param0 + ')');
        }
    }

    public static void clearStaticReferences(byte param0) {
        field_f = null;
        field_a = null;
        field_b = null;
        field_h = null;
        field_g = null;
        field_e = null;
        field_c = null;
        if (param0 >= -80) {
          field_c = (RgbSprite) null;
        }
    }

    static {
        field_b = "Creating your account";
        field_d = 0;
        field_h = "Tiles you can place";
        field_i = 100;
        field_f = new IntrusiveDeque();
    }
}
