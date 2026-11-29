/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

class DequeWidgetContainer extends UiWidget implements WidgetContainerMarker {
    IntrusiveDeque field_u;
    static String field_v;
    static java.awt.Frame field_t;

    final void setBounds(int param0, int param1, int param2, int param3, int param4) {
        int var6 = 9 / ((-29 - param0) / 53);
        super.setBounds(-93, param1, param2, param3, param4);
        this.refreshChildLayouts(-110);
    }

    final void pointerReleased(int param0, int param1, UiWidget param2, int param3, int param4, int param5) {
        RuntimeException runtimeException = null;
        IntrusiveDequeIterator var7 = null;
        UiWidget var8 = null;
        int var9 = 0;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        var9 = Transmogrify.field_A ? 1 : 0;
        try {
          var7 = new IntrusiveDequeIterator(this.field_u);
          if (param3 != -1) {
            return;
          }
          var8 = (UiWidget) (var7.beginBackward(param3 - 90));
          while (var8 != null) {
            if (var8.isLinked(8)) {
              var8.pointerReleased(this.field_n + param0, param1, param2, -1, param4, this.field_p + param5);
              var8 = (UiWidget) (var7.nextBackward(405142401));
              continue;
            }
            break;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_10_0 = runtimeException;
          stackIn_10_1 = new StringBuilder().append("aj.BA(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(')').toString());
        }
    }

    void updatePointer(int param0, byte param1, UiWidget param2, int param3) {
        RuntimeException runtimeException = null;
        IntrusiveDequeIterator var5 = null;
        UiWidget var6 = null;
        int var7 = 0;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        var7 = Transmogrify.field_A ? 1 : 0;
        try {
          super.updatePointer(param0, param1, param2, param3);
          var5 = new IntrusiveDequeIterator(this.field_u);
          var6 = (UiWidget) (var5.beginBackward(-95));
          while (var6 != null) {
            if (var6.isLinked(8)) {
              var6.updatePointer(param0 + this.field_n, (byte) -12, param2, param3 + this.field_p);
              var6 = (UiWidget) (var5.nextBackward(param1 ^ -405142411));
              continue;
            }
            break;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_8_0 = runtimeException;
          stackIn_8_1 = new StringBuilder().append("aj.B(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param3).append(')').toString());
        }
    }

    final boolean pointerPressed(int param0, int param1, UiWidget param2, int param3, int param4, int param5, int param6) {
        IntrusiveDequeIterator var8 = null;
        RuntimeException var8_ref = null;
        UiWidget var9 = null;
        int var10 = 0;
        RuntimeException stackIn_14_0 = null;
        StringBuilder stackIn_14_1 = null;
        String stackIn_15_2 = null;
        RuntimeException decompiledCaughtException = null;
        var10 = Transmogrify.field_A ? 1 : 0;
        try {
          var8 = new IntrusiveDequeIterator(this.field_u);
          if (param4 != -30386) {
            this.getTooltipText(-5);
          }
          var9 = (UiWidget) (var8.beginBackward(-108));
          while (var9 != null) {
            if (var9.isLinked(8)) {
              if (!var9.pointerPressed(param0, param1, param2, param3 + this.field_p, -30386, param5, this.field_n + param6)) {
                var9 = (UiWidget) (var8.nextBackward(405142401));
                continue;
              }
              return true;
            }
            break;
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var8_ref = decompiledCaughtException;
          stackIn_14_0 = var8_ref;
          stackIn_14_1 = new StringBuilder().append("aj.O(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) stackIn_14_0), ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(',').append(param6).append(')').toString());
        }
    }

    final boolean takeFocus(UiWidget param0, int param1) {
        IntrusiveDequeIterator var3 = null;
        RuntimeException var3_ref = null;
        UiWidget var4 = null;
        int var5 = 0;
        RuntimeException stackIn_15_0 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        RuntimeException decompiledCaughtException = null;
        var5 = Transmogrify.field_A ? 1 : 0;
        try {
          var3 = new IntrusiveDequeIterator(this.field_u);
          if (param1 > -11) {
            return true;
          }
          var4 = (UiWidget) (var3.beginBackward(-117));
          while (var4 != null) {
            if (var4.takeFocus(param0, -87)) {
              return true;
            }
            var4 = (UiWidget) (var3.nextBackward(405142401));
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_15_0 = var3_ref;
          stackIn_15_1 = new StringBuilder().append("aj.M(");
          if (param0 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) stackIn_15_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(',').append(param1).append(')').toString());
        }
    }

    final boolean isFocused(byte param0) {
        int var2 = -52 % ((param0 + 57) / 46);
        return null != this.getFocusedChild(-124) ? true : false;
    }

    UiWidget getFocusedChild(int param0) {
        IntrusiveDequeIterator var2;
        UiWidget var3;
        int var4;
        var4 = Transmogrify.field_A ? 1 : 0;
        var2 = new IntrusiveDequeIterator(this.field_u);
        var3 = (UiWidget) (var2.beginBackward(-123));
        if (param0 >= -112) {
          return (UiWidget) null;
        }
        while (var3 != null) {
          if (var3.isFocused((byte) 78)) {
            return var3;
          }
          var3 = (UiWidget) (var2.nextBackward(405142401));
        }
        return null;
    }

    final StringBuilder appendDebugTree(int param0, int param1, StringBuilder param2, Hashtable param3) {
        RuntimeException var5 = null;
        UiWidget var6 = null;
        StringBuilder stackIn_6_0 = null;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (this.beginDebugTreeEntry((byte) -70, param3, param2, param0)) {
            this.appendDebugProperties(param2, 68, param0, param3);
            this.appendChildDebugTrees(-12060, param3, param2, param0);
          }
          if (param1 > -20) {
            var6 = (UiWidget) null;
            this.addChild((UiWidget) null, (byte) -109);
          }
          stackIn_6_0 = (StringBuilder) (param2);
          return stackIn_6_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_9_0 = var5;
          stackIn_9_1 = new StringBuilder().append("aj.Q(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          stackIn_12_1 = ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',');
          if (param3 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(')').toString());
        }
    }

    static long bitwiseXor(long param0, long param1) {
        return param0 ^ param1;
    }

    final int getMaximumRenderLayer(int param0) {
        int var5 = 0;
        int var6 = Transmogrify.field_A ? 1 : 0;
        if (param0 >= -41) {
          return -79;
        }
        int var2 = 0;
        IntrusiveDequeIterator var3 = new IntrusiveDequeIterator(this.field_u);
        UiWidget var4 = (UiWidget) (var3.beginBackward(-127));
        while (var4 != null) {
          var5 = var4.getMaximumRenderLayer(-68);
          if (var2 < var5) {
            var2 = var5;
          }
          var4 = (UiWidget) (var3.nextBackward(405142401));
        }
        return var2;
    }

    final void addChild(UiWidget param0, byte param1) {
        try {
          this.field_u.addLast(param0, -111);
          if (param1 >= -77) {
            field_t = (java.awt.Frame) null;
          }
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) runtimeException), "aj.IB(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final static void resetArchiveConnectionFailureCounters(int param0) {
        GameLoadRequest.field_h.field_p = param0;
        GameLoadRequest.field_h.field_k = 0;
    }

    final static void initializeAudioOutputs(java.awt.Component param0, int param1, int param2, MidiPcmStream param3, boolean param4, int param5, PlatformTaskDispatcher param6, int param7) {
        try {
          AudioOutput.configureAudio(param5, param4, 10);
          Bzip2State.field_h = AudioOutput.createOutput(param6, param0, 0, param1);
          StartupLogoAndArchiveText.field_a = AudioOutput.createOutput(param6, param0, 1, param7);
          DisplayNameAndTextResources.field_a = new PcmStreamMixer();
          NamedSpriteLoader.field_b = param7 * 1000 / param5;
          StartupLogoAndArchiveText.field_a.setRootStream(DisplayNameAndTextResources.field_a);
          GuestPlayConfirmationForm.field_D = param3;
          GuestPlayConfirmationForm.field_D.setMasterVolume((byte) 107, AccountInputAndLoginState.field_a);
          Bzip2State.field_h.setRootStream(GuestPlayConfirmationForm.field_D);
          if (param2 != 22290) {
            ResourceArchive var9 = (ResourceArchive) null;
            DequeWidgetContainer.loadCommonInterfaceAssets((ResourceArchive) null, (ResourceArchive) null, (ResourceArchive) null, -25);
          }
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) runtimeException), "aj.JB(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + (param3 != null ? "{...}" : "null") + ',' + param4 + ',' + param5 + ',' + (param6 != null ? "{...}" : "null") + ',' + param7 + ')');
        }
    }

    final String getTooltipText(int param0) {
        IntrusiveDequeIterator var2;
        UiWidget var3;
        String var4;
        int var5;
        var5 = Transmogrify.field_A ? 1 : 0;
        if (param0 != 4) {
          DequeWidgetContainer.getSaveResultsLoginPrompt(false, true, true, true);
        }
        var2 = new IntrusiveDequeIterator(this.field_u);
        var3 = (UiWidget) (var2.beginBackward(-95));
        while (var3 != null) {
          var4 = var3.getTooltipText(4);
          if (var4 != null) {
            return var4;
          }
          var3 = (UiWidget) (var2.nextBackward(param0 + 405142397));
        }
        return null;
    }

    public static void clearWidgetContainerStaticReferences(int param0) {
        field_v = null;
        field_t = null;
        if (param0 != 32) {
          DequeWidgetContainer.resetArchiveConnectionFailureCounters(-45);
        }
    }

    final static void loadCommonInterfaceAssets(ResourceArchive param0, ResourceArchive param1, ResourceArchive param2, int param3) {
        Sprite var17 = null;
        IndexedSprite[] var5 = null;
        IndexedSprite[][] var6 = null;
        int[][] var19 = null;
        int[][] var16 = null;
        int[][] var7 = null;
        IndexedSprite[] var14 = null;
        int var11_int = 0;
        Sprite var15 = null;
        Sprite var18 = null;
        Sprite var11 = null;
        Sprite var12 = null;
        int var8 = 0;
        int var9 = 0;
        int var13 = Transmogrify.field_A ? 1 : 0;
        int var8Lifetime1;
        int var9Lifetime1;
        try {
          TileLayoutAndRequestSupport.field_f = ContextualRuntimeException.loadSpriteFramesByName(param2, (byte) 127, "commonui", "frame_top");
          ArchiveRequest.field_l = ContextualRuntimeException.loadSpriteFramesByName(param2, (byte) 125, "commonui", "frame_bottom");
          LoadingProgressState.field_a = NamedSpriteLoader.loadSpriteByName("commonui", "jagex_logo_grey", param2, 113);
          CountdownAndDialogAssets.field_b = ContextualRuntimeException.loadSpriteFramesByName(param2, (byte) 125, "commonui", "button");
          UpdateServerConnector.field_b = ProgressMessageDialog.loadBitmapSpritesByName("commonui", param2, (byte) -46, "validation");
          MenuSelectionInput.field_i = (BitmapFont) ((Object) TileLayoutAndRequestSupport.loadBitmapFontByName(param2, "commonui", 32, param1, "arezzo12"));
          MenuTheme.field_h = (BitmapFont) ((Object) TileLayoutAndRequestSupport.loadBitmapFontByName(param2, "commonui", 32, param1, "arezzo14"));
          ArchiveRequest.field_q = (BitmapFont) ((Object) TileLayoutAndRequestSupport.loadBitmapFontByName(param2, "commonui", param3 - 2394310, param1, "arezzo14bold"));
          var17 = new Sprite(param0.getFileByName("", (byte) 100, "button.gif"), (java.awt.Component) ((Object) AchievementNotice.field_k));
          UpdateHandshakeAndSpriteResources.loadIndexedSpriteByName("commonui", param3 ^ -2392393, param2, "dropdown");
          var5 = MusicPatchPcmStream.loadIndexedSpritesByName((byte) -43, param2, "screen_options", "commonui");
          NanoFrameTimer.field_h = new IndexedSprite[4];
          LoadingLabelAndScreenOptionIcons.field_a = new IndexedSprite[4];
          TextLayoutAndTileSupport.field_b = new IndexedSprite[4];
          var6 = new IndexedSprite[][]{LoadingLabelAndScreenOptionIcons.field_a, NanoFrameTimer.field_h, TextLayoutAndTileSupport.field_b};
          var19 = new int[4][];
          var16 = var19;
          var7 = var16;
          var7[0] = var5[0].field_j;
          for (var8 = 1; var19.length > var8; var8++) {
            var7[var8] = (int[]) ((Object) var19[0].clone());
          }
          var8Lifetime1 = var5[0].field_i[0];
          var19[2][var8Lifetime1] = 16777215;
          var19[1][var8Lifetime1] = param3;
          var19[3][var8Lifetime1] = 4767999;
          for (var9 = 0; var9 < 3; var9++) {
            var14 = var6[var9];
            IndexedSprite[] var10 = var14;
            for (var11_int = 0; var11_int < var14.length; var11_int++) {
              var14[var11_int] = QuickChatAndAccountPrompts.copyIndexedSpriteWithPalette(var5[var9], var19[var11_int], -2);
            }
          }
          var9Lifetime1 = var17.field_m;
          DialogAndOverlayRendering.pushRasterState((byte) 108);
          var17.bindAsRenderTarget();
          SoftwareRasterizer.grayscaleRectangle(0, 0, SoftwareRasterizer.field_c, SoftwareRasterizer.field_g);
          var15 = new Sprite(var9Lifetime1, var9Lifetime1);
          var18 = var15;
          var18.bindAsRenderTarget();
          var17.drawOpaque(0, 0);
          var11 = new Sprite(var9Lifetime1, var9Lifetime1);
          var11.bindAsRenderTarget();
          var17.drawOpaque(-var17.field_n + var9Lifetime1, 0);
          var12 = new Sprite(-(2 * var9Lifetime1) + var17.field_n, var9Lifetime1);
          var12.bindAsRenderTarget();
          var17.drawOpaque(-var9Lifetime1, 0);
          SingleChildWidgetContainer.restoreGraphicsState(true);
          CountdownAndDialogAssets.field_b = new Sprite[]{var15, var12, var11};
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) runtimeException), "aj.QB(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + (param2 != null ? "{...}" : "null") + ',' + param3 + ')');
        }
    }

    final static String getSaveResultsLoginPrompt(boolean param0, boolean param1, boolean param2, boolean param3) {
        int var4 = 0;
        if (param1) {
          var4 += 4;
        }
        if (param3) {
          var4 += 2;
        }
        if (param2) {
          var4++;
        }
        if (!param0) {
          return (String) null;
        }
        return StandardContentDialog.field_cb[var4];
    }

    boolean handleKey(int param0, UiWidget param1, byte param2, char param3) {
        RuntimeException var5 = null;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        UiWidget var9 = null;
        IntrusiveDequeIterator var10 = null;
        boolean stackIn_13_0 = false;
        RuntimeException stackIn_18_0 = null;
        StringBuilder stackIn_18_1 = null;
        String stackIn_19_2 = null;
        RuntimeException decompiledCaughtException = null;
        var8 = Transmogrify.field_A ? 1 : 0;
        try {
          var6 = 26 % ((65 - param2) / 55);
          var10 = new IntrusiveDequeIterator(this.field_u);
          var9 = (UiWidget) (var10.beginBackward(-117));
          while (var9 != null) {
            if (var9.isLinked(8)) {
              if (var9.isFocused((byte) -103) &&
                var9.handleKey(param0, param1, (byte) 125, param3)) {
                return true;
              }
              var9 = (UiWidget) (var10.nextBackward(405142401));
              continue;
            }
            break;
          }
          var7 = param0;
          if (80 != var7) {
            return false;
          }
          if (ValidationStatusIcon.field_B[81]) {
            stackIn_13_0 = this.focusPreviousChild(2, param1);
          } else {
            stackIn_13_0 = this.focusNextChild(param1, 56);
          }
          return stackIn_13_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_18_0 = var5;
          stackIn_18_1 = new StringBuilder().append("aj.K(").append(param0).append(',');
          if (param1 == null) {
            stackIn_19_2 = "null";
          } else {
            stackIn_19_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) stackIn_18_0), ((StringBuilder) (Object) stackIn_18_1).append(stackIn_19_2).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    private final void refreshChildLayouts(int param0) {
        int var4 = Transmogrify.field_A ? 1 : 0;
        IntrusiveDequeIterator var2 = new IntrusiveDequeIterator(this.field_u);
        if (param0 > -72) {
          return;
        }
        UiWidget var3 = (UiWidget) (var2.beginBackward(-125));
        while (var3 != null) {
          var3.refreshLayout((byte) 38);
          var3 = (UiWidget) (var2.nextBackward(405142401));
        }
    }

    final boolean focusNextChild(UiWidget param0, int param1) {
        IntrusiveDequeIterator var3 = null;
        RuntimeException var3_ref = null;
        UiWidget var4 = null;
        IntrusiveDequeIterator var5 = null;
        UiWidget var6 = null;
        int var7 = 0;
        RuntimeException stackIn_22_0 = null;
        StringBuilder stackIn_22_1 = null;
        String stackIn_23_2 = null;
        RuntimeException decompiledCaughtException = null;
        var7 = Transmogrify.field_A ? 1 : 0;
        try {
          if (this.field_u.isEmpty(-1)) {
            return false;
          }
          var3 = new IntrusiveDequeIterator(this.field_u);
          if (param1 <= 44) {
            return true;
          }
          var4 = (UiWidget) (var3.beginBackward(-117));
          while (var4 != null) {
            if (var4.isFocused((byte) -118)) {
              var5 = new IntrusiveDequeIterator(this.field_u);
              var5.beginBackwardAt(var4, 95);
              var6 = (UiWidget) (var5.nextBackward(405142401));
              while (var6 != null) {
                if (var6.takeFocus(param0, -30)) {
                  return true;
                }
                var6 = (UiWidget) (var5.nextBackward(405142401));
              }
            }
            var4 = (UiWidget) (var3.nextBackward(405142401));
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_22_0 = var3_ref;
          stackIn_22_1 = new StringBuilder().append("aj.MB(");
          if (param0 == null) {
            stackIn_23_2 = "null";
          } else {
            stackIn_23_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) stackIn_22_0), ((StringBuilder) (Object) stackIn_22_1).append(stackIn_23_2).append(',').append(param1).append(')').toString());
        }
    }

    private final void appendChildDebugTrees(int param0, Hashtable param1, StringBuilder param2, int param3) {
        StringBuilder discarded$3 = null;
        int var7 = 0;
        StringBuilder discarded$4 = null;
        IntrusiveDequeIterator var5 = null;
        UiWidget var6 = null;
        int var8 = 0;
        RuntimeException stackIn_12_0 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var5_ref = null;
        var8 = Transmogrify.field_A ? 1 : 0;
        try {
          var5 = new IntrusiveDequeIterator(this.field_u);
          if (param0 != -12060) {
            this.field_u = (IntrusiveDeque) null;
          }
          var6 = (UiWidget) (var5.beginBackward(param0 + 11962));
          while (var6 != null) {
            discarded$3 = param2.append('\n');
            for (var7 = 0; var7 <= param3; var7++) {
              discarded$4 = param2.append(' ');
            }
            var6.appendDebugTree(1 + param3, -43, param2, param1);
            var6 = (UiWidget) (var5.nextBackward(405142401));
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5_ref = decompiledCaughtException;
          stackIn_12_0 = var5_ref;
          stackIn_12_1 = new StringBuilder().append("aj.HB(").append(param0).append(',');
          if (param1 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          stackIn_15_1 = ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',');
          if (param2 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) stackIn_12_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(',').append(param3).append(')').toString());
        }
    }

    void drawWidget(int param0, int param1, int param2, byte param3) {
        int var8 = Transmogrify.field_A ? 1 : 0;
        int var6 = -80 % ((77 - param3) / 34);
        if (param2 == 0 &&
          this.field_q != null) {
          this.field_q.paintWidget(param0, param1, true, (byte) 103, (UiWidget) (this));
        }
        IntrusiveDequeIterator var5 = new IntrusiveDequeIterator(this.field_u);
        UiWidget var7 = (UiWidget) (var5.beginForward((byte) 62));
        while (var7 != null) {
          var7.drawWidget(param0 + this.field_p, param1 + this.field_n, param2, (byte) 9);
          var7 = (UiWidget) (var5.nextForward(-29339));
        }
    }

    final boolean focusPreviousChild(int param0, UiWidget param1) {
        RuntimeException var3 = null;
        UiWidget var4 = null;
        IntrusiveDequeIterator var5 = null;
        UiWidget var6 = null;
        int var7 = 0;
        IntrusiveDequeIterator var8 = null;
        RuntimeException stackIn_20_0 = null;
        StringBuilder stackIn_20_1 = null;
        String stackIn_21_2 = null;
        RuntimeException decompiledCaughtException = null;
        var7 = Transmogrify.field_A ? 1 : 0;
        try {
          if (this.field_u.isEmpty(-1)) {
            return false;
          }
          var8 = new IntrusiveDequeIterator(this.field_u);
          if (param0 != 2) {
            this.handleKey(-95, (UiWidget) null, (byte) -47, '￈');
          }
          var4 = (UiWidget) (var8.beginForward((byte) 62));
          while (var4 != null) {
            if (var4.isFocused((byte) -112)) {
              var5 = new IntrusiveDequeIterator(this.field_u);
              var5.beginForwardAt(var4, true);
              var6 = (UiWidget) (var5.nextForward(-29339));
              while (var6 != null) {
                if (!var6.takeFocus(param1, -69)) {
                  var6 = (UiWidget) (var5.nextForward(-29339));
                  continue;
                }
                return true;
              }
            }
            var4 = (UiWidget) (var8.nextForward(-29339));
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_20_0 = var3;
          stackIn_20_1 = new StringBuilder().append("aj.NB(").append(param0).append(',');
          if (param1 == null) {
            stackIn_21_2 = "null";
          } else {
            stackIn_21_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) stackIn_20_0), ((StringBuilder) (Object) stackIn_20_1).append(stackIn_21_2).append(')').toString());
        }
    }

