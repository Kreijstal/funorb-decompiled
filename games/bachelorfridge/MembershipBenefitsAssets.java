/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MembershipBenefitsAssets extends LobbySpectateAndArchiveState {
    static String field_l;

    final static void dismissActiveChatContextMenu(int param0) {
        int var1 = -52 % ((-35 - param0) / 52);
        if (null == NetworkGameClient.field_u) {
          QuickChatAndRetryState.field_m = null;
          NetworkGameClient.field_u = null;
          return;
        }
        if (null != NetworkGameClient.field_u.field_g) {
          NetworkGameClient.field_u.field_g.field_t = false;
          QuickChatAndRetryState.field_m = null;
          NetworkGameClient.field_u = null;
          return;
        }
        QuickChatAndRetryState.field_m = null;
        NetworkGameClient.field_u = null;
    }

    final static SocialContactListRow findIgnoredPlayerByName(String param0, int param1) {
        String var2 = null;
        RuntimeException var2_ref = null;
        SocialContactListRow var3 = null;
        String var4 = null;
        int var5 = 0;
        CharSequence var6 = null;
        CharSequence var7 = null;
        Object stackIn_3_0 = null;
        SocialContactListRow stackIn_13_0 = null;
        Object stackIn_18_0 = null;
        RuntimeException stackIn_21_0 = null;
        StringBuilder stackIn_21_1 = null;
        String stackIn_22_2 = null;
        RuntimeException decompiledCaughtException = null;
        var5 = BachelorFridge.field_y;
        try {
          if (HomingMissileSpecial.field_s == null) {
            stackIn_3_0 = null;
            return (SocialContactListRow) (stackIn_3_0);
          }
          var6 = (CharSequence) ((Object) param0);
          var2 = HomingMissileSpecial.normalizePlayerName(0, var6);
          if (var2 == null) {
            var2 = param0;
          }
          var3 = (SocialContactListRow) (HomingMissileSpecial.field_s.findFirstByKey((long)var2.hashCode(), (byte) -87));
          while (true) {
            if (var3 == null) {
              if (param1 < -110) {
                return null;
              }
              MembershipBenefitsAssets.ensureMembershipBenefitsAssetsLoaded(-9);
              stackIn_18_0 = null;
              return (SocialContactListRow) (stackIn_18_0);
            }
            var7 = (CharSequence) ((Object) var3.field_xb);
            var4 = HomingMissileSpecial.normalizePlayerName(0, var7);
            if (var4 == null) {
              var4 = var3.field_xb;
            }
            if (!var4.equals(var2)) {
              var3 = (SocialContactListRow) (HomingMissileSpecial.field_s.findNextWithSameKey((byte) -31));
              continue;
            }
            break;
          }
          stackIn_13_0 = var3;
          return stackIn_13_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          stackIn_21_0 = var2_ref;
          stackIn_21_1 = new StringBuilder().append("di.B(");
          if (param0 == null) {
            stackIn_22_2 = "null";
          } else {
            stackIn_22_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_21_0), ((StringBuilder) (Object) stackIn_21_1).append(stackIn_22_2).append(',').append(param1).append(')').toString());
        }
    }

    final static boolean ensureMembershipBenefitsAssetsLoaded(int param0) {
        if (ChangeCreatureStatOrHealthEffect.field_l != null) {
          return true;
        }
        if (TextureRectangle.field_j.tryLoadGroupByName("benefits", 20637)) {
          ChangeCreatureStatOrHealthEffect.field_l = BoardMessagePanel.loadFirstRgbSpriteByName("benefits", TextureRectangle.field_j, param0 ^ -90, "members_benefits_borders");
          MembershipBenefitsPriceSpriteState.field_c = BoardMessagePanel.loadFirstRgbSpriteByName("benefits", TextureRectangle.field_j, 101, "members_benefits_price");
          MonotonicClientClock.field_c = BoardMessagePanel.loadFirstRgbSpriteByName("benefits", TextureRectangle.field_j, param0 - 167, "members_benefits_logo");
          PlayerContextMenu.field_l = CubicBezierCurve.loadRgbSpriteFramesByName("benefits", "members_benefits_screenshots", TextureRectangle.field_j, param0 - 143);
          EventEffect.configureChatHeaderArtwork(EdgeDetectOperator.field_k, -84, ChangeCreatureStatOrHealthEffect.field_l);
          PointerYAndBoardTileState.configureMembershipPriceBadge(param0, -2400, 40, (byte) -85, MembershipBenefitsPriceSpriteState.field_c, 16744576, 80, 2, LinkTextWidget.field_D, 80, 15);
          ResetAnimation.setMembershipScreenshotFrames(3, PlayerContextMenu.field_l);
          TBomberSpecial.setOptionalLoginArtwork((byte) 94, MonotonicClientClock.field_c);
          return true;
        }
        return false;
    }

    final static void setSoundEffectsVolume(boolean param0, int param1) {
        ActiveSoundEffect var2 = null;
        int var3 = 0;
        boolean stackIn_14_0 = false;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2_ref = null;
        ActiveSoundEffect var2Lifetime1;
        var3 = BachelorFridge.field_y;
        try {
          AnimatedSpriteParticle.field_u = param1;
          if (!param0) {
            return;
          }
          var2 = (ActiveSoundEffect) (SocketConnector.field_d.beginForward((byte) 90));
          while (var2 != null) {
            if (!var2.field_h.isLinked((byte) -106)) {
              var2.unlink(false);
            } else {
              var2.field_i.setVolume(var2.field_f * AnimatedSpriteParticle.field_u + 128 >> 8);
            }
            var2 = (ActiveSoundEffect) (SocketConnector.field_d.nextForward(0));
          }
          if (TileCaptureFlash.field_i != null) {
            var2Lifetime1 = (ActiveSoundEffect) (TileCaptureFlash.field_i.beginForward((byte) 90));
            while (var2Lifetime1 != null) {
              stackIn_14_0 = var2Lifetime1.field_h.isLinked((byte) -106);
              if (stackIn_14_0) {
                var2Lifetime1.field_i.setVolume(var2Lifetime1.field_f * AnimatedSpriteParticle.field_u + 128 >> 8);
              } else {
                var2Lifetime1.unlink(false);
              }
              var2Lifetime1 = (ActiveSoundEffect) (TileCaptureFlash.field_i.nextForward(0));
            }
            return;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) var2_ref), "di.D(" + param0 + ',' + param1 + ')');
        }
    }

    public static void releaseStatics(byte param0) {
        if (param0 != -53) {
          MembershipBenefitsAssets.setSoundEffectsVolume(false, 44);
          field_l = null;
          return;
        }
        field_l = null;
    }

    static {
        field_l = "CONTINUE";
    }
}
