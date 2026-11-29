/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class DropTargetWidgetContainer extends SingleChildWidgetContainer {
    static String[] field_K;
    static IndexedSprite field_L;
    static IndexedSprite[] field_I;
    static int field_J;
    static IndexedSprite[] field_H;

    final void pointerReleased(int param0, int param1, int param2, UiWidget param3, int param4, boolean param5) {
        DraggableWidgetContainer var7 = null;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var7_ref = null;
        try {
          super.pointerReleased(param0, param1, param2, param3, param4, param5);
          var7 = GuestSessionSupport.field_b;
          if (var7 != null &&
            this.containsPointer(param1, param0, false, param4, param2)) {
            if (this.field_u instanceof WidgetDropListener) {
              ((WidgetDropListener) (this.field_u)).widgetDropped((byte) 70, var7, this);
              GuestSessionSupport.field_b = null;
              return;
            }
            if (!(var7.field_u instanceof WidgetDropListener)) {
              return;
            }
            ((WidgetDropListener) (var7.field_u)).widgetDropped((byte) 70, var7, this);
            GuestSessionSupport.field_b = null;
            return;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7_ref = decompiledCaughtException;
          stackIn_10_0 = var7_ref;
          stackIn_10_1 = new StringBuilder().append("jk.D(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',').append(param4).append(',').append(param5).append(')').toString());
        }
    }

    final static Object storeBytes(boolean param0, byte[] param1, byte param2) {
        DirectByteStorage var3 = null;
        RuntimeException var3_ref = null;
        Object stackIn_4_0 = null;
        DirectByteStorage stackIn_7_0 = null;
        byte[] stackIn_10_0 = null;
        byte[] stackIn_12_0 = null;
        RuntimeException stackIn_15_0 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param2 > -120) {
            field_K = (String[]) null;
          }
          if (param1 == null) {
            stackIn_4_0 = null;
            return stackIn_4_0;
          }
          if (param1.length > 136) {
            var3 = new DirectByteStorage();
            ((ByteStorage) ((Object) var3)).setBytes(param1, (byte) -125);
            stackIn_7_0 = var3;
            return stackIn_7_0;
          }
          if (!param0) {
            stackIn_12_0 = (byte[]) (param1);
            return stackIn_12_0;
          }
          stackIn_10_0 = AccountCreationResultPanel.copyBytes((byte) 111, param1);
          return stackIn_10_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_15_0 = var3_ref;
          stackIn_15_1 = new StringBuilder().append("jk.A(").append(param0).append(',');
          if (param1 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) stackIn_15_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(',').append(param2).append(')').toString());
        }
    }

    public static void clearDeclaredStaticReferences(int param0) {
        field_H = null;
        field_K = null;
        field_I = null;
        field_L = null;
        if (param0 != 7624) {
          field_H = (IndexedSprite[]) null;
        }
    }

    final static void openAccountDialogWithSelectedText(int param0, String param1) {
        try {
          DropTargetWidgetContainer.setOptionalLoginText((byte) 71, param1);
          CheckboxWidget.showAccountDialog(LevelSession.field_Y, false, (byte) 92);
          if (param0 != 1) {
            DropTargetWidgetContainer.clearDeclaredStaticReferences(-66);
          }
        } catch (RuntimeException runtimeException) {
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) runtimeException), "jk.E(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    private DropTargetWidgetContainer(int param0, int param1, int param2, int param3, WidgetRenderer param4, WidgetEventListener param5, UiWidget param6) {
        super(param0, param1, param2, param3, param4, param5);
        try {
          this.field_z = param6;
        } catch (RuntimeException runtimeException) {
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) runtimeException), "jk.<init>(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + (param4 != null ? "{...}" : "null") + ',' + (param5 != null ? "{...}" : "null") + ',' + (param6 != null ? "{...}" : "null") + ')');
        }
    }

    final static void showClientPopupMenu(byte param0, boolean param1, int param2) {
        int stackIn_58_0 = 0;
        int stackIn_61_0 = 0;
        String[] stackIn_68_0 = null;
        int stackIn_68_1 = 0;
        String stackIn_69_2 = null;
        String[] stackIn_73_0 = null;
        int stackIn_73_1 = 0;
        int stackIn_73_2 = 0;
        int stackIn_73_3 = 0;
        String stackIn_76_2 = null;
        String stackIn_89_0 = null;
        boolean stackIn_90_1 = false;
        int stackIn_113_0 = 0;
        int stackIn_114_1 = 0;
        RuntimeException decompiledCaughtException = null;
        int var3_int = 0;
        RuntimeException var3 = null;
        int var4 = 0;
        String[] var4_ref_String__ = null;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        String[] var10 = null;
        String var11 = null;
        String var12 = null;
        String[] var4_ref_String__Lifetime1;
        int var5Lifetime1;
        int var5Lifetime2;
        int var5Lifetime3;
        int var6Lifetime1;
        int var8Lifetime1;
        int var3_intLifetime1;
        int var4Lifetime1;
        int var4Lifetime2;
        int var4Lifetime3;
        int var7Lifetime1;
        int var7Lifetime2;
        int var8Lifetime2;
        int var8Lifetime3;
        int var5Lifetime2Lifetime1;
        int var7Lifetime1Lifetime1;
        var9 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        try {
          NodeHashTableIterator.field_g = param2;
          ClientOverlayState.field_e = true;
          if (NodeHashTableIterator.field_g == 0) {
            var3_int = BalancedTextWrapper.wrapBalancedText(WeightedReferenceCache.field_h, ProgressQuery.field_j, DequeWidgetContainer.field_A, PendingPayloadRequest.field_i, param0 + 14025);
            var4 = 3 + var3_int;
            DialPainter.field_a = new int[var4];
            AppletSessionSupport.field_f = new String[var4];
            for (var5 = 0; var5 < var4; var5++) {
              DialPainter.field_a[var5] = -1;
            }
            TextLineMetrics.field_g = new int[2];
            for (var5 = 0; var3_int > var5; var5++) {
              AppletSessionSupport.field_f[var5] = DequeWidgetContainer.field_A[var5];
            }
            AppletSessionSupport.field_f[-3 + var4] = "";
            AppletSessionSupport.field_f[var4 - 2] = RichTextWidget.field_N;
            DialPainter.field_a[var4 - 2] = 0;
            TextLineMetrics.field_g[0] = 4;
            AppletSessionSupport.field_f[-1 + var4] = TextFieldValidator.field_h;
            DialPainter.field_a[-1 + var4] = 1;
            TextLineMetrics.field_g[1] = 5;
          } else if (NodeHashTableIterator.field_g == 1) {
            var3_int = BalancedTextWrapper.wrapBalancedText(WeightedReferenceCache.field_h, ProgressQuery.field_j, DequeWidgetContainer.field_A, PendingPayloadRequest.field_i, param0 ^ 14027);
            var4 = var3_int + 2;
            DialPainter.field_a = new int[var4];
            AppletSessionSupport.field_f = new String[var4];
            for (var5 = 0; var4 > var5; var5++) {
              DialPainter.field_a[var5] = -1;
            }
            TextLineMetrics.field_g = new int[1];
            for (var5 = 0; var5 < var3_int; var5++) {
              AppletSessionSupport.field_f[var5] = DequeWidgetContainer.field_A[var5];
            }
            AppletSessionSupport.field_f[var4 - 2] = "";
            AppletSessionSupport.field_f[var4 - 1] = TextFieldValidator.field_h;
            DialPainter.field_a[-1 + var4] = 0;
            TextLineMetrics.field_g[0] = 5;
          } else if (2 != NodeHashTableIterator.field_g) {
            if (NodeHashTableIterator.field_g == 3) {
              if (ResourceLoadingProgress.field_d.privilegedTasksEnabled) {
                var3_int = BalancedTextWrapper.wrapBalancedText(WeightedReferenceCache.field_h, RankingAndProgressState.field_h, DequeWidgetContainer.field_A, PendingPayloadRequest.field_i, 14074);
              } else {
                var3_int = BalancedTextWrapper.wrapBalancedText(WeightedReferenceCache.field_h, ConnectionTimingSupport.field_u, DequeWidgetContainer.field_A, PendingPayloadRequest.field_i, 14074);
              }
              var4 = var3_int + 2;
              AppletSessionSupport.field_f = new String[var4];
              DialPainter.field_a = new int[var4];
              for (var5 = 0; var5 < var4; var5++) {
                DialPainter.field_a[var5] = -1;
              }
              TextLineMetrics.field_g = new int[1];
              for (var5 = 0; var3_int > var5; var5++) {
                AppletSessionSupport.field_f[var5] = DequeWidgetContainer.field_A[var5];
              }
              AppletSessionSupport.field_f[-2 + var4] = "";
              AppletSessionSupport.field_f[var4 - 1] = TextFieldValidator.field_h;
              DialPainter.field_a[-1 + var4] = 0;
              TextLineMetrics.field_g[0] = 5;
            } else if (4 == NodeHashTableIterator.field_g) {
              var3_int = BalancedTextWrapper.wrapBalancedText(WeightedReferenceCache.field_h, RichTextLayout.field_f, DequeWidgetContainer.field_A, PendingPayloadRequest.field_i, 14074);
              var4 = var3_int + 2;
              AppletSessionSupport.field_f = new String[var4];
              DialPainter.field_a = new int[var4];
              for (var5 = 0; var5 < var4; var5++) {
                DialPainter.field_a[var5] = -1;
              }
              TextLineMetrics.field_g = new int[1];
              for (var5 = 0; var3_int > var5; var5++) {
                AppletSessionSupport.field_f[var5] = DequeWidgetContainer.field_A[var5];
              }
              AppletSessionSupport.field_f[-2 + var4] = "";
              AppletSessionSupport.field_f[var4 - 1] = TextFieldValidator.field_h;
              DialPainter.field_a[var4 - 1] = 0;
              TextLineMetrics.field_g[0] = 5;
            } else {
              if (NodeHashTableIterator.field_g != 5) {
                throw new IllegalArgumentException();
              }
              var3_int = BalancedTextWrapper.wrapBalancedText(WeightedReferenceCache.field_h, CachedArchiveSource.field_z, DequeWidgetContainer.field_A, PendingPayloadRequest.field_i, 14074);
              var4 = var3_int + 3;
              DialPainter.field_a = new int[var4];
              AppletSessionSupport.field_f = new String[var4];
              for (var5 = 0; var5 < var4; var5++) {
                DialPainter.field_a[var5] = -1;
              }
              TextLineMetrics.field_g = new int[2];
              for (var5 = 0; var5 < var3_int; var5++) {
                AppletSessionSupport.field_f[var5] = DequeWidgetContainer.field_A[var5];
              }
              AppletSessionSupport.field_f[var4 - 3] = "";
              AppletSessionSupport.field_f[var4 - 2] = ActorParticleTrail.field_h;
              DialPainter.field_a[-2 + var4] = 0;
              TextLineMetrics.field_g[0] = 3;
              AppletSessionSupport.field_f[var4 - 1] = TextFieldValidator.field_h;
              DialPainter.field_a[var4 - 1] = 1;
              TextLineMetrics.field_g[1] = 5;
            }
          } else {
            var3_int = BalancedTextWrapper.wrapBalancedText(WeightedReferenceCache.field_h, AccountCredentialValue.substituteIndexedPlaceholders(5044, LevelDefinition.field_b, new String[]{"<br><%0><br>"}), DequeWidgetContainer.field_A, PendingPayloadRequest.field_i, param0 + 14025);
            var4 = -1;
            for (var5 = 0; var5 < var3_int; var5++) {
              if (!"<%0>".equals(DequeWidgetContainer.field_A[var5])) {
                continue;
              }
              var4 = var5;
              break;
            }
            if (-1 == var4) {
              throw new IllegalStateException();
            }
            UsernameLoginCredentials.field_i = new String[var4];
            ArrayBlockSupport.copyObjectRange(DequeWidgetContainer.field_A, 0, UsernameLoginCredentials.field_i, 0, var4);
            ViewportSizingController.field_h = new String[var3_int + (-var4 - 1)];
            ArrayBlockSupport.copyObjectRange(DequeWidgetContainer.field_A, var4 + 1, ViewportSizingController.field_h, 0, var3_int - var4 - 1);
            var4 = -1;
            var3_int = BalancedTextWrapper.wrapBalancedText(WeightedReferenceCache.field_h, AccountCredentialValue.substituteIndexedPlaceholders(5044, AlphaWidgetContainer.field_I, new String[]{"<br><%0><br>"}), DequeWidgetContainer.field_A, PendingPayloadRequest.field_i, 14074);
            for (var5 = 0; var5 < var3_int; var5++) {
              if (!"<%0>".equals(DequeWidgetContainer.field_A[var5])) {
                continue;
              }
              var4 = var5;
              break;
            }
            if (var4 == -1) {
              throw new IllegalStateException();
            }
            PcmResampler.field_d = new String[var4];
            ArrayBlockSupport.copyObjectRange(DequeWidgetContainer.field_A, 0, PcmResampler.field_d, 0, var4);
            MidiNoteMask.field_i = new String[var3_int - var4 - 1];
            ArrayBlockSupport.copyObjectRange(DequeWidgetContainer.field_A, var4 + 1, MidiNoteMask.field_i, 0, -var4 + var3_int - 1);
            if (UsernameLoginCredentials.field_i.length >= PcmResampler.field_d.length) {
              stackIn_58_0 = UsernameLoginCredentials.field_i.length;
            } else {
              stackIn_58_0 = PcmResampler.field_d.length;
            }
            var5 = stackIn_58_0;
            if (ViewportSizingController.field_h.length >= MidiNoteMask.field_i.length) {
              stackIn_61_0 = ViewportSizingController.field_h.length;
            } else {
              stackIn_61_0 = MidiNoteMask.field_i.length;
            }
            var6 = stackIn_61_0;
            var7 = var6 + 7 + var5;
            DialPainter.field_a = new int[var7];
            AppletSessionSupport.field_f = new String[var7];
            for (var8 = 0; var7 > var8; var8++) {
              DialPainter.field_a[var8] = -1;
            }
            AppletSessionSupport.field_f[0] = AwtRasterBuffer.field_d;
            TextLineMetrics.field_g = new int[2];
            DialPainter.field_a[1] = 0;
            AppletSessionSupport.field_f[1] = DeferredGamePacket.field_h;
            AppletSessionSupport.field_f[4] = GameClientShell.field_B;
            AppletSessionSupport.field_f[2] = TitleScreenResources.field_d;
            DialPainter.field_a[3] = 1;
            AppletSessionSupport.field_f[3] = GuestPlayConfirmationForm.field_K;
            TextLineMetrics.field_g[0] = 5;
            TextLineMetrics.field_g[1] = 2;
            AppletSessionSupport.field_f[5] = "";
            for (var8Lifetime2 = 0; var8Lifetime2 < var5; var8Lifetime2++) {
              stackIn_68_0 = AppletSessionSupport.field_f;
              stackIn_68_1 = 6 + var8Lifetime2;
              if (0 > -var5 + (var8Lifetime2 + PcmResampler.field_d.length)) {
                stackIn_69_2 = "";
              } else {
                stackIn_69_2 = PcmResampler.field_d[PcmResampler.field_d.length + (var8Lifetime2 - var5)];
              }
              stackIn_68_0[stackIn_68_1] = stackIn_69_2;
            }
            AppletSessionSupport.field_f[var5 + 6] = null;
            DialPainter.field_a[var5 + 6] = -2;
            for (var8Lifetime3 = 0; var6 > var8Lifetime3; var8Lifetime3++) {
              stackIn_73_0 = AppletSessionSupport.field_f;
              stackIn_73_1 = var5 + 7 + var8Lifetime3;
              stackIn_73_2 = MidiNoteMask.field_i.length;
              stackIn_73_3 = var8Lifetime3;
              if (stackIn_73_2 > stackIn_73_3) {
                stackIn_76_2 = MidiNoteMask.field_i[var8Lifetime3];
              } else {
                stackIn_76_2 = "";
              }
              stackIn_73_0[stackIn_73_1] = stackIn_76_2;
            }
            GameSoundArchive.field_d = InterfaceThemeAndRosterSupport.correctedCurrentTimeMillis(false);
          }
          ViewportSizingController.field_k.field_e = TextLineMetrics.field_g.length;
          var3_intLifetime1 = 0;
          for (var4Lifetime1 = 0; var4Lifetime1 < AppletSessionSupport.field_f.length; var4Lifetime1++) {
            stackIn_89_0 = AppletSessionSupport.field_f[var4Lifetime1];
            stackIn_90_1 = !(DialPainter.field_a[var4Lifetime1] < 0);
            var5Lifetime1 = LoginCredentials.measureMenuTextWidth(stackIn_89_0, stackIn_90_1, true);
            if (var5Lifetime1 > var3_intLifetime1) {
              var3_intLifetime1 = var5Lifetime1;
            }
          }
          if (NodeHashTableIterator.field_g == 2) {
            var10 = UsernameLoginCredentials.field_i;
            var4_ref_String__ = var10;
            for (var5Lifetime2 = 0; var10.length > var5Lifetime2; var5Lifetime2++) {
              var11 = var10[var5Lifetime2];
              var7Lifetime1 = LoginCredentials.measureMenuTextWidth(var11, false, true);
              if (var3_intLifetime1 < var7Lifetime1) {
                var3_intLifetime1 = var7Lifetime1;
              }
            }
            var4_ref_String__Lifetime1 = ViewportSizingController.field_h;
            for (var5Lifetime2Lifetime1 = 0; var5Lifetime2Lifetime1 < var4_ref_String__Lifetime1.length; var5Lifetime2Lifetime1++) {
              var12 = var4_ref_String__Lifetime1[var5Lifetime2Lifetime1];
              var7Lifetime1Lifetime1 = LoginCredentials.measureMenuTextWidth(var12, false, true);
              if (var3_intLifetime1 < var7Lifetime1Lifetime1) {
                var3_intLifetime1 = var7Lifetime1Lifetime1;
              }
            }
          }
          GameAppletShell.field_k = -(var3_intLifetime1 >> 1) + var3_intLifetime1 + KeyboardAndHudState.field_f;
          SingleChildWidgetContainer.field_B = KeyboardAndHudState.field_f - (var3_intLifetime1 >> 1);
          EmailValidationError.field_e = ViewportSizingController.field_k.field_e * (MusicPatch.field_h + LoginPanel.field_N << 1);
          for (var4Lifetime2 = 0; var4Lifetime2 < AppletSessionSupport.field_f.length; var4Lifetime2++) {
            stackIn_113_0 = EmailValidationError.field_e;
            if (0 > DialPainter.field_a[var4Lifetime2]) {
              stackIn_114_1 = StartupPresentation.field_g;
            } else {
              stackIn_114_1 = EmailFormatValidator.field_p;
            }
            EmailValidationError.field_e = stackIn_113_0 + stackIn_114_1;
          }
          NameSuggestionsPanel.field_N = QuickChatParameterType.field_f - (EmailValidationError.field_e >> 1);
          if (param0 != 49) {
            return;
          }
          GameplayPresentationSupport.field_f = new int[AppletSessionSupport.field_f.length][];
          var4Lifetime3 = 0;
          var5Lifetime3 = NameSuggestionsPanel.field_N;
          while (var4Lifetime3 < AppletSessionSupport.field_f.length) {
            var6Lifetime1 = DialPainter.field_a[var4Lifetime3];
            if (var6Lifetime1 >= 0) {
              var7Lifetime2 = LoginCredentials.measureMenuTextWidth(AppletSessionSupport.field_f[var4Lifetime3], true, true);
              var8Lifetime1 = -(var7Lifetime2 >> 1) + KeyboardAndHudState.field_f;
              var5Lifetime3 = var5Lifetime3 + MusicPatch.field_h;
              GameplayPresentationSupport.field_f[var4Lifetime3] = new int[4];
              GameplayPresentationSupport.field_f[var4Lifetime3][0] = -SecondaryNodeDeque.field_d + var8Lifetime1;
              GameplayPresentationSupport.field_f[var4Lifetime3][1] = var5Lifetime3;
              GameplayPresentationSupport.field_f[var4Lifetime3][2] = var7Lifetime2 + (SecondaryNodeDeque.field_d << 1);
              var5Lifetime3 = var5Lifetime3 + (EmailFormatValidator.field_p + (LoginPanel.field_N << 1) + MusicPatch.field_h);
              GameplayPresentationSupport.field_f[var4Lifetime3][3] = (LoginPanel.field_N << 1) + EmailFormatValidator.field_p;
            } else {
              var5Lifetime3 = var5Lifetime3 + StartupPresentation.field_g;
            }
            var4Lifetime3++;
          }
          if (NodeHashTableIterator.field_g == 2) {
            ViewportSizingController.field_k.initializeSelection(-1, -1, param1, 49);
          } else {
            ViewportSizingController.field_k.initializeSelection(0, ValidatedTextField.findOverlayActionAtPointer(ClientPreferencesSupport.field_g, (byte) -112, ParticleTrail.field_c), param1, 63);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) var3), "jk.B(" + param0 + ',' + param1 + ',' + param2 + ')');
        }
    }

    final static void writeBrowserCookie(int param0, String param1, long param2, java.applet.Applet param3, String param4) {
        try {
          RuntimeException stackIn_11_0 = null;
          StringBuilder stackIn_11_1 = null;
          String stackIn_12_2 = null;
          StringBuilder stackIn_14_1 = null;
          String stackIn_15_2 = null;
          StringBuilder stackIn_17_1 = null;
          String stackIn_18_2 = null;
          Throwable decompiledCaughtException = null;
          Throwable var6 = null;
          RuntimeException var6_ref = null;
          String var7 = null;
          String var8 = null;
          String var9 = null;
          String var7Lifetime1;
          String var7Lifetime2;
          String var7Lifetime3;
          String var7Lifetime4;
          try {
            try {
              if (param0 != 0) {
                field_J = -113;
              }
              var8 = param3.getParameter("cookiehost");
              var7 = var8;
              var7Lifetime1 = var8;
              var9 = param4 + "=" + param1 + "; version=1; path=/; domain=" + var8;
              var7Lifetime2 = var9;
              var7Lifetime3 = var9;
              if (param2 >= 0L) {
                var7Lifetime4 = var9 + "; Expires=" + LevelActor.formatCookieExpiryDate(param2 * 1000L + InterfaceThemeAndRosterSupport.correctedCurrentTimeMillis(false), (byte) -29) + "; Max-Age=" + param2;
              } else {
                var7Lifetime4 = var9 + "; Discard;";
              }
              JavaScriptBridge.evaluate(true, "document.cookie=\"" + var7Lifetime4 + "\"", param3);
            } catch (java.lang.Throwable decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var6 = decompiledCaughtException;
            }
            return;
          } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            var6_ref = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_11_0 = var6_ref;
            stackIn_11_1 = new StringBuilder().append("jk.F(").append(param0).append(',');
            if (param1 == null) {
              stackIn_12_2 = "null";
            } else {
              stackIn_12_2 = "{...}";
            }
            stackIn_14_1 = ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(',').append(param2).append(',');
            if (param3 == null) {
              stackIn_15_2 = "null";
            } else {
              stackIn_15_2 = "{...}";
            }
            stackIn_17_1 = ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(',');
            if (param4 == null) {
              stackIn_18_2 = "null";
            } else {
              stackIn_18_2 = "{...}";
            }
            throw TextButtonPainter.wrapClientException((Throwable) ((Object) stackIn_11_0), ((StringBuilder) (Object) stackIn_17_1).append(stackIn_18_2).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    private final static void setOptionalLoginText(byte param0, String param1) {
        try {
          int var2_int = -65 % ((-30 - param0) / 62);
          GameplayPresentationSupport.field_i = param1;
        } catch (RuntimeException runtimeException) {
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) runtimeException), "jk.C(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_K = new String[]{"Destroy at least 15 death gliders", "Destroy at least 15 assault bots", "Destroy at least 15 tanks", "Destroy at least 15 barracks", "Complete at least one stage without firing any weapons", "Receive no damage in at least one stage", "Lose no lives in at least one stage", "Collect all powerups in at least one stage", "Collect no powerups in at least one stage", "Destroy all enemies in at least one stage", "Complete Earth levels", "Complete Space levels", "Complete Alien levels", "Destroy no human structures in at least one stage", "Complete the game on Hard"};
    }
}
