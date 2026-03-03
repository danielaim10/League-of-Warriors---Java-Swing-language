public class Spell{
    public int damage;
    public int manausage;
    public String element;

    public Spell(int damage, int manausage, String element) {
        this.damage = damage;
        this.manausage = manausage;
        this.element = element;
    }
    public int getManaUsage(){
        return manausage;
}
    public String getElement(){ return element;}
    public int getDamage(){
        return damage;
}
    public String toString(){
        return "Abilitate: "+element+" Damage: " + damage +" Mana: "+ manausage;
    }
}

class SpellVisitor implements Visitor<Entity> {

    private Spell spell;

    public SpellVisitor(Spell spell) {
        this.spell = spell;
    }

    @Override
    public void visit(Entity entity) {
    }
}