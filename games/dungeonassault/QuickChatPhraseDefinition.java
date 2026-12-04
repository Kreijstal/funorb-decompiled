/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class QuickChatPhraseDefinition extends DualLinkNode {
    int[] field_D;
    static String field_w;
    static int field_y;
    static boolean field_A;
    static String[] field_C;
    private String[] field_z;
    static IndexedSprite[] field_v;
    private int[][] field_B;
    static String field_x;
    private int[] field_E;

    public static void clearQuickChatPhraseStatics(byte param0) {
        if (param0 < 83) {
          QuickChatPhraseDefinition.resetFrameTimingHistory(-70);
        }
        field_w = null;
        field_C = null;
        field_v = null;
        field_x = null;
    }

    final static void resetFrameTimingHistory(int param0) {
        int var1_int = 0;
        int var2 = DungeonAssault.field_K;
        int var1_intLifetime1;
        try {
          DungeonSoundEffectPlayback.field_o.resetTiming(-92);
          for (var1_int = 0; var1_int < 32; var1_int++) {
            SecondaryNodeDequeIterator.field_b[var1_int] = 0L;
          }
          for (var1_intLifetime1 = 0; var1_intLifetime1 < 32; var1_intLifetime1++) {
            IconLabelTooltip.field_g[var1_intLifetime1] = 0L;
          }
          ProgressMessageDialog.field_Kb = param0;
        } catch (RuntimeException runtimeException) {
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) runtimeException), "nf.M(" + param0 + ')');
        }
    }

    final String getQuickChatPhrasePreview(byte param0) {
        int var3 = 0;
        StringBuilder discarded$1 = null;
        StringBuilder discarded$2 = null;
        int var4 = DungeonAssault.field_K;
        StringBuilder var6 = new StringBuilder(80);
        StringBuilder var2 = var6;
        if (this.field_z == null) {
          return "";
        }
        if (param0 >= -65) {
          CharSequence[] var5 = (CharSequence[]) null;
          QuickChatPhraseDefinition.joinCharSequences((CharSequence[]) null, (byte) 85);
        }
        StringBuilder discarded$0 = var6.append(this.field_z[0]);
        for (var3 = 1; this.field_z.length > var3; var3++) {
          discarded$1 = var2.append("...");
          discarded$2 = var6.append(this.field_z[var3]);
        }
        return var2.toString();
    }

    final void decodeQuickChatPhrase(PacketBuffer param0, int param1) {
        int var3_int = 0;
        int var4 = 0;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3 = null;
        var4 = DungeonAssault.field_K;
        try {
          if (param1 != -1) {
            return;
          }
          while (true) {
            var3_int = param0.readUnsignedByte(true);
            if (var3_int == 0) {
              return;
            }
            this.decodeQuickChatPhraseField(param0, 32768, var3_int);
          }
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_8_0 = var3;
          stackIn_8_1 = new StringBuilder().append("nf.E(");
          if (param0 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param1).append(')').toString());
        }
    }

    final void markLinkedQuickChatPhrasesGlobal(byte param0) {
        int var2 = 0;
        int var3 = DungeonAssault.field_K;
        if (param0 > -4) {
          field_w = (String) null;
        }
        if (this.field_D != null) {
          for (var2 = 0; var2 < this.field_D.length; var2++) {
            this.field_D[var2] = ClientSoundAndTextSupport.bitwiseOr(this.field_D[var2], 32768);
          }
        }
    }

    final static int[] getConnectedNeighbourRooms(PackedBitSet param0, int param1, byte param2) {
        int incrementValue$0 = 0;
        int incrementValue$1 = 0;
        int incrementValue$2 = 0;
        int incrementValue$3 = 0;
        int var5 = 0;
        int[] stackIn_19_0 = null;
        RuntimeException stackIn_22_0 = null;
        StringBuilder stackIn_22_1 = null;
        String stackIn_23_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var3_int = 0;
        RuntimeException var3 = null;
        int[] var4 = null;
        int var6 = 0;
        int var7 = 0;
        var7 = DungeonAssault.field_K;
        try {
          var3_int = 0;
          if (param1 % 7 != 0 &&
            param0.isBitSet(-(param1 / 7) + (-1 + param1), (byte) 103)) {
            incrementValue$0 = var3_int;
            var3_int++;
            GuestPlayConfirmationForm.field_S[incrementValue$0] = -1 + param1;
          }
          if (param1 > 6 &&
            param0.isBitSet(param1 + 35, (byte) 121)) {
            incrementValue$1 = var3_int;
            var3_int++;
            GuestPlayConfirmationForm.field_S[incrementValue$1] = -7 + param1;
          }
          if (param1 % 7 != 6 &&
            param0.isBitSet(param1 - param1 / 7, (byte) 86)) {
            incrementValue$2 = var3_int;
            var3_int++;
            GuestPlayConfirmationForm.field_S[incrementValue$2] = 1 + param1;
          }
          if (42 > param1 &&
            param0.isBitSet(param1 + 42, (byte) 86)) {
            incrementValue$3 = var3_int;
            var3_int++;
            GuestPlayConfirmationForm.field_S[incrementValue$3] = param1 + 7;
          }
          var4 = new int[var3_int];
          var6 = 51 / ((58 - param2) / 62);
          for (var5 = 0; var3_int > var5; var5++) {
            var4[var5] = GuestPlayConfirmationForm.field_S[var5];
          }
          stackIn_19_0 = var4;
          return stackIn_19_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_22_0 = var3;
          stackIn_22_1 = new StringBuilder().append("nf.C(");
          if (param0 == null) {
            stackIn_23_2 = "null";
          } else {
            stackIn_23_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_22_0), ((StringBuilder) (Object) stackIn_22_1).append(stackIn_23_2).append(',').append(param1).append(',').append(param2).append(')').toString());
        }
    }

    private final void decodeQuickChatPhraseField(PacketBuffer param0, int param1, int param2) {
        int[] array$0 = null;
        int var8 = 0;
        RuntimeException stackIn_23_0 = null;
        StringBuilder stackIn_23_1 = null;
        String stackIn_24_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var4_int = 0;
        RuntimeException var4 = null;
        int var5 = 0;
        int var6 = 0;
        QuickChatParameterType var7 = null;
        int var9 = 0;
        var9 = DungeonAssault.field_K;
        try {
          if (param2 == 1) {
            this.field_z = RaiderRecruitmentScreen.splitOnCharacter(97, '<', param0.readString(-117));
          } else {
            if (param2 == 2) {
              var4_int = param0.readUnsignedByte(true);
              this.field_D = new int[var4_int];
              for (var5 = 0; var4_int > var5; var5++) {
                this.field_D[var5] = param0.readUnsignedShort(0);
              }
            } else {
              if (param2 == 3) {
                var4_int = param0.readUnsignedByte(true);
                this.field_E = new int[var4_int];
                this.field_B = new int[var4_int][];
                for (var5 = 0; var5 < var4_int; var5++) {
                  var6 = param0.readUnsignedShort(0);
                  var7 = RaidPartySelectionState.findQuickChatParameterType(96, var6);
                  if (var7 != null) {
                    this.field_E[var5] = var6;
                    array$0 = new int[var7.field_a];
                    this.field_B[var5] = array$0;
                    for (var8 = 0; var8 < var7.field_a; var8++) {
                      this.field_B[var5][var8] = param0.readUnsignedShort(0);
                    }
                  }
                }
              } else {
                if (param2 != 4) {
                }
              }
            }
          }
          if (param1 != 32768) {
            this.markLinkedQuickChatPhrasesGlobal((byte) 59);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_23_0 = var4;
          stackIn_23_1 = new StringBuilder().append("nf.P(");
          if (param0 == null) {
            stackIn_24_2 = "null";
          } else {
            stackIn_24_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_23_0), ((StringBuilder) (Object) stackIn_23_1).append(stackIn_24_2).append(',').append(param1).append(',').append(param2).append(')').toString());
        }
    }

    final static void handleGameLoginResult(int param0, boolean param1, String param2) {
        int var3_int = 0;
        RuntimeException stackIn_27_0 = null;
        StringBuilder stackIn_27_1 = null;
        String stackIn_28_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3 = null;
        try {
          AgeValidator.field_s = false;
          LoginIdentifier.field_b = false;
          if (IntegerListNode.field_n != null &&
            IntegerListNode.field_n.field_T) {
            if (param0 == 8) {
              param0 = 2;
              if (!MenuScreen.field_t) {
                param2 = RaidPartySelectionDialog.field_s;
              } else {
                param2 = DungeonLocalizationResources.field_b;
              }
              LoginDialogState.field_e.setAccountAndClearPassword(-12349, DiskArchiveRequest.field_C);
            }
            var3_int = 1;
            if (10 == param0) {
              ClientSecureRandomState.openAccountNameSelection((byte) -61);
              var3_int = 0;
            }
            if (var3_int != 0) {
              if (AgeValidator.field_s) {
                param2 = StandardContentDialog.substituteIndexedPlaceholders(new String[]{param2}, DraggableWidgetContainer.field_G, 30496);
              }
              if (QueuedGameServiceRequest.field_l) {
                param2 = MusicPatch.field_t;
              }
              IntegerListNode.field_n.showResult(26889, param2, param0);
            }
            if (param0 != 256 &&
              param0 != 10 &&
              !MenuScreen.field_t) {
              LoginDialogState.field_e.clearCredentials(22377);
            }
          }
          if (!param1) {
            field_y = 105;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_27_0 = var3;
          stackIn_27_1 = new StringBuilder().append("nf.O(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_28_2 = "null";
          } else {
            stackIn_28_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_27_0), ((StringBuilder) (Object) stackIn_27_1).append(stackIn_28_2).append(')').toString());
        }
    }

    QuickChatPhraseDefinition() {
    }

    final static String joinCharSequences(CharSequence[] param0, byte param1) {
        int var2_int = 0;
        RuntimeException var2 = null;
        String stackIn_1_0 = null;
        RuntimeException stackIn_4_0 = null;
        StringBuilder stackIn_4_1 = null;
        String stackIn_5_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var2_int = 116 / ((param1 + 62) / 53);
          stackIn_1_0 = ConnectionStage.joinTextRange(0, 39, param0, param0.length);
          return stackIn_1_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_4_0 = var2;
          stackIn_4_1 = new StringBuilder().append("nf.N(");
          if (param0 == null) {
            stackIn_5_2 = "null";
          } else {
            stackIn_5_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_4_0), ((StringBuilder) (Object) stackIn_4_1).append(stackIn_5_2).append(',').append(param1).append(')').toString());
        }
    }

    static {
        field_C = new String[]{"Raiding", "Raiding a Dungeon.<br><br>At the centre of each dungeon is the <%highlight>hoard room</col>, where your rival Dragon sleeps upon his treasures. The dungeon can be entered at any of the four corner tiles.<br><br><%command>Select one of the highlighted entrances to begin your assault.</col>"};
        field_w = "<col=FF0000>Lethal</col>, even if abilities would prevent death.";
        field_x = "Sneak";
        field_y = -1;
    }
}
