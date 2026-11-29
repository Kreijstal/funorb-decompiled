/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

final class DelimitedTextRecord extends IntrusiveNode {
    static boolean field_o;
    static String field_r;
    String[] field_n;
    static String field_q;
    static int field_p;

    final static int pollArchiveConnection(boolean param0) {
        try {
          int stackIn_15_0 = 0;
          int stackIn_26_0 = 0;
          int stackIn_29_0 = 0;
          int stackIn_33_0 = 0;
          int stackIn_35_0 = 0;
          Throwable decompiledCaughtException = null;
          int var1_int = 0;
          IOException var1 = null;
          PacketBuffer var2 = null;
          if (!param0) {
            DelimitedTextRecord.requestSavedData(-74, -57);
          }
          if (4 <= CenterCameraOnMinerAction.field_c.field_o) {
            if (CenterCameraOnMinerAction.field_c.field_j == -1) {
              return 3;
            }
            if (CenterCameraOnMinerAction.field_c.field_j != -2) {
              return 1;
            }
            return 4;
          }
          try {
            if (AlternateEncodedNameLoginCredentials.field_m == 0) {
              ArchiveRequest.field_B = ProgressDialog.field_fb.requestDirectSocket(MineAchievementDescriptions.field_a, AccountFormState.field_a, (byte) 60);
              AlternateEncodedNameLoginCredentials.field_m = AlternateEncodedNameLoginCredentials.field_m + 1;
            }
            if (1 == AlternateEncodedNameLoginCredentials.field_m) {
              if (ArchiveRequest.field_B.status == 2) {
                stackIn_15_0 = IntrusiveNodeHashTable.recordArchiveSocketFailureAndRotatePort(-1, -106);
                return stackIn_15_0;
              }
              if (ArchiveRequest.field_B.status == 1) {
                AlternateEncodedNameLoginCredentials.field_m = AlternateEncodedNameLoginCredentials.field_m + 1;
              }
            }
            if (AlternateEncodedNameLoginCredentials.field_m == 2) {
              AccountDialogHostState.field_c = new BufferedSocket((java.net.Socket) (ArchiveRequest.field_B.result), ProgressDialog.field_fb);
              var2 = new PacketBuffer(13);
              ClearRockEditorTool.writeConnectionPreamble(IntHashTable.field_a, var2, TitleMusicAndTextSupport.field_f, PlaceDiamondOreEditorTool.field_a, -91);
              var2.writeByte(15, 25564);
              var2.writeInt((byte) 120, MusicPatchPcmStream.field_y);
              AccountDialogHostState.field_c.queueWrite((byte) 104, var2.payload, 13, 0);
              AlternateEncodedNameLoginCredentials.field_m = AlternateEncodedNameLoginCredentials.field_m + 1;
              PlaceSnowEditorTool.field_a = 30000L + MonotonicClientClock.correctedCurrentTimeMillis((byte) -54);
            }
            if (AlternateEncodedNameLoginCredentials.field_m == 3) {
              if (AccountDialogHostState.field_c.availableBytes(0) > 0) {
                var1_int = AccountDialogHostState.field_c.readSingleByte(false);
                if (var1_int != 0) {
                  stackIn_29_0 = IntrusiveNodeHashTable.recordArchiveSocketFailureAndRotatePort(var1_int, -118);
                  return stackIn_29_0;
                }
                AlternateEncodedNameLoginCredentials.field_m = AlternateEncodedNameLoginCredentials.field_m + 1;
              } else {
                if (MonotonicClientClock.correctedCurrentTimeMillis((byte) -5) > PlaceSnowEditorTool.field_a) {
                  stackIn_26_0 = IntrusiveNodeHashTable.recordArchiveSocketFailureAndRotatePort(-2, -115);
                  return stackIn_26_0;
                }
              }
            }
            if (AlternateEncodedNameLoginCredentials.field_m != 4) {
              stackIn_35_0 = -1;
              return stackIn_35_0;
            }
            CenterCameraOnMinerAction.field_c.attachSocket(AccountDialogHostState.field_c, ReflectionCheckRequest.field_o, 24458);
            AlternateEncodedNameLoginCredentials.field_m = 0;
            ArchiveRequest.field_B = null;
            AccountDialogHostState.field_c = null;
            stackIn_33_0 = 0;
            return stackIn_33_0;
          } catch (java.io.IOException decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var1 = (IOException) (Object) decompiledCaughtException;
            return IntrusiveNodeHashTable.recordArchiveSocketFailureAndRotatePort(-3, -74);
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final static void readHighscoreResponse(int param0) {
        int var8_int = 0;
        String[][] dupTemp$0 = null;
        int[][] dupTemp$1 = null;
        int var19 = 0;
        int incrementValue$2 = 0;
        int incrementValue$3 = 0;
        int incrementValue$4 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        int var2 = 0;
        int var3 = 0;
        HighscoreSubmission var4 = null;
        HighscoreRequest var4_ref = null;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        String[][] var8 = null;
        String[][] var9 = null;
        int[][] var11 = null;
        int var12 = 0;
        int var13 = 0;
        int var14 = 0;
        int var15 = 0;
        int var16 = 0;
        int var17 = 0;
        int var18 = 0;
        int var20 = 0;
        String var21 = null;
        long var22 = 0L;
        int var24 = 0;
        int var25 = 0;
        int var26 = 0;
        CipherPacketBuffer var27 = null;
        long[][] var31 = null;
        int var3Lifetime1;
        int var25Lifetime1;
        int var25Lifetime2;
        var26 = MinerDisturbance.field_ab;
        try {
          var27 = IncomingGamePacketState.field_a;
          var2 = var27.readUnsignedByte((byte) -54);
          if (var2 == param0) {
            var3 = var27.readUnsignedShort(-78);
            var4_ref = (HighscoreRequest) (LoginMethodPreference.field_g.beginForward(115));
            while (var4_ref != null) {
              if (~var4_ref.field_q != ~var3) {
                var4_ref = (HighscoreRequest) (LoginMethodPreference.field_g.nextForward((byte) 56));
                continue;
              }
              break;
            }
            if (var4_ref == null) {
              ClientConnectionSupport.closeGameConnection(param0 ^ -32);
              return;
            }
            var5 = var27.readUnsignedByte((byte) -54);
            if (var5 != 0) {
              var6 = var4_ref.field_r;
              DialogMessagePane.field_S[0].field_f = null;
              DialogMessagePane.field_S[0].field_g = false;
              var7 = var4_ref.field_v;
              DialogMessagePane.field_S[0].field_a = CheckboxWidget.field_J;
              for (var8_int = 1; var5 > var8_int; var8_int++) {
                DialogMessagePane.field_S[var8_int].field_a = var27.readString(false);
                DialogMessagePane.field_S[var8_int].field_g = false;
                if (1 == var27.readUnsignedByte((byte) -54)) {
                  DialogMessagePane.field_S[var8_int].field_f = var27.readString(false);
                } else {
                  DialogMessagePane.field_S[var8_int].field_f = null;
                }
              }
              dupTemp$0 = new String[3][var6];
              var4_ref.field_p = dupTemp$0;
              var8 = dupTemp$0;
              var9 = new String[3][var6];
              var31 = new long[3][var6];
              dupTemp$1 = new int[3][var6 * var7];
              var4_ref.field_n = dupTemp$1;
              var11 = dupTemp$1;
              var12 = 0;
              var13 = 0;
              var14 = 0;
              var15 = 0;
              var16 = 0;
              var17 = 0;
              var18 = var27.readUnsignedByte((byte) -54);
              if (var18 > 0) {
                for (var19 = 0; var19 < var18; var19++) {
                  var20 = var27.readUnsignedByte((byte) -54);
                  var21 = DialogMessagePane.field_S[var20].field_a;
                  var22 = var27.readLong(65);
                  var24 = var27.position;
                  if (var19 < var6) {
                    var8[0][var12] = var21;
                    var9[0][var12] = DialogMessagePane.field_S[var20].field_f;
                    var31[0][var12] = var22;
                    for (var25 = 0; var7 > var25; var25++) {
                      incrementValue$2 = var15;
                      var15++;
                      var11[0][incrementValue$2] = var27.readInt((byte) 76);
                    }
                    var12++;
                  }
                  if (var21 != null &&
                    AwtRasterBuffer.matchesLocalDisplayName(-27933, var21)) {
                    var8[1][var13] = CheckboxWidget.field_J;
                    var9[1][var13] = null;
                    var31[1][var13] = var22;
                    var13++;
                    var27.position = var24;
                    for (var25Lifetime1 = 0; var7 > var25Lifetime1; var25Lifetime1++) {
                      incrementValue$3 = var16;
                      var16++;
                      var11[1][incrementValue$3] = var27.readInt((byte) 40);
                    }
                  }
                  if (var6 > var14 &&
                    !DialogMessagePane.field_S[var20].field_g) {
                    DialogMessagePane.field_S[var20].field_g = true;
                    var8[2][var14] = var21;
                    var9[2][var14] = DialogMessagePane.field_S[var20].field_f;
                    var31[2][var14] = var22;
                    var14++;
                    var27.position = var24;
                    for (var25Lifetime2 = 0; var7 > var25Lifetime2; var25Lifetime2++) {
                      incrementValue$4 = var17;
                      var17++;
                      var11[2][incrementValue$4] = var27.readInt((byte) 15);
                    }
                  }
                }
              }
            }
            var4_ref.field_t = true;
            var4_ref.unlink(34);
            return;
          }
          if (var2 == 1) {
            var3Lifetime1 = var27.readUnsignedShort(param0 - 89);
            var27.readLong(99);
            var4 = (HighscoreSubmission) (ArchiveLoadRequirement.field_k.beginForward(71));
            while (var4 != null) {
              if (~var4.field_w != ~var3Lifetime1) {
                var4 = (HighscoreSubmission) (ArchiveLoadRequirement.field_k.nextForward((byte) 56));
                continue;
              }
              break;
            }
            if (var4 == null) {
              ClientConnectionSupport.closeGameConnection(param0 - 41);
              return;
            }
            var4.unlink(34);
            return;
          }
          MidiPcmStream.reportClientError((Throwable) null, 1, "HS1: " + ArchiveLoadRequirement.formatInboundPacketDebug((byte) 68));
          ClientConnectionSupport.closeGameConnection(-108);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) var1), "fn.B(" + param0 + ')');
        }
    }

