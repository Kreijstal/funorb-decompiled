/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ByteArrayPoolSupport {
    static int[] field_b;
    static int field_a;
    static MouseWheelInput field_c;

    final synchronized static byte[] acquireByteArray(int param0, int param1) {
        int fieldTemp$3 = 0;
        int fieldTemp$4 = 0;
        int fieldTemp$5 = 0;
        int var2 = 0;
        int dupTemp$6 = 0;
        byte[][] arrayValue$7 = null;
        byte[] var2_ref_byte__;
        byte[] var3;
        byte[] var2_ref_byte__Lifetime1;
        byte[] var2_ref_byte__Lifetime2;
        if (param0 == 100 &&
          ClanLabelAndArtworkState.field_b > 0) {
          fieldTemp$3 = ClanLabelAndArtworkState.field_b - 1;
          ClanLabelAndArtworkState.field_b = ClanLabelAndArtworkState.field_b - 1;
          var2_ref_byte__ = FreezerAssetLoader.field_p[fieldTemp$3];
          FreezerAssetLoader.field_p[ClanLabelAndArtworkState.field_b] = null;
          return var2_ref_byte__;
        }
        if (param0 == param1 &&
          LobbyAcceptActionState.field_h > 0) {
          fieldTemp$4 = LobbyAcceptActionState.field_h - 1;
          LobbyAcceptActionState.field_h = LobbyAcceptActionState.field_h - 1;
          var2_ref_byte__Lifetime1 = BananarangEvent.field_q[fieldTemp$4];
          BananarangEvent.field_q[LobbyAcceptActionState.field_h] = null;
          return var2_ref_byte__Lifetime1;
        }
        if (param0 == 30000 &&
          0 < MouseWheelInput.field_d) {
          fieldTemp$5 = MouseWheelInput.field_d - 1;
          MouseWheelInput.field_d = MouseWheelInput.field_d - 1;
          var2_ref_byte__Lifetime2 = LobbyRosterPanel.field_zb[fieldTemp$5];
          LobbyRosterPanel.field_zb[MouseWheelInput.field_d] = null;
          return var2_ref_byte__Lifetime2;
        }
        if (TimedAreaAttackAnimation.field_o != null) {
          for (var2 = 0; var2 < GameOptionButton.field_xb.length; var2++) {
            if (GameOptionButton.field_xb[var2] == param0 &&
              TextureLine.field_g[var2] > 0) {
              dupTemp$6 = TextureLine.field_g[var2] - 1;
              arrayValue$7 = TimedAreaAttackAnimation.field_o[var2];
              TextureLine.field_g[var2] = dupTemp$6;
              var3 = arrayValue$7[dupTemp$6];
              TimedAreaAttackAnimation.field_o[var2][TextureLine.field_g[var2]] = null;
              return var3;
            }
          }
        }
        return new byte[param0];
    }

    public static void releaseStatics(int param0) {
        if (param0 != 0) {
          return;
        }
        field_b = null;
        field_c = null;
    }

    final static void drawMoveTooltip(double param0, int param1, MoveDefinition param2, byte param3, int param4, int param5, int param6) {
        try {
          IconButtonMenuScreen.drawMoveTooltip(param6, false, 20, param2, param1, param5, param4, false, param0);
          if (param3 != 74) {
            ByteArrayPoolSupport.acquireByteArray(71, -102);
          }
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "sd.A(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ',' + param3 + ',' + param4 + ',' + param5 + ',' + param6 + ')');
        }
    }

    final static void writeOptionalCreatureOrder(byte param0, PacketBuffer param1, CreatureOrder param2) {
        if (param2 == null) {
          param1.writeByte(-1, param0 - 124);
          return;
        }
        try {
          param1.writeByte(param2.field_f, 0);
          if (param0 != 124) {
            ByteArrayPoolSupport.acquireByteArray(62, 123);
          }
          param1.writeShort(param2.moveId, -112);
          FlirtAnimation.writePackedCreatureReference(param2.creature, 110, param1);
          param2.writeOrderPayload(param0 ^ 14, param1);
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "sd.C(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    static {
    }
}
