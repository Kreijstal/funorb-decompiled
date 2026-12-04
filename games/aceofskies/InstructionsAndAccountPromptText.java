/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class InstructionsAndAccountPromptText {
    static AccountValidationOutcome field_a;
    static String field_b;
    static String field_c;

    public static void clearStaticReferences(int param0) {
        field_a = null;
        field_c = null;
        int var1 = 0 / ((63 - param0) / 34);
        field_b = null;
    }

    final static String formatCookieExpiryDate(boolean param0, long param1) {
        TooltipTimingAndCalendarState.field_a.setTime(new Date(param1));
        int var3 = TooltipTimingAndCalendarState.field_a.get(7);
        int var4 = TooltipTimingAndCalendarState.field_a.get(5);
        int var5 = TooltipTimingAndCalendarState.field_a.get(2);
        if (!param0) {
          int var6 = TooltipTimingAndCalendarState.field_a.get(1);
          int var7 = TooltipTimingAndCalendarState.field_a.get(11);
          int var8 = TooltipTimingAndCalendarState.field_a.get(12);
          int var9 = TooltipTimingAndCalendarState.field_a.get(13);
          return HardwareOpenGlRenderer.field_Rc[var3 - 1] + ", " + var4 / 10 + var4 % 10 + "-" + IndexedSpritePixelScratch.field_b[var5] + "-" + var6 + " " + var7 / 10 + var7 % 10 + ":" + var8 / 10 + var8 % 10 + ":" + var9 / 10 + var9 % 10 + " GMT";
        }
        return (String) null;
    }

    final static void showDisplayNameForm(int param0) {
        if (null != InstrumentPatch.field_m) {
          InstrumentPatch.field_m.closeDialog((byte) -23);
          OpenGlVolumeTextureData.field_f = new DisplayNameSelectionPanel();
          if (param0 != 10) {
            field_a = (AccountValidationOutcome) null;
            ClientException.field_d.replaceContent(OpenGlVolumeTextureData.field_f, -30244);
            return;
          }
          ClientException.field_d.replaceContent(OpenGlVolumeTextureData.field_f, -30244);
          return;
        }
        OpenGlVolumeTextureData.field_f = new DisplayNameSelectionPanel();
        if (param0 == 10) {
          ClientException.field_d.replaceContent(OpenGlVolumeTextureData.field_f, -30244);
          return;
        }
        field_a = (AccountValidationOutcome) null;
        ClientException.field_d.replaceContent(OpenGlVolumeTextureData.field_f, -30244);
    }

    static {
        field_b = "INSTRUCTIONS";
        field_a = new AccountValidationOutcome();
        field_c = "Create a free account to start using this feature";
    }
}
