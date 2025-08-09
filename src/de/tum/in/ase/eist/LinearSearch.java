package de.tum.in.ase.eist;

import java.util.List;

public class LinearSearch implements SearchStrategy {

    @Override
    public int performSearch(List<Chapter> chapters, String name){
        return linearSearch(chapters, name);
    }

    private int linearSearch(List<Chapter> chapters, String name){
        for(Chapter chapter: chapters){
            if(chapter.getName().equals(name)){
                return chapter.getPageNumber();
            }
        }
        return -1;
    }
}
