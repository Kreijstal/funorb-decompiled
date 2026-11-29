/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

final class ArchiveAndClientRequestSupport {
    static int[] field_b;
    static IntrusiveDeque field_e;
    static String field_c;
    static String field_d;
    static IntrusiveDeque field_a;

    final static void queueAppletPageNavigation(int param0, String param1) {
        try {
          FullscreenAndSoundFactories.field_a = param1;
          if (param0 != 11207) {
            field_e = (IntrusiveDeque) null;
          }
          ReflectionCheckRequest.setPendingDialogAction(108, 12);
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) runtimeException), "mh.D(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final static EmailValidationError validateEmailDomain(String param0, int param1) {
        int var2_int = 0;
        RuntimeException var2 = null;
        String[] var3 = null;
        String[] var4 = null;
        int var5 = 0;
        String var6 = null;
        EmailValidationError var7 = null;
        int var8 = 0;
        EmailValidationError stackIn_3_0 = null;
        EmailValidationError stackIn_7_0 = null;
        EmailValidationError stackIn_10_0 = null;
        EmailValidationError stackIn_15_0 = null;
        EmailValidationError stackIn_18_0 = null;
        RuntimeException stackIn_21_0 = null;
        StringBuilder stackIn_21_1 = null;
        String stackIn_22_2 = null;
        RuntimeException decompiledCaughtException = null;
        var8 = Transmogrify.field_A ? 1 : 0;
        try {
          var2_int = param0.length();
          if (var2_int == 0) {
            stackIn_3_0 = UpdateServerConnector.field_a;
            return stackIn_3_0;
          }
          if (255 < var2_int) {
            stackIn_7_0 = StartupMenuSupport.field_d;
            return stackIn_7_0;
          }
          var3 = IterableNodeHashTable.splitStringOnCharacter((char)param1, param0, 0);
          if (var3.length < 2) {
            stackIn_10_0 = UpdateServerConnector.field_a;
            return stackIn_10_0;
          }
          var4 = var3;
          var5 = 0;
          while (true) {
            if (var5 >= var4.length) {
              stackIn_18_0 = AccountNameAndEmailValidation.checkNumericEmailDomainSuffix(false, var3[var3.length - 1]);
              return stackIn_18_0;
            }
            var6 = var4[var5];
            var7 = BufferedSocket.validateEmailDomainLabel(param1 - 46, var6);
            if (var7 == null) {
              var5++;
              continue;
            }
            break;
          }
          stackIn_15_0 = var7;
          return stackIn_15_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_21_0 = var2;
          stackIn_21_1 = new StringBuilder().append("mh.B(");
          if (param0 == null) {
            stackIn_22_2 = "null";
          } else {
            stackIn_22_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) stackIn_21_0), ((StringBuilder) (Object) stackIn_21_1).append(stackIn_22_2).append(',').append(param1).append(')').toString());
        }
    }

    final static void addRecentGameSession(int param0, GameSessionSummary param1) {
        int dupTemp$3 = 0;
        int dupTemp$0 = 0;
        int var3 = 0;
        int incrementValue$2 = 0;
        int fieldTemp$1 = 0;
        RuntimeException stackIn_25_0 = null;
        StringBuilder stackIn_25_1 = null;
        String stackIn_26_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var4 = 0;
        int var5 = 0;
        int var2_intLifetime1;
        int var2_intLifetime2;
        var5 = Transmogrify.field_A ? 1 : 0;
        try {
          for (var2_int = 0; var2_int < 3; var2_int++) {
            TextLineMetrics.field_d[var2_int] = 0;
          }
          for (var2_intLifetime1 = 0; EmailValidationError.field_b > var2_intLifetime1; var2_intLifetime1++) {
            if (~GameSubmissionSupport.field_a[var2_intLifetime1].field_i == ~param1.field_i) {
              dupTemp$3 = GameSubmissionSupport.field_a[var2_intLifetime1].getSessionRetentionCategory(true);
              TextLineMetrics.field_d[dupTemp$3] = TextLineMetrics.field_d[dupTemp$3] + 1;
            }
          }
          if (param0 != -27968) {
            field_b = (int[]) null;
          }
          dupTemp$0 = param1.getSessionRetentionCategory(true);
          TextLineMetrics.field_d[dupTemp$0] = TextLineMetrics.field_d[dupTemp$0] + 1;
          var2_intLifetime2 = 0;
          for (var3 = 0; EmailValidationError.field_b > var3; var3++) {
            boolean decompiledFrameRemainder0 = true;
            if (GameSubmissionSupport.field_a[var3].field_i == param1.field_i) {
              var4 = GameSubmissionSupport.field_a[var3].getSessionRetentionCategory(true);
              if (TextLineMetrics.field_d[var4] > LoginMethod.field_d) {
                TextLineMetrics.field_d[var4] = TextLineMetrics.field_d[var4] - 1;
                decompiledFrameRemainder0 = false;
              }
            }
            if (decompiledFrameRemainder0) {
              incrementValue$2 = var2_intLifetime2;
              var2_intLifetime2++;
              GameSubmissionSupport.field_a[incrementValue$2] = GameSubmissionSupport.field_a[var3];
            }
          }
          EmailValidationError.field_b = var2_intLifetime2;
          fieldTemp$1 = EmailValidationError.field_b;
          EmailValidationError.field_b = EmailValidationError.field_b + 1;
          GameSubmissionSupport.field_a[fieldTemp$1] = param1;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_25_0 = var2;
          stackIn_25_1 = new StringBuilder().append("mh.C(").append(param0).append(',');
          if (param1 == null) {
            stackIn_26_2 = "null";
          } else {
            stackIn_26_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) stackIn_25_0), ((StringBuilder) (Object) stackIn_25_1).append(stackIn_26_2).append(')').toString());
        }
    }

    final static String getStartupLoadingMessage(int param0) {
        if (!(ResizableModalDialog.field_L >= 2)) {
          return PasswordLengthAndByteBuckets.field_a;
        }
        if (null != LoginFieldValue.field_a) {
          if (!LoginFieldValue.field_a.ensureIndexLoaded((byte) -118)) {
            return ByteStorage.field_c;
          }
          return SoundPlaybackNode.field_h;
        }
        if (!RasterBuffer.field_c.ensureIndexLoaded((byte) -124)) {
          return GameMenuScreen.field_a;
        }
        if (!RasterBuffer.field_c.tryLoadGroupByName((byte) 120, "commonui")) {
          return AccountAndGraphicsLoadingResources.field_f + " - " + RasterBuffer.field_c.getGroupLoadPercentByName(0, "commonui") + "%";
        }
        if (param0 <= 75) {
          return (String) null;
        }
        if (!CheckboxRenderer.field_e.ensureIndexLoaded((byte) -121)) {
          return ByteStorage.field_a;
        }
        if (!CheckboxRenderer.field_e.tryLoadGroupByName((byte) 120, "commonui")) {
          return ClientAppletAndStartupResources.field_c + " - " + CheckboxRenderer.field_e.getGroupLoadPercentByName(0, "commonui") + "%";
        }
        if (!DelayedPcmStream.field_n.ensureIndexLoaded((byte) -123)) {
          return UpdateHandshakeAndSpriteResources.field_a;
        }
        if (!DelayedPcmStream.field_n.tryLoadAllGroups(32031)) {
          return LoadingLabelAndScreenOptionIcons.field_b + " - " + DelayedPcmStream.field_n.getArchiveLoadPercent(-22884) + "%";
        }
        return field_d;
    }

    final static ResourceArchive openCachedArchive(int param0, boolean param1, boolean param2, boolean param3, int param4, int param5) {
        try {
          Object var6 = null;
          Object var7 = null;
          CachedArchiveSource var8 = null;
          ResourceArchive stackIn_15_0 = null;
          Throwable decompiledCaughtException = null;
          if (param0 != -26159) {
            return (ResourceArchive) null;
          }
          try {
            var6 = null;
            if (null != MouseInputHandler.field_a.field_b) {
              LoginCredentials.field_b = new BufferedRandomAccessFile(MouseInputHandler.field_a.field_b, 5200, 0);
              MouseInputHandler.field_a.field_b = null;
              var6 = new SectorCacheStore(255, LoginCredentials.field_b, new BufferedRandomAccessFile(MouseInputHandler.field_a.field_h, 12000, 0), 2097152);
            }
            var7 = null;
            if (LoginCredentials.field_b != null) {
              if (null == PacketBuffer.field_m) {
                PacketBuffer.field_m = new BufferedRandomAccessFile[MouseInputHandler.field_a.field_s.length];
              }
              if (PacketBuffer.field_m[param5] == null) {
                PacketBuffer.field_m[param5] = new BufferedRandomAccessFile(MouseInputHandler.field_a.field_s[param5], 12000, 0);
                MouseInputHandler.field_a.field_s[param5] = null;
              }
              var7 = new SectorCacheStore(param5, LoginCredentials.field_b, PacketBuffer.field_m[param5], 2097152);
            }
            var8 = BufferedRandomAccessFile.field_j.getOrCreateArchiveSource(param5, param3, 24108, (SectorCacheStore) (var6), (SectorCacheStore) (var7));
            if (param1) {
              var8.prefetchAllGroups(true);
            }
            stackIn_15_0 = new ResourceArchive(var8, param2, param4);
            return stackIn_15_0;
          } catch (java.io.IOException decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var6 = (IOException) (Object) decompiledCaughtException;
            throw new RuntimeException(((IOException) (var6)).toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    public static void clearStaticReferences(int param0) {
        field_a = null;
        field_b = null;
        field_c = null;
        field_e = null;
        field_d = null;
        if (param0 != 0) {
          ArchiveAndClientRequestSupport.clearStaticReferences(1);
        }
    }

    static {
        field_b = new int[1024];
        field_e = new IntrusiveDeque();
        field_d = "Please wait...";
        field_a = new IntrusiveDeque();
    }
}
