/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

abstract class SocketConnector {
    static int field_h;
    static String field_c;
    static Raider[] field_i;
    int field_f;
    static String field_d;
    static String field_e;
    String field_a;
    static FlickeringFlameEffect field_g;
    static String[] field_b;

    final java.net.Socket openDirectSocket(int param0) throws IOException {
        if (param0 == -27549) {
          return new java.net.Socket(this.field_a, this.field_f);
        }
        SocketConnector.setMusicVolume(10, false);
        return new java.net.Socket(this.field_a, this.field_f);
    }

    final static void setMusicVolume(int param0, boolean param1) {
        DelegatingCanvas.field_d = param0;
        if (param1) {
          SocketConnector.setMusicVolume(-85, false);
          if (null != LayeredWidgetTreeNode.field_Xb) {
            LayeredWidgetTreeNode.field_Xb.setMasterVolume(param0, 24509);
            if (FullscreenFocusCanvas.field_b != null) {
              FullscreenFocusCanvas.field_b.setVolume(param0, 256);
            }
            return;
          }
          if (FullscreenFocusCanvas.field_b != null) {
            FullscreenFocusCanvas.field_b.setVolume(param0, 256);
          }
          return;
        }
        if (null == LayeredWidgetTreeNode.field_Xb) {
          if (FullscreenFocusCanvas.field_b != null) {
            FullscreenFocusCanvas.field_b.setVolume(param0, 256);
          }
          return;
        }
        LayeredWidgetTreeNode.field_Xb.setMasterVolume(param0, 24509);
        if (FullscreenFocusCanvas.field_b != null) {
          FullscreenFocusCanvas.field_b.setVolume(param0, 256);
        }
    }

    abstract java.net.Socket openSocket(int param0) throws IOException;

    public static void clearStaticReferences(boolean param0) {
        field_d = null;
        if (!param0) {
          field_e = null;
          field_g = null;
          field_i = null;
          field_b = null;
          field_c = null;
          return;
        }
        SocketConnector.setMusicVolume(-95, true);
        field_e = null;
        field_g = null;
        field_i = null;
        field_b = null;
        field_c = null;
    }

    static {
        field_e = "The pit in this room prevents raiders from easily crossing it.";
        field_d = "No";
        field_c = "Risk of waking dragon is 10% + proportion of gold taken.";
        field_b = new String[]{"Circumvent", "Defeat any room. (Single use)"};
    }
}
