/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AccountAndLogoSupport {
    static boolean field_c;
    static int field_b;
    static long field_d;
    static MeshMaterial[] field_a;

    public static void clearStaticReferences(boolean param0) {
        if (param0) {
          return;
        }
        field_a = null;
    }

    final static void resetAccountDialogState(byte param0) {
        DropTargetWidgetContainer.field_K = false;
        IntrusiveNode.field_f = false;
        if (param0 >= -58) {
          return;
        }
        DefaultTextWidgetRenderer.setPendingAccountAction((byte) -117, -1);
        RichTextWidget.field_S = PendingAccountFormState.field_a;
        ModalDialog.field_Q = PendingAccountFormState.field_a;
    }

    final static boolean matchesLocalDisplayName(String param0, int param1) {
        int var2_int = 0;
        RuntimeException var2 = null;
        CharSequence var3 = null;
        boolean stackIn_1_0 = false;
        RuntimeException stackIn_4_0 = null;
        StringBuilder stackIn_4_1 = null;
        String stackIn_5_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var2_int = 100 / ((param1 + 63) / 45);
          var3 = (CharSequence) ((Object) param0);
          stackIn_1_0 = ProjectedBeam.field_J.equals(AccountNameAndChatSupport.normalizeAccountName(0, var3));
          return stackIn_1_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_4_0 = var2;
          stackIn_4_1 = new StringBuilder().append("im.B(");
          if (param0 == null) {
            stackIn_5_2 = "null";
          } else {
            stackIn_5_2 = "{...}";
          }
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) stackIn_4_0), ((StringBuilder) (Object) stackIn_4_1).append(stackIn_5_2).append(',').append(param1).append(')').toString());
        }
    }

    final static void buildStartupLogoGlowSprite(byte param0) {
        RgbSprite var1 = null;
        RgbSprite var3 = null;
        int var4 = 0;
        int var5 = Confined.field_J ? 1 : 0;
        try {
          var1 = new RgbSprite(540, 140);
          EnemyEnergyBolt.pushSpriteRasterTarget(var1, -8409);
          TriangleRasterizer.useRasterClip();
          int var2 = -113 / ((param0 - 32) / 49);
          SoftwareRasterizer.clearRaster();
          GuestPlayConfirmationForm.field_H = 0;
          StartupLogoAndDisplayOptions.drawStartupLogoMeshes(false);
          var3 = var1.copy();
          for (var4 = 0; var4 < 15; var4++) {
            var3.drawSilhouette(-2, -2, 16777215);
            SoftwareRasterizer.blurRectangle(4, 4, 0, 0, 540, 140);
          }
          KeyboardInput.field_c.bindAsRenderTarget();
          var1.drawHalfSize(0, 0);
          StripedProgressWidget.popSpriteRasterTarget(false);
        } catch (RuntimeException runtimeException) {
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) runtimeException), "im.D(" + param0 + ')');
        }
    }

    static {
    }
}
