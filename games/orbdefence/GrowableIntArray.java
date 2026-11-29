/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class GrowableIntArray {
    static GzipDecompressor field_e;
    private int field_b;
    static String field_a;
    private boolean field_f;
    private int field_d;
    private int[] field_c;

    final static String getStartupLoadingStatus(int param0) {
        if (!(RasterStateSnapshot.field_n >= 2)) {
          return GameMenuState.field_Z;
        }
        if (null != AccountNameAndContactState.field_a) {
          if (!AccountNameAndContactState.field_a.ensureIndexLoaded(-1)) {
            return CanvasRenderingSupport.field_b;
          }
          return AccountNameValidationResult.field_e;
        }
        if (!ChatMessage.field_g.ensureIndexLoaded(-1)) {
          return AlphaWidgetContainer.field_B;
        }
        if (!ChatMessage.field_g.tryLoadGroupByName((byte) 91, "commonui")) {
          return SingleChildWidgetContainer.field_z + " - " + ChatMessage.field_g.getGroupLoadPercentByName((byte) -41, "commonui") + "%";
        }
        if (!ClientResourceSupport.field_b.ensureIndexLoaded(-1)) {
          return ProxyAuthenticationRequiredException.field_a;
        }
        if (!ClientResourceSupport.field_b.tryLoadGroupByName((byte) -103, "commonui")) {
          return TextFieldValidator.field_e + " - " + ClientResourceSupport.field_b.getGroupLoadPercentByName((byte) -97, "commonui") + "%";
        }
        int var1 = 87 % ((param0 + 3) / 57);
        if (!DebouncedFieldValidator.field_b.ensureIndexLoaded(-1)) {
          return ArchiveNetworkClient.field_i;
        }
        if (!DebouncedFieldValidator.field_b.tryLoadAllGroups(7715)) {
          return MeshMaterial.field_c + " - " + DebouncedFieldValidator.field_b.getArchiveLoadPercent(20147) + "%";
        }
        return FrameClockAndArchiveSupport.field_f;
    }

    final int size(int param0) {
        if (param0 != 1) {
          field_e = (GzipDecompressor) null;
        }
        return this.field_b + 1;
    }

    private final void set(int param0, int param1, int param2) {
        if (param0 > this.field_b) {
          this.field_b = param0;
        }
        if (this.field_c.length <= param0) {
          this.grow(param0, true);
        }
        this.field_c[param0] = param1;
        if (param2 != -11784) {
          this.field_f = true;
        }
    }

    private final int computeCapacity(int param0, int param1) {
        int var3;
        int var4;
        var4 = OrbDefence.field_D ? 1 : 0;
        if (param1 != -1) {
          field_e = (GzipDecompressor) null;
        }
        var3 = this.field_c.length;
        while (var3 <= param0) {
          if (!this.field_f) {
            var3 = var3 + this.field_d;
            continue;
          }
          if (0 == var3) {
            var3 = 1;
            continue;
          }
          var3 = var3 * this.field_d;
        }
        return var3;
    }

    final int get(boolean param0, int param1) {
        if (!param0) {
          this.field_b = -70;
        }
        if (this.field_b < param1) {
          throw new ArrayIndexOutOfBoundsException(param1);
        }
        return this.field_c[param1];
    }

    final static String getDiscardResultsPromptSuffix(int param0, boolean param1, boolean param2, boolean param3) {
        int var4 = 0;
        if (param2) {
          var4 += 4;
        }
        if (param1) {
          var4 += 2;
        }
        if (param0 != -14189) {
          return (String) null;
        }
        if (param3) {
          var4++;
        }
        return AccountLookupText.field_d[var4];
    }

    final static void exitFullscreenAndDisposeFrame(PlatformTaskDispatcher param0, java.awt.Frame param1, int param2) {
        PlatformTask var3 = null;
        int var4 = 0;
        RuntimeException stackIn_12_0 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3_ref = null;
        CharSequence var5 = null;
        var4 = OrbDefence.field_D ? 1 : 0;
        try {
          while (true) {
            var3 = param0.requestFullscreenExit((byte) -120, param1);
            while (var3.status == 0) {
              LookupResponseEntry.sleepMillis(10L, 109);
            }
            if (var3.status != 1) {
              LookupResponseEntry.sleepMillis(100L, 101);
              continue;
            }
            break;
          }
          param1.setVisible(false);
          param1.dispose();
          if (param2 != -23144) {
            var5 = (CharSequence) null;
            GrowableIntArray.hasValidDisplayNameCharacters(false, -4, (CharSequence) null);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_12_0 = var3_ref;
          stackIn_12_1 = new StringBuilder().append("tj.F(");
          if (param0 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          stackIn_15_1 = ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',');
          if (param1 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) stackIn_12_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(',').append(param2).append(')').toString());
        }
    }

    private final void grow(int param0, boolean param1) {
        if (!param1) {
          field_a = (String) null;
        }
        int[] var4 = new int[this.computeCapacity(param0, -1)];
        int[] var3 = var4;
        ArrayBlockSupport.copyIntRange(this.field_c, 0, var4, 0, this.field_c.length);
        this.field_c = var4;
    }

    public static void clearStartupStatusReferences(byte param0) {
        field_e = null;
        field_a = null;
        if (param0 != -58) {
          GrowableIntArray.getStartupLoadingStatus(28);
        }
    }

    final static String decodeCp1252String(int param0, int param1, int param2, byte[] param3) {
        int var6 = 0;
        int incrementValue$1 = 0;
        char[] var4 = null;
        RuntimeException var4_ref = null;
        int var5 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        String stackIn_14_0 = null;
        RuntimeException stackIn_17_0 = null;
        StringBuilder stackIn_17_1 = null;
        String stackIn_18_2 = null;
        RuntimeException decompiledCaughtException = null;
        var9 = OrbDefence.field_D ? 1 : 0;
        try {
          var4 = new char[param0];
          var5 = 0;
          for (var6 = param2; var6 < param0; var6++) {
            var7 = 255 & param3[var6 + param1];
            if (var7 != 0) {
              if (128 <= var7 &&
                var7 < 160) {
                var8 = GameReadinessSupport.field_a[var7 - 128];
                if (var8 == 0) {
                  var8 = 63;
                }
                var7 = var8;
              }
              incrementValue$1 = var5;
              var5++;
              var4[incrementValue$1] = (char)var7;
            }
          }
          stackIn_14_0 = new String(var4, 0, var5);
          return stackIn_14_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4_ref = decompiledCaughtException;
          stackIn_17_0 = var4_ref;
          stackIn_17_1 = new StringBuilder().append("tj.E(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_18_2 = "null";
          } else {
            stackIn_18_2 = "{...}";
          }
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) stackIn_17_0), ((StringBuilder) (Object) stackIn_17_1).append(stackIn_18_2).append(')').toString());
        }
    }

    final static boolean hasValidDisplayNameCharacters(boolean param0, int param1, CharSequence param2) {
        int var3_int = 0;
        RuntimeException var3 = null;
        int var4 = 0;
        RuntimeException stackIn_15_0 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        RuntimeException decompiledCaughtException = null;
        var4 = OrbDefence.field_D ? 1 : 0;
        try {
          if (!DiskCacheWorker.isValidDisplayName(param0, param2, -125)) {
            return false;
          }
          for (var3_int = param1; var3_int < param2.length(); var3_int++) {
            if (!HighscoreSubmission.isAllowedDisplayNameCharacter(param2.charAt(var3_int), -22118)) {
              return false;
            }
          }
          return true;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_15_0 = var3;
          stackIn_15_1 = new StringBuilder().append("tj.A(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) stackIn_15_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(')').toString());
        }
    }

    final void append(int param0, int param1) {
        this.set(this.field_b + param0, param1, param0 ^ -11783);
    }

    final static RgbSprite buildFirstDecodedRgbSprite(int param0) {
        int var4_int = 0;
        int var5 = OrbDefence.field_D ? 1 : 0;
        int var1 = SpriteFrameWidths.field_b[0] * FullscreenAndDialogSupport.field_a[0];
        byte[] var2 = IndexedSpritePixelPlanes.field_a[0];
        int[] var3 = new int[var1];
        if (param0 < 95) {
          field_a = (String) null;
        }
        for (var4_int = 0; var4_int < var1; var4_int++) {
          var3[var4_int] = WhirlpoolHasher.field_g[EditableTextField.bitwiseAnd(255, (int) var2[var4_int])];
        }
        RgbSprite var4 = new RgbSprite(ModalDialog.field_B, MusicPatchNode.field_r, ClientFontResources.field_g[0], SpriteDecodeOffsetsAndPlatformState.field_a[0], SpriteFrameWidths.field_b[0], FullscreenAndDialogSupport.field_a[0], var3);
        ProxySocketConnector.clearIndexedSpriteDecodeBuffersWithIntGuard(-125);
        return var4;
    }

    private GrowableIntArray() throws Throwable {
        throw new Error();
    }

    final void removeAt(int param0, int param1) {
        if (param0 >= 0 &&
          this.field_b >= param0) {
          if (param1 != -3344) {
            GrowableIntArray.getStartupLoadingStatus(-117);
          }
          if (param0 != this.field_b) {
            ArrayBlockSupport.copyIntRange(this.field_c, 1 + param0, this.field_c, param0, this.field_b - param0);
          }
          this.field_b = this.field_b - 1;
          return;
        }
        throw new ArrayIndexOutOfBoundsException(param0);
    }

    static {
        field_a = null;
        field_e = new GzipDecompressor();
    }
}
