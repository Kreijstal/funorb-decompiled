/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class PendingByteArrayRequest extends IntrusiveNode {
    static String field_l;
    static int field_k;
    static String field_q;
    static LoginCredentials field_n;
    int field_o;
    byte[] field_p;
    static int[] field_m;

    public static void clearByteArrayRequestSupportReferences(int param0) {
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        try {
          if (param0 > -31) {
            PendingByteArrayRequest.clearByteArrayRequestSupportReferences(43);
          }
          field_l = null;
          field_n = null;
          field_m = null;
          field_q = null;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw SavedRasterState.wrapClientException((Throwable) ((Object) var1), "le.A(" + param0 + ')');
        }
    }

    private PendingByteArrayRequest() throws Throwable {
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        try {
          throw new Error();
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw SavedRasterState.wrapClientException((Throwable) ((Object) var1), "le.<init>()");
        }
    }

    final static void loadLocalizedGameText(ResourceArchive param0, int param1) {
        RuntimeException stackIn_309_0 = null;
        StringBuilder stackIn_309_1 = null;
        String stackIn_310_2 = null;
        RuntimeException decompiledCaughtException = null;
        byte[] var2 = null;
        RuntimeException var2_ref = null;
        byte[] var2Lifetime1;
        byte[] var2Lifetime2;
        byte[] var2Lifetime3;
        byte[] var2Lifetime4;
        byte[] var2Lifetime5;
        byte[] var2Lifetime6;
        byte[] var2Lifetime7;
        byte[] var2Lifetime8;
        byte[] var2Lifetime9;
        byte[] var2Lifetime10;
        byte[] var2Lifetime11;
        byte[] var2Lifetime12;
        byte[] var2Lifetime13;
        byte[] var2Lifetime14;
        byte[] var2Lifetime15;
        byte[] var2Lifetime16;
        byte[] var2Lifetime17;
        byte[] var2Lifetime18;
        byte[] var2Lifetime19;
        byte[] var2Lifetime20;
        byte[] var2Lifetime21;
        byte[] var2Lifetime22;
        byte[] var2Lifetime23;
        byte[] var2Lifetime24;
        byte[] var2Lifetime25;
        byte[] var2Lifetime26;
        byte[] var2Lifetime27;
        byte[] var2Lifetime28;
        byte[] var2Lifetime29;
        byte[] var2Lifetime30;
        byte[] var2Lifetime31;
        byte[] var2Lifetime32;
        byte[] var2Lifetime33;
        byte[] var2Lifetime34;
        byte[] var2Lifetime35;
        byte[] var2Lifetime36;
        byte[] var2Lifetime37;
        byte[] var2Lifetime38;
        byte[] var2Lifetime39;
        byte[] var2Lifetime40;
        byte[] var2Lifetime41;
        byte[] var2Lifetime42;
        byte[] var2Lifetime43;
        byte[] var2Lifetime44;
        byte[] var2Lifetime45;
        byte[] var2Lifetime46;
        byte[] var2Lifetime47;
        byte[] var2Lifetime48;
        byte[] var2Lifetime49;
        byte[] var2Lifetime50;
        byte[] var2Lifetime51;
        byte[] var2Lifetime52;
        byte[] var2Lifetime53;
        byte[] var2Lifetime54;
        byte[] var2Lifetime55;
        byte[] var2Lifetime56;
        byte[] var2Lifetime57;
        byte[] var2Lifetime58;
        byte[] var2Lifetime59;
        byte[] var2Lifetime60;
        byte[] var2Lifetime61;
        byte[] var2Lifetime62;
        byte[] var2Lifetime63;
        byte[] var2Lifetime64;
        byte[] var2Lifetime65;
        byte[] var2Lifetime66;
        byte[] var2Lifetime67;
        byte[] var2Lifetime68;
        byte[] var2Lifetime69;
        byte[] var2Lifetime70;
        byte[] var2Lifetime71;
        byte[] var2Lifetime72;
        byte[] var2Lifetime73;
        byte[] var2Lifetime74;
        byte[] var2Lifetime75;
        byte[] var2Lifetime76;
        byte[] var2Lifetime77;
        byte[] var2Lifetime78;
        byte[] var2Lifetime79;
        byte[] var2Lifetime80;
        byte[] var2Lifetime81;
        byte[] var2Lifetime82;
        byte[] var2Lifetime83;
        byte[] var2Lifetime84;
        try {
          SpriteButtonRenderer.field_u = param0;
          var2 = ImageProducerRasterBuffer.readLocalizedGameTextBytes(false, "achievement_names,0");
          if (null != var2) {
            NanoFrameTimer.field_e[0] = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
          }
          var2Lifetime1 = ImageProducerRasterBuffer.readLocalizedGameTextBytes(false, "achievement_names,1");
          if (var2Lifetime1 != null) {
            NanoFrameTimer.field_e[1] = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2Lifetime1);
          }
          var2Lifetime2 = ImageProducerRasterBuffer.readLocalizedGameTextBytes(false, "achievement_names,2");
          if (var2Lifetime2 != null) {
            NanoFrameTimer.field_e[2] = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2Lifetime2);
          }
          var2Lifetime3 = ImageProducerRasterBuffer.readLocalizedGameTextBytes(false, "achievement_names,3");
          if (null != var2Lifetime3) {
            NanoFrameTimer.field_e[3] = GuestPlayConfirmationForm.decodeCp1252Bytes(ClientClock.bitwiseXor(param1, 26949), var2Lifetime3);
          }
          var2Lifetime4 = ImageProducerRasterBuffer.readLocalizedGameTextBytes(false, "achievement_names,4");
          if (null != var2Lifetime4) {
            NanoFrameTimer.field_e[4] = GuestPlayConfirmationForm.decodeCp1252Bytes(param1 - 26949, var2Lifetime4);
          }
          var2Lifetime5 = ImageProducerRasterBuffer.readLocalizedGameTextBytes(false, "achievement_names,5");
          if (var2Lifetime5 != null) {
            NanoFrameTimer.field_e[5] = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2Lifetime5);
          }
          var2Lifetime6 = ImageProducerRasterBuffer.readLocalizedGameTextBytes(false, "achievement_names,6");
          if (null != var2Lifetime6) {
            NanoFrameTimer.field_e[6] = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2Lifetime6);
          }
          var2Lifetime7 = ImageProducerRasterBuffer.readLocalizedGameTextBytes(false, "achievement_names,7");
          if (null != var2Lifetime7) {
            NanoFrameTimer.field_e[7] = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2Lifetime7);
          }
          var2Lifetime8 = ImageProducerRasterBuffer.readLocalizedGameTextBytes(false, "achievement_names,8");
          if (null != var2Lifetime8) {
            NanoFrameTimer.field_e[8] = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2Lifetime8);
          }
          var2Lifetime9 = ImageProducerRasterBuffer.readLocalizedGameTextBytes(false, "achievement_names,9");
          if (null != var2Lifetime9) {
            NanoFrameTimer.field_e[9] = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2Lifetime9);
          }
          var2Lifetime10 = ImageProducerRasterBuffer.readLocalizedGameTextBytes(false, "achievement_names,10");
          if (var2Lifetime10 != null) {
            NanoFrameTimer.field_e[10] = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2Lifetime10);
          }
          var2Lifetime11 = ImageProducerRasterBuffer.readLocalizedGameTextBytes(false, "achievement_names,11");
          if (param1 != 26949) {
            return;
          }
          if (null != var2Lifetime11) {
            NanoFrameTimer.field_e[11] = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2Lifetime11);
          }
          var2Lifetime12 = ImageProducerRasterBuffer.readLocalizedGameTextBytes(false, "achievement_names,12");
          if (var2Lifetime12 != null) {
            NanoFrameTimer.field_e[12] = GuestPlayConfirmationForm.decodeCp1252Bytes(param1 - 26949, var2Lifetime12);
          }
          var2Lifetime13 = ImageProducerRasterBuffer.readLocalizedGameTextBytes(false, "achievement_names,13");
          if (var2Lifetime13 != null) {
            NanoFrameTimer.field_e[13] = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2Lifetime13);
          }
          var2Lifetime14 = ImageProducerRasterBuffer.readLocalizedGameTextBytes(false, "achievement_criteria,0");
          if (null != var2Lifetime14) {
            WidgetThemeAndTooltipStyle.field_t[0] = GuestPlayConfirmationForm.decodeCp1252Bytes(param1 - 26949, var2Lifetime14);
          }
          var2Lifetime15 = ImageProducerRasterBuffer.readLocalizedGameTextBytes(false, "achievement_criteria,1");
          if (null != var2Lifetime15) {
            WidgetThemeAndTooltipStyle.field_t[1] = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2Lifetime15);
          }
          var2Lifetime16 = ImageProducerRasterBuffer.readLocalizedGameTextBytes(false, "achievement_criteria,2");
          if (var2Lifetime16 != null) {
            WidgetThemeAndTooltipStyle.field_t[2] = GuestPlayConfirmationForm.decodeCp1252Bytes(ClientClock.bitwiseXor(param1, 26949), var2Lifetime16);
          }
          var2Lifetime17 = ImageProducerRasterBuffer.readLocalizedGameTextBytes(false, "achievement_criteria,3");
          if (var2Lifetime17 != null) {
            WidgetThemeAndTooltipStyle.field_t[3] = GuestPlayConfirmationForm.decodeCp1252Bytes(ClientClock.bitwiseXor(param1, 26949), var2Lifetime17);
          }
          var2Lifetime18 = ImageProducerRasterBuffer.readLocalizedGameTextBytes(false, "achievement_criteria,4");
          if (var2Lifetime18 != null) {
            WidgetThemeAndTooltipStyle.field_t[4] = GuestPlayConfirmationForm.decodeCp1252Bytes(ClientClock.bitwiseXor(param1, 26949), var2Lifetime18);
          }
          var2Lifetime19 = ImageProducerRasterBuffer.readLocalizedGameTextBytes(false, "achievement_criteria,5");
          if (var2Lifetime19 != null) {
            WidgetThemeAndTooltipStyle.field_t[5] = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2Lifetime19);
          }
          var2Lifetime20 = ImageProducerRasterBuffer.readLocalizedGameTextBytes(false, "achievement_criteria,6");
          if (null != var2Lifetime20) {
            WidgetThemeAndTooltipStyle.field_t[6] = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2Lifetime20);
          }
          var2Lifetime21 = ImageProducerRasterBuffer.readLocalizedGameTextBytes(false, "achievement_criteria,7");
          if (var2Lifetime21 != null) {
            WidgetThemeAndTooltipStyle.field_t[7] = GuestPlayConfirmationForm.decodeCp1252Bytes(param1 - 26949, var2Lifetime21);
          }
          var2Lifetime22 = ImageProducerRasterBuffer.readLocalizedGameTextBytes(false, "achievement_criteria,8");
          if (var2Lifetime22 != null) {
            WidgetThemeAndTooltipStyle.field_t[8] = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2Lifetime22);
          }
          var2Lifetime23 = ImageProducerRasterBuffer.readLocalizedGameTextBytes(false, "achievement_criteria,9");
          if (var2Lifetime23 != null) {
            WidgetThemeAndTooltipStyle.field_t[9] = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2Lifetime23);
          }
          var2Lifetime24 = ImageProducerRasterBuffer.readLocalizedGameTextBytes(false, "achievement_criteria,10");
          if (var2Lifetime24 != null) {
            WidgetThemeAndTooltipStyle.field_t[10] = GuestPlayConfirmationForm.decodeCp1252Bytes(param1 - 26949, var2Lifetime24);
          }
          var2Lifetime25 = ImageProducerRasterBuffer.readLocalizedGameTextBytes(false, "achievement_criteria,11");
          if (var2Lifetime25 != null) {
            WidgetThemeAndTooltipStyle.field_t[11] = GuestPlayConfirmationForm.decodeCp1252Bytes(param1 - 26949, var2Lifetime25);
          }
          var2Lifetime26 = ImageProducerRasterBuffer.readLocalizedGameTextBytes(false, "achievement_criteria,12");
          if (null != var2Lifetime26) {
            WidgetThemeAndTooltipStyle.field_t[12] = GuestPlayConfirmationForm.decodeCp1252Bytes(param1 - 26949, var2Lifetime26);
          }
          var2Lifetime27 = ImageProducerRasterBuffer.readLocalizedGameTextBytes(false, "achievement_criteria,13");
          if (var2Lifetime27 != null) {
            WidgetThemeAndTooltipStyle.field_t[13] = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2Lifetime27);
          }
          var2Lifetime28 = ImageProducerRasterBuffer.readLocalizedGameTextBytes(false, "levelcolonno");
          if (null != var2Lifetime28) {
            DialRenderer.field_d = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2Lifetime28);
          }
          var2Lifetime29 = ImageProducerRasterBuffer.readLocalizedGameTextBytes(false, "gravitywell");
          if (var2Lifetime29 != null) {
            AchievementNotification.field_l = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2Lifetime29);
          }
          var2Lifetime30 = ImageProducerRasterBuffer.readLocalizedGameTextBytes(false, "splitsinto4");
          if (null != var2Lifetime30) {
            WidgetThemeAndTooltipStyle.field_h = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2Lifetime30);
          }
          var2Lifetime31 = ImageProducerRasterBuffer.readLocalizedGameTextBytes(false, "shootsround");
          if (null != var2Lifetime31) {
            PendingProgressReply.field_k = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2Lifetime31);
          }
          var2Lifetime32 = ImageProducerRasterBuffer.readLocalizedGameTextBytes(false, "shoots");
          if (null != var2Lifetime32) {
            RadixParsingSupport.field_b = GuestPlayConfirmationForm.decodeCp1252Bytes(param1 - 26949, var2Lifetime32);
          }
          var2Lifetime33 = ImageProducerRasterBuffer.readLocalizedGameTextBytes(false, "homesin");
          if (null != var2Lifetime33) {
            FrameTimer.field_d = GuestPlayConfirmationForm.decodeCp1252Bytes(param1 ^ 26949, var2Lifetime33);
          }
          var2Lifetime34 = ImageProducerRasterBuffer.readLocalizedGameTextBytes(false, "collectme");
          if (var2Lifetime34 != null) {
            ValidationStatusWidget.field_P = GuestPlayConfirmationForm.decodeCp1252Bytes(param1 - 26949, var2Lifetime34);
          }
          var2Lifetime35 = ImageProducerRasterBuffer.readLocalizedGameTextBytes(false, "musoff");
          if (null != var2Lifetime35) {
            NanoFrameTimer.field_f = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2Lifetime35);
          }
          var2Lifetime36 = ImageProducerRasterBuffer.readLocalizedGameTextBytes(false, "musicspaces");
          if (null != var2Lifetime36) {
            MouseWheelInput.field_f = GuestPlayConfirmationForm.decodeCp1252Bytes(param1 ^ 26949, var2Lifetime36);
          }
          var2Lifetime37 = ImageProducerRasterBuffer.readLocalizedGameTextBytes(false, "sndoff");
          if (var2Lifetime37 != null) {
            MenuAndResultText.field_d = GuestPlayConfirmationForm.decodeCp1252Bytes(param1 ^ 26949, var2Lifetime37);
          }
          var2Lifetime38 = ImageProducerRasterBuffer.readLocalizedGameTextBytes(false, "soundspaces");
          if (var2Lifetime38 != null) {
            HighscoreResponseHandler.field_b = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2Lifetime38);
          }
          var2Lifetime39 = ImageProducerRasterBuffer.readLocalizedGameTextBytes(false, "levelspaces");
          if (null != var2Lifetime39) {
            PcmOutputWorker.field_f = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2Lifetime39);
          }
          var2Lifetime40 = ImageProducerRasterBuffer.readLocalizedGameTextBytes(false, "startlevel");
          if (var2Lifetime40 != null) {
            IconCheckboxRenderer.field_c = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2Lifetime40);
          }
          var2Lifetime41 = ImageProducerRasterBuffer.readLocalizedGameTextBytes(false, "fsoff");
          if (null != var2Lifetime41) {
            AppletPageLauncher.field_b = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2Lifetime41);
          }
          var2Lifetime42 = ImageProducerRasterBuffer.readLocalizedGameTextBytes(false, "achievecaps");
          if (var2Lifetime42 != null) {
            GuestPlayConfirmationForm.decodeCp1252Bytes(param1 - 26949, var2Lifetime42);
          }
          var2Lifetime43 = ImageProducerRasterBuffer.readLocalizedGameTextBytes(false, "achievethisgame");
          if (var2Lifetime43 != null) {
            GuestPlayConfirmationForm.decodeCp1252Bytes(param1 - 26949, var2Lifetime43);
          }
          var2Lifetime44 = ImageProducerRasterBuffer.readLocalizedGameTextBytes(false, "pleasewaitforhs");
          if (null != var2Lifetime44) {
            QuickChatPhraseLoader.field_g = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2Lifetime44);
          }
          var2Lifetime45 = ImageProducerRasterBuffer.readLocalizedGameTextBytes(false, "lastscorecolon");
          if (var2Lifetime45 != null) {
            TextFieldRenderer.field_s = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2Lifetime45);
          }
          var2Lifetime46 = ImageProducerRasterBuffer.readLocalizedGameTextBytes(false, "highscorecaps");
          if (null != var2Lifetime46) {
            GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2Lifetime46);
          }
          var2Lifetime47 = ImageProducerRasterBuffer.readLocalizedGameTextBytes(false, "controls");
          if (null != var2Lifetime47) {
            FlightControlTextAndShipSprites.field_e = GuestPlayConfirmationForm.decodeCp1252Bytes(param1 ^ 26949, var2Lifetime47);
          }
          var2Lifetime48 = ImageProducerRasterBuffer.readLocalizedGameTextBytes(false, "turnship");
          if (null != var2Lifetime48) {
            SliderWidget.field_N = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2Lifetime48);
          }
          var2Lifetime49 = ImageProducerRasterBuffer.readLocalizedGameTextBytes(false, "megalaser");
          if (null != var2Lifetime49) {
            AccountPasswordRules.field_b = GuestPlayConfirmationForm.decodeCp1252Bytes(param1 - 26949, var2Lifetime49);
          }
          var2Lifetime50 = ImageProducerRasterBuffer.readLocalizedGameTextBytes(false, "lightninggun");
          if (null != var2Lifetime50) {
            TextHotspotBounds.field_k = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2Lifetime50);
          }
          var2Lifetime51 = ImageProducerRasterBuffer.readLocalizedGameTextBytes(false, "flamecannon");
          if (null != var2Lifetime51) {
            SliderWidget.field_O = GuestPlayConfirmationForm.decodeCp1252Bytes(param1 ^ 26949, var2Lifetime51);
          }
          var2Lifetime52 = ImageProducerRasterBuffer.readLocalizedGameTextBytes(false, "phoenixdevice");
          if (null != var2Lifetime52) {
            ClientException.field_e = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2Lifetime52);
          }
          var2Lifetime53 = ImageProducerRasterBuffer.readLocalizedGameTextBytes(false, "invunerability");
          if (var2Lifetime53 != null) {
            IndexedSpriteLoader.field_c = GuestPlayConfirmationForm.decodeCp1252Bytes(param1 - 26949, var2Lifetime53);
          }
          var2Lifetime54 = ImageProducerRasterBuffer.readLocalizedGameTextBytes(false, "phaseshield");
          if (var2Lifetime54 != null) {
            CipheredBitPacketBuffer.field_x = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2Lifetime54);
          }
          var2Lifetime55 = ImageProducerRasterBuffer.readLocalizedGameTextBytes(false, "nuke");
          if (null != var2Lifetime55) {
            MembershipOfferArtwork.field_b = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2Lifetime55);
          }
          var2Lifetime56 = ImageProducerRasterBuffer.readLocalizedGameTextBytes(false, "shipshield");
          if (null != var2Lifetime56) {
            LoginInterfaceSupport.field_a = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2Lifetime56);
          }
          var2Lifetime57 = ImageProducerRasterBuffer.readLocalizedGameTextBytes(false, "supercannon");
          if (var2Lifetime57 != null) {
            WhirlpoolHasher.field_e = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2Lifetime57);
          }
          var2Lifetime58 = ImageProducerRasterBuffer.readLocalizedGameTextBytes(false, "ioncannon");
          if (var2Lifetime58 != null) {
            PcmResampler.field_h = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2Lifetime58);
          }
          var2Lifetime59 = ImageProducerRasterBuffer.readLocalizedGameTextBytes(false, "wavegun");
          if (var2Lifetime59 != null) {
            SocketConnector.field_f = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2Lifetime59);
          }
          var2Lifetime60 = ImageProducerRasterBuffer.readLocalizedGameTextBytes(false, "laser");
          if (var2Lifetime60 != null) {
            AccountDialogInput.field_e = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2Lifetime60);
          }
          var2Lifetime61 = ImageProducerRasterBuffer.readLocalizedGameTextBytes(false, "heavycannon");
          if (null != var2Lifetime61) {
            PendingProgressReply.field_l = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2Lifetime61);
          }
          var2Lifetime62 = ImageProducerRasterBuffer.readLocalizedGameTextBytes(false, "bouncegun");
          if (null != var2Lifetime62) {
            PacketBuffer.field_l = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2Lifetime62);
          }
          var2Lifetime63 = ImageProducerRasterBuffer.readLocalizedGameTextBytes(false, "iongun");
          if (var2Lifetime63 != null) {
            AppletPageLauncher.field_a = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2Lifetime63);
          }
          var2Lifetime64 = ImageProducerRasterBuffer.readLocalizedGameTextBytes(false, "trigun");
          if (null != var2Lifetime64) {
            ModalDialogHost.field_A = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2Lifetime64);
          }
          var2Lifetime65 = ImageProducerRasterBuffer.readLocalizedGameTextBytes(false, "instruct2");
          if (null != var2Lifetime65) {
            ValidatedTextField.field_V = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2Lifetime65);
          }
          var2Lifetime66 = ImageProducerRasterBuffer.readLocalizedGameTextBytes(false, "instruct1");
          if (var2Lifetime66 != null) {
            AchievementRecorder.field_c = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2Lifetime66);
          }
          var2Lifetime67 = ImageProducerRasterBuffer.readLocalizedGameTextBytes(false, "instruct0");
          if (null != var2Lifetime67) {
            MouseHandler.field_a = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2Lifetime67);
          }
          var2Lifetime68 = ImageProducerRasterBuffer.readLocalizedGameTextBytes(false, "instructionscaps");
          if (var2Lifetime68 != null) {
            GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2Lifetime68);
          }
          var2Lifetime69 = ImageProducerRasterBuffer.readLocalizedGameTextBytes(false, "currentscore");
          if (var2Lifetime69 != null) {
            CachedArchiveSource.field_l = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2Lifetime69);
          }
          var2Lifetime70 = ImageProducerRasterBuffer.readLocalizedGameTextBytes(false, "currentlevel");
          if (null != var2Lifetime70) {
            GameConnectionSetup.field_d = GuestPlayConfirmationForm.decodeCp1252Bytes(param1 ^ 26949, var2Lifetime70);
          }
          var2Lifetime71 = ImageProducerRasterBuffer.readLocalizedGameTextBytes(false, "continuegame");
          if (var2Lifetime71 != null) {
            AccountUiStep.field_c = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2Lifetime71);
          }
          var2Lifetime72 = ImageProducerRasterBuffer.readLocalizedGameTextBytes(false, "gameending");
          if (var2Lifetime72 != null) {
            EmailLoginCredentials.field_g = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2Lifetime72);
          }
          var2Lifetime73 = ImageProducerRasterBuffer.readLocalizedGameTextBytes(false, "congrats");
          if (var2Lifetime73 != null) {
            TextFieldValidator.field_g = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2Lifetime73);
          }
          var2Lifetime74 = ImageProducerRasterBuffer.readLocalizedGameTextBytes(false, "secs");
          if (null != var2Lifetime74) {
            ConfirmedEmailAvailabilityValidator.field_o = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2Lifetime74);
          }
          var2Lifetime75 = ImageProducerRasterBuffer.readLocalizedGameTextBytes(false, "freegameend");
          if (var2Lifetime75 != null) {
            HuffmanTextDecoder.field_i = GuestPlayConfirmationForm.decodeCp1252Bytes(param1 ^ 26949, var2Lifetime75);
          }
          var2Lifetime76 = ImageProducerRasterBuffer.readLocalizedGameTextBytes(false, "helpthang");
          if (null != var2Lifetime76) {
            DualLinkNode.field_k = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2Lifetime76);
          }
          var2Lifetime77 = ImageProducerRasterBuffer.readLocalizedGameTextBytes(false, "scorecol");
          if (null != var2Lifetime77) {
            FrameTimingHistory.field_f = GuestPlayConfirmationForm.decodeCp1252Bytes(param1 - 26949, var2Lifetime77);
          }
          var2Lifetime78 = ImageProducerRasterBuffer.readLocalizedGameTextBytes(false, "pressesc");
          if (null != var2Lifetime78) {
            CheckboxRenderer.field_f = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2Lifetime78);
          }
          var2Lifetime79 = ImageProducerRasterBuffer.readLocalizedGameTextBytes(false, "achievcaps");
          if (var2Lifetime79 != null) {
            MembershipOfferArtwork.field_a = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2Lifetime79);
          }
          var2Lifetime80 = ImageProducerRasterBuffer.readLocalizedGameTextBytes(false, "scancaps");
          if (var2Lifetime80 != null) {
            AccountValidationStatus.field_i = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2Lifetime80);
          }
          var2Lifetime81 = ImageProducerRasterBuffer.readLocalizedGameTextBytes(false, "anomaly_detected");
          if (var2Lifetime81 != null) {
            CheckboxWidget.field_F = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2Lifetime81);
          }
          var2Lifetime82 = ImageProducerRasterBuffer.readLocalizedGameTextBytes(false, "captions,0");
          if (null != var2Lifetime82) {
            GameConnectionSetup.field_c[0] = GuestPlayConfirmationForm.decodeCp1252Bytes(ClientClock.bitwiseXor(param1, 26949), var2Lifetime82);
          }
          var2Lifetime83 = ImageProducerRasterBuffer.readLocalizedGameTextBytes(false, "captions,1");
          if (var2Lifetime83 != null) {
            GameConnectionSetup.field_c[1] = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2Lifetime83);
          }
          var2Lifetime84 = ImageProducerRasterBuffer.readLocalizedGameTextBytes(false, "captions,2");
          if (var2Lifetime84 != null) {
            GameConnectionSetup.field_c[2] = GuestPlayConfirmationForm.decodeCp1252Bytes(param1 - 26949, var2Lifetime84);
          }
          SpriteButtonRenderer.field_u = null;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          stackIn_309_0 = var2_ref;
          stackIn_309_1 = new StringBuilder().append("le.B(");
          if (param0 == null) {
            stackIn_310_2 = "null";
          } else {
            stackIn_310_2 = "{...}";
          }
          throw SavedRasterState.wrapClientException((Throwable) ((Object) stackIn_309_0), ((StringBuilder) (Object) stackIn_309_1).append(stackIn_310_2).append(',').append(param1).append(')').toString());
        }
    }

    static {
        field_n = null;
        field_l = "Loading fonts";
        field_m = new int[8192];
        field_q = "If you do nothing the game will revert to normal view in <%0> second.";
    }
}
