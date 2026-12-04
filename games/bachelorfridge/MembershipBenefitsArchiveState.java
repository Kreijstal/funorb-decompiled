/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MembershipBenefitsArchiveState extends LobbySpectateAndArchiveState {
    static ResourceArchive field_l;
    static int field_m;

    final static void loadStartupFinalFrameSlices(ResourceArchive param0, boolean param1) {
        Sprite var2 = new Sprite(param0.getFileByName((byte) 123, "", "final_frame.jpg"), (java.awt.Component) ((Object) TBomberAnimation.field_y));
        int var3 = var2.field_q;
        int var4 = var2.field_p;
        if (param1) {
          return;
        }
        try {
          BacteriumTimedPoseAnimation.pushRasterState(76);
          ShieldTileAnimation.field_g = new Sprite(var3, 3 * var4 / 4);
          ShieldTileAnimation.field_g.bindAsRenderTarget();
          var2.drawOpaque(0, 0);
          ClanLabelAndArtworkState.field_a = new Sprite(var3, var4 - ShieldTileAnimation.field_g.field_p);
          ClanLabelAndArtworkState.field_a.bindAsRenderTarget();
          var2.drawOpaque(0, -ShieldTileAnimation.field_g.field_p);
          ClanLabelAndArtworkState.field_a.field_u = ShieldTileAnimation.field_g.field_p;
          StartupArchiveState.restoreRasterState(99);
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "sha.B(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final static boolean isActivePrivateChatRecipient(byte param0, String param1) {
        RuntimeException var2 = null;
        CharSequence var3 = null;
        RuntimeException stackIn_14_0 = null;
        StringBuilder stackIn_14_1 = null;
        String stackIn_15_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (!CreatureSpriteRenderer.field_q) {
            return false;
          }
          if (param0 != -24) {
            field_l = (ResourceArchive) null;
          }
          if (ChatComposerState.field_d == 2 &&
            MoveEvent.field_s != null) {
            var3 = (CharSequence) ((Object) param1);
            if (MoveEvent.field_s.equals(HomingMissileSpecial.normalizePlayerName(param0 + 24, var3))) {
              return true;
            }
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_14_0 = var2;
          stackIn_14_1 = new StringBuilder().append("sha.A(").append(param0).append(',');
          if (param1 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_14_0), ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(')').toString());
        }
    }

    public static void releaseStatics(int param0) {
        if (param0 != 3) {
          return;
        }
        field_l = null;
    }

    static {
    }
}
