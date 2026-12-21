public class GameMaster {

    public static String describe(Character character) {
        return "You're a level " + character.getLevel() + " " + character.getCharacterClass() + " with " + character.getHitPoints() + " hit points.";
    }

    public static String describe(Destination destination) {
        return "You've arrived at " + destination.getName() + ", which has " + String.valueOf(destination.getInhabitants()) + " inhabitants.";
    }

    public static String describe(TravelMethod travelMethod) {
        String way = travelMethod == TravelMethod.HORSEBACK ? "on horseback." : "by walking.";
        return "You're traveling to your destination " + way;
    }

    public static String describe(Character character, Destination destination, TravelMethod travelMethod) {
        return describe(character) + " " + describe(travelMethod)  + " " + describe(destination);
    }

    public static String describe(Character character, Destination destination) {
        return describe(character) + " " + describe(TravelMethod.WALKING)  + " " + describe(destination);
    }
}
