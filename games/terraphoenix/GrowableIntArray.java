/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class GrowableIntArray {
    private boolean field_c;
    private int field_f;
    static Archive field_a;
    static int[] field_e;
    static IndexedSprite[] field_i;
    private int field_d;
    static String[] field_k;
    static String field_g;
    static String field_b;
    static String field_h;
    static String field_j;
    private int[] field_l;

    public static void clearStaticReferences(byte param0) {
        field_a = null;
        if (param0 != -114) {
          return;
        }
        field_h = null;
        field_g = null;
        field_b = null;
        field_e = null;
        field_j = null;
        field_i = null;
        field_k = null;
    }

    final int size(int param0) {
        if (param0 != -16952) {
          return 119;
        }
        return this.field_d + 1;
    }

    private final void set(int param0, int param1, int param2) {
        if (param1 > this.field_d) {
          this.field_d = param1;
        }
        if (param2 != 16) {
          this.removeAt(48, 84);
        }
        if (this.field_l.length <= param1) {
          this.grow(param1, (byte) -126);
        }
        this.field_l[param1] = param0;
    }

    private final void grow(int param0, byte param1) {
        int[] var5 = new int[this.computeCapacity(-1, param0)];
        int[] var3 = var5;
        ArrayBlockSupport.copyIntRange(this.field_l, 0, var5, 0, this.field_l.length);
        this.field_l = var5;
        int var4 = 63 / ((param1 + 72) / 53);
    }

    final void removeAt(int param0, int param1) {
        if (param1 <= 119) {
          field_i = (IndexedSprite[]) null;
        }
        if (param0 >= 0 &&
          this.field_d >= param0) {
          if (this.field_d != param0) {
            ArrayBlockSupport.copyIntRange(this.field_l, param0 + 1, this.field_l, param0, this.field_d - param0);
          }
          this.field_d = this.field_d - 1;
          return;
        }
        throw new ArrayIndexOutOfBoundsException(param0);
    }

    final void append(int param0, int param1) {
        this.set(param1, 1 + this.field_d, 16);
        if (param0 != 0) {
          field_e = (int[]) null;
        }
    }

    final int get(byte param0, int param1) {
        if (param1 > this.field_d) {
          throw new ArrayIndexOutOfBoundsException(param1);
        }
        if (param0 != -68) {
          GrowableIntArray.clearStaticReferences((byte) 71);
        }
        return this.field_l[param1];
    }

    final static void openQuitPage(java.applet.Applet param0, int param1) {
        try {
          java.net.URL var2 = null;
          Sprite var3 = null;
          RuntimeException stackIn_8_0 = null;
          StringBuilder stackIn_8_1 = null;
          String stackIn_9_2 = null;
          Throwable decompiledCaughtException = null;
          Exception var2_ref = null;
          RuntimeException var2_ref2 = null;
          try {
            try {
              if (param1 != 100) {
                var3 = (Sprite) null;
                GrowableIntArray.writeUnitSilhouetteDepthMask(-76, (Sprite) null, -49, -91, 0);
              }
              var2 = new java.net.URL(param0.getCodeBase(), "quit.ws");
              param0.getAppletContext().showDocument(ArchiveLoadRequirement.applyAppletSessionSettingsToUrl((byte) 112, var2, param0), "_top");
            } catch (java.lang.Exception decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var2_ref = (Exception) (Object) decompiledCaughtException;
              var2_ref.printStackTrace();
            }
            return;
          } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            var2_ref2 = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_8_0 = var2_ref2;
            stackIn_8_1 = new StringBuilder().append("fc.I(");
            if (param0 == null) {
              stackIn_9_2 = "null";
            } else {
              stackIn_9_2 = "{...}";
            }
            throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param1).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final static void writeUnitSilhouetteDepthMask(int param0, Sprite param1, int param2, int param3, int param4) {
        int var16 = 0;
        int incrementValue$2 = 0;
        int incrementValue$3 = 0;
        int incrementValue$4 = 0;
        int incrementValue$5 = 0;
        int incrementValue$6 = 0;
        int incrementValue$7 = 0;
        int incrementValue$8 = 0;
        int incrementValue$9 = 0;
        int incrementValue$10 = 0;
        int incrementValue$11 = 0;
        int incrementValue$12 = 0;
        int incrementValue$13 = 0;
        int incrementValue$0 = 0;
        int incrementValue$1 = 0;
        RuntimeException stackIn_50_0 = null;
        StringBuilder stackIn_50_1 = null;
        String stackIn_51_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var5_int = 0;
        RuntimeException var5 = null;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        int var14 = 0;
        int var15 = 0;
        int var17 = 0;
        int var18 = 0;
        int var13Lifetime1;
        int var13Lifetime2;
        int var13Lifetime3;
        int var14Lifetime1;
        int var17Lifetime1;
        int var14Lifetime2;
        int var14Lifetime3;
        int var14Lifetime4;
        var18 = Terraphoenix.field_V;
        try {
          param0 = param0 + param3;
          param3 = param3 - (-15 + param1.field_u);
          param2 = param2 + param1.field_p;
          param3 = param3 + param1.field_v;
          var5_int = param3 * SoftwareRasterizer.field_k + param2;
          var6 = param4;
          var7 = param2;
          var8 = param3;
          var9 = param1.field_t;
          var10 = param1.field_r;
          var11 = -var10 + SoftwareRasterizer.field_k;
          var12 = 0;
          if (param3 < SoftwareRasterizer.field_d) {
            var13 = -param3 + SoftwareRasterizer.field_d;
            var9 = var9 - var13;
            param3 = SoftwareRasterizer.field_d;
            var5_int = var5_int + var13 * SoftwareRasterizer.field_k;
            var6 = var6 + var13 * var10;
            var8 = var8 + var13;
          }
          if (SoftwareRasterizer.field_b > param2) {
            var13Lifetime1 = -param2 + SoftwareRasterizer.field_b;
            var12 = var12 + var13Lifetime1;
            var7 = var7 + var13Lifetime1;
            var11 = var11 + var13Lifetime1;
            var10 = var10 - var13Lifetime1;
            var6 = var6 + var13Lifetime1;
            param2 = SoftwareRasterizer.field_b;
            var5_int = var5_int + var13Lifetime1;
          }
          if (param3 + var9 > SoftwareRasterizer.field_c) {
            var9 = var9 - (param3 + var9 - SoftwareRasterizer.field_c);
          }
          if (SoftwareRasterizer.field_f < param2 + var10) {
            var13Lifetime2 = var10 + (param2 - SoftwareRasterizer.field_f);
            var10 = var10 - var13Lifetime2;
            var12 = var12 + var13Lifetime2;
            var11 = var11 + var13Lifetime2;
          }
          if (var10 > 0 &&
            var9 > 0) {
            var13Lifetime3 = var7;
            var15 = -(var10 >> 2);
            var10 = -(var10 & 3);
            for (var16 = -var9; var16 < 0; var16++) {
              for (var17 = var15; var17 < 0; var17++) {
                incrementValue$2 = var6;
                var6++;
                var14 = param1.pixels[incrementValue$2];
                if (var14 != 0 &&
                  AccountIdentifier.field_a[var7][var8] <= param0) {
                  incrementValue$3 = var7;
                  var7++;
                  AccountIdentifier.field_a[incrementValue$3][var8] = param0;
                  incrementValue$4 = var5_int;
                  var5_int++;
                  SoftwareRasterizer.field_i[incrementValue$4] = 0;
                } else {
                  var5_int++;
                  var7++;
                }
                incrementValue$5 = var6;
                var6++;
                var14Lifetime2 = param1.pixels[incrementValue$5];
                if (var14Lifetime2 != 0 &&
                  AccountIdentifier.field_a[var7][var8] <= param0) {
                  incrementValue$6 = var7;
                  var7++;
                  AccountIdentifier.field_a[incrementValue$6][var8] = param0;
                  incrementValue$7 = var5_int;
                  var5_int++;
                  SoftwareRasterizer.field_i[incrementValue$7] = 0;
                } else {
                  var5_int++;
                  var7++;
                }
                incrementValue$8 = var6;
                var6++;
                var14Lifetime3 = param1.pixels[incrementValue$8];
                if (var14Lifetime3 != 0 &&
                  param0 >= AccountIdentifier.field_a[var7][var8]) {
                  incrementValue$9 = var7;
                  var7++;
                  AccountIdentifier.field_a[incrementValue$9][var8] = param0;
                  incrementValue$10 = var5_int;
                  var5_int++;
                  SoftwareRasterizer.field_i[incrementValue$10] = 0;
                } else {
                  var7++;
                  var5_int++;
                }
                incrementValue$11 = var6;
                var6++;
                var14Lifetime4 = param1.pixels[incrementValue$11];
                if (0 != var14Lifetime4 &&
                  param0 >= AccountIdentifier.field_a[var7][var8]) {
                  incrementValue$12 = var7;
                  var7++;
                  AccountIdentifier.field_a[incrementValue$12][var8] = param0;
                  incrementValue$13 = var5_int;
                  var5_int++;
                  SoftwareRasterizer.field_i[incrementValue$13] = 0;
                } else {
                  var5_int++;
                  var7++;
                }
              }
              for (var17Lifetime1 = var10; 0 > var17Lifetime1; var17Lifetime1++) {
                incrementValue$0 = var6;
                var6++;
                var14Lifetime1 = param1.pixels[incrementValue$0];
                if (var14Lifetime1 != 0) {
                  incrementValue$1 = var5_int;
                  var5_int++;
                  SoftwareRasterizer.field_i[incrementValue$1] = 0;
                } else {
                  var5_int++;
                }
              }
              var8++;
              var7 = var13Lifetime3;
              var5_int = var5_int + var11;
              if (var8 >= param3 + (param1.field_t - 15)) {
                param0++;
              }
              var6 = var6 + var12;
            }
            return;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_50_0 = var5;
          stackIn_50_1 = new StringBuilder().append("fc.C(").append(param0).append(',');
          if (param1 == null) {
            stackIn_51_2 = "null";
          } else {
            stackIn_51_2 = "{...}";
          }
          throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_50_0), ((StringBuilder) (Object) stackIn_50_1).append(stackIn_51_2).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(')').toString());
        }
    }

    final static void snapshotPointerInput(int param0) {
        Throwable decompiledCaughtException = null;
        Object var1 = null;
        var1 = ClientSharedState.mouseHandler;
        synchronized (var1) {
          EquipmentInstance.field_f = ArmourAssetsAndSpriteOutlines.field_p;
          BeveledTextFieldStyle.field_t = BeveledTextFieldStyle.field_t + 1;
          DisplayMode.field_j = CredentialBufferState.mouseX;
          if (param0 != 43) {
            field_h = (String) null;
          }
          MouseWheelInput.field_b = ResearchScreen.mouseY;
          ClientScreenState.field_l = LoginDialogAndParagraphLayout.field_c;
          LoginDialogAndParagraphLayout.field_c = false;
          DiskArchiveRequest.field_I = MusicPatchNode.field_z;
          AccountFormLabels.field_c = IsaacCipher.field_l;
          StartupMeshRenderer.field_c = MusicPatch.field_i;
          MusicPatchNode.field_z = 0;
        }
    }

    final static int getStartupLoadingPercent(int param0) {
        if (LoginPanel.field_H < 2) {
          return 0;
        }
        if (~PasswordValidator.field_o != param0) {
          if (GameTextArchiveLoader.field_a != null) {
            if (!GameTextArchiveLoader.field_a.ensureIndexLoaded(0)) {
              return 14;
            }
            if (!GameTextArchiveLoader.field_a.hasGroupName(param0 + 0, "")) {
              return 29;
            }
            if (!GameTextArchiveLoader.field_a.tryLoadGroupByName(-3, "")) {
              return 29;
            }
          }
          if (!AccountEmailAndRegistration.field_d.ensureIndexLoaded(~param0)) {
            return 43;
          }
          if (!AccountEmailAndRegistration.field_d.tryLoadGroupByName(-3, "commonui")) {
            return 57;
          }
          if (!PasswordValidator.field_q.ensureIndexLoaded(0)) {
            return 71;
          }
          if (!PasswordValidator.field_q.tryLoadGroupByName(param0 - 2, "commonui")) {
            return 80;
          }
          if (!ResearchScreen.field_g.ensureIndexLoaded(0)) {
            return 82;
          }
          if (!ResearchScreen.field_g.tryLoadAllGroups((byte) -128)) {
            return 86;
          }
        } else {
          if (!AccountEmailAndRegistration.field_d.ensureIndexLoaded(0)) {
            return 20;
          }
          if (!AccountEmailAndRegistration.field_d.tryLoadGroupByName(param0 ^ 2, "commonui")) {
            return 40;
          }
          if (!PasswordValidator.field_q.ensureIndexLoaded(0)) {
            return 50;
          }
          if (!PasswordValidator.field_q.tryLoadGroupByName(param0 ^ 2, "commonui")) {
            return 60;
          }
          if (!ResearchScreen.field_g.ensureIndexLoaded(0)) {
            return 70;
          }
          if (!ResearchScreen.field_g.tryLoadAllGroups((byte) -128)) {
            return 80;
          }
        }
        return 100;
    }

    private final int computeCapacity(int param0, int param1) {
        int var3;
        int var4;
        var4 = Terraphoenix.field_V;
        if (param0 != -1) {
          return -109;
        }
        var3 = this.field_l.length;
        while (var3 <= param1) {
          if (!this.field_c) {
            var3 = var3 + this.field_f;
            continue;
          }
          if (0 == var3) {
            var3 = 1;
            continue;
          }
          var3 = var3 * this.field_f;
        }
        return var3;
    }

    final static StartupMesh decodeLogoMesh(int param0, BitPacketBuffer param1) {
        int var7 = 0;
        StartupMesh stackIn_24_0 = null;
        RuntimeException stackIn_27_0 = null;
        StringBuilder stackIn_27_1 = null;
        String stackIn_28_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        StartupMesh var5 = null;
        int var6 = 0;
        int var8 = 0;
        var8 = Terraphoenix.field_V;
        try {
          var2_int = param1.readBits(false, 8);
          if (var2_int > 0) {
            throw new IllegalStateException("" + var2_int);
          }
          if (param0 != 11043) {
            field_g = (String) null;
          }
          var3 = DiskArchiveRequest.readBooleanBit(param1, (byte) 98) ? 1 : 0;
          var4 = DiskArchiveRequest.readBooleanBit(param1, (byte) 98) ? 1 : 0;
          var5 = new StartupMesh();
          var5.field_m = (short)param1.readBits(false, 16);
          var5.field_D = ChatMessage.readPackedShortArray(-25076, var5.field_D, 16, param1);
          var5.field_B = ChatMessage.readPackedShortArray(param0 ^ -19153, var5.field_B, 16, param1);
          var5.field_L = ChatMessage.readPackedShortArray(-25076, var5.field_L, 16, param1);
          var5.field_l = (short)param1.readBits(false, 16);
          var5.field_E = ChatMessage.readPackedShortArray(-25076, var5.field_E, 16, param1);
          var5.field_n = ChatMessage.readPackedShortArray(-25076, var5.field_n, 16, param1);
          var5.field_p = ChatMessage.readPackedShortArray(-25076, var5.field_p, 16, param1);
          if (var3 != 0) {
            var5.field_o = (short)param1.readBits(false, 16);
            var5.field_j = ChatMessage.readPackedShortArray(param0 ^ -19153, var5.field_j, 16, param1);
            var5.field_P = ChatMessage.readPackedShortArray(-25076, var5.field_P, 16, param1);
            var5.field_u = ChatMessage.readPackedShortArray(-25076, var5.field_u, 16, param1);
            var5.field_C = ChatMessage.readPackedShortArray(param0 ^ -19153, var5.field_C, 16, param1);
            var5.field_k = ChatMessage.readPackedShortArray(param0 ^ -19153, var5.field_k, 16, param1);
            var5.field_g = ChatMessage.readPackedShortArray(-25076, var5.field_g, 16, param1);
          }
          if (var4 != 0) {
            param1.readBits(false, 16);
            var5.field_F = ChatMessage.readPackedShortArray(-25076, var5.field_F, 16, param1);
            var5.field_s = ChatMessage.readPackedShortArray(-25076, var5.field_s, 16, param1);
            var5.field_A = ChatMessage.readPackedShortArray(-25076, var5.field_A, 16, param1);
            var5.field_y = ChatMessage.readPackedShortArray(param0 - 36119, var5.field_y, 16, param1);
            var5.field_J = ChatMessage.readPackedShortArray(-25076, var5.field_J, 16, param1);
          }
          if (DiskArchiveRequest.readBooleanBit(param1, (byte) 98)) {
            var5.field_x = ChatMessage.readPackedShortArray(param0 ^ -19153, var5.field_x, 16, param1);
          }
          if (DiskArchiveRequest.readBooleanBit(param1, (byte) 98)) {
            var5.field_f = AccountConnectionState.readPackedByteArray(16, 125, param1, var5.field_f);
            var6 = 0;
            for (var7 = 0; var7 < var5.field_f.length; var7++) {
              if ((255 & var5.field_f[var7]) > var6) {
                var6 = var5.field_f[var7] & 255;
              }
            }
            if (0 == var6) {
              var5.field_f = null;
            } else {
              var5.field_I = (byte)(1 + var6);
            }
          }
          stackIn_24_0 = var5;
          return stackIn_24_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_27_0 = var2;
          stackIn_27_1 = new StringBuilder().append("fc.F(").append(param0).append(',');
          if (param1 == null) {
            stackIn_28_2 = "null";
          } else {
            stackIn_28_2 = "{...}";
          }
          throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_27_0), ((StringBuilder) (Object) stackIn_27_1).append(stackIn_28_2).append(')').toString());
        }
    }

    private GrowableIntArray() throws Throwable {
        throw new Error();
    }

    static {
        field_b = "To Customer Support";
        field_k = new String[]{null, "To store your progress, you must log in or create a free account.#Alternatively, click <%0> to discard it and continue.", "To store your score, you must log in or create a free account.#Alternatively, click <%0> to discard it and continue.", "To store your score and progress, you must log in or create a free account.#Alternatively, click <%0> to discard them and continue.", "To store your achievements, you must log in or create a free account.#Alternatively, click <%0> to discard them and continue.", "To store your achievements and progress, you must log in or create a free account.#Alternatively, click <%0> to discard them and continue.", "To store your achievements and score, you must log in or create a free account.#Alternatively, click <%0> to discard them and continue.", "To store your achievements, score and progress, you must log in or create a free account.#Alternatively, click <%0> to discard them and continue."};
        field_g = "Quit to main menu";
        field_e = new int[1024];
        field_j = "LAC-2";
        field_h = "UFO about to launch";
    }
}
