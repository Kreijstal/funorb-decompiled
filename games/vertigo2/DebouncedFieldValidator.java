/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class DebouncedFieldValidator implements FieldValidator {
    static String field_c;
    static String field_b;
    static UiPanel field_g;
    static int field_f;
    static int[] field_d;
    private long field_e;
    static String field_a;

    abstract String evaluateValidationMessage(int param0);

    public final void recordInputChange(int param0) {
        if (param0 != 18340) {
          return;
        }
        this.field_e = SpriteArchiveAndClientClock.correctedCurrentTimeMillis(57);
    }

    final static byte[] whirlpoolDigest(int param0, byte param1, int param2, byte[] param3) {
        int var5_int = 0;
        byte[] var4 = null;
        int var7 = 0;
        byte[] var9 = null;
        byte[] stackIn_9_0 = null;
        RuntimeException stackIn_12_0 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var4_ref = null;
        WhirlpoolHasher var5 = null;
        byte[] var6 = null;
        byte[] var8 = null;
        byte[] var10 = null;
        byte[] var11 = null;
        var7 = Vertigo2.field_L ? 1 : 0;
        try {
          if (param0 > 0) {
            var9 = new byte[param2];
            var4 = var9;
            for (var5_int = 0; var5_int < param2; var5_int++) {
              var9[var5_int] = param3[param0 + var5_int];
            }
          } else {
            var4 = param3;
          }
          var5 = new WhirlpoolHasher();
          var5.reset(8);
          var5.updateBits(var4, (long)(8 * param2), 127);
          var11 = new byte[64];
          var10 = var11;
          var6 = var10;
          var5.finishDigest(var11, 125, 0);
          if (param1 > -85) {
            var8 = (byte[]) null;
            DebouncedFieldValidator.whirlpoolDigest(-127, (byte) -38, -80, (byte[]) null);
          }
          stackIn_9_0 = var6;
          return stackIn_9_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4_ref = decompiledCaughtException;
          stackIn_12_0 = var4_ref;
          stackIn_12_1 = new StringBuilder().append("de.J(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_12_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(')').toString());
        }
    }

    public final String getValidationMessage(int param0) {
        if (param0 != -27183) {
          field_f = 93;
        }
        if (this.hasMissingInput(param0 + 14972)) {
          return null;
        }
        if (SpriteArchiveAndClientClock.correctedCurrentTimeMillis(88) < this.field_e + 350L) {
          return null;
        }
        return this.evaluateValidationMessage(param0 ^ 27232);
    }

    public static void clearStaticReferences(int param0) {
        if (param0 != 21283) {
          return;
        }
        field_c = null;
        field_b = null;
        field_g = null;
        field_a = null;
        field_d = null;
    }

    final static void storeAndSubmitCampaignProgress(int param0, CampaignProgressUpdate param1, int param2) {
        try {
          RasterSpanAndClientResources.field_a.addFirst(param1, false);
          UnderlinedLinkStyle.writeCampaignProgressPacket(-14499, param2, param1);
          if (param0 < 3) {
            field_a = (String) null;
          }
        } catch (RuntimeException runtimeException) {
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) runtimeException), "de.K(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ')');
        }
    }

    public final BirthDateValidationStatus getValidationStatus(int param0) {
        if (this.hasMissingInput(-12211)) {
          return LineTexturePrimitive.field_r;
        }
        if (param0 != -23996) {
          field_d = (int[]) null;
        }
        if (SpriteArchiveAndClientClock.correctedCurrentTimeMillis(54) < (350L + this.field_e)) {
          return ArchiveNetworkClient.field_n;
        }
        return this.evaluateValidationStatus((byte) 76);
    }

    abstract BirthDateValidationStatus evaluateValidationStatus(byte param0);

    static {
        field_c = "You are BLUE";
        field_b = "<%0> cannot join; the game has started.";
        field_d = new int[]{0, 4096, 5793, 7094, 8192, 9159, 10033, 10837, 11585, 12288, 12953, 13585, 14189, 14768, 15326, 15864, 16384, 16888, 17378, 17854, 18318, 18770, 19212, 19644, 20066, 20480, 20886, 21283, 21674, 22058, 22435, 22806, 23170, 23530, 23884, 24232, 24576, 24915, 25249, 25580, 25905, 26227, 26545, 26859, 27170, 27477, 27780, 28081, 28378, 28672, 28963, 29251, 29537, 29819, 30099, 30377, 30652, 30924, 31194, 31462, 31727, 31991, 32252, 32511, 32768, 33023, 33276, 33527, 33776, 34024, 34270, 34514, 34756, 34996, 35235, 35472, 35708, 35942, 36175, 36406, 36636, 36864, 37091, 37316, 37540, 37763, 37985, 38205, 38424, 38642, 38858, 39073, 39287, 39500, 39712, 39923, 40132, 40341, 40548, 40755, 40960, 41164, 41368, 41570, 41771, 41972, 42171, 42369, 42567, 42763, 42959, 43154, 43348, 43541, 43733, 43925, 44115, 44305, 44494, 44682, 44869, 45056, 45242, 45427, 45611, 45795, 45977, 46160, 46341, 46522, 46702, 46881, 47059, 47237, 47415, 47591, 47767, 47942, 48117, 48291, 48465, 48637, 48809, 48981, 49152, 49322, 49492, 49661, 49830, 49998, 50166, 50332, 50499, 50665, 50830, 50995, 51159, 51323, 51486, 51649, 51811, 51972, 52134, 52294, 52454, 52614, 52773, 52932, 53090, 53248, 53405, 53562, 53719, 53874, 54030, 54185, 54340, 54494, 54647, 54801, 54954, 55106, 55258, 55410, 55561, 55712, 55862, 56012, 56162, 56311, 56459, 56608, 56756, 56903, 57051, 57198, 57344, 57490, 57636, 57781, 57926, 58071, 58215, 58359, 58503, 58646, 58789, 58931, 59073, 59215, 59357, 59498, 59639, 59779, 59919, 60059, 60199, 60338, 60477, 60615, 60753, 60891, 61029, 61166, 61303, 61440, 61576, 61712, 61848, 61984, 62119, 62254, 62388, 62523, 62657, 62790, 62924, 63057, 63190, 63323, 63455, 63587, 63719, 63850, 63982, 64113, 64243, 64374, 64504, 64634, 64763, 64893, 65022, 65151, 65279, 65408};
        field_a = "Loading sound effects";
    }
}
