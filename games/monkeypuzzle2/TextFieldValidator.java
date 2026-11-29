/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class TextFieldValidator extends DebouncedFieldValidator implements TextFieldListener {
    static String field_h;
    private EditableTextField field_m;
    static String field_l;
    static KeyboardInputHandler field_k;
    static FieldValidationState field_i;
    static ResourceArchive field_j;

    public final void onTextSubmitted(int param0, EditableTextField param1) {
        try {
          if (param0 >= -19) {
            field_l = (String) null;
          }
        } catch (RuntimeException runtimeException) {
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) runtimeException), "wj.Q(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final FieldValidationState evaluateValidationStatus(int param0) {
        if (param0 == 1) {
          return this.getValidationStatus(this.field_m.field_s, param0 ^ 3916);
        }
        ResourceArchive var3 = (ResourceArchive) null;
        TextFieldValidator.loadRgbSpriteFramesById((byte) -23, -1, (ResourceArchive) null, 109);
        return this.getValidationStatus(this.field_m.field_s, param0 ^ 3916);
    }

    final String evaluateValidationMessage(byte param0) {
        int var2 = 33 / ((param0 - 32) / 45);
        return this.getValidationMessage(1, this.field_m.field_s);
    }

    final static Sprite[] loadRgbSpriteFramesById(byte param0, int param1, ResourceArchive param2, int param3) {
        RuntimeException var4 = null;
        ResourceArchive var5 = null;
        Sprite[] stackIn_6_0 = null;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (!VineParticle.decodeSpriteSheetFromArchive(param3, param1, param2, -3)) {
            return null;
          }
          if (param0 != 83) {
            var5 = (ResourceArchive) null;
            TextFieldValidator.loadRgbSpriteFramesById((byte) -96, -124, (ResourceArchive) null, -100);
          }
          stackIn_6_0 = PcmResampler.buildDecodedRgbSpriteFrames(true);
          return stackIn_6_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_9_0 = var4;
          stackIn_9_1 = new StringBuilder().append("wj.O(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param3).append(')').toString());
        }
    }

    abstract String getValidationMessage(int param0, String param1);

    final static void writeIntegerRecordUpdate(int param0, PendingIntegerRecordWrite param1, int param2) {
        GamePacketBuffer var5 = null;
        int var4 = 0;
        try {
          var5 = SectorCacheStore.field_c;
          var5.writeCipheredByte(true, param2);
          var5.position = var5.position + 1;
          var4 = var5.position;
          var5.writeByte(1, param0 - 74685);
          var5.writeByte(param1.field_e, param0 - 74685);
          var5.writeSignedSmart(param1.field_f, false);
          var5.writeInt(-803539344, param1.field_g);
          var5.writeInt(-803539344, param1.field_k);
          if (param0 != 25533) {
            TextFieldValidator.shouldDrawStartupFrame(80);
          }
          var5.writeInt(-803539344, param1.field_l);
          var5.writeInt(-803539344, param1.field_j);
          var5.appendCrc32((byte) -59, var4);
          var5.backpatchByteLength(-var4 + var5.position, (byte) -113);
        } catch (RuntimeException runtimeException) {
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) runtimeException), "wj.V(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ')');
        }
    }

    final static void showChooseDisplayNameForm(byte param0) {
        if (param0 == 35) {
          if (ShortValueWriteRequest.field_f != null) {
            ShortValueWriteRequest.field_f.closeDialog((byte) -75);
          }
          ArchiveShutdownAndResponseSupport.field_f = new DisplayNameSelectionPanel();
          StripedProgressWidget.field_C.replaceContent((byte) 36, ArchiveShutdownAndResponseSupport.field_f);
          return;
        }
        field_j = (ResourceArchive) null;
        if (ShortValueWriteRequest.field_f != null) {
          ShortValueWriteRequest.field_f.closeDialog((byte) -75);
        }
        ArchiveShutdownAndResponseSupport.field_f = new DisplayNameSelectionPanel();
        StripedProgressWidget.field_C.replaceContent((byte) 36, ArchiveShutdownAndResponseSupport.field_f);
    }

    public final void onTextChanged(int param0, EditableTextField param1) {
        EditableTextField var4 = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3 = null;
        try {
          if (param0 != 16926) {
            var4 = (EditableTextField) null;
            this.onTextSubmitted(35, (EditableTextField) null);
            this.recordInputChange((byte) -88);
          } else {
            this.recordInputChange((byte) -88);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_7_0 = var3;
          stackIn_7_1 = new StringBuilder().append("wj.EA(").append(param0).append(',');
          if (param1 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(')').toString());
        }
    }

    final static boolean shouldDrawStartupFrame(int param0) {
        int var1 = 96 / ((37 - param0) / 53);
        if (SliderPainter.field_a < 20) {
          return true;
        }
        if (!ValidationStatusWidget.isGameViewReady(false)) {
          return true;
        }
        if (AlphaWidgetContainer.field_G <= 0) {
          return false;
        }
        if (!PreviousPageTextSupport.isGameViewEnabled(12931)) {
          return true;
        }
        return false;
    }

    abstract FieldValidationState getValidationStatus(String param0, int param1);

    public final boolean hasMissingInput(boolean param0) {
        if (!param0) {
          field_k = (KeyboardInputHandler) null;
          if (this.field_m.field_s != null) {
            return 0 == this.field_m.field_s.length() ? true : false;
          }
          return true;
        }
        if (this.field_m.field_s == null) {
          return true;
        }
        if (0 != this.field_m.field_s.length()) {
          return false;
        }
        return true;
    }

    TextFieldValidator(EditableTextField param0) {
        try {
          this.field_m = param0;
        } catch (RuntimeException runtimeException) {
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) runtimeException), "wj.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    public static void clearValidatorSupportStatics(byte param0) {
        field_l = null;
        if (param0 == -95) {
          field_j = null;
          field_k = null;
          field_h = null;
          field_i = null;
          return;
        }
        TextFieldValidator.shouldDrawStartupFrame(57);
        field_j = null;
        field_k = null;
        field_h = null;
        field_i = null;
    }

    final static void addVectorInPlace(float[] param0, int param1, float[] param2) {
        try {
          if (param1 > -72) {
            field_l = (String) null;
          }
          param0[0] = param0[0] + param2[0];
          param0[1] = param0[1] + param2[1];
        } catch (RuntimeException runtimeException) {
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) runtimeException), "wj.U(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_h = "Well done!";
        field_l = "Player names can be up to 12 letters, numbers and underscores";
        field_k = new KeyboardInputHandler();
        field_i = new FieldValidationState();
    }
}
