/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class TooltipTimingAndCalendarState {
    static Calendar field_a;
    static int field_b;

    final static void updateTooltipState(int param0, String param1) {
        boolean stackIn_17_0 = false;
        String stackIn_44_2 = null;
        try {
          ScreenParticle.field_o = ScreenParticle.field_o + 1;
          if (OpenGlRectangleTexture.field_k == -1 &&
            RegistrationAgreementPane.field_v == -1) {
            OpenGlRectangleTexture.field_k = EndGameCaptionState.field_b;
            RegistrationAgreementPane.field_v = HardwareUnlitEffect.field_g;
          }
          boolean decompiledFrameRemainder0 = true;
          if (param1 == null) {
            decompiledFrameRemainder0 = (StrongCacheReference.field_s == null);
          } else {
            decompiledFrameRemainder0 = !(param1.equals(StrongCacheReference.field_s));
          }
          if (decompiledFrameRemainder0) {
            if (FullscreenUnavailableAndAccountState.field_g) {
              stackIn_17_0 = false;
            } else if (ScreenParticle.field_o >= NearestTextureFilterState.field_b) {
              stackIn_17_0 = (ScreenParticle.field_o < NearestTextureFilterState.field_b + NetworkGameClient.field_B);
            } else {
              stackIn_17_0 = false;
            }
            boolean var2_int = stackIn_17_0;
            if (param1 == null) {
              ScreenParticle.field_o = 0;
            } else if (!FullscreenUnavailableAndAccountState.field_g &&
              !var2_int) {
              ScreenParticle.field_o = 0;
            } else {
              ScreenParticle.field_o = NearestTextureFilterState.field_b;
            }
            AccountTermsNoticeState.field_c = OpenGlRectangleTexture.field_k;
            SpriteState.field_o = RegistrationAgreementPane.field_v;
            if (param1 != null) {
              FullscreenUnavailableAndAccountState.field_g = false;
            } else if (var2_int) {
              FullscreenUnavailableAndAccountState.field_g = true;
            }
          }
          if (!FullscreenUnavailableAndAccountState.field_g &&
            ScreenParticle.field_o < NearestTextureFilterState.field_b &&
            MatchingFieldValidator.pointerMoved) {
            AccountTermsNoticeState.field_c = OpenGlRectangleTexture.field_k;
            SpriteState.field_o = RegistrationAgreementPane.field_v;
            ScreenParticle.field_o = 0;
          }
          StrongCacheReference.field_s = param1;
          if (param0 != -6939) {
            field_a = (Calendar) null;
          }
          if (FullscreenUnavailableAndAccountState.field_g &&
            Pickup.field_j == ScreenParticle.field_o) {
            ScreenParticle.field_o = 0;
            FullscreenUnavailableAndAccountState.field_g = false;
          }
          OpenGlRectangleTexture.field_k = -1;
          RegistrationAgreementPane.field_v = -1;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var2 = decompiledCaughtException;
          RuntimeException stackIn_43_0 = var2;
          StringBuilder stackIn_43_1 = new StringBuilder().append("qs.A(").append(param0).append(',');
          if (param1 == null) {
            stackIn_44_2 = "null";
          } else {
            stackIn_44_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_43_0), ((StringBuilder) (Object) stackIn_43_1).append(stackIn_44_2).append(')').toString());
        }
    }

    final static void resetReflectionCheckQueue(int param0) {
        int var1 = 42 / ((66 - param0) / 59);
        ReflectionCheckQueueAndPalette.field_c = new IntrusiveDeque();
    }

    public static void resetStaticState(byte param0) {
        field_a = null;
        if (param0 <= 10) {
          field_b = 125;
        }
    }

    static {
        field_b = -1;
        field_a = Calendar.getInstance(TimeZone.getTimeZone("GMT"));
    }
}
