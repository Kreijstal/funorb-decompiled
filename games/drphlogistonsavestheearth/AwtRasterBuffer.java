/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

abstract class AwtRasterBuffer {
    java.awt.Image field_h;
    static String field_d;
    static char[] field_a;
    int field_f;
    int[] field_e;
    static String field_b;
    static IndexedSprite field_c;
    int field_g;

    final static boolean canSubmitLoginWithoutBothFields(int param0) {
        if (param0 != -1) {
          AwtRasterBuffer.clearArchiveSupportResources((byte) 110);
          return AppletSessionSupport.field_a;
        }
        return AppletSessionSupport.field_a;
    }

    final static boolean shouldAdvancePastRosterEntry(SocialContact param0, byte param1, SocialContact param2) {
        int var3_int = 0;
        int var4 = 0;
        RuntimeException stackIn_18_0 = null;
        StringBuilder stackIn_18_1 = null;
        String stackIn_19_2 = null;
        StringBuilder stackIn_21_1 = null;
        String stackIn_22_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3 = null;
        var4 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        try {
          var3_int = param2.field_tb - param0.field_tb;
          if (param2.field_qb != RankingAndProgressState.field_e) {
            if (null == param2.field_qb) {
              var3_int += 200;
            }
          } else {
            var3_int -= 200;
          }
          if (param0.field_qb == RankingAndProgressState.field_e) {
            var3_int += 200;
          } else {
            if (null == param0.field_qb) {
              var3_int -= 200;
            }
          }
          if (param1 != -95) {
            field_b = (String) null;
          }
          return !(var3_int <= 0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_18_0 = var3;
          stackIn_18_1 = new StringBuilder().append("na.F(");
          if (param0 == null) {
            stackIn_19_2 = "null";
          } else {
            stackIn_19_2 = "{...}";
          }
          stackIn_21_1 = ((StringBuilder) (Object) stackIn_18_1).append(stackIn_19_2).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_22_2 = "null";
          } else {
            stackIn_22_2 = "{...}";
          }
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) stackIn_18_0), ((StringBuilder) (Object) stackIn_21_1).append(stackIn_22_2).append(')').toString());
        }
    }

    abstract void drawImage(java.awt.Graphics param0, int param1, int param2, int param3);

    final static ResourceArchive openCachedResourceArchive(boolean param0, int param1, boolean param2, boolean param3, boolean param4, int param5) {
        try {
          Object var6 = null;
          Object var7 = null;
          CachedArchiveSource var8 = null;
          ResourceArchive stackIn_13_0 = null;
          Throwable decompiledCaughtException = null;
          try {
            var6 = null;
            if (!param4) {
              AwtRasterBuffer.openCachedResourceArchive(false, -5, true, true, true, -73);
            }
            var7 = null;
            if (null != MouseWheelInput.field_e.field_d) {
              PendingPayloadRequest.field_h = new BufferedRandomAccessFile(MouseWheelInput.field_e.field_d, 5200, 0);
              MouseWheelInput.field_e.field_d = null;
              var6 = new SectorCacheStore(255, PendingPayloadRequest.field_h, new BufferedRandomAccessFile(MouseWheelInput.field_e.field_b, 12000, 0), 2097152);
            }
            if (PendingPayloadRequest.field_h != null) {
              if (RankingAndProgressState.field_d == null) {
                RankingAndProgressState.field_d = new BufferedRandomAccessFile[MouseWheelInput.field_e.field_c.length];
              }
              if (null == RankingAndProgressState.field_d[param1]) {
                RankingAndProgressState.field_d[param1] = new BufferedRandomAccessFile(MouseWheelInput.field_e.field_c[param1], 12000, 0);
                MouseWheelInput.field_e.field_c[param1] = null;
              }
              var7 = new SectorCacheStore(param1, PendingPayloadRequest.field_h, RankingAndProgressState.field_d[param1], 2097152);
            }
            var8 = DisplayMode.field_a.getOrCreateArchiveSource(param1, param2, (SectorCacheStore) (var6), (SectorCacheStore) (var7), (byte) 75);
            if (param3) {
              var8.prefetchAllGroups(107);
            }
            stackIn_13_0 = new ResourceArchive(var8, param0, param5);
            return stackIn_13_0;
          } catch (java.io.IOException decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var6 = (IOException) (Object) decompiledCaughtException;
            throw new RuntimeException(((IOException) (var6)).toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    public static void clearArchiveSupportResources(byte param0) {
        if (param0 == -33) {
          field_b = null;
          field_c = null;
          field_a = null;
          field_d = null;
          return;
        }
        SocialContact var2 = (SocialContact) null;
        AwtRasterBuffer.shouldAdvancePastRosterEntryWithIntGuard((SocialContact) null, -50, (SocialContact) null);
        field_b = null;
        field_c = null;
        field_a = null;
        field_d = null;
    }

    final void setAsRasterTarget(int param0) {
        if (param0 >= 94) {
          SoftwareRasterizer.setRasterBuffer(this.field_e, this.field_f, this.field_g);
          return;
        }
        AwtRasterBuffer.clearArchiveSupportResources((byte) -78);
        SoftwareRasterizer.setRasterBuffer(this.field_e, this.field_f, this.field_g);
    }

    abstract void initialize(int param0, int param1, byte param2, java.awt.Component param3);

    static {
        field_d = "Click";
        field_a = new char[128];
        field_b = "Weapon unavailable";
    }

    /* Full JVM integer arguments; original narrow signature preserved. */
    final static boolean shouldAdvancePastRosterEntryWithIntGuard(SocialContact param0, int param1, SocialContact param2) {
        int var3_int = 0;
        int var4 = 0;
        RuntimeException stackIn_18_0 = null;
        StringBuilder stackIn_18_1 = null;
        String stackIn_19_2 = null;
        StringBuilder stackIn_21_1 = null;
        String stackIn_22_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3 = null;
        var4 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        try {
          var3_int = param2.field_tb - param0.field_tb;
          if (param2.field_qb != RankingAndProgressState.field_e) {
            if (null == param2.field_qb) {
              var3_int += 200;
            }
          } else {
            var3_int -= 200;
          }
          if (param0.field_qb == RankingAndProgressState.field_e) {
            var3_int += 200;
          } else {
            if (null == param0.field_qb) {
              var3_int -= 200;
            }
          }
          if (param1 != -95) {
            field_b = (String) null;
          }
          return !(var3_int <= 0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_18_0 = var3;
          stackIn_18_1 = new StringBuilder().append("na.F(");
          if (param0 == null) {
            stackIn_19_2 = "null";
          } else {
            stackIn_19_2 = "{...}";
          }
          stackIn_21_1 = ((StringBuilder) (Object) stackIn_18_1).append(stackIn_19_2).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_22_2 = "null";
          } else {
            stackIn_22_2 = "{...}";
          }
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) stackIn_18_0), ((StringBuilder) (Object) stackIn_21_1).append(stackIn_22_2).append(')').toString());
        }
    }
}
