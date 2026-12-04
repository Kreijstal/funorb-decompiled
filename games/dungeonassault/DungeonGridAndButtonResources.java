/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class DungeonGridAndButtonResources {
    static int[] field_c;
    static ButtonSelectionGroup field_d;
    static int field_b;
    static RgbSprite field_a;

    public static void clearStaticReferences(byte param0) {
        field_c = null;
        field_d = null;
        field_a = null;
        if (param0 != -73) {
          field_a = (RgbSprite) null;
        }
    }

    final static RgbSprite[] buildDecodedOpaqueSprites(int param0) {
        int var2 = 0;
        int var3 = 0;
        byte[] var4 = null;
        int[] var5 = null;
        int var6 = 0;
        int var7 = DungeonAssault.field_K;
        RgbSprite[] var1 = new RgbSprite[CheckboxRenderer.field_d];
        for (var2 = param0; var2 < CheckboxRenderer.field_d; var2++) {
          var3 = DialControlRenderer.field_k[var2] * DecodedSpriteMetrics.field_f[var2];
          var4 = DecodedSpritePixelBuffers.field_q[var2];
          var5 = new int[var3];
          for (var6 = 0; var6 < var3; var6++) {
            var5[var6] = CachedResourceArchiveFactory.field_b[ChatMessageBuffer.bitwiseAnd(255, (int) var4[var6])];
          }
          var1[var2] = new RgbSprite(FindDragonDialog.field_x, DualLinkHashTable.field_i, MusicPatchPcmStream.field_t[var2], RichTextLayout.field_g[var2], DecodedSpriteMetrics.field_f[var2], DialControlRenderer.field_k[var2], var5);
        }
        SpriteDecodeBufferCleanup.clearDecodedSpriteBuffers(500);
        return var1;
    }

    final static void connectAdjacentDungeonRegions(int param0, int param1) {
        int var2 = 0;
        int var3 = 0;
        if (param0 >= -124) {
          field_c = (int[]) null;
        }
        if (param1 < DungeonGridDimensions.field_d * (-1 + DungeonGridDimensions.field_j)) {
          var2 = DungeonGridDimensions.field_j * (param1 / (-1 + DungeonGridDimensions.field_j)) + param1 % (-1 + DungeonGridDimensions.field_j);
          var3 = 1 + var2;
        } else {
          var2 = -(DungeonGridDimensions.field_d * (-1 + DungeonGridDimensions.field_j)) + param1;
          var3 = var2 + DungeonGridDimensions.field_j;
        }
        int var4 = QueuedBinaryServiceSubmission.field_j[var2];
        int var5 = QueuedBinaryServiceSubmission.field_j[var3];
        if (var5 != var4) {
          SocialContactNode.field_Jb.setBit(param1, -116);
          UiWidget.replaceDungeonRegionLabel(var5, (byte) -113, var4);
        }
    }

    static {
        field_c = CheckboxWidget.buildColorRamp(16777215, 8421504, 64);
    }
}
