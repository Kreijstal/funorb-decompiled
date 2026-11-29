/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LoadingStatusAndSavePackets {
    static volatile boolean field_c;
    static String field_b;
    static int field_a;

    final static void runClientStartupHook(int param0) {
        if (param0 != 0) {
          LoadingStatusAndSavePackets.runClientStartupHook(41);
        }
    }

    final static String getLoadingStatusMessage(boolean param0) {
        if (NameSuggestionsPanel.field_K < 2) {
          return AccountCreationResultPanel.field_Ab;
        }
        if (null != FieldValidationStatus.field_f) {
          if (!FieldValidationStatus.field_f.ensureIndexLoaded(-7957)) {
            return ClientTimingAndPlayback.field_f;
          }
          return LoopingSoundAndInputSupport.field_g;
        }
        if (!IntrusiveDeque.field_a.ensureIndexLoaded(-7957)) {
          return DraggableWidgetContainer.field_K;
        }
        if (!IntrusiveDeque.field_a.tryLoadGroupByName(5, "commonui")) {
          return TowerSceneRenderer.field_m + " - " + IntrusiveDeque.field_a.getGroupLoadPercentByName(112, "commonui") + "%";
        }
        if (!MatchingFieldValidator.field_p.ensureIndexLoaded(-7957)) {
          return NoticeAndArchiveSupport.field_a;
        }
        if (!param0) {
          field_b = (String) null;
        }
        if (!MatchingFieldValidator.field_p.tryLoadGroupByName(5, "commonui")) {
          return PasswordFieldRenderer.field_x + " - " + MatchingFieldValidator.field_p.getGroupLoadPercentByName(125, "commonui") + "%";
        }
        if (!FrameTimer.field_b.ensureIndexLoaded(-7957)) {
          return ProgressMessageDialog.field_qb;
        }
        if (!FrameTimer.field_b.tryLoadAllGroups((byte) 79)) {
          return LevelResultSubmission.field_l + " - " + FrameTimer.field_b.getArchiveLoadPercent(126) + "%";
        }
        return QuickChatPhrase.field_y;
    }

    public static void clearStaticReferences(byte param0) {
        field_b = null;
        if (param0 <= 92) {
          LoadingStatusAndSavePackets.runClientStartupHook(40);
        }
    }

    final static void writeSaveGameUpdatePacket(byte param0, int param1, SavedGameUpdate param2) {
        IsaacPacketBuffer var5 = null;
        int var4 = 0;
        try {
          var5 = TooltipAndWidgetTheme.field_s;
          var5.writeCipheredOpcode(25, param1);
          var5.position = var5.position + 1;
          var4 = var5.position;
          if (param0 < 11) {
            field_c = false;
          }
          var5.writeByte(1, (byte) 122);
          if (null == param2.field_i) {
            var5.writeByte(0, (byte) 122);
          } else {
            var5.writeByte(param2.field_i.length, (byte) 122);
            var5.writeBytes(param2.field_i.length, 0, param2.field_i, -16384);
          }
          var5.appendCrc32(var4, 14430);
          var5.position = var5.position - 4;
          param2.field_j = var5.readInt(67);
          var5.patchByteLength(var5.position - var4, -112);
        } catch (RuntimeException runtimeException) {
          throw LocalizedClientText.wrapException((Throwable) ((Object) runtimeException), "sa.A(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    final static int bitLength(byte param0, int param1) {
        int var2;
        var2 = 0;
        if (param1 < 0) {
          param1 = param1 >>> 16;
          var2 += 16;
        } else {
          if (param1 >= 65536) {
            param1 = param1 >>> 16;
            var2 += 16;
          }
        }
        if (param1 >= 256) {
          var2 += 8;
          param1 = param1 >>> 8;
        }
        if (param1 >= 16) {
          param1 = param1 >>> 4;
          var2 += 4;
        }
        if (param0 <= 59) {
          LoadingStatusAndSavePackets.getLoadingStatusMessage(true);
        }
        if (4 <= param1) {
          var2 += 2;
          param1 = param1 >>> 2;
        }
        if (param1 >= 1) {
          var2++;
          param1 = param1 >>> 1;
        }
        return var2 + param1;
    }

    static {
        field_c = false;
    }
}
