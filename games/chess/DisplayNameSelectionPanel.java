/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class DisplayNameSelectionPanel extends DequeWidgetContainer implements NameSuggestionListener, WidgetActivationListener {
    static LobbyWidget field_M;
    static String field_R;
    private ValidatedTextField field_L;
    static int field_K;
    private InteractiveWidget field_N;
    NameSuggestionsPanel field_Q;
    static int field_O;
    private InteractiveWidget field_P;
    static SoundCache field_S;

    public final void onNameSuggestionsRefreshRequested(int param0) {
        if (param0 != 120) {
          field_R = (String) null;
        }
        ((AccountNameAvailabilityValidator) (this.field_L.getFieldValidator(-82))).invalidateCheckedName(-85);
    }

    private final boolean canSubmitDisplayName(int param0) {
        if (param0 != 0) {
          DisplayNameSelectionPanel.resetStaticState((byte) -98);
        }
        if (this.isFieldValid((byte) 84, (FieldValidatorProvider) (this.field_L))) {
          return true;
        }
        return false;
    }

    static int bitwiseOr(int param0, int param1) {
        return param0 | param1;
    }

    public static void resetStaticState(byte param0) {
        field_S = null;
        if (param0 >= -79) {
          field_K = 79;
        }
        field_M = null;
        field_R = null;
    }

    private final boolean isFieldValid(byte param0, FieldValidatorProvider param1) {
        FieldValidator var3 = null;
        RuntimeException var3_ref = null;
        FieldValidationResult var4 = null;
        boolean stackIn_8_0 = false;
        RuntimeException stackIn_11_0 = null;
        StringBuilder stackIn_11_1 = null;
        String stackIn_12_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var3 = param1.getFieldValidator(-81);
          if (var3 == null) {
            return true;
          }
          if (param0 <= 42) {
            field_O = 81;
          }
          var4 = var3.getValidationStatus(21314);
          stackIn_8_0 = (ProxyAuthenticationRequiredException.field_a == var4);
          return stackIn_8_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_11_0 = var3_ref;
          stackIn_11_1 = new StringBuilder().append("s.H(").append(param0).append(',');
          if (param1 == null) {
            stackIn_12_2 = "null";
          } else {
            stackIn_12_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_11_0), ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(')').toString());
        }
    }

    final boolean handleKey(char param0, int param1, int param2, UiWidget param3) {
        RuntimeException var5 = null;
        boolean stackIn_7_0 = false;
        boolean stackIn_11_0 = false;
        RuntimeException stackIn_14_0 = null;
        StringBuilder stackIn_14_1 = null;
        String stackIn_15_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (super.handleKey(param0, param1, param2, param3)) {
            return true;
          }
          if (param1 == 98) {
            stackIn_7_0 = this.focusPreviousChild(param3, param2 ^ -27965);
            return stackIn_7_0;
          }
          if (param1 != 99) {
            return false;
          }
          stackIn_11_0 = this.focusNextChild(param3, (byte) -73);
          return stackIn_11_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_14_0 = var5;
          stackIn_14_1 = new StringBuilder().append("s.KA(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_14_0), ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(')').toString());
        }
    }

    private final int addLabeledFieldWithValidationMessage(String param0, String param1, UiWidget param2, int param3, int param4, int param5, int param6) {
        RuntimeException var8 = null;
        ValidationStatusWidget var9 = null;
        LabeledWidgetContainer var10 = null;
        int stackIn_1_0 = 0;
        RuntimeException stackIn_4_0 = null;
        StringBuilder stackIn_4_1 = null;
        String stackIn_5_2 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var10 = new LabeledWidgetContainer(20, param3, 120 + param4, 25, param2, false, 120, param6, AccountUiAndPackedDataSupport.field_b, 16777215, param1);
          this.addChild(var10, 95);
          var9 = new ValidationStatusWidget(((FieldValidatorProvider) ((Object) param2)).getFieldValidator(param6 ^ -124), param0, 126, var10.field_C + param3, param4 + 25, param5);
          var9.field_p = (WidgetEventListener) (this);
          this.addChild(var9, 95);
          stackIn_1_0 = var9.field_C + var10.field_C;
          return stackIn_1_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var8 = decompiledCaughtException;
          stackIn_4_0 = var8;
          stackIn_4_1 = new StringBuilder().append("s.M(");
          if (param0 == null) {
            stackIn_5_2 = "null";
          } else {
            stackIn_5_2 = "{...}";
          }
          stackIn_7_1 = ((StringBuilder) (Object) stackIn_4_1).append(stackIn_5_2).append(',');
          if (param1 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          stackIn_10_1 = ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',');
          if (param2 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_4_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(',').append(param6).append(')').toString());
        }
    }

    final void updatePointer(int param0, int param1, UiWidget param2, int param3) {
        try {
          if (param1 > -6) {
            this.field_L = (ValidatedTextField) null;
          }
          super.updatePointer(param0, -14, param2, param3);
          this.field_N.field_H = this.canSubmitDisplayName(0);
        } catch (RuntimeException runtimeException) {
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) runtimeException), "s.G(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ',' + param3 + ')');
        }
    }

    final static void writeBirthDateSubmission(int param0, int param1, int param2, int param3) {
        ProxySocketConnector.field_h.position = 0;
        ProxySocketConnector.field_h.writeByte(12, (byte) 65);
        ProxySocketConnector.field_h.writeInt(EncodedNameLoginCredentials.field_d.nextInt(), (byte) -81);
        ProxySocketConnector.field_h.writeInt(EncodedNameLoginCredentials.field_d.nextInt(), (byte) -81);
        ProxySocketConnector.field_h.writeByte(param0, (byte) 71);
        ProxySocketConnector.field_h.writeByte(param1, (byte) -91);
        ProxySocketConnector.field_h.writeShort(param3, 115);
        ProxySocketConnector.field_h.applyRsa(SecondaryNodeHashTable.field_k, RichTextWidget.field_M, (byte) 86);
        EditableTextField.field_U.writeCipheredByte(18, -116);
        int fieldTemp$0 = EditableTextField.field_U.position + 1;
        EditableTextField.field_U.position = EditableTextField.field_U.position + 1;
        int var4 = fieldTemp$0;
        EditableTextField.field_U.writeBytes(ProxySocketConnector.field_h.data, (byte) -45, param2, ProxySocketConnector.field_h.position);
        EditableTextField.field_U.backpatchByteLength(EditableTextField.field_U.position - var4, -1);
    }

    public final void onWidgetActivated(InteractiveWidget param0, int param1, int param2, int param3, int param4) {
        boolean discarded$0 = false;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var6 = null;
        FieldValidatorProvider var7 = null;
        try {
          if (this.field_P == param0) {
            UiWidget.openLoginWithoutPrefilledName(115);
          } else {
            if (param0 == this.field_N) {
              this.submitDisplayName(param4 + 24099);
            }
          }
          if (param4 != -24221) {
            var7 = (FieldValidatorProvider) null;
            discarded$0 = this.isFieldValid((byte) -85, (FieldValidatorProvider) null);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_10_0 = var6;
          stackIn_10_1 = new StringBuilder().append("s.DA(");
          if (param0 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(')').toString());
        }
    }

    final static void updateLobbyPlayerRows(int param0, ScrollableLobbyPanel param1, boolean param2, int param3, int param4) {
        int var27_int = 0;
        ScrollableLobbyPanel stackIn_40_0 = null;
        boolean stackIn_41_1 = false;
        int stackIn_44_0 = 0;
        int stackIn_58_0 = 0;
        LobbyWidget stackIn_93_0 = null;
        int stackIn_93_1 = 0;
        int stackIn_93_2 = 0;
        int stackIn_94_3 = 0;
        RuntimeException stackIn_212_0 = null;
        StringBuilder stackIn_212_1 = null;
        String stackIn_213_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var5_int = 0;
        RuntimeException var5 = null;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10_int = 0;
        IntrusiveDeque var10 = null;
        int var11_int = 0;
        Object var11 = null;
        LobbyPlayerRow var12 = null;
        int var13 = 0;
        LobbyWidget var14 = null;
        LobbyWidget var15 = null;
        LobbyWidget var16 = null;
        LobbyWidget var17 = null;
        LobbyWidget var18 = null;
        int var19 = 0;
        String var20 = null;
        int var21 = 0;
        int var22 = 0;
        int var23_int = 0;
        String var23 = null;
        int var24_int = 0;
        Object var24 = null;
        int var25_int = 0;
        Object var25 = null;
        int var26 = 0;
        String var27 = null;
        int var28 = 0;
        int var29 = 0;
        Object var30 = null;
        String var30_ref = null;
        int var30_int = 0;
        int var31 = 0;
        String var32 = null;
        String var33 = null;
        String var34 = null;
        Object var30Lifetime1;
        String var30_refLifetime1;
        String var30_refLifetime2;
        int var9Lifetime1;
        int var11_intLifetime1;
        int var24_intLifetime1;
        int var26Lifetime1;
        int var30_intLifetime1;
        int var26Lifetime2;
        var31 = Chess.field_G;
        try {
          var5_int = 0;
          var6 = 0;
          var7 = 0;
          var8 = 0;
          if (null != LobbyScrollbar.field_Rb && (null != NameSuggestionsPanel.field_L ||
            ProgressReplyAndPointerSupport.field_k != null ||
            null != ClientLoadingAndRosterSupport.field_b ||
            null != BitPacketBuffer.field_r)) {
            for (var9 = 0; var9 < LobbySessionSupport.field_e; var9++) {
              var10_int = LobbyScrollbar.field_Rb.field_sc[var9] & 255;
              if (null != NameSuggestionsPanel.field_L &&
                NameSuggestionsPanel.field_L[var9] != null &&
                NameSuggestionsPanel.field_L[var9][var10_int]) {
                var5_int = 1;
              }
              if (ProgressReplyAndPointerSupport.field_k != null &&
                null != ProgressReplyAndPointerSupport.field_k[var9]) {
                var11_int = ProgressReplyAndPointerSupport.field_k[var9][var10_int];
                if (var11_int != 0 &&
                  !AlphaWidgetContainer.field_U) {
                  var5_int = 1;
                }
                if (var6 < var11_int) {
                  var6 = var11_int;
                }
              }
              if (BitPacketBuffer.field_r != null &&
                null != BitPacketBuffer.field_r[var9]) {
                var8 = var8 | BitPacketBuffer.field_r[var9][var10_int];
              }
              if (null != ClientLoadingAndRosterSupport.field_b &&
                ClientLoadingAndRosterSupport.field_b[var9] != null) {
                var11_intLifetime1 = ClientLoadingAndRosterSupport.field_b[var9][var10_int];
                if (var7 < var11_intLifetime1) {
                  var7 = var11_intLifetime1;
                }
                if (var11_intLifetime1 != 0 &&
                  !AlphaWidgetContainer.field_U) {
                  var5_int = 1;
                }
              }
            }
          }
          stackIn_40_0 = (ScrollableLobbyPanel) (param1);
          stackIn_41_1 = (ClientClockAndDisplaySupport.field_d == param1);
          stackIn_44_0 = (!((ScrollableLobbyPanel) (Object) stackIn_40_0).updateScrollablePanel(stackIn_41_1, param2, 2, (4 * SoundCache.field_g + 8) * param4, (2 + SoundCache.field_g) * 2, 0)) ? 0 : 1;
          var9Lifetime1 = stackIn_44_0;
          var10 = param1.field_Kb.field_I;
          var11 = null;
          var12 = (LobbyPlayerRow) (var10.beginBackward(-18110));
          if (param0 != 21487) {
            field_M = (LobbyWidget) null;
          }
          while (var12 != null) {
            var13 = 0;
            if (var12.field_I == null) {
              var12.field_Ob = new LobbyWidget(0L, QuickChatParameterType.field_f);
              var12.addChildWidget((byte) 127, var12.field_Ob);
              var12.field_Kb = new LobbyWidget(0L, TypeZeroEncodedNameCredentials.field_v);
              if (AccountSessionState.field_c) {
                var12.addChildWidget((byte) 123, var12.field_Kb);
              }
              var12.field_Kb.field_fb = 2;
              var12.field_Xb = new LobbyWidget(0L, EditableTextField.field_P);
              var12.addChildWidget((byte) 123, var12.field_Xb);
              var12.hideDescendantAppearances(0);
              var12.field_Gb = new LobbyWidget(0L, BrowserLoginMethod.field_b);
              var12.addChildWidget((byte) 125, var12.field_Gb);
              var12.field_Ub = new LobbyWidget(0L, AccountSessionState.field_b);
              var13 = 1;
              var12.addChildWidget((byte) 124, var12.field_Ub);
            }
            var12.field_Ob.field_db = null;
            var14 = var12.field_Ob;
            var12.field_Ob.field_pb = 0;
            var14.field_M = 0;
            var12.field_Kb.field_db = null;
            var15 = var12.field_Kb;
            var12.field_Kb.field_pb = 0;
            var12.field_Gb.field_db = null;
            var15.field_M = 0;
            var12.field_Gb.field_pb = 0;
            var16 = var12.field_Gb;
            var12.field_Ub.field_db = null;
            var16.field_M = 0;
            var12.field_Ub.field_pb = 0;
            var17 = var12.field_Ub;
            var17.field_M = 0;
            var12.field_Xb.field_db = null;
            var12.field_Xb.field_pb = 0;
            var18 = var12.field_Xb;
            var18.field_M = 0;
            var12.field_M = param1.field_Kb.field_M;
            var19 = 0;
            var32 = var12.field_Lb;
            var20 = var32;
            var20 = var32;
            var21 = 72;
            if (param1 == LobbySelectionState.field_c) {
              var21 += 42;
            }
            var33 = BitmapFont.truncateWithEllipsis(var12.field_Ob.field_xb, var32, var21);
            var20 = var33;
            var20 = var33;
            var20 = var33;
            stackIn_58_0 = (var33.equals(var12.field_Lb)) ? 0 : 1;
            var22 = stackIn_58_0;
            if (var12.field_Vb < 4) {
              if (0 < var12.field_Vb) {
                var20 = "<img=" + (-1 + var12.field_Vb) + ">" + var33;
              }
            } else {
              var20 = "<img=" + (-4 + (var12.field_Vb + ChessMatchState.field_g)) + ">" + var33;
            }
            boolean decompiledFrameRemainder0 = true;
            var12.field_Ob.field_db = var20;
            if (!var12.isOutsidePlayerList(1)) {
              var23_int = 16764006;
              var24_int = 16777215;
              if (var5_int != 0 &&
                !var12.field_Hb ||
                (!(var6 <= var12.field_Pb) ||
                !(var7 <= var12.field_Jb) ||
                !(0 >= (~var12.field_Wb & var8)))) {
                var23_int = 8414771;
                var24_int = 8421504;
              }
              var12.field_Ob.field_T = var24_int;
              var12.field_Ob.field_P = var24_int;
              var12.field_Ob.field_O = var24_int;
              var12.field_Gb.field_ib = var23_int;
              var12.field_Kb.field_ib = var23_int;
              var12.field_Ob.field_ib = var23_int;
              var12.field_Kb.field_T = var24_int;
              var12.field_Kb.field_P = var24_int;
              var12.field_Kb.field_O = var24_int;
              var12.field_Gb.field_T = var24_int;
              var12.field_Gb.field_P = var24_int;
              var12.field_Gb.field_O = var24_int;
              if (RichTextWidget.field_S != param1) {
                if (var12.field_ac) {
                  var12.field_Ob.field_db = MatchingFieldValidator.substituteIndexedPlaceholders(RichTextWidget.field_U, new String[]{var20}, (byte) -68);
                  var12.field_Ub.field_db = LobbyActionPackets.field_b;
                } else {
                  if (!var12.field_Qb) {
                    var12.field_Gb.field_db = ScrollableLobbyPane.field_Eb;
                  } else {
                    var12.field_Ob.field_db = MatchingFieldValidator.substituteIndexedPlaceholders(ChessMatchStatsSubmission.field_x, new String[]{var20}, (byte) -110);
                    var12.field_Gb.field_db = TypeZeroEncodedNameCredentials.field_s;
                    var12.field_Ub.field_db = ChessScreenAndThemeSupport.field_e;
                  }
                }
              } else {
                if (!LobbyScrollbar.field_Rb.field_Vb) {
                  var12.field_Ub.field_db = StartupProgressSupport.field_c;
                }
              }
              var25_int = 0;
              if (LobbyScrollbar.field_Rb != null &&
                LobbyWidget.isLocalLobbyTableHost(-92) &&
                ~var12.field_Yb != ~NetworkGameClient.field_t) {
                if (null != var12.field_Gb.field_db) {
                  var26 = var12.field_Gb.measureUnconstrainedWidth((byte) 113) + 2 * BirthDateValidator.field_g;
                  var12.field_Gb.setWidgetBounds(var25_int, var26, param0 ^ -2147462161, SoundCache.field_g, var19);
                  var25_int = var25_int + var26;
                }
                if (var12.field_Ub.field_db != null) {
                  if (RichTextWidget.field_S == param1) {
                    var26Lifetime2 = 40;
                  } else {
                    var26Lifetime2 = var12.field_Ub.measureUnconstrainedWidth((byte) 39) + BirthDateValidator.field_g * 2;
                  }
                  var12.field_Ub.setWidgetBounds(var25_int, var26Lifetime2, -2147483648, SoundCache.field_g, var19);
                  var25_int = var25_int + var26Lifetime2;
                }
              }
              stackIn_93_0 = var12.field_Ob;
              stackIn_93_1 = var25_int;
              stackIn_93_2 = var12.field_M;
              if (!AccountSessionState.field_c) {
                stackIn_94_3 = 0;
              } else {
                stackIn_94_3 = 42;
              }
              ((LobbyWidget) (Object) stackIn_93_0).setWidgetBounds(stackIn_93_1, stackIn_93_2 - stackIn_94_3 - var25_int, -2147483648, SoundCache.field_g, var19);
              var12.field_Kb.field_db = Integer.toString(var12.field_Pb);
              var12.field_Kb.setWidgetBounds(-40 + var12.field_M, 40, -2147483648, SoundCache.field_g, var19);
              var19 = var19 + SoundCache.field_g;
              if (var12.field_Ob.field_F &&
                var22 != 0) {
                ReportPlayerPanel.field_Mb = var12.field_Lb;
                if (((PacketBuffer.field_m != null)) &&
                  ((null != PacketBuffer.field_m[var12.field_Vb]))) {
                  ReportPlayerPanel.field_Mb = ReportPlayerPanel.field_Mb + " - " + PacketBuffer.field_m[var12.field_Vb];
                }
                decompiledFrameRemainder0 = false;
              }
              else {
                if (var12.field_Ob.field_F &&
                  PacketBuffer.field_m != null &&
                  PacketBuffer.field_m[var12.field_Vb] != null) {
                  ReportPlayerPanel.field_Mb = PacketBuffer.field_m[var12.field_Vb];
                }
              }
            }
            var23 = MenuSelectionInput.formatLobbyEventMessage(var12.field_Mb, -26564, var20);
            if (var23 != null) {
              var24_intLifetime1 = var12.field_Xb.field_xb.lineCount(var23, var12.field_M - BirthDateValidator.field_g - BirthDateValidator.field_g);
              var12.field_Xb.field_eb = var12.field_Sb * 256 / ChessPieceAndFontSupport.field_g;
              var12.field_Xb.field_db = var23;
              var12.field_Xb.setWidgetBounds(BirthDateValidator.field_g, -(BirthDateValidator.field_g * 2) + var12.field_M, param0 + 2147462161, SoundCache.field_g * var24_intLifetime1, var19);
              var19 = var19 + SoundCache.field_g * var24_intLifetime1;
            }
            if (var9Lifetime1 == 0) {
              var12.field_N = var19 - var12.field_pb;
            }
            if (var13 != 0) {
              param1.field_Kb.positionWidgetBelow(true, (LobbyWidget) (var11), 2, var12);
            }
            if (var12.field_L != 0 &&
              !var12.isOutsidePlayerList(param0 ^ 21486)) {
              if (var12.field_Gb.field_L == 0) {
                if (0 == var12.field_Ub.field_L) {
                  CachedArchiveSource.openLobbyPlayerContextMenu(var12, StartupProgressSupport.field_f, 0, 0, TextHotspotBounds.field_m, param1, false);
                } else {
                  HighscoreQuery.writeRemovePlayerTableAction(param3, -109, var12.field_Yb);
                }
              } else {
                LobbyActionPackets.writeInviteOrAcceptPlayer(var12.field_Yb, 16581, param3);
              }
            }
            if (var12.field_Db) {
              if (var12.isOutsidePlayerList(param0 ^ 21486)) {
                var11 = var12;
                var12 = (LobbyPlayerRow) (var10.nextBackward((byte) -126));
                continue;
              }
              var24 = null;
              if (~var12.field_Yb != ~NetworkGameClient.field_t) {
                if (var5_int != 0 &&
                  !var12.field_Hb) {
                  var24 = MatchingFieldValidator.substituteIndexedPlaceholders(LobbySelectionState.field_b, new String[]{var20}, (byte) -78);
                  var30 = var24;
                  var25 = var30;
                  var24 = var25;
                  var30Lifetime1 = var24;
                  var25 = var30Lifetime1;
                } else {
                  if (var12.field_Jb < var7) {
                    var25_int = -var12.field_Jb + var7;
                    if (1 == var25_int) {
                      var24 = MatchingFieldValidator.substituteIndexedPlaceholders(LobbyTableRow.field_bc, new String[]{var20}, (byte) -93);
                    }
                    var24 = MatchingFieldValidator.substituteIndexedPlaceholders(LobbyTextIconWidget.field_Eb, new String[]{var20, Integer.toString(var25_int)}, (byte) -61);
                  } else {
                    if (var6 <= var12.field_Pb) {
                      if (0 != (var8 & ~var12.field_Wb)) {
                        var25_int = LobbyAndLogoSupport.highestOneBit(var8 & ~var12.field_Wb, (byte) -59);
                        var24 = MatchingFieldValidator.substituteIndexedPlaceholders(IntrusiveDeque.field_b, new String[]{var20}, (byte) -94);
                        if (var25_int > 0 &&
                          AccountAndClientServiceSupport.field_b != null &&
                          var25_int <= AccountAndClientServiceSupport.field_b.length &&
                          AccountAndClientServiceSupport.field_b[-1 + var25_int] != null) {
                          var24 = MatchingFieldValidator.substituteIndexedPlaceholders(AccountAndClientServiceSupport.field_b[var25_int - 1][2], new String[]{var20}, (byte) -71);
                        }
                      }
                    } else {
                      var24 = MatchingFieldValidator.substituteIndexedPlaceholders(NamedSpriteAndAccountUiSupport.field_h, new String[]{var20, Integer.toString(var6)}, (byte) -73);
                    }
                  }
                }
              } else {
                if (var5_int != 0 &&
                  !var12.field_Hb) {
                  var24 = DirectByteStorage.field_e;
                } else {
                  if (var12.field_Jb >= var7) {
                    if (var12.field_Pb < var6) {
                      var24 = MatchingFieldValidator.substituteIndexedPlaceholders(MenuSelectionInput.field_b, new String[]{null, Integer.toString(var6)}, (byte) -124);
                    } else {
                      if ((~var12.field_Wb & var8) != 0) {
                        var25_int = LobbyAndLogoSupport.highestOneBit(var8 & ~var12.field_Wb, (byte) -59);
                        var24 = SocketArchiveNetworkClient.field_x;
                        if (0 < var25_int &&
                          null != AccountAndClientServiceSupport.field_b &&
                          AccountAndClientServiceSupport.field_b.length >= var25_int &&
                          AccountAndClientServiceSupport.field_b[-1 + var25_int] != null) {
                          var24 = AccountAndClientServiceSupport.field_b[var25_int - 1][1];
                        }
                      }
                    }
                  } else {
                    var25_int = -var12.field_Jb + var7;
                    if (var25_int == 1) {
                      var24 = MusicPatchNode.field_l;
                    }
                    var24 = MatchingFieldValidator.substituteIndexedPlaceholders(ArchiveSourceManager.field_j, new String[]{null, Integer.toString(var25_int)}, (byte) -43);
                  }
                }
              }
              if (var24 != null) {
                var34 = "<col=A00000>" + (String) (var24);
                var30_ref = var34;
                var25 = var30_ref;
                var24 = var25;
                var30_refLifetime1 = var34;
                var25 = var30_refLifetime1;
                var25 = null;
                var26Lifetime1 = 0;
                for (var27_int = 0; LobbySessionSupport.field_e > var27_int; var27_int++) {
                  var28 = LobbyScrollbar.field_Rb.field_sc[var27_int] & 255;
                  var29 = 0;
                  if (null != NameSuggestionsPanel.field_L &&
                    null != NameSuggestionsPanel.field_L[var27_int] &&
                    NameSuggestionsPanel.field_L[var27_int][var28] &&
                    !var12.field_Hb) {
                    var29 = 1;
                  }
                  if (ProgressReplyAndPointerSupport.field_k != null &&
                    null != ProgressReplyAndPointerSupport.field_k[var27_int]) {
                    var30_int = ProgressReplyAndPointerSupport.field_k[var27_int][var28];
                    if (0 != var30_int &&
                      !AlphaWidgetContainer.field_U &&
                      !var12.field_Hb) {
                      var29 = 1;
                    }
                    if (var30_int > var12.field_Pb) {
                      var29 = 1;
                    }
                  }
                  if (null != ClientLoadingAndRosterSupport.field_b &&
                    ClientLoadingAndRosterSupport.field_b[var27_int] != null) {
                    var30_intLifetime1 = ClientLoadingAndRosterSupport.field_b[var27_int][var28];
                    if (var30_intLifetime1 != 0 &&
                      !AlphaWidgetContainer.field_U &&
                      !var12.field_Hb) {
                      var29 = 1;
                    }
                    if (var12.field_Jb < var30_intLifetime1) {
                      var29 = 1;
                    }
                  }
                  if (null != BitPacketBuffer.field_r &&
                    null != BitPacketBuffer.field_r[var27_int] &&
                    (BitPacketBuffer.field_r[var27_int][var28] & ~var12.field_Wb) != 0) {
                    var29 = 1;
                  }
                  if (var29 != 0) {
                    var30_refLifetime2 = "<col=A00000>" + MidiNoteMask.field_n[var27_int] + "</col>";
                    var25 = var30_refLifetime2;
                    var24 = var25;
                    var25 = var30_refLifetime2;
                    if (var25 == null) {
                      var25 = var30_refLifetime2;
                      var24 = var25;
                      var24 = var25;
                    } else {
                      var25 = (String) (var25) + ", " + var30_refLifetime2;
                      var26Lifetime1 = 1;
                    }
                  }
                }
                if (param1 == RichTextWidget.field_S &&
                  LobbyWidget.isLocalLobbyTableHost(-38)) {
                  if (var26Lifetime1 != 0) {
                    var24 = var34 + "<br>" + LobbyRosterAndInterfaceSupport.field_f + (String) (var25);
                  } else {
                    var24 = var34 + "<br>" + MatchingFieldValidator.substituteIndexedPlaceholders(AccountNameAvailabilityValidator.field_o, new String[]{(String) (var25)}, (byte) -107);
                  }
                } else {
                  if (var26Lifetime1 == 0) {
                    var24 = var34 + "<br>" + MatchingFieldValidator.substituteIndexedPlaceholders(FullscreenNoticeType.field_b, new String[]{(String) (var25)}, (byte) -83);
                  } else {
                    var24 = var34 + "<br>" + ViewportSizingController.field_l + (String) (var25);
                  }
                }
                if (RichTextWidget.field_S == param1 &&
                  !LobbyWidget.isLocalLobbyTableHost(-125)) {
                  var27 = LobbyScrollbar.field_Rb.field_Gb;
                  var24 = (String) (var24) + "<br>" + MatchingFieldValidator.substituteIndexedPlaceholders(ChessSceneryCatalog.field_b, new String[]{var27}, (byte) -53);
                }
                ReportPlayerPanel.field_Mb = (String) (var24);
              }
            }
            var11 = var12;
            var12 = (LobbyPlayerRow) (var10.nextBackward((byte) -126));
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_212_0 = var5;
          stackIn_212_1 = new StringBuilder().append("s.K(").append(param0).append(',');
          if (param1 == null) {
            stackIn_213_2 = "null";
          } else {
            stackIn_213_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_212_0), ((StringBuilder) (Object) stackIn_212_1).append(stackIn_213_2).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(')').toString());
        }
    }

    private final void submitDisplayName(int param0) {
        int var2 = 7 % ((param0 + 8) / 57);
        if (!this.canSubmitDisplayName(0)) {
          return;
        }
        AccountActionButtonRenderer.showNamedAccountProgressDialog(-122, this.field_L.field_v);
    }

    final static boolean isSupportedCp1252KeyCharacter(char param0, int param1) {
        int var3 = 0;
        char[] var2 = null;
        RuntimeException var2_ref = null;
        int var4 = 0;
        int var5 = 0;
        char[] var6 = null;
        RuntimeException decompiledCaughtException = null;
        var5 = Chess.field_G;
        try {
          if ((param1 >= param0 ||
            param0 >= 128) &&
            (param0 < 160 ||
            param0 > 255)) {
            if (param0 != 0) {
              var6 = ValidationStatusIcon.field_M;
              var2 = var6;
              for (var3 = 0; var6.length > var3; var3++) {
                var4 = var6[var3];
                if (param0 == var4) {
                  return true;
                }
              }
            }
            return false;
          }
          return true;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) var2_ref), "s.N(" + param0 + ',' + param1 + ')');
        }
    }

    public DisplayNameSelectionPanel() {
        super(0, 0, 496, 0, (WidgetRenderer) null);
        this.field_L = new ValidatedTextField("", (WidgetEventListener) null, 12);
        DefaultTextWidgetRenderer var1 = new DefaultTextWidgetRenderer(ChatAndFontSupport.field_a, 0, 0, 0, 0, 16777215, -1, 3, 0, AccountUiAndPackedDataSupport.field_b.field_C, -1, 2147483647, true);
        UiWidget var2 = new UiWidget(ChatContextAndLeaderboardSupport.field_c, var1, (WidgetEventListener) null);
        this.field_N = new InteractiveWidget(QuickChatParameterType.field_a, (WidgetEventListener) null);
        this.field_P = new InteractiveWidget(LobbyActionPackets.field_b, (WidgetEventListener) null);
        this.field_L.field_j = KeyboardInputHandler.field_a;
        this.field_L.setFieldValidator(-107, new AccountNameAvailabilityValidator(this.field_L));
        this.field_N.field_H = false;
        this.field_N.field_n = (WidgetRenderer) ((Object) new AccountActionButtonRenderer());
        this.field_P.field_n = (WidgetRenderer) ((Object) new WidgetTextLinkRenderer());
        this.field_L.field_n = (WidgetRenderer) ((Object) new TextFieldFrameRenderer(10000536));
        int var3 = 20;
        int var4 = 4;
        var2.setBounds(var3, 34, 50, 270, 20);
        int var5 = 200;
        var3 += 50;
        this.addChild(var2, 95);
        var3 = var3 + (this.addLabeledFieldWithDefaultValidationMessage(170, this.field_L, (byte) -98, var3, PlayerReportPacketSupport.field_d, GameConnectionStage.field_c) + 5);
        this.field_N.setBounds(var3, 34, 40, var5, 496 - var5 >> 1);
        this.field_P.setBounds(15 + var3, 34, 40, 60, 3 + var4);
        this.field_P.field_p = (WidgetEventListener) (this);
        this.field_N.field_p = (WidgetEventListener) (this);
        this.addChild(this.field_N, 95);
        this.addChild(this.field_P, 95);
        this.field_Q = new NameSuggestionsPanel((NameSuggestionListener) (this));
        this.field_Q.setBounds(20, 34, 150, -60 + (-this.field_L.field_y - this.field_L.field_u) + this.field_y, this.field_L.field_y + (this.field_L.field_u + 60));
        this.addChild(this.field_Q, 95);
        this.setBounds(0, 34, var3 + (55 + var4), 496, 0);
    }

    public final void onNameSuggestionSelected(String param0, byte param1) {
        ValidatedTextField var3 = null;
        String var4 = null;
        String var5 = null;
        RuntimeException stackIn_5_0 = null;
        StringBuilder stackIn_5_1 = null;
        String stackIn_6_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3_ref = null;
        try {
          var3 = this.field_L;
          var4 = param0;
          ((EditableTextField) ((Object) var3)).setText(0, false, var4);
          if (param1 > -119) {
            var5 = (String) null;
            this.onNameSuggestionSelected((String) null, (byte) 121);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_5_0 = var3_ref;
          stackIn_5_1 = new StringBuilder().append("s.A(");
          if (param0 == null) {
            stackIn_6_2 = "null";
          } else {
            stackIn_6_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_5_0), ((StringBuilder) (Object) stackIn_5_1).append(stackIn_6_2).append(',').append(param1).append(')').toString());
        }
    }

    private final int addLabeledFieldWithDefaultValidationMessage(int param0, UiWidget param1, byte param2, int param3, String param4, String param5) {
        RuntimeException var7 = null;
        int stackIn_3_0 = 0;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param2 != -98) {
            field_O = -62;
          }
          stackIn_3_0 = this.addLabeledFieldWithValidationMessage(param4, param5, param1, param3, param0, 35, 3);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7 = decompiledCaughtException;
          stackIn_6_0 = var7;
          stackIn_6_1 = new StringBuilder().append("s.L(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          stackIn_9_1 = ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          stackIn_12_1 = ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',');
          if (param5 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(')').toString());
        }
    }

    static {
        field_R = "Invalid Login or Password<br><br>For accounts created after the 24th of November 2010, please use your email address to log in.<br><br>Otherwise please log in with your username.";
    }
}
