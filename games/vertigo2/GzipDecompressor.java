/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class GzipDecompressor {
    private java.util.zip.Inflater field_a;
    static String field_d;
    static Sprite field_c;
    static String field_b;

    final static void clearMultiplayerSessionUi(boolean param0) {
        RuntimeException var1 = null;
        int var2 = 0;
        LobbyPlayerRow var3 = null;
        RuntimeException decompiledCaughtException = null;
        var2 = Vertigo2.field_L ? 1 : 0;
        try {
          MultiplayerRejectionOverlayState.field_d = null;
          BezierTexturePrimitive.field_j = null;
          EmailLocalPartValidation.field_q = param0;
          if (AccountRegistrationPanel.field_J != null) {
            AccountRegistrationPanel.field_J.clear(0);
            AccountRegistrationPanel.field_J = null;
          }
          GameShell.field_l = null;
          if (null != CachedMaterialTextureSource.field_p) {
            CachedMaterialTextureSource.field_p.clear(0);
            CachedMaterialTextureSource.field_p = null;
          }
          LobbyConnectionState.field_b = null;
          if (null != ContextMenuWidget.field_Rb) {
            ContextMenuWidget.field_Rb.clear(0);
            ContextMenuWidget.field_Rb = null;
          }
          ToggleButton.field_I = null;
          if (null == GameShell.field_l) {
            return;
          }
          var3 = (LobbyPlayerRow) (GameShell.field_l.first(29));
          while (var3 != null) {
            var3.unlinkSecondary(-123);
            var3 = (LobbyPlayerRow) (GameShell.field_l.next((byte) -60));
          }
          GameShell.field_l = null;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) var1), "k.B(" + param0 + ')');
        }
    }

    public GzipDecompressor() {
        this(-1, 1000000, 1000000);
    }

    public static void clearStaticReferences(int param0) {
        field_d = null;
        if (param0 >= -4) {
          field_d = (String) null;
          field_c = null;
          field_b = null;
          return;
        }
        field_c = null;
        field_b = null;
    }

    final static QuickChatParameterType[] getQuickChatParameterTypes(int param0) {
        if (param0 != -15922) {
          return (QuickChatParameterType[]) null;
        }
        return new QuickChatParameterType[]{FaceNormal.field_f, EmailFormatValidator.field_o, ClientRuntimeState.field_t, MeshProjectionAndLobbyResources.field_b, RangeMaskTextureFilter.field_H, ColorImageRowCache.field_e, ValidatedTextField.field_Y, WhirlpoolHasher.field_e, RandomAccessCacheFile.field_g, DelegatingCanvas.field_c, DisplacementTextureFilter.field_y, ContextMenuWidget.field_Lb, SpriteTextureMeshRenderer.field_f, CrossPatternTextureFilter.field_B};
    }

    final void decompress(PacketBuffer param0, byte param1, byte[] param2) {
        try {
          RuntimeException stackIn_15_0 = null;
          StringBuilder stackIn_15_1 = null;
          String stackIn_16_2 = null;
          StringBuilder stackIn_18_1 = null;
          String stackIn_19_2 = null;
          Throwable decompiledCaughtException = null;
          Exception var4 = null;
          RuntimeException var4_ref = null;
          try {
            if (param0.payload[param0.position] == 31 &&
              param0.payload[param0.position + 1] == -117) {
              if (this.field_a == null) {
                this.field_a = new java.util.zip.Inflater(true);
              }
              try {
                if (param1 != 88) {
                  return;
                }
                this.field_a.setInput(param0.payload, 10 + param0.position, -8 + (-10 - param0.position + param0.payload.length));
                this.field_a.inflate(param2);
              } catch (java.lang.Exception decompiledCaughtParameter0) {
                decompiledCaughtException = decompiledCaughtParameter0;
                var4 = (Exception) (Object) decompiledCaughtException;
                this.field_a.reset();
                throw new RuntimeException("");
              }
              this.field_a.reset();
              return;
            }
            throw new RuntimeException("");
          } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            var4_ref = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_15_0 = var4_ref;
            stackIn_15_1 = new StringBuilder().append("k.A(");
            if (param0 == null) {
              stackIn_16_2 = "null";
            } else {
              stackIn_16_2 = "{...}";
            }
            stackIn_18_1 = ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(',').append(param1).append(',');
            if (param2 == null) {
              stackIn_19_2 = "null";
            } else {
              stackIn_19_2 = "{...}";
            }
            throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_15_0), ((StringBuilder) (Object) stackIn_18_1).append(stackIn_19_2).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    private GzipDecompressor(int param0, int param1, int param2) {
    }

    static {
        field_d = "<%0> has withdrawn the request to join.";
        field_b = "By clicking Create, you agree to the <%0><hotspot=0>Terms of Use</hotspot><%1> and <%0><hotspot=1>Privacy Policy</hotspot><%1>.";
    }
}
