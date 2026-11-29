/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class PcmOutputWorker implements Runnable {
    static IntrusiveDeque field_c;
    PlatformTaskDispatcher field_b;
    volatile PcmPlayerService[] field_a;
    volatile boolean field_e;
    volatile boolean field_f;
    static int field_d;

    public final void run() {
        int var1_int = 0;
        PcmPlayerService var2 = null;
        int var4 = 0;
        int decompiledRegionSelector0 = 0;
        Throwable decompiledCaughtException = null;
        Exception var1 = null;
        Throwable var3 = null;
        Object var5 = null;
        String var6 = null;
        var4 = SolKnight.field_L ? 1 : 0;
        this.field_f = true;
        try {
          try {
            while (!this.field_e) {
              for (var1_int = 0; 2 > var1_int; var1_int++) {
                var2 = this.field_a[var1_int];
                if (var2 != null) {
                  var2.serviceOutput();
                }
              }
              ModalDialogHost.sleepMillis((byte) 18, 10L);
              var5 = (Object) null;
              InputFieldPainterAndLoginFactory.postAwtWakeupEvent(this.field_b, (Object) null, (byte) 106);
            }
            decompiledRegionSelector0 = 0;
          } catch (java.lang.Exception decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var1 = (Exception) (Object) decompiledCaughtException;
            var6 = (String) null;
            ThreePieceFrameSprites.reportClientError((Throwable) ((Object) var1), (String) null, 1);
            decompiledRegionSelector0 = 1;
          }
          if (decompiledRegionSelector0 == 0) {
          } else {
          }
        } catch (java.lang.Throwable decompiledCaughtParameter1) {
          decompiledCaughtException = decompiledCaughtParameter1;
          var3 = decompiledCaughtException;
          this.field_f = false;
          throw PcmOutputWorker.<RuntimeException>throwUnchecked(var3);
        }
        this.field_f = false;
    }

    final static int multiplyFixed16(int param0, int param1, int param2) {
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        if (param2 == 1513551664) {
          var3 = param0 >> 16;
          var4 = 65535 & param0;
          var5 = param1 >> 16;
          var6 = 65535 & param1;
          return (var4 * var6 >> 16) + (param1 * var3 + var4 * var5);
        }
        return -96;
    }

    final static BinaryBitmapFont createDecodedBitmapFont(byte[] param0, int param1) {
        BinaryBitmapFont var2 = null;
        RuntimeException var2_ref = null;
        Object stackIn_2_0 = null;
        BinaryBitmapFont stackIn_6_0 = null;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 == null) {
            stackIn_2_0 = null;
            return (BinaryBitmapFont) (stackIn_2_0);
          }
          if (param1 != 32223) {
            field_d = 21;
          }
          var2 = new BinaryBitmapFont(param0, IndexedSpriteState.field_h, AccountFeedbackAndFrameHistory.field_d, NameSuggestionAndMenuLayoutState.field_l, DisplayMode.field_b, ConnectionLostAndAchievementResources.field_c);
          FullscreenAndAccountMenuResources.clearSpriteDecodeBuffers((byte) -97);
          stackIn_6_0 = var2;
          return stackIn_6_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          stackIn_9_0 = var2_ref;
          stackIn_9_1 = new StringBuilder().append("sb.A(");
          if (param0 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw MusicPatch.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param1).append(')').toString());
        }
    }

    public static void clearStaticReferences(byte param0) {
        field_c = null;
        if (param0 != -90) {
          PcmOutputWorker.clearStaticReferences((byte) -7);
        }
    }

    PcmOutputWorker() {
        this.field_a = new PcmPlayerService[2];
        this.field_e = false;
        this.field_f = false;
    }

    static {
        field_c = new IntrusiveDeque();
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> RuntimeException throwUnchecked(Throwable throwable) throws T {
        throw (T) throwable;
    }
}
