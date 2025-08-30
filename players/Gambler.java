package kg.geeks.game.players;

import kg.geeks.game.logic.RPG_Game;

public class Gambler extends Hero{

    public Gambler(String name, int health, int damage) {
        super(name, health, damage, SuperAbility.RISKY_DICE);
    }

    @Override
    public void applySuperPower(Boss boss, Hero[] heroes) {
        int dice1 = (RPG_Game.random.nextInt(6)+1);
        int dice2 = (RPG_Game.random.nextInt(6)+1);
        System.out.println("Gambler " + this.getName() + " threw " + dice1 + " and " + dice2 + " \uD83C\uDFB2");


        if (dice1 == dice2){
            int rollingDiceProduct = dice1 * dice2;
            boss.setHealth(boss.getHealth() - rollingDiceProduct);
            System.out.println("Luck is on " + this.getName() + "'s side this time!!! \uD83E\uDD73 "
                    + boss.getName() + " took " + rollingDiceProduct + " points of damage.");
        }else{
            int rollingDiceSum = dice1+dice2;
            int randomIndex = RPG_Game.random.nextInt(heroes.length);
            Hero victim = heroes[randomIndex];
            if (victim !=this && victim.getHealth() > 0){
                victim.setHealth(victim.getHealth() - rollingDiceSum);
                System.out.println("Luck turned its back on our looser " + this.getName() + ". \uD83E\uDD21 " + victim.getName() + " took " + rollingDiceSum + " points of damage.");

            }

        }

    }
}
