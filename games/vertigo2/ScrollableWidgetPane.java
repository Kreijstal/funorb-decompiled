/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ScrollableWidgetPane extends UiPanel {
    UiPanel field_Lb;
    static int field_Mb;
    UiPanel field_Nb;
    VerticalScrollbar field_Hb;
    static String field_Ib;
    static int field_Kb;
    static String field_Ob;
    static NineSliceFrame field_Jb;

    public static void clearStaticReferences(int param0) {
        if (param0 == -23936) {
          field_Ob = null;
          field_Jb = null;
          field_Ib = null;
          return;
        }
        field_Ob = (String) null;
        field_Ob = null;
        field_Jb = null;
        field_Ib = null;
    }

    final boolean layoutContentAndPollScroll(int param0, int param1, boolean param2, boolean param3, int param4, int param5) {
        if (param4 >= 0) {
          field_Jb = (NineSliceFrame) null;
          return this.layoutScrollableContent(param3, this.field_Lb.field_db, param5, param1, param2, 22, param0);
        }
        return this.layoutScrollableContent(param3, this.field_Lb.field_db, param5, param1, param2, 22, param0);
    }

    final static int getStartupLoadingPercent(byte param0) {
        if (WeightedCacheEntry.field_A < 2) {
          return 0;
        }
        if (QuickChatHelpPanel.field_Lb == 0) {
          if (!HuffmanCodec.field_b.ensureIndexLoaded(0)) {
            return 20;
          }
          if (!HuffmanCodec.field_b.tryLoadGroupByName("commonui", 0)) {
            return 40;
          }
          if (!FixedCapacityNodeCache.field_e.ensureIndexLoaded(0)) {
            return 50;
          }
          if (!FixedCapacityNodeCache.field_e.tryLoadGroupByName("commonui", 0)) {
            return 60;
          }
          if (!CheckboxSpriteStyle.field_b.ensureIndexLoaded(0)) {
            return 70;
          }
          if (!CheckboxSpriteStyle.field_b.tryLoadAllGroups((byte) -112)) {
            return 80;
          }
        } else {
          if (null != WeightedCacheEntry.field_B) {
            if (!WeightedCacheEntry.field_B.ensureIndexLoaded(0)) {
              return 14;
            }
            if (!WeightedCacheEntry.field_B.hasGroupName("", -1)) {
              return 29;
            }
            if (!WeightedCacheEntry.field_B.tryLoadGroupByName("", 0)) {
              return 29;
            }
          }
          if (!HuffmanCodec.field_b.ensureIndexLoaded(0)) {
            return 43;
          }
          if (!HuffmanCodec.field_b.tryLoadGroupByName("commonui", 0)) {
            return 57;
          }
          if (!FixedCapacityNodeCache.field_e.ensureIndexLoaded(0)) {
            return 71;
          }
          if (!FixedCapacityNodeCache.field_e.tryLoadGroupByName("commonui", 0)) {
            return 80;
          }
          if (!CheckboxSpriteStyle.field_b.ensureIndexLoaded(0)) {
            return 82;
          }
          if (!CheckboxSpriteStyle.field_b.tryLoadAllGroups((byte) -112)) {
            return 86;
          }
        }
        if (param0 >= -6) {
          return -85;
        }
        return 100;
    }

    private final boolean layoutScrollableContent(boolean param0, int param1, int param2, int param3, boolean param4, int param5, int param6) {
        int var8 = 0;
        int var8Lifetime1;
        int var8Lifetime2;
        int var8Lifetime3;
        if (param5 < 1) {
          return false;
        }
        if (!param0) {
          if (!this.field_pb) {
            var8 = 0;
            this.field_Nb.layoutVerticalContentAndClampScroll(this.field_Lb.field_db, 0, param3, var8 != 0);
            this.applyScrollbarInput(false, true, param2, param6, param1);
            return var8 != 0;
          }
          if (param4) {
            var8Lifetime2 = 0;
            this.field_Nb.layoutVerticalContentAndClampScroll(this.field_Lb.field_db, 0, param3, var8Lifetime2 != 0);
            this.applyScrollbarInput(false, true, param2, param6, param1);
            return var8Lifetime2 != 0;
          }
          var8Lifetime3 = 1;
          this.field_Nb.layoutVerticalContentAndClampScroll(this.field_Lb.field_db, 0, param3, var8Lifetime3 != 0);
          this.applyScrollbarInput(false, true, param2, param6, param1);
          return var8Lifetime3 != 0;
        }
        var8Lifetime1 = 1;
        this.field_Nb.layoutVerticalContentAndClampScroll(this.field_Lb.field_db, 0, param3, var8Lifetime1 != 0);
        this.applyScrollbarInput(false, true, param2, param6, param1);
        return var8Lifetime1 != 0;
    }

    private final void layoutViewportAndScrollbar(int param0, int param1, int param2) {
        this.field_Nb.field_wb = 0;
        this.field_Lb.field_Fb = -param1 + this.field_Fb - param2;
        if (param0 != 1899) {
          field_Ob = (String) null;
          this.field_Lb.field_db = this.field_db;
          this.field_Nb.field_Fb = this.field_Fb - param1 - param2;
          this.field_Hb.setScrollbarBoundsAndRange(this.field_db, param1, 0, (byte) 102, -this.field_Nb.field_N, this.field_Nb.field_db, -param1 + this.field_Fb, this.field_Lb.field_db);
          return;
        }
        this.field_Lb.field_db = this.field_db;
        this.field_Nb.field_Fb = this.field_Fb - param1 - param2;
        this.field_Hb.setScrollbarBoundsAndRange(this.field_db, param1, 0, (byte) 102, -this.field_Nb.field_N, this.field_Nb.field_db, -param1 + this.field_Fb, this.field_Lb.field_db);
    }

    private final void applyScrollbarInput(boolean param0, boolean param1, int param2, int param3, int param4) {
        if (this.field_Hb.pollLineUp(-109)) {
          this.field_Nb.field_L = this.field_Nb.field_L + param2;
        }
        if (this.field_Hb.pollLineDown(70)) {
          this.field_Nb.field_L = this.field_Nb.field_L - param2;
        }
        if (this.field_Hb.pollPageUp(-117)) {
          this.field_Nb.field_L = this.field_Nb.field_L + param4;
        }
        if (this.field_Hb.pollPageDown(-22155)) {
          this.field_Nb.field_L = this.field_Nb.field_L - param4;
        }
        if (this.field_pb) {
          this.field_Nb.field_L = this.field_Nb.field_L - param3;
        }
        if (!param1) {
          return;
        }
        if (!param0) {
          if (-this.field_Lb.field_db + (this.field_Nb.field_db + this.field_Nb.field_kb) < -(this.field_Nb.field_L + this.field_Nb.field_N)) {
            this.field_Nb.field_L = -(-this.field_Lb.field_db + this.field_Nb.field_kb + this.field_Nb.field_db) - this.field_Nb.field_N;
          }
          if (-(this.field_Nb.field_N + this.field_Nb.field_L) < 0) {
            this.field_Nb.field_L = -this.field_Nb.field_N;
          }
        } else {
          if (0 > -(this.field_Nb.field_L + this.field_Nb.field_N)) {
            this.field_Nb.field_L = -this.field_Nb.field_N;
          }
          if (-(this.field_Nb.field_L + this.field_Nb.field_N) > this.field_Nb.field_db + this.field_Nb.field_kb - this.field_Lb.field_db) {
            this.field_Nb.field_L = -this.field_Nb.field_N - (-this.field_Lb.field_db + (this.field_Nb.field_db + this.field_Nb.field_kb));
          }
        }
        if (this.field_Hb.isScrollThumbHeld(0)) {
          this.field_Nb.field_N = -this.field_Hb.getContentOffsetFromThumb(this.field_Nb.field_db, true, param0, this.field_Lb.field_db);
          this.field_Nb.field_L = 0;
        }
        this.field_Hb.layoutScrollbarControls(this.field_Nb.field_db, -this.field_Nb.field_N, (byte) -87, this.field_Lb.field_db);
    }

    final void scrollContentByInput(int param0, boolean param1, int param2, int param3) {
        if (param2 != -1) {
          return;
        }
        this.applyScrollbarInput(param1, true, param0, param3, this.field_Lb.field_db);
    }

    final void setScrollPaneBounds(int param0, int param1, int param2, int param3, int param4, int param5, int param6) {
        this.field_wb = param4;
        this.field_db = param3;
        this.field_Fb = param5;
        this.field_N = param0;
        this.layoutViewportAndScrollbar(1899, param2, param1);
        if (param6 != 3124) {
          field_Ib = (String) null;
        }
    }

    ScrollableWidgetPane(long param0, UiPanel param1, UiPanel param2, VerticalScrollbar param3) {
        super(param0, (UiPanel) null);
        try {
          this.field_Lb = new UiPanel(0L, param2);
          this.field_Hb = new VerticalScrollbar(0L, param3);
          this.addChildWidget(this.field_Lb, 125);
          this.addChildWidget(this.field_Hb, 124);
          this.field_Nb = param1;
          this.field_Lb.addChildWidget(param1, 124);
        } catch (RuntimeException runtimeException) {
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) runtimeException), "od.<init>(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + (param2 != null ? "{...}" : "null") + ',' + (param3 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_Mb = 97;
        field_Ib = "Players: ";
        field_Ob = "Waiting for <%0> to start the game...";
    }
}
