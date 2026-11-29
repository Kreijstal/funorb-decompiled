/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

final class SocketArchiveNetworkClient extends ArchiveNetworkClient {
    private BufferedSocket field_s;
    static String[] field_t;

    public static void clearStaticReferences(byte param0) {
        int var1 = 69 % ((param0 + 39) / 53);
        field_t = null;
    }

    private final void sendConnectionState(int param0, boolean param1) {
        try {
          IOException iOException = null;
          PacketBuffer stackIn_7_0 = null;
          boolean stackIn_7_1 = false;
          int stackIn_8_2 = 0;
          Throwable decompiledCaughtException = null;
          Exception var4 = null;
          if (this.field_s == null) {
            return;
          }
          if (param0 != 24215) {
            return;
          }
          try {
            this.field_c.position = 0;
            stackIn_7_0 = this.field_c;
            stackIn_7_1 = false;
            if (!param1) {
              stackIn_8_2 = 3;
            } else {
              stackIn_8_2 = 2;
            }
            ((PacketBuffer) (Object) stackIn_7_0).writeByte(stackIn_7_1, stackIn_8_2);
            this.field_c.writeLong40(param0 - 24175, 0L);
            this.field_s.enqueueWrite(this.field_c.payload, 0, 121, this.field_c.payload.length);
          } catch (java.io.IOException decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            iOException = (IOException) (Object) decompiledCaughtException;
            try {
              this.field_s.close(true);
            } catch (java.lang.Exception decompiledCaughtParameter1) {
              decompiledCaughtException = decompiledCaughtParameter1;
              var4 = (Exception) (Object) decompiledCaughtException;
            }
            this.field_s = null;
            this.field_g = -2;
            this.field_i = this.field_i + 1;
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    public SocketArchiveNetworkClient() {
    }

    final static int pollGameLogin(String param0, int param1, boolean param2, String param3, byte param4, boolean param5) {
        try {
          int stackIn_5_0 = 0;
          int stackIn_29_0 = 0;
          boolean stackIn_42_0 = false;
          boolean stackIn_45_0 = false;
          int stackIn_72_0 = 0;
          int stackIn_82_0 = 0;
          int stackIn_84_0 = 0;
          int stackIn_92_0 = 0;
          int stackIn_94_0 = 0;
          RuntimeException stackIn_97_0 = null;
          StringBuilder stackIn_97_1 = null;
          String stackIn_98_2 = null;
          StringBuilder stackIn_100_1 = null;
          String stackIn_101_2 = null;
          Throwable decompiledCaughtException = null;
          int var6_int = 0;
          RuntimeException var6 = null;
          int var7 = 0;
          String var7_ref_String = null;
          int var8 = 0;
          int var9 = 0;
          Throwable var9_ref_Throwable = null;
          int var10 = 0;
          String var11 = null;
          CharSequence var12 = null;
          int var7Lifetime1;
          int var7Lifetime2;
          int var9Lifetime1;
          var10 = stellarshard.field_B;
          try {
            if (GameSocketState.field_b == null &&
              !Base37LoginCredentials.pollGameConnectionRequest(-1, param5)) {
              stackIn_5_0 = -1;
              return stackIn_5_0;
            }
            if (GzipDecompressor.field_d == AlphaWidgetContainer.field_C) {
              if (!param5) {
                PendingByteArrayRequest.field_n = LoginCredentialsFactory.createLoginCredentialsFromText(param0, (byte) -117, false, param3);
              } else {
                var11 = (String) null;
                PendingByteArrayRequest.field_n = ArchiveProvider.createLoginCredentials(WhirlpoolHasher.field_a, (String) null, -124, param0, false);
              }
              StandardContentDialog.field_fb.position = 0;
              StandardContentDialog.field_fb.writeByte(false, 14);
              StandardContentDialog.field_fb.writeByte(false, PendingByteArrayRequest.field_n.getCredentialKind(160).field_h);
              GamePacketState.flushGamePackets((byte) 114, -1);
              GzipDecompressor.field_d = RankingRowSorter.field_a;
            }
            var6_int = 119 / ((param4 + 28) / 43);
            if (GzipDecompressor.field_d == RankingRowSorter.field_a &&
              GameEntity.readPendingGameSocketBytes(64, 1)) {
              var7 = EditableTextField.field_N.readUnsignedByte(4);
              EditableTextField.field_N.position = 0;
              if (var7 == 0) {
                GzipDecompressor.field_d = TextFieldRenderer.field_p;
              } else {
                GzipDecompressor.field_d = ClientClock.field_a;
                GamePacketState.field_b = -1;
                TextHotspotBounds.field_t = var7;
              }
            }
            if (GzipDecompressor.field_d == TextFieldRenderer.field_p &&
              GameEntity.readPendingGameSocketBytes(64, 8)) {
              GameSocketState.field_a = EditableTextField.field_N.readLong(0);
              EditableTextField.field_N.position = 0;
              ValidationStatusWidget.writeLoginPacket(54, param2, PendingByteArrayRequest.field_n, param1, param5);
              GzipDecompressor.field_d = PendingReflectionCheck.field_o;
            }
            boolean decompiledFrameRemainder0 = true;
            if (GzipDecompressor.field_d == PendingReflectionCheck.field_o &&
              GameEntity.readPendingGameSocketBytes(64, 1)) {
              var7Lifetime1 = EditableTextField.field_N.readUnsignedByte(4);
              TextHotspotBounds.field_t = var7Lifetime1;
              SessionInputState.field_b = null;
              EditableTextField.field_N.position = 0;
              if (var7Lifetime1 != 0 &&
                var7Lifetime1 != 1) {
                if (8 != var7Lifetime1) {
                  GzipDecompressor.field_d = ClientClock.field_a;
                  GamePacketState.field_b = -1;
                  decompiledFrameRemainder0 = false;
                }
                else {
                  IntrusiveDeque.closeGameSocket(-2290);
                  PendingRankingListRequest.field_u = false;
                  stackIn_29_0 = var7Lifetime1;
                  return stackIn_29_0;
                }
              }
              if (decompiledFrameRemainder0) {
                GamePacketState.field_b = -1;
                GzipDecompressor.field_d = AccountNameAvailabilityValidator.field_m;
              }
            }
            if (GzipDecompressor.field_d == AccountNameAvailabilityValidator.field_m &&
              ValidationStatusWidget.pollLengthPrefixedGamePacket((byte) 125)) {
              WhirlpoolHasher.field_a = EditableTextField.field_N.readLong(0);
              NetworkArchiveRequest.field_D = EditableTextField.field_N.readUnsignedByte(4);
              EditableTextField.field_N.readUnsignedByte(4);
              PendingClientRecord.field_k = EditableTextField.field_N.readUnsignedShort((byte) 56);
              var7_ref_String = EditableTextField.field_N.readNullableString(0);
              var8 = EditableTextField.field_N.readUnsignedByte(4);
              if ((var8 & 1) != 0) {
                CheckboxWidget.storeServerRandomSeed(-26923);
              }
              if (!param5) {
                stackIn_42_0 = ((8 & var8) != 0);
                AccountCreationActions.field_c = stackIn_42_0;
                stackIn_45_0 = ((var8 & 4) != 0);
                PendingRankingListRequest.field_n = stackIn_45_0;
                if (AccountCreationActions.field_c) {
                }
              }
              if (ProxyAuthenticationRequiredException.field_b) {
                EditableTextField.field_N.readUnsignedByte(4);
                EditableTextField.field_N.readUnsignedByte(4);
                EditableTextField.field_N.readInt(false);
                ClientFrameRateSupport.field_a = EditableTextField.field_N.readUnsignedShort((byte) 107);
                IndexedSpriteSheetLoader.field_a = new byte[ClientFrameRateSupport.field_a];
                for (var9 = 0; ClientFrameRateSupport.field_a > var9; var9++) {
                  IndexedSpriteSheetLoader.field_a[var9] = EditableTextField.field_N.readByte(102);
                }
              }
              ArchiveProvider.field_b = EditableTextField.field_N.readString((byte) 97);
              var12 = (CharSequence) ((Object) ArchiveProvider.field_b);
              AccountValidationStatus.field_b = Base37LoginCredentials.normalizeAccountName(var12, false);
              EmailDomainLabelValidator.field_c = EditableTextField.field_N.readUnsignedByte(4);
              GzipDecompressor.field_d = LoginPanel.field_O;
              if (PendingByteArrayRequest.field_n.getCredentialKind(160) != WidgetThemeAndTooltipStyle.field_s) {
                if (PendingByteArrayRequest.field_n.getCredentialKind(160) == MatchingFieldValidator.field_o) {
                  ArchiveGroupLoadingStatus.field_d.rememberLoginMethod(EmailLoginCredentials.getActiveApplet((byte) -34), (byte) 73);
                }
              } else {
                AgeValidator.field_k.rememberLoginMethod(EmailLoginCredentials.getActiveApplet((byte) -8), (byte) 73);
              }
              PendingRankingListRequest.field_u = false;
              if (var7_ref_String != null) {
                AccountUiStep.writeAppletSettingsCookie(false, EmailLoginCredentials.getActiveApplet((byte) -112), var7_ref_String);
              }
              if (0 >= PendingClientRecord.field_k &&
                !PendingRankingListRequest.field_n) {
                try {
                  JavaScriptBridge.callWithoutArguments("unzap", EmailLoginCredentials.getActiveApplet((byte) -24), (byte) 78);
                } catch (java.lang.Throwable decompiledCaughtParameter0) {
                  decompiledCaughtException = decompiledCaughtParameter0;
                  var9_ref_Throwable = decompiledCaughtException;
                }
              } else {
                try {
                  JavaScriptBridge.callWithArguments(new Object[]{Base37DisplayNameDecoder.decodeBase37DisplayName(WhirlpoolHasher.field_a, (byte) -66)}, false, "zap", EmailLoginCredentials.getActiveApplet((byte) -62));
                } catch (java.lang.Throwable decompiledCaughtParameter1) {
                  decompiledCaughtException = decompiledCaughtParameter1;
                  var9_ref_Throwable = decompiledCaughtException;
                }
              }
              if (0 < PendingClientRecord.field_k) {
                TextLineMetrics.field_f = true;
              }
              StandardContentDialog.field_fb.initializeCipher(AccountUiStep.field_b, -1001);
              for (var9Lifetime1 = 0; 4 > var9Lifetime1; var9Lifetime1++) {
                AccountUiStep.field_b[var9Lifetime1] = AccountUiStep.field_b[var9Lifetime1] + 50;
              }
              EditableTextField.field_N.initializeCipher(AccountUiStep.field_b, -1001);
              stackIn_72_0 = TextHotspotBounds.field_t;
              return stackIn_72_0;
            }
            if (ClientClock.field_a == GzipDecompressor.field_d &&
              ValidationStatusWidget.pollLengthPrefixedGamePacket((byte) 123)) {
              IntrusiveDeque.closeGameSocket(-2290);
              if (TextHotspotBounds.field_t == 7 &&
                !PendingRankingListRequest.field_u) {
                PendingRankingListRequest.field_u = true;
                stackIn_84_0 = -1;
                return stackIn_84_0;
              }
              if (7 == TextHotspotBounds.field_t) {
                TextHotspotBounds.field_t = 3;
              }
              NodeHashTableIterator.field_a = EditableTextField.field_N.readString((byte) 116);
              PendingRankingListRequest.field_u = false;
              stackIn_82_0 = TextHotspotBounds.field_t;
              return stackIn_82_0;
            }
            if (GameSocketState.field_b == null) {
              if (PendingRankingListRequest.field_u) {
                if (MembershipOfferUi.getLoginElapsedMillis(125) <= 30000L) {
                  NodeHashTableIterator.field_a = AccountValidationStatus.field_h;
                } else {
                  NodeHashTableIterator.field_a = AchievementRecorder.field_a;
                }
                PendingRankingListRequest.field_u = false;
                stackIn_92_0 = 3;
                return stackIn_92_0;
              }
              var7Lifetime2 = GamePacketState.field_d;
              GamePacketState.field_d = AccountCreationActions.field_a;
              AccountCreationActions.field_a = var7Lifetime2;
              PendingRankingListRequest.field_u = true;
            }
            stackIn_94_0 = -1;
            return stackIn_94_0;
          } catch (java.lang.RuntimeException decompiledCaughtParameter2) {
            decompiledCaughtException = decompiledCaughtParameter2;
            var6 = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_97_0 = var6;
            stackIn_97_1 = new StringBuilder().append("wj.D(");
            if (param0 == null) {
              stackIn_98_2 = "null";
            } else {
              stackIn_98_2 = "{...}";
            }
            stackIn_100_1 = ((StringBuilder) (Object) stackIn_97_1).append(stackIn_98_2).append(',').append(param1).append(',').append(param2).append(',');
            if (param3 == null) {
              stackIn_101_2 = "null";
            } else {
              stackIn_101_2 = "{...}";
            }
            throw SavedRasterState.wrapClientException((Throwable) ((Object) stackIn_97_0), ((StringBuilder) (Object) stackIn_100_1).append(stackIn_101_2).append(',').append(param4).append(',').append(param5).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final boolean pollNetwork(int param0) {
        try {
          int var2_int = 0;
          int stackIn_62_0 = 0;
          int stackIn_78_0 = 0;
          Throwable decompiledCaughtException = null;
          long var2_long = 0L;
          NetworkArchiveRequest var2 = null;
          IOException var2_ref = null;
          int var3_int = 0;
          Exception var3 = null;
          int var4 = 0;
          Exception var5_ref_Exception = null;
          int var5 = 0;
          int var6 = 0;
          int var7 = 0;
          int var8 = 0;
          int var9 = 0;
          int var10 = 0;
          int var11 = 0;
          long var12 = 0L;
          Object var14 = null;
          NetworkArchiveRequest var14_ref = null;
          int var15 = 0;
          int var16 = 0;
          NetworkArchiveRequest var2Lifetime1;
          var16 = stellarshard.field_B;
          if (null != this.field_s) {
            var2_long = ClientClock.correctedCurrentTimeMillis((byte) -98);
            var4 = (int)(var2_long - this.field_l);
            if (200 < var4) {
              var4 = 200;
            }
            this.field_l = var2_long;
            this.field_m = this.field_m + var4;
            if (this.field_m > 30000) {
              try {
                this.field_s.close(true);
              } catch (java.lang.Exception decompiledCaughtParameter0) {
                decompiledCaughtException = decompiledCaughtParameter0;
                var5_ref_Exception = (Exception) (Object) decompiledCaughtException;
              }
              this.field_s = null;
            }
          }
          if (this.field_s == null) {
            if (this.getPriorityRequestCount((byte) -123) != 0) {
              return false;
            }
            if (this.getPrefetchRequestCount(param0 ^ 26348) == 0) {
              return true;
            }
            return false;
          }
          try {
            this.field_s.checkWriteError(param0 + 32614);
            var2 = (NetworkArchiveRequest) (this.field_o.first(false));
            while (var2 != null) {
              this.field_c.position = 0;
              this.field_c.writeByte(false, 1);
              this.field_c.writeLong40(116, var2.field_o);
              this.field_s.enqueueWrite(this.field_c.payload, 0, 107, this.field_c.payload.length);
              this.field_q.addLast((byte) 125, var2);
              var2 = (NetworkArchiveRequest) (this.field_o.next(-116));
            }
            if (param0 != 26348) {
              SocketArchiveNetworkClient.clearStaticReferences((byte) 71);
            }
            var2Lifetime1 = (NetworkArchiveRequest) (this.field_j.first(false));
            while (var2Lifetime1 != null) {
              this.field_c.position = 0;
              this.field_c.writeByte(false, 0);
              this.field_c.writeLong40(param0 - 26250, var2Lifetime1.field_o);
              this.field_s.enqueueWrite(this.field_c.payload, 0, 114, this.field_c.payload.length);
              this.field_k.addLast((byte) 126, var2Lifetime1);
              var2Lifetime1 = (NetworkArchiveRequest) (this.field_j.next(-121));
            }
            for (var2_int = 0; var2_int < 100; var2_int++) {
              var3_int = this.field_s.availableBytes(-93);
              if (var3_int < 0) {
                throw new IOException();
              }
              if (var3_int != 0) {
                this.field_m = 0;
                var4 = 0;
                if (this.field_r == null) {
                  var4 = 10;
                } else {
                  if (this.field_r.field_C == 0) {
                    var4 = 1;
                  }
                }
                if (0 < var4) {
                  var5 = -this.field_a.position + var4;
                  if (var3_int < var5) {
                    var5 = var3_int;
                  }
                  this.field_s.readFully(this.field_a.position, (byte) -64, this.field_a.payload, var5);
                  if (0 != this.field_p) {
                    for (var6 = 0; var5 > var6; var6++) {
                      this.field_a.payload[var6 + this.field_a.position] = (byte)ClientClock.bitwiseXor((int) this.field_a.payload[var6 + this.field_a.position], (int) this.field_p);
                    }
                  }
                  this.field_a.position = this.field_a.position + var5;
                  if (var4 <= this.field_a.position) {
                    if (null != this.field_r) {
                      if (this.field_r.field_C != 0) {
                        throw new IOException();
                      }
                      if (this.field_a.payload[0] == -1) {
                        this.field_a.position = 0;
                        this.field_r.field_C = 1;
                      } else {
                        this.field_r = null;
                      }
                    } else {
                      this.field_a.position = 0;
                      var6 = this.field_a.readUnsignedByte(4);
                      var7 = this.field_a.readInt(false);
                      var8 = this.field_a.readUnsignedByte(4);
                      var9 = this.field_a.readInt(false);
                      var10 = 127 & var8;
                      stackIn_62_0 = ((var8 & 128) == 0) ? 0 : 1;
                      boolean decompiledFrameRemainder0 = true;
                      boolean decompiledFrameCompleted0 = true;
                      var11 = stackIn_62_0;
                      var12 = ((long)var6 << 32) + (long)var7;
                      var14 = null;
                      if (var11 != 0) {
                        var14_ref = (NetworkArchiveRequest) (this.field_k.first(false));
                        while (var14_ref != null) {
                          if (~var12 == ~var14_ref.field_o) {
                            decompiledFrameCompleted0 = false;
                            break;
                          }
                          var14_ref = (NetworkArchiveRequest) (this.field_k.next(-102));
                        }
                        decompiledFrameRemainder0 = !(decompiledFrameCompleted0);
                      }
                      if ((decompiledFrameRemainder0) &&
                        (decompiledFrameCompleted0)) {
                        var14_ref = (NetworkArchiveRequest) (this.field_q.first(false));
                        while (var14_ref != null) {
                          if (~var12 == ~var14_ref.field_o) {
                            break;
                          }
                          var14_ref = (NetworkArchiveRequest) (this.field_q.next(param0 ^ -26262));
                        }
                      }
                      if (var14_ref == null) {
                        throw new IOException();
                      }
                      this.field_r = var14_ref;
                      stackIn_78_0 = (var10 != 0) ? 9 : 5;
                      var15 = stackIn_78_0;
                      this.field_r.field_G = new PacketBuffer(var15 + var9 + this.field_r.field_F);
                      this.field_r.field_G.writeByte(false, var10);
                      this.field_r.field_G.writeInt(0, var9);
                      this.field_a.position = 0;
                      this.field_r.field_C = 10;
                    }
                  }
                } else {
                  var5 = -this.field_r.field_F + this.field_r.field_G.payload.length;
                  var6 = -this.field_r.field_C + 512;
                  if (var6 > -this.field_r.field_G.position + var5) {
                    var6 = -this.field_r.field_G.position + var5;
                  }
                  if (var6 > var3_int) {
                    var6 = var3_int;
                  }
                  this.field_s.readFully(this.field_r.field_G.position, (byte) -64, this.field_r.field_G.payload, var6);
                  if (this.field_p != 0) {
                    for (var7 = 0; var7 < var6; var7++) {
                      this.field_r.field_G.payload[this.field_r.field_G.position + var7] = (byte)ClientClock.bitwiseXor((int) this.field_r.field_G.payload[this.field_r.field_G.position + var7], (int) this.field_p);
                    }
                  }
                  this.field_r.field_G.position = this.field_r.field_G.position + var6;
                  this.field_r.field_C = this.field_r.field_C + var6;
                  if (var5 != this.field_r.field_G.position) {
                    if (this.field_r.field_C == 512) {
                      this.field_r.field_C = 0;
                    }
                  } else {
                    this.field_r.unlinkSecondary((byte) 36);
                    this.field_r.field_w = false;
                    this.field_r = null;
                  }
                }
                continue;
              }
              break;
            }
            return true;
          } catch (java.io.IOException decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            var2_ref = (IOException) (Object) decompiledCaughtException;
            try {
              this.field_s.close(true);
            } catch (java.lang.Exception decompiledCaughtParameter2) {
              decompiledCaughtException = decompiledCaughtParameter2;
              var3 = (Exception) (Object) decompiledCaughtException;
            }
            this.field_g = -2;
            this.field_s = null;
            this.field_i = this.field_i + 1;
            if (this.getPriorityRequestCount((byte) -93) == 0 &&
              this.getPrefetchRequestCount(param0 ^ 26348) == 0) {
              return true;
            }
            return false;
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    private final void sendProtocolSetup(byte param0) {
        try {
          IOException iOException = null;
          Throwable decompiledCaughtException = null;
          Exception var3 = null;
          if (null == this.field_s) {
            return;
          }
          if (param0 != -84) {
            this.sendConnectionState(34, true);
          }
          try {
            this.field_c.position = 0;
            this.field_c.writeByte(false, 6);
            this.field_c.writeMedium(3, (byte) 119);
            this.field_c.writeShort(0, -121);
            this.field_s.enqueueWrite(this.field_c.payload, 0, 110, this.field_c.payload.length);
          } catch (java.io.IOException decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            iOException = (IOException) (Object) decompiledCaughtException;
            try {
              this.field_s.close(true);
            } catch (java.lang.Exception decompiledCaughtParameter1) {
              decompiledCaughtException = decompiledCaughtParameter1;
              var3 = (Exception) (Object) decompiledCaughtException;
            }
            this.field_s = null;
            this.field_i = this.field_i + 1;
            this.field_g = -2;
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final static void initializeStandaloneSession(int param0) {
        if (param0 > -124) {
          SocketArchiveNetworkClient.takeNameValidationResponse(-16);
        }
        if (!OverlayUiTheme.field_a) {
          throw new IllegalStateException();
        }
        PcmResampler.field_d = true;
        FullscreenFocusCanvas.showLoginPanelWithDefaults(false, -844);
        RankingRequestState.field_d = 0;
    }

    final void attachSocket(boolean param0, Object param1, int param2) {
        try {
          RuntimeException stackIn_24_0 = null;
          StringBuilder stackIn_24_1 = null;
          String stackIn_25_2 = null;
          Throwable decompiledCaughtException = null;
          Exception var4 = null;
          NetworkArchiveRequest var4_ref = null;
          int var4_int = 0;
          RuntimeException var4_ref2 = null;
          IOException var5 = null;
          Exception var6 = null;
          int var7 = 0;
          NetworkArchiveRequest var4_refLifetime1;
          var7 = stellarshard.field_B;
          try {
            if (this.field_s != null) {
              try {
                this.field_s.close(true);
              } catch (java.lang.Exception decompiledCaughtParameter0) {
                decompiledCaughtException = decompiledCaughtParameter0;
                var4 = (Exception) (Object) decompiledCaughtException;
              }
              this.field_s = null;
            }
            this.field_s = (BufferedSocket) (param1);
            this.sendProtocolSetup((byte) -84);
            this.sendConnectionState(24215, param0);
            this.field_r = null;
            this.field_a.position = 0;
            while (true) {
              var4_ref = (NetworkArchiveRequest) (this.field_q.removeFirst((byte) 110));
              if (var4_ref != null) {
                this.field_o.addLast((byte) 124, var4_ref);
                continue;
              }
              break;
            }
            while (true) {
              var4_refLifetime1 = (NetworkArchiveRequest) (this.field_k.removeFirst((byte) 61));
              if (var4_refLifetime1 != null) {
                this.field_j.addLast((byte) 125, var4_refLifetime1);
                continue;
              }
              break;
            }
            var4_int = -48 % ((-59 - param2) / 61);
            if (this.field_p != 0) {
              try {
                this.field_c.position = 0;
                this.field_c.writeByte(false, 4);
                this.field_c.writeByte(false, (int) this.field_p);
                this.field_c.writeInt(0, 0);
                this.field_s.enqueueWrite(this.field_c.payload, 0, 111, this.field_c.payload.length);
              } catch (java.io.IOException decompiledCaughtParameter1) {
                decompiledCaughtException = decompiledCaughtParameter1;
                var5 = (IOException) (Object) decompiledCaughtException;
                try {
                  this.field_s.close(true);
                } catch (java.lang.Exception decompiledCaughtParameter2) {
                  decompiledCaughtException = decompiledCaughtParameter2;
                  var6 = (Exception) (Object) decompiledCaughtException;
                }
                this.field_g = -2;
                this.field_s = null;
                this.field_i = this.field_i + 1;
              }
            }
            this.field_m = 0;
            this.field_l = ClientClock.correctedCurrentTimeMillis((byte) -98);
            return;
          } catch (java.lang.RuntimeException decompiledCaughtParameter3) {
            decompiledCaughtException = decompiledCaughtParameter3;
            var4_ref2 = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_24_0 = var4_ref2;
            stackIn_24_1 = new StringBuilder().append("wj.C(").append(param0).append(',');
            if (param1 == null) {
              stackIn_25_2 = "null";
            } else {
              stackIn_25_2 = "{...}";
            }
            throw SavedRasterState.wrapClientException((Throwable) ((Object) stackIn_24_0), ((StringBuilder) (Object) stackIn_24_1).append(stackIn_25_2).append(',').append(param2).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final void resetAfterValidationFailure(int param0) {
        try {
          this.field_s.close(true);
        } catch (Exception exception) {
        }
        this.field_g = -1;
        this.field_s = null;
        if (param0 > -101) {
          return;
        }
        this.field_i = this.field_i + 1;
        this.field_p = (byte)(int)(1.0 + Math.random() * 255.0);
    }

    final static void drawMembershipBenefitsScreen(byte param0) {
        int var1_int = 0;
        int var2 = 0;
        Sprite var2_ref_pb = null;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        String var5_ref_String = null;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9_int = 0;
        Sprite var9 = null;
        int var10 = 0;
        Sprite var11 = null;
        Sprite var12 = null;
        String var14 = null;
        Sprite var16 = null;
        int[] var27 = null;
        int[] var28 = null;
        int[] var29 = null;
        int[] var30 = null;
        int stackIn_48_0 = 0;
        int stackIn_48_1 = 0;
        int stackIn_48_2 = 0;
        int stackIn_49_3 = 0;
        boolean stackIn_54_0 = false;
        boolean stackIn_63_0 = false;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        int var2Lifetime1;
        int var2Lifetime2;
        int var2Lifetime3;
        int var2Lifetime4;
        int var3Lifetime1;
        int var3Lifetime2;
        int var3Lifetime3;
        int var3Lifetime4;
        int var3Lifetime5;
        int var5Lifetime1;
        int var6Lifetime1;
        int var6Lifetime2;
        int var7Lifetime1;
        int var7Lifetime2;
        int var8Lifetime1;
        int var9_intLifetime1;
        int var9_intLifetime2;
        int var9_intLifetime3;
        var10 = stellarshard.field_B;
        try {
          if (Base37LoginCredentials.field_g != null &&
            Base37LoginCredentials.field_g.ensureIndexLoaded((byte) -36) &&
            Base37LoginCredentials.field_g.tryLoadGroupByName("benefits", (byte) -109) &&
            DialogMessagePane.field_E != null &&
            DialogMessagePane.field_E.ensureIndexLoaded((byte) -36) &&
            DialogMessagePane.field_E.tryLoadGroupByName("benefits", (byte) -109)) {
            MembershipOfferUi.field_c = MenuSelectionState.loadNamedRgbSprite(Base37LoginCredentials.field_g, "headline", "benefits", (byte) 81);
            ValidatedTextField.field_T = MenuSelectionState.loadNamedRgbSprite(Base37LoginCredentials.field_g, "blurbpane", "benefits", (byte) 78);
            MouseWheelInput.field_a = MenuSelectionState.loadNamedRgbSprite(Base37LoginCredentials.field_g, "button", "benefits", (byte) 78);
            HuffmanTextDecoder.field_a = MenuSelectionState.loadNamedRgbSprite(Base37LoginCredentials.field_g, "signup_text", "benefits", (byte) 57);
            IsaacRandom.field_e = MenuSelectionState.loadNamedRgbSprite(Base37LoginCredentials.field_g, "menu_text", "benefits", (byte) 42);
            ModalDialog.field_F = MenuSelectionState.loadNamedRgbSprite(Base37LoginCredentials.field_g, "button_frame", "benefits", (byte) 59);
            MatchingFieldValidator.field_l = MenuSelectionState.loadNamedRgbSprite(Base37LoginCredentials.field_g, "arrow", "benefits", (byte) 118);
            IndexedSpriteState.field_h = (BitmapFont) ((Object) EditableTextField.loadNamedCoverageBitmapFont("benefits", "large_font", Base37LoginCredentials.field_g, -109, DialogMessagePane.field_E));
            ArchiveLoadingProgress.field_f = (BitmapFont) ((Object) EditableTextField.loadNamedCoverageBitmapFont("benefits", "small_font", Base37LoginCredentials.field_g, -116, DialogMessagePane.field_E));
            var27 = SoftwareRasterizer.field_a;
            var2 = SoftwareRasterizer.field_i;
            var3 = SoftwareRasterizer.field_b;
            SoftwareRasterizer.saveClip(SessionInputState.field_i);
            var11 = new Sprite(MatchingFieldValidator.field_l.field_v + 4, MatchingFieldValidator.field_l.field_y + 4);
            var11.bindAsRenderTarget();
            MatchingFieldValidator.field_l.drawGrayModulated(2, 2, ArchiveRequest.field_x);
            IntrusiveDeque.expandSpriteOutline(var11, 1, 0, var11.field_y, 2, 0, var11.field_v, true);
            MatchingFieldValidator.field_l = var11;
            AccountNameValidationResult.field_b = MatchingFieldValidator.field_l.copyMirroredHorizontally();
            var12 = new Sprite(195, 221);
            var6 = var12.field_v / 2;
            var12.bindAsRenderTarget();
            IndexedSpriteState.field_h.drawCentred(LoginCredentialsFactory.substituteIndexedPlaceholders(NetworkArchiveRequest.field_E, 0, new String[]{ChatHistory.field_d}), var6, 40, 16777215, -1);
            ArchiveLoadingProgress.field_f.drawCentred(LoginCredentialsFactory.substituteIndexedPlaceholders(MenuAndResultText.field_c, 0, new String[]{ChatHistory.field_d}), var6, 60, 16777215, -1);
            IndexedSpriteState.field_h.drawCentred(LoginCredentialsFactory.substituteIndexedPlaceholders(ChatHistory.field_a, 0, new String[]{TextFieldRenderer.field_r}), var6, 110, 16777215, -1);
            ArchiveLoadingProgress.field_f.drawCentred(LoginCredentialsFactory.substituteIndexedPlaceholders(NetworkGameClient.field_t, 0, new String[]{TextFieldRenderer.field_r}), var6, 130, 16777215, -1);
            IndexedSpriteState.field_h.drawCentred(FlightControlTextAndShipSprites.field_b, var6, 180, 16777215, -1);
            ArchiveLoadingProgress.field_f.drawCentred(SocketConnector.field_d, var6, 200, 16777215, -1);
            IntrusiveDeque.expandSpriteOutline(var12, 1, 0, var12.field_y, 3, 0, var12.field_v, true);
            ValidatedTextField.field_T.bindAsRenderTarget();
            var12.draw(-ValidatedTextField.field_T.field_t + 18, 241 - ValidatedTextField.field_T.field_s);
            for (var7 = 0; SessionInputState.field_d.length > var7; var7++) {
              DraggableWidgetContainer.field_C[var7].bindAsRenderTarget();
              ArchiveLoadingProgress.field_f.drawParagraph(SessionInputState.field_d[var7], 3, 3, -6 + DraggableWidgetContainer.field_C[var7].field_v, DraggableWidgetContainer.field_C[var7].field_y - 6, ArchiveRequest.field_x, -1, 1, 1, ArchiveLoadingProgress.field_f.field_N + ArchiveLoadingProgress.field_f.field_r);
              IntrusiveDeque.expandSpriteOutline(DraggableWidgetContainer.field_C[var7], 1, 0, DraggableWidgetContainer.field_C[var7].field_y, 3, 0, DraggableWidgetContainer.field_C[var7].field_v, true);
            }
            SessionInputState.field_d = null;
            MembershipPreviewState.field_b = HuffmanTextDecoder.field_a.copy();
            MembershipPreviewState.field_b.bindAsRenderTarget();
            GameSocketState.tintGreenRasterPixels(117, 0, 64, SoftwareRasterizer.field_i, SoftwareRasterizer.field_b * 2 / 3, 0);
            SoftwareRasterizer.setRasterBuffer(var27, var2, var3);
            SoftwareRasterizer.restoreClip(SessionInputState.field_i);
            CachedArchiveSource.field_y = 231 + (MouseWheelInput.field_a.field_v - ModalDialog.field_F.field_v) / 2;
            FlightControlTextAndShipSprites.field_a = (MouseWheelInput.field_a.field_v - ModalDialog.field_F.field_v) / 2 + 434;
            PendingProgressQuery.field_l = (MouseWheelInput.field_a.field_y - ModalDialog.field_F.field_y) / 2 + 390;
            Base37LoginCredentials.field_g = null;
            RasterBuffer.field_a = 390 + (-ModalDialog.field_F.field_y + MouseWheelInput.field_a.field_y) / 2;
          }
          if (MembershipOfferBackdrop.field_a == null) {
            return;
          }
          if (null != IntrusiveDequeCursor.field_f &&
            null != IndexedSpriteState.field_h) {
            var28 = SoftwareRasterizer.field_a;
            var2Lifetime1 = SoftwareRasterizer.field_i;
            var3Lifetime1 = SoftwareRasterizer.field_b;
            SoftwareRasterizer.saveClip(SessionInputState.field_i);
            var14 = LoginCredentialsFactory.substituteIndexedPlaceholders(AchievementRecorder.field_b, 0, new String[]{IterableNodeHashTable.field_a[DebouncedFieldValidator.field_a]});
            var5 = IndexedSpriteState.field_h.maxLineWidth(var14, ArchiveSourceManager.field_i);
            var6Lifetime1 = IndexedSpriteState.field_h.textHeight(var14, ArchiveSourceManager.field_i, IndexedSpriteState.field_h.field_N + IndexedSpriteState.field_h.field_r);
            var7Lifetime1 = (ArchiveSourceManager.field_i - var5) / 2 + AgeValidator.field_o;
            var8 = (ByteStorage.field_a - var6Lifetime1) / 2 + RasterBuffer.field_d;
            var7Lifetime1 -= 3;
            var5 += 6;
            var6Lifetime1 += 6;
            var8 -= 3;
            if (var7Lifetime1 < 0) {
              var9_int = -var7Lifetime1;
              var7Lifetime1 = var7Lifetime1 + var9_int;
              IntrusiveDequeCursor.field_f.field_w = IntrusiveDequeCursor.field_f.field_w + 2 * var9_int;
              SessionInputState.field_g = SessionInputState.field_g - var9_int;
              var5 = var5 + var9_int * 2;
              IntrusiveDequeCursor.field_f.field_t = IntrusiveDequeCursor.field_f.field_t + var9_int;
              AgeValidator.field_o = AgeValidator.field_o + var9_int;
            }
            if (var5 + var7Lifetime1 > IntrusiveDequeCursor.field_f.field_w) {
              var9_intLifetime1 = var5 + var7Lifetime1 - IntrusiveDequeCursor.field_f.field_w;
              IntrusiveDequeCursor.field_f.field_w = IntrusiveDequeCursor.field_f.field_w + var9_intLifetime1 * 2;
              var5 = var5 + 2 * var9_intLifetime1;
              SessionInputState.field_g = SessionInputState.field_g - var9_intLifetime1;
              AgeValidator.field_o = AgeValidator.field_o + var9_intLifetime1;
              var7Lifetime1 = var7Lifetime1 + var9_intLifetime1;
              IntrusiveDequeCursor.field_f.field_t = IntrusiveDequeCursor.field_f.field_t + var9_intLifetime1;
            }
            if (var8 < 0) {
              var9_intLifetime2 = -var8;
              RasterBuffer.field_d = RasterBuffer.field_d + var9_intLifetime2;
              var8 = var8 + var9_intLifetime2;
              IntrusiveDequeCursor.field_f.field_x = IntrusiveDequeCursor.field_f.field_x + 2 * var9_intLifetime2;
              var6Lifetime1 = var6Lifetime1 + 2 * var9_intLifetime2;
              ClientShutdown.field_a = ClientShutdown.field_a - var9_intLifetime2;
              IntrusiveDequeCursor.field_f.field_s = IntrusiveDequeCursor.field_f.field_s + var9_intLifetime2;
            }
            if (IntrusiveDequeCursor.field_f.field_x < var6Lifetime1 + var8) {
              var9_intLifetime3 = -IntrusiveDequeCursor.field_f.field_x + var8 + var6Lifetime1;
              IntrusiveDequeCursor.field_f.field_s = IntrusiveDequeCursor.field_f.field_s + var9_intLifetime3;
              IntrusiveDequeCursor.field_f.field_x = IntrusiveDequeCursor.field_f.field_x + var9_intLifetime3 * 2;
              var6Lifetime1 = var6Lifetime1 + 2 * var9_intLifetime3;
              var8 = var8 + var9_intLifetime3;
              ClientShutdown.field_a = ClientShutdown.field_a - var9_intLifetime3;
              RasterBuffer.field_d = RasterBuffer.field_d + var9_intLifetime3;
            }
            IntrusiveDequeCursor.field_f.normalizeCanvas();
            var9 = new Sprite(IntrusiveDequeCursor.field_f.field_w, IntrusiveDequeCursor.field_f.field_x);
            var9.bindAsRenderTarget();
            IndexedSpriteState.field_h.drawParagraph(var14, AgeValidator.field_o, RasterBuffer.field_d, ArchiveSourceManager.field_i, ByteStorage.field_a, 16777215, -1, 1, 1, IndexedSpriteState.field_h.field_N + IndexedSpriteState.field_h.field_r);
            IntrusiveDeque.expandSpriteOutline(var9, 1, 0, var9.field_x, 3, 0, var9.field_w, true);
            IntrusiveDequeCursor.field_f.bindAsRenderTarget();
            var9.draw(0, 0);
            MembershipPriceOverlay.field_a = new Sprite(640, 480);
            MembershipPriceOverlay.field_a.bindAsRenderTarget();
            IntrusiveDequeCursor.field_f.drawRotated(SessionInputState.field_g + (IntrusiveDequeCursor.field_f.field_w >> 1), (IntrusiveDequeCursor.field_f.field_x >> 1) + ClientShutdown.field_a, KeyboardMappingSupport.field_d, 4096);
            IntrusiveDequeCursor.field_f = null;
            MembershipPriceOverlay.field_a.trimTransparentBorders();
            SoftwareRasterizer.setRasterBuffer(var28, var2Lifetime1, var3Lifetime1);
            SoftwareRasterizer.restoreClip(SessionInputState.field_i);
          }
          if (MouseHandler.field_f != null &&
            null != ArchiveLoadingProgress.field_f) {
            var29 = SoftwareRasterizer.field_a;
            var2Lifetime2 = SoftwareRasterizer.field_i;
            var3Lifetime2 = SoftwareRasterizer.field_b;
            SoftwareRasterizer.saveClip(SessionInputState.field_i);
            var16 = new Sprite(412, 43);
            var5_ref_String = LoginCredentialsFactory.substituteIndexedPlaceholders(ClientException.field_b, 0, new String[]{MouseHandler.field_f});
            MouseHandler.field_f = null;
            var16.bindAsRenderTarget();
            ArchiveLoadingProgress.field_f.drawParagraph(var5_ref_String, 3, 3, -6 + var16.field_v, var16.field_y - 6, 16777215, -1, 0, 1, ArchiveLoadingProgress.field_f.field_r + ArchiveLoadingProgress.field_f.field_N);
            IntrusiveDeque.expandSpriteOutline(var16, 1, 0, var16.field_y, 3, 0, var16.field_v, true);
            MembershipOfferBackdrop.field_a.bindAsRenderTarget();
            var16.draw(199 - MembershipOfferBackdrop.field_a.field_t, 83 - MembershipOfferBackdrop.field_a.field_s);
            SoftwareRasterizer.setRasterBuffer(var29, var2Lifetime2, var3Lifetime2);
            SoftwareRasterizer.restoreClip(SessionInputState.field_i);
          }
          if (null != HighscoreResponseHandler.field_f &&
            null != ArchiveLoadingProgress.field_f) {
            var30 = SoftwareRasterizer.field_a;
            var2Lifetime3 = SoftwareRasterizer.field_i;
            var3Lifetime3 = SoftwareRasterizer.field_b;
            SoftwareRasterizer.saveClip(SessionInputState.field_i);
            var4 = 6 + ArchiveLoadingProgress.field_f.maxLineWidth(QuickChatParameterType.field_a, 640);
            var5Lifetime1 = 20 + HighscoreResponseHandler.field_f.field_w + var4;
            var6Lifetime2 = 427 - var5Lifetime1 / 2;
            var7Lifetime2 = 20 + (var6Lifetime2 + HighscoreResponseHandler.field_f.field_w);
            MembershipOfferBackdrop.field_a.bindAsRenderTarget();
            ArchiveLoadingProgress.field_f.drawString(QuickChatParameterType.field_a, var7Lifetime2 - MembershipOfferBackdrop.field_a.field_t, ArchiveLoadingProgress.field_f.field_r - MembershipOfferBackdrop.field_a.field_s + (155 + ArchiveLoadingProgress.field_f.field_N), 16777215, -1);
            IntrusiveDeque.expandSpriteOutline(MembershipOfferBackdrop.field_a, 1, -4 + (var7Lifetime2 - MembershipOfferBackdrop.field_a.field_t), 50, 3, 155 - MembershipOfferBackdrop.field_a.field_s, var4, true);
            var8Lifetime1 = -MembershipOfferBackdrop.field_a.field_s + (155 - (-ArchiveLoadingProgress.field_f.field_r - ArchiveLoadingProgress.field_f.field_N + (-3 + HighscoreResponseHandler.field_f.field_x)) / 2);
            HighscoreResponseHandler.field_f.draw(-MembershipOfferBackdrop.field_a.field_t + var6Lifetime2, var8Lifetime1);
            SoftwareRasterizer.setRasterBuffer(var30, var2Lifetime3, var3Lifetime3);
            SoftwareRasterizer.restoreClip(SessionInputState.field_i);
            HighscoreResponseHandler.field_f = null;
          }
          SoftwareRasterizer.saveClip(SessionInputState.field_i);
          SoftwareRasterizer.fillRoundedRectangleAlpha(16, 16, 608, 112, 15, ArchiveRequest.field_t, ViewportSizingController.field_a);
          SoftwareRasterizer.fillRoundedRectangleAlpha(231, 144, 393, 232, 15, ArchiveRequest.field_t, ViewportSizingController.field_a);
          if (null != MembershipOfferUi.field_c) {
            MembershipOfferUi.field_c.draw(0, 0);
          }
          if (null != ValidatedTextField.field_T) {
            ValidatedTextField.field_T.draw(0, 0);
          }
          MembershipOfferBackdrop.field_a.draw(0, 0);
          var1_int = -52 % ((2 - param0) / 55);
          if (MembershipPriceOverlay.field_a != null) {
            MembershipPriceOverlay.field_a.draw(0, 0);
          }
          if (null != MouseWheelInput.field_a &&
            null != ModalDialog.field_F) {
            MouseWheelInput.field_a.draw(231, 390);
            var2_ref_pb = HuffmanTextDecoder.field_a;
            if (ValidationStatusWidget.field_L.field_f == 0) {
              var2_ref_pb = MembershipPreviewState.field_b;
            }
            var2_ref_pb.draw(0, 0);
            stackIn_48_0 = 40;
            stackIn_48_1 = 40;
            stackIn_48_2 = ObjectCacheEntry.field_v;
            if (ValidationStatusWidget.field_L.field_f == 0) {
              stackIn_49_3 = 4;
            } else {
              stackIn_49_3 = 3;
            }
            var3Lifetime4 = stackIn_48_0 + (stackIn_48_1 * ClientClock.lookupFixedPointSine(stackIn_48_2 << stackIn_49_3, 64763) >> 16);
            if (var3Lifetime4 > 0) {
              MouseWheelInput.field_a.drawAdditive(230, 389, var3Lifetime4);
              MouseWheelInput.field_a.drawAdditive(232, 389, var3Lifetime4);
              MouseWheelInput.field_a.drawAdditive(232, 391, var3Lifetime4);
              MouseWheelInput.field_a.drawAdditive(230, 391, var3Lifetime4);
              var2_ref_pb.drawAdditive(1, 1, var3Lifetime4);
              var2_ref_pb.drawAdditive(-1, 1, var3Lifetime4);
              var2_ref_pb.drawAdditive(1, -1, var3Lifetime4);
              var2_ref_pb.drawAdditive(-1, -1, var3Lifetime4);
            }
            stackIn_54_0 = (ValidationStatusWidget.field_L.field_f == 0);
            MembershipOfferUi.drawMembershipTabWithHighlight(stackIn_54_0, CachedArchiveSource.field_y, RasterBuffer.field_a, -127);
          }
          if (null != MouseWheelInput.field_a &&
            null != ModalDialog.field_F) {
            MouseWheelInput.field_a.draw(434, 390);
            IsaacRandom.field_e.draw(0, 0);
            if (1 == ValidationStatusWidget.field_L.field_f) {
              GameSocketState.tintGreenRasterPixels(116, 436, 64, MouseWheelInput.field_a.field_v - 4, 7 * MouseWheelInput.field_a.field_y / 12, 392);
            }
            stackIn_63_0 = (1 == ValidationStatusWidget.field_L.field_f);
            MembershipOfferUi.drawMembershipTabWithHighlight(stackIn_63_0, FlightControlTextAndShipSprites.field_a, PendingProgressQuery.field_l, -108);
          }
          if (null != MatchingFieldValidator.field_l) {
            var2Lifetime4 = 357 - MatchingFieldValidator.field_l.field_x / 2;
            MatchingFieldValidator.field_l.draw(-MatchingFieldValidator.field_l.field_w + 269, var2Lifetime4);
            AccountNameValidationResult.field_b.draw(586, var2Lifetime4);
            if (var2Lifetime4 < KeyHandler.field_a &&
              KeyHandler.field_a < MatchingFieldValidator.field_l.field_y + var2Lifetime4) {
              var3Lifetime5 = 40 + (ClientClock.lookupFixedPointSine(ObjectCacheEntry.field_v << 4, 64763) * 40 >> 16);
              if (var3Lifetime5 <= 0) {
                MembershipScreenshotPreview.drawMembershipScreenshotPreview(36);
                DraggableWidgetContainer.field_C[VertexNormal.field_c].draw(269, 340);
                return;
              }
              if (-MatchingFieldValidator.field_l.field_v + 269 < StartupUiState.field_e &&
                StartupUiState.field_e < 269) {
                MatchingFieldValidator.field_l.drawAdditive(-MatchingFieldValidator.field_l.field_w + 268, -1 + var2Lifetime4, var3Lifetime5);
                MatchingFieldValidator.field_l.drawAdditive(1 + (-MatchingFieldValidator.field_l.field_w + 269), -1 + var2Lifetime4, var3Lifetime5);
                MatchingFieldValidator.field_l.drawAdditive(-1 + (-MatchingFieldValidator.field_l.field_w + 269), 1 + var2Lifetime4, var3Lifetime5);
                MatchingFieldValidator.field_l.drawAdditive(-MatchingFieldValidator.field_l.field_w + 269 + 1, 1 + var2Lifetime4, var3Lifetime5);
              } else {
                if (StartupUiState.field_e > 586 &&
                  586 + MatchingFieldValidator.field_l.field_v > StartupUiState.field_e) {
                  AccountNameValidationResult.field_b.drawAdditive(585, -1 + var2Lifetime4, var3Lifetime5);
                  AccountNameValidationResult.field_b.drawAdditive(587, -1 + var2Lifetime4, var3Lifetime5);
                  AccountNameValidationResult.field_b.drawAdditive(585, 1 + var2Lifetime4, var3Lifetime5);
                  AccountNameValidationResult.field_b.drawAdditive(587, 1 + var2Lifetime4, var3Lifetime5);
                }
              }
            }
          }
          MembershipScreenshotPreview.drawMembershipScreenshotPreview(36);
          DraggableWidgetContainer.field_C[VertexNormal.field_c].draw(269, 340);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw SavedRasterState.wrapClientException((Throwable) ((Object) var1), "wj.H(" + param0 + ')');
        }
    }

    final static Boolean takeNameValidationResponse(int param0) {
        Boolean var1 = SliderWidget.field_M;
        SliderWidget.field_M = null;
        if (param0 >= -111) {
          SocketArchiveNetworkClient.takeNameValidationResponse(115);
        }
        return var1;
    }

    final void close(byte param0) {
        if (param0 <= 82) {
          SocketArchiveNetworkClient.clearStaticReferences((byte) -54);
        }
        if (this.field_s != null) {
          this.field_s.close(true);
        }
    }

    static {
        field_t = new String[255];
    }
}
