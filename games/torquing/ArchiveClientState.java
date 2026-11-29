/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;
import java.util.*;

final class ArchiveClientState {
    static MenuLayer[][] field_a;
    static int field_e;
    static byte field_b;
    static Js5Transport field_c;
    static java.util.zip.CRC32 field_d;

    final static void initializeLocalizedMenuLabels(int param0) {
        if (null != NodeHashTableIterator.field_a) {
          return;
        }
        Js5Transport.field_n = new String[]{CrossedWaveMaskTextureOperation.field_x, LevelProgressRequestState.field_r, PolarDisplacementTextureOperation.field_u, AccountAndAchievementLabels.field_b, InheritedWidgetStyle.field_gb, ScrollingCircleRenderer.field_b, TextureMetadata.field_f, MeshFaceNormal.field_e};
        if (param0 < -21) {
          NodeHashTableIterator.field_a = new String[]{DialWidgetRenderer.field_b, ColorGradientTextureOperation.field_t, AccountIdentifierState.field_e, HighscorePlayerNameEntry.field_a, TriangleContactSupport.field_j};
          GrowableIntArray.field_d[2] = DelayedIncomingPacket.field_m;
          GrowableIntArray.field_d[0] = ContactRosterEntry.field_lb;
          GrowableIntArray.field_d[1] = DelayedPacketQueue.field_a;
          MandelbrotTextureOperation.field_u[0] = HighscoreTableRequest.field_l.toUpperCase();
          MandelbrotTextureOperation.field_u[4] = RichTextLayout.field_j.toUpperCase();
          MandelbrotTextureOperation.field_u[10] = ArchiveContainerSupport.field_a;
          MandelbrotTextureOperation.field_u[13] = TextureOperation.field_o;
          MandelbrotTextureOperation.field_u[2] = IntHashTable.field_e;
          MandelbrotTextureOperation.field_u[6] = MeshVertexCapacitySupport.field_b.toUpperCase();
          MandelbrotTextureOperation.field_u[3] = DelayedPcmStream.field_u.toUpperCase();
          MandelbrotTextureOperation.field_u[20] = ContactRosterEntry.field_lb + " / " + DelayedPacketQueue.field_a + " / " + DelayedIncomingPacket.field_m;
          MandelbrotTextureOperation.field_u[5] = PolarDisplacementTextureOperation.field_v.toUpperCase();
          MandelbrotTextureOperation.field_u[11] = MonochromeRowCache.field_n.toUpperCase();
          MandelbrotTextureOperation.field_u[12] = RasterBuffer.field_b.toUpperCase();
          MandelbrotTextureOperation.field_u[1] = RasterBuffer.field_b.toUpperCase();
          MandelbrotTextureOperation.field_u[9] = null;
          MandelbrotTextureOperation.field_u[8] = null;
          MandelbrotTextureOperation.field_u[14] = RasterStateSupport.field_a.toUpperCase();
          MandelbrotTextureOperation.field_u[15] = LoginPanel.field_M.toUpperCase();
          MandelbrotTextureOperation.field_u[16] = CrossGradientTextureOperation.field_y.toUpperCase();
          MandelbrotTextureOperation.field_u[17] = HighscoreTableRequest.field_l.toUpperCase();
          MandelbrotTextureOperation.field_u[21] = EmailLoginCredentials.field_e.toUpperCase();
          MandelbrotTextureOperation.field_u[22] = BoxBlurTextureOperation.field_t.toUpperCase();
          MandelbrotTextureOperation.field_u[23] = ValidatedTextField.field_M.toUpperCase();
          ConstantColorTextureOperation.field_t[2] = SpriteState.field_q;
          ConstantColorTextureOperation.field_t[1] = FullscreenNoticeType.field_c;
          ConstantColorTextureOperation.field_t[0] = SpriteSampleTextureOperation.field_t;
          ShapeLineRasterizer.field_a = ShapeLineRasterizer.field_a.toUpperCase();
          AppletContextSupport.field_d = AppletContextSupport.field_d.toUpperCase();
          MenuAndRankingLayout.field_b = MenuAndRankingLayout.field_b.toUpperCase();
          ValidatedTextField.field_P = ValidatedTextField.field_P.toUpperCase();
          WeightedLruCache.field_c = WeightedLruCache.field_c.toUpperCase();
          ScaledVectorShape.field_f = ScaledVectorShape.field_f.toUpperCase();
          EmailFormatValidator.field_m = EmailFormatValidator.field_m.toUpperCase();
          DialogMessagePane.field_E = DialogMessagePane.field_E.toUpperCase();
          ShapeRasterState.field_i = ShapeRasterState.field_i.toUpperCase();
          ShadowMaskContribution.field_l = ShadowMaskContribution.field_l.toUpperCase();
          ContactCandidateSupport.field_b = ContactCandidateSupport.field_b.toUpperCase();
          return;
        }
        field_c = (Js5Transport) null;
        NodeHashTableIterator.field_a = new String[]{DialWidgetRenderer.field_b, ColorGradientTextureOperation.field_t, AccountIdentifierState.field_e, HighscorePlayerNameEntry.field_a, TriangleContactSupport.field_j};
        GrowableIntArray.field_d[2] = DelayedIncomingPacket.field_m;
        GrowableIntArray.field_d[0] = ContactRosterEntry.field_lb;
        GrowableIntArray.field_d[1] = DelayedPacketQueue.field_a;
        MandelbrotTextureOperation.field_u[0] = HighscoreTableRequest.field_l.toUpperCase();
        MandelbrotTextureOperation.field_u[4] = RichTextLayout.field_j.toUpperCase();
        MandelbrotTextureOperation.field_u[10] = ArchiveContainerSupport.field_a;
        MandelbrotTextureOperation.field_u[13] = TextureOperation.field_o;
        MandelbrotTextureOperation.field_u[2] = IntHashTable.field_e;
        MandelbrotTextureOperation.field_u[6] = MeshVertexCapacitySupport.field_b.toUpperCase();
        MandelbrotTextureOperation.field_u[3] = DelayedPcmStream.field_u.toUpperCase();
        MandelbrotTextureOperation.field_u[20] = ContactRosterEntry.field_lb + " / " + DelayedPacketQueue.field_a + " / " + DelayedIncomingPacket.field_m;
        MandelbrotTextureOperation.field_u[5] = PolarDisplacementTextureOperation.field_v.toUpperCase();
        MandelbrotTextureOperation.field_u[11] = MonochromeRowCache.field_n.toUpperCase();
        MandelbrotTextureOperation.field_u[12] = RasterBuffer.field_b.toUpperCase();
        MandelbrotTextureOperation.field_u[1] = RasterBuffer.field_b.toUpperCase();
        MandelbrotTextureOperation.field_u[9] = null;
        MandelbrotTextureOperation.field_u[8] = null;
        MandelbrotTextureOperation.field_u[14] = RasterStateSupport.field_a.toUpperCase();
        MandelbrotTextureOperation.field_u[15] = LoginPanel.field_M.toUpperCase();
        MandelbrotTextureOperation.field_u[16] = CrossGradientTextureOperation.field_y.toUpperCase();
        MandelbrotTextureOperation.field_u[17] = HighscoreTableRequest.field_l.toUpperCase();
        MandelbrotTextureOperation.field_u[21] = EmailLoginCredentials.field_e.toUpperCase();
        MandelbrotTextureOperation.field_u[22] = BoxBlurTextureOperation.field_t.toUpperCase();
        MandelbrotTextureOperation.field_u[23] = ValidatedTextField.field_M.toUpperCase();
        ConstantColorTextureOperation.field_t[2] = SpriteState.field_q;
        ConstantColorTextureOperation.field_t[1] = FullscreenNoticeType.field_c;
        ConstantColorTextureOperation.field_t[0] = SpriteSampleTextureOperation.field_t;
        ShapeLineRasterizer.field_a = ShapeLineRasterizer.field_a.toUpperCase();
        AppletContextSupport.field_d = AppletContextSupport.field_d.toUpperCase();
        MenuAndRankingLayout.field_b = MenuAndRankingLayout.field_b.toUpperCase();
        ValidatedTextField.field_P = ValidatedTextField.field_P.toUpperCase();
        WeightedLruCache.field_c = WeightedLruCache.field_c.toUpperCase();
        ScaledVectorShape.field_f = ScaledVectorShape.field_f.toUpperCase();
        EmailFormatValidator.field_m = EmailFormatValidator.field_m.toUpperCase();
        DialogMessagePane.field_E = DialogMessagePane.field_E.toUpperCase();
        ShapeRasterState.field_i = ShapeRasterState.field_i.toUpperCase();
        ShadowMaskContribution.field_l = ShadowMaskContribution.field_l.toUpperCase();
        ContactCandidateSupport.field_b = ContactCandidateSupport.field_b.toUpperCase();
    }

