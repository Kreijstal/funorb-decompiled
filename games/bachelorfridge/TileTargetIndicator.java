/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class TileTargetIndicator extends TileEffect {
    static HomingMissilePhase field_i;
    private boolean field_f;
    static Sprite field_g;
    static String field_h;

    final static void writeHighscoreSubmissionPacket(int param0, QueuedHighscoreSubmission param1, int param2) {
        BitPacketBuffer var7 = null;
        BitPacketBuffer var8 = null;
        int var4 = 0;
        int var5 = 0;
        int var6 = BachelorFridge.field_y;
        try {
          var7 = StandardContentDialog.field_fb;
          var8 = var7;
          var8.writeCipheredByte(param0, (byte) 109);
          var8.position = var8.position + 1;
          var4 = var8.position;
          var8.writeByte(1, 0);
          var8.writeShort(param1.field_j, -116);
          var8.writeShort(param1.field_k, param2 ^ 8591);
          var8.writeShort(param1.field_f, -113);
          var8.writeInt(param1.field_h, -1615464796);
          var8.writeInt(param1.field_l, param2 - 1615456104);
          var8.writeInt(param1.field_i, -1615464796);
          var8.writeInt(param1.field_g, -1615464796);
          var8.writeByte(param1.field_m.length, param2 + 8692);
          for (var5 = 0; param1.field_m.length > var5; var5++) {
            var7.writeInt(param1.field_m[var5], -1615464796);
          }
          if (param2 != -8692) {
            field_i = (HomingMissilePhase) null;
          }
          var8.appendCrc32(var4, 19);
          var8.writeLengthByte((byte) -108, -var4 + var8.position);
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "qn.J(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ')');
        }
    }

    final void markTargetIndicatorComplete(int param0) {
        if (param0 != -26450) {
          TileTargetIndicator.fillClippedRasterRectangle(-121, -48, 112, 111, 108, 25);
          this.field_f = true;
          return;
        }
        this.field_f = true;
    }

    final static void fillClippedRasterRectangle(int param0, int param1, int param2, int param3, int param4, int param5) {
        int var10 = 0;
        int var6_int = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var11 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var6 = null;
        var11 = BachelorFridge.field_y;
        try {
          var6_int = IntHashTable.clampToRange(SpriteTileOperator.field_q, param2, GreenCreatureParticleBurst.field_n, 0);
          var7 = IntHashTable.clampToRange(SpriteTileOperator.field_q, param5, GreenCreatureParticleBurst.field_n, 0);
          if (param4 <= 28) {
            TileTargetIndicator.releaseStatics((byte) -62);
          }
          var8 = IntHashTable.clampToRange(DualLinkNode.field_l, param0, SnowAnimation.field_x, 0);
          var9 = IntHashTable.clampToRange(DualLinkNode.field_l, param1, SnowAnimation.field_x, 0);
          for (var10 = var6_int; var10 <= var7; var10++) {
            TargetedAttackEvent.fillRasterSpan(param3, var8, ShapeRasterState.field_b[var10], 7, var9);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) var6), "qn.A(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ')');
        }
    }

    final void drawTileEffectUnderlay(int param0, int param1, int param2) {
        SetFriendlyEffect.field_k.draw(param2 + 25, 10 + param0);
        if (param1 != 0) {
          this.field_f = true;
        }
    }

    TileTargetIndicator(BattleScreen param0, int param1, int param2) {
        super(param0, param1, param2);
    }

    final boolean advanceTileEffect(int param0) {
        if (param0 <= 21) {
          field_i = (HomingMissilePhase) null;
          return this.field_f;
        }
        return this.field_f;
    }

    public static void releaseStatics(byte param0) {
        field_i = null;
        field_h = null;
        field_g = null;
        if (param0 < 105) {
          TileTargetIndicator.fillClippedRasterRectangle(61, -31, 58, -104, 0, -124);
        }
    }

    final void drawTileEffectOverlay(int param0, boolean param1, int param2) {
        if (!param1) {
          field_g = (Sprite) null;
        }
    }

    static {
        field_i = new HomingMissilePhase();
        field_h = "Try changing the following settings:  ";
    }
}
