/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class FullscreenStatusDialog extends ResizableModalDialog implements WidgetActivationListener {
    private InteractiveWidget field_P;

    FullscreenStatusDialog(ModalDialogHost param0, FullscreenNoticeType param1) {
        super(param0, 200, 150);
        Object var3 = null;
        Object stackIn_12_0 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        RuntimeException decompiledCaughtException = null;
        UiWidget var4 = null;
        try {
          var3 = null;
          if (param1 == SessionDisplaySettings.field_c) {
            var3 = StrongObjectCacheEntry.field_D;
          } else {
            if (param1 == SliderWidget.field_K) {
              this.field_t = this.field_t + 10;
              var3 = MeshFaceMaterial.field_d;
              if (GameApplet.isAdaptiveCanvasResizeAvailable((byte) 124)) {
                this.field_t = this.field_t + 20;
                var3 = DraggableWidgetContainer.field_B;
              }
            } else {
              if (param1 == MusicTrackDefinition.field_k) {
                var3 = SliderRenderer.field_k;
                this.field_t = this.field_t + 30;
              }
            }
          }
          var4 = new UiWidget((String) (var3), (WidgetEventListener) null);
          var4.field_p = this.field_p;
          var4.field_k = 50;
          var4.field_t = 80;
          var4.field_w = 0;
          var4.field_u = (WidgetRenderer) ((Object) new DefaultTextWidgetRenderer(RankingRowSorter.field_c, 10, 10, 0, 10, 16777215, -1, 1, 0, 16, 0, 0, true));
          this.addChild(4, var4);
          this.field_P = this.createCloseButton(-120, (WidgetEventListener) (this), AccountDialogInput.field_a);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_12_0 = var3;
          stackIn_12_1 = new StringBuilder().append("ia.<init>(");
          if (param0 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          stackIn_15_1 = ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',');
          if (param1 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          throw SavedRasterState.wrapClientException((Throwable) (stackIn_12_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(')').toString());
        }
    }

    final static int getStartupLoadingProgress(int param0) {
        if (DiskCacheWorker.field_f < 2) {
          return 0;
        }
        if (CheckboxRenderer.field_d == 0) {
          if (!TextFieldValidator.field_i.ensureIndexLoaded((byte) -36)) {
            return 20;
          }
          if (!TextFieldValidator.field_i.tryLoadGroupByName("commonui", (byte) -109)) {
            return 40;
          }
          if (!ArchiveProvider.field_e.ensureIndexLoaded((byte) -36)) {
            return 50;
          }
          if (!ArchiveProvider.field_e.tryLoadGroupByName("commonui", (byte) -109)) {
            return 60;
          }
          if (!LoginIdentifier.field_g.ensureIndexLoaded((byte) -36)) {
            return 70;
          }
          if (!LoginIdentifier.field_g.tryLoadAllGroups((byte) -111)) {
            return 80;
          }
        } else {
          if (null != StandardContentDialog.field_db) {
            if (!StandardContentDialog.field_db.ensureIndexLoaded((byte) -36)) {
              return 14;
            }
            if (!StandardContentDialog.field_db.hasGroupName("", (byte) -116)) {
              return 29;
            }
            if (!StandardContentDialog.field_db.tryLoadGroupByName("", (byte) -109)) {
              return 29;
            }
          }
          if (!TextFieldValidator.field_i.ensureIndexLoaded((byte) -36)) {
            return 43;
          }
          if (!TextFieldValidator.field_i.tryLoadGroupByName("commonui", (byte) -109)) {
            return 57;
          }
          if (!ArchiveProvider.field_e.ensureIndexLoaded((byte) -36)) {
            return 71;
          }
          if (!ArchiveProvider.field_e.tryLoadGroupByName("commonui", (byte) -109)) {
            return 80;
          }
          if (!LoginIdentifier.field_g.ensureIndexLoaded((byte) -36)) {
            return 82;
          }
          if (!LoginIdentifier.field_g.tryLoadAllGroups((byte) -111)) {
            return 86;
          }
        }
        if (param0 != 50) {
          return 101;
        }
        return 100;
    }

    private final void closeStatusNotice(int param0) {
        if (param0 != 13807) {
          InteractiveWidget var3 = (InteractiveWidget) null;
          this.onWidgetActivated(-72, -99, (InteractiveWidget) null, false, 3);
          if (this.field_G) {
            this.field_G = false;
            return;
          }
          return;
        }
        if (this.field_G) {
          this.field_G = false;
          return;
        }
    }

    public final void onWidgetActivated(int param0, int param1, InteractiveWidget param2, boolean param3, int param4) {
        RuntimeException var6 = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param2 == this.field_P) {
            this.closeStatusNotice(13807);
          }
          if (!param3) {
            return;
          }
          this.closeStatusNotice(-2);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_7_0 = var6;
          stackIn_7_1 = new StringBuilder().append("ia.M(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw SavedRasterState.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',').append(param3).append(',').append(param4).append(')').toString());
        }
    }

    private final InteractiveWidget createCloseButton(int param0, WidgetEventListener param1, String param2) {
        InteractiveWidget var4 = null;
        RuntimeException var4_ref = null;
        int var5 = 0;
        InteractiveWidget stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var4 = new InteractiveWidget(param2, param1);
          var4.field_u = (WidgetRenderer) ((Object) new SpriteButtonRenderer());
          var5 = -6 + this.field_t;
          this.field_t = this.field_t + 38;
          var4.setBounds(-30 + this.field_p, 15, var5, 30, 23987);
          this.addChild(4, var4);
          this.refreshLayout(0);
          if (param0 >= -116) {
            this.closeStatusNotice(-89);
          }
          stackIn_3_0 = var4;
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4_ref = decompiledCaughtException;
          stackIn_6_0 = var4_ref;
          stackIn_6_1 = new StringBuilder().append("ia.K(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          stackIn_9_1 = ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',');
          if (param2 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw SavedRasterState.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(')').toString());
        }
    }

    static {
    }
}
