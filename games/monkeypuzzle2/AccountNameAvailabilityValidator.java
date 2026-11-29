/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AccountNameAvailabilityValidator extends TextFieldValidator {
    static int[] field_r;
    static String field_p;
    private String checkedName;
    private boolean nameAvailable;
    static VineDistanceConstraint[] field_n;
    static NineSliceFrame field_u;
    static String field_t;
    static volatile boolean field_o;

    final static void tickPuzzlePieces(int param0) {
        RasterBufferAndIntroSupport.field_a = UnderlinedLinkPainter.field_f;
        UnderlinedLinkPainter.field_f = false;
        ImageProducerRasterBuffer.updateMovingPuzzlePieces(true);
        DropTargetWidgetContainer.updateActivePuzzlePieces(-118);
        GrowableIntArray.refillProjectileQueue(106);
        if (param0 == 8500) {
          DisplayNameSelectionPanel.applyPieceGroupTransitions(param0 - 8377);
          return;
        }
        AccountNameAvailabilityValidator.handleIntegerRecordResponse(true);
        DisplayNameSelectionPanel.applyPieceGroupTransitions(param0 - 8377);
    }

    final FieldValidationState getValidationStatus(String param0, int param1) {
        AccountServiceResult var3 = null;
        RuntimeException var3_ref = null;
        CharSequence var4 = null;
        FieldValidationState stackIn_2_0 = null;
        FieldValidationState stackIn_10_0 = null;
        FieldValidationState stackIn_15_0 = null;
        RuntimeException stackIn_18_0 = null;
        StringBuilder stackIn_18_1 = null;
        String stackIn_19_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var4 = (CharSequence) ((Object) param0);
          if (!AccountNameAndNoticeHitTesting.isValidDisplayName(var4, false)) {
            stackIn_2_0 = IsaacRandom.field_h;
            return stackIn_2_0;
          }
          if (param1 != 3917) {
            AccountNameAvailabilityValidator.tickPuzzlePieces(-23);
          }
          if (!param0.equals(this.checkedName)) {
            var3 = UiWidget.pollAccountNameCheck(param0, -84);
            if (var3 != null &&
              null == var3.message) {
              this.checkedName = param0;
              this.nameAvailable = var3.success;
            } else {
              stackIn_10_0 = AccountIdCredentials.field_g;
              return stackIn_10_0;
            }
          }
          if (this.nameAvailable) {
            stackIn_15_0 = TextFieldValidator.field_i;
          } else {
            stackIn_15_0 = IsaacRandom.field_h;
          }
          return stackIn_15_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_18_0 = var3_ref;
          stackIn_18_1 = new StringBuilder().append("hh.B(");
          if (param0 == null) {
            stackIn_19_2 = "null";
          } else {
            stackIn_19_2 = "{...}";
          }
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) stackIn_18_0), ((StringBuilder) (Object) stackIn_18_1).append(stackIn_19_2).append(',').append(param1).append(')').toString());
        }
    }

    AccountNameAvailabilityValidator(EditableTextField param0) {
        super(param0);
        this.nameAvailable = false;
    }

    final static int measureSelectedFontTextWidth(byte param0, String param1, boolean param2) {
        int var3_int = 0;
        RuntimeException var3 = null;
        int stackIn_2_0 = 0;
        int stackIn_4_0 = 0;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var3_int = -38 / ((param0 + 45) / 58);
          if (!param2) {
            stackIn_4_0 = ClientNoticeTextResources.field_a.stringWidth(param1);
            return stackIn_4_0;
          }
          stackIn_2_0 = ImageProducerRasterBuffer.field_o.stringWidth(param1);
          return stackIn_2_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_7_0 = var3;
          stackIn_7_1 = new StringBuilder().append("hh.E(").append(param0).append(',');
          if (param1 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',').append(param2).append(')').toString());
        }
    }

    public static void clearValidatorStatics(int param0) {
        field_u = null;
        field_n = null;
        field_p = null;
        field_t = null;
        field_r = null;
        if (param0 != -17202) {
          AccountNameAvailabilityValidator.handleIntegerRecordResponse(true);
        }
    }

    final void invalidateCheckedName(byte param0) {
        this.checkedName = null;
        if (param0 > -51) {
          field_p = (String) null;
        }
    }

    final String getValidationMessage(int param0, String param1) {
        String var3 = null;
        RuntimeException var3_ref = null;
        AccountServiceResult var4 = null;
        String var5 = null;
        CharSequence var6 = null;
        String stackIn_3_0 = null;
        Object stackIn_9_0 = null;
        String stackIn_15_0 = null;
        String stackIn_17_0 = null;
        RuntimeException stackIn_20_0 = null;
        StringBuilder stackIn_20_1 = null;
        String stackIn_21_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var6 = (CharSequence) ((Object) param1);
          var3 = QuickChatPhraseDefinition.getDisplayNameFormatError((byte) 122, var6);
          if (var3 != null) {
            stackIn_3_0 = var3;
            return stackIn_3_0;
          }
          if (!param1.equals(this.checkedName)) {
            var4 = UiWidget.pollAccountNameCheck(param1, -75);
            if (var4 == null) {
              return null;
            }
            if (var4.message != null) {
              stackIn_9_0 = null;
              return (String) (stackIn_9_0);
            }
            this.nameAvailable = var4.success;
            this.checkedName = param1;
          }
          if (param0 != 1) {
            var5 = (String) null;
            AccountNameAvailabilityValidator.measureSelectedFontTextWidthWithIntGuard(87, (String) null, false);
          }
          if (this.nameAvailable) {
            stackIn_17_0 = RasterBufferAndIntroSupport.field_c;
            return stackIn_17_0;
          }
          stackIn_15_0 = ShortValueWriteRequest.field_l;
          return stackIn_15_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_20_0 = var3_ref;
          stackIn_20_1 = new StringBuilder().append("hh.A(").append(param0).append(',');
          if (param1 == null) {
            stackIn_21_2 = "null";
          } else {
            stackIn_21_2 = "{...}";
          }
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) stackIn_20_0), ((StringBuilder) (Object) stackIn_20_1).append(stackIn_21_2).append(')').toString());
        }
    }

    final static void handleIntegerRecordResponse(boolean param0) {
        int var7 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        int var2 = 0;
        int[] var3 = null;
        int[] var4 = null;
        GamePacketBuffer var5 = null;
        int var6 = 0;
        int var8 = 0;
        int[] var10 = null;
        int[] var11 = null;
        PendingGameProgressWrite var12 = null;
        GamePacketBuffer var13 = null;
        ProgressMarkerRequest var14 = null;
        int[] var15 = null;
        Object var16 = null;
        ProgressMarkerRequest var16_ref = null;
        int[] var17 = null;
        var16 = null;
        var8 = MonkeyPuzzle2.field_F ? 1 : 0;
        try {
          var13 = MonkeyPuzzle2.field_D;
          var2 = var13.readUnsignedByte((byte) 114);
          if (!param0) {
            return;
          }
          if (0 == var2) {
            var11 = AccountServiceResult.newEightIntArray((byte) 108);
            var17 = var11;
            var15 = var17;
            var3 = var15;
            var10 = var11;
            var4 = var10;
            var5 = var13;
            var6 = ((PacketBuffer) ((Object) var5)).readUnsignedByte((byte) 114);
            for (var7 = 0; var6 > var7; var7++) {
              var10[var7] = ((PacketBuffer) ((Object) var5)).readInt(-127);
            }
            var16_ref = (ProgressMarkerRequest) (AccountServiceResult.field_a.beginBackward((byte) -117));
            if (var16_ref == null) {
              PacketBuffer.closeGameSocket(-1);
              return;
            }
            var16_ref.field_e = var17[0];
            var16_ref.field_h = var3;
            var16_ref.field_j = true;
            var16_ref.unlink(-19822);
            return;
          }
          if (var2 == 1) {
            var12 = (PendingGameProgressWrite) (NetworkArchiveRequest.field_s.beginBackward((byte) -117));
            if (var12 == null) {
              PacketBuffer.closeGameSocket(-1);
              return;
            }
            var12.unlink(-19822);
            return;
          }
          if (var2 != 2) {
            GameMenuPage.reportClientError("A1: " + IndexedSpriteState.formatIncomingPacketDiagnostic((byte) -31), (byte) 101, (Throwable) null);
            PacketBuffer.closeGameSocket(-1);
            return;
          }
          var14 = (ProgressMarkerRequest) (AccountServiceResult.field_a.beginBackward((byte) -117));
          if (var14 == null) {
            PacketBuffer.closeGameSocket(-1);
            return;
          }
          var14.field_h = AccountServiceResult.newEightIntArray((byte) 120);
          var14.field_e = var14.field_h[0];
          var14.field_j = true;
          var14.unlink(-19822);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) var1), "hh.F(" + param0 + ')');
        }
    }

    static {
        field_p = "Error connecting to server. Please try using a different server.";
        field_r = new int[20];
        field_t = "Achievements";
        field_o = true;
        field_n = new VineDistanceConstraint[32];
    }

    /* Full JVM integer arguments; original narrow signature preserved. */
    final static int measureSelectedFontTextWidthWithIntGuard(int param0, String param1, boolean param2) {
        int var3_int = 0;
        RuntimeException var3 = null;
        int stackIn_2_0 = 0;
        int stackIn_4_0 = 0;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var3_int = -38 / ((param0 + 45) / 58);
          if (!param2) {
            stackIn_4_0 = ClientNoticeTextResources.field_a.stringWidth(param1);
            return stackIn_4_0;
          }
          stackIn_2_0 = ImageProducerRasterBuffer.field_o.stringWidth(param1);
          return stackIn_2_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_7_0 = var3;
          stackIn_7_1 = new StringBuilder().append("hh.E(").append(param0).append(',');
          if (param1 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',').append(param2).append(')').toString());
        }
    }
}
