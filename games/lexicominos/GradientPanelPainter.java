/*
 * Decompiled by CFR-JS 0.4.0.
 */
class GradientPanelPainter extends DefaultTextWidgetRenderer {
    static WordBoardDictionary[] field_w;
    static int field_v;
    static String field_u;
    static String field_t;

    GradientPanelPainter(BitmapFont param0, int param1) {
        super(param0, 4, 2, 2, 2, param1, -1, 0, 1, param0.field_E, -1, 2147483647, false);
    }

    GradientPanelPainter(int param0) {
        this(ResizableModalDialog.field_Q, param0);
    }

    public final void paintWidget(int param0, int param1, boolean param2, UiWidget param3, int param4) {
        try {
          if (param2) {
            RadialSelectorWidget.drawVerticalGrayGradientPanel(true, param3.field_j, param3.field_o + param0, param3.field_v, param1 + param3.field_t);
          }
          super.paintWidget(param0, param1, param2, param3, param4);
        } catch (RuntimeException runtimeException) {
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) runtimeException), "id.A(" + param0 + ',' + param1 + ',' + param2 + ',' + (param3 != null ? "{...}" : "null") + ',' + param4 + ')');
        }
    }

    final static void showGameOverlay(int param0, boolean param1, byte param2) {
        int stackIn_29_0 = 0;
        int stackIn_32_0 = 0;
        String[] stackIn_39_0 = null;
        int stackIn_39_1 = 0;
        String stackIn_40_2 = null;
        String[] stackIn_45_0 = null;
        int stackIn_45_1 = 0;
        String stackIn_46_2 = null;
        String stackIn_87_0 = null;
        boolean stackIn_88_1 = false;
        int stackIn_112_0 = 0;
        int stackIn_113_1 = 0;
        RuntimeException decompiledCaughtException = null;
        int var3_int = 0;
        RuntimeException var3 = null;
        int var4 = 0;
        int var5 = 0;
        String[] var5_ref_String__ = null;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        String[] var11 = null;
        String var12 = null;
        String var13 = null;
        String[] var5_ref_String__Lifetime1;
        int var5Lifetime1;
        int var5Lifetime2;
        int var5Lifetime3;
        int var6Lifetime1;
        int var6Lifetime2;
        int var6Lifetime3;
        int var8Lifetime1;
        int var8Lifetime2;
        int var3_intLifetime1;
        int var4Lifetime1;
        int var7Lifetime1;
        int var8Lifetime3;
        int var8Lifetime4;
        int var6Lifetime2Lifetime1;
        int var8Lifetime1Lifetime1;
        var10 = Lexicominos.field_L ? 1 : 0;
        try {
          ResourceArchive.field_a = param0;
          FieldValidationState.field_e = true;
          if (ResourceArchive.field_a == 0) {
            var3_int = PendingControlRequest.wrapBalancedText(CachedArchiveSource.field_r, PendingLookupQuery.field_i, (byte) 91, EmailFormatValidator.field_m, DequeWidgetContainer.field_x);
            var4 = 3 + var3_int;
            AccountTextSupport.field_a = new int[var4];
            MouseWheelInput.field_g = new String[var4];
            for (var5 = 0; var5 < var4; var5++) {
              AccountTextSupport.field_a[var5] = -1;
            }
            DefaultTextWidgetRenderer.field_g = new int[2];
            for (var5 = 0; var5 < var3_int; var5++) {
              MouseWheelInput.field_g[var5] = CachedArchiveSource.field_r[var5];
            }
            MouseWheelInput.field_g[var4 - 3] = "";
            MouseWheelInput.field_g[-2 + var4] = DropTargetWidgetContainer.field_E;
            AccountTextSupport.field_a[-2 + var4] = 0;
            DefaultTextWidgetRenderer.field_g[0] = 4;
            MouseWheelInput.field_g[var4 - 1] = NodeHashTableIterator.field_d;
            AccountTextSupport.field_a[-1 + var4] = 1;
            DefaultTextWidgetRenderer.field_g[1] = 5;
          } else if (ResourceArchive.field_a == 1) {
            var3_int = PendingControlRequest.wrapBalancedText(CachedArchiveSource.field_r, PendingLookupQuery.field_i, (byte) 91, EmailFormatValidator.field_m, DequeWidgetContainer.field_x);
            var4 = var3_int + 2;
            AccountTextSupport.field_a = new int[var4];
            MouseWheelInput.field_g = new String[var4];
            for (var5 = 0; var5 < var4; var5++) {
              AccountTextSupport.field_a[var5] = -1;
            }
            DefaultTextWidgetRenderer.field_g = new int[1];
            for (var5 = 0; var3_int > var5; var5++) {
              MouseWheelInput.field_g[var5] = CachedArchiveSource.field_r[var5];
            }
            MouseWheelInput.field_g[-2 + var4] = "";
            MouseWheelInput.field_g[-1 + var4] = NodeHashTableIterator.field_d;
            AccountTextSupport.field_a[-1 + var4] = 0;
            DefaultTextWidgetRenderer.field_g[0] = 5;
          } else if (ResourceArchive.field_a != 2) {
            if (ResourceArchive.field_a == 3) {
              if (AppletRuntimeResources.field_a.privilegedTasksEnabled) {
                var3_int = PendingControlRequest.wrapBalancedText(CachedArchiveSource.field_r, PendingLookupQuery.field_i, (byte) 91, GameAppletShell.field_m, DequeWidgetContainer.field_x);
              } else {
                var3_int = PendingControlRequest.wrapBalancedText(CachedArchiveSource.field_r, PendingLookupQuery.field_i, (byte) 91, OverlayMenuInput.field_a, DequeWidgetContainer.field_x);
              }
              var4 = var3_int + 2;
              AccountTextSupport.field_a = new int[var4];
              MouseWheelInput.field_g = new String[var4];
              for (var5 = 0; var5 < var4; var5++) {
                AccountTextSupport.field_a[var5] = -1;
              }
              DefaultTextWidgetRenderer.field_g = new int[1];
              for (var5 = 0; var5 < var3_int; var5++) {
                MouseWheelInput.field_g[var5] = CachedArchiveSource.field_r[var5];
              }
              MouseWheelInput.field_g[-2 + var4] = "";
              MouseWheelInput.field_g[-1 + var4] = NodeHashTableIterator.field_d;
              AccountTextSupport.field_a[var4 - 1] = 0;
              DefaultTextWidgetRenderer.field_g[0] = 5;
            } else if (ResourceArchive.field_a == 4) {
              var3_int = PendingControlRequest.wrapBalancedText(CachedArchiveSource.field_r, PendingLookupQuery.field_i, (byte) 91, AccountRegistrationPanel.field_B, DequeWidgetContainer.field_x);
              var4 = var3_int + 2;
              AccountTextSupport.field_a = new int[var4];
              MouseWheelInput.field_g = new String[var4];
              for (var5 = 0; var5 < var4; var5++) {
                AccountTextSupport.field_a[var5] = -1;
              }
              DefaultTextWidgetRenderer.field_g = new int[1];
              for (var5 = 0; var3_int > var5; var5++) {
                MouseWheelInput.field_g[var5] = CachedArchiveSource.field_r[var5];
              }
              MouseWheelInput.field_g[-2 + var4] = "";
              MouseWheelInput.field_g[var4 - 1] = NodeHashTableIterator.field_d;
              AccountTextSupport.field_a[var4 - 1] = 0;
              DefaultTextWidgetRenderer.field_g[0] = 5;
            } else {
              if (ResourceArchive.field_a != 5) {
                throw new IllegalArgumentException();
              }
              var3_int = PendingControlRequest.wrapBalancedText(CachedArchiveSource.field_r, PendingLookupQuery.field_i, (byte) 91, StandardContentDialog.field_db, DequeWidgetContainer.field_x);
              var4 = 3 + var3_int;
              AccountTextSupport.field_a = new int[var4];
              MouseWheelInput.field_g = new String[var4];
              for (var5 = 0; var4 > var5; var5++) {
                AccountTextSupport.field_a[var5] = -1;
              }
              DefaultTextWidgetRenderer.field_g = new int[2];
              for (var5 = 0; var5 < var3_int; var5++) {
                MouseWheelInput.field_g[var5] = CachedArchiveSource.field_r[var5];
              }
              MouseWheelInput.field_g[-3 + var4] = "";
              MouseWheelInput.field_g[var4 - 2] = MidiPcmStream.field_p;
              AccountTextSupport.field_a[-2 + var4] = 0;
              DefaultTextWidgetRenderer.field_g[0] = 3;
              MouseWheelInput.field_g[var4 - 1] = NodeHashTableIterator.field_d;
              AccountTextSupport.field_a[-1 + var4] = 1;
              DefaultTextWidgetRenderer.field_g[1] = 5;
            }
          } else {
            var3_int = PendingControlRequest.wrapBalancedText(CachedArchiveSource.field_r, PendingLookupQuery.field_i, (byte) 91, MouseInputHandler.substituteIndexedPlaceholders(new String[]{"<br><%0><br>"}, OfflineStartupSupport.field_a, false), DequeWidgetContainer.field_x);
            var4 = -1;
            for (var5 = 0; var5 < var3_int; var5++) {
              if (!"<%0>".equals(CachedArchiveSource.field_r[var5])) {
                continue;
              }
              var4 = var5;
              break;
            }
            if (var4 == -1) {
              throw new IllegalStateException();
            }
            SpriteGeometry.field_t = new String[var4];
            ArrayBlockSupport.copyObjectRange(CachedArchiveSource.field_r, 0, SpriteGeometry.field_t, 0, var4);
            MenuLayoutTables.field_e = new String[-1 + (-var4 + var3_int)];
            ArrayBlockSupport.copyObjectRange(CachedArchiveSource.field_r, 1 + var4, MenuLayoutTables.field_e, 0, -1 + var3_int - var4);
            var4 = -1;
            var3_int = PendingControlRequest.wrapBalancedText(CachedArchiveSource.field_r, PendingLookupQuery.field_i, (byte) 91, MouseInputHandler.substituteIndexedPlaceholders(new String[]{"<br><%0><br>"}, SingleChildWidgetContainer.field_z, false), DequeWidgetContainer.field_x);
            for (var5 = 0; var5 < var3_int; var5++) {
              if (!"<%0>".equals(CachedArchiveSource.field_r[var5])) {
                continue;
              }
              var4 = var5;
              break;
            }
            if (-1 == var4) {
              throw new IllegalStateException();
            }
            ArchiveProvider.field_b = new String[var4];
            ArrayBlockSupport.copyObjectRange(CachedArchiveSource.field_r, 0, ArchiveProvider.field_b, 0, var4);
            ByteStorage.field_a = new String[-1 + (-var4 + var3_int)];
            ArrayBlockSupport.copyObjectRange(CachedArchiveSource.field_r, 1 + var4, ByteStorage.field_a, 0, -1 + var3_int - var4);
            if (SpriteGeometry.field_t.length >= ArchiveProvider.field_b.length) {
              stackIn_29_0 = SpriteGeometry.field_t.length;
            } else {
              stackIn_29_0 = ArchiveProvider.field_b.length;
            }
            var5 = stackIn_29_0;
            if (MenuLayoutTables.field_e.length >= ByteStorage.field_a.length) {
              stackIn_32_0 = MenuLayoutTables.field_e.length;
            } else {
              stackIn_32_0 = ByteStorage.field_a.length;
            }
            var6 = stackIn_32_0;
            var7 = var6 + 7 + var5;
            AccountTextSupport.field_a = new int[var7];
            MouseWheelInput.field_g = new String[var7];
            for (var8 = 0; var7 > var8; var8++) {
              AccountTextSupport.field_a[var8] = -1;
            }
            MouseWheelInput.field_g[1] = AlternateBase37LoginCredentials.field_l;
            MouseWheelInput.field_g[0] = WidgetStateStyle.field_c;
            DefaultTextWidgetRenderer.field_g = new int[2];
            AccountTextSupport.field_a[1] = 0;
            DefaultTextWidgetRenderer.field_g[1] = 2;
            MouseWheelInput.field_g[5] = "";
            MouseWheelInput.field_g[3] = SocialUpdateHandler.field_c;
            DefaultTextWidgetRenderer.field_g[0] = 5;
            MouseWheelInput.field_g[4] = ClientConnectionSetup.field_b;
            AccountTextSupport.field_a[3] = 1;
            MouseWheelInput.field_g[2] = ModalDialogHost.field_F;
            for (var8Lifetime3 = 0; var5 > var8Lifetime3; var8Lifetime3++) {
              stackIn_39_0 = MouseWheelInput.field_g;
              stackIn_39_1 = 6 + var8Lifetime3;
              if (-var5 + var8Lifetime3 + ArchiveProvider.field_b.length < 0) {
                stackIn_40_2 = "";
              } else {
                stackIn_40_2 = ArchiveProvider.field_b[var8Lifetime3 + (ArchiveProvider.field_b.length - var5)];
              }
              stackIn_39_0[stackIn_39_1] = stackIn_40_2;
            }
            MouseWheelInput.field_g[6 + var5] = null;
            AccountTextSupport.field_a[6 + var5] = -2;
            for (var8Lifetime4 = 0; var6 > var8Lifetime4; var8Lifetime4++) {
              stackIn_45_0 = MouseWheelInput.field_g;
              stackIn_45_1 = var5 + (7 + var8Lifetime4);
              if (var8Lifetime4 >= ByteStorage.field_a.length) {
                stackIn_46_2 = "";
              } else {
                stackIn_46_2 = ByteStorage.field_a[var8Lifetime4];
              }
              stackIn_45_0[stackIn_45_1] = stackIn_46_2;
            }
            CachedArchiveSource.field_x = ClientTimingSupport.correctedCurrentTimeMillis(0);
          }
          RichTextWidget.field_H.field_h = DefaultTextWidgetRenderer.field_g.length;
          var3_intLifetime1 = 0;
          var4Lifetime1 = 114 / ((81 - param2) / 34);
          for (var5Lifetime1 = 0; var5Lifetime1 < MouseWheelInput.field_g.length; var5Lifetime1++) {
            stackIn_87_0 = MouseWheelInput.field_g[var5Lifetime1];
            stackIn_88_1 = !(AccountTextSupport.field_a[var5Lifetime1] < 0);
            var6Lifetime1 = FullscreenStatusDialog.measureMenuTextWidth(stackIn_87_0, stackIn_88_1, 0);
            if (var6Lifetime1 > var3_intLifetime1) {
              var3_intLifetime1 = var6Lifetime1;
            }
          }
          if (ResourceArchive.field_a == 2) {
            var11 = SpriteGeometry.field_t;
            var5_ref_String__ = var11;
            for (var6Lifetime2 = 0; var11.length > var6Lifetime2; var6Lifetime2++) {
              var12 = var11[var6Lifetime2];
              var8Lifetime1 = FullscreenStatusDialog.measureMenuTextWidth(var12, false, 0);
              if (var8Lifetime1 > var3_intLifetime1) {
                var3_intLifetime1 = var8Lifetime1;
              }
            }
            var5_ref_String__Lifetime1 = MenuLayoutTables.field_e;
            for (var6Lifetime2Lifetime1 = 0; var5_ref_String__Lifetime1.length > var6Lifetime2Lifetime1; var6Lifetime2Lifetime1++) {
              var13 = var5_ref_String__Lifetime1[var6Lifetime2Lifetime1];
              var8Lifetime1Lifetime1 = FullscreenStatusDialog.measureMenuTextWidth(var13, false, 0);
              if (var8Lifetime1Lifetime1 > var3_intLifetime1) {
                var3_intLifetime1 = var8Lifetime1Lifetime1;
              }
            }
          }
          QuickChatPhrase.field_v = -(var3_intLifetime1 >> 1) + CrossfadingMidiPcmStream.field_D;
          FloatingScoreLabel.field_o = -(var3_intLifetime1 >> 1) + CrossfadingMidiPcmStream.field_D + var3_intLifetime1;
          ByteArrayPoolSupport.field_b = (FullscreenFrameSupport.field_b + DisplayMode.field_l << 1) * RichTextWidget.field_H.field_h;
          for (var5Lifetime2 = 0; var5Lifetime2 < MouseWheelInput.field_g.length; var5Lifetime2++) {
            stackIn_112_0 = ByteArrayPoolSupport.field_b;
            if (AccountTextSupport.field_a[var5Lifetime2] < 0) {
              stackIn_113_1 = SocialContactEntry.field_fb;
            } else {
              stackIn_113_1 = CheckboxLabelPainter.field_g;
            }
            ByteArrayPoolSupport.field_b = stackIn_112_0 + stackIn_113_1;
          }
          ClientTimingSupport.field_c = TileDropComponent.field_p - (ByteArrayPoolSupport.field_b >> 1);
          DisplayNameValidator.field_a = new int[MouseWheelInput.field_g.length][];
          var5Lifetime3 = 0;
          var6Lifetime3 = ClientTimingSupport.field_c;
          while (MouseWheelInput.field_g.length > var5Lifetime3) {
            var7Lifetime1 = AccountTextSupport.field_a[var5Lifetime3];
            if (var7Lifetime1 < 0) {
              var6Lifetime3 = var6Lifetime3 + SocialContactEntry.field_fb;
            } else {
              var8Lifetime2 = FullscreenStatusDialog.measureMenuTextWidth(MouseWheelInput.field_g[var5Lifetime3], true, 0);
              var9 = -(var8Lifetime2 >> 1) + CrossfadingMidiPcmStream.field_D;
              var6Lifetime3 = var6Lifetime3 + DisplayMode.field_l;
              DisplayNameValidator.field_a[var5Lifetime3] = new int[4];
              DisplayNameValidator.field_a[var5Lifetime3][0] = -AppletRuntimeResources.field_e + var9;
              DisplayNameValidator.field_a[var5Lifetime3][1] = var6Lifetime3;
              DisplayNameValidator.field_a[var5Lifetime3][2] = (AppletRuntimeResources.field_e << 1) + var8Lifetime2;
              var6Lifetime3 = var6Lifetime3 + (CheckboxLabelPainter.field_g + DisplayMode.field_l + (FullscreenFrameSupport.field_b << 1));
              DisplayNameValidator.field_a[var5Lifetime3][3] = CheckboxLabelPainter.field_g + (FullscreenFrameSupport.field_b << 1);
            }
            var5Lifetime3++;
          }
          if (ResourceArchive.field_a == 2) {
            RichTextWidget.field_H.initializeSelection(0, param1, -1, -1);
          } else {
            RichTextWidget.field_H.initializeSelection(0, param1, MusicPatchEnvelope.findOverlayOptionAt(AccountCreationState.field_b, 29532, ResourceArchive.field_e), 0);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) var3), "id.C(" + param0 + ',' + param1 + ',' + param2 + ')');
        }
    }

    public static void clearStaticReferences(byte param0) {
        if (param0 != 96) {
          field_w = (WordBoardDictionary[]) null;
        }
        field_t = null;
        field_u = null;
        field_w = null;
    }

    static {
        field_u = "Please try again in a few minutes.";
        field_t = " <times>?";
    }
}
