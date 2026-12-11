import java.util.List;
import java.util.Set;
import java.util.HashSet;
import java.util.Collections;
class GottaSnatchEmAll {

    static Set<String> newCollection(List<String> cards) {
        return new HashSet<>(cards);
    }

    static boolean addCard(String card, Set<String> collection) {
        return collection.add(card);
    }

    static boolean canTrade(Set<String> myCollection, Set<String> theirCollection) {
        
        Set<String> myUniqueCards = new HashSet<>(myCollection);
        Set<String> theirUniqueCards = new HashSet<>(theirCollection);

        myUniqueCards.removeAll(theirCollection);
        theirUniqueCards.removeAll(myCollection);

        return !myUniqueCards.isEmpty() && !theirUniqueCards.isEmpty();
    }

    static Set<String> commonCards(List<Set<String>> collections) {

        Set<String> common = new HashSet<>(collections.get(0));

        for(Set<String> colletion: collections){
            common.retainAll(colletion);
        }

        return common;
    }

    static Set<String> allCards(List<Set<String>> collections) {

        Set<String> cards = new HashSet<>();

        for(Set<String> colletion: collections){
            cards.addAll(colletion);
        }

        return cards;
    }
}
