/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class TBomberAnimation extends EventAnimation {
    static int field_v;
    private boolean field_z;
    private boolean field_x;
    private TBomberEvent field_w;
    static java.awt.Canvas field_y;

    TBomberAnimation(BattleScreen param0, TBomberEvent param1, boolean param2) {
        super(param0, param1);
        this.field_z = false;
        try {
          this.field_x = param2 ? true : false;
          this.field_w = param1;
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "dca.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ')');
        }
    }

    public static void clearGameCanvasReference(byte param0) {
        field_y = null;
        if (param0 != -87) {
          PacketBuffer var2 = (PacketBuffer) null;
          TBomberAnimation.decodeBattleEffect((byte) 46, (PacketBuffer) null);
        }
    }

    private final void checkBomberAnimationGuard(byte param0) {
        if (param0 != 68) {
          this.field_z = false;
        }
    }

    final boolean isFinished(byte param0) {
        BomberTileDropAnimation var2 = null;
        if (this.field_x) {
          return true;
        }
        if (this.field_m.isLinked((byte) -106)) {
          return false;
        }
        int fieldTemp$0 = this.field_l - 1;
        this.field_l = this.field_l - 1;
        if (fieldTemp$0 < 0) {
          int var2_int = -97 % ((71 - param0) / 47);
          this.checkBomberAnimationGuard((byte) 68);
          return true;
        }
        if (!this.field_z) {
          this.field_w.creature.resolveCreatureView(-27449, this.screen).playAnimation(-1, 7);
          var2 = new BomberTileDropAnimation(this.screen, this.field_w.field_q, this.field_w.field_t);
          ((TileEffect) ((Object) var2)).attachTileEffect(0);
          this.field_z = true;
        }
        return false;
    }

    final static EventEffect decodeBattleEffect(byte param0, PacketBuffer param1) {
        EventEffect stackIn_4_0 = null;
        EventEffect stackIn_8_0 = null;
        EventEffect stackIn_11_0 = null;
        EventEffect stackIn_14_0 = null;
        EventEffect stackIn_19_0 = null;
        EventEffect stackIn_23_0 = null;
        Object stackIn_31_0 = null;
        EventEffect stackIn_33_0 = null;
        EventEffect stackIn_35_0 = null;
        EventEffect stackIn_37_0 = null;
        EventEffect stackIn_39_0 = null;
        EventEffect stackIn_41_0 = null;
        EventEffect stackIn_43_0 = null;
        EventEffect stackIn_45_0 = null;
        EventEffect stackIn_47_0 = null;
        EventEffect stackIn_49_0 = null;
        EventEffect stackIn_51_0 = null;
        RuntimeException stackIn_54_0 = null;
        StringBuilder stackIn_54_1 = null;
        String stackIn_55_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        try {
          if (param0 != 102) {
            field_v = 111;
          }
          var2_int = param1.readUnsignedByte(16711935);
          if (1 == var2_int) {
            stackIn_4_0 = AccountNameValidation.decodeDamageEffect(param1, -127);
            return stackIn_4_0;
          }
          if (var2_int == 2) {
            stackIn_51_0 = RefreshingEvent.decodePlaceCreatureEffect(param1, -119);
            return stackIn_51_0;
          }
          if (var2_int == 3) {
            stackIn_8_0 = TargetedAttackEvent.decodeMoveCreatureToTileEffect(-30, param1);
            return stackIn_8_0;
          }
          if (4 == var2_int) {
            stackIn_11_0 = MemberAccessMessages.decodeTileDamageEffect(-22833, param1);
            return stackIn_11_0;
          }
          if (5 == var2_int) {
            stackIn_14_0 = LobbyChatEntry.decodeAllCreatureHealthEffect(true, param1);
            return stackIn_14_0;
          }
          if (6 == var2_int) {
            stackIn_49_0 = CreatureProfile.readSetFriendlyEffect(1, param1);
            return stackIn_49_0;
          }
          if (var2_int == 7) {
            stackIn_47_0 = WhirlpoolDigest.decodeDisableMoveSlotEffect(param1, (byte) 120);
            return stackIn_47_0;
          }
          if (var2_int == 8) {
            stackIn_19_0 = TextFieldValidator.decodeSnowEffect(param1, param0 - 93);
            return stackIn_19_0;
          }
          if (var2_int == 9) {
            stackIn_45_0 = RasterClipScratch.decodeArmPetAttackEffect(param1, false);
            return stackIn_45_0;
          }
          if (10 == var2_int) {
            stackIn_23_0 = DualLinkNode.decodeRemoveDefeatedCreatureEffect(param1, -4479);
            return stackIn_23_0;
          }
          if (var2_int == 11) {
            stackIn_43_0 = ClamsEvent.decodeClearPendingPetAttackEffect(-1547040176, param1);
            return stackIn_43_0;
          }
          if (12 == var2_int) {
            stackIn_41_0 = OhNoEvent.decodeClearTileFlagEffect((byte) -121, param1);
            return stackIn_41_0;
          }
          if (var2_int == 13) {
            stackIn_39_0 = FridgeControlsTutorialLesson.decodeStartFloodEffect(param1, -45);
            return stackIn_39_0;
          }
          if (14 == var2_int) {
            stackIn_37_0 = LobbyRatingAndInvitePrompts.decodeStopFloodEffect(-127, param1);
            return stackIn_37_0;
          }
          if (var2_int == 15) {
            stackIn_35_0 = MoveEvent.decodeSetTileTerrainEffect(param1, 85);
            return stackIn_35_0;
          }
          if (16 == var2_int) {
            stackIn_33_0 = SectorCacheStore.decodeConsumeCreatureRemainsEffect(59, param1);
            return stackIn_33_0;
          }
          stackIn_31_0 = null;
          return (EventEffect) (stackIn_31_0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_54_0 = var2;
          stackIn_54_1 = new StringBuilder().append("dca.D(").append(param0).append(',');
          if (param1 == null) {
            stackIn_55_2 = "null";
          } else {
            stackIn_55_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_54_0), ((StringBuilder) (Object) stackIn_54_1).append(stackIn_55_2).append(')').toString());
        }
    }

    final static void registerMultiplayerClientScreens(int param0) {
        int var1 = -78 % ((param0 - 6) / 53);
        if (MoveInfoPanel.usesLimitedContent((byte) -24)) {
          return;
        }
        ClientScreenRegistration.registerClientScreen(1, true, CachedRasterTextureProvider.field_o);
        ClientScreenRegistration.registerClientScreen(2, true, MoveOrder.field_j);
        ClientScreenRegistration.registerClientScreen(4, true, MeshProjectionScratch.field_g);
    }

    static {
    }
}
