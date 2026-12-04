/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class RisingStatusIconEffect extends TileEffect {
    static Sprite[] field_g;
    static int field_f;
    private int field_i;
    private int field_h;

    final static UiComponent createStyledLobbyButton(int param0, int param1, int param2, int param3, int param4, int param5, int param6, BitmapFont param7, int param8, int param9, int param10, int param11, int param12) {
        UiComponent var13 = null;
        RuntimeException var13_ref = null;
        UiComponent stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var13 = new UiComponent(0L, (UiComponent) null);
          var13.field_eb = GasCloudAnimation.createStatusIconFrameSprites((byte) -85, param12, param0);
          var13.field_A = GasCloudAnimation.createStatusIconFrameSprites((byte) 119, param1, param5);
          var13.field_db = GasCloudAnimation.createStatusIconFrameSprites((byte) -38, param3, param9);
          var13.field_K = GasCloudAnimation.createStatusIconFrameSprites((byte) -115, param8, param10);
          var13.field_X = GasCloudAnimation.createStatusIconFrameSprites((byte) 73, param4, param11);
          var13.field_jb = param7;
          var13.field_gb = param2;
          if (param6 != -24) {
            field_f = -88;
          }
          stackIn_3_0 = var13;
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var13_ref = decompiledCaughtException;
          stackIn_6_0 = var13_ref;
          stackIn_6_1 = new StringBuilder().append("qla.J(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(',').append(param6).append(',');
          if (param7 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param8).append(',').append(param9).append(',').append(param10).append(',').append(param11).append(',').append(param12).append(')').toString());
        }
    }

    final boolean advanceTileEffect(int param0) {
        int fieldTemp$0 = 0;
        if (param0 >= 21) {
          fieldTemp$0 = this.field_i + 1;
          this.field_i = this.field_i + 1;
          return fieldTemp$0 < 64 ? false : true;
        }
        BitmapFont var3 = (BitmapFont) null;
        RisingStatusIconEffect.createStyledLobbyButton(96, -29, 54, -43, 95, 72, 56, (BitmapFont) null, -23, -63, 97, 106, -33);
        int fieldTemp$1 = this.field_i + 1;
        this.field_i = this.field_i + 1;
        if (fieldTemp$1 >= 64) {
          return true;
        }
        return false;
    }

    RisingStatusIconEffect(BattleScreen param0, int param1, int param2, int param3) {
        super(param0, param1, param2);
        try {
          this.field_h = param3;
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "qla.<init>(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + param3 + ')');
        }
    }

    final void drawTileEffectOverlay(int param0, boolean param1, int param2) {
        ResizableModalDialog.field_M[this.field_h].drawScaledAlpha(-24 + (param2 + 64), -this.field_i - 24 + param0 - 32, ResizableModalDialog.field_M[this.field_h].field_q << 1, ResizableModalDialog.field_M[this.field_h].field_p << 1, 256 - (this.field_i << 2));
        if (!param1) {
          this.drawTileEffectUnderlay(43, 82, 108);
        }
    }

    final static void initializeChatInterfaceAssets(int param0) {
        IntrusiveDeque.initializeChatChannelColors(31883);
        StampedeAnimation.checkInterfaceArtworkSetupGuard(-21522);
        BacteriumTimedPoseAnimation.clearStaticReferences(-103);
        if (param0 != -64) {
          field_g = (Sprite[]) null;
        }
    }

    final void drawTileEffectUnderlay(int param0, int param1, int param2) {
        if (param1 != 0) {
          this.drawTileEffectOverlay(-97, false, -128);
        }
    }

    public static void resetStaticState(int param0) {
        if (param0 != -24) {
          field_f = -125;
          field_g = null;
          return;
        }
        field_g = null;
    }

    final static boolean readBooleanByte(byte param0, PacketBuffer param1) {
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int stackIn_3_0 = 0;
        int stackIn_7_0 = 0;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var2_int = param1.readUnsignedByte(16711935);
          stackIn_3_0 = (var2_int == 1) ? 1 : 0;
          var3 = stackIn_3_0;
          if (param0 > 79) {
            stackIn_7_0 = var3;
            return stackIn_7_0 != 0;
          }
          return true;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_10_0 = var2;
          stackIn_10_1 = new StringBuilder().append("qla.D(").append(param0).append(',');
          if (param1 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(')').toString());
        }
    }

    static {
    }
}
