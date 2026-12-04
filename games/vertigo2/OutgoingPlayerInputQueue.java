/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class OutgoingPlayerInputQueue {
    static String field_c;
    static long[] field_d;
    private int field_a;
    static BitmapFont field_f;
    static UiPanel field_g;
    static String field_h;
    private IntrusiveDeque field_e;
    static Archive field_b;

    final int acknowledgeInputSequence(byte param0, int param1) {
        IntrusiveDequeCursor var4 = null;
        PlayerInputBatch var5 = null;
        int var6 = Vertigo2.field_L ? 1 : 0;
        if (param0 != -17) {
          return -89;
        }
        PlayerInputBatch var3 = (PlayerInputBatch) (this.field_e.beginForward((byte) -30));
        while (var3 != null) {
          if (param1 == var3.field_q) {
            var4 = new IntrusiveDequeCursor(this.field_e);
            var5 = (PlayerInputBatch) (var4.beginBackwardAt(var3, 3));
            while (var5 != null) {
              var5.unlink(param0 ^ -19);
              var5 = (PlayerInputBatch) (var4.nextBackward((byte) 23));
            }
            return var3.field_s;
          }
          var3 = (PlayerInputBatch) (this.field_e.nextForward(false));
        }
        return 0;
    }

    final int getInputBitsForTick(boolean param0, int param1) {
        int var4 = Vertigo2.field_L ? 1 : 0;
        PlayerInputBatch var3 = (PlayerInputBatch) (this.field_e.beginBackward((byte) 100));
        while (var3 != null) {
          if (param1 >= var3.field_s &&
            !(10 + var3.field_s <= param1)) {
            return var3.field_o[param1 - var3.field_s];
          }
          var3 = (PlayerInputBatch) (this.field_e.nextBackward(39));
        }
        if (!param0) {
          return -20;
        }
        return -1;
    }

    final int getPendingInputBatchCount(int param0) {
        if (param0 != 16777215) {
          return 90;
        }
        return this.field_e.size(true);
    }

    final void writeQueuedInputBatches(boolean param0) {
        BitPacketBuffer var2;
        PlayerInputBatch var3;
        int var4;
        var4 = Vertigo2.field_L ? 1 : 0;
        var2 = LobbyRoom.field_Wb;
        if (param0) {
          return;
        }
        var3 = (PlayerInputBatch) (this.field_e.beginBackward((byte) 100));
        while (var3 != null &&
          -var2.position + var2.payload.length > 9) {
          if (!var3.field_n) {
            if (Math.random() < 0.7) {
              return;
            }
            if (!var3.isInputBatchFullOrSent((byte) 76)) {
              return;
            }
            var3.writePlayerInputBatch(0, var2);
            var3.field_n = true;
          }
          var3 = (PlayerInputBatch) (this.field_e.nextBackward(57));
        }
        return;
    }

    final void recordTickInput(int param0, int param1, int param2) {
        if (param2 != 7829367) {
          field_h = (String) null;
        }
        if (this.field_e.size(true) >= 254) {
          return;
        }
        PlayerInputBatch var4 = (PlayerInputBatch) (this.field_e.beginForward((byte) -125));
        if (var4 == null) {
          var4 = new PlayerInputBatch(this.field_a, param0);
          this.field_e.addFirst(var4, false);
        } else {
          if (var4.isInputBatchFullOrSent((byte) 76)) {
            var4 = new PlayerInputBatch(this.field_a, param0);
            this.field_e.addFirst(var4, false);
          }
        }
        var4.appendPackedPlayerInput(param1, param2 - 7829378);
    }

    final static int getCurrentYear(boolean param0) {
        if (param0) {
          return -24;
        }
        return 1900 + new Date().getYear();
    }

    public static void clearStaticReferences(int param0) {
        field_g = null;
        field_b = null;
        field_c = null;
        field_d = null;
        field_h = null;
        if (param0 != 1) {
          return;
        }
        field_f = null;
    }

    final int drawInputQueueDiagnostics(int param0, int param1, byte param2, int param3, int param4) {
        Object var16 = null;
        int var17 = Vertigo2.field_L ? 1 : 0;
        int var6 = param4 / 5;
        int var7 = param1 / 4;
        int var8 = (640 - 2 * var6) / (param4 + var6);
        int var9 = this.field_e.size(true) / var8;
        int var10 = this.field_e.size(true) - var9 * var8;
        if (var9 == 0 &&
          var10 == 0) {
          return param3;
        }
        param3 = param3 - var7;
        SoftwareRasterizer.fillRectangleAlpha(var6, param3 - var7 - 2 * (var7 + param1), 640 - 2 * var6, (param1 + var7) * 2 + var7, 1, 200);
        SoftwareRasterizer.drawRectangleOutline(var6, -((var7 + param1) * 2) + (param3 - var7), 640 - 2 * var6, var7 + (param1 + var7) * 2, 16777215);
        param3 = param3 - (param1 + var7);
        int var11 = var6 * 2;
        int var12 = (param1 + ArchiveNetworkClient.field_c.field_z + ArchiveNetworkClient.field_c.field_M) / 2;
        SoftwareRasterizer.drawRectangleOutline(var11, param3, param4, param1, 16776960);
        var11 = var11 + (var6 + param4);
        String var18 = "start <gt>= auth tic";
        ArchiveNetworkClient.field_c.drawString(var18, var11, var12 + param3, 16777215, -1);
        var11 = var11 + (ArchiveNetworkClient.field_c.maxLineWidth(var18, 640) + var6);
        SoftwareRasterizer.drawRectangleOutline(var11, param3, param4, param1, 16711680);
        String var19 = "end <lt>= auth tic";
        var11 = var11 + (param4 + var6);
        ArchiveNetworkClient.field_c.drawString(var19, var11, param3 + var12, 16777215, -1);
        var11 = var11 + (var6 + ArchiveNetworkClient.field_c.maxLineWidth(var19, 640));
        SoftwareRasterizer.drawRectangleOutline(var11, param3, param4, param1, 65280);
        var11 = var11 + (param4 + var6);
        String var20 = "startTic<lt>=authoritativeTic&&authoritativeTic<lt>endTic";
        ArchiveNetworkClient.field_c.drawString(var20, var11, var12 + param3, 16777215, -1);
        var11 = var11 + (var6 + ArchiveNetworkClient.field_c.maxLineWidth(var20, 640));
        param3 = param3 - (var7 + param1);
        var11 = 2 * var6;
        SoftwareRasterizer.fillRectangleAlpha(var11, param3, param4, param1, 34816, 180);
        String var21 = "got ack";
        var11 = var11 + (param4 + var6);
        ArchiveNetworkClient.field_c.drawString(var21, var11, param3 + var12, 16777215, -1);
        if (param2 != 51) {
          this.acknowledgeInputSequence((byte) -125, 58);
        }
        var11 = var11 + (var6 + ArchiveNetworkClient.field_c.maxLineWidth(var21, 640));
        SoftwareRasterizer.fillRectangleAlpha(var11, param3, param4, param1, 8912896, 180);
        var11 = var11 + (var6 + param4);
        String var22 = "transmitted";
        String var13 = var22;
        ArchiveNetworkClient.field_c.drawString(var13, var11, param3 + var12, 16777215, -1);
        var11 = var11 + (var6 + ArchiveNetworkClient.field_c.maxLineWidth(var22, 640));
        SoftwareRasterizer.fillRectangleAlpha(var11, param3, param4, param1, 7829367, 180);
        String var23 = "not transmitted";
        var13 = var23;
        var11 = var11 + (param4 + var6);
        ArchiveNetworkClient.field_c.drawString(var13, var11, param3 + var12, 16777215, -1);
        var11 = var11 + (ArchiveNetworkClient.field_c.maxLineWidth(var23, 640) + var6);
        param3 = param3 - var7 * 2;
        if (0 == var10) {
          var10 = var8;
        }
        param3 = param3 - (var7 + param1);
        int var14 = -((param4 + var6) * (var8 - var10)) - var6 + (640 - param4);
        int var15 = var10;
        PlayerInputBatch var16_ref = (PlayerInputBatch) (this.field_e.beginForward((byte) -24));
        while (var16_ref != null) {
          if (var16_ref.field_n) {
            SoftwareRasterizer.fillRectangleAlpha(var14, param3, param4, param1, 8912896, 180);
          } else {
            SoftwareRasterizer.fillRectangleAlpha(var14, param3, param4, param1, 7829367, 180);
          }
          if (var16_ref.field_s > param0) {
            SoftwareRasterizer.drawRectangleOutline(var14, param3, param4, param1, 16776960);
          } else {
            if (var16_ref.field_s + 10 > param0) {
              SoftwareRasterizer.drawRectangleOutline(var14, param3, param4, param1, 65280);
            } else {
              SoftwareRasterizer.drawRectangleOutline(var14, param3, param4, param1, 16711680);
            }
          }
          var15--;
          var14 = var14 - (param4 + var6);
          if (var15 == 0) {
            param3 = param3 - (var7 + param1);
            var15 = var8;
            var14 = -param4 + (640 - var6);
          }
          var16_ref = (PlayerInputBatch) (this.field_e.nextForward(false));
        }
        return param3;
    }

    final static void resetAccountPromptState(byte param0) {
        ModalDialog.field_J = false;
        SpriteTextureMeshRenderer.field_e = null;
        LevelSelectionList.field_z = null;
        TickMarkSliderStyle.field_g = null;
        BirthDateValidationStatus.field_b = null;
        if (param0 != 47) {
          field_f = (BitmapFont) null;
        }
    }

    OutgoingPlayerInputQueue(int param0, int param1) {
        this.field_a = param0;
        if (this.field_a >= 0) {
          this.field_e = new IntrusiveDeque();
        }
    }

    static {
        field_c = "Red got <%0>. Blue got <%1>.";
        field_d = new long[32];
        field_h = "New medal awarded!";
    }
}
