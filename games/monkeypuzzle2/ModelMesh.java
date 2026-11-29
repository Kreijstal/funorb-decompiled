/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ModelMesh {
    int[] field_J;
    byte field_D;
    short field_k;
    int field_G;
    int[] field_B;
    short[] field_p;
    int[] field_E;
    short[] field_m;
    short[] field_c;
    short[] field_L;
    short[] field_O;
    short[] field_C;
    short[] field_I;
    short[] field_u;
    static LoginCredentialKind field_g;
    short[] field_n;
    short[] field_h;
    short[] field_M;
    int[] field_o;
    private boolean field_i;
    int field_x;
    int field_q;
    short[] field_z;
    short[] field_l;
    int[] field_w;
    int field_j;
    short[] field_d;
    short field_e;
    byte[] field_N;
    int[] field_F;
    short field_r;
    int[] field_s;
    int field_b;
    int[] field_H;
    short[] field_a;
    int[] field_v;
    short[] field_A;
    static MenuSelectionController field_f;
    short[] field_y;
    int field_t;
    short[] field_K;

    final void scaleVertices(int param0, int param1, int param2, int param3, boolean param4) {
        int var7 = MonkeyPuzzle2.field_F ? 1 : 0;
        int var6 = 0;
        if (param4) {
          return;
        }
        while (var6 < this.field_e) {
          this.field_O[var6] = (short)(this.field_O[var6] * param1 / param3);
          this.field_M[var6] = (short)(param0 * this.field_M[var6] / param3);
          this.field_z[var6] = (short)(param2 * this.field_z[var6] / param3);
          var6++;
        }
        this.invalidateBounds((byte) -113);
    }

    private final void invalidateBounds(byte param0) {
        if (param0 > -97) {
          ModelMesh.initializePunctuationKeyMappings(3);
        }
        this.field_i = false;
    }

    final void translateVertices(int param0, byte param1, int param2, int param3) {
        int var6 = MonkeyPuzzle2.field_F ? 1 : 0;
        int var5 = 0;
        if (param1 <= 11) {
          return;
        }
        while (this.field_e > var5) {
          this.field_O[var5] = (short)(this.field_O[var5] + param2);
          this.field_M[var5] = (short)(this.field_M[var5] + param3);
          this.field_z[var5] = (short)(this.field_z[var5] + param0);
          var5++;
        }
        this.invalidateBounds((byte) -119);
    }

    final static void loadGameplayArt(ResourceArchive param0, ResourceArchive param1, ResourceArchive param2, ResourceArchive param3, int param4) {
        IndexedSprite[] var13 = null;
        Sprite var14 = null;
        Sprite[] var6 = null;
        int var7 = 0;
        Sprite[] var15 = null;
        Sprite[] var16 = null;
        Sprite[] var8 = null;
        Sprite[] array$0 = null;
        Sprite[] var17 = null;
        Sprite var11_ref_le = null;
        IndexedSprite[] var18 = null;
        IndexedSprite[] var9 = null;
        int[] var20 = null;
        int[] var19 = null;
        int[] var10 = null;
        int var11 = 0;
        int var6_int = 0;
        int var8_int = 0;
        int var9_int = 0;
        int var10_int = 0;
        int var12 = MonkeyPuzzle2.field_F ? 1 : 0;
        int var6_intLifetime1;
        int var6_intLifetime2;
        int var8_intLifetime1;
        int var8_intLifetime2;
        int var9_intLifetime1;
        int var9_intLifetime2;
        int var9_intLifetime3;
        int var10_intLifetime1;
        int var10_intLifetime2;
        int var10_intLifetime3;
        try {
          RichTextLayout.field_r = SecondaryNodeHashTable.loadBinaryBitmapFontByName(true, "", param0, param3, "big_font");
          BoundedRandomAccessFile.field_e = SecondaryNodeHashTable.loadBinaryBitmapFontByName(true, "kartika13", param2, param1, "");
          AchievementNoticeAndErrorSupport.field_i = SceneDistortionAndSpriteSupport.loadRgbSpriteByName(param3, "background", param4 + 16711680, "");
          RiverAssetsAndShutdownSupport.field_a = GuestPlayConfirmationForm.loadRgbSpriteFramesByName(false, "", param3, "river_background");
          var13 = DiskCacheWorker.loadIndexedSpriteFramesByName("", "jungle_background", param3, false);
          PlayerStatsRequest.field_k = var13[0];
          PlayerStatsRequest.field_k.encodeTransparentRuns();
          GameConnectionPhase.field_b = var13[1].toRgbSprite();
          DomainValidationAndNoticeSupport.field_a = DiskCacheWorker.loadIndexedSpriteFramesByName("", "waterfall_background", param3, false);
          for (var6_int = 0; var6_int < DomainValidationAndNoticeSupport.field_a.length; var6_int++) {
            DomainValidationAndNoticeSupport.field_a[var6_int].encodeTransparentRuns();
          }
          RasterRestoreAndSpriteSupport.field_a = SceneDistortionAndSpriteSupport.loadRgbSpriteByName(param3, "aztec_background", param4 + 16711680, "");
          DisplayMode.field_d = new IndexedSprite[4];
          DisplayMode.field_d[0] = PasswordValidator.loadFirstIndexedSpriteByName("", param3, (byte) 118, "river_borders");
          DisplayMode.field_d[1] = PasswordValidator.loadFirstIndexedSpriteByName("", param3, (byte) 118, "jungle_borders");
          DisplayMode.field_d[2] = PasswordValidator.loadFirstIndexedSpriteByName("", param3, (byte) 118, "waterfall_borders");
          DisplayMode.field_d[3] = PasswordValidator.loadFirstIndexedSpriteByName("", param3, (byte) 118, "aztec_borders");
          for (var6_intLifetime1 = 0; var6_intLifetime1 < DisplayMode.field_d.length; var6_intLifetime1++) {
            DisplayMode.field_d[var6_intLifetime1].encodeTransparentRuns();
          }
          ByteStorage.field_b = SceneDistortionAndSpriteSupport.loadRgbSpriteByName(param1, "unachieved", 16711680, "basic");
          AccountFormTextValue.field_e = SceneDistortionAndSpriteSupport.loadRgbSpriteByName(param1, "orbcoin", 16711680, "basic");
          SceneDistortionAndSpriteSupport.loadRgbSpriteByName(param1, "locked", 16711680, "basic");
          GuestPlayConfirmationForm.field_E = GuestPlayConfirmationForm.loadRgbSpriteFramesByName(false, "", param3, "totems");
          StartupStatusAndSpriteResources.field_a = GuestPlayConfirmationForm.loadRgbSpriteFramesByName(false, "", param3, "vines");
          NoticeAndStartupArtwork.field_f = GuestPlayConfirmationForm.loadRgbSpriteFramesByName(false, "", param3, "birds");
          LoginPanel.field_K = GuestPlayConfirmationForm.loadRgbSpriteFramesByName(false, "", param3, "blocks");
          for (var6_intLifetime2 = 0; StartupStatusAndSpriteResources.field_a.length > var6_intLifetime2; var6_intLifetime2++) {
            var14 = new Sprite(2 + StartupStatusAndSpriteResources.field_a[var6_intLifetime2].field_m, StartupStatusAndSpriteResources.field_a[var6_intLifetime2].field_n + 1);
            var14.bindAsRenderTarget();
            StartupStatusAndSpriteResources.field_a[var6_intLifetime2].draw(1, 0);
            var14.addOutline(1);
            StartupStatusAndSpriteResources.field_a[var6_intLifetime2] = var14;
          }
          ClientRasterAndVectorSupport.field_a.setAsRasterTarget((byte) 120);
          AwtRasterBuffer.field_a[param4] = GuestPlayConfirmationForm.loadRgbSpriteFramesByName(false, "", param3, "sprite_explorer_idle");
          AwtRasterBuffer.field_a[4] = GuestPlayConfirmationForm.loadRgbSpriteFramesByName(false, "", param3, "sprite_explorer_celebrate_maj");
          AwtRasterBuffer.field_a[3] = GuestPlayConfirmationForm.loadRgbSpriteFramesByName(false, "", param3, "sprite_explorer_celebrate_min");
          AwtRasterBuffer.field_a[2] = GuestPlayConfirmationForm.loadRgbSpriteFramesByName(false, "", param3, "sprite_explorer_climbing");
          AwtRasterBuffer.field_a[1] = GuestPlayConfirmationForm.loadRgbSpriteFramesByName(false, "", param3, "sprite_explorer_shoot");
          AwtRasterBuffer.field_a[5] = GuestPlayConfirmationForm.loadRgbSpriteFramesByName(false, "", param3, "sprite_explorer_lose");
          AwtRasterBuffer.field_a[6] = GuestPlayConfirmationForm.loadRgbSpriteFramesByName(false, "", param3, "sprite_explorer_idle_panic");
          MenuArtworkAndPointerTiming.field_a = new Sprite[8];
          var6 = GuestPlayConfirmationForm.loadRgbSpriteFramesByName(false, "", param3, "menu_titles");
          MenuArtworkAndPointerTiming.field_a[6] = var6[6];
          MenuArtworkAndPointerTiming.field_a[2] = var6[2];
          MenuArtworkAndPointerTiming.field_a[5] = var6[4];
          MenuArtworkAndPointerTiming.field_a[3] = var6[3];
          MenuArtworkAndPointerTiming.field_a[1] = var6[1];
          MenuArtworkAndPointerTiming.field_a[0] = var6[0];
          MenuArtworkAndPointerTiming.field_a[7] = var6[5];
          NameSuggestionsPanel.field_F = new Sprite[AwtRasterBuffer.field_a[0].length];
          for (var7 = 0; NameSuggestionsPanel.field_F.length > var7; var7++) {
            NameSuggestionsPanel.field_F[var7] = new Sprite(6 + AwtRasterBuffer.field_a[0][var7].field_m, AwtRasterBuffer.field_a[0][var7].field_n + 6);
            NameSuggestionsPanel.field_F[var7].bindAsRenderTarget();
            AwtRasterBuffer.field_a[0][var7].drawOpaque(3, 3);
            EmailAvailabilityQuery.expandSpriteOutline(3, 16777215, 0, false, NameSuggestionsPanel.field_F[var7].field_j, 0, NameSuggestionsPanel.field_F[var7].field_k, NameSuggestionsPanel.field_F[var7]);
          }
          ClientRasterAndVectorSupport.field_a.setAsRasterTarget((byte) 119);
          ArchiveNetworkClient.field_f = GuestPlayConfirmationForm.loadRgbSpriteFramesByName(false, "", param3, "catapult");
          DebouncedFieldValidator.field_d = SceneDistortionAndSpriteSupport.loadRgbSpriteByName(param3, "sun", 16711680, "");
          AsyncUrlDownload.field_i = SceneDistortionAndSpriteSupport.loadRgbSpriteByName(param3, "moon", param4 ^ 16711680, "");
          Bzip2State.field_D = new Sprite[5];
          Bzip2State.field_D[0] = SceneDistortionAndSpriteSupport.loadRgbSpriteByName(param3, "world_one_complete", 16711680, "");
          Bzip2State.field_D[1] = SceneDistortionAndSpriteSupport.loadRgbSpriteByName(param3, "world_two_complete", 16711680, "");
          Bzip2State.field_D[2] = SceneDistortionAndSpriteSupport.loadRgbSpriteByName(param3, "world_three_complete", 16711680, "");
          Bzip2State.field_D[3] = SceneDistortionAndSpriteSupport.loadRgbSpriteByName(param3, "world_four_complete", 16711680, "");
          Bzip2State.field_D[4] = SceneDistortionAndSpriteSupport.loadRgbSpriteByName(param3, "game_complete", 16711680, "");
          GameConnectionPhase.field_d = SceneDistortionAndSpriteSupport.loadRgbSpriteByName(param3, "game_over", 16711680, "");
          PlayerStatsRequest.field_i = GuestPlayConfirmationForm.loadRgbSpriteFramesByName(false, "", param3, "water");
          PasswordPolicySupport.field_d = SceneDistortionAndSpriteSupport.loadRgbSpriteByName(param3, "map", param4 ^ 16711680, "");
          var15 = GuestPlayConfirmationForm.loadRgbSpriteFramesByName(false, "", param3, "monkeys_idle");
          for (var8_int = 0; var8_int < 5; var8_int++) {
            DelayedIncomingPacket.field_f[0][var8_int] = new Sprite[4];
            var9_int = var8_int;
            var10_int = 0;
            while (20 > var9_int) {
              DelayedIncomingPacket.field_f[0][var8_int][var10_int] = new Sprite(var15[var9_int].field_m, var15[var9_int].field_n);
              DelayedIncomingPacket.field_f[0][var8_int][var10_int] = var15[var9_int];
              var10_int++;
              var9_int += 5;
            }
          }
          var16 = GuestPlayConfirmationForm.loadRgbSpriteFramesByName(false, "", param3, "monkeys_falling");
          for (var8_intLifetime1 = 0; 5 > var8_intLifetime1; var8_intLifetime1++) {
            DelayedIncomingPacket.field_f[1][var8_intLifetime1] = new Sprite[4];
            var9_intLifetime1 = var8_intLifetime1;
            var10_intLifetime1 = 0;
            while (var9_intLifetime1 < 20) {
              DelayedIncomingPacket.field_f[1][var8_intLifetime1][var10_intLifetime1] = new Sprite(var16[var9_intLifetime1].field_m, var16[var9_intLifetime1].field_n);
              DelayedIncomingPacket.field_f[1][var8_intLifetime1][var10_intLifetime1] = var16[var9_intLifetime1];
              var9_intLifetime1 += 5;
              var10_intLifetime1++;
            }
          }
          DequeCursor.field_a = GuestPlayConfirmationForm.loadRgbSpriteFramesByName(false, "", param3, "basket");
          NoticeAndStartupArtwork.field_g = SceneDistortionAndSpriteSupport.loadRgbSpriteByName(param3, "raft", 16711680, "");
          VineAndMenuLayoutSupport.field_d = SceneDistortionAndSpriteSupport.loadRgbSpriteByName(param3, "arrow", 16711680, "");
          StatefulStyledWidget.field_t = GuestPlayConfirmationForm.loadRgbSpriteFramesByName(false, "", param3, "sprite_coconuts");
          MouseInputHandler.field_a = GuestPlayConfirmationForm.loadRgbSpriteFramesByName(false, "", param3, "gecko");
          SpriteState.field_p = GuestPlayConfirmationForm.loadRgbSpriteFramesByName(false, "", param3, "waterfall_central");
          HighscoreAndMeshSupport.field_c = GuestPlayConfirmationForm.loadRgbSpriteFramesByName(false, "", param3, "waterfall_bottom");
          MouseWheelInput.field_a[0] = GuestPlayConfirmationForm.loadRgbSpriteFramesByName(false, "", param3, "fish_a");
          MouseWheelInput.field_a[1] = GuestPlayConfirmationForm.loadRgbSpriteFramesByName(false, "", param3, "fish_b");
          MouseWheelInput.field_a[2] = GuestPlayConfirmationForm.loadRgbSpriteFramesByName(false, "", param3, "fish_c");
          ContentTransitionDialog.field_U = GuestPlayConfirmationForm.loadRgbSpriteFramesByName(false, "", param3, "eyes");
          IntHashTable.field_b = GuestPlayConfirmationForm.loadRgbSpriteFramesByName(false, "", param3, "achievements_large");
          NodeHashTableIterator.field_e = GuestPlayConfirmationForm.loadRgbSpriteFramesByName(false, "", param3, "menu_frame");
          PasswordValidator.field_q = GuestPlayConfirmationForm.loadRgbSpriteFramesByName(false, "", param3, "menu_monkey");
          ModalDialogHost.field_F = SceneDistortionAndSpriteSupport.loadRgbSpriteByName(param3, "menu_vine", 16711680, "");
          VineParticle.field_g = SceneDistortionAndSpriteSupport.loadRgbSpriteByName(param3, "title_logo", 16711680, "");
          UiWidget.field_f = GuestPlayConfirmationForm.loadRgbSpriteFramesByName(false, "", param3, "title_monkey");
          RankingAndMusicSupport.field_b = GuestPlayConfirmationForm.loadRgbSpriteFramesByName(false, "", param3, "title_flashes");
          NoticeAndStartupArtwork.field_c = SceneDistortionAndSpriteSupport.loadRgbSpriteByName(param3, "intro_screen", 16711680, "");
          EmailFormatValidator.field_n = SceneDistortionAndSpriteSupport.loadRgbSpriteByName(param3, "title_2", 16711680, "");
          ClientNoticeTextResources.field_f = GuestPlayConfirmationForm.loadRgbSpriteFramesByName(false, "", param3, "river");
          HighscoreTableRequest.field_f = SceneDistortionAndSpriteSupport.loadRgbSpriteByName(param3, "slider", param4 ^ 16711680, "");
          AccountNameEncodingAndStartupState.field_f = SceneDistortionAndSpriteSupport.loadRgbSpriteByName(param3, "bar", 16711680, "");
          NodeHashTableIterator.field_h = SceneDistortionAndSpriteSupport.loadRgbSpriteByName(param3, "web", 16711680, "");
          TutorialAndRasterBlendSupport.field_b = SceneDistortionAndSpriteSupport.loadRgbSpriteByName(param3, "heavy_nut", 16711680, "");
          SecondaryNodeDeque.field_c[0] = PasswordValidator.loadFirstIndexedSpriteByName("", param3, (byte) 118, "x1");
          SecondaryNodeDeque.field_c[1] = PasswordValidator.loadFirstIndexedSpriteByName("", param3, (byte) 118, "x2");
          SecondaryNodeDeque.field_c[2] = PasswordValidator.loadFirstIndexedSpriteByName("", param3, (byte) 118, "x3");
          SecondaryNodeDeque.field_c[3] = PasswordValidator.loadFirstIndexedSpriteByName("", param3, (byte) 118, "x4");
          SpriteState.field_o = GuestPlayConfirmationForm.loadRgbSpriteFramesByName(false, "", param3, "fs_frame");
          DelegatingCanvas.field_b = GuestPlayConfirmationForm.loadRgbSpriteFramesByName(false, "", param3, "fs_frame_inv");
          for (var8_intLifetime2 = 0; SecondaryNodeDeque.field_c.length > var8_intLifetime2; var8_intLifetime2++) {
            SecondaryNodeDeque.field_c[var8_intLifetime2].encodeTransparentRuns();
          }
          ValidatedTextField.field_L = GuestPlayConfirmationForm.loadRgbSpriteFramesByName(false, "", param3, "map_explorer");
          var8 = GuestPlayConfirmationForm.loadRgbSpriteFramesByName(false, "", param3, "spider");
          for (var9_intLifetime2 = 4; var9_intLifetime2 >= 0; var9_intLifetime2--) {
            array$0 = new Sprite[var8.length];
            GamePacketBuffer.field_m[var9_intLifetime2] = array$0;
            for (var10_intLifetime2 = 0; var8.length > var10_intLifetime2; var10_intLifetime2++) {
              GamePacketBuffer.field_m[var9_intLifetime2][var10_intLifetime2] = new Sprite(var8[var10_intLifetime2].field_m, var8[var10_intLifetime2].field_n);
              GamePacketBuffer.field_m[var9_intLifetime2][var10_intLifetime2].bindAsRenderTarget();
              var8[var10_intLifetime2].drawGrayModulated(0, 0, ValidationStatusWidget.field_K[var9_intLifetime2]);
            }
          }
          ClientRasterAndVectorSupport.field_a.setAsRasterTarget((byte) 113);
          var17 = IntHashTable.field_b;
          for (var10_intLifetime3 = 0; var10_intLifetime3 < var17.length; var10_intLifetime3++) {
            var11_ref_le = var17[var10_intLifetime3];
            QuickChatPhraseArchive.padSpriteToMultipleOfFour((byte) -114, var11_ref_le);
          }
          QuickChatPhraseArchive.padSpriteToMultipleOfFour((byte) -68, ByteStorage.field_b);
          for (var9_intLifetime3 = 0; var9_intLifetime3 < 300; var9_intLifetime3++) {
            ArchiveShutdownAndResponseSupport.field_h[var9_intLifetime3] = ClientClockAndRandomSupport.nextBoundedRandomInt((byte) 125, 16);
          }
          var18 = new IndexedSprite[6];
          var9 = var18;
          var9[0] = PasswordValidator.loadFirstIndexedSpriteByName("", param3, (byte) 118, "keyboard_left");
          var9[1] = PasswordValidator.loadFirstIndexedSpriteByName("", param3, (byte) 118, "keyboard_right");
          var9[2] = PasswordValidator.loadFirstIndexedSpriteByName("", param3, (byte) 118, "keyboard_enter");
          var9[3] = PasswordValidator.loadFirstIndexedSpriteByName("", param3, (byte) 118, "keyboard_space");
          var9[4] = PasswordValidator.loadFirstIndexedSpriteByName("", param3, (byte) 118, "keyboard_esc");
          var9[5] = PasswordValidator.loadFirstIndexedSpriteByName("", param3, (byte) 118, "keyboard_ctrl");
          var20 = new int[var18.length];
          var19 = var20;
          var10 = var19;
          for (var11 = 0; var11 < var20.length; var11++) {
            var10[var11] = -3 + var18[var11].field_l;
          }
          BoundedRandomAccessFile.field_e.setInlineSprites(var9, var20);
          ClientRasterAndVectorSupport.field_a.setAsRasterTarget((byte) 110);
        } catch (RuntimeException runtimeException) {
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) runtimeException), "sj.B(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + (param2 != null ? "{...}" : "null") + ',' + (param3 != null ? "{...}" : "null") + ',' + param4 + ')');
        }
    }

    final static Sprite createSolidSquareSprite(int param0, int param1, int param2) {
        int var5 = MonkeyPuzzle2.field_F ? 1 : 0;
        Sprite var6 = new Sprite(param0, param0);
        Sprite var3 = var6;
        int var4 = 0;
        if (param1 != 74) {
          return (Sprite) null;
        }
        while (var3.field_s.length > var4) {
          var6.field_s[var4] = param2;
          var4++;
        }
        return var3;
    }

    final static void initializePunctuationKeyMappings(int param0) {
        GameSocketAndFontSupport.field_c[91] = 42;
        GameSocketAndFontSupport.field_c[47] = 73;
        GameSocketAndFontSupport.field_c[93] = 43;
        GameSocketAndFontSupport.field_c[222] = 58;
        GameSocketAndFontSupport.field_c[520] = 59;
        GameSocketAndFontSupport.field_c[192] = 28;
        GameSocketAndFontSupport.field_c[59] = 57;
        GameSocketAndFontSupport.field_c[param0] = 74;
        GameSocketAndFontSupport.field_c[44] = 71;
        GameSocketAndFontSupport.field_c[46] = 72;
        GameSocketAndFontSupport.field_c[61] = 27;
        GameSocketAndFontSupport.field_c[45] = 26;
    }

    public static void clearMeshSupportStatics(int param0) {
        field_g = null;
        if (param0 != -21) {
          ModelMesh.initializePunctuationKeyMappings(40);
        }
        field_f = null;
    }

    final void computeBoundsIfNeeded(int param0) {
        int var8 = 0;
        int var2;
        int var3;
        int var4;
        int var5;
        int var6;
        int var7;
        int var9;
        int var10;
        int var11;
        int var12;
        var12 = MonkeyPuzzle2.field_F ? 1 : 0;
        if (param0 != 74) {
          this.field_y = (short[]) null;
        }
        if (this.field_i) {
          return;
        }
        this.field_i = true;
        var2 = 32767;
        var3 = 32767;
        var4 = 32767;
        var5 = -32768;
        var6 = -32768;
        var7 = -32768;
        for (var8 = 0; var8 < this.field_e; var8++) {
          var9 = this.field_O[var8];
          var10 = this.field_M[var8];
          if (var3 > var10) {
            var3 = var10;
          }
          if (var2 > var9) {
            var2 = var9;
          }
          if (var6 < var10) {
            var6 = var10;
          }
          if (var9 > var5) {
            var5 = var9;
          }
          var11 = this.field_z[var8];
          if (var11 > var7) {
            var7 = var11;
          }
          if (var11 < var4) {
            var4 = var11;
          }
        }
        this.field_t = var7;
        this.field_q = var5;
        this.field_j = var3;
        this.field_b = var6;
        this.field_G = var2;
        this.field_x = var4;
    }

    ModelMesh() {
        this.field_i = false;
        this.field_D = (byte) 0;
    }

    static {
        field_g = new LoginCredentialKind(2);
        field_f = new MenuSelectionController(1);
    }
}
