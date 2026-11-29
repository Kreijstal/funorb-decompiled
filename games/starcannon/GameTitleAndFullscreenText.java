/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class GameTitleAndFullscreenText {
    static String field_h;
    static int field_f;
    static String field_g;
    static int field_i;
    static boolean[] field_c;
    static String field_e;
    static int field_a;
    static AccountCreationPhaseAndText field_d;
    static int[] field_b;

    final static int getConfiguredTickRate(int param0) {
        int var1 = 78 % ((19 - param0) / 44);
        return (int)(1000000000L / GraphicsAndResumeMenuLabels.field_c);
    }

    final static int getOverlayContentHeight(int param0) {
        if (param0 != 20) {
          GameTitleAndFullscreenText.isAsciiDigit(-3, 'E');
          return DiskCacheWorker.field_b;
        }
        return DiskCacheWorker.field_b;
    }

    final static boolean isAsciiDigit(int param0, char param1) {
        if (param0 != 48) {
          field_a = -6;
          if (48 > param1) {
            return false;
          }
          if (param1 <= 57) {
            return true;
          }
          return false;
        }
        if (48 > param1) {
          return false;
        }
        if (param1 <= 57) {
          return true;
        }
        return false;
    }

    public static void clearStaticReferences(int param0) {
        field_g = null;
        if (param0 != -1) {
          return;
        }
        field_c = null;
        field_b = null;
        field_d = null;
        field_h = null;
        field_e = null;
    }

    final static MouseWheelSource createMouseWheelInput(int param0) {
        try {
          Throwable var1 = null;
          MouseWheelSource stackIn_3_0 = null;
          Throwable decompiledCaughtException = null;
          try {
            if (param0 != 5220) {
              GameTitleAndFullscreenText.isAsciiDigit(14, '￉');
            }
            stackIn_3_0 = (MouseWheelSource) (Class.forName("MouseWheelInput").newInstance());
            return stackIn_3_0;
          } catch (java.lang.Throwable decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var1 = decompiledCaughtException;
            return null;
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    static {
        field_h = "Unfortunately your configuration doesn't support fullscreen mode. You could try restarting your browser and using the signed applet.";
        field_i = -1;
        field_c = new boolean[112];
        field_g = "Star Cannon";
        field_e = "Passwords can only contain letters and numbers";
        field_b = new int[4];
        field_a = 20;
        field_d = new AccountCreationPhaseAndText();
    }
}
