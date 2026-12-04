/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ModelMeshGeometry {
    short field_r;
    int[] field_o;
    int[] field_Q;
    private boolean field_O;
    short[] field_B;
    byte field_f;
    short[] field_I;
    int[] field_a;
    short[] field_t;
    short[] field_L;
    short[] field_d;
    short[] field_v;
    int[] field_M;
    short[] field_u;
    int field_h;
    short[] field_C;
    short[] field_P;
    int field_b;
    short[] field_z;
    int[] field_p;
    int field_A;
    int[] field_e;
    short[] field_y;
    int field_N;
    static IntrusiveDeque field_w;
    int field_J;
    short[] field_H;
    int[] field_j;
    short[] field_F;
    short field_q;
    short field_K;
    short[] field_g;
    int[] field_i;
    short[] field_n;
    int[] field_k;
    short[] field_m;
    short[] field_D;
    short[] field_G;
    static int[] field_c;
    int field_s;
    static SystemTask field_l;
    byte[] field_x;

    final void scaleVertices(int param0, int param1, int param2, int param3, boolean param4) {
        boolean var7 = (AceOfSkies.obfuscationControl);
        try {
          if (param4) {
            this.translateVertices(-126, 92, 16, -17);
          }
          int var6_int = 0;
          while (var6_int < this.field_r) {
            this.field_z[var6_int] = (short)(this.field_z[var6_int] * param0 / param1);
            this.field_P[var6_int] = (short)(this.field_P[var6_int] * param2 / param1);
            this.field_F[var6_int] = (short)(this.field_F[var6_int] * param3 / param1);
            var6_int++;
            if (var7) {
              return;
            }
          }
          this.invalidateMeshBounds(92);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var6 = decompiledCaughtException;
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) var6), "wu.A(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ')');
        }
    }

    private final void invalidateMeshBounds(int param0) {
        try {
          this.field_O = false;
          if (param0 < 34) {
            this.translateVertices(15, 71, -46, 71);
          }
        } catch (RuntimeException runtimeException) {
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "wu.C(" + param0 + ')');
        }
    }

    final void translateVertices(int param0, int param1, int param2, int param3) {
        boolean var6 = (AceOfSkies.obfuscationControl);
        try {
          if (param1 < 93) {
            field_w = (IntrusiveDeque) null;
          }
          int var5_int = 0;
          while (var5_int < this.field_r) {
            this.field_z[var5_int] = (short)(this.field_z[var5_int] + param0);
            this.field_P[var5_int] = (short)(this.field_P[var5_int] + param2);
            this.field_F[var5_int] = (short)(this.field_F[var5_int] + param3);
            var5_int++;
            if (var6) {
              return;
            }
          }
          this.invalidateMeshBounds(76);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var5 = decompiledCaughtException;
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) var5), "wu.G(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ')');
        }
    }

    public static void clearMeshGeometrySharedReferences(boolean param0) {
        try {
          field_l = null;
          field_w = null;
          field_c = null;
          if (!param0) {
            field_w = (IntrusiveDeque) null;
          }
        } catch (RuntimeException runtimeException) {
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "wu.D(" + param0 + ')');
        }
    }

    final static void a(int param0, boolean param1, java.awt.Component param2, SystemTaskService param3, int param4, CrossfadingMidiPcmStream param5) {
        String stackIn_7_2 = null;
        String stackIn_11_2 = null;
        String stackIn_15_2 = null;
        try {
          OpenGlFramebuffer.initializeClientAudioOutputs(41, param3, param2, param0, param1, param5, param0, 1024);
          if (param4 != 32767) {
            ModelMeshGeometry.a(47, false, (java.awt.Component) null, (SystemTaskService) null, 11, (CrossfadingMidiPcmStream) null);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException runtimeException = decompiledCaughtException;
          RuntimeException stackIn_6_0 = runtimeException;
          StringBuilder stackIn_6_1 = new StringBuilder().append("wu.F(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          StringBuilder stackIn_10_1 = ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',');
          if (param3 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          StringBuilder stackIn_14_1 = ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',').append(param4).append(',');
          if (param5 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(')').toString());
        }
    }

    final void b(int param0) {
        boolean var12 = (AceOfSkies.obfuscationControl);
        try {
          if (this.field_O) {
            return;
          }
          this.field_O = true;
          int var2_int = 32767;
          int var3 = 32767;
          int var4 = param0;
          int var5 = -32768;
          int var6 = -32768;
          int var7 = -32768;
          int var8 = 0;
          while (var8 < this.field_r) {
            int var9 = this.field_z[var8];
            int var10 = this.field_P[var8];
            int var11 = this.field_F[var8];
            if (var12) {
              return;
            }
            if (var2_int > var9) {
              var2_int = var9;
            }
            if (var9 > var5) {
              var5 = var9;
            }
            if (var6 < var10) {
              var6 = var10;
            }
            if (var10 < var3) {
              var3 = var10;
            }
            if (var11 < var4) {
              var4 = var11;
            }
            if (var11 > var7) {
              var7 = var11;
            }
            var8++;
          }
          this.field_N = var2_int;
          this.field_s = var4;
          this.field_h = var6;
          this.field_b = var5;
          this.field_J = var3;
          this.field_A = var7;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException runtimeException = decompiledCaughtException;
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "wu.B(" + param0 + ')');
        }
    }

    final static void a(int param0, ResourceArchive param1) {
        String stackIn_313_2 = null;
        try {
          LegacyOpenGlCubeTexture.field_q = param1;
          byte[] var2 = OpenGlRendererNativeHeap.a(83, "gamename");
          if (null != var2) {
            UiWidget.a(0, var2);
          }
          byte[] var2Lifetime1 = OpenGlRendererNativeHeap.a(63, "youwon");
          if (null != var2Lifetime1) {
            UiWidget.a(0, var2Lifetime1);
          }
          byte[] var2Lifetime2 = OpenGlRendererNativeHeap.a(76, "institle");
          if (var2Lifetime2 != null) {
            InstructionsAndAccountPromptText.field_b = UiWidget.a(0, var2Lifetime2);
          }
          byte[] var2Lifetime3 = OpenGlRendererNativeHeap.a(121, "pausetitle");
          if (var2Lifetime3 != null) {
            CommonUiAssetLoader.field_c = UiWidget.a(0, var2Lifetime3);
          }
          byte[] var2Lifetime4 = OpenGlRendererNativeHeap.a(110, "settingstitle");
          if (var2Lifetime4 != null) {
            OpenGlWaterReflectionEffect.field_m = UiWidget.a(0, var2Lifetime4);
          }
          byte[] var2Lifetime5 = OpenGlRendererNativeHeap.a(46, "scoretitle");
          if (var2Lifetime5 != null) {
            OpenGlVolumeTextureData.field_c = UiWidget.a(0, var2Lifetime5);
          }
          byte[] var2Lifetime6 = OpenGlRendererNativeHeap.a(97, "wavetitle");
          if (var2Lifetime6 != null) {
            RendererTransform.field_a = UiWidget.a(0, var2Lifetime6);
          }
          byte[] var2Lifetime7 = OpenGlRendererNativeHeap.a(47, "nametitle");
          if (var2Lifetime7 != null) {
            SoundCache.field_f = UiWidget.a(0, var2Lifetime7);
          }
          byte[] var2Lifetime8 = OpenGlRendererNativeHeap.a(49, "bsths");
          if (var2Lifetime8 != null) {
            TextHotspotBounds.field_l = UiWidget.a(0, var2Lifetime8);
          }
          byte[] var2Lifetime9 = OpenGlRendererNativeHeap.a(63, "myhs");
          if (var2Lifetime9 != null) {
            OpenGlRenderer.field_zc = UiWidget.a(0, var2Lifetime9);
          }
          byte[] var2Lifetime10 = OpenGlRendererNativeHeap.a(37, "allhs");
          if (var2Lifetime10 != null) {
            MenuCaptionState.field_a = UiWidget.a(0, var2Lifetime10);
          }
          byte[] var2Lifetime11 = OpenGlRendererNativeHeap.a(91, "thisishidden");
          if (var2Lifetime11 != null) {
            NodeHashTableIterator.field_c = UiWidget.a(0, var2Lifetime11);
          }
          byte[] var2Lifetime12 = OpenGlRendererNativeHeap.a(57, "orbcoin");
          if (null != var2Lifetime12) {
            OpenGlWaterReflectionEffect.field_e = UiWidget.a(0, var2Lifetime12);
          }
          byte[] var2Lifetime13 = OpenGlRendererNativeHeap.a(63, "unknownstuff");
          if (null != var2Lifetime13) {
            PasswordValidator.field_g = UiWidget.a(0, var2Lifetime13);
          }
          byte[] var2Lifetime14 = OpenGlRendererNativeHeap.a(73, "orbpoints");
          if (var2Lifetime14 != null) {
            OpenGlDynamicVertexResources.field_c = UiWidget.a(0, var2Lifetime14);
          }
          byte[] var2Lifetime15 = OpenGlRendererNativeHeap.a(96, "achievethisgame");
          if (var2Lifetime15 != null) {
            NumericLoginCredentials.field_d = UiWidget.a(0, var2Lifetime15);
          }
          byte[] var2Lifetime16 = OpenGlRendererNativeHeap.a(37, "achieve");
          if (var2Lifetime16 != null) {
            OpenGlIndexBuffer.field_p = UiWidget.a(0, var2Lifetime16);
          }
          byte[] var2Lifetime17 = OpenGlRendererNativeHeap.a(85, "thousandseperator");
          if (var2Lifetime17 != null) {
            IntrusiveDeque.thousandsSeparator = UiWidget.a(0, var2Lifetime17);
          }
          byte[] var2Lifetime18 = OpenGlRendererNativeHeap.a(38, "classicmodeonly");
          if (null != var2Lifetime18) {
            ViewportSizingController.field_g = UiWidget.a(0, var2Lifetime18);
          }
          byte[] var2Lifetime19 = OpenGlRendererNativeHeap.a(104, "startgame");
          if (var2Lifetime19 != null) {
            HighscoreNameEntry.field_c = UiWidget.a(0, var2Lifetime19);
          }
          byte[] var2Lifetime20 = OpenGlRendererNativeHeap.a(102, "startarcadegame");
          if (var2Lifetime20 != null) {
            LoginCaptionsAndSpriteLoader.field_f = UiWidget.a(0, var2Lifetime20);
          }
          byte[] var2Lifetime21 = OpenGlRendererNativeHeap.a(83, "arcadescores");
          if (null != var2Lifetime21) {
            ArchiveSourceManager.field_i = UiWidget.a(0, var2Lifetime21);
          }
          byte[] var2Lifetime22 = OpenGlRendererNativeHeap.a(94, "regularscores");
          if (var2Lifetime22 != null) {
            NameBasedLoginCredentials.field_c = UiWidget.a(0, var2Lifetime22);
          }
          byte[] var2Lifetime23 = OpenGlRendererNativeHeap.a(103, "settings");
          if (null != var2Lifetime23) {
            ConfirmedEmailAvailabilityValidator.field_l = UiWidget.a(0, var2Lifetime23);
          }
          byte[] var2Lifetime24 = OpenGlRendererNativeHeap.a(89, "wave_announce,0");
          if (var2Lifetime24 != null) {
            CanvasImageBuffer.classicWaveMessages[0] = UiWidget.a(0, var2Lifetime24);
          }
          byte[] var2Lifetime25 = OpenGlRendererNativeHeap.a(110, "wave_announce,1");
          if (var2Lifetime25 != null) {
            CanvasImageBuffer.classicWaveMessages[1] = UiWidget.a(0, var2Lifetime25);
          }
          byte[] var2Lifetime26 = OpenGlRendererNativeHeap.a(94, "wave_announce,2");
          if (null != var2Lifetime26) {
            CanvasImageBuffer.classicWaveMessages[2] = UiWidget.a(0, var2Lifetime26);
          }
          byte[] var2Lifetime27 = OpenGlRendererNativeHeap.a(75, "wave_announce,3");
          if (null != var2Lifetime27) {
            CanvasImageBuffer.classicWaveMessages[3] = UiWidget.a(0, var2Lifetime27);
          }
          byte[] var2Lifetime28 = OpenGlRendererNativeHeap.a(100, "wave_announce,4");
          if (var2Lifetime28 != null) {
            CanvasImageBuffer.classicWaveMessages[4] = UiWidget.a(0, var2Lifetime28);
          }
          byte[] var2Lifetime29 = OpenGlRendererNativeHeap.a(75, "wave_announce,5");
          if (null != var2Lifetime29) {
            CanvasImageBuffer.classicWaveMessages[5] = UiWidget.a(0, var2Lifetime29);
          }
          byte[] var2Lifetime30 = OpenGlRendererNativeHeap.a(87, "wave_announce,6");
          if (null != var2Lifetime30) {
            CanvasImageBuffer.classicWaveMessages[6] = UiWidget.a(0, var2Lifetime30);
          }
          byte[] var2Lifetime31 = OpenGlRendererNativeHeap.a(89, "wave_announce,7");
          if (null != var2Lifetime31) {
            CanvasImageBuffer.classicWaveMessages[7] = UiWidget.a(0, var2Lifetime31);
          }
          byte[] var2Lifetime32 = OpenGlRendererNativeHeap.a(118, "wave_announce,8");
          if (null != var2Lifetime32) {
            CanvasImageBuffer.classicWaveMessages[8] = UiWidget.a(0, var2Lifetime32);
          }
          byte[] var2Lifetime33 = OpenGlRendererNativeHeap.a(108, "wave_announce,9");
          if (var2Lifetime33 != null) {
            CanvasImageBuffer.classicWaveMessages[9] = UiWidget.a(0, var2Lifetime33);
          }
          byte[] var2Lifetime34 = OpenGlRendererNativeHeap.a(127, "wave_announce,10");
          if (var2Lifetime34 != null) {
            CanvasImageBuffer.classicWaveMessages[10] = UiWidget.a(0, var2Lifetime34);
          }
          byte[] var2Lifetime35 = OpenGlRendererNativeHeap.a(77, "wave_announce,11");
          if (var2Lifetime35 != null) {
            CanvasImageBuffer.classicWaveMessages[11] = UiWidget.a(0, var2Lifetime35);
          }
          byte[] var2Lifetime36 = OpenGlRendererNativeHeap.a(44, "wave_announce,12");
          if (null != var2Lifetime36) {
            CanvasImageBuffer.classicWaveMessages[12] = UiWidget.a(0, var2Lifetime36);
          }
          byte[] var2Lifetime37 = OpenGlRendererNativeHeap.a(101, "wave_announce,13");
          if (null != var2Lifetime37) {
            CanvasImageBuffer.classicWaveMessages[13] = UiWidget.a(0, var2Lifetime37);
          }
          byte[] var2Lifetime38 = OpenGlRendererNativeHeap.a(70, "wave_announce,14");
          if (var2Lifetime38 != null) {
            CanvasImageBuffer.classicWaveMessages[14] = UiWidget.a(0, var2Lifetime38);
          }
          byte[] var2Lifetime39 = OpenGlRendererNativeHeap.a(80, "wave_announce,15");
          if (var2Lifetime39 != null) {
            CanvasImageBuffer.classicWaveMessages[15] = UiWidget.a(0, var2Lifetime39);
          }
          byte[] var2Lifetime40 = OpenGlRendererNativeHeap.a(63, "wave_announce,16");
          if (var2Lifetime40 != null) {
            CanvasImageBuffer.classicWaveMessages[16] = UiWidget.a(0, var2Lifetime40);
          }
          byte[] var2Lifetime41 = OpenGlRendererNativeHeap.a(105, "wave_announce,17");
          if (var2Lifetime41 != null) {
            CanvasImageBuffer.classicWaveMessages[17] = UiWidget.a(0, var2Lifetime41);
          }
          byte[] var2Lifetime42 = OpenGlRendererNativeHeap.a(117, "wave_announce,18");
          if (null != var2Lifetime42) {
            CanvasImageBuffer.classicWaveMessages[18] = UiWidget.a(0, var2Lifetime42);
          }
          byte[] var2Lifetime43 = OpenGlRendererNativeHeap.a(59, "wave_announce,19");
          if (var2Lifetime43 != null) {
            CanvasImageBuffer.classicWaveMessages[19] = UiWidget.a(0, var2Lifetime43);
          }
          byte[] var2Lifetime44 = OpenGlRendererNativeHeap.a(44, "wave_announce,20");
          if (null != var2Lifetime44) {
            CanvasImageBuffer.classicWaveMessages[20] = UiWidget.a(0, var2Lifetime44);
          }
          byte[] var2Lifetime45 = OpenGlRendererNativeHeap.a(112, "powerup_messages,0");
          if (var2Lifetime45 != null) {
            TextureFilter.field_c[0] = UiWidget.a(0, var2Lifetime45);
          }
          byte[] var2Lifetime46 = OpenGlRendererNativeHeap.a(66, "powerup_messages,1");
          if (null != var2Lifetime46) {
            TextureFilter.field_c[1] = UiWidget.a(0, var2Lifetime46);
          }
          byte[] var2Lifetime47 = OpenGlRendererNativeHeap.a(73, "powerup_messages,2");
          if (null != var2Lifetime47) {
            TextureFilter.field_c[2] = UiWidget.a(0, var2Lifetime47);
          }
          byte[] var2Lifetime48 = OpenGlRendererNativeHeap.a(127, "powerup_messages,3");
          if (null != var2Lifetime48) {
            TextureFilter.field_c[3] = UiWidget.a(0, var2Lifetime48);
          }
          byte[] var2Lifetime49 = OpenGlRendererNativeHeap.a(67, "achievement_names,0");
          if (null != var2Lifetime49) {
            SoftwareFramebuffer.field_a[0] = UiWidget.a(0, var2Lifetime49);
          }
          byte[] var2Lifetime50 = OpenGlRendererNativeHeap.a(98, "achievement_names,1");
          if (null != var2Lifetime50) {
            SoftwareFramebuffer.field_a[1] = UiWidget.a(0, var2Lifetime50);
          }
          byte[] var2Lifetime51 = OpenGlRendererNativeHeap.a(103, "achievement_names,2");
          if (null != var2Lifetime51) {
            SoftwareFramebuffer.field_a[2] = UiWidget.a(0, var2Lifetime51);
          }
          byte[] var2Lifetime52 = OpenGlRendererNativeHeap.a(42, "achievement_names,3");
          if (var2Lifetime52 != null) {
            SoftwareFramebuffer.field_a[3] = UiWidget.a(0, var2Lifetime52);
          }
          byte[] var2Lifetime53 = OpenGlRendererNativeHeap.a(121, "achievement_names,4");
          if (var2Lifetime53 != null) {
            SoftwareFramebuffer.field_a[4] = UiWidget.a(0, var2Lifetime53);
          }
          byte[] var2Lifetime54 = OpenGlRendererNativeHeap.a(113, "achievement_names,5");
          if (var2Lifetime54 != null) {
            SoftwareFramebuffer.field_a[5] = UiWidget.a(0, var2Lifetime54);
          }
          byte[] var2Lifetime55 = OpenGlRendererNativeHeap.a(84, "achievement_names,6");
          if (null != var2Lifetime55) {
            SoftwareFramebuffer.field_a[6] = UiWidget.a(0, var2Lifetime55);
          }
          byte[] var2Lifetime56 = OpenGlRendererNativeHeap.a(75, "achievement_names,7");
          if (null != var2Lifetime56) {
            SoftwareFramebuffer.field_a[7] = UiWidget.a(0, var2Lifetime56);
          }
          byte[] var2Lifetime57 = OpenGlRendererNativeHeap.a(99, "achievement_names,8");
          if (null != var2Lifetime57) {
            SoftwareFramebuffer.field_a[8] = UiWidget.a(0, var2Lifetime57);
          }
          byte[] var2Lifetime58 = OpenGlRendererNativeHeap.a(106, "achievement_criteria,0");
          if (null != var2Lifetime58) {
            AchievementDescriptionsAndLogoMeshes.field_b[0] = UiWidget.a(0, var2Lifetime58);
          }
          byte[] var2Lifetime59 = OpenGlRendererNativeHeap.a(117, "achievement_criteria,1");
          if (null != var2Lifetime59) {
            AchievementDescriptionsAndLogoMeshes.field_b[1] = UiWidget.a(0, var2Lifetime59);
          }
          byte[] var2Lifetime60 = OpenGlRendererNativeHeap.a(78, "achievement_criteria,2");
          if (var2Lifetime60 != null) {
            AchievementDescriptionsAndLogoMeshes.field_b[2] = UiWidget.a(0, var2Lifetime60);
          }
          byte[] var2Lifetime61 = OpenGlRendererNativeHeap.a(35, "achievement_criteria,3");
          if (null != var2Lifetime61) {
            AchievementDescriptionsAndLogoMeshes.field_b[3] = UiWidget.a(0, var2Lifetime61);
          }
          byte[] var2Lifetime62 = OpenGlRendererNativeHeap.a(65, "achievement_criteria,4");
          if (null != var2Lifetime62) {
            AchievementDescriptionsAndLogoMeshes.field_b[4] = UiWidget.a(0, var2Lifetime62);
          }
          byte[] var2Lifetime63 = OpenGlRendererNativeHeap.a(99, "achievement_criteria,5");
          if (null != var2Lifetime63) {
            AchievementDescriptionsAndLogoMeshes.field_b[5] = UiWidget.a(0, var2Lifetime63);
          }
          byte[] var2Lifetime64 = OpenGlRendererNativeHeap.a(82, "achievement_criteria,6");
          if (var2Lifetime64 != null) {
            AchievementDescriptionsAndLogoMeshes.field_b[6] = UiWidget.a(0, var2Lifetime64);
          }
          byte[] var2Lifetime65 = OpenGlRendererNativeHeap.a(123, "achievement_criteria,7");
          if (var2Lifetime65 != null) {
            AchievementDescriptionsAndLogoMeshes.field_b[7] = UiWidget.a(0, var2Lifetime65);
          }
          byte[] var2Lifetime66 = OpenGlRendererNativeHeap.a(48, "achievement_criteria,8");
          if (var2Lifetime66 != null) {
            AchievementDescriptionsAndLogoMeshes.field_b[8] = UiWidget.a(0, var2Lifetime66);
          }
          byte[] var2Lifetime67 = OpenGlRendererNativeHeap.a(68, "score_colon_space");
          if (null != var2Lifetime67) {
            UiWidget.a(0, var2Lifetime67);
          }
          byte[] var2Lifetime68 = OpenGlRendererNativeHeap.a(79, "instructions_pages,0");
          if (var2Lifetime68 != null) {
            OpenGlShaderProgram.field_a[0] = UiWidget.a(0, var2Lifetime68);
          }
          byte[] var2Lifetime69 = OpenGlRendererNativeHeap.a(102, "instructions_pages,1");
          if (var2Lifetime69 != null) {
            OpenGlShaderProgram.field_a[1] = UiWidget.a(0, var2Lifetime69);
          }
          byte[] var2Lifetime70 = OpenGlRendererNativeHeap.a(54, "instructions_pages,2");
          if (null != var2Lifetime70) {
            OpenGlShaderProgram.field_a[2] = UiWidget.a(0, var2Lifetime70);
          }
          byte[] var2Lifetime71 = OpenGlRendererNativeHeap.a(105, "instructions_pages,3");
          if (null != var2Lifetime71) {
            OpenGlShaderProgram.field_a[3] = UiWidget.a(0, var2Lifetime71);
          }
          byte[] var2Lifetime72 = OpenGlRendererNativeHeap.a(95, "purchasables,0");
          if (var2Lifetime72 != null) {
            ConfirmedEmailAvailabilityValidator.field_e[0] = UiWidget.a(0, var2Lifetime72);
          }
          byte[] var2Lifetime73 = OpenGlRendererNativeHeap.a(55, "purchasables,1");
          if (var2Lifetime73 != null) {
            ConfirmedEmailAvailabilityValidator.field_e[1] = UiWidget.a(0, var2Lifetime73);
          }
          byte[] var2Lifetime74 = OpenGlRendererNativeHeap.a(109, "purchasables,2");
          if (var2Lifetime74 != null) {
            ConfirmedEmailAvailabilityValidator.field_e[2] = UiWidget.a(0, var2Lifetime74);
          }
          byte[] var2Lifetime75 = OpenGlRendererNativeHeap.a(35, "purchasables,3");
          if (null != var2Lifetime75) {
            ConfirmedEmailAvailabilityValidator.field_e[3] = UiWidget.a(0, var2Lifetime75);
          }
          byte[] var2Lifetime76 = OpenGlRendererNativeHeap.a(125, "purchasables,4");
          if (null != var2Lifetime76) {
            ConfirmedEmailAvailabilityValidator.field_e[4] = UiWidget.a(0, var2Lifetime76);
          }
          byte[] var2Lifetime77 = OpenGlRendererNativeHeap.a(48, "purchasables,5");
          if (null != var2Lifetime77) {
            ConfirmedEmailAvailabilityValidator.field_e[5] = UiWidget.a(0, var2Lifetime77);
          }
          byte[] var2Lifetime78 = OpenGlRendererNativeHeap.a(107, "purchasables,6");
          if (var2Lifetime78 != null) {
            ConfirmedEmailAvailabilityValidator.field_e[6] = UiWidget.a(0, var2Lifetime78);
          }
          byte[] var2Lifetime79 = OpenGlRendererNativeHeap.a(118, "purchasemessages,0");
          if (null != var2Lifetime79) {
            HardwareTextureFallbackEffect.upgradeLabels[0] = UiWidget.a(0, var2Lifetime79);
          }
          byte[] var2Lifetime80 = OpenGlRendererNativeHeap.a(97, "purchasemessages,1");
          if (var2Lifetime80 != null) {
            HardwareTextureFallbackEffect.upgradeLabels[1] = UiWidget.a(0, var2Lifetime80);
          }
          byte[] var2Lifetime81 = OpenGlRendererNativeHeap.a(72, "purchasemessages,2");
          if (null != var2Lifetime81) {
            HardwareTextureFallbackEffect.upgradeLabels[2] = UiWidget.a(0, var2Lifetime81);
          }
          if (param0 >= -35) {
            ModelMeshGeometry.clearMeshGeometrySharedReferences(true);
          }
          byte[] var2Lifetime82 = OpenGlRendererNativeHeap.a(80, "purchasemessages,3");
          if (null != var2Lifetime82) {
            HardwareTextureFallbackEffect.upgradeLabels[3] = UiWidget.a(0, var2Lifetime82);
          }
          byte[] var2Lifetime83 = OpenGlRendererNativeHeap.a(48, "purchasemessages,4");
          if (var2Lifetime83 != null) {
            HardwareTextureFallbackEffect.upgradeLabels[4] = UiWidget.a(0, var2Lifetime83);
          }
          byte[] var2Lifetime84 = OpenGlRendererNativeHeap.a(122, "purchasemessages,5");
          if (null != var2Lifetime84) {
            HardwareTextureFallbackEffect.upgradeLabels[5] = UiWidget.a(0, var2Lifetime84);
          }
          byte[] var2Lifetime85 = OpenGlRendererNativeHeap.a(109, "purchasemessages,6");
          if (var2Lifetime85 != null) {
            HardwareTextureFallbackEffect.upgradeLabels[6] = UiWidget.a(0, var2Lifetime85);
          }
          byte[] var2Lifetime86 = OpenGlRendererNativeHeap.a(85, "arcadeunlocked");
          if (null != var2Lifetime86) {
            DequeWidgetContainer.field_r = UiWidget.a(0, var2Lifetime86);
          }
          LegacyOpenGlCubeTexture.field_q = null;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var2_ref = decompiledCaughtException;
          RuntimeException stackIn_312_0 = var2_ref;
          StringBuilder stackIn_312_1 = new StringBuilder().append("wu.E(").append(param0).append(',');
          if (param1 == null) {
            stackIn_313_2 = "null";
          } else {
            stackIn_313_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_312_0), ((StringBuilder) (Object) stackIn_312_1).append(stackIn_313_2).append(')').toString());
        }
    }

    ModelMeshGeometry() {
        this.field_f = (byte) 0;
        this.field_O = false;
    }

    static {
        field_c = new int[8192];
        field_w = new IntrusiveDeque();
    }
}
