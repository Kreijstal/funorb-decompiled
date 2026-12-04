/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class GameAssets {
    static StartupArchiveLoadQueue mixedSupport014State0001;
    static String stringState0501;
    static boolean booleanState0176;
    static String stringState0502;
    static String stringState0503;
    static String stringState0504;
    static PcmStreamMixer pcmStreamMixerState0004;
    static long longState0046;
    static int integerState0747;
    static AccountFlowStage mixedSupport004State0004;

    public static void clearAccountAndMatchResultReferences(byte byteArgument1) {
        RuntimeException caughtExceptionLocal1 = null;
        RuntimeException runtimeExceptionLocal2 = null;
        try {
          if (byteArgument1 >= -17) {
            pcmStreamMixerState0004 = (PcmStreamMixer) null;
          }
          mixedSupport004State0004 = null;
          stringState0501 = null;
          stringState0504 = null;
          stringState0503 = null;
          pcmStreamMixerState0004 = null;
          stringState0502 = null;
          mixedSupport014State0001 = null;
          return;
        } catch (java.lang.RuntimeException caughtParameterLocal3) {
          caughtExceptionLocal1 = caughtParameterLocal3;
          runtimeExceptionLocal2 = caughtExceptionLocal1;
          throw ClientException.wrapClientException((Throwable) ((Object) runtimeExceptionLocal2), "sh.C(" + byteArgument1 + ')');
        }
    }

    final static void performAction1494(int integerArgument1) {
        try {
          LocalIdentityAndFriendsPanel.stringState0295 = null;
          TooltipAndAccountSupport.booleanState0222 = false;
          AccountFieldStatusIndicator.integerState0573 = -1;
          ClientException.integerState0142 = -1;
          EmailValidationError.integerState0341 = integerArgument1;
        } catch (RuntimeException runtimeException) {
          throw ClientException.wrapClientException((Throwable) ((Object) runtimeException), "sh.D(" + integerArgument1 + ')');
        }
    }

    final static void groupBucketedFacesByPriority(byte[] byteArrayArgument1, int integerArgument2, int integerArgument3, int[] integerArrayArgument4, int integerArgument5) {
        int previousIntegerLocal1 = 0;
        int previousIntegerLocal2 = 0;
        byte cachedByteLocal3 = 0;
        int cachedIntegerLocal4 = 0;
        int stackIntegerLocal5 = 0;
        RuntimeException stackRuntimeExceptionLocal6 = null;
        StringBuilder stackStringBuilderLocal7 = null;
        String stackStringLocal8 = null;
        StringBuilder stackStringBuilderLocal9 = null;
        String stackStringLocal10 = null;
        RuntimeException caughtExceptionLocal11 = null;
        int integerLocal12 = 0;
        RuntimeException runtimeExceptionLocal13 = null;
        int integerLocal14 = 0;
        int integerLocal15 = 0;
        integerLocal15 = DekoBlokoClient.obfuscationControl ? 1 : 0;
        try {
          integerLocal12 = 0;
          scanLoop1: while (true) {
            if (integerLocal12 < DefaultTextWidgetRenderer.integerArrayState0001.length) {
              integerArgument3 = DefaultTextWidgetRenderer.integerArrayState0001[integerLocal12];
              stackIntegerLocal5 = integerLocal12 << 4;
              if (integerLocal15 != 0) {
                break scanLoop1;
              }
              integerLocal14 = stackIntegerLocal5;
              while (true) {
                previousIntegerLocal1 = integerArgument3;
                integerArgument3--;
                if (0 != previousIntegerLocal1) {
                  previousIntegerLocal2 = integerLocal14;
                  integerLocal14++;
                  integerArgument5 = PlayerNamePrompt.integerArrayState0053[previousIntegerLocal2];
                  cachedByteLocal3 = byteArrayArgument1[integerArgument5];
                  cachedIntegerLocal4 = integerArrayArgument4[cachedByteLocal3];
                  integerArrayArgument4[cachedByteLocal3] = cachedIntegerLocal4 + 1;
                  PlayerNamePrompt.integerArrayState0053[cachedIntegerLocal4] = integerArgument5;
                  continue;
                }
                break;
              }
              integerLocal12++;
              continue scanLoop1;
            }
            stackIntegerLocal5 = integerArgument2;
            break;
          }
          if (stackIntegerLocal5 != -25724) {
            GameAssets.performAction1494(-65);
          }
          return;
        } catch (java.lang.RuntimeException caughtParameterLocal16) {
          caughtExceptionLocal11 = caughtParameterLocal16;
          runtimeExceptionLocal13 = caughtExceptionLocal11;
          stackRuntimeExceptionLocal6 = runtimeExceptionLocal13;
          stackStringBuilderLocal7 = new StringBuilder().append("sh.E(");
          if (byteArrayArgument1 == null) {
            stackStringLocal8 = "null";
          } else {
            stackStringLocal8 = "{...}";
          }
          stackStringBuilderLocal9 = ((StringBuilder) (Object) stackStringBuilderLocal7).append(stackStringLocal8).append(',').append(integerArgument2).append(',').append(integerArgument3).append(',');
          if (integerArrayArgument4 == null) {
            stackStringLocal10 = "null";
          } else {
            stackStringLocal10 = "{...}";
          }
          throw ClientException.wrapClientException((Throwable) ((Object) stackRuntimeExceptionLocal6), ((StringBuilder) (Object) stackStringBuilderLocal9).append(stackStringLocal10).append(',').append(integerArgument5).append(')').toString());
        }
    }

    final static void drawClippedSpriteEdgeGlow(int integerArgument1, int integerArgument2, int integerArgument3, int integerArgument4, int integerArgument5, int integerArgument6, int integerArgument7, RgbSprite rgbSpriteArgument8, int integerArgument9) {
        RuntimeException runtimeException = null;
        int integerLocal2 = 0;
        int integerLocal3 = 0;
        int integerLocal4 = 0;
        RuntimeException stackRuntimeExceptionLocal5 = null;
        StringBuilder stackStringBuilderLocal6 = null;
        String stackStringLocal7 = null;
        RuntimeException caughtExceptionLocal8 = null;
        int integerLocal9;
        int integerLocal10;
        try {
          integerLocal2 = integerArgument4 + (rgbSpriteArgument8.integerState0259 + integerArgument7 - integerArgument1);
          integerLocal3 = integerArgument5 + (integerArgument4 + rgbSpriteArgument8.integerState0259) + integerArgument7;
          if (integerArgument3 != 25547) {
            GameAssets.groupBucketedFacesByPriority((byte[]) null, 13, 74, (int[]) null, -77);
          }
          integerLocal4 = integerArgument9 + rgbSpriteArgument8.integerState0256 + (rgbSpriteArgument8.integerState0255 >> 1);
          SoftwareRaster.intersectClip(integerLocal2, 0, integerLocal3, integerLocal4 + integerArgument6);
          rgbSpriteArgument8.drawAdditive(-1 + integerArgument4, integerArgument9 - 1, integerArgument2);
          rgbSpriteArgument8.drawAdditive(integerArgument4 - 1, integerArgument9 + 1, integerArgument2);
          SoftwareRaster.restoreClip(LoginPanel.integerArrayState0055);
          SoftwareRaster.intersectClip(integerLocal2 + 1, 0, integerLocal3 + 1, integerArgument6 + integerLocal4);
          rgbSpriteArgument8.drawAdditive(integerArgument4 + 1, -1 + integerArgument9, integerArgument2);
          rgbSpriteArgument8.drawAdditive(1 + integerArgument4, integerArgument9 + 1, integerArgument2);
          SoftwareRaster.restoreClip(LoginPanel.integerArrayState0055);
          integerLocal10 = -integerArgument1 - integerArgument7 + integerArgument4 + rgbSpriteArgument8.integerState0259 + rgbSpriteArgument8.integerState0258;
          integerLocal9 = -integerArgument5 + (-integerArgument7 + rgbSpriteArgument8.integerState0258 + rgbSpriteArgument8.integerState0259) + integerArgument4;
          SoftwareRaster.intersectClip(integerLocal9, -integerArgument6 + integerLocal4, integerLocal10, 480);
          rgbSpriteArgument8.drawAdditive(integerArgument4 - 1, -1 + integerArgument9, integerArgument2);
          rgbSpriteArgument8.drawAdditive(integerArgument4 - 1, 1 + integerArgument9, integerArgument2);
          SoftwareRaster.restoreClip(LoginPanel.integerArrayState0055);
          SoftwareRaster.intersectClip(1 + integerLocal9, integerLocal4 - integerArgument6, integerLocal10 + 1, 480);
          rgbSpriteArgument8.drawAdditive(1 + integerArgument4, -1 + integerArgument9, integerArgument2);
          rgbSpriteArgument8.drawAdditive(integerArgument4 + 1, integerArgument9 + 1, integerArgument2);
          SoftwareRaster.restoreClip(LoginPanel.integerArrayState0055);
          return;
        } catch (java.lang.RuntimeException caughtParameterLocal11) {
          caughtExceptionLocal8 = caughtParameterLocal11;
          runtimeException = caughtExceptionLocal8;
          stackRuntimeExceptionLocal5 = runtimeException;
          stackStringBuilderLocal6 = new StringBuilder().append("sh.A(").append(integerArgument1).append(',').append(integerArgument2).append(',').append(integerArgument3).append(',').append(integerArgument4).append(',').append(integerArgument5).append(',').append(integerArgument6).append(',').append(integerArgument7).append(',');
          if (rgbSpriteArgument8 == null) {
            stackStringLocal7 = "null";
          } else {
            stackStringLocal7 = "{...}";
          }
          throw ClientException.wrapClientException((Throwable) ((Object) stackRuntimeExceptionLocal5), ((StringBuilder) (Object) stackStringBuilderLocal6).append(stackStringLocal7).append(',').append(integerArgument9).append(')').toString());
        }
    }

    final static void loadLocalizedGameTextResources(boolean booleanArgument1, ResourceArchive resourceArchiveArgument2) {
        RuntimeException stackRuntimeExceptionLocal1 = null;
        StringBuilder stackStringBuilderLocal2 = null;
        String stackStringLocal3 = null;
        RuntimeException caughtExceptionLocal4 = null;
        byte[] byteArrayLocal5 = null;
        RuntimeException runtimeExceptionLocal6 = null;
        byte[] byteArrayLocal7;
        byte[] byteArrayLocal8;
        byte[] byteArrayLocal9;
        byte[] byteArrayLocal10;
        byte[] byteArrayLocal11;
        byte[] byteArrayLocal12;
        byte[] byteArrayLocal13;
        byte[] byteArrayLocal14;
        byte[] byteArrayLocal15;
        byte[] byteArrayLocal16;
        byte[] byteArrayLocal17;
        byte[] byteArrayLocal18;
        byte[] byteArrayLocal19;
        byte[] byteArrayLocal20;
        byte[] byteArrayLocal21;
        byte[] byteArrayLocal22;
        byte[] byteArrayLocal23;
        byte[] byteArrayLocal24;
        byte[] byteArrayLocal25;
        byte[] byteArrayLocal26;
        byte[] byteArrayLocal27;
        byte[] byteArrayLocal28;
        byte[] byteArrayLocal29;
        byte[] byteArrayLocal30;
        byte[] byteArrayLocal31;
        byte[] byteArrayLocal32;
        byte[] byteArrayLocal33;
        byte[] byteArrayLocal34;
        byte[] byteArrayLocal35;
        byte[] byteArrayLocal36;
        byte[] byteArrayLocal37;
        byte[] byteArrayLocal38;
        byte[] byteArrayLocal39;
        byte[] byteArrayLocal40;
        byte[] byteArrayLocal41;
        byte[] byteArrayLocal42;
        byte[] byteArrayLocal43;
        byte[] byteArrayLocal44;
        byte[] byteArrayLocal45;
        byte[] byteArrayLocal46;
        byte[] byteArrayLocal47;
        byte[] byteArrayLocal48;
        byte[] byteArrayLocal49;
        byte[] byteArrayLocal50;
        byte[] byteArrayLocal51;
        byte[] byteArrayLocal52;
        byte[] byteArrayLocal53;
        byte[] byteArrayLocal54;
        byte[] byteArrayLocal55;
        byte[] byteArrayLocal56;
        byte[] byteArrayLocal57;
        byte[] byteArrayLocal58;
        byte[] byteArrayLocal59;
        byte[] byteArrayLocal60;
        byte[] byteArrayLocal61;
        byte[] byteArrayLocal62;
        byte[] byteArrayLocal63;
        byte[] byteArrayLocal64;
        byte[] byteArrayLocal65;
        byte[] byteArrayLocal66;
        byte[] byteArrayLocal67;
        byte[] byteArrayLocal68;
        byte[] byteArrayLocal69;
        byte[] byteArrayLocal70;
        byte[] byteArrayLocal71;
        byte[] byteArrayLocal72;
        byte[] byteArrayLocal73;
        byte[] byteArrayLocal74;
        byte[] byteArrayLocal75;
        byte[] byteArrayLocal76;
        byte[] byteArrayLocal77;
        byte[] byteArrayLocal78;
        byte[] byteArrayLocal79;
        byte[] byteArrayLocal80;
        byte[] byteArrayLocal81;
        byte[] byteArrayLocal82;
        byte[] byteArrayLocal83;
        byte[] byteArrayLocal84;
        byte[] byteArrayLocal85;
        byte[] byteArrayLocal86;
        byte[] byteArrayLocal87;
        byte[] byteArrayLocal88;
        byte[] byteArrayLocal89;
        byte[] byteArrayLocal90;
        byte[] byteArrayLocal91;
        byte[] byteArrayLocal92;
        byte[] byteArrayLocal93;
        byte[] byteArrayLocal94;
        byte[] byteArrayLocal95;
        byte[] byteArrayLocal96;
        byte[] byteArrayLocal97;
        byte[] byteArrayLocal98;
        byte[] byteArrayLocal99;
        byte[] byteArrayLocal100;
        byte[] byteArrayLocal101;
        byte[] byteArrayLocal102;
        byte[] byteArrayLocal103;
        byte[] byteArrayLocal104;
        byte[] byteArrayLocal105;
        byte[] byteArrayLocal106;
        byte[] byteArrayLocal107;
        byte[] byteArrayLocal108;
        byte[] byteArrayLocal109;
        byte[] byteArrayLocal110;
        byte[] byteArrayLocal111;
        byte[] byteArrayLocal112;
        byte[] byteArrayLocal113;
        byte[] byteArrayLocal114;
        byte[] byteArrayLocal115;
        byte[] byteArrayLocal116;
        byte[] byteArrayLocal117;
        byte[] byteArrayLocal118;
        byte[] byteArrayLocal119;
        byte[] byteArrayLocal120;
        byte[] byteArrayLocal121;
        byte[] byteArrayLocal122;
        byte[] byteArrayLocal123;
        byte[] byteArrayLocal124;
        byte[] byteArrayLocal125;
        byte[] byteArrayLocal126;
        byte[] byteArrayLocal127;
        byte[] byteArrayLocal128;
        byte[] byteArrayLocal129;
        byte[] byteArrayLocal130;
        byte[] byteArrayLocal131;
        byte[] byteArrayLocal132;
        byte[] byteArrayLocal133;
        byte[] byteArrayLocal134;
        byte[] byteArrayLocal135;
        byte[] byteArrayLocal136;
        byte[] byteArrayLocal137;
        byte[] byteArrayLocal138;
        byte[] byteArrayLocal139;
        byte[] byteArrayLocal140;
        byte[] byteArrayLocal141;
        byte[] byteArrayLocal142;
        byte[] byteArrayLocal143;
        byte[] byteArrayLocal144;
        byte[] byteArrayLocal145;
        byte[] byteArrayLocal146;
        byte[] byteArrayLocal147;
        byte[] byteArrayLocal148;
        byte[] byteArrayLocal149;
        byte[] byteArrayLocal150;
        byte[] byteArrayLocal151;
        byte[] byteArrayLocal152;
        byte[] byteArrayLocal153;
        byte[] byteArrayLocal154;
        byte[] byteArrayLocal155;
        byte[] byteArrayLocal156;
        byte[] byteArrayLocal157;
        byte[] byteArrayLocal158;
        byte[] byteArrayLocal159;
        byte[] byteArrayLocal160;
        byte[] byteArrayLocal161;
        byte[] byteArrayLocal162;
        byte[] byteArrayLocal163;
        byte[] byteArrayLocal164;
        byte[] byteArrayLocal165;
        byte[] byteArrayLocal166;
        byte[] byteArrayLocal167;
        byte[] byteArrayLocal168;
        byte[] byteArrayLocal169;
        byte[] byteArrayLocal170;
        byte[] byteArrayLocal171;
        byte[] byteArrayLocal172;
        byte[] byteArrayLocal173;
        byte[] byteArrayLocal174;
        byte[] byteArrayLocal175;
        byte[] byteArrayLocal176;
        byte[] byteArrayLocal177;
        byte[] byteArrayLocal178;
        byte[] byteArrayLocal179;
        byte[] byteArrayLocal180;
        byte[] byteArrayLocal181;
        byte[] byteArrayLocal182;
        byte[] byteArrayLocal183;
        byte[] byteArrayLocal184;
        byte[] byteArrayLocal185;
        byte[] byteArrayLocal186;
        byte[] byteArrayLocal187;
        byte[] byteArrayLocal188;
        byte[] byteArrayLocal189;
        byte[] byteArrayLocal190;
        byte[] byteArrayLocal191;
        byte[] byteArrayLocal192;
        byte[] byteArrayLocal193;
        byte[] byteArrayLocal194;
        byte[] byteArrayLocal195;
        byte[] byteArrayLocal196;
        byte[] byteArrayLocal197;
        byte[] byteArrayLocal198;
        byte[] byteArrayLocal199;
        byte[] byteArrayLocal200;
        byte[] byteArrayLocal201;
        byte[] byteArrayLocal202;
        byte[] byteArrayLocal203;
        byte[] byteArrayLocal204;
        byte[] byteArrayLocal205;
        byte[] byteArrayLocal206;
        byte[] byteArrayLocal207;
        byte[] byteArrayLocal208;
        byte[] byteArrayLocal209;
        byte[] byteArrayLocal210;
        byte[] byteArrayLocal211;
        byte[] byteArrayLocal212;
        byte[] byteArrayLocal213;
        byte[] byteArrayLocal214;
        byte[] byteArrayLocal215;
        byte[] byteArrayLocal216;
        byte[] byteArrayLocal217;
        byte[] byteArrayLocal218;
        byte[] byteArrayLocal219;
        byte[] byteArrayLocal220;
        byte[] byteArrayLocal221;
        byte[] byteArrayLocal222;
        byte[] byteArrayLocal223;
        byte[] byteArrayLocal224;
        byte[] byteArrayLocal225;
        byte[] byteArrayLocal226;
        byte[] byteArrayLocal227;
        byte[] byteArrayLocal228;
        byte[] byteArrayLocal229;
        byte[] byteArrayLocal230;
        byte[] byteArrayLocal231;
        byte[] byteArrayLocal232;
        byte[] byteArrayLocal233;
        byte[] byteArrayLocal234;
        byte[] byteArrayLocal235;
        byte[] byteArrayLocal236;
        byte[] byteArrayLocal237;
        byte[] byteArrayLocal238;
        byte[] byteArrayLocal239;
        byte[] byteArrayLocal240;
        byte[] byteArrayLocal241;
        byte[] byteArrayLocal242;
        byte[] byteArrayLocal243;
        byte[] byteArrayLocal244;
        byte[] byteArrayLocal245;
        byte[] byteArrayLocal246;
        byte[] byteArrayLocal247;
        byte[] byteArrayLocal248;
        byte[] byteArrayLocal249;
        byte[] byteArrayLocal250;
        byte[] byteArrayLocal251;
        byte[] byteArrayLocal252;
        byte[] byteArrayLocal253;
        byte[] byteArrayLocal254;
        byte[] byteArrayLocal255;
        byte[] byteArrayLocal256;
        byte[] byteArrayLocal257;
        byte[] byteArrayLocal258;
        byte[] byteArrayLocal259;
        byte[] byteArrayLocal260;
        byte[] byteArrayLocal261;
        byte[] byteArrayLocal262;
        byte[] byteArrayLocal263;
        byte[] byteArrayLocal264;
        byte[] byteArrayLocal265;
        byte[] byteArrayLocal266;
        try {
          AccountRequestAndQuickChatSupport.resourceArchiveState0014 = resourceArchiveArgument2;
          byteArrayLocal5 = GameTextResources.readNamedGameText(-24, "gamename");
          if (byteArrayLocal5 != null) {
            StandardContentDialog.stringState0425 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal5, 2);
          }
          byteArrayLocal7 = GameTextResources.readNamedGameText(-18, "benefits,0");
          if (null != byteArrayLocal7) {
            QuickChatCategory.stringArrayState0001[0] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal7, 2);
          }
          byteArrayLocal8 = GameTextResources.readNamedGameText(-116, "benefits,1");
          if (null != byteArrayLocal8) {
            QuickChatCategory.stringArrayState0001[1] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal8, 2);
          }
          byteArrayLocal9 = GameTextResources.readNamedGameText(-72, "benefits,2");
          if (null != byteArrayLocal9) {
            QuickChatCategory.stringArrayState0001[2] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal9, 2);
          }
          byteArrayLocal10 = GameTextResources.readNamedGameText(-52, "benefits,3");
          if (byteArrayLocal10 != null) {
            QuickChatCategory.stringArrayState0001[3] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal10, 2);
          }
          byteArrayLocal11 = GameTextResources.readNamedGameText(-30, "benefits,4");
          if (byteArrayLocal11 != null) {
            QuickChatCategory.stringArrayState0001[4] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal11, 2);
          }
          byteArrayLocal12 = GameTextResources.readNamedGameText(-29, "benefits,5");
          if (null != byteArrayLocal12) {
            QuickChatCategory.stringArrayState0001[5] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal12, 2);
          }
          byteArrayLocal13 = GameTextResources.readNamedGameText(-58, "waitingfor_backgrounds");
          if (null != byteArrayLocal13) {
            AlternateUsernameLoginCredentials.stringState0436 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal13, 2);
          }
          byteArrayLocal14 = GameTextResources.readNamedGameText(-68, "loading_backgrounds");
          if (null != byteArrayLocal14) {
            EmailDomainLabelValidator.stringState0192 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal14, 2);
          }
          byteArrayLocal15 = GameTextResources.readNamedGameText(-75, "mp_x_players_wanttodraw");
          if (byteArrayLocal15 != null) {
            SocketFactory.stringState0613 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal15, 2);
          }
          byteArrayLocal16 = GameTextResources.readNamedGameText(-77, "press_esc_to_accept");
          if (byteArrayLocal16 != null) {
            TileSpriteRenderer.stringState0086 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal16, 2);
          }
          byteArrayLocal17 = GameTextResources.readNamedGameText(-112, "keycode_rotateleft");
          if (null != byteArrayLocal17) {
            AsyncUrlDownload.integerState0558 = byteArrayLocal17[0] & 255;
          }
          byteArrayLocal18 = GameTextResources.readNamedGameText(-90, "keycode_rotateright");
          if (null != byteArrayLocal18) {
            GameConnectionStage.integerState0821 = byteArrayLocal18[0] & 255;
          }
          byteArrayLocal19 = GameTextResources.readNamedGameText(-76, "rated_membersonly");
          if (byteArrayLocal19 != null) {
            ByteArrayPoolSupport.stringState0562 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal19, 2);
          }
          byteArrayLocal20 = GameTextResources.readNamedGameText(-97, "staminamode");
          if (null != byteArrayLocal20) {
            AppletNavigationContext.stringState0209 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal20, 2);
          }
          byteArrayLocal21 = GameTextResources.readNamedGameText(-63, "masterchallenge");
          if (byteArrayLocal21 != null) {
            MarkerSliderWidget.stringState0037 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal21, 2);
          }
          byteArrayLocal22 = GameTextResources.readNamedGameText(-54, "challenge_highscores");
          if (null != byteArrayLocal22) {
            MultiplayerRankingResponses.stringState0567 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal22, 2);
          }
          byteArrayLocal23 = GameTextResources.readNamedGameText(-103, "stamina_highscores");
          if (null != byteArrayLocal23) {
            LobbySocialTabs.stringState0028 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal23, 2);
          }
          byteArrayLocal24 = GameTextResources.readNamedGameText(-125, "multiplayer_rankings");
          if (null != byteArrayLocal24) {
            SessionAndPrivateChatState.stringState0542 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal24, 2);
          }
          byteArrayLocal25 = GameTextResources.readNamedGameText(-113, "player");
          if (null != byteArrayLocal25) {
            ClientNoticeAndOverlaySupport.stringState0550 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal25, 2);
          }
          byteArrayLocal26 = GameTextResources.readNamedGameText(-106, "status");
          if (null != byteArrayLocal26) {
            AccountRegistrationPanel.stringState0529 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal26, 2);
          }
          byteArrayLocal27 = GameTextResources.readNamedGameText(-46, "position");
          if (byteArrayLocal27 != null) {
            AppletResizeAndConnectionState.stringState0399 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal27, 2);
          }
          byteArrayLocal28 = GameTextResources.readNamedGameText(-126, "winner");
          if (null != byteArrayLocal28) {
            ReturnedShapeCache.stringState0385 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal28, 2);
          }
          byteArrayLocal29 = GameTextResources.readNamedGameText(-111, "drawn");
          if (byteArrayLocal29 != null) {
            ReturnedShapeCache.stringState0386 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal29, 2);
          }
          byteArrayLocal30 = GameTextResources.readNamedGameText(-78, "playing");
          if (null != byteArrayLocal30) {
            ChatVisibilityAndOptionSupport.stringState0151 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal30, 2);
          }
          byteArrayLocal31 = GameTextResources.readNamedGameText(-116, "resigned");
          if (null != byteArrayLocal31) {
            ClientTextAndPackedDataSupport.stringState0578 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal31, 2);
          }
          byteArrayLocal32 = GameTextResources.readNamedGameText(-119, "left");
          if (null != byteArrayLocal32) {
            PcmPlayerService.stringState0466 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal32, 2);
          }
          byteArrayLocal33 = GameTextResources.readNamedGameText(-108, "defeated");
          if (byteArrayLocal33 != null) {
            PacketBuffer.stringState0631 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal33, 2);
          }
          byteArrayLocal34 = GameTextResources.readNamedGameText(-58, "rematch_request");
          if (byteArrayLocal34 != null) {
            SocketFactory.stringState0612 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal34, 2);
          }
          byteArrayLocal35 = GameTextResources.readNamedGameText(-95, "draw_request");
          if (byteArrayLocal35 != null) {
            MenuSelectionInput.stringState0513 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal35, 2);
          }
          byteArrayLocal36 = GameTextResources.readNamedGameText(-21, "ready");
          if (null != byteArrayLocal36) {
            ClientNoticeAndOverlaySupport.stringState0551 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal36, 2);
          }
          byteArrayLocal37 = GameTextResources.readNamedGameText(-82, "steady");
          if (null != byteArrayLocal37) {
            MusicTrack.stringState0560 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal37, 2);
          }
          byteArrayLocal38 = GameTextResources.readNamedGameText(-80, "total");
          if (byteArrayLocal38 != null) {
            KeyboardInputHandler.stringState0357 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal38, 2);
          }
          byteArrayLocal39 = GameTextResources.readNamedGameText(-31, "settling_score");
          if (byteArrayLocal39 != null) {
            MatchMusicAndLobbyRequests.stringState0530 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal39, 2);
          }
          byteArrayLocal40 = GameTextResources.readNamedGameText(-44, "matching_score");
          if (byteArrayLocal40 != null) {
            ResizableModalDialog.stringState0519 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal40, 2);
          }
          if (booleanArgument1) {
            return;
          }
          byteArrayLocal41 = GameTextResources.readNamedGameText(-42, "eliminate_score");
          if (null != byteArrayLocal41) {
            EmailFormatValidator.stringState0256 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal41, 2);
          }
          byteArrayLocal42 = GameTextResources.readNamedGameText(-51, "simultaneous_bonus");
          if (null != byteArrayLocal42) {
            EmailValidationError.stringState0272 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal42, 2);
          }
          byteArrayLocal43 = GameTextResources.readNamedGameText(-117, "chain_bonus");
          if (byteArrayLocal43 != null) {
            TextFieldValidator.stringState0635 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal43, 2);
          }
          byteArrayLocal44 = GameTextResources.readNamedGameText(-105, "special_item_bonus");
          if (byteArrayLocal44 != null) {
            LinkWidgetPainter.stringState0397 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal44, 2);
          }
          byteArrayLocal45 = GameTextResources.readNamedGameText(-23, "fast_drop_bonus");
          if (null != byteArrayLocal45) {
            RichTextWidget.stringState0449 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal45, 2);
          }
          byteArrayLocal46 = GameTextResources.readNamedGameText(-21, "press_space_or_enter");
          if (byteArrayLocal46 != null) {
            LobbySocialTabs.stringState0029 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal46, 2);
          }
          byteArrayLocal47 = GameTextResources.readNamedGameText(-102, "shape_feedback");
          if (null != byteArrayLocal47) {
            Framebuffer.stringState0154 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal47, 2);
          }
          byteArrayLocal48 = GameTextResources.readNamedGameText(-126, "colours_in_play");
          if (null != byteArrayLocal48) {
            stringState0503 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal48, 2);
          }
          byteArrayLocal49 = GameTextResources.readNamedGameText(-17, "specials_enabled");
          if (byteArrayLocal49 != null) {
            RegistrationAgreementPane.stringState0344 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal49, 2);
          }
          byteArrayLocal50 = GameTextResources.readNamedGameText(-86, "stage_colon");
          if (null != byteArrayLocal50) {
            AlternateUsernameLoginCredentials.stringState0437 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal50, 2);
          }
          byteArrayLocal51 = GameTextResources.readNamedGameText(-127, "theme_colon");
          if (byteArrayLocal51 != null) {
            MatchingFieldValidator.stringState0469 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal51, 2);
          }
          byteArrayLocal52 = GameTextResources.readNamedGameText(-29, "theme_x_strategy");
          if (null != byteArrayLocal52) {
            DekoBlokoClient.stringState0095 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal52, 2);
          }
          byteArrayLocal53 = GameTextResources.readNamedGameText(-65, "hs_theme");
          if (byteArrayLocal53 != null) {
            DefaultTextWidgetRenderer.stringState0002 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal53, 2);
          }
          byteArrayLocal54 = GameTextResources.readNamedGameText(-33, "fruit");
          if (null != byteArrayLocal54) {
            MenuTransitionTimer.stringState0588 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal54, 2);
          }
          byteArrayLocal55 = GameTextResources.readNamedGameText(-90, "animals");
          if (null != byteArrayLocal55) {
            ResizableModalDialog.stringState0520 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal55, 2);
          }
          byteArrayLocal56 = GameTextResources.readNamedGameText(-80, "breakfast");
          if (null != byteArrayLocal56) {
            SessionAndPrivateChatState.stringState0545 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal56, 2);
          }
          byteArrayLocal57 = GameTextResources.readNamedGameText(-111, "bugs");
          if (byteArrayLocal57 != null) {
            ReflectionCheckRequest.stringState0317 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal57, 2);
          }
          byteArrayLocal58 = GameTextResources.readNamedGameText(-24, "flowers");
          if (byteArrayLocal58 != null) {
            NanoFrameTimer.stringState0128 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal58, 2);
          }
          byteArrayLocal59 = GameTextResources.readNamedGameText(-16, "undersea");
          if (byteArrayLocal59 != null) {
            RichTextLayout.stringState0135 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal59, 2);
          }
          byteArrayLocal60 = GameTextResources.readNamedGameText(-21, "city");
          if (byteArrayLocal60 != null) {
            MatchSeedAndInterfaceState.stringState0321 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal60, 2);
          }
          byteArrayLocal61 = GameTextResources.readNamedGameText(-47, "eightbit");
          if (byteArrayLocal61 != null) {
            AccountFieldStatusIndicator.stringState0401 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal61, 2);
          }
          byteArrayLocal62 = GameTextResources.readNamedGameText(-29, "hs_stage");
          if (null != byteArrayLocal62) {
            IntrusiveNodeHashTable.stringState0362 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal62, 2);
          }
          byteArrayLocal63 = GameTextResources.readNamedGameText(-38, "stage_x");
          if (byteArrayLocal63 != null) {
            CheckboxWidget.stringState0126 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal63, 2);
          }
          byteArrayLocal64 = GameTextResources.readNamedGameText(-125, "number_colon_name");
          if (null != byteArrayLocal64) {
            DropTargetWidgetContainer.stringState0252 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal64, 2);
          }
          byteArrayLocal65 = GameTextResources.readNamedGameText(-61, "number_colon");
          if (byteArrayLocal65 != null) {
            DiscardPromptAndLobbyOptions.stringState0315 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal65, 2);
          }
          byteArrayLocal66 = GameTextResources.readNamedGameText(-115, "unlock_masterchallenge_free");
          if (byteArrayLocal66 != null) {
            MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal66, 2);
          }
          byteArrayLocal67 = GameTextResources.readNamedGameText(-18, "unlock_masterchallenge_members");
          if (null != byteArrayLocal67) {
            ChatFilterAndMembershipState.stringState0478 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal67, 2);
          }
          byteArrayLocal68 = GameTextResources.readNamedGameText(-21, "achievement_names,0");
          if (byteArrayLocal68 != null) {
            BufferedSocket.stringArrayState0035[0] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal68, 2);
          }
          byteArrayLocal69 = GameTextResources.readNamedGameText(-30, "achievement_names,1");
          if (byteArrayLocal69 != null) {
            BufferedSocket.stringArrayState0035[1] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal69, 2);
          }
          byteArrayLocal70 = GameTextResources.readNamedGameText(-34, "achievement_names,2");
          if (null != byteArrayLocal70) {
            BufferedSocket.stringArrayState0035[2] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal70, 2);
          }
          byteArrayLocal71 = GameTextResources.readNamedGameText(-59, "achievement_names,3");
          if (null != byteArrayLocal71) {
            BufferedSocket.stringArrayState0035[3] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal71, 2);
          }
          byteArrayLocal72 = GameTextResources.readNamedGameText(-39, "achievement_names,4");
          if (byteArrayLocal72 != null) {
            BufferedSocket.stringArrayState0035[4] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal72, 2);
          }
          byteArrayLocal73 = GameTextResources.readNamedGameText(-123, "achievement_names,5");
          if (byteArrayLocal73 != null) {
            BufferedSocket.stringArrayState0035[5] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal73, 2);
          }
          byteArrayLocal74 = GameTextResources.readNamedGameText(-105, "achievement_names,6");
          if (null != byteArrayLocal74) {
            BufferedSocket.stringArrayState0035[6] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal74, 2);
          }
          byteArrayLocal75 = GameTextResources.readNamedGameText(-119, "achievement_names,7");
          if (null != byteArrayLocal75) {
            BufferedSocket.stringArrayState0035[7] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal75, 2);
          }
          byteArrayLocal76 = GameTextResources.readNamedGameText(-68, "achievement_names,8");
          if (byteArrayLocal76 != null) {
            BufferedSocket.stringArrayState0035[8] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal76, 2);
          }
          byteArrayLocal77 = GameTextResources.readNamedGameText(-51, "achievement_names,9");
          if (byteArrayLocal77 != null) {
            BufferedSocket.stringArrayState0035[9] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal77, 2);
          }
          byteArrayLocal78 = GameTextResources.readNamedGameText(-18, "achievement_names,10");
          if (byteArrayLocal78 != null) {
            BufferedSocket.stringArrayState0035[10] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal78, 2);
          }
          byteArrayLocal79 = GameTextResources.readNamedGameText(-25, "achievement_names,11");
          if (null != byteArrayLocal79) {
            BufferedSocket.stringArrayState0035[11] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal79, 2);
          }
          byteArrayLocal80 = GameTextResources.readNamedGameText(-60, "achievement_names,12");
          if (null != byteArrayLocal80) {
            BufferedSocket.stringArrayState0035[12] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal80, 2);
          }
          byteArrayLocal81 = GameTextResources.readNamedGameText(-105, "achievement_names,13");
          if (null != byteArrayLocal81) {
            BufferedSocket.stringArrayState0035[13] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal81, 2);
          }
          byteArrayLocal82 = GameTextResources.readNamedGameText(-21, "achievement_names,14");
          if (byteArrayLocal82 != null) {
            BufferedSocket.stringArrayState0035[14] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal82, 2);
          }
          byteArrayLocal83 = GameTextResources.readNamedGameText(-119, "achievement_names,15");
          if (null != byteArrayLocal83) {
            BufferedSocket.stringArrayState0035[15] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal83, 2);
          }
          byteArrayLocal84 = GameTextResources.readNamedGameText(-26, "achievement_names,16");
          if (null != byteArrayLocal84) {
            BufferedSocket.stringArrayState0035[16] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal84, 2);
          }
          byteArrayLocal85 = GameTextResources.readNamedGameText(-110, "achievement_names,17");
          if (byteArrayLocal85 != null) {
            BufferedSocket.stringArrayState0035[17] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal85, 2);
          }
          byteArrayLocal86 = GameTextResources.readNamedGameText(-91, "achievement_names,18");
          if (byteArrayLocal86 != null) {
            BufferedSocket.stringArrayState0035[18] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal86, 2);
          }
          byteArrayLocal87 = GameTextResources.readNamedGameText(-30, "achievement_names,19");
          if (null != byteArrayLocal87) {
            BufferedSocket.stringArrayState0035[19] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal87, 2);
          }
          byteArrayLocal88 = GameTextResources.readNamedGameText(-49, "achievement_names,20");
          if (byteArrayLocal88 != null) {
            BufferedSocket.stringArrayState0035[20] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal88, 2);
          }
          byteArrayLocal89 = GameTextResources.readNamedGameText(-79, "achievement_names,21");
          if (null != byteArrayLocal89) {
            BufferedSocket.stringArrayState0035[21] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal89, 2);
          }
          byteArrayLocal90 = GameTextResources.readNamedGameText(-40, "achievement_names,22");
          if (null != byteArrayLocal90) {
            BufferedSocket.stringArrayState0035[22] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal90, 2);
          }
          byteArrayLocal91 = GameTextResources.readNamedGameText(-108, "achievement_names,23");
          if (byteArrayLocal91 != null) {
            BufferedSocket.stringArrayState0035[23] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal91, 2);
          }
          byteArrayLocal92 = GameTextResources.readNamedGameText(-78, "achievement_names,24");
          if (null != byteArrayLocal92) {
            BufferedSocket.stringArrayState0035[24] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal92, 2);
          }
          byteArrayLocal93 = GameTextResources.readNamedGameText(-118, "achievement_names,25");
          if (byteArrayLocal93 != null) {
            BufferedSocket.stringArrayState0035[25] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal93, 2);
          }
          byteArrayLocal94 = GameTextResources.readNamedGameText(-76, "achievement_names,26");
          if (null != byteArrayLocal94) {
            BufferedSocket.stringArrayState0035[26] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal94, 2);
          }
          byteArrayLocal95 = GameTextResources.readNamedGameText(-57, "achievement_names,27");
          if (null != byteArrayLocal95) {
            BufferedSocket.stringArrayState0035[27] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal95, 2);
          }
          byteArrayLocal96 = GameTextResources.readNamedGameText(-118, "achievement_names,28");
          if (byteArrayLocal96 != null) {
            BufferedSocket.stringArrayState0035[28] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal96, 2);
          }
          byteArrayLocal97 = GameTextResources.readNamedGameText(-42, "achievement_names,29");
          if (byteArrayLocal97 != null) {
            BufferedSocket.stringArrayState0035[29] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal97, 2);
          }
          byteArrayLocal98 = GameTextResources.readNamedGameText(-39, "achievement_names,30");
          if (null != byteArrayLocal98) {
            BufferedSocket.stringArrayState0035[30] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal98, 2);
          }
          byteArrayLocal99 = GameTextResources.readNamedGameText(-96, "achievement_criteria,0");
          if (byteArrayLocal99 != null) {
            AchievementsAndQuickChatState.stringArrayState0016[0] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal99, 2);
          }
          byteArrayLocal100 = GameTextResources.readNamedGameText(-40, "achievement_criteria,1");
          if (byteArrayLocal100 != null) {
            AchievementsAndQuickChatState.stringArrayState0016[1] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal100, 2);
          }
          byteArrayLocal101 = GameTextResources.readNamedGameText(-18, "achievement_criteria,2");
          if (byteArrayLocal101 != null) {
            AchievementsAndQuickChatState.stringArrayState0016[2] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal101, 2);
          }
          byteArrayLocal102 = GameTextResources.readNamedGameText(-54, "achievement_criteria,3");
          if (null != byteArrayLocal102) {
            AchievementsAndQuickChatState.stringArrayState0016[3] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal102, 2);
          }
          byteArrayLocal103 = GameTextResources.readNamedGameText(-85, "achievement_criteria,4");
          if (null != byteArrayLocal103) {
            AchievementsAndQuickChatState.stringArrayState0016[4] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal103, 2);
          }
          byteArrayLocal104 = GameTextResources.readNamedGameText(-72, "achievement_criteria,5");
          if (null != byteArrayLocal104) {
            AchievementsAndQuickChatState.stringArrayState0016[5] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal104, 2);
          }
          byteArrayLocal105 = GameTextResources.readNamedGameText(-93, "achievement_criteria,6");
          if (byteArrayLocal105 != null) {
            AchievementsAndQuickChatState.stringArrayState0016[6] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal105, 2);
          }
          byteArrayLocal106 = GameTextResources.readNamedGameText(-88, "achievement_criteria,7");
          if (null != byteArrayLocal106) {
            AchievementsAndQuickChatState.stringArrayState0016[7] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal106, 2);
          }
          byteArrayLocal107 = GameTextResources.readNamedGameText(-128, "achievement_criteria,8");
          if (null != byteArrayLocal107) {
            AchievementsAndQuickChatState.stringArrayState0016[8] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal107, 2);
          }
          byteArrayLocal108 = GameTextResources.readNamedGameText(-117, "achievement_criteria,9");
          if (null != byteArrayLocal108) {
            AchievementsAndQuickChatState.stringArrayState0016[9] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal108, 2);
          }
          byteArrayLocal109 = GameTextResources.readNamedGameText(-75, "achievement_criteria,10");
          if (null != byteArrayLocal109) {
            AchievementsAndQuickChatState.stringArrayState0016[10] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal109, 2);
          }
          byteArrayLocal110 = GameTextResources.readNamedGameText(-86, "achievement_criteria,11");
          if (null != byteArrayLocal110) {
            AchievementsAndQuickChatState.stringArrayState0016[11] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal110, 2);
          }
          byteArrayLocal111 = GameTextResources.readNamedGameText(-94, "achievement_criteria,12");
          if (null != byteArrayLocal111) {
            AchievementsAndQuickChatState.stringArrayState0016[12] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal111, 2);
          }
          byteArrayLocal112 = GameTextResources.readNamedGameText(-40, "achievement_criteria,13");
          if (byteArrayLocal112 != null) {
            AchievementsAndQuickChatState.stringArrayState0016[13] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal112, 2);
          }
          byteArrayLocal113 = GameTextResources.readNamedGameText(-28, "achievement_criteria,14");
          if (byteArrayLocal113 != null) {
            AchievementsAndQuickChatState.stringArrayState0016[14] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal113, 2);
          }
          byteArrayLocal114 = GameTextResources.readNamedGameText(-46, "achievement_criteria,15");
          if (null != byteArrayLocal114) {
            AchievementsAndQuickChatState.stringArrayState0016[15] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal114, 2);
          }
          byteArrayLocal115 = GameTextResources.readNamedGameText(-82, "achievement_criteria,16");
          if (byteArrayLocal115 != null) {
            AchievementsAndQuickChatState.stringArrayState0016[16] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal115, 2);
          }
          byteArrayLocal116 = GameTextResources.readNamedGameText(-61, "achievement_criteria,17");
          if (null != byteArrayLocal116) {
            AchievementsAndQuickChatState.stringArrayState0016[17] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal116, 2);
          }
          byteArrayLocal117 = GameTextResources.readNamedGameText(-87, "achievement_criteria,18");
          if (byteArrayLocal117 != null) {
            AchievementsAndQuickChatState.stringArrayState0016[18] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal117, 2);
          }
          byteArrayLocal118 = GameTextResources.readNamedGameText(-62, "achievement_criteria,19");
          if (byteArrayLocal118 != null) {
            AchievementsAndQuickChatState.stringArrayState0016[19] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal118, 2);
          }
          byteArrayLocal119 = GameTextResources.readNamedGameText(-123, "achievement_criteria,20");
          if (byteArrayLocal119 != null) {
            AchievementsAndQuickChatState.stringArrayState0016[20] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal119, 2);
          }
          byteArrayLocal120 = GameTextResources.readNamedGameText(-97, "achievement_criteria,21");
          if (byteArrayLocal120 != null) {
            AchievementsAndQuickChatState.stringArrayState0016[21] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal120, 2);
          }
          byteArrayLocal121 = GameTextResources.readNamedGameText(-111, "achievement_criteria,22");
          if (null != byteArrayLocal121) {
            AchievementsAndQuickChatState.stringArrayState0016[22] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal121, 2);
          }
          byteArrayLocal122 = GameTextResources.readNamedGameText(-38, "achievement_criteria,23");
          if (byteArrayLocal122 != null) {
            AchievementsAndQuickChatState.stringArrayState0016[23] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal122, 2);
          }
          byteArrayLocal123 = GameTextResources.readNamedGameText(-86, "achievement_criteria,24");
          if (byteArrayLocal123 != null) {
            AchievementsAndQuickChatState.stringArrayState0016[24] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal123, 2);
          }
          byteArrayLocal124 = GameTextResources.readNamedGameText(-51, "achievement_criteria,25");
          if (byteArrayLocal124 != null) {
            AchievementsAndQuickChatState.stringArrayState0016[25] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal124, 2);
          }
          byteArrayLocal125 = GameTextResources.readNamedGameText(-117, "achievement_criteria,26");
          if (byteArrayLocal125 != null) {
            AchievementsAndQuickChatState.stringArrayState0016[26] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal125, 2);
          }
          byteArrayLocal126 = GameTextResources.readNamedGameText(-109, "achievement_criteria,27");
          if (null != byteArrayLocal126) {
            AchievementsAndQuickChatState.stringArrayState0016[27] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal126, 2);
          }
          byteArrayLocal127 = GameTextResources.readNamedGameText(-21, "achievement_criteria,28");
          if (null != byteArrayLocal127) {
            AchievementsAndQuickChatState.stringArrayState0016[28] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal127, 2);
          }
          byteArrayLocal128 = GameTextResources.readNamedGameText(-16, "achievement_criteria,29");
          if (null != byteArrayLocal128) {
            AchievementsAndQuickChatState.stringArrayState0016[29] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal128, 2);
          }
          byteArrayLocal129 = GameTextResources.readNamedGameText(-97, "achievement_criteria,30");
          if (byteArrayLocal129 != null) {
            AchievementsAndQuickChatState.stringArrayState0016[30] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal129, 2);
          }
          byteArrayLocal130 = GameTextResources.readNamedGameText(-68, "gameoptlabels,0");
          if (byteArrayLocal130 != null) {
            NodeHashTable.stringArrayState0045[0] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal130, 2);
          }
          byteArrayLocal131 = GameTextResources.readNamedGameText(-72, "gameoptlabels,1");
          if (null != byteArrayLocal131) {
            NodeHashTable.stringArrayState0045[1] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal131, 2);
          }
          byteArrayLocal132 = GameTextResources.readNamedGameText(-25, "gameoptlabels,2");
          if (null != byteArrayLocal132) {
            NodeHashTable.stringArrayState0045[2] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal132, 2);
          }
          byteArrayLocal133 = GameTextResources.readNamedGameText(-126, "gameoptlabels,3");
          if (null != byteArrayLocal133) {
            NodeHashTable.stringArrayState0045[3] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal133, 2);
          }
          byteArrayLocal134 = GameTextResources.readNamedGameText(-90, "gameoptlabels,4");
          if (byteArrayLocal134 != null) {
            NodeHashTable.stringArrayState0045[4] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal134, 2);
          }
          byteArrayLocal135 = GameTextResources.readNamedGameText(-58, "gameopt_buttonnames,0,0");
          if (null != byteArrayLocal135) {
            MatchOptionsAndSpecialTileArt.stringArrayArrayState0008[0][0] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal135, 2);
          }
          byteArrayLocal136 = GameTextResources.readNamedGameText(-116, "gameopt_buttonnames,0,1");
          if (byteArrayLocal136 != null) {
            MatchOptionsAndSpecialTileArt.stringArrayArrayState0008[0][1] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal136, 2);
          }
          byteArrayLocal137 = GameTextResources.readNamedGameText(-64, "gameopt_buttonnames,1,0");
          if (null != byteArrayLocal137) {
            MatchOptionsAndSpecialTileArt.stringArrayArrayState0008[1][0] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal137, 2);
          }
          byteArrayLocal138 = GameTextResources.readNamedGameText(-104, "gameopt_buttonnames,1,1");
          if (null != byteArrayLocal138) {
            MatchOptionsAndSpecialTileArt.stringArrayArrayState0008[1][1] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal138, 2);
          }
          byteArrayLocal139 = GameTextResources.readNamedGameText(-77, "gameopt_buttonnames,1,2");
          if (null != byteArrayLocal139) {
            MatchOptionsAndSpecialTileArt.stringArrayArrayState0008[1][2] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal139, 2);
          }
          byteArrayLocal140 = GameTextResources.readNamedGameText(-25, "gameopt_buttonnames,1,3");
          if (null != byteArrayLocal140) {
            MatchOptionsAndSpecialTileArt.stringArrayArrayState0008[1][3] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal140, 2);
          }
          byteArrayLocal141 = GameTextResources.readNamedGameText(-37, "gameopt_buttonnames,1,4");
          if (byteArrayLocal141 != null) {
            MatchOptionsAndSpecialTileArt.stringArrayArrayState0008[1][4] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal141, 2);
          }
          byteArrayLocal142 = GameTextResources.readNamedGameText(-105, "gameopt_buttonnames,2,0");
          if (null != byteArrayLocal142) {
            MatchOptionsAndSpecialTileArt.stringArrayArrayState0008[2][0] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal142, 2);
          }
          byteArrayLocal143 = GameTextResources.readNamedGameText(-37, "gameopt_buttonnames,2,1");
          if (byteArrayLocal143 != null) {
            MatchOptionsAndSpecialTileArt.stringArrayArrayState0008[2][1] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal143, 2);
          }
          byteArrayLocal144 = GameTextResources.readNamedGameText(-37, "gameopt_buttonnames,2,2");
          if (byteArrayLocal144 != null) {
            MatchOptionsAndSpecialTileArt.stringArrayArrayState0008[2][2] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal144, 2);
          }
          byteArrayLocal145 = GameTextResources.readNamedGameText(-46, "gameopt_buttonnames,2,3");
          if (null != byteArrayLocal145) {
            MatchOptionsAndSpecialTileArt.stringArrayArrayState0008[2][3] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal145, 2);
          }
          byteArrayLocal146 = GameTextResources.readNamedGameText(-101, "gameopt_buttonnames,2,4");
          if (null != byteArrayLocal146) {
            MatchOptionsAndSpecialTileArt.stringArrayArrayState0008[2][4] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal146, 2);
          }
          byteArrayLocal147 = GameTextResources.readNamedGameText(-50, "gameopt_buttonnames,3,0");
          if (byteArrayLocal147 != null) {
            MatchOptionsAndSpecialTileArt.stringArrayArrayState0008[3][0] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal147, 2);
          }
          byteArrayLocal148 = GameTextResources.readNamedGameText(-106, "gameopt_buttonnames,3,1");
          if (null != byteArrayLocal148) {
            MatchOptionsAndSpecialTileArt.stringArrayArrayState0008[3][1] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal148, 2);
          }
          byteArrayLocal149 = GameTextResources.readNamedGameText(-63, "gameopt_buttonnames,3,2");
          if (null != byteArrayLocal149) {
            MatchOptionsAndSpecialTileArt.stringArrayArrayState0008[3][2] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal149, 2);
          }
          byteArrayLocal150 = GameTextResources.readNamedGameText(-49, "gameopt_buttonnames,3,3");
          if (null != byteArrayLocal150) {
            MatchOptionsAndSpecialTileArt.stringArrayArrayState0008[3][3] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal150, 2);
          }
          byteArrayLocal151 = GameTextResources.readNamedGameText(-79, "gameopt_buttonnames,3,4");
          if (null != byteArrayLocal151) {
            MatchOptionsAndSpecialTileArt.stringArrayArrayState0008[3][4] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal151, 2);
          }
          byteArrayLocal152 = GameTextResources.readNamedGameText(-89, "gameopt_buttonnames,4,0");
          if (byteArrayLocal152 != null) {
            MatchOptionsAndSpecialTileArt.stringArrayArrayState0008[4][0] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal152, 2);
          }
          byteArrayLocal153 = GameTextResources.readNamedGameText(-36, "gameopt_buttonnames,4,1");
          if (byteArrayLocal153 != null) {
            MatchOptionsAndSpecialTileArt.stringArrayArrayState0008[4][1] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal153, 2);
          }
          byteArrayLocal154 = GameTextResources.readNamedGameText(-82, "gameopt_buttonnames,4,2");
          if (null != byteArrayLocal154) {
            MatchOptionsAndSpecialTileArt.stringArrayArrayState0008[4][2] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal154, 2);
          }
          byteArrayLocal155 = GameTextResources.readNamedGameText(-18, "gameopt_buttonnames,4,3");
          if (null != byteArrayLocal155) {
            MatchOptionsAndSpecialTileArt.stringArrayArrayState0008[4][3] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal155, 2);
          }
          byteArrayLocal156 = GameTextResources.readNamedGameText(-121, "gameopt_tooltipnames,0,0");
          if (byteArrayLocal156 != null) {
            IconLabelWidget.stringArrayArrayState0007[0][0] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal156, 2);
          }
          byteArrayLocal157 = GameTextResources.readNamedGameText(-62, "gameopt_tooltipnames,0,1");
          if (null != byteArrayLocal157) {
            IconLabelWidget.stringArrayArrayState0007[0][1] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal157, 2);
          }
          byteArrayLocal158 = GameTextResources.readNamedGameText(-71, "gameopt_tooltipnames,1,0");
          if (byteArrayLocal158 != null) {
            IconLabelWidget.stringArrayArrayState0007[1][0] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal158, 2);
          }
          byteArrayLocal159 = GameTextResources.readNamedGameText(-103, "gameopt_tooltipnames,1,1");
          if (byteArrayLocal159 != null) {
            IconLabelWidget.stringArrayArrayState0007[1][1] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal159, 2);
          }
          byteArrayLocal160 = GameTextResources.readNamedGameText(-38, "gameopt_tooltipnames,1,2");
          if (null != byteArrayLocal160) {
            IconLabelWidget.stringArrayArrayState0007[1][2] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal160, 2);
          }
          byteArrayLocal161 = GameTextResources.readNamedGameText(-123, "gameopt_tooltipnames,1,3");
          if (byteArrayLocal161 != null) {
            IconLabelWidget.stringArrayArrayState0007[1][3] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal161, 2);
          }
          byteArrayLocal162 = GameTextResources.readNamedGameText(-128, "gameopt_tooltipnames,1,4");
          if (null != byteArrayLocal162) {
            IconLabelWidget.stringArrayArrayState0007[1][4] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal162, 2);
          }
          byteArrayLocal163 = GameTextResources.readNamedGameText(-86, "gameopt_tooltipnames,2,0");
          if (byteArrayLocal163 != null) {
            IconLabelWidget.stringArrayArrayState0007[2][0] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal163, 2);
          }
          byteArrayLocal164 = GameTextResources.readNamedGameText(-43, "gameopt_tooltipnames,2,1");
          if (byteArrayLocal164 != null) {
            IconLabelWidget.stringArrayArrayState0007[2][1] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal164, 2);
          }
          byteArrayLocal165 = GameTextResources.readNamedGameText(-107, "gameopt_tooltipnames,2,2");
          if (byteArrayLocal165 != null) {
            IconLabelWidget.stringArrayArrayState0007[2][2] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal165, 2);
          }
          byteArrayLocal166 = GameTextResources.readNamedGameText(-80, "gameopt_tooltipnames,2,3");
          if (byteArrayLocal166 != null) {
            IconLabelWidget.stringArrayArrayState0007[2][3] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal166, 2);
          }
          byteArrayLocal167 = GameTextResources.readNamedGameText(-46, "gameopt_tooltipnames,2,4");
          if (null != byteArrayLocal167) {
            IconLabelWidget.stringArrayArrayState0007[2][4] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal167, 2);
          }
          byteArrayLocal168 = GameTextResources.readNamedGameText(-45, "gameopt_tooltipnames,3,0");
          if (null != byteArrayLocal168) {
            IconLabelWidget.stringArrayArrayState0007[3][0] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal168, 2);
          }
          byteArrayLocal169 = GameTextResources.readNamedGameText(-17, "gameopt_tooltipnames,3,1");
          if (null != byteArrayLocal169) {
            IconLabelWidget.stringArrayArrayState0007[3][1] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal169, 2);
          }
          byteArrayLocal170 = GameTextResources.readNamedGameText(-51, "gameopt_tooltipnames,3,2");
          if (byteArrayLocal170 != null) {
            IconLabelWidget.stringArrayArrayState0007[3][2] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal170, 2);
          }
          byteArrayLocal171 = GameTextResources.readNamedGameText(-83, "gameopt_tooltipnames,3,3");
          if (null != byteArrayLocal171) {
            IconLabelWidget.stringArrayArrayState0007[3][3] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal171, 2);
          }
          byteArrayLocal172 = GameTextResources.readNamedGameText(-118, "gameopt_tooltipnames,3,4");
          if (null != byteArrayLocal172) {
            IconLabelWidget.stringArrayArrayState0007[3][4] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal172, 2);
          }
          byteArrayLocal173 = GameTextResources.readNamedGameText(-79, "gameopt_tooltipnames,4,0");
          if (byteArrayLocal173 != null) {
            IconLabelWidget.stringArrayArrayState0007[4][0] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal173, 2);
          }
          byteArrayLocal174 = GameTextResources.readNamedGameText(-116, "gameopt_tooltipnames,4,1");
          if (byteArrayLocal174 != null) {
            IconLabelWidget.stringArrayArrayState0007[4][1] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal174, 2);
          }
          byteArrayLocal175 = GameTextResources.readNamedGameText(-63, "gameopt_tooltipnames,4,2");
          if (null != byteArrayLocal175) {
            IconLabelWidget.stringArrayArrayState0007[4][2] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal175, 2);
          }
          byteArrayLocal176 = GameTextResources.readNamedGameText(-28, "instructions_titles_thebasics");
          if (byteArrayLocal176 != null) {
            HighscoreTableRequest.stringState0302 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal176, 2);
          }
          byteArrayLocal177 = GameTextResources.readNamedGameText(-46, "instructions_titles_thecontrols");
          if (null != byteArrayLocal177) {
            DisplayNameAndMeshSupport.stringState0559 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal177, 2);
          }
          byteArrayLocal178 = GameTextResources.readNamedGameText(-116, "instructions_titles_thetwist");
          if (byteArrayLocal178 != null) {
            InterfaceSpriteThemeBuilder.stringState0054 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal178, 2);
          }
          byteArrayLocal179 = GameTextResources.readNamedGameText(-58, "instructions_titles_inmultiplayer");
          if (null != byteArrayLocal179) {
            HighscoreTableRequest.stringState0303 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal179, 2);
          }
          byteArrayLocal180 = GameTextResources.readNamedGameText(-94, "instructions_titles_insingleplayer");
          if (null != byteArrayLocal180) {
            LoginCredentialPayload.stringState0185 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal180, 2);
          }
          byteArrayLocal181 = GameTextResources.readNamedGameText(-36, "instructions_titles_specialitems");
          if (null != byteArrayLocal181) {
            GrowableIntArray.stringState0339 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal181, 2);
          }
          byteArrayLocal182 = GameTextResources.readNamedGameText(-28, "instructions_titles_activatingspecialitems");
          if (byteArrayLocal182 != null) {
            LobbyPanelTransitions.stringState0233 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal182, 2);
          }
          byteArrayLocal183 = GameTextResources.readNamedGameText(-89, "instructions_piecesarefalling");
          if (null != byteArrayLocal183) {
            NineSliceSprite.stringState0072 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal183, 2);
          }
          byteArrayLocal184 = GameTextResources.readNamedGameText(-42, "instructions_matchthepieces");
          if (null != byteArrayLocal184) {
            NanoFrameTimer.stringState0129 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal184, 2);
          }
          byteArrayLocal185 = GameTextResources.readNamedGameText(-121, "instructions_machinetransforms");
          if (byteArrayLocal185 != null) {
            ReturnedShape.stringState0474 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal185, 2);
          }
          byteArrayLocal186 = GameTextResources.readNamedGameText(-62, "instructions_clearingsolids");
          if (null != byteArrayLocal186) {
            EditableTextField.stringState0480 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal186, 2);
          }
          byteArrayLocal187 = GameTextResources.readNamedGameText(-52, "instructions_multiplayer_solids");
          if (byteArrayLocal187 != null) {
            FramedAccountTextStyle.stringState0116 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal187, 2);
          }
          byteArrayLocal188 = GameTextResources.readNamedGameText(-69, "instructions_singleplayer_solids");
          if (null != byteArrayLocal188) {
            RootInterfaceState.stringState0019 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal188, 2);
          }
          byteArrayLocal189 = GameTextResources.readNamedGameText(-122, "instructions_wildcard");
          if (null != byteArrayLocal189) {
            SecondaryNodeHashTable.stringState0367 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal189, 2);
          }
          byteArrayLocal190 = GameTextResources.readNamedGameText(-122, "instructions_gettingspecials");
          if (byteArrayLocal190 != null) {
            GameTextResources.stringState0301 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal190, 2);
          }
          byteArrayLocal191 = GameTextResources.readNamedGameText(-33, "instructions_activatingspecials");
          if (byteArrayLocal191 != null) {
            DelegatingCanvas.stringState0123 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal191, 2);
          }
          byteArrayLocal192 = GameTextResources.readNamedGameText(-65, "instructions_multiplayer_specials");
          if (null != byteArrayLocal192) {
            AchievementSubmission.stringState0313 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal192, 2);
          }
          byteArrayLocal193 = GameTextResources.readNamedGameText(-47, "instructions_itemdescriptions,0,0");
          if (byteArrayLocal193 != null) {
            SecondaryNodeHashTable.stringArrayArrayState0006[0][0] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal193, 2);
          }
          byteArrayLocal194 = GameTextResources.readNamedGameText(-17, "instructions_itemdescriptions,0,1");
          if (byteArrayLocal194 != null) {
            SecondaryNodeHashTable.stringArrayArrayState0006[0][1] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal194, 2);
          }
          byteArrayLocal195 = GameTextResources.readNamedGameText(-98, "instructions_itemdescriptions,1,0");
          if (byteArrayLocal195 != null) {
            SecondaryNodeHashTable.stringArrayArrayState0006[1][0] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal195, 2);
          }
          byteArrayLocal196 = GameTextResources.readNamedGameText(-103, "instructions_itemdescriptions,1,1");
          if (byteArrayLocal196 != null) {
            SecondaryNodeHashTable.stringArrayArrayState0006[1][1] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal196, 2);
          }
          byteArrayLocal197 = GameTextResources.readNamedGameText(-27, "instructions_itemdescriptions,2,0");
          if (null != byteArrayLocal197) {
            SecondaryNodeHashTable.stringArrayArrayState0006[2][0] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal197, 2);
          }
          byteArrayLocal198 = GameTextResources.readNamedGameText(-82, "instructions_itemdescriptions,2,1");
          if (byteArrayLocal198 != null) {
            SecondaryNodeHashTable.stringArrayArrayState0006[2][1] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal198, 2);
          }
          byteArrayLocal199 = GameTextResources.readNamedGameText(-53, "instructions_itemdescriptions,3,0");
          if (byteArrayLocal199 != null) {
            SecondaryNodeHashTable.stringArrayArrayState0006[3][0] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal199, 2);
          }
          byteArrayLocal200 = GameTextResources.readNamedGameText(-128, "instructions_itemdescriptions,3,1");
          if (null != byteArrayLocal200) {
            SecondaryNodeHashTable.stringArrayArrayState0006[3][1] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal200, 2);
          }
          byteArrayLocal201 = GameTextResources.readNamedGameText(-79, "instructions_itemdescriptions,4,0");
          if (byteArrayLocal201 != null) {
            SecondaryNodeHashTable.stringArrayArrayState0006[4][0] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal201, 2);
          }
          byteArrayLocal202 = GameTextResources.readNamedGameText(-123, "instructions_itemdescriptions,4,1");
          if (null != byteArrayLocal202) {
            SecondaryNodeHashTable.stringArrayArrayState0006[4][1] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal202, 2);
          }
          byteArrayLocal203 = GameTextResources.readNamedGameText(-62, "instructions_itemdescriptions,5,0");
          if (byteArrayLocal203 != null) {
            SecondaryNodeHashTable.stringArrayArrayState0006[5][0] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal203, 2);
          }
          byteArrayLocal204 = GameTextResources.readNamedGameText(-60, "instructions_itemdescriptions,5,1");
          if (byteArrayLocal204 != null) {
            SecondaryNodeHashTable.stringArrayArrayState0006[5][1] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal204, 2);
          }
          byteArrayLocal205 = GameTextResources.readNamedGameText(-102, "instructions_itemdescriptions,6,0");
          if (null != byteArrayLocal205) {
            SecondaryNodeHashTable.stringArrayArrayState0006[6][0] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal205, 2);
          }
          byteArrayLocal206 = GameTextResources.readNamedGameText(-55, "instructions_itemdescriptions,6,1");
          if (byteArrayLocal206 != null) {
            SecondaryNodeHashTable.stringArrayArrayState0006[6][1] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal206, 2);
          }
          byteArrayLocal207 = GameTextResources.readNamedGameText(-124, "instructions_controls,0");
          if (null != byteArrayLocal207) {
            GameplayControls.stringArrayState0056[0] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal207, 2);
          }
          byteArrayLocal208 = GameTextResources.readNamedGameText(-92, "instructions_controls,1");
          if (byteArrayLocal208 != null) {
            GameplayControls.stringArrayState0056[1] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal208, 2);
          }
          byteArrayLocal209 = GameTextResources.readNamedGameText(-117, "instructions_controls,2");
          if (byteArrayLocal209 != null) {
            GameplayControls.stringArrayState0056[2] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal209, 2);
          }
          byteArrayLocal210 = GameTextResources.readNamedGameText(-108, "instructions_controls,3");
          if (byteArrayLocal210 != null) {
            GameplayControls.stringArrayState0056[3] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal210, 2);
          }
          byteArrayLocal211 = GameTextResources.readNamedGameText(-61, "instructions_controls,4");
          if (byteArrayLocal211 != null) {
            GameplayControls.stringArrayState0056[4] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal211, 2);
          }
          byteArrayLocal212 = GameTextResources.readNamedGameText(-61, "instructions_controls,5");
          if (null != byteArrayLocal212) {
            GameplayControls.stringArrayState0056[5] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal212, 2);
          }
          byteArrayLocal213 = GameTextResources.readNamedGameText(-31, "instructions_controls,6");
          if (byteArrayLocal213 != null) {
            GameplayControls.stringArrayState0056[6] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal213, 2);
          }
          byteArrayLocal214 = GameTextResources.readNamedGameText(-53, "didyouknow_title");
          if (null != byteArrayLocal214) {
            PopupAndWidgetState.stringState0371 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal214, 2);
          }
          byteArrayLocal215 = GameTextResources.readNamedGameText(-87, "didyouknow,0");
          if (null != byteArrayLocal215) {
            LoginCredentials.tutorialTips[0] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal215, 2);
          }
          byteArrayLocal216 = GameTextResources.readNamedGameText(-89, "didyouknow,1");
          if (byteArrayLocal216 != null) {
            LoginCredentials.tutorialTips[1] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal216, 2);
          }
          byteArrayLocal217 = GameTextResources.readNamedGameText(-112, "didyouknow,2");
          if (null != byteArrayLocal217) {
            LoginCredentials.tutorialTips[2] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal217, 2);
          }
          byteArrayLocal218 = GameTextResources.readNamedGameText(-72, "didyouknow,3");
          if (null != byteArrayLocal218) {
            LoginCredentials.tutorialTips[3] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal218, 2);
          }
          byteArrayLocal219 = GameTextResources.readNamedGameText(-127, "didyouknow,4");
          if (null != byteArrayLocal219) {
            LoginCredentials.tutorialTips[4] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal219, 2);
          }
          byteArrayLocal220 = GameTextResources.readNamedGameText(-32, "didyouknow,5");
          if (byteArrayLocal220 != null) {
            LoginCredentials.tutorialTips[5] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal220, 2);
          }
          byteArrayLocal221 = GameTextResources.readNamedGameText(-116, "didyouknow,6");
          if (null != byteArrayLocal221) {
            LoginCredentials.tutorialTips[6] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal221, 2);
          }
          byteArrayLocal222 = GameTextResources.readNamedGameText(-97, "didyouknow,7");
          if (null != byteArrayLocal222) {
            LoginCredentials.tutorialTips[7] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal222, 2);
          }
          byteArrayLocal223 = GameTextResources.readNamedGameText(-117, "didyouknow,8");
          if (byteArrayLocal223 != null) {
            LoginCredentials.tutorialTips[8] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal223, 2);
          }
          byteArrayLocal224 = GameTextResources.readNamedGameText(-112, "didyouknow,9");
          if (null != byteArrayLocal224) {
            LoginCredentials.tutorialTips[9] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal224, 2);
          }
          byteArrayLocal225 = GameTextResources.readNamedGameText(-99, "didyouknow,10");
          if (null != byteArrayLocal225) {
            LoginCredentials.tutorialTips[10] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal225, 2);
          }
          byteArrayLocal226 = GameTextResources.readNamedGameText(-57, "didyouknow,11");
          if (byteArrayLocal226 != null) {
            LoginCredentials.tutorialTips[11] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal226, 2);
          }
          byteArrayLocal227 = GameTextResources.readNamedGameText(-104, "tutorial,0");
          if (byteArrayLocal227 != null) {
            EditableTextField.stringArrayState0040[0] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal227, 2);
          }
          byteArrayLocal228 = GameTextResources.readNamedGameText(-90, "tutorial,1");
          if (null != byteArrayLocal228) {
            EditableTextField.stringArrayState0040[1] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal228, 2);
          }
          byteArrayLocal229 = GameTextResources.readNamedGameText(-77, "tutorial,2");
          if (null != byteArrayLocal229) {
            EditableTextField.stringArrayState0040[2] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal229, 2);
          }
          byteArrayLocal230 = GameTextResources.readNamedGameText(-76, "tutorial,3");
          if (byteArrayLocal230 != null) {
            EditableTextField.stringArrayState0040[3] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal230, 2);
          }
          byteArrayLocal231 = GameTextResources.readNamedGameText(-97, "to_activate_specials");
          if (null != byteArrayLocal231) {
            WhirlpoolHasher.stringState0443 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal231, 2);
          }
          byteArrayLocal232 = GameTextResources.readNamedGameText(-49, "premultiplayer_tutorial,0");
          if (null != byteArrayLocal232) {
            HighscorePlayerNameEntry.stringArrayState0043[0] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal232, 2);
          }
          byteArrayLocal233 = GameTextResources.readNamedGameText(-42, "premultiplayer_tutorial,1");
          if (byteArrayLocal233 != null) {
            HighscorePlayerNameEntry.stringArrayState0043[1] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal233, 2);
          }
          byteArrayLocal234 = GameTextResources.readNamedGameText(-36, "masterchallengeintro,0");
          if (null != byteArrayLocal234) {
            ByteArrayPoolSupport.stringArrayState0050[0] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal234, 2);
          }
          byteArrayLocal235 = GameTextResources.readNamedGameText(-52, "masterchallengeintro,1");
          if (byteArrayLocal235 != null) {
            ByteArrayPoolSupport.stringArrayState0050[1] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal235, 2);
          }
          byteArrayLocal236 = GameTextResources.readNamedGameText(-78, "showtutorialagain");
          if (byteArrayLocal236 != null) {
            BirthDateInput.stringState0581 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal236, 2);
          }
          byteArrayLocal237 = GameTextResources.readNamedGameText(-83, "challengestrategy,0");
          if (null != byteArrayLocal237) {
            ThemeTips.themeTips[0] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal237, 2);
          }
          byteArrayLocal238 = GameTextResources.readNamedGameText(-39, "challengestrategy,1");
          if (null != byteArrayLocal238) {
            ThemeTips.themeTips[1] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal238, 2);
          }
          byteArrayLocal239 = GameTextResources.readNamedGameText(-73, "challengestrategy,2");
          if (null != byteArrayLocal239) {
            ThemeTips.themeTips[2] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal239, 2);
          }
          byteArrayLocal240 = GameTextResources.readNamedGameText(-75, "challengestrategy,3");
          if (byteArrayLocal240 != null) {
            ThemeTips.themeTips[3] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal240, 2);
          }
          byteArrayLocal241 = GameTextResources.readNamedGameText(-54, "challengestrategy,4");
          if (null != byteArrayLocal241) {
            ThemeTips.themeTips[4] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal241, 2);
          }
          byteArrayLocal242 = GameTextResources.readNamedGameText(-96, "challengestrategy,5");
          if (byteArrayLocal242 != null) {
            ThemeTips.themeTips[5] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal242, 2);
          }
          byteArrayLocal243 = GameTextResources.readNamedGameText(-67, "challengestrategy,6");
          if (null != byteArrayLocal243) {
            ThemeTips.themeTips[6] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal243, 2);
          }
          byteArrayLocal244 = GameTextResources.readNamedGameText(-60, "challengestrategy,7");
          if (null != byteArrayLocal244) {
            ThemeTips.themeTips[7] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal244, 2);
          }
          byteArrayLocal245 = GameTextResources.readNamedGameText(-16, "x_at_once");
          if (null != byteArrayLocal245) {
            LinkWidgetPainter.stringState0395 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal245, 2);
          }
          byteArrayLocal246 = GameTextResources.readNamedGameText(-59, "x_chain");
          if (byteArrayLocal246 != null) {
            BoardArtworkAndLabels.stringState0132 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal246, 2);
          }
          byteArrayLocal247 = GameTextResources.readNamedGameText(-35, "x_shapes");
          if (null != byteArrayLocal247) {
            ByteArrayPoolSupport.stringState0564 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal247, 2);
          }
          byteArrayLocal248 = GameTextResources.readNamedGameText(-95, "start");
          if (null != byteArrayLocal248) {
            MenuSelectionInput.stringState0511 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal248, 2);
          }
          byteArrayLocal249 = GameTextResources.readNamedGameText(-72, "challenge");
          if (null != byteArrayLocal249) {
            ModalDialogHost.stringState0296 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal249, 2);
          }
          byteArrayLocal250 = GameTextResources.readNamedGameText(-89, "new_theme_unlocked");
          if (null != byteArrayLocal250) {
            ValidationStatus.stringState0524 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal250, 2);
          }
          byteArrayLocal251 = GameTextResources.readNamedGameText(-110, "speedup");
          if (byteArrayLocal251 != null) {
            GameBoardSet.stringState0140 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal251, 2);
          }
          byteArrayLocal252 = GameTextResources.readNamedGameText(-61, "panic");
          if (byteArrayLocal252 != null) {
            LobbyActionsAndArtworkSupport.stringState0062 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal252, 2);
          }
          byteArrayLocal253 = GameTextResources.readNamedGameText(-90, "fight");
          if (null != byteArrayLocal253) {
            TextLayout.stringState0083 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal253, 2);
          }
          byteArrayLocal254 = GameTextResources.readNamedGameText(-93, "finish_name");
          if (byteArrayLocal254 != null) {
            AccountRequestAndQuickChatSupport.stringState0409 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal254, 2);
          }
          byteArrayLocal255 = GameTextResources.readNamedGameText(-60, "you_win");
          if (byteArrayLocal255 != null) {
            DisplayNameSelectionPanel.stringState0101 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal255, 2);
          }
          byteArrayLocal256 = GameTextResources.readNamedGameText(-36, "name_wins");
          if (null != byteArrayLocal256) {
            MenuEffectsAndRankingRequests.stringState0176 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal256, 2);
          }
          byteArrayLocal257 = GameTextResources.readNamedGameText(-107, "draw");
          if (null != byteArrayLocal257) {
            DisplayModeController.stringState0479 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal257, 2);
          }
          byteArrayLocal258 = GameTextResources.readNamedGameText(-100, "well_done");
          if (null != byteArrayLocal258) {
            StrongObjectCacheEntry.stringState0546 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal258, 2);
          }
          byteArrayLocal259 = GameTextResources.readNamedGameText(-101, "oh_no");
          if (byteArrayLocal259 != null) {
            StartupArchiveLoadQueue.stringState0070 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal259, 2);
          }
          byteArrayLocal260 = GameTextResources.readNamedGameText(-61, "thefinal");
          if (byteArrayLocal260 != null) {
            ResourceArchive.stringState0286 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal260, 2);
          }
          byteArrayLocal261 = GameTextResources.readNamedGameText(-70, "name_is_out");
          if (null != byteArrayLocal261) {
            DefaultTextWidgetRenderer.stringState0001 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal261, 2);
          }
          byteArrayLocal262 = GameTextResources.readNamedGameText(-40, "main_menu_ticker,0");
          if (null != byteArrayLocal262) {
            StartupArchiveLoadStep.stringArrayState0028[0] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal262, 2);
          }
          byteArrayLocal263 = GameTextResources.readNamedGameText(-59, "main_menu_ticker,1");
          if (null != byteArrayLocal263) {
            StartupArchiveLoadStep.stringArrayState0028[1] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal263, 2);
          }
          byteArrayLocal264 = GameTextResources.readNamedGameText(-34, "main_menu_ticker,2");
          if (null != byteArrayLocal264) {
            StartupArchiveLoadStep.stringArrayState0028[2] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal264, 2);
          }
          byteArrayLocal265 = GameTextResources.readNamedGameText(-87, "main_menu_ticker,3");
          if (null != byteArrayLocal265) {
            StartupArchiveLoadStep.stringArrayState0028[3] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal265, 2);
          }
          byteArrayLocal266 = GameTextResources.readNamedGameText(-101, "devquote");
          if (byteArrayLocal266 != null) {
            StandardContentDialog.stringState0424 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal266, 2);
          }
          AccountRequestAndQuickChatSupport.resourceArchiveState0014 = null;
          return;
        } catch (java.lang.RuntimeException caughtParameterLocal267) {
          caughtExceptionLocal4 = caughtParameterLocal267;
          runtimeExceptionLocal6 = caughtExceptionLocal4;
          stackRuntimeExceptionLocal1 = runtimeExceptionLocal6;
          stackStringBuilderLocal2 = new StringBuilder().append("sh.B(").append(booleanArgument1).append(',');
          if (resourceArchiveArgument2 == null) {
            stackStringLocal3 = "null";
          } else {
            stackStringLocal3 = "{...}";
          }
          throw ClientException.wrapClientException((Throwable) ((Object) stackRuntimeExceptionLocal1), ((StringBuilder) (Object) stackStringBuilderLocal2).append(stackStringLocal3).append(')').toString());
        }
    }

    static {
        stringState0501 = "Drawn";
        stringState0503 = "Colours in play:";
        stringState0502 = "<%0> has dropped out.";
        stringState0504 = "Retry";
    }
}
