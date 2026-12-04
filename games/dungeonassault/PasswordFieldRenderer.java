/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class PasswordFieldRenderer extends TextFieldRenderer {
    static String field_A;
    static String field_z;
    static MultiStateSpriteButton field_y;

    final static void showStartupNoticeForDisplayMode(boolean param0, int param1) {
        int var2;
        int var3;
        int var2Lifetime1;
        int var2Lifetime2;
        var3 = DungeonAssault.field_K;
        if (param1 != -31425) {
          return;
        }
        if (0 >= StrongCacheEntry.field_G) {
          if (ScrollableWidgetContainer.isOfflineMode(true)) {
            var2 = 0;
            if (CachedSpriteReference.field_c == null &&
              LoginDialogState.field_c) {
              MenuSelectionInput.openMenuDialog(param0, var2, -1);
              return;
            }
            return;
          }
          var2Lifetime2 = 1;
          if (CachedSpriteReference.field_c != null) {
            return;
          }
          if (!LoginDialogState.field_c) {
            return;
          }
          MenuSelectionInput.openMenuDialog(param0, var2Lifetime2, -1);
          return;
        }
        if (null == CachedSpriteReference.field_c) {
          RegistrationAgreementPane.field_R = DungeonRoomDefinitions.createFullscreenCanvas(0, -115, 0, 480, SavedRasterState.field_A, 640);
          if (RegistrationAgreementPane.field_R == null) {
            var2Lifetime1 = 3;
          } else {
            GzipDecompressor.attachCanvasInputListeners(RegistrationAgreementPane.field_R, (byte) -124);
            var2Lifetime1 = 2;
          }
        } else {
          RegistrationAgreementPane.field_R = CachedSpriteReference.field_c.enterFullscreen(92);
          DisplayNameSelectionPanel.notifyBrowserOfResize(2, (byte) 4);
          if (RegistrationAgreementPane.field_R == null) {
            var2Lifetime1 = 3;
          } else {
            GzipDecompressor.attachCanvasInputListeners(RegistrationAgreementPane.field_R, (byte) -124);
            var2Lifetime1 = 2;
          }
        }
        if (CachedSpriteReference.field_c == null &&
          LoginDialogState.field_c) {
          MenuSelectionInput.openMenuDialog(param0, var2Lifetime1, -1);
          return;
        }
    }

    PasswordFieldRenderer(int param0) {
        this(MusicPatchNode.field_C, param0);
    }

    public static void releaseDeclaredStaticReferences(int param0) {
        if (param0 != 4741) {
          return;
        }
        field_A = null;
        field_z = null;
        field_y = null;
    }

    final static void loadRoomIdleAnimation(int param0, int param1, String param2) {
        if (param1 != 27029) {
          return;
        }
        DungeonRoomType var3 = DungeonRoomDefinitions.field_i[param0];
        if (var3 == null) {
          return;
        }
        try {
          var3.field_d = SocketArchiveNetworkClient.loadSpriteAnimationConfig(ImageProducerRasterBuffer.field_p, "idle", param2, param1 ^ -28249);
        } catch (RuntimeException runtimeException) {
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) runtimeException), "ic.EA(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    final String resolveDisplayText(UiWidget param0, int param1) {
        RuntimeException var3 = null;
        String stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 != -444136767) {
            field_A = (String) null;
          }
          stackIn_3_0 = DiskCacheWorker.buildCharacterFilledString('*', param0.field_w.length(), 10854);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_6_0 = var3;
          stackIn_6_1 = new StringBuilder().append("ic.P(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param1).append(')').toString());
        }
    }

    private PasswordFieldRenderer(BitmapFont param0, int param1) {
        super(param0, param1);
    }

    static {
        field_A = "Empty Room";
        field_z = "The pillar in the centre of this room is covered in mouths that will shrill and screech if they sense any raiders.<br><br>When triggered, the <%detect> of all monsters in this dungeon is increased by 3.";
    }
}
