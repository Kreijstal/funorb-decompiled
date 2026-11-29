/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class ArchiveRequest extends DualLinkNode {
    boolean field_r;
    boolean field_q;
    static int field_o;
    static BitmapFont field_n;
    volatile boolean field_m;
    static LoginRetryAndKeyboardState field_p;

    final static BinaryBitmapFont loadBitmapFontById(byte param0, Archive param1, int param2, int param3, Archive param4) {
        int var5_int = 0;
        RuntimeException var5 = null;
        BinaryBitmapFont stackIn_4_0 = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (!SoundLoadingAndRankingState.decodeSpriteSheetFromArchive(103, param2, param3, param1)) {
            return null;
          }
          var5_int = 50 / ((param0 - 21) / 49);
          stackIn_4_0 = PcmOutputWorker.createDecodedBitmapFont(param4.getFile(param3, 12257, param2), 32223);
          return stackIn_4_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_7_0 = var5;
          stackIn_7_1 = new StringBuilder().append("sk.H(").append(param0).append(',');
          if (param1 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          stackIn_10_1 = ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',').append(param2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw MusicPatch.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(')').toString());
        }
    }

    final static void initializeArchiveServices(int param0, int param1, int param2, PlatformTaskDispatcher param3, int param4, int param5, int param6, int param7, String param8) {
        try {
          LocalizedGameTextLoader.field_a = param2;
          ProxySocketConnector.field_o = param8;
          MenuTextAndArchiveResponseState.field_e = param4;
          NodeHashTableIterator.field_a = param3;
          Bzip2State.field_x = param5;
          NameSuggestionAndMenuLayoutState.field_o = param7;
          if (param0 != -11400) {
            field_o = 5;
          }
          WhirlpoolAndAccountRequestState.field_a = param6;
          IntrusiveDeque.field_a = param1;
          UsernameLoginCredentials.field_c = (ArchiveNetworkClient) ((Object) new SocketArchiveNetworkClient());
          ArchiveDiskAndBenefitsResources.field_d = new DiskCacheWorker(param3);
          PlayfieldHudAndArchiveSupport.field_b = new ArchiveSourceManager(UsernameLoginCredentials.field_c, ArchiveDiskAndBenefitsResources.field_d);
        } catch (RuntimeException runtimeException) {
          throw MusicPatch.wrapClientException((Throwable) ((Object) runtimeException), "sk.F(" + param0 + ',' + param1 + ',' + param2 + ',' + (param3 != null ? "{...}" : "null") + ',' + param4 + ',' + param5 + ',' + param6 + ',' + param7 + ',' + (param8 != null ? "{...}" : "null") + ')');
        }
    }

    final static int getAccountReplyFlagLength(int param0) {
        if (param0 != -9917) {
          field_o = 29;
          return 1;
        }
        return 1;
    }

    abstract int getProgressPercent(byte param0);

    abstract byte[] getData(int param0);

    public static void clearDeclaredStaticReferences(int param0) {
        field_n = null;
        if (param0 >= -78) {
          ArchiveRequest.clearDeclaredStaticReferences(-30);
          field_p = null;
          return;
        }
        field_p = null;
    }

    ArchiveRequest() {
        this.field_m = true;
    }

    static {
        field_o = 0;
        field_p = new LoginRetryAndKeyboardState("email");
    }
}
