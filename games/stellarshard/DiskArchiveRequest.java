/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class DiskArchiveRequest extends ArchiveRequest {
    SectorCacheStore field_B;
    static String field_H;
    static int[] field_F;
    byte[] field_D;
    int field_C;
    static int field_I;
    static AccountRequestState field_E;

    final static IndexedSprite buildFirstDecodedIndexedSprite(int param0) {
        IndexedSprite var1 = null;
        if (param0 >= 88) {
          var1 = new IndexedSprite(StripedProgressWidget.field_G, AccountCreationActions.field_b, ArchiveGroupLoadingStatus.field_c[0], RasterBuffer.field_c[0], ArchiveLoadStep.field_b[0], ClientClock.field_d[0], ClientClock.field_b[0], ObjectCacheEntry.field_w);
          ResizableModalDialog.clearSpriteDecoderScratch((byte) -113);
          return var1;
        }
        return (IndexedSprite) null;
    }

    final int getProgressPercent(boolean param0) {
        if (!param0) {
          return 30;
        }
        if (this.field_w) {
          return 0;
        }
        return 100;
    }

    public static void clearStaticReferences(int param0) {
        field_E = null;
        field_F = null;
        int var1 = 27 % ((-59 - param0) / 48);
        field_H = null;
    }

    DiskArchiveRequest() {
    }

    final static IndexedSprite loadNamedIndexedSprite(String param0, ResourceArchive param1, byte param2, String param3) {
        int var4_int = 0;
        RuntimeException var4 = null;
        int var5 = 0;
        int var6 = 0;
        IndexedSprite stackIn_1_0 = null;
        RuntimeException stackIn_4_0 = null;
        StringBuilder stackIn_4_1 = null;
        String stackIn_5_2 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var4_int = param1.getGroupIdByName(param3, (byte) -118);
          var6 = -52 % ((param2 - 71) / 55);
          var5 = param1.getFileIdByName(var4_int, param0, (byte) -11);
          stackIn_1_0 = IndexedSpriteLoader.loadFirstIndexedSpriteById(var4_int, param1, var5, true);
          return stackIn_1_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_4_0 = var4;
          stackIn_4_1 = new StringBuilder().append("el.B(");
          if (param0 == null) {
            stackIn_5_2 = "null";
          } else {
            stackIn_5_2 = "{...}";
          }
          stackIn_7_1 = ((StringBuilder) (Object) stackIn_4_1).append(stackIn_5_2).append(',');
          if (param1 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          stackIn_10_1 = ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw SavedRasterState.wrapClientException((Throwable) ((Object) stackIn_4_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(')').toString());
        }
    }

    final byte[] getData(int param0) {
        if (this.field_w) {
          throw new RuntimeException();
        }
        if (param0 == -27203) {
          return this.field_D;
        }
        this.getProgressPercent(true);
        return this.field_D;
    }

    static {
        field_F = new int[]{3, 6, 5, 6, 7, 4};
        field_H = "This password contains your email address, and would be easy to guess";
    }
}
