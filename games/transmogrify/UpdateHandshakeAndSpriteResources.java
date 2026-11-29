/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

final class UpdateHandshakeAndSpriteResources {
    static DynamicTextParameterType field_d;
    static int field_f;
    static int field_e;
    static String field_a;
    static Sprite[] field_c;
    static String field_g;
    static DynamicTextParameterType field_b;

    final static boolean advanceUpdateSocketHandshake(boolean param0, int param1) {
        try {
          long dupTemp$1 = 0L;
          int var2 = 0;
          BitPacketBuffer var2_ref_hj = null;
          IOException var2_ref_IOException = null;
          int stackIn_10_0 = 0;
          Throwable decompiledCaughtException = null;
          if (null == SliderWidget.field_F) {
            SliderWidget.field_F = LogoPoseCalculator.field_b.requestDirectSocket(52, UpdateServerConnector.field_d, WeightedLruCache.field_c);
          }
          if (SliderWidget.field_F.status == 0) {
            return false;
          }
          dupTemp$1 = ClientClockAndArchiveSupport.correctedCurrentTimeMillis(0);
          FrameTimer.field_b = dupTemp$1;
          CheckboxRenderer.field_q = dupTemp$1;
          if (SliderWidget.field_F.status != 1) {
            InteractiveWidget.field_z = LoadingCanvasPresenter.field_j;
          } else {
            try {
              LoginCredentialType.field_b = new BufferedSocket((java.net.Socket) (SliderWidget.field_F.result), LogoPoseCalculator.field_b);
              LoginPanel.field_D.position = 0;
              var2_ref_hj = WordLanguage.field_l;
              var2_ref_hj.position = 0;
              stackIn_10_0 = (param0) ? -2 : -1;
              AlternateUsernameLoginCredentials.field_t = stackIn_10_0;
              WordLanguage.field_k = stackIn_10_0;
              FullscreenFocusCanvas.field_a = stackIn_10_0;
              InteractiveWidget.field_z = GuestPlayConfirmationForm.field_y;
              AsyncUrlDownload.writeUpdateHandshakeHeader(124, AchievementUnlockEvent.field_h, LoginPanel.field_D, NameSuggestionsPanel.field_x, TileLayoutAndRequestSupport.field_c);
              GamePacketSupport.flushGamePacketBuffer(-1, -377);
            } catch (java.io.IOException decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var2_ref_IOException = (IOException) (Object) decompiledCaughtException;
              InteractiveWidget.field_z = LoadingCanvasPresenter.field_j;
              SliderWidget.field_F = null;
              var2 = 100 / ((param1 - 71) / 43);
              return true;
            }
          }
          SliderWidget.field_F = null;
          var2 = 100 / ((param1 - 71) / 43);
          return true;
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    public static void clearStaticReferences(int param0) {
        field_b = null;
        field_g = null;
        field_a = null;
        field_c = null;
        if (param0 != 9) {
          return;
        }
        field_d = null;
    }

    final static IndexedSprite loadIndexedSpriteByName(String param0, int param1, ResourceArchive param2, String param3) {
        int var4_int = 0;
        RuntimeException var4 = null;
        int var5 = 0;
        String var6 = null;
        IndexedSprite stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var4_int = param2.getGroupIdByName(118, param0);
          if (param1 != -2479) {
            var6 = (String) null;
            UpdateHandshakeAndSpriteResources.loadIndexedSpriteByName((String) null, 10, (ResourceArchive) null, (String) null);
          }
          var5 = param2.getFileIdByName(-1, param3, var4_int);
          stackIn_3_0 = AccountNameSuggestionText.loadIndexedSpriteFromArchive(var4_int, param2, var5, true);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_6_0 = var4;
          stackIn_6_1 = new StringBuilder().append("gk.B(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          stackIn_9_1 = ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          stackIn_12_1 = ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',');
          if (param3 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(')').toString());
        }
    }

    static {
        field_d = new DynamicTextParameterType(9, 0, 4, 1);
        field_a = "Waiting for extra data";
        field_g = "By clicking Create, you agree to the <%0><hotspot=0>Terms of Use</hotspot><%1> and <%0><hotspot=1>Privacy Policy</hotspot><%1>.";
        field_b = new DynamicTextParameterType(7, 0, 1, 1);
    }
}