    final static void unlockMineAchievement(int param0, int param1, int param2) {
        int stackIn_12_0 = 0;
        int var3_int;
        int[] var3;
        int var4;
        int var5;
        int[] var6;
        int[] var7;
        int var4Lifetime1;
        int var4Lifetime2;
        int[] var3Lifetime1;
        if (WhirlpoolHasher.field_f) {
          return;
        }
        if (null == LoginMethodPreference.field_d) {
          LoginMethodPreference.field_d = WeightedLruCache.createAchievementBitTable(param2 ^ 3);
          MidiPcmStream.field_x = WeightedLruCache.createAchievementBitTable(0);
        }
        if (DiskCacheWorker.isBitSet(param0, LoginMethodPreference.field_d, -827843803)) {
          return;
        }
        var3_int = param0;
        if (param2 != 3) {
          field_q = (String) null;
        }
        stackIn_12_0 = (0 == ((1633100126 ^ ContactListEntry.field_sb) & 1 << var3_int % 32)) ? 0 : 1;
        var4 = stackIn_12_0;
        if (var4 == 0) {
          var5 = ContactListEntry.field_sb ^ 1633100126;
          ContactListEntry.field_sb = (var5 | 1 << var3_int) ^ 1633100126;
          PlaceIceEditorTool.field_b = PlaceIceEditorTool.field_b - (1 << var3_int);
        }
        var6 = LoginMethodPreference.field_d;
        var3 = var6;
        var4Lifetime1 = param0;
        var3[var4Lifetime1 >> 5] = SpriteState.bitwiseOr(var6[var4Lifetime1 >> 5], 1 << MineResultsProcessor.bitwiseAnd(31, var4Lifetime1));
        var7 = MidiPcmStream.field_x;
        var3Lifetime1 = var7;
        var4Lifetime2 = param0;
        var3Lifetime1[var4Lifetime2 >> 5] = SpriteState.bitwiseOr(var7[var4Lifetime2 >> 5], 1 << MineResultsProcessor.bitwiseAnd(var4Lifetime2, 31));
        MineAchievementMenu.field_a.addLast((byte) 40, new AchievementPopupEntry(param0));
        if (!IncomingGamePacketState.isGuestSession(false) &&
          ResizableModalDialog.isMineScoreConsistent(89)) {
          ClientPlatformState.submitMineAchievement(PlaceIceEditorTool.field_b, PlaceBouldersEditorTool.field_b, param0, ContactListEntry.field_sb, (byte) 56, 4, param1, GrowableIntArray.field_b);
          FullscreenNoticeType.field_d = GradientBorderTextRenderer.requestAchievementFlags(4, 1);
          return;
        }
        ArchiveProvider.field_c.addLast((byte) -116, new AchievementSubmission(param0, param1, ContactListEntry.field_sb, PlaceIceEditorTool.field_b, GrowableIntArray.field_b, PlaceBouldersEditorTool.field_b));
        return;
    }

