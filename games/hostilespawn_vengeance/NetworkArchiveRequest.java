/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class NetworkArchiveRequest extends ArchiveRequest {
    static java.math.BigInteger field_z;
    byte field_B;
    PacketBuffer field_C;
    static PcmSample[] field_A;
    int field_x;
    static RgbSprite field_y;

    final byte[] getData(byte param0) {
        if (this.field_v ||
          this.field_C.field_i < -this.field_B + this.field_C.field_n.length) {
          throw new RuntimeException();
        }
        if (param0 != 127) {
          NetworkArchiveRequest.getFullscreenOverlayWidth(46);
        }
        return this.field_C.field_n;
    }

    final static boolean openHttpUrlOnWindows(int param0, String param1) {
        int var3 = 0;
        String var2 = null;
        Exception var2_ref = null;
        RuntimeException var2_ref2 = null;
        int var4 = 0;
        RuntimeException stackIn_25_0 = null;
        StringBuilder stackIn_25_1 = null;
        String stackIn_26_2 = null;
        Throwable decompiledCaughtException = null;
        var4 = HostileSpawn.field_I ? 1 : 0;
        try {
          try {
            if (param0 != 26) {
              NetworkArchiveRequest.getFullscreenOverlayWidth(77);
            }
            if (!PlatformTaskDispatcher.field_c.startsWith("win")) {
              return false;
            }
            if (!param1.startsWith("http://") &&
              !param1.startsWith("https://")) {
              return false;
            }
            var2 = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789?&=,.%+-_#:/*";
            for (var3 = 0; param1.length() > var3; var3++) {
              if (-1 == var2.indexOf((int) param1.charAt(var3))) {
                return false;
              }
            }
            Runtime.getRuntime().exec("cmd /c start \"j\" \"" + param1 + "\"");
            return true;
          } catch (java.lang.Exception decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var2_ref = (Exception) (Object) decompiledCaughtException;
            return false;
          }
        } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
          decompiledCaughtException = decompiledCaughtParameter1;
          var2_ref2 = (RuntimeException) (Object) decompiledCaughtException;
          stackIn_25_0 = var2_ref2;
          stackIn_25_1 = new StringBuilder().append("lm.O(").append(param0).append(',');
          if (param1 == null) {
            stackIn_26_2 = "null";
          } else {
            stackIn_26_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_25_0), ((StringBuilder) (Object) stackIn_25_1).append(stackIn_26_2).append(')').toString());
        }
    }

    public static void clearNetworkRequestStatics(boolean param0) {
        if (!param0) {
          WorldObject var2 = (WorldObject) null;
          NetworkArchiveRequest.hasClearProjectilePath((WorldObject) null, (WorldObject) null, 66);
        }
        field_y = null;
        field_z = null;
        field_A = null;
    }

    final static int getFullscreenOverlayWidth(int param0) {
        if (param0 != 0) {
          String var2 = (String) null;
          NetworkArchiveRequest.openHttpUrlOnWindows(-49, (String) null);
        }
        return -CredentialPayloadWriter.field_f + RoutefindingAndMeshBuckets.field_d;
    }

    final int getProgressPercent(int param0) {
        if (null == this.field_C) {
          return 0;
        }
        if (param0 > -72) {
          this.field_x = -24;
        }
        return 100 * this.field_C.field_i / (-this.field_B + this.field_C.field_n.length);
    }

    NetworkArchiveRequest() {
    }

    final static boolean hasClearProjectilePath(WorldObject param0, WorldObject param1, int param2) {
        int var10 = 0;
        RuntimeException stackIn_22_0 = null;
        StringBuilder stackIn_22_1 = null;
        String stackIn_23_2 = null;
        StringBuilder stackIn_25_1 = null;
        String stackIn_26_2 = null;
        RuntimeException decompiledCaughtException = null;
        double var3_double = 0.0;
        RuntimeException var3 = null;
        double var5 = 0.0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var11 = 0;
        var11 = HostileSpawn.field_I ? 1 : 0;
        try {
          HighscoreSubmissionAndContactSupport.field_d.field_i = 13;
          HighscoreSubmissionAndContactSupport.field_d.field_j.copyCoordinatesFrom((byte) 46, param1.field_j);
          HighscoreSubmissionAndContactSupport.field_d.field_l.setCoordinates(param1.field_l.field_a - 0.5, param1.field_l.field_f - 0.5, 1);
          if (0.0 > HighscoreSubmissionAndContactSupport.field_d.field_l.field_a) {
            HighscoreSubmissionAndContactSupport.field_d.field_l.field_a = HighscoreSubmissionAndContactSupport.field_d.field_l.field_a + 1.0;
            HighscoreSubmissionAndContactSupport.field_d.field_j.field_g = HighscoreSubmissionAndContactSupport.field_d.field_j.field_g - 1;
          }
          if (0.0 > HighscoreSubmissionAndContactSupport.field_d.field_l.field_f) {
            HighscoreSubmissionAndContactSupport.field_d.field_l.field_f = HighscoreSubmissionAndContactSupport.field_d.field_l.field_f + 1.0;
            HighscoreSubmissionAndContactSupport.field_d.field_j.field_e = HighscoreSubmissionAndContactSupport.field_d.field_j.field_e - 1;
          }
          HighscoreSubmissionAndContactSupport.field_d.field_c = LabeledWidgetContainer.getWorldObjectHeading(-12149, param1, param0);
          var3_double = param0.field_l.field_f + (double)param0.field_j.field_e;
          var5 = param0.field_l.field_a + (double)param0.field_j.field_g;
          HighscoreSubmissionAndContactSupport.field_d.field_l.offsetAlongHeading(20, (byte) 94, HighscoreSubmissionAndContactSupport.field_d.field_c);
          var7 = 0;
          var8 = param0.field_j.getClampedTileIndex(-4);
          var9 = AccountSessionSnapshot.field_a.field_c[var8];
          AccountSessionSnapshot.field_a.field_c[var8] = 0;
          if (param2 > -40) {
            field_z = (java.math.BigInteger) null;
          }
          for (var10 = 0; var10 < 100; var10++) {
            HighscoreSubmissionAndContactSupport.field_d.normalizeGridCoordinates(8573);
            var7 = AccountSessionSnapshot.field_a.field_c[HighscoreSubmissionAndContactSupport.field_d.field_j.getClampedTileIndex(-4)];
            if (var7 != 2 &&
              !HighscoreSubmissionAndContactSupport.field_d.isWithinPickupReach(var3_double, var5, 29821)) {
              HighscoreSubmissionAndContactSupport.field_d.field_l.offsetAlongHeading(2, (byte) 94, HighscoreSubmissionAndContactSupport.field_d.field_c);
              continue;
            }
            break;
          }
          AccountSessionSnapshot.field_a.field_c[var8] = var9;
          return (var7 != 2);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_22_0 = var3;
          stackIn_22_1 = new StringBuilder().append("lm.F(");
          if (param0 == null) {
            stackIn_23_2 = "null";
          } else {
            stackIn_23_2 = "{...}";
          }
          stackIn_25_1 = ((StringBuilder) (Object) stackIn_22_1).append(stackIn_23_2).append(',');
          if (param1 == null) {
            stackIn_26_2 = "null";
          } else {
            stackIn_26_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_22_0), ((StringBuilder) (Object) stackIn_25_1).append(stackIn_26_2).append(',').append(param2).append(')').toString());
        }
    }

    static {
        field_z = new java.math.BigInteger("65537");
        field_A = new PcmSample[26];
    }
}
