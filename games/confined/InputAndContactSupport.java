/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class InputAndContactSupport {
    static int field_b;
    static String field_a;

    final static void snapshotMouseInput(boolean param0) {
        Throwable decompiledCaughtException = null;
        Object var1 = null;
        var1 = EntityMotionSnapshot.field_a;
        synchronized (var1) {
          ExplosionEffect.field_L = ExplosionEffect.field_L + 1;
          Confined.field_I = BytePayloadReadRequest.field_n;
          IndexedSpriteState.field_l = AccountAndHighscoreSubmission.field_a;
          RadialSelectorWidget.field_R = EnemyFighter.field_Nb;
          GameSession.field_D = ConcussionMissile.field_cb;
          ConcussionMissile.field_cb = param0;
          ValidationStatusWidget.field_X = ModalDialogHost.field_K;
          ChargeCannonProjectile.field_hb = EmailValidationError.field_a;
          SoundCache.field_a = ByteStorage.field_f;
          ModalDialogHost.field_K = 0;
          CheckboxRenderer.field_f = ArchiveNameHashAndStartupState.field_e;
        }
    }

    final static void writeProgressSubmission(ProgressSubmissionRequest param0, int param1, int param2) {
        RuntimeException var3 = null;
        int var4 = 0;
        ProgressSubmissionRequest var5 = null;
        CipherPacketBuffer var6 = null;
        RuntimeException stackIn_5_0 = null;
        StringBuilder stackIn_5_1 = null;
        String stackIn_6_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var6 = CursorNodeHashTable.field_a;
          var6.writeCipheredByte(true, param2);
          var6.position = var6.position + 1;
          var4 = var6.position;
          var6.writeByte(100, 1);
          var6.writeByte(117, param0.field_r);
          var6.writeByte(param1 ^ 119, param0.field_u);
          var6.writeInt(-90, param0.field_n);
          var6.writeInt(-99, param0.field_v);
          var6.writeInt(-95, param0.field_m);
          var6.writeInt(-120, param0.field_q);
          var6.appendCrc32(26199, var4);
          var6.backpatchByteLength(25859, -var4 + var6.position);
          if (param1 == 0) {
            return;
          }
          var5 = (ProgressSubmissionRequest) null;
          InputAndContactSupport.writeProgressSubmission((ProgressSubmissionRequest) null, 93, 84);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_5_0 = var3;
          stackIn_5_1 = new StringBuilder().append("nh.C(");
          if (param0 == null) {
            stackIn_6_2 = "null";
          } else {
            stackIn_6_2 = "{...}";
          }
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) stackIn_5_0), ((StringBuilder) (Object) stackIn_5_1).append(stackIn_6_2).append(',').append(param1).append(',').append(param2).append(')').toString());
        }
    }

    public static void clearContactSupportStatics(boolean param0) {
        if (param0) {
          String var2 = (String) null;
          InputAndContactSupport.findPrimaryContactByName((String) null, -4);
          field_a = null;
          return;
        }
        field_a = null;
    }

    final static ContactEntry findPrimaryContactByName(String param0, int param1) {
        String var2 = null;
        ContactEntry var3 = null;
        String var4 = null;
        int var5 = 0;
        CharSequence var6 = null;
        CharSequence var7 = null;
        Object stackIn_3_0 = null;
        ContactEntry stackIn_15_0 = null;
        RuntimeException stackIn_20_0 = null;
        StringBuilder stackIn_20_1 = null;
        String stackIn_21_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2_ref = null;
        var5 = Confined.field_J ? 1 : 0;
        try {
          if (null == SkeletalAnimationRig.field_t) {
            stackIn_3_0 = null;
            return (ContactEntry) (stackIn_3_0);
          }
          var6 = (CharSequence) ((Object) param0);
          var2 = AccountNameAndChatSupport.normalizeAccountName(param1 + param1, var6);
          if (var2 == null) {
            var2 = param0;
          }
          var3 = (ContactEntry) (SkeletalAnimationRig.field_t.findFirstByKey((long)var2.hashCode(), -1));
          while (var3 != null) {
            var7 = (CharSequence) ((Object) var3.field_ob);
            var4 = AccountNameAndChatSupport.normalizeAccountName(param1 + 0, var7);
            if (var4 == null) {
              var4 = var3.field_ob;
            }
            if (var4.equals(var2)) {
              stackIn_15_0 = var3;
              return stackIn_15_0;
            }
            var3 = (ContactEntry) (SkeletalAnimationRig.field_t.findNextByKey(param1 ^ 114));
          }
          return null;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          stackIn_20_0 = var2_ref;
          stackIn_20_1 = new StringBuilder().append("nh.B(");
          if (param0 == null) {
            stackIn_21_2 = "null";
          } else {
            stackIn_21_2 = "{...}";
          }
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) stackIn_20_0), ((StringBuilder) (Object) stackIn_20_1).append(stackIn_21_2).append(',').append(param1).append(')').toString());
        }
    }

    static {
        field_a = "Discard";
    }
}
