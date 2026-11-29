/*
 * Decompiled by CFR-JS 0.4.0.
 */
class MenuAndReconnectSupport extends DualLinkNode {
    static String field_i;

    final static void tickMenuAnimation(int param0) {
        int fieldTemp$0 = 0;
        int var3 = 0;
        int[] dupTemp$1 = null;
        int[] dupTemp$2 = null;
        int stackIn_17_0 = 0;
        int stackIn_20_0 = 0;
        RuntimeException decompiledCaughtException = null;
        int var1_int = 0;
        double var1_double = 0.0;
        RuntimeException var1 = null;
        int var2 = 0;
        int var4 = 0;
        var4 = MonkeyPuzzle2.field_F ? 1 : 0;
        try {
          fieldTemp$0 = DiskArchiveRequest.field_r;
          DiskArchiveRequest.field_r = DiskArchiveRequest.field_r + 1;
          if ((3 & fieldTemp$0) == 0) {
            MenuAnimationAndBitSupport.field_a = MenuAnimationAndBitSupport.field_a + 1;
            if (5 == MenuAnimationAndBitSupport.field_a) {
              MenuAnimationAndBitSupport.field_a = 0;
            }
            NetworkArchiveRequest.field_r = NetworkArchiveRequest.field_r + 1;
            if (NetworkArchiveRequest.field_r == 5) {
              NetworkArchiveRequest.field_r = 0;
            }
          }
          ClientException.field_e = ClientException.field_e + 6;
          ChatMessage.field_a = ChatMessage.field_a + 1;
          DomainValidationAndNoticeSupport.field_b = DomainValidationAndNoticeSupport.field_b + 6;
          if (60 < ChatMessage.field_a) {
            ChatMessage.field_a = 60;
          }
          if ((!(HighscoreAndArchiveState.field_d >= 1300) ||
            !(HighscoreAndArchiveState.field_d <= 1800)) &&
            (TooltipAndWidgetTheme.field_j == 0 &&
            Math.random() > 0.99)) {
            stackIn_17_0 = (480 >= DomainValidationAndNoticeSupport.field_b) ? 0 : 1;
            var1_int = stackIn_17_0;
            stackIn_20_0 = (ClientException.field_e <= 480) ? 0 : 1;
            var2 = stackIn_20_0;
            if (var1_int != 0 &&
              var2 != 0) {
              if (Math.random() >= 0.5) {
                var1_int = 0;
              } else {
                var2 = 0;
              }
            }
            if (var2 != 0) {
              ClientException.field_e = -PasswordValidator.field_q[0].field_n;
            }
            if (var1_int != 0) {
              DomainValidationAndNoticeSupport.field_b = -PasswordValidator.field_q[0].field_n;
            }
          }
          HighscoreAndArchiveState.field_d = HighscoreAndArchiveState.field_d + 2;
          if (HighscoreAndArchiveState.field_d > 2000) {
            HighscoreAndArchiveState.field_d = 0;
          }
          if (param0 < 15) {
            field_i = (String) null;
          }
          var1_double = Math.random();
          if (var1_double > 0.95) {
            if (var1_double > 0.975) {
              AccountServiceResult.playSoundEffect((byte) 127, AchievementNoticeAndErrorSupport.field_h[16]);
            } else {
              AccountServiceResult.playSoundEffect((byte) -23, AchievementNoticeAndErrorSupport.field_h[17]);
            }
          }
          if (0 == (HighscoreAndArchiveState.field_d & 3)) {
            if (HighscoreAndArchiveState.field_d > 1300 &&
              HighscoreAndArchiveState.field_d < 1800) {
              if (HighscoreAndArchiveState.field_d < 1305) {
                AccountServiceResult.playSoundEffect((byte) 124, AchievementNoticeAndErrorSupport.field_h[15]);
              }
              if (!(TooltipAndWidgetTheme.field_j >= 200)) {
                PasswordFieldPainter.field_x[TooltipAndWidgetTheme.field_j][0] = ClientClockAndRandomSupport.nextBoundedRandomInt((byte) 104, 640);
                PasswordFieldPainter.field_x[TooltipAndWidgetTheme.field_j][1] = ClientClockAndRandomSupport.nextBoundedRandomInt((byte) -100, 480);
                TooltipAndWidgetTheme.field_j = TooltipAndWidgetTheme.field_j + 1;
              }
            } else {
              if (TooltipAndWidgetTheme.field_j > 0) {
                TooltipAndWidgetTheme.field_j = TooltipAndWidgetTheme.field_j - 1;
              }
            }
            for (var3 = 0; var3 < TooltipAndWidgetTheme.field_j; var3++) {
              dupTemp$1 = PasswordFieldPainter.field_x[var3];
              dupTemp$1[0] = dupTemp$1[0] + (ClientClockAndRandomSupport.nextBoundedRandomInt((byte) -122, 3) - 1);
              dupTemp$2 = PasswordFieldPainter.field_x[var3];
              dupTemp$2[1] = dupTemp$2[1] + 2;
            }
            return;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) var1), "vb.F(" + param0 + ')');
        }
    }

    final static void resetTooltipState(int param0) {
        DropTargetWidgetContainer.field_G = -1;
        if (param0 < 65) {
          MenuAndReconnectSupport.tickMenuAnimation(-26);
          ClientClockAndRandomSupport.field_b = null;
          ByteStorage.field_a = 0;
          ByteArrayPoolSupport.field_a = -1;
          ClientRasterAndVectorSupport.field_b = false;
          return;
        }
        ClientClockAndRandomSupport.field_b = null;
        ByteStorage.field_a = 0;
        ByteArrayPoolSupport.field_a = -1;
        ClientRasterAndVectorSupport.field_b = false;
    }

    final static void writeProgressQueryPacket(int param0, PendingIntegerArrayRead param1, boolean param2) {
        GamePacketBuffer var3 = null;
        try {
          var3 = SectorCacheStore.field_c;
          var3.writeCipheredByte(param2, param0);
          var3.writeByte(2, -49152);
          var3.writeByte(0, -49152);
          var3.writeByte(param1.field_e, -49152);
        } catch (RuntimeException runtimeException) {
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) runtimeException), "vb.H(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ')');
        }
    }

    MenuAndReconnectSupport() {
    }

    final static int alignLengthToEightBytes(int param0, int param1) {
        int var2 = 0;
        if (param0 <= 62) {
          return 28;
        }
        if (0 != (7 & param1)) {
          var2 = -(param1 & 7) + 8;
        }
        int var3 = param1 + var2;
        return var3;
    }

    public static void clearDeclaredStaticReferences(int param0) {
        int var1 = -105 % ((param0 - 14) / 34);
        field_i = null;
    }

    final static void showReconnectLoginForm(byte param0) {
        String var1 = null;
        String var1Lifetime1;
        if (!LoginCredentialKind.field_a) {
          throw new IllegalStateException();
        }
        if (null != ShortValueWriteRequest.field_f) {
          ShortValueWriteRequest.field_f.closeDialog((byte) -75);
          var1 = DebouncedFieldValidator.getReconnectAccountIdentifier(0);
          NoticeAndStartupArtwork.field_e = new LoginPanel(var1, (String) null, true, false, false);
          if (param0 == 28) {
            VineParticle.field_j.showDialog((byte) -54, StripedProgressWidget.field_C);
            StripedProgressWidget.field_C.replaceContent((byte) 119, NoticeAndStartupArtwork.field_e);
            StripedProgressWidget.field_C.finishResize(-21);
            return;
          }
          field_i = (String) null;
          VineParticle.field_j.showDialog((byte) -54, StripedProgressWidget.field_C);
          StripedProgressWidget.field_C.replaceContent((byte) 119, NoticeAndStartupArtwork.field_e);
          StripedProgressWidget.field_C.finishResize(-21);
          return;
        }
        var1Lifetime1 = DebouncedFieldValidator.getReconnectAccountIdentifier(0);
        NoticeAndStartupArtwork.field_e = new LoginPanel(var1Lifetime1, (String) null, true, false, false);
        if (param0 != 28) {
          field_i = (String) null;
          VineParticle.field_j.showDialog((byte) -54, StripedProgressWidget.field_C);
          StripedProgressWidget.field_C.replaceContent((byte) 119, NoticeAndStartupArtwork.field_e);
          StripedProgressWidget.field_C.finishResize(-21);
          return;
        }
        VineParticle.field_j.showDialog((byte) -54, StripedProgressWidget.field_C);
        StripedProgressWidget.field_C.replaceContent((byte) 119, NoticeAndStartupArtwork.field_e);
        StripedProgressWidget.field_C.finishResize(-21);
    }

    final static boolean isDisplayNameCharacterAllowed(byte param0, char param1) {
        if (Character.isISOControl(param1)) {
          return false;
        }
        if (AgeValidator.isAsciiLetterOrDigit(false, param1)) {
          return true;
        }
        if (param1 == 45) {
          return true;
        }
        if (160 == param1) {
          return true;
        }
        if (32 == param1) {
          return true;
        }
        if (param1 == 95) {
          return true;
        }
        if (param0 >= 109) {
          return false;
        }
        return true;
    }

    static {
        field_i = "Waiting for graphics";
    }
}