    DequeWidgetContainer(int param0, int param1, int param2, int param3, WidgetRenderer param4) {
        super(param0, param1, param2, param3, param4, (WidgetEventListener) null);
        this.field_u = new IntrusiveDeque();
    }

    final boolean handleWheel(int param0, int param1, UiWidget param2, int param3, int param4, int param5, int param6) {
        IntrusiveDequeIterator var8 = null;
        RuntimeException var8_ref = null;
        UiWidget var9 = null;
        int var10 = 0;
        RuntimeException stackIn_17_0 = null;
        StringBuilder stackIn_17_1 = null;
        String stackIn_18_2 = null;
        RuntimeException decompiledCaughtException = null;
        var10 = Transmogrify.field_A ? 1 : 0;
        try {
          var8 = new IntrusiveDequeIterator(this.field_u);
          var9 = (UiWidget) (var8.beginBackward(param5 ^ 114));
          while (var9 != null) {
            if (var9.isLinked(8)) {
              if (var9.isFocused((byte) -119) &&
                var9.handleWheel(param0, param1, param2, param3, param4, -17, param6)) {
                return true;
              }
              var9 = (UiWidget) (var8.nextBackward(405142401));
              continue;
            }
            break;
          }
          if (param5 == -17) {
            return false;
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var8_ref = decompiledCaughtException;
          stackIn_17_0 = var8_ref;
          stackIn_17_1 = new StringBuilder().append("aj.R(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_18_2 = "null";
          } else {
            stackIn_18_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) stackIn_17_0), ((StringBuilder) (Object) stackIn_17_1).append(stackIn_18_2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(',').append(param6).append(')').toString());
        }
    }

    final void blur(int param0) {
        int var4 = Transmogrify.field_A ? 1 : 0;
        IntrusiveDequeIterator var2 = new IntrusiveDequeIterator(this.field_u);
        UiWidget var3 = (UiWidget) (var2.beginBackward(-114));
        if (param0 != -29113) {
          this.field_u = (IntrusiveDeque) null;
        }
        while (var3 != null) {
          var3.blur(-29113);
          var3 = (UiWidget) (var2.nextBackward(param0 ^ -405113402));
        }
    }

    static {
        field_v = "Mouse over an icon for details";
    }
}
