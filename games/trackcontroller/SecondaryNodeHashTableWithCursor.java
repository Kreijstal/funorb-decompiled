/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class SecondaryNodeHashTableWithCursor {
    private long field_e;
    static String field_c;
    private DualLinkNode[] field_d;
    private int field_a;
    private DualLinkNode field_b;

    final static long getGameSocketIdleMillis(int param0) {
        if (param0 != -21676) {
          SecondaryNodeHashTableWithCursor.getGameSocketIdleMillis(-19);
        }
        return -MenuLevelViews.field_a + ChatHistoryUpdates.correctedCurrentTimeMillis(false);
    }

    final static void sortAndLimitRankingRows(int param0, int param1) {
        int var2_int = 0;
        int var3 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        var3 = TrackController.field_F ? 1 : 0;
        try {
          CrossMarkCheckboxRenderer.sortFaceIndicesByDepth((byte) 120, DraggableWidgetContainer.field_U, param1, GzipDecompressor.field_d, IntHashTable.field_c, true, 0);
          for (var2_int = param0; var2_int < IntHashTable.field_c; var2_int++) {
            ValidatedTextField.field_Y[param1 + var2_int] = var2_int;
          }
          CrossMarkCheckboxRenderer.sortFaceIndicesByDepth((byte) 119, RotatedTrackSpriteFrames.field_d, param1 + param1, DiskCacheWorker.field_b, param1 + IntHashTable.field_c, false, param1);
          if (IntHashTable.field_c > param1) {
            IntHashTable.field_c = param1;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw LevelGrid.toClientException((Throwable) ((Object) var2), "bj.A(" + param0 + ',' + param1 + ')');
        }
    }

    public static void clearRankingTextReference(boolean param0) {
        field_c = null;
        if (param0) {
          SecondaryNodeHashTableWithCursor.sortAndLimitRankingRows(84, -97);
        }
    }

    final DualLinkNode nextNodeWithMatchingKey(int param0) {
        DualLinkNode var3 = null;
        int var4 = TrackController.field_F ? 1 : 0;
        if (null == this.field_b) {
          return null;
        }
        DualLinkNode var2 = this.field_d[(int)(this.field_e & (long)(param0 + this.field_a))];
        while (this.field_b != var2) {
          if (this.field_b.field_m == this.field_e) {
            var3 = this.field_b;
            this.field_b = this.field_b.field_k;
            return var3;
          }
          this.field_b = this.field_b.field_k;
        }
        this.field_b = null;
        return null;
    }

    final void put(DualLinkNode param0, long param1, int param2) {
        DualLinkNode var5 = null;
        try {
          if (null != param0.field_j) {
            param0.unlinkSecondary(0);
          }
          var5 = this.field_d[(int)(param1 & (long)(this.field_a - 1))];
          param0.field_j = var5.field_j;
          param0.field_k = var5;
          param0.field_j.field_k = param0;
          param0.field_m = param1;
          int var6 = -35 / ((param2 - 52) / 58);
          param0.field_k.field_j = param0;
        } catch (RuntimeException runtimeException) {
          throw LevelGrid.toClientException((Throwable) ((Object) runtimeException), "bj.F(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ')');
        }
    }

    final DualLinkNode getFirstNodeWithMatchingKey(int param0, long param1) {
        DualLinkNode var5 = null;
        int var6 = TrackController.field_F ? 1 : 0;
        this.field_e = param1;
        DualLinkNode var4 = this.field_d[(int)(param1 & (long)(param0 + this.field_a))];
        this.field_b = var4.field_k;
        while (this.field_b != var4) {
          if (param1 == this.field_b.field_m) {
            var5 = this.field_b;
            this.field_b = this.field_b.field_k;
            return var5;
          }
          this.field_b = this.field_b.field_k;
        }
        this.field_b = null;
        return null;
    }

    SecondaryNodeHashTableWithCursor(int param0) {
        int var2 = 0;
        DualLinkNode dupTemp$0 = null;
        DualLinkNode var3 = null;
        this.field_d = new DualLinkNode[param0];
        this.field_a = param0;
        for (var2 = 0; var2 < param0; var2++) {
          dupTemp$0 = new DualLinkNode();
          var3 = dupTemp$0;
          this.field_d[var2] = dupTemp$0;
          var3.field_j = var3;
          var3.field_k = var3;
        }
    }

    static {
        field_c = "Passwords must be between 5 and 20 letters and numbers";
    }
}
