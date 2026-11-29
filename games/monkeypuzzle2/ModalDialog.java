/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class ModalDialog extends WidgetContainer {
    private int field_D;
    boolean field_z;
    static boolean field_B;
    static int field_C;
    private ModalDialogHost field_A;

    private final int getTargetAlpha(int param0) {
        RuntimeException var2 = null;
        int stackIn_11_0 = 0;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 <= 11) {
            this.advanceDialogAnimation(74);
          }
          if (!this.field_z) {
            stackIn_11_0 = 0;
          } else {
            stackIn_11_0 = (this == this.field_A.getTopOpenDialog(-106)) ? 256 : 0;
          }
          return stackIn_11_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) var2), "rh.EB(" + param0 + ')');
        }
    }

    final UiWidget getFocusedChild(boolean param0) {
        UiWidget var2 = null;
        RuntimeException var2_ref = null;
        UiWidget stackIn_4_0 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var2 = super.getFocusedChild(param0);
          if (null != var2) {
            stackIn_4_0 = var2;
            return stackIn_4_0;
          }
          if (!param0) {
            field_B = true;
          }
          return (UiWidget) (this);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) var2_ref), "rh.CB(" + param0 + ')');
        }
    }

    final static void showReconnectAccountDialog(byte param0) {
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        try {
          if (param0 != -117) {
            ModalDialog.getMouseIdleTicks(-20);
          }
          RememberedLoginMethod.resetAccountFlowState(-1);
          MonkeyPuzzleGame.field_L = true;
          LoginCredentialKind.field_a = true;
          VineParticle.field_j.closeAllDialogs(param0 ^ -29);
          AccountDialogAndFishSupport.showAccountDialog(DisplayMode.field_f, 12345, false);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) var1), "rh.SA(" + param0 + ')');
        }
    }

    ModalDialog(ModalDialogHost param0, int param1, int param2) {
        super(NoticeLayoutAndBrowserLinks.field_b - param1 >> 1, DiskCacheWorker.field_l - param2 >> 1, param1, param2, (WidgetRenderer) null);
        RuntimeException runtimeException = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          this.field_A = param0;
          this.field_z = false;
          this.field_D = 0;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_6_0 = runtimeException;
          stackIn_6_1 = new StringBuilder().append("rh.<init>(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param1).append(',').append(param2).append(')').toString());
        }
    }

    final static int getMouseIdleTicks(int param0) {
        RuntimeException var1 = null;
        int stackIn_2_0 = 0;
        int stackIn_4_0 = 0;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 == 1) {
            stackIn_4_0 = BeveledTextWidget.field_s;
            return stackIn_4_0;
          }
          stackIn_2_0 = -111;
          return stackIn_2_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) var1), "rh.BB(" + param0 + ')');
        }
    }

    final void drawWidget(int param0, int param1, int param2, int param3) {
        RuntimeException decompiledCaughtException = null;
        RuntimeException var5 = null;
        try {
          if (this.field_D == 0) {
            return;
          }
          if (256 <= this.field_D) {
            if (param1 != 0) {
              return;
            }
            this.drawDialogBackground(false, param3 + this.field_r, param2 + this.field_e);
            super.drawWidget(30, param1, param2, param3);
            return;
          }
          if (ValidationStatusWidget.field_M == null ||
            !(this.field_l <= ValidationStatusWidget.field_M.field_k) ||
            !(ValidationStatusWidget.field_M.field_j >= this.field_p)) {
            ValidationStatusWidget.field_M = new Sprite(this.field_l, this.field_p);
          }
          SliderPainter.pushSpriteRasterTarget(param0 ^ -8495, ValidationStatusWidget.field_M);
          SoftwareRasterizer.clearRaster();
          this.drawDialogBackground(false, 0, 0);
          super.drawWidget(param0, param1, -param2 - this.field_e, -this.field_r - param3);
          RasterRestoreAndSpriteSupport.popRasterState(653);
          ValidationStatusWidget.field_M.drawWithOpacity(this.field_r + param3, param2 + this.field_e, this.field_D);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) var5), "rh.P(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ')');
        }
    }

    abstract void drawDialogBackground(boolean param0, int param1, int param2);

    boolean snapDialogAnimation(boolean param0) {
        RuntimeException var2 = null;
        boolean stackIn_10_0 = false;
        RuntimeException decompiledCaughtException = null;
        try {
          this.field_D = this.getTargetAlpha(108);
          if (param0) {
            return true;
          }
          stackIn_10_0 = (this.field_D == 0) && (!this.field_z);
          return stackIn_10_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) var2), "rh.Q(" + param0 + ')');
        }
    }

    final static void loadLocalizedGameText(int param0, ResourceArchive param1) {
        RuntimeException stackIn_144_0 = null;
        StringBuilder stackIn_144_1 = null;
        String stackIn_145_2 = null;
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
        try {
          SectorCacheStore.field_b = param1;
          var2 = PcmResampler.readLocalizedGameTextBytes((byte) 76, "score_colon_space");
          if (null != var2) {
            TextLineMetrics.decodeCp1252Bytes(var2, (byte) 112);
          }
          var2Lifetime1 = PcmResampler.readLocalizedGameTextBytes((byte) 76, "instructions_1");
          if (var2Lifetime1 != null) {
            BytePayloadRequest.field_j = TextLineMetrics.decodeCp1252Bytes(var2Lifetime1, (byte) 111);
          }
          var2Lifetime2 = PcmResampler.readLocalizedGameTextBytes((byte) 76, "instructions_2");
          if (null != var2Lifetime2) {
            WeightedObjectCache.field_a = TextLineMetrics.decodeCp1252Bytes(var2Lifetime2, (byte) -104);
          }
          var2Lifetime3 = PcmResampler.readLocalizedGameTextBytes((byte) 76, "tips,0");
          if (var2Lifetime3 != null) {
            AgeValidator.field_n[0] = TextLineMetrics.decodeCp1252Bytes(var2Lifetime3, (byte) 68);
          }
          var2Lifetime4 = PcmResampler.readLocalizedGameTextBytes((byte) 76, "tips,1");
          if (null != var2Lifetime4) {
            AgeValidator.field_n[1] = TextLineMetrics.decodeCp1252Bytes(var2Lifetime4, (byte) 100);
          }
          var2Lifetime5 = PcmResampler.readLocalizedGameTextBytes((byte) 76, "tips,2");
          if (null != var2Lifetime5) {
            AgeValidator.field_n[2] = TextLineMetrics.decodeCp1252Bytes(var2Lifetime5, (byte) 66);
          }
          var2Lifetime6 = PcmResampler.readLocalizedGameTextBytes((byte) 76, "tips,3");
          if (null != var2Lifetime6) {
            AgeValidator.field_n[3] = TextLineMetrics.decodeCp1252Bytes(var2Lifetime6, (byte) -36);
          }
          var2Lifetime7 = PcmResampler.readLocalizedGameTextBytes((byte) 76, "tips,4");
          if (null != var2Lifetime7) {
            AgeValidator.field_n[4] = TextLineMetrics.decodeCp1252Bytes(var2Lifetime7, (byte) 100);
          }
          var2Lifetime8 = PcmResampler.readLocalizedGameTextBytes((byte) 76, "notShowingTips");
          if (var2Lifetime8 != null) {
            TrackerMusicModule.field_I = TextLineMetrics.decodeCp1252Bytes(var2Lifetime8, (byte) -57);
          }
          var2Lifetime9 = PcmResampler.readLocalizedGameTextBytes((byte) 76, "youHaveSeen");
          if (null != var2Lifetime9) {
            AccountCreationResultPanel.field_kb = TextLineMetrics.decodeCp1252Bytes(var2Lifetime9, (byte) -44);
          }
          var2Lifetime10 = PcmResampler.readLocalizedGameTextBytes((byte) 76, "wellDone");
          if (null != var2Lifetime10) {
            TextFieldValidator.field_h = TextLineMetrics.decodeCp1252Bytes(var2Lifetime10, (byte) -87);
          }
          var2Lifetime11 = PcmResampler.readLocalizedGameTextBytes((byte) 76, "youScored");
          if (var2Lifetime11 != null) {
            HighscoreAndMeshSupport.field_b = TextLineMetrics.decodeCp1252Bytes(var2Lifetime11, (byte) -66);
          }
          var2Lifetime12 = PcmResampler.readLocalizedGameTextBytes((byte) 76, "pressEnter");
          if (null != var2Lifetime12) {
            GuestPlayConfirmationForm.field_A = TextLineMetrics.decodeCp1252Bytes(var2Lifetime12, (byte) 77);
          }
          var2Lifetime13 = PcmResampler.readLocalizedGameTextBytes((byte) 76, "levelComplete");
          if (null != var2Lifetime13) {
            ArchiveShutdownAndResponseSupport.field_d = TextLineMetrics.decodeCp1252Bytes(var2Lifetime13, (byte) -109);
          }
          var2Lifetime14 = PcmResampler.readLocalizedGameTextBytes((byte) 76, "speedBonus");
          if (var2Lifetime14 != null) {
            PcmOutputWorker.field_a = TextLineMetrics.decodeCp1252Bytes(var2Lifetime14, (byte) 122);
          }
          var2Lifetime15 = PcmResampler.readLocalizedGameTextBytes((byte) 76, "cancel");
          if (null != var2Lifetime15) {
            TextLineMetrics.decodeCp1252Bytes(var2Lifetime15, (byte) 119);
          }
          var2Lifetime16 = PcmResampler.readLocalizedGameTextBytes((byte) 76, "close");
          if (var2Lifetime16 != null) {
            TextLineMetrics.decodeCp1252Bytes(var2Lifetime16, (byte) -41);
          }
          var2Lifetime17 = PcmResampler.readLocalizedGameTextBytes((byte) 76, "members");
          if (var2Lifetime17 != null) {
            TextLineMetrics.decodeCp1252Bytes(var2Lifetime17, (byte) 105);
          }
          var2Lifetime18 = PcmResampler.readLocalizedGameTextBytes((byte) 76, "tipsColon");
          if (var2Lifetime18 != null) {
            HuffmanDecoder.field_c = TextLineMetrics.decodeCp1252Bytes(var2Lifetime18, (byte) -80);
          }
          var2Lifetime19 = PcmResampler.readLocalizedGameTextBytes((byte) 76, "achievement_names,0");
          if (var2Lifetime19 != null) {
            SocialContactEntry.field_hb[0] = TextLineMetrics.decodeCp1252Bytes(var2Lifetime19, (byte) -44);
          }
          var2Lifetime20 = PcmResampler.readLocalizedGameTextBytes((byte) 76, "achievement_names,1");
          if (null != var2Lifetime20) {
            SocialContactEntry.field_hb[1] = TextLineMetrics.decodeCp1252Bytes(var2Lifetime20, (byte) 94);
          }
          var2Lifetime21 = PcmResampler.readLocalizedGameTextBytes((byte) 76, "achievement_names,2");
          if (null != var2Lifetime21) {
            SocialContactEntry.field_hb[2] = TextLineMetrics.decodeCp1252Bytes(var2Lifetime21, (byte) -68);
          }
          var2Lifetime22 = PcmResampler.readLocalizedGameTextBytes((byte) 76, "achievement_names,3");
          if (null != var2Lifetime22) {
            SocialContactEntry.field_hb[3] = TextLineMetrics.decodeCp1252Bytes(var2Lifetime22, (byte) 89);
          }
          var2Lifetime23 = PcmResampler.readLocalizedGameTextBytes((byte) 76, "achievement_names,4");
          if (null != var2Lifetime23) {
            SocialContactEntry.field_hb[4] = TextLineMetrics.decodeCp1252Bytes(var2Lifetime23, (byte) 122);
          }
          var2Lifetime24 = PcmResampler.readLocalizedGameTextBytes((byte) 76, "achievement_names,5");
          if (null != var2Lifetime24) {
            SocialContactEntry.field_hb[5] = TextLineMetrics.decodeCp1252Bytes(var2Lifetime24, (byte) -107);
          }
          var2Lifetime25 = PcmResampler.readLocalizedGameTextBytes((byte) 76, "achievement_names,6");
          if (null != var2Lifetime25) {
            SocialContactEntry.field_hb[6] = TextLineMetrics.decodeCp1252Bytes(var2Lifetime25, (byte) -89);
          }
          var2Lifetime26 = PcmResampler.readLocalizedGameTextBytes((byte) 76, "achievement_names,7");
          if (var2Lifetime26 != null) {
            SocialContactEntry.field_hb[7] = TextLineMetrics.decodeCp1252Bytes(var2Lifetime26, (byte) 85);
          }
          var2Lifetime27 = PcmResampler.readLocalizedGameTextBytes((byte) 76, "achievement_names,8");
          if (null != var2Lifetime27) {
            SocialContactEntry.field_hb[8] = TextLineMetrics.decodeCp1252Bytes(var2Lifetime27, (byte) -28);
          }
          var2Lifetime28 = PcmResampler.readLocalizedGameTextBytes((byte) 76, "achievement_names,9");
          if (null != var2Lifetime28) {
            SocialContactEntry.field_hb[9] = TextLineMetrics.decodeCp1252Bytes(var2Lifetime28, (byte) 70);
          }
          var2Lifetime29 = PcmResampler.readLocalizedGameTextBytes((byte) 76, "achievement_criteria,0");
          if (null != var2Lifetime29) {
            PuzzlePiece.field_r[0] = TextLineMetrics.decodeCp1252Bytes(var2Lifetime29, (byte) 87);
          }
          var2Lifetime30 = PcmResampler.readLocalizedGameTextBytes((byte) 76, "achievement_criteria,1");
          if (null != var2Lifetime30) {
            PuzzlePiece.field_r[1] = TextLineMetrics.decodeCp1252Bytes(var2Lifetime30, (byte) -122);
          }
          var2Lifetime31 = PcmResampler.readLocalizedGameTextBytes((byte) 76, "achievement_criteria,2");
          if (null != var2Lifetime31) {
            PuzzlePiece.field_r[2] = TextLineMetrics.decodeCp1252Bytes(var2Lifetime31, (byte) 92);
          }
          var2Lifetime32 = PcmResampler.readLocalizedGameTextBytes((byte) 76, "achievement_criteria,3");
          if (var2Lifetime32 != null) {
            PuzzlePiece.field_r[3] = TextLineMetrics.decodeCp1252Bytes(var2Lifetime32, (byte) 84);
          }
          var2Lifetime33 = PcmResampler.readLocalizedGameTextBytes((byte) 76, "achievement_criteria,4");
          if (var2Lifetime33 != null) {
            PuzzlePiece.field_r[4] = TextLineMetrics.decodeCp1252Bytes(var2Lifetime33, (byte) 65);
          }
          var2Lifetime34 = PcmResampler.readLocalizedGameTextBytes((byte) 76, "achievement_criteria,5");
          if (param0 != -9585) {
            return;
          }
          if (null != var2Lifetime34) {
            PuzzlePiece.field_r[5] = TextLineMetrics.decodeCp1252Bytes(var2Lifetime34, (byte) 125);
          }
          var2Lifetime35 = PcmResampler.readLocalizedGameTextBytes((byte) 76, "achievement_criteria,6");
          if (var2Lifetime35 != null) {
            PuzzlePiece.field_r[6] = TextLineMetrics.decodeCp1252Bytes(var2Lifetime35, (byte) -33);
          }
          var2Lifetime36 = PcmResampler.readLocalizedGameTextBytes((byte) 76, "achievement_criteria,7");
          if (var2Lifetime36 != null) {
            PuzzlePiece.field_r[7] = TextLineMetrics.decodeCp1252Bytes(var2Lifetime36, (byte) -115);
          }
          var2Lifetime37 = PcmResampler.readLocalizedGameTextBytes((byte) 76, "achievement_criteria,8");
          if (null != var2Lifetime37) {
            PuzzlePiece.field_r[8] = TextLineMetrics.decodeCp1252Bytes(var2Lifetime37, (byte) -106);
          }
          var2Lifetime38 = PcmResampler.readLocalizedGameTextBytes((byte) 76, "achievement_criteria,9");
          if (null != var2Lifetime38) {
            PuzzlePiece.field_r[9] = TextLineMetrics.decodeCp1252Bytes(var2Lifetime38, (byte) 95);
          }
          SectorCacheStore.field_b = null;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          stackIn_144_0 = var2_ref;
          stackIn_144_1 = new StringBuilder().append("rh.WA(").append(param0).append(',');
          if (param1 == null) {
            stackIn_145_2 = "null";
          } else {
            stackIn_145_2 = "{...}";
          }
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) stackIn_144_0), ((StringBuilder) (Object) stackIn_144_1).append(stackIn_145_2).append(')').toString());
        }
    }

    final void setCenteredSize(int param0, byte param1, int param2) {
        try {
          this.setBounds(param0, 13361, NoticeLayoutAndBrowserLinks.field_b - param2 >> 1, param2, -param0 + DiskCacheWorker.field_l >> 1);
          int var4_int = -46 / ((60 - param1) / 49);
        } catch (RuntimeException runtimeException) {
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) runtimeException), "rh.AB(" + param0 + ',' + param1 + ',' + param2 + ')');
        }
    }

    boolean advanceDialogAnimation(int param0) {
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        boolean stackIn_19_0 = false;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != -23913) {
            this.field_z = false;
          }
          var2_int = this.getTargetAlpha(93);
          var3 = var2_int - this.field_D;
          if (0 < var3) {
            this.field_D = this.field_D + (8 + (var3 - 1)) / 8;
          }
          if (var3 < 0) {
            this.field_D = this.field_D + (1 + var3 - 16) / 16;
          }
          stackIn_19_0 = (this.field_D == 0) && (0 == var2_int) && (!this.field_z);
          return stackIn_19_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) var2), "rh.BA(" + param0 + ')');
        }
    }

    final static void handleContactListUpdate(int param0) {
        int fieldTemp$1 = 0;
        int fieldTemp$0 = 0;
        int stackIn_11_0 = 0;
        SocialContactEntry stackIn_57_0 = null;
        RuntimeException decompiledCaughtException = null;
        GamePacketBuffer var1 = null;
        RuntimeException var1_ref = null;
        int var2 = 0;
        int var3 = 0;
        Object var4 = null;
        int var4_int = 0;
        String var5_ref_String = null;
        int var5 = 0;
        String var6 = null;
        SocialContactEntry var6_ref = null;
        SocialContactEntry var7 = null;
        String var7_ref = null;
        SocialContactEntry var8 = null;
        String var8_ref = null;
        int var9 = 0;
        Object var4Lifetime1;
        String var5_ref_StringLifetime1;
        var9 = MonkeyPuzzle2.field_F ? 1 : 0;
        try {
          var1 = MonkeyPuzzle2.field_D;
          var2 = -22 % ((param0 - 37) / 33);
          var3 = var1.readUnsignedByte((byte) 114);
          if (var3 == 0) {
            if (null == HighscoreAndArchiveState.field_b) {
              HighscoreAndArchiveState.field_b = new SecondaryNodeHashTable(128);
              RichTextWidget.field_F = 0;
            }
            stackIn_11_0 = (var1.readUnsignedByte((byte) 114) != 1) ? 0 : 1;
            var4_int = stackIn_11_0;
            var5_ref_String = var1.readString(-1);
            if (var4_int != 0) {
              var1.readString(-1);
            }
            var6_ref = RegistrationAgreementPane.findIgnoredContactByName(var5_ref_String, -1684349368);
            var7_ref = var1.readString(-1);
            var8_ref = BoundedRandomAccessFile.normalizeAccountName((byte) 115, (CharSequence) ((Object) var5_ref_String));
            if (null == var8_ref) {
              var8_ref = var5_ref_String;
            }
            if (null == var6_ref) {
              var6_ref = RegistrationAgreementPane.findIgnoredContactByName(var7_ref, -1684349368);
              if (var6_ref != null) {
                HighscoreAndArchiveState.field_b.put(var6_ref, (long)var8_ref.hashCode(), -90);
              }
            }
            if (var6_ref == null) {
              var6_ref = new SocialContactEntry();
              HighscoreAndArchiveState.field_b.put(var6_ref, (long)var8_ref.hashCode(), -98);
              fieldTemp$1 = RichTextWidget.field_F;
              RichTextWidget.field_F = RichTextWidget.field_F + 1;
              var6_ref.field_gb = fieldTemp$1;
              ArchiveNetworkClient.field_d.addFirst(-8212, var6_ref);
            }
            var6_ref.field_db = var5_ref_String;
            return;
          }
          if (var3 != 1) {
            if (var3 == 2) {
              if (VineAndMenuLayoutSupport.field_b == 1) {
                VineAndMenuLayoutSupport.field_b = 2;
              }
              return;
            }
            if (3 == var3) {
              if (VineAndMenuLayoutSupport.field_b == 2) {
                VineAndMenuLayoutSupport.field_b = 1;
              }
              return;
            }
            if (var3 != 4) {
              GameMenuPage.reportClientError("F1: " + IndexedSpriteState.formatIncomingPacketDiagnostic((byte) -109), (byte) 115, (Throwable) null);
              PacketBuffer.closeGameSocket(-1);
              return;
            }
            VineAndMenuLayoutSupport.field_b = 1;
            var4 = var1.readString(-1);
            NameSuggestionsPanel.field_G = ((String) (var4)).intern();
            var5 = var1.readUnsignedByte((byte) 114);
            NameSuggestionsPanel.unpackContactFilterSettings(var5, (byte) -117);
            return;
          }
          if (null == IntrusiveDeque.field_a) {
            IntrusiveDeque.field_a = new SecondaryNodeHashTable(128);
            StartupLogoAndLoginSupport.field_f = 0;
          }
          var4Lifetime1 = var1.readString(-1);
          if (((String) (var4Lifetime1)).equals("")) {
            var4Lifetime1 = null;
          }
          var5_ref_StringLifetime1 = var1.readString(-1);
          var6 = var1.readString(-1);
          var7 = BufferedRandomAccessFile.findFriendByName(var5_ref_StringLifetime1, -1);
          if (var7 == null) {
            var7 = BufferedRandomAccessFile.findFriendByName(var6, -1);
            if (var7 != null) {
              IntrusiveDeque.field_a.put(var7, (long)BoundedRandomAccessFile.normalizeAccountName((byte) 123, (CharSequence) ((Object) var5_ref_StringLifetime1)).hashCode(), -101);
            }
          }
          if (null == var7) {
            var7 = new SocialContactEntry();
            IntrusiveDeque.field_a.put(var7, (long)BoundedRandomAccessFile.normalizeAccountName((byte) 109, (CharSequence) ((Object) var5_ref_StringLifetime1)).hashCode(), -98);
            fieldTemp$0 = StartupLogoAndLoginSupport.field_f;
            StartupLogoAndLoginSupport.field_f = StartupLogoAndLoginSupport.field_f + 1;
            var7.field_gb = fieldTemp$0;
            LoginCredentials.field_a.addFirst(-8212, var7);
          }
          if (var4Lifetime1 != null) {
            var4Lifetime1 = ((String) (var4Lifetime1)).intern();
          }
          var7.field_bb = (String) (var4Lifetime1);
          var7.field_db = var5_ref_StringLifetime1;
          var7.unlink(-19822);
          var8 = (SocialContactEntry) (LoginCredentials.field_a.beginBackward((byte) -117));
          scanLoop1: while (true) {
            if (null != var8) {
              stackIn_57_0 = var8;
              if (var9 != 0) {
                break scanLoop1;
              }
              if (SessionAndAudioSupport.contactSortsAfter(stackIn_57_0, -24612, var7)) {
                var8 = (SocialContactEntry) (LoginCredentials.field_a.nextBackward((byte) 63));
                continue;
              }
            }
            stackIn_57_0 = var8;
            break;
          }
          if (stackIn_57_0 == null) {
            LoginCredentials.field_a.addFirst(-8212, var7);
            if (var9 == 0) {
              return;
            }
          }
          RegistrationAgreementPane.insertNodeAfter(var8, var7, -99);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1_ref = decompiledCaughtException;
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) var1_ref), "rh.DB(" + param0 + ')');
        }
    }

    static {
        field_B = true;
    }
}
