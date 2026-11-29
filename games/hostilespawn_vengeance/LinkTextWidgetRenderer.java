/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LinkTextWidgetRenderer implements WidgetRenderer {
    private int field_g;
    static GridPoint field_f;
    static String field_d;
    private int field_e;
    private BitmapFont field_h;
    static RgbSprite field_c;
    static String[] field_a;
    static String field_i;
    static RgbSprite field_j;
    static AccountRequestState field_b;

    public static void clearLinkRendererStatics(int param0) {
        field_b = null;
        field_f = null;
        field_d = null;
        field_c = null;
        field_j = null;
        if (param0 == 70) {
          field_a = null;
          field_i = null;
          return;
        }
        LinkTextWidgetRenderer.getFullscreenOverlayHeight((byte) -81);
        field_a = null;
        field_i = null;
    }

    public LinkTextWidgetRenderer() {
        this.field_e = 1;
        this.field_g = 1;
        this.field_h = PendingScoreSubmission.field_s;
    }

    final static int getFullscreenOverlayHeight(byte param0) {
        if (param0 != -1) {
          return -63;
        }
        return ArchiveIndex.field_m;
    }

    final static void unlockAchievement(int param0, byte param1, int param2) {
        if (0 > param2) {
          return;
        }
        if (param2 >= 42) {
          return;
        }
        if (StrongReferenceCacheEntry.isPackedBitSet(param2, ArchiveProvider.field_c, false)) {
          return;
        }
        ActiveMissionAndAudioState.field_n = ActiveMissionAndAudioState.field_n + NanoFrameTimer.field_m;
        RememberedLoginMethod.field_a = RememberedLoginMethod.field_a + 1;
        int[] var6 = ArchiveProvider.field_c;
        int[] var3 = var6;
        int var4 = param2;
        var6[var4 >> 5] = AccountValidationError.bitwiseOr(var6[var4 >> 5], 1 << PcmOutputWorker.bitwiseAnd(31, var4));
        int[] var7 = FieldValidationStatus.field_b;
        var3 = var7;
        var4 = param2;
        var7[var4 >> 5] = AccountValidationError.bitwiseOr(var7[var4 >> 5], 1 << PcmOutputWorker.bitwiseAnd(var4, 31));
        int var5 = 20 / ((-70 - param1) / 40);
        QuickChatPhraseArchive.field_i.addLast(new AchievementNotification(param2), 90);
        if (!StandardContentDialog.isGuestSession(3)) {
          HudTextAndScoreLookupSupport.queueScoreLookup(FrameTimer.field_b, RememberedLoginMethod.field_a, true, 4, NanoFrameTimer.field_m, param0, ActiveMissionAndAudioState.field_n, param2);
          ArchiveSourceManager.field_j = BinarySubmissionAndPickupResources.queueIntegerArrayRequest(4, -2178);
          return;
        }
        IntrusiveDeque.field_c.addLast(new PendingAchievementScoreLookup(param2, param0, ActiveMissionAndAudioState.field_n, FrameTimer.field_b, NanoFrameTimer.field_m, RememberedLoginMethod.field_a), 89);
    }

    public final void paintWidget(int param0, int param1, int param2, UiWidget param3, boolean param4) {
        int stackIn_5_0 = 0;
        RuntimeException stackIn_21_0 = null;
        StringBuilder stackIn_21_1 = null;
        String stackIn_22_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var6_int = 0;
        RuntimeException var6 = null;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        var11 = HostileSpawn.field_I ? 1 : 0;
        try {
          if (!param3.field_u &&
            !param3.isFocused(-9015)) {
            stackIn_5_0 = 2188450;
          } else {
            stackIn_5_0 = 3249872;
          }
          var6_int = stackIn_5_0;
          if (param2 != 15430) {
            return;
          }
          this.field_h.drawParagraph("<u=" + Integer.toString(var6_int, 16) + ">" + param3.field_n + "</u>", param1 + param3.field_v, param0 + param3.field_m, param3.field_s, param3.field_x, var6_int, -1, this.field_e, this.field_g, this.field_h.field_y + this.field_h.field_F);
          if (param3.isFocused(param2 - 24445)) {
            var7 = this.field_h.stringWidth(param3.field_n);
            var8 = this.field_h.field_y + this.field_h.field_F;
            var9 = param1 + param3.field_v;
            var10 = param3.field_m + param0;
            if (this.field_e == 2) {
              var9 = var9 + (-var7 + param3.field_s);
            } else {
              if (this.field_e == 1) {
                var9 = var9 + (param3.field_s - var7 >> 1);
              }
            }
            if (this.field_g == 2) {
              var10 = var10 + (-var8 + param3.field_x);
            } else {
              if (this.field_g == 1) {
                var10 = var10 + (param3.field_x - var8 >> 1);
              }
            }
            DualLinkNodeDeque.drawClippedDottedRectangle(var8, 2 + var10, (byte) 65, var9 - 2, var7 + 4);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_21_0 = var6;
          stackIn_21_1 = new StringBuilder().append("ti.B(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_22_2 = "null";
          } else {
            stackIn_22_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_21_0), ((StringBuilder) (Object) stackIn_21_1).append(stackIn_22_2).append(',').append(param4).append(')').toString());
        }
    }

    LinkTextWidgetRenderer(BitmapFont param0, int param1, int param2) {
        try {
          this.field_h = param0;
          this.field_e = param1;
          this.field_g = param2;
        } catch (RuntimeException runtimeException) {
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) runtimeException), "ti.<init>(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ')');
        }
    }

    final static MouseWheelInput createMouseWheelInput(byte param0) {
        try {
          Throwable var1 = null;
          MouseWheelInput stackIn_3_0 = null;
          Throwable decompiledCaughtException = null;
          if (param0 > -50) {
            LinkTextWidgetRenderer.clearLinkRendererStatics(109);
          }
          try {
            stackIn_3_0 = (MouseWheelInput) (Class.forName("MouseWheelHandler").newInstance());
            return stackIn_3_0;
          } catch (java.lang.Throwable decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var1 = decompiledCaughtException;
            return null;
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    static {
        field_f = new GridPoint();
        field_c = new RgbSprite(270, 70);
        field_i = "Invalid password.";
        field_a = new String[]{null, "To store your progress, you must log in or create a free account.#Alternatively, click <%0> to discard it and continue.", "To store your score, you must log in or create a free account.#Alternatively, click <%0> to discard it and continue.", "To store your score and progress, you must log in or create a free account.#Alternatively, click <%0> to discard them and continue.", "To store your achievements, you must log in or create a free account.#Alternatively, click <%0> to discard them and continue.", "To store your achievements and progress, you must log in or create a free account.#Alternatively, click <%0> to discard them and continue.", "To store your achievements and score, you must log in or create a free account.#Alternatively, click <%0> to discard them and continue.", "To store your achievements, score and progress, you must log in or create a free account.#Alternatively, click <%0> to discard them and continue."};
        field_b = new AccountRequestState();
    }
}
