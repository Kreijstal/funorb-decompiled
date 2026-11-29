/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

class DequeWidgetContainer extends UiWidget implements WidgetContainerMarker {
    static String[] field_A;
    static boolean field_H;
    IntrusiveDeque field_I;
    static IndexedSprite[] field_z;
    static MouseInput field_G;
    static int field_E;
    static boolean field_C;
    static IndexedSprite[][] field_B;
    static AccountRequestState field_D;
    static boolean field_F;

    public static void clearDeclaredStaticReferences(int param0) {
        field_A = null;
        field_B = (IndexedSprite[][]) null;
        field_G = null;
        field_D = null;
        int var1 = -31 % ((48 - param0) / 51);
        field_z = null;
    }

    final StringBuilder appendDebugTree(int param0, Hashtable param1, StringBuilder param2, int param3) {
        RuntimeException var5 = null;
        UiWidget var6 = null;
        StringBuilder stackIn_5_0 = null;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        StringBuilder stackIn_11_1 = null;
        String stackIn_12_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param3 != -10612) {
            var6 = (UiWidget) null;
            this.handleWheel(0, 46, (byte) 23, 114, (UiWidget) null, 80, 117);
          }
          if (this.beginDebugTreeEntry(param1, param2, param0, 43)) {
            this.appendDebugProperties(param2, (byte) 89, param0, param1);
            this.appendChildDebugTrees(param1, false, param2, param0);
          }
          stackIn_5_0 = (StringBuilder) (param2);
          return stackIn_5_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_8_0 = var5;
          stackIn_8_1 = new StringBuilder().append("pj.WA(").append(param0).append(',');
          if (param1 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          stackIn_11_1 = ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',');
          if (param2 == null) {
            stackIn_12_2 = "null";
          } else {
            stackIn_12_2 = "{...}";
          }
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(',').append(param3).append(')').toString());
        }
    }

    UiWidget getFocusedChild(int param0) {
        DequeCursor var2;
        UiWidget var3;
        int var4;
        UiWidget var5;
        var4 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        var2 = new DequeCursor(this.field_I);
        var3 = (UiWidget) (var2.beginForward(-1));
        if (param0 != -22426) {
          var5 = (UiWidget) null;
          this.updatePointer((UiWidget) null, 42, -25, (byte) 121);
        }
        while (var3 != null) {
          if (var3.isFocused(true)) {
            return var3;
          }
          var3 = (UiWidget) (var2.nextForward((byte) -85));
        }
        return null;
    }

    void updatePointer(UiWidget param0, int param1, int param2, byte param3) {
        RuntimeException runtimeException = null;
        DequeCursor var5 = null;
        UiWidget var6 = null;
        int var7 = 0;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        var7 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        try {
          super.updatePointer(param0, param1, param2, (byte) -128);
          if (param3 >= -127) {
            return;
          }
          var5 = new DequeCursor(this.field_I);
          var6 = (UiWidget) (var5.beginForward(-1));
          while (var6 != null) {
            if (var6.isLinked(-1387)) {
              var6.updatePointer(param0, this.field_o + param1, param2 + this.field_m, (byte) -128);
              var6 = (UiWidget) (var5.nextForward((byte) -119));
              continue;
            }
            break;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_10_0 = runtimeException;
          stackIn_10_1 = new StringBuilder().append("pj.I(");
          if (param0 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    DequeWidgetContainer(int param0, int param1, int param2, int param3, WidgetRenderer param4) {
        super(param0, param1, param2, param3, param4, (WidgetEventListener) null);
        this.field_I = new IntrusiveDeque();
    }

    final static double sampleCosine(double param0, int param1) {
        if (param1 != 32768) {
          return 0.02654725030847743;
        }
        return ClientLookupTables.field_b[(int)(32768.0 * param0 / 3.141592653589793) & 65535];
    }

    void drawWidget(int param0, int param1, byte param2, int param3) {
        int var7 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        if (param2 != -21) {
          this.getTooltipText(6);
        }
        if (param1 == 0 &&
          this.field_l != null) {
          this.field_l.paintWidget(true, 116, (UiWidget) (this), param3, param0);
        }
        DequeCursor var5 = new DequeCursor(this.field_I);
        UiWidget var6 = (UiWidget) (var5.beginBackward(-80));
        while (var6 != null) {
          var6.drawWidget(this.field_o + param0, param1, (byte) -21, param3 + this.field_m);
          var6 = (UiWidget) (var5.nextBackward((byte) 87));
        }
    }

    final String getTooltipText(int param0) {
        DequeCursor var2;
        UiWidget var3;
        String var4;
        int var5;
        var5 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        if (param0 >= -39) {
          return (String) null;
        }
        var2 = new DequeCursor(this.field_I);
        var3 = (UiWidget) (var2.beginForward(-1));
        while (var3 != null) {
          var4 = var3.getTooltipText(-80);
          if (var4 != null) {
            return var4;
          }
          var3 = (UiWidget) (var2.nextForward((byte) -121));
        }
        return null;
    }

    final void pointerReleased(int param0, int param1, int param2, UiWidget param3, int param4, boolean param5) {
        RuntimeException runtimeException = null;
        DequeCursor var7 = null;
        UiWidget var8 = null;
        int var9 = 0;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        var9 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        try {
          var7 = new DequeCursor(this.field_I);
          if (param5) {
            return;
          }
          var8 = (UiWidget) (var7.beginForward(-1));
          while (var8 != null) {
            if (var8.isLinked(-1387)) {
              var8.pointerReleased(param0 + this.field_o, this.field_m + param1, param2, param3, param4, param5);
              var8 = (UiWidget) (var7.nextForward((byte) -98));
              continue;
            }
            break;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_10_0 = runtimeException;
          stackIn_10_1 = new StringBuilder().append("pj.D(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',').append(param4).append(',').append(param5).append(')').toString());
        }
    }

    final boolean pointerPressed(int param0, UiWidget param1, int param2, byte param3, int param4, int param5, int param6) {
        DequeCursor var8 = null;
        RuntimeException var8_ref = null;
        UiWidget var9 = null;
        int var10 = 0;
        RuntimeException stackIn_15_0 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        RuntimeException decompiledCaughtException = null;
        var10 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        try {
          if (param3 <= 113) {
            field_D = (AccountRequestState) null;
          }
          var8 = new DequeCursor(this.field_I);
          var9 = (UiWidget) (var8.beginForward(-1));
          while (var9 != null) {
            if (var9.isLinked(-1387)) {
              if (var9.pointerPressed(param0, param1, param2, (byte) 117, param4, this.field_o + param5, this.field_m + param6)) {
                return true;
              }
              var9 = (UiWidget) (var8.nextForward((byte) -100));
              continue;
            }
            break;
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var8_ref = decompiledCaughtException;
          stackIn_15_0 = var8_ref;
          stackIn_15_1 = new StringBuilder().append("pj.JA(").append(param0).append(',');
          if (param1 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) stackIn_15_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(',').append(param6).append(')').toString());
        }
    }

    final static int pollAccountRequest(String param0, int param1, AccountCredentialValue param2, AccountCredentialValue param3, int param4, int param5, boolean param6) {
        int var12 = 0;
        int stackIn_6_0 = 0;
        PacketBuffer stackIn_12_0 = null;
        int stackIn_12_1 = 0;
        String stackIn_13_2 = null;
        PacketBuffer stackIn_15_0 = null;
        int stackIn_15_1 = 0;
        String stackIn_16_2 = null;
        int stackIn_31_0 = 0;
        int stackIn_42_0 = 0;
        int stackIn_53_0 = 0;
        int stackIn_62_0 = 0;
        int stackIn_64_0 = 0;
        RuntimeException stackIn_67_0 = null;
        StringBuilder stackIn_67_1 = null;
        String stackIn_68_2 = null;
        StringBuilder stackIn_70_1 = null;
        String stackIn_71_2 = null;
        StringBuilder stackIn_73_1 = null;
        String stackIn_74_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var7 = null;
        String var8 = null;
        int var9 = 0;
        String var9_ref_String = null;
        int var10 = 0;
        String var11_ref_String = null;
        int var11 = 0;
        int var13 = 0;
        String var14 = null;
        CharSequence var15 = null;
        String var11_ref_StringLifetime1;
        int var10Lifetime1;
        int var9Lifetime1;
        int var9Lifetime2;
        int var9Lifetime3;
        var13 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        try {
          var14 = param3.getCredentialText(-97);
          if (param4 != 0) {
            DequeWidgetContainer.sampleCosine(-0.7811526601818387, -66);
          }
          var8 = param2.getCredentialText(120);
          var11_ref_String = var8;
          if (PendingPayloadRequest.field_j == null &&
            !RasterStateSnapshot.pollClientSocketConnection(true, false)) {
            stackIn_6_0 = -1;
            return stackIn_6_0;
          }
          if (ActCompletionArtwork.field_b == MarkerSliderWidget.field_O) {
            ClientInterfaceState.field_a = null;
            WhirlpoolHasher.field_p.position = 0;
            if (param0 != null) {
              var9 = 0;
              MusicPatchPcmStream.field_n.position = 0;
              if (param6) {
                var9 = var9 | 1;
              }
              MusicPatchPcmStream.field_n.writeInt(NetworkArchiveRequest.field_M.nextInt(), (byte) -30);
              MusicPatchPcmStream.field_n.writeInt(NetworkArchiveRequest.field_M.nextInt(), (byte) 119);
              MusicPatchPcmStream.field_n.writePrefixedString(-23805, var14);
              MusicPatchPcmStream.field_n.writePrefixedString(param4 ^ -23805, var8);
              var15 = (CharSequence) ((Object) param0);
              MusicPatchPcmStream.field_n.writePrefixedString(param4 ^ -23805, ChatMessage.normalizeRegistrationPassword(var15, 90));
              MusicPatchPcmStream.field_n.writeShort(param5, param4 - 17402);
              MusicPatchPcmStream.field_n.writeByte(param1, (byte) -88);
              MusicPatchPcmStream.field_n.writeByte(var9, (byte) -98);
              WhirlpoolHasher.field_p.writeByte(18, (byte) -101);
              WhirlpoolHasher.field_p.position = WhirlpoolHasher.field_p.position + 2;
              var10 = WhirlpoolHasher.field_p.position;
              var11_ref_StringLifetime1 = ClientPreferencesSupport.readSavedAppletSettings((byte) 97, AppletAccess.getActiveApplet(param4 + 67));
              if (var11_ref_StringLifetime1 == null) {
                var11_ref_StringLifetime1 = "";
              }
              WhirlpoolHasher.field_p.writeString(var11_ref_StringLifetime1, -1);
              ClientPacketSupport.writeEncryptedPayload(WhirlpoolHasher.field_p, MusicPatchPcmStream.field_n, AccountCredentialValue.field_b, DisplayNameValidation.field_a, 0);
              WhirlpoolHasher.field_p.backpatchShortLength(-2, -var10 + WhirlpoolHasher.field_p.position);
            } else {
              MusicPatchPcmStream.field_n.position = 0;
              MusicPatchPcmStream.field_n.writeInt(NetworkArchiveRequest.field_M.nextInt(), (byte) -77);
              MusicPatchPcmStream.field_n.writeInt(NetworkArchiveRequest.field_M.nextInt(), (byte) 126);
              stackIn_12_0 = MusicPatchPcmStream.field_n;
              stackIn_12_1 = -23805;
              if (!param3.shouldIncludeCredential((byte) -128)) {
                stackIn_13_2 = "";
              } else {
                stackIn_13_2 = var14;
              }
              ((PacketBuffer) (Object) stackIn_12_0).writePrefixedString(stackIn_12_1, stackIn_13_2);
              stackIn_15_0 = MusicPatchPcmStream.field_n;
              stackIn_15_1 = param4 - 23805;
              if (!param2.shouldIncludeCredential((byte) -108)) {
                stackIn_16_2 = "";
              } else {
                stackIn_16_2 = var8;
              }
              ((PacketBuffer) (Object) stackIn_15_0).writePrefixedString(stackIn_15_1, stackIn_16_2);
              WhirlpoolHasher.field_p.writeByte(16, (byte) -102);
              WhirlpoolHasher.field_p.position = WhirlpoolHasher.field_p.position + 1;
              var9 = WhirlpoolHasher.field_p.position;
              ClientPacketSupport.writeEncryptedPayload(WhirlpoolHasher.field_p, MusicPatchPcmStream.field_n, AccountCredentialValue.field_b, DisplayNameValidation.field_a, 0);
              WhirlpoolHasher.field_p.backpatchByteLength(WhirlpoolHasher.field_p.position - var9, (byte) 87);
            }
            OutgoingClientTraffic.flushOutgoingClientPackets(-1, param4 + 14656);
            MarkerSliderWidget.field_O = ClientSocketSupport.field_h;
          }
          if (MarkerSliderWidget.field_O == ClientSocketSupport.field_h &&
            NameSuggestionsPanel.pollIncomingBytes(1, param4 ^ 5929)) {
            var9Lifetime1 = LabeledWidgetContainer.field_N.readUnsignedByte(31760);
            LabeledWidgetContainer.field_N.position = 0;
            if (100 <= var9Lifetime1 &&
              var9Lifetime1 <= 105) {
              LevelImpactEffect.field_m = new String[-100 + var9Lifetime1];
              MarkerSliderWidget.field_O = ProgressQuery.field_n;
            } else {
              if (248 == var9Lifetime1) {
                EmailLoginCredentials.setAppletStartupMarker((byte) 64, AppletAccess.getActiveApplet(param4 - 77));
                MusicPatchNode.field_p = EmailLoginCredentials.field_n;
                ClientSocketSupport.closeClientSocket((byte) 126);
                ClientInputAndLoginState.field_b = false;
                stackIn_31_0 = var9Lifetime1;
                return stackIn_31_0;
              }
              if (var9Lifetime1 == 99) {
                NameSuggestionsPanel.pollIncomingBytes(BalancedTextWrapper.getEmailAvailabilityResultLength(39), 5929);
                ClientInterfaceState.field_a = new Boolean(AccountLoginSupport.readBooleanByte(LabeledWidgetContainer.field_N, param4 + 126));
                LabeledWidgetContainer.field_N.position = 0;
              } else {
                MarkerSliderWidget.field_O = AlphaWidgetContainer.field_L;
                StartupProgressPainter.field_b = var9Lifetime1;
                LevelProjectile.field_C = -1;
              }
            }
          }
          if (MarkerSliderWidget.field_O == ProgressQuery.field_n) {
            var9Lifetime2 = 2;
            if (NameSuggestionsPanel.pollIncomingBytes(var9Lifetime2, 5929)) {
              var10Lifetime1 = LabeledWidgetContainer.field_N.readUnsignedShort(-788751192);
              LabeledWidgetContainer.field_N.position = 0;
              if (NameSuggestionsPanel.pollIncomingBytes(var10Lifetime1, 5929)) {
                var11 = LevelImpactEffect.field_m.length;
                for (var12 = 0; var11 > var12; var12++) {
                  LevelImpactEffect.field_m[var12] = LabeledWidgetContainer.field_N.readPrefixedString(-75);
                }
                ClientSocketSupport.closeClientSocket((byte) 126);
                ClientInputAndLoginState.field_b = false;
                stackIn_42_0 = 100 + var11;
                return stackIn_42_0;
              }
            }
          }
          if (AlphaWidgetContainer.field_L == MarkerSliderWidget.field_O &&
            GameAppletShell.pollLengthPrefixedAccountPacket(-29427)) {
            if (StartupProgressPainter.field_b != 255) {
              MusicPatchNode.field_p = LabeledWidgetContainer.field_N.readString((byte) -63);
            } else {
              var9_ref_String = LabeledWidgetContainer.field_N.readNullableString(715718304);
              if (var9_ref_String != null) {
                MouseInput.writeAppletSettingsCookie(AppletAccess.getActiveApplet(-113), param4 + 77, var9_ref_String);
              }
            }
            ClientSocketSupport.closeClientSocket((byte) 126);
            ClientInputAndLoginState.field_b = false;
            stackIn_53_0 = StartupProgressPainter.field_b;
            return stackIn_53_0;
          }
          if (PendingPayloadRequest.field_j == null) {
            if (ClientInputAndLoginState.field_b) {
              if (30000L >= ConnectionTimingSupport.getConnectionIdleMillis((byte) 122)) {
                MusicPatchNode.field_p = Base37TextSupport.field_f;
              } else {
                MusicPatchNode.field_p = SecondaryNodeDeque.field_a;
              }
              ClientInputAndLoginState.field_b = false;
              stackIn_62_0 = 249;
              return stackIn_62_0;
            }
            var9Lifetime3 = TextFieldValidator.field_o;
            TextFieldValidator.field_o = FullscreenNoticeType.field_c;
            ClientInputAndLoginState.field_b = true;
            FullscreenNoticeType.field_c = var9Lifetime3;
          }
          stackIn_64_0 = -1;
          return stackIn_64_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7 = decompiledCaughtException;
          stackIn_67_0 = var7;
          stackIn_67_1 = new StringBuilder().append("pj.LA(");
          if (param0 == null) {
            stackIn_68_2 = "null";
          } else {
            stackIn_68_2 = "{...}";
          }
          stackIn_70_1 = ((StringBuilder) (Object) stackIn_67_1).append(stackIn_68_2).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_71_2 = "null";
          } else {
            stackIn_71_2 = "{...}";
          }
          stackIn_73_1 = ((StringBuilder) (Object) stackIn_70_1).append(stackIn_71_2).append(',');
          if (param3 == null) {
            stackIn_74_2 = "null";
          } else {
            stackIn_74_2 = "{...}";
          }
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) stackIn_67_0), ((StringBuilder) (Object) stackIn_73_1).append(stackIn_74_2).append(',').append(param4).append(',').append(param5).append(',').append(param6).append(')').toString());
        }
    }

    final boolean handleWheel(int param0, int param1, byte param2, int param3, UiWidget param4, int param5, int param6) {
        DequeCursor var8 = null;
        RuntimeException var8_ref = null;
        UiWidget var9 = null;
        int var10 = 0;
        RuntimeException stackIn_15_0 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        RuntimeException decompiledCaughtException = null;
        var10 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        try {
          if (param2 <= 43) {
            this.setBounds(-95, -52, 83, 47, -104);
          }
          var8 = new DequeCursor(this.field_I);
          var9 = (UiWidget) (var8.beginForward(-1));
          while (var9 != null) {
            if (var9.isLinked(-1387)) {
              if (var9.isFocused(true) &&
                var9.handleWheel(param0, param1, (byte) 95, param3, param4, param5, param6)) {
                return true;
              }
              var9 = (UiWidget) (var8.nextForward((byte) -77));
              continue;
            }
            break;
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var8_ref = decompiledCaughtException;
          stackIn_15_0 = var8_ref;
          stackIn_15_1 = new StringBuilder().append("pj.AB(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) stackIn_15_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(',').append(param5).append(',').append(param6).append(')').toString());
        }
    }

    final int getMaximumRenderLayer(int param0) {
        int var5 = 0;
        int var6 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        if (param0 != 3) {
          field_B = (IndexedSprite[][]) null;
        }
        int var2 = 0;
        DequeCursor var3 = new DequeCursor(this.field_I);
        UiWidget var4 = (UiWidget) (var3.beginForward(param0 - 4));
        while (var4 != null) {
          var5 = var4.getMaximumRenderLayer(param0 ^ 0);
          if (var2 < var5) {
            var2 = var5;
          }
          var4 = (UiWidget) (var3.nextForward((byte) -91));
        }
        return var2;
    }

    final void addChild(UiWidget param0, byte param1) {
        try {
          this.field_I.addLast(param0, 255);
          if (param1 < 30) {
            field_E = -118;
          }
        } catch (RuntimeException runtimeException) {
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) runtimeException), "pj.SA(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    boolean handleKey(int param0, char param1, UiWidget param2, int param3) {
        RuntimeException var5 = null;
        int var6 = 0;
        int var7 = 0;
        DequeCursor var8 = null;
        UiWidget var9 = null;
        boolean stackIn_15_0 = false;
        RuntimeException stackIn_20_0 = null;
        StringBuilder stackIn_20_1 = null;
        String stackIn_21_2 = null;
        RuntimeException decompiledCaughtException = null;
        var7 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        try {
          var8 = new DequeCursor(this.field_I);
          var9 = (UiWidget) (var8.beginForward(-1));
          if (param3 <= 63) {
            field_z = (IndexedSprite[]) null;
          }
          while (var9 != null) {
            if (var9.isLinked(-1387)) {
              if (var9.isFocused(true) &&
                var9.handleKey(param0, param1, param2, 72)) {
                return true;
              }
              var9 = (UiWidget) (var8.nextForward((byte) -113));
              continue;
            }
            break;
          }
          var6 = param0;
          if (var6 != 80) {
            return false;
          }
          if (!ParticleTrail.field_f[81]) {
            stackIn_15_0 = this.focusNextChild(param2, (byte) 79);
          } else {
            stackIn_15_0 = this.focusPreviousChild(param2, 65535);
          }
          return stackIn_15_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_20_0 = var5;
          stackIn_20_1 = new StringBuilder().append("pj.BA(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_21_2 = "null";
          } else {
            stackIn_21_2 = "{...}";
          }
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) stackIn_20_0), ((StringBuilder) (Object) stackIn_20_1).append(stackIn_21_2).append(',').append(param3).append(')').toString());
        }
    }

    private final void refreshChildLayouts(int param0) {
        int var4 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        if (param0 != 1) {
          return;
        }
        DequeCursor var2 = new DequeCursor(this.field_I);
        UiWidget var3 = (UiWidget) (var2.beginForward(-1));
        while (var3 != null) {
          var3.refreshLayout((byte) 106);
          var3 = (UiWidget) (var2.nextForward((byte) -104));
        }
    }

    final boolean focusNextChild(UiWidget param0, byte param1) {
        DequeCursor var3 = null;
        RuntimeException var3_ref = null;
        UiWidget var4 = null;
        DequeCursor var5 = null;
        UiWidget var6 = null;
        int var7 = 0;
        RuntimeException stackIn_22_0 = null;
        StringBuilder stackIn_22_1 = null;
        String stackIn_23_2 = null;
        RuntimeException decompiledCaughtException = null;
        var7 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        try {
          if (this.field_I.isEmpty(30430)) {
            return false;
          }
          if (param1 <= 29) {
            return true;
          }
          var3 = new DequeCursor(this.field_I);
          var4 = (UiWidget) (var3.beginForward(-1));
          while (var4 != null) {
            if (var4.isFocused(true)) {
              var5 = new DequeCursor(this.field_I);
              var5.beginForwardAt((IntrusiveNode) (var4), (byte) -98);
              var6 = (UiWidget) (var5.nextForward((byte) -107));
              while (var6 != null) {
                if (!var6.takeFocus(false, param0)) {
                  var6 = (UiWidget) (var5.nextForward((byte) -119));
                  continue;
                }
                return true;
              }
            }
            var4 = (UiWidget) (var3.nextForward((byte) -105));
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_22_0 = var3_ref;
          stackIn_22_1 = new StringBuilder().append("pj.VA(");
          if (param0 == null) {
            stackIn_23_2 = "null";
          } else {
            stackIn_23_2 = "{...}";
          }
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) stackIn_22_0), ((StringBuilder) (Object) stackIn_22_1).append(stackIn_23_2).append(',').append(param1).append(')').toString());
        }
    }

    final void blur(byte param0) {
        int var5 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        DequeCursor var2 = new DequeCursor(this.field_I);
        int var3 = -40 % ((param0 + 10) / 51);
        UiWidget var4 = (UiWidget) (var2.beginForward(-1));
        while (var4 != null) {
          var4.blur((byte) 49);
          var4 = (UiWidget) (var2.nextForward((byte) -87));
        }
    }

    final boolean takeFocus(boolean param0, UiWidget param1) {
        DequeCursor var3 = null;
        RuntimeException var3_ref = null;
        UiWidget var4 = null;
        int var5 = 0;
        RuntimeException stackIn_14_0 = null;
        StringBuilder stackIn_14_1 = null;
        String stackIn_15_2 = null;
        RuntimeException decompiledCaughtException = null;
        var5 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        try {
          if (param0) {
            field_z = (IndexedSprite[]) null;
          }
          var3 = new DequeCursor(this.field_I);
          var4 = (UiWidget) (var3.beginForward(-1));
          while (var4 != null) {
            if (var4.takeFocus(false, param1)) {
              return true;
            }
            var4 = (UiWidget) (var3.nextForward((byte) -74));
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_14_0 = var3_ref;
          stackIn_14_1 = new StringBuilder().append("pj.M(").append(param0).append(',');
          if (param1 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) stackIn_14_0), ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(')').toString());
        }
    }

    final boolean isFocused(boolean param0) {
        if (!param0) {
          UiWidget var3 = (UiWidget) null;
          this.handleKey(-123, 'ﾼ', (UiWidget) null, 80);
        }
        return this.getFocusedChild(-22426) != null ? true : false;
    }

    final void setBounds(int param0, int param1, int param2, int param3, int param4) {
        super.setBounds(param0, param1, param2, param3, param4);
        this.refreshChildLayouts(param3 - 16534);
    }

    private final void appendChildDebugTrees(Hashtable param0, boolean param1, StringBuilder param2, int param3) {
        StringBuilder discarded$3 = null;
        int var7 = 0;
        StringBuilder discarded$4 = null;
        DequeCursor var5 = null;
        UiWidget var6 = null;
        int var8 = 0;
        RuntimeException stackIn_11_0 = null;
        StringBuilder stackIn_11_1 = null;
        String stackIn_12_2 = null;
        StringBuilder stackIn_14_1 = null;
        String stackIn_15_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var5_ref = null;
        var8 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        try {
          var5 = new DequeCursor(this.field_I);
          var6 = (UiWidget) (var5.beginForward(-1));
          if (param1) {
            field_D = (AccountRequestState) null;
          }
          while (var6 != null) {
            discarded$3 = param2.append('\n');
            for (var7 = 0; var7 <= param3; var7++) {
              discarded$4 = param2.append(' ');
            }
            var6.appendDebugTree(param3 + 1, param0, param2, -10612);
            var6 = (UiWidget) (var5.nextForward((byte) -72));
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5_ref = decompiledCaughtException;
          stackIn_11_0 = var5_ref;
          stackIn_11_1 = new StringBuilder().append("pj.NA(");
          if (param0 == null) {
            stackIn_12_2 = "null";
          } else {
            stackIn_12_2 = "{...}";
          }
          stackIn_14_1 = ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) stackIn_11_0), ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(',').append(param3).append(')').toString());
        }
    }

    final boolean focusPreviousChild(UiWidget param0, int param1) {
        RuntimeException var3 = null;
        UiWidget var4 = null;
        DequeCursor var5 = null;
        UiWidget var6 = null;
        int var7 = 0;
        DequeCursor var8 = null;
        RuntimeException stackIn_21_0 = null;
        StringBuilder stackIn_21_1 = null;
        String stackIn_22_2 = null;
        RuntimeException decompiledCaughtException = null;
        var7 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        try {
          if (this.field_I.isEmpty(param1 - 35105)) {
            return false;
          }
          var8 = new DequeCursor(this.field_I);
          var4 = (UiWidget) (var8.beginBackward(-105));
          while (var4 != null) {
            if (var4.isFocused(true)) {
              var5 = new DequeCursor(this.field_I);
              var5.beginBackwardAt(var4, -2);
              var6 = (UiWidget) (var5.nextBackward((byte) 87));
              while (var6 != null) {
                if (var6.takeFocus(false, param0)) {
                  return true;
                }
                var6 = (UiWidget) (var5.nextBackward((byte) 87));
              }
            }
            var4 = (UiWidget) (var8.nextBackward((byte) 87));
          }
          if (param1 != 65535) {
            this.setBounds(6, -36, -109, -26, 125);
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_21_0 = var3;
          stackIn_21_1 = new StringBuilder().append("pj.BB(");
          if (param0 == null) {
            stackIn_22_2 = "null";
          } else {
            stackIn_22_2 = "{...}";
          }
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) stackIn_21_0), ((StringBuilder) (Object) stackIn_21_1).append(stackIn_22_2).append(',').append(param1).append(')').toString());
        }
    }

    static {
        field_A = new String[16];
        field_H = true;
        field_B = new IndexedSprite[3][];
        field_G = new MouseInput();
        field_D = new AccountRequestState();
    }
}
