/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class IterableNodeHashTable implements Iterable {
    static FullscreenNoticeType field_d;
    int field_c;
    IntrusiveNode[] buckets;
    private IntrusiveNode field_g;
    static LobbyTabLayout field_e;
    static UiPanel[] field_h;
    static UiPanel field_a;
    static UiPanel field_b;

    final static int getTargetFrameRate(boolean param0) {
        if (!param0) {
          IterableNodeHashTable.getTargetFrameRate(false);
        }
        return (int)(1000000000L / RichTextLayout.field_w);
    }

    public static void clearStaticReferences(boolean param0) {
        field_e = null;
        field_a = null;
        field_h = null;
        field_b = null;
        if (param0) {
          field_b = (UiPanel) null;
        }
        field_d = null;
    }

    public final Iterator iterator() {
        return (Iterator) ((Object) new NodeHashTableIterator(this));
    }

    final static void fillBorderedRectangleWithClipping(int param0, byte param1, int param2, int param3, int param4, int param5, int param6, int param7) {
        int var8_int = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        int var14 = 0;
        int var15 = 0;
        int var16 = 0;
        int var18 = 0;
        int[] var22 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var8 = null;
        int var16Lifetime1;
        int var16Lifetime2;
        var18 = Vertigo2.field_L ? 1 : 0;
        try {
          var12 = TextHotspotBounds.clampToRange((byte) -14, WidgetContainer.field_D, param6, LobbyStyleAndMessageResources.field_e);
          var13 = TextHotspotBounds.clampToRange((byte) -14, WidgetContainer.field_D, param5, LobbyStyleAndMessageResources.field_e);
          var14 = TextHotspotBounds.clampToRange((byte) -14, BitAndTextureDimensions.field_a, param3, CanvasInputAndMusicPatchSupport.field_e);
          var15 = TextHotspotBounds.clampToRange((byte) -14, BitAndTextureDimensions.field_a, param4, CanvasInputAndMusicPatchSupport.field_e);
          if (param1 >= -122) {
            field_h = (UiPanel[]) null;
          }
          var8_int = TextHotspotBounds.clampToRange((byte) -14, WidgetContainer.field_D, param0 + param6, LobbyStyleAndMessageResources.field_e);
          var9 = TextHotspotBounds.clampToRange((byte) -14, WidgetContainer.field_D, -param0 + param5, LobbyStyleAndMessageResources.field_e);
          for (var16 = var12; var16 < var8_int; var16++) {
            RasterSpanAndClientResources.fillRasterSpan(-111, var14, HighscoreSummaryRow.field_e[var16], var15, param7);
          }
          for (var16Lifetime1 = var13; var9 < var16Lifetime1; var16Lifetime1--) {
            RasterSpanAndClientResources.fillRasterSpan(-75, var14, HighscoreSummaryRow.field_e[var16Lifetime1], var15, param7);
          }
          var10 = TextHotspotBounds.clampToRange((byte) -14, BitAndTextureDimensions.field_a, param0 + param3, CanvasInputAndMusicPatchSupport.field_e);
          var11 = TextHotspotBounds.clampToRange((byte) -14, BitAndTextureDimensions.field_a, -param0 + param4, CanvasInputAndMusicPatchSupport.field_e);
          for (var16Lifetime2 = var8_int; var9 >= var16Lifetime2; var16Lifetime2++) {
            var22 = HighscoreSummaryRow.field_e[var16Lifetime2];
            RasterSpanAndClientResources.fillRasterSpan(-107, var14, var22, var10, param7);
            RasterSpanAndClientResources.fillRasterSpan(-81, var10, var22, var11, param2);
            RasterSpanAndClientResources.fillRasterSpan(-123, var11, var22, var15, param7);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var8 = decompiledCaughtException;
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) var8), "el.F(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ',' + param6 + ',' + param7 + ')');
        }
    }

    final IntrusiveNode get(long param0, byte param1) {
        IntrusiveNode var5 = null;
        int var6 = Vertigo2.field_L ? 1 : 0;
        IntrusiveNode var4 = this.buckets[(int)(param0 & (long)(this.field_c - 1))];
        if (param1 < 22) {
          return (IntrusiveNode) null;
        }
        this.field_g = var4.previous;
        while (this.field_g != var4) {
          if (this.field_g.key == param0) {
            var5 = this.field_g;
            this.field_g = this.field_g.previous;
            return var5;
          }
          this.field_g = this.field_g.previous;
        }
        this.field_g = null;
        return null;
    }

    final void put(long param0, IntrusiveNode param1, int param2) {
        IntrusiveNode var5 = null;
        try {
          if (param1.next != null) {
            param1.unlink(2);
          }
          var5 = this.buckets[(int)((long)(this.field_c - 1) & param0)];
          param1.previous = var5;
          param1.next = var5.next;
          param1.next.previous = param1;
          if (param2 <= 74) {
            IterableNodeHashTable.getTargetFrameRate(false);
          }
          param1.previous.next = param1;
          param1.key = param0;
        } catch (RuntimeException runtimeException) {
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) runtimeException), "el.C(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ')');
        }
    }

    final static int getAccountNoticeWidth(byte param0) {
        int var1 = -92 / ((-8 - param0) / 56);
        return -TextHotspotBounds.field_o + AccountPacketAndNumericSupport.field_d;
    }

    IterableNodeHashTable(int param0) {
        int var2 = 0;
        IntrusiveNode dupTemp$0 = null;
        IntrusiveNode var3 = null;
        this.buckets = new IntrusiveNode[param0];
        this.field_c = param0;
        for (var2 = 0; param0 > var2; var2++) {
          dupTemp$0 = new IntrusiveNode();
          var3 = dupTemp$0;
          this.buckets[var2] = dupTemp$0;
          var3.previous = var3;
          var3.next = var3;
        }
    }

    static {
        field_d = new FullscreenNoticeType();
    }
}