    final static boolean isMinerInOilTile(boolean param0) {
        if (!param0) {
          byte[] var2 = (byte[]) null;
          DelimitedTextRecord.decodeMineHintHistory((byte[]) null, false);
        }
        return MineTile.field_O.hasOilInTile(SavedDataWriteRequest.field_t, 2, NanoFrameTimer.field_k);
    }

    final static void startTrackedMineHiss(int param0, int param1) {
        LoginMethodPreference.field_f = LoginMethodPreference.field_f + 1;
        if (25 == LoginMethodPreference.field_f) {
          LoginMethodPreference.field_f = 0;
        }
        MineDebrisParticle.field_t[LoginMethodPreference.field_f] = RawPcmStream.createForPlaybackRate(PlaceIronOreEditorTool.field_a[18], param1, EmailLoginCredentials.field_f);
        TextLineMetrics.registerSoundEffectStream(1963987425, MineDebrisParticle.field_t[LoginMethodPreference.field_f]);
        MineFluidGrid.field_l[LoginMethodPreference.field_f] = param0;
    }

    public static void clearStaticReferences(byte param0) {
        field_q = null;
        field_r = null;
        int var1 = 124 % ((param0 + 18) / 45);
    }

    final static void decodeMineHintHistory(byte[] param0, boolean param1) {
        if (param0 == null) {
          GrowableIntArray.field_j = new MineHintHistory();
          return;
        }
        if (!param1) {
          DelimitedTextRecord.readHighscoreResponse(100);
        }
        CipherPacketBuffer var2 = new CipherPacketBuffer(param0);
        if (var2.readUnsignedByte((byte) -54) != 2) {
          GrowableIntArray.field_j = new MineHintHistory();
          return;
        }
        try {
          GrowableIntArray.field_j = new MineHintHistory(var2);
        } catch (RuntimeException runtimeException) {
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) runtimeException), "fn.F(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final static SavedDataReadRequest requestSavedData(int param0, int param1) {
        SavedDataReadRequest var2 = new SavedDataReadRequest();
        MineHintAndSpriteState.field_b.addLast((byte) 47, var2);
        if (param0 != 0) {
          return (SavedDataReadRequest) null;
        }
        NanoFrameTimer.writeSavedDataQueryPacket(param1, 1);
        return var2;
    }

    DelimitedTextRecord(String[] param0) {
        try {
          this.field_n = param0;
        } catch (RuntimeException runtimeException) {
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) runtimeException), "fn.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_r = "Ranking: Pit Lord";
        field_q = "Orb points: <%0>";
    }
}
