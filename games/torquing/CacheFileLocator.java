/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;
import java.util.*;

public class CacheFileLocator {
    private static boolean field_b;
    private static String field_d;
    private static String field_e;
    private static Hashtable field_c;
    private static int field_a;

    public static File resolveLauncherCacheFile(int param0, String param1, String param2, int param3) {
        return net.alterorb.launcher.Hook.cacheRedirect(param2, param1);
    }

    public static File resolveCacheFile(int param0, String param1) {
        if (param0 != -3455) {
          return (File) null;
        }
        return CacheFileLocator.resolveLauncherCacheFile(-31192, param1, field_d, field_a);
    }

    public static void initializeCachePath(byte param0, String param1, int param2) {
        Exception var3 = null;
        String var4 = null;
        Throwable decompiledCaughtException = null;
        field_d = param1;
        field_a = param2;
        try {
          if (param0 != 32) {
            var4 = (String) null;
            CacheFileLocator.initializeCachePath((byte) -102, (String) null, 46);
          }
          field_e = System.getProperty("user.home");
          if (null != field_e) {
            field_e = field_e + "/";
            if (field_e == null) {
              field_e = "~/";
            }
            field_b = true;
            return;
          }
        } catch (java.lang.Exception decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = (Exception) (Object) decompiledCaughtException;
        }
        if (field_e == null) {
          field_e = "~/";
        }
        field_b = true;
    }

    private CacheFileLocator() throws Throwable {
        throw new Error();
    }

    static {
        field_b = false;
        field_c = new Hashtable(16);
    }
}
