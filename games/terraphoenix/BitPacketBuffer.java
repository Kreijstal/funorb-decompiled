/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class BitPacketBuffer extends PacketBuffer {
    static QuickChatParameterType field_n;
    private int field_o;
    static QuickChatParameterType field_p;
    static int field_r;
    private IsaacCipher field_m;
    static String field_q;

    public static void clearStaticReferences(int param0) {
        field_p = null;
        if (param0 >= -104) {
          field_n = (QuickChatParameterType) null;
        }
        field_q = null;
        field_n = null;
    }

    final int readBits(boolean param0, int param1) {
        int incrementValue$0 = 0;
        int var6 = Terraphoenix.field_V;
        int var3 = this.field_o >> 3;
        if (param0) {
          field_q = (String) null;
        }
        int var4 = 8 - (this.field_o & 7);
        int var5 = 0;
        this.field_o = this.field_o + param1;
        while (param1 > var4) {
          incrementValue$0 = var3;
          var3++;
          var5 = var5 + ((ClientNoticeSelectionState.field_a[var4] & this.payload[incrementValue$0]) << param1 - var4);
          param1 = param1 - var4;
          var4 = 8;
        }
        if (param1 != var4) {
          var5 = var5 + (this.payload[var3] >> -param1 + var4 & ClientNoticeSelectionState.field_a[param1]);
        } else {
          var5 = var5 + (ClientNoticeSelectionState.field_a[var4] & this.payload[var3]);
        }
        return var5;
    }

    final static void pumpClientUi(int param0, int param1) {
        PcmResampler.pollAccountUiActions(1);
        if (param0 != 3795) {
          field_q = (String) null;
        }
    }

    final static IndexedSprite[] createIndexedSpritesFromDecodedSheet(int param0) {
        int var2 = 0;
        int var3 = Terraphoenix.field_V;
        IndexedSprite[] var1 = new IndexedSprite[LoginMethodPreference.field_b];
        for (var2 = 0; var2 < LoginMethodPreference.field_b; var2++) {
          var1[var2] = new IndexedSprite(PasswordFieldStyle.field_A, MidiNoteMask.field_j, ConfirmedEmailAvailabilityValidator.field_s[var2], DropTargetWidgetContainer.field_K[var2], MidiNoteMask.field_m[var2], ArchiveRequest.field_p[var2], ClientStartupAndLoginServices.field_b[var2], ProxyAuthenticationRequiredException.field_a);
        }
        if (param0 != -28336) {
          String var4 = (String) null;
          BitPacketBuffer.setLoginRequestToken(-83, (String) null);
        }
        SocketConnector.clearDecodedSpriteSheet((byte) 113);
        return var1;
    }

    final static int getTicksPerSecond(byte param0) {
        if (param0 > -124) {
          field_p = (QuickChatParameterType) null;
        }
        return (int)(1000000000L / ContactLookupAndConnectionTiming.field_f);
    }

    final void beginBitAccess(int param0) {
        if (param0 != -1694261224) {
          return;
        }
        this.field_o = this.position * 8;
    }

    final static Sprite[] createSpritesFromDecodedSheet(int param0) {
        int var2 = 0;
        int var6 = 0;
        int var7 = 0;
        Sprite[] var1;
        int var3;
        byte[] var5;
        int[] var6_ref_int__;
        int var8;
        byte[] var9;
        int[] var10;
        byte[] var12;
        int[] var13;
        byte[] var16;
        int[] var17;
        byte[] var21;
        int[] var22;
        var8 = Terraphoenix.field_V;
        var1 = new Sprite[LoginMethodPreference.field_b];
        for (var2 = param0; var2 < LoginMethodPreference.field_b; var2++) {
          var3 = ArchiveRequest.field_p[var2] * MidiNoteMask.field_m[var2];
          var21 = ClientStartupAndLoginServices.field_b[var2];
          if (!RasterStateSnapshot.field_k[var2]) {
            var10 = new int[var3];
            var22 = var10;
            for (var6 = 0; var3 > var6; var6++) {
              var10[var6] = ProxyAuthenticationRequiredException.field_a[AppletAndClientServices.bitwiseAnd(255, (int) var21[var6])];
            }
            var1[var2] = new Sprite(PasswordFieldStyle.field_A, MidiNoteMask.field_j, ConfirmedEmailAvailabilityValidator.field_s[var2], DropTargetWidgetContainer.field_K[var2], MidiNoteMask.field_m[var2], ArchiveRequest.field_p[var2], var22);
          } else {
            var16 = DebriefDiscardText.field_c[var2];
            var12 = var16;
            var9 = var12;
            var5 = var9;
            var17 = new int[var3];
            var13 = var17;
            var6_ref_int__ = var13;
            for (var7 = 0; var7 < var3; var7++) {
              var6_ref_int__[var7] = ResizableModalDialog.bitwiseOr(ProxyAuthenticationRequiredException.field_a[AppletAndClientServices.bitwiseAnd((int) var21[var7], 255)], AppletAndClientServices.bitwiseAnd((int) var16[var7], 255) << 24);
            }
            var1[var2] = (Sprite) ((Object) new ArgbSprite(PasswordFieldStyle.field_A, MidiNoteMask.field_j, ConfirmedEmailAvailabilityValidator.field_s[var2], DropTargetWidgetContainer.field_K[var2], MidiNoteMask.field_m[var2], ArchiveRequest.field_p[var2], var17));
          }
        }
        SocketConnector.clearDecodedSpriteSheet((byte) 95);
        return var1;
    }

    final static void setLoginRequestToken(int param0, String param1) {
        try {
          AccountRequestState.field_e = param1;
          int var2_int = 111 / ((49 - param0) / 53);
        } catch (RuntimeException runtimeException) {
          throw WeightedObjectCache.wrapException((Throwable) ((Object) runtimeException), "uc.TA(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final void readCipheredBytes(int param0, byte[] param1, int param2, int param3) {
        int var5_int = 0;
        int fieldTemp$0 = 0;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var5 = null;
        int var6 = 0;
        var6 = Terraphoenix.field_V;
        try {
          for (var5_int = param0; var5_int < param2; var5_int++) {
            fieldTemp$0 = this.position;
            this.position = this.position + 1;
            param1[param3 + var5_int] = (byte)(this.payload[fieldTemp$0] - this.field_m.nextInt(112));
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_7_0 = var5;
          stackIn_7_1 = new StringBuilder().append("uc.UA(").append(param0).append(',');
          if (param1 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    final void setCipherSeed(int[] param0, int param1) {
        if (param1 != 16888) {
          return;
        }
        try {
          this.field_m = new IsaacCipher(param0);
        } catch (RuntimeException runtimeException) {
          throw WeightedObjectCache.wrapException((Throwable) ((Object) runtimeException), "uc.WA(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final void writeCipheredByte(int param0, int param1) {
        if (param0 != -17410) {
          return;
        }
        int fieldTemp$0 = this.position;
        this.position = this.position + 1;
        this.payload[fieldTemp$0] = (byte)(param1 + this.field_m.nextInt(65));
    }

    final void endBitAccess(int param0) {
        this.position = (this.field_o + 7) / param0;
    }

    BitPacketBuffer(byte[] param0) {
        super(param0);
    }

    BitPacketBuffer(int param0) {
        super(param0);
    }

    final int readCipheredByte(boolean param0) {
        if (param0) {
          return 72;
        }
        int fieldTemp$0 = this.position;
        this.position = this.position + 1;
        return this.payload[fieldTemp$0] - this.field_m.nextInt(116) & 255;
    }

    static {
        field_n = new QuickChatParameterType(8, 0, 4, 1);
        field_r = -1;
        field_p = new QuickChatParameterType(7, 0, 1, 1);
        field_q = "Create a free account to save your game.<br>Saved games can be continued from the title menu.<br><br><col=ff0000>If you do not save your game, your progress will be lost when you leave.";
    }
}
