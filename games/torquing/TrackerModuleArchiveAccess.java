/*
 * Decompiled by CFR-JS 0.4.0.
 */
class TrackerModuleArchiveAccess extends GameServiceRequestQueue {
    static String field_b;

    TrackerModuleArchiveAccess() {
    }

    public static void clearStaticReferences(byte param0) {
        if (param0 != -45) {
          field_b = (String) null;
          field_b = null;
          return;
        }
        field_b = null;
    }

    final static TrackerModule loadTrackerModuleByName(int param0, String param1, SoundCache param2, ResourceArchive param3, String param4) {
        int var5_int = 0;
        RuntimeException var5 = null;
        int var6 = 0;
        String var7 = null;
        TrackerModule stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != 7828) {
            var7 = (String) null;
            TrackerModuleArchiveAccess.loadTrackerModuleByName(-20, (String) null, (SoundCache) null, (ResourceArchive) null, (String) null);
          }
          var5_int = param3.getGroupIdByName(-1, param1);
          var6 = param3.getFileIdByName(param4, -124, var5_int);
          stackIn_3_0 = ClampTextureOperation.loadTrackerModuleById(var5_int, var6, 0, param2, param3);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_6_0 = var5;
          stackIn_6_1 = new StringBuilder().append("ih.G(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          stackIn_9_1 = ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',');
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
          stackIn_15_1 = ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',');
          if (param4 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(')').toString());
        }
    }

    final static void closeAccountSocket(boolean param0) {
        if (null != CrossedWaveMaskTextureOperation.field_E) {
          CrossedWaveMaskTextureOperation.field_E.close(param0);
          CrossedWaveMaskTextureOperation.field_E = null;
        }
        if (!param0) {
          TrackerModuleArchiveAccess.closeAccountSocket(true);
          return;
        }
    }

    static {
    }
}
