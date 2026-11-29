/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MaskedTextFieldPainter extends BeveledTextFieldPainter {
    static IndexedSprite[] field_z;
    static MusicTrack field_x;
    static StartupMeshMaterial[] field_B;
    static EmailValidationError field_A;
    static IndexedSprite[] field_y;

    final String resolveDisplayText(int param0, UiWidget param1) {
        RuntimeException var3 = null;
        String stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 > -101) {
            MaskedTextFieldPainter.clearStaticReferences((byte) 96);
          }
          stackIn_3_0 = OutgoingClientTraffic.repeatCharacter(param1.field_p.length(), '*', -77);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_6_0 = var3;
          stackIn_6_1 = new StringBuilder().append("dm.M(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    final static String joinText(int param0, CharSequence[] param1) {
        RuntimeException var2 = null;
        String stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != 0) {
            MaskedTextFieldPainter.releaseStartupRasterResources((byte) 87);
          }
          stackIn_3_0 = AsyncUrlDownload.joinTextRange(param1.length, (byte) -33, 0, param1);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_6_0 = var2;
          stackIn_6_1 = new StringBuilder().append("dm.W(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    final static void releaseStartupRasterResources(byte param0) {
        if (param0 < 58) {
          return;
        }
        QuickChatPhraseRepository.field_h = null;
        ModalDialog.field_S = null;
    }

    public static void clearStaticReferences(byte param0) {
        field_A = null;
        if (param0 < -125) {
          field_z = null;
          field_y = null;
          field_x = null;
          field_B = null;
          return;
        }
        MaskedTextFieldPainter.clearStaticReferences((byte) 37);
        field_z = null;
        field_y = null;
        field_x = null;
        field_B = null;
    }

    private MaskedTextFieldPainter(BitmapFont param0, int param1) {
        super(param0, param1);
    }

    final static int pollArchiveConnection(int param0) {
        DisplayMode.field_a.pollArchiveSources(64);
        if (param0 >= -18) {
          return -62;
        }
        if (!Cp1252TextSupport.field_a.pollNetwork(false)) {
          return ResourceArchive.pollArchiveConnection((byte) -95);
        }
        return 0;
    }

    MaskedTextFieldPainter(int param0) {
        this(DualLinkNode.field_i, param0);
    }

    static {
        field_A = new EmailValidationError();
    }
}
