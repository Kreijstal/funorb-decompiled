/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class WeightedLruCache {
    private int field_f;
    static LoginCredentialKind field_i;
    private int field_b;
    private IterableNodeHashTable field_g;
    private SecondaryNodeDeque field_h;
    static Sprite[] field_a;
    static String field_d;
    static int field_e;
    static String field_c;

    private final void evictCacheEntry(int param0, CacheValueEntry param1) {
        if (param0 >= -47) {
          return;
        }
        try {
          if (param1 != null) {
            param1.unlink(34);
            param1.unlinkSecondary((byte) -120);
            this.field_b = this.field_b + param1.field_y;
          }
        } catch (RuntimeException runtimeException) {
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) runtimeException), "hk.D(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    public static void clearStaticReferences(int param0) {
        field_c = null;
        int var1 = -41 / ((param0 - 63) / 61);
        field_d = null;
        field_a = null;
        field_i = null;
    }

    final static int[] createAchievementBitTable(int param0) {
        if (param0 != 0) {
          return (int[]) null;
        }
        return new int[8];
    }

    final static boolean acknowledgeActiveMineHint(int param0) {
        Object var1;
        int var2;
        MineHintPopup var3;
        MineHintPopup var4;
        MineHintPopup var5;
        if (param0 != 27) {
          return true;
        }
        var1 = null;
        var2 = 0;
        if (!LoginCredentialKind.field_c.isEmpty((byte) 123)) {
          var3 = (MineHintPopup) (LoginCredentialKind.field_c.beginForward(81));
          if (var3.hasFinishedEntering(param0 ^ 19)) {
            LoginCredentialKind.field_c.removeFirst(63854);
            MusicPatch.recordMineHintAcknowledgement(-8, AchievementPopupEntry.field_o, var3.field_s);
            var2 = 1;
          }
          var5 = (MineHintPopup) (LoginCredentialKind.field_c.beginForward(param0 + 92));
          if (var5 != null &&
            var2 != 0) {
            var5.captureCameraOffsets(false);
          }
          if (!DialogMessagePane.haveAllMineHintsBeenSeen((byte) 95)) {
            return RequiredMineHintGate.hasPendingRequiredMineHint(-92);
          }
          DelimitedTextRecord.unlockMineAchievement(27, 228, 3);
          return RequiredMineHintGate.hasPendingRequiredMineHint(-92);
        }
        if (!DebouncedFieldValidator.field_b.isEmpty((byte) 123)) {
          var4 = (MineHintPopup) (DebouncedFieldValidator.field_b.beginForward(120));
          if (var4.hasFinishedEntering(param0 - 19)) {
            DebouncedFieldValidator.field_b.removeFirst(63854);
            var2 = 1;
            MusicPatch.recordMineHintAcknowledgement(109, AchievementPopupEntry.field_o, var4.field_s);
          }
          var1 = (MineHintPopup) (DebouncedFieldValidator.field_b.beginForward(96));
        }
        if (var1 != null &&
          var2 != 0) {
          ((MineHintPopup) (var1)).captureCameraOffsets(false);
        }
        if (!DialogMessagePane.haveAllMineHintsBeenSeen((byte) 95)) {
          return RequiredMineHintGate.hasPendingRequiredMineHint(-92);
        }
        DelimitedTextRecord.unlockMineAchievement(27, 228, 3);
        return RequiredMineHintGate.hasPendingRequiredMineHint(-92);
    }

    final static void initializeCurrentMenuSelection(byte param0) {
        WidgetAppearance.field_i[AlphaWidgetContainer.field_J].initializeMenuSelection(-1, MinerMarket.field_w);
        if (param0 >= -117) {
          field_e = 125;
        }
    }

    final Object getCachedValueAndRefreshRecency(long param0, byte param1) {
        Object var8 = null;
        StrongCacheValueEntry var6 = null;
        CacheValueEntry var7 = (CacheValueEntry) (this.field_g.get(-94, param0));
        StrongCacheValueEntry var6Lifetime1;
        if (var7 == null) {
          return null;
        }
        if (param1 < 56) {
          field_c = (String) null;
          var8 = var7.getCachedValue(-47);
          if (var8 == null) {
            var7.unlink(34);
            var7.unlinkSecondary((byte) -95);
            this.field_b = this.field_b + var7.field_y;
            return null;
          }
          if (!var7.isWeaklyRetained(0)) {
            this.field_h.addLast((byte) -37, var7);
            var7.field_p = 0L;
            return var8;
          }
          var6 = new StrongCacheValueEntry(var8, var7.field_y);
          this.field_g.put(var7.field_d, true, var6);
          this.field_h.addLast((byte) -37, var6);
          ((CacheValueEntry) ((Object) var6)).field_p = 0L;
          var7.unlink(34);
          var7.unlinkSecondary((byte) -121);
          return var8;
        }
        Object var9 = var7.getCachedValue(-47);
        if (var9 == null) {
          var7.unlink(34);
          var7.unlinkSecondary((byte) -95);
          this.field_b = this.field_b + var7.field_y;
          return null;
        }
        if (!var7.isWeaklyRetained(0)) {
          this.field_h.addLast((byte) -37, var7);
          var7.field_p = 0L;
          return var9;
        }
        var6Lifetime1 = new StrongCacheValueEntry(var9, var7.field_y);
        this.field_g.put(var7.field_d, true, var6Lifetime1);
        this.field_h.addLast((byte) -37, var6Lifetime1);
        ((CacheValueEntry) ((Object) var6Lifetime1)).field_p = 0L;
        var7.unlink(34);
        var7.unlinkSecondary((byte) -121);
        return var9;
    }

    private final void putWeightedCacheValue(Object param0, int param1, int param2, long param3) {
        CacheValueEntry var6 = null;
        StrongCacheValueEntry var6_ref = null;
        int var7 = MinerDisturbance.field_ab;
        try {
          if (this.field_f < param1) {
            throw new IllegalStateException();
          }
          this.removeCachedValueByKey(-4924, param3);
          this.field_b = this.field_b - param1;
          while (this.field_b < 0) {
            var6 = (CacheValueEntry) (this.field_h.removeFirst(609));
            this.evictCacheEntry(-127, var6);
          }
          var6_ref = new StrongCacheValueEntry(param0, param1);
          this.field_g.put(param3, true, var6_ref);
          this.field_h.addLast((byte) -37, var6_ref);
          ((CacheValueEntry) ((Object) var6_ref)).field_p = (long)param2;
        } catch (RuntimeException runtimeException) {
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) runtimeException), "hk.G(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + param3 + ')');
        }
    }

    private final void removeCachedValueByKey(int param0, long param1) {
        CacheValueEntry var5 = null;
        Object var4 = null;
        CacheValueEntry var5Lifetime1;
        if (param0 == -4924) {
          var5 = (CacheValueEntry) (this.field_g.get(param0 + 4856, param1));
          this.evictCacheEntry(param0 + 4846, var5);
          return;
        }
        WeightedLruCache.createAchievementBitTable(34);
        var5Lifetime1 = (CacheValueEntry) (this.field_g.get(param0 + 4856, param1));
        this.evictCacheEntry(param0 + 4846, var5Lifetime1);
    }

    final static void showGuestPlayConfirmation(int param0) {
        if (param0 <= -94) {
          ActiveDialogState.field_a.replaceContent((byte) -116, (UiWidget) (new GuestPlayConfirmationForm()));
          return;
        }
        field_c = (String) null;
        ActiveDialogState.field_a.replaceContent((byte) -116, (UiWidget) (new GuestPlayConfirmationForm()));
    }

    private WeightedLruCache() throws Throwable {
        throw new Error();
    }

    final void putUnitWeightCacheValue(int param0, long param1, Object param2) {
        if (param0 != 6565) {
          return;
        }
        try {
          this.putWeightedCacheValue(param2, 1, 0, param1);
        } catch (RuntimeException runtimeException) {
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) runtimeException), "hk.B(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_i = new LoginCredentialKind(3);
        field_c = "Go Back";
        field_e = 0;
        field_d = "Back";
    }
}
