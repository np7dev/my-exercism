public class GameMaster {

    

    public String describe(Character character){
        return "You're a level " + character.getLevel() + " " + character.getCharacterClass() + " with " + character.getHitPoints() + " hit points.";
    }

   public String describe(Destination destination){
       return "You've arrived at " + destination.getName() + ", which has " + destination.getInhabitants() + " inhabitants.";
   }

    public String describe(TravelMethod travel){
        switch (travel) {
            case HORSEBACK:
                return "You're traveling to your destination on horseback.";
            case WALKING:
                return "You're traveling to your destination by walking.";
            default:
                return "Invalid element";
        }
    }

    public String describe(Character character, Destination destination, TravelMethod travel){
        return describe(character) + " " + describe(travel) + " " +describe(destination);
    }

    public String describe(Character character, Destination destination){
        return describe(character) + " You're traveling to your destination by walking. " + describe(destination);
    }
}
