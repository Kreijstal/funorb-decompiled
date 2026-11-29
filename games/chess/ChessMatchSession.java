/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ChessMatchSession {
    ChessMatchState field_B;
    ChessBoardRenderer field_t;
    private int field_E;
    boolean field_g;
    int field_v;
    static String field_i;
    private boolean field_p;
    static String field_h;
    int field_u;
    private int field_D;
    private int field_j;
    private int field_r;
    private int field_w;
    boolean field_b;
    private int field_x;
    int field_C;
    int field_d;
    private int field_n;
    boolean field_m;
    boolean field_k;
    int field_a;
    boolean field_c;
    int field_A;
    int field_e;
    private int field_o;
    private int[] field_F;
    private int field_f;
    int field_l;
    private int field_z;
    static int field_q;
    private boolean field_y;
    private int field_s;

    private final void updateBoardOrbitFromPointerDrag(boolean param0) {
        int var3;
        var3 = Chess.field_G;
        if (2 != ChatColorAndFrameSupport.field_f) {
          this.field_w = -1;
          this.field_n = -1;
        } else {
          if (-1 != this.field_w &&
            -1 != this.field_n) {
            while (-BufferedSocket.field_k + this.field_w < -16) {
              this.field_t.increaseCameraYaw(40);
              this.field_w = this.field_w + 8;
            }
            while (-BufferedSocket.field_k + this.field_w > 16) {
              this.field_t.decreaseCameraYaw(-28628);
              this.field_w = this.field_w - 8;
            }
            while (this.field_n - ClientAudioAndRenderSupport.field_b < -16) {
              this.field_t.decreaseCameraTilt(117);
              this.field_n = this.field_n + 8;
            }
            while (16 < -ClientAudioAndRenderSupport.field_b + this.field_n) {
              this.field_t.increaseCameraTilt(-4083);
              this.field_n = this.field_n - 8;
            }
          } else {
            this.field_w = BufferedSocket.field_k;
            this.field_n = ClientAudioAndRenderSupport.field_b;
          }
        }
        if (param0) {
          this.updateMatchChatToggle(true, -124);
        }
    }

    final void drawMatchChatToggle(int param0, boolean param1) {
        int stackIn_10_0 = 0;
        RoundedTextButton stackIn_12_0 = null;
        RoundedTextButton stackIn_12_1 = null;
        int stackIn_13_2 = 0;
        int var3;
        if (EncodedNameLoginCredentials.field_k &&
          param1) {
          stackIn_10_0 = 1;
        } else {
          if (DisplayNameSelectionPanel.field_O > 0) {
            stackIn_10_0 = (20 > LobbyPlayerRow.field_Eb % 40) ? 1 : 0;
          } else {
            stackIn_10_0 = 0;
          }
        }
        var3 = stackIn_10_0;
        SoftwareRasterizer.fillRectangle(0, param0 + AccountNameAvailabilityValidator.field_m.field_wb, 640, 480, 1);
        stackIn_12_0 = IntHashTable.field_b;
        stackIn_12_1 = IntHashTable.field_b;
        stackIn_13_2 = (var3 == 0) ? -2147483647 : -1;
        stackIn_12_1.field_N = stackIn_13_2;
        stackIn_12_0.field_H = stackIn_13_2;
        IntHashTable.field_b.drawButtonForPointerState((byte) -124);
    }

    private final String getSelectedPieceCannotMoveMessage(int param0) {
        int var5 = 0;
        Object var2;
        boolean[] var3;
        int var4;
        int var6;
        var6 = Chess.field_G;
        if (param0 != 1) {
          return (String) null;
        }
        var2 = null;
        if ((!this.field_b ||
          this.field_a == this.field_B.field_l) && -1 != this.field_t.getSelectedSquare(0)) {
          var3 = this.field_t.field_d;
          var4 = 0;
          for (var5 = var3.length - 1; var5 >= 0; var5--) {
            if (var4 == 0) {
              var4 = var4 != 0 | var3[var5] ? 1 : 0;
              continue;
            }
            break;
          }
          if (var4 == 0) {
            var2 = RegistrationAgreementPane.field_N;
          }
        }
        return (String) (var2);
    }

    private final void drawOnlineMatchIntro(int param0, int param1, boolean param2) {
        String[] array$0 = null;
        String stackIn_6_0;
        String[] stackIn_6_1;
        String[] stackIn_6_2;
        int stackIn_6_3;
        String stackIn_7_4 = null;
        BinaryBitmapFont stackIn_9_0;
        String stackIn_9_1;
        int stackIn_9_2;
        int stackIn_9_3;
        int stackIn_10_4 = 0;
        int stackIn_13_5;
        double var4;
        int var6;
        int[] var7;
        int var8;
        int var9;
        int[] var10;
        String var11;
        var4 = 62.83185307179586 * Math.exp(0.05 * (double)(-param1));
        if (this.field_C != 0) {
          var4 = var4 + 3.141592653589793;
        }
        var6 = 73 % ((-56 - param0) / 47);
        var7 = new int[]{0, 0, -1000, 65536, 0, 0, 0, 65536, 0, 0, 0, 65536};
        var8 = (int)(Math.sin(var4) * 32768.0);
        var9 = (int)(32768.0 * Math.cos(var4));
        TriangleRasterizer.useRasterClip();
        var10 = new int[]{0, 0, 0, var9, 0, var8, 0, 32768, 0, -var8, 0, var9};
        TriangleRasterizer.setProjectionCenter(370, 240 + PasswordLoginCredentials.getBoardVerticalOffset((byte) -63));
        DebouncedFieldValidator.field_e.projectAndDrawWithTransforms(var7, var10);
        if (SettingsTextAndOverlayState.field_a >= 200) {
          array$0 = new String[1];
          stackIn_6_0 = IsaacCipher.field_e;
          stackIn_6_1 = array$0;
          stackIn_6_2 = array$0;
          stackIn_6_3 = 0;
          if (this.field_C != 0) {
            stackIn_7_4 = WidgetTextLinkRenderer.field_e;
          } else {
            stackIn_7_4 = ChatVisibilityAndAccountResultState.field_e;
          }
          stackIn_6_2[stackIn_6_3] = stackIn_7_4;
          var11 = MatchingFieldValidator.substituteIndexedPlaceholders(stackIn_6_0, stackIn_6_1, (byte) -92);
          stackIn_9_0 = WeightedLruCache.field_j;
          stackIn_9_1 = var11;
          stackIn_9_2 = 370;
          stackIn_9_3 = 240;
          stackIn_10_4 = (0 != this.field_C) ? 1 : 16777215;
          stackIn_13_5 = (0 != this.field_C) ? 16777215 : 1;
          ((BinaryBitmapFont) (Object) stackIn_9_0).drawCentred(stackIn_9_1, stackIn_9_2, stackIn_9_3, stackIn_10_4, stackIn_13_5);
        }
    }

    final void commitSelectedMove(int param0, int param1) {
        ChessMatchState stackIn_7_1 = null;
        int stackIn_8_2 = 0;
        int stackIn_11_1 = 0;
        int var3;
        if (1 == this.field_f) {
          this.advanceMatchMoveCounters(true, 1);
        }
        if (!this.field_b) {
          RoundedTextButton.playChessMoveAudio(this.field_l, -16773121 & this.field_t.field_f[param0], this.field_t.field_f[this.field_t.getSelectedSquare(0)] & -16773121, 3);
          this.field_t.applyMove((byte) 19, this.field_l, this.field_t.getSelectedSquare(0), param0);
          this.field_l = 0;
          stackIn_7_1 = this.field_B;
          if (this.field_B.field_l != 0) {
            stackIn_8_2 = 0;
          } else {
            stackIn_8_2 = 1;
          }
          stackIn_7_1.field_l = stackIn_8_2;
          this.field_a = stackIn_8_2;
          if (this.field_B.field_l != 0) {
            stackIn_11_1 = 4096;
          } else {
            stackIn_11_1 = 0;
          }
          this.field_C = stackIn_11_1;
          this.recordCheckDisplayTime((byte) 26);
          this.recordSpecialMoveAchievements(param0, true, false);
        } else {
          EditableTextField.field_U.writeCipheredByte(58, -63);
          EditableTextField.field_U.writeByte(this.field_B.field_n, (byte) 98);
          EditableTextField.field_U.writeShort(this.field_t.getSelectedSquare(0), 100);
          EditableTextField.field_U.writeShort(param0, 93);
          EditableTextField.field_U.writeByte(this.field_l, (byte) 111);
          this.recordSpecialMoveAchievements(param0, true, false);
          this.field_t.selectSquareAndGenerateMoves(-1, false, -1);
          this.field_l = 0;
        }
        var3 = 81 % ((-44 - param1) / 58);
    }

    private final void advanceMatchMoveCounters(boolean param0, int param1) {
        this.field_f = this.field_f + param1;
        if (!param0) {
          return;
        }
        this.field_z = this.field_z + param1;
    }

    private final void drawMatchStatusPanels(byte param0) {
        int stackIn_3_0 = 0;
        int stackIn_8_0;
        int stackIn_8_1;
        int stackIn_8_2;
        int stackIn_8_3;
        int stackIn_8_4;
        int stackIn_8_5;
        int stackIn_9_6 = 0;
        IndexedSprite stackIn_11_0 = null;
        int stackIn_11_1 = 0;
        int stackIn_11_2 = 0;
        int stackIn_12_3 = 0;
        IndexedSprite stackIn_14_0 = null;
        int stackIn_14_1 = 0;
        int stackIn_14_2 = 0;
        int stackIn_15_3;
        int stackIn_42_0 = 0;
        int stackIn_45_0 = 0;
        int stackIn_48_0 = 0;
        int stackIn_59_0 = 0;
        String stackIn_80_0 = null;
        int stackIn_91_0 = 0;
        int var2;
        int var3;
        int var4;
        int var5;
        int var6;
        int var7;
        int var8;
        int var9;
        int var10;
        int var12;
        int var13;
        int var14;
        int var15;
        int var16;
        String var16_ref_String;
        int var17;
        String[] var17_ref_String__;
        int var18_int;
        String var18;
        int var19;
        BinaryBitmapFont var19_ref_c;
        int var20;
        String var20_ref_String;
        int var21;
        int var22;
        int var23;
        int var24;
        int[] var25;
        RgbSprite var26;
        RgbSprite var27;
        RgbSprite var28;
        RgbSprite var29;
        String var30;
        int[] var31;
        int[] var33;
        int[] var36;
        int var12Lifetime1;
        int var12Lifetime2;
        int var15Lifetime1;
        int var16Lifetime1;
        int var17Lifetime1;
        int var19Lifetime1;
        int var20Lifetime1;
        int var21Lifetime1;
        int var22Lifetime1;
        int var16Lifetime2;
        int var17Lifetime2;
        int var19Lifetime1Lifetime1;
        var24 = Chess.field_G;
        var2 = -(DirectByteStorage.field_g.field_j / 2) + (8 + EncodedNameLoginCredentials.field_l.field_j / 2);
        if (this.isMatchResultTransitionActive(25)) {
          stackIn_3_0 = this.field_d;
        } else {
          stackIn_3_0 = MultiMarkerSliderWidget.field_T;
        }
        var3 = stackIn_3_0;
        if (var3 != 0) {
          AudioAndLogoMaterialSupport.field_g.field_w = SoftwareRasterizer.field_h;
          AudioAndLogoMaterialSupport.field_g.field_t = SoftwareRasterizer.field_c;
          AudioAndLogoMaterialSupport.field_g.field_x = SoftwareRasterizer.field_d;
          ResourceArchive.field_c.bindAsRenderTarget();
        }
        SoftwareRasterizer.fillRoundedRectangleAlpha(4, 4, 108, 327, 11, 0, 64);
        stackIn_8_0 = 8;
        stackIn_8_1 = 8;
        stackIn_8_2 = 100;
        stackIn_8_3 = 158;
        stackIn_8_4 = 11;
        stackIn_8_5 = 16777215;
        stackIn_9_6 = (this.field_y | this.field_g) ? 96 : 256;
        SoftwareRasterizer.fillRoundedRectangleAlpha(stackIn_8_0, stackIn_8_1, stackIn_8_2, stackIn_8_3, stackIn_8_4, stackIn_8_5, stackIn_9_6);
        SoftwareRasterizer.fillRoundedRectangleAlpha(8, 169, 100, 158, 11, 0, 96);
        stackIn_11_0 = DirectByteStorage.field_g;
        stackIn_11_1 = var2;
        stackIn_11_2 = 169;
        stackIn_12_3 = (this.field_B.field_l == this.field_B.field_k) ? 0 : 3;
        ((IndexedSprite) (Object) stackIn_11_0).draw(stackIn_11_1, stackIn_11_2 + stackIn_12_3);
        SoftwareRasterizer.fillRectangleVerticalGradient(14, 179, 88, 40, 8750469, 5592405);
        SoftwareRasterizer.drawRectangleOutline(13, 178, 90, 42, 1);
        EncodedNameLoginCredentials.field_l.draw(8, 173);
        RichTextWidget.drawChessClockDigits(16777215, LeaderboardQuery.field_v, 20, 186, 3, param0 + 166, 0, this.field_e / 50, 35, CachedArchiveSource.field_y);
        stackIn_14_0 = DirectByteStorage.field_g;
        stackIn_14_1 = var2;
        stackIn_14_2 = 111;
        stackIn_15_3 = (this.field_B.field_l != this.field_B.field_k) ? 0 : 3;
        ((IndexedSprite) (Object) stackIn_14_0).draw(stackIn_14_1, stackIn_14_2 + stackIn_15_3);
        SoftwareRasterizer.fillRectangleVerticalGradient(14, 121, 88, 40, 8750469, 5592405);
        SoftwareRasterizer.drawRectangleOutline(13, 120, 90, 42, 1);
        EncodedNameLoginCredentials.field_l.draw(8, 115);
        RichTextWidget.drawChessClockDigits(16711680, LeaderboardQuery.field_v, 20, 128, 3, 60, 0, this.field_v / 50, 35, CachedArchiveSource.field_y);
        var4 = 4;
        var5 = 70;
        var6 = 30;
        var7 = var4;
        var8 = 2;
        var9 = var4;
        var10 = 218;
        for (var12 = this.field_t.field_g.length - 1; var12 >= 0; var12--) {
          if (AccountOverlayLayout.field_b == 0) {
            var27 = QuickChatPhraseCache.field_d[0][this.field_t.field_g[var12]];
            var27.draw(var9, var10);
            var9 = var9 + var27.field_w / 3;
            if (var9 > var5) {
              var9 = var4;
              var10 = var10 + var6;
            }
          } else {
            var26 = TextLayout.field_d[0][this.field_t.field_g[var12]];
            var26.drawQuarterSizeAveraged(var9, var10);
            var9 = var9 + var26.field_w / 12;
            if (var5 < var9) {
              var10 = var10 + var6;
              var9 = var4;
            }
          }
        }
        for (var12Lifetime1 = -1 + this.field_t.field_i.length; 0 <= var12Lifetime1; var12Lifetime1--) {
          boolean decompiledFrameRemainder0 = true;
          if (0 == AccountOverlayLayout.field_b) {
            var29 = QuickChatPhraseCache.field_d[1][this.field_t.field_i[var12Lifetime1]];
            var29.draw(var7, var8);
            var7 = var7 + var29.field_w / 3;
            decompiledFrameRemainder0 = !(var7 <= var5);
          } else {
            var28 = TextLayout.field_d[1][this.field_t.field_i[var12Lifetime1]];
            var28.drawQuarterSizeAveraged(var7, var8);
            var7 = var7 + var28.field_w / 12;
            decompiledFrameRemainder0 = !(var7 <= var5);
          }
          if (decompiledFrameRemainder0) {
            var7 = var4;
            var8 = var8 + var6;
          }
        }
        stackIn_42_0 = (this.field_B.field_k == this.field_B.field_l) ? 0 : 1;
        var12Lifetime2 = stackIn_42_0;
        stackIn_45_0 = (var12Lifetime2 != 0) ? 1 : 16777215;
        var13 = stackIn_45_0;
        stackIn_48_0 = (var12Lifetime2 != 0) ? 16777215 : 1;
        var14 = stackIn_48_0;
        var15 = 127 + (int)(127.0 * Math.sin((double)SettingsTextAndOverlayState.field_a / 7.9));
        if (this.field_B.field_f != -2 &&
          !this.isMatchResultTransitionActive(25)) {
          BirthDateValidator.field_i = -5000 + SettingsTextAndOverlayState.field_a;
        } else {
          if (this.field_g && (!(SettingsTextAndOverlayState.field_a < 400) ||
            !this.field_b)) {
            SoftwareRasterizer.fillRoundedRectangleAlpha(548, 3, 89, 117, 11, 0, 64);
            var16 = -2 + EmailFormatValidator.field_n.field_i;
            var17 = IndexedSpriteState.field_g.field_m.field_v + (IndexedSpriteState.field_g.field_i + 2);
            var18_int = EmailFormatValidator.field_n.field_k - 2;
            var19 = 4 + EmailFormatValidator.field_n.field_m.field_t + var18_int;
            SoftwareRasterizer.fillRoundedRectangleAlpha(var16, var18_int, var17 - var16, -var18_int + var19, 3, 2105376, 128);
            SoftwareRasterizer.saveClip(this.field_F);
            SoftwareRasterizer.setClip(0, 0, 640, var18_int);
            var20 = -2 + ClientAudioAndRenderSupport.field_d.field_i;
            var22 = -2 + ClientAudioAndRenderSupport.field_d.field_k;
            var21 = ClientAudioAndRenderSupport.field_d.field_m.field_v + 4;
            var23 = 4 + (SpriteDecodeAndDisplaySupport.field_b.field_k + SpriteDecodeAndDisplaySupport.field_b.field_m.field_u);
            var23 = var23 - (2 + var22);
            SoftwareRasterizer.fillRoundedRectangleAlpha(var20, var22, var21, var23, 3, 2105376, 128);
            SoftwareRasterizer.setClip(0, var19, 640, 480);
            SoftwareRasterizer.fillRoundedRectangleAlpha(var20, var22, var21, var23, 3, 2105376, 128);
            SoftwareRasterizer.restoreClip(this.field_F);
            EmailFormatValidator.field_n.drawSpriteButton(true);
            IndexedSpriteState.field_g.drawSpriteButton(true);
            ClientAudioAndRenderSupport.field_d.drawSpriteButton(true);
            SpriteDecodeAndDisplaySupport.field_b.drawSpriteButton(true);
          }
          TextFieldFrameRenderer.field_s.drawButtonForPointerState((byte) 66);
          stackIn_59_0 = (this.field_b) ? 40 : 20;
          var16Lifetime2 = stackIn_59_0;
          var17Lifetime2 = 150 + var16Lifetime2;
          if (this.field_t.isKingInCheck(0, 65)) {
            SoftwareRasterizer.fillRoundedRectangleAlpha(548, var17Lifetime2, 89, 50, 9, 1, 128);
            SoftwareRasterizer.drawRoundedRectangleOutline(548, var17Lifetime2, 89, 50, 9, 1);
            WeightedLruCache.field_j.drawParagraphAlpha(DualLinkNode.field_k, 548, var17Lifetime2, 89, 50, 16777215, 0, var15, 1, 1, WeightedLruCache.field_j.field_C);
          }
          if (this.field_t.isKingInCheck(4096, param0 + 217)) {
            SoftwareRasterizer.fillRoundedRectangleAlpha(548, var17Lifetime2, 89, 50, 9, 16777215, 128);
            SoftwareRasterizer.drawRoundedRectangleOutline(548, var17Lifetime2, 89, 50, 9, 16777215);
            WeightedLruCache.field_j.drawParagraphAlpha(MarkerSliderRenderer.field_c, 548, var17Lifetime2, 89, 50, 0, 16777215, var15, 1, 1, WeightedLruCache.field_j.field_C);
          }
          if (!this.field_b) {
            if (this.field_B.field_l != 0) {
              var18 = FullscreenNoticeType.field_f;
            } else {
              var18 = AccountNameCheck.field_e;
            }
            SoftwareRasterizer.fillRoundedRectangleAlpha(548, -ClientOverlayAndReplySupport.field_b.field_C + 150, 89, var16Lifetime2, 9, var13, 128);
            SoftwareRasterizer.drawRoundedRectangleOutline(548, -ClientOverlayAndReplySupport.field_b.field_C + 150, 89, var16Lifetime2, 9, var13);
            ClientOverlayAndReplySupport.field_b.drawCentredAlpha(var18, 592, 152, var14, var13, var15);
          } else {
            if (0 <= this.field_B.field_l) {
              var19_ref_c = WeightedLruCache.field_k;
              var20_ref_String = this.field_B.field_i[this.field_B.field_l];
              var30 = MatchingFieldValidator.substituteIndexedPlaceholders(ChatAndFontSupport.field_f, new String[]{var20_ref_String}, (byte) -43);
              var18 = var30;
              var18 = var30;
              SoftwareRasterizer.fillRoundedRectangleAlpha(548, -ClientOverlayAndReplySupport.field_b.field_C + 150, 89, var16Lifetime2, 9, var13, 128);
              SoftwareRasterizer.drawRoundedRectangleOutline(548, -ClientOverlayAndReplySupport.field_b.field_C + 150, 89, var16Lifetime2, 9, var13);
              ((BitmapFont) ((Object) var19_ref_c)).drawParagraphAlpha(var30, 549, 150 - ((BitmapFont) ((Object) var19_ref_c)).field_C, 87, var16Lifetime2, var14, -1, var15, 1, 1, ((BitmapFont) ((Object) var19_ref_c)).field_C);
            }
          }
        }
        if (this.field_B.field_l == this.field_a && (this.field_f <= 1 ||
          null != this.getSelectedPieceCannotMoveMessage(1))) {
          if (this.field_f <= 1) {
            stackIn_80_0 = ProgressMessageDialog.field_ub[this.field_f];
          } else {
            stackIn_80_0 = this.getSelectedPieceCannotMoveMessage(1);
          }
          var16_ref_String = stackIn_80_0;
          var17_ref_String__ = new String[50];
          var33 = new int[50];
          var31 = var33;
          var25 = var31;
          var36 = var25;
          for (var19Lifetime1 = -1 + var33.length; var19Lifetime1 > 0; var19Lifetime1--) {
            var33[var19Lifetime1] = 340;
          }
          var19Lifetime1Lifetime1 = WeightedLruCache.field_j.wrapText(var16_ref_String, var36, var17_ref_String__);
          var20Lifetime1 = -(var19Lifetime1Lifetime1 * WeightedLruCache.field_j.field_C) + (-WeightedLruCache.field_j.field_t + 474);
          var21Lifetime1 = (int)(((double)var19Lifetime1Lifetime1 + 0.5) * (double)WeightedLruCache.field_j.field_C);
          var22Lifetime1 = WeightedLruCache.field_j.field_C / 2 - 1;
          SoftwareRasterizer.fillRoundedRectangleAlpha(-var22Lifetime1 + 150, var20Lifetime1, var22Lifetime1 * 2 + 340, var21Lifetime1, var22Lifetime1, var13, 128);
          SoftwareRasterizer.drawRoundedRectangleOutline(150 - var22Lifetime1, var20Lifetime1, 340 + 2 * var22Lifetime1, var21Lifetime1, var22Lifetime1, var13);
          WeightedLruCache.field_j.drawParagraphAlpha(var16_ref_String, 150, var20Lifetime1, 340, var21Lifetime1, var14, var13, var15 / 2 + 128, 1, 1, WeightedLruCache.field_j.field_C);
        }
        if (param0 != -106) {
          return;
        }
        var16Lifetime1 = PasswordLoginCredentials.field_d.field_k - 72;
        var17Lifetime1 = var16Lifetime1 + 4;
        SoftwareRasterizer.fillRoundedRectangleAlpha(548, var16Lifetime1, 89, 50, 8, 65793, 64);
        SoftwareRasterizer.fillRoundedRectangleAlpha(552, var17Lifetime1, 81, 42, 8, 65793, 128);
        ClientOverlayAndReplySupport.field_b.drawParagraph(ViewportSizingController.field_k, 552, var17Lifetime1, 81, 42, 16777215, -1, 1, 1, ClientOverlayAndReplySupport.field_b.field_C);
        if (var3 != 0) {
          AudioAndLogoMaterialSupport.field_g.bindAsRenderTarget();
          if (this.isMatchResultTransitionActive(param0 + 131)) {
            stackIn_91_0 = -(255 * this.field_d / 75) + 255;
          } else {
            stackIn_91_0 = (var3 * 255 - 4080) / 16;
          }
          var15Lifetime1 = stackIn_91_0;
          if (!this.isMatchResultTransitionActive(25) &&
            var3 < 16) {
            var15Lifetime1 = 255 - 255 * var3 / 16;
          }
          ResourceArchive.field_c.drawWithOpacity(0, 0, var15Lifetime1);
        }
    }

    final void leaveLocalMatchScreen(int param0, boolean param1) {
        int var3 = 0;
        if (param0 < 28) {
          this.recordSpecialMoveAchievements(-96, false, true);
        }
        if (!this.field_b) {
          if (0 != ChatAndSpriteState.field_b) {
            var3 = param1 ? 1 : 0;
            ChessBoardState.switchChessScreen(AsyncUrlDownload.field_h, var3 != 0, 28333, 6);
          } else {
            var3 = param1 ? 1 : 0;
            ChessBoardState.switchChessScreen(AsyncUrlDownload.field_h, var3 != 0, 28333, 0);
          }
        }
    }

    final static String getPendingAccountPagePath(int param0) {
        int var1 = 91 / ((param0 - 62) / 36);
        return SecondaryNodeDequeIterator.field_b;
    }

    private final void handleBoardSquareSelection(int param0) {
        int stackIn_7_0 = 0;
        int var2;
        int var3;
        int var4;
        int var5;
        var5 = Chess.field_G;
        if (this.field_b &&
          SettingsTextAndOverlayState.field_a < 400) {
          return;
        }
        stackIn_7_0 = (~this.field_C == param0) ? 0 : 4096;
        var2 = stackIn_7_0;
        if (!this.field_B.field_d &&
          this.field_a == this.field_B.field_l) {
          if (this.field_t.getSelectedSquare(0) != -1) {
            if (this.field_t.field_j == -1 ||
              this.field_t.field_j == this.field_t.getSelectedSquare(0)) {
              this.field_t.selectSquareAndGenerateMoves(-1, true, -1);
              LoginPanel.playClientSoundEffect(ResourceArchive.field_l[5], -103);
            }
            if (this.field_t.field_j != -1 &&
              -1 != this.field_t.getSelectedSquare(param0 + 1)) {
              var3 = this.field_t.getPieceAt(this.field_t.field_j, param0 + 9551);
              var4 = var3 & 16773120;
              if (var3 != 0 &&
                var2 == var4) {
                this.advanceMatchMoveCounters(true, 1);
                this.field_t.selectSquareAndGenerateMoves(this.field_t.field_j, true, param0 + 0);
                LoginPanel.playClientSoundEffect(ResourceArchive.field_l[4], -122);
              } else {
                if (!this.field_t.field_d[this.field_t.field_j]) {
                  LoginPanel.playClientSoundEffect(ResourceArchive.field_l[6], param0 + 23);
                } else {
                  if (!this.field_t.canSelectedPawnPromote(8)) {
                    this.commitSelectedMove(this.field_t.field_j, 27);
                  } else {
                    AsyncUrlDownload.field_h = 9;
                    this.field_u = this.field_t.field_j;
                  }
                }
              }
            }
          } else {
            if (this.field_t.field_j != -1) {
              var3 = this.field_t.getPieceAt(this.field_t.field_j, 9550);
              var4 = 16773120 & var3;
              if (var3 != 0 &&
                var2 == var4) {
                this.advanceMatchMoveCounters(true, 1);
                this.field_t.selectSquareAndGenerateMoves(this.field_t.field_j, true, param0 ^ 0);
                LoginPanel.playClientSoundEffect(ResourceArchive.field_l[4], -76);
              }
            }
          }
        }

    }

    final void sendDrawOfferAction(boolean param0) {
        if (!param0) {
          this.field_B = (ChessMatchState) null;
        }
        if (!this.field_b) {
          throw new IllegalStateException();
        }
        EditableTextField.field_U.writeCipheredByte(60, -87);
    }

    final boolean shouldFlipOnlineBoard(int param0) {
        boolean stackIn_6_0 = false;
        if (param0 != 0) {
          ChessMatchSession.clearMatchStaticReferences((byte) -36);
        }
        stackIn_6_0 = (this.field_b) && (0 != this.field_C);
        return stackIn_6_0;
    }

    final boolean processMatchShortcutKey(int param0) {
        int var3;
        boolean stackIn_4_0 = false;
        int var2;
        var3 = Chess.field_G;
        this.field_o = this.field_o ^ 1 << this.field_f;
        this.field_x = this.field_x ^ 1 << this.field_f;
        this.field_D = this.field_D - 1;
        if (AccountRequestText.field_a == 1) {
          stackIn_4_0 = !(ByteArrayPoolSupport.field_c);
          ByteArrayPoolSupport.field_c = stackIn_4_0;
        }
        this.field_E = this.field_E - this.field_r;
        if (AccountRequestText.field_a != 13) {
          var2 = -123 / ((param0 + 68) / 38);
          return false;
        }
        if (this.field_b) {
          if (!this.field_B.field_d) {
            if (!DefaultTextWidgetRenderer.field_h) {
              AsyncUrlDownload.field_h = 2;
            } else {
              AsyncUrlDownload.field_h = 11;
            }
          } else {
            AsyncUrlDownload.field_h = 3;
          }
        } else {
          if (this.field_B.field_d) {
            AsyncUrlDownload.field_h = 10;
          } else {
            AsyncUrlDownload.field_h = 1;
          }
        }
        if (this.field_a >= 0) {
          return true;
        }
        AsyncUrlDownload.field_h = 11;
        return true;
    }

    public static void clearMatchStaticReferences(byte param0) {
        field_i = null;
        field_h = null;
        if (param0 < 116) {
          ChessMatchSession.getPendingAccountPagePath(115);
        }
    }

    final void handleOnlineMatchResult(int param0) {
        if (!PcmOutputWorker.isSignedOutLobbyMode(-3)) {
          this.queueMatchStatsSubmission(125);
        }
        int var3 = 16 % ((-38 - param0) / 55);
        ChessMatchSession var2 = AccountNameAvailabilityValidator.getDisplayedChessMatch(23156);
        if (var2 == null) {
          AsyncUrlDownload.field_h = 10;
        } else {
          if (!var2.field_b) {
            AsyncUrlDownload.field_h = 10;
          } else {
            AsyncUrlDownload.field_h = 3;
          }
        }
    }

    final void recordCheckDisplayTime(byte param0) {
        if (param0 != 26) {
          return;
        }
        if (this.field_t.isKingInCheck(0, 77)) {
          BirthDateValidator.field_i = SettingsTextAndOverlayState.field_a;
        } else {
          if (this.field_t.isKingInCheck(4096, 67)) {
            BirthDateValidator.field_i = SettingsTextAndOverlayState.field_a;
          }
        }
    }

    private final boolean isMatchResultTransitionActive(int param0) {
        if (param0 != 25) {
          this.field_e = -42;
        }
        return this.field_d - 50 < 25 ? true : false;
    }

    private final void queueMatchStatsSubmission(int param0) {
        if (null == VertexNormalAccumulator.field_e &&
          this.field_f > 0) {
          VertexNormalAccumulator.field_e = new ChessMatchStatsSubmission(36, 65499, this.field_o, this.field_x, this.field_z, this.field_s, new int[]{this.field_f});
          if (!PcmOutputWorker.isSignedOutLobbyMode(-3)) {
            RegistrationAgreementPane.queueHighscoreSubmission(VertexNormalAccumulator.field_e, -124, 3);
          }
        }
        if (param0 <= 101) {
          this.field_s = 80;
        }
    }

    private final void updateMatchChatToggle(boolean param0, int param1) {
        boolean stackIn_23_0 = false;
        int var3;
        int var4;
        float var5;
        int var6;
        var6 = Chess.field_G;
        if (param1 != -2) {
          this.handleBoardSquareSelection(69);
        }
        if (this.field_b) {
          IntHashTable.field_b.field_q = AchievementNotification.field_l;
          if (!SocketConnector.field_f) {
            if (DisplayNameSelectionPanel.field_O <= 1) {
              if (DisplayNameSelectionPanel.field_O == 1) {
                IntHashTable.field_b.field_q = ModalDialogHost.field_U;
              } else {
                IntHashTable.field_b.field_q = FrameAndChatAssets.field_c;
              }
            } else {
              IntHashTable.field_b.field_q = MatchingFieldValidator.substituteIndexedPlaceholders(SectorCacheStore.field_d, new String[]{Integer.toString(DisplayNameSelectionPanel.field_O)}, (byte) -67);
            }
          }
          IntHashTable.field_b.field_q = IntHashTable.field_b.field_q.toUpperCase();
          var3 = 10 + ClientOverlayAndReplySupport.field_b.stringWidth(IntHashTable.field_b.field_q);
          var4 = -IntHashTable.field_b.field_c + 108;
          if (var3 < var4) {
            IntHashTable.field_b.field_l = var4;
            var3 = var4;
          }
          var5 = 0.05000000074505806f * (-0.5f + ((float)var3 - FullscreenFocusCanvas.field_h));
          FullscreenFocusCanvas.field_h = FullscreenFocusCanvas.field_h + var5;
          IntHashTable.field_b.field_k = -2 - IntHashTable.field_b.field_c + AccountNameAvailabilityValidator.field_m.field_wb;
          IntHashTable.field_b.field_i = 5;
          IntHashTable.field_b.field_l = IntHashTable.field_b.field_c + (int)FullscreenFocusCanvas.field_h;
        }
        if (this.field_b) {
          if (param0) {
            IntHashTable.field_b.updateButtonClickState((byte) -95);
            if (IntHashTable.field_b.field_d) {
              stackIn_23_0 = !(SocketConnector.field_f);
              SocketConnector.field_f = stackIn_23_0;
              if (SocketConnector.field_f) {
                DisplayNameSelectionPanel.field_O = 0;
              }
            }
          } else {
            EncodedNameLoginCredentials.field_k = false;
          }
        } else {
          EncodedNameLoginCredentials.field_k = false;
        }
    }

    private final void processBoardOrbitControls(byte param0) {
        if (this.field_g) {
          if (ScrollableLobbyPane.field_Jb[96]) {
            this.field_t.increaseCameraYaw(48);
          }
          if (ScrollableLobbyPane.field_Jb[97]) {
            this.field_t.decreaseCameraYaw(-28628);
          }
          if (ScrollableLobbyPane.field_Jb[98]) {
            this.field_t.decreaseCameraTilt(param0 ^ -9);
          }
          if (ScrollableLobbyPane.field_Jb[99]) {
            this.field_t.increaseCameraTilt(-4083);
          }
        }
        if (this.field_g) {
          if (EmailFormatValidator.field_n.field_d) {
            this.field_t.increaseCameraYaw(103);
          }
          if (IndexedSpriteState.field_g.field_d) {
            this.field_t.decreaseCameraYaw(-28628);
          }
          if (ClientAudioAndRenderSupport.field_d.field_d) {
            this.field_t.decreaseCameraTilt(91);
          }
          if (SpriteDecodeAndDisplaySupport.field_b.field_d) {
            this.field_t.increaseCameraTilt(-4083);
          }
        }
        if (-2 != this.field_B.field_f) {
        } else {
          if (!TextFieldFrameRenderer.field_s.field_d) {
          } else {
            if (this.field_g) {
              this.field_t.saveCameraOrbit(1);
              TextFieldFrameRenderer.field_s.field_q = NodeHashTableIterator.field_f;
            } else {
              TextFieldFrameRenderer.field_s.field_q = LobbyOutputAndQuickChatSupport.field_f;
            }
            this.field_g = !this.field_g ? true : false;
            this.field_y = true;
          }
        }
        if (param0 != -126) {
          this.sendResignRequest(28);
        }
    }

    final void drawChessMatchFrame(int param0, boolean param1) {
        int var8 = 0;
        int stackIn_54_0 = 0;
        int stackIn_57_0 = 0;
        int stackIn_60_0 = 0;
        int var4;
        int var5;
        int var6;
        int var7;
        String var9;
        BinaryBitmapFont var10;
        int var11;
        int var12;
        int var13;
        int var14;
        int var15;
        int var16;
        int var17;
        int var18;
        int var19;
        String var20;
        int[] var24;
        var19 = Chess.field_G;
        var24 = SoftwareRasterizer.field_d;
        var4 = SoftwareRasterizer.field_h;
        var5 = SoftwareRasterizer.field_c;
        if (this.field_b && (!(SettingsTextAndOverlayState.field_a >= 400) ||
          SettingsTextAndOverlayState.field_c) && !DefaultTextWidgetRenderer.field_h) {
          ResourceArchive.field_c.bindAsRenderTarget();
        }
        if (DefaultTextWidgetRenderer.field_h) {
          EncodedNameLoginCredentials.field_j.setAsRasterTarget(48);
        }
        if (-2 == this.field_B.field_f ||
          this.isMatchResultTransitionActive(25)) {
          if (!this.field_y) {
            if (!this.field_g) {
              this.field_t.drawFlatChessBoard(this.shouldFlipOnlineBoard(param0 ^ 16777215), param1, SettingsTextAndOverlayState.field_a, PasswordLoginCredentials.getBoardVerticalOffset((byte) -63), (byte) -102, true);
            } else {
              this.field_t.drawProjectedChessBoard(-63);
            }
          } else {
            this.field_t.drawProjectedChessBoard(-66);
          }
        }
        if (this.field_B.field_f != -2) {
          if (this.isMatchResultTransitionActive(param0 - 16777190)) {
            this.drawMatchStatusPanels((byte) -106);
          }
        } else {
          this.drawMatchStatusPanels((byte) -106);
        }
        var6 = ClientOverlayAndReplySupport.field_b.field_C + (2 + ClientOverlayAndReplySupport.field_b.field_t);
        var7 = var6 / 2;
        for (var8 = 0; var8 < this.field_B.field_h; var8++) {
          regionExit1: {
            if (~this.field_a == ~var8) {
              if ((this.field_B.field_e & 1 << var8) == 0) {
                if (this.field_B.field_d) {
                  break regionExit1;
                }
                if (0 == (this.field_B.field_m & 1 << var8)) {
                  break regionExit1;
                }
                var9 = LobbyActionPackets.field_a;
              } else {
                var9 = WidgetThemeAndTooltipStyle.field_i;
              }
            } else {
              var20 = this.field_B.field_i[var8];
              var9 = var20;
              var9 = var20;
              var9 = var20;
              if ((1 << var8 & this.field_A) == 0) {
                if (0 != (1 << var8 & this.field_B.field_c)) {
                  if (!this.field_m) {
                    var9 = MatchingFieldValidator.substituteIndexedPlaceholders(QuickChatMenuSupport.field_d, new String[]{var20}, (byte) -93);
                  } else {
                    var9 = MatchingFieldValidator.substituteIndexedPlaceholders(LobbyActionAndBoardResources.field_f, new String[]{var20}, (byte) -55);
                  }
                } else {
                  if ((this.field_B.field_e & 1 << var8) != 0) {
                    var9 = MatchingFieldValidator.substituteIndexedPlaceholders(ChessPieceAndFontSupport.field_a, new String[]{var20}, (byte) -71);
                  } else {
                    if (this.field_B.field_d) {
                      break regionExit1;
                    }
                    if ((1 << var8 & this.field_B.field_m) == 0) {
                      break regionExit1;
                    }
                    var9 = MatchingFieldValidator.substituteIndexedPlaceholders(AccountSessionState.field_a, new String[]{var9}, (byte) -68);
                  }
                }
              } else {
                if ((1 << var8 & this.field_B.field_e) == 0) {
                  var9 = MatchingFieldValidator.substituteIndexedPlaceholders(LobbyNoticeAndLoadingText.field_a, new String[]{var20}, (byte) -97);
                } else {
                  var9 = MatchingFieldValidator.substituteIndexedPlaceholders(BoundedRandomAccessFile.field_d, new String[]{var20}, (byte) -118);
                }
              }
            }
            var10 = WeightedLruCache.field_k;
            var11 = var6;
            var12 = ((BitmapFont) ((Object) var10)).stringWidth(var9) + 2 * var7;
            var13 = -var12 + (PasswordLoginCredentials.field_d.field_i + PasswordLoginCredentials.field_d.field_l);
            var14 = PasswordLoginCredentials.field_d.field_k - 2 - var6;
            stackIn_54_0 = (this.field_B.field_l != this.field_B.field_k) ? 1 : 0;
            var15 = stackIn_54_0;
            stackIn_57_0 = (var15 == 0) ? 16777215 : 1;
            var16 = stackIn_57_0;
            stackIn_60_0 = (var15 != 0) ? 16777215 : 1;
            var17 = stackIn_60_0;
            var18 = 127 + (int)(Math.sin((double)SettingsTextAndOverlayState.field_a / 7.9) * 127.0);
            SoftwareRasterizer.fillRoundedRectangleAlpha(var13, var14, var12, var11, var11 / 2 - 1, var16, 128);
            SoftwareRasterizer.drawRoundedRectangleOutline(var13, var14, var12, var11, var11 / 2 - 1, var16);
            ((BitmapFont) ((Object) var10)).drawStringAlpha(var9, var13 + var7, var14 + ((BitmapFont) ((Object) var10)).field_C, var17, var16, var18);
          }
        }
        AccountActionButtonRenderer.drawAchievementToast(param0);
        if (this.field_b) {
          this.drawMatchChatToggle(1, param1);
          if (!DefaultTextWidgetRenderer.field_h) {
            if (SettingsTextAndOverlayState.field_a >= 400) {
              if (SettingsTextAndOverlayState.field_c) {
                SettingsTextAndOverlayState.field_c = false;
                SoftwareRasterizer.clearRaster();
                SoftwareRasterizer.setRasterBuffer(var24, var4, var5);
              }
            } else {
              this.drawOnlineMatchIntro(-104, SettingsTextAndOverlayState.field_a, false);
              SoftwareRasterizer.setRasterBuffer(var24, var4, var5);
              ResourceArchive.field_c.drawWithOpacity(0, 0, 64);
            }
          }
        }
        boolean decompiledFrameRemainder0 = true;
        SoftwareRasterizer.resetClip();
        if (this.field_B.field_f != -2 &&
          !this.field_p) {
          this.field_p = true;
          if (ArchiveSourceManager.field_i &&
            MatchingFieldValidator.field_p != null &&
            MatchingFieldValidator.field_p.field_b) {
            if (MatchingFieldValidator.field_p.field_a == MatchingFieldValidator.field_p.field_B.field_f) {
              LoginPanel.playClientSoundEffect(ResourceArchive.field_l[9], 125);
            } else {
              LoginPanel.playClientSoundEffect(ResourceArchive.field_l[10], 50);
            }
            decompiledFrameRemainder0 = false;
          }
          else {
            LoginPanel.playClientSoundEffect(ResourceArchive.field_l[9], param0 - 16777133);
          }
        }
        if (!DefaultTextWidgetRenderer.field_h) {
          PasswordLoginCredentials.field_d.field_i = TextFieldFrameRenderer.field_s.field_i - (-TextFieldFrameRenderer.field_s.field_l + PasswordLoginCredentials.field_d.field_l);
          PasswordLoginCredentials.field_d.field_k = IntHashTable.field_b.field_k;
          if (PasswordLoginCredentials.field_d.field_q == null) {
            ClientAudioAndRenderSupport.applyMatchButtonStyle(-124);
          }
          WhirlpoolHasher.applyMatchButtonStyle(PasswordLoginCredentials.field_d, param0 - 16777215);
          PasswordLoginCredentials.field_d.drawButtonForPointerState((byte) 126);
        }
        if (TypeZeroEncodedNameCredentials.field_t >= 2 &&
          ByteArrayPoolSupport.field_c) {
          ClientOverlayAndReplySupport.field_b.drawString("FPS: " + LobbyAndLogoSupport.field_a, 0, ClientOverlayAndReplySupport.field_b.field_q, 1, -1);
        }
    }

    private final void queueChessAchievement(int param0, int param1, int param2) {
        if (param0 >= -1) {
          return;
        }
        if (!this.field_m) {
          return;
        }
        int var4 = 1 << param1;
        if ((TextFieldFrameRenderer.field_w & var4) != 0) {
          return;
        }
        ChatAndSpriteState.field_b = ChatAndSpriteState.field_b | var4;
        TextFieldFrameRenderer.field_w = TextFieldFrameRenderer.field_w | var4;
        IndexedSpriteState.field_l.addFirst((IntrusiveNode) (new AchievementNotification(param1)), (byte) 98);
        WidgetThemeAndTooltipStyle.field_e.addFirst((IntrusiveNode) (new ChessAchievementSubmission(param1, param2, this.field_D, this.field_E, this.field_j, this.field_r)), (byte) 98);
    }

    final void sendResignRequest(int param0) {
        if (!this.field_b) {
          throw new IllegalStateException();
        }
        EditableTextField.field_U.writeCipheredByte(59, -54);
        if (param0 < 2) {
          this.drawMatchChatToggle(-43, false);
        }
    }

    private final void recordSpecialMoveAchievements(int param0, boolean param1, boolean param2) {
        int var4;
        if (!param1) {
          this.field_l = 49;
        }
        if (this.field_b &&
          this.field_B.field_l == this.field_a &&
          !param2 &&
          this.field_t.getSelectedSquare(0) != -1 && param0 != -1) {
          if (5 == this.field_l) {
            this.queueChessAchievement(-76, 0, 255);
          }
          var4 = this.field_t.getSelectedSquare(0);
          if ((-16773121 & this.field_t.field_f[var4]) == 6 && (Math.abs(var4 - param0) == 2 ||
            Math.abs(-param0 + var4) == 3)) {
            this.queueChessAchievement(-96, 1, 254);
          }
        }
    }

    final void advanceMatchTick(byte param0, boolean param1) {
        Object stackIn_13_0;
        ChessBoardRenderer stackIn_13_1;
        double stackIn_13_2;
        int stackIn_13_3;
        Object stackIn_14_0;
        double stackIn_14_4;
        ChessBoardRenderer stackIn_42_0 = null;
        int stackIn_42_1 = 0;
        int stackIn_43_2 = 0;
        int var3;
        int var4;
        int var5;
        var5 = Chess.field_G;
        SettingsTextAndOverlayState.field_a = SettingsTextAndOverlayState.field_a + 1;
        var3 = -BirthDateValidator.field_i + SettingsTextAndOverlayState.field_a;
        this.field_r = this.field_r + 1;
        if (50 <= var3 &&
          var3 >= 100) {
        }
        if (-2 != this.field_B.field_f) {
          this.field_d = this.field_d + 1;
        }
        this.field_z = this.field_z + 1;
        this.field_s = this.field_s + 1;
        this.field_j = this.field_j + this.field_D;
        var4 = 121 % ((28 - param0) / 33);
        if (param1) {
          EmailFormatValidator.field_n.updateSpriteButtonInput(125);
          IndexedSpriteState.field_g.updateSpriteButtonInput(-108);
          ClientAudioAndRenderSupport.field_d.updateSpriteButtonInput(-88);
          SpriteDecodeAndDisplaySupport.field_b.updateSpriteButtonInput(87);
          TextFieldFrameRenderer.field_s.updateButtonClickState((byte) -95);
          this.processBoardOrbitControls((byte) -126);
          this.updateBoardOrbitFromPointerDrag(false);
          if (this.field_y) {
            if (this.field_g) {
              this.field_y = this.field_t.restoreSavedCameraOrbit((byte) 15);
            } else {
              stackIn_13_0 = this;
              stackIn_13_1 = this.field_t;
              stackIn_13_2 = -1.4626215563702156;
              stackIn_13_3 = 42;
              if (this.shouldFlipOnlineBoard(0)) {
                stackIn_14_0 = this;
                stackIn_14_4 = 0.0;
              } else {
                stackIn_14_0 = this;
                stackIn_14_4 = 3.141592653589793;
              }
              this.field_y = ((ChessBoardRenderer) (Object) stackIn_13_1).stepCameraTowardsOrbit(stackIn_13_2, (byte) stackIn_13_3, stackIn_14_4);
            }
          }
          if (!AccountAndLobbyOverlaySupport.isLobbyOverlayActive((byte) 113) &&
            QuickChatCacheSupport.field_d == 1) {
            this.field_o = this.field_o ^ 5 << this.field_x;
            this.field_E = this.field_E - StartupProgressSupport.field_f;
            this.field_j = this.field_j + StartupProgressSupport.field_f;
            this.field_s = this.field_s + TextHotspotBounds.field_m;
            this.field_x = this.field_x ^ 5 << this.field_x;
            this.field_z = this.field_z + TextHotspotBounds.field_m;
            this.handleBoardSquareSelection(-1);
          }
        }
        if (this.field_b) {
          if (SettingsTextAndOverlayState.field_a >= 400) {
            if (this.field_B.field_k == this.field_B.field_l &&
              1 < this.field_e) {
              this.field_e = this.field_e - 1;
            } else {
              if (this.field_B.field_k != this.field_B.field_l &&
                1 < this.field_v) {
                this.field_v = this.field_v - 1;
              }
            }
          }
        } else {
          if (this.field_B.field_l != 0) {
            this.field_v = this.field_v - 1;
          } else {
            this.field_e = this.field_e - 1;
          }
          if (this.field_e != 0) {
            if (0 == this.field_v) {
              this.field_B.field_f = 0;
            }
          } else {
            this.field_B.field_f = 1;
          }
        }
        stackIn_42_0 = this.field_t;
        stackIn_42_1 = -110;
        stackIn_43_2 = (this.field_B.field_l == this.field_B.field_k) ? 0 : 4096;
        if (!((ChessBoardRenderer) (Object) stackIn_42_0).isStalemated(stackIn_42_1, stackIn_43_2)) {
          if (this.field_t.isCheckmated((byte) 61, 0)) {
            this.field_B.field_f = 1;
          } else {
            if (this.field_t.isCheckmated((byte) 61, 4096)) {
              this.field_B.field_f = 0;
            }
          }
        } else {
          this.field_B.field_f = -3;
        }
        if (this.field_B.field_f != -2 &&
          !this.isMatchResultTransitionActive(25)) {
          if (!this.field_B.field_d) {
            if (!this.field_b) {
              AsyncUrlDownload.field_h = 10;
            } else {
              AsyncUrlDownload.field_h = 3;
            }
          }
          this.field_B.markMatchFinished((byte) 93, this.field_B.field_f);
        }
        if (2 <= TypeZeroEncodedNameCredentials.field_t) {
        }
        boolean decompiledFrameRemainder0 = true;
        this.updateMatchChatToggle(param1, -2);
        if (this.field_b &&
          !DefaultTextWidgetRenderer.field_h &&
          SettingsTextAndOverlayState.field_a >= 400 && (-1 == IntrusiveDeque.field_f ||
          -1 == AsyncUrlDownload.field_h)) {
          PasswordLoginCredentials.field_d.field_C = true;
          if (!(!PasswordLoginCredentials.field_d.field_d)) {
            this.sendResignRequest(57);
          }
          decompiledFrameRemainder0 = false;
        }
        else {
          PasswordLoginCredentials.field_d.field_C = false;
        }
        PasswordLoginCredentials.field_d.updateButtonClickState((byte) -95);
    }

    ChessMatchSession(boolean param0, int param1, String[] param2, int param3, int param4, boolean param5) {
        int dupTemp$0 = 0;
        boolean stackIn_4_1 = false;
        boolean stackIn_7_0 = false;
        int stackIn_10_0 = 0;
        boolean stackIn_13_1 = false;
        ChessBoardRenderer stackIn_17_1 = null;
        ChessBoardRenderer stackIn_17_2 = null;
        ChessBoardRenderer stackIn_18_1 = null;
        ChessBoardRenderer stackIn_18_2 = null;
        boolean stackIn_18_3 = false;
        RuntimeException stackIn_27_0 = null;
        StringBuilder stackIn_27_1 = null;
        String stackIn_28_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var7 = null;
        this.field_p = false;
        this.field_j = 4194336;
        this.field_E = 16777219;
        this.field_c = false;
        this.field_r = -17;
        this.field_k = false;
        this.field_g = true;
        this.field_D = 0;
        this.field_f = 0;
        this.field_F = new int[4];
        this.field_y = false;
        try {
          stackIn_4_1 = (param5);
          this.field_m = stackIn_4_1;
          stackIn_7_0 = !(DefaultTextWidgetRenderer.field_h);
          SettingsTextAndOverlayState.field_c = stackIn_7_0;
          BirthDateValidator.field_i = -1000;
          this.field_d = 0;
          this.field_n = -1;
          stackIn_10_0 = (DefaultTextWidgetRenderer.field_h) ? 400 : 0;
          SettingsTextAndOverlayState.field_a = stackIn_10_0;
          this.field_w = -1;
          TextFieldFrameRenderer.field_s = new RoundedTextButton(552, 10, 81, 24, LobbyOutputAndQuickChatSupport.field_f);
          WhirlpoolHasher.applyMatchButtonStyle(TextFieldFrameRenderer.field_s, 0);
          EmailFormatValidator.field_n = new SpriteStateButton(554, 62, PlayerReportPacketSupport.field_b, ContactRosterAndTextSupport.field_d, (RgbSprite) null, false, true);
          IndexedSpriteState.field_g = new SpriteStateButton(606, 62, ConnectionStageAndAccountUiSupport.field_c, ProgressMessageDialog.field_rb, (RgbSprite) null, false, true);
          ClientAudioAndRenderSupport.field_d = new SpriteStateButton(580, 37, FrameAndChatAssets.field_d, WhirlpoolHasher.field_e, (RgbSprite) null, false, true);
          SpriteDecodeAndDisplaySupport.field_b = new SpriteStateButton(580, 89, SingleChildWidgetContainer.field_G, ProgressMessageDialog.field_xb, (RgbSprite) null, false, true);
          ScrollableLobbyPanel.field_Fb = new HorizontalSpriteSlider(100, 100, 108, ContentTransitionDialog.field_bb[0], ChatColorAndFrameSupport.field_c, ContentTransitionDialog.field_bb[1], QuickChatPhraseDefinition.field_t, (RgbSprite) null);
          this.field_a = param3;
          this.field_C = param4;
          stackIn_13_1 = (param0);
          this.field_b = stackIn_13_1;
          ScrollableLobbyPanel.field_Fb.field_x = -1;
          if (!this.field_b) {
            LoginPanel.playClientSoundEffect(ResourceArchive.field_l[11], 94);
          }
          this.field_o = 322371584;
          this.field_z = 0;
          this.field_x = 64206;
          this.field_B = new ChessMatchState(param1, param2, 0);
          this.field_B.field_f = -2;
          stackIn_17_1 = null;
          stackIn_17_2 = null;
          if (this.field_C != 0) {
            stackIn_18_1 = null;
            stackIn_18_2 = null;
            stackIn_18_3 = false;
          } else {
            stackIn_18_1 = null;
            stackIn_18_2 = null;
            stackIn_18_3 = true;
          }
          this.field_t = new ChessBoardRenderer(stackIn_18_3);
          if (!this.field_b) {
            this.field_B.setActiveTurn(0, 255, 0);
            dupTemp$0 = PacketBuffer.field_j[this.field_B.field_j];
            this.field_v = dupTemp$0;
            this.field_e = dupTemp$0;
          } else {
            this.field_v = -1000;
            this.field_e = -1000;
          }
          if (this.field_b &&
            this.field_C == 1) {
            this.field_t.setCameraOrbit(-0.7853981633974483, 0.0, true);
            return;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7 = decompiledCaughtException;
          stackIn_27_0 = var7;
          stackIn_27_1 = new StringBuilder().append("un.<init>(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_28_2 = "null";
          } else {
            stackIn_28_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_27_0), ((StringBuilder) (Object) stackIn_27_1).append(stackIn_28_2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(')').toString());
        }
    }

    static {
        field_h = "Remove <%0> from friend list";
        field_i = "Hide game chat";
    }
}
