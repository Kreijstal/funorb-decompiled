/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ChatMessage {
    private boolean field_b;
    static PcmSampleStream field_d;
    private int field_e;
    private long field_j;
    static int[] field_f;
    private String field_h;
    static int field_a;
    int[] field_l;
    int field_k;
    int field_g;
    String field_c;
    int field_i;

    final int getChatMessageRetentionPriority(int param0) {
        if (param0 != 2147483647) {
          this.field_k = 45;
        }
        if (this.field_b) {
          return 2;
        }
        if (this.field_i != 2) {
          if (~this.field_j == ~RichTextLayout.field_e) {
            return 1;
          }
          if (2 != VineAndMenuLayoutSupport.field_b) {
            return 0;
          }
          if (!CheckboxWidget.hasFriendWithName((byte) 119, this.field_h)) {
            return 0;
          }
          return 1;
        }
        if (this.field_e > 0) {
          return 2;
        }
        if (~this.field_j == ~RichTextLayout.field_e) {
          return 1;
        }
        if (2 != VineAndMenuLayoutSupport.field_b) {
          return 0;
        }
        if (CheckboxWidget.hasFriendWithName((byte) 119, this.field_h)) {
          return 1;
        }
        return 0;
    }

    final static int getNearestClimbPointDistanceSquared(int param0, int param1, int param2) {
        int var3_int = 0;
        RuntimeException var3 = null;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int stackIn_3_0 = 0;
        int stackIn_10_0 = 0;
        RuntimeException decompiledCaughtException = null;
        var7 = MonkeyPuzzle2.field_F ? 1 : 0;
        try {
          var3_int = 2147483647;
          var4 = 0;
          if (param0 != 1) {
            stackIn_3_0 = -108;
            return stackIn_3_0;
          }
          while (17 > var4) {
            var5 = -param2 + (int)HuffmanDecoder.field_d[var4].field_e[0];
            var6 = (int)HuffmanDecoder.field_d[var4].field_e[1] - param1;
            if (var5 * var5 + var6 * var6 < var3_int) {
              var3_int = var6 * var6 + var5 * var5;
            }
            var4++;
          }
          stackIn_10_0 = var3_int;
          return stackIn_10_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) var3), "hl.B(" + param0 + ',' + param1 + ',' + param2 + ')');
        }
    }

    final static void openLoginWithDefaultOptions(byte param0, boolean param1) {
        AppletAndLocalizedTextSupport.showLoginDialogWithOptions((byte) 91, false, param1);
        if (param0 == -60) {
          return;
        }
        ChatMessage.getNearestClimbPointDistanceSquared(34, -93, -26);
    }

    public static void clearStaticReferences(int param0) {
        field_d = null;
        field_f = null;
        if (param0 == 2) {
          return;
        }
        ChatMessage.clearStaticReferences(-3);
    }

    final static void showProgressNotice(int param0) {
        int var1 = -60 / ((param0 + 76) / 35);
        VineParticle.field_j.closeAllDialogs(121);
        if (PendingGameProgressWrite.field_f == null) {
          PendingGameProgressWrite.field_f = new ProgressDialog(VineParticle.field_j, TextAccountCredentials.field_i);
        }
        VineParticle.field_j.showDialog((byte) -97, PendingGameProgressWrite.field_f);
    }

    ChatMessage(boolean param0) {
        this.field_e = PcmResampler.field_c;
        this.field_k = ArchiveSourceManager.field_b;
        this.field_g = AccountNameEncodingAndStartupState.field_b;
        if (!param0) {
          this.field_l = null;
        } else {
          this.field_l = QuickChatPhraseArchive.field_e;
        }
        this.field_h = ReflectionCheckRequest.field_h;
        this.field_i = ArchiveConnectionSupport.field_c;
        this.field_j = NetworkGameClient.field_z;
        this.field_b = DisplayMode.field_j;
        this.field_c = AwtRasterBuffer.field_h;
    }

    static {
        field_d = null;
    }
}
