/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MartyrDefeatAnimation extends AnimationNode {
    static UiComponent field_m;
    static int field_q;
    static int[] field_j;
    static int[] field_p;
    private int field_k;
    static String[] field_o;
    private CreatureActor field_n;
    static String field_l;

    public static void releaseStatics(boolean param0) {
        field_m = null;
        if (!param0) {
          field_o = null;
          field_l = null;
          field_p = null;
          field_j = null;
          return;
        }
        MartyrDefeatAnimation.releaseStatics(true);
        field_o = null;
        field_l = null;
        field_p = null;
        field_j = null;
    }

    private final void showMartyrCallout(byte param0) {
        if (param0 == -82) {
          if (this.field_n.field_s.statusId == 31) {
            this.field_n.queueFloatingCreatureText(24831, 101, CreatureStatusEffectEntry.field_g[31]);
            MartyrAnimation.playIndexedSoundEffect(34, (byte) 126);
          }
          return;
        }
        field_p = (int[]) null;
        if (this.field_n.field_s.statusId == 31) {
          this.field_n.queueFloatingCreatureText(24831, 101, CreatureStatusEffectEntry.field_g[31]);
          MartyrAnimation.playIndexedSoundEffect(34, (byte) 126);
        }
    }

    final boolean isFinished(byte param0) {
        if (this.field_k == 10) {
          TextFieldValidator.playCreatureSound((byte) -67, 19);
        }
        int fieldTemp$0 = this.field_k - 1;
        this.field_k = this.field_k - 1;
        if (fieldTemp$0 > 0) {
          return false;
        }
        if (this.field_n.field_j <= 0) {
          this.showMartyrCallout((byte) -82);
          int var2 = 2 % ((param0 - 71) / 47);
          return true;
        }
        return false;
    }

    MartyrDefeatAnimation(BattleScreen param0, CreatureActor param1) {
        try {
          this.field_n = param1;
          this.field_n.field_f.setCreatureAnimationState((byte) 18, this.field_n.field_s.field_o.field_b, 5);
          this.field_k = 25;
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "fl.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_o = new String[]{"Sausage/", "Bacon/", "Chinese Takeaway/", "Indian Takeaway/", "Eggs/", "Brussel Sprouts/", "Milk/", "Cheddar/", "Strawberry Moose/", "Southern Fried Chicken/", "Mystery Meat/", "Butter/", "Baked Beans/", "Pet Food/", "Pizza/", "Sushi/", "Cake/", "Tuna/", "Espresso/", "Cola/", "Open Beer/", "Trainer/", "Banana/", "Tofu/", "Jam/", "Cereal/", "Gingerbread Man/", "Pickled Onions/", "Burger/", "Fruit Juice/", "Kebab/", "Glow Sticks/", "Caviar/", "Passion fruit/", "Roast Beef/", "Yorkshire Pudding/", "Turkey/", "Pork Pie/", "Tea/", "Scone/", "Carrot/", "Haggis/", "Hot Cross Buns/", "Kippers/", "Shellfish/", "Energy Drink/", "Cucumber/", "Mince Pie/", "Stilton cheese/", "Doughnut/"};
        field_l = "No";
    }
}
