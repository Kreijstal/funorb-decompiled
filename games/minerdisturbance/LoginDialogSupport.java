/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LoginDialogSupport {
    static String field_b;
    static IntrusiveDeque field_a;

    final static void drawPointerTooltip(String param0, int param1, BitmapFont param2, int param3, int param4) {
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var5_int = 0;
        RuntimeException var5 = null;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        try {
          var5_int = param2.stringWidth(param0);
          var6 = param2.field_N + param2.field_E;
          var7 = GamePacketInput.field_c;
          if (var5_int + (var7 - param4) > SoftwareRasterizer.field_g) {
            var7 = -6 + (SoftwareRasterizer.field_g - var5_int);
          }
          var8 = -param2.field_N + GuestPlayConfirmationForm.field_P + 32;
          if (6 + (var8 + var6) > SoftwareRasterizer.field_c) {
            var8 = -var6 + (SoftwareRasterizer.field_c - 6);
          }
          SoftwareRasterizer.drawRectangleOutline(var7, var8, 6 + var5_int, var6 + 6, param1);
          SoftwareRasterizer.fillRectangle(var7 + 1, 1 + var8, var5_int + 4, var6 + 4, param3);
          param2.drawString(param0, 3 + var7, var8 + 3 + param2.field_N, param1, -1);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_9_0 = var5;
          stackIn_9_1 = new StringBuilder().append("bb.C(");
          if (param0 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          stackIn_12_1 = ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',').append(param3).append(',').append(param4).append(')').toString());
        }
    }

    public static void clearStaticReferences(int param0) {
        if (param0 != -4) {
          return;
        }
        field_b = null;
        field_a = null;
    }

    final static Sprite loadNamedRgbOrArgbSprite(String param0, ResourceArchive param1, int param2, String param3) {
        int var4_int = 0;
        RuntimeException var4 = null;
        int var5 = 0;
        Sprite stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var4_int = param1.getGroupIdByName(-43, param3);
          var5 = param1.getFileIdByName(param0, var4_int, -81);
          if (param2 > -92) {
            field_a = (IntrusiveDeque) null;
          }
          stackIn_3_0 = CacheValueEntry.loadFirstRgbOrArgbSpriteById(var5, param1, (byte) -79, var4_int);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_6_0 = var4;
          stackIn_6_1 = new StringBuilder().append("bb.D(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          stackIn_9_1 = ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',');
          if (param1 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          stackIn_12_1 = ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(')').toString());
        }
    }

    final static void openLoginPanelDialog(int param0, boolean param1, String param2, boolean param3) {
        try {
          DiskArchiveRequest.resetAccountFlowState(param0 ^ -19932);
          AccountDialogHostState.field_b.closeAllDialogs(21974);
          if (param0 != 19931) {
            field_a = (IntrusiveDeque) null;
          }
          MidiPcmStream.field_D = new LoginPanel(ViewportSizingController.field_a, (String) null, MusicPatchPcmStream.field_B, param1, param3);
          ActiveDialogState.field_a = new StandardContentDialog(AccountDialogHostState.field_b, MidiPcmStream.field_D);
          AccountDialogHostState.field_b.showDialog(1, ActiveDialogState.field_a);
        } catch (RuntimeException runtimeException) {
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) runtimeException), "bb.B(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ',' + param3 + ')');
        }
    }

    static {
        field_b = "to return to the normal view.";
        field_a = new IntrusiveDeque();
    }
}
