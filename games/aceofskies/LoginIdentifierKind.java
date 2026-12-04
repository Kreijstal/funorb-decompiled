/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LoginIdentifierKind {
    private String field_b;
    static SpriteData[] brassFrameSpriteData;
    static Sprite[] field_c;

    public static void clearStaticReferences(boolean param0) {
        brassFrameSpriteData = null;
        if (param0) {
          LoginIdentifierKind.clearStaticReferences(false);
        }
        field_c = null;
    }

    public final String toString() {
        throw new IllegalStateException();
    }

    LoginIdentifierKind(String param0) {
        try {
          this.field_b = param0;
        } catch (RuntimeException runtimeException) {
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "gu.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    final static void readRankingResponse(int param0) {
        Object var3 = null;
        int var12 = AceOfSkies.obfuscationControl ? 1 : 0;
        try {
          CipherPacketBuffer var15 = IntKeyLookup.incomingPacket;
          int var2 = var15.readUnsignedByte(param0 - 90);
          FullscreenUnavailableAndAccountState var3_ref = (FullscreenUnavailableAndAccountState) (IntrusiveDequeCursor.field_b.first(268435455));
          while (var3_ref != null) {
            if (~var2 != ~var3_ref.field_l) {
              var3_ref = (FullscreenUnavailableAndAccountState) (IntrusiveDequeCursor.field_b.next((byte) 103));
              continue;
            }
            break;
          }
          if (param0 != 4) {
            ResourceArchive var13 = (ResourceArchive) null;
            LoginIdentifierKind.loadMusicPatch(-24, (ResourceArchive) null, -121);
          }
          if (var3_ref == null) {
            ClientTimingAndSocketCleanupState.closeGameSocket(true);
            return;
          }
          int var4 = var15.readUnsignedByte(param0 + 117);
          if (var4 != 0) {
            int var5 = var3_ref.field_f;
            SoftCacheReference.field_t[0] = PasswordEmailWarningState.playerDisplayName;
            for (int var6_int = 1; var6_int < var4; var6_int++) {
              SoftCacheReference.field_t[var6_int] = var15.readNullTerminatedText(-17883);
            }
            ProceduralTextureNode.ensureRankingWorkspace(var4, var5, 2);
            for (int var6_intLifetime1 = 0; var4 > var6_intLifetime1; var6_intLifetime1++) {
              LegacyOpenGlTexture1D.readPackedScoreRow(965924047, var15);
              if (var6_intLifetime1 != 0) {
                FlightBody.appendRankingRow(BoundedRandomAccessFile.field_c, var6_intLifetime1, 54, OpenGlAffineTransform.field_o, AccountResultAndClientResetState.field_a, HighscoreNameEntry.field_b);
              } else {
                FlightBody.appendRankingRow(BoundedRandomAccessFile.field_c, var6_intLifetime1, 56, OpenGlAffineTransform.field_o, AccountResultAndClientResetState.field_a, HighscoreNameEntry.field_b);
              }
            }
            Bullet.sortAndLimitRankingRows(var5, true);
            String[][] var6 = new String[2][var5];
            int[][] var19 = new int[2][var5 * 4];
            int var8 = DiskArchiveRequest.field_w;
            int var9 = 0;
            int var10 = 0;
            while (var9 < var8) {
              int var11 = WidgetMenuEntryAndDisplayState.field_d[var9];
              var6[0][var10] = SoftCacheReference.field_t[var11];
              var19[0][var10 * 4] = DualLinkDequeIterator.field_c[var11];
              var19[0][1 + var10 * 4] = DraggableWidgetContainer.field_C[var11];
              var19[0][var10 * 4 + 2] = TurbulenceNoiseVolume.field_p[var11];
              var19[0][3 + 4 * var10] = AgeAndCancelLabels.field_c[var11];
              if (OpenGlVolumeTextureData.isCurrentPlayerName(SoftCacheReference.field_t[var11], (byte) -6) &&
                TurbulenceNoiseVolume.field_p[var11] + (DraggableWidgetContainer.field_C[var11] + AgeAndCancelLabels.field_c[var11]) == 0) {
                var6[0][var10] = null;
                var10--;
              }
              var10++;
              var9++;
            }
            int var9Lifetime1 = 0;
            int var14 = 0;
            int var10Lifetime1 = var14;
            while (var8 > var9Lifetime1) {
              int var11Lifetime1 = WidgetMenuEntryAndDisplayState.field_d[var9Lifetime1 + var5];
              var6[1][var14] = SoftCacheReference.field_t[var11Lifetime1];
              var19[1][var14 * 4] = DualLinkDequeIterator.field_c[var11Lifetime1];
              var19[1][var14 * 4 + 1] = DraggableWidgetContainer.field_C[var11Lifetime1];
              var19[1][2 + var14 * 4] = TurbulenceNoiseVolume.field_p[var11Lifetime1];
              var19[1][3 + var14 * 4] = AgeAndCancelLabels.field_c[var11Lifetime1];
              if (OpenGlVolumeTextureData.isCurrentPlayerName(SoftCacheReference.field_t[var11Lifetime1], (byte) -6) &&
                DraggableWidgetContainer.field_C[var11Lifetime1] + TurbulenceNoiseVolume.field_p[var11Lifetime1] + AgeAndCancelLabels.field_c[var11Lifetime1] == 0) {
                var6[1][var14] = null;
                var14--;
              }
              var9Lifetime1++;
              var14++;
            }
          }
          var3_ref.unlink(param0 - 128);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var1 = decompiledCaughtException;
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) var1), "gu.A(" + param0 + ')');
        }
    }

    final boolean matchesLoginIdentifierToken(int param0, String param1) {
        String stackIn_7_2 = null;
        try {
          if (param0 != 4) {
            field_c = (Sprite[]) null;
          }
          boolean stackIn_3_0 = this.field_b.equals(param1);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var3 = decompiledCaughtException;
          RuntimeException stackIn_6_0 = var3;
          StringBuilder stackIn_6_1 = new StringBuilder().append("gu.D(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    final static InstrumentPatch loadMusicPatch(int param0, ResourceArchive param1, int param2) {
        String stackIn_10_2 = null;
        try {
          byte[] var4 = param1.getFlatFile(param0, -2);
          byte[] var3 = var4;
          if (var4 == null) {
            Object stackIn_2_0 = null;
            return (InstrumentPatch) (stackIn_2_0);
          }
          if (param2 != 16652) {
            brassFrameSpriteData = (SpriteData[]) null;
          }
          InstrumentPatch stackIn_6_0 = new InstrumentPatch(var4);
          return stackIn_6_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var3_ref = decompiledCaughtException;
          RuntimeException stackIn_9_0 = var3_ref;
          StringBuilder stackIn_9_1 = new StringBuilder().append("gu.E(").append(param0).append(',');
          if (param1 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param2).append(')').toString());
        }
    }

    final void rememberLoginMethod(java.applet.Applet param0, byte param1) {
        try {
          CrossfadingMidiPcmStream.writeBrowserCookie("jagex-last-login-method", this.field_b, 31536000L, param0, 0);
          int var3_int = 79 / ((param1 - 77) / 44);
        } catch (RuntimeException runtimeException) {
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "gu.B(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    static {
    }
}
