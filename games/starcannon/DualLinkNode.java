/*
 * Decompiled by CFR-JS 0.4.0.
 */
class DualLinkNode extends IntrusiveNode {
    static WeaponInstructionsAndLoginMethod field_g;
    DualLinkNode secondaryNext;
    long field_j;
    DualLinkNode secondaryPrevious;
    static volatile int field_i;
    static AccountRequestState field_k;
    static String[] field_h;
    static PcmStreamMixer field_l;

    final static String buildCharacterFilledString(int param0, int param1, char param2) {
        int var4 = 0;
        int var5 = StarCannon.field_A;
        char[] var6 = new char[param0];
        char[] var3 = var6;
        for (var4 = param1; param0 > var4; var4++) {
          var6[var4] = param2;
        }
        return new String(var6);
    }

    final static String decodeCp1252Bytes(int param0, byte[] param1) {
        RuntimeException var2 = null;
        String stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 <= 111) {
            field_h = (String[]) null;
          }
          stackIn_3_0 = ReflectionCheckRequest.decodeCp1252String(0, 83, param1, param1.length);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_6_0 = var2;
          stackIn_6_1 = new StringBuilder().append("uh.RB(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    public static void clearStaticReferences(byte param0) {
        int var1 = -50 % ((param0 - 2) / 46);
        field_l = null;
        field_k = null;
        field_g = null;
        field_h = null;
    }

    final static Sprite createFirstDecodedRgbSprite(byte param0) {
        int var4_int = 0;
        int var5 = StarCannon.field_A;
        int var1 = AsyncUrlDownload.field_d[0] * CheckBoxWidget.field_C[0];
        byte[] var2 = FullscreenAndMenuSpriteState.field_c[0];
        int[] var3 = new int[var1];
        for (var4_int = 0; var1 > var4_int; var4_int++) {
          var3[var4_int] = ArchiveDataAndUnreadMessageState.field_g[StatefulWidgetTheme.bitwiseAnd(255, (int) var2[var4_int])];
        }
        Sprite var4 = new Sprite(BufferedRandomAccessFile.field_m, SpriteButtonRenderer.field_w, DialogFrameAndLogoTiming.field_d[0], ModalDialog.field_H[0], AsyncUrlDownload.field_d[0], CheckBoxWidget.field_C[0], var3);
        if (param0 >= 2) {
          UsernameAndConfirmationResources.clearSpriteDecodeBuffers((byte) -121);
          return var4;
        }
        field_i = 55;
        UsernameAndConfirmationResources.clearSpriteDecodeBuffers((byte) -121);
        return var4;
    }

    protected DualLinkNode() {
    }

    final void unlinkSecondary(int param0) {
        if (this.secondaryPrevious == null) {
          return;
        }
        this.secondaryPrevious.secondaryNext = this.secondaryNext;
        this.secondaryNext.secondaryPrevious = this.secondaryPrevious;
        this.secondaryPrevious = null;
        this.secondaryNext = null;
        if (param0 != -6242) {
          field_h = (String[]) null;
        }
    }

    static {
        field_g = new WeaponInstructionsAndLoginMethod();
        field_i = 0;
    }
}
