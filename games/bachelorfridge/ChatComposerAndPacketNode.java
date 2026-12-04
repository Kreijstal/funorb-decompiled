/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ChatComposerAndPacketNode extends IntrusiveNode {
    static int[] field_f;

    final static void updateChatComposerPanel(int param0, int param1, int param2, boolean param3, String param4, int param5, int param6, int param7) {
        RuntimeException var8 = null;
        RuntimeException stackIn_20_0 = null;
        StringBuilder stackIn_20_1 = null;
        String stackIn_21_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (0 != ResetAnimation.field_w.field_R &&
            !AlphaWidgetContainer.field_I) {
            if (ToggleBoxPainter.field_j) {
              HomingMissileEvent.resetChatComposer(120);
            } else {
              CreatureSpriteRenderer.field_q = true;
            }
          }
          if (CreatureSpriteRenderer.field_q) {
            NetworkArchiveRequest.layoutChatComposerHeader(param0, param6, param7, (byte) -115, param6, param4, param5, param1, 20);
            IconButtonMenuScreen.field_h.updateComponentTreeInput(19842, param3);
            if (param3) {
              if (BoardChangeAnimation.field_k.field_R != 0) {
                CreatureSpriteRenderer.field_q = false;
              }
              if (ChangeCreatureStatOrHealthEffect.field_k.field_R != 0) {
                ClamsEvent.resetChatInputMode(param2 ^ 125);
                CreatureSpriteRenderer.field_q = false;
              }
            }
          }
          if (param2 == -1) {
            return;
          }
          ChatComposerAndPacketNode.clearSharedChatComposerScratch(20);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var8 = decompiledCaughtException;
          stackIn_20_0 = var8;
          stackIn_20_1 = new StringBuilder().append("jna.A(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_21_2 = "null";
          } else {
            stackIn_21_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_20_0), ((StringBuilder) (Object) stackIn_20_1).append(stackIn_21_2).append(',').append(param5).append(',').append(param6).append(',').append(param7).append(')').toString());
        }
    }

    final void readNodePacketFields(int param0, PacketBuffer param1) {
        try {
          this.key = param1.readLong(-99);
          if (param0 > -43) {
            field_f = (int[]) null;
          }
          param1.readInt(-55);
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "jna.B(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final static Sprite[] createUniformNineSliceFrame(int param0, int param1, byte param2, int param3) {
        int var6 = BachelorFridge.field_y;
        Sprite[] var7 = new Sprite[9];
        Sprite[] var4 = var7;
        var7[0] = PlayerContextMenu.createSolidSquareSprite(param1, param3, 2);
        int var5 = 1;
        if (param2 != 106) {
          return (Sprite[]) null;
        }
        while (9 > var5) {
          var7[var5] = var7[0];
          var5++;
        }
        var4[4] = PlayerContextMenu.createSolidSquareSprite(64, param0, 2);
        return var4;
    }

    ChatComposerAndPacketNode() {
    }

    public static void clearSharedChatComposerScratch(int param0) {
        if (param0 == 30862) {
          field_f = null;
          return;
        }
        String var2 = (String) null;
        ChatComposerAndPacketNode.updateChatComposerPanel(-29, 74, 14, false, (String) null, -5, 108, 69);
        field_f = null;
    }

    final static void refreshChatComposer(boolean param0, boolean param1) {
        BoardTile.renderInterfaceLayers(param1, (byte) 31);
        MassPoisonEvent.drawChatOverlayAndQuickChat((byte) -74, param1);
        if (param0) {
          return;
        }
        field_f = (int[]) null;
    }

    static {
        field_f = new int[256];
    }
}
