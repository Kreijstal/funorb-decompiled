/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class CircularSelectorPainter implements WidgetRenderer {
    private int field_f;
    private int field_d;
    private int field_j;
    private int field_h;
    private BitmapFont field_a;
    static String field_b;
    static String field_e;
    private int field_g;
    private int field_c;
    private int field_i;

    final static void snapshotPointerInput(int param0) {
        Throwable decompiledCaughtException = null;
        Object var1 = null;
        var1 = UiWidget.field_n;
        synchronized (var1) {
          SecondaryNodeDeque.field_a = ArchiveConnectionSupport.field_a;
          BeveledTextWidget.field_s = BeveledTextWidget.field_s + 1;
          PointerAndAppletSupport.field_a = CacheValueEntry.field_k;
          HighscoreAndAccountResponseSupport.field_a = ArchiveRetryAndInputState.field_b;
          ViewportSizingController.field_d = RasterCanvasAndPointerSupport.field_b;
          RasterCanvasAndPointerSupport.field_b = false;
          LoginCredentials.field_d = AchievementNoticeAndErrorSupport.field_g;
          GameSocketAndFullscreenSupport.field_c = AccountServiceResult.field_d;
          DirectByteStorage.field_e = MouseAndClearanceState.field_a;
          AchievementNoticeAndErrorSupport.field_g = param0;
        }
    }

    final static void handleConnectionResultDialog(boolean param0) {
        int var1;
        int var2;
        var2 = MonkeyPuzzle2.field_F ? 1 : 0;
        HighscoreAndArchiveState.field_h = param0;
        TextAccountCredentials.field_i = null;
        if (LoginCredentialKind.field_a) {
          ShortValueWriteRequest.field_f.showConnectionFailure(105);
        } else {
          var1 = AlphaWidgetContainer.field_G;
          if (var1 > 0) {
            if (var1 != 1) {
              TextAccountCredentials.field_i = NineSliceFrame.substituteIndexedPlaceholders(new String[]{Integer.toString(var1)}, IntrusiveDeque.field_d, true);
            } else {
              TextAccountCredentials.field_i = SliderPainter.field_i;
            }
            TextAccountCredentials.field_i = SecondaryNodeHashTable.joinText(new CharSequence[]{(CharSequence) ((Object) TextAccountCredentials.field_i), (CharSequence) ((Object) "<br>"), (CharSequence) ((Object) VineDistanceConstraint.field_n)}, (byte) -125);
          }
          ShortValueWriteRequest.field_f.closeDialog((byte) -75);
          ChatMessage.showProgressNotice(34);
        }
    }

    final static void resendPendingHighscoreRequests(int param0, int param1) {
        int var2_int = 0;
        HighscoreSubmission var3 = null;
        int var4 = 0;
        HighscoreTableRequest var5 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        var4 = MonkeyPuzzle2.field_F ? 1 : 0;
        try {
          var2_int = -108 % ((param1 + 28) / 61);
          var3 = (HighscoreSubmission) (RadixParsingAndLoginState.field_b.beginBackward((byte) -117));
          while (var3 != null) {
            IntrusiveDeque.writeHighscoreSubmission(param0, var3, true);
            var3 = (HighscoreSubmission) (RadixParsingAndLoginState.field_b.nextBackward((byte) 63));
          }
          var5 = (HighscoreTableRequest) (AsyncUrlDownload.field_d.beginBackward((byte) -117));
          while (var5 != null) {
            RankingAndMusicSupport.writeHighscoreTableRequest(-94, param0, var5);
            var5 = (HighscoreTableRequest) (AsyncUrlDownload.field_d.nextBackward((byte) 63));
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) var2), "db.A(" + param0 + ',' + param1 + ')');
        }
    }

    public final void paintWidget(boolean param0, UiWidget param1, int param2, int param3, int param4) {
        RuntimeException var6 = null;
        int var7 = 0;
        int var8 = 0;
        double var9 = 0.0;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        RadialSelectorWidget var14 = null;
        UiWidget stackIn_3_0 = null;
        RuntimeException stackIn_14_0 = null;
        StringBuilder stackIn_14_1 = null;
        String stackIn_15_2 = null;
        RuntimeException decompiledCaughtException = null;
        double var9Lifetime1;
        int var11Lifetime1;
        int var12Lifetime1;
        try {
          if (param1 instanceof RadialSelectorWidget) {
            stackIn_3_0 = (UiWidget) (param1);
          } else {
            stackIn_3_0 = null;
          }
          var14 = (RadialSelectorWidget) (stackIn_3_0);
          SoftwareRasterizer.fillRectangle(param1.field_r + param3, param1.field_e + param2, param1.field_l, param1.field_p, this.field_i);
          if (var14 != null) {
          }
          var7 = var14.field_I + (param3 + param1.field_r);
          var8 = param2 + (param1.field_e + var14.field_C);
          SoftwareRasterizer.fillCircle(var7, var8, var14.field_G, this.field_c);
          if (param4 <= 19) {
            return;
          }
          if (var14.field_H != -1) {
            var9 = 2.0 * ((double)var14.field_H * 3.141592653589793) / (double)var14.field_K;
            var11 = (int)(-Math.sin(var9) * (double)var14.field_G);
            var12 = (int)(Math.cos(var9) * (double)var14.field_G);
            SoftwareRasterizer.fillCircle(var7 + var11, var12 + var8, 1, this.field_j);
          }
          SoftwareRasterizer.fillCircle(var7, var8, 2, 1);
          var9Lifetime1 = 2.0 * (3.141592653589793 * (double)var14.field_D) / (double)var14.field_K;
          var11Lifetime1 = (int)(-Math.sin(var9Lifetime1) * (double)var14.field_G);
          var12Lifetime1 = (int)(Math.cos(var9Lifetime1) * (double)var14.field_G);
          SoftwareRasterizer.drawLine(var7, var8, var7 + var11Lifetime1, var12Lifetime1 + var8, 1);
          if (this.field_a == null) {
            return;
          }
          var13 = this.field_d + var14.field_I + var14.field_G;
          this.field_a.drawParagraph(param1.field_s, param1.field_r + (param3 + var13), this.field_g + param2 + param1.field_e, -this.field_d - (var13 - param1.field_l), -(this.field_d << 1) + param1.field_p, this.field_f, this.field_h, 1, 1, 0);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_14_0 = var6;
          stackIn_14_1 = new StringBuilder().append("db.C(").append(param0).append(',');
          if (param1 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) stackIn_14_0), ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(')').toString());
        }
    }

    public static void clearStaticReferences(byte param0) {
        if (param0 >= -13) {
          field_b = (String) null;
          field_e = null;
          field_b = null;
          return;
        }
        field_e = null;
        field_b = null;
    }

    final static void initializeMenuPageLayouts(byte param0) {
        int var2 = 0;
        int var3 = 0;
        int var1 = 8;
        int var2Lifetime1;
        int var3Lifetime1;
        VineAndMenuLayoutSupport.defineMenuPageLayout(param0 ^ 30460, 176, 464, var1 + 40 - 2, 0, new int[]{0, 3, 11, 12, 4, 2, 13, 10}, 100);
        VineAndMenuLayoutSupport.defineMenuPageLayout(30380, 176, 464, var1 + 40, 1, new int[]{1, 11, 12, 4, 3, 6}, 145);
        if (param0 != 80) {
          field_e = (String) null;
          VineAndMenuLayoutSupport.defineMenuPageLayout(30380, ClientNoticeTextResources.field_h != 2 ? 75 : 65, 2 == ClientNoticeTextResources.field_h ? 575 : 565, var1 + 40, 2, new int[]{7, 8, 9, 5}, 380);
          VineAndMenuLayoutSupport.defineMenuPageLayout(30380, 255, 385, var1 + 40, 3, new int[]{16, 17, 19}, 380);
          VineAndMenuLayoutSupport.defineMenuPageLayout(30380, 255, 385, var1 + 40, 4, new int[]{16, 17, 18}, 380);
          VineAndMenuLayoutSupport.defineMenuPageLayout(30380, 166, 474, var1 + 40, 5, new int[]{5}, 370);
          VineAndMenuLayoutSupport.defineMenuPageLayout(param0 + 30300, 180, 460, 40 + var1, 6, new int[]{2, 5}, 370);
          VineAndMenuLayoutSupport.defineMenuPageLayout(param0 + 30300, 164, 476, 40 + var1, 7, new int[]{14, 15}, 200);
          VineAndMenuLayoutSupport.defineMenuPageLayout(param0 + 30300, 166, 474, 40 + var1, 8, new int[]{14, 5}, 370);
          VineAndMenuLayoutSupport.defineMenuPageLayout(30380, 166, 474, var1 + 40, 9, new int[]{14, 5}, 380);
          VineAndMenuLayoutSupport.defineMenuPageLayout(param0 + 30300, 180, 460, 40 + var1, 10, new int[]{5}, 370);
          SharedInterfaceAssets.field_b = BoundedRandomAccessFile.field_e.stringWidth(SceneDistortionAndSpriteSupport.field_a[11]);
          var2 = BoundedRandomAccessFile.field_e.stringWidth(SceneDistortionAndSpriteSupport.field_a[12]);
          if (!(var2 <= SharedInterfaceAssets.field_b)) {
            SharedInterfaceAssets.field_b = var2;
          }
          var3 = 4 + BoundedRandomAccessFile.field_e.field_j + BoundedRandomAccessFile.field_e.field_D;
          ReflectionCheckRequest.field_r[7] = BoundedRandomAccessFile.field_e.field_D + 200 + (BoundedRandomAccessFile.field_e.field_C + var3);
          SliderPainter.field_b[7] = 40 + var3;
          return;
        }
        VineAndMenuLayoutSupport.defineMenuPageLayout(30380, ClientNoticeTextResources.field_h != 2 ? 75 : 65, 2 == ClientNoticeTextResources.field_h ? 575 : 565, var1 + 40, 2, new int[]{7, 8, 9, 5}, 380);
        VineAndMenuLayoutSupport.defineMenuPageLayout(30380, 255, 385, var1 + 40, 3, new int[]{16, 17, 19}, 380);
        VineAndMenuLayoutSupport.defineMenuPageLayout(30380, 255, 385, var1 + 40, 4, new int[]{16, 17, 18}, 380);
        VineAndMenuLayoutSupport.defineMenuPageLayout(30380, 166, 474, var1 + 40, 5, new int[]{5}, 370);
        VineAndMenuLayoutSupport.defineMenuPageLayout(param0 + 30300, 180, 460, 40 + var1, 6, new int[]{2, 5}, 370);
        VineAndMenuLayoutSupport.defineMenuPageLayout(param0 + 30300, 164, 476, 40 + var1, 7, new int[]{14, 15}, 200);
        VineAndMenuLayoutSupport.defineMenuPageLayout(param0 + 30300, 166, 474, 40 + var1, 8, new int[]{14, 5}, 370);
        VineAndMenuLayoutSupport.defineMenuPageLayout(30380, 166, 474, var1 + 40, 9, new int[]{14, 5}, 380);
        VineAndMenuLayoutSupport.defineMenuPageLayout(param0 + 30300, 180, 460, 40 + var1, 10, new int[]{5}, 370);
        SharedInterfaceAssets.field_b = BoundedRandomAccessFile.field_e.stringWidth(SceneDistortionAndSpriteSupport.field_a[11]);
        var2Lifetime1 = BoundedRandomAccessFile.field_e.stringWidth(SceneDistortionAndSpriteSupport.field_a[12]);
        if (!(var2Lifetime1 <= SharedInterfaceAssets.field_b)) {
          SharedInterfaceAssets.field_b = var2Lifetime1;
        }
        var3Lifetime1 = 4 + BoundedRandomAccessFile.field_e.field_j + BoundedRandomAccessFile.field_e.field_D;
        ReflectionCheckRequest.field_r[7] = BoundedRandomAccessFile.field_e.field_D + 200 + (BoundedRandomAccessFile.field_e.field_C + var3Lifetime1);
        SliderPainter.field_b[7] = 40 + var3Lifetime1;
    }

    CircularSelectorPainter(BitmapFont param0, int param1, int param2, int param3, int param4, int param5, int param6, int param7) {
        try {
          this.field_a = param0;
          this.field_f = param3;
          this.field_j = param6;
          this.field_d = param1;
          this.field_h = param4;
          this.field_i = param7;
          this.field_g = param2;
          this.field_c = param5;
        } catch (RuntimeException runtimeException) {
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) runtimeException), "db.<init>(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ',' + param6 + ',' + param7 + ')');
        }
    }

    static {
        field_b = "Loading extra data";
        field_e = "Close";
    }
}
