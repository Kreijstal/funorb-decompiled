/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class ByteStorage {
    static int field_g;
    static int field_c;
    static int field_b;
    static int[] field_h;
    static String field_f;
    static String field_e;
    static IntrusiveDeque field_a;
    static String field_d;

    final static void drawStartupLogoFrame(int param0, int param1, int param2) {
        int var3;
        int var4;
        int var5;
        int var6;
        int var7;
        int var8;
        java.awt.Component var9;
        int var6Lifetime1;
        int var7Lifetime1;
        var8 = fleas.field_A ? 1 : 0;
        if (BeveledMenuButton.field_z < 0) {
          return;
        }
        var3 = param0 - 135;
        var4 = -35 + param1;
        var5 = 256;
        if (BeveledMenuButton.field_z < 75) {
          var5 = (BeveledMenuButton.field_z << 8) / 75;
        }
        if (200 < BeveledMenuButton.field_z) {
          var5 = (250 - BeveledMenuButton.field_z << 8) / 50;
        }
        TextFieldValidator.pushSpriteRasterTarget(FireworkBurst.field_b, 45);
        MeshRasterViewport.syncViewportToRasterClip();
        SoftwareRasterizer.clearRaster();
        KeyboardInputHandler.renderStartupLogoModel(-515966495);
        if (256 > var5) {
          SoftwareRasterizer.fillRectangleAlpha(0, 0, SoftwareRasterizer.field_d, SoftwareRasterizer.field_k, 0, -var5 + 256);
        }
        AwardListRequest.restoreSavedRasterState(-74);
        if (150 <= BeveledMenuButton.field_z) {
          MenuSelectionInput.field_e.drawWithOpacity(var3 + 15, 10 + var4, var5);
        } else {
          FireworkBurst.field_b.drawHalfSize(var3, var4);
        }
        var6 = BeveledMenuButton.field_z - 125;
        if (0 < var6 &&
          50 > var6) {
          if (20 <= var6) {
            if (var6 >= 30) {
              var7 = 256 * (-var6 + 50) / 20;
              AwtRasterBuffer.field_d.drawAdditive(var3, var4, var7);
            } else {
              AwtRasterBuffer.field_d.drawAdditive(var3, var4, 256);
            }
          } else {
            var7 = var6 * 256 / 20;
            AwtRasterBuffer.field_d.drawAdditive(var3, var4, var7);
          }
        }
        if (param2 != -27794) {
          var9 = (java.awt.Component) null;
          ByteStorage.initializeClientAudioOutputs(-21, (MidiPcmStream) null, 14, -111, -71, (PlatformTaskDispatcher) null, (java.awt.Component) null, false);
        }
        var6Lifetime1 = BeveledMenuButton.field_z - 140;
        if (var6Lifetime1 > 0) {
          var7Lifetime1 = 256;
          if (20 > var6Lifetime1) {
            var7Lifetime1 = var6Lifetime1 * 256 / 20;
          }
          FleaHorizontalMotionState.field_f.drawWithOpacity(15 + var3, 10 + var4, var7Lifetime1 * var5 >> 8);
        }
        return;
    }

    abstract void setBytes(int param0, byte[] param1);

    final static LoginMethodCookie readRememberedLoginMethod(boolean param0, java.applet.Applet param1) {
        String var2 = null;
        RuntimeException var2_ref = null;
        LoginMethodCookie[] var3 = null;
        int var4 = 0;
        LoginMethodCookie var5 = null;
        int var6 = 0;
        java.awt.Component var7 = null;
        LoginMethodCookie stackIn_6_0 = null;
        LoginMethodCookie stackIn_11_0 = null;
        LoginMethodCookie stackIn_14_0 = null;
        RuntimeException stackIn_17_0 = null;
        StringBuilder stackIn_17_1 = null;
        String stackIn_18_2 = null;
        RuntimeException decompiledCaughtException = null;
        var6 = fleas.field_A ? 1 : 0;
        try {
          var2 = ConfirmedEmailAvailabilityValidator.getCookieValue(-5174, "jagex-last-login-method", param1);
          if (!param0) {
            var7 = (java.awt.Component) null;
            ByteStorage.initializeClientAudioOutputs(98, (MidiPcmStream) null, -46, 17, -94, (PlatformTaskDispatcher) null, (java.awt.Component) null, true);
          }
          if (var2 == null) {
            stackIn_6_0 = SecondaryNodeQueue.field_a;
            return stackIn_6_0;
          }
          var3 = IntrusiveNodeHashTable.getLoginIdentifierTypes((byte) -116);
          var4 = 0;
          while (true) {
            if (var3.length <= var4) {
              stackIn_14_0 = SecondaryNodeQueue.field_a;
              return stackIn_14_0;
            }
            var5 = var3[var4];
            if (!var5.matchesLoginMethod((byte) -38, var2)) {
              var4++;
              continue;
            }
            break;
          }
          stackIn_11_0 = var5;
          return stackIn_11_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          stackIn_17_0 = var2_ref;
          stackIn_17_1 = new StringBuilder().append("hd.E(").append(param0).append(',');
          if (param1 == null) {
            stackIn_18_2 = "null";
          } else {
            stackIn_18_2 = "{...}";
          }
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) stackIn_17_0), ((StringBuilder) (Object) stackIn_17_1).append(stackIn_18_2).append(')').toString());
        }
    }

    final static boolean isPendingReflectionCheckReady(int param0) {
        ReflectionCheckRequest var1 = null;
        RuntimeException var1_ref = null;
        int var2 = 0;
        int var3 = 0;
        ReflectionCheckRequest var4 = null;
        RuntimeException decompiledCaughtException = null;
        int var2Lifetime1;
        var3 = fleas.field_A ? 1 : 0;
        try {
          var4 = (ReflectionCheckRequest) (ProxySocketConnector.field_m.beginForward((byte) 47));
          var1 = var4;
          if (var1 == null) {
            return false;
          }
          for (var2 = 0; var2 < var1.field_k; var2++) {
            if (var4.field_n[var2] != null &&
              var4.field_n[var2].status == 0) {
              return false;
            }
            if (var4.field_s[var2] != null &&
              var4.field_s[var2].status == 0) {
              return false;
            }
          }
          var2Lifetime1 = 73 / ((-19 - param0) / 56);
          return true;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1_ref = decompiledCaughtException;
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) var1_ref), "hd.H(" + param0 + ')');
        }
    }

    public static void clearStaticReferences(byte param0) {
        field_a = null;
        field_h = null;
        if (param0 != -75) {
          field_d = (String) null;
        }
        field_e = null;
        field_f = null;
        field_d = null;
    }

    abstract byte[] getBytes(int param0);

    final static void initializeClientAudioOutputs(int param0, MidiPcmStream param1, int param2, int param3, int param4, PlatformTaskDispatcher param5, java.awt.Component param6, boolean param7) {
        AudioOutput.configureAudio(param4, param7, 10);
        ModalDialog.field_J = AudioOutput.createOutput(param5, param6, 0, param2);
        if (param3 < 2) {
          return;
        }
        try {
          TrigonometricLookupTables.field_i = AudioOutput.createOutput(param5, param6, 1, param0);
          FleaPositionState.field_f = new PcmStreamMixer();
          SoundCache.field_c = param0 * 1000 / param4;
          TrigonometricLookupTables.field_i.setRootStream(FleaPositionState.field_f);
          DebouncedFieldValidator.field_h = param1;
          DebouncedFieldValidator.field_h.setMusicMasterVolume(17, CrossfadingMidiPcmStream.field_D);
          ModalDialog.field_J.setRootStream(DebouncedFieldValidator.field_h);
        } catch (RuntimeException runtimeException) {
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) runtimeException), "hd.G(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + param3 + ',' + param4 + ',' + (param5 != null ? "{...}" : "null") + ',' + (param6 != null ? "{...}" : "null") + ',' + param7 + ')');
        }
    }

    static {
        IntrusiveDequeCursor.setSlideshowTiming(50, -128);
        field_h = new int[2];
        field_e = "Music: ";
        field_f = "Passwords must be between 5 and 20 letters and numbers";
        field_a = new IntrusiveDeque();
        field_d = "<%0>Recessed Wall:<%1> Fleas pass through these normally, but the green switches turn them into normal walls, killing any fleas still on these squares when that happens.";
    }
}
