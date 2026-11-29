/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class CampaignDataRequest extends IntrusiveNode {
    static int field_m;
    byte[] field_j;
    static IndexedSprite[] field_q;
    static String[] field_l;
    static String field_p;
    static int field_n;
    static String field_o;
    boolean field_i;
    static String field_k;
    static String field_h;

    public static void clearCampaignRequestStatics(byte param0) {
        field_o = null;
        field_h = null;
        field_l = null;
        field_p = null;
        if (param0 >= -119) {
          CampaignDataRequest.resendPendingProgressRequests(-53, -35);
        }
        field_q = null;
        field_k = null;
    }

    CampaignDataRequest() {
    }

    final static void resumeAccountCreation(byte param0) {
        if (param0 < 26) {
          String var2 = (String) null;
          CampaignDataRequest.validateEmailLocalPart((byte) 14, (String) null);
        }
        ProgressDialog.stageCredentialsAndOpenLogin(true, QuickChatPhraseRepository.field_a, 89, GuestPlayConfirmationForm.field_H);
        AchievementProgressRequest.field_h = true;
    }

    final static void resendPendingProgressRequests(int param0, int param1) {
        int var3 = 0;
        ProgressSubmission var4 = null;
        IntegerRecordRequest var5 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        var3 = Terraphoenix.field_V;
        try {
          var4 = (ProgressSubmission) (AccountServiceResult.field_g.beginBackward(9272));
          while (var4 != null) {
            MusicPatch.writeProgressSubmission(param0, param1 ^ 24621, var4);
            var4 = (ProgressSubmission) (AccountServiceResult.field_g.nextBackward((byte) -119));
          }
          if (param1 != -31890) {
            field_l = (String[]) null;
          }
          var5 = (IntegerRecordRequest) (SquadMemberProfile.field_r.beginBackward(9272));
          while (var5 != null) {
            DialogFadePhase.writeIntegerRecordRequest(param0, -119, var5);
            var5 = (IntegerRecordRequest) (SquadMemberProfile.field_r.nextBackward((byte) -119));
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw WeightedObjectCache.wrapException((Throwable) ((Object) var2), "jh.B(" + param0 + ',' + param1 + ')');
        }
    }

    final static EmailValidationError validateEmailLocalPart(byte param0, String param1) {
        EmailValidationError stackIn_3_0 = null;
        EmailValidationError stackIn_6_0 = null;
        EmailValidationError stackIn_10_0 = null;
        int stackIn_19_0 = 0;
        EmailValidationError stackIn_24_0 = null;
        EmailValidationError stackIn_30_0 = null;
        EmailValidationError stackIn_41_0 = null;
        EmailValidationError stackIn_45_0 = null;
        RuntimeException stackIn_51_0 = null;
        StringBuilder stackIn_51_1 = null;
        String stackIn_52_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var3Lifetime1;
        int var4Lifetime1;
        int var5Lifetime1;
        var6 = Terraphoenix.field_V;
        try {
          var2_int = param1.length();
          if (var2_int == 0) {
            stackIn_3_0 = RandomAccessCacheFile.field_f;
            return stackIn_3_0;
          }
          if (64 < var2_int) {
            stackIn_6_0 = ArmorDefinition.field_j;
            return stackIn_6_0;
          }
          if (param1.charAt(0) == 34) {
            if (param1.charAt(-1 + var2_int) != 34) {
              stackIn_10_0 = CampaignScoreState.field_a;
              return stackIn_10_0;
            }
            var3 = 0;
            for (var4 = 1; var2_int - 1 > var4; var4++) {
              var5 = param1.charAt(var4);
              if (var5 == 92) {
                stackIn_19_0 = (var3 != 0) ? 0 : 1;
                var3 = stackIn_19_0;
              } else {
                if (34 == var5 &&
                  var3 == 0) {
                  stackIn_24_0 = CampaignScoreState.field_a;
                  return stackIn_24_0;
                }
                var3 = 0;
              }
            }
            return null;
          }
          var3Lifetime1 = 0;
          if (param0 != 42) {
            stackIn_30_0 = (EmailValidationError) null;
            return stackIn_30_0;
          }
          for (var4Lifetime1 = 0; var4Lifetime1 < var2_int; var4Lifetime1++) {
            boolean decompiledFrameRemainder0 = true;
            var5Lifetime1 = param1.charAt(var4Lifetime1);
            if (var5Lifetime1 == 46) {
              if (0 != var4Lifetime1 &&
                var4Lifetime1 != -1 + var2_int &&
                var3Lifetime1 == 0) {
                var3Lifetime1 = 1;
                decompiledFrameRemainder0 = false;
              }
              else {
                stackIn_41_0 = CampaignScoreState.field_a;
                return stackIn_41_0;
              }
            }
            if (decompiledFrameRemainder0) {
              if (ServiceLookupAndEmailCharacters.field_b.indexOf(var5Lifetime1) == -1) {
                stackIn_45_0 = CampaignScoreState.field_a;
                return stackIn_45_0;
              }
              var3Lifetime1 = 0;
            }
          }
          return null;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_51_0 = var2;
          stackIn_51_1 = new StringBuilder().append("jh.A(").append(param0).append(',');
          if (param1 == null) {
            stackIn_52_2 = "null";
          } else {
            stackIn_52_2 = "{...}";
          }
          throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_51_0), ((StringBuilder) (Object) stackIn_51_1).append(stackIn_52_2).append(')').toString());
        }
    }

    static {
        field_l = new String[]{"January 8th 2028: Without warning, the world was engulfed in a nuclear war.", "The ravaged surface of the earth lay littered with craters.  Radioactive vapours drifted across the sky, turning the sunsets blood red and melting the icecaps, which then flooded vast stretches of the planet.", "As the first bombs fell, the military tried to rush as many people as possible into the safety of the shelters...", "But there was never enough space and nowhere near enough time.", "16 weeks later in a British bunker outside Leyburn, the great steel doors are about to open.  It is time to breathe life from the ashes.  Let operation TERRA PHOENIX begin!", "For weeks the only sound from the remaining radios was an endless static hiss.  Then, from across the Atlantic, a weak message was received.", "~We are under attack from an unknown Alien force.  The nukes, the war, it was them!  They want us, want our planet; they have to be stopped!~", "~ We will do what we can to occupy them, but we can’t hold out for long. Find a way to fight back, while they concentrate on us maybe you can find a weakness.~", "~This is our experimental laser cannon.  It has proven to be very effective in combat against the enemy.  We advise you to start to manufacture these weapons as soon as you can.~", "Congratulations on recovering the research base. With this equipment humanity might have a chance of rebuilding civilization. Subscribe to continue TERRA PHOENIX and save the world!", "Using the information gathered from the alien ship, we have decided on how to fight back.  If an attack on the alien supply lines is carried out, we might be able to find where their primary base of operations is.", "An alien base has been located in the north.  Assaulting it will be hard but it contains information that is vital to the survival of humanity.", "Using the decoded information from the base we have learnt of a massive alien mothership in low orbit that contains the source of the aliens' power.", "The aliens' ships and weaponry are all powered by these pulse maggots that spawn inside a breeding pit within the depths of the mothership.  If it can be destroyed then the aliens would be severely weakened.", "There is an undamaged nuclear bunker that may contain a warhead we need for the plan. After our recent fighting the aliens will most likely be watching our movements so be prepared for anything.", "The alien mothership burns in orbit, giving the armies of the world a fighting chance once again. The aliens are scattered and leaderless, roaming Earth's surface without will or purpose. All that remains is to clean the planet of this filth, before it can organise itself once again…               TO BE CONTINUED", "Your forces lie wounded and scattered.  The gangs come and strip you of your weapons leaving you bleeding in the fading light.  Humanity's future is uncertain, what is sure is that you will not be a part of it.", "The alien infestation spreads over the planet's surface consuming all in its path.  What resistance the human race is able to mount is scattered and leaderless.  There is little hope left for the fate of Mankind.", "Armoured alien warriors crush the remaining human strongholds with ease.  All that remains of our planet is a charred wasteland.  There is nothing left for humanity.", "The mothership descends to earth, consuming the planet's biosphere.  As the atmosphere is siphoned off the last remaining terrestrial life on the planet is obliterated into extinction. Earth as the human race knew it, is no more."};
        field_h = "ACT III: ";
        field_k = "AW-2 FG";
        field_o = "Connection lost - attempting to reconnect";
    }
}
