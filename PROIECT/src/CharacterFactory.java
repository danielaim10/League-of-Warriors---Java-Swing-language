public class CharacterFactory {
    public static GCharacter createCharacter(String characterType, String name) {
        switch (characterType) {
            case "ROGUE":
                return new Rogue(name);
            case "MAGE":
                return new Mage(name);
            case "WARRIOR":
                return new Warrior(name);
            default:
                throw new IllegalArgumentException("Tip caracter necunoscut: " + characterType);
        }
    }
}
