/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class FullscreenNoticeType {
    static PalettedBitmapFont field_b;
    static String field_a;

    public final String toString() {
        throw new IllegalStateException();
    }

    public static void releaseStatics(byte param0) {
        field_a = null;
        field_b = null;
        if (param0 >= -90) {
          field_a = (String) null;
        }
    }

    final static void initializeShuffledProgressMessageOrder(int param0) {
        int fieldTemp$0 = 0;
        int stackIn_21_0 = 0;
        RuntimeException decompiledCaughtException = null;
        int var1_int = 0;
        RuntimeException var1 = null;
        int var2 = 0;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        int var2Lifetime1;
        int var2Lifetime2;
        var5 = BachelorFridge.field_y;
        try {
          if (BoundedRandomAccessFile.field_e == null) {
            var1_int = BoardChange.field_k.length;
            BoundedRandomAccessFile.field_e = new int[1 + var1_int];
            for (var2 = 0; var2 < var1_int; var2++) {
              BoundedRandomAccessFile.field_e[var2] = var2;
            }
            for (var2Lifetime1 = 0; var2Lifetime1 < -1 + var1_int; var2Lifetime1++) {
              var3 = DiveBomberAnimation.nextIntBelowBound(var1_int - var2Lifetime1, BattleSoundAndDisarmState.field_a, -2147483648) + var2Lifetime1;
              if (~var3 != ~var2Lifetime1) {
                var4 = BoundedRandomAccessFile.field_e[var2Lifetime1];
                BoundedRandomAccessFile.field_e[var2Lifetime1] = BoundedRandomAccessFile.field_e[var3];
                BoundedRandomAccessFile.field_e[var3] = var4;
              }
            }
            for (var2Lifetime2 = 0; var2Lifetime2 < var1_int; var2Lifetime2++) {
              if (BoundedRandomAccessFile.field_e[var2Lifetime2] != 0) {
                continue;
              }
              BoundedRandomAccessFile.field_e[var1_int] = BoundedRandomAccessFile.field_e[1 + var2Lifetime2];
              BoundedRandomAccessFile.field_e[1 + var2Lifetime2] = -1;
              break;
            }
            stackIn_21_0 = (BoundedRandomAccessFile.field_e[0] == -1) ? 1 : 0;
            LobbyPlayerPanelAndNoiseState.field_b = stackIn_21_0;
            DraggableWidgetContainer.showProgressStatusCaption((byte) 31);
          }
          if (MonotonicClientClock.correctedCurrentTimeMillis((byte) 73) > (3500L + IntHashTable.field_a)) {
            fieldTemp$0 = LobbyPlayerPanelAndNoiseState.field_b + 1;
            LobbyPlayerPanelAndNoiseState.field_b = LobbyPlayerPanelAndNoiseState.field_b + 1;
            if (fieldTemp$0 == BoundedRandomAccessFile.field_e.length) {
              LobbyPlayerPanelAndNoiseState.field_b = 0;
            }
            DraggableWidgetContainer.showProgressStatusCaption((byte) 31);
          }
          if (param0 <= 73) {
            field_b = (PalettedBitmapFont) null;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) var1), "lo.C(" + param0 + ')');
        }
    }

    final static boolean handleFridgeStatePackets(byte param0) {
        int stackIn_16_0 = 0;
        RuntimeException decompiledCaughtException = null;
        FridgeScreen var1 = null;
        int var1_int = 0;
        RuntimeException var1_ref = null;
        int[] var2_ref_int__ = null;
        int var2 = 0;
        CreatureProfile[] var3_ref_rk__ = null;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        int[] var6 = null;
        boolean[] var7 = null;
        int var8 = 0;
        FridgeScreen var9 = null;
        boolean[] var13 = null;
        int[] var2_ref_int__Lifetime1;
        int var3Lifetime1;
        int var4Lifetime1;
        var5 = BachelorFridge.field_y;
        try {
          if (78 == IncomingGamePacketState.field_a) {
            if (null != CreatureBounceAnimation.field_m) {
              if (!CreatureBounceAnimation.field_m.hasCompletedFridgeTutorial((byte) 127)) {
                ColorFillOperator.initializeFridgeTutorialStages(0, 20208);
              }
              var9 = CreatureStatusVisual.decodeSavedFridgeScreen(0, BrickPatternOperator.field_m);
              var1 = var9;
              var2_ref_int__ = SnowSpecial.readFoodInventoryCounts(true, BrickPatternOperator.field_m);
              var3_ref_rk__ = ShapeRasterState.readFridgeFoodInventory((byte) 124, BrickPatternOperator.field_m);
              CreatureBounceAnimation.field_m.field_e = var9;
              CreatureBounceAnimation.field_m.field_f = var2_ref_int__;
              CreatureBounceAnimation.field_m.field_i = var3_ref_rk__;
              FlirtAnimation.leaveBattleForLobby((byte) -66);
            }
            MatchingFieldValidator.field_j = false;
            return true;
          }
          if (IncomingGamePacketState.field_a == 79) {
            stackIn_16_0 = (BrickPatternOperator.field_m.readUnsignedByte(16711935) == 1) ? 1 : 0;
            var1_int = stackIn_16_0;
            var6 = new int[50];
            var2_ref_int__Lifetime1 = var6;
            var3 = BrickPatternOperator.field_m.readUnsignedByte(16711935);
            for (var4 = 0; var3 > var4; var4++) {
              var6[BrickPatternOperator.field_m.readUnsignedByte(16711935)] = BrickPatternOperator.field_m.readUnsignedByte(16711935);
            }
            CreatureBounceAnimation.field_m.field_f = var2_ref_int__Lifetime1;
            LinkWidgetRenderer.closeFridgeAndResetPendingState((byte) -111, var1_int != 0);
            if (var1_int != 0) {
              LobbyChatEntry.field_f.refreshFoodStockFromSave(11);
            }
            return true;
          }
          if (IncomingGamePacketState.field_a == 80) {
            return true;
          }
          if (param0 >= -83) {
            field_a = (String) null;
          }
          if (IncomingGamePacketState.field_a != 82) {
            return false;
          }
          var7 = new boolean[50];
          var13 = var7;
          var2 = 0;
          var3Lifetime1 = BrickPatternOperator.field_m.readUnsignedByte(16711935);
          var8 = 0;
          var4Lifetime1 = var8;
          while (var8 < 50) {
            if ((var3Lifetime1 & 1 << var2) == 1 << var2) {
              var7[var8] = true;
            }
            var2++;
            if (var2 == 8) {
              var3Lifetime1 = BrickPatternOperator.field_m.readUnsignedByte(16711935);
              var2 = 0;
            }
            var8++;
          }
          LobbyChatEntry.field_f.receiveFridgeFlagsPacket(10, var13);
          return true;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1_ref = decompiledCaughtException;
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) var1_ref), "lo.A(" + param0 + ')');
        }
    }

    static {
        field_a = "Hint: to start quickly, choose 'Don't mind' for as many options as you can!";
    }
}
