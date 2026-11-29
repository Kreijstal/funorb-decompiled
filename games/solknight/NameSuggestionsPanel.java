/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class NameSuggestionsPanel extends WidgetContainer implements WidgetActivationListener {
    static String[] field_M;
    private NameSuggestionListener field_K;
    static String field_E;
    static Sprite[] field_F;
    private InteractiveWidget[] field_J;
    static MidiPcmStream field_I;
    static int field_L;
    static int field_N;
    static BitmapFont field_G;
    static int field_H;
    private String[] field_D;

    final static int handleArchiveConnectionError(int param0, byte param1) {
        int var3 = SolKnight.field_L ? 1 : 0;
        AccountFeedbackAndFrameHistory.field_a = null;
        SocketConnector.field_f = 0;
        if (param1 != -86) {
          field_L = -67;
        }
        SecondaryNodeDeque.field_b = null;
        int var2 = LocalizedGameTextLoader.field_a;
        LocalizedGameTextLoader.field_a = MenuTextAndArchiveResponseState.field_e;
        if (param0 == 51) {
          UsernameLoginCredentials.field_c.field_c = 2;
        } else {
          if (param0 != 50) {
            UsernameLoginCredentials.field_c.field_c = 1;
          } else {
            UsernameLoginCredentials.field_c.field_c = 5;
          }
        }
        MenuTextAndArchiveResponseState.field_e = var2;
        UsernameLoginCredentials.field_c.field_l = UsernameLoginCredentials.field_c.field_l + 1;
        if (2 <= UsernameLoginCredentials.field_c.field_l &&
          param0 == 51) {
          return 2;
        }
        if (UsernameLoginCredentials.field_c.field_l >= 2 &&
          param0 == 50) {
          return 5;
        }
        if (UsernameLoginCredentials.field_c.field_l >= 4) {
          return 1;
        }
        return -1;
    }

    final boolean handleKey(char param0, byte param1, int param2, UiWidget param3) {
        int var5_int = 0;
        RuntimeException var5 = null;
        boolean stackIn_5_0 = false;
        boolean stackIn_8_0 = false;
        RuntimeException stackIn_13_0 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (super.handleKey(param0, (byte) -77, param2, param3)) {
            return true;
          }
          var5_int = -102 / ((param1 - 31) / 56);
          if (98 == param2) {
            stackIn_5_0 = this.focusPreviousChild((byte) -112, param3);
            return stackIn_5_0;
          }
          if (99 != param2) {
            return false;
          }
          stackIn_8_0 = this.focusNextChild(108, param3);
          return stackIn_8_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_13_0 = var5;
          stackIn_13_1 = new StringBuilder().append("ua.C(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw MusicPatch.wrapClientException((Throwable) ((Object) stackIn_13_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(')').toString());
        }
    }

    public static void clearStaticReferences(byte param0) {
        field_I = null;
        int var1 = -23 % ((param0 - 11) / 52);
        field_F = null;
        field_M = null;
        field_E = null;
        field_G = null;
    }

    final static void retryLoginWithStoredCredentials(byte param0) {
        if (param0 > -92) {
          NameSuggestionsPanel.retryLoginWithStoredCredentials((byte) 57);
        }
        MenuAndCacheResources.startLoginWithCredentials(MouseWheelInput.field_e, false, SocketConnector.field_d, true);
        DisplayNameSelectionPanel.field_G = true;
    }

    final void drawWidget(int param0, int param1, int param2, int param3) {
        super.drawWidget(param0, param1, param2, param3);
        if (param1 != 0) {
          return;
        }
        BitmapFont var5 = field_G;
        if (this.field_D != null) {
          var5.drawParagraph(NameSuggestionAndLockedAchievementResources.field_d, param2 + this.field_m, this.field_j + param0, this.field_t, 20, 16777215, -1, 0, 0, var5.field_s + var5.field_F);
        }
    }

    final static void decodeIndexedSpriteSheet(int param0, byte[] param1) {
        byte dupTemp$1 = 0;
        byte dupTemp$0 = 0;
        int stackIn_29_0 = 0;
        int stackIn_30_1 = 0;
        int stackIn_44_0 = 0;
        int stackIn_45_1 = 0;
        RuntimeException stackIn_51_0 = null;
        StringBuilder stackIn_51_1 = null;
        String stackIn_52_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        byte[] var8 = null;
        byte[] var9 = null;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        int var14 = 0;
        int var15 = 0;
        PacketBuffer var16 = null;
        PacketBuffer var17 = null;
        byte[] var18 = null;
        byte[] var19 = null;
        byte[] var20 = null;
        byte[] var21 = null;
        int var4Lifetime1;
        int var4Lifetime2;
        int var4Lifetime3;
        int var4Lifetime4;
        int var4Lifetime5;
        var15 = SolKnight.field_L ? 1 : 0;
        try {
          var16 = new PacketBuffer(param1);
          var17 = var16;
          var17.position = -2 + param1.length;
          NameSuggestionAndLockedAchievementResources.field_c = var17.readUnsignedShort(39);
          AccountFeedbackAndFrameHistory.field_d = new int[NameSuggestionAndLockedAchievementResources.field_c];
          NameValidationAndGameOverResources.field_e = new boolean[NameSuggestionAndLockedAchievementResources.field_c];
          IndexedSpriteState.field_h = new int[NameSuggestionAndLockedAchievementResources.field_c];
          DisplayMode.field_b = new int[NameSuggestionAndLockedAchievementResources.field_c];
          NameSuggestionAndMenuLayoutState.field_l = new int[NameSuggestionAndLockedAchievementResources.field_c];
          ConnectionLostAndAchievementResources.field_c = new byte[NameSuggestionAndLockedAchievementResources.field_c][];
          InsetInputFieldRenderer.field_s = new byte[NameSuggestionAndLockedAchievementResources.field_c][];
          var17.position = -(NameSuggestionAndLockedAchievementResources.field_c * 8) + param1.length - 7;
          MouseInputHandler.field_a = var17.readUnsignedShort(param0 ^ -8);
          AccountMenuPainter.field_e = var17.readUnsignedShort(28);
          var3 = 1 + (255 & var17.readUnsignedByte(255));
          for (var4 = 0; NameSuggestionAndLockedAchievementResources.field_c > var4; var4++) {
            IndexedSpriteState.field_h[var4] = var16.readUnsignedShort(-116);
          }
          for (var4Lifetime1 = 0; var4Lifetime1 < NameSuggestionAndLockedAchievementResources.field_c; var4Lifetime1++) {
            AccountFeedbackAndFrameHistory.field_d[var4Lifetime1] = var17.readUnsignedShort(-110);
          }
          for (var4Lifetime2 = 0; var4Lifetime2 < NameSuggestionAndLockedAchievementResources.field_c; var4Lifetime2++) {
            NameSuggestionAndMenuLayoutState.field_l[var4Lifetime2] = var17.readUnsignedShort(11);
          }
          for (var4Lifetime3 = 0; NameSuggestionAndLockedAchievementResources.field_c > var4Lifetime3; var4Lifetime3++) {
            DisplayMode.field_b[var4Lifetime3] = var17.readUnsignedShort(param0 + 40);
          }
          var17.position = param1.length + (-7 - 8 * NameSuggestionAndLockedAchievementResources.field_c + 3 - 3 * var3);
          GuestPlayConfirmationForm.field_H = new int[var3];
          for (var4Lifetime4 = 1; var4Lifetime4 < var3; var4Lifetime4++) {
            GuestPlayConfirmationForm.field_H[var4Lifetime4] = var17.readUnsignedMedium(false);
            if (GuestPlayConfirmationForm.field_H[var4Lifetime4] == 0) {
              GuestPlayConfirmationForm.field_H[var4Lifetime4] = 1;
            }
          }
          var17.position = 0;
          for (var4Lifetime5 = param0; var4Lifetime5 < NameSuggestionAndLockedAchievementResources.field_c; var4Lifetime5++) {
            var5 = NameSuggestionAndMenuLayoutState.field_l[var4Lifetime5];
            var6 = DisplayMode.field_b[var4Lifetime5];
            var7 = var5 * var6;
            var20 = new byte[var7];
            var18 = var20;
            var8 = var18;
            ConnectionLostAndAchievementResources.field_c[var4Lifetime5] = var20;
            var21 = new byte[var7];
            var19 = var21;
            var9 = var19;
            InsetInputFieldRenderer.field_s[var4Lifetime5] = var21;
            var10 = 0;
            var11 = var17.readUnsignedByte(255);
            if (0 == (var11 & 1)) {
              for (var12 = 0; var12 < var7; var12++) {
                var8[var12] = var17.readByte((byte) -14);
              }
              if ((2 & var11) != 0) {
                for (var12 = 0; var7 > var12; var12++) {
                  dupTemp$1 = var17.readByte((byte) -14);
                  var9[var12] = dupTemp$1;
                  var13 = dupTemp$1;
                  stackIn_29_0 = var10;
                  if (var13 == -1) {
                    stackIn_30_1 = 0;
                  } else {
                    stackIn_30_1 = 1;
                  }
                  var10 = stackIn_29_0 | stackIn_30_1;
                }
              }
            } else {
              for (var12 = 0; var5 > var12; var12++) {
                for (var13 = 0; var6 > var13; var13++) {
                  var8[var12 + var13 * var5] = var17.readByte((byte) -14);
                }
              }
              if ((var11 & 2) != 0) {
                for (var12 = 0; var12 < var5; var12++) {
                  for (var13 = 0; var6 > var13; var13++) {
                    dupTemp$0 = var17.readByte((byte) -14);
                    var9[var12 + var13 * var5] = dupTemp$0;
                    var14 = dupTemp$0;
                    stackIn_44_0 = var10;
                    if (var14 == -1) {
                      stackIn_45_1 = 0;
                    } else {
                      stackIn_45_1 = 1;
                    }
                    var10 = stackIn_44_0 | stackIn_45_1;
                  }
                }
              }
            }
            NameValidationAndGameOverResources.field_e[var4Lifetime5] = var10 != 0;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_51_0 = var2;
          stackIn_51_1 = new StringBuilder().append("ua.J(").append(param0).append(',');
          if (param1 == null) {
            stackIn_52_2 = "null";
          } else {
            stackIn_52_2 = "{...}";
          }
          throw MusicPatch.wrapClientException((Throwable) ((Object) stackIn_51_0), ((StringBuilder) (Object) stackIn_51_1).append(stackIn_52_2).append(')').toString());
        }
    }

    final static CoverageBitmapFont createDecodedSpriteFont(boolean param0, byte[] param1) {
        CoverageBitmapFont var2 = null;
        RuntimeException var2_ref = null;
        CoverageBitmapFont stackIn_6_0 = null;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 == null) {
            return null;
          }
          if (!param0) {
            field_H = -117;
          }
          var2 = new CoverageBitmapFont(param1, IndexedSpriteState.field_h, AccountFeedbackAndFrameHistory.field_d, NameSuggestionAndMenuLayoutState.field_l, DisplayMode.field_b, GuestPlayConfirmationForm.field_H, ConnectionLostAndAchievementResources.field_c);
          FullscreenAndAccountMenuResources.clearSpriteDecodeBuffers((byte) -97);
          stackIn_6_0 = var2;
          return stackIn_6_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          stackIn_9_0 = var2_ref;
          stackIn_9_1 = new StringBuilder().append("ua.E(").append(param0).append(',');
          if (param1 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw MusicPatch.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(')').toString());
        }
    }

    public final void onWidgetActivated(int param0, int param1, int param2, InteractiveWidget param3, boolean param4) {
        int var6_int = 0;
        int var7 = 0;
        RuntimeException stackIn_13_0 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var6 = null;
        var7 = SolKnight.field_L ? 1 : 0;
        try {
          if (!param4) {
            return;
          }
          for (var6_int = 0; var6_int < this.field_D.length; var6_int++) {
            if (param3 == this.field_J[var6_int]) {
              this.field_K.onNameSuggestionSelected(param4, this.field_D[var6_int]);
            }
          }
          if (param3 == this.field_J[this.field_D.length]) {
            this.field_K.onNameSuggestionsRefreshRequested((byte) 22);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_13_0 = var6;
          stackIn_13_1 = new StringBuilder().append("ua.I(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw MusicPatch.wrapClientException((Throwable) ((Object) stackIn_13_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',').append(param4).append(')').toString());
        }
    }

    final static LoginIdentifier getCurrentLoginIdentifier(int param0) {
        if (param0 != 0) {
          field_F = (Sprite[]) null;
        }
        return new LoginIdentifier(RandomAccessCacheFile.getLoginIdentifierForCurrentFlow(-1), LevelResultsAndNameSuggestionResources.isValidationResponsePending(71));
    }

    NameSuggestionsPanel(NameSuggestionListener param0) {
        super(0, 0, 0, 0, (WidgetRenderer) null);
        try {
          this.field_K = param0;
        } catch (RuntimeException runtimeException) {
          throw MusicPatch.wrapClientException((Throwable) ((Object) runtimeException), "ua.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    final void setNameSuggestions(int param0, String[] param1) {
        int var4_int = 0;
        int var5 = 0;
        RuntimeException stackIn_18_0 = null;
        StringBuilder stackIn_18_1 = null;
        String stackIn_19_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var3_int = 0;
        RuntimeException var3 = null;
        MenuPainterAndFontLoadingState var4 = null;
        int var6 = 0;
        var6 = SolKnight.field_L ? 1 : 0;
        try {
          this.field_B.clear(true);
          if (param1 != null &&
            param1.length != 0) {
            var3_int = param1.length;
            this.field_D = new String[var3_int];
            for (var4_int = 0; var4_int < var3_int; var4_int++) {
              this.field_D[var4_int] = ButtonFrameRenderer.canonicalizeDisplayName(-31433, (CharSequence) ((Object) param1[var4_int])).replace(' ', ' ');
            }
            var4 = new MenuPainterAndFontLoadingState(field_G, 0, 1);
            this.field_J = new InteractiveWidget[var3_int + 1];
            if (param0 != 20870) {
              field_L = -28;
            }
            for (var5 = 0; var3_int > var5; var5++) {
              this.field_J[var5] = new InteractiveWidget(this.field_D[var5], (WidgetEventListener) (this));
              this.field_J[var5].field_w = (WidgetRenderer) ((Object) var4);
              this.field_J[var5].field_z = LevelResultsAndNameSuggestionResources.field_f;
              this.field_J[var5].setBounds(15, 80, 0, 0, 20 + 16 * var5);
              this.addChild(this.field_J[var5], 5411);
            }
            this.field_J[var3_int] = new InteractiveWidget(DialogLayoutAndTextState.field_d, (WidgetEventListener) (this));
            this.field_J[var3_int].field_w = (WidgetRenderer) ((Object) var4);
            this.field_J[var3_int].setBounds(15, 100, 0, 0, 20 + (1 + var3_int) * 16);
            this.addChild(this.field_J[var3_int], 5411);
            return;
          }
          this.field_D = null;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_18_0 = var3;
          stackIn_18_1 = new StringBuilder().append("ua.H(").append(param0).append(',');
          if (param1 == null) {
            stackIn_19_2 = "null";
          } else {
            stackIn_19_2 = "{...}";
          }
          throw MusicPatch.wrapClientException((Throwable) ((Object) stackIn_18_0), ((StringBuilder) (Object) stackIn_18_1).append(stackIn_19_2).append(')').toString());
        }
    }

    static {
        field_E = "Subscribing members have access to fullscreen mode.<br>TODO Game-specific benefits, screenshots, etc.";
        field_M = new String[]{null, "Or click", "Or click", "Or click", "Or click", "Or click", "Or click", "Or click"};
        field_L = 0;
    }
}
