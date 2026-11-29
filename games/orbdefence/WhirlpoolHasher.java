/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class WhirlpoolHasher {
    private long[] field_k;
    private int field_e;
    static volatile boolean field_a;
    private long[] field_f;
    static String field_n;
    private int field_d;
    static long field_j;
    static String field_i;
    private long[] field_o;
    private long[] field_m;
    private byte[] field_h;
    private long[] field_c;
    static String field_b;
    static int[] field_g;
    private byte[] field_l;

    final void updateBits(byte param0, byte[] param1, long param2) {
        int stackIn_27_0 = 0;
        RuntimeException stackIn_41_0 = null;
        StringBuilder stackIn_41_1 = null;
        String stackIn_42_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var5_int = 0;
        RuntimeException var5 = null;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        long var9 = 0L;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        var13 = OrbDefence.field_D ? 1 : 0;
        try {
          if (param0 < 2) {
            WhirlpoolHasher.handleFriendListPacket(101);
          }
          var5_int = 0;
          var6 = 7 & 8 - ((int)param2 & 7);
          var7 = 7 & this.field_e;
          var9 = param2;
          var11 = 31;
          var12 = 0;
          scanLoop1: while (true) {
            if (var11 >= 0) {
              var12 = var12 + ((this.field_l[var11] & 255) + (255 & (int)var9));
              this.field_l[var11] = (byte)var12;
              var12 = var12 >>> 8;
              var9 = var9 >>> 8;
              var11--;
              if (var13 == 0) {
                continue;
              }
            } else {
              while (param2 > 8L) {
                var8 = 255 & param1[var5_int] << var6 | (255 & param1[var5_int + 1]) >>> -var6 + 8;
                stackIn_27_0 = var8;
                if (var13 != 0) {
                  break scanLoop1;
                }
                if (stackIn_27_0 >= 0 &&
                  var8 < 256) {
                  this.field_h[this.field_d] = (byte)ArchiveNetworkClient.bitwiseOr((int) this.field_h[this.field_d], var8 >>> var7);
                  this.field_d = this.field_d + 1;
                  this.field_e = this.field_e + (8 - var7);
                  if (this.field_e == 512) {
                    this.processBlock(false);
                    this.field_e = 0;
                    this.field_d = 0;
                  }
                  this.field_h[this.field_d] = (byte)EditableTextField.bitwiseAnd(var8 << 8 - var7, 255);
                  param2 = param2 - 8L;
                  var5_int++;
                  this.field_e = this.field_e + var7;
                  continue;
                }
                throw new RuntimeException("LOGIC ERROR");
              }
            }
            stackIn_27_0 = compareLongs(param2, 0L);
            break;
          }
          if (stackIn_27_0 > 0) {
            var8 = 255 & param1[var5_int] << var6;
            this.field_h[this.field_d] = (byte)ArchiveNetworkClient.bitwiseOr((int) this.field_h[this.field_d], var8 >>> var7);
          }
          if (stackIn_27_0 <= 0 ||
            var13 != 0) {
            var8 = 0;
          }
          if (param2 + (long)var7 >= 8L) {
            this.field_d = this.field_d + 1;
            param2 = param2 - (long)(-var7 + 8);
            this.field_e = this.field_e + (-var7 + 8);
            if (this.field_e == 512) {
              this.processBlock(false);
              this.field_e = 0;
              this.field_d = 0;
            }
            this.field_h[this.field_d] = (byte)EditableTextField.bitwiseAnd(var8 << 8 - var7, 255);
            this.field_e = this.field_e + (int)param2;
            if (var13 == 0) {
              return;
            }
          }
          this.field_e = (int)((long)this.field_e + param2);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_41_0 = var5;
          stackIn_41_1 = new StringBuilder().append("vc.A(").append(param0).append(',');
          if (param1 == null) {
            stackIn_42_2 = "null";
          } else {
            stackIn_42_2 = "{...}";
          }
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) stackIn_41_0), ((StringBuilder) (Object) stackIn_41_1).append(stackIn_42_2).append(',').append(param2).append(')').toString());
        }
    }

    final static void handleFriendListPacket(int param0) {
        int fieldTemp$0 = 0;
        int fieldTemp$1 = 0;
        int stackIn_12_0 = 0;
        SocialContactEntry stackIn_59_0 = null;
        int stackIn_59_1 = 0;
        SocialContactEntry stackIn_59_2 = null;
        RuntimeException decompiledCaughtException = null;
        BitPacketBuffer var1 = null;
        RuntimeException var1_ref = null;
        int var2 = 0;
        int var3 = 0;
        int var4_int = 0;
        Object var4 = null;
        String var5_ref_String = null;
        int var5 = 0;
        SocialContactEntry var6 = null;
        String var6_ref = null;
        String var7 = null;
        SocialContactEntry var7_ref = null;
        String var8 = null;
        SocialContactEntry var8_ref = null;
        int var9 = 0;
        Object var4Lifetime1;
        String var5_ref_StringLifetime1;
        var9 = OrbDefence.field_D ? 1 : 0;
        try {
          var3 = 50 / ((23 - param0) / 46);
          var1 = NetworkArchiveRequest.field_t;
          var2 = var1.readUnsignedByte((byte) 90);
          if (var2 == 0) {
            if (FriendListAndLoginState.field_a == null) {
              FriendListAndLoginState.field_a = new SecondaryNodeHashTable(128);
              MembershipArtworkSupport.field_e = 0;
            }
            stackIn_12_0 = (1 != var1.readUnsignedByte((byte) 90)) ? 0 : 1;
            var4_int = stackIn_12_0;
            var5_ref_String = var1.readString(2);
            if (var4_int != 0) {
              var1.readString(2);
            }
            var6 = FriendLookupAndAwardSupport.findFriendByName(var5_ref_String, 256);
            var7 = var1.readString(2);
            var8 = AccountNameAndSpriteSupport.normalizeAccountName(-74, (CharSequence) ((Object) var5_ref_String));
            if (var8 == null) {
              var8 = var5_ref_String;
            }
            if (var6 == null) {
              var6 = FriendLookupAndAwardSupport.findFriendByName(var7, 256);
              if (null != var6) {
                FriendListAndLoginState.field_a.put(-1, var6, (long)var8.hashCode());
              }
            }
            if (var6 == null) {
              var6 = new SocialContactEntry();
              FriendListAndLoginState.field_a.put(-1, var6, (long)var8.hashCode());
              fieldTemp$0 = MembershipArtworkSupport.field_e;
              MembershipArtworkSupport.field_e = MembershipArtworkSupport.field_e + 1;
              var6.field_ab = fieldTemp$0;
              UsernameLoginCredentials.field_c.addLast(-109, var6);
            }
            var6.field_db = var5_ref_String;
            return;
          }
          if (var2 != 1) {
            if (var2 == 2) {
              if (RegistrationAgreementPane.field_H == 1) {
                RegistrationAgreementPane.field_H = 2;
              }
              return;
            }
            if (3 == var2) {
              if (RegistrationAgreementPane.field_H == 2) {
                RegistrationAgreementPane.field_H = 1;
              }
              return;
            }
            if (4 != var2) {
              MouseWheelInput.reportClientError((byte) -13, (Throwable) null, "F1: " + StatefulWidgetPainter.formatIncomingPacketDiagnostics(true));
              GameSocketAndNoticeTextSupport.closeGameSocket(113);
              return;
            }
            RegistrationAgreementPane.field_H = 1;
            var4 = var1.readString(2);
            DiskArchiveRequest.field_r = ((String) (var4)).intern();
            var5 = var1.readUnsignedByte((byte) 90);
            DefencePlayerState.applyPackedChatModeSettings(true, var5);
            return;
          }
          if (null == ArchiveNetworkClient.field_c) {
            ArchiveNetworkClient.field_c = new SecondaryNodeHashTable(128);
            GameConnectionPhase.field_a = 0;
          }
          var4Lifetime1 = var1.readString(2);
          if (((String) (var4Lifetime1)).equals("")) {
            var4Lifetime1 = null;
          }
          var5_ref_StringLifetime1 = var1.readString(2);
          var6_ref = var1.readString(2);
          var7_ref = ChatAndAccountNameSupport.findIgnoredPlayer(var5_ref_StringLifetime1, -52);
          if (null == var7_ref) {
            var7_ref = ChatAndAccountNameSupport.findIgnoredPlayer(var6_ref, -71);
            if (null != var7_ref) {
              ArchiveNetworkClient.field_c.put(-1, var7_ref, (long)AccountNameAndSpriteSupport.normalizeAccountName(-92, (CharSequence) ((Object) var5_ref_StringLifetime1)).hashCode());
            }
          }
          if (null == var7_ref) {
            var7_ref = new SocialContactEntry();
            ArchiveNetworkClient.field_c.put(-1, var7_ref, (long)AccountNameAndSpriteSupport.normalizeAccountName(-94, (CharSequence) ((Object) var5_ref_StringLifetime1)).hashCode());
            fieldTemp$1 = GameConnectionPhase.field_a;
            GameConnectionPhase.field_a = GameConnectionPhase.field_a + 1;
            var7_ref.field_ab = fieldTemp$1;
            AccountNameAndContactState.field_b.addLast(-107, var7_ref);
          }
          if (var4Lifetime1 != null) {
            var4Lifetime1 = ((String) (var4Lifetime1)).intern();
          }
          var7_ref.field_Z = (String) (var4Lifetime1);
          var7_ref.field_db = var5_ref_StringLifetime1;
          var7_ref.unlink(57);
          var8_ref = (SocialContactEntry) (AccountNameAndContactState.field_b.beginForward((byte) 126));
          scanLoop1: while (true) {
            if (var8_ref != null) {
              stackIn_59_0 = var7_ref;
              stackIn_59_1 = 100;
              stackIn_59_2 = var8_ref;
              if (var9 != 0) {
                break scanLoop1;
              }
              if (ResourceOrb.sortsAfterContact(stackIn_59_0, stackIn_59_1, stackIn_59_2)) {
                var8_ref = (SocialContactEntry) (AccountNameAndContactState.field_b.nextForward(853));
                continue;
              }
            }
            if (null == var8_ref) {
              AccountNameAndContactState.field_b.addLast(-96, var7_ref);
              if (var9 == 0) {
                return;
              }
            }
            stackIn_59_0 = var7_ref;
            stackIn_59_1 = -65;
            stackIn_59_2 = var8_ref;
            break;
          }
          ThreeSliceButtonPainter.insertAdjacentNodeWithIntGuard(stackIn_59_0, stackIn_59_1, stackIn_59_2);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1_ref = decompiledCaughtException;
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) var1_ref), "vc.E(" + param0 + ')');
        }
    }

    final void reset(int param0) {
        RuntimeException runtimeException = null;
        int var2_int = 0;
        int var3 = 0;
        int var4 = 0;
        RuntimeException decompiledCaughtException = null;
        int var2_intLifetime1;
        var4 = OrbDefence.field_D ? 1 : 0;
        try {
          var2_int = 0;
          while (var2_int < 32) {
            this.field_l[var2_int] = (byte) 0;
            var2_int++;
            if (var4 == 0) {
              continue;
            }
            break;
          }
          var3 = -126 / ((param0 - 59) / 36);
          this.field_h[0] = (byte) 0;
          this.field_e = 0;
          this.field_d = 0;
          var2_intLifetime1 = 0;
          while (var2_intLifetime1 < 8) {
            this.field_k[var2_intLifetime1] = 0L;
            var2_intLifetime1++;
            if (var4 != 0) {
              return;
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) runtimeException), "vc.F(" + param0 + ')');
        }
    }

    public static void clearLoginSupportReferences(byte param0) {
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        try {
          field_i = null;
          field_g = null;
          if (param0 <= 68) {
            field_b = (String) null;
          }
          field_b = null;
          field_n = null;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) var1), "vc.D(" + param0 + ')');
        }
    }

    private final void processBlock(boolean param0) {
        long dupTemp$0 = 0L;
        long arrayValue$1 = 0L;
        int stackIn_33_0 = 0;
        int stackIn_52_0 = 0;
        int stackIn_61_0 = 0;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int stackIn_33_0Lifetime1;
        int stackIn_52_0Lifetime1;
        int var4Lifetime1;
        int var5Lifetime1;
        var6 = OrbDefence.field_D ? 1 : 0;
        try {
          var2_int = 0;
          var3 = 0;
          do {
            if (8 <= var2_int) {
              if (param0) {
                WhirlpoolHasher.clearLoginSupportReferences((byte) -46);
              }
              break;
            }
            this.field_m[var2_int] = TilePathCandidate.bitwiseXor(TilePathCandidate.bitwiseXor(TilePathCandidate.bitwiseXor(AccountModalState.bitwiseAnd((long)this.field_h[var3 + 5], 255L) << 16, TilePathCandidate.bitwiseXor(TilePathCandidate.bitwiseXor(AccountModalState.bitwiseAnd(255L, (long)this.field_h[3 + var3]) << 32, TilePathCandidate.bitwiseXor(TilePathCandidate.bitwiseXor(AccountModalState.bitwiseAnd((long)this.field_h[1 + var3] << 48, 71776119061217280L), (long)this.field_h[var3] << 56), AccountModalState.bitwiseAnd(280375465082880L, (long)this.field_h[var3 + 2] << 40))), AccountModalState.bitwiseAnd((long)this.field_h[var3 + 4], 255L) << 24)), AccountModalState.bitwiseAnd((long)this.field_h[6 + var3], 255L) << 8), AccountModalState.bitwiseAnd((long)this.field_h[7 + var3], 255L));
            var3 += 8;
            var2_int++;
          } while (var6 == 0);
          var2_int = 0;
          do {
            if (var2_int >= 8) {
              var2_int = 1;
              break;
            }
            dupTemp$0 = this.field_k[var2_int];
            arrayValue$1 = this.field_m[var2_int];
            this.field_o[var2_int] = dupTemp$0;
            this.field_c[var2_int] = TilePathCandidate.bitwiseXor(arrayValue$1, dupTemp$0);
            var2_int++;
          } while (var6 == 0);
          scanLoop1: while (true) {
            if (var2_int <= 10) {
              stackIn_61_0 = 0;
              if (var6 != 0) {
                break scanLoop1;
              }
              var3 = stackIn_61_0;
              while (var3 < 8) {
                this.field_f[var3] = 0L;
                var4 = 0;
                stackIn_33_0 = 56;
                var5 = stackIn_33_0;
                while (var4 < 8) {
                  this.field_f[var3] = TilePathCandidate.bitwiseXor(this.field_f[var3], WhirlpoolLookupTables.field_c[var4][EditableTextField.bitwiseAnd((int)(this.field_o[EditableTextField.bitwiseAnd(-var4 + var3, 7)] >>> var5), 255)]);
                  var4++;
                  var5 -= 8;
                }
                var3++;
              }
              stackIn_33_0Lifetime1 = 0;
              var3 = stackIn_33_0Lifetime1;
              while (var3 < 8) {
                this.field_o[var3] = this.field_f[var3];
                var3++;
              }
              this.field_o[0] = TilePathCandidate.bitwiseXor(this.field_o[0], WhirlpoolLookupTables.field_d[var2_int]);
              var3 = 0;
              while (var3 < 8) {
                this.field_f[var3] = this.field_o[var3];
                var4Lifetime1 = 0;
                stackIn_52_0 = 56;
                var5Lifetime1 = stackIn_52_0;
                while (var4Lifetime1 < 8) {
                  this.field_f[var3] = TilePathCandidate.bitwiseXor(this.field_f[var3], WhirlpoolLookupTables.field_c[var4Lifetime1][EditableTextField.bitwiseAnd((int)(this.field_c[EditableTextField.bitwiseAnd(var3 - var4Lifetime1, 7)] >>> var5Lifetime1), 255)]);
                  var5Lifetime1 -= 8;
                  var4Lifetime1++;
                }
                var3++;
              }
              stackIn_52_0Lifetime1 = 0;
              var3 = stackIn_52_0Lifetime1;
              while (var3 < 8) {
                this.field_c[var3] = this.field_f[var3];
                var3++;
              }
              var2_int++;
              continue scanLoop1;
            }
            stackIn_61_0 = 0;
            break;
          }
          var2_int = stackIn_61_0;
          while (8 > var2_int) {
            this.field_k[var2_int] = TilePathCandidate.bitwiseXor(this.field_k[var2_int], TilePathCandidate.bitwiseXor(this.field_c[var2_int], this.field_m[var2_int]));
            var2_int++;
            if (var6 != 0) {
              return;
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) var2), "vc.B(" + param0 + ')');
        }
    }

    final static int pollGameLogin(boolean param0, int param1, int param2, String param3, boolean param4, String param5) {
        try {
          int stackIn_8_0 = 0;
          int stackIn_55_0 = 0;
          int stackIn_58_0 = 0;
          boolean stackIn_74_0 = false;
          boolean stackIn_78_0 = false;
          int stackIn_124_0 = 0;
          int stackIn_136_0 = 0;
          int stackIn_142_0 = 0;
          int stackIn_156_0 = 0;
          int stackIn_159_0 = 0;
          RuntimeException stackIn_163_0 = null;
          StringBuilder stackIn_163_1 = null;
          String stackIn_164_2 = null;
          StringBuilder stackIn_167_1 = null;
          String stackIn_168_2 = null;
          int decompiledRegionSelector0 = 0;
          Throwable decompiledCaughtException = null;
          int var6_int = 0;
          String var6 = null;
          RuntimeException var6_ref = null;
          int var7 = 0;
          int var8 = 0;
          Throwable var8_ref_Throwable = null;
          int var9 = 0;
          int var6_intLifetime1;
          int var6_intLifetime2;
          int var6_intLifetime3;
          var9 = OrbDefence.field_D ? 1 : 0;
          try {
            if (null == GameSocketState.field_d) {
              var6_int = FramedTextPainter.pollGameSocketConnection(param4, -66) ? 1 : 0;
              if (var6_int == 0) {
                stackIn_8_0 = -1;
                return stackIn_8_0;
              }
            }
            if (ProgressMessageDialog.field_bb == ModalDialogHost.field_E) {
              if (!param4) {
                InteractiveWidget.field_A = StatefulWidgetPainter.createLoginCredentialsFromText(true, param3, false, param5);
              }
              if (param4 ||
                var9 != 0) {
                InteractiveWidget.field_A = DefenceRun.createLoginCredentials(false, GameSocketState.field_c, (String) null, 17470, param5);
              }
              GameOutputPacketState.field_b.position = 0;
              GameOutputPacketState.field_b.writeByte(14, -111);
              GameOutputPacketState.field_b.writeByte(InteractiveWidget.field_A.getCredentialKind(10277).field_c, -53);
              ClientNetworkPump.flushOutgoingGamePackets(-1, -1);
              ProgressMessageDialog.field_bb = QuickChatPhraseLoader.field_c;
            }
            if (QuickChatPhraseLoader.field_c == ProgressMessageDialog.field_bb &&
              AccountRequestState.tryReadIncomingBytes(true, 1)) {
              var6_intLifetime1 = NetworkArchiveRequest.field_t.readUnsignedByte((byte) 90);
              if (0 == var6_intLifetime1) {
                ProgressMessageDialog.field_bb = SpriteFrameWidths.field_c;
              }
              if (0 != var6_intLifetime1 ||
                var9 != 0) {
                CircularSliderPainter.field_l = var6_intLifetime1;
                GameAppletShell.field_c = -1;
                ProgressMessageDialog.field_bb = TrackedSoundEffect.field_l;
              }
              NetworkArchiveRequest.field_t.position = 0;
            }
            if (SpriteFrameWidths.field_c == ProgressMessageDialog.field_bb &&
              AccountRequestState.tryReadIncomingBytes(true, 8)) {
              FriendLookupAndAwardSupport.field_a = NetworkArchiveRequest.field_t.readLong((byte) -89);
              NetworkArchiveRequest.field_t.position = 0;
              LoginPacketSupport.writeGameLoginPacket(3, param1, InteractiveWidget.field_A, param4, param0);
              ProgressMessageDialog.field_bb = Bzip2State.field_m;
            }
            if (Bzip2State.field_m == ProgressMessageDialog.field_bb &&
              AccountRequestState.tryReadIncomingBytes(true, 1)) {
              var6_intLifetime2 = NetworkArchiveRequest.field_t.readUnsignedByte((byte) 90);
              NetworkArchiveRequest.field_t.position = 0;
              MatchingFieldValidator.field_r = null;
              CircularSliderPainter.field_l = var6_intLifetime2;
              if (var6_intLifetime2 == 0 ||
                var6_intLifetime2 == 1) {
                ProgressMessageDialog.field_bb = SharedInterfaceResources.field_e;
                GameAppletShell.field_c = -1;
              }
              if (var6_intLifetime2 != 0 &&
                var6_intLifetime2 != 1 || var9 != 0) {
                if (var6_intLifetime2 != 8) {
                  ProgressMessageDialog.field_bb = TrackedSoundEffect.field_l;
                  GameAppletShell.field_c = -1;
                }
                if (var6_intLifetime2 == 8 ||
                  var9 != 0) {
                  GameSocketAndNoticeTextSupport.closeGameSocket(127);
                  FullscreenFocusCanvas.field_a = false;
                  stackIn_55_0 = var6_intLifetime2;
                  return stackIn_55_0;
                }}}
            if (param2 >= -18) {
              stackIn_58_0 = 87;
              return stackIn_58_0;
            }
            if (ProgressMessageDialog.field_bb == SharedInterfaceResources.field_e &&
              GamePacketAndEffectsSupport.hasCompleteIncomingPacket(-60)) {
              GameSocketState.field_c = NetworkArchiveRequest.field_t.readLong((byte) -89);
              AccountRequestState.field_d = NetworkArchiveRequest.field_t.readUnsignedByte((byte) 90);
              NetworkArchiveRequest.field_t.readUnsignedByte((byte) 90);
              StartupMeshAndSettingsSupport.field_b = NetworkArchiveRequest.field_t.readUnsignedShort(98203176);
              var6 = NetworkArchiveRequest.field_t.readNullableString(-1);
              var7 = NetworkArchiveRequest.field_t.readUnsignedByte((byte) 90);
              if ((var7 & 1) != 0) {
                DefaultWidgetThemeSupport.saveClientRandomSeed((byte) 124);
              }
              if (!param4) {
                stackIn_74_0 = ((8 & var7) != 0);
                StandardContentDialog.field_Z = stackIn_74_0;
                stackIn_78_0 = ((4 & var7) != 0);
                ClientFontResources.field_b = stackIn_78_0;
                if (StandardContentDialog.field_Z) {
                }
              }
              boolean decompiledFrameCompleted0 = true;
              if (PacketBuffer.field_g) {
                NetworkArchiveRequest.field_t.readUnsignedByte((byte) 90);
                NetworkArchiveRequest.field_t.readUnsignedByte((byte) 90);
                NetworkArchiveRequest.field_t.readInt(0);
                HuffmanDecoder.field_c = NetworkArchiveRequest.field_t.readUnsignedShort(98203176);
                ImageProducerRasterBuffer.field_h = new byte[HuffmanDecoder.field_c];
                var8 = 0;
                while (!(HuffmanDecoder.field_c <= var8)) {
                  ImageProducerRasterBuffer.field_h[var8] = NetworkArchiveRequest.field_t.readByte(-20398);
                  var8++;
                  if (var9 != 0) {
                    decompiledFrameCompleted0 = false;
                    break;
                  }
                }
              }
              if (decompiledFrameCompleted0) {
                WeightedLruCache.field_h = NetworkArchiveRequest.field_t.readString(2);
                ModalDialog.field_E = AccountNameAndSpriteSupport.normalizeAccountName(90, (CharSequence) ((Object) WeightedLruCache.field_h));
                BufferedSocket.field_j = NetworkArchiveRequest.field_t.readUnsignedByte((byte) 90);
                ProgressMessageDialog.field_bb = Bzip2State.field_r;
              }
              if (InteractiveWidget.field_A.getCredentialKind(10277) != CrossCheckboxPainter.field_b) {
                if (InteractiveWidget.field_A.getCredentialKind(10277) == ResourceOrb.field_j) {
                  RasterStateSnapshot.field_s.rememberLoginMethod(12423, AsyncUrlDownload.getActiveApplet((byte) -120));
                  if (var9 != 0) {
                    PendingValueRequest.field_l.rememberLoginMethod(12423, AsyncUrlDownload.getActiveApplet((byte) -120));
                  }
                }
              } else {
                PendingValueRequest.field_l.rememberLoginMethod(12423, AsyncUrlDownload.getActiveApplet((byte) -120));
              }
              FullscreenFocusCanvas.field_a = false;
              if (null != var6) {
                Turret.writeAppletSettingsCookie(AsyncUrlDownload.getActiveApplet((byte) -120), false, var6);
              }
              regionExit1: {
                if (0 >= StartupMeshAndSettingsSupport.field_b &&
                  !ClientFontResources.field_b) {
                  try {
                    JavaScriptBridge.callWithoutArguments(-31183, "unzap", AsyncUrlDownload.getActiveApplet((byte) -120));
                    decompiledRegionSelector0 = 0;
                  } catch (java.lang.Throwable decompiledCaughtParameter0) {
                    decompiledCaughtException = decompiledCaughtParameter0;
                    var8_ref_Throwable = decompiledCaughtException;
                    if (var9 == 0) {
                      decompiledRegionSelector0 = 0;
                    } else {
                      decompiledRegionSelector0 = 1;
                    }
                  }
                  if (decompiledRegionSelector0 == 0) {
                    break regionExit1;
                  }
                }
                try {
                  JavaScriptBridge.callWithArguments(true, "zap", new Object[]{AlphaWidgetContainer.decodeBase37DisplayName(14461, GameSocketState.field_c)}, AsyncUrlDownload.getActiveApplet((byte) -120));
                } catch (java.lang.Throwable decompiledCaughtParameter1) {
                  decompiledCaughtException = decompiledCaughtParameter1;
                  var8_ref_Throwable = decompiledCaughtException;
                }
              }
              if (StartupMeshAndSettingsSupport.field_b > 0) {
                DefaultTextWidgetRenderer.field_b = true;
              }
              GameOutputPacketState.field_b.setCipherSeed(ChatMessage.field_n, 3777);
              var8 = 0;
              do {
                if (4 <= var8) {
                  NetworkArchiveRequest.field_t.setCipherSeed(ChatMessage.field_n, 3777);
                  break;
                }
                ChatMessage.field_n[var8] = ChatMessage.field_n[var8] + 50;
                var8++;
              } while (var9 == 0);
              stackIn_124_0 = CircularSliderPainter.field_l;
              return stackIn_124_0;
            }
            if (TrackedSoundEffect.field_l == ProgressMessageDialog.field_bb &&
              GamePacketAndEffectsSupport.hasCompleteIncomingPacket(-114)) {
              GameSocketAndNoticeTextSupport.closeGameSocket(114);
              if (7 == CircularSliderPainter.field_l &&
                !FullscreenFocusCanvas.field_a) {
                FullscreenFocusCanvas.field_a = true;
                stackIn_136_0 = -1;
                return stackIn_136_0;
              }
              if (CircularSliderPainter.field_l == 7) {
                CircularSliderPainter.field_l = 3;
              }
              ValidationStatusWidget.field_Y = NetworkArchiveRequest.field_t.readString(2);
              FullscreenFocusCanvas.field_a = false;
              stackIn_142_0 = CircularSliderPainter.field_l;
              return stackIn_142_0;
            }
            if (null == GameSocketState.field_d) {
              if (FullscreenFocusCanvas.field_a) {
                if (30000L < TextLineMetrics.getGameConnectionElapsedMillis(-1)) {
                  ValidationStatusWidget.field_Y = AccountLookupText.field_c;
                  if (var9 != 0) {
                    ValidationStatusWidget.field_Y = BufferedRandomAccessFile.field_j;
                  }
                } else {
                  ValidationStatusWidget.field_Y = BufferedRandomAccessFile.field_j;
                }
                FullscreenFocusCanvas.field_a = false;
                stackIn_156_0 = 3;
                return stackIn_156_0;
              }
              var6_intLifetime3 = PasswordTextPainter.field_v;
              PasswordTextPainter.field_v = StatefulWidgetPainter.field_x;
              StatefulWidgetPainter.field_x = var6_intLifetime3;
              FullscreenFocusCanvas.field_a = true;
            }
            stackIn_159_0 = -1;
            return stackIn_159_0;
          } catch (java.lang.RuntimeException decompiledCaughtParameter2) {
            decompiledCaughtException = decompiledCaughtParameter2;
            var6_ref = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_163_0 = var6_ref;
            stackIn_163_1 = new StringBuilder().append("vc.C(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
            if (param3 == null) {
              stackIn_164_2 = "null";
            } else {
              stackIn_164_2 = "{...}";
            }
            stackIn_167_1 = ((StringBuilder) (Object) stackIn_163_1).append(stackIn_164_2).append(',').append(param4).append(',');
            if (param5 == null) {
              stackIn_168_2 = "null";
            } else {
              stackIn_168_2 = "{...}";
            }
            throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) stackIn_163_0), ((StringBuilder) (Object) stackIn_167_1).append(stackIn_168_2).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final void finishDigest(byte[] param0, byte param1, int param2) {
        int fieldTemp$0 = 0;
        int fieldTemp$1 = 0;
        RuntimeException stackIn_29_0 = null;
        StringBuilder stackIn_29_1 = null;
        String stackIn_30_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var4_int = 0;
        RuntimeException var4 = null;
        int var5 = 0;
        long var6 = 0L;
        int var8 = 0;
        var8 = OrbDefence.field_D ? 1 : 0;
        try {
          this.field_h[this.field_d] = (byte)ArchiveNetworkClient.bitwiseOr((int) this.field_h[this.field_d], 128 >>> EditableTextField.bitwiseAnd(7, this.field_e));
          this.field_d = this.field_d + 1;
          if (this.field_d > 32) {
            while (true) {
              if (this.field_d < 64) {
                fieldTemp$0 = this.field_d;
                this.field_d = this.field_d + 1;
                this.field_h[fieldTemp$0] = (byte) 0;
                if (var8 == 0) {
                  continue;
                }
              } else {
                this.processBlock(false);
              }
              break;
            }
            this.field_d = 0;
          }
          do {
            if (this.field_d >= 32) {
              ArrayBlockSupport.copyByteRange(this.field_l, 0, this.field_h, 32, 32);
              this.processBlock(false);
              break;
            }
            fieldTemp$1 = this.field_d;
            this.field_d = this.field_d + 1;
            this.field_h[fieldTemp$1] = (byte) 0;
          } while (var8 == 0);
          if (param1 != 87) {
            return;
          }
          var4_int = 0;
          var5 = param2;
          while (var4_int < 8) {
            var6 = this.field_k[var4_int];
            param0[var5] = (byte)(int)(var6 >>> 56);
            param0[var5 + 1] = (byte)(int)(var6 >>> 48);
            param0[2 + var5] = (byte)(int)(var6 >>> 40);
            param0[3 + var5] = (byte)(int)(var6 >>> 32);
            param0[4 + var5] = (byte)(int)(var6 >>> 24);
            param0[5 + var5] = (byte)(int)(var6 >>> 16);
            param0[var5 + 6] = (byte)(int)(var6 >>> 8);
            param0[7 + var5] = (byte)(int)var6;
            var5 += 8;
            var4_int++;
            if (var8 != 0) {
              return;
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_29_0 = var4;
          stackIn_29_1 = new StringBuilder().append("vc.G(");
          if (param0 == null) {
            stackIn_30_2 = "null";
          } else {
            stackIn_30_2 = "{...}";
          }
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) stackIn_29_0), ((StringBuilder) (Object) stackIn_29_1).append(stackIn_30_2).append(',').append(param1).append(',').append(param2).append(')').toString());
        }
    }

    WhirlpoolHasher() {
        this.field_k = new long[8];
        this.field_e = 0;
        this.field_o = new long[8];
        this.field_f = new long[8];
        this.field_m = new long[8];
        this.field_d = 0;
        this.field_c = new long[8];
        this.field_h = new byte[64];
        this.field_l = new byte[32];
    }

    static {
        field_a = false;
        field_j = 20000000L;
        field_n = "Reload game";
        field_i = "Back";
        field_b = "Password is valid";
    }

    private static int compareLongs(long left, long right) {
        return left < right ? -1 : (left == right ? 0 : 1);
    }
}
