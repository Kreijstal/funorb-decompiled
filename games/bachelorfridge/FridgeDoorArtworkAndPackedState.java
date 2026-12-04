/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class FridgeDoorArtworkAndPackedState {
    static IndexedSprite field_a;

    final static void readPackedScoreRow(PacketBuffer param0, int param1) {
        int var2_int = 0;
        int var2_intLifetime1;
        int var2_intLifetime2;
        try {
          ChatComposerState.field_b = param0.readUnsignedShort((byte) 93) << 5;
          var2_int = param0.readUnsignedByte(param1 + 14647551);
          TextureEllipse.field_k = var2_int << 18 & 1835008;
          ChatComposerState.field_b = ChatComposerState.field_b + (var2_int >> 3);
          TextureEllipse.field_k = TextureEllipse.field_k + (param0.readUnsignedShort((byte) 117) << 2);
          var2_intLifetime1 = param0.readUnsignedByte(param1 + 14647551);
          CreaturePartAnimationReference.field_a = var2_intLifetime1 << 15 & param1;
          TextureEllipse.field_k = TextureEllipse.field_k + (var2_intLifetime1 >> 6);
          CreaturePartAnimationReference.field_a = CreaturePartAnimationReference.field_a + (param0.readUnsignedByte(param1 + 14647551) << 7);
          var2_intLifetime2 = param0.readUnsignedByte(16711935);
          CreaturePartAnimationReference.field_a = CreaturePartAnimationReference.field_a + (var2_intLifetime2 >> 1);
          ClientSurfaceAndLobbyLabels.field_g = var2_intLifetime2 << 16 & 65536;
          ClientSurfaceAndLobbyLabels.field_g = ClientSurfaceAndLobbyLabels.field_g + param0.readUnsignedShort((byte) 65);
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "ml.B(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    public static void releaseStatics(byte param0) {
        int var1 = -26 / ((-12 - param0) / 42);
        field_a = null;
    }

    final static boolean isAsciiLetter(int param0, char param1) {
        if (param0 != -130697146) {
          field_a = (IndexedSprite) null;
          if (param1 < 65) {
            if (97 > param1) {
              return false;
            }
            if (122 >= param1) {
              return true;
            }
            return false;
          }
          if (90 >= param1) {
            return true;
          }
          if (97 > param1) {
            return false;
          }
          if (122 >= param1) {
            return true;
          }
          return false;
        }
        if (param1 >= 65) {
          if (90 >= param1) {
            return true;
          }
          if (97 > param1) {
            return false;
          }
          if (122 >= param1) {
            return true;
          }
          return false;
        }
        if (97 > param1) {
          return false;
        }
        if (122 >= param1) {
          return true;
        }
        return false;
    }

    static {
    }
}
