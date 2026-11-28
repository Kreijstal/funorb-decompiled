/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;
import java.util.*;

public class CacheFileLocator {
    private static String field_d;
    private static String field_c;
    private static int field_a;
    private static Hashtable field_b;
    private static boolean field_e;

    public static File resolveCacheFile(boolean param0, String param1) {
        if (param0) {
          return CacheFileLocator.resolveLauncherCacheFile(param1, 1, field_a, field_d);
        }
        String var3 = (String) null;
        CacheFileLocator.resolveCacheFile(false, (String) null);
        return CacheFileLocator.resolveLauncherCacheFile(param1, 1, field_a, field_d);
    }

    private CacheFileLocator() throws Throwable {
        throw new Error();
    }

    public static File resolveLauncherCacheFile(String param0, int param1, int param2, String param3) {
        return net.alterorb.launcher.Hook.cacheRedirect(param3, param0);
    }

    public static void initializeCachePath(String param0, int param1, int param2) {
        field_a = param1;
        if (param2 < 19) {
          field_e = true;
        }
        field_d = param0;
        try {
          field_c = System.getProperty("user.home");
          if (field_c == null) {
            field_e = true;
            if (null != field_c) {
              return;
            }
            field_c = "~/";
            return;
          }
          field_c = field_c + "/";
        } catch (java.lang.Exception decompiledCaughtParameter0) {
          Throwable decompiledCaughtException = decompiledCaughtParameter0;
          Exception var3 = (Exception) (Object) decompiledCaughtException;
          field_e = true;
          if (null != field_c) {
            return;
          }
          field_c = "~/";
          return;
        }
        field_e = true;
        if (null != field_c) {
          return;
        }
        field_c = "~/";
    }

    static {
        field_e = false;
        field_b = new Hashtable(16);
    }
}
