/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class SoundCache {
    private ResourceArchive field_a;
    private IntrusiveNodeHashTable field_d;
    private ResourceArchive field_b;
    static String field_f;
    private IntrusiveNodeHashTable field_e;
    static String field_c;

    final PcmSample getSoundEffectByGroup(int param0, int param1, byte param2) {
        if (param2 == -84) {
          return this.loadSoundEffect((int[]) null, param2 ^ -21825, param0, param1);
        }
        this.field_e = (IntrusiveNodeHashTable) null;
        return this.loadSoundEffect((int[]) null, param2 ^ -21825, param0, param1);
    }

    final PcmSample getMusicSampleByGroup(int param0, int param1, byte param2) {
        if (param2 == 122) {
          return this.loadMusicSample(param1, param0, (int[]) null, (byte) 73);
        }
        int[] var5 = (int[]) null;
        PcmSample discarded$0 = this.loadSoundEffect((int[]) null, -25, -2, -31);
        return this.loadMusicSample(param1, param0, (int[]) null, (byte) 73);
    }

    private final PcmSample loadSoundEffect(int[] param0, int param1, int param2, int param3) {
        int var5_int = 0;
        RuntimeException var5 = null;
        long var6 = 0L;
        PcmSample var8 = null;
        SynthesizedSoundEffect var9 = null;
        PcmSample var10 = null;
        PcmSample stackIn_3_0 = null;
        Object stackIn_7_0 = null;
        Object stackIn_10_0 = null;
        PcmSample stackIn_16_0 = null;
        RuntimeException stackIn_19_0 = null;
        StringBuilder stackIn_19_1 = null;
        String stackIn_20_2 = null;
        RuntimeException decompiledCaughtException = null;
        PcmSample var8Lifetime1;
        try {
          var5_int = ((param3 & -805302273) << 4 | param3 >>> 12) ^ param2;
          var5_int = var5_int | param3 << 16;
          var6 = (long)var5_int;
          var8 = (PcmSample) (this.field_e.findByKey(var6, (byte) 98));
          if (var8 != null) {
            stackIn_3_0 = var8;
            return stackIn_3_0;
          }
          if (param0 != null &&
            param0[0] <= 0) {
            stackIn_7_0 = null;
            return (PcmSample) (stackIn_7_0);
          }
          var9 = SynthesizedSoundEffect.load(this.field_b, param3, param2);
          if (var9 == null) {
            stackIn_10_0 = null;
            return (PcmSample) (stackIn_10_0);
          }
          if (param1 != 21779) {
            this.field_a = (ResourceArchive) null;
          }
          var10 = var9.toPcmSample();
          var8Lifetime1 = var10;
          this.field_e.put(false, var6, var8Lifetime1);
          if (param0 != null) {
            param0[0] = param0[0] - var10.data.length;
          }
          stackIn_16_0 = var8Lifetime1;
          return stackIn_16_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_19_0 = var5;
          stackIn_19_1 = new StringBuilder().append("fi.J(");
          if (param0 == null) {
            stackIn_20_2 = "null";
          } else {
            stackIn_20_2 = "{...}";
          }
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) stackIn_19_0), ((StringBuilder) (Object) stackIn_19_1).append(stackIn_20_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    private final PcmSample loadMusicSampleByName(String param0, String param1, int[] param2, byte param3) {
        int var5_int = 0;
        RuntimeException var5 = null;
        int var6 = 0;
        int var7 = 0;
        Object stackIn_5_0 = null;
        PcmSample stackIn_7_0 = null;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var6 = 59 / ((param3 - 53) / 36);
          var5_int = this.field_a.getGroupIdByName(-1, param1);
          if (var5_int < 0) {
            return null;
          }
          var7 = this.field_a.getFileIdByName(param0, -115, var5_int);
          if (0 <= var7) {
            stackIn_7_0 = this.loadMusicSample(var5_int, var7, param2, (byte) 77);
            return stackIn_7_0;
          }
          stackIn_5_0 = null;
          return (PcmSample) (stackIn_5_0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_10_0 = var5;
          stackIn_10_1 = new StringBuilder().append("fi.B(");
          if (param0 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          stackIn_13_1 = ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',');
          if (param1 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          stackIn_16_1 = ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',');
          if (param2 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(',').append(param3).append(')').toString());
        }
    }

    final static EmailValidationError validateEmailDomain(byte param0, String param1) {
        int var2_int = 0;
        RuntimeException var2 = null;
        String[] var3 = null;
        String[] var4 = null;
        int var5 = 0;
        String var6 = null;
        EmailValidationError var7 = null;
        int var8 = 0;
        IntrusiveNode var9 = null;
        EmailValidationError stackIn_3_0 = null;
        EmailValidationError stackIn_6_0 = null;
        EmailValidationError stackIn_9_0 = null;
        EmailValidationError stackIn_16_0 = null;
        EmailValidationError stackIn_19_0 = null;
        RuntimeException stackIn_22_0 = null;
        StringBuilder stackIn_22_1 = null;
        String stackIn_23_2 = null;
        RuntimeException decompiledCaughtException = null;
        var8 = Torquing.field_u;
        try {
          var2_int = param1.length();
          if (var2_int == 0) {
            stackIn_3_0 = CheckboxRenderer.field_l;
            return stackIn_3_0;
          }
          if (var2_int > 255) {
            stackIn_6_0 = HorizontalCoordinateTextureOperation.field_s;
            return stackIn_6_0;
          }
          var3 = ToneCurveTextureOperation.splitStringOnCharacter('.', param1, 0);
          if (2 > var3.length) {
            stackIn_9_0 = CheckboxRenderer.field_l;
            return stackIn_9_0;
          }
          if (param0 > -90) {
            var9 = (IntrusiveNode) null;
            SoundCache.insertNodeAfter((IntrusiveNode) null, (IntrusiveNode) null, 124);
          }
          var4 = var3;
          var5 = 0;
          while (true) {
            if (var4.length <= var5) {
              stackIn_19_0 = IntHashTable.getNumericEmailDomainLabelError(4, var3[-1 + var3.length]);
              return stackIn_19_0;
            }
            var6 = var4[var5];
            var7 = TiledSpriteTextureOperation.validateEmailDomainLabel(false, var6);
            if (var7 == null) {
              var5++;
              continue;
            }
            break;
          }
          stackIn_16_0 = var7;
          return stackIn_16_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_22_0 = var2;
          stackIn_22_1 = new StringBuilder().append("fi.E(").append(param0).append(',');
          if (param1 == null) {
            stackIn_23_2 = "null";
          } else {
            stackIn_23_2 = "{...}";
          }
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) stackIn_22_0), ((StringBuilder) (Object) stackIn_22_1).append(stackIn_23_2).append(')').toString());
        }
    }

    private final PcmSample loadMusicSample(int param0, int param1, int[] param2, byte param3) {
        int var5_int = 0;
        RuntimeException var5 = null;
        long var6 = 0L;
        PcmSample var8 = null;
        VorbisSample var9 = null;
        int var10 = 0;
        PcmSample stackIn_3_0 = null;
        Object stackIn_11_0 = null;
        PcmSample stackIn_17_0 = null;
        RuntimeException stackIn_20_0 = null;
        StringBuilder stackIn_20_1 = null;
        String stackIn_21_2 = null;
        RuntimeException decompiledCaughtException = null;
        PcmSample var8Lifetime1;
        try {
          var5_int = (param0 << 4 & 65528 | param0 >>> 12) ^ param1;
          var5_int = var5_int | param0 << 16;
          var6 = (long)var5_int ^ 4294967296L;
          var8 = (PcmSample) (this.field_e.findByKey(var6, (byte) 91));
          if (var8 != null) {
            stackIn_3_0 = var8;
            return stackIn_3_0;
          }
          if (param2 != null &&
            param2[0] <= 0) {
            return null;
          }
          var10 = -73 % ((param3 + 23) / 49);
          var9 = (VorbisSample) (this.field_d.findByKey(var6, (byte) 83));
          if (var9 == null) {
            var9 = VorbisSample.load(this.field_a, param0, param1);
            if (var9 == null) {
              stackIn_11_0 = null;
              return (PcmSample) (stackIn_11_0);
            }
            this.field_d.put(false, var6, var9);
          }
          var8Lifetime1 = var9.decodeToPcm(param2);
          if (var8Lifetime1 == null) {
            return null;
          }
          var9.unlink(0);
          this.field_e.put(false, var6, var8Lifetime1);
          stackIn_17_0 = var8Lifetime1;
          return stackIn_17_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_20_0 = var5;
          stackIn_20_1 = new StringBuilder().append("fi.A(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_21_2 = "null";
          } else {
            stackIn_21_2 = "{...}";
          }
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) stackIn_20_0), ((StringBuilder) (Object) stackIn_20_1).append(stackIn_21_2).append(',').append(param3).append(')').toString());
        }
    }

    final static void insertNodeAfter(IntrusiveNode param0, IntrusiveNode param1, int param2) {
        try {
          if (null != param0.next) {
            param0.unlink(0);
          }
          if (param2 != -1240266932) {
            field_f = (String) null;
          }
          param0.next = param1.next;
          param0.previous = param1;
          param0.next.previous = param0;
          param0.previous.next = param0;
        } catch (RuntimeException runtimeException) {
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) runtimeException), "fi.D(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ')');
        }
    }

    public static void clearStaticReferences(int param0) {
        field_f = null;
        if (param0 < 62) {
          byte[] var2 = (byte[]) null;
          SoundCache.createBinaryBitmapFont((byte) 36, (byte[]) null);
          field_c = null;
          return;
        }
        field_c = null;
    }

    SoundCache(ResourceArchive param0, ResourceArchive param1) {
        this.field_d = new IntrusiveNodeHashTable(256);
        this.field_e = new IntrusiveNodeHashTable(256);
        try {
          this.field_a = param1;
          this.field_b = param0;
        } catch (RuntimeException runtimeException) {
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) runtimeException), "fi.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final PcmSample getMusicSampleByName(String param0, int param1, String param2) {
        RuntimeException var4 = null;
        PcmSample stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 >= -66) {
            this.field_e = (IntrusiveNodeHashTable) null;
          }
          stackIn_3_0 = this.loadMusicSampleByName(param0, param2, (int[]) null, (byte) 115);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_6_0 = var4;
          stackIn_6_1 = new StringBuilder().append("fi.G(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          stackIn_9_1 = ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(')').toString());
        }
    }

    final static BinaryBitmapFont createBinaryBitmapFont(byte param0, byte[] param1) {
        BinaryBitmapFont var2 = null;
        RuntimeException var2_ref = null;
        byte[] var3 = null;
        Object stackIn_2_0 = null;
        BinaryBitmapFont stackIn_6_0 = null;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 == null) {
            stackIn_2_0 = null;
            return (BinaryBitmapFont) (stackIn_2_0);
          }
          var2 = new BinaryBitmapFont(param1, PacketBuffer.field_o, LabeledWidgetContainer.field_G, MenuScreenState.field_b, PasswordValidator.field_o, SpriteAlphaBuffers.field_b);
          if (param0 != -9) {
            var3 = (byte[]) null;
            SoundCache.createBinaryBitmapFont((byte) 17, (byte[]) null);
          }
          TileTextureOperation.clearDecodedSpriteData(0);
          stackIn_6_0 = var2;
          return stackIn_6_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          stackIn_9_0 = var2_ref;
          stackIn_9_1 = new StringBuilder().append("fi.C(").append(param0).append(',');
          if (param1 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(')').toString());
        }
    }

    static {
        field_f = "This password contains your email address, and would be easy to guess";
        field_c = "If you do nothing the game will revert to normal view in <%0> second.";
    }
}
