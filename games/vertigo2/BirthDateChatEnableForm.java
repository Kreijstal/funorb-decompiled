/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class BirthDateChatEnableForm extends ArrayWidgetContainer implements WidgetActivationListener {
    static UiPanel field_L;
    private NumericDateInputWidget field_I;
    static String field_K;
    static int field_M;
    private InteractiveWidget field_J;

    final static void closeClientContextMenu(int param0) {
        if (null != ContactNamePrompt.field_Lb &&
          null != ContactNamePrompt.field_Lb.field_l) {
          ContactNamePrompt.field_Lb.field_l.field_V = false;
        }
        ContactNamePrompt.field_Lb = null;
        AlphaWidgetContainer.field_M = null;
        int var1 = -53 / ((param0 + 14) / 39);
    }

    final void layoutChildren(boolean param0) {
        int var2 = 250;
        if (!param0) {
          field_K = (String) null;
        }
        this.field_I.setBounds(false, -var2 + this.width >> 1, -25 + (20 + this.height) >> 1, 25, 140);
        this.field_J.setBounds(false, 10 + (140 + (this.width - var2 >> 1)), (-10 + this.height >> 1) + 2, 30, 100);
    }

    public final void onWidgetActivated(int param0, InteractiveWidget param1, byte param2, int param3, int param4) {
        if (this.field_I.getFieldValidator((byte) -5).getValidationStatus(-23996) != GuestPlayConfirmationForm.field_G) {
          return;
        }
        try {
          CachedMaterialTextureSource.sendDateOfBirthVerification((byte) 115, this.field_I.getYear(false), this.field_I.getDay(-32410), this.field_I.getMonthIndex(0));
          int var6_int = -75 / ((-63 - param2) / 51);
        } catch (RuntimeException runtimeException) {
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) runtimeException), "ql.C(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + param3 + ',' + param4 + ')');
        }
    }

    final void drawWidget(boolean param0, int param1, int param2, int param3) {
        if (param0) {
          UiWidget var6 = (UiWidget) null;
          this.updatePointer((byte) 54, -43, -84, (UiWidget) null);
        }
        super.drawWidget(param0, param1, param2, param3);
        LevelSelectionList.field_N.drawString(TextureDrawingPrimitive.field_d, param2 - (-this.x - 4), LevelSelectionList.field_N.field_z + (this.y + param3 + 4), 16777215, -1);
    }

    public static void releaseDeclaredStaticReferences(int param0) {
        if (param0 != 30560) {
          return;
        }
        field_K = null;
        field_L = null;
    }

    BirthDateChatEnableForm(int param0, int param1, int param2, int param3) {
        super(param0, param1, param2, param3, (WidgetListener) null);
        this.field_I = new NumericDateInputWidget(new TextFieldStyle(10000536), WeightedObjectCache.field_i, 0, 0, 140, 25);
        this.field_I.setDateValidator(-11808, new BirthDateValidator());
        this.field_J = new InteractiveWidget(CampaignScoreSubmission.field_x, (WidgetEventListener) (this));
        this.field_G = new UiWidget[]{(UiWidget) ((Object) this.field_I), (UiWidget) ((Object) this.field_J)};
        this.field_J.listener = (WidgetListener) ((Object) new ThreeSliceButtonStyle());
        this.refreshLayout(-128);
    }

    final static void updateIgnoreListRows(boolean param0, int param1, int param2) {
        ScrollableWidgetPane stackIn_3_0;
        int stackIn_3_1;
        int stackIn_3_2;
        boolean stackIn_3_3;
        boolean stackIn_4_4 = false;
        UiPanel stackIn_20_0 = null;
        String stackIn_21_1 = null;
        int stackIn_24_0 = 0;
        RuntimeException decompiledCaughtException = null;
        int var3_int = 0;
        RuntimeException var3 = null;
        IntrusiveDeque var4 = null;
        Object var5 = null;
        SocialListPlayerRow var6 = null;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        String var13_ref_String = null;
        int var13 = 0;
        int var14 = 0;
        int var15 = 0;
        PlayerContextMenu var16 = null;
        PlayerContextMenu var17 = null;
        var15 = Vertigo2.field_L ? 1 : 0;
        try {
          stackIn_3_0 = RadialSelectorWidget.field_O.field_Lb;
          stackIn_3_1 = 3 * (Archive.field_f + 2) * param2;
          stackIn_3_2 = 2;
          stackIn_3_3 = param0;
          stackIn_4_4 = (RadialSelectorWidget.field_O.field_Lb == AlphaWidgetContainer.field_M);
          var3_int = ((ScrollableWidgetPane) (Object) stackIn_3_0).layoutContentAndPollScroll(stackIn_3_1, stackIn_3_2, stackIn_3_3, stackIn_4_4, -83, Archive.field_f + 2) ? 1 : 0;
          if (param1 >= -126) {
            return;
          }
          var4 = RadialSelectorWidget.field_O.field_Mb.field_M;
          if (BirthDateValidationStatus.field_d != 2 &&
            BirthDateValidationStatus.field_d != 1) {
            RadialSelectorWidget.field_O.field_Lb.field_Lb.field_S = StatefulWidgetRenderer.field_t;
            RadialSelectorWidget.field_O.field_lb = false;
            DelegatingCanvas.clearChildWidgetInputState(0, RadialSelectorWidget.field_O.field_Mb);
            return;
          }
          RadialSelectorWidget.field_O.field_Lb.field_Lb.field_S = null;
          RadialSelectorWidget.field_O.field_lb = true;
          var5 = null;
          var6 = (SocialListPlayerRow) (var4.beginBackward((byte) 100));
          while (var6 != null) {
            var7 = 0;
            if (var6.field_M == null) {
              var6.field_Jb = new UiPanel(0L, IterableNodeHashTable.field_b);
              var6.addChildWidget(var6.field_Jb, 123);
              var6.field_Ob = new UiPanel(0L, IterableNodeHashTable.field_b);
              var6.addChildWidget(var6.field_Ob, 122);
              var7 = 1;
              var6.inheritParentDrawStateInChildren(-2147483648);
            }
            var6.field_Fb = RadialSelectorWidget.field_O.field_Mb.field_Fb;
            var6.field_Jb.setBoundsAndResetScroll(85, var6.field_Fb, Archive.field_f, 0, 0);
            var8 = 0;
            if (null != var6.field_Ib &&
              !var6.field_Ib.equals("")) {
              var6.field_Ob.field_B = 16737894;
              var6.field_Ob.field_Db = RectangleTexturePrimitive.field_q;
              var6.field_Ob.setBoundsAndResetScroll(126, RectangleTexturePrimitive.field_q.field_x + 3, Archive.field_f, 0, 0);
              var8 = 1;
            }
            var9 = 0;
            var10 = var6.field_Fb;
            if (var8 != 0) {
              var9 = RectangleTexturePrimitive.field_q.field_x + 3;
              var10 = var10 - var9;
            }
            stackIn_20_0 = var6.field_Jb;
            if (0 >= var10) {
              stackIn_21_1 = var6.field_Mb;
            } else {
              stackIn_21_1 = BitmapFont.truncateWithEllipsis(var6.field_Jb.field_z, var6.field_Mb, var10);
            }
            stackIn_20_0.field_S = stackIn_21_1;
            stackIn_24_0 = (var6.field_Jb.field_S.equals(var6.field_Mb)) ? 0 : 1;
            var11 = stackIn_24_0;
            var6.field_Jb.setBoundsAndResetScroll(104, var10, Archive.field_f, 0, var9);
            if (var3_int == 0) {
              var6.field_kb = Archive.field_f - var6.field_db;
            }
            if (var7 != 0) {
              RadialSelectorWidget.field_O.field_Mb.positionWidgetBelow((byte) 84, (UiPanel) (var5), var6, 2);
            }
            if (null != var6.field_Ob &&
              var6.field_Ob.field_pb) {
              NumericDateInputWidget.field_S = var6.field_Ib;
            } else {
              if (var6.field_Jb.field_pb &&
                var11 != 0) {
                NumericDateInputWidget.field_S = var6.field_Mb;
              }
            }
            if (var6.field_tb != 0) {
              StrongCacheEntry.openClientContextMenu(RadialSelectorWidget.field_O.field_Lb, -1, 4462, -1, var6.field_Mb, (int[]) null, var6, 0L, var6.field_Hb);
              var16 = ContactNamePrompt.field_Lb;
              var13_ref_String = ClampTextureFilter.field_B;
              var16.field_n.addTextMenuAction(var13_ref_String, 7, 0);
              var17 = ContactNamePrompt.field_Lb;
              var13 = ModalDialogHost.field_N;
              var14 = MultiplayerLobbyState.field_e;
              var17.field_n.layoutPopupAtAnchor(0, var14, -1220, var13, 0);
            }
            var5 = var6;
            var6 = (SocialListPlayerRow) (var4.nextBackward(75));
          }
          if (RadialSelectorWidget.field_O.field_Hb.field_tb != 0) {
            PlayerNameAndMenuSupport.field_d = new ContactNamePrompt(RadialSelectorWidget.field_O.field_Hb.field_ob, RadialSelectorWidget.field_O.field_Hb.field_C, RadialSelectorWidget.field_O.field_Hb.field_Fb, RadialSelectorWidget.field_O.field_Hb.field_db, DualLinkNode.field_r, ArithmeticCombineTextureFilter.field_B, AccountRequestState.field_b, AccountRequestState.field_b);
            AccountNameAvailabilityValidator.field_n = 2;
          }
          if (RadialSelectorWidget.field_O.field_Kb.field_tb == 0) {
            return;
          }
          PlayerNameAndMenuSupport.field_d = new ContactNamePrompt(RadialSelectorWidget.field_O.field_Kb.field_ob, RadialSelectorWidget.field_O.field_Kb.field_C, RadialSelectorWidget.field_O.field_Kb.field_Fb, RadialSelectorWidget.field_O.field_Kb.field_db, WeightedCacheEntry.field_y, ArithmeticCombineTextureFilter.field_B, AccountRequestState.field_b, AccountRequestState.field_b);
          AccountNameAvailabilityValidator.field_n = 3;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) var3), "ql.A(" + param0 + ',' + param1 + ',' + param2 + ')');
        }
    }

    final void updatePointer(byte param0, int param1, int param2, UiWidget param3) {
        InteractiveWidget stackIn_2_0 = null;
        boolean stackIn_3_1 = false;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var5 = null;
        try {
          super.updatePointer((byte) 102, param1, param2, param3);
          stackIn_2_0 = this.field_J;
          stackIn_3_1 = (this.field_I.getFieldValidator((byte) -5).getValidationStatus(-23996) == GuestPlayConfirmationForm.field_G);
          stackIn_2_0.field_F = stackIn_3_1;
          if (param0 < 6) {
            field_L = (UiPanel) null;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_8_0 = var5;
          stackIn_8_1 = new StringBuilder().append("ql.E(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(')').toString());
        }
    }

    static {
        field_K = "Unfortunately we are unable to create an account for you at this time.";
    }
}
