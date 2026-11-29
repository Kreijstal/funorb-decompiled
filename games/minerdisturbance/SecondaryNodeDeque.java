/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class SecondaryNodeDeque implements Iterable {
    static Sprite field_d;
    static int field_f;
    static QuickChatParameterType field_a;
    DualLinkNode sentinel;
    static boolean field_b;
    static int field_c;

    final static Sprite buildFirstDecodedRgbOrArgbSprite(int param0) {
        int var5_int = 0;
        int var6 = 0;
        int var1;
        Object var3;
        int[] var5;
        int var7;
        int[] var8;
        int[] var11;
        int[] var13;
        byte[] var16;
        byte[] var17;
        var7 = MinerDisturbance.field_ab;
        var1 = SpriteDecodeWidths.field_b[0] * MusicPatchEnvelope.field_e[0];
        var16 = ClientException.field_b[0];
        if (param0 != 255) {
          field_c = 101;
        }
        if (!ContentTransitionDialog.field_gb[0]) {
          var8 = new int[var1];
          for (var5_int = 0; var1 > var5_int; var5_int++) {
            var8[var5_int] = SavedDataReadRequest.field_p[MineResultsProcessor.bitwiseAnd(255, (int) var16[var5_int])];
          }
          var3 = new Sprite(AccountTextInput.field_c, SpriteAndAccountValidationState.field_a, QuickChatParameterType.field_d[0], EmailLoginCredentials.field_e[0], SpriteDecodeWidths.field_b[0], MusicPatchEnvelope.field_e[0], var8);
        } else {
          var17 = AwtRasterBuffer.field_a[0];
          var13 = new int[var1];
          var11 = var13;
          var5 = var11;
          for (var6 = 0; var6 < var1; var6++) {
            var5[var6] = SpriteState.bitwiseOr(MineResultsProcessor.bitwiseAnd(255, (int) var17[var6]) << 24, SavedDataReadRequest.field_p[MineResultsProcessor.bitwiseAnd((int) var16[var6], 255)]);
          }
          var3 = new ArgbSprite(AccountTextInput.field_c, SpriteAndAccountValidationState.field_a, QuickChatParameterType.field_d[0], EmailLoginCredentials.field_e[0], SpriteDecodeWidths.field_b[0], MusicPatchEnvelope.field_e[0], var13);
        }
        LoginCredentialKind.clearSpriteDecodeBuffers((byte) 40);
        return (Sprite) (var3);
    }

    final DualLinkNode removeFirst(int param0) {
        if (param0 != 609) {
          return (DualLinkNode) null;
        }
        DualLinkNode var2 = this.sentinel.field_t;
        if (var2 == this.sentinel) {
          return null;
        }
        var2.unlinkSecondary((byte) -99);
        return var2;
    }

    final void addLast(byte param0, DualLinkNode param1) {
        try {
          if (null != param1.field_q) {
            param1.unlinkSecondary((byte) -120);
          }
          param1.field_q = this.sentinel.field_q;
          param1.field_t = this.sentinel;
          param1.field_q.field_t = param1;
          if (param0 != -37) {
            this.removeFirst(113);
          }
          param1.field_t.field_q = param1;
        } catch (RuntimeException runtimeException) {
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) runtimeException), "qc.B(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    public final Iterator iterator() {
        return (Iterator) ((Object) new SecondaryNodeDequeIterator(this));
    }

    public static void clearStaticReferences(int param0) {
        if (param0 != 2207) {
          return;
        }
        field_d = null;
        field_a = null;
    }

    private SecondaryNodeDeque() throws Throwable {
        throw new Error();
    }

    static {
        field_f = 0;
        field_a = new QuickChatParameterType(8, 0, 4, 1);
        field_b = true;
        field_c = 65;
    }
}
