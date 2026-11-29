/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AccountNameAvailabilityValidator extends TextFieldValidator {
    static Sprite[] field_j;
    static String field_l;
    static ResourceArchive field_p;
    static int field_k;
    private String checkedName;
    static int field_m;
    private boolean nameAvailable;

    public static void resetStaticState(int param0) {
        field_l = null;
        field_p = null;
        field_j = null;
        if (param0 == 0) {
          return;
        }
        field_m = 113;
    }

    AccountNameAvailabilityValidator(EditableTextField param0) {
        super(param0);
        this.nameAvailable = false;
    }

    final WeaponInstructionsAndLoginMethod getValidationStatus(String param0, int param1) {
        AccountServiceResult var3 = null;
        RuntimeException var3_ref = null;
        CharSequence var4 = null;
        WeaponInstructionsAndLoginMethod stackIn_2_0 = null;
        WeaponInstructionsAndLoginMethod stackIn_11_0 = null;
        WeaponInstructionsAndLoginMethod stackIn_16_0 = null;
        RuntimeException stackIn_19_0 = null;
        StringBuilder stackIn_19_1 = null;
        String stackIn_20_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var4 = (CharSequence) ((Object) param0);
          if (!RegistrationAgreementPane.isValidDisplayName(200, var4)) {
            stackIn_2_0 = BufferedSocket.field_n;
            return stackIn_2_0;
          }
          if (param1 != -26188) {
            this.checkedName = (String) null;
          }
          if (!param0.equals(this.checkedName)) {
            var3 = DiskArchiveRequest.pollAccountNameCheck(param1 + 26118, param0);
            if (var3 != null &&
              null == var3.message) {
              this.nameAvailable = var3.success;
              this.checkedName = param0;
            } else {
              stackIn_11_0 = MeshProjectionAndWidgetDefaults.field_a;
              return stackIn_11_0;
            }
          }
          if (this.nameAvailable) {
            stackIn_16_0 = PlayfieldEntity.field_x;
          } else {
            stackIn_16_0 = BufferedSocket.field_n;
          }
          return stackIn_16_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_19_0 = var3_ref;
          stackIn_19_1 = new StringBuilder().append("nd.B(");
          if (param0 == null) {
            stackIn_20_2 = "null";
          } else {
            stackIn_20_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_19_0), ((StringBuilder) (Object) stackIn_19_1).append(stackIn_20_2).append(',').append(param1).append(')').toString());
        }
    }

    final static void cropSoundSampleSegment(int param0, int param1, int param2, int param3) {
        PcmSample var10 = PulseLaserAndInputState.field_c[param3];
        PcmSample var11 = var10;
        int var5 = var11.field_j * param0 / 1000;
        int var6 = var11.field_j * param2 / 1000;
        if (!(var11.field_i.length >= var5 + var6)) {
          var6 = var11.field_i.length - var5;
        }
        byte[] var15 = new byte[var6];
        ArrayBlockSupport.copyByteRange(var11.field_i, var5, var15, 0, var6);
        int var8 = -var5 + var11.field_h;
        if (var8 < 0) {
          var8 = 0;
        }
        if (var8 > var6) {
          var8 = var6;
        }
        int var9 = var11.field_g - var5;
        if (var9 < 0) {
          var9 = 0;
        }
        if (var9 > var6) {
          var9 = var6;
        }
        if (param1 == -3763) {
          PulseLaserAndInputState.field_c[param3] = new PcmSample(var11.field_j, var15, var8, var9, var10.field_k);
          return;
        }
        AccountNameAvailabilityValidator.reverseLowBits(false, -9, -79);
        PulseLaserAndInputState.field_c[param3] = new PcmSample(var11.field_j, var15, var8, var9, var10.field_k);
    }

    final void invalidateCheckedName(int param0) {
        if (param0 != -18507) {
          field_p = (ResourceArchive) null;
          this.checkedName = null;
          return;
        }
        this.checkedName = null;
    }

    final String getValidationMessage(String param0, boolean param1) {
        String var3 = null;
        RuntimeException var3_ref = null;
        AccountServiceResult var4 = null;
        String var5 = null;
        CharSequence var6 = null;
        String stackIn_5_0 = null;
        String stackIn_15_0 = null;
        String stackIn_17_0 = null;
        RuntimeException stackIn_20_0 = null;
        StringBuilder stackIn_20_1 = null;
        String stackIn_21_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1) {
            var5 = (String) null;
            this.getValidationMessage((String) null, false);
          }
          var6 = (CharSequence) ((Object) param0);
          var3 = RegistrationAndArchiveErrorText.getDisplayNameValidationError((byte) -5, var6);
          if (var3 != null) {
            stackIn_5_0 = var3;
            return stackIn_5_0;
          }
          if (!param0.equals(this.checkedName)) {
            var4 = DiskArchiveRequest.pollAccountNameCheck(-58, param0);
            if (var4 == null) {
              return null;
            }
            if (null != var4.message) {
              return null;
            }
            this.checkedName = param0;
            this.nameAvailable = var4.success;
          }
          if (this.nameAvailable) {
            stackIn_17_0 = DelayedPacketAndLoginHelpers.field_a;
            return stackIn_17_0;
          }
          stackIn_15_0 = ConfirmedEmailAvailabilityValidator.field_s;
          return stackIn_15_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_20_0 = var3_ref;
          stackIn_20_1 = new StringBuilder().append("nd.A(");
          if (param0 == null) {
            stackIn_21_2 = "null";
          } else {
            stackIn_21_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_20_0), ((StringBuilder) (Object) stackIn_20_1).append(stackIn_21_2).append(',').append(param1).append(')').toString());
        }
    }

    final static boolean beginSessionRetryAndCheckStageEleven(boolean param0) {
        DefaultTextWidgetRenderer.field_p = param0 ? true : false;
        HyperlinkRendererAndOfferParameters.field_a = 15000L + ClientClockAndFramePresentation.correctedCurrentTimeMillis(109);
        return LoginScreenState.field_a == 11 ? true : false;
    }

    final static int reverseLowBits(boolean param0, int param1, int param2) {
        int var3_int = 0;
        RuntimeException var3 = null;
        int var4 = 0;
        int stackIn_7_0 = 0;
        RuntimeException decompiledCaughtException = null;
        var4 = StarCannon.field_A;
        try {
          if (!param0) {
            field_j = (Sprite[]) null;
          }
          var3_int = 0;
          while (0 < param2) {
            var3_int = var3_int << 1 | param1 & 1;
            param1 = param1 >>> 1;
            param2--;
          }
          stackIn_7_0 = var3_int;
          return stackIn_7_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) var3), "nd.Q(" + param0 + ',' + param1 + ',' + param2 + ')');
        }
    }

    final static void resendSavedDataRequests(int param0, byte param1) {
        IntrusiveNode var2 = null;
        int var3 = 0;
        ArchiveDataAndUnreadMessageState var4 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2_ref = null;
        var3 = StarCannon.field_A;
        try {
          if (param1 != -66) {
            field_p = (ResourceArchive) null;
          }
          var4 = (ArchiveDataAndUnreadMessageState) (FrameTimer.field_c.beginForward(param1 - 3839));
          while (var4 != null) {
            ViewportSizingController.writeServiceRequestPacket(param1 + 68, param0, var4);
            var4 = (ArchiveDataAndUnreadMessageState) (FrameTimer.field_c.nextForward(param1 ^ 16977));
          }
          var2 = RichTextWidget.field_H.beginForward(param1 - 3839);
          while (var2 != null) {
            AccountSessionAndAchievementIconState.writeSavedDataStatusQuery(param1 ^ -32459, param0);
            var2 = RichTextWidget.field_H.nextForward(-16913);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) var2_ref), "nd.N(" + param0 + ',' + param1 + ')');
        }
    }

    static {
        field_l = "By clicking Create, you agree to the <%0><hotspot=0>Terms of Use</hotspot><%1> and <%0><hotspot=1>Privacy Policy</hotspot><%1>.";
    }
}
