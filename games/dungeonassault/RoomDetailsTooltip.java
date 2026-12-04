/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class RoomDetailsTooltip extends DungeonTooltip {
    static RgbSprite field_g;
    static int field_f;
    private DungeonTileState field_d;
    private DungeonRoomType field_h;
    static String[] field_e;

    private final RgbSprite renderRoomDetailsSprite(boolean param0, int param1) {
        StatusEffectIndicator[] stackIn_3_0 = null;
        boolean stackIn_9_0 = false;
        int stackIn_13_0 = 0;
        int stackIn_15_1 = 0;
        String var3;
        String[] var4;
        int var5;
        int var6;
        int var7;
        StatusEffectIndicator[] var8;
        int var9;
        RgbSprite var10;
        int var12;
        int var14;
        int var15;
        AnimatedTooltipDisplay var16;
        int var17;
        String[] var18;
        String var19;
        StatusEffectIndicator[] var20;
        StatusEffectIndicator var21;
        int var9Lifetime1;
        int var12Lifetime1;
        var15 = DungeonAssault.field_K;
        NormalMappedRenderTargetStack.saveRenderTarget();
        var3 = InteractiveWidget.field_H.substituteNamedPlaceholders(this.field_h.field_t, (byte) -48);
        var4 = DialControlRenderer.wrapTextToWidthLimits(var3, new int[]{param1}, -98, ChatMessage.field_b);
        var5 = var4.length;
        var6 = (var5 + 2) * ChatMessage.field_b.field_H + ChatMessage.field_b.field_E;
        var7 = ChatMessage.field_b.field_H;
        if (null != this.field_d) {
          stackIn_3_0 = this.field_d.field_f;
        } else {
          stackIn_3_0 = null;
        }
        var8 = stackIn_3_0;
        if (var8 != null) {
          var6 = var6 + (var8.length + 1) * DungeonOverviewScreen.field_v.field_H;
        }
        if (null != this.field_d) {
          stackIn_9_0 = this.field_d.field_i;
        } else {
          stackIn_9_0 = this.field_h.field_b;
        }
        var9 = stackIn_9_0 ? 1 : 0;
        stackIn_13_0 = var9;
        if (this.field_h.field_g != 2 &&
          this.field_h.field_g != 1 &&
          this.field_h.field_g != 3) {
          stackIn_15_1 = 0;
        } else {
          stackIn_15_1 = 1;
        }
        var9Lifetime1 = stackIn_13_0 & stackIn_15_1;
        if (var9Lifetime1 != 0) {
          var6 = var6 + 2 * DungeonOverviewScreen.field_v.field_H;
        }
        var10 = new RgbSprite(param1, var6);
        var10.bindAsRenderTarget();
        DungeonOverviewScreen.field_v.drawCentred(this.field_h.field_z.toUpperCase(), param1 >> 1, var7, 16777215, -1);
        var7 = var7 + ChatMessage.field_b.field_H * 2;
        if (!param0) {
          var16 = (AnimatedTooltipDisplay) null;
          this.showTooltipInDisplay(80, (AnimatedTooltipDisplay) null);
        }
        var18 = var4;
        for (var12 = 0; var12 < var18.length; var12++) {
          var19 = var18[var12];
          ChatMessage.field_b.drawCentred(var19, param1 >> 1, var7, 16777215, -1);
          var7 = var7 + ChatMessage.field_b.field_H;
        }
        if (var9Lifetime1 != 0) {
          var7 = var7 + ChatMessage.field_b.field_H;
          if (2 == this.field_h.field_g) {
            DungeonOverviewScreen.field_v.drawCentred(CheckboxWidget.field_K, param1 >> 1, var7, 16711680, -1);
          } else {
            if (this.field_h.field_g != 1) {
              if (3 == this.field_h.field_g) {
                DungeonOverviewScreen.field_v.drawCentred(SaveChangesDialog.field_m, param1 >> 1, var7, 16711680, -1);
              }
            } else {
              DungeonOverviewScreen.field_v.drawCentred(DungeonProfileState.field_a, param1 >> 1, var7, 16711680, -1);
            }
          }
          var7 = var7 + ChatMessage.field_b.field_H;
        }
        if (var8 != null) {
          var7 = var7 + ChatMessage.field_b.field_H;
          var20 = var8;
          var17 = 0;
          var12Lifetime1 = var17;
          while (var17 < var20.length) {
            var21 = var20[var17];
            var14 = DungeonOverviewScreen.field_v.stringWidth(var21.field_b) + 24;
            var21.field_c.drawGrayModulated(-var14 + param1 >> 1, -(-var21.field_c.field_v + ChatMessage.field_b.field_H * 3 >> 1) + var7, var21.field_a);
            DungeonOverviewScreen.field_v.drawString(InteractiveWidget.field_H.substituteNamedPlaceholders(var21.field_b, (byte) -48), 24 + (-var14 + param1 >> 1), var7, var21.field_a, -1);
            var7 = var7 + ChatMessage.field_b.field_H;
            var17++;
          }
        }
        NormalMappedRenderTargetStack.restoreRenderTarget();
        return var10;
    }

    final static void requestAchievementState(int param0, byte param1) {
        if (param1 != 113) {
          RoomDetailsTooltip.requestAchievementState(123, (byte) 56);
        }
        CipherPacketBuffer var2 = DungeonRoomType.field_B;
        var2.writeCipheredByte((byte) -82, param0);
        var2.writeByte(6, 1);
        var2.writeByte(6, 2);
    }

    final RgbSprite renderTooltipSprite(byte param0) {
        int var8 = 0;
        int stackIn_8_0 = 0;
        int stackIn_9_1 = 0;
        String var2;
        Object var3;
        String var4_ref_String;
        int var4;
        RgbSprite var5;
        int var6;
        Object[] var7_ref;
        int var7;
        Object var9;
        int var10;
        String var11;
        var10 = DungeonAssault.field_K;
        NormalMappedRenderTargetStack.saveRenderTarget();
        var2 = this.field_h.field_o;
        if (var2 == null &&
          this.field_h.field_b) {
          var2 = IndexedParticleEmitter.field_s;
        }
        var3 = null;
        if (var2 != null) {
          var4_ref_String = StandardContentDialog.substituteIndexedPlaceholders(new String[]{this.field_h.field_z.toUpperCase()}, "<col=178B8B><%0></col>", 30496);
          var11 = InteractiveWidget.field_H.substituteNamedPlaceholders(StandardContentDialog.substituteIndexedPlaceholders(new String[]{var4_ref_String}, var2, 30496), (byte) -48);
          var2 = var11;
          var3 = DialControlRenderer.wrapTextToWidthLimits(var11, new int[]{200}, -122, DungeonOverviewScreen.field_v);
        }
        stackIn_8_0 = DungeonOverviewScreen.field_v.field_H;
        if (var2 == null) {
          stackIn_9_1 = 1;
        } else {
          stackIn_9_1 = 2 + java.lang.reflect.Array.getLength(var3);
        }
        var4 = stackIn_8_0 * stackIn_9_1 + DungeonOverviewScreen.field_v.field_E;
        var5 = new RgbSprite(200, var4);
        var5.bindAsRenderTarget();
        var6 = DungeonOverviewScreen.field_v.field_H;
        DungeonOverviewScreen.field_v.drawCentred(this.field_h.field_z, 100, var6, 16777215, -1);
        var6 = var6 + DungeonOverviewScreen.field_v.field_H;
        if (var2 != null) {
          var7_ref = (Object[]) var3;
          for (var8 = 0; var7_ref.length > var8; var8++) {
            var9 = var7_ref[var8];
            var6 = var6 + DungeonOverviewScreen.field_v.field_H;
            DungeonOverviewScreen.field_v.drawCentred((String) (var9), 100, var6, 16777215, -1);
          }
        }
        NormalMappedRenderTargetStack.restoreRenderTarget();
        var7 = 119 % ((param0 + 58) / 35);
        return var5;
    }

    final void showTooltipInDisplay(int param0, AnimatedTooltipDisplay param1) {
        RgbSprite var3 = null;
        try {
          if (param0 != 0) {
            this.field_d = (DungeonTileState) null;
          }
          var3 = this.renderRoomDetailsSprite(true, -40 + param1.field_b);
          param1.showTooltipSprite(var3, 8 + var3.field_v, false, 111, -ChatMessage.field_b.field_H + param1.field_y >> 1);
        } catch (RuntimeException runtimeException) {
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) runtimeException), "bd.A(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    public static void clearDeclaredStaticReferences(int param0) {
        field_g = null;
        field_e = null;
        if (param0 < 65) {
          RoomDetailsTooltip.clearDeclaredStaticReferences(64);
        }
    }

    RoomDetailsTooltip(CombatState param0, DungeonTileState param1) {
        try {
          this.field_d = param1;
          this.field_h = this.field_d.field_h;
        } catch (RuntimeException runtimeException) {
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) runtimeException), "bd.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    RoomDetailsTooltip(DungeonRoomType param0) {
        try {
          this.field_h = param0;
          this.field_d = null;
        } catch (RuntimeException runtimeException) {
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) runtimeException), "bd.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_e = new String[]{"Connection lost - attempting to reconnect", "Connection lost - attempting to reconnect.", "Connection lost - attempting to reconnect..", "Connection lost - attempting to reconnect..."};
    }
}
