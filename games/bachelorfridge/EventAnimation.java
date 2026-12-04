/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class EventAnimation extends AnimationNode {
    ActorAnimation field_m;
    static String[] field_j;
    CreatureActor field_n;
    private SpecialEvent event;
    static String[] field_s;
    BattleScreen screen;
    int field_l;
    static String[] field_t;
    static String[] field_u;
    static String[] field_k;
    static String[] field_o;
    static Sprite field_r;

    final static void discardCountryListResponse(int param0, String param1) {
        try {
          if (param0 != -1) {
            String var3 = (String) null;
            EventAnimation.discardCountryListResponse(75, (String) null);
          }
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "ana.O(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    public static void releaseStatics(byte param0) {
        field_t = null;
        field_u = null;
        field_r = null;
        field_o = null;
        field_k = null;
        if (param0 >= 113) {
          field_s = null;
          field_j = null;
          return;
        }
        field_k = (String[]) null;
        field_s = null;
        field_j = null;
    }

    final void applyMatchingBattleEventAnimations(int param0, int param1, CreatureActor param2, int param3) {
        int stackIn_11_0 = 0;
        RuntimeException stackIn_32_0 = null;
        StringBuilder stackIn_32_1 = null;
        String stackIn_33_2 = null;
        RuntimeException decompiledCaughtException = null;
        EventEffect var5 = null;
        RuntimeException var5_ref = null;
        CreatureActor var7 = null;
        int var8 = 0;
        int var9 = 0;
        DamageEffect var10 = null;
        DamageTileEffect var11 = null;
        SetTileTerrainEffect var12 = null;
        var9 = BachelorFridge.field_y;
        try {
          if (param3 != 0) {
            field_o = (String[]) null;
          }
          var5 = (EventEffect) (this.event.effects.beginForward((byte) 90));
          while (var5 != null) {
            if (!(var5 instanceof DamageEffect)) {
              if (!(var5 instanceof DamageTileEffect)) {
                if (!(var5 instanceof SetTileTerrainEffect)) {
                  var5 = (EventEffect) (this.event.effects.nextForward(0));
                  continue;
                }
                var12 = (SetTileTerrainEffect) (var5);
                if (var12.field_k == param0 &&
                  param1 == var12.field_l) {
                  var12.apply(param2.field_s, this.screen.field_h, 12);
                  var5.unlink(false);
                  return;
                }
              } else {
                var11 = (DamageTileEffect) (var5);
                if (param0 == var11.field_i &&
                  var11.field_l == param1) {
                  var11.apply(param2.field_s, this.screen.field_h, param3 + 12);
                  var5.unlink(false);
                  return;
                }
              }
            } else {
              var10 = (DamageEffect) (var5);
              var7 = var10.target.resolveCreatureView(-27449, this.screen);
              if (var7.field_s.tileX == param0 &&
                var7.field_s.tileY == param1) {
                stackIn_11_0 = (var7.field_s.hp <= 0) ? 0 : 1;
                var8 = stackIn_11_0;
                var5.apply(param2.field_s, this.screen.field_h, 12);
                if (var8 == 0) {
                  var5.unlink(false);
                  return;
                }
                var7.playAnimation(param3 - 1, 6);
                this.addChild(param3 ^ 27799, new DamagePopupAnimation(this.screen, var7, var10.field_f));
                var5.unlink(false);
                return;
              }
            }
            var5 = (EventEffect) (this.event.effects.nextForward(0));
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5_ref = decompiledCaughtException;
          stackIn_32_0 = var5_ref;
          stackIn_32_1 = new StringBuilder().append("ana.M(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_33_2 = "null";
          } else {
            stackIn_33_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_32_0), ((StringBuilder) (Object) stackIn_32_1).append(stackIn_33_2).append(',').append(param3).append(')').toString());
        }
    }

    EventAnimation(BattleScreen param0, SpecialEvent param1) {
        RuntimeException var3 = null;
        RuntimeException stackIn_11_0 = null;
        StringBuilder stackIn_11_1 = null;
        String stackIn_12_2 = null;
        StringBuilder stackIn_14_1 = null;
        String stackIn_15_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          this.screen = param0;
          this.event = param1;
          this.field_n = param1.creature.resolveCreatureView(-27449, this.screen);
          this.field_m = new ActorAnimation(this.screen, this.field_n);
          this.addChild(27799, this.field_m);
          this.field_n.queueFloatingCreatureText(16776960, 119, DebouncedFieldValidator.getSpecialMoveLabel(param1, true));
          this.field_l = 100;
          if (param1.field_p) {
            this.field_n.queueFloatingCreatureText(16761024, 111, PerlinNoiseOperator.field_o);
          }
          if (this.field_n.field_s.hasEquippedMove(param1.moveId, 9)) {
            this.field_n.field_s.applyMoveCooldown(param1.moveId, (byte) -118);
            return;
          }
          if (!this.field_n.field_s.hasEquippedMove(119, 9)) {
            this.field_n.field_s.applyMoveCooldown(param1.moveId, (byte) -118);
            return;
          }
          this.field_n.field_s.applyMoveCooldown(119, (byte) -86);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_11_0 = var3;
          stackIn_11_1 = new StringBuilder().append("ana.<init>(");
          if (param0 == null) {
            stackIn_12_2 = "null";
          } else {
            stackIn_12_2 = "{...}";
          }
          stackIn_14_1 = ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(',');
          if (param1 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_11_0), ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(')').toString());
        }
    }

    final static void fillUnclippedCircle(boolean param0, int param1, int param2, int param3, int param4) {
        int var5_int = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int[] var9_ref_int__ = null;
        int var9 = 0;
        int[] var10_ref_int__ = null;
        int var10 = 0;
        int var11_int = 0;
        int[] var11 = null;
        int var12_int = 0;
        int[] var12 = null;
        int var13 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var5 = null;
        var13 = BachelorFridge.field_y;
        try {
          var5_int = 0;
          if (!param0) {
            return;
          }
          var6 = param3;
          var7 = -param3;
          var8 = -1;
          TargetedAttackEvent.fillRasterSpan(param1, param2 - param3, ShapeRasterState.field_b[param4], 7, param2 + param3);
          while (var6 > var5_int) {
            var8 += 2;
            var5_int++;
            var7 = var7 + var8;
            if (var7 >= 0) {
              var6--;
              var7 = var7 - (var6 << 1);
              var9_ref_int__ = ShapeRasterState.field_b[param4 + var6];
              var10_ref_int__ = ShapeRasterState.field_b[param4 - var6];
              var11_int = var5_int + param2;
              var12_int = param2 - var5_int;
              TargetedAttackEvent.fillRasterSpan(param1, var12_int, var9_ref_int__, 7, var11_int);
              TargetedAttackEvent.fillRasterSpan(param1, var12_int, var10_ref_int__, 7, var11_int);
            }
            var9 = var6 + param2;
            var10 = param2 - var6;
            var11 = ShapeRasterState.field_b[param4 + var5_int];
            var12 = ShapeRasterState.field_b[-var5_int + param4];
            TargetedAttackEvent.fillRasterSpan(param1, var10, var11, 7, var9);
            TargetedAttackEvent.fillRasterSpan(param1, var10, var12, 7, var9);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) var5), "ana.N(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ')');
        }
    }

    static {
        field_s = new String[]{"It's Alive!", "To evolve a creature place a food item into the fridge and watch it begin to go mouldy. Eventually a creature will evolve from the rotten food. You can then feed your creature other foodstuffs (depending on what it likes, watch for the thought bubbles). This will unlock other abilities that the creature has.", "Statistically Superior", "All creatures have 4 vital statistics that range from 0 (lowest) to 5 (highest).", "<col=BBFF00>Fisticuffs</col> - A higher stat boosts the damage of any close combat (red) attacks.", "<col=BBFF00>Flingstuff</col> - A higher stat boosts the damage of any ranged (blue) attacks.", "<col=BBFF00>Stamina</col> - A higher stat means the creature has more hit points.", "<col=BBFF00>Speed</col> - A higher stat increases movement distance (green abilities) and also means the creature can act before creatures with a lower speed."};
        field_j = new String[]{"Welcome to Bachelor Fridge!", "Like any self-respecting bachelor, you've never taken anything out of your fridge. Thus it should come as no surprise that the contents are beginning to lead a life of their own. In “Bachelor Fridge” you evolve creatures from rotting food, and then throw them into combat against creatures evolved by other players.", "This is your in-game view of your fridge.", "<col=BBFF00>The Freezer</col> - Drag and drop a creature here to store it. The fridge can only hold 8 active creatures.", "<col=BBFF00>The Shopping List</col> - Click to shop for more food.", "<col=BBFF00>The Magnifying Glass</col> - Click to change the cursor to a magnifying glass. You can then click on a creature to see its details.", "<col=BBFF00>The Shopping Bag</col> - Holds food you've purchased. Click to open the bag display, allowing you to drag and drop food into the fridge.", "<col=BBFF00>The Bin</col> - Grab, drag and drop a creature over the bin to permanently delete it. You can only do this if you have more than 4 creatures in your fridge and freezer combined.", "<col=BBFF00>The Arena Door</col> - Takes you to the multiplayer lobby to find or create a game."};
        field_k = new String[]{"Equipping Skills", "Use the magnifying glass to view a creature's profile. All creatures start with 2 skills equipped, a movement skill and a combat skill. You can equip and unequip skills by clicking on the skill icon in question. Mouse over the icon to see the ability's description. Creatures can have 5 different skills equipped at once.", "Super Skills", "Most skills are affected by the stats the creature has. The most powerful type of skill is the Special, and this is usually one of the last skills your creatures acquire. Each Special skill can only be used once per game and you can only use one special each turn. Experiment to find out what specials are available."};
        field_u = new String[]{"Rewards", "You earn <col=BBFF00>£5.00</col> for winning a rated game, and <col=BBFF00>£1.00</col> for an unrated game. Losing teams in a rated game receive <col=BBFF00>£1.00</col>. Losing an unrated game will only grant bonuses. Match awards grant a bonus <col=BBFF00>£0.20 each</col>.", "<col=BBFF00>Resigning</col> from a game will mean you get no money at all.", "<col=BBFF00>Drawing</col> a game simply gets you any bonus money awarded."};
        field_o = new String[]{"Arena Battles", "At the beginning of each match, select creatures that you want to use from the 8 available in your fridge. Frozen creatures cannot be used in the arena. Arena battles use a system of simultaneous plotted turns. You decide on the actions your creatures are going to perform at the same time as your opponent(s) choose their creatures' actions. These are then played out together in the order of the creatures' movement numbers. Movement actions are done in this manner, then combat actions. The trick of the game is to anticipate what your opponent is going to do, and plan your actions accordingly.", "Match Types", "The three match types are:", "<col=BBFF00>Annihilation</col> - Wipe out the other players' creatures.", "<col=BBFF00>Capture the Fly</col> - Capture the enemy's fly and drag it back to your fly. Best of 5, wins.", "<col=BBFF00>Take the Grub</col> - Hold the most grub tiles for 3 consecutive turns. Landing on a grub tile makes it yours, until an opponent lands on it."};
        field_t = new String[]{"Terrain", "There are three different types of match arena:", "The <col=BBFF00>pizza arena sauce</col> slows down all units moving across its surface, halving their movement range (rounded up).", "The <col=BBFF00>curry arena sauce</col> randomly explodes causing damage to creatures on the sauce tiles in question.", "The <col=BBFF00>ice-cream arena sauce</col> causes creatures to sometimes slip and slide when they move, randomly moving them 1 tile more or fewer than planned.", "Other terrain types", "<col=BBFF00>Open Terrain</col> - Completely open and has no modifiers.", "<col=BBFF00>Buff tiles</col> - Act like open tiles but each also confers a temporary beneficial effect to the first creature to stop on it.", "<col=BBFF00>Blocking tiles</col> - Block all movement and shooting through the space they occupy. Actions that travel over these tiles are unaffected.", "<col=BBFF00>Pits</col> - Instantly kill any creature that falls or gets pushed in."};
    }
}
