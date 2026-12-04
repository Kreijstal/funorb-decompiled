/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class WeightedCacheEntry extends DualLinkNode {
    static Archive field_B;
    static MidiPcmStream field_v;
    static int field_A;
    int field_C;
    static String field_y;
    static String field_u;
    static int field_z;
    static int field_t;
    static byte[] field_w;
    static BitmapFont field_x;

    abstract Object getCachedValue(byte param0);

    public static void clearStaticReferences(int param0) {
        field_y = null;
        field_u = null;
        field_x = null;
        field_B = null;
        if (param0 == 0) {
          field_v = null;
          field_w = null;
          return;
        }
        WeightedCacheEntry.clearStaticReferences(126);
        field_v = null;
        field_w = null;
    }

    final static AccountTextValidationRequest createAccountTextValidation(int param0, String param1) {
        RuntimeException var2 = null;
        AccountTextValidationRequest stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != 0) {
            field_t = -26;
          }
          stackIn_3_0 = new AccountTextValidationRequest(param1);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_6_0 = var2;
          stackIn_6_1 = new StringBuilder().append("qc.A(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    abstract boolean isSoftReference(int param0);

    final static void updateTooltipState(String param0, int param1) {
        int stackIn_17_0 = 0;
        RuntimeException stackIn_43_0 = null;
        StringBuilder stackIn_43_1 = null;
        String stackIn_44_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int var2_intLifetime1;
        var3 = Vertigo2.field_L ? 1 : 0;
        try {
          TextureFilterFactory.field_b = TextureFilterFactory.field_b + 1;
          if (GrayscaleTintTextureFilter.field_E == -1 &&
            RotationQuaternion.field_c == -1) {
            GrayscaleTintTextureFilter.field_E = PacketBuffer.field_n;
            RotationQuaternion.field_c = MenuProjectionAndPointerState.field_d;
          }
          boolean decompiledFrameRemainder0 = true;
          if (param0 != null) {
            decompiledFrameRemainder0 = !(param0.equals(PlayerContextMenuResources.field_a));
          } else {
            decompiledFrameRemainder0 = (null == PlayerContextMenuResources.field_a);
          }
          if (decompiledFrameRemainder0) {
            if (!MusicPatchEnvelope.field_o) {
              if (TextureFilterFactory.field_b >= ProxySocketConnector.field_h) {
                stackIn_17_0 = (ProxySocketConnector.field_h + GameOverlayResources.field_g > TextureFilterFactory.field_b) ? 1 : 0;
              } else {
                stackIn_17_0 = 0;
              }
            } else {
              stackIn_17_0 = 0;
            }
            var2_int = stackIn_17_0;
            if (param0 == null) {
              TextureFilterFactory.field_b = 0;
            } else {
              if (MusicPatchEnvelope.field_o) {
                TextureFilterFactory.field_b = ProxySocketConnector.field_h;
              } else {
                if (var2_int != 0) {
                  TextureFilterFactory.field_b = ProxySocketConnector.field_h;
                } else {
                  TextureFilterFactory.field_b = 0;
                }
              }
            }
            if (param0 == null) {
              if (var2_int != 0) {
                MusicPatchEnvelope.field_o = true;
              }
            } else {
              MusicPatchEnvelope.field_o = false;
            }
            PendingConnectionRequest.field_n = GrayscaleTintTextureFilter.field_E;
            ContentTransitionDialog.field_db = RotationQuaternion.field_c;
          }
          PlayerContextMenuResources.field_a = param0;
          if (!MusicPatchEnvelope.field_o &&
            TextureFilterFactory.field_b < ProxySocketConnector.field_h &&
            PlayerState.field_s) {
            PendingConnectionRequest.field_n = GrayscaleTintTextureFilter.field_E;
            TextureFilterFactory.field_b = 0;
            ContentTransitionDialog.field_db = RotationQuaternion.field_c;
          }
          if (MusicPatchEnvelope.field_o &&
            TextureFilterFactory.field_b == DialWidgetStyle.field_g) {
            MusicPatchEnvelope.field_o = false;
            TextureFilterFactory.field_b = 0;
          }
          RotationQuaternion.field_c = -1;
          var2_intLifetime1 = -102 % ((-47 - param1) / 38);
          GrayscaleTintTextureFilter.field_E = -1;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_43_0 = var2;
          stackIn_43_1 = new StringBuilder().append("qc.E(");
          if (param0 == null) {
            stackIn_44_2 = "null";
          } else {
            stackIn_44_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_43_0), ((StringBuilder) (Object) stackIn_43_1).append(stackIn_44_2).append(',').append(param1).append(')').toString());
        }
    }

    WeightedCacheEntry(int param0) {
        this.field_C = param0;
    }

    static {
        field_u = "This option cannot be combined with the current settings for:  ";
        field_y = "Enter name of player to delete from list";
    }
}
