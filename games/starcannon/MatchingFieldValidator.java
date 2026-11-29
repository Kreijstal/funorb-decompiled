/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MatchingFieldValidator extends TextFieldValidator {
    static Sprite field_l;
    private EditableTextField field_n;
    static IntrusiveDeque field_k;
    static int field_m;
    static String field_j;

    final String getValidationMessage(String param0, boolean param1) {
        FieldValidator var3 = null;
        RuntimeException var3_ref = null;
        String stackIn_2_0 = null;
        String stackIn_14_0 = null;
        String stackIn_16_0 = null;
        String stackIn_19_0 = null;
        Object stackIn_21_0 = null;
        RuntimeException stackIn_25_0 = null;
        StringBuilder stackIn_25_1 = null;
        String stackIn_26_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1) {
            stackIn_2_0 = (String) null;
            return stackIn_2_0;
          }
          if (this.field_n instanceof FieldValidatorProvider) {
            var3 = ((FieldValidatorProvider) ((Object) this.field_n)).getFieldValidator(false);
            if (var3 != null) {
              if (var3.getValidationStatus((byte) 12) == PlayfieldEntity.field_x &&
                !param0.equals(this.field_n.field_k)) {
                stackIn_14_0 = AccountValidationResult.field_d;
                return stackIn_14_0;
              }
              stackIn_16_0 = var3.getValidationMessage(26162);
              return stackIn_16_0;
            }
          }
          if (param0.equals(this.field_n.field_k)) {
            stackIn_21_0 = null;
            return (String) (stackIn_21_0);
          }
          stackIn_19_0 = AccountValidationResult.field_d;
          return stackIn_19_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_25_0 = var3_ref;
          stackIn_25_1 = new StringBuilder().append("vb.A(");
          if (param0 == null) {
            stackIn_26_2 = "null";
          } else {
            stackIn_26_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_25_0), ((StringBuilder) (Object) stackIn_25_1).append(stackIn_26_2).append(',').append(param1).append(')').toString());
        }
    }

    MatchingFieldValidator(EditableTextField param0, EditableTextField param1) {
        super(param0);
        RuntimeException runtimeException = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          this.field_n = param1;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_6_0 = runtimeException;
          stackIn_6_1 = new StringBuilder().append("vb.<init>(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          stackIn_10_1 = ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',');
          if (param1 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(')').toString());
        }
    }

    final static void loadLocalizedGameText(ResourceArchive param0, int param1) {
        RuntimeException stackIn_373_0 = null;
        StringBuilder stackIn_373_1 = null;
        String stackIn_374_2 = null;
        RuntimeException decompiledCaughtException = null;
        byte[] var2 = null;
        RuntimeException var2_ref = null;
        int var3 = 0;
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
        byte[] var2Lifetime85;
        byte[] var2Lifetime86;
        byte[] var2Lifetime87;
        byte[] var2Lifetime88;
        byte[] var2Lifetime89;
        byte[] var2Lifetime90;
        byte[] var2Lifetime91;
        byte[] var2Lifetime92;
        byte[] var2Lifetime93;
        byte[] var2Lifetime94;
        byte[] var2Lifetime95;
        byte[] var2Lifetime96;
        byte[] var2Lifetime97;
        byte[] var2Lifetime98;
        byte[] var2Lifetime99;
        byte[] var2Lifetime100;
        byte[] var2Lifetime101;
        byte[] var2Lifetime102;
        var3 = StarCannon.field_A;
        try {
          ArchiveFactoryAndPlayerNameState.field_c = param0;
          var2 = BoundedRandomAccessFile.readLocalizedGameTextBytes("gamename", (byte) -124);
          if (null != var2) {
            GameTitleAndFullscreenText.field_g = DualLinkNode.decodeCp1252Bytes(121, var2);
          }
          var2Lifetime1 = BoundedRandomAccessFile.readLocalizedGameTextBytes("achievement_names,0", (byte) -124);
          if (null != var2Lifetime1) {
            AgeValidator.field_j[0] = DualLinkNode.decodeCp1252Bytes(127, var2Lifetime1);
          }
          var2Lifetime2 = BoundedRandomAccessFile.readLocalizedGameTextBytes("achievement_names,1", (byte) -124);
          if (var2Lifetime2 != null) {
            AgeValidator.field_j[1] = DualLinkNode.decodeCp1252Bytes(FullscreenCountdownAndTooltipState.bitwiseXor(param1, 30856), var2Lifetime2);
          }
          var2Lifetime3 = BoundedRandomAccessFile.readLocalizedGameTextBytes("achievement_names,2", (byte) -124);
          if (null != var2Lifetime3) {
            AgeValidator.field_j[2] = DualLinkNode.decodeCp1252Bytes(126, var2Lifetime3);
          }
          var2Lifetime4 = BoundedRandomAccessFile.readLocalizedGameTextBytes("achievement_names,3", (byte) -124);
          if (var2Lifetime4 != null) {
            AgeValidator.field_j[3] = DualLinkNode.decodeCp1252Bytes(FullscreenCountdownAndTooltipState.bitwiseXor(param1, 30858), var2Lifetime4);
          }
          var2Lifetime5 = BoundedRandomAccessFile.readLocalizedGameTextBytes("achievement_names,4", (byte) -124);
          if (var2Lifetime5 != null) {
            AgeValidator.field_j[4] = DualLinkNode.decodeCp1252Bytes(120, var2Lifetime5);
          }
          var2Lifetime6 = BoundedRandomAccessFile.readLocalizedGameTextBytes("achievement_names,5", (byte) -124);
          if (null != var2Lifetime6) {
            AgeValidator.field_j[5] = DualLinkNode.decodeCp1252Bytes(115, var2Lifetime6);
          }
          var2Lifetime7 = BoundedRandomAccessFile.readLocalizedGameTextBytes("achievement_names,6", (byte) -124);
          if (var2Lifetime7 != null) {
            AgeValidator.field_j[6] = DualLinkNode.decodeCp1252Bytes(param1 - 30835, var2Lifetime7);
          }
          var2Lifetime8 = BoundedRandomAccessFile.readLocalizedGameTextBytes("achievement_names,7", (byte) -124);
          if (var2Lifetime8 != null) {
            AgeValidator.field_j[7] = DualLinkNode.decodeCp1252Bytes(param1 - 30850, var2Lifetime8);
          }
          var2Lifetime9 = BoundedRandomAccessFile.readLocalizedGameTextBytes("achievement_names,8", (byte) -124);
          if (var2Lifetime9 != null) {
            AgeValidator.field_j[8] = DualLinkNode.decodeCp1252Bytes(113, var2Lifetime9);
          }
          var2Lifetime10 = BoundedRandomAccessFile.readLocalizedGameTextBytes("achievement_names,9", (byte) -124);
          if (var2Lifetime10 != null) {
            AgeValidator.field_j[9] = DualLinkNode.decodeCp1252Bytes(121, var2Lifetime10);
          }
          var2Lifetime11 = BoundedRandomAccessFile.readLocalizedGameTextBytes("achievement_names,10", (byte) -124);
          if (var2Lifetime11 != null) {
            AgeValidator.field_j[10] = DualLinkNode.decodeCp1252Bytes(122, var2Lifetime11);
          }
          var2Lifetime12 = BoundedRandomAccessFile.readLocalizedGameTextBytes("achievement_names,11", (byte) -124);
          if (var2Lifetime12 != null) {
            AgeValidator.field_j[11] = DualLinkNode.decodeCp1252Bytes(126, var2Lifetime12);
          }
          var2Lifetime13 = BoundedRandomAccessFile.readLocalizedGameTextBytes("achievement_names,12", (byte) -124);
          if (null != var2Lifetime13) {
            AgeValidator.field_j[12] = DualLinkNode.decodeCp1252Bytes(123, var2Lifetime13);
          }
          var2Lifetime14 = BoundedRandomAccessFile.readLocalizedGameTextBytes("achievement_names,13", (byte) -124);
          if (var2Lifetime14 != null) {
            AgeValidator.field_j[13] = DualLinkNode.decodeCp1252Bytes(120, var2Lifetime14);
          }
          var2Lifetime15 = BoundedRandomAccessFile.readLocalizedGameTextBytes("achievement_names,14", (byte) -124);
          if (var2Lifetime15 != null) {
            AgeValidator.field_j[14] = DualLinkNode.decodeCp1252Bytes(120, var2Lifetime15);
          }
          var2Lifetime16 = BoundedRandomAccessFile.readLocalizedGameTextBytes("achievement_criteria,0", (byte) -124);
          if (null != var2Lifetime16) {
            EmailLoginCredentials.field_h[0] = DualLinkNode.decodeCp1252Bytes(116, var2Lifetime16);
          }
          var2Lifetime17 = BoundedRandomAccessFile.readLocalizedGameTextBytes("achievement_criteria,1", (byte) -124);
          if (null != var2Lifetime17) {
            EmailLoginCredentials.field_h[1] = DualLinkNode.decodeCp1252Bytes(FullscreenCountdownAndTooltipState.bitwiseXor(param1, 30850), var2Lifetime17);
          }
          var2Lifetime18 = BoundedRandomAccessFile.readLocalizedGameTextBytes("achievement_criteria,2", (byte) -124);
          if (null != var2Lifetime18) {
            EmailLoginCredentials.field_h[2] = DualLinkNode.decodeCp1252Bytes(123, var2Lifetime18);
          }
          var2Lifetime19 = BoundedRandomAccessFile.readLocalizedGameTextBytes("achievement_criteria,3", (byte) -124);
          if (var2Lifetime19 != null) {
            EmailLoginCredentials.field_h[3] = DualLinkNode.decodeCp1252Bytes(FullscreenCountdownAndTooltipState.bitwiseXor(param1, 30850), var2Lifetime19);
          }
          var2Lifetime20 = BoundedRandomAccessFile.readLocalizedGameTextBytes("achievement_criteria,4", (byte) -124);
          if (var2Lifetime20 != null) {
            EmailLoginCredentials.field_h[4] = DualLinkNode.decodeCp1252Bytes(120, var2Lifetime20);
          }
          var2Lifetime21 = BoundedRandomAccessFile.readLocalizedGameTextBytes("achievement_criteria,5", (byte) -124);
          if (var2Lifetime21 != null) {
            EmailLoginCredentials.field_h[5] = DualLinkNode.decodeCp1252Bytes(120, var2Lifetime21);
          }
          var2Lifetime22 = BoundedRandomAccessFile.readLocalizedGameTextBytes("achievement_criteria,6", (byte) -124);
          if (var2Lifetime22 != null) {
            EmailLoginCredentials.field_h[6] = DualLinkNode.decodeCp1252Bytes(param1 - 30843, var2Lifetime22);
          }
          var2Lifetime23 = BoundedRandomAccessFile.readLocalizedGameTextBytes("achievement_criteria,7", (byte) -124);
          if (null != var2Lifetime23) {
            EmailLoginCredentials.field_h[7] = DualLinkNode.decodeCp1252Bytes(116, var2Lifetime23);
          }
          var2Lifetime24 = BoundedRandomAccessFile.readLocalizedGameTextBytes("achievement_criteria,8", (byte) -124);
          if (var2Lifetime24 != null) {
            EmailLoginCredentials.field_h[8] = DualLinkNode.decodeCp1252Bytes(117, var2Lifetime24);
          }
          var2Lifetime25 = BoundedRandomAccessFile.readLocalizedGameTextBytes("achievement_criteria,9", (byte) -124);
          if (null != var2Lifetime25) {
            EmailLoginCredentials.field_h[9] = DualLinkNode.decodeCp1252Bytes(127, var2Lifetime25);
          }
          var2Lifetime26 = BoundedRandomAccessFile.readLocalizedGameTextBytes("achievement_criteria,10", (byte) -124);
          if (var2Lifetime26 != null) {
            EmailLoginCredentials.field_h[10] = DualLinkNode.decodeCp1252Bytes(param1 - 30840, var2Lifetime26);
          }
          var2Lifetime27 = BoundedRandomAccessFile.readLocalizedGameTextBytes("achievement_criteria,11", (byte) -124);
          if (null != var2Lifetime27) {
            EmailLoginCredentials.field_h[11] = DualLinkNode.decodeCp1252Bytes(120, var2Lifetime27);
          }
          var2Lifetime28 = BoundedRandomAccessFile.readLocalizedGameTextBytes("achievement_criteria,12", (byte) -124);
          if (var2Lifetime28 != null) {
            EmailLoginCredentials.field_h[12] = DualLinkNode.decodeCp1252Bytes(117, var2Lifetime28);
          }
          var2Lifetime29 = BoundedRandomAccessFile.readLocalizedGameTextBytes("achievement_criteria,13", (byte) -124);
          if (var2Lifetime29 != null) {
            EmailLoginCredentials.field_h[13] = DualLinkNode.decodeCp1252Bytes(123, var2Lifetime29);
          }
          var2Lifetime30 = BoundedRandomAccessFile.readLocalizedGameTextBytes("achievement_criteria,14", (byte) -124);
          if (var2Lifetime30 != null) {
            EmailLoginCredentials.field_h[14] = DualLinkNode.decodeCp1252Bytes(121, var2Lifetime30);
          }
          var2Lifetime31 = BoundedRandomAccessFile.readLocalizedGameTextBytes("optionscaps", (byte) -124);
          if (null != var2Lifetime31) {
            DualLinkNode.decodeCp1252Bytes(param1 ^ 30861, var2Lifetime31);
          }
          var2Lifetime32 = BoundedRandomAccessFile.readLocalizedGameTextBytes("bosshealthcaps", (byte) -124);
          if (var2Lifetime32 != null) {
            LoginCredentialType.field_h = DualLinkNode.decodeCp1252Bytes(112, var2Lifetime32);
          }
          var2Lifetime33 = BoundedRandomAccessFile.readLocalizedGameTextBytes("lev7a", (byte) -124);
          if (var2Lifetime33 != null) {
            ValidationStatusIcon.field_I = DualLinkNode.decodeCp1252Bytes(127, var2Lifetime33);
          }
          var2Lifetime34 = BoundedRandomAccessFile.readLocalizedGameTextBytes("lev6c", (byte) -124);
          if (var2Lifetime34 != null) {
            ArchiveNetworkClient.field_c = DualLinkNode.decodeCp1252Bytes(117, var2Lifetime34);
          }
          var2Lifetime35 = BoundedRandomAccessFile.readLocalizedGameTextBytes("lev6b", (byte) -124);
          if (var2Lifetime35 != null) {
            MediumDifficultyPromptAndScratchBuffer.field_b = DualLinkNode.decodeCp1252Bytes(122, var2Lifetime35);
          }
          var2Lifetime36 = BoundedRandomAccessFile.readLocalizedGameTextBytes("lev6a", (byte) -124);
          if (var2Lifetime36 != null) {
            PlayfieldEffect.field_n = DualLinkNode.decodeCp1252Bytes(126, var2Lifetime36);
          }
          var2Lifetime37 = BoundedRandomAccessFile.readLocalizedGameTextBytes("lev5b", (byte) -124);
          if (var2Lifetime37 != null) {
            BufferedSocket.field_o = DualLinkNode.decodeCp1252Bytes(112, var2Lifetime37);
          }
          var2Lifetime38 = BoundedRandomAccessFile.readLocalizedGameTextBytes("lev5a", (byte) -124);
          if (var2Lifetime38 != null) {
            ScoreSubmissionAndVictoryText.field_l = DualLinkNode.decodeCp1252Bytes(126, var2Lifetime38);
          }
          var2Lifetime39 = BoundedRandomAccessFile.readLocalizedGameTextBytes("lev4a", (byte) -124);
          if (null != var2Lifetime39) {
            LevelFourAndEmailValidation.field_a = DualLinkNode.decodeCp1252Bytes(param1 ^ 30860, var2Lifetime39);
          }
          var2Lifetime40 = BoundedRandomAccessFile.readLocalizedGameTextBytes("lev3a", (byte) -124);
          if (null != var2Lifetime40) {
            FullscreenFocusCanvas.field_a = DualLinkNode.decodeCp1252Bytes(121, var2Lifetime40);
          }
          var2Lifetime41 = BoundedRandomAccessFile.readLocalizedGameTextBytes("lev2a", (byte) -124);
          if (null != var2Lifetime41) {
            AccountServiceResult.field_c = DualLinkNode.decodeCp1252Bytes(123, var2Lifetime41);
          }
          var2Lifetime42 = BoundedRandomAccessFile.readLocalizedGameTextBytes("lev1", (byte) -124);
          if (null != var2Lifetime42) {
            RotarySelectorRenderer.field_i = DualLinkNode.decodeCp1252Bytes(114, var2Lifetime42);
          }
          var2Lifetime43 = BoundedRandomAccessFile.readLocalizedGameTextBytes("spacetofire", (byte) -124);
          if (null != var2Lifetime43) {
            DualLinkNode.decodeCp1252Bytes(120, var2Lifetime43);
          }
          var2Lifetime44 = BoundedRandomAccessFile.readLocalizedGameTextBytes("escforopts", (byte) -124);
          if (null != var2Lifetime44) {
            DualLinkNode.decodeCp1252Bytes(112, var2Lifetime44);
          }
          var2Lifetime45 = BoundedRandomAccessFile.readLocalizedGameTextBytes("scorecapscolon", (byte) -124);
          if (null != var2Lifetime45) {
            BaseMenuWidgetStyle.field_o = DualLinkNode.decodeCp1252Bytes(112, var2Lifetime45);
          }
          var2Lifetime46 = BoundedRandomAccessFile.readLocalizedGameTextBytes("collecttopowerup", (byte) -124);
          if (null != var2Lifetime46) {
            WeaponInstructionsAndLoginMethod.field_e = DualLinkNode.decodeCp1252Bytes(param1 - 30845, var2Lifetime46);
          }
          var2Lifetime47 = BoundedRandomAccessFile.readLocalizedGameTextBytes("lancepower", (byte) -124);
          if (var2Lifetime47 != null) {
            GrowableIntArray.field_g = DualLinkNode.decodeCp1252Bytes(114, var2Lifetime47);
          }
          var2Lifetime48 = BoundedRandomAccessFile.readLocalizedGameTextBytes("helixpower", (byte) -124);
          if (null != var2Lifetime48) {
            HuffmanDecoder.field_d = DualLinkNode.decodeCp1252Bytes(param1 - 30838, var2Lifetime48);
          }
          var2Lifetime49 = BoundedRandomAccessFile.readLocalizedGameTextBytes("pulsepower", (byte) -124);
          if (null != var2Lifetime49) {
            PulsePowerAndExclusiveText.field_b = DualLinkNode.decodeCp1252Bytes(119, var2Lifetime49);
          }
          var2Lifetime50 = BoundedRandomAccessFile.readLocalizedGameTextBytes("livescapscolon", (byte) -124);
          if (var2Lifetime50 != null) {
            DequeWidgetContainer.field_w = DualLinkNode.decodeCp1252Bytes(param1 - 30842, var2Lifetime50);
          }
          var2Lifetime51 = BoundedRandomAccessFile.readLocalizedGameTextBytes("atgcaps", (byte) -124);
          if (null != var2Lifetime51) {
            DualLinkNode.decodeCp1252Bytes(115, var2Lifetime51);
          }
          var2Lifetime52 = BoundedRandomAccessFile.readLocalizedGameTextBytes("levhard", (byte) -124);
          if (null != var2Lifetime52) {
            DisplayNameSelectionPanel.field_D = DualLinkNode.decodeCp1252Bytes(127, var2Lifetime52);
          }
          var2Lifetime53 = BoundedRandomAccessFile.readLocalizedGameTextBytes("levmedium", (byte) -124);
          if (var2Lifetime53 != null) {
            ProxySocketConnector.field_g = DualLinkNode.decodeCp1252Bytes(120, var2Lifetime53);
          }
          var2Lifetime54 = BoundedRandomAccessFile.readLocalizedGameTextBytes("leveasy", (byte) -124);
          if (null != var2Lifetime54) {
            ConfirmedEmailAvailabilityValidator.field_k = DualLinkNode.decodeCp1252Bytes(param1 - 30847, var2Lifetime54);
          }
          var2Lifetime55 = BoundedRandomAccessFile.readLocalizedGameTextBytes("fsoff", (byte) -124);
          if (var2Lifetime55 != null) {
            DualLinkNode.decodeCp1252Bytes(126, var2Lifetime55);
          }
          var2Lifetime56 = BoundedRandomAccessFile.readLocalizedGameTextBytes("fson", (byte) -124);
          if (var2Lifetime56 != null) {
            DualLinkNode.decodeCp1252Bytes(114, var2Lifetime56);
          }
          var2Lifetime57 = BoundedRandomAccessFile.readLocalizedGameTextBytes("gfxhigh", (byte) -124);
          if (null != var2Lifetime57) {
            CheckBoxWidget.field_A = DualLinkNode.decodeCp1252Bytes(120, var2Lifetime57);
          }
          var2Lifetime58 = BoundedRandomAccessFile.readLocalizedGameTextBytes("gfxmed", (byte) -124);
          if (var2Lifetime58 != null) {
            GraphicsAndResumeMenuLabels.field_d = DualLinkNode.decodeCp1252Bytes(param1 - 30850, var2Lifetime58);
          }
          var2Lifetime59 = BoundedRandomAccessFile.readLocalizedGameTextBytes("gfxlow", (byte) -124);
          if (var2Lifetime59 != null) {
            SignupAndLowGraphicsResources.field_d = DualLinkNode.decodeCp1252Bytes(121, var2Lifetime59);
          }
          var2Lifetime60 = BoundedRandomAccessFile.readLocalizedGameTextBytes("maxpowtext", (byte) -124);
          if (var2Lifetime60 != null) {
            RichTextWidget.field_B = DualLinkNode.decodeCp1252Bytes(param1 ^ 30855, var2Lifetime60);
          }
          var2Lifetime61 = BoundedRandomAccessFile.readLocalizedGameTextBytes("sideguntext", (byte) -124);
          if (null != var2Lifetime61) {
            NetworkArchiveRequest.field_y = DualLinkNode.decodeCp1252Bytes(124, var2Lifetime61);
          }
          var2Lifetime62 = BoundedRandomAccessFile.readLocalizedGameTextBytes("backguntext", (byte) -124);
          if (null != var2Lifetime62) {
            TextHotspotBounds.field_i = DualLinkNode.decodeCp1252Bytes(119, var2Lifetime62);
          }
          var2Lifetime63 = BoundedRandomAccessFile.readLocalizedGameTextBytes("shieldtext", (byte) -124);
          if (null != var2Lifetime63) {
            CachedArchiveSource.field_x = DualLinkNode.decodeCp1252Bytes(113, var2Lifetime63);
          }
          var2Lifetime64 = BoundedRandomAccessFile.readLocalizedGameTextBytes("enginetext", (byte) -124);
          if (var2Lifetime64 != null) {
            PendingAchievementSubmission.field_g = DualLinkNode.decodeCp1252Bytes(126, var2Lifetime64);
          }
          var2Lifetime65 = BoundedRandomAccessFile.readLocalizedGameTextBytes("powerup2of2", (byte) -124);
          if (var2Lifetime65 != null) {
            AgeValidator.field_k = DualLinkNode.decodeCp1252Bytes(120, var2Lifetime65);
          }
          var2Lifetime66 = BoundedRandomAccessFile.readLocalizedGameTextBytes("collecttext", (byte) -124);
          if (var2Lifetime66 != null) {
            PowerupGuideAndOverlaySupport.field_a = DualLinkNode.decodeCp1252Bytes(117, var2Lifetime66);
          }
          var2Lifetime67 = BoundedRandomAccessFile.readLocalizedGameTextBytes("lifetext", (byte) -124);
          if (null != var2Lifetime67) {
            PowerupDescriptionsAndTypes.field_c = DualLinkNode.decodeCp1252Bytes(126, var2Lifetime67);
          }
          var2Lifetime68 = BoundedRandomAccessFile.readLocalizedGameTextBytes("lancetext", (byte) -124);
          if (var2Lifetime68 != null) {
            ImageProducerRasterBuffer.field_k = DualLinkNode.decodeCp1252Bytes(118, var2Lifetime68);
          }
          var2Lifetime69 = BoundedRandomAccessFile.readLocalizedGameTextBytes("helixtext", (byte) -124);
          if (null != var2Lifetime69) {
            ByteArrayPoolSupport.field_i = DualLinkNode.decodeCp1252Bytes(120, var2Lifetime69);
          }
          var2Lifetime70 = BoundedRandomAccessFile.readLocalizedGameTextBytes("pulsetext", (byte) -124);
          if (var2Lifetime70 != null) {
            PulseLaserAndInputState.field_e = DualLinkNode.decodeCp1252Bytes(123, var2Lifetime70);
          }
          var2Lifetime71 = BoundedRandomAccessFile.readLocalizedGameTextBytes("powerup1of2", (byte) -124);
          if (null != var2Lifetime71) {
            PendingRankingTableRequest.field_k = DualLinkNode.decodeCp1252Bytes(127, var2Lifetime71);
          }
          var2Lifetime72 = BoundedRandomAccessFile.readLocalizedGameTextBytes("con7", (byte) -124);
          if (null != var2Lifetime72) {
            BenefitsScreenResources.field_e = DualLinkNode.decodeCp1252Bytes(127, var2Lifetime72);
          }
          var2Lifetime73 = BoundedRandomAccessFile.readLocalizedGameTextBytes("con6", (byte) -124);
          if (var2Lifetime73 != null) {
            WeaponInstructionsAndLoginMethod.field_b = DualLinkNode.decodeCp1252Bytes(114, var2Lifetime73);
          }
          var2Lifetime74 = BoundedRandomAccessFile.readLocalizedGameTextBytes("con5", (byte) -124);
          if (var2Lifetime74 != null) {
            PasswordValidator.field_k = DualLinkNode.decodeCp1252Bytes(119, var2Lifetime74);
          }
          var2Lifetime75 = BoundedRandomAccessFile.readLocalizedGameTextBytes("con4", (byte) -124);
          if (null != var2Lifetime75) {
            ModalDialog.field_y = DualLinkNode.decodeCp1252Bytes(param1 - 30843, var2Lifetime75);
          }
          var2Lifetime76 = BoundedRandomAccessFile.readLocalizedGameTextBytes("con3", (byte) -124);
          if (null != var2Lifetime76) {
            PowerOrbAndMembershipResources.field_c = DualLinkNode.decodeCp1252Bytes(120, var2Lifetime76);
          }
          var2Lifetime77 = BoundedRandomAccessFile.readLocalizedGameTextBytes("con2", (byte) -124);
          if (null != var2Lifetime77) {
            FrameTimer.field_a = DualLinkNode.decodeCp1252Bytes(112, var2Lifetime77);
          }
          var2Lifetime78 = BoundedRandomAccessFile.readLocalizedGameTextBytes("con1", (byte) -124);
          if (null != var2Lifetime78) {
            LoginCredentialType.field_a = DualLinkNode.decodeCp1252Bytes(param1 - 30840, var2Lifetime78);
          }
          var2Lifetime79 = BoundedRandomAccessFile.readLocalizedGameTextBytes("controlcaps", (byte) -124);
          if (null != var2Lifetime79) {
            ModalDialogHost.field_y = DualLinkNode.decodeCp1252Bytes(param1 ^ 30860, var2Lifetime79);
          }
          var2Lifetime80 = BoundedRandomAccessFile.readLocalizedGameTextBytes("storytext", (byte) -124);
          if (var2Lifetime80 != null) {
            QuickChatPhraseDefinition.field_p = DualLinkNode.decodeCp1252Bytes(123, var2Lifetime80);
          }
          var2Lifetime81 = BoundedRandomAccessFile.readLocalizedGameTextBytes("storycaps", (byte) -124);
          if (null != var2Lifetime81) {
            BufferedSocket.field_p = DualLinkNode.decodeCp1252Bytes(117, var2Lifetime81);
          }
          var2Lifetime82 = BoundedRandomAccessFile.readLocalizedGameTextBytes("nextcaps", (byte) -124);
          if (null != var2Lifetime82) {
            DualLinkNode.decodeCp1252Bytes(127, var2Lifetime82);
          }
          var2Lifetime83 = BoundedRandomAccessFile.readLocalizedGameTextBytes("prevcaps", (byte) -124);
          if (null != var2Lifetime83) {
            DualLinkNode.decodeCp1252Bytes(param1 ^ 30853, var2Lifetime83);
          }
          var2Lifetime84 = BoundedRandomAccessFile.readLocalizedGameTextBytes("pageno", (byte) -124);
          if (null != var2Lifetime84) {
            SpriteState.field_t = DualLinkNode.decodeCp1252Bytes(120, var2Lifetime84);
          }
          var2Lifetime85 = BoundedRandomAccessFile.readLocalizedGameTextBytes("instrcaps", (byte) -124);
          if (null != var2Lifetime85) {
            DualLinkNode.decodeCp1252Bytes(114, var2Lifetime85);
          }
          var2Lifetime86 = BoundedRandomAccessFile.readLocalizedGameTextBytes("hsunavail", (byte) -124);
          if (null != var2Lifetime86) {
            DualLinkNode.decodeCp1252Bytes(115, var2Lifetime86);
          }
          var2Lifetime87 = BoundedRandomAccessFile.readLocalizedGameTextBytes("waitforhs", (byte) -124);
          if (null != var2Lifetime87) {
            DualLinkNode.decodeCp1252Bytes(127, var2Lifetime87);
          }
          var2Lifetime88 = BoundedRandomAccessFile.readLocalizedGameTextBytes("hardcaps", (byte) -124);
          if (var2Lifetime88 != null) {
            BufferedRandomAccessFile.field_j = DualLinkNode.decodeCp1252Bytes(118, var2Lifetime88);
          }
          var2Lifetime89 = BoundedRandomAccessFile.readLocalizedGameTextBytes("mediumcaps", (byte) -124);
          if (var2Lifetime89 != null) {
            MeshVertexData.field_l = DualLinkNode.decodeCp1252Bytes(116, var2Lifetime89);
          }
          var2Lifetime90 = BoundedRandomAccessFile.readLocalizedGameTextBytes("easycaps", (byte) -124);
          if (null != var2Lifetime90) {
            QuickChatDefinitionCache.field_a = DualLinkNode.decodeCp1252Bytes(param1 ^ 30862, var2Lifetime90);
          }
          var2Lifetime91 = BoundedRandomAccessFile.readLocalizedGameTextBytes("lastscorestring", (byte) -124);
          if (null != var2Lifetime91) {
            DualLinkNode.decodeCp1252Bytes(120, var2Lifetime91);
          }
          var2Lifetime92 = BoundedRandomAccessFile.readLocalizedGameTextBytes("logincaps", (byte) -124);
          if (null != var2Lifetime92) {
            DualLinkNode.decodeCp1252Bytes(param1 - 30840, var2Lifetime92);
          }
          var2Lifetime93 = BoundedRandomAccessFile.readLocalizedGameTextBytes("highscorescaps", (byte) -124);
          if (null != var2Lifetime93) {
            DualLinkNode.decodeCp1252Bytes(113, var2Lifetime93);
          }
          var2Lifetime94 = BoundedRandomAccessFile.readLocalizedGameTextBytes("menucaps", (byte) -124);
          if (null != var2Lifetime94) {
            DualLinkNode.decodeCp1252Bytes(123, var2Lifetime94);
          }
          var2Lifetime95 = BoundedRandomAccessFile.readLocalizedGameTextBytes("hiddenachievement", (byte) -124);
          if (null != var2Lifetime95) {
            DualLinkNode.decodeCp1252Bytes(127, var2Lifetime95);
          }
          var2Lifetime96 = BoundedRandomAccessFile.readLocalizedGameTextBytes("achievementscaps", (byte) -124);
          if (var2Lifetime96 != null) {
            DualLinkNode.decodeCp1252Bytes(param1 - 30850, var2Lifetime96);
          }
          var2Lifetime97 = BoundedRandomAccessFile.readLocalizedGameTextBytes("mainmenucaps", (byte) -124);
          if (null != var2Lifetime97) {
            DualLinkNode.decodeCp1252Bytes(param1 - 30842, var2Lifetime97);
          }
          var2Lifetime98 = BoundedRandomAccessFile.readLocalizedGameTextBytes("warninghardmode", (byte) -124);
          if (var2Lifetime98 != null) {
            DualLinkNode.decodeCp1252Bytes(param1 - 30836, var2Lifetime98);
          }
          var2Lifetime99 = BoundedRandomAccessFile.readLocalizedGameTextBytes("gameover", (byte) -124);
          if (var2Lifetime99 != null) {
            IndexedSpriteState.field_i = DualLinkNode.decodeCp1252Bytes(127, var2Lifetime99);
          }
          var2Lifetime100 = BoundedRandomAccessFile.readLocalizedGameTextBytes("benefits,0", (byte) -124);
          if (param1 != 30962) {
            field_j = (String) null;
          }
          if (null != var2Lifetime100) {
            PendingAchievementStatusRequest.field_l[0] = DualLinkNode.decodeCp1252Bytes(114, var2Lifetime100);
          }
          var2Lifetime101 = BoundedRandomAccessFile.readLocalizedGameTextBytes("benefits,1", (byte) -124);
          if (null != var2Lifetime101) {
            PendingAchievementStatusRequest.field_l[1] = DualLinkNode.decodeCp1252Bytes(121, var2Lifetime101);
          }
          var2Lifetime102 = BoundedRandomAccessFile.readLocalizedGameTextBytes("benefits,2", (byte) -124);
          if (null != var2Lifetime102) {
            PendingAchievementStatusRequest.field_l[2] = DualLinkNode.decodeCp1252Bytes(125, var2Lifetime102);
          }
          ArchiveFactoryAndPlayerNameState.field_c = null;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          stackIn_373_0 = var2_ref;
          stackIn_373_1 = new StringBuilder().append("vb.C(");
          if (param0 == null) {
            stackIn_374_2 = "null";
          } else {
            stackIn_374_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_373_0), ((StringBuilder) (Object) stackIn_373_1).append(stackIn_374_2).append(',').append(param1).append(')').toString());
        }
        if (GameApplet.field_i) {
          var3++;
          StarCannon.field_A = var3;
        }
    }

    public static void clearGameTextAndSpriteReferences(byte param0) {
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        try {
          field_j = null;
          field_k = null;
          if (param0 < 108) {
            field_k = (IntrusiveDeque) null;
          }
          field_l = null;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) var1), "vb.M(" + param0 + ')');
        }
    }

    final WeaponInstructionsAndLoginMethod getValidationStatus(String param0, int param1) {
        RuntimeException var3 = null;
        WeaponInstructionsAndLoginMethod stackIn_8_0 = null;
        WeaponInstructionsAndLoginMethod stackIn_16_0 = null;
        RuntimeException stackIn_20_0 = null;
        StringBuilder stackIn_20_1 = null;
        String stackIn_21_2 = null;
        RuntimeException decompiledCaughtException = null;
        FieldValidator var3_ref = null;
        try {
          if (this.field_n instanceof FieldValidatorProvider) {
            var3_ref = ((FieldValidatorProvider) ((Object) this.field_n)).getFieldValidator(false);
            if (var3_ref != null &&
              var3_ref.getValidationStatus((byte) -8) != PlayfieldEntity.field_x) {
              stackIn_8_0 = BufferedSocket.field_n;
              return stackIn_8_0;
            }
          }
          if (param1 != -26188) {
            MatchingFieldValidator.clearGameTextAndSpriteReferences((byte) 95);
          }
          if (!param0.equals(this.field_n.field_k)) {
            stackIn_16_0 = BufferedSocket.field_n;
          } else {
            stackIn_16_0 = PlayfieldEntity.field_x;
          }
          return stackIn_16_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_20_0 = var3;
          stackIn_20_1 = new StringBuilder().append("vb.B(");
          if (param0 == null) {
            stackIn_21_2 = "null";
          } else {
            stackIn_21_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_20_0), ((StringBuilder) (Object) stackIn_20_1).append(stackIn_21_2).append(',').append(param1).append(')').toString());
        }
    }

    static {
        field_k = new IntrusiveDeque();
        field_j = "Prev";
    }
}
