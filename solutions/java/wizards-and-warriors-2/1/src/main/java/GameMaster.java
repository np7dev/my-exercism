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
        String travelMethod = new String();

        switch (travel) {
            case HORSEBACK:
                travelMethod = " You're traveling to your destination on horseback.";
                break;
            case WALKING:
                travelMethod = " You're traveling to your destination by walking.";
                break;
            default:
                break;
        }

        return "You're a level " + character.getLevel() + " " + character.getCharacterClass() + " with " + character.getHitPoints() + " hit points." + travelMethod + " You've arrived at " + destination.getName() + ", which has " + destination.getInhabitants() + " inhabitants.";
        
    }

    public String describe(Character character, Destination destination){
        return "You're a level " + character.getLevel() + " " +character.getCharacterClass() + " with " + character.getHitPoints() + " hit points." + " You're traveling to your destination by walking. " + "You've arrived at " + destination.getName() + ", which has " + destination.getInhabitants() + " inhabitants.";
        
    }
}
