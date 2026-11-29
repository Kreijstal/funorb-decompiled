/*
 * Decompiled by CFR-JS 0.4.0.
 */
class ProgressMessageDialog extends ContentTransitionDialog implements WidgetActivationListener {
    static String[] field_mb;
    static int field_jb;
    static int field_sb;
    static String[] field_gb;
    private boolean field_lb;
    static int field_ib;
    private BitmapFont field_nb;
    private boolean field_rb;
    static int[] field_pb;
    private StripedProgressWidget field_kb;
    private boolean field_ob;
    static int[] field_qb;
    private boolean field_hb;

    final static void drawClippedDottedRectangle(int param0, int param1, int param2, int param3, byte param4) {
        int stackIn_6_0 = 0;
        int stackIn_9_0 = 0;
        int stackIn_12_0 = 0;
        int stackIn_15_0 = 0;
        RuntimeException decompiledCaughtException = null;
        int var5_int = 0;
        RuntimeException var5 = null;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        int var11Lifetime1;
        int var11Lifetime2;
        int var11Lifetime3;
        int var12Lifetime1;
        int var12Lifetime2;
        int var12Lifetime3;
        var13 = SolKnight.field_L ? 1 : 0;
        try {
          if (param4 <= 121) {
            return;
          }
          var5_int = param3 + param0;
          var6 = param1 + param2;
          if (SoftwareRasterizer.field_b < param3) {
            stackIn_6_0 = param3;
          } else {
            stackIn_6_0 = SoftwareRasterizer.field_b;
          }
          var7 = stackIn_6_0;
          if (param1 <= SoftwareRasterizer.field_l) {
            stackIn_9_0 = SoftwareRasterizer.field_l;
          } else {
            stackIn_9_0 = param1;
          }
          var8 = stackIn_9_0;
          if (var5_int >= SoftwareRasterizer.field_k) {
            stackIn_12_0 = SoftwareRasterizer.field_k;
          } else {
            stackIn_12_0 = var5_int;
          }
          var9 = stackIn_12_0;
          if (var6 < SoftwareRasterizer.field_e) {
            stackIn_15_0 = var6;
          } else {
            stackIn_15_0 = SoftwareRasterizer.field_e;
          }
          var10 = stackIn_15_0;
          if (param3 >= SoftwareRasterizer.field_b &&
            SoftwareRasterizer.field_k > param3) {
            var11 = param3 + SoftwareRasterizer.field_a * var8;
            var12 = -var8 + var10 + 1 >> 1;
            while (true) {
              var12--;
              if (var12 < 0) {
                break;
              }
              SoftwareRasterizer.field_f[var11] = 16777215;
              var11 = var11 + SoftwareRasterizer.field_a * 2;
            }
          }
          if (SoftwareRasterizer.field_l <= param1 &&
            var6 < SoftwareRasterizer.field_e) {
            var11Lifetime1 = var7 + SoftwareRasterizer.field_a * param1;
            var12Lifetime1 = 1 + var9 - var7 >> 1;
            while (true) {
              var12Lifetime1--;
              if (var12Lifetime1 < 0) {
                break;
              }
              SoftwareRasterizer.field_f[var11Lifetime1] = 16777215;
              var11Lifetime1 += 2;
            }
          }
          if (var5_int >= SoftwareRasterizer.field_b &&
            var5_int < SoftwareRasterizer.field_k) {
            var11Lifetime2 = var5_int + SoftwareRasterizer.field_a * (var8 + (1 & -param3 + var5_int));
            var12Lifetime2 = 1 - (-var10 + var8) >> 1;
            while (true) {
              var12Lifetime2--;
              if (var12Lifetime2 < 0) {
                break;
              }
              SoftwareRasterizer.field_f[var11Lifetime2] = 16777215;
              var11Lifetime2 = var11Lifetime2 + 2 * SoftwareRasterizer.field_a;
            }
          }
          if (SoftwareRasterizer.field_l <= param1) {
            if (SoftwareRasterizer.field_e <= var6) {
              return;
            }
            var11Lifetime3 = (1 & var6 - param1) + (var7 + var6 * SoftwareRasterizer.field_a);
            var12Lifetime3 = var9 + (1 - var7) >> 1;
            while (true) {
              var12Lifetime3--;
              if (var12Lifetime3 < 0) {
                break;
              }
              SoftwareRasterizer.field_f[var11Lifetime3] = 16777215;
              var11Lifetime3 += 2;
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          throw MusicPatch.wrapClientException((Throwable) ((Object) var5), "ci.MB(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ')');
        }
    }

    final void showConnectionFailure(int param0) {
        this.field_kb.setColours((byte) -128, 4210752, 2121792);
        DialogMessagePane var2 = new DialogMessagePane(this, this.field_nb, EmailValidationError.field_a);
        if (param0 <= 118) {
          this.field_nb = (BitmapFont) null;
        }
        var2.addActionButton(15, ModalDialog.field_F, 1);
        this.replaceContent(-3399, var2);
    }

    public static void clearDeclaredStaticReferences(byte param0) {
        field_qb = null;
        field_pb = null;
        field_gb = null;
        int var1 = -57 / ((2 - param0) / 35);
        field_mb = null;
    }

    final void closeDialog(boolean param0) {
        LoginCredentials var3;
        if (!this.field_J) {
          return;
        }
        this.field_J = false;
        if (this.field_ob) {
          LevelIntroAndArchiveRecord.openRegistrationLoginPanel((byte) 85);
        } else {
          if (this.field_rb) {
            MenuScreen.showLoginForStoredIdentifier(-102);
          }
        }
        if (!param0) {
          var3 = (LoginCredentials) null;
          ProgressMessageDialog.writeLoginPacket(47, true, 62, (LoginCredentials) null, true);
        }
    }

    ProgressMessageDialog(ModalDialogHost param0, BitmapFont param1, String param2, boolean param3, boolean param4) {
        super(param0, new DialogMessagePane((ProgressMessageDialog) null, param1, param2), 77, 10, 10);
        try {
          this.field_lb = false;
          this.field_ob = param3 ? true : false;
          this.field_hb = false;
          this.field_nb = param1;
          this.field_rb = param4 ? true : false;
          this.field_kb = new StripedProgressWidget(13, 50, 274, 30, 15, 2113632, 4210752);
          this.field_kb.field_B = true;
          this.addChild(this.field_kb, 5411);
        } catch (RuntimeException runtimeException) {
          throw MusicPatch.wrapClientException((Throwable) ((Object) runtimeException), "ci.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + (param2 != null ? "{...}" : "null") + ',' + param3 + ',' + param4 + ')');
        }
    }

    public void onWidgetActivated(int param0, int param1, int param2, InteractiveWidget param3, boolean param4) {
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var6 = null;
        try {
          if (!this.field_lb) {
            RichTextWidget.openAppletRelativePage(ContactListEntry.getActiveApplet(97), 108, "tochangedisplayname.ws");
          } else {
            PlayfieldAndMenuResources.setAccountDialogResult(3, true);
            this.closeDialog(true);
          }
          if (!param4) {
            field_gb = (String[]) null;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_8_0 = var6;
          stackIn_8_1 = new StringBuilder().append("ci.I(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw MusicPatch.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param4).append(')').toString());
        }
    }

    final static void writeHybridEncryptedPayload(byte[] param0, int param1, int param2, java.math.BigInteger param3, int param4, java.math.BigInteger param5, PacketBuffer param6) {
        RuntimeException stackIn_21_0 = null;
        StringBuilder stackIn_21_1 = null;
        String stackIn_22_2 = null;
        StringBuilder stackIn_24_1 = null;
        String stackIn_25_2 = null;
        StringBuilder stackIn_27_1 = null;
        String stackIn_28_2 = null;
        StringBuilder stackIn_30_1 = null;
        String stackIn_31_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var7_int = 0;
        RuntimeException var7 = null;
        int[] var8 = null;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int[] var12 = null;
        int[] var13 = null;
        int var9Lifetime1;
        var10 = SolKnight.field_L ? 1 : 0;
        try {
          var7_int = AccountAndGameInputState.roundUpToMultipleOfEight(param1, (byte) -122);
          if (null == DirectByteStorage.field_e) {
            DirectByteStorage.field_e = new java.security.SecureRandom();
          }
          var13 = new int[4];
          var12 = var13;
          var8 = var12;
          for (var9 = 0; 4 > var9; var9++) {
            var8[var9] = DirectByteStorage.field_e.nextInt();
          }
          if (ClientRequestAndFrameState.field_k == null ||
            !(var7_int <= ClientRequestAndFrameState.field_k.payload.length)) {
            ClientRequestAndFrameState.field_k = new PacketBuffer(var7_int);
          }
          ClientRequestAndFrameState.field_k.position = 0;
          ClientRequestAndFrameState.field_k.writeBytes(param2, param1, param0, param4);
          ClientRequestAndFrameState.field_k.padZerosTo((byte) -65, var7_int);
          ClientRequestAndFrameState.field_k.encryptXtea((byte) 97, var13);
          if (null == MidiNoteMask.field_h ||
            !(MidiNoteMask.field_h.payload.length >= 100)) {
            MidiNoteMask.field_h = new PacketBuffer(100);
          }
          MidiNoteMask.field_h.position = 0;
          MidiNoteMask.field_h.writeByte(19, 10);
          var11 = 0;
          var9Lifetime1 = var11;
          while (var11 < 4) {
            MidiNoteMask.field_h.writeInt(var13[var11], false);
            var11++;
          }
          MidiNoteMask.field_h.writeShort(true, param1);
          MidiNoteMask.field_h.applyRsa(param5, 59769888, param3);
          param6.writeBytes(8, MidiNoteMask.field_h.position, MidiNoteMask.field_h.payload, 0);
          param6.writeBytes(param2 ^ 0, ClientRequestAndFrameState.field_k.position, ClientRequestAndFrameState.field_k.payload, 0);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7 = decompiledCaughtException;
          stackIn_21_0 = var7;
          stackIn_21_1 = new StringBuilder().append("ci.KB(");
          if (param0 == null) {
            stackIn_22_2 = "null";
          } else {
            stackIn_22_2 = "{...}";
          }
          stackIn_24_1 = ((StringBuilder) (Object) stackIn_21_1).append(stackIn_22_2).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_25_2 = "null";
          } else {
            stackIn_25_2 = "{...}";
          }
          stackIn_27_1 = ((StringBuilder) (Object) stackIn_24_1).append(stackIn_25_2).append(',').append(param4).append(',');
          if (param5 == null) {
            stackIn_28_2 = "null";
          } else {
            stackIn_28_2 = "{...}";
          }
          stackIn_30_1 = ((StringBuilder) (Object) stackIn_27_1).append(stackIn_28_2).append(',');
          if (param6 == null) {
            stackIn_31_2 = "null";
          } else {
            stackIn_31_2 = "{...}";
          }
          throw MusicPatch.wrapClientException((Throwable) ((Object) stackIn_21_0), ((StringBuilder) (Object) stackIn_30_1).append(stackIn_31_2).append(')').toString());
        }
    }

    final static void loadSharedDialogArtwork(Archive param0, boolean param1, Archive param2, Archive param3) {
        int var11_int = 0;
        Archive stackIn_3_0 = null;
        String stackIn_3_1 = null;
        boolean stackIn_4_2 = false;
        Archive stackIn_6_0 = null;
        String stackIn_6_1 = null;
        boolean stackIn_7_2 = false;
        RuntimeException stackIn_22_0 = null;
        StringBuilder stackIn_22_1 = null;
        String stackIn_23_2 = null;
        StringBuilder stackIn_25_1 = null;
        String stackIn_26_2 = null;
        StringBuilder stackIn_28_1 = null;
        String stackIn_29_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var4 = null;
        IndexedSprite[] var5 = null;
        IndexedSprite[][] var6 = null;
        int[][] var7 = null;
        int var8 = 0;
        int var9 = 0;
        IndexedSprite[] var10 = null;
        Sprite var11 = null;
        Sprite var12 = null;
        int var13 = 0;
        Archive var14 = null;
        IndexedSprite[] var15 = null;
        Sprite var16 = null;
        int[][] var17 = null;
        Sprite var18 = null;
        Sprite var19 = null;
        int[][] var20 = null;
        int var8Lifetime1;
        int var9Lifetime1;
        var13 = SolKnight.field_L ? 1 : 0;
        try {
          WhirlpoolHasher.field_a = SecondaryNodeDeque.loadSpriteStripByName(param3, -18362, "frame_top", "commonui");
          ProxySocketConnector.field_l = SecondaryNodeDeque.loadSpriteStripByName(param3, -18362, "frame_bottom", "commonui");
          LogoSpriteAndProjectionState.field_b = Asteroid.loadRgbSpriteByName("jagex_logo_grey", "commonui", param3, (byte) -125);
          RichTextLayout.field_i = SecondaryNodeDeque.loadSpriteStripByName(param3, -18362, "button", "commonui");
          PacketBuffer.field_k = MenuInputAndSpriteSupport.loadRgbSpriteFramesByName(param3, "validation", 0, "commonui");
          stackIn_3_0 = (Archive) (param0);
          stackIn_3_1 = "commonui";
          stackIn_4_2 = !(param1);
          SecondaryNodeHashTable.field_g = (BitmapFont) ((Object) SingleChildWidgetContainer.loadSpriteFontByName(stackIn_3_0, stackIn_3_1, stackIn_4_2, "arezzo12", param3));
          stackIn_6_0 = (Archive) (param0);
          stackIn_6_1 = "commonui";
          stackIn_7_2 = !(param1);
          NameSuggestionsPanel.field_G = (BitmapFont) ((Object) SingleChildWidgetContainer.loadSpriteFontByName(stackIn_6_0, stackIn_6_1, stackIn_7_2, "arezzo14", param3));
          RegistrationTextAndFrameState.field_g = (BitmapFont) ((Object) SingleChildWidgetContainer.loadSpriteFontByName(param0, "commonui", true, "arezzo14bold", param3));
          var18 = new Sprite(param2.getFileByName(4, "button.gif", ""), (java.awt.Component) ((Object) EmailFormatValidator.field_q));
          ClientException.loadIndexedSpriteByName(param3, -97, "dropdown", "commonui");
          var5 = FullscreenCanvasState.loadIndexedSpriteFramesByName(8108, "screen_options", param3, "commonui");
          DiskArchiveRequest.field_s = new IndexedSprite[4];
          IsaacRandom.field_i = new IndexedSprite[4];
          SecondaryNodeDequeIterator.field_g = new IndexedSprite[4];
          var6 = new IndexedSprite[][]{DiskArchiveRequest.field_s, IsaacRandom.field_i, SecondaryNodeDequeIterator.field_g};
          var20 = new int[4][];
          var17 = var20;
          var7 = var17;
          var7[0] = var5[0].field_m;
          for (var8 = 1; var8 < var20.length; var8++) {
            var7[var8] = (int[]) ((Object) var20[0].clone());
          }
          var8Lifetime1 = var5[0].field_n[0];
          var20[2][var8Lifetime1] = 16777215;
          var20[1][var8Lifetime1] = 2394342;
          var20[3][var8Lifetime1] = 4767999;
          for (var9 = 0; 3 > var9; var9++) {
            var15 = var6[var9];
            var10 = var15;
            for (var11_int = 0; var15.length > var11_int; var11_int++) {
              var15[var11_int] = PendingAchievementSubmission.copyIndexedSpriteWithPalette(var5[var9], var20[var11_int], (byte) 100);
            }
          }
          if (param1) {
            var14 = (Archive) null;
            ProgressMessageDialog.loadSharedDialogArtwork((Archive) null, false, (Archive) null, (Archive) null);
          }
          var9Lifetime1 = var18.field_t;
          ByteArrayPoolSupport.pushRasterState((byte) 91);
          var18.bindAsRenderTarget();
          SoftwareRasterizer.grayscaleRectangle(0, 0, SoftwareRasterizer.field_a, SoftwareRasterizer.field_d);
          var16 = new Sprite(var9Lifetime1, var9Lifetime1);
          var19 = var16;
          var19.bindAsRenderTarget();
          var18.drawOpaque(0, 0);
          var11 = new Sprite(var9Lifetime1, var9Lifetime1);
          var11.bindAsRenderTarget();
          var18.drawOpaque(var9Lifetime1 - var18.field_p, 0);
          var12 = new Sprite(-(var9Lifetime1 * 2) + var18.field_p, var9Lifetime1);
          var12.bindAsRenderTarget();
          var18.drawOpaque(-var9Lifetime1, 0);
          MidiPcmStream.popRasterState(4096);
          RichTextLayout.field_i = new Sprite[]{var16, var12, var11};
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_22_0 = var4;
          stackIn_22_1 = new StringBuilder().append("ci.TB(");
          if (param0 == null) {
            stackIn_23_2 = "null";
          } else {
            stackIn_23_2 = "{...}";
          }
          stackIn_25_1 = ((StringBuilder) (Object) stackIn_22_1).append(stackIn_23_2).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_26_2 = "null";
          } else {
            stackIn_26_2 = "{...}";
          }
          stackIn_28_1 = ((StringBuilder) (Object) stackIn_25_1).append(stackIn_26_2).append(',');
          if (param3 == null) {
            stackIn_29_2 = "null";
          } else {
            stackIn_29_2 = "{...}";
          }
          throw MusicPatch.wrapClientException((Throwable) ((Object) stackIn_22_0), ((StringBuilder) (Object) stackIn_28_1).append(stackIn_29_2).append(')').toString());
        }
    }

    final boolean handleKey(char param0, byte param1, int param2, UiWidget param3) {
        int var5_int = 0;
        RuntimeException var5 = null;
        boolean stackIn_4_0 = false;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var5_int = 60 % ((31 - param1) / 56);
          if (param2 != 13) {
            stackIn_4_0 = super.handleKey(param0, (byte) 90, param2, param3);
            return stackIn_4_0;
          }
          this.closeDialog(true);
          return true;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_7_0 = var5;
          stackIn_7_1 = new StringBuilder().append("ci.C(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw MusicPatch.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(')').toString());
        }
    }

    final static void resendPendingDataRequests(byte param0, int param1) {
        IntrusiveNode var2 = null;
        int var3 = 0;
        ComboAndFullscreenStatusState var4 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2_ref = null;
        var3 = SolKnight.field_L ? 1 : 0;
        try {
          if (param0 >= -26) {
            return;
          }
          var4 = (ComboAndFullscreenStatusState) (LevelResultsAndNameSuggestionResources.field_d.beginBackward((byte) 51));
          while (var4 != null) {
            EditableTextField.writeGameDataRequest(param1, var4, 118);
            var4 = (ComboAndFullscreenStatusState) (LevelResultsAndNameSuggestionResources.field_d.nextBackward(-84));
          }
          var2 = DraggableWidgetContainer.field_J.beginBackward((byte) 51);
          while (var2 != null) {
            AsteroidSpritesAndRegistrationHints.writeEmptyGameDataRequest(1, param1);
            var2 = DraggableWidgetContainer.field_J.nextBackward(-104);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          throw MusicPatch.wrapClientException((Throwable) ((Object) var2_ref), "ci.GB(" + param0 + ',' + param1 + ')');
        }
    }

    final static String joinTextParts(CharSequence[] param0, byte param1) {
        RuntimeException var2 = null;
        String stackIn_2_0 = null;
        String stackIn_4_0 = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 <= -61) {
            stackIn_4_0 = PendingAchievementNotice.joinTextRange(125, 0, param0.length, param0);
            return stackIn_4_0;
          }
          stackIn_2_0 = (String) null;
          return stackIn_2_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_7_0 = var2;
          stackIn_7_1 = new StringBuilder().append("ci.JB(");
          if (param0 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw MusicPatch.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',').append(param1).append(')').toString());
        }
    }

    final static void writeLoginPacket(int param0, boolean param1, int param2, LoginCredentials param3, boolean param4) {
        RuntimeException stackIn_22_0 = null;
        StringBuilder stackIn_22_1 = null;
        String stackIn_23_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var5_int = 0;
        RuntimeException var5 = null;
        int var6 = 0;
        String var7 = null;
        try {
          LoginCipherSeedState.field_a[0] = AppletInputAndLoginRandomState.field_i.nextInt();
          LoginCipherSeedState.field_a[1] = AppletInputAndLoginRandomState.field_i.nextInt();
          LoginCipherSeedState.field_a[2] = (int)(ModalDialogHost.field_H >> 32);
          NetworkArchiveRequest.field_z.position = 0;
          LoginCipherSeedState.field_a[3] = (int)ModalDialogHost.field_H;
          NetworkArchiveRequest.field_z.writeInt(LoginCipherSeedState.field_a[0], false);
          NetworkArchiveRequest.field_z.writeInt(LoginCipherSeedState.field_a[1], false);
          NetworkArchiveRequest.field_z.writeInt(LoginCipherSeedState.field_a[2], false);
          NetworkArchiveRequest.field_z.writeInt(LoginCipherSeedState.field_a[3], false);
          FullscreenTimeoutAndFrameRate.writeClientRandomSeed(NetworkArchiveRequest.field_z, 107);
          NetworkArchiveRequest.field_z.writeShort(true, param2);
          param3.writeCredentials(-12518, NetworkArchiveRequest.field_z);
          OutgoingPacketAndAccountPromptState.field_c.position = 0;
          if (param1) {
            OutgoingPacketAndAccountPromptState.field_c.writeByte(param0 ^ -25840, 18);
          } else {
            OutgoingPacketAndAccountPromptState.field_c.writeByte(param0 ^ 25812, 16);
          }
          OutgoingPacketAndAccountPromptState.field_c.position = OutgoingPacketAndAccountPromptState.field_c.position + 2;
          var5_int = OutgoingPacketAndAccountPromptState.field_c.position;
          OutgoingPacketAndAccountPromptState.field_c.writeInt(PooledRasterState.field_n, false);
          OutgoingPacketAndAccountPromptState.field_c.writeLong(DelegatingCanvas.field_b, (byte) 63);
          var6 = 0;
          if (AgeValidator.field_m) {
            var6 = var6 | 1;
          }
          if (LoginOptionsAndTextSupport.field_b) {
            var6 = var6 | 4;
          }
          if (param4) {
            var6 = var6 | 8;
          }
          if (null != MenuPainterAndFontLoadingState.field_a) {
            var6 = var6 | 16;
          }
          if (param0 != -25776) {
            field_sb = 30;
          }
          OutgoingPacketAndAccountPromptState.field_c.writeByte(-110, var6);
          var7 = AccountLinkButton.readSavedAppletSettings(false, ContactListEntry.getActiveApplet(param0 ^ 25799));
          if (var7 == null) {
            var7 = "";
          }
          OutgoingPacketAndAccountPromptState.field_c.writeString(var7, 0);
          if (null != MenuPainterAndFontLoadingState.field_a) {
            OutgoingPacketAndAccountPromptState.field_c.writePrefixedString(param0 ^ 1955918408, MenuPainterAndFontLoadingState.field_a);
          }
          PooledRasterState.writeEncryptedCredentialPayload(NetworkArchiveRequest.field_z, OutgoingPacketAndAccountPromptState.field_c, (byte) 110, IntrusiveDeque.field_d, ConfirmedEmailAvailabilityValidator.field_p);
          OutgoingPacketAndAccountPromptState.field_c.backpatchShortLength(OutgoingPacketAndAccountPromptState.field_c.position - var5_int, true);
          AccountFeedbackAndFrameHistory.flushOutgoingPackets(0, -1);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_22_0 = var5;
          stackIn_22_1 = new StringBuilder().append("ci.NB(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_23_2 = "null";
          } else {
            stackIn_23_2 = "{...}";
          }
          throw MusicPatch.wrapClientException((Throwable) ((Object) stackIn_22_0), ((StringBuilder) (Object) stackIn_22_1).append(stackIn_23_2).append(',').append(param4).append(')').toString());
        }
    }

    final void showResult(String param0, int param1, byte param2) {
        boolean stackIn_9_1 = false;
        DialogMessagePane stackIn_13_0 = null;
        int stackIn_13_1 = 0;
        String stackIn_14_2 = null;
        RuntimeException stackIn_29_0 = null;
        StringBuilder stackIn_29_1 = null;
        String stackIn_30_2 = null;
        RuntimeException decompiledCaughtException = null;
        DialogMessagePane var4 = null;
        RuntimeException var4_ref = null;
        int var5 = 0;
        DialogMessagePane var6 = null;
        var5 = SolKnight.field_L ? 1 : 0;
        try {
          if (this.field_hb) {
            return;
          }
          if (param2 > -40) {
            this.showConnectionFailure(13);
          }
          stackIn_9_1 = (param1 == 256);
          this.field_lb = stackIn_9_1;
          this.field_hb = true;
          this.field_kb.setColours((byte) -118, 4210752, 8405024);
          var6 = new DialogMessagePane(this, this.field_nb, param0);
          var4 = var6;
          if (param1 == 5) {
            var6.addActionButton(11, AgeValidator.field_k, 1);
            var6.addActionButton(17, IndexedSpriteState.field_e, 1);
          } else {
            if (param1 == 256) {
              var6.addListenerButton(0, IntrusiveNode.field_c, (WidgetEventListener) (this));
            } else {
              stackIn_13_0 = var6;
              stackIn_13_1 = -1;
              if (!this.field_ob) {
                stackIn_14_2 = AccountControlsAndOrbCoinResources.field_e;
              } else {
                stackIn_14_2 = IntrusiveNode.field_c;
              }
              ((DialogMessagePane) (Object) stackIn_13_0).addActionButton(stackIn_13_1, stackIn_14_2, 1);
            }
          }
          if (param1 != 3) {
            if (param1 == 4) {
              var6.addActionButton(8, MidiPcmStream.field_l, 1);
            } else {
              if (param1 != 6) {
                if (param1 == 9) {
                  var6.addListenerButton(0, ButtonFrameRenderer.field_r, (WidgetEventListener) (this));
                }
              } else {
                var6.addActionButton(9, SecondaryNodeDeque.field_d, 1);
              }
            }
          } else {
            var6.addActionButton(7, IntrusiveNodeHashTable.field_a, 1);
          }
          this.replaceContent(-3399, var6);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4_ref = decompiledCaughtException;
          stackIn_29_0 = var4_ref;
          stackIn_29_1 = new StringBuilder().append("ci.HB(");
          if (param0 == null) {
            stackIn_30_2 = "null";
          } else {
            stackIn_30_2 = "{...}";
          }
          throw MusicPatch.wrapClientException((Throwable) ((Object) stackIn_29_0), ((StringBuilder) (Object) stackIn_29_1).append(stackIn_30_2).append(',').append(param1).append(',').append(param2).append(')').toString());
        }
    }

    static {
        field_mb = new String[]{"Move back to the previous menu level.", "Return to the top level of the menu.", "Auto-respond to the last thing in your chat window.", "Open the Quick Chat menu.", "Repeat the last thing you said.", "Close the Quick Chat menu."};
        field_gb = new String[]{"Pluto", "Neptune", "Uranus", "Saturn", "Jupiter", "Asteroid Defence Grid", "Mars", "Earth"};
        field_pb = new int[8192];
        field_qb = new int[128];
    }
}
