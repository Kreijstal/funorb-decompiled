/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ValidatedTextField extends EditableTextField implements FieldValidatorProvider {
    private FieldValidator field_fb;
    private int field_gb;
    static int field_ib;
    static IntrusiveDeque field_db;
    static int[] field_hb;
    static int[][] field_eb;
    static int[] field_jb;

    public static void resetStaticState(byte param0) {
        field_eb = (int[][]) null;
        field_jb = null;
        if (param0 >= 6) {
          field_hb = null;
          field_db = null;
          return;
        }
        field_ib = 113;
        field_hb = null;
        field_db = null;
    }

    final void updatePointer(UiComponent param0, int param1, byte param2, int param3) {
        try {
          super.updatePointer(param0, param1, (byte) -114, param3);
          if (param2 >= -97) {
            field_jb = (int[]) null;
          }
          this.field_gb = ConfirmedEmailAvailabilityValidator.field_u - this.field_m - param1;
        } catch (RuntimeException runtimeException) {
          throw LocalizedClientText.wrapException((Throwable) ((Object) runtimeException), "rf.U(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + param3 + ')');
        }
    }

    final static void resetNoticeDisplayState(int param0) {
        RasterStateAndInterfaceResources.field_g = null;
        AchievementPopupEntry.field_n = -1;
        LevelResultSubmission.field_p = 0;
        DialogMessagePane.field_R = false;
        TowerEntityRenderState.field_h = -1;
        if (param0 != 19630) {
          ValidatedTextField.drawFramedNotice(119);
        }
    }

    final static void initializeAccountInterface(ResourceArchive param0, byte param1, boolean param2, ResourceArchive param3, ResourceArchive param4) {
        try {
          HighscoreSubmission.field_k = MouseWheelInput.createEmailAvailabilityResult("", true);
          HighscoreSubmission.field_k.completeAvailabilityCheck((byte) 56, false);
          CommonInterfaceAssets.loadCommonInterfaceAssets(param4, param3, param1 + 23104, param0);
          AchievementPopupEntry.initializeDialogHost(-1247);
          if (param1 != -23) {
            ResourceArchive var6 = (ResourceArchive) null;
            ValidatedTextField.initializeAccountInterface((ResourceArchive) null, (byte) 35, false, (ResourceArchive) null, (ResourceArchive) null);
          }
          WidgetStyleLayer.field_a = AchievementAndSoundSupport.field_c;
          SavedGameUpdate.field_p = AchievementAndSoundSupport.field_c;
        } catch (RuntimeException runtimeException) {
          throw LocalizedClientText.wrapException((Throwable) ((Object) runtimeException), "rf.FA(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + (param3 != null ? "{...}" : "null") + ',' + (param4 != null ? "{...}" : "null") + ')');
        }
    }

    final String getTooltipText(boolean param0) {
        if (!this.field_w) {
          return null;
        }
        if (this.field_r == null) {
          return null;
        }
        if (!param0) {
          IntrusiveDeque.setTooltipAnchorPosition(this.field_p - (this.field_gb - ConfirmedEmailAvailabilityValidator.field_u), MarkedSliderRenderer.field_d, -6665);
          return this.field_r;
        }
        field_jb = (int[]) null;
        IntrusiveDeque.setTooltipAnchorPosition(this.field_p - (this.field_gb - ConfirmedEmailAvailabilityValidator.field_u), MarkedSliderRenderer.field_d, -6665);
        return this.field_r;
    }

    final void notifyTextChanged(int param0) {
        super.notifyTextChanged(-95);
        if (this.field_fb != null) {
          this.field_fb.recordInputChange(true);
        }
        if (param0 < -79) {
          return;
        }
        field_db = (IntrusiveDeque) null;
    }

    final void setFieldValidator(int param0, FieldValidator param1) {
        try {
          this.field_fb = param1;
          if (param0 != -27997) {
            this.notifyTextChanged(-38);
          }
        } catch (RuntimeException runtimeException) {
          throw LocalizedClientText.wrapException((Throwable) ((Object) runtimeException), "rf.EA(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    public final FieldValidator getFieldValidator(int param0) {
        if (param0 > -101) {
          return (FieldValidator) null;
        }
        return this.field_fb;
    }

    ValidatedTextField(String param0, WidgetEventListener param1, int param2) {
        super(param0, param1, param2);
    }

    final static void drawFramedNotice(int param0) {
        int var1 = 0;
        int var2 = 0;
        if (param0 == 62) {
          var1 = SocketArchiveNetworkClient.getNoticeContentHeight(param0 - 62);
          var2 = ShortValueRequest.getInterfaceContentHeight(18);
          ArchiveAndInterfaceSupport.field_f.drawNineSlice(var2 + (AchievementAndSoundSupport.field_d << 1), FrameTimer.field_e - AchievementAndSoundSupport.field_d, -1, -AccountNameAvailabilityValidator.field_m + LevelEntity.field_R, var1 + (AccountNameAvailabilityValidator.field_m << 1));
          GrowableIntArray.drawNoticeOptions((byte) 118);
          return;
        }
    }

    static {
        field_ib = 0;
        field_db = new IntrusiveDeque();
        field_hb = new int[]{0, 0, 1, 0, 0, 1, 2, 3, 4};
        field_eb = new int[][]{new int[]{384, 413, 244, 56}, new int[]{384, 413, 247, 62}, new int[]{411, 413, 184, 55}};
        field_jb = new int[]{2048, 8388608, 8};
    }
}
