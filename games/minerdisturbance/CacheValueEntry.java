/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

abstract class CacheValueEntry extends DualLinkNode {
    static String field_u;
    int field_y;
    static Sprite field_x;
    static Sprite field_w;
    static int[] field_z;
    static MeshMaterial[] field_v;

    final static void closeArchiveAndCacheServices(boolean param0) {
        try {
          int var1_int = 0;
          Throwable decompiledCaughtException = null;
          IOException var1 = null;
          RuntimeException var1_ref = null;
          IOException var2 = null;
          int var3 = 0;
          var3 = MinerDisturbance.field_ab;
          try {
            if (CenterCameraOnMinerAction.field_c != null) {
              CenterCameraOnMinerAction.field_c.close((byte) 35);
            }
            if (SocketArchiveNetworkClient.field_r != null) {
              SocketArchiveNetworkClient.field_r.shutdown((byte) -32);
            }
            if (null != UiWidget.field_z) {
              try {
                UiWidget.field_z.close(-30821);
              } catch (java.io.IOException decompiledCaughtParameter0) {
                decompiledCaughtException = decompiledCaughtParameter0;
                var1 = (IOException) (Object) decompiledCaughtException;
              }
            }
            if (GrowableIntArray.field_h != null) {
              for (var1_int = 0; GrowableIntArray.field_h.length > var1_int; var1_int++) {
                if (GrowableIntArray.field_h[var1_int] != null) {
                  try {
                    GrowableIntArray.field_h[var1_int].close(-30821);
                  } catch (java.io.IOException decompiledCaughtParameter1) {
                    decompiledCaughtException = decompiledCaughtParameter1;
                    var2 = (IOException) (Object) decompiledCaughtException;
                  }
                }
              }
            }
            if (!param0) {
              CacheValueEntry.clearStaticReferences((byte) 56);
            }
            return;
          } catch (java.lang.RuntimeException decompiledCaughtParameter2) {
            decompiledCaughtException = decompiledCaughtParameter2;
            var1_ref = (RuntimeException) (Object) decompiledCaughtException;
            throw DelimitedTextField.wrapClientException((Throwable) ((Object) var1_ref), "bl.J(" + param0 + ')');
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    abstract boolean isWeaklyRetained(int param0);

    abstract Object getCachedValue(int param0);

    final static boolean hasSolidTileContact(int param0) {
        if (IsaacRandom.field_i < param0) {
          if (AccountRequestState.field_k < 0) {
            return false;
          }
          if (GuestPlayConfirmationForm.field_O[99]) {
            return false;
          }
          if (2 == PlaceRockEditorTool.field_f) {
            return false;
          }
          if (!MineEquipmentState.field_b[4]) {
            return false;
          }
          if (PlaceSnowEditorTool.field_d < -30 &&
            PlaceSilverOreEditorTool.field_e[NanoFrameTimer.field_k - 1][SavedDataWriteRequest.field_t].isSolidTile()) {
            if (MidiPcmStream.field_K == -1) {
              return true;
            }
            if (PlaceSnowEditorTool.field_d <= 30) {
              return false;
            }
            if (!PlaceSilverOreEditorTool.field_e[NanoFrameTimer.field_k + 1][SavedDataWriteRequest.field_t].isSolidTile()) {
              return false;
            }
            if (MidiPcmStream.field_K == 1) {
              return true;
            }
            return false;
          }
          if (PlaceSnowEditorTool.field_d <= 30) {
            return false;
          }
          if (!PlaceSilverOreEditorTool.field_e[NanoFrameTimer.field_k + 1][SavedDataWriteRequest.field_t].isSolidTile()) {
            return false;
          }
          if (MidiPcmStream.field_K != 1) {
            return false;
          }
          return true;
        }
        if (AccountRequestState.field_k >= 0) {
          if (PlaceSilverOreEditorTool.field_e[NanoFrameTimer.field_k][SavedDataWriteRequest.field_t + 1].isSolidTile()) {
            return true;
          }
          if (-80 > PlaceSnowEditorTool.field_d &&
            PlaceSilverOreEditorTool.field_e[NanoFrameTimer.field_k - 1][SavedDataWriteRequest.field_t + 1].isSolidTile()) {
            return true;
          }
          if (PlaceSnowEditorTool.field_d > 80 &&
            PlaceSilverOreEditorTool.field_e[1 + NanoFrameTimer.field_k][1 + SavedDataWriteRequest.field_t].isSolidTile()) {
            return true;
          }
          if (AccountRequestState.field_k >= 0 &&
            !GuestPlayConfirmationForm.field_O[99] &&
            2 != PlaceRockEditorTool.field_f &&
            MineEquipmentState.field_b[4]) {
            if (PlaceSnowEditorTool.field_d < -30 &&
              PlaceSilverOreEditorTool.field_e[NanoFrameTimer.field_k - 1][SavedDataWriteRequest.field_t].isSolidTile()) {
              if (MidiPcmStream.field_K == -1) {
                return true;
              }
              if (PlaceSnowEditorTool.field_d > 30 &&
                PlaceSilverOreEditorTool.field_e[NanoFrameTimer.field_k + 1][SavedDataWriteRequest.field_t].isSolidTile() &&
                MidiPcmStream.field_K == 1) {
                return true;
              }
              return false;
            }
            if (PlaceSnowEditorTool.field_d > 30 &&
              PlaceSilverOreEditorTool.field_e[NanoFrameTimer.field_k + 1][SavedDataWriteRequest.field_t].isSolidTile() &&
              MidiPcmStream.field_K == 1) {
              return true;
            }
          }
          return false;
        }
        if (AccountRequestState.field_k < 0) {
          return false;
        }
        if (GuestPlayConfirmationForm.field_O[99]) {
          return false;
        }
        if (2 == PlaceRockEditorTool.field_f) {
          return false;
        }
        if (!MineEquipmentState.field_b[4]) {
          return false;
        }
        if (PlaceSnowEditorTool.field_d >= -30) {
          if (PlaceSnowEditorTool.field_d <= 30) {
            return false;
          }
          if (!PlaceSilverOreEditorTool.field_e[NanoFrameTimer.field_k + 1][SavedDataWriteRequest.field_t].isSolidTile()) {
            return false;
          }
          if (MidiPcmStream.field_K != 1) {
            return false;
          }
          return true;
        }
        if (!PlaceSilverOreEditorTool.field_e[NanoFrameTimer.field_k - 1][SavedDataWriteRequest.field_t].isSolidTile()) {
          if (PlaceSnowEditorTool.field_d <= 30) {
            return false;
          }
          if (!PlaceSilverOreEditorTool.field_e[NanoFrameTimer.field_k + 1][SavedDataWriteRequest.field_t].isSolidTile()) {
            return false;
          }
          if (MidiPcmStream.field_K != 1) {
            return false;
          }
          return true;
        }
        if (MidiPcmStream.field_K == -1) {
          return true;
        }
        if (PlaceSnowEditorTool.field_d <= 30) {
          return false;
        }
        if (!PlaceSilverOreEditorTool.field_e[NanoFrameTimer.field_k + 1][SavedDataWriteRequest.field_t].isSolidTile()) {
          return false;
        }
        if (MidiPcmStream.field_K == 1) {
          return true;
        }
        return false;
    }

    final static Sprite loadFirstRgbOrArgbSpriteById(int param0, ResourceArchive param1, byte param2, int param3) {
        int var4_int = 0;
        RuntimeException var4 = null;
        Object stackIn_2_0 = null;
        Sprite stackIn_4_0 = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var4_int = -121 / ((-15 - param2) / 55);
          if (Bzip2State.decodeSpriteSheetFromArchive(param0, 258, param3, param1)) {
            stackIn_4_0 = SecondaryNodeDeque.buildFirstDecodedRgbOrArgbSprite(255);
            return stackIn_4_0;
          }
          stackIn_2_0 = null;
          return (Sprite) (stackIn_2_0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_7_0 = var4;
          stackIn_7_1 = new StringBuilder().append("bl.H(").append(param0).append(',');
          if (param1 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    public static void clearStaticReferences(byte param0) {
        int var1 = 35 % ((24 - param0) / 34);
        field_w = null;
        field_z = null;
        field_u = null;
        field_v = null;
        field_x = null;
    }

    CacheValueEntry(int param0) {
        this.field_y = param0;
    }

    static {
        field_u = "<%0> <times> 2,500 = <%1>";
        field_z = new int[8192];
    }
}
