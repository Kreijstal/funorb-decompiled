/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MembershipOfferUi {
    static String field_a;
    static Sprite field_c;
    static int field_b;

    final static void returnFromAccountCreationToLogin(int param0) {
        String var1 = null;
        if (SoundCache.field_a) {
          if (ModalDialogHost.field_G != null) {
            ModalDialogHost.field_G.closeDialog(3);
          }
          var1 = PendingProgressSubmission.getAccountIdentifierWithFallback((byte) 124);
          PendingProgressQuery.field_r = new LoginPanel(var1, (String) null, true, false, false);
          IsaacRandom.field_d.showDialog((byte) 107, (UiWidget) (AccountDialogState.field_f));
          AccountDialogState.field_f.replaceContent(PendingProgressQuery.field_r, 23143);
          AccountDialogState.field_f.finishResize(3642);
          int var2 = -85 / ((61 - param0) / 57);
          return;
        }
        throw new IllegalStateException();
    }

    final static void drawMembershipTabWithHighlight(boolean param0, int param1, int param2, int param3) {
        int var4;
        if (param3 > -101) {
          return;
        }
        ModalDialog.field_F.draw(param1, param2);
        if (!param0) {
          return;
        }
        var4 = 2 * (ObjectCacheEntry.field_v % ModalDialog.field_F.field_v);
        if (ModalDialog.field_F.field_v <= var4) {
          var4 = -var4 + ModalDialog.field_F.field_v + ModalDialog.field_F.field_v;
        }
        if (var4 < 10) {
          var4 = 10;
        } else {
          if (-40 + ModalDialog.field_F.field_v < var4) {
            var4 = -40 + ModalDialog.field_F.field_v;
          }
        }
        MembershipOfferArtwork.drawClippedSpriteHighlight(30, param2, param1, var4, 80, 0, ModalDialog.field_F, 0, (byte) -102);
    }

    final static long getLoginElapsedMillis(int param0) {
        if (param0 < 124) {
          return 12L;
        }
        return ClientClock.correctedCurrentTimeMillis((byte) -98) - PacketBuffer.field_o;
    }

    public static void clearStaticReferences(byte param0) {
        field_a = null;
        if (param0 != -86) {
          MembershipOfferUi.clearStaticReferences((byte) -52);
          field_c = null;
          return;
        }
        field_c = null;
    }

    static {
        field_a = "to return to the normal view.";
    }
}
