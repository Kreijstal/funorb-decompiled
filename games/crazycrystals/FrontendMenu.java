/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class FrontendMenu {
    MenuSelectionInput field_b;
    MenuControl[] field_d;
    static int field_a;
    static boolean field_c;

    abstract boolean handleMenuAction(int param0);

    final static RgbSprite[] createSolidNineSliceFrame(int param0, int param1, int param2, int param3, int param4) {
        if (param0 != 9) {
          return (RgbSprite[]) null;
        }
        RgbSprite[] var6 = new RgbSprite[9];
        RgbSprite[] var5 = var6;
        RgbSprite dupTemp$0 = SpriteGeometry.createSolidSquareSprite(param2, -65, param1);
        var6[6] = dupTemp$0;
        var5[3] = dupTemp$0;
        var5[2] = dupTemp$0;
        var5[1] = dupTemp$0;
        var5[0] = dupTemp$0;
        RgbSprite dupTemp$1 = SpriteGeometry.createSolidSquareSprite(param2, -34, param4);
        var6[8] = dupTemp$1;
        var5[7] = dupTemp$1;
        var5[5] = dupTemp$1;
        if (param3 != 0) {
          var6[4] = SpriteGeometry.createSolidSquareSprite(64, -55, param3);
        }
        return var5;
    }

    FrontendMenu(int param0) {
        this.field_b = new MenuSelectionInput(param0);
    }

    final static void resendCampaignKeyRequests(int param0, int param1) {
        int var3 = 0;
        CampaignKeyRequest var4 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        var3 = CrazyCrystals.field_B;
        try {
          var4 = (CampaignKeyRequest) (RasterStateSupport.field_c.beginForward(32073));
          if (param1 > -81) {
            FrontendMenu.resendCampaignKeyRequests(106, 48);
          }
          while (var4 != null) {
            DropTargetWidgetContainer.writeCampaignKeyRequest((byte) 105, param0, var4);
            var4 = (CampaignKeyRequest) (RasterStateSupport.field_c.nextForward(false));
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) var2), "ue.U(" + param0 + ',' + param1 + ')');
        }
    }

    void drawMenu(int param0) {
        int var2 = 0;
        int var3 = CrazyCrystals.field_B;
        if (param0 != 8) {
          return;
        }
        for (var2 = 0; var2 < this.field_d.length; var2++) {
          this.field_d[var2].drawMenuControl(this.field_b.field_c == var2 ? true : false, this.field_b.field_c != var2 ? 12640511 : 16777215, 1);
        }
    }

    final static void shutdownClientServices(byte param0) {
        int var1 = -92 / ((param0 + 58) / 41);
        AccountNameAvailabilityValidator.exitFullscreenAndRestoreFocus((byte) -23);
        if (null != DialogMessagePane.field_D) {
          PlayerTileEntity.detachCanvasInputListeners(-65, DialogMessagePane.field_D);
        }
        KeyboardInputHandler.clearSharedKeyboardHandler(-1);
        ClientContextException.clearSharedMouseHandler(0);
        IntrusiveNodeHashTable.closeArchiveAndCacheServices((byte) -127);
        if (WeightedLruCache.hasReadyGameConnection(0)) {
          HighScoreNameEntry.field_f.writeCipheredByte(8, 1);
          HighScoreTableRequest.flushGameConnectionOutput(0, (byte) -48);
        }
        GameLoginHandshake.closeGameSocket(4);
    }

    final void restoreMenuSelection(boolean param0, int param1) {
        int var4 = 0;
        int var3;
        int var5;
        var5 = CrazyCrystals.field_B;
        var3 = -1;
        if (param1 != -13880) {
          FrontendMenu.positiveRemainder(-19, 34, 105);
        }
        for (var4 = 0; this.field_d.length > var4; var4++) {
          if (null != this.field_d[var4] &&
            this.field_d[var4].containsCurrentPointer(0)) {
            var3 = var4;
          }
        }
        this.field_b.resetPointerSelection(param1 ^ 13879, param0, var3);
    }

    final static int positiveRemainder(int param0, int param1, int param2) {
        int var3 = -1 + param0 & param1 >> 31;
        int var4 = 54 / ((param2 - 42) / 39);
        return ((param1 >>> 31) + param1) % param0 + var3;
    }

    final void updateHoveredMenuControl(byte param0) {
        int var5 = 0;
        int var2;
        int var3;
        int var4;
        int var6;
        var6 = CrazyCrystals.field_B;
        var2 = -1;
        var3 = -1;
        var4 = 55 / ((param0 + 10) / 48);
        for (var5 = 0; var5 < this.field_d.length; var5++) {
          if (null != this.field_d[var5]) {
            if (this.field_d[var5].containsCurrentPointer(0)) {
              var2 = var5;
            }
            if (this.field_d[var5].containsLastClickPosition(-94)) {
              var3 = var5;
            }
          }
        }
        this.field_b.updatePointerSelection(0, var3, var2);
        if (!this.handleMenuAction(121)) {
        }
    }

    void updateMenu(boolean param0) {
        int var3;
        var3 = CrazyCrystals.field_B;
        do {
          if (!QueuedKeyboardEvents.pollKeyboardEvent(-120)) {
            this.updateHoveredMenuControl((byte) 62);
            if (param0) {
              this.field_d = (MenuControl[]) null;
            }
            return;
          }
          this.field_b.handleVerticalNavigation(0);
        } while (!this.handleMenuAction(107));
        return;
    }

    static {
    }
}