    final static int computeCrc32(int param0, byte[] param1, int param2, int param3) {
        int var5 = 0;
        int var4_int = 0;
        RuntimeException var4 = null;
        int var6 = 0;
        int stackIn_7_0 = 0;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        var6 = Torquing.field_u;
        try {
          if (param0 != 7655) {
            ArchiveClientState.bindShapeRasterTarget((int[][]) null, (byte) 17);
          }
          var4_int = -1;
          for (var5 = param2; param3 > var5; var5++) {
            var4_int = var4_int >>> 8 ^ HuffmanDecoder.field_d[(var4_int ^ param1[var5]) & 255];
          }
          var4_int = ~var4_int;
          stackIn_7_0 = var4_int;
          return stackIn_7_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_10_0 = var4;
          stackIn_10_1 = new StringBuilder().append("nn.E(").append(param0).append(',');
          if (param1 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    final static void reportClientError(String param0, Throwable param1, int param2) {
        try {
          PlatformTaskDispatcher stackIn_13_0;
          int stackIn_13_1;
          java.net.URL stackIn_13_2;
          java.net.URL stackIn_13_3;
          java.net.URL stackIn_13_4;
          StringBuilder stackIn_13_5;
          java.net.URL stackIn_14_2;
          java.net.URL stackIn_14_3;
          String stackIn_14_6;
          Throwable decompiledCaughtException = null;
          String var3 = null;
          Exception var3_ref = null;
          PlatformTask var4 = null;
          DataInputStream var5 = null;
          int var6 = 0;
          String var7 = null;
          var6 = Torquing.field_u;
          try {
            var3 = "";
            if (param1 != null) {
              var3 = LongArrayPoolEntry.formatCompactExceptionTrace(param1, param2 ^ -9958);
            }
            if (param0 != null) {
              if (param1 != null) {
                var3 = var3 + " | ";
              }
              var3 = var3 + param0;
            }
            DirectByteStorage.printClientError(3, var3);
            var3 = ProgressDialog.replaceAllOccurrences(var3, ":", "%3a", (byte) -77);
            var3 = ProgressDialog.replaceAllOccurrences(var3, "@", "%40", (byte) -71);
            var3 = ProgressDialog.replaceAllOccurrences(var3, "&", "%26", (byte) -85);
            var7 = ProgressDialog.replaceAllOccurrences(var3, "#", "%23", (byte) -92);
            if (null == InteractiveWidget.field_B) {
              return;
            }
            stackIn_13_0 = FullscreenFocusCanvas.field_f;
            stackIn_13_1 = 0;
            stackIn_13_2 = null;
            stackIn_13_3 = null;
            stackIn_13_4 = InteractiveWidget.field_B.getCodeBase();
            stackIn_13_5 = new StringBuilder().append("clienterror.ws?c=").append(WidgetTheme.field_m).append("&u=");
            if (null == ClientMusicState.field_b) {
              stackIn_14_2 = null;
              stackIn_14_3 = null;
              stackIn_14_6 = "" + TextFieldValidator.field_f;
            } else {
              stackIn_14_2 = null;
              stackIn_14_3 = null;
              stackIn_14_6 = ClientMusicState.field_b;
            }
            var4 = ((PlatformTaskDispatcher) (Object) stackIn_13_0).requestUrlStream(stackIn_13_1, new java.net.URL(stackIn_13_4, ((StringBuilder) (Object) stackIn_13_5).append(stackIn_14_6).append("&v1=").append(PlatformTaskDispatcher.field_u).append("&v2=").append(PlatformTaskDispatcher.field_v).append("&e=").append(var7).toString()));
            while (var4.status == 0) {
              ValidationStatusIcon.sleepMillis(1976, 1L);
            }
            if (param2 != -9958) {
              field_b = (byte) -127;
            }
            if (var4.status != 1) {
              return;
            }
            var5 = (DataInputStream) (var4.result);
            var5.read();
            var5.close();
            return;
          } catch (java.lang.Exception decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var3_ref = (Exception) (Object) decompiledCaughtException;
            return;
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final static void bindShapeRasterTarget(int[][] param0, byte param1) {
        try {
          ShapeRasterState.field_a = param0;
          if (param1 >= -94) {
            byte[] var3 = (byte[]) null;
            ArchiveClientState.computeCrc32(-46, (byte[]) null, -63, -109);
          }
        } catch (RuntimeException runtimeException) {
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) runtimeException), "nn.C(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    public static void clearStaticReferences(int param0) {
        field_c = null;
        if (param0 < -88) {
          field_d = null;
          field_a = (MenuLayer[][]) null;
          return;
        }
        Throwable var2 = (Throwable) null;
        ArchiveClientState.reportClientError((String) null, (Throwable) null, 60);
        field_d = null;
        field_a = (MenuLayer[][]) null;
    }

    static {
        field_b = (byte) 0;
        field_d = new java.util.zip.CRC32();
    }
}
