/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MembershipBenefitsResources {
    static SpriteFrameSkin field_d;
    static int field_a;
    static SoundEffect field_b;
    static java.math.BigInteger field_c;
    static String field_e;

    final static LoginIdentifier getAccountEmailIdentifier(boolean param0) {
        if (param0) {
          return new LoginIdentifier(DiskArchiveRequest.getAccountEmailInput((byte) 92), DungeonBuilderInterfaceSupport.shouldIncludeAccountEmailForValidation((byte) -75));
        }
        MembershipBenefitsResources.loadMembershipBenefitsArtwork(-113);
        return new LoginIdentifier(DiskArchiveRequest.getAccountEmailInput((byte) 92), DungeonBuilderInterfaceSupport.shouldIncludeAccountEmailForValidation((byte) -75));
    }

    final static boolean isAppletStartupMarkerSet(java.applet.Applet param0, int param1) {
        try {
          int var5 = 0;
          String var2 = null;
          String var3 = null;
          String[] var4 = null;
          int var6 = 0;
          int var7 = 0;
          boolean stackIn_19_0 = false;
          RuntimeException stackIn_22_0 = null;
          StringBuilder stackIn_22_1 = null;
          String stackIn_23_2 = null;
          Throwable decompiledCaughtException = null;
          Throwable var2_ref = null;
          RuntimeException var2_ref2 = null;
          var7 = DungeonAssault.field_K;
          try {
            if (ProgressUpdateRequest.field_k) {
              return true;
            }
            try {
              if (param1 != 2) {
                field_e = (String) null;
              }
              var2 = "tuhstatbut";
              var3 = (String) (JavaScriptBridge.callWithoutArguments((byte) -21, param0, "getcookies"));
              var4 = RaiderRecruitmentScreen.splitOnCharacter(param1 + 121, ';', var3);
              for (var5 = 0; var4.length > var5; var5++) {
                var6 = var4[var5].indexOf('=');
                if (var6 >= 0 &&
                  var4[var5].substring(0, var6).trim().equals(var2)) {
                  return true;
                }
              }
            } catch (java.lang.Throwable decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var2_ref = decompiledCaughtException;
            }
            stackIn_19_0 = (null != param0.getParameter("tuhstatbut"));
            return stackIn_19_0;
          } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            var2_ref2 = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_22_0 = var2_ref2;
            stackIn_22_1 = new StringBuilder().append("om.B(");
            if (param0 == null) {
              stackIn_23_2 = "null";
            } else {
              stackIn_23_2 = "{...}";
            }
            throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_22_0), ((StringBuilder) (Object) stackIn_22_1).append(stackIn_23_2).append(',').append(param1).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    public static void clearStaticReferences(int param0) {
        field_c = null;
        field_e = null;
        field_b = null;
        int var1 = 99 % ((param0 + 84) / 34);
        field_d = null;
    }

    final static boolean loadMembershipBenefitsArtwork(int param0) {
        int var2 = 0;
        int var1_int = 0;
        RuntimeException var1 = null;
        int var3 = 0;
        RuntimeException decompiledCaughtException = null;
        var3 = DungeonAssault.field_K;
        try {
          if (ArchiveLoadStep.field_j != null) {
            return true;
          }
          if (!RaiderSelectionWidget.field_Z.tryLoadGroupByName(false, "benefits")) {
            return false;
          }
          ArchiveLoadStep.field_j = InsetIconLabelRenderer.loadRgbSpriteByName(RaiderSelectionWidget.field_Z, "benefits", 11091, "members_benefits_borders");
          DungeonWidget.field_s = InsetIconLabelRenderer.loadRgbSpriteByName(RaiderSelectionWidget.field_Z, "benefits", 11091, "members_benefits_price");
          var1_int = -103 / ((param0 - 15) / 37);
          DungeonTraversalAndSoundSupport.field_a = InsetIconLabelRenderer.loadRgbSpriteByName(RaiderSelectionWidget.field_Z, "benefits", 11091, "members_benefits_logo");
          RaidPresentationResources.field_Gb = new RgbSprite[4];
          RaidPresentationResources.field_Gb[0] = HostedAppletResources.loadArchiveImageAsRgbSprite("", SpriteDecodeBufferCleanup.field_a, "mb_da_thumbs_01.jpg", (byte) 71);
          RaidPresentationResources.field_Gb[1] = HostedAppletResources.loadArchiveImageAsRgbSprite("", SpriteDecodeBufferCleanup.field_a, "mb_da_thumbs_02.jpg", (byte) 71);
          RaidPresentationResources.field_Gb[2] = HostedAppletResources.loadArchiveImageAsRgbSprite("", SpriteDecodeBufferCleanup.field_a, "mb_da_thumbs_06.jpg", (byte) 71);
          RaidPresentationResources.field_Gb[3] = HostedAppletResources.loadArchiveImageAsRgbSprite("", SpriteDecodeBufferCleanup.field_a, "mb_da_thumbs_05.jpg", (byte) 71);
          for (var2 = RaidPresentationResources.field_Gb.length - 1; var2 >= 0; var2--) {
            RaidPresentationResources.field_Gb[var2].makeTransparentPixelsOpaque();
          }
          GrowableIntArray.setMembershipFrameAndTitle(ArchiveLoadStep.field_j, (byte) 51, RememberedLoginMethod.field_h);
          WeightedLruCache.configureMembershipChoiceFrames(80, 15, 16744576, 40, 5, DungeonWidget.field_s, 2, 40, -2400, IntrusiveNode.field_c, 80);
          DungeonGridDimensions.setMembershipSlideshowSprites(-4, RaidPresentationResources.field_Gb);
          IntrusiveNodeHashTable.setMembershipGameLogo(123, DungeonTraversalAndSoundSupport.field_a);
          return true;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) var1), "om.C(" + param0 + ')');
        }
    }

    static {
        field_c = new java.math.BigInteger("65537");
        field_e = "This incorporeal entity is imbued with dark magic; its glowing red eyes wait to drink in the souls of raiders.<br><br>Defeated raiders permanently lose 2 <%attack>.";
    }
}
