/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class SecondaryNodeHashTable {
    private DualLinkNode field_b;
    private long field_c;
    private int field_a;
    private DualLinkNode[] field_d;
    static boolean field_f;
    static PacketBuffer field_e;

    final DualLinkNode findNextByKey(int param0) {
        DualLinkNode var3 = null;
        int var4 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        if (this.field_b == null) {
          return null;
        }
        DualLinkNode var2 = this.field_d[(int)((long)(param0 + this.field_a) & this.field_c)];
        while (var2 != this.field_b) {
          if (~this.field_c == ~this.field_b.secondaryKey) {
            var3 = this.field_b;
            this.field_b = this.field_b.secondaryNext;
            return var3;
          }
          this.field_b = this.field_b.secondaryNext;
        }
        this.field_b = null;
        return null;
    }

    final static String getPendingAccountPagePath(int param0) {
        if (param0 != 22812) {
          return (String) null;
        }
        return DraggableWidgetContainer.field_J;
    }

    final static void configureInterfaceTheme(int param0, int param1, NineSliceFrame param2, int param3, int param4, BitmapFont param5, int param6, int param7, int param8, NineSliceFrame param9, int param10, NineSliceFrame param11, BitmapFont param12, int param13, boolean param14, int param15, int param16, int param17, int param18, int param19, int param20) {
        RuntimeException stackIn_4_0 = null;
        StringBuilder stackIn_4_1 = null;
        String stackIn_5_2 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var21 = null;
        try {
          AchievementNotification.configureOverlayFontsAndLayout(param7, param12, (byte) 114, param5);
          ImageProducerRasterBuffer.setOverlayFontMetrics(param14, param1, param15, param20, param8);
          AccountCredentialValue.setInterfaceCenter(param0, param4, (byte) 103);
          InterfaceThemeAndRosterSupport.configureOverlayLayout(param16, 2, param9, param17, param11, param18);
          FullscreenNoticeType.configurePopupMenuFrame(param2, 0, param13, param10);
          IntrusiveDeque.setClientOverlayColors(param19, param6, param14, param3);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var21 = decompiledCaughtException;
          stackIn_4_0 = var21;
          stackIn_4_1 = new StringBuilder().append("hm.A(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_5_2 = "null";
          } else {
            stackIn_5_2 = "{...}";
          }
          stackIn_7_1 = ((StringBuilder) (Object) stackIn_4_1).append(stackIn_5_2).append(',').append(param3).append(',').append(param4).append(',');
          if (param5 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          stackIn_10_1 = ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',').append(param6).append(',').append(param7).append(',').append(param8).append(',');
          if (param9 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          stackIn_13_1 = ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',').append(param10).append(',');
          if (param11 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          stackIn_16_1 = ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',');
          if (param12 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) stackIn_4_0), ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(',').append(param13).append(',').append(param14).append(',').append(param15).append(',').append(param16).append(',').append(param17).append(',').append(param18).append(',').append(param19).append(',').append(param20).append(')').toString());
        }
    }

    SecondaryNodeHashTable(int param0) {
        int var2 = 0;
        DualLinkNode dupTemp$0 = null;
        DualLinkNode var3 = null;
        this.field_d = new DualLinkNode[param0];
        this.field_a = param0;
        for (var2 = 0; var2 < param0; var2++) {
          dupTemp$0 = new DualLinkNode();
          var3 = dupTemp$0;
          this.field_d[var2] = dupTemp$0;
          var3.secondaryPrevious = var3;
          var3.secondaryNext = var3;
        }
    }

    final void put(long param0, int param1, DualLinkNode param2) {
        DualLinkNode var5 = null;
        try {
          if (param2.secondaryPrevious != null) {
            param2.unlinkSecondary(64);
          }
          int var6 = 8 % ((70 - param1) / 48);
          var5 = this.field_d[(int)((long)(-1 + this.field_a) & param0)];
          param2.secondaryNext = var5;
          param2.secondaryPrevious = var5.secondaryPrevious;
          param2.secondaryPrevious.secondaryNext = param2;
          param2.secondaryNext.secondaryPrevious = param2;
          param2.secondaryKey = param0;
        } catch (RuntimeException runtimeException) {
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) runtimeException), "hm.C(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    public static void clearHashTableSharedReference(int param0) {
        field_e = null;
        if (param0 > -16) {
          SecondaryNodeHashTable.getPendingAccountPagePath(104);
        }
    }

    final DualLinkNode get(long param0, int param1) {
        DualLinkNode var6 = null;
        int var7 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        this.field_c = param0;
        DualLinkNode var4 = this.field_d[(int)((long)(this.field_a - 1) & param0)];
        int var5 = -33 % ((26 - param1) / 45);
        this.field_b = var4.secondaryNext;
        while (var4 != this.field_b) {
          if (~param0 == ~this.field_b.secondaryKey) {
            var6 = this.field_b;
            this.field_b = this.field_b.secondaryNext;
            return var6;
          }
          this.field_b = this.field_b.secondaryNext;
        }
        this.field_b = null;
        return null;
    }

    static {
        field_f = false;
    }
}
