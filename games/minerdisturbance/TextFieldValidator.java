/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class TextFieldValidator extends DebouncedFieldValidator implements TextFieldListener {
    private EditableTextField field_g;
    static long[] field_f;
    static long[][] field_h;
    static Sprite field_e;

    abstract MineHintAndSpriteState getValidationStatus(String param0, int param1);

    public static void clearTextValidatorSharedReferences(boolean param0) {
        try {
          field_f = null;
          field_h = (long[][]) null;
          field_e = null;
          if (param0) {
            field_f = (long[]) null;
          }
        } catch (RuntimeException runtimeException) {
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) runtimeException), "cb.N(" + param0 + ')');
        }
    }

    public final void onTextSubmitted(EditableTextField param0, int param1) {
        RuntimeException runtimeException = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 != -7802) {
            field_f = (long[]) null;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_6_0 = runtimeException;
          stackIn_6_1 = new StringBuilder().append("cb.J(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param1).append(')').toString());
        }
    }

    public final void onTextChanged(EditableTextField param0, int param1) {
        RuntimeException runtimeException = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          this.recordInputChange(-11);
          if (param1 != 60) {
            this.evaluateValidationStatus(false);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_6_0 = runtimeException;
          stackIn_6_1 = new StringBuilder().append("cb.L(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param1).append(')').toString());
        }
    }

    TextFieldValidator(EditableTextField param0) {
        RuntimeException runtimeException = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          this.field_g = param0;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_6_0 = runtimeException;
          stackIn_6_1 = new StringBuilder().append("cb.<init>(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    final static void handleContactRosterPacket(boolean param0) {
        int fieldTemp$1 = 0;
        int fieldTemp$0 = 0;
        int stackIn_12_0 = 0;
        SecondaryNodeHashTable stackIn_47_0 = null;
        long stackIn_47_1 = 0L;
        boolean stackIn_48_2 = false;
        ContactListEntry stackIn_63_0 = null;
        ContactListEntry stackIn_63_1 = null;
        int stackIn_63_2 = 0;
        RuntimeException decompiledCaughtException = null;
        CipherPacketBuffer var1 = null;
        RuntimeException var1_ref = null;
        int var2 = 0;
        Object var3 = null;
        int var3_int = 0;
        int var4 = 0;
        String var4_ref_String = null;
        String var5 = null;
        ContactListEntry var5_ref = null;
        ContactListEntry var6 = null;
        String var6_ref = null;
        ContactListEntry var7 = null;
        String var7_ref = null;
        int var8 = 0;
        Object var3Lifetime1;
        String var4_ref_StringLifetime1;
        var8 = MinerDisturbance.field_ab;
        try {
          var1 = IncomingGamePacketState.field_a;
          var2 = var1.readUnsignedByte((byte) -54);
          if (var2 == 0) {
            if (MineEditorShortcut.field_o == null) {
              MineEditorShortcut.field_o = new SecondaryNodeHashTable(128);
              SpriteAndAccountValidationState.field_c = 0;
            }
            stackIn_12_0 = (var1.readUnsignedByte((byte) -54) != 1) ? 0 : 1;
            var3_int = stackIn_12_0;
            var4_ref_String = var1.readString(param0);
            if (var3_int != 0) {
              var1.readString(false);
            }
            var5_ref = BoundedRandomAccessFile.findPrimaryContactByName((byte) -97, var4_ref_String);
            var6_ref = var1.readString(false);
            var7_ref = LoginPanel.normalizeAccountName(-95, (CharSequence) ((Object) var4_ref_String));
            if (null == var7_ref) {
              var7_ref = var4_ref_String;
            }
            if (var5_ref == null) {
              var5_ref = BoundedRandomAccessFile.findPrimaryContactByName((byte) 126, var6_ref);
              if (null != var5_ref) {
                MineEditorShortcut.field_o.put((long)var7_ref.hashCode(), true, var5_ref);
              }
            }
            if (null == var5_ref) {
              var5_ref = new ContactListEntry();
              MineEditorShortcut.field_o.put((long)var7_ref.hashCode(), true, var5_ref);
              fieldTemp$1 = SpriteAndAccountValidationState.field_c;
              SpriteAndAccountValidationState.field_c = SpriteAndAccountValidationState.field_c + 1;
              var5_ref.field_tb = fieldTemp$1;
              SecondaryNodeHashTable.field_c.addLast((byte) -93, var5_ref);
            }
            var5_ref.field_ob = var4_ref_String;
            return;
          }
          if (var2 != 1) {
            if (2 == var2) {
              if (1 == AccountTextSupport.field_g) {
                AccountTextSupport.field_g = 2;
              }
              return;
            }
            if (3 == var2) {
              if (AccountTextSupport.field_g == 2) {
                AccountTextSupport.field_g = 1;
              }
              return;
            }
            if (var2 != 4) {
              MidiPcmStream.reportClientError((Throwable) null, 1, "F1: " + ArchiveLoadRequirement.formatInboundPacketDebug((byte) 104));
              ClientConnectionSupport.closeGameConnection(-26);
              if (param0) {
                TextFieldValidator.getCachedAccountIdentifier((byte) 60);
              }
              return;
            }
            AccountTextSupport.field_g = 1;
            var3 = var1.readString(false);
            AccountRequestState.field_j = ((String) (var3)).intern();
            var4 = var1.readUnsignedByte((byte) -54);
            ArchiveIndex.decodePackedContactPreferences(var4, 2);
            return;
          }
          if (ClientConnectionState.field_a == null) {
            ClientConnectionState.field_a = new SecondaryNodeHashTable(128);
            FullscreenNoticeType.field_c = 0;
          }
          var3Lifetime1 = var1.readString(false);
          if (((String) (var3Lifetime1)).equals("")) {
            var3Lifetime1 = null;
          }
          var4_ref_StringLifetime1 = var1.readString(false);
          var5 = var1.readString(false);
          var6 = HighscoreAndContactSupport.findSecondaryContactByName(1, var4_ref_StringLifetime1);
          if (var6 == null) {
            var6 = HighscoreAndContactSupport.findSecondaryContactByName(1, var5);
            if (null != var6) {
              ClientConnectionState.field_a.put((long)LoginPanel.normalizeAccountName(-95, (CharSequence) ((Object) var4_ref_StringLifetime1)).hashCode(), true, var6);
            }
          }
          if (var6 == null) {
            var6 = new ContactListEntry();
            stackIn_47_0 = ClientConnectionState.field_a;
            stackIn_47_1 = (long)LoginPanel.normalizeAccountName(-95, (CharSequence) ((Object) var4_ref_StringLifetime1)).hashCode();
            stackIn_48_2 = !(param0);
            ((SecondaryNodeHashTable) (Object) stackIn_47_0).put(stackIn_47_1, stackIn_48_2, var6);
            fieldTemp$0 = FullscreenNoticeType.field_c;
            FullscreenNoticeType.field_c = FullscreenNoticeType.field_c + 1;
            var6.field_tb = fieldTemp$0;
            ContactListEntry.field_qb.addLast((byte) 122, var6);
          }
          if (var3Lifetime1 != null) {
            var3Lifetime1 = ((String) (var3Lifetime1)).intern();
          }
          var6.field_ob = var4_ref_StringLifetime1;
          var6.field_nb = (String) (var3Lifetime1);
          var6.unlink(34);
          var7 = (ContactListEntry) (ContactListEntry.field_qb.beginForward(82));
          scanLoop1: while (true) {
            boolean decompiledFrameRemainder0 = true;
            if (var7 != null) {
              stackIn_63_0 = var6;
              stackIn_63_1 = var7;
              stackIn_63_2 = -73;
              decompiledFrameRemainder0 = (var8 == 0);
              if ((decompiledFrameRemainder0) &&
                (DiskArchiveRequest.sortsAfterContact(stackIn_63_0, stackIn_63_1, stackIn_63_2))) {
                var7 = (ContactListEntry) (ContactListEntry.field_qb.nextForward((byte) 56));
                continue;
              }
            }
            if (decompiledFrameRemainder0) {
              if (var7 == null) {
                break scanLoop1;
              }
              stackIn_63_0 = var6;
              stackIn_63_1 = var7;
              stackIn_63_2 = -117;
            }
            AlphaWidgetContainer.insertAdjacentNodeWithIntGuard(stackIn_63_0, stackIn_63_1, stackIn_63_2);
            if (var8 == 0) {
              return;
            }
            break;
          }
          ContactListEntry.field_qb.addLast((byte) 114, var6);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1_ref = decompiledCaughtException;
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) var1_ref), "cb.H(" + param0 + ')');
        }
    }

    abstract String getValidationMessage(byte param0, String param1);

    public final boolean hasMissingInput(boolean param0) {
        RuntimeException var2 = null;
        boolean stackIn_10_0 = false;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0) {
            field_h = (long[][]) null;
          }
          stackIn_10_0 = (null == this.field_g.field_s) || (this.field_g.field_s.length() == 0);
          return stackIn_10_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) var2), "cb.M(" + param0 + ')');
        }
    }

    final MineHintAndSpriteState evaluateValidationStatus(boolean param0) {
        RuntimeException var2 = null;
        MineHintAndSpriteState stackIn_4_0 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0) {
            this.getValidationMessage((byte) -98, (String) null);
          }
          stackIn_4_0 = this.getValidationStatus(this.field_g.field_s, 5);
          return stackIn_4_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) var2), "cb.I(" + param0 + ')');
        }
    }

    final String evaluateValidationMessage(int param0) {
        String stackIn_1_0 = null;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        try {
          var2_int = -106 % ((-44 - param0) / 38);
          stackIn_1_0 = this.getValidationMessage((byte) -78, this.field_g.field_s);
          return stackIn_1_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) var2), "cb.F(" + param0 + ')');
        }
    }

    final static String getCachedAccountIdentifier(byte param0) {
        RuntimeException var1 = null;
        String stackIn_5_0 = null;
        String stackIn_7_0 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 > -18) {
            field_h = (long[][]) null;
          }
          if (CheckboxWidget.field_J != null) {
            stackIn_7_0 = CheckboxWidget.field_J;
            return stackIn_7_0;
          }
          stackIn_5_0 = "";
          return stackIn_5_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) var1), "cb.G(" + param0 + ')');
        }
    }

    static {
        int var14 = 0;
        int var0;
        int var1;
        long var2;
        long var4;
        long var6;
        long var8;
        long var10;
        long var12;
        long stackIn_6_0 = 0L;
        field_f = new long[11];
        field_h = new long[8][256];
        var0 = 0;
        scanLoop1: while (var0 < 256) {
          var1 = "ᠣ웨螸ŏ㚦틵祯酒悼鮎ꌌ笵ᷠퟂ⹋﹗ᕷ㟥鿰䫚壉⤊놠殅뵝ჴ쬾է䆋Ᵹ闘ﯮ籦\udd17䞞쨭뼇굚茳挂ꩱ젙䧙守騦㊰햀뻍㑈ｺ遟⁨᪮둔錢擱猒䀈쏬\udba1贽需켫皂혛떯橐䗳ワ㽕ꋪ斺⿀\ude1c﵍鉵ڊ닦ฟ拔ꢖ暈╙葲㥌幸㢌톥댡鰞䏇ﰄ写洍﫟縤㮫츑轎럫㲁铷뤓ⳓ쐃噄義⪻셓\udc0b鵬ㅴ겉ᓡᘺ椉炶탭챂颤⡜".charAt(var0 / 2);
          if ((1 & var0) == 0) {
            stackIn_6_0 = (long)(var1 >>> 8);
          } else {
            stackIn_6_0 = (long)(255 & var1);
          }
          var2 = stackIn_6_0;
          var4 = var2 << 1;
          if (var4 >= 256L) {
            var4 = var4 ^ 285L;
          }
          var6 = var4 << 1;
          if (var6 >= 256L) {
            var6 = var6 ^ 285L;
          }
          var8 = var2 ^ var6;
          var10 = var6 << 1;
          if (var10 >= 256L) {
            var10 = var10 ^ 285L;
          }
          var12 = var10 ^ var2;
          field_h[0][var0] = LoadingStatusDisplay.bitwiseOr(var12, LoadingStatusDisplay.bitwiseOr(LoadingStatusDisplay.bitwiseOr(LoadingStatusDisplay.bitwiseOr(LoadingStatusDisplay.bitwiseOr(var2 << 32, LoadingStatusDisplay.bitwiseOr(LoadingStatusDisplay.bitwiseOr(var2 << 48, var2 << 56), var6 << 40)), var10 << 24), var8 << 16), var4 << 8));
          for (var14 = 1; 8 > var14; var14++) {
            field_h[var14][var0] = LoadingStatusDisplay.bitwiseOr(field_h[var14 - 1][var0] >>> 8, field_h[var14 - 1][var0] << 56);
          }
          var0++;
        }
        field_f[0] = 0L;
        for (var0 = 1; var0 <= 10; var0++) {
          var1 = -8 + 8 * var0;
          field_f[var0] = PlaceWalrusEditorTool.bitwiseXor(PlaceWalrusEditorTool.bitwiseXor(MineEditorTools.bitwiseAnd(field_h[6][6 + var1], 65280L), PlaceWalrusEditorTool.bitwiseXor(PlaceWalrusEditorTool.bitwiseXor(MineEditorTools.bitwiseAnd(field_h[4][4 + var1], 4278190080L), PlaceWalrusEditorTool.bitwiseXor(PlaceWalrusEditorTool.bitwiseXor(PlaceWalrusEditorTool.bitwiseXor(MineEditorTools.bitwiseAnd(-72057594037927936L, field_h[0][var1]), MineEditorTools.bitwiseAnd(field_h[1][var1 + 1], 71776119061217280L)), MineEditorTools.bitwiseAnd(field_h[2][2 + var1], 280375465082880L)), MineEditorTools.bitwiseAnd(field_h[3][var1 + 3], 1095216660480L))), MineEditorTools.bitwiseAnd(16711680L, field_h[5][5 + var1]))), MineEditorTools.bitwiseAnd(255L, field_h[7][7 + var1]));
        }
    }
}
