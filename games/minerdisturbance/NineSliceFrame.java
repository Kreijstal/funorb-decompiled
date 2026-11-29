/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class NineSliceFrame {
    static int field_b;
    private Sprite[] field_a;

    final static void playMineVictoryMusic(byte param0) {
        if (param0 != -116) {
          NineSliceFrame.playMineVictoryMusic((byte) 39);
          LabeledCheckboxRenderer.playMusicAtFullVolume(false, DualLinkNode.field_s, 0);
          return;
        }
        LabeledCheckboxRenderer.playMusicAtFullVolume(false, DualLinkNode.field_s, 0);
    }

    final void drawFrame(int param0, int param1, int param2, int param3, int param4) {
        ArchiveIndex.drawNineSliceFrame(param1, param0, param4, param2, (byte) 36, this.field_a);
        if (param3 != 26202) {
          ResourceArchive var7 = (ResourceArchive) null;
          NineSliceFrame.loadFirstIndexedSpriteById(-113, (ResourceArchive) null, 32, -45);
        }
    }

    final static IndexedSprite loadFirstIndexedSpriteById(int param0, ResourceArchive param1, int param2, int param3) {
        RuntimeException var4 = null;
        IndexedSprite stackIn_5_0 = null;
        IndexedSprite stackIn_7_0 = null;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (!Bzip2State.decodeSpriteSheetFromArchive(param3, 258, param2, param1)) {
            return null;
          }
          if (param0 == 23917) {
            stackIn_7_0 = LabeledCheckboxRenderer.buildFirstDecodedIndexedSprite(119);
            return stackIn_7_0;
          }
          stackIn_5_0 = (IndexedSprite) null;
          return stackIn_5_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_10_0 = var4;
          stackIn_10_1 = new StringBuilder().append("ac.A(").append(param0).append(',');
          if (param1 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    NineSliceFrame(Sprite[] param0) {
        try {
          this.field_a = param0;
        } catch (RuntimeException runtimeException) {
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) runtimeException), "ac.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    static {
    }
}
