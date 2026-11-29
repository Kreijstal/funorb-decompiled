/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

final class PendingBinarySubmission extends IntrusiveNode {
    static FieldValidationStatus field_n;
    static String field_j;
    static String field_r;
    static String field_k;
    byte[] field_i;
    int field_o;
    static int field_q;
    static int field_h;
    static boolean field_l;
    static String[] field_m;
    static String field_p;

    public static void clearStaticReferences(boolean param0) {
        field_n = null;
        field_m = null;
        field_k = null;
        field_p = null;
        field_r = null;
        if (param0) {
          field_r = (String) null;
        }
        field_j = null;
    }

    final static boolean hasOpenGuestPlayDialog(int param0) {
        int var1;
        boolean stackIn_4_0 = false;
        var1 = -81 / ((param0 + 27) / 63);
        stackIn_4_0 = (null != GuestPlayConfirmationForm.field_F) && (null != GuestPlayConfirmationForm.field_F.getTopOpenDialog(0));
        return stackIn_4_0;
    }

    final static void initializeGameConnectionState(int param0, boolean param1, PlatformTaskDispatcher param2, int param3, int param4, int param5, int param6, int param7, int param8, long param9, String param10, int param11, int param12, boolean param13) {
        try {
          RuntimeException stackIn_15_0 = null;
          StringBuilder stackIn_15_1 = null;
          String stackIn_16_2 = null;
          StringBuilder stackIn_18_1 = null;
          String stackIn_19_2 = null;
          Throwable decompiledCaughtException = null;
          IOException var15 = null;
          RuntimeException var15_ref = null;
          String var16 = null;
          try {
            AsyncUrlDownload.field_g = new CipherPacketBuffer(param7);
            AccountRequestIdentifier.field_b = new CipherPacketBuffer(param4);
            GzipDecompressor.field_b = param8;
            PendingByteArrayRead.field_k = param2;
            PacketBuffer.field_l = param9;
            StartupLogoMeshRenderer.field_d = param10;
            if (param11 >= -22) {
              var16 = (String) null;
              PendingBinarySubmission.initializeGameConnectionState(90, false, (PlatformTaskDispatcher) null, 122, -120, -27, -1, 13, 18, -21L, (String) null, 69, -50, true);
            }
            MenuWidget.field_bb = param12;
            DualLinkNodeHashTable.field_c = param3;
            SubtilePosition.field_c = param0;
            MissionSelectionAndResourceAccess.field_b = param5;
            CanvasInputAndScoreSubmissionSupport.field_c = param6;
            ArchiveIndex.field_g = param13;
            PanelTextWidgetRenderer.field_u = param1;
            if (PendingByteArrayRead.field_k.field_q != null) {
              try {
                ActiveMissionAndAudioState.field_b = new BufferedRandomAccessFile(PendingByteArrayRead.field_k.field_q, 64, 0);
              } catch (java.io.IOException decompiledCaughtParameter0) {
                decompiledCaughtException = decompiledCaughtParameter0;
                var15 = (IOException) (Object) decompiledCaughtException;
                throw new RuntimeException(var15.toString());
              }
            }
            return;
          } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            var15_ref = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_15_0 = var15_ref;
            stackIn_15_1 = new StringBuilder().append("m.B(").append(param0).append(',').append(param1).append(',');
            if (param2 == null) {
              stackIn_16_2 = "null";
            } else {
              stackIn_16_2 = "{...}";
            }
            stackIn_18_1 = ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(',').append(param6).append(',').append(param7).append(',').append(param8).append(',').append(param9).append(',');
            if (param10 == null) {
              stackIn_19_2 = "null";
            } else {
              stackIn_19_2 = "{...}";
            }
            throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_15_0), ((StringBuilder) (Object) stackIn_18_1).append(stackIn_19_2).append(',').append(param11).append(',').append(param12).append(',').append(param13).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final static long getGameConnectionElapsedMillis(boolean param0) {
        if (!param0) {
          field_q = 69;
        }
        return -MissionMusicAndPacketState.field_c + CorrectedClientClock.correctedCurrentTimeMillis((byte) 80);
    }

    private PendingBinarySubmission() throws Throwable {
        throw new Error();
    }

    static {
        field_r = "<col=ffffff>Plasma<nbsp>cannon</col><br>The plasma cannon is the pinnacle of military technology. The plasma ball that this weapon fires explodes in a short-ranged ß-ray blast that can boil targets even through walls.";
        field_k = "Aha! A magnetically accelerated projectile weapon or \"railgun\".";
        field_j = "It's quiet<nbsp>... too quiet. That must mean it's completely safe.";
        field_n = new FieldValidationStatus();
        field_m = new String[]{"All scores", "My scores", "Best each"};
        field_h = 50;
        field_p = "Well these rockets would be useful if I had a rocket launcher.";
    }
}
