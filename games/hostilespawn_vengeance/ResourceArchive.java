/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ResourceArchive {
    static ResourceArchive field_a;
    private ArchiveIndex field_g;
    static int field_b;
    private int field_m;
    static int field_h;
    private boolean field_i;
    static String[] field_k;
    private Object[] field_d;
    static QuickChatParameterType field_f;
    static RgbSprite field_l;
    private ArchiveProvider field_c;
    private Object[][] field_j;
    static long field_e;

    private final synchronized boolean validateGroupId(byte param0, int param1) {
        if (param0 >= -16) {
          this.tryLoadFile(107, -109, (byte) 42);
        }
        if (!this.ensureIndexLoaded(-15879)) {
          return false;
        }
        if (param1 >= 0 &&
          this.field_g.field_p.length > param1 &&
          0 != this.field_g.field_p[param1]) {
          return true;
        }
        if (SectorCacheStore.field_f) {
          throw new IllegalArgumentException(Integer.toString(param1));
        }
        return false;
    }

    private final synchronized boolean validateFileId(int param0, byte param1, int param2) {
        if (param1 < 8) {
          field_h = 43;
        }
        if (!this.ensureIndexLoaded(-15879)) {
          return false;
        }
        if (param0 < 0 ||
          0 > param2 ||
          param0 >= this.field_g.field_p.length ||
          param2 >= this.field_g.field_p[param0]) {
          if (!SectorCacheStore.field_f) {
            return false;
          }
          throw new IllegalArgumentException(param0 + " " + param2);
        }
        return true;
    }

    final int getGroupLoadPercentByName(int param0, String param1) {
        int var3_int = 0;
        RuntimeException var3 = null;
        int var4 = 0;
        CharSequence var5 = null;
        int stackIn_2_0 = 0;
        int stackIn_4_0 = 0;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (!this.ensureIndexLoaded(-15879)) {
            stackIn_2_0 = 0;
            return stackIn_2_0;
          }
          var4 = 120 / ((param0 - 77) / 40);
          param1 = param1.toLowerCase();
          var5 = (CharSequence) ((Object) param1);
          var3_int = this.field_g.field_l.findIndex(true, MouseInput.hashCp1252Text(-114, var5));
          stackIn_4_0 = this.getGroupLoadPercent(-8102, var3_int);
          return stackIn_4_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_7_0 = var3;
          stackIn_7_1 = new StringBuilder().append("gb.C(").append(param0).append(',');
          if (param1 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(')').toString());
        }
    }

    final synchronized boolean ensureIndexLoaded(int param0) {
        if (param0 != -15879) {
          field_k = (String[]) (this.field_d[4]);
        }
        if (null == this.field_g) {
          this.field_g = this.field_c.loadIndex(3);
          if (null == this.field_g) {
            return false;
          }
          this.field_d = new Object[this.field_g.field_c];
          this.field_j = new Object[this.field_g.field_c][];
        }
        return true;
    }

    final int getFileCapacity(int param0, int param1) {
        if (!this.validateGroupId((byte) -40, param1)) {
          return 0;
        }
        if (param0 != 0) {
          return ((int[]) (((Object[]) (this.field_d[9]))[14]))[6];
        }
        return this.field_g.field_p[param1];
    }

    final synchronized byte[] getFlatFile(int param0, int param1) {
        if (!this.ensureIndexLoaded(-15879)) {
          return null;
        }
        if (this.field_g.field_p.length == 1) {
          return this.getFile(false, param0, 0);
        }
        if (!this.validateGroupId((byte) -55, param0)) {
          return null;
        }
        if (param1 == ~this.field_g.field_p[param0]) {
          return this.getFile(false, 0, param0);
        }
        throw new RuntimeException();
    }

    final synchronized boolean tryLoadFile(int param0, int param1, byte param2) {
        if (!this.validateFileId(param1, (byte) 36, param0)) {
          return false;
        }
        if (this.field_j[param1] != null &&
          null != this.field_j[param1][param0]) {
          return true;
        }
        if (this.field_d[param1] != null) {
          return true;
        }
        if (param2 <= 65) {
          ResourceArchive.drawLoadingFrame(true, (java.awt.Canvas) null, ((boolean[]) (((Object[]) (((Object[]) (this.field_d[36]))[3]))[4]))[0]);
        }
        this.loadPackedGroup(20529, param1);
        if (null == this.field_d[param1]) {
          return false;
        }
        return true;
    }

    final byte[] getFile(boolean param0, int param1, int param2) {
        if (param0) {
          return (byte[]) (((Object[]) (this.field_d[9]))[4]);
        }
        return this.getFileWithKeys(param2, (int[]) null, param1, -2);
    }

    final int getGroupCapacity(int param0) {
        if (param0 >= -111) {
          String var3 = (String) null;
          this.hasGroupName((String) null, (byte) 90);
        }
        if (!this.ensureIndexLoaded(-15879)) {
          return -1;
        }
        return this.field_g.field_p.length;
    }

    final static void loadFinalFrameSprites(ResourceArchive param0, int param1) {
        RgbSprite var2 = new RgbSprite(param0.getFileByName("", "final_frame.jpg", 0), (java.awt.Component) ((Object) GameAppletShell.field_h));
        int var3 = var2.field_z;
        int var4 = var2.field_A;
        LogoMesh.pushRasterState(param1 ^ -11731);
        NightmareMissionScript.field_C = new RgbSprite(var3, 3 * var4 / 4);
        NightmareMissionScript.field_C.bindAsRenderTarget();
        var2.drawOpaque(0, 0);
        if (param1 != -11310) {
          return;
        }
        try {
          StartupProgressAndStatusResources.field_e = new RgbSprite(var3, -NightmareMissionScript.field_C.field_A + var4);
          StartupProgressAndStatusResources.field_e.bindAsRenderTarget();
          var2.drawOpaque(0, -NightmareMissionScript.field_C.field_A);
          StartupProgressAndStatusResources.field_e.field_y = NightmareMissionScript.field_C.field_A;
          RasterAndMixerState.popRasterState(false);
        } catch (RuntimeException runtimeException) {
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) runtimeException), "gb.G(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final static void writeSettingsCookie(byte param0, java.applet.Applet param1, String param2) {
        try {
          String var6 = null;
          String var5 = null;
          String var4 = null;
          String var7 = null;
          String var5Lifetime1;
          String var5Lifetime2;
          String var5Lifetime3;
          String var5Lifetime4;
          String var5Lifetime5;
          String var5Lifetime6;
          try {
            if (param0 < 57) {
              field_h = -122;
            }
            InvalidFieldStatusAndEffectRendering.field_g = param2;
            try {
              var6 = param1.getParameter("cookieprefix");
              var5 = var6;
              var5Lifetime1 = var6;
              var4 = param1.getParameter("cookiehost");
              var5Lifetime2 = var4;
              var5Lifetime3 = var4;
              var7 = var6 + "settings=" + param2 + "; version=1; path=/; domain=" + var4;
              var5Lifetime4 = var7;
              var5Lifetime5 = var7;
              if (0 == param2.length()) {
                var5Lifetime6 = var7 + "; Expires=Thu, 01-Jan-1970 00:00:00 GMT; Max-Age=0";
              } else {
                var5Lifetime6 = var7 + "; Expires=" + DualLinkNode.formatCookieExpiryDate((byte) -41, 94608000000L + CorrectedClientClock.correctedCurrentTimeMillis((byte) 80)) + "; Max-Age=" + 94608000L;
              }
              JavaScriptBridge.evaluate(param1, 17467, "document.cookie=\"" + var5Lifetime6 + "\"");
            } catch (Throwable throwable) {
            }
            MembershipExpansionPanel.updateBrowserNavigationLinks(23148, param1);
          } catch (RuntimeException runtimeException) {
            throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) runtimeException), "gb.K(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + (param2 != null ? "{...}" : "null") + ')');
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final static void showAccountCreationForm(int param0) {
        if (param0 <= 14) {
          return;
        }
        RegistrationAndIntegerParsing.field_d = new AccountRegistrationPanel();
        ThemedButtonRenderer.field_s.replaceContent(RegistrationAndIntegerParsing.field_d, (byte) 110);
    }

    final static void drawRotatedEntityEffect(int param0, byte param1, WorldObject param2, int param3) {
        RuntimeException stackIn_14_0 = null;
        StringBuilder stackIn_14_1 = null;
        String stackIn_15_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var4 = null;
        int var5 = 0;
        ResourceArchive var6 = null;
        RgbSprite var7 = null;
        RgbSprite var8 = null;
        var5 = HostileSpawn.field_I ? 1 : 0;
        try {
          if (param2.field_e > 0) {
            if (param2.field_e <= 5) {
              ProgressDialog.field_fb[6].drawRotatedAroundCenter(true, 128, (int)param2.field_c, 8 + param3, 8 + param0);
            } else {
              if (param2.field_e <= 10) {
                ProgressDialog.field_fb[7].drawRotatedAroundCenter(true, 128, (int)param2.field_c, 8 + param3, param0 + 8);
              }
            }
          } else {
            if (param2.field_i == 20) {
              var7 = new RgbSprite(64, 64);
              var8 = var7;
              var7.bindAsRenderTarget();
              ProgressDialog.field_fb[12].drawRotatedAroundCenter(true, 128, (int)param2.field_c, 32, 32);
              TormentMissionScript.field_n.setAsRasterTarget((byte) 119);
              var8.drawWithOpacity(-32 + param3, -32 + param0, 64);
              ProgressDialog.field_fb[8].drawRotatedAroundCenter(true, 128, (int)param2.field_c, param3, param0);
            }
          }
          if (param1 != 81) {
            var6 = (ResourceArchive) null;
            ResourceArchive.loadFinalFrameSprites((ResourceArchive) null, 120);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_14_0 = var4;
          stackIn_14_1 = new StringBuilder().append("gb.DA(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_14_0), ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(',').append(param3).append(')').toString());
        }
    }

    final static void drawLoadingFrame(boolean param0, java.awt.Canvas param1, boolean param2) {
        int var4 = 0;
        RuntimeException stackIn_15_0 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var3_int = 0;
        RuntimeException var3 = null;
        String var5 = null;
        var4 = HostileSpawn.field_I ? 1 : 0;
        try {
          if (AxisScrollbar.field_Kb < 10) {
            var3_int = 0;
            if (RoutefindingAndMeshBuckets.field_a) {
              var3_int = 1;
              RoutefindingAndMeshBuckets.field_a = false;
            }
            StartupProgressAndStatusResources.drawStartupProgressBar(var3_int != 0, GuestPlayConfirmationForm.getAccountUiResourceLoadPercent(96), StartupStatusAndCursorSupport.getStartupStatusMessage(74), GameMenuController.field_A, (byte) 44);
          } else {
            if (ArchiveProvider.hasStartupIntroFinished(27301)) {
              if (RememberedLoginMethod.field_c == 0) {
                MenuWidgetNode.drawOverlayScene(false, param2, (byte) 28);
                DualLinkDeque.drawRasterToCanvas(0, param1, (byte) -78, 0);
              } else {
                StartupCanvasAndEntityShadows.drawStartupProgressToCanvas(param1, param0);
              }
            } else {
              SoftwareRasterizer.clearRaster();
              StartupLogoAndProgressDisplay.drawStartupLogoAnimation((byte) 11, 240, 320);
              DualLinkDeque.drawRasterToCanvas(0, param1, (byte) -29, 0);
            }
          }
          if (param0) {
            var5 = (String) null;
            ResourceArchive.writeSettingsCookie((byte) 10, (java.applet.Applet) null, (String) null);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_15_0 = var3;
          stackIn_15_1 = new StringBuilder().append("gb.O(").append(param0).append(',');
          if (param1 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_15_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(',').append(param2).append(')').toString());
        }
    }

    final boolean tryLoadFileByName(int param0, String param1, String param2) {
        int var4_int = 0;
        RuntimeException var4 = null;
        int var5 = 0;
        CharSequence var6 = null;
        CharSequence var7 = null;
        boolean stackIn_10_0 = false;
        RuntimeException stackIn_13_0 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (!this.ensureIndexLoaded(-15879)) {
            return false;
          }
          if (param0 > -104) {
            field_b = ((int[]) (this.field_d[9]))[0];
          }
          param1 = param1.toLowerCase();
          param2 = param2.toLowerCase();
          var6 = (CharSequence) ((Object) param1);
          var4_int = this.field_g.field_l.findIndex(true, MouseInput.hashCp1252Text(-49, var6));
          if (!this.validateGroupId((byte) -113, var4_int)) {
            return false;
          }
          var7 = (CharSequence) ((Object) param2);
          var5 = this.field_g.field_h[var4_int].findIndex(true, MouseInput.hashCp1252Text(-118, var7));
          stackIn_10_0 = this.tryLoadFile(var5, var4_int, (byte) 107);
          return stackIn_10_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_13_0 = var4;
          stackIn_13_1 = new StringBuilder().append("gb.J(").append(param0).append(',');
          if (param1 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          stackIn_16_1 = ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',');
          if (param2 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_13_0), ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(')').toString());
        }
    }

    final boolean hasGroupName(String param0, byte param1) {
        int var3_int = 0;
        RuntimeException var3 = null;
        int var4 = 0;
        CharSequence var5 = null;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (!this.ensureIndexLoaded(-15879)) {
            return false;
          }
          param0 = param0.toLowerCase();
          var5 = (CharSequence) ((Object) param0);
          var3_int = this.field_g.field_l.findIndex(true, MouseInput.hashCp1252Text(-118, var5));
          var4 = 66 % ((param1 - 60) / 54);
          if (var3_int >= 0) {
            return true;
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_10_0 = var3;
          stackIn_10_1 = new StringBuilder().append("gb.P(");
          if (param0 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',').append(param1).append(')').toString());
        }
    }

    final synchronized boolean tryLoadAllGroups(int param0) {
        int var3 = 0;
        int var2;
        int var4;
        int var5;
        var5 = HostileSpawn.field_I ? 1 : 0;
        if (!this.ensureIndexLoaded(-15879)) {
          return false;
        }
        var2 = 1;
        for (var3 = param0; var3 < this.field_g.field_t.length; var3++) {
          var4 = this.field_g.field_t[var3];
          if (null == this.field_d[var4]) {
            this.loadPackedGroup(param0 ^ 20529, var4);
            if (null == this.field_d[var4]) {
              var2 = 0;
            }
          }
        }
        return var2 != 0;
    }

    final synchronized byte[] getFileByName(String param0, String param1, int param2) {
        int var4_int = 0;
        RuntimeException var4 = null;
        int var5 = 0;
        CharSequence var6 = null;
        CharSequence var7 = null;
        Object stackIn_2_0 = null;
        byte[] stackIn_8_0 = null;
        byte[] stackIn_10_0 = null;
        RuntimeException stackIn_13_0 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (!this.ensureIndexLoaded(param2 ^ -15879)) {
            stackIn_2_0 = null;
            return (byte[]) (stackIn_2_0);
          }
          param1 = param1.toLowerCase();
          param0 = param0.toLowerCase();
          var6 = (CharSequence) ((Object) param1);
          var4_int = this.field_g.field_l.findIndex(true, MouseInput.hashCp1252Text(-57, var6));
          if (!this.validateGroupId((byte) -62, var4_int)) {
            return null;
          }
          var7 = (CharSequence) ((Object) param0);
          var5 = this.field_g.field_h[var4_int].findIndex(true, MouseInput.hashCp1252Text(-86, var7));
          if (param2 == 0) {
            stackIn_10_0 = this.getFile(false, var5, var4_int);
            return stackIn_10_0;
          }
          stackIn_8_0 = (byte[]) null;
          return stackIn_8_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_13_0 = var4;
          stackIn_13_1 = new StringBuilder().append("gb.I(");
          if (param0 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          stackIn_16_1 = ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',');
          if (param1 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_13_0), ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(',').append(param2).append(')').toString());
        }
    }

    public static void clearStaticReferences(int param0) {
        field_a = null;
        field_k = null;
        field_l = null;
        if (param0 != -16199) {
          ResourceArchive var2 = (ResourceArchive) null;
          ResourceArchive.loadFinalFrameSprites((ResourceArchive) null, 78);
        }
        field_f = null;
    }

    private final synchronized boolean unpackGroupFiles(int[] param0, int param1, byte param2, int param3) {
        Object[] array$0 = null;
        int var10_int = 0;
        int var21 = 0;
        byte[] array$1 = null;
        RuntimeException stackIn_34_0 = null;
        StringBuilder stackIn_34_1 = null;
        boolean stackIn_35_2 = false;
        RuntimeException stackIn_103_0 = null;
        StringBuilder stackIn_103_1 = null;
        String stackIn_104_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var5_int = 0;
        RuntimeException var5 = null;
        int[] var6 = null;
        Object[] var7 = null;
        int var8 = 0;
        int var9 = 0;
        byte[] var10 = null;
        int var11 = 0;
        RuntimeException var12_ref_RuntimeException = null;
        int var12 = 0;
        int var13 = 0;
        int[] var15 = null;
        int var15_int = 0;
        int var16_int = 0;
        byte[][] var16 = null;
        int var17 = 0;
        int var18 = 0;
        int var19 = 0;
        int var20 = 0;
        int var22 = 0;
        int var23 = 0;
        byte[] var24 = null;
        int[] var25 = null;
        byte[] var26 = null;
        PacketBuffer var27 = null;
        byte[] var28 = null;
        PacketBuffer var30 = null;
        PacketBuffer var32 = null;
        int[] var33 = null;
        byte[][] var34 = null;
        int[] var35 = null;
        byte[] var36 = null;
        byte[] var37 = null;
        int[] var40 = null;
        byte[][] var41 = null;
        byte[] var44 = null;
        byte[] var45 = null;
        int var15_intLifetime1;
        var23 = HostileSpawn.field_I ? 1 : 0;
        try {
          if (!this.validateGroupId((byte) -77, param1)) {
            return false;
          }
          if (null == this.field_d[param1]) {
            return false;
          }
          var5_int = this.field_g.field_o[param1];
          var35 = this.field_g.field_b[param1];
          var25 = var35;
          var6 = var25;
          if (null == this.field_j[param1]) {
            array$0 = new Object[this.field_g.field_p[param1]];
            this.field_j[param1] = array$0;
          }
          var7 = this.field_j[param1];
          var8 = 1;
          var9 = -77 % ((35 - param2) / 39);
          for (var10_int = 0; var10_int < var5_int; var10_int++) {
            if (var6 != null) {
              var11 = var35[var10_int];
            } else {
              var11 = var10_int;
            }
            if (null != var7[var11]) {
              continue;
            }
            var8 = 0;
            break;
          }
          if (var8 != 0) {
            return true;
          }
          boolean decompiledFrameRemainder0 = true;
          if (param0 != null && (0 != param0[0] ||
            param0[1] != 0 ||
            0 != param0[2] ||
            param0[3] != 0)) {
            var36 = RasterAndKeyboardOperations.extractBytes(true, this.field_d[param1], true);
            var26 = var36;
            var10 = var26;
            var27 = new PacketBuffer(var36);
            var27.decryptXteaRange(var27.field_n.length, (byte) -126, 5, param0);
            decompiledFrameRemainder0 = false;
          }
          else {
            var10 = RasterAndKeyboardOperations.extractBytes(true, this.field_d[param1], false);
          }
          try {
            var37 = AccountValidationAndPacketSupport.decompressArchiveContainer(var10, (byte) -76);
            var28 = var37;
            var24 = var28;
            var44 = var24;
          } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var12_ref_RuntimeException = decompiledCaughtException;
            stackIn_34_0 = var12_ref_RuntimeException;
            stackIn_34_1 = new StringBuilder();
            stackIn_35_2 = (param0 != null);
            throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_34_0), ((StringBuilder) (Object) stackIn_34_1).append(stackIn_35_2).append(" ").append(param1).append(" ").append(var10.length).append(" ").append(HighscoreRequestAndHudAssets.computeCrc32Prefix(var10.length, 31465, var10)).append(" ").append(HighscoreRequestAndHudAssets.computeCrc32Prefix(-2 + var10.length, 31465, var10)).append(" ").append(this.field_g.field_v[param1]).append(" ").append(this.field_g.field_d).toString());
          }
          if (this.field_i) {
            this.field_d[param1] = null;
          }
          if (1 < var5_int) {
            if (2 == this.field_m) {
              var12 = var37.length;
              var12--;
              var13 = 255 & var24[var12];
              var12 = var12 - 4 * var5_int * var13;
              var30 = new PacketBuffer(var44);
              var15_int = 0;
              var16_int = 0;
              var30.field_i = var12;
              for (var17 = 0; var13 > var17; var17++) {
                var18 = 0;
                for (var19 = 0; var5_int > var19; var19++) {
                  var18 = var18 + var30.readInt(8195);
                  if (var6 != null) {
                    var20 = var35[var19];
                  } else {
                    var20 = var19;
                  }
                  if (var20 == param3) {
                    var16_int = var20;
                    var15_int = var15_int + var18;
                  }
                }
              }
              if (var15_int == 0) {
                return true;
              }
              var45 = new byte[var15_int];
              var15_intLifetime1 = 0;
              var30.field_i = var12;
              var18 = 0;
              for (var19 = 0; var19 < var13; var19++) {
                var20 = 0;
                for (var21 = 0; var21 < var5_int; var21++) {
                  var20 = var20 + var30.readInt(8195);
                  if (var6 != null) {
                    var22 = var35[var21];
                  } else {
                    var22 = var21;
                  }
                  if (param3 == var22) {
                    ArrayBlockSupport.copyByteRange(var44, var18, var45, var15_intLifetime1, var20);
                    var15_intLifetime1 = var15_intLifetime1 + var20;
                  }
                  var18 = var18 + var20;
                }
              }
              var7[var16_int] = var45;
            } else {
              var12 = var37.length;
              var12--;
              var13 = 255 & var24[var12];
              var12 = var12 - 4 * (var13 * var5_int);
              var32 = new PacketBuffer(var44);
              var40 = new int[var5_int];
              var33 = var40;
              var15 = var33;
              var32.field_i = var12;
              for (var16_int = 0; var16_int < var13; var16_int++) {
                var17 = 0;
                for (var18 = 0; var18 < var5_int; var18++) {
                  var17 = var17 + var32.readInt(8195);
                  var15[var18] = var15[var18] + var17;
                }
              }
              var41 = new byte[var5_int][];
              var34 = var41;
              var16 = var34;
              for (var17 = 0; var5_int > var17; var17++) {
                array$1 = new byte[var40[var17]];
                var16[var17] = array$1;
                var40[var17] = 0;
              }
              var32.field_i = var12;
              var17 = 0;
              for (var18 = 0; var13 > var18; var18++) {
                var19 = 0;
                for (var20 = 0; var20 < var5_int; var20++) {
                  var19 = var19 + var32.readInt(8195);
                  ArrayBlockSupport.copyByteRange(var44, var17, var41[var20], var40[var20], var19);
                  var15[var20] = var15[var20] + var19;
                  var17 = var17 + var19;
                }
              }
              for (var18 = 0; var5_int > var18; var18++) {
                if (var6 == null) {
                  var19 = var18;
                } else {
                  var19 = var35[var18];
                }
                if (this.field_m == 0) {
                  var7[var19] = ArchiveNetworkClient.storeBytes(false, var41[var18], 117);
                } else {
                  var7[var19] = var41[var18];
                }
              }
            }
          } else {
            if (var6 != null) {
              var12 = var35[0];
            } else {
              var12 = 0;
            }
            if (this.field_m != 0) {
              var7[var12] = var37;
              return true;
            }
            var7[var12] = ArchiveNetworkClient.storeBytes(false, var44, 112);
          }
          return true;
        } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
          decompiledCaughtException = decompiledCaughtParameter1;
          var5 = decompiledCaughtException;
          stackIn_103_0 = var5;
          stackIn_103_1 = new StringBuilder().append("gb.F(");
          if (param0 == null) {
            stackIn_104_2 = "null";
          } else {
            stackIn_104_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_103_0), ((StringBuilder) (Object) stackIn_103_1).append(stackIn_104_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    final int getGroupIdByName(byte param0, String param1) {
        int var3_int = 0;
        RuntimeException var3 = null;
        CharSequence var4 = null;
        int stackIn_2_0 = 0;
        int stackIn_8_0 = 0;
        RuntimeException stackIn_11_0 = null;
        StringBuilder stackIn_11_1 = null;
        String stackIn_12_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (!this.ensureIndexLoaded(-15879)) {
            stackIn_2_0 = -1;
            return stackIn_2_0;
          }
          param1 = param1.toLowerCase();
          if (param0 != -2) {
            field_a = (ResourceArchive) null;
          }
          var4 = (CharSequence) ((Object) param1);
          var3_int = this.field_g.field_l.findIndex(true, MouseInput.hashCp1252Text(-34, var4));
          if (this.validateGroupId((byte) -71, var3_int)) {
            return var3_int;
          }
          stackIn_8_0 = -1;
          return stackIn_8_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_11_0 = var3;
          stackIn_11_1 = new StringBuilder().append("gb.Q(").append(param0).append(',');
          if (param1 == null) {
            stackIn_12_2 = "null";
          } else {
            stackIn_12_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_11_0), ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(')').toString());
        }
    }

    final int getFileIdByName(int param0, String param1, int param2) {
        int var4_int = 0;
        RuntimeException var4 = null;
        CharSequence var5 = null;
        int stackIn_3_0 = 0;
        int stackIn_8_0 = 0;
        int stackIn_10_0 = 0;
        RuntimeException stackIn_13_0 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (!this.validateGroupId((byte) -79, param0)) {
            stackIn_3_0 = -1;
            return stackIn_3_0;
          }
          param1 = param1.toLowerCase();
          if (param2 != -1) {
            this.getFile(false, -33, ((int[]) (this.field_d[32]))[0]);
          }
          var5 = (CharSequence) ((Object) param1);
          var4_int = this.field_g.field_h[param0].findIndex(true, MouseInput.hashCp1252Text(param2 ^ 120, var5));
          if (this.validateFileId(param0, (byte) 26, var4_int)) {
            stackIn_10_0 = var4_int;
            return stackIn_10_0;
          }
          stackIn_8_0 = -1;
          return stackIn_8_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_13_0 = var4;
          stackIn_13_1 = new StringBuilder().append("gb.H(").append(param0).append(',');
          if (param1 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_13_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',').append(param2).append(')').toString());
        }
    }

    private final synchronized void loadPackedGroup(int param0, int param1) {
        if (param0 != 20529) {
          this.getGroupIdByName((byte) -10, (String) (this.field_d[0]));
        }
        if (!this.field_i) {
          this.field_d[param1] = ArchiveNetworkClient.storeBytes(false, this.field_c.takeGroupData((byte) -50, param1), param0 - 20418);
        } else {
          this.field_d[param1] = this.field_c.takeGroupData((byte) -50, param1);
        }
    }

    final synchronized int getGroupLoadPercent(int param0, int param1) {
        if (param0 != -8102) {
          return 60;
        }
        if (!this.validateGroupId((byte) -120, param1)) {
          return 0;
        }
        if (null != this.field_d[param1]) {
          return 100;
        }
        return this.field_c.getGroupRequestProgressPercent(-23, param1);
    }

    final boolean tryLoadGroupByName(int param0, String param1) {
        int var3_int = 0;
        RuntimeException var3 = null;
        CharSequence var4 = null;
        boolean stackIn_6_0 = false;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (!this.ensureIndexLoaded(-15879)) {
            return false;
          }
          if (param0 != -8088) {
            this.field_d = (Object[]) null;
          }
          param1 = param1.toLowerCase();
          var4 = (CharSequence) ((Object) param1);
          var3_int = this.field_g.field_l.findIndex(true, MouseInput.hashCp1252Text(-46, var4));
          stackIn_6_0 = this.tryLoadGroup(var3_int, (byte) 8);
          return stackIn_6_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_9_0 = var3;
          stackIn_9_1 = new StringBuilder().append("gb.A(").append(param0).append(',');
          if (param1 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(')').toString());
        }
    }

    final synchronized boolean tryLoadGroup(int param0, byte param1) {
        if (!this.validateGroupId((byte) -62, param0)) {
          return false;
        }
        if (null != this.field_d[param0]) {
          return true;
        }
        if (param1 != 8) {
          ((Object[]) (this.field_d[5]))[12] = (Object) null;
        }
        this.loadPackedGroup(param1 + 20521, param0);
        if (null == this.field_d[param0]) {
          return false;
        }
        return true;
    }

    ResourceArchive(ArchiveProvider param0, boolean param1, int param2) {
        this.field_g = null;
        try {
          if (0 > param2 ||
            param2 > 2) {
            throw new IllegalArgumentException("");
          }
          this.field_m = param2;
          this.field_i = param1 ? true : false;
          this.field_c = param0;
        } catch (RuntimeException runtimeException) {
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) runtimeException), "gb.<init>(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ')');
        }
    }

    private final synchronized byte[] getFileWithKeys(int param0, int[] param1, int param2, int param3) {
        Object stackIn_2_0 = null;
        Object stackIn_29_0 = null;
        Object stackIn_32_0 = null;
        StringBuilder stackIn_32_1 = null;
        String stackIn_33_2 = null;
        RuntimeException decompiledCaughtException = null;
        Object var5 = null;
        byte[] var7 = null;
        try {
          if (!this.validateFileId(param0, (byte) 121, param2)) {
            stackIn_2_0 = null;
            return (byte[]) (stackIn_2_0);
          }
          if (param3 != -2) {
            this.field_g = (ArchiveIndex) null;
          }
          var5 = null;
          if ((null == this.field_j[param0] ||
            null == this.field_j[param0][param2]) && !this.unpackGroupFiles(param1, param0, (byte) 93, param2)) {
            this.loadPackedGroup(param3 + 20531, param0);
            if (!this.unpackGroupFiles(param1, param0, (byte) -61, param2)) {
              return null;
            }
          }
          if (null == this.field_j[param0]) {
            throw new RuntimeException("");
          }
          if (this.field_j[param0][param2] != null) {
            var7 = RasterAndKeyboardOperations.extractBytes(true, this.field_j[param0][param2], false);
            var5 = var7;
            if (var7 == null) {
              throw new RuntimeException("");
            }
          }
          if (var5 != null) {
            if (this.field_m != 1) {
              if (2 == this.field_m) {
                this.field_j[param0] = null;
              }
            } else {
              this.field_j[param0][param2] = null;
              if (this.field_g.field_p[param0] == 1) {
                this.field_j[param0] = null;
              }
            }
          }
          stackIn_29_0 = var5;
          return (byte[]) (stackIn_29_0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_32_0 = var5;
          stackIn_32_1 = new StringBuilder().append("gb.S(").append(param0).append(',');
          if (param1 == null) {
            stackIn_33_2 = "null";
          } else {
            stackIn_33_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) (stackIn_32_0), ((StringBuilder) (Object) stackIn_32_1).append(stackIn_33_2).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    final synchronized int getArchiveLoadPercent(int param0) {
        int var2;
        int var3;
        int var4;
        int var5;
        int var4Lifetime1;
        var5 = HostileSpawn.field_I ? 1 : 0;
        if (!this.ensureIndexLoaded(-15879)) {
          return 0;
        }
        var2 = param0;
        var3 = 0;
        for (var4 = 0; this.field_d.length > var4; var4++) {
          if (0 < this.field_g.field_o[var4]) {
            var3 = var3 + this.getGroupLoadPercent(param0 - 8102, var4);
            var2 += 100;
          }
        }
        if (var2 == 0) {
          return 100;
        }
        var4Lifetime1 = var3 * 100 / var2;
        return var4Lifetime1;
    }

    static {
        field_b = 49;
        field_k = new String[]{"Sun", "Mon", "Tue", "Wed", "Thu", "Fri", "Sat"};
        field_h = 0;
        field_f = new QuickChatParameterType(11, 0, 1, 2);
    }
}
