/*
 * Decompiled by CFR-JS 0.4.0.
 */
package jagdx;

public final class HResult {
    public final static boolean failed(int param0, int param1) {
        if (param0 == -1) {
          return param1 < 0 ? true : false;
        }
        jagdx.HResult.failed(-75, -97);
        return param1 < 0 ? true : false;
    }

    public final static boolean succeeded(byte param0, int param1) {
        if (param0 <= 61) {
          return true;
        }
        return param1 >= 0 ? true : false;
    }
}
