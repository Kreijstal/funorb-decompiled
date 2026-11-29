/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class DialogFadePhase {
    static String field_c;
    static LoginMethodCode field_a;
    static String field_e;
    static String field_d;
    static String field_b;
    static String field_f;

    public final String toString() {
        throw new IllegalStateException();
    }

    public static void clearSessionPacketStatics(int param0) {
        field_f = null;
        field_d = null;
        field_a = null;
        field_c = null;
        field_e = null;
        field_b = null;
        if (param0 != 0) {
          int[] var2 = (int[]) null;
          DialogFadePhase.pollIncomingGamePacket(26, (int[]) null);
        }
    }

    final static boolean pollIncomingGamePacket(int param0, int[] param1) {
        int var5_int = 0;
        int var6 = 0;
        RuntimeException stackIn_40_0 = null;
        StringBuilder stackIn_40_1 = null;
        String stackIn_41_2 = null;
        RuntimeException decompiledCaughtException = null;
        long var2_long = 0L;
        RuntimeException var2 = null;
        DelayedGamePacket var4_ref_ra = null;
        int var4 = 0;
        DelayedGamePacket var5 = null;
        int var7 = 0;
        var7 = Terraphoenix.field_V;
        try {
          if (EquipmentCatalog.field_g != GameScoreAndAchievements.field_a) {
            return false;
          }
          var2_long = BrowserCookieSupport.correctedCurrentTimeMillis(param0 ^ -1491051318);
          if (GameApplet.field_d != 0 &&
            AccountDetailsValidation.field_d < 0) {
            var4_ref_ra = (DelayedGamePacket) (NameSuggestionsPanel.field_F.beginBackward(9272));
            if (var4_ref_ra != null &&
              var4_ref_ra.field_o < var2_long) {
              var4_ref_ra.unlink((byte) 12);
              IncomingPacketState.field_d = var4_ref_ra.field_k.length;
              LevelEditor.field_j.position = 0;
              for (var5_int = 0; var5_int < IncomingPacketState.field_d; var5_int++) {
                LevelEditor.field_j.payload[var5_int] = var4_ref_ra.field_k[var5_int];
              }
              WeightedCacheEntry.field_r = ReflectionCheckRequest.field_n;
              ReflectionCheckRequest.field_n = BitPacketBuffer.field_r;
              BitPacketBuffer.field_r = WeightedObjectCache.field_b;
              WeightedObjectCache.field_b = var4_ref_ra.field_n;
              return true;
            }
          }
          if (param0 != -1491050718) {
            field_a = (LoginMethodCode) null;
          }
          while (true) {
            if (AccountDetailsValidation.field_d < 0) {
              LevelEditor.field_j.position = 0;
              if (!FrameTimer.tryReadGameConnectionBytes(-125, 1)) {
                return false;
              }
              AccountDetailsValidation.field_d = LevelEditor.field_j.readCipheredByte(false);
              LevelEditor.field_j.position = 0;
              IncomingPacketState.field_d = param1[AccountDetailsValidation.field_d];
            }
            if (!LoginMethodCode.pollLengthPrefixedGamePacket((byte) -43)) {
              return false;
            }
            if (GameApplet.field_d == 0) {
              WeightedCacheEntry.field_r = ReflectionCheckRequest.field_n;
              ReflectionCheckRequest.field_n = BitPacketBuffer.field_r;
              BitPacketBuffer.field_r = WeightedObjectCache.field_b;
              WeightedObjectCache.field_b = AccountDetailsValidation.field_d;
              AccountDetailsValidation.field_d = -1;
              return true;
            }
            var4 = GameApplet.field_d;
            if (CachedArchiveSource.field_u != 0.0) {
              var4 = (int)((double)var4 + LabeledWidgetContainer.field_H.nextGaussian() * CachedArchiveSource.field_u);
              if (var4 < 0) {
                var4 = 0;
              }
            }
            var5 = new DelayedGamePacket(var2_long + (long)var4, AccountDetailsValidation.field_d, new byte[IncomingPacketState.field_d]);
            for (var6 = 0; IncomingPacketState.field_d > var6; var6++) {
              var5.field_k[var6] = LevelEditor.field_j.payload[var6];
            }
            NameSuggestionsPanel.field_F.addFirst(var5, param0 ^ 1491066943);
            AccountDetailsValidation.field_d = -1;
          }
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_40_0 = var2;
          stackIn_40_1 = new StringBuilder().append("rj.D(").append(param0).append(',');
          if (param1 == null) {
            stackIn_41_2 = "null";
          } else {
            stackIn_41_2 = "{...}";
          }
          throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_40_0), ((StringBuilder) (Object) stackIn_40_1).append(stackIn_41_2).append(')').toString());
        }
    }

    final static void readIntegerRecordResponse(int param0) {
        int var7 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        int var2 = 0;
        int var3 = 0;
        IntegerRecordRequest var4 = null;
        int var4_int = 0;
        int var5 = 0;
        ProgressSubmission var5_ref_vi = null;
        int[] var6 = null;
        int var8 = 0;
        int[] var9 = null;
        BitPacketBuffer var10 = null;
        int[] var11 = null;
        int[] var12 = null;
        var8 = Terraphoenix.field_V;
        try {
          var10 = LevelEditor.field_j;
          var2 = var10.readUnsignedByte(-16384);
          var3 = var10.readUnsignedByte(-16384);
          if (param0 < 72) {
            var9 = (int[]) null;
            DialogFadePhase.pollIncomingGamePacket(-113, (int[]) null);
          }
          if (0 == var2) {
            var4 = (IntegerRecordRequest) (SquadMemberProfile.field_r.beginBackward(9272));
            if (var4 == null) {
              WidgetContainer.closeAccountConnection(-17464);
              return;
            }
            var5 = IncomingPacketState.field_d - var10.position;
            var12 = var4.field_i;
            var11 = var12;
            var6 = var11;
            if (var12.length << 2 < var5) {
              var5 = var12.length << 2;
            }
            for (var7 = 0; var5 > var7; var7++) {
              var6[var7 >> 2] = var6[var7 >> 2] + (var10.readUnsignedByte(-16384) << (AppletAndClientServices.bitwiseAnd(3, var7) << 8));
            }
            var4.unlink((byte) 12);
            return;
          }
          if (var2 == 1) {
            var4_int = var10.readSignedSmart((byte) 118);
            var5_ref_vi = (ProgressSubmission) (AccountServiceResult.field_g.beginBackward(9272));
            while (var5_ref_vi != null) {
              if (var3 != var5_ref_vi.field_l ||
                var5_ref_vi.field_s != var4_int) {
                var5_ref_vi = (ProgressSubmission) (AccountServiceResult.field_g.nextBackward((byte) -119));
                continue;
              }
              break;
            }
            if (var5_ref_vi == null) {
              WidgetContainer.closeAccountConnection(-17464);
              return;
            }
            var5_ref_vi.unlink((byte) 12);
            return;
          }
          WidgetStyleLayer.reportClientError((Throwable) null, "LR1: " + BattleUnit.formatInboundPacketDiagnostic(-15465), 67);
          WidgetContainer.closeAccountConnection(-17464);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw WeightedObjectCache.wrapException((Throwable) ((Object) var1), "rj.A(" + param0 + ')');
        }
    }

    final static void writeIntegerRecordRequest(int param0, int param1, IntegerRecordRequest param2) {
        BitPacketBuffer var3 = null;
        try {
          var3 = TextFieldValidator.field_l;
          var3.writeCipheredByte(-17410, param0);
          var3.writeByte(2, -106);
          var3.writeByte(0, -119);
          if (param1 >= -117) {
            field_f = (String) null;
          }
          var3.writeByte(param2.field_j, 12);
        } catch (RuntimeException runtimeException) {
          throw WeightedObjectCache.wrapException((Throwable) ((Object) runtimeException), "rj.B(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_c = "Exit debriefing without saving";
        field_e = "Continue";
        field_d = "Saved games can be continued from the main menu.<br>  You can only have one saved game.";
        field_a = new LoginMethodCode(3);
        field_f = "No route";
        field_b = "    Stairs";
    }
}
