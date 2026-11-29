/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class AudioService implements Runnable {
    volatile boolean field_f;
    PlatformTaskDispatcher field_b;
    volatile AudioOutput[] field_c;
    static String field_a;
    static Random field_d;
    volatile boolean field_e;

    public final void run() {
        int var1_int = 0;
        AudioOutput var2 = null;
        int var4 = 0;
        int decompiledRegionSelector0 = 0;
        Throwable decompiledCaughtException = null;
        Exception var1 = null;
        Throwable var3 = null;
        Object var5 = null;
        String var6 = null;
        var4 = Torquing.field_u;
        this.field_e = true;
        try {
          try {
            while (!this.field_f) {
              for (var1_int = 0; 2 > var1_int; var1_int++) {
                var2 = this.field_c[var1_int];
                if (var2 != null) {
                  var2.serviceOutput();
                }
              }
              ValidationStatusIcon.sleepMillis(1976, 10L);
              var5 = (Object) null;
              FrameTimingSupport.postAwtWakeupEvent(this.field_b, 0, (Object) null);
            }
            decompiledRegionSelector0 = 0;
          } catch (java.lang.Exception decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var1 = (Exception) (Object) decompiledCaughtException;
            var6 = (String) null;
            ArchiveClientState.reportClientError((String) null, (Throwable) ((Object) var1), -9958);
            decompiledRegionSelector0 = 1;
          }
          if (decompiledRegionSelector0 == 0) {
          } else {
          }
        } catch (java.lang.Throwable decompiledCaughtParameter1) {
          decompiledCaughtException = decompiledCaughtParameter1;
          var3 = decompiledCaughtException;
          this.field_e = false;
          throw AudioService.<RuntimeException>throwUnchecked(var3);
        }
        this.field_e = false;
    }

    final static WidgetTheme getDefaultWidgetTheme(byte param0) {
        if (null == GrayscaleTintTextureOperation.field_v) {
          GrayscaleTintTextureOperation.field_v = new WidgetTheme();
          GrayscaleTintTextureOperation.field_v.initializeDefaultStyles(TranslucentSpriteLayer.field_e, (byte) -124);
          GrayscaleTintTextureOperation.field_v.field_p = 5;
          GrayscaleTintTextureOperation.field_v.field_h = 0;
          GrayscaleTintTextureOperation.field_v.field_e = 7697781;
          GrayscaleTintTextureOperation.field_v.field_c = 2763306;
          GrayscaleTintTextureOperation.field_v.field_d = 6;
          GrayscaleTintTextureOperation.field_v.field_b = 14;
          GrayscaleTintTextureOperation.field_v.field_j = ProgressDialog.field_R;
          GrayscaleTintTextureOperation.field_v.field_f = 4;
        }
        if (param0 == 35) {
          return GrayscaleTintTextureOperation.field_v;
        }
        AudioService.clearStaticReferences(true);
        return GrayscaleTintTextureOperation.field_v;
    }

    final static void attachMouseAndFocusListeners(java.awt.Component param0, boolean param1) {
        param0.addMouseListener(Cp1252ExtensionTable.field_b);
        param0.addMouseMotionListener(Cp1252ExtensionTable.field_b);
        if (!param1) {
          return;
        }
        try {
          param0.addFocusListener(Cp1252ExtensionTable.field_b);
        } catch (RuntimeException runtimeException) {
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) runtimeException), "sa.B(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final static void submitLoginFields(String param0, int param1, String param2) {
        try {
          GuestPlayConfirmationForm.beginLogin(false, -78, param2, param0);
          if (param1 < 121) {
            field_d = (Random) null;
          }
        } catch (RuntimeException runtimeException) {
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) runtimeException), "sa.D(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    AudioService() {
        this.field_c = new AudioOutput[2];
        this.field_f = false;
        this.field_e = false;
    }

    public static void clearStaticReferences(boolean param0) {
        if (!param0) {
          return;
        }
        field_d = null;
        field_a = null;
    }

    static {
        field_a = "You need to choose a name before you can log in. This is the name that will be displayed to other players.";
        field_d = new Random();
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> RuntimeException throwUnchecked(Throwable throwable) throws T {
        throw (T) throwable;
    }
}
