import java.util.List;
import java.util.Set;
import java.util.HashSet;

class GottaSnatchEmAll {

    static Set<String> newCollection(List<String> cards) {
        Set<String> set = new HashSet<String>(cards);
        return set;
    }

    static boolean addCard(String card, Set<String> collection) {
        return collection.add(card);
    }

    static boolean canTrade(Set<String> myCollection, Set<String> theirCollection) {
        if(theirCollection.size() == 0 || myCollection.size() == 0) return false;
        boolean theirInterest = false;
        boolean myInterest = false;
        for(String card : myCollection) {
            if(!theirCollection.contains(card)) {
                theirInterest = true;
            }
        }

        for(String card : theirCollection) {
            if(!myCollection.contains(card)) {
                myInterest = true;
            }
        }
        return theirInterest == true && myInterest == true;
    }

    static Set<String> commonCards(List<Set<String>> collections) {
        Set<String> commonCards = new HashSet<String>(collections.get(0));
        if(collections.size() == 1) return collections.get(0);
        
        for(Set<String> coll : collections) {
            commonCards.retainAll(coll);
        }
        return commonCards;
    }

    static Set<String> allCards(List<Set<String>> collections) {
        Set<String> diffCards = new HashSet<String>();
        for(Set<String> coll : collections) {
            diffCards.addAll(coll);
        }
        return diffCards;
    }
}
